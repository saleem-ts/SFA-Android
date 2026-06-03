package com.product.sfa.lmd.Inventory;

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

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.DataSynchronizing;
import com.product.sfa.ManualDownload;
import com.product.sfa.R;
import com.product.sfa.inventory.DynamicInventoryListener;
import com.product.sfa.inventory.InventoryActivity;
import com.product.sfa.inventory.loadRequest.LoadRequestActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.EmployeeCodeLmdNewFragment;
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

public class InventoryHomeDynamicActivity extends AppCompact implements DynamicInventoryListener, CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack, ManualDownload.ManualDownloadComplete {

//    CardView cvLoadIn,cvLoadOut,cvVanStock,cvLoadTransfer,cvLoadRequest,cvVantovan,cvInventoryReconfirmation;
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
    InventoryHomeDynamicAdapter dynamicHomeAdaptor;
    private ArrayList<InventoryDynamicArrayList> dynamicArrayLists = new ArrayList<>();

    String cusShortName;


    public void setDynamicRv() {
        try{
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
        dynamicHomeAdaptor = new InventoryHomeDynamicAdapter(this, dynamicArrayLists);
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
        int[] img = {R.drawable.loadin,R.drawable.loadout};

        for (int i = 0; i < id.length; i++) {
            InventoryDynamicArrayList list = new InventoryDynamicArrayList();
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

    private ArrayList<InventoryDynamicArrayList> filterByVisibility() {
        ArrayList<InventoryDynamicArrayList> Alist = new ArrayList<>();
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
        setContentView(R.layout.activity_inventory_home_dynamic);

        cast();
        setDynamicRv();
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
        progressBar = new ProgressBar(this);
        progressBarLog = new ProgressBar(this);
        fadeInAnimation= AnimationUtils.loadAnimation(this,R.anim.dim_and_restore);
        languageManager = new LanguageManager(this);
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

//            dynamicArrayLists.get(5).setEnable(false);

//            if(LoginSharedPref.getIsLoadTransafer().equals("Y"))
//            {
//                if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
//                    dynamicArrayLists.get(1).setEnable(false);
//                    dynamicArrayLists.get(1).setVisible(true);
//                }else {
//
//                    dynamicArrayLists.get(1).setEnable(true);
//                    dynamicArrayLists.get(1).setVisible(true);
//                }
//            }
//            else
//            {
//
//                dynamicArrayLists.get(1).setEnable(false);
//                dynamicArrayLists.get(1).setVisible(false);
//            }

//            if(LoginSharedPref.getIsLoadReq().equals("Y"))
//            {
//                if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
//
//                    dynamicArrayLists.get(4).setEnable(false);
//                    dynamicArrayLists.get(4).setVisible(true);
//                }else {
//                    dynamicArrayLists.get(4).setEnable(true);
//                    dynamicArrayLists.get(4).setVisible(true);
//                }
//            }
//            else
//            {
//                dynamicArrayLists.get(4).setEnable(false);
//                dynamicArrayLists.get(4).setVisible(false);
//            }

//            if(LoginSharedPref.getEnableVantovan().equals("Y"))
//            {
//                dynamicArrayLists.get(2).setEnable(true);
//                dynamicArrayLists.get(2).setVisible(true);
//            }
//            else
//            {
//                dynamicArrayLists.get(2).setEnable(false);
//                dynamicArrayLists.get(2).setVisible(false);
//            }
//            if(LoginSharedPref.getRot_EnableCoupon().equals("Y"))
//            {
//                dynamicArrayLists.get(7).setEnable(true);
//                dynamicArrayLists.get(7).setVisible(true);
//            }
//            else
//            {
//
//                dynamicArrayLists.get(7).setVisible(false);
//                dynamicArrayLists.get(7).setEnable(false);
//
//            }

        }
        else {
            String settings=LoginSharedPref.getRotInvtrans();
            if(settings.contains("LO") ){
                if ((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    dynamicArrayLists.get(0).setEnable(false);
                    dynamicArrayLists.get(0).setVisible(true);

                } else {
                    dynamicArrayLists.get(0).setEnable(true);
                    dynamicArrayLists.get(0).setVisible(true);
                }
            }
            if(settings.contains("LO") ){
                if ((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    dynamicArrayLists.get(5).setEnable(false);
                    dynamicArrayLists.get(5).setVisible(true);
                } else {
                    dynamicArrayLists.get(5).setEnable(true);
                    dynamicArrayLists.get(5).setVisible(true);
                }
            }
//            if(LoginSharedPref.getrot_IsInventory().equals("Y")) {
//                if ((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
//                    dynamicArrayLists.get(3).setEnable(false);
//                    dynamicArrayLists.get(3).setVisible(true);
//                } else {
//                    dynamicArrayLists.get(3).setEnable(true);
//                    dynamicArrayLists.get(3).setVisible(true);
//                }
//            }

            if(LoginSharedPref.getIsLoadTransafer().equals("Y"))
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

            if(LoginSharedPref.getIsLoadReq().equals("Y"))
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

            if(LoginSharedPref.getEnableVantovan().equals("Y"))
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

            if(LoginSharedPref.getRot_EnableCoupon().equals("Y"))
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
//            }
        }
        if((Integer.parseInt(pKeyInVanToVan)) > 0) {

            dynamicArrayLists.get(0).setEnable(false);
            dynamicArrayLists.get(0).setVisible(true);
            dynamicArrayLists.get(1).setEnable(false);
            dynamicArrayLists.get(1).setVisible(true);
//            dynamicArrayLists.get(2).setEnable(true);
//            dynamicArrayLists.get(2).setVisible(true);
//            dynamicArrayLists.get(3).setEnable(false);
//            dynamicArrayLists.get(3).setVisible(true);
//            dynamicArrayLists.get(4).setEnable(false);
//            dynamicArrayLists.get(4).setVisible(true);
//            dynamicArrayLists.get(5).setEnable(false);
//            dynamicArrayLists.get(4).setVisible(true);
//            dynamicArrayLists.get(6).setEnable(true);
//            dynamicArrayLists.get(6).setVisible(true);

//            if(LoginSharedPref.getRot_EnableCoupon().equals("Y"))
//            {
//                dynamicArrayLists.get(7).setEnable(true);
//                dynamicArrayLists.get(7).setVisible(true);
//            }
//            else
//            {
//
//                dynamicArrayLists.get(7).setVisible(false);
//                dynamicArrayLists.get(7).setEnable(false);
//            }
        }

        if((Integer.parseInt(pkeyVantovan)) > 0) {

            dynamicArrayLists.get(0).setEnable(false);
            dynamicArrayLists.get(0).setVisible(true);
            dynamicArrayLists.get(1).setEnable(false);
            dynamicArrayLists.get(1).setVisible(true);
//            dynamicArrayLists.get(2).setEnable(true);
//            dynamicArrayLists.get(2).setVisible(true);
//            dynamicArrayLists.get(3).setEnable(false);
//            dynamicArrayLists.get(3).setVisible(true);
//            dynamicArrayLists.get(4).setEnable(false);
//            dynamicArrayLists.get(4).setVisible(true);
//            dynamicArrayLists.get(5).setEnable(false);
//            dynamicArrayLists.get(4).setVisible(true);
//            dynamicArrayLists.get(6).setEnable(true);
//            dynamicArrayLists.get(6).setVisible(true);
//            if(LoginSharedPref.getRot_EnableCoupon().equals("Y"))
//            {
//                  dynamicArrayLists.get(7).setEnable(true);
//                    dynamicArrayLists.get(7).setVisible(true);
//            }
//            else
//            {
//
//                dynamicArrayLists.get(7).setVisible(false);
//                dynamicArrayLists.get(7).setEnable(false);
//            }
        }

//        if(LoginSharedPref.getIsLoadTransafer().equals("Y"))
//        {
//            dynamicArrayLists.get(1).setEnable(true);
//            dynamicArrayLists.get(1).setVisible(true);
//        }
//        else
//        {
//            dynamicArrayLists.get(1).setEnable(false);
//            dynamicArrayLists.get(1).setVisible(false);
//        }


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
                ManualDownload manual = new ManualDownload(InventoryHomeDynamicActivity.this, String.valueOf(supplementaryValues), InventoryHomeDynamicActivity.activity);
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
                if (action.equals("loadOut")) {
                    unregisterReceiver(broadcast_reciever);
                    String settings=LoginSharedPref.getRotInvtrans();
                    if(settings.contains("VT") ){
                        callTransferInHeaderPhp(Variables.LOAD_OUT);
                    }else{
                           masterdatanotification(Variables.LOAD_OUT);
                    }



                }
                if (action.equals("loadIn")) {
                    unregisterReceiver(broadcast_reciever);
                    String settings=LoginSharedPref.getRotInvtrans();
                    if(settings.contains("VT") ){
                        callTransferInHeaderPhp(Variables.LOAD_IN);
                    }else{
                        masterdatanotification(Variables.LOAD_IN);
                    }




                }
//                if (action.equals("loadTransfer")) {
//                    unregisterReceiver(broadcast_reciever);
//                    if(LoginSharedPref.getEnableVantovan().equals("Y")){
//                        callTransferInHeaderPhp(Variables.LOAD_TRANSFER);
//                    }else{
//                        masterdatanotification(Variables.LOAD_TRANSFER);
//                    }
//
//
//
//                }
//                if (action.equals("inventoryReconfirmation")) {
//                    unregisterReceiver(broadcast_reciever);
//                    if(LoginSharedPref.getEnableVantovan().equals("Y")){
//                        callTransferInHeaderPhp(Variables.INVENTORY_RECONFIRMATION);
//                    }else{
//                        masterdatanotification(Variables.INVENTORY_RECONFIRMATION);
//                    }
//
//
//
//                }

//                if (action.equals("loadRequest")) {
//                    unregisterReceiver(broadcast_reciever);
//
//                    if(LoginSharedPref.getEnableVantovan().equals("Y")){
//                        callTransferInHeaderPhp(Variables.LOAD_REQUEST);
//                    }else{
//                        masterdatanotification(Variables.LOAD_REQUEST);
//                    }
//                }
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
        if (tag == masterDataNotificationTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                progressBar.dismiss();
                if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)){
                    Intent intent = new Intent(InventoryHomeDynamicActivity.this, LoadRequestActivity.class);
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
                        Intent intent = new Intent(InventoryHomeDynamicActivity.this, LoadRequestActivity.class);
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
                    Intent intent = new Intent(InventoryHomeDynamicActivity.this, LoadRequestActivity.class);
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
                    Intent intent = new Intent(InventoryHomeDynamicActivity.this, LoadRequestActivity.class);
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
                        Intent intent = new Intent(InventoryHomeDynamicActivity.this, LoadRequestActivity.class);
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
                            DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryHomeDynamicActivity.this, "loadIn", InventoryHomeDynamicActivity.activity);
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
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryHomeDynamicActivity.this, "loadOut", InventoryHomeDynamicActivity.activity);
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
}
