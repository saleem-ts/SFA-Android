package com.product.sfa.inventory;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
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

import com.product.sfa.DataSynchronizing;
import com.product.sfa.ManualDownload;
import com.product.sfa.R;

import com.product.sfa.customer.NoTransactionReasonForSequenceoverride;
import com.product.sfa.customer.customeroperation.Dynamic.CustomerOperationDynamicActivity;
import com.product.sfa.inventory.Asset.AssetInventoryActivity;
import com.product.sfa.inventory.Asset.AssetLoadInHeaderActivity;
import com.product.sfa.inventory.VanToVanTransfer.VanToVanTransferActivity;
import com.product.sfa.inventory.coupons.CouponsNewActivity;
import com.product.sfa.inventory.inventoryreconfirmation.InventoryReconfirmationHeaderActivity;
import com.product.sfa.inventory.loadRequest.LoadRequestActivity;
import com.product.sfa.inventory.loadin.LoadInHomeActivity;
import com.product.sfa.inventory.loadout.LoadOutActivity;
import com.product.sfa.inventory.vanstock.VanStockActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;

import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerSequenceTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PHPMasterDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.UpdateMasterDataNotificationTag;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogPHP;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogRequestKeys;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogTag;
import static com.product.sfa.utils.volley.Constants.masterDataNotificationTag;
import static com.product.sfa.utils.volley.Constants.transferInHeaderTag;

public class InventoryDynamicActivity extends AppCompact implements   DynamicInventoryListener, CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack, ManualDownload.ManualDownloadComplete {

    CardView cvLoadIn,cvLoadOut,cvVanStock,cvLoadTransfer,cvLoadRequest,cvVantovan,cvInventoryReconfirmation;
    TextView tvActivityTitle;
    ImageView ivBack;
    RelativeLayout rl_title,rlBack;
    View albView;
    String pKeyGR = "0";
    String pKeyBR = "0";
    String pkeyVantovan = "0";
    String pKeyInVanToVan = "0";
    String mdnId = "";
    public ProgressBar progressBar;
    public ProgressBar progressBarLog;
    private static InventoryActivity activity;
    Animation fadeInAnimation;
    String manualandLogfileFlag = "N";
    String manualandUpdateFlag = "N";
    LanguageManager languageManager;

    RecyclerView rv_dynamic;
    RecyclerView.LayoutManager layoutManager;
    DynamicInventoryAdapter dynamicHomeAdaptor;
    private ArrayList<DynamicInventoryArrayList> dynamicArrayLists = new ArrayList<>();

    String cusShortName;
    String loh_Id,Status;


    public void setDynamicRv() {
        rv_dynamic = findViewById(R.id.rv_dynamic);
        layoutManager = new LinearLayoutManager(this,
                LinearLayoutManager.VERTICAL,
                false) {
//            @Override
//            public boolean checkLayoutParams(RecyclerView.LayoutParams lp) {
//                lp.height = (getHeight() / getSpanCount()) - 40;
//                lp.width = (getWidth() / getSpanCount()) - 30;
//                return true;
//            }
        };
        rv_dynamic.setHasFixedSize(true);
        rv_dynamic.setLayoutManager(layoutManager);
        dynamicHomeAdaptor = new DynamicInventoryAdapter(this, dynamicArrayLists);
        rv_dynamic.setAdapter(dynamicHomeAdaptor);
    }

    private void setInitData() {
        dynamicArrayLists.clear();
        //String[] name = {"Sales Invoice", "Good Return", "Bad Return", "Free Good", "Invoice Summary"};
        String[] name = {getResources().getString(R.string.load_in),getResources().getString(R.string.load_transfer),
                getResources().getString(R.string.Van_To_Van_Transfer), getResources().getString(R.string.inventory_Reconfirmation),
                getResources().getString(R.string.load_request),getResources().getString(R.string.load_out),getResources().getString(R.string.van_stock),
                getResources().getString(R.string.coupons),
                getResources().getString(R.string.Asset)};
//            dynamicArrayLists.get(0).setEnable(true);
//            dynamicArrayLists.get(0).setVisible(true);
        String[] id = {"1", "2", "3", "4","5","6","7","8","9"};
        String[] desc = {getResources().getString(R.string.load_in_des),
                getResources().getString(R.string.load_transfer_des),
                getResources().getString(R.string.Transfer_in_and_Transfer_out_Load_from_one_route_to_another),
                getResources().getString(R.string.Reconfirmation_des),
                getResources().getString(R.string.load_request_des),
                getResources().getString(R.string.load_out_des),
                getResources().getString(R.string.van_stock_des),
                getResources().getString(R.string.coupons_des),
                getResources().getString(R.string.Asset_desc),
        };
        int[] img = {R.drawable.loadin, R.drawable.transfer,R.drawable.loadout, R.drawable.irc, R.drawable.lr,
                R.drawable.loadout, R.drawable.vanstock, R.drawable.couponsss, R.drawable.asset
        };

        for (int i = 0; i < id.length; i++) {
            DynamicInventoryArrayList list = new DynamicInventoryArrayList();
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
        //cusData = CustomerTableAdapter.getSingleCustomerType(cusId);
        //  setButtonDisable();
//        String value ="";//(cusData.getRcs_MerchFeatures());
//
//        String[] mand = value.split("\\s*-\\s*");

        //dynamicArrayLists.get(4).setEnable(true);
        //dynamicArrayLists.get(4).setVisible(true);
        dynamicHomeAdaptor.updateList(filterByVisibility());



    }

    private ArrayList<DynamicInventoryArrayList> filterByVisibility() {
        ArrayList<DynamicInventoryArrayList> Alist = new ArrayList<>();
        for (int i = 0; i < dynamicArrayLists.size(); i++) {
            if (dynamicArrayLists.get(i).isVisible) {
                Alist.add(dynamicArrayLists.get(i));
            }
        }
        return Alist;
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
        setContentView(R.layout.activity_inventory_dynamic);
        getIntentValues();
        cast();
        setDynamicRv();
        listeners();
//        masterdatanotification();



    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("loh_Id")) {
            Status = getIntent().getStringExtra("Status");
            loh_Id = getIntent().getStringExtra("loh_Id");
        } else {
            //loh_Id="26486";
            //   throw new RuntimeException("No customerID has been send via intent");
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
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.masterDataNotificationTag,isPage);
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
        setInitData();
        initValuesToViews();


    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        cvLoadIn = findViewById(R.id.cv_load_in_inventory);
        cvLoadOut = findViewById(R.id.cv_load_out_inventory);
        cvVanStock = findViewById(R.id.cv_van_stock_inventory);
        cvLoadTransfer = findViewById(R.id.cv_load_transfer_inventory);
        cvLoadRequest = findViewById(R.id.cv_load_request_inventory);
        cvVantovan = findViewById(R.id.cv_van_to_van);
        cvInventoryReconfirmation = findViewById(R.id.cv_reconfirmation_inventory);
        rl_title = albView.findViewById(R.id.rl_title);
        progressBar = new ProgressBar(this);
        progressBarLog = new ProgressBar(this);
        fadeInAnimation= AnimationUtils.loadAnimation(this,R.anim.dim_and_restore);
        languageManager = new LanguageManager(this);
    }

