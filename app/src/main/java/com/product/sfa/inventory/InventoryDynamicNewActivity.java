package com.product.sfa.inventory;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.UpdateMasterDataNotificationTag;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogPHP;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogRequestKeys;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogTag;
import static com.product.sfa.utils.volley.Constants.masterDataNotificationTag;
import static com.product.sfa.utils.volley.Constants.transferInHeaderTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelLoadCountsPHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelLoadCountsTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelRecentActivityPHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelRecentActivityTag;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.Base64;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.DataSynchronizing;
import com.product.sfa.ManualDownload;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.Dynamic.DynamicArrayList;
import com.product.sfa.inventory.Asset.AssetInventoryActivity;
import com.product.sfa.inventory.V2VTRANSFER.VanToVanHeaderActivity;
import com.product.sfa.inventory.Asset.AssetInventoryNewActivity;
import com.product.sfa.inventory.VanToVanTransfer.VanToVanTransferActivity;
import com.product.sfa.inventory.coupons.CouponsActivity;
import com.product.sfa.inventory.coupons.CouponsNewActivity;
import com.product.sfa.inventory.inventoryreconfirmation.InventoryReconfirmationHeaderActivity;
import com.product.sfa.inventory.inventoryreconfirmation.inventoryreconnew.InventoryReconfirmationNewActivity;
import com.product.sfa.inventory.loadRequest.LoadRequestActivity;
import com.product.sfa.inventory.loadin.LoadInHomeNewActivity;
import com.product.sfa.inventory.loadout.LoadoutNewActivity;
import com.product.sfa.inventory.loadtransfer.loadtransferHeaderNew.LoadTransferHeaderActivityNew;
import com.product.sfa.inventory.vanstock.VanStockActivity;
import com.product.sfa.inventory.vanstock.Vanstocknew.VanStockDetailNewActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PHPMasterDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class InventoryDynamicNewActivity extends AppCompatActivity implements   DynamicInventoryListener, CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack, ManualDownload.ManualDownloadComplete{
    public ProgressBar progressBar;
    public ProgressBar progressBarLog;
    LanguageManager languageManager;
    private LogFile logFile;
    Animation fadeInAnimation;
    View ivVanImage;
    View ivNoVanImage;
    ImageView iv_back;
    View albView;
    RelativeLayout rlBack,rl_vanStock;
    TextView tv_title,tv_nodata,tvItemCount,tvNoVan,tvVanStock,tvVanText,tvViewNow;
    ImageView ivViewNow;
    TextView tv_completed,tv_pending,tv_approval,tv_totalLoad;

    RecyclerView rv_dynamic;
    RecyclerView.LayoutManager layoutManager;
    String pKeyGR = "0";
    String pKeyBR = "0";
    String pkeyVantovan = "0";
    String pKeyInVanToVan = "0";
    ActionsDynamicInventoryAdapter dynamicHomeAdaptor;
    private ArrayList<DynamicArrayList> dynamicArrayLists = new ArrayList<>();
    private ArrayList<DynamicArrayList> recentActivityLists = new ArrayList<>();
    private RecyclerView rvRecentActivity;
    private RecentActivityAdapter recentActivityAdapter;
    String cusShortName;
    String loh_Id,Status;
    private static InventoryActivity activity;
    String manualandLogfileFlag = "N";
    String manualandUpdateFlag = "N";
    String mdnId = "";
    int vanStockCount;
    private boolean isClickInProgress = false;
    private void setInitData() {
        dynamicArrayLists.clear();
        String[] name = {getResources().getString(R.string.load_in),getResources().getString(R.string.load_transfer),
                getResources().getString(R.string.Van_To_Van_Transfer), getResources().getString(R.string.inventory_Reconfirmation),
                getResources().getString(R.string.load_request),getResources().getString(R.string.load_out),
                getResources().getString(R.string.coupons),
                getResources().getString(R.string.Asset)};
        String[] id = {"1", "2", "3", "4","5","6","7","8"};
        String[] desc = {getResources().getString(R.string.load_in_des),
                getResources().getString(R.string.load_transfer_des),
                getResources().getString(R.string.Transfer_in_and_Transfer_out_Load_from_one_route_to_another),
                getResources().getString(R.string.Reconfirmation_des),
                getResources().getString(R.string.load_request_des),
                getResources().getString(R.string.load_out_des),
                getResources().getString(R.string.coupons_des),
                getResources().getString(R.string.asset_desc_inv),
        };
        int[] img = {R.drawable.warehouse, R.drawable.loadtranfer,R.drawable.vantovaninv, R.drawable.invreconfirminv, R.drawable.loadrequest,
                R.drawable.loadoutinve, R.drawable.couponinventory, R.drawable.assetinventory
        };

        for (int i = 0; i < id.length; i++) {
            DynamicArrayList list = new DynamicArrayList();
            list.setDone(false);
            list.setMand(false);
            list.setEnable(true);
            list.setVisible(true);
            list.setFnName(name[i]);
            list.setDesc(desc[i]);
            list.setId(id[i]);
            list.setImg(img[i]);
            dynamicArrayLists.add(list);
        }
        dynamicHomeAdaptor.updateList(filterByVisibility());
    }

    private ArrayList<DynamicArrayList> filterByVisibility() {
        ArrayList<DynamicArrayList> Alist = new ArrayList<>();
        for (int i = 0; i < dynamicArrayLists.size(); i++) {
            if (dynamicArrayLists.get(i).isVisible()) {
                Alist.add(dynamicArrayLists.get(i));
            }
        }
        return Alist;
    }
    public void setDynamicRv() {
//        layoutManager = new GridLayoutManager(this, 2);
//
//        rv_dynamic.setHasFixedSize(true);
//        rv_dynamic.setLayoutManager(layoutManager);
        int spanCount = 2; // 2 columns
        int spacing = 20;  // space in PX (try 16–24)
        boolean includeEdge = false;
        rv_dynamic.setLayoutManager(new GridLayoutManager(this, 2));
        rv_dynamic.addItemDecoration(new GridSpacingItemDecoration(spanCount, spacing, includeEdge));


        dynamicHomeAdaptor = new ActionsDynamicInventoryAdapter(this, dynamicArrayLists);
        rv_dynamic.setAdapter(dynamicHomeAdaptor);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        CustomerVisitStatusTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        LoadOutBadHeaderTableAdapter.init(this);
        LoadOutHeaderTableAdapter.init(this);
        BadStockTableAdapter.init(this);
        StockTableAdapter.init(this);
        PHPMasterDataTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        TransferOutHeaderTableAdapter.init(this);
        TransferInHeaderTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventory_dynamic_new);
        getIntentValues();
        cast();
        setDynamicRv();
        getLoadInCount();
        getRecentActivity();
        initRecyclerView();
        listeners();

    }
    @SuppressLint("MissingSuperCall")
    public void onBackPressed() {
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("loh_Id")) {
            Status = getIntent().getStringExtra("Status");
            loh_Id = getIntent().getStringExtra("loh_Id");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }
    private void masterdatanotification(String isPage) {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.masterDataNotificationPHP)
                    .setTag(masterDataNotificationTag)
                    .setListener(this)
                    .setKeys(Constants.masterDataNotificationRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), getString(R.string.datakey)})
                    .setSupplementary(isPage)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void callTransferInHeaderPhp(String isPage) {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.transferInHeaderPHP)
                    .setTag(transferInHeaderTag)
                    .setListener(this)
                    .setKeys(Constants.transferInHeaderKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),getString(R.string.datakey)})
                    .setSupplementary(isPage)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        ActionsDynamicInventoryAdapter.isItemClicked = false;
        isClickInProgress = false;
        setInitData();
        initValuesToViews();
        getLoadInCount();
        getRecentActivity();
    }
    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        iv_back = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tv_title = albView.findViewById(R.id.tv_activity_title);
        tv_completed = findViewById(R.id.tv_card_1);
        tv_pending = findViewById(R.id.tv_card_2);
        tv_approval = findViewById(R.id.tv_card_3);
        tv_totalLoad = findViewById(R.id.tvTotalLoadsCount);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        if (logFile == null)
            logFile = new LogFile(this);

        View vanstock = findViewById(R.id.vanstock_overview_loadin_widget);
        tvItemCount = vanstock.findViewById(R.id.tvItemCount);
        ivVanImage = vanstock.findViewById(R.id.tvVanstockAvailableImage);
        tvVanStock = vanstock.findViewById(R.id.tvVanstockAvailable);
        ivNoVanImage = vanstock.findViewById(R.id.tvVanstockNotAvailableImage);
        tvNoVan = vanstock.findViewById(R.id.tvVanstockNotAvailable);
        tvVanText = vanstock.findViewById(R.id.tvAvailable_vanstock);
        tvViewNow = vanstock.findViewById(R.id.tvViewNow);
        ivViewNow = vanstock.findViewById(R.id.iv_card_1);
        rl_vanStock = vanstock.findViewById(R.id.rl_vanstock);
        View inventoryActions = findViewById(R.id.action_inventory);
        rv_dynamic = inventoryActions.findViewById(R.id.rvActions);
        View recentActivity = findViewById(R.id.recent_activity);
        rvRecentActivity = recentActivity.findViewById(R.id.rvRecentActivity);
        tv_nodata = recentActivity.findViewById(R.id.tv_nodata);
    }
    private void listeners() {

        rlBack.setOnClickListener(view -> {
            finish();
        });
        rl_vanStock.setOnClickListener(view->{
//            Intent intent = new Intent(InventoryDynamicNewActivity.this, VanStockActivity.class);
            Intent intent = new Intent(InventoryDynamicNewActivity.this, VanStockDetailNewActivity.class);
            intent.putExtra("Status",Status);
            intent.putExtra("loh_Id",loh_Id);
            startActivity(intent);
        });
    }
    private void initValuesToViews() {
        String settings = LoginSharedPref.getRotInvtrans();

        tv_title.setText(getText(R.string.inventory));
        pKeyGR = LoadOutHeaderTableAdapter.getStatus();
        pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();
        pkeyVantovan = TransferOutHeaderTableAdapter.getSingleCheckStatus();
        pKeyInVanToVan = TransferInHeaderTableAdapter.getSingleCheckStatus();
        ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
        BadStockList = BadStockTableAdapter.getAllItems();
        ArrayList<StockDataModel> StockList = new ArrayList<>();
        StockList = StockTableAdapter.getAllItemstock();
        if (StockList != null) {
            vanStockCount = StockList.size();
        }
        if(vanStockCount>0){
            ivVanImage.setVisibility(View.VISIBLE);
            tvVanStock.setVisibility(View.VISIBLE);
            tvVanText.setVisibility(View.VISIBLE);
            ivNoVanImage.setVisibility(View.GONE);
            tvNoVan.setVisibility(View.GONE);
            tvItemCount.setVisibility(View.VISIBLE);
            tvItemCount.setText(String.valueOf(vanStockCount) + "  SKU's");
        }else{
            ivNoVanImage.setVisibility(View.VISIBLE);
            tvNoVan.setVisibility(View.VISIBLE);
            ivVanImage.setVisibility(View.GONE);
            tvVanStock.setVisibility(View.GONE);
            tvVanText.setVisibility(View.GONE);
            tvItemCount.setVisibility(View.GONE);
        }
        if((Integer.parseInt(pKeyGR) > 0 && Integer.parseInt(pKeyBR) > 0)) {
            dynamicArrayLists.get(0).setEnable(false);
            dynamicArrayLists.get(0).setVisible(true);
            dynamicArrayLists.get(1).setEnable(false);
            dynamicArrayLists.get(1).setVisible(true);
            dynamicArrayLists.get(2).setEnable(false);
            dynamicArrayLists.get(2).setVisible(true);
            dynamicArrayLists.get(3).setEnable(false);
            dynamicArrayLists.get(3).setVisible(true);
            dynamicArrayLists.get(4).setEnable(false);
            dynamicArrayLists.get(4).setVisible(true);
            dynamicArrayLists.get(5).setEnable(false);
            dynamicArrayLists.get(5).setVisible(true);
            if(settings.contains("CC") || settings.contains("CR"))
            {
                dynamicArrayLists.get(6).setEnable(true);
                dynamicArrayLists.get(6).setVisible(true);
            }
            else
            {
                dynamicArrayLists.get(6).setVisible(false);
                dynamicArrayLists.get(6).setEnable(false);
            }
            if(settings.contains("AST"))
            {
                dynamicArrayLists.get(7).setEnable(true);
                dynamicArrayLists.get(7).setVisible(true);
            }
            else
            {
                dynamicArrayLists.get(7).setVisible(false);
                dynamicArrayLists.get(7).setEnable(false);
            }

        }
        else if((Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0 )){
            if(BadStockList.size()<=0 && StockList.size()<=0){
                dynamicArrayLists.get(0).setEnable(false);
                dynamicArrayLists.get(0).setVisible(true);
                dynamicArrayLists.get(5).setEnable(false);
                dynamicArrayLists.get(5).setVisible(true);
                if(settings.contains("LT"))
                {
                    if ((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                        dynamicArrayLists.get(1).setEnable(false);
                        dynamicArrayLists.get(1).setVisible(true);
                    } else {
                        dynamicArrayLists.get(1).setEnable(true);
                        dynamicArrayLists.get(1).setVisible(true);
                    }
                }
                else {
                    dynamicArrayLists.get(1).setEnable(false);
                    dynamicArrayLists.get(1).setVisible(false);
                }

                if(settings.contains("VT"))

                {
                    dynamicArrayLists.get(2).setEnable(true);
                    dynamicArrayLists.get(2).setVisible(true);
                }
                else
                {
                    dynamicArrayLists.get(2).setEnable(false);
                    dynamicArrayLists.get(2).setVisible(false);
                }

                if(settings.contains("IV"))
                {
                    if ((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                        dynamicArrayLists.get(3).setEnable(false);
                        dynamicArrayLists.get(3).setVisible(true);
                    } else {
                        dynamicArrayLists.get(3).setEnable(true);
                        dynamicArrayLists.get(3).setVisible(true);
                    }
                }
                else {
                    dynamicArrayLists.get(3).setEnable(false);
                    dynamicArrayLists.get(3).setVisible(false);
                }
                if(settings.contains("LR"))
                {
                    if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                        dynamicArrayLists.get(4).setEnable(false);
                        dynamicArrayLists.get(4).setVisible(true);
                    }else {
                        dynamicArrayLists.get(4).setEnable(true);
                        dynamicArrayLists.get(4).setVisible(true);
                    }
                }
                else
                {
                    dynamicArrayLists.get(4).setEnable(false);
                    dynamicArrayLists.get(4).setVisible(false);
                }
                if(settings.contains("CC") || settings.contains("CR"))

                {
                    dynamicArrayLists.get(6).setEnable(true);
                    dynamicArrayLists.get(6).setVisible(true);
                }
                else
                {

                    dynamicArrayLists.get(6).setVisible(false);
                    dynamicArrayLists.get(6).setEnable(false);
                }
                if(settings.contains("AST"))

                {
                    dynamicArrayLists.get(7).setEnable(true);
                    dynamicArrayLists.get(7).setVisible(true);
                }
                else
                {
                    dynamicArrayLists.get(7).setVisible(false);
                    dynamicArrayLists.get(7).setEnable(false);
                }
            }
            else {
                dynamicArrayLists.get(0).setEnable(false);
                dynamicArrayLists.get(0).setVisible(true);
                dynamicArrayLists.get(2).setEnable(false);
                dynamicArrayLists.get(2).setVisible(true);
                dynamicArrayLists.get(3).setEnable(false);
                dynamicArrayLists.get(3).setVisible(true);
                dynamicArrayLists.get(4).setEnable(false);
                dynamicArrayLists.get(4).setVisible(true);
                if(settings.contains("CC") || settings.contains("CR"))

                {
                    dynamicArrayLists.get(6).setEnable(true);
                    dynamicArrayLists.get(6).setVisible(true);
                }
                else
                {

                    dynamicArrayLists.get(6).setVisible(false);
                    dynamicArrayLists.get(6).setEnable(false);
                }
                if(settings.contains("AST"))
                {
                    dynamicArrayLists.get(7).setEnable(true);
                    dynamicArrayLists.get(7).setVisible(true);
                }
                else
                {
                    dynamicArrayLists.get(7).setVisible(false);
                    dynamicArrayLists.get(7).setEnable(false);
                }
                if(settings.contains("IV"))
                {
                    dynamicArrayLists.get(3).setEnable(true);
                    dynamicArrayLists.get(3).setVisible(true);
                }
                else
                {
                    dynamicArrayLists.get(3).setVisible(false);
                    dynamicArrayLists.get(3).setEnable(false);
                }
            }
        }
        else if(BadStockList.size()<=0 && StockList.size()<=0){
            dynamicArrayLists.get(5).setEnable(false);
            dynamicArrayLists.get(1).setEnable(false);
            if(settings.contains("LR"))

            {
                if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    dynamicArrayLists.get(4).setEnable(false);
                    dynamicArrayLists.get(4).setVisible(true);
                }else {
                    dynamicArrayLists.get(4).setEnable(true);
                    dynamicArrayLists.get(4).setVisible(true);
                }
            }
            else
            {
                dynamicArrayLists.get(4).setEnable(false);
                dynamicArrayLists.get(4).setVisible(false);
            }
            if(settings.contains("VT"))

            {
                dynamicArrayLists.get(2).setEnable(true);
                dynamicArrayLists.get(2).setVisible(true);

            }
            else
            {
                dynamicArrayLists.get(2).setEnable(false);
                dynamicArrayLists.get(2).setVisible(false);
            }
            if(settings.contains("CC") || settings.contains("CR"))

            {
                dynamicArrayLists.get(6).setEnable(true);
                dynamicArrayLists.get(6).setVisible(true);
            }
            else
            {

                dynamicArrayLists.get(6).setVisible(false);
                dynamicArrayLists.get(6).setEnable(false);

            }

            if(settings.contains("AST"))
            {
                dynamicArrayLists.get(7).setEnable(true);
                dynamicArrayLists.get(7).setVisible(true);
            }
            else
            {
                dynamicArrayLists.get(7).setVisible(false);
                dynamicArrayLists.get(7).setEnable(false);
            }
            if(settings.contains("IV"))
            {
                dynamicArrayLists.get(3).setEnable(true);
                dynamicArrayLists.get(3).setVisible(true);
            }
            else
            {
                dynamicArrayLists.get(3).setVisible(false);
                dynamicArrayLists.get(3).setEnable(false);
            }
            if(settings.contains("LT"))

            {
                if ((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    dynamicArrayLists.get(1).setEnable(false);
                    dynamicArrayLists.get(1).setVisible(true);
                } else {
                    dynamicArrayLists.get(1).setEnable(true);
                    dynamicArrayLists.get(1).setVisible(true);
                }
            }
            else {
                dynamicArrayLists.get(1).setEnable(false);
                dynamicArrayLists.get(1).setVisible(false);
            }

        }
        else {
            if(settings.contains("LI"))
            {
                if ((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    dynamicArrayLists.get(0).setEnable(false);
                    dynamicArrayLists.get(0).setVisible(true);
                } else {
                    dynamicArrayLists.get(0).setEnable(true);
                    dynamicArrayLists.get(0).setVisible(true);
                }
            }
            if(settings.contains("LO"))

            {
                if ((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    dynamicArrayLists.get(5).setEnable(false);
                    dynamicArrayLists.get(5).setVisible(true);
                } else {
                    dynamicArrayLists.get(5).setEnable(true);
                    dynamicArrayLists.get(5).setVisible(true);
                }
            }
            if(settings.contains("IV"))
            {
                dynamicArrayLists.get(3).setEnable(false);
                dynamicArrayLists.get(3).setVisible(false);
            } else {
                dynamicArrayLists.get(3).setEnable(true);
                dynamicArrayLists.get(3).setVisible(true);
            }
            if(settings.contains("LT"))

            {
                if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    dynamicArrayLists.get(1).setEnable(false);
                    dynamicArrayLists.get(1).setVisible(true);
                }else {
                    dynamicArrayLists.get(1).setEnable(true);
                    dynamicArrayLists.get(1).setVisible(true);
                }
            }
            else
            {
                dynamicArrayLists.get(1).setEnable(false);
                dynamicArrayLists.get(1).setVisible(false);
            }
            if(settings.contains("LR"))

            {
                if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    dynamicArrayLists.get(4).setEnable(false);
                    dynamicArrayLists.get(4).setVisible(true);
                }else {
                    dynamicArrayLists.get(4).setEnable(true);
                    dynamicArrayLists.get(4).setVisible(true);
                }
            }
            else
            {
                dynamicArrayLists.get(4).setEnable(false);
                dynamicArrayLists.get(4).setVisible(false);
            }
            if(settings.contains("AST"))
            {
                dynamicArrayLists.get(7).setEnable(false);
                dynamicArrayLists.get(7).setVisible(true);
            }else {
                dynamicArrayLists.get(7).setEnable(true);
                dynamicArrayLists.get(7).setVisible(true);
            }
            if(settings.contains("VT"))

            {
                dynamicArrayLists.get(2).setEnable(true);
                dynamicArrayLists.get(2).setVisible(true);
            }
            else
            {
                dynamicArrayLists.get(2).setEnable(false);
                dynamicArrayLists.get(2).setVisible(false);
            }
            if(settings.contains("CC") || settings.contains("CR"))

            {
                if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {

                    dynamicArrayLists.get(6).setEnable(false);
                    dynamicArrayLists.get(6).setVisible(true);
                }else {

                    dynamicArrayLists.get(6).setEnable(true);
                    dynamicArrayLists.get(6).setVisible(true);
                }
            }
            else
            {

                dynamicArrayLists.get(6).setVisible(false);
                dynamicArrayLists.get(6).setEnable(false);
            }
            if(settings.contains("AST"))

            {
                if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {

                    dynamicArrayLists.get(7).setEnable(false);
                    dynamicArrayLists.get(7).setVisible(true);
                }else {

                    dynamicArrayLists.get(7).setEnable(true);
                    dynamicArrayLists.get(7).setVisible(true);
                }
            }
            else
            {

                dynamicArrayLists.get(7).setVisible(false);
                dynamicArrayLists.get(7).setEnable(false);
            }
            if(settings.contains("IV"))
            {dynamicArrayLists.get(3).setEnable(true);
                dynamicArrayLists.get(3).setVisible(true);


            }else {

                dynamicArrayLists.get(3).setEnable(false);
                dynamicArrayLists.get(3).setVisible(false);
            }
        }
        if((Integer.parseInt(pKeyInVanToVan)) > 0) {
            dynamicArrayLists.get(0).setEnable(false);
            dynamicArrayLists.get(0).setVisible(true);
            dynamicArrayLists.get(1).setEnable(false);
            dynamicArrayLists.get(1).setVisible(true);
            dynamicArrayLists.get(2).setEnable(true);
            dynamicArrayLists.get(2).setVisible(true);
            dynamicArrayLists.get(3).setEnable(false);
            dynamicArrayLists.get(3).setVisible(true);
            dynamicArrayLists.get(4).setEnable(false);
            dynamicArrayLists.get(4).setVisible(true);
            dynamicArrayLists.get(5).setEnable(false);
            dynamicArrayLists.get(4).setVisible(true);
            if(settings.contains("CC") || settings.contains("CR"))

            {
                dynamicArrayLists.get(6).setEnable(true);
                dynamicArrayLists.get(6).setVisible(true);
            }
            else
            {

                dynamicArrayLists.get(6).setVisible(false);
                dynamicArrayLists.get(6).setEnable(false);
            }
            if(settings.contains("AST"))
            {
                dynamicArrayLists.get(7).setEnable(true);
                dynamicArrayLists.get(7).setVisible(true);
            }
            else
            {
                dynamicArrayLists.get(7).setVisible(false);
                dynamicArrayLists.get(7).setEnable(false);
            }
        }

        if((Integer.parseInt(pkeyVantovan)) > 0) {
            dynamicArrayLists.get(0).setEnable(false);
            dynamicArrayLists.get(0).setVisible(true);
            dynamicArrayLists.get(1).setEnable(false);
            dynamicArrayLists.get(1).setVisible(true);
            dynamicArrayLists.get(2).setEnable(true);
            dynamicArrayLists.get(2).setVisible(true);
            dynamicArrayLists.get(3).setEnable(false);
            dynamicArrayLists.get(3).setVisible(true);
            dynamicArrayLists.get(4).setEnable(false);
            dynamicArrayLists.get(4).setVisible(true);
            dynamicArrayLists.get(5).setEnable(false);
            dynamicArrayLists.get(4).setVisible(true);
            if(settings.contains("CC") || settings.contains("CR"))

            {
                dynamicArrayLists.get(6).setEnable(true);
                dynamicArrayLists.get(6).setVisible(true);
            }
            else
            {

                dynamicArrayLists.get(6).setVisible(false);
                dynamicArrayLists.get(6).setEnable(false);
            }
            if(settings.contains("AST"))
            {
                dynamicArrayLists.get(7).setEnable(true);
                dynamicArrayLists.get(7).setVisible(true);
            }
            else
            {
                dynamicArrayLists.get(7).setVisible(false);
                dynamicArrayLists.get(7).setEnable(false);
            }
            if(settings.contains("IV"))
            {
                dynamicArrayLists.get(3).setEnable(true);
                dynamicArrayLists.get(3).setVisible(true);
            }
            else
            {

                dynamicArrayLists.get(3).setVisible(false);
                dynamicArrayLists.get(3).setEnable(false);
            }
        }



        dynamicHomeAdaptor.updateList(filterByVisibility());

    }

    @Override
    public void finished(String page) {
        if(manualandUpdateFlag.equals("N")) {
            manualandUpdateFlag = "Y";
            updateMasterdatanotification(mdnId, page);
        }
    }

    @Override
    public void OnClick(String id) {
        if (isClickInProgress) return; // 🚫 block multiple clicks

        isClickInProgress = true; // ✅ allow only first click
        switch (id) {
            case "1": {
                String isItemExits = RouteItemsTableAdapter.isItemExits();
                if (isItemExits.equals("1")) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        registerReceiver(broadcast_reciever, new IntentFilter("loadIn"),Context.RECEIVER_NOT_EXPORTED);

                    } else {
                        registerReceiver(broadcast_reciever, new IntentFilter("loadIn"));

                    }
                    ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
                    onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();

                    if (onGoingTransaction_list.size() > 0) {
                        if(languageManager.getLang().equals("en"))
                            cusShortName=CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID());
                        else
                            cusShortName=CustomerTableAdapter.getSingleCustomerShortNameArabic(onGoingTransaction_list.get(0).getCusID());
                        new CustomAlertDialog.Builder()
                                .with(this)
                                .setTitle(getResources().getString(R.string.alert))
                                .setDescription(cusShortName + " - " + getResources().getString(R.string.is_in_progress))
                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                .setTag("")
                                .setListener(this)
                                .isCancelable(false)
                                .show();

                        isClickInProgress = false; // 🔄 allow click again after dialog
                    } else {
                        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                        if (status.isConnected() != null) {
                            DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryDynamicNewActivity.this, "loadIn", InventoryDynamicNewActivity.activity);
                            dataSynchronizing.callAllOfflineData();
                        } else {
                            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                            isClickInProgress = false;
                        }
                    }
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.There_is_no_data_in_items_master_Please_download_item_master_again),
                            getResources().getString(R.string.ok), "", "", null);
                    isClickInProgress = false;
                }

            }
            break;

            case "6": {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    registerReceiver(broadcast_reciever, new IntentFilter("loadOut"),Context.RECEIVER_NOT_EXPORTED);

                } else {
                    registerReceiver(broadcast_reciever, new IntentFilter("loadOut"));

                }
                ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
                onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();

                if (onGoingTransaction_list.size() > 0) {
                    if(languageManager.getLang().equals("en"))
                        cusShortName=CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID());
                    else
                        cusShortName=CustomerTableAdapter.getSingleCustomerShortNameArabic(onGoingTransaction_list.get(0).getCusID());
                    new CustomAlertDialog.Builder()
                            .with(this)
                            .setTitle(getResources().getString(R.string.alert))
                            .setDescription(cusShortName + " - " + getResources().getString(R.string.is_in_progress))
                            .setPositiveButtonText(getResources().getString(R.string.ok))
                            .setTag("")
                            .setListener(this)
                            .isCancelable(false)
                            .show();

                    isClickInProgress = false;
                } else {
                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                    if (status.isConnected() != null) {
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryDynamicNewActivity.this, "loadOut", InventoryDynamicNewActivity.activity);
                        dataSynchronizing.callAllOfflineData();
                    } else {
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                        isClickInProgress = false;
                    }
                }
            }
            break;
            case "2": {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    registerReceiver(broadcast_reciever, new IntentFilter("loadTransfer"),Context.RECEIVER_NOT_EXPORTED);

                } else {
                    registerReceiver(broadcast_reciever, new IntentFilter("loadTransfer"));

                }
                ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
                onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();

                if (onGoingTransaction_list.size() > 0) {
                    if(languageManager.getLang().equals("en"))
                        cusShortName=CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID());
                    else
                        cusShortName=CustomerTableAdapter.getSingleCustomerShortNameArabic(onGoingTransaction_list.get(0).getCusID());
                    new CustomAlertDialog.Builder()
                            .with(this)
                            .setTitle(getResources().getString(R.string.alert))
                            .setDescription(cusShortName + " - " + getResources().getString(R.string.is_in_progress))
                            .setPositiveButtonText(getResources().getString(R.string.ok))
                            .setTag("")
                            .setListener(this)
                            .isCancelable(false)
                            .show();
                    isClickInProgress = false;
                } else {

                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                    if (status.isConnected() != null) {
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryDynamicNewActivity.this, "loadTransfer", InventoryDynamicNewActivity.activity);
                        dataSynchronizing.callAllOfflineData();
                    } else {
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                        isClickInProgress = false;
                    }
                }
            }
            break;
            case "5": {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    registerReceiver(broadcast_reciever, new IntentFilter("loadRequest"),Context.RECEIVER_NOT_EXPORTED);

                } else {
                    registerReceiver(broadcast_reciever, new IntentFilter("loadRequest"));

                }
                ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
                onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();

                if (onGoingTransaction_list.size() > 0) {
                    if(languageManager.getLang().equals("en"))
                        cusShortName=CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID());
                    else
                        cusShortName=CustomerTableAdapter.getSingleCustomerShortNameArabic(onGoingTransaction_list.get(0).getCusID());
                    new CustomAlertDialog.Builder()
                            .with(this)
                            .setTitle(getResources().getString(R.string.alert))
                            .setDescription(cusShortName + " - " + getResources().getString(R.string.is_in_progress))
                            .setPositiveButtonText(getResources().getString(R.string.ok))
                            .setTag("")
                            .setListener(this)
                            .isCancelable(false)
                            .show();
                    isClickInProgress = false;
                } else {
                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                    if (status.isConnected() != null) {
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryDynamicNewActivity.this, "loadRequest", InventoryDynamicNewActivity.activity);
                        dataSynchronizing.callAllOfflineData();
                    } else {
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                        isClickInProgress = false;
                    }
                }
            }
            break;

            case "3": {
                ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
                onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();

                if (onGoingTransaction_list.size() > 0) {
                    if(languageManager.getLang().equals("en"))
                        cusShortName=CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID());
                    else
                        cusShortName=CustomerTableAdapter.getSingleCustomerShortNameArabic(onGoingTransaction_list.get(0).getCusID());
                    new CustomAlertDialog.Builder()
                            .with(this)
                            .setTitle(getResources().getString(R.string.alert))
                            .setDescription(cusShortName + " - " + getResources().getString(R.string.is_in_progress))
                            .setPositiveButtonText(getResources().getString(R.string.ok))
                            .setTag("")
                            .setListener(this)
                            .isCancelable(false)
                            .show();
                    isClickInProgress = false;
                } else {
                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                    Intent intent = new Intent(InventoryDynamicNewActivity.this, VanToVanHeaderActivity.class);
                    startActivity(intent);
                    isClickInProgress = false;
                }
            }
            break;
            case "4": {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    registerReceiver(broadcast_reciever, new IntentFilter("inventoryReconfirmation"),Context.RECEIVER_NOT_EXPORTED);

                } else {
                    registerReceiver(broadcast_reciever, new IntentFilter("inventoryReconfirmation"));

                }
                ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
                onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();


                if (onGoingTransaction_list.size() > 0) {
                    if(languageManager.getLang().equals("en"))
                        cusShortName=CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID());
                    else
                        cusShortName=CustomerTableAdapter.getSingleCustomerShortNameArabic(onGoingTransaction_list.get(0).getCusID());
                    new CustomAlertDialog.Builder()
                            .with(this)
                            .setTitle(getResources().getString(R.string.alert))
                            .setDescription(cusShortName + " - " + getResources().getString(R.string.is_in_progress))
                            .setPositiveButtonText(getResources().getString(R.string.ok))
                            .setTag("")
                            .setListener(this)
                            .isCancelable(false)
                            .show();
                    isClickInProgress = false;
                } else {

                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                    if (status.isConnected() != null) {
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryDynamicNewActivity.this, "inventoryReconfirmation", InventoryDynamicNewActivity.activity);
                        dataSynchronizing.callAllOfflineData();
                    } else {
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                        isClickInProgress = false;
                    }
                }
            }
            break;
            case "7": {
//                Intent intent = new Intent(InventoryDynamicNewActivity.this, CouponsActivity.class);
                Intent intent = new Intent(InventoryDynamicNewActivity.this, CouponsNewActivity.class);

                startActivity(intent);
            }
            break;
            case "8": {
                Intent intent = new Intent(InventoryDynamicNewActivity.this, AssetInventoryNewActivity.class);
                startActivity(intent);
            }
            break;

        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if(String.valueOf(tag).equals("manualDownload")){
            for (int i = 0; i < Variables.getManualDownloadDataTags().length; i++) {
                PHPMasterDataTableAdapter.updateTagOfMasterTable(Variables.getManualDownloadDataTags()[i], "N");
            }
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                ManualDownload manual = new ManualDownload(InventoryDynamicNewActivity.this, String.valueOf(supplementaryValues),InventoryDynamicNewActivity.activity);
                manual.checkThenInsertMasterPHPTagsToDB();


            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }

        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {

            try {
                String action = intent.getAction();
                if (action == null) return;
                if (action.equals("loadOut")) {
                    unregisterReceiver(broadcast_reciever);
                    isClickInProgress = false; // ✅ allow next click after process completes
                    ActionsDynamicInventoryAdapter.isItemClicked = false;
                    String settings=LoginSharedPref.getRotInvtrans();
                    if(settings.contains("VT") ){
                        callTransferInHeaderPhp(Variables.LOAD_OUT);
                    }else{
                        masterdatanotification(Variables.LOAD_OUT);
                    }
                }
               else if (action.equals("loadIn")) {
                    unregisterReceiver(broadcast_reciever);
                    isClickInProgress = false; // ✅ allow next click after process completes
                    ActionsDynamicInventoryAdapter.isItemClicked = false;
                    String settings=LoginSharedPref.getRotInvtrans();
                    if(settings.contains("VT") ){
                        callTransferInHeaderPhp(Variables.LOAD_IN);
                    }else{
                        masterdatanotification(Variables.LOAD_IN);
                    }
                }
                else if (action.equals("loadTransfer")) {
                    unregisterReceiver(broadcast_reciever);
                    isClickInProgress = false; // ✅ allow next click after process completes
                    ActionsDynamicInventoryAdapter.isItemClicked = false;
                    String settings=LoginSharedPref.getRotInvtrans();
                    if(settings.contains("VT") ){
                        callTransferInHeaderPhp(Variables.LOAD_TRANSFER);
                    }else{
                        masterdatanotification(Variables.LOAD_TRANSFER);
                    }
                }
                else if (action.equals("inventoryReconfirmation")) {
                    unregisterReceiver(broadcast_reciever);
                    isClickInProgress = false; // ✅ allow next click after process completes
                    ActionsDynamicInventoryAdapter.isItemClicked = false;
                    String settings=LoginSharedPref.getRotInvtrans();
                    if(settings.contains("VT") ){
                        callTransferInHeaderPhp(Variables.INVENTORY_RECONFIRMATION);
                    }else{
                        masterdatanotification(Variables.INVENTORY_RECONFIRMATION);
                    }
                }

                else if (action.equals("loadRequest")) {
                    unregisterReceiver(broadcast_reciever);
                    isClickInProgress = false; // ✅ allow next click after process completes
                    ActionsDynamicInventoryAdapter.isItemClicked = false;
                    String settings=LoginSharedPref.getRotInvtrans();
                    if(settings.contains("VT") ){
                        callTransferInHeaderPhp(Variables.LOAD_REQUEST);
                    }else{
                        masterdatanotification(Variables.LOAD_REQUEST);
                    }
                }
               else if (action.equals("vantovan")) {
                    unregisterReceiver(broadcast_reciever);
                    isClickInProgress = false; // ✅ allow next click after process completes
                    ActionsDynamicInventoryAdapter.isItemClicked = false;

                    String settings=LoginSharedPref.getRotInvtrans();
                    if(settings.contains("VT") ){
                        callTransferInHeaderPhp(Variables.VANTOVAN);
                    }else{
                        masterdatanotification(Variables.VANTOVAN);
                    }
                }
            }
            catch (Exception ex)
            {
                isClickInProgress = false;// safety
            }

        }
    };
    private void logFileUpload(String isPage) {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            progressBarLog.setCancelable(false);
            progressBarLog.setTitle(getResources().getString(R.string.Please_wait));
            progressBarLog.setDescription(getResources().getString(R.string.uploading_files));

            if (!progressBarLog.isShowing()) {
                progressBarLog.show();
            }
            Date c = Calendar.getInstance().getTime();
            SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);
            String formattedDate = df.format(c);
            File logFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/LogFile/" + LoginSharedPref.getRouteCode() + ".txt");   //formattedDate
            File DbFile = getDatabasePath("SFAAPPDB.DB");
            if (logFile.exists() && logFile.length() > 0 && DbFile.exists() && DbFile.length() > 0) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + UploadDbAndLogPHP)
                        .setKeys(UploadDbAndLogRequestKeys)
                        .setValues(new String[]{getBase64FromPath(logFile), getBase64FromPath(DbFile),
                                StartEndDayProcessSharedPref.getUdpId(), getString(R.string.datakey)})
                        .setSupplementary(isPage)
                        .setListener(this)
                        .setTag(UploadDbAndLogTag)
                        .setLogfile(true)
                        .setExcludePrinting("logfile,database")
                        .start();

            }

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }


    public static String getBase64FromPath(File file) {
        String base64 = "";
        try {
            byte[] buffer = new byte[(int) file.length() + 100];
            @SuppressWarnings("resource")
            int length = new FileInputStream(file).read(buffer);
            base64 = Base64.encodeToString(buffer, 0, length,
                    Base64.DEFAULT);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return base64;
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == SelLoadCountsTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {

            }
            else{
                String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.SelLoadCountsJson,
                        Constants.JSON_ARRAY_RESULT);
                tv_totalLoad.setText(res[0][0]);
                tv_completed.setText(res[0][1]);
                tv_pending.setText(res[0][2]);
                tv_approval.setText(res[0][3]);

            }
        }
        if (tag == SelRecentActivityTag) {

            if (response.contains(Constants.JSON_NO_DATA)) {
                recentActivityLists.clear();
                recentActivityAdapter.notifyDataSetChanged();
                tv_nodata.setVisibility(View.VISIBLE);
                rvRecentActivity.setVisibility(View.GONE);

            }
            else{
                tv_nodata.setVisibility(View.GONE);
                rvRecentActivity.setVisibility(View.VISIBLE);
                String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.SelRecentActivityJson,
                        Constants.JSON_ARRAY_RESULT);
                recentActivityLists.clear();
                for(int i=0;i< res.length;i++)
                {
                    DynamicArrayList model = new DynamicArrayList();
                    model.setId(res[i][0]);
                    model.setDesc(res[i][1]);
                    recentActivityLists.add(model);
                }
                recentActivityAdapter.notifyDataSetChanged();

            }
        }
        if (tag == masterDataNotificationTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                progressBar.dismiss();
                if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LR"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, LoadRequestActivity.class);
                        startActivity(intent);
                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.LOAD_IN)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LI"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, LoadInHomeNewActivity.class);
                        intent.putExtra("intentFlag", "after");
                        intent.putExtra("empID", "");
                        startActivity(intent);
                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.LOAD_TRANSFER)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LT"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, LoadoutNewActivity.class);
                        intent.putExtra("isPage", "inventoryLoadTransfer");
                        startActivity(intent);

                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.LOAD_OUT)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LO"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, LoadoutNewActivity.class);
                        intent.putExtra("empID", "");
                        intent.putExtra("isPage", "inventoryLoadOut");
                        startActivity(intent);
                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.INVENTORY_RECONFIRMATION)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("IVR"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, InventoryReconfirmationNewActivity.class);
                        startActivity(intent);
                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.VANTOVAN)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("VTV"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, VanToVanHeaderActivity.class);
                        startActivity(intent);
                    }
                }
                else {
                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("CP"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
//                        Intent intent = new Intent(InventoryDynamicNewActivity.this, CouponsActivity.class);
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, CouponsNewActivity.class);

                        startActivity(intent);
                    }
                }

            }
            else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.masterDataNotificationJson,
                        Constants.JSON_ARRAY_RESULT);

                if (res[0][3].contains("Y") && res[0][5].contains("Y")) {
                    mdnId = res[0][0];
                    manualandLogfileFlag = "Y";
                    logFileUpload(String.valueOf(supplementary));
                } else if (res[0][3].contains("Y")) {
                    manualandLogfileFlag = "N";
                    mdnId = res[0][0];
                    if(String.valueOf(supplementary).equals(Variables.LOAD_IN)){
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_loadin),
                                getResources().getString(R.string.manual_download),"", "manualDownload",String.valueOf(supplementary));
                    }
                    else if(String.valueOf(supplementary).equals(Variables.LOAD_OUT)){
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_loadout),
                                getResources().getString(R.string.manual_download),"", "manualDownload",String.valueOf(supplementary));
                    }
                    else if(String.valueOf(supplementary).equals(Variables.LOAD_TRANSFER)){
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_loadTransfer),
                                getResources().getString(R.string.manual_download),"", "manualDownload",String.valueOf(supplementary));
                    }
                    else if(String.valueOf(supplementary).equals(Variables.INVENTORY_RECONFIRMATION)){
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_inventory_reconfirmation),
                                getResources().getString(R.string.manual_download),"", "manualDownload",String.valueOf(supplementary));
                    }
                    else if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)){
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_loadTransfer),
                                getResources().getString(R.string.manual_download),"", "manualDownload",String.valueOf(supplementary));
                    }


                }else if (res[0][5].contains("Y")) {
                    manualandLogfileFlag = "N";
                    mdnId = res[0][0];
                    logFileUpload(String.valueOf(supplementary));


                }
                else {
                    if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)) {

                        if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LR"))
                        {
                            Bundle bundle = new Bundle();
                            bundle.putString("pageType", String.valueOf(supplementary));
//                            EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                            NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                            employeeDialog.setArguments(bundle);
                            employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                        }
                        else
                        {
                            Intent intent = new Intent(InventoryDynamicNewActivity.this, LoadRequestActivity.class);
                            startActivity(intent);
                        }
                    }
                    else if(String.valueOf(supplementary).equals(Variables.LOAD_IN)) {

                        if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LI"))
                        {
                            Bundle bundle = new Bundle();
                            bundle.putString("pageType", String.valueOf(supplementary));
//                            EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                            NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                            employeeDialog.setArguments(bundle);
                            employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                        }
                        else
                        {
                            Intent intent = new Intent(InventoryDynamicNewActivity.this, LoadInHomeNewActivity.class);
                            intent.putExtra("intentFlag", "after");
                            intent.putExtra("empID", "");
                            startActivity(intent);
                        }
                    }
                    else if(String.valueOf(supplementary).equals(Variables.LOAD_TRANSFER)) {

                        if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LT"))
                        {
                            Bundle bundle = new Bundle();
                            bundle.putString("pageType", String.valueOf(supplementary));
//                            EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                            NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                            employeeDialog.setArguments(bundle);
                            employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                        }
                        else
                        {
                            Intent intent = new Intent(InventoryDynamicNewActivity.this, LoadoutNewActivity.class);
                            intent.putExtra("isPage", "inventoryLoadTransfer");
                            startActivity(intent);

                        }
                    }
                    else if(String.valueOf(supplementary).equals(Variables.LOAD_OUT)) {

                        if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LO"))
                        {
                            Bundle bundle = new Bundle();
                            bundle.putString("pageType", String.valueOf(supplementary));
//                            EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                            NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                            employeeDialog.setArguments(bundle);
                            employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                        }
                        else
                        {
                            Intent intent = new Intent(InventoryDynamicNewActivity.this, LoadoutNewActivity.class);
                            intent.putExtra("empID", "");
                            intent.putExtra("isPage", "inventoryLoadOut");
                            startActivity(intent);



                        }
                    }
                    else if(String.valueOf(supplementary).equals(Variables.INVENTORY_RECONFIRMATION)) {

                        if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("IVR"))
                        {
                            Bundle bundle = new Bundle();
                            bundle.putString("pageType", String.valueOf(supplementary));
//                            EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                            NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                            employeeDialog.setArguments(bundle);
                            employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                        }
                        else
                        {
                            Intent intent = new Intent(InventoryDynamicNewActivity.this, InventoryReconfirmationNewActivity.class);
                            startActivity(intent);
                        }
                    }
                    else if(String.valueOf(supplementary).equals(Variables.VANTOVAN)) {

                        if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("VTV"))
                        {
                            Bundle bundle = new Bundle();
                            bundle.putString("pageType", String.valueOf(supplementary));
//                            EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                            NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                            employeeDialog.setArguments(bundle);
                            employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                        }
                        else
                        {
                            Intent intent = new Intent(InventoryDynamicNewActivity.this, VanToVanHeaderActivity.class);
                            startActivity(intent);
                        }
                    }
                    else {
                        if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("CP"))
                        {
                            Bundle bundle = new Bundle();
                            bundle.putString("pageType", String.valueOf(supplementary));
//                            EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                            NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                            employeeDialog.setArguments(bundle);
                            employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                        }
                        else
                        {
//                            Intent intent = new Intent(InventoryDynamicNewActivity.this, CouponsActivity.class);
                            Intent intent = new Intent(InventoryDynamicNewActivity.this, CouponsNewActivity.class);

                            startActivity(intent);
                        }
                    }
                }
                progressBar.dismiss();

            }
        }
        if (String.valueOf(tag).equals(UploadDbAndLogTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                Toast.makeText(this, getResources().getString(R.string.Log_file_upload_failed), Toast.LENGTH_SHORT).show();
                if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LR"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, LoadRequestActivity.class);
                        startActivity(intent);
                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.LOAD_IN)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LI"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
//                        Intent intent = new Intent(InventoryDynamicNewActivity.this, LoadInHomeActivity.class);
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, LoadInHomeNewActivity.class);
                        intent.putExtra("intentFlag", "after");
                        intent.putExtra("empID", "");
                        startActivity(intent);
                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.LOAD_TRANSFER)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LT"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, LoadoutNewActivity.class);
                        intent.putExtra("isPage", "inventoryLoadTransfer");
                        startActivity(intent);

                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.LOAD_OUT)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LO"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, LoadoutNewActivity.class);
                        intent.putExtra("empID", "");
                        intent.putExtra("isPage", "inventoryLoadOut");
                        startActivity(intent);



                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.INVENTORY_RECONFIRMATION)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("IVR"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, InventoryReconfirmationNewActivity.class);
                        startActivity(intent);
                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.VANTOVAN)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("VTV"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, VanToVanHeaderActivity.class);
                        startActivity(intent);
                    }
                }
                else {
                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("CP"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
//                        Intent intent = new Intent(InventoryDynamicNewActivity.this, CouponsActivity.class);
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, CouponsNewActivity.class);
                        startActivity(intent);
                    }
                }
                if (progressBarLog.isShowing()) {
                    progressBarLog.dismiss();
                }
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.UploadDbAndLogJson,
                        Constants.JSON_ARRAY_RESULT);
                if (response.contains("Success")) {
                    Toast.makeText(this, getResources().getString(R.string.Log_file_upload_success), Toast.LENGTH_SHORT).show();
                    if(manualandLogfileFlag.equals("Y")){
                        if(String.valueOf(supplementary).equals(Variables.LOAD_IN)){
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_loadin),
                                    getResources().getString(R.string.manual_download),"", "manualDownload",String.valueOf(supplementary));
                        }
                        else if(String.valueOf(supplementary).equals(Variables.LOAD_OUT)){
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_loadout),
                                    getResources().getString(R.string.manual_download),"", "manualDownload",String.valueOf(supplementary));
                        }
                        else if(String.valueOf(supplementary).equals(Variables.LOAD_TRANSFER)){
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_loadTransfer),
                                    getResources().getString(R.string.manual_download),"", "manualDownload",String.valueOf(supplementary));
                        }
                        else if(String.valueOf(supplementary).equals(Variables.INVENTORY_RECONFIRMATION)){
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_inventory_reconfirmation),
                                    getResources().getString(R.string.manual_download),"", "manualDownload",String.valueOf(supplementary));
                        }
                        else if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)){
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_loadTransfer),
                                    getResources().getString(R.string.manual_download),"", "manualDownload",String.valueOf(supplementary));
                        }
                        manualandLogfileFlag = "N";

                    }else {
                        updateMasterdatanotification(mdnId, String.valueOf(supplementary));
                    }
                } else {
                    Toast.makeText(this, getResources().getString(R.string.Log_file_upload_failed), Toast.LENGTH_SHORT).show();
                    if(manualandLogfileFlag.equals("Y")){
                        if(String.valueOf(supplementary).equals(Variables.LOAD_IN)){
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_loadin),
                                    getResources().getString(R.string.manual_download),"", "manualDownload",String.valueOf(supplementary));
                        }
                        else if(String.valueOf(supplementary).equals(Variables.LOAD_OUT)){
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_loadout),
                                    getResources().getString(R.string.manual_download),"", "manualDownload",String.valueOf(supplementary));
                        }
                        else if(String.valueOf(supplementary).equals(Variables.LOAD_TRANSFER)){
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_loadTransfer),
                                    getResources().getString(R.string.manual_download),"", "manualDownload",String.valueOf(supplementary));
                        }
                        else if(String.valueOf(supplementary).equals(Variables.INVENTORY_RECONFIRMATION)){
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_inventory_reconfirmation),
                                    getResources().getString(R.string.manual_download),"", "manualDownload",String.valueOf(supplementary));
                        }
                        else if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)){
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_loadTransfer),
                                    getResources().getString(R.string.manual_download),"", "manualDownload",String.valueOf(supplementary));
                        }
                    }
                }

                if (progressBarLog.isShowing()) {
                    progressBarLog.dismiss();
                }

            }

        }
        if (tag == Constants.UpdateMasterDataNotificationTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                manualandUpdateFlag = "N";
                progressBar.dismiss();
                if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LR"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, LoadRequestActivity.class);
                        startActivity(intent);
                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.LOAD_IN)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LI"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, LoadInHomeNewActivity.class);
                        intent.putExtra("intentFlag", "after");
                        intent.putExtra("empID", "");
                        startActivity(intent);
                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.LOAD_TRANSFER)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LT"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, LoadTransferHeaderActivityNew.class);
                        intent.putExtra("isPage", "inventoryLoadTransfer");
                        startActivity(intent);

                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.LOAD_OUT)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LO"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, LoadoutNewActivity.class);
                        intent.putExtra("empID", "");
                        intent.putExtra("isPage", "inventoryLoadOut");
                        startActivity(intent);
                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.INVENTORY_RECONFIRMATION)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("IVR"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, InventoryReconfirmationNewActivity.class);
                        startActivity(intent);
                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.VANTOVAN)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("VT"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, VanToVanHeaderActivity.class);
                        startActivity(intent);
                    }
                }
                else {
                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("CP"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
//                        Intent intent = new Intent(InventoryDynamicNewActivity.this, CouponsActivity.class);
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, CouponsNewActivity.class);

                        startActivity(intent);
                    }
                }
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.UpdateMasterDataNotificationJson,
                        Constants.JSON_ARRAY_RESULT);
                if(res[0][1].contains("Success")){
                    manualandUpdateFlag = "N";
                    progressBar.dismiss();
                    if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)){
                        Intent intent = new Intent(InventoryDynamicNewActivity.this, LoadRequestActivity.class);
                        startActivity(intent);
                    }
                    else {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                        employeeDialog.setArguments(bundle);
                        getSupportFragmentManager().beginTransaction()
                                .add(employeeDialog, "EmployeeFailAlert")
                                .commitAllowingStateLoss();
                    }
                }
                else {
                    showAlertDialog(res[0][1], res[0][2],
                            "OK", "", "updatemaster","");
                }
                progressBar.dismiss();

            }
        }

        if(tag == transferInHeaderTag){
            if (response.contains(Constants.JSON_NO_DATA)) {
                masterdatanotification( String.valueOf(supplementary));
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.transferInHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {

                    for (int i = 0; i < res.length; i++) {
                        if (res[i][2].equals("IN") || res[i][2].equals("RC") || res[i][2].equals("SR"))
                        {
                            pKeyInVanToVan = "1";
                        }
                    }
                    if(pKeyInVanToVan.equals("0")){

                        masterdatanotification(String.valueOf(supplementary));

                    }else{
                        progressBar.dismiss();
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_an_transfer_in_request),
                                getResources().getString(R.string.ok),"", "",null);
                    }

                }else {

                    masterdatanotification(String.valueOf(supplementary));

                }
            }


        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag ==  SelLoadCountsTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SelLoadCountsTag, "");
            if (progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(SelLoadCountsPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        if (tag ==  SelRecentActivityTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SelRecentActivityTag, "");
            if (progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(SelRecentActivityPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        if(tag == transferInHeaderTag) {
            masterdatanotification( String.valueOf(supplementary));
        }else if (String.valueOf(tag).equals(masterDataNotificationTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "","");
        }
        else if (String.valueOf(tag).equals(UpdateMasterDataNotificationTag)) {
            manualandUpdateFlag = "N";
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "","");
        }else if (String.valueOf(tag).equals(UploadDbAndLogTag)) {
            if (progressBarLog.isShowing()) {
                progressBarLog.dismiss();
            }

            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void initRecyclerView() {
        rvRecentActivity.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        recentActivityAdapter = new RecentActivityAdapter(this, recentActivityLists);
        rvRecentActivity.setAdapter(recentActivityAdapter);
    }
    private void getLoadInCount() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + SelLoadCountsPHP)
                    .setTag(SelLoadCountsTag)
                    .setListener(this)
                    .setKeys(ConstantsNew.SelLoadCountsKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }


    }
    private void getRecentActivity() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + SelRecentActivityPHP)
                    .setTag(SelRecentActivityTag)
                    .setListener(this)
                    .setKeys(ConstantsNew.SelRecentActivityKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }


    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
    private void updateMasterdatanotification(String mdnId,String isPage) {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.UpdateMasterDataNotificationPHP)
                    .setTag(Constants.UpdateMasterDataNotificationTag)
                    .setListener(this)
                    .setKeys(Constants.UpdateMasterDataNotificationRequestKeys)
                    .setValues(new String[]{mdnId, getString(R.string.datakey)})
                    .setSupplementary(isPage)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    public class GridSpacingItemDecoration extends RecyclerView.ItemDecoration {

        private final int spanCount;
        private final int spacing;
        private final boolean includeEdge;

        public GridSpacingItemDecoration(int spanCount, int spacing, boolean includeEdge) {
            this.spanCount = spanCount;
            this.spacing = spacing;
            this.includeEdge = includeEdge;
        }

        @Override
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            int position = parent.getChildAdapterPosition(view);
            int column = position % spanCount;

            if (includeEdge) {
                outRect.left = spacing - column * spacing / spanCount;
                outRect.right = (column + 1) * spacing / spanCount;

                if (position < spanCount) {
                    outRect.top = spacing;
                }
                outRect.bottom = spacing;
            } else {
                outRect.left = column * spacing / spanCount;
                outRect.right = spacing - (column + 1) * spacing / spanCount;
                if (position >= spanCount) {
                    outRect.top = spacing;
                }
            }
        }
    }

}