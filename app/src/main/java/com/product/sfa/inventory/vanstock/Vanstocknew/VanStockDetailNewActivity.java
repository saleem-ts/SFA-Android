package com.product.sfa.inventory.vanstock.Vanstocknew;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetSelVanstockBatchPhp;
import static com.product.sfa.utils.volley.Constants.GetSelVanstockBatchTag;
import static com.product.sfa.utils.volley.Constants.InsLoadInTag;
import static com.product.sfa.utils.volley.Constants.InsUpdateOpenStockLodinStatusJson;
import static com.product.sfa.utils.volley.Constants.InsUpdateOpenStockLodinStatusPHP;
import static com.product.sfa.utils.volley.Constants.InsUpdateOpenStockLodinStatusTag;
import static com.product.sfa.utils.volley.Constants.InsVanStockApprovalRequestTag;
import static com.product.sfa.utils.volley.Constants.InsVanStockApprovalRequestlPhp;
import static com.product.sfa.utils.volley.Constants.InsVanStockTag;
import static com.product.sfa.utils.volley.Constants.OpeningStockDetailTag;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.location.Location;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.viewpager.widget.ViewPager;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.tabs.TabItem;
import com.google.android.material.tabs.TabLayout;
import com.product.sfa.PageAdapter;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.Print;
import com.product.sfa.R;
import com.product.sfa.inventory.EmployeeCodeFragment;
import com.product.sfa.inventory.loadin.LoadInHomeArrayList;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsArrayList;
import com.product.sfa.inventory.vanstock.ConvertToOpeningStockListener;
import com.product.sfa.inventory.vanstock.CovertoOpeningStockFragment;
import com.product.sfa.inventory.vanstock.VanStockActivity;
import com.product.sfa.inventory.vanstock.VanstockListenerNew;
import com.product.sfa.inventory.vanstock.VanstockRequestApprovalFragment;
import com.product.sfa.inventory.vanstock.Vanstocknew.stockhistory.BadNonBatchItemStockHistoryFragment;
import com.product.sfa.inventory.vanstock.badstock.VanBadStockArrayList;
import com.product.sfa.inventory.vanstock.badstock.VanBadStockDetailFragment;
import com.product.sfa.inventory.vanstock.Vanstocknew.stockhistory.NonBatchItemStockHistoryFragment;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockDetailFragment;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.print.Rp4Printer;
import com.product.sfa.utils.sqlite.adapter.BadStockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.LoadDetailsDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashSet;

public class VanStockDetailNewActivity extends AppCompact implements VanGoodStockListener, CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack, Rp4Printer.Rp4PrinterCallBack, Print.PrintCallBack, VanstockListenerNew, ConvertToOpeningStockListener {


    TabLayout tabLayout;
    TabItem tabItem1, tabItem2;
    ViewPager viewPager;
    ImageView ivBack;
    View albView;
    RelativeLayout llGetVanStock, llViewPdf, llDownloadOpening; // Added fields
    TextView tvActivityTitle;
    private LogFile logFile;
    PageAdapterNew pageAdapter;
    RelativeLayout rlTitle, rlPdf, rlBack;
    CardView cvPdf;
    String loh_Id,status;
    String geoCodeNew="";
    private FusedLocationProviderClient fusedLocationClient;
    private ArrayList<LoadInDetailsArrayList> item_list = new ArrayList<>();
    private ArrayList<LoadInHomeArrayList> customer_list = new ArrayList<>();
    private static VanStockActivity activity;
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    ProgressBar progressBar;
    private static final int REQUEST_CODE =121;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    String pKeyGR = "0";
    String pKeyBR = "0";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            LoadHeaderTableAdapter.init(this);
            LoadDetailsTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            FilterTableAdapter.init(this);
            StockTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            BadStockTableAdapter.init(this);
            BadStockBatchTableAdapter.init(this);
            LoadOutHeaderTableAdapter.init(this);
            LoadOutBadHeaderTableAdapter.init(this);

            setContentView(R.layout.activity_van_stock_detail_new);
            getIntentValues();

            cast();
            pKeyGR = LoadOutHeaderTableAdapter.getStatus();
            pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();

            if (logFile == null)
                logFile = new LogFile(this);
            progressBar = new ProgressBar(this);

            // Setup listeners and views after status is retrieved
            listeners();
            initValuesToViews();