    private void initValuesToViews() {
        String settings = LoginSharedPref.getRotInvtrans();

        tvActivityTitle.setText(getText(R.string.inventory));
        pKeyGR = LoadOutHeaderTableAdapter.getStatus();
        pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();
        pkeyVantovan = TransferOutHeaderTableAdapter.getSingleCheckStatus();
        pKeyInVanToVan = TransferInHeaderTableAdapter.getSingleCheckStatus();
        ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
        BadStockList = BadStockTableAdapter.getAllItems();
        ArrayList<StockDataModel> StockList = new ArrayList<>();
        //StockList = StockTableAdapter.getAllItems();
        StockList = StockTableAdapter.getAllItemstock();
        //cvVantovan.setAlpha(0.5f);
        //cvVantovan.setEnabled(false);
        if((Integer.parseInt(pKeyGR) > 0 && Integer.parseInt(pKeyBR) > 0)) {
//            cvLoadOut.setAlpha(0.5f);
//            cvLoadOut.setEnabled(false);
//            cvLoadIn.setAlpha(0.5f);
//            cvLoadIn.setEnabled(false);
//            cvLoadTransfer.setAlpha(0.5f);
//            cvLoadTransfer.setEnabled(false);
//            cvLoadRequest.setAlpha(0.5f);
//            cvLoadRequest.setEnabled(false);
//            cvVanStock.setAlpha(0.5f);
//            cvVanStock.setEnabled(false);
//            cvVantovan.setAlpha(0.5f);
//            cvVantovan.setEnabled(false);
//            cvInventoryReconfirmation.setAlpha(0.5f);
//            cvInventoryReconfirmation.setEnabled(false);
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
            dynamicArrayLists.get(6).setEnable(false);
            dynamicArrayLists.get(6).setVisible(true);
            //dynamicArrayLists.get(7).setEnable(false);
            //dynamicArrayLists.get(7).setVisible(true);

//            if(LoginSharedPref.getRot_EnableCoupon().equals("Y"))
            if(settings.contains("CC") || settings.contains("CR"))
            {
                dynamicArrayLists.get(7).setEnable(true);
                dynamicArrayLists.get(7).setVisible(true);
            }
            else
            {
                dynamicArrayLists.get(7).setVisible(false);
                dynamicArrayLists.get(7).setEnable(false);
            }
//            if(LoginSharedPref.getRotIsassetmanagement().equals("N"))
            if(settings.contains("AST"))
            {
                dynamicArrayLists.get(8).setEnable(true);
                dynamicArrayLists.get(8).setVisible(true);
            }
            else
            {
                dynamicArrayLists.get(8).setVisible(false);
                dynamicArrayLists.get(8).setEnable(false);
            }
//            if(LoginSharedPref.getrot_IsInventory().equals("Y"))
//            {
//                dynamicArrayLists.get(3).setEnable(true);
//                dynamicArrayLists.get(3).setVisible(true);
//            }
//            else
//            {
//                dynamicArrayLists.get(3).setVisible(false);
//                dynamicArrayLists.get(3).setEnable(false);
//            }

        }
        else if((Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0 )){
            if(BadStockList.size()<=0 && StockList.size()<=0){
//                cvLoadOut.setAlpha(0.5f);
//                cvLoadOut.setEnabled(false);
//                cvLoadIn.setAlpha(0.5f);
//                cvLoadIn.setEnabled(false);
//                cvLoadTransfer.setAlpha(0.5f);
//                cvLoadTransfer.setEnabled(false);
//                cvLoadRequest.setAlpha(0.5f);
//                cvLoadRequest.setEnabled(false);
//                cvVanStock.setAlpha(0.5f);
//                cvVanStock.setEnabled(false);
//                cvVantovan.setAlpha(0.5f);
//                cvVantovan.setEnabled(false);
//                cvInventoryReconfirmation.setAlpha(0.5f);
//                cvInventoryReconfirmation.setEnabled(false);

                dynamicArrayLists.get(0).setEnable(false);
                dynamicArrayLists.get(0).setVisible(true);
//                dynamicArrayLists.get(1).setEnable(false);
//                dynamicArrayLists.get(1).setVisible(true);
//                dynamicArrayLists.get(2).setEnable(false);
//                dynamicArrayLists.get(2).setVisible(true);
//                dynamicArrayLists.get(3).setEnable(false);
//                dynamicArrayLists.get(3).setVisible(true);
//                dynamicArrayLists.get(4).setEnable(false);
//                dynamicArrayLists.get(4).setVisible(true);
                dynamicArrayLists.get(5).setEnable(false);
                dynamicArrayLists.get(5).setVisible(true);
                dynamicArrayLists.get(6).setEnable(false);
                dynamicArrayLists.get(6).setVisible(true);
                //dynamicArrayLists.get(7).setEnable(false);
                //dynamicArrayLists.get(7).setVisible(true);
//                if(LoginSharedPref.getIsLoadTransafer().equals("Y"))
                if(settings.contains("LT"))
                { //inventory reconfirmation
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

//                if(LoginSharedPref.getEnableVantovan().equals("Y"))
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

//                if(LoginSharedPref.getrot_IsInventory().equals("Y"))
                if(settings.contains("IV"))
                { //inventory reconfirmation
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

//                if(LoginSharedPref.getIsLoadReq().equals("Y"))
                    if(settings.contains("LR"))
                {
                    if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                        //cvLoadRequest.setAlpha(0.5f);
                        //cvLoadRequest.setEnabled(false);
                        dynamicArrayLists.get(4).setEnable(false);
                        dynamicArrayLists.get(4).setVisible(true);
                    }else {
                        //cvLoadRequest.setAlpha(1.f);
                        //cvLoadRequest.setEnabled(true);
                        dynamicArrayLists.get(4).setEnable(true);
                        dynamicArrayLists.get(4).setVisible(true);
                    }
                }
                else
                {
                    //cvLoadRequest.setAlpha(0.5f);
                    //cvLoadRequest.setEnabled(false);
                    dynamicArrayLists.get(4).setEnable(false);
                    dynamicArrayLists.get(4).setVisible(false);
                }
//                if(LoginSharedPref.getRot_EnableCoupon().equals("Y"))
                if(settings.contains("CC") || settings.contains("CR"))

                {
                    dynamicArrayLists.get(7).setEnable(true);
                    dynamicArrayLists.get(7).setVisible(true);
                }
                else
                {

                    dynamicArrayLists.get(7).setVisible(false);
                    dynamicArrayLists.get(7).setEnable(false);
                }
//                if(LoginSharedPref.getRotIsassetmanagement().equals("N"))
                if(settings.contains("AST"))

                {
                    dynamicArrayLists.get(8).setEnable(true);
                    dynamicArrayLists.get(8).setVisible(true);
                }
                else
                {
                    dynamicArrayLists.get(8).setVisible(false);
                    dynamicArrayLists.get(8).setEnable(false);
                }
            }
            else {
//                cvLoadIn.setAlpha(0.5f);
//                cvLoadIn.setEnabled(false);
//                cvLoadTransfer.setAlpha(0.5f);
//                cvLoadTransfer.setEnabled(false);
//                cvLoadRequest.setAlpha(0.5f);
//                cvLoadRequest.setEnabled(false);
//                cvVanStock.setAlpha(0.5f);
//                cvVanStock.setEnabled(false);
//                cvVantovan.setAlpha(0.5f);
//                cvVantovan.setEnabled(false);
//                cvInventoryReconfirmation.setAlpha(0.5f);
//                cvInventoryReconfirmation.setEnabled(false);
                dynamicArrayLists.get(0).setEnable(false);
                dynamicArrayLists.get(0).setVisible(true);
//                dynamicArrayLists.get(1).setEnable(false);
//                dynamicArrayLists.get(1).setVisible(true);
                dynamicArrayLists.get(2).setEnable(false);
                dynamicArrayLists.get(2).setVisible(true);
                dynamicArrayLists.get(3).setEnable(false);
                dynamicArrayLists.get(3).setVisible(true);
                dynamicArrayLists.get(4).setEnable(false);
                dynamicArrayLists.get(4).setVisible(true);
                dynamicArrayLists.get(6).setEnable(false);
                dynamicArrayLists.get(6).setVisible(true);
                //dynamicArrayLists.get(7).setEnable(false);
                //dynamicArrayLists.get(7).setVisible(true);
//                if(LoginSharedPref.getRot_EnableCoupon().equals("Y"))
                if(settings.contains("CC") || settings.contains("CR"))

                {
                    dynamicArrayLists.get(7).setEnable(true);
                    dynamicArrayLists.get(7).setVisible(true);
                }
                else
                {

                    dynamicArrayLists.get(7).setVisible(false);
                    dynamicArrayLists.get(7).setEnable(false);
                }

//                if(LoginSharedPref.getRotIsassetmanagement().equals("Y"))
                if(settings.contains("AST"))
                {
                    dynamicArrayLists.get(8).setEnable(true);
                    dynamicArrayLists.get(8).setVisible(true);
                }
                else
                {
                    dynamicArrayLists.get(8).setVisible(false);
                    dynamicArrayLists.get(8).setEnable(false);
                }
//                if(LoginSharedPref.getrot_IsInventory().equals("Y"))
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
//            cvLoadOut.setAlpha(0.5f);
//            cvLoadOut.setEnabled(false);
            dynamicArrayLists.get(5).setEnable(false);
            dynamicArrayLists.get(1).setEnable(false);
            //dynamicArrayLists.get(5).setVisible(false);
//
//            if(LoginSharedPref.getIsLoadTransafer().equals("Y"))
//            {
//                if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
//                    //cvLoadTransfer.setAlpha(0.5f);
//                    //cvLoadTransfer.setEnabled(false);
//                    dynamicArrayLists.get(1).setEnable(false);
//                    dynamicArrayLists.get(1).setVisible(true);
//                }else {
////                    cvLoadTransfer.setAlpha(1.f);
////                    cvLoadTransfer.setEnabled(true);
//                    dynamicArrayLists.get(1).setEnable(true);
//                    dynamicArrayLists.get(1).setVisible(true);
//                }
//            }
//            else
//            {
////                cvLoadTransfer.setAlpha(0.5f);
////                cvLoadTransfer.setEnabled(false);
//                dynamicArrayLists.get(1).setEnable(false);
//                dynamicArrayLists.get(1).setVisible(false);
//            }

//            if(LoginSharedPref.getIsLoadReq().equals("Y"))
            if(settings.contains("LR"))

            {
                if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    //cvLoadRequest.setAlpha(0.5f);
                    //cvLoadRequest.setEnabled(false);
                    dynamicArrayLists.get(4).setEnable(false);
                    dynamicArrayLists.get(4).setVisible(true);
                }else {
                    //cvLoadRequest.setAlpha(1.f);
                    //cvLoadRequest.setEnabled(true);
                    dynamicArrayLists.get(4).setEnable(true);
                    dynamicArrayLists.get(4).setVisible(true);
                }
            }
            else
            {
                //cvLoadRequest.setAlpha(0.5f);
                //cvLoadRequest.setEnabled(false);
                dynamicArrayLists.get(4).setEnable(false);
                dynamicArrayLists.get(4).setVisible(false);
            }

//            if(LoginSharedPref.getEnableVantovan().equals("Y"))
                if(settings.contains("VT"))

                {
                //cvVantovan.setAlpha(1.f);
                //cvVantovan.setEnabled(true);
                //cvVantovan.setVisibility(View.VISIBLE);
                dynamicArrayLists.get(2).setEnable(true);
                dynamicArrayLists.get(2).setVisible(true);

            }
            else
            {
//                cvVantovan.setAlpha(0.5f);
//                cvVantovan.setEnabled(false);
//                cvVantovan.setVisibility(View.GONE);
                dynamicArrayLists.get(2).setEnable(false);
                dynamicArrayLists.get(2).setVisible(false);
            }
//            if(LoginSharedPref.getRot_EnableCoupon().equals("Y"))
            if(settings.contains("CC") || settings.contains("CR"))

            {
                dynamicArrayLists.get(7).setEnable(true);
                dynamicArrayLists.get(7).setVisible(true);
            }
            else
            {

                dynamicArrayLists.get(7).setVisible(false);
                dynamicArrayLists.get(7).setEnable(false);

            }

//            if(LoginSharedPref.getRotIsassetmanagement().equals("Y"))
            if(settings.contains("AST"))
            {
                dynamicArrayLists.get(8).setEnable(true);
                dynamicArrayLists.get(8).setVisible(true);
            }
            else
            {
                dynamicArrayLists.get(8).setVisible(false);
                dynamicArrayLists.get(8).setEnable(false);
            }
//            if(LoginSharedPref.getrot_IsInventory().equals("Y"))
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
//            if(LoginSharedPref.getIsLoadTransafer().equals("Y"))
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
//            if(LoginSharedPref.getrot_IsLoadIn().equals("Y"))
            if(settings.contains("LI"))
            {
                if ((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
//                cvLoadIn.setAlpha(0.5f);
//                cvLoadIn.setEnabled(false);
//                cvLoadOut.setAlpha(0.5f);
//                cvLoadOut.setEnabled(false);
//                cvInventoryReconfirmation.setAlpha(0.5f);
//                cvInventoryReconfirmation.setEnabled(false);

                    dynamicArrayLists.get(0).setEnable(false);
                    dynamicArrayLists.get(0).setVisible(true);
//                dynamicArrayLists.get(5).setEnable(false);
//                dynamicArrayLists.get(5).setVisible(true);
//                dynamicArrayLists.get(3).setEnable(false);
//                dynamicArrayLists.get(3).setVisible(true);
                } else {
//                cvLoadIn.setAlpha(1.f);
//                cvLoadIn.setEnabled(true);
//                cvLoadOut.setAlpha(1.f);
//                cvLoadOut.setEnabled(true);
//                cvInventoryReconfirmation.setAlpha(1.f);
//                cvInventoryReconfirmation.setEnabled(true);
                    dynamicArrayLists.get(0).setEnable(true);
                    dynamicArrayLists.get(0).setVisible(true);
//                dynamicArrayLists.get(5).setEnable(true);
//                dynamicArrayLists.get(5).setVisible(true);
//                dynamicArrayLists.get(3).setEnable(true);
//                dynamicArrayLists.get(3).setVisible(true);
                }
            }
//            if(LoginSharedPref.getrot_IsLoadOut().equals("Y"))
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
//            if(LoginSharedPref.getrot_IsInventory().equals("Y"))
            if(settings.contains("IV"))
            {
//                if ((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    dynamicArrayLists.get(3).setEnable(false);
                    dynamicArrayLists.get(3).setVisible(false);
                } else {
                    dynamicArrayLists.get(3).setEnable(true);
                    dynamicArrayLists.get(3).setVisible(true);
                }


//            if(LoginSharedPref.getIsLoadTransafer().equals("Y"))
            if(settings.contains("LT"))

            {
                if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    //cvLoadTransfer.setAlpha(0.5f);
                    //cvLoadTransfer.setEnabled(false);
                    dynamicArrayLists.get(1).setEnable(false);
                    dynamicArrayLists.get(1).setVisible(true);
                }else {
//                    cvLoadTransfer.setAlpha(1.f);
//                    cvLoadTransfer.setEnabled(true);
                    dynamicArrayLists.get(1).setEnable(true);
                    dynamicArrayLists.get(1).setVisible(true);
                }
            }
            else
            {
                //cvLoadTransfer.setAlpha(0.5f);
                //cvLoadTransfer.setEnabled(false);
                dynamicArrayLists.get(1).setEnable(false);
                dynamicArrayLists.get(1).setVisible(false);
            }

//            if(LoginSharedPref.getIsLoadReq().equals("Y"))
            if(settings.contains("LR"))

            {
                if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    //cvLoadRequest.setAlpha(0.5f);
                    //cvLoadRequest.setEnabled(false);
                    dynamicArrayLists.get(4).setEnable(false);
                    dynamicArrayLists.get(4).setVisible(true);
                }else {
                    //cvLoadRequest.setAlpha(1.f);
                    //cvLoadRequest.setEnabled(true);
                    dynamicArrayLists.get(4).setEnable(true);
                    dynamicArrayLists.get(4).setVisible(true);
                }
            }
            else
            {
                //cvLoadRequest.setAlpha(0.5f);
                //cvLoadRequest.setEnabled(false);
                dynamicArrayLists.get(4).setEnable(false);
                dynamicArrayLists.get(4).setVisible(false);
            }
//if(LoginSharedPref.getRotIsassetmanagement().equals("N"))
            if(settings.contains("AST"))

            {
//                if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    //cvLoadRequest.setAlpha(0.5f);
                    //cvLoadRequest.setEnabled(false);
                    dynamicArrayLists.get(8).setEnable(false);
                    dynamicArrayLists.get(8).setVisible(true);
                }else {
                    //cvLoadRequest.setAlpha(1.f);
                    //cvLoadRequest.setEnabled(true);
                    dynamicArrayLists.get(8).setEnable(true);
                    dynamicArrayLists.get(8).setVisible(true);
                }


//            if(LoginSharedPref.getEnableVantovan().equals("Y"))
            if(settings.contains("VT"))

            {
                //cvVantovan.setAlpha(1.f);
                //cvVantovan.setEnabled(true);
                dynamicArrayLists.get(2).setEnable(true);
                dynamicArrayLists.get(2).setVisible(true);
            }
            else
            {
                //cvVantovan.setAlpha(0.5f);
                //cvVantovan.setEnabled(false);
                dynamicArrayLists.get(2).setEnable(false);
                dynamicArrayLists.get(2).setVisible(false);
            }

//            if((Integer.parseInt(pkeyVantovan)) > 0) {
//                cvVanStock.setAlpha(0.5f);
//                cvVanStock.setEnabled(false);
//            }else {
               // cvVanStock.setAlpha(1.f);
               // cvVanStock.setEnabled(true);
            dynamicArrayLists.get(6).setEnable(true);
            dynamicArrayLists.get(6).setVisible(true);

//            if(LoginSharedPref.getRot_EnableCoupon().equals("Y"))
            if(settings.contains("CC") || settings.contains("CR"))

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
//            if(LoginSharedPref.getRotIsassetmanagement().equals("N"))
            if(settings.contains("AST"))

            {
                if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {

                    dynamicArrayLists.get(8).setEnable(false);
                    dynamicArrayLists.get(8).setVisible(true);
                }else {

                    dynamicArrayLists.get(8).setEnable(true);
                    dynamicArrayLists.get(8).setVisible(true);
                }
            }
            else
            {

                dynamicArrayLists.get(8).setVisible(false);
                dynamicArrayLists.get(8).setEnable(false);
            }
//            if(LoginSharedPref.getrot_IsInventory().equals("N"))
            if(settings.contains("IV"))
            {dynamicArrayLists.get(3).setEnable(true);
                dynamicArrayLists.get(3).setVisible(true);


                }else {

                dynamicArrayLists.get(3).setEnable(false);
                dynamicArrayLists.get(3).setVisible(false);
                }
//            }
        }
        if((Integer.parseInt(pKeyInVanToVan)) > 0) {
//            cvLoadOut.setAlpha(0.5f);
//            cvLoadOut.setEnabled(false);
//            cvLoadIn.setAlpha(0.5f);
//            cvLoadIn.setEnabled(false);
//            cvLoadTransfer.setAlpha(0.5f);
//            cvLoadTransfer.setEnabled(false);
//            cvLoadRequest.setAlpha(0.5f);
//            cvLoadRequest.setEnabled(false);
//            cvInventoryReconfirmation.setAlpha(0.5f);
//            cvInventoryReconfirmation.setEnabled(false);
//            cvVanStock.setAlpha(1.f);
//            cvVanStock.setEnabled(true);
//            cvVantovan.setAlpha(1.f);
//            cvVantovan.setEnabled(true);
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
            dynamicArrayLists.get(6).setEnable(true);
            dynamicArrayLists.get(6).setVisible(true);
            //dynamicArrayLists.get(7).setEnable(false);
            //dynamicArrayLists.get(7).setVisible(true);
//            if(LoginSharedPref.getRot_EnableCoupon().equals("Y"))
            if(settings.contains("CC") || settings.contains("CR"))

            {
                dynamicArrayLists.get(7).setEnable(true);
                dynamicArrayLists.get(7).setVisible(true);
            }
            else
            {

                dynamicArrayLists.get(7).setVisible(false);
                dynamicArrayLists.get(7).setEnable(false);
            }
//            if(LoginSharedPref.getRotIsassetmanagement().equals("Y"))
            if(settings.contains("AST"))
            {
                dynamicArrayLists.get(8).setEnable(true);
                dynamicArrayLists.get(8).setVisible(true);
            }
            else
            {
                dynamicArrayLists.get(8).setVisible(false);
                dynamicArrayLists.get(8).setEnable(false);
            }
        }

        if((Integer.parseInt(pkeyVantovan)) > 0) {
//            cvLoadOut.setAlpha(0.5f);
//            cvLoadOut.setEnabled(false);
//            cvLoadIn.setAlpha(0.5f);
//            cvLoadIn.setEnabled(false);
//            cvLoadTransfer.setAlpha(0.5f);
//            cvLoadTransfer.setEnabled(false);
//            cvLoadRequest.setAlpha(0.5f);
//            cvLoadRequest.setEnabled(false);
//            cvVanStock.setAlpha(1.f);
//            cvVanStock.setEnabled(true);
//            cvVantovan.setAlpha(1.f);
//            cvVantovan.setEnabled(true);
//            cvInventoryReconfirmation.setAlpha(0.5f);
//            cvInventoryReconfirmation.setEnabled(false);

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
            dynamicArrayLists.get(6).setEnable(true);
            dynamicArrayLists.get(6).setVisible(true);
            //dynamicArrayLists.get(7).setEnable(false);
            //dynamicArrayLists.get(7).setVisible(true);

//            if(LoginSharedPref.getRot_EnableCoupon().equals("Y"))
            if(settings.contains("CC") || settings.contains("CR"))

            {
                  dynamicArrayLists.get(7).setEnable(true);
                    dynamicArrayLists.get(7).setVisible(true);
            }
            else
            {

                dynamicArrayLists.get(7).setVisible(false);
                dynamicArrayLists.get(7).setEnable(false);
            }
//            if(LoginSharedPref.getRotIsassetmanagement().equals("Y"))
            if(settings.contains("AST"))
            {
                dynamicArrayLists.get(8).setEnable(true);
                dynamicArrayLists.get(8).setVisible(true);
            }
            else
            {
                dynamicArrayLists.get(8).setVisible(false);
                dynamicArrayLists.get(8).setEnable(false);
            }
//            if(LoginSharedPref.getrot_IsInventory().equals("Y"))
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
    private void listeners(){

        rlBack.setOnClickListener(view -> {
            finish();
        });

        /*
        cvLoadIn.setOnClickListener(v -> {
            cvLoadIn.startAnimation(fadeInAnimation);
            String isItemExits = RouteItemsTableAdapter.isItemExits();
            if(isItemExits.equals("1")) {
                registerReceiver(broadcast_reciever, new IntentFilter("loadIn"));
                ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
                onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
                if (onGoingTransaction_list.size() > 0) {
                    new CustomAlertDialog.Builder()
                            .with(this)
                            .setTitle(getResources().getString(R.string.alert))
                            .setDescription(CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress))
                            .setPositiveButtonText(getResources().getString(R.string.ok))
                            .setTag("")
                            .setListener(this)
                            .isCancelable(false)
                            .show();
                } else {

//                Bundle bundle = new Bundle();
//                bundle.putString("pageType", Variables.LOAD_IN);
//                EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
//                //FragmentManager fragmentManager = ((FragmentActivity) cContext).getSupportFragmentManager();
//                // FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
//                employeeDialog.setArguments(bundle);
//                employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                    if (status.isConnected() != null) {
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryDynamicActivity.this, "loadIn", InventoryDynamicActivity.activity);
                        dataSynchronizing.callAllOfflineData();
                    } else {
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                    }
                }
            }else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.There_is_no_data_in_items_master_Please_download_item_master_again),
                        getResources().getString(R.string.ok), "", "", null);
            }


        });

        cvLoadOut.setOnClickListener(v -> {
            cvLoadOut.startAnimation(fadeInAnimation);
            registerReceiver(broadcast_reciever, new IntentFilter("loadOut"));
            ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
            onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
            if (onGoingTransaction_list.size() > 0) {
                new CustomAlertDialog.Builder()
                        .with(this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress))
                        .setPositiveButtonText(getResources().getString(R.string.ok))
                        .setTag("")
                        .setListener(this)
                        .isCancelable(false)
                        .show();
            }else {
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryDynamicActivity.this, "loadOut",InventoryDynamicActivity.activity);
                    dataSynchronizing.callAllOfflineData();
                } else {
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                }


//                    Bundle bundle = new Bundle();
//                    bundle.putString("pageType", Variables.LOAD_OUT);
//                    EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
//                    //FragmentManager fragmentManager = ((FragmentActivity) cContext).getSupportFragmentManager();
//                    // FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
//                    employeeDialog.setArguments(bundle);
//                    employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");

//                Intent intent = new Intent(InventoryActivity.this, LoadOutActivity.class);
//                intent.putExtra("isPage", "inventoryLoadOut");
//                startActivity(intent);
            }
        });
        cvVanStock.setOnClickListener(view -> {
            cvVanStock.startAnimation(fadeInAnimation);
       //     callTransferInHeaderPhp(Variables.VAN_STOCK);
            Intent intent = new Intent(InventoryDynamicActivity.this, VanStockActivity.class);
            startActivity(intent);
        });
        cvLoadTransfer.setOnClickListener(view -> {
            cvLoadTransfer.startAnimation(fadeInAnimation);
            registerReceiver(broadcast_reciever, new IntentFilter("loadTransfer"));
//            Intent intent = new Intent(InventoryActivity.this, LoadOutActivity.class);
//            intent.putExtra("isPage", "inventoryLoadTransfer");
//            startActivity(intent);
            ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
            onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
            if (onGoingTransaction_list.size() > 0) {
                new CustomAlertDialog.Builder()
                        .with(this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress))
                        .setPositiveButtonText(getResources().getString(R.string.ok))
                        .setTag("")
                        .setListener(this)
                        .isCancelable(false)
                        .show();
            }else {

                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryDynamicActivity.this, "loadTransfer",InventoryDynamicActivity.activity);
                    dataSynchronizing.callAllOfflineData();
                } else {
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                }
//                Bundle bundle = new Bundle();
//                bundle.putString("pageType", Variables.LOAD_TRANSFER);
//                EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
//                //FragmentManager fragmentManager = ((FragmentActivity) cContext).getSupportFragmentManager();
//                // FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
//                employeeDialog.setArguments(bundle);
//                employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");

//                Intent intent = new Intent(InventoryActivity.this, LoadOutActivity.class);
//                intent.putExtra("isPage", "inventoryLoadOut");
//                startActivity(intent);
            }


        });
        cvLoadRequest.setOnClickListener(view -> {
            cvLoadRequest.startAnimation(fadeInAnimation);
            registerReceiver(broadcast_reciever, new IntentFilter("loadRequest"));
            ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
            onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
            if (onGoingTransaction_list.size() > 0) {
                new CustomAlertDialog.Builder()
                        .with(this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress))
                        .setPositiveButtonText(getResources().getString(R.string.ok))
                        .setTag("")
                        .setListener(this)
                        .isCancelable(false)
                        .show();
            }else {
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryDynamicActivity.this, "loadRequest",InventoryDynamicActivity.activity);
                    dataSynchronizing.callAllOfflineData();
                } else {
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                }
            }
//            Intent intent = new Intent(InventoryActivity.this, LoadRequestActivity.class);
//            startActivity(intent);
        });

        cvVantovan.setOnClickListener(view -> {
            cvVantovan.startAnimation(fadeInAnimation);
            ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
            onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
            if (onGoingTransaction_list.size() > 0) {
                new CustomAlertDialog.Builder()
                        .with(this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress))
                        .setPositiveButtonText(getResources().getString(R.string.ok))
                        .setTag("")
                        .setListener(this)
                        .isCancelable(false)
                        .show();
            }else {
                Intent intent = new Intent(InventoryDynamicActivity.this, VanToVanTransferActivity.class);
                startActivity(intent);
            }
        });
        cvInventoryReconfirmation.setOnClickListener(view -> {
            cvInventoryReconfirmation.startAnimation(fadeInAnimation);
            registerReceiver(broadcast_reciever, new IntentFilter("inventoryReconfirmation"));
            ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
            onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
            if (onGoingTransaction_list.size() > 0) {
                new CustomAlertDialog.Builder()
                        .with(this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress))
                        .setPositiveButtonText(getResources().getString(R.string.ok))
                        .setTag("")
                        .setListener(this)
                        .isCancelable(false)
                        .show();
            }else {

                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryDynamicActivity.this, "inventoryReconfirmation",InventoryDynamicActivity.activity);
                    dataSynchronizing.callAllOfflineData();
                } else {
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                }
            }


        });

         */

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


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if(String.valueOf(tag).equals("manualDownload")){
            for (int i = 0; i < Variables.getManualDownloadDataTags().length; i++) {
                PHPMasterDataTableAdapter.updateTagOfMasterTable(Variables.getManualDownloadDataTags()[i], "N");
            }
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                ManualDownload manual = new ManualDownload(InventoryDynamicActivity.this, String.valueOf(supplementaryValues),InventoryDynamicActivity.activity);
                manual.checkThenInsertMasterPHPTagsToDB();


            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }

        }
//      else if(String.valueOf(tag).equals(Constants.UpdateMasterDataNotificationTag)){
//        updateMasterdatanotification(String.valueOf(supplementaryValues));
//      }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {

            try {
                String action = intent.getAction();
                if (action.equals("loadOut")) {
                    unregisterReceiver(broadcast_reciever);
                    if(LoginSharedPref.getEnableVantovan().equals("Y"))
                    {
                        callTransferInHeaderPhp(Variables.LOAD_OUT);
                    }else{
                           masterdatanotification(Variables.LOAD_OUT);
                    }



                }
                if (action.equals("loadIn")) {
                    unregisterReceiver(broadcast_reciever);
                    if(LoginSharedPref.getEnableVantovan().equals("Y")){
                        callTransferInHeaderPhp(Variables.LOAD_IN);
                    }else{
                        masterdatanotification(Variables.LOAD_IN);
                    }




                }
                if (action.equals("loadTransfer")) {
                    unregisterReceiver(broadcast_reciever);
                    if(LoginSharedPref.getEnableVantovan().equals("Y")){
                        callTransferInHeaderPhp(Variables.LOAD_TRANSFER);
                    }else{
                        masterdatanotification(Variables.LOAD_TRANSFER);
                    }



                }
                if (action.equals("inventoryReconfirmation")) {
                    unregisterReceiver(broadcast_reciever);
                    if(LoginSharedPref.getEnableVantovan().equals("Y")){
                        callTransferInHeaderPhp(Variables.INVENTORY_RECONFIRMATION);
                    }else{
                        masterdatanotification(Variables.INVENTORY_RECONFIRMATION);
                    }



                }

                if (action.equals("loadRequest")) {
                    unregisterReceiver(broadcast_reciever);

                    if(LoginSharedPref.getEnableVantovan().equals("Y")){
                        callTransferInHeaderPhp(Variables.LOAD_REQUEST);
                    }else{
                        masterdatanotification(Variables.LOAD_REQUEST);
                    }
                }
                if (action.equals("vantovan")) {
                    unregisterReceiver(broadcast_reciever);

                    if(LoginSharedPref.getEnableVantovan().equals("Y")){
                        callTransferInHeaderPhp(Variables.VANTOVAN);
                    }else{
                        masterdatanotification(Variables.VANTOVAN);
                    }
                }
            }
            catch (Exception ex)
            {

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
            //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
            //        getResources().getString(R.string.ok), "", "");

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
        if (tag == masterDataNotificationTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                progressBar.dismiss();
                if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LR"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                        {
                        Intent intent = new Intent(InventoryDynamicActivity.this, LoadRequestActivity.class);
                        startActivity(intent);
                       }
                }
              else if(String.valueOf(supplementary).equals(Variables.LOAD_IN)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LI"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicActivity.this, LoadInHomeActivity.class);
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
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicActivity.this, LoadOutActivity.class);
                        intent.putExtra("isPage", "inventoryLoadTransfer");
                        startActivity(intent);

                    }
                }
              else if(String.valueOf(supplementary).equals(Variables.LOAD_OUT)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LO"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicActivity.this, LoadOutActivity.class);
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
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicActivity.this, InventoryReconfirmationHeaderActivity.class);
//                    intent.putExtra("empID", "");
//                    intent.putExtra("isPage", "inventoryLoadOut");
                        startActivity(intent);
                    }
                }
               else if(String.valueOf(supplementary).equals(Variables.VANTOVAN)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("VTV"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicActivity.this, VanToVanTransferActivity.class);
//                    intent.putExtra("empID", "");
//                    intent.putExtra("isPage", "inventoryLoadOut");
                        startActivity(intent);
                    }
                }
               else {
                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("CP"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
//                        Intent intent = new Intent(InventoryDynamicActivity.this, CouponsActivity.class);
                        Intent intent = new Intent(InventoryDynamicActivity.this, CouponsNewActivity.class);
//                    intent.putExtra("empID", "");
//                    intent.putExtra("isPage", "inventoryLoadOut");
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
                            EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                            employeeDialog.setArguments(bundle);
                            employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                        }
                        else
                        {
                            Intent intent = new Intent(InventoryDynamicActivity.this, LoadRequestActivity.class);
                            startActivity(intent);
                        }
                    }
                    else if(String.valueOf(supplementary).equals(Variables.LOAD_IN)) {

                        if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LI"))
                        {
                            Bundle bundle = new Bundle();
                            bundle.putString("pageType", String.valueOf(supplementary));
                            EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                            employeeDialog.setArguments(bundle);
                            employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                        }
                        else
                        {
                            Intent intent = new Intent(InventoryDynamicActivity.this, LoadInHomeActivity.class);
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
                            EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                            employeeDialog.setArguments(bundle);
                            employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                        }
                        else
                        {
                            Intent intent = new Intent(InventoryDynamicActivity.this, LoadOutActivity.class);
                            intent.putExtra("isPage", "inventoryLoadTransfer");
                            startActivity(intent);

                        }
                    }
                    else if(String.valueOf(supplementary).equals(Variables.LOAD_OUT)) {

                        if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LO"))
                        {
                            Bundle bundle = new Bundle();
                            bundle.putString("pageType", String.valueOf(supplementary));
                            EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                            employeeDialog.setArguments(bundle);
                            employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                        }
                        else
                        {
                            Intent intent = new Intent(InventoryDynamicActivity.this, LoadOutActivity.class);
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
                            EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                            employeeDialog.setArguments(bundle);
                            employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                        }
                        else
                        {
                            Intent intent = new Intent(InventoryDynamicActivity.this, InventoryReconfirmationHeaderActivity.class);
//                    intent.putExtra("empID", "");
//                    intent.putExtra("isPage", "inventoryLoadOut");
                            startActivity(intent);
                        }
                    }
                    else if(String.valueOf(supplementary).equals(Variables.VANTOVAN)) {

                        if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("VTV"))
                        {
                            Bundle bundle = new Bundle();
                            bundle.putString("pageType", String.valueOf(supplementary));
                            EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                            employeeDialog.setArguments(bundle);
                            employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                        }
                        else
                        {
                            Intent intent = new Intent(InventoryDynamicActivity.this, VanToVanTransferActivity.class);
//                    intent.putExtra("empID", "");
//                    intent.putExtra("isPage", "inventoryLoadOut");
                            startActivity(intent);
                        }
                    }
                    else {
                        if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("CP"))
                        {
                            Bundle bundle = new Bundle();
                            bundle.putString("pageType", String.valueOf(supplementary));
                            EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                            employeeDialog.setArguments(bundle);
                            employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                        }
                        else
                        {
//                            Intent intent = new Intent(InventoryDynamicActivity.this, CouponsActivity.class);
                            Intent intent = new Intent(InventoryDynamicActivity.this, CouponsNewActivity.class);

//                    intent.putExtra("empID", "");
//                    intent.putExtra("isPage", "inventoryLoadOut");
                            startActivity(intent);
                        }
                    }

