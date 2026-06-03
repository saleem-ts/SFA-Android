package com.product.sfa.inventory;

import androidx.cardview.widget.CardView;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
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
import com.product.sfa.inventory.VanToVanTransfer.VanToVanTransferActivity;
import com.product.sfa.inventory.coupons.CouponsActivity;
import com.product.sfa.inventory.coupons.CouponsNewActivity;
import com.product.sfa.inventory.loadRequest.LoadRequestActivity;
import com.product.sfa.inventory.vanstock.VanStockActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;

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

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.UpdateMasterDataNotificationTag;
import static com.product.sfa.utils.volley.Constants.masterDataNotificationTag;
import static com.product.sfa.utils.volley.Constants.transferInHeaderTag;

public class InventoryActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack, ManualDownload.ManualDownloadComplete {

    CardView cvLoadIn,cvLoadOut,cvVanStock,cvLoadTransfer,cvLoadRequest,cvVantovan,cvInventoryReconfirmation,cvCoupon;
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
    private static InventoryActivity activity;
    Animation fadeInAnimation;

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
        setContentView(R.layout.activity_inventory);

        cast();
        listeners();
//        masterdatanotification();

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

    }

    @Override
    public void onBackPressed() {
        finish();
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
        initValuesToViews();

    }

    private void cast() {
        try{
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
        cvCoupon = findViewById(R.id.cv_coupons_inventory);
        rl_title = albView.findViewById(R.id.rl_title);
        progressBar = new ProgressBar(this);
        fadeInAnimation= AnimationUtils.loadAnimation(this,R.anim.dim_and_restore);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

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
        //StockList = StockTableAdapter.getAllItems();
        StockList = StockTableAdapter.getAllItemstock();
        //cvVantovan.setAlpha(0.5f);
        //cvVantovan.setEnabled(false);
        if((Integer.parseInt(pKeyGR) > 0 && Integer.parseInt(pKeyBR) > 0)) {
            cvLoadOut.setAlpha(0.5f);
            cvLoadOut.setEnabled(false);
            cvLoadIn.setAlpha(0.5f);
            cvLoadIn.setEnabled(false);
            cvLoadTransfer.setAlpha(0.5f);
            cvLoadTransfer.setEnabled(false);
            cvLoadRequest.setAlpha(0.5f);
            cvLoadRequest.setEnabled(false);
            cvVanStock.setAlpha(0.5f);
            cvVanStock.setEnabled(false);
            cvVantovan.setAlpha(0.5f);
            cvVantovan.setEnabled(false);
            cvInventoryReconfirmation.setAlpha(0.5f);
            cvInventoryReconfirmation.setEnabled(false);

        }
        else if((Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0 )){
            if(BadStockList.size()<=0 && StockList.size()<=0){
                cvLoadOut.setAlpha(0.5f);
                cvLoadOut.setEnabled(false);
                cvLoadIn.setAlpha(0.5f);
                cvLoadIn.setEnabled(false);
                cvLoadTransfer.setAlpha(0.5f);
                cvLoadTransfer.setEnabled(false);
                cvLoadRequest.setAlpha(0.5f);
                cvLoadRequest.setEnabled(false);
                cvVanStock.setAlpha(0.5f);
                cvVanStock.setEnabled(false);
                cvVantovan.setAlpha(0.5f);
                cvVantovan.setEnabled(false);
                cvInventoryReconfirmation.setAlpha(0.5f);
                cvInventoryReconfirmation.setEnabled(false);
            }
            else {
                cvLoadIn.setAlpha(0.5f);
                cvLoadIn.setEnabled(false);
                cvLoadTransfer.setAlpha(0.5f);
                cvLoadTransfer.setEnabled(false);
                cvLoadRequest.setAlpha(0.5f);
                cvLoadRequest.setEnabled(false);
                cvVanStock.setAlpha(0.5f);
                cvVanStock.setEnabled(false);
                cvVantovan.setAlpha(0.5f);
                cvVantovan.setEnabled(false);
                cvInventoryReconfirmation.setAlpha(0.5f);
                cvInventoryReconfirmation.setEnabled(false);
            }
        }
        else if(BadStockList.size()<=0 && StockList.size()<=0){
            cvLoadOut.setAlpha(0.5f);
            cvLoadOut.setEnabled(false);
            if(LoginSharedPref.getIsLoadTransafer().equals("Y"))
            {
                if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    cvLoadTransfer.setAlpha(0.5f);
                    cvLoadTransfer.setEnabled(false);
                }else {
                    cvLoadTransfer.setAlpha(1.f);
                    cvLoadTransfer.setEnabled(true);
                }
            }
            else
            {
                cvLoadTransfer.setAlpha(0.5f);
                cvLoadTransfer.setEnabled(false);
            }

            if(LoginSharedPref.getIsLoadReq().equals("Y"))
            {
                if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    cvLoadRequest.setAlpha(0.5f);
                    cvLoadRequest.setEnabled(false);
                }else {
                    cvLoadRequest.setAlpha(1.f);
                    cvLoadRequest.setEnabled(true);
                }
            }
            else
            {
                cvLoadRequest.setAlpha(0.5f);
                cvLoadRequest.setEnabled(false);
            }

            if(LoginSharedPref.getEnableVantovan().equals("Y"))
            {
                cvVantovan.setAlpha(1.f);
                cvVantovan.setEnabled(true);
                cvVantovan.setVisibility(View.VISIBLE);

            }
            else
            {
                cvVantovan.setAlpha(0.5f);
                cvVantovan.setEnabled(false);
                cvVantovan.setVisibility(View.GONE);
            }

        }
        else {
            if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                cvLoadIn.setAlpha(0.5f);
                cvLoadIn.setEnabled(false);
                cvLoadOut.setAlpha(0.5f);
                cvLoadOut.setEnabled(false);
                cvInventoryReconfirmation.setAlpha(0.5f);
                cvInventoryReconfirmation.setEnabled(false);
            }else {
                cvLoadIn.setAlpha(1.f);
                cvLoadIn.setEnabled(true);
                cvLoadOut.setAlpha(1.f);
                cvLoadOut.setEnabled(true);
                cvInventoryReconfirmation.setAlpha(1.f);
                cvInventoryReconfirmation.setEnabled(true);
            }
            if(LoginSharedPref.getIsLoadTransafer().equals("Y"))
            {
                if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    cvLoadTransfer.setAlpha(0.5f);
                    cvLoadTransfer.setEnabled(false);
                }else {
                    cvLoadTransfer.setAlpha(1.f);
                    cvLoadTransfer.setEnabled(true);
                }
            }
            else
            {
                cvLoadTransfer.setAlpha(0.5f);
                cvLoadTransfer.setEnabled(false);
            }

            if(LoginSharedPref.getIsLoadReq().equals("Y"))
            {
                if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                    cvLoadRequest.setAlpha(0.5f);
                    cvLoadRequest.setEnabled(false);
                }else {
                    cvLoadRequest.setAlpha(1.f);
                    cvLoadRequest.setEnabled(true);
                }
            }
            else
            {
                cvLoadRequest.setAlpha(0.5f);
                cvLoadRequest.setEnabled(false);
            }

            if(LoginSharedPref.getEnableVantovan().equals("Y"))
            {
                cvVantovan.setAlpha(1.f);
                cvVantovan.setEnabled(true);
            }
            else
            {
                cvVantovan.setAlpha(0.5f);
                cvVantovan.setEnabled(false);
            }