            if (Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0 ) {

            }else {

                if ("Y".equals(status) && !StartEndDayProcessSharedPref.getIsStockdata().equals("Y")) {
                    CovertoOpeningStockFragment creditDialog = new CovertoOpeningStockFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("status", status);
                    bundle.putString("loh_Id", loh_Id);
                    creditDialog.setArguments(bundle);
                    creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                    return;
                }
            }

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void setupCustomTabs() {

        String[] titles = {
                getResources().getString(R.string.GoodStock),
                getResources().getString(R.string.BadStock)

        };

        for (int i = 0; i < tabLayout.getTabCount(); i++) {

            TabLayout.Tab tab = tabLayout.getTabAt(i);
            tab.setCustomView(R.layout.layout_tab_vanstock);

            View view = tab.getCustomView();

            ImageView icon = view.findViewById(R.id.tab_icon);
            TextView text = view.findViewById(R.id.tab_text);

            text.setText(titles[i]);

            if (i == 0) {
                icon.setImageResource(R.drawable.goodstockselected); // default selected
            } else {
                icon.setImageResource(R.drawable.badstock);
            }
        }

        updateTabUI(tabLayout.getTabAt(0), true);

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                updateTabUI(tab, true);
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                updateTabUI(tab, false);
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) { }
        });
    }
    private void updateTabUI(TabLayout.Tab tab, boolean isSelected) {

        View view = tab.getCustomView();
        if (view == null) return;

        LinearLayout root = view.findViewById(R.id.tab_root);
        ImageView icon = view.findViewById(R.id.tab_icon);
        TextView text = view.findViewById(R.id.tab_text);

        if (tab.getPosition() == 0) {   // GOOD STOCK

            if (isSelected) {
                root.setBackgroundResource(R.drawable.bg_tab_selected);
                icon.setImageResource(R.drawable.goodstockselected);
                text.setTextColor(Color.WHITE);
            } else {
                root.setBackgroundResource(R.drawable.bg_tab_unselected);
                icon.setImageResource(R.drawable.goodstock);
                text.setTextColor(Color.parseColor("#666666"));
            }

        } else {   // BAD STOCK

            if (isSelected) {
                root.setBackgroundResource(R.drawable.bg_tab_selected);
                icon.setImageResource(R.drawable.badstockselected);
                text.setTextColor(Color.WHITE);
            } else {
                root.setBackgroundResource(R.drawable.bg_tab_unselected);
                icon.setImageResource(R.drawable.badstock);
                text.setTextColor(Color.parseColor("#666666"));
            }
        }
    }

    private void cast() {
        llGetVanStock = findViewById(R.id.ll_get_van_stock);
        llViewPdf = findViewById(R.id.ll_view_pdf);
        llDownloadOpening = findViewById(R.id.ll_download_opening);

        tabLayout = (TabLayout) findViewById(R.id.tablayout1);
        viewPager = (ViewPager) findViewById(R.id.vpager);
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlTitle = albView.findViewById(R.id.rl_title);



        pageAdapter = new PageAdapterNew(getSupportFragmentManager());
        viewPager.setAdapter(pageAdapter);
        viewPager.setOffscreenPageLimit(2);
        tabLayout.setupWithViewPager(viewPager);
        setupCustomTabs();
    }

    private void applyClickAnimation(View view) {
        view.setOnTouchListener((v, event) -> {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    v.animate().scaleX(0.95f).scaleY(0.95f).alpha(0.7f).setDuration(80).start();
                    break;
                case MotionEvent.ACTION_UP:
                case MotionEvent.ACTION_CANCEL:
                    v.animate().scaleX(1.01f).scaleY(1.01f).alpha(1.0f).setDuration(80).withEndAction(() -> {
                        v.animate().scaleX(1.0f).scaleY(1.0f).setDuration(50).start();
                    }).start();
                    break;
            }
            return false;
        });
    }

    private void getIntentValues() {
        try{
            if (getIntent().hasExtra("loh_Id")) {
                status = getIntent().getStringExtra("Status");
                loh_Id = getIntent().getStringExtra("loh_Id");

            } else {
                loh_Id="0";
                //   throw new RuntimeException("No customerID has been send via intent");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        FilterTableAdapter.clearAllFiltersForPage("VanStockGs");
        FilterTableAdapter.clearAllFiltersForPage("VanStockBs");
        finish();
//        showAlertDialog("Alert", "Do you want to exit", "Yes", "No", "back");
    }

    private void callForOpeningStockUpdation(String lohId) {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.OpeningStockDetailPHP)
                    .setTag(Constants.OpeningStockDetailTag)
                    .setListener(this)
                    .setKeys(Constants.OpeningStockDetailKeys)
                    .setValues(new String[]{lohId, LoginSharedPref.getUsrId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
        }
    }

    private void listeners() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
            });

//            applyClickAnimation(llGetVanStock);
//            applyClickAnimation(llViewPdf);
//            applyClickAnimation(llDownloadOpening);

            llGetVanStock.setOnClickListener(v -> {
                showAlertDialog(getResources().getString(R.string.alert),
                        getResources().getString(R.string.do_you_want_proceed_withvanstckrequest),
                        getResources().getString(R.string.yes),
                        getResources().getString(R.string.no),
                        "vanstock" ,""
                );
            });

            llViewPdf.setOnClickListener(v -> {
                progressBar.setCancelable(false);
//                progressBar.setDescription(getResources().getString(R.string.loading));
                progressBar.show();

                new android.os.Handler().postDelayed(() -> {
                    String flag = (tabLayout.getSelectedTabPosition() == 0) ? "vanstockg" : "vanstockb";
                    Intent intent = new Intent(this, PdfCreatorActivity.class);
                    intent.putExtra("pkey", "0");
                    intent.putExtra("custid", "0");
                    intent.putExtra("pageFlag", flag);
                    startActivity(intent);
                    progressBar.dismiss();
                }, 500);
            });

            if (Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0 || StartEndDayProcessSharedPref.getIsStockdata().equals("Y") || "N".equals(status)) {
                llDownloadOpening.setOnClickListener(null);
                llDownloadOpening.setClickable(false);
                llDownloadOpening.setFocusable(false);
            } else {
                llDownloadOpening.setClickable(true);
                llDownloadOpening.setFocusable(true);
                llDownloadOpening.setOnClickListener(v -> {
                    callForOpeningStockUpdation(loh_Id);
                });
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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

    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.van_stock));