//                        showAlertDialog(res[0][6], res[0][17],
//                                "OK", "", "login");
//                        Bundle bundle = new Bundle();
//                        bundle.putString("pageType", Variables.LOAD_IN);
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
//                        employeeDialog.setArguments(bundle);
//                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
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
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicActivity.this, LoadRequestActivity.class);
                        startActivity(intent);
                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.LOAD_IN)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LI"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicActivity.this, LoadInHomeActivity.class);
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
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicActivity.this, LoadOutActivity.class);
                        intent.putExtra("isPage", "inventoryLoadTransfer");
                        startActivity(intent);

                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.LOAD_OUT)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LO"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicActivity.this, LoadOutActivity.class);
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
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicActivity.this, InventoryReconfirmationHeaderActivity.class);
//                    intent.putExtra("empID", "");
//                    intent.putExtra("isPage", "inventoryLoadOut");
                        startActivity(intent);
                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.VANTOVAN)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("VTV"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicActivity.this, VanToVanTransferActivity.class);
//                    intent.putExtra("empID", "");
//                    intent.putExtra("isPage", "inventoryLoadOut");
                        startActivity(intent);
                    }
                }
                else {
                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("CP"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
//                        Intent intent = new Intent(InventoryDynamicActivity.this, CouponsActivity.class);
                        Intent intent = new Intent(InventoryDynamicActivity.this, CouponsNewActivity.class);

//                    intent.putExtra("empID", "");
//                    intent.putExtra("isPage", "inventoryLoadOut");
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
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicActivity.this, LoadRequestActivity.class);
                        startActivity(intent);
                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.LOAD_IN)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LI"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicActivity.this, LoadInHomeActivity.class);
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
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicActivity.this, LoadOutActivity.class);
                        intent.putExtra("isPage", "inventoryLoadTransfer");
                        startActivity(intent);

                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.LOAD_OUT)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LO"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicActivity.this, LoadOutActivity.class);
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
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicActivity.this, InventoryReconfirmationHeaderActivity.class);
//                    intent.putExtra("empID", "");
//                    intent.putExtra("isPage", "inventoryLoadOut");
                        startActivity(intent);
                    }
                }
                else if(String.valueOf(supplementary).equals(Variables.VANTOVAN)) {

                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("VT"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        Intent intent = new Intent(InventoryDynamicActivity.this, VanToVanTransferActivity.class);
//                    intent.putExtra("empID", "");
//                    intent.putExtra("isPage", "inventoryLoadOut");
                        startActivity(intent);
                    }
                }
                else {
                    if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("CP"))
                    {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
//                        Intent intent = new Intent(InventoryDynamicActivity.this, CouponsActivity.class);
                        Intent intent = new Intent(InventoryDynamicActivity.this, CouponsNewActivity.class);

//                    intent.putExtra("empID", "");
//                    intent.putExtra("isPage", "inventoryLoadOut");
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
                        Intent intent = new Intent(InventoryDynamicActivity.this, LoadRequestActivity.class);
                        startActivity(intent);
                    }