//            if((Integer.parseInt(pkeyVantovan)) > 0) {
//                cvVanStock.setAlpha(0.5f);
//                cvVanStock.setEnabled(false);
//            }else {
                cvVanStock.setAlpha(1.f);
                cvVanStock.setEnabled(true);
//            }
        }
        if((Integer.parseInt(pKeyInVanToVan)) > 0) {
            cvLoadOut.setAlpha(0.5f);
            cvLoadOut.setEnabled(false);
            cvLoadIn.setAlpha(0.5f);
            cvLoadIn.setEnabled(false);
            cvLoadTransfer.setAlpha(0.5f);
            cvLoadTransfer.setEnabled(false);
            cvLoadRequest.setAlpha(0.5f);
            cvLoadRequest.setEnabled(false);
            cvInventoryReconfirmation.setAlpha(0.5f);
            cvInventoryReconfirmation.setEnabled(false);
            cvVanStock.setAlpha(1.f);
            cvVanStock.setEnabled(true);
            cvVantovan.setAlpha(1.f);
            cvVantovan.setEnabled(true);
        }

        if((Integer.parseInt(pkeyVantovan)) > 0) {
            cvLoadOut.setAlpha(0.5f);
            cvLoadOut.setEnabled(false);
            cvLoadIn.setAlpha(0.5f);
            cvLoadIn.setEnabled(false);
            cvLoadTransfer.setAlpha(0.5f);
            cvLoadTransfer.setEnabled(false);
            cvLoadRequest.setAlpha(0.5f);
            cvLoadRequest.setEnabled(false);
            cvVanStock.setAlpha(1.f);
            cvVanStock.setEnabled(true);
            cvVantovan.setAlpha(1.f);
            cvVantovan.setEnabled(true);
            cvInventoryReconfirmation.setAlpha(0.5f);
            cvInventoryReconfirmation.setEnabled(false);
        }


        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

    }
    private void listeners(){
        try{

        rlBack.setOnClickListener(view -> {
            finish();
        });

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
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryActivity.this, "loadIn", InventoryActivity.activity);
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
                    DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryActivity.this, "loadOut",InventoryActivity.activity);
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
            Intent intent = new Intent(InventoryActivity.this, VanStockActivity.class);
            startActivity(intent);
        });
        cvCoupon.setOnClickListener(view ->{
            cvCoupon.startAnimation(fadeInAnimation);
            Intent intent = new Intent(InventoryActivity.this, CouponsNewActivity.class);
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
                    DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryActivity.this, "loadTransfer",InventoryActivity.activity);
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
                    DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryActivity.this, "loadRequest",InventoryActivity.activity);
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
                Intent intent = new Intent(InventoryActivity.this, VanToVanTransferActivity.class);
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
                    DataSynchronizing dataSynchronizing = new DataSynchronizing(InventoryActivity.this, "inventoryReconfirmation",InventoryActivity.activity);
                    dataSynchronizing.callAllOfflineData();
                } else {
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                }
            }


        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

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


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try{
        if(String.valueOf(tag).equals("manualDownload")){
            for (int i = 0; i < Variables.getManualDownloadDataTags().length; i++) {
                PHPMasterDataTableAdapter.updateTagOfMasterTable(Variables.getManualDownloadDataTags()[i], "N");
            }
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                ManualDownload manual = new ManualDownload(InventoryActivity.this, String.valueOf(supplementaryValues),InventoryActivity.activity);
                manual.checkThenInsertMasterPHPTagsToDB();


            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }

        }
         } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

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
                    if(LoginSharedPref.getEnableVantovan().equals("Y")){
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
            }
            catch (Exception ex)
            {

            }

        }
    };

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

     try{   if (tag == masterDataNotificationTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                progressBar.dismiss();
                if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)){
                    Intent intent = new Intent(InventoryActivity.this, LoadRequestActivity.class);
                    startActivity(intent);
                }