//        ivMenu.setVisibility(View.VISIBLE);

        if (Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0 || StartEndDayProcessSharedPref.getIsStockdata().equals("Y") || "N".equals(status)) {
            llDownloadOpening.setAlpha(0.5f);
        } else {
            llDownloadOpening.setAlpha(1.0f);
        }
    }


    @Override
    public void ConvertToOpeningStock(String status, String loh_Id) {
        callForOpeningStockUpdation(loh_Id);
    }

    @Override
    public void getvanstock() {
        getNewvanstock();
    }

    @Override
    public void Popup(VanGoodStockArrayList model) {
        try{
            NonBatchItemStockHistoryFragment itemDialog = new NonBatchItemStockHistoryFragment();
            Bundle bundle = new Bundle();
            bundle.putString("ItemId",model.getItem_id());
            bundle.putString("ItemCode",model.getItemCode());
            bundle.putString("ItemName",model.getItemName());
            bundle.putString("Totalpiece",model.getTotalpcs());
            bundle.putString("pageType", "GoodStock");
            itemDialog.setArguments(bundle);
            itemDialog.show(getSupportFragmentManager(), "AddItemDetail");
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void PopupBadStk(VanBadStockArrayList model) {
        try{
            BadNonBatchItemStockHistoryFragment itemDialog = new BadNonBatchItemStockHistoryFragment();
            Bundle bundle = new Bundle();
            bundle.putString("ItemId", model.getItem_id());
            bundle.putString("ItemCode", model.getItemCode());
            bundle.putString("ItemName", model.getItemName());
            bundle.putString("Totalpiece", model.getTotalpcs());
            bundle.putString("pageType", "BadStock");
            itemDialog.setArguments(bundle);
            itemDialog.show(getSupportFragmentManager(), "AddItemDetail");
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

        if (tag.equals("vanstock"))
        {
            getVanstockApproval();
        }

    }

    private void getVanstockApproval() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
//            progressBar.setDescription(getResources().getString(R.string.loading));
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + InsVanStockApprovalRequestlPhp)
                    .setKeys(Constants.InsVanStockApprovalRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(),LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode(),getVanStockItemsJsonnew()})
                    .setTag(InsVanStockApprovalRequestTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        }
//            else {
//                showAlertDialog("", "Alert", "No internet connection",
//                        "Ok", "", "");
//            }
//        }catch (Exception e){}
    }
    private String getVanStockItemsJsonnew() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        vanStock_list = StockTableAdapter.getAllItemsGRBR();
        for (int i = 0; i < vanStock_list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("prd_ID", vanStock_list.get(i).getItem_id());
                obj.put("UOM", "");
                obj.put("Qty", vanStock_list.get(i).getQuantity());
                obj.put("Type", vanStock_list.get(i).getItemType());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void OnSuccessPrinting(String msg) {
        //Toast.makeText(this,msg,Toast.LENGTH_SHORT).show();

        runOnUiThread(new Runnable(){
            @Override
            public void run(){
                if(progressBar.isShowing()){
                    progressBar.dismiss();
                }

//                showAlertDialog(getResources().getString(R.string.alert),msg, getResources().getString(R.string.ok),
//                        "", "","");

                showAlertDialog(getResources().getString(R.string.alert),msg, getResources().getString(R.string.ok), "", "", "");
            }
        });
    }

    @Override
    public void OnErrorPrinting(String msg) {
        //Toast.makeText(this,msg,Toast.LENGTH_SHORT).show();
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.alert), msg, getResources().getString(R.string.ok),
                        "", "", "");
            }
        });
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == InsVanStockApprovalRequestTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                showAlertDialog(getString(R.string.alert), getString(R.string.Approval_Not_Send_Successfully), getString(R.string.ok), "", "","");
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsVanStockApprovalRequestJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }

                            VanstockRequestApprovalFragment vanstockRequestApprovalFragment = new VanstockRequestApprovalFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("response_id", res[0][0]);