//                    else if(supplementary.equals("IR")) {
//                        Intent intent = new Intent(this, InventoryReconfirmationHeaderActivity.class);
//                        startActivity(intent);
//
//                    }
                    else {
//                        Bundle bundle = new Bundle();
//                        bundle.putString("pageType", String.valueOf(supplementary));
//                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
//                        employeeDialog.setArguments(bundle);
//                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);

                        // Use commitAllowingStateLoss() to avoid IllegalStateException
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

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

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

    @Override
    public void finished(String page) {
        if(manualandUpdateFlag.equals("N")) {
            manualandUpdateFlag = "Y";
            updateMasterdatanotification(mdnId, page);
        }
    }

    @Override
    public void OnClick(String id) {

        switch (id) {
            case "1": {
                //cvLoadIn.setOnClickListener(v -> {
                //cvLoadIn.startAnimation(fadeInAnimation);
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
                    } else {

//                Bundle bundle = new Bundle();
//                bundle.putString("pageType", Variables.LOAD_IN);
//                EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
//                //FragmentManager fragmentManager = ((FragmentActivity) cContext).getSupportFragmentManager();
//                // FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
//                employeeDialog.setArguments(bundle);
//                employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                        if (status.isConnected() != null) {
                            DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryDynamicActivity.this, "loadIn", InventoryDynamicActivity.activity);
                            dataSynchronizing.callAllOfflineData();
                        } else {
                            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                        }
                    }
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.There_is_no_data_in_items_master_Please_download_item_master_again),
                            getResources().getString(R.string.ok), "", "", null);
                }


            }//);
            break;

            case "6": {
                //cvLoadOut.setOnClickListener(v -> {
                //  cvLoadOut.startAnimation(fadeInAnimation);
//                registerReceiver(broadcast_reciever, new IntentFilter("loadOut"));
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
                } else {
                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                    if (status.isConnected() != null) {
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryDynamicActivity.this, "loadOut", InventoryDynamicActivity.activity);
                        dataSynchronizing.callAllOfflineData();
                    } else {
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                    }