//                else if(supplementary.equals("IR")) {
//                    Intent intent = new Intent(this, InventoryReconfirmationHeaderActivity.class);
//                    startActivity(intent);
//
//                }
                else {
                    Bundle bundle = new Bundle();
                    bundle.putString("pageType", String.valueOf(supplementary));
                    EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                    employeeDialog.setArguments(bundle);
                    employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                }

            }
            else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.masterDataNotificationJson,
                        Constants.JSON_ARRAY_RESULT);

                if (res[0][3].contains("Y")) {
                    mdnId = res[0][0];
                    if(String.valueOf(supplementary).equals(Variables.LOAD_IN)){
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_loadin),
                                getResources().getString(R.string.manual_download),getResources().getString(R.string.cancel), "manualDownload",String.valueOf(supplementary));
                    }
                    else if(String.valueOf(supplementary).equals(Variables.LOAD_OUT)){
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_loadout),
                                getResources().getString(R.string.manual_download),getResources().getString(R.string.cancel), "manualDownload",String.valueOf(supplementary));
                    }
                    else if(String.valueOf(supplementary).equals(Variables.LOAD_TRANSFER)){
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_loadTransfer),
                                getResources().getString(R.string.manual_download),getResources().getString(R.string.cancel), "manualDownload",String.valueOf(supplementary));
                    }
                    else if(String.valueOf(supplementary).equals(Variables.INVENTORY_RECONFIRMATION)){
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_inventory_reconfirmation),
                                getResources().getString(R.string.manual_download),getResources().getString(R.string.cancel), "manualDownload",String.valueOf(supplementary));
                    }
                    else if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)){
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_loadTransfer),
                                getResources().getString(R.string.manual_download),getResources().getString(R.string.cancel), "manualDownload",String.valueOf(supplementary));
                    }


                }
                else {
                    if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)){
                        Intent intent = new Intent(InventoryActivity.this, LoadRequestActivity.class);
                        startActivity(intent);
                    }
//                    else if(supplementary.equals("IR")) {
//                        Intent intent = new Intent(this, InventoryReconfirmationHeaderActivity.class);
//                        startActivity(intent);
//
//                    }
                    else{
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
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
        if (tag == Constants.UpdateMasterDataNotificationTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                progressBar.dismiss();
                if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)){
                    Intent intent = new Intent(InventoryActivity.this, LoadRequestActivity.class);
                    startActivity(intent);
                }else {
                    Bundle bundle = new Bundle();
                    bundle.putString("pageType", String.valueOf(supplementary));
                    EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                    employeeDialog.setArguments(bundle);
                    employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                }
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.UpdateMasterDataNotificationJson,
                        Constants.JSON_ARRAY_RESULT);
                if(res[0][1].contains("Success")){
                    progressBar.dismiss();
                    if(String.valueOf(supplementary).equals(Variables.LOAD_REQUEST)){
                        Intent intent = new Intent(InventoryActivity.this, LoadRequestActivity.class);
                        startActivity(intent);
                    }
//                    else if(supplementary.equals("IR")) {
//                        Intent intent = new Intent(this, InventoryReconfirmationHeaderActivity.class);
//                        startActivity(intent);
//
//                    }
                    else {
                        Bundle bundle = new Bundle();
                        bundle.putString("pageType", String.valueOf(supplementary));
                        EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                        employeeDialog.setArguments(bundle);
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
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
         showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try{
        if(tag == transferInHeaderTag) {
            masterdatanotification( String.valueOf(supplementary));
        }else if (String.valueOf(tag).equals(masterDataNotificationTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "","");
        }
        else if (String.valueOf(tag).equals(UpdateMasterDataNotificationTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "","");
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

    }

    @Override
    public void finished(String page) {

        updateMasterdatanotification(mdnId,page);
    }
}