//                            bundle.putString("revertType", String.valueOf(supplementary));
//                            revertRequestApprovalFragment.setArguments(bundle);
                            vanstockRequestApprovalFragment.setArguments(bundle); // ❗ Add this line
                            vanstockRequestApprovalFragment.show(getSupportFragmentManager(), "VanstockRequestApprovalFragment");
                            return;


                        } else {
                            showAlertDialog(res[0][1], res[0][2],
                                    "OK", "", "Approval","");
                        }

                    } else {
                        showAlertDialog("Error", "An error occurred while Sending Data to Backend.", "OK", "", "","");
                    }
                }catch (Exception e) {
                    e.printStackTrace();
//                    if (logFile != null) {
//                        logFile.generateHeadLineLog(Constants.RevertRequestApprovalPHP);
//                        logFile.generateKeyValueLog("response", response);
//                        logFile.generateKeyValueLog("exception", e.toString());
//                    }

                }

            }
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
        }
        else if (tag == OpeningStockDetailTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.OpeningStockDetailTag);
                    logFile.generateKeyValueLog("Response", response);

                }

            } else {
                handleResponseLoadInListNw(response);
            }

        }
        else if (tag == GetSelVanstockBatchTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
//                updateMasterdatanotification(mdnId);
                //   PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            } else {
                //CustomerTableAdapter.deleteCustomerData();
                try {
                    StockTableAdapter.deleteStockItemsData();
                    BadStockTableAdapter.deleteStockItemsData();
                    StockBatchTableAdapter.deleteTempTable();
                    BadStockBatchTableAdapter.deleteTempTable();
                    JSONObject jsonObject = new JSONObject(response);
                    JSONArray resultArray = jsonObject.getJSONArray("result");
                    StockTableAdapter.InsertAllGRBR(String.valueOf(resultArray));
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
//                    if (logFile != null) {
//                        logFile.generateHeadLineLog("vanstock batch php called : " + SelVanStockNwPHP);
//                        logFile.generateKeyValueLog("response", response);
//                        logFile.generateKeyValueLog("exception", e.toString());
//
//                    }

                }
//                InsertLoadinHeader();
            }
        }
        else if(tag==InsLoadInTag){
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadInTag, null);

            }
            else {
                try {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsLoadInJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {

                        if (res[0][1].contains("Success")) {

                            /*
                            if(NeedDownload.equals("Y")){
                                pbDownload.show();
                                pbDownload.setDescription("Downloading details...");
                                downloadCustomer();
                            }

                            else{
                                pbDownload.show();
                                pbDownload.setDescription("Downloading  details...");
                                downloadDeliveryHeader();
                            }

                             */
                            //   if ((status.equals("DD") && (!getStatus().equals("D"))) || status.equals("D")) {

                            int batchinsert = 0;
                            int stockInsert = 0;
                            // ✅ NEW FLAG
                            boolean isAllN = true;
                            android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(getApplicationContext()).getWritableDatabase();
                            dbOuter.beginTransaction();
                            try
                            {

                            LoadHeaderDataModel model = new LoadHeaderDataModel();
//                                model.setLih_TransID(transactionId);
//                                model.setDate(date);
//                                model.setTime(time);
//                                model.setStatus("LD");
//                                model.setLih_ID(lih_ID);

                            model.setLih_TransID(customer_list.get(0).getTransactionId());
                            model.setDate(customer_list.get(0).getDate());
                            model.setTime(customer_list.get(0).getTime());
                            model.setStatus("LD");
                            model.setLih_ID(customer_list.get(0).getLih_ID());

                            model.setSignature(null);
                            model.setComment("");
                                StockTableAdapter.deleteStockItemsData(dbOuter);
                            int lih_head_ID = LoadHeaderTableAdapter.IsLoadAlreadyAdded(model.getLih_ID());
//                            if (lih_head_ID == 0) {
                                int pkey = LoadHeaderTableAdapter.insertAllLoadHeaderDetails(dbOuter,model);
                                if (pkey > 0) {
                                    //DeliveryHeaderTableAdapter.updateIsUpdateStatus(dsp_id, "Y");
                                    ArrayList<LoadDetailsDataModel> Dmodel = new ArrayList<>();
                                    for (int i = 0; i < item_list.size(); i++) {
                                        LoadDetailsDataModel list = new LoadDetailsDataModel();
                                        list.setLoad_header_id(String.valueOf(pkey));
                                        list.setLoad_id(item_list.get(i).getLid_ID());
                                        list.setItem_id(item_list.get(i).getLid_prd_ID());
                                        list.setSys_hi_qty(item_list.get(i).getFinal_H_Qty());
                                        list.setSys_lo_qty(item_list.get(i).getFinal_L_Qty());
                                        list.setSys_hi_uom(item_list.get(i).getFinal_H_UOM());
                                        list.setSys_lo_uom(item_list.get(i).getFinal_L_UOM());
                                        list.setAdj_hi_qty(item_list.get(i).getLid_AdjHigherQty());
                                        list.setAdj_lo_qty(item_list.get(i).getLid_AdjLowerQty());
                                        list.setAdj_hi_uom(item_list.get(i).getAdj_H_UOM());
                                        list.setAdj_lo_uom(item_list.get(i).getAdj_L_UOM());
                                        list.setLoadin_hi_qty(item_list.get(i).getLI_H_Qty());
                                        list.setLoadin_lo_qty(item_list.get(i).getLI_L_Qty());
                                        list.setLoadin_hi_uom(item_list.get(i).getLI_H_UOM());
                                        list.setLoadin_lo_uom(item_list.get(i).getLI_L_UOM());
//                                            if(item_list.get(i).getWeighingItem().equals("Y")){
//                                                double Hloadinqty = Double.parseDouble(item_list.get(i).getLI_H_Qty());
//                                                double Lloadinqty = Double.parseDouble(item_list.get(i).getLI_L_Qty());
//                                                double HloadinqtyUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_H_UOM()));
//                                                double LloadinqtyUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_L_UOM()));
//                                                double totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
//                                                list.setLoadin_total_qty(String.valueOf(totLoadinQty));
//                                            }else
//                                        if(item_list.get(i).getWeighingItem().equals("Y")){
                                            double Hloadinqty = Double.parseDouble(item_list.get(i).getLI_H_Qty());
                                            double Lloadinqty = Double.parseDouble(item_list.get(i).getLI_L_Qty());
//                                                    double HloadinqtyUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_H_UOM()));
//                                                    double LloadinqtyUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_L_UOM()));
                                            double HloadinqtyUpc = Double.parseDouble(item_list.get(i).getLI_H_UomUpc());
                                            double LloadinqtyUpc = Double.parseDouble(item_list.get(i).getLI_L_UomUpc());
                                            double totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
                                            list.setLoadin_total_qty(String.valueOf(totLoadinQty));
                                            list.setQuantity(String.valueOf(totLoadinQty));
//                                        }else {
//                                            int Hloadinqty = (int) Double.parseDouble(item_list.get(i).getLI_H_Qty());
//                                            int Lloadinqty = (int) Double.parseDouble(item_list.get(i).getLI_L_Qty());
////                                                    int HloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_H_UOM()));
////                                                    int LloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_L_UOM()));
//                                            int HloadinqtyUpc = Integer.parseInt(item_list.get(i).getLI_H_UomUpc());
//                                            int LloadinqtyUpc = Integer.parseInt(item_list.get(i).getLI_L_UomUpc());
//                                            int totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
//                                            list.setLoadin_total_qty(String.valueOf(totLoadinQty));
//                                            list.setQuantity(String.valueOf(totLoadinQty));
//                                        }

                                        list.setOpen_hi_qty(item_list.get(i).getLod_EndStock_H_Qty());
                                        list.setOpen_lo_qty(item_list.get(i).getLod_EndStock_L_Qty());
                                        list.setOpen_hi_uom(item_list.get(i).getEndStock_H_UOM());
                                        list.setOpen_lo_uom(item_list.get(i).getEndStock_L_UOM());
                                        list.setFresh_hi_qty(item_list.get(i).getFresh_HigherQty());
                                        list.setFresh_lo_qty(item_list.get(i).getFresh_LowerQty());
                                        list.setFresh_hi_uom(item_list.get(i).getFresh_H_UOM());
                                        list.setFresh_lo_uom(item_list.get(i).getFresh_L_UOM());
                                        list.setSpec(item_list.get(i).getSpec());
                                        list.setWeighingItem(item_list.get(i).getWeighingItem());
                                        if (item_list.get(i).getSpec() == null || item_list.get(i).getSpec().equals("N")) {
                                            // still N → do nothing
                                        } else {
                                            isAllN = false; // found Y or S
                                        }
                                        Dmodel.add(list);
                                    }

                                    stockInsert = StockTableAdapter.insertAllStockDetailsNew(dbOuter,Dmodel);

                                    if (stockInsert > 0) {
                                    for (int i = 0; i < item_list.size(); i++) {
                                        if(item_list.get(i).getSpec().equals("Y")) {
                                            ArrayList<BatchArrayList> model1 = LoadInBatchTableAdapter.getAllBatchData(dbOuter,item_list.get(i).getLid_prd_ID(), item_list.get(i).getLih_id(),"Y");
                                            batchinsert = StockBatchTableAdapter.insertAllBatchData(dbOuter,model1);
                                        }
                                        else if(item_list.get(i).getSpec().equals("S")){
                                            ArrayList<BatchArrayList> model2 = LoadInBatchTableAdapter.getAllSerialData(dbOuter,item_list.get(i).getLid_prd_ID(), item_list.get(i).getLih_id());
                                            batchinsert = StockBatchTableAdapter.insertAllBatchData(dbOuter,model2);

                                        }
                                    }
                                        LoadDetailsTableAdapter.insertAllLoadItemDetails(dbOuter,Dmodel);
                                    }else {
                                        logFile.generateHeadLineLog("Covert to Opening Good stock item update failure");
                                        logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                                        logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                                        if (progressBar != null && progressBar.isShowing()) {
                                            progressBar.dismiss();
                                        }
                                        finish();
                                    }

                                } else {
                                  logFile.generateHeadLineLog("Covert to Opening Good stock Pkey update failure");
                                    logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                                    logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                                    if (progressBar != null && progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                    finish();
                                }
                                if(isAllN) {
                                    if (stockInsert > 0) {
                                        dbOuter.setTransactionSuccessful();
                                    }
                                }else {
                                    if(batchinsert > 0) {
                                        dbOuter.setTransactionSuccessful();
                                    }
                                }
                            }
                            catch (Exception e) {
                                e.printStackTrace();
                                if (logFile != null) {
                                    logFile.generateHeadLineLog("Transaction failed: " + e.getLocalizedMessage());
                                }
                            } finally {
                                if (dbOuter.inTransaction()) {
                                    dbOuter.endTransaction();
                                }
                            }

                            CheckNetworkStatus statusnew = new CheckNetworkStatus(this);
                            if (statusnew.isConnected() != null) {
//
                                if(isAllN) {
                                    if (stockInsert > 0) {
                                        UpdateOpenStockLodinStatusStockPhp(customer_list.get(0).getLodinId());
                                    }else {
                                        logFile.generateHeadLineLog("Covert to Opening Good stock batch update failure");
                                        logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                                        logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                                        if (progressBar != null && progressBar.isShowing()){
                                            progressBar.dismiss();
                                        }
                                        finish();
                                    }

                                }else {
                                    if(batchinsert > 0) {
                                        UpdateOpenStockLodinStatusStockPhp(customer_list.get(0).getLodinId());
                                    }else {
                                        logFile.generateHeadLineLog("Covert to Opening Good stock batch update failure");
                                        logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                                        logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                                        if (progressBar != null && progressBar.isShowing()){
                                            progressBar.dismiss();
                                        }
                                        finish();
                                    }

                                }
                            }else {
                                logFile.generateHeadLineLog("Covert to Opening Good stock batch update failure - No Internet Connection");
                                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                                if (progressBar != null && progressBar.isShowing()){
                                    progressBar.dismiss();
                                }
                                finish();
                            }

//                            } else {
////                                    finish();
//                            }
//                            }
//                            else {
//
//                                finish();
//                            }
//                            finish();
                        } else {

                            if (progressBar != null && progressBar.isShowing()){
                                progressBar.dismiss();
                            }
                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                        }
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("Load in data insertion" + Constants.InsLoadInPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }
            }
        }
        else if(tag == InsUpdateOpenStockLodinStatusTag){
            if (response.contains(Constants.JSON_NO_DATA)) {

                CheckNetworkStatus statusnew = new CheckNetworkStatus(this);
                if (statusnew.isConnected() != null) {
                    insertVanStockPhp();
                }

            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, InsUpdateOpenStockLodinStatusJson,
                        Constants.JSON_ARRAY_RESULT);

                try {

                    if (res[0][0].equals("1")) {
                        StartEndDayProcessSharedPref.setIsStockdata("Y");
                        CheckNetworkStatus statusnew = new CheckNetworkStatus(this);
                        if (statusnew.isConnected() != null) {
                            insertVanStockPhp();
                        }
                    }

                }catch (Exception ex)
                {
                    logFile.generateHeadLineLog("Covert to Opening Good stock update header error -" + ex.getLocalizedMessage());
                    logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                    logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                    if (progressBar != null && progressBar.isShowing()){
                        progressBar.dismiss();
                    }

                }

            }

        }
        else if (tag==InsVanStockTag)
        {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadInTag, null);
            }
            else {
//                if (progressBar != null && progressBar.isShowing()) {
//                    // Check if the activity is still running before dismissing
//                    if (!isFinishing() && !isDestroyed()) {
//                        progressBar.dismiss();
//                    }
//                }
                try {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsVanStockJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
//                        if (res[0][1].contains("Success")) {
//
//                            Toast.makeText(this, getResources().getString(R.string.LoadIn_has_been_done_successfully), Toast.LENGTH_SHORT).show();
//                            finish();
//                        }
                        if (res[0][1].contains("Success")) {
                            status = "N";
                            loh_Id = "0";

                            Toast.makeText(this, getResources().getString(R.string.Opening_Stock_done_successfully), Toast.LENGTH_SHORT).show();
//                            finish();
                            pageAdapter = new PageAdapterNew(getSupportFragmentManager());
                            viewPager.setAdapter(pageAdapter);
                            viewPager.setOffscreenPageLimit(2);
                            tabLayout.setupWithViewPager(viewPager);
                            setupCustomTabs();

                            if (progressBar != null && progressBar.isShowing()){
                                progressBar.dismiss();
                            }

                        }
                        else {
                            if (progressBar != null && progressBar.isShowing()){
                                progressBar.dismiss();
                            }

                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                        }
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("vanstock insertion php" + Constants.InsVanStockPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }

            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag==OpeningStockDetailTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.OpeningStockDetailPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                progressBar.dismiss();
            }
        }else if(tag==InsLoadInTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsLoadInPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                progressBar.dismiss();
            }
        }else if (tag==InsUpdateOpenStockLodinStatusTag) {
           showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
       if(logFile != null){
           logFile.generateHeadLineLog( Constants.InsUpdateOpenStockLodinStatusPHP);
           logFile.generateKeyValueLog("Response", errorMessage);
       }
       if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
           progressBar.dismiss();
       }
        }
    }
    private void handleResponseLoadInListNw(String response) {

        String ConfirmFlag = "N";

        String res[][] = CustomVolleyRequest.returnResponse(
                response,
                Constants.OpeningStockDetailJson,
                Constants.JSON_ARRAY_RESULT
        );

        if (res != null && res.length > 0) {

            customer_list.clear();

            for (int i = 0; i < res.length; i++) {

                if (res[i] == null || res[i].length == 0) continue;

                LoadInHomeArrayList model = new LoadInHomeArrayList();

                model.setTransactionId(res[i][0]);
                model.setTime(res[i][1]);
                model.setDate(res[i][2]);

                // Status handling
                if ("LD".equals(res[i][3])) {

                    int flag = LoadHeaderTableAdapter.IsLoadExists(res[i][4]);

                    if (flag > 0) {
                        model.setStatus(res[i][3]);
                        model.setLoadStatusManualUpdateFlag("N");
                    } else {
                        model.setStatus("DD");
                        model.setLoadStatusManualUpdateFlag("Y");
                    }

                } else {
                    model.setStatus(res[i][3]);
                    model.setLoadStatusManualUpdateFlag("N");
                }

                model.setLih_ID(loh_Id);
                model.setLodinId(res[i][4]);
                model.setEmp_ID("0");

                // SUCCESS CHECK
                if ("Success".equals(res[i][5])) {

                    ConfirmFlag = "Y";

                    // DETAILS CHECK
                    if (res[i].length > 9 && res[i][9] != null && !"[]".equals(res[i][9])) {

                        String batchJsonNw = "{\"details\":" + res[i][9] + "}";

                        String[][] resNew1 = CustomVolleyRequest.returnResponse(
                                batchJsonNw,
                                Constants.OpeningStockDetailItemJson,
                                Constants.JSON_DETAIL
                        );

                        for (String[] re : resNew1) {

                            if (re == null || re.length < 32) continue;

                            LoadInDetailsArrayList model1 = new LoadInDetailsArrayList();

                            model1.setLid_prd_ID(re[0]);
                            model1.setPrd_Name(re[1]);
                            model1.setPrd_NameArabic(re[2]);
                            model1.setPrd_Code(re[3]);
                            model1.setLid_ID(re[4]);
                            model1.setEndStock_H_UOM(re[5]);
                            model1.setLod_EndStock_H_Qty(re[6]);
                            model1.setEndStock_L_UOM(re[7]);
                            model1.setLod_EndStock_L_Qty(re[8]);
                            model1.setFresh_H_UOM(re[9]);
                            model1.setFresh_HigherQty(re[10]);
                            model1.setFresh_L_UOM(re[11]);
                            model1.setFresh_LowerQty(re[12]);
                            model1.setFinal_H_UOM(re[13]);
                            model1.setFinal_H_Qty(re[14]);
                            model1.setFinal_L_UOM(re[15]);
                            model1.setFinal_L_Qty(re[16]);
                            model1.setAdj_H_UOM(re[17]);
                            model1.setAdj_L_UOM(re[18]);
                            model1.setLid_AdjHigherQty(re[19]);
                            model1.setLid_AdjLowerQty(re[20]);
                            model1.setLI_H_UOM(re[21]);
                            model1.setLI_H_Qty(re[22]);
                            model1.setLI_L_UOM(re[23]);
                            model1.setLI_L_Qty(re[24]);
                            model1.setCatId(re[25]);
                            model1.setSubCatId(re[26]);
                            model1.setSpec(re[28]);
                            model1.setWeighingItem(re[29]);
                            model1.setLih_id(loh_Id);


                            // SAFE UPC HANDLING
                            model1.setLI_H_UomUpc(
                                    (re[30] == null || re[30].trim().isEmpty()) ? "0" : re[30]
                            );

                            model1.setLI_L_UomUpc(
                                    (re[31] == null || re[31].trim().isEmpty()) ? "0" : re[31]
                            );

                            model1.setIndex(String.valueOf(i));

                            // ---------------- BATCH HANDLING ----------------
                            ArrayList<BatchArrayList> batchArray = new ArrayList<>();

                            if (re.length > 27 &&
                                    re[27] != null &&
                                    !re[27].trim().isEmpty() &&
                                    !"[]".equals(re[27])) {

                                String batchJson = "{\"BatchSerial\":" + re[27] + "}";

                                String[][] resNew2 = CustomVolleyRequest.returnResponse(
                                        batchJson,
                                        Constants.SelOpeningStockBatchJson,
                                        Constants.JSON_ARRAY_BATCH
                                );

                                for (String[] re1 : resNew2) {

                                    if (re1 == null || re1.length < 10) continue;

                                    BatchArrayList model2 = new BatchArrayList();

                                    model2.setDspSerialId(re1[9]);
                                    model2.setDspDetailId(re1[1]);
                                    model2.setItemId(re[0]);
                                    model2.setBatch_Code(re1[2]);
                                    model2.setBatch_Date(re1[3]);
                                    model2.setBatch_Uom(re1[4]);
                                    model2.setSysQty(re1[5]);
                                    model2.setAdjQty(re1[6]);
                                    model2.setLiQty(re1[7]);
                                    model2.setLih_id(loh_Id);
                                    model2.setSpec(re[28]);

                                    batchArray.add(model2);
                                }
                            }

                            // INSERT BATCH ONLY IF ITEM IS BATCH ITEM
                            if (re[28].equals("Y") || re[28].equals("S")) {
                                LoadInBatchTableAdapter.insertAllBatchData(batchArray);
                            }

                            item_list.add(model1);
                        }
                    }

                    customer_list.add(model);

                } else {

                    ConfirmFlag = "N";

                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    showAlertDialog(
                            getResources().getString(R.string.alert),
                            getResources().getString(R.string.Opening_Stock_done_conversion_is_Failed),
                            getResources().getString(R.string.ok),
                            "", "", null
                    );
                }
            }

            if ("Y".equals(ConfirmFlag)) {
                updateTables();
            } else {
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.OpeningStockDetailTag);
                    logFile.generateKeyValueLog("Response", response);
                }
                finish();
            }

        } else {
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(Constants.OpeningStockDetailTag);
                logFile.generateKeyValueLog("Response", response);
            }
            finish();
        }
    }

    private void getNewvanstock() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetSelVanstockBatchPhp)
                        .setKeys(Constants.GetSelVanstockBatchKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getUsrId()})
                        .setTag(GetSelVanstockBatchTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            }