//                    Bundle bundle = new Bundle();
//                    bundle.putString("pageType", Variables.LOAD_OUT);
//                    EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
//                    //FragmentManager fragmentManager = ((FragmentActivity) cContext).getSupportFragmentManager();
//                    // FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
//                    employeeDialog.setArguments(bundle);
//                    employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");

//                Intent intent = new Intent(InventoryActivity.this, LoadOutActivity.class);
//                intent.putExtra("isPage", "inventoryLoadOut");
//                startActivity(intent);
                }
            }//);
            break;
            case "7": {
                //cvVanStock.setOnClickListener(view -> {
                //  cvVanStock.startAnimation(fadeInAnimation);
                //     callTransferInHeaderPhp(Variables.VAN_STOCK);
                Intent intent = new Intent(InventoryDynamicActivity.this, VanStockActivity.class);
                intent.putExtra("Status",Status);
                intent.putExtra("loh_Id",loh_Id);
                startActivity(intent);
            }//);
            break;
            case "2": {
                //cvLoadTransfer.setOnClickListener(view -> {
                //  cvLoadTransfer.startAnimation(fadeInAnimation);
             //   registerReceiver(broadcast_reciever, new IntentFilter("loadTransfer"));
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    registerReceiver(broadcast_reciever, new IntentFilter("loadTransfer"),Context.RECEIVER_NOT_EXPORTED);

                } else {
                    registerReceiver(broadcast_reciever, new IntentFilter("loadTransfer"));

                }

