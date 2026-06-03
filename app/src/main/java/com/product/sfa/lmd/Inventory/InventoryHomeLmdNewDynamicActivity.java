package com.product.sfa.lmd.Inventory;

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

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.DataSynchronizing;
import com.product.sfa.ManualDownload;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.Dynamic.DynamicArrayList;
import com.product.sfa.inventory.DynamicInventoryListener;
import com.product.sfa.inventory.InventoryActivity;
import com.product.sfa.inventory.RecentActivityAdapter;
import com.product.sfa.inventory.loadRequest.LoadRequestActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.EmployeeCodeLmdNewFragment;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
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

public class InventoryHomeLmdNewDynamicActivity extends AppCompact implements DynamicInventoryListener, CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack, ManualDownload.ManualDownloadComplete {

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
    private LogFile logFile;
    public ProgressBar progressBarLog;
    private static InventoryActivity activity;
    Animation fadeInAnimation;
    String manualandLogfileFlag = "N";
    String manualandUpdateFlag = "N";
    LanguageManager languageManager;
    TextView tv_completed,tv_pending,tv_approval,tv_totalLoad,tv_nodata;


    RecyclerView rv_dynamic;
    private RecyclerView rvRecentActivity;
    private RecentActivityAdapter recentActivityAdapter;
    ActionsLmdDynamicInventoryAdapter dynamicHomeAdaptor;
     ArrayList<DynamicArrayList> dynamicArrayLists = new ArrayList<>();

    private ArrayList<DynamicArrayList> recentActivityLists = new ArrayList<>();

    String cusShortName;