//            else {
//                showAlertDialog("", "Alert", "No internet connection",
//                        "Ok", "", "");
//            }
//        }catch (Exception e){}
            progressBar.dismiss();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void updateTables() {
        try{
                      CheckNetworkStatus status = new CheckNetworkStatus(this);
                        if (status.isConnected() != null) {
                                if (!(isFinishing()) && !progressBar.isShowing()) {
                                    progressBar.setCancelable(false);
                                    progressBar.show();
                                }
                                getLocation();
                                insertLoadInCall("", null);
                        } else {

                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "Constants.InsLoadInTag", null);

                        }


        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private String getStatus() {
        // if qty is adjusted status should be 'D', if no qty is altered status should be 'LD'
        String flag = "LD";
        for (int i = 0; i < item_list.size(); i++) {
            if ((((Double.parseDouble(item_list.get(i).getLid_AdjHigherQty())) > 0 && !customer_list.get(0).getStatus().equals("D")) ||
                    ((Double.parseDouble(item_list.get(i).getLid_AdjLowerQty())) > 0 && !customer_list.get(0).getStatus().equals("D")))) {
                flag = "D";
            }
        }
        return flag;
    }


    private void getLocation() {

        try {


            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, REQUEST_CODE);
                return;
            }

            fusedLocationClient.getLastLocation()
                    .addOnSuccessListener(this, new OnSuccessListener<Location>() {
                        @Override
                        public void onSuccess(Location location) {
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = location.getLongitude();
                                Log.d("Location", "Latitude: " + latitude + ", Longitude: " + longitude);
                                geoCodeNew = "" + latitude + "," + longitude;
                                // Do something with the location
                            }
                        }
                    });
        }
        catch (Exception ex)
        {

        }
    }


    public void insertLoadInCall(String comment, Bitmap img) {
        try{

            if(logFile != null){
                logFile.generateHeadLineLog(InsLoadInTag);
            }
            String sign = "", commnt = "";
            {
                sign = "";
                commnt = "";
            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.InsLoadInPHP)
                    .setTag(InsLoadInTag)
                    .setKeys(Constants.InsLoadInRequestKeys)
                    .setValues(new String[]{customer_list.get(0).getLodinId(), getLoadInItemsJson(), "0", "DD", LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(),sign,commnt,getItemBatchInfo(),geoCodeNew,getString(R.string.datakey)})
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setExcludePrinting("Signature")
                    .start();

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private String getItemBatchInfo() {
        JSONArray jsonArray = new JSONArray();//null;
        try {
            ArrayList<BatchArrayList> data = LoadInBatchTableAdapter.getAllBatchDataForUpload(loh_Id);


            JSONObject obj;
            jsonArray = new JSONArray();
            for (int i = 0; i < data.size(); i++) {
                obj = new JSONObject();
                try {

                    obj.put("DisDetailId", data.get(i).getDspDetailId());
                    obj.put("Number", data.get(i).getBatch_Code());
                    obj.put("AdjustedQty", data.get(i).getAdjQty());
                    obj.put("LoadInQty", data.get(i).getLiQty());
                    obj.put("prdID", data.get(i).getItemId());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
                // }
                //return String.valueOf(jsonArray);
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }


        return String.valueOf(jsonArray);
    }

    private String getLoadInItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < item_list.size(); i++) {
            obj = new JSONObject();
            try {

                obj.put("Adj_H_UOM", item_list.get(i).getAdj_H_UOM());
                obj.put("Adj_H_Qty", item_list.get(i).getLid_AdjHigherQty());
                obj.put("Adj_L_UOM", item_list.get(i).getAdj_L_UOM());
                obj.put("Adj_L_Qty", item_list.get(i).getLid_AdjLowerQty());
                obj.put("LI_H_UOM", item_list.get(i).getLI_H_UOM());
                obj.put("LI_H_Qty", item_list.get(i).getLI_H_Qty());
                obj.put("LI_L_UOM", item_list.get(i).getLI_L_UOM());
                obj.put("LI_L_Qty", item_list.get(i).getLI_L_Qty());
                obj.put("Final_H_UOM", item_list.get(i).getFinal_H_UOM());
                obj.put("Final_L_UOM", item_list.get(i).getFinal_L_UOM());
                obj.put("Final_H_Qty", item_list.get(i).getFinal_H_Qty());
                obj.put("Final_L_Qty", item_list.get(i).getFinal_L_Qty());
                obj.put("lidID", item_list.get(i).getLid_ID());
                obj.put("prdID", item_list.get(i).getLid_prd_ID());
                obj.put("Opn_HUOM", item_list.get(i).getEndStock_H_UOM());
                obj.put("Opn_HQty", item_list.get(i).getLod_EndStock_H_Qty());
                obj.put("Opn_LUOM", item_list.get(i).getEndStock_L_UOM());
                obj.put("Opn_LQty", item_list.get(i).getLod_EndStock_L_Qty());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

    public void UpdateOpenStockLodinStatusStockPhp(String lih_id) {


        if (!(isFinishing()) && !progressBar.isShowing()) {
            progressBar.setCancelable(false);
            progressBar.show();
        }

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + InsUpdateOpenStockLodinStatusPHP)
                .setTag(InsUpdateOpenStockLodinStatusTag)
                .setKeys(Constants.InsUpdateOpenStockLodinStatusRequestKeys)
                .setValues(new String[]{lih_id,LoginSharedPref.getUsrId(),"LD",LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(), getString(R.string.datakey)})
                .setListener(this)
                .setLogfile(true)
                .setFullResponsePrint(true)
                .start();


    }

    public void insertVanStockPhp() {
        try{

            //progressBar.setTitle("Please wait");
            //progressBar.setDescription("Sync VanStock...");

            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

//         try {
//
//         }
//        catch (Exception ex)
//        {
//
//        }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.InsVanStockPHP)
                    .setTag(Constants.InsVanStockTag)
                    .setKeys(Constants.InsVanStockRequestKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getVanStockItemsJson(), LoginSharedPref.getRouteId(), getString(R.string.datakey),getVanStockBatchJson(),LoginSharedPref.getRotCompanyCode()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private String getVanStockBatchJson() {
        String type;
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        HashSet<String> uniqueBatches = new HashSet<>(); // To store unique batch codes

        for (int i = 0; i < vanStock_list.size(); i++) {
            type = vanStock_list.get(i).getItemType();
            ArrayList<BatchArrayList> vanStockList = StockBatchTableAdapter.getAllItemsGRBR(type);

            for (int j = 0; j < vanStockList.size(); j++) {
                BatchArrayList batch = vanStockList.get(j);
                String uniqueKey = batch.getBatch_Code() + batch.getBatch_Date() + batch.getItemId() + batch.getLiQty();

                // Only add the batch if it hasn't been added before
                if (!uniqueBatches.contains(uniqueKey)) {
                    uniqueBatches.add(uniqueKey);
                    obj = new JSONObject();
                    try {
                        obj.put("vsb_Code", batch.getBatch_Code());
                        obj.put("vsb_Qty", batch.getLiQty());
                        obj.put("vsb_prd_ID", batch.getItemId());
                        obj.put("vsb_Date", batch.getBatch_Date());
                        obj.put("baseUom", batch.getBatch_Uom());
                        obj.put("vsn_Type", batch.getType());
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    jsonArray.put(obj);
                }
            }
        }

        Loggable.d("LoadInBatchJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);
    }
    private String getVanStockItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        vanStock_list = StockTableAdapter.getAllItemsGRBR();
        for (int i = 0; i < vanStock_list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("vsn_prd_ID", vanStock_list.get(i).getItem_id());
                obj.put("vsn_Qty", vanStock_list.get(i).getQuantity());
                obj.put("vsn_Type", vanStock_list.get(i).getItemType());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }


}