//            Intent intent = new Intent(InventoryActivity.this, LoadOutActivity.class);
//            intent.putExtra("isPage", "inventoryLoadTransfer");
//            startActivity(intent);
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
                } else {

                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                    if (status.isConnected() != null) {
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryDynamicActivity.this, "loadTransfer", InventoryDynamicActivity.activity);
                        dataSynchronizing.callAllOfflineData();
                    } else {
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                    }
//                Bundle bundle = new Bundle();
//                bundle.putString("pageType", Variables.LOAD_TRANSFER);
//                EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
//                //FragmentManager fragmentManager = ((FragmentActivity) cContext).getSupportFragmentManager();
//                // FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
//                employeeDialog.setArguments(bundle);
//                employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");

//                Intent intent = new Intent(InventoryActivity.this, LoadOutActivity.class);
//                intent.putExtra("isPage", "inventoryLoadOut");
//                startActivity(intent);
                }


            }//);
            break;
            case "5": {
                //cvLoadRequest.setOnClickListener(view -> {
                //  cvLoadRequest.startAnimation(fadeInAnimation);
                //registerReceiver(broadcast_reciever, new IntentFilter("loadRequest"));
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
                } else {
                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                    if (status.isConnected() != null) {
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryDynamicActivity.this, "loadRequest", InventoryDynamicActivity.activity);
                        dataSynchronizing.callAllOfflineData();
                    } else {
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                    }
                }