    public void setDynamicRv() {
        try{
            int spanCount = 2; // 2 columns
            int spacing = 20;  // space in PX (try 16–24)
            boolean includeEdge = false;
            rv_dynamic.setLayoutManager(new GridLayoutManager(this, 2));
            rv_dynamic.addItemDecoration(new InventoryHomeLmdNewDynamicActivity.GridSpacingItemDecoration(spanCount, spacing, includeEdge));


            dynamicHomeAdaptor = new ActionsLmdDynamicInventoryAdapter(this, dynamicArrayLists);
            rv_dynamic.setAdapter(dynamicHomeAdaptor);



        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void setInitData() {
        dynamicArrayLists.clear();
        String[] name = {getResources().getString(R.string.load_in),getResources().getString(R.string.load_out)};
        String[] id = {"1", "2"};
        String[] desc = {getResources().getString(R.string.load_in_des),
                getResources().getString(R.string.load_out_des)};
        int[] img = {R.drawable.warehouse,R.drawable.loadoutinve};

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
            if (dynamicArrayLists.get(i).isVisible) {
                Alist.add(dynamicArrayLists.get(i));
            }
        }
        return Alist;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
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
        setContentView(R.layout.activity_inventory_home_dynamic_new);

        cast();
        setDynamicRv();
            getLoadInCount();
            getRecentActivity();
            initRecyclerView();
        listeners();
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
        finish();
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

    private void masterdatanotification(String isPage) {
        try{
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void callTransferInHeaderPhp(String isPage) {
        try{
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        try{
        setInitData();
        initValuesToViews();
        getLoadInCount();
        getRecentActivity();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);
            tv_completed = findViewById(R.id.tv_card_1);
            tv_pending = findViewById(R.id.tv_card_2);
            tv_approval = findViewById(R.id.tv_card_3);
            tv_totalLoad = findViewById(R.id.tvTotalLoadsCount);

            View inventoryActions = findViewById(R.id.action_inventory);
            rv_dynamic = inventoryActions.findViewById(R.id.rvActions);
            View recentActivity = findViewById(R.id.recent_activity);
            rvRecentActivity = recentActivity.findViewById(R.id.rvRecentActivity);
            tv_nodata = recentActivity.findViewById(R.id.tv_nodata);

        progressBar = new ProgressBar(this);
        progressBarLog = new ProgressBar(this);
        fadeInAnimation= AnimationUtils.loadAnimation(this,R.anim.dim_and_restore);
        languageManager = new LanguageManager(this);
            if (logFile == null)
                logFile = new LogFile(this);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void initValuesToViews() {
        try{

        tvActivityTitle.setText(getText(R.string.inventory));
        pKeyGR = LoadOutHeaderTableAdapter.getStatus();
        pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();
        pkeyVantovan = TransferOutHeaderTableAdapter.getSingleCheckStatus();
        pKeyInVanToVan = TransferInHeaderTableAdapter.getSingleCheckStatus();
        ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
        BadStockList = BadStockTableAdapter.getAllItems();
        ArrayList<StockDataModel> StockList = new ArrayList<>();
        StockList = StockTableAdapter.getAllItemstock();
            String settings = LoginSharedPref.getRotInvtrans();


            if((Integer.parseInt(pKeyGR) > 0 && Integer.parseInt(pKeyBR) > 0)) {

            dynamicArrayLists.get(0).setEnable(false);
            dynamicArrayLists.get(0).setVisible(true);
            dynamicArrayLists.get(1).setEnable(false);
            dynamicArrayLists.get(1).setVisible(true);
        }
        else if((Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0 )){
            if(BadStockList.size()<=0 && StockList.size()<=0){

                dynamicArrayLists.get(0).setEnable(false);
                dynamicArrayLists.get(0).setVisible(true);
                dynamicArrayLists.get(1).setEnable(false);
                dynamicArrayLists.get(1).setVisible(true);
            }
            else {

                dynamicArrayLists.get(0).setEnable(false);
                dynamicArrayLists.get(0).setVisible(true);
                dynamicArrayLists.get(1).setEnable(false);
                dynamicArrayLists.get(1).setVisible(true);
            }
        }
        else if(BadStockList.size()<=0 && StockList.size()<=0){



        }
        else {
                if(settings.contains("LI")) {
                if ((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    dynamicArrayLists.get(0).setEnable(false);
                    dynamicArrayLists.get(0).setVisible(true);

                } else {
                    dynamicArrayLists.get(0).setEnable(true);
                    dynamicArrayLists.get(0).setVisible(true);
                }
            }
                if(settings.contains("LO")) {
                if ((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    dynamicArrayLists.get(5).setEnable(false);
                    dynamicArrayLists.get(5).setVisible(true);
                } else {
                    dynamicArrayLists.get(5).setEnable(true);
                    dynamicArrayLists.get(5).setVisible(true);
                }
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

            dynamicArrayLists.get(6).setEnable(true);
            dynamicArrayLists.get(6).setVisible(true);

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
        }
        if((Integer.parseInt(pKeyInVanToVan)) > 0) {

            dynamicArrayLists.get(0).setEnable(false);
            dynamicArrayLists.get(0).setVisible(true);
            dynamicArrayLists.get(1).setEnable(false);
            dynamicArrayLists.get(1).setVisible(true);

        }

        if((Integer.parseInt(pkeyVantovan)) > 0) {

            dynamicArrayLists.get(0).setEnable(false);
            dynamicArrayLists.get(0).setVisible(true);
            dynamicArrayLists.get(1).setEnable(false);
            dynamicArrayLists.get(1).setVisible(true);

        }




        dynamicHomeAdaptor.updateList(filterByVisibility());
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void listeners(){

        rlBack.setOnClickListener(view -> {
            finish();
        });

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
                ManualDownload manual = new ManualDownload(InventoryHomeLmdNewDynamicActivity.this, String.valueOf(supplementaryValues), InventoryHomeLmdNewDynamicActivity.activity);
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
                String settings = LoginSharedPref.getRotInvtrans();
                String action = intent.getAction();
                if (action.equals("loadOut")) {
                    unregisterReceiver(broadcast_reciever);
                    if(settings.contains("VT")){
                        callTransferInHeaderPhp(Variables.LOAD_OUT);
                    }else{
                           masterdatanotification(Variables.LOAD_OUT);
                    }



                }
                if (action.equals("loadIn")) {
                    unregisterReceiver(broadcast_reciever);
                    if(settings.contains("VT")){
                        callTransferInHeaderPhp(Variables.LOAD_IN);
                    }else{
                        masterdatanotification(Variables.LOAD_IN);
                    }




                }

            }
            catch (Exception ex)
            {

            }

        }
    };

    private void logFileUpload(String isPage) {
        try{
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
        try{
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
                    String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.SelRecentActivityJson,
                            Constants.JSON_ARRAY_RESULT);
                    recentActivityLists.clear();
                    rvRecentActivity.setVisibility(View.VISIBLE);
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
                if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)){
                    Intent intent = new Intent(InventoryHomeLmdNewDynamicActivity.this, LoadRequestActivity.class);
                    startActivity(intent);
                }
                else {
                    Bundle bundle = new Bundle();
                    bundle.putString("pageType", String.valueOf(supplementary));
                    EmployeeCodeLmdNewFragment employeeDialog = new EmployeeCodeLmdNewFragment();
                    employeeDialog.setArguments(bundle);
                    employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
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
                    if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)){
                        Intent intent = new Intent(InventoryHomeLmdNewDynamicActivity.this, LoadRequestActivity.class);
                        startActivity(intent);
                    }

                    else{
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
                        EmployeeCodeLmdNewFragment employeeDialog = new EmployeeCodeLmdNewFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                }
                progressBar.dismiss();

            }
        }
        if (String.valueOf(tag).equals(UploadDbAndLogTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                Toast.makeText(this, getResources().getString(R.string.Log_file_upload_failed), Toast.LENGTH_SHORT).show();
                if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)){
                    Intent intent = new Intent(InventoryHomeLmdNewDynamicActivity.this, LoadRequestActivity.class);
                    startActivity(intent);
                }
                else {
                    Bundle bundle = new Bundle();
                    bundle.putString("pageType", String.valueOf(supplementary));
                    EmployeeCodeLmdNewFragment employeeDialog = new EmployeeCodeLmdNewFragment();
                    employeeDialog.setArguments(bundle);
                    employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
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
                if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)){
                    Intent intent = new Intent(InventoryHomeLmdNewDynamicActivity.this, LoadRequestActivity.class);
                    startActivity(intent);
                }else {
                    Bundle bundle = new Bundle();
                    bundle.putString("pageType", String.valueOf(supplementary));
                    EmployeeCodeLmdNewFragment employeeDialog = new EmployeeCodeLmdNewFragment();
                    employeeDialog.setArguments(bundle);
                    employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                }
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.UpdateMasterDataNotificationJson,
                        Constants.JSON_ARRAY_RESULT);
                if(res[0][1].contains("Success")){
                    manualandUpdateFlag = "N";
                    progressBar.dismiss();
                    if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)){
                        Intent intent = new Intent(InventoryHomeLmdNewDynamicActivity.this, LoadRequestActivity.class);
                        startActivity(intent);
                    }

                    else {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
                        EmployeeCodeLmdNewFragment employeeDialog = new EmployeeCodeLmdNewFragment();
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void updateMasterdatanotification(String mdnId,String isPage) {
        try{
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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

    @Override
    public void finished(String page) {
        if(manualandUpdateFlag.equals("N")) {
            manualandUpdateFlag = "Y";
            updateMasterdatanotification(mdnId, page);
        }
    }

    @Override
    public void OnClick(String id) {
       try{
        switch (id) {
            case "1": {

//                String isItemExits = RouteItemsTableAdapter.isItemExits();
//                if (isItemExits.equals("1")) {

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

                        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                        if (status.isConnected() != null) {
                            DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryHomeLmdNewDynamicActivity.this, "loadIn", InventoryHomeLmdNewDynamicActivity.activity);
                            dataSynchronizing.callAllOfflineData();
                        } else {
                            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                        }
                    }
//                } else {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.There_is_no_data_in_items_master_Please_download_item_master_again),
//                            getResources().getString(R.string.ok), "", "", null);
//                }


            }
            break;

            case "2": {
                //cvLoadOut.setOnClickListener(v -> {
                //  cvLoadOut.startAnimation(fadeInAnimation);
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
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryHomeLmdNewDynamicActivity.this, "loadOut", InventoryHomeLmdNewDynamicActivity.activity);
                        dataSynchronizing.callAllOfflineData();
                    } else {
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                    }

                }
            }
            break;
//

        }
       } catch (Exception ex) {
           ex.printStackTrace();
           StackTraceElement element = ex.getStackTrace()[0];
           String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
           String fullMessage = String.valueOf(ex) + "\n" + location;
           showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