//            Intent intent = new Intent(InventoryActivity.this, LoadRequestActivity.class);
//            startActivity(intent);
            }//);
            break;

            case "3": {
                // cvVantovan.setOnClickListener(view -> {
                //   cvVantovan.startAnimation(fadeInAnimation);
             //   registerReceiver(broadcast_reciever, new IntentFilter("vantovan"));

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
                } else {
                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//                    if (status.isConnected() != null) {
//                        DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryDynamicActivity.this, "vantovan", InventoryDynamicActivity.activity);
//                        dataSynchronizing.callAllOfflineData();
//                    } else {
//                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
//
//                    }
                    Intent intent = new Intent(InventoryDynamicActivity.this, VanToVanTransferActivity.class);
                    startActivity(intent);
                }
            }//);
            break;
            case "4": {
                //cvInventoryReconfirmation.setOnClickListener(view -> {
                //  cvInventoryReconfirmation.startAnimation(fadeInAnimation);
               // registerReceiver(broadcast_reciever, new IntentFilter("inventoryReconfirmation"));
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
                } else {

                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                    if (status.isConnected() != null) {
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryDynamicActivity.this, "inventoryReconfirmation", InventoryDynamicActivity.activity);
                        dataSynchronizing.callAllOfflineData();
                    } else {
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                    }
                }


            }//);
            break;
            case "8": {
                //cvVanStock.setOnClickListener(view -> {
                //  cvVanStock.startAnimation(fadeInAnimation);
                //     callTransferInHeaderPhp(Variables.VAN_STOCK);
//                Intent intent = new Intent(InventoryDynamicActivity.this, CouponsActivity.class);
                Intent intent = new Intent(InventoryDynamicActivity.this, CouponsNewActivity.class);

                startActivity(intent);
            }//);
            break;
            case "9": {
                //cvVanStock.setOnClickListener(view -> {
                //  cvVanStock.startAnimation(fadeInAnimation);
                //     callTransferInHeaderPhp(Variables.VAN_STOCK);
                Intent intent = new Intent(InventoryDynamicActivity.this, AssetInventoryActivity.class);
                startActivity(intent);
            }//);
            break;

        }
    }
}
