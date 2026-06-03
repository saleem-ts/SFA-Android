package com.product.sfa;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.util.Log;
import android.widget.Toast;

//import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.product.sfa.customer.customeroperation.startexitprocess.StartDayApprovalFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.StartDayListener;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.ItemMappingArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;

import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.FileDownloader;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.AssetLoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponItemMappingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FocTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.AppConfigurationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.AreaListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.AssetTypeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BankListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CurrencyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusMapDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusMapHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusSpecialPriceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusSpecialPriceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerComplaintsTypeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerLicenseExpiryTable;
import com.product.sfa.utils.sqlite.adapter.master.CustomerSequenceTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.GetWebserviceTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTypeAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PHPMasterDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PreviousLoadRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ProductLocationMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RBCouponCountTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrdersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentSalesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteSettingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceChargesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceJobDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SalesPromoAssignItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceRequestMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.StartDayTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SuggestedLoadReqTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.TypeListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.BrochureTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CompetitorActivityTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CompetitorBrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CompetitorsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.ComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerActivityTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerCoolerSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerCoolersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerRequestResponseTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerTasksTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.InnerLocationsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.ProductUomTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponCollectionHeaderTableAdapter;

import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;
import com.product.sfa.utils.sqlite.model.CustomerSequenceDataModel;
import com.product.sfa.utils.sqlite.model.LoadDetailsDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StartdayModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.DatasyncingNew;
import com.product.sfa.utils.volley.ProgressBarNew;
import java.util.Arrays;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.*;
import static com.product.sfa.utils.volley.Constants.CusOrderAmtTag;
import static com.product.sfa.utils.volley.Constants.GetCurrencyMasterTag;
import static com.product.sfa.utils.volley.Constants.InnerLocationsPHP;
import static com.product.sfa.utils.volley.Constants.InnerLocationsRequestKeys;
import static com.product.sfa.utils.volley.Constants.InnerLocationsTag;
import static com.product.sfa.utils.volley.Constants.assetsSurveyTag;
import static com.product.sfa.utils.volley.Constants.competitorActivityPHP;
import static com.product.sfa.utils.volley.Constants.competitorActivityRequestKeys;
import static com.product.sfa.utils.volley.Constants.competitorActivityTag;
import static com.product.sfa.utils.volley.Constants.competitorsPHP;
import static com.product.sfa.utils.volley.Constants.competitorsRequestKeys;
import static com.product.sfa.utils.volley.Constants.competitorsTag;
import static com.product.sfa.utils.volley.Constants.complaintsPHP;
import static com.product.sfa.utils.volley.Constants.complaintsRequestKeys;
import static com.product.sfa.utils.volley.Constants.complaintsTag;
import static com.product.sfa.utils.volley.Constants.customerCoolersPHP;
import static com.product.sfa.utils.volley.Constants.customerCoolersRequestKeys;
import static com.product.sfa.utils.volley.Constants.customerCoolersTag;
import static com.product.sfa.utils.volley.ConstantsNew.InsAppExceptionsRouteSeqPHP;
import static com.product.sfa.utils.volley.ConstantsNew.InsAppExceptionsRouteSeqRequestKeys;
import static com.product.sfa.utils.volley.ConstantsNew.InsAppExceptionsRouteSeqTag;

public class ManualDownload  implements  CustomVolleyRequest.OnCustomVolleyRequestCallBack,CustomAlertDialog.OnAlertButtonClickListeners{
//    ProgressBarNew pbMasterDownload;
 private DatasyncingNew pbMasterDownload; // class-level

    Context context;
    String page,udpId="";
    private int masterPhpCount = 0;
    private String[] masterPHPList;
    public DatasyncingNew progressBar;
    //    public ProgressBarNew progressBar;
    private LogFile logFile;
    private ArrayList<CustomerSequenceDataModel> customerseq = new ArrayList<>();
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    private ArrayList<StartdayModel> startdayModels = new ArrayList<>();
    private ArrayList<CustomerItemDataModel> Cust_item_price_list = new ArrayList<>();
    private ArrayList<LoadDetailsDataModel> item_list = new ArrayList<>();
    ManualDownloadComplete listener;
    String mdnId = "",startDayCalled = "N",seqFlag = "N";
    int startday=0;
    CustomVolleyRequest customVolleyRequest;
    int pagecount=0;
    int count=0;
    LanguageManager languageManager;
    long startTime = 0;
    long totalBytesDownloaded = 0;
    private final Activity activity;

    public ManualDownload(Context context, String page, Activity activity) {
        this.context = context;
        this.page = page;
        this.activity = activity;
        if (logFile == null) {
            logFile = new LogFile(context);
        }

//        progressBar = new ProgressBarNew(context);
//        progressBar.setCancelable(false);
//        pbMasterDownload = new ProgressBarNew(context);
        pbMasterDownload = new DatasyncingNew(context);
        pbMasterDownload.setCancelable(false);
        progressBar = new DatasyncingNew(context);
        progressBar.setCancelable(false);
        languageManager = new LanguageManager(context);

    }

    public void checkThenInsertMasterPHPTagsToDB() {
        //if (!(page.equals("home"))) {
        listener = (ManualDownloadComplete) context;
        // }

        initMasterProgressBar();
        if (Variables.getMasterDataTags().length != PHPMasterDataTableAdapter.getTableCount()) {
            PHPMasterDataTableAdapter.insertMissingMasterPHP(Variables.getMasterDataTags());
        }
        checkEveryMasterDataIsCalled();

    }
    private void initMasterProgressBar() {
        startTime = System.currentTimeMillis();
        totalBytesDownloaded = 0;

        pbMasterDownload.setTitle(context.getResources().getString(R.string.Data_Synchronization));
        pbMasterDownload.setSpeed("speed");
        pbMasterDownload.setDescription(context.getResources().getString(R.string.Syncing_master_list));
        pbMasterDownload.setCancelable(false);
        if(!((AppCompatActivity) context).isFinishing() && !pbMasterDownload.isShowing()) {
            //    if (pbMasterDownload != null && pbMasterDownload.isShowing()){

            this.pbMasterDownload.show();
        }
    }
    private void checkEveryMasterDataIsCalled() {
        if (PHPMasterDataTableAdapter.getNotCalledPHPCount() > 0) {
            masterPhpCount = 0;
            masterPHPList = PHPMasterDataTableAdapter.getNotCalledMasterPHPList();

            for (String tag : masterPHPList) {
                Loggable.d("masterPHPList : " + tag);
            }
//            pbMasterDownload = new DatasyncingNew(context);
            pbMasterDownload.setTotalSteps(masterPHPList.length);
//            pbMasterDownload.show();

            handlePendingMasterPHPCalls();
        } else {
            if (pbMasterDownload != null && pbMasterDownload.isShowing())
                pbMasterDownload.dismiss();
        }
    }
    private void handlePendingMasterPHPCalls() {
        startday = 0;
        StartEndDayProcessSharedPref.setDownloadSuccess("N");

        if (masterPhpCount < masterPHPList.length) {
            // Call the next web service
            callNextMasterPHP(masterPHPList[masterPhpCount]);
        } else {
            // All WS calls completed
            customersequenceinsertion();

            if(masterPhpCount != 0 || !StartEndDayProcessSharedPref.getIsStartDay()) {

                if(!StartEndDayProcessSharedPref.getIsStartDay() && RouteTableAdapter.dataexist() && seqFlag.equals("N")) {
                    if(RouteTableAdapter.isAllInvSeqAndReturnSeqGreaterThanZero()){
                        seqFlag = "N";
                        if(startDayCalled.equals("N")) {
                            startday = 1;
                            StartDayPhpCall();
                        }
                    } else {
                        seqFlag = "Y";
                        String message = RouteTableAdapter.getZeroSequenceMessageIfAny();
                        showAlertDialog(context.getResources().getString(R.string.alert), message,
                                context.getResources().getString(R.string.yes), context.getResources().getString(R.string.no), "sequence");
                    }
                } else {
                    // Start day approved or not needed
                    if(!StartEndDayProcessSharedPref.getStartDayApproval()) {
                        Toast.makeText(context, context.getResources().getString(R.string.Master_syncing_completed), Toast.LENGTH_SHORT).show();
                    }
                   // masterdatanotification();
                }
            }

            /* Resume section start */
            StartEndDayProcessSharedPref.setDownloadSuccess("Y");
            listener.finished(page);
            /* Resume section end */

            // Finally, dismiss the dialog safely
            if(pbMasterDownload != null && pbMasterDownload.isShowing()) {
                pbMasterDownload.dismiss();
            }
        }
    }


    public void customersequenceinsertion() {

        ArrayList<CustomerDataModel> list = CustomerTableAdapter.getAllRouteCustomersforseq();
        if (list.size() != 0) {
            ArrayList<CustomerSequenceDataModel> seqmodel = new ArrayList<>();
            int j=0;
            for (int i = 0; i < list.size(); i++) {
                CustomerSequenceDataModel model = new CustomerSequenceDataModel();
                model.setCusID(list.get(i).getCus_ID());
                if(list.get(i).getIsScheduled().equals("Y")) {
                    model.setSeqno(j + 1);
                    j=j+1;
                }
                else
                {
                    model.setSeqno(0);
                }
                seqmodel.add(model);

            }
            long k= CustomerSequenceTableAdapter.insertCustomerSequence(seqmodel);
        }
    }


    public void Itemsdownload() {
        String json = "";
        try {
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/", "item.json");
            FileInputStream fis = new FileInputStream(file);
            int size = fis.available();
            byte[] buffer = new byte[size];
            fis.read(buffer);
            fis.close();
            json = new String(buffer, "UTF-8");
        } catch (IOException e) {
            e.printStackTrace();

        }


        RouteItemsTableAdapter.insertData(json);
    }

    public void Itemsuomdownload() {
        String json = "";
        try {
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/", "itemuom.json");
            FileInputStream fis = new FileInputStream(file);
            int size = fis.available();
            byte[] buffer = new byte[size];
            fis.read(buffer);
            fis.close();
            json = new String(buffer, "UTF-8");
        } catch (IOException e) {
            e.printStackTrace();

        }


        RouteItemsSelUOMTableAdapter.insertData(json);
    }

    private void StartDayPhpCall() {

        pbMasterDownload.setCancelable(false);
        pbMasterDownload.setTitle(context.getResources().getString(R.string.Please_wait));
        pbMasterDownload.setDescription(context.getResources().getString(R.string.Syncing_Start_day));
//
//
//
//
        if(!((AppCompatActivity) context).isFinishing() && !pbMasterDownload.isShowing()) {
            //    if (pbMasterDownload != null && pbMasterDownload.isShowing()){
            this.pbMasterDownload.show();
        }


            String userID = LoginSharedPref.getUsrId();
        String routeID = LoginSharedPref.getRouteId();
        String datakey = context.getResources().getString(R.string.datakey);
        String routineCheck = "";
        String odoMeter = "";
        String password = "";
        String version = "";
        String geocode = "";
        String Helper1ID = "";
        String Helper2ID = "";
        String VehicleID = "";

//        LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
//        CustomerVisitStatusDataModel model = new CustomerVisitStatusDataModel();
//        model.setTransactionID(transaction_Id);
//        model.setExitGeoCode(geoData.getLatLong());
//        model.setExitGeoCodeName(geoData.getAddress());
//        geoCode = geoData.getLatLong();
        startdayModels.clear();
        startdayModels = StartDayTableAdapter.getstartdaydata();
        if (startdayModels.size() > 0) {
            routineCheck = startdayModels.get(0).getRoutinecheck();
            odoMeter = startdayModels.get(0).getOdometer();
            password = startdayModels.get(0).getPassword();
            version = startdayModels.get(0).getVersion();
            geocode = startdayModels.get(0).getGeocode();
            Helper1ID = startdayModels.get(0).getHelper1ID();
            Helper2ID = startdayModels.get(0).getHelper2ID();
            VehicleID = startdayModels.get(0).getVehicleID();

        }
        new CustomVolleyRequest.Builder()
                .with(context)
                .setUrl(URL + startDayPHP)
                .setKeys(startDayRequestKeys)
                .setValues(new String[]{userID, routeID, password,String.valueOf(BuildConfig.VERSION_CODE),routineCheck,geocode,odoMeter,Helper1ID,Helper2ID,VehicleID,datakey,getDeviceUniqueID(context),LoginSharedPref.getRotCompanyCode(),getDeviceDetail()})
                .setListener(this)
                .setTag(startDayTag)
                .setLogfile(true)
                .start();
        startDayCalled = "Y";
    }
    private void sequenceIssuePhpCall() {
        String message = RouteTableAdapter.getZeroSequenceMessageIfAnySend();
        new CustomVolleyRequest.Builder()
                .with(context)
                .setUrl(URLNEW + InsAppExceptionsRouteSeqPHP)
                .setKeys(InsAppExceptionsRouteSeqRequestKeys)
                .setValues(new String[]{LoginSharedPref.getRouteCode(),message})
                .setListener(this)
                .setTag(InsAppExceptionsRouteSeqTag)
                .setLogfile(true)
                .start();
    }
    private void callNextMasterPHP(String tag) {

        switch (tag) {
            case routeCustomerTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.customers));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + routeCustomerPHP)
                        .setListener(this)
                        .setKeys(routeCustomerRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(routeCustomerTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("rcs_Signature,rcs_IsSignatureInvoice,rcs_IsSignatureAR")
                        .start();
            }
            break;
            case transactionsequenceTag: {

                pbMasterDownload.setDescription(context.getResources().getString(R.string.Route_Setup));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + transactionsequencePHP)
                        .setListener(this)
                        .setKeys(transactionsequenceRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), context.getString(R.string.datakey)})
                        .setTag(transactionsequenceTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case delrouteCustomerTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.customers));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + delrouteCustomerPHP)
                        .setListener(this)
                        .setKeys(routeCustomerRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(delrouteCustomerTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("rcs_Signature,rcs_IsSignatureInvoice,rcs_IsSignatureAR")
                        .start();
            }
            break;
            case fsrouteCustomerTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.customers));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + fsrouteCustomerPHP)
                        .setListener(this)
                        .setKeys(fsrouteCustomerKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId()
                        })
                        .setTag(fsrouteCustomerTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("rcs_Signature,rcs_IsSignatureInvoice,rcs_IsSignatureAR")
                        .start();
            }
            break;
//            case GetTransactionTag: {
//                pbMasterDownload.setDescription(context.getResources().getString(R.string.Syncing_customers));
//                new CustomVolleyRequest.Builder()
//                        .with(context)
//                        .setUrl(URL + GetTransactionPHP)
//                        .setListener(this)
//                        .setKeys(GetTransactionKeys)
//                        .setValues(new String[]{
//                                context.getString(R.string.datakey)
//                        })
//                        .setTag(GetTransactionTag)
//                        .setLogfile(true)
//                        .setFullResponsePrint(false)
//                        .setExcludePrinting("rcs_Signature,rcs_IsSignatureInvoice,rcs_IsSignatureAR")
//                        .start();
//            }
//            break;
            case GetTransactionTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.customer));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + GetTransactionPHP)
                        .setListener(this)
                        .setKeys(GetTransactionKeys)
                        .setValues(new String[]{

                        })
                        .setTag(GetTransactionTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("")
                        .start();
            }
            break;

            case GetCouponSecurityHeaderTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Syncing_coupon_data));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + GetCouponSecurityHeaderPHP)
                        .setListener(this)
                        .setKeys(GetCouponSecurityHeaderKeys)
                        .setValues(new String[]{
                                "0"
                        })
                        .setTag(GetCouponSecurityHeaderTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("")
                        .start();
            }
            break;
            case GetCouponSecurityDetailsTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Syncing_coupon_data));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + GetCouponSecurityDetailsPHP)
                        .setListener(this)
                        .setKeys(GetCouponSecurityDetailsKeys)
                        .setValues(new String[]{
                                "0"
                        })
                        .setTag(GetCouponSecurityDetailsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("")
                        .start();
            }
            break;

            case GetLMDTransactionTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.customer));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + GetLMDTransactionPHP)
                        .setListener(this)
                        .setKeys(GetLMDTransactionKeys)
                        .setValues(new String[]{

                        })
                        .setTag(GetLMDTransactionTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("")
                        .start();
            }
            break;
            case  GetWebservicesTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.customer));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + GetWebservicesPHP)
                        .setListener(this)
                        .setKeys(GetWebservicesKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteType()
                        })
                        .setTag(GetWebservicesTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("")
                        .start();
            }
            break;
            case  GetAssetLoadInWithStatusTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Syncing_assets));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + GetAssetLoadInWithStatusPhp)
                        .setListener(this)
                        .setKeys(GetAssetLoadInWithStatusKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRotCompanyCode(),LoginSharedPref.getRouteId()
                        })
                        .setTag(GetAssetLoadInWithStatusTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("")
                        .start();
            }
            break;
            case GetCusDocExpiryTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.liExpiry));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + GetCusDocExpiryPHP)
                        .setListener(this)
                        .setKeys(GetCusDocExpiryRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId()
                        })
                        .setTag(GetCusDocExpiryTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("")
                        .start();
            }
            break;

            case settingTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.syncing_route_setting));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + settingPHP)
                        .setListener(this)
                        .setKeys(settingRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getResources().getString(R.string.datakey)
                        })
                        .setTag(settingTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case customerItemUOMTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.customer_items));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + customerItemUOMPHP)
                        .setListener(this)
                        .setKeys(customerItemUOMRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(customerItemUOMTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case suggestedLoadReqTag: {
                Log.d("rot", LoginSharedPref.getRouteId());
                pbMasterDownload.setDescription(context.getResources().getString(R.string.suggested_loadreq_items));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + suggestedLoadReqPHP)
                        .setListener(this)
                        .setKeys(suggestedLoadReqRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(suggestedLoadReqTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case routeItemsUOMTag: {
                Log.d("rot", LoginSharedPref.getRouteId());
                pbMasterDownload.setDescription(context.getResources().getString(R.string.route_items));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + routeItemsUOMPHP)
                        .setListener(this)
                        .setKeys(routeItemsUOMRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),//"1",
                                context.getString(R.string.datakey)
                        })
                        .setTag(routeItemsUOMTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case itemsUOMTag: {
                Log.d("rot", LoginSharedPref.getRouteId());
                pbMasterDownload.setDescription(context.getResources().getString(R.string.route_items));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + itemsUOMPHP)
                        .setListener(this)
                        .setKeys(itemsUOMRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(itemsUOMTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case routeItemsSelUOMTag: {
                Log.d("rot", LoginSharedPref.getRouteId());
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Syncing_route_items_uom)+"-1");
                pagecount=1;
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + routeItemsSelUOMPHP)
                        .setListener(this)
                        .setKeys(routeItemsSelUOMRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),"1",
                                context.getString(R.string.datakey)
                        })
                        .setTag(routeItemsSelUOMTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case RoutePrinterTag: {
                Log.d("rot", LoginSharedPref.getRouteId());
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Syncing_printer));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + RoutePrinterPHP)
                        .setListener(this)
                        .setKeys(RoutePrinterRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(RoutePrinterTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case categoryTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.category_items));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + categoryPHP)
                        .setListener(this)
                        .setKeys(categoryRequestKeys)
                        .setValues(new String[]{
                                context.getString(R.string.datakey)
                        })
                        .setTag(categoryTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case GetServiceQuestionsTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Syncing_quetions));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + GetServiceQuestionsPHP)
                        .setListener(this)
                        .setKeys(GetServiceQuestionsKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId()
                        })
                        .setTag(GetServiceQuestionsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case subCategoryTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.sub_category_items));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + subCategoryPHP)
                        .setListener(this)
                        .setKeys(subCategoryRequestKeys)
                        .setValues(new String[]{
                                context.getString(R.string.datakey)
                        })
                        .setTag(subCategoryTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case RecentOrdersTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.recent_orders));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + RecentOrdersPHP)
                        .setListener(this)
                        .setKeys(RecentOrdersRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(RecentOrdersTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case RecentSalesTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.recent_sales));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + RecentSalesPHP)
                        .setListener(this)
                        .setKeys(RecentSalesRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(RecentSalesTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case RecentOrderDeliveryHeaderTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.recent_order_delivery_header));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + RecentOrderDeliveryHeaderPHP)
                        .setListener(this)
                        .setKeys(RecentOrderDeliveryHeaderRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(RecentOrderDeliveryHeaderTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case RecentOrderDeliveryDetailTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.recent_order_delivery_detail));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + RecentOrderDeliveryDetailPHP)
                        .setListener(this)
                        .setKeys(RecentOrderDeliveryDetailRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(RecentOrderDeliveryDetailTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;


            case reasonTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.reason_details));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + reasonPHP)
                        .setListener(this)
                        .setKeys(reasonRequestKeys)
                        .setValues(new String[]{
                                //   LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(reasonTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
//            case returnItemsTag: {
//                pbMasterDownload.setDescription(context.getResources().getString(R.string.Syncing_return_items_details));
//
//            }
//            break;
//            case SalesPromoAssignItemTag: {
//                pbMasterDownload.setDescription(context.getResources().getString(R.string.Syncing_return_promo_assign_items_details));
//                new CustomVolleyRequest.Builder()
//                        .with(context)
//                        .setUrl(URL + SalesPromoAssignItemPHP)
//                        .setListener(this)
//                        .setKeys(SalesPromoAssignItemRequestKeys)
//                        .setValues(new String[]{
//                                LoginSharedPref.getRouteId(),
//                                context.getString(R.string.datakey)
//                        })
//                        .setTag(SalesPromoAssignItemTag)
//                        .setLogfile(true)
//                        .setFullResponsePrint(false)
//                        .start();
//            }
//            break;
            case FocTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.foc_items_details));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + FocPHP)
                        .setListener(this)
                        .setKeys(FocRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(FocTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case Constants.arCollectionMasterTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.AR_collection));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + arCollectionMasterPHP)
                        .setListener(this)
                        .setKeys(arCollectionMasterRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(arCollectionMasterTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case BankMasterTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Bank_Lists));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + BankMasterPHP)
                        .setListener(this)
                        .setKeys(BankMasterRequestKeys)
                        .setValues(new String[]{
                                context.getString(R.string.datakey)
                        })
                        .setTag(BankMasterTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case BrandTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Brand_Lists));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + BrandPHP)
                        .setListener(this)
                        .setKeys(BrandRequestKeys)
                        .setValues(new String[]{
                                context.getString(R.string.datakey)
                        })
                        .setTag(BrandTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("brd_Image")
                        .start();
            }
            break;
            case ProductLocationTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Location_Lists));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + ProductLocationPHP)
                        .setListener(this)
                        .setKeys(ProductLocationRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(ProductLocationTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;


            case productUomMasterTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Product_UOM));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + productUomMasterPHP)
                        .setListener(this)
                        .setKeys(productUomMasterRequestKeys)
                        .setValues(new String[]{
                                context.getString(R.string.datakey)
                        })
                        .setTag(productUomMasterTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case PromotionTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Promotion_details));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + PromotionPHP)
                        .setListener(this)
                        .setKeys(PromotionRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(PromotionTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case PromoQualificationTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Promotion_Qualification_details));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + PromoQualificationPHP)
                        .setListener(this)
                        .setKeys(PromoQualificationRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(PromoQualificationTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case PromoAssignmentTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Promotion_Assignment_details));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + PromoAssignmentPHP)
                        .setListener(this)
                        .setKeys(PromoAssignmentRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(PromoAssignmentTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case PromoRangeTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Promotion_Range_details));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + PromoRangePHP)
                        .setListener(this)
                        .setKeys(PromoRangeRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(PromoRangeTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case PreLoadRequestTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Previous_Load_Request_details));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + PreLoadRequestPHP)
                        .setListener(this)
                        .setKeys(PreLoadRequestRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(PreLoadRequestTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case AppConfigTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.App_Configuration));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + AppConfigPHP)
                        .setListener(this)
                        .setKeys(AppConfigRequestKeys)
                        .setValues(new String[]{
                                context.getString(R.string.datakey)
                        })
                        .setTag(AppConfigTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case CusOrderAmtTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Cus_Order_Amt));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + CusOrderAmtPHP)
                        .setListener(this)
                        .setKeys(CusOrderAmtRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(CusOrderAmtTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case CusMapHeaderTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Cus_Map_Header));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + CusMapHeaderPHP)
                        .setListener(this)
                        .setKeys(CusMapHeaderRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(CusMapHeaderTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case CusMapDetailTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Cus_Map_Detail));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + CusMapDetailPHP)
                        .setListener(this)
                        .setKeys(CusMapDetailRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(CusMapDetailTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;


            case CusSpecialPriceHeaderTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Cus_Special_Price_Header));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + CusSpecialPriceHeaderPHP)
                        .setListener(this)
                        .setKeys(CusSpecialPriceHeaderRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(CusSpecialPriceHeaderTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case CusSpecialPriceDetailTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Cus_Special_Price_Detail));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + CusSpecialPriceDetailPHP)
                        .setListener(this)
                        .setKeys(CusSpecialPriceDetailRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(CusSpecialPriceDetailTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case typeTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Type_Lists));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + typePHP)
                        .setListener(this)
                        .setKeys(typeRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),context.getString(R.string.datakey)
                        })
                        .setTag(typeTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case areaTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Area_Lists));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + areaPHP)
                        .setListener(this)
                        .setKeys(areaRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(areaTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            //Merchandising
            case selBrochureTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Brochure));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + selBrochurePHP)
                        .setListener(this)
                        .setKeys(selBrochureRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(selBrochureTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case cusTaskTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Task));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + cusTaskPHP)
                        .setListener(this)
                        .setKeys(cusTaskRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(cusTaskTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("cst_ReferenceImage")
                        .start();

            }
            break;

            case CompetitorBrandTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Brand));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + CompetitorBrandPHP)
                        .setListener(this)
                        .setKeys(CompetitorBrandRequestKeys)
                        .setValues(new String[]{
                                context.getString(R.string.datakey)
                        })
                        .setTag(CompetitorBrandTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case customerSurveyTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Survey));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + customerSurveyPHP)
                        .setListener(this)
                        .setKeys(customerSurveyRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(customerSurveyTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case assetsSurveyTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Asset));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + assetsSurveyPHP)
                        .setListener(this)
                        .setKeys(assetsSurveyRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(assetsSurveyTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case AssetTypeTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Asset));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + AssetTypePHP)
                        .setListener(this)
                        .setKeys(AssetTypeKeys)
                        .setValues(new String[]{

                        })
                        .setTag(AssetTypeTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case customerCoolersTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Asset));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + customerCoolersPHP)
                        .setListener(this)
                        .setKeys(customerCoolersRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(customerCoolersTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case GetComplaintTypeTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Complaints));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + GetComplaintTypePHP)
                        .setListener(this)
                        .setKeys(GetComplaintTypeKeys)
                        .setValues(new String[]{
                        })
                        .setTag(GetComplaintTypeTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

//            case GetComplaintsTag: {
//                pbMasterDownload.setDescription(context.getResources().getString(R.string.Syncing_complain));
//                new CustomVolleyRequest.Builder()
//                        .with(context)
//                        .setUrl(URLNEW + GetComplaintsPHP)
//                        .setListener(this)
//                        .setKeys(GetComplaintsKeys)
//                        .setValues(new String[]{
//                        })
//                        .setTag(GetComplaintsTag)
//                        .setLogfile(true)
//                        .setFullResponsePrint(false)
//                        .start();
//
//            }
//            break;

            case InnerLocationsTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.inner_locations));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + InnerLocationsPHP)
                        .setListener(this)
                        .setKeys(InnerLocationsRequestKeys)
                        .setValues(new String[]{
                                context.getString(R.string.datakey)
                        })
                        .setTag(InnerLocationsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;case competitorsTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.customer_competitors));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + competitorsPHP)
                        .setListener(this)
                        .setKeys(competitorsRequestKeys)
                        .setValues(new String[]{
                                context.getString(R.string.datakey)
                        })
                        .setTag(competitorsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;
            case competitorActivityTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.competitor_activities));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + competitorActivityPHP)
                        .setListener(this)
                        .setKeys(competitorActivityRequestKeys)
                        .setValues(new String[]{
                                context.getString(R.string.datakey)
                        })
                        .setTag(competitorActivityTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;


            case complaintsTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.customer_Complaints));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + complaintsPHP)
                        .setListener(this)
                        .setKeys(complaintsRequestKeys)
                        .setValues(new String[]{
                                context.getString(R.string.datakey)
                        })
                        .setTag(complaintsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case requestTypeTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.request_type));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + requestTypePhp)
                        .setListener(this)
                        .setKeys(requestTypeRequestKeys)
                        .setValues(new String[]{context.getString(R.string.datakey)
                        })
                        .setTag(requestTypeTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case CusRequestResponseDetailTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Request_Response));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + selCusRequestResponseDetailPHP)
                        .setListener(this)
                        .setKeys(CusRequestResponseDetailKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),context.getString(R.string.datakey)
                        })
                        .setTag(CusRequestResponseDetailTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("rei_Image,req_ResponseImage")
                        .start();

            }
            break;





            case selRouteTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.routesettings_details));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + selRoutePHP)
                        .setListener(this)
                        .setKeys(selRouteKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                context.getString(R.string.datakey)
                        })
                        .setTag(selRouteTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case CusActivityTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.customer_activities));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URL + CusActivityPHP)
                        .setListener(this)
                        .setKeys(CusActivityRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),context.getString(R.string.datakey)
                        })
                        .setTag(CusActivityTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("cad_ReferenceImage,cai_CaptureImage")
                        .start();

            }
            break;

            case ScheduledReturnTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.return_response));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + ScheduledReturnPHP)
                        .setListener(this)
                        .setKeys(ScheduledReturnRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId()
                        })
                        .setTag(ScheduledReturnTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;


            case DraftTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.draft));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + DraftPHP)
                        .setListener(this)
                        .setKeys(DraftKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId()
                        })
                        .setTag(DraftTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case ReturnPendingDataTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.rb_count));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + ReturnPendingDataPHP)
                        .setListener(this)
                        .setKeys(ReturnPendingDataRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId()
                        })
                        .setTag(ReturnPendingDataTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;
            case GetCustomerCouponDetailTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.coupon_detail));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + GetCustomerCouponDetailPHP)
                        .setListener(this)
                        .setKeys(GetCustomerCouponDetailKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId()
                        })
                        .setTag(GetCustomerCouponDetailTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case GetServiceRequestsTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.service_request));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + GetServiceRequestsPHP)
                        .setListener(this)
                        .setKeys(GetServiceRequestsKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId()
                        })
                        .setTag(GetServiceRequestsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case GetServiceJobsTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.service_job));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + GetServiceJobsPHP)
                        .setListener(this)
                        .setKeys(GetServiceJobsKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId()
                        })
                        .setTag(GetServiceJobsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case GetCouponMasterDetailsTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.coupon));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + GetCouponMasterDetailsPHP)
                        .setListener(this)
                        .setKeys(GetCouponMasterDetailsKeys)
                        .setValues(new String[]{})
                        .setTag(GetCouponMasterDetailsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;
            //LMD Changes
            case  LoadInPreDeliveryInvoiceMasterDataTag: {
                try {
                    pbMasterDownload.setDescription(context.getResources().getString(R.string.loadin));
                }catch(Exception e){

                }
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + LoadInPreDeliveryInvoiceMasterDataPHP)
                        .setTag(Constants.LoadInPreDeliveryInvoiceMasterDataTag)
                        .setListener(this)
                        .setKeys(Constants.LoadInPreDeliveryInvoiceMasterDataRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId()})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            }
            break;

            case CustomerMasterTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Return));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + CustomerMasterPHP)
                        .setListener(this)
                        .setKeys(CustomerMasterRequestKeys)
                        .setValues(new String[]{createCustIDJson(),LoginSharedPref.getUsrId()})
                        .setTag(CustomerMasterTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;
            case SelectRouteItemUOMTag: {

                ArrayList<String> list1 = ScheduledReturnDetailTableAdapter.getAllItemId();
                ArrayList<String> list2 = LoadDetailsTableAdapter.getAllItemId();
                String itemIdList = appendDistinctValues(list1, list2);

                try {
                    pbMasterDownload.setDescription(context.getResources().getString(R.string.item_detail));
                } catch (Exception e) {

                }
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + SelectRouteItemUOMPHP)
                        .setListener(this)
                        .setKeys(SelectRouteItemUOMRequestKeys)
                        .setTag(SelectRouteItemUOMTag)
                        .setValues(new String[]{itemIdList})
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
                // }
            }
            break;
            case SelectAreaTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Area_Lists));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + SelectAreaPHP)
                        .setListener(this)
                        .setKeys(SelectAreaRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId()})
                        .setTag(SelectAreaTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case SelectTypeTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Type_Lists));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + SelectTypePHP)
                        .setListener(this)
                        .setKeys(SelectTypeRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId()})
                        .setTag(SelectTypeTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case ReturnRequestsLMDTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Return));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + ReturnRequestsLMDPHP)
                        .setListener(this)
                        .setKeys(ReturnRequestsLMDKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId()})
                        .setTag(ReturnRequestsLMDTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;
            case GetCurrencyMasterTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.Currency));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + GetCurrencyMasterPhp)
                        .setListener(this)
                        .setKeys(GetCurrencyMasterHeaderKeys)
                        .setValues(new String[]{LoginSharedPref.getRotCompanyCode()})
                        .setTag(GetCurrencyMasterTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case GetFSRouteItemsTag: {
                pbMasterDownload.setDescription(context.getResources().getString(R.string.service_details));
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + GetFSRouteItemsPhp)
                        .setListener(this)
                        .setKeys(GetFSRouteItemsKeys)
                        .setValues(new String[]{"Congif_FS"})
                        .setTag(GetFSRouteItemsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;


            default: {
                masterPhpCount++;
                handlePendingMasterPHPCalls();
            }
            break;


        }
    }
    private String createCustIDJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        try {
            ArrayList<ReturnDataModelNew> cus_list = ScheduledReturnTableAdapter.getAllCusId();
            ArrayList<ReturnDataModelNew> cus_list2 = LoadHeaderTableAdapter.getAllCusId();
//            ArrayList<ReturnDataModel> cus_list3 = ARCollectionTableMasterAdapter.getAllCusId();
            ArrayList<ReturnDataModelNew> mergedList = mergeListsDistinct(cus_list,cus_list2);
            for (int i = 0; i < mergedList.size(); i++) {
                obj = new JSONObject();
                try {
                    obj.put("CusID", mergedList.get(i).getCusId());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
            return String.valueOf(jsonArray);
        }
        catch (Exception ex)
        {
            return String.valueOf(jsonArray);
        }
    }
    private ArrayList<ReturnDataModelNew> mergeListsDistinct(ArrayList<ReturnDataModelNew> list1,ArrayList<ReturnDataModelNew> list2) {
        ArrayList<ReturnDataModelNew> result = new ArrayList<>();

        // Add elements from the first list
        for (ReturnDataModelNew item : list1) {
            if (!result.contains(item)) {
                result.add(item);
            }
        }

        //   Add elements from the second list
        for (ReturnDataModelNew item : list2) {
            if (!result.contains(item)) {
                result.add(item);
            }
        }
//
//        // Add elements from the third list
//        for (ReturnDataModel item : list3) {
//            if (!result.contains(item)) {
//                result.add(item);
//            }
//        }

        return result;
    }

    private String appendDistinctValues(ArrayList<String> list1, ArrayList<String> list2) {
        ArrayList<String> combinedList = new ArrayList<>();
        combinedList.addAll(list1);
        combinedList.addAll(list2);

        HashSet<String> distinctSet = new HashSet<>(combinedList);
        StringBuilder resultBuilder = new StringBuilder();

        for (String item : distinctSet) {
            if (resultBuilder.length() > 0) {
                resultBuilder.append(", ");
            }
            resultBuilder.append(item);
        }

        return resultBuilder.toString();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(context)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }


    //@RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == InsAppExceptionsRouteSeqTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                showAlertDialog(context.getResources().getString(R.string.alert), context.getResources().getString(R.string.Sequence_number_logging_failed),
                        context.getResources().getString(R.string.ok), "", "");
                seqFlag = "N";
            } else {
                seqFlag = "N";
                String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.InsAppExceptionsRouteSeqJson,
                        Constants.JSON_ARRAY_RESULT);

                if (res[0][0].equals("1")) {
                    if(startDayCalled.equals("N")) {
                        startday = 1;
                        StartDayPhpCall();
                    }
                }else {
                    showAlertDialog(context.getResources().getString(R.string.alert), context.getResources().getString(R.string.Sequence_number_logging_failed),
                            context.getResources().getString(R.string.ok), "", "");
                }


            }
        }
        if (tag == startDayTag) {
            // progressBar.dismiss();
            if (response.contains(JSON_NO_DATA)) {
                //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Start_Day_Failed),
                //        getResources().getString(R.string.ok), "", "");

                listener.finished(page);
                // }
//                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
//                    pbMasterDownload.dismiss();
//
//                }
            } else {
                String[][] res = CustomVolleyRequest.returnResponse(response, startDayJson,
                        JSON_ARRAY_RESULT);
                if (res[0][0].equals("0")) {
                    if (logFile != null) {
                        logFile.generateHeadLineLog("Startday nojson");
                        logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                        logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));

                    }
                    listener.finished(page);
                    // }
                    if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                        pbMasterDownload.dismiss();

                    }
                    if(languageManager.getLang().equals("en")) {
                        showAlertDialog(res[0][1], res[0][2],
                                context.getResources().getString(R.string.ok), "", "");
                    }else{
                        showAlertDialog(res[0][1], res[0][5],
                                context.getResources().getString(R.string.ok), "", "");
                    }

                }
                else {
                    StartEndDayProcessSharedPref.setIsStockdata("N");
                    if (res[0][1].contains("Success")) {
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Startday Success");
                            logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                            logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));

                        }
                        StartEndDayProcessSharedPref.setUdpId(res[0][0]);
                        StartEndDayProcessSharedPref.setIsStartDay(true);
                        StartEndDayProcessSharedPref.setUdpId(res[0][0]);
                        StartEndDayProcessSharedPref.setIsSettlementDone(false);
                        StartEndDayProcessSharedPref.setStartDayFlag("N");
                        LoginSharedPref.setIsEndDay(false);

//                        SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
//                        Calendar toCalendar = Calendar.getInstance();
//                        String date = dateFormat.format(toCalendar.getTime());
                        StartEndDayProcessSharedPref.setStartDate(res[0][3]);

//                        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//                        String startDayTime = format.format(new Date());
                        StartEndDayProcessSharedPref.setStartTime(res[0][4]);
//                        if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
//                            pbMasterDownload.dismiss();
//
//                        }

                        masterdatanotification();

//                        Toast.makeText(context, context.getResources().getString(R.string.Master_syncing_completed), Toast.LENGTH_SHORT).show();
//
//                        StartEndDayProcessSharedPref.setDownloadSuccess("Y");
//                        listener.finished(page);
//                        // }
//                        if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
//                            pbMasterDownload.dismiss();
//
//                        }
                    }
                    else if (res[0][1].contains("Already")) {
                        udpId=res[0][0];
                        LogFile logFile = new LogFile(context);
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Startday already");
                            logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                            logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));

                        }
//                        if(LoginSharedPref.getRotEnableDeviceIdApproval().equals("Y")  &&  !(getDeviceUniqueID(context).equals(res[0][6]))){
//                            showAlertDialog(context.getResources().getString(R.string.alert), context.getResources().getString(R.string.your_device_id_does_not_match_with_the_already_started_device_id),
//                                    context.getResources().getString(R.string.yes), context.getResources().getString(R.string.no), "approval");
//
//                        }
//                        else {
                            StartEndDayProcessSharedPref.setUdpId(res[0][0]);
                            StartEndDayProcessSharedPref.setIsStartDay(true);
                            StartEndDayProcessSharedPref.setUdpId(res[0][0]);
                            StartEndDayProcessSharedPref.setIsSettlementDone(false);
                            StartEndDayProcessSharedPref.setStartDayFlag("N");
                            LoginSharedPref.setIsEndDay(false);

                            StartEndDayProcessSharedPref.setStartDate(res[0][3]);
                            StartEndDayProcessSharedPref.setStartTime(res[0][4]);

                            masterdatanotification();
//                        }


                    }
                    else {
                        //showAlertDialog(res[0][1], res[0][2],
                        //        getResources().getString(R.string.ok), "", "");

                        LogFile logFile = new LogFile(context);
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Startday without status");
                            logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                            logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));

                        }
                        listener.finished(page);
                        // }
                        if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                            pbMasterDownload.dismiss();

                        }
                    }
                }
            }
        }
        if (tag == Constants.masterDataNotificationTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
//


                //InsertRouteSetup();

                //modified by Hrishi on02Aor2024 for vanstock download if already downloaded
                //updateMasterdatanotification(mdnId);
                if (!CheckStockExist()) {

                    //InsertVanStock();
                    InsertVanStockNwBatch();

                }

//                if (pbMasterDownload.isShowing()) {
//                    pbMasterDownload.dismiss();
//                }
//                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//                if (status.isConnected() != null) {
//                    ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
//                    manual.checkThenInsertMasterPHPTagsToDB();
//                } else {
//                    showAlertDialog("Alert", "No internet connection",
//                            "Ok", "", "");
//                }
//                LocalBroadcastManager.getInstance(HomeActivity.this).unregisterReceiver(aLBReceiver);
//                if (pbMasterDownload.isShowing()) {
//                    pbMasterDownload.dismiss();
//                }

            } else {
                try {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.masterDataNotificationJson,
                            Constants.JSON_ARRAY_RESULT);
                    mdnId = res[0][0];
//                if (pbMasterDownload.isShowing()) {
//                    pbMasterDownload.dismiss();
//                }
                    if (res[0][4].contains("Y") && !CheckStockExist()) {

                        //InsertVanStock();
                        InsertVanStockNwBatch();

                    } else {
                        //  InsertRouteSetup();
                        updateMasterdatanotification(mdnId);
//                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//                    if (status.isConnected() != null) {
//                        ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
//                        manual.checkThenInsertMasterPHPTagsToDB();
//                    } else {
//                        showAlertDialog("Alert", "No internet connection",
//                                "Ok", "", "");
//                    }
//                    LocalBroadcastManager.getInstance(HomeActivity.this).unregisterReceiver(aLBReceiver);
//                    if (pbMasterDownload.isShowing()) {
//                        pbMasterDownload.dismiss();
//                    }
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("master data notification called : " + masterDataNotificationPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }



            }
        }
        if (tag == SelVanStockTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {

//                if (pbMasterDownload.isShowing()) {
//                    pbMasterDownload.dismiss();
//                }

                //InsertRouteSetup();

                updateMasterdatanotification(mdnId);

//                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//                if (status.isConnected() != null) {
//                    ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
//                    manual.checkThenInsertMasterPHPTagsToDB();
//                } else {
//                    showAlertDialog("Alert", "No internet connection",
//                            "Ok", "", "");
//                }
//                LocalBroadcastManager.getInstance(HomeActivity.this).unregisterReceiver(aLBReceiver);
//                if (pbMasterDownload.isShowing()) {
//                    pbMasterDownload.dismiss();
//                }

            } else {
                try {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelVanStockJson,
                            Constants.JSON_ARRAY_RESULT);

                    StockTableAdapter.InsertAllGRBR(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.SelVanStockJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("vanstock php called : " + SelVanStockPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());

                    }

                }
                // updateMasterdatanotification(mdnId);
//                if (pbMasterDownload.isShowing()) {
//                    pbMasterDownload.dismiss();
//                }
                //InsertRouteSetup();
//                updateMasterdatanotification(mdnId);
                InsertLoadinHeader();


            }
        }
        if (tag == SelVanStockNwTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                updateMasterdatanotification(mdnId);
                //   PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
            } else {
                //CustomerTableAdapter.deleteCustomerData();
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    JSONArray resultArray = jsonObject.getJSONArray("result");
                    StockTableAdapter.InsertAllGRBR(String.valueOf(resultArray));
                } catch (JSONException e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("vanstock batch php called : " + SelVanStockNwPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());

                    }

                }
                InsertLoadinHeader();
            }
        }
        if (tag == SelCouponVanStockTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                updateMasterdatanotification(mdnId);
                openningstockqtyupdation();            }
            else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelCouponVanStockJson, Constants.JSON_ARRAY_RESULT);
                    Log.d("ParsedResponse", Arrays.deepToString(res));
                    if (res.length > 0) {
//                        try {
                        clearData();
                        ArrayList<CouponCollectionDataModel> item_list1 = new ArrayList<>();
                        for (String[] re : res) {
//                                Log.d("LoopCheck", "Processing item: " + Arrays.toString(re));
                            CouponCollectionDataModel model = new CouponCollectionDataModel();
                            model.setCph_ID(re[0]);   //headerid
                            model.setCph_Number(re[1]);   // detail serial id
                            model.setCph_rot_ID(re[2]);  //headerid
                            model.setDate(re[3]);  //couponid
                            model.setTime(re[4]);
                            model.setStatus(re[5]);
                            model.setCpm_Price(re[7]);
                            model.setLeaf_count(re[8]);
                            model.setCpm_Image(re[9]);
                            model.setCpm_ArName(re[10]);
                            item_list1.add(model);
                            processDetailJson(re[6], re[0]);
                        }
                        CouponCollectionHeaderTableAdapter.insertCouponCollectionHeader(item_list1);

                        for (String[] re : res) {
                            processCouponItemMappingJson(re[10], re[2], re[0]);
                        }

//                        }
//                        catch (Exception e) {
//                            Log.e("Error", "Exception in processing response: " + e.getMessage());
//                        }
                    } else {
                        Log.d("LoopCheck", "No data found in res array");
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } catch (Exception  e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("coupon vanstock php called : " + SelCouponVanStockPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());

                    }

                }
                openningstockqtyupdation();
            }
        }
        if (tag == Constants.UpdateMasterDataNotificationTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
//                showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login",null);
//                if (pbMasterDownload.isShowing()) {
//                    pbMasterDownload.dismiss();
//                }
//                openningstockqtyupdation();
                InsertCouponVanStock();
            } else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.UpdateMasterDataNotificationJson,
                            Constants.JSON_ARRAY_RESULT);
//                if (pbMasterDownload.isShowing()) {
//                    pbMasterDownload.dismiss();
//                }
                    if (res[0][1].contains("Success")) {
//                        openningstockqtyupdation();
                        InsertCouponVanStock();
                    } else {
//                        openningstockqtyupdation();
                        InsertCouponVanStock();
                    }
                }
                catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("master notification updating php called : "+UpdateMasterDataNotificationPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());

                    }

                }


            }
        }
        if (tag == OpeningStockNwTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
//                if (pbMasterDownload.isShowing()) {
//                    pbMasterDownload.dismiss();
//                }
//                showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login",null);

                openningbadstockqtyupdation();
//                Toast.makeText(context, context.getResources().getString(R.string.Master_syncing_completed), Toast.LENGTH_SHORT).show();
//                StartEndDayProcessSharedPref.setDownloadSuccess("Y");
//                listener.finished(page);
//                // }
//                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
//                    pbMasterDownload.dismiss();
//
//                }
//                if (pbMasterDownload.isShowing()) {
//                    pbMasterDownload.dismiss();
//                }


            }
            else
            {

//                try {
//                    JSONObject jsonObject = new JSONObject(response);
//                    JSONArray resultArray = jsonObject.getJSONArray("result");
//                    StockTableAdapter.InsertAllGRBR(String.valueOf(resultArray));
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                    if (logFile != null) {
//                        logFile.generateHeadLineLog("opening stock phph called : "+OpeningStockNwPHP);
//                        logFile.generateKeyValueLog("response", response);
//                        logFile.generateKeyValueLog("exception", e.toString());
//
//                    }
//                }


                String[][] res = CustomVolleyRequest.returnResponse(response, OpeningStockNwJson,
                        Constants.JSON_ARRAY_RESULT);


                LogFile logFile = new LogFile(context);
                if (logFile != null) {
                    logFile.generateHeadLineLog("Opening Good stock data -" + res[0][0]);
                    logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                    logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                }


                //"lih_ID",0
                //            "lih_TransID",1
                //            "TransDate",2
                //            "lid_prd_ID",3
                //            "lid_OpenHigherUom",4
                //            "lid_OpenHigherQty",5
                //            "lid_OpenLowerUom",6
                //            "lid_OpenLowerQty"7

//
//                    "HeaderID",0
//                            "TransID",1
//                            "TransDate",2
//                            "RequestDetail

                try {
                    if (!res[0][0].equals("")) {
                        for (String[] re : res) {

                            int batchinsert = 0;
                            int stockInsert = 0;
                            // ✅ NEW FLAG
                            boolean isAllN = true;
                            android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(context).getWritableDatabase();
                            dbOuter.beginTransaction();
                            try {
                            LoadHeaderDataModel model = new LoadHeaderDataModel();
                            model.setLih_TransID(re[1]);
                            model.setDate(re[2]);
                            model.setTime("00:00");
                            model.setStatus("LD");
                            model.setLih_ID(re[0]);
                            int pkey = LoadHeaderTableAdapter.insertAllLoadHeaderDetails(dbOuter,model);
                            if (pkey > 0) {
                                String batchJson = "{\"RequestDetail\":" + re[3] + "}";

                                String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.OpeningStockNwItemJson,
                                        Constants.JSON_ITEM_DETAIL);

                                ArrayList<BatchArrayList> batchArray = new ArrayList<>();

                                ArrayList<LoadDetailsDataModel> Dmodel = new ArrayList<>();
                                for (int i = 0; i < resNew.length; i++) {


                                    LoadDetailsDataModel list = new LoadDetailsDataModel();
                                    list.setLoad_header_id(String.valueOf(pkey));
                                    list.setLoad_id(re[0]);
                                    list.setItem_id(resNew[i][0]);
                                    list.setSys_hi_qty("0");
                                    list.setSys_lo_qty("0");
                                    list.setSys_hi_uom("0");
                                    list.setSys_lo_uom("0");
                                    list.setAdj_hi_qty("0");
                                    list.setAdj_lo_qty("0");
                                    list.setAdj_hi_uom("0");
                                    list.setAdj_lo_uom("0");
                                    list.setLoadin_hi_qty("0");
                                    list.setLoadin_lo_qty("0");
                                    list.setLoadin_hi_uom("0");
                                    list.setLoadin_lo_uom("0");
//                                    int Hloadinqty = Integer.parseInt(resNew[i][2]);
//                                    int Lloadinqty = Integer.parseInt(resNew[i][4]);
//                                    int HloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(resNew[i][0], resNew[i][1]));
//                                    int LloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(resNew[i][0], resNew[i][3]));
//                                    int totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
                                    if(resNew[i][5].equals("Y")) {
                                        double Hloadinqty = Double.parseDouble(resNew[i][2]);
                                        double Lloadinqty = Double.parseDouble(resNew[i][4]);
                                        double HloadinqtyUpc = 0;
                                        double LloadinqtyUpc = 0;
                                        if (resNew[i][8] == null || resNew[i][8].trim().isEmpty()) {
                                            HloadinqtyUpc = 0;
                                        } else {
                                            HloadinqtyUpc = Double.parseDouble(resNew[i][8]);
                                        }
                                        if (resNew[i][9] == null || resNew[i][9].trim().isEmpty()) {
                                            LloadinqtyUpc = 0;
                                        } else {
                                            LloadinqtyUpc = Double.parseDouble(resNew[i][9]);
                                        }
                                        double totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
                                        list.setLoadin_total_qty(String.valueOf(totLoadinQty));
                                        list.setQuantity(String.valueOf(totLoadinQty));
                                    }else {
                                        int Hloadinqty = Integer.parseInt(resNew[i][2]);
                                        int Lloadinqty = Integer.parseInt(resNew[i][4]);
                                        int HloadinqtyUpc = 0;
                                        int LloadinqtyUpc = 0;
                                        if (resNew[i][8] == null || resNew[i][8].trim().isEmpty()) {
                                            HloadinqtyUpc = 0;
                                        } else {
                                            HloadinqtyUpc = Integer.parseInt(resNew[i][8]);
                                        }
                                        if (resNew[i][9] == null || resNew[i][9].trim().isEmpty()) {
                                            LloadinqtyUpc = 0;
                                        } else {
                                            LloadinqtyUpc = Integer.parseInt(resNew[i][9]);
                                        }
                                        int totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
                                        list.setLoadin_total_qty(String.valueOf(totLoadinQty));
                                        list.setQuantity(String.valueOf(totLoadinQty));
                                    }
//                                    HloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(resNew[i][0], resNew[i][1]));
//                                    LloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(resNew[i][0], resNew[i][3]));
                                    list.setOpen_hi_qty(resNew[i][2]);
                                    list.setOpen_lo_qty(resNew[i][4]);
                                    list.setOpen_hi_uom(resNew[i][1]);
                                    list.setOpen_lo_uom(resNew[i][3]);
                                    list.setWeighingItem(resNew[i][5]);
                                    list.setSpec(resNew[i][7]);
                                    list.setFresh_hi_qty("0");
                                    list.setFresh_lo_qty("0");
                                    list.setFresh_hi_uom("0");
                                    list.setFresh_lo_uom("0");

//                                    int higherupc = 0;
//                                    int lowwerupc = 0;

                                    //uomList.clear();
//                                    higherupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(resNew[i][0], resNew[i][1]));
//                                    lowwerupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(resNew[i][0], resNew[i][3]));
//                                    int qty = (Integer.parseInt(resNew[i][2]) * higherupc)
//                                            + (Integer.parseInt(resNew[i][4]) * lowwerupc);
//                                    double qty = (Double.parseDouble(resNew[i][2]) * higherupc)
//                                            + (Double.parseDouble(resNew[i][4]) * lowwerupc);
                                    // ✅ CHECK IF ALL ARE N
                                    if (resNew[i][7] == null || resNew[i][7].equals("N")) {
                                        // still N → do nothing
                                    } else {
                                        isAllN = false; // found Y or S
                                    }


                                    if (resNew[i][7].equals("Y") ||resNew[i][7].equals("S")) {
                                        String batchJsonNw = "{\"RequestBatch\":" + resNew[i][6] + "}";
                                        if (!resNew[i][6].equals("[]")) {
//                                            ArrayList<BatchArrayList> batchArray = new ArrayList<>();
                                            String[][] resNew1 = CustomVolleyRequest.returnResponse(batchJsonNw, Constants.OpeningStockNwBatchJson,
                                                    Constants.JSON_BATCH_DETAIL);
                                            for (int j = 0; j < resNew1.length; j++) {
//                                                    if(resNew1[j][8].equals("1")) {
                                                BatchArrayList model1 = new BatchArrayList();
                                                model1.setDspSerialId(resNew1[j][0]);
                                                model1.setDspDetailId(resNew1[j][2]);
                                                model1.setItemId(resNew[i][0]);
                                                model1.setBatch_Code(resNew1[j][3]);
                                                model1.setBatch_Date(resNew1[j][4]);
                                                model1.setBatch_Uom(resNew1[j][5]);
                                                model1.setSysQty(resNew1[j][6]);
                                                model1.setAdjQty(resNew1[j][7]);
                                                model1.setLiQty(resNew1[j][8]);
                                                model1.setLih_id(resNew1[j][1]);
                                                model1.setSpec(resNew[i][7]);
                                                //model1.setLineNumber(re[23]);
                                                batchArray.add(model1);
//                                                    }
                                            }
                                            LoadInBatchTableAdapter.insertAllBatchData(dbOuter,batchArray);
//                                            StockBatchTableAdapter.insertAllBatchData(batchArray);
                                        }


                                    }
                                    Dmodel.add(list);
                                }
                                LoadDetailsTableAdapter.insertAllLoadItemDetails(dbOuter,Dmodel);

                                StockTableAdapter.deleteStockItemsData(dbOuter);


                                stockInsert = StockTableAdapter.insertAllStockDetailsNew(dbOuter,Dmodel);
                                if(stockInsert > 0){
                                    batchinsert = StockBatchTableAdapter.insertAllBatchData(dbOuter,batchArray);
                                }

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

                            }catch (Exception e) {
                                e.printStackTrace();
                                if (logFile != null) {
                                    logFile.generateHeadLineLog("Transaction failed: " + e.getLocalizedMessage());
                                }
                            } finally {
                                if (dbOuter.inTransaction()) {
                                    dbOuter.endTransaction();
                                }
                            }

                            if(isAllN) {
                                if (stockInsert > 0) {
                                    UpdateOpenStockLodinStatusStockPhp(res[0][0]);
                                }
                            }else {
                                if(batchinsert > 0) {
                                    UpdateOpenStockLodinStatusStockPhp(res[0][0]);
                                }
                            }
                        }


                    }


                    else {
                        if (pbMasterDownload.isShowing()) {
                            pbMasterDownload.dismiss();
                        }
                    }

//                        if (!res[0][0].equals("")) {
//                            //code
//                            LoadHeaderDataModel model = new LoadHeaderDataModel();
//                            model.setLih_TransID(res[0][1]);
//                            model.setDate(res[0][2]);
//                            model.setTime("00:00");
//                            model.setStatus("LD");
//                            model.setLih_ID(res[0][0]);
//                            int pkey = LoadHeaderTableAdapter.insertAllLoadHeaderDetails(model);
//                            if (pkey > 0) {
//                                //DeliveryHeaderTableAdapter.updateIsUpdateStatus(dsp_id, "Y");
//                                ArrayList<LoadDetailsDataModel> Dmodel = new ArrayList<>();
//                                for (int i = 0; i < res.length; i++) {
//                                    LoadDetailsDataModel list = new LoadDetailsDataModel();
//                                    list.setLoad_header_id(String.valueOf(pkey));
//                                    list.setLoad_id(res[i][0]);
//                                    list.setItem_id(res[i][3]);
//                                    list.setSys_hi_qty("0");
//                                    list.setSys_lo_qty("0");
//                                    list.setSys_hi_uom("0");
//                                    list.setSys_lo_uom("0");
//                                    list.setAdj_hi_qty("0");
//                                    list.setAdj_lo_qty("0");
//                                    list.setAdj_hi_uom("0");
//                                    list.setAdj_lo_uom("0");
//                                    list.setLoadin_hi_qty("0");
//                                    list.setLoadin_lo_qty("0");
//                                    list.setLoadin_hi_uom("0");
//                                    list.setLoadin_lo_uom("0");
//                                    int Hloadinqty = Integer.parseInt(res[i][5]);
//                                    int Lloadinqty = Integer.parseInt(res[i][7]);
//                                    int HloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(res[i][3], res[i][4]));
//                                    int LloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(res[i][3], res[i][6]));
//                                    int totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
//                                    list.setLoadin_total_qty(String.valueOf(totLoadinQty));
//                                    list.setOpen_hi_qty(res[i][5]);
//                                    list.setOpen_lo_qty(res[i][7]);
//                                    list.setOpen_hi_uom(res[i][4]);
//                                    list.setOpen_lo_uom(res[i][6]);
//                                    list.setFresh_hi_qty("0");
//                                    list.setFresh_lo_qty("0");
//                                    list.setFresh_hi_uom("0");
//                                    list.setFresh_lo_uom("0");
//                                    Dmodel.add(list);
//                                }
//
//                                LoadDetailsTableAdapter.insertAllLoadItemDetails(Dmodel);
//                                ArrayList<StockDataModel> Smodel = new ArrayList<>();
//                                for (int i = 0; i < res.length; i++) {
//                                    StockDataModel list = new StockDataModel();
//                                    list.setItem_id(res[i][3]);
//                                    int higherupc = 0;
//                                    int lowwerupc = 0;
//
//                                    //uomList.clear();
//                                    higherupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(res[i][3], res[i][4]));
//                                    lowwerupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(res[i][3], res[i][6]));
//                                    int qty = (Integer.parseInt(res[i][5]) * higherupc)
//                                            + (Integer.parseInt(res[i][7]) * lowwerupc);
//                                    list.setQuantity(String.valueOf(qty));
//                                    Smodel.add(list);
//                                }
//                                StockTableAdapter.insertAllStockDetails(Smodel);
////                            if (pbMasterDownload.isShowing()) {
////                                pbMasterDownload.dismiss();
////                            }
//                                //openningbadstockqtyupdation();
//                                UpdateOpenStockLodinStatusStockPhp(res[0][0]);
//
//                            } else {
//                                if (pbMasterDownload.isShowing()) {
//                                    pbMasterDownload.dismiss();
//                                }
//                            }
//
//                        } else {
//                            if (pbMasterDownload.isShowing()) {
//                                pbMasterDownload.dismiss();
//                            }
//                        }
                }
                catch (Exception ex)
                {
                    logFile.generateHeadLineLog("Opening Good stock error -" + ex.getLocalizedMessage());
                    logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                    logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                    logFile.generateKeyValueLog("response", response);
                    logFile.generateKeyValueLog("exception", ex.toString());
                }

                if (pbMasterDownload.isShowing()) {
                    pbMasterDownload.dismiss();
                }



            }

        }
        if (tag == InsUpdateOpenStockLodinStatusTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
//                showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login",null);
//                Toast.makeText(context, context.getResources().getString(R.string.Master_syncing_completed), Toast.LENGTH_SHORT).show();
//                StartEndDayProcessSharedPref.setDownloadSuccess("Y");
//                listener.finished(page);
//                // }
                CheckNetworkStatus statusnew = new CheckNetworkStatus(context);
                if (statusnew.isConnected() != null) {
                    //insertVanStockPhp();
                    openningbadstockqtyupdation();
                }
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.dismiss();

                }
                if (pbMasterDownload.isShowing()) {
                    pbMasterDownload.dismiss();
                }


            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, InsUpdateOpenStockLodinStatusJson,
                        Constants.JSON_ARRAY_RESULT);

                try {

                    LogFile logFile = new LogFile(context);
                    if (logFile != null) {
                        logFile.generateHeadLineLog("Opening Good stock update header");
                        logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                        logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));

                    }
                    if (res[0][0].equals("1")) {
                        StartEndDayProcessSharedPref.setIsStockdata("Y");
                        CheckNetworkStatus statusnew = new CheckNetworkStatus(context);
                        if (statusnew.isConnected() != null) {
                            //insertVanStockPhp();
                            openningbadstockqtyupdation();
                        }
                    }

                }catch (Exception ex)
                {
                    logFile.generateHeadLineLog("Opening Good stock update header error -" + InsUpdateOpenStockLodinStatusPHP + ex.getLocalizedMessage());
                    logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                    logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                    logFile.generateKeyValueLog("response", response);
                }

                if (pbMasterDownload.isShowing()) {
                    pbMasterDownload.dismiss();
                }

            }
        }
        if (tag == OpeningBadStockNwTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {

//                showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login",null);

                CheckNetworkStatus statusnew = new CheckNetworkStatus(context);
                if (statusnew.isConnected() != null) {
//                    if (pbMasterDownload.isShowing()) {
//                        pbMasterDownload.dismiss();
//                    }
                    insertVanStockPhp();
                }
                else {
                    //Itemsdownload();
                    //Itemsuomdownload();
                    Toast.makeText(context, context.getResources().getString(R.string.Master_syncing_completed), Toast.LENGTH_SHORT).show();
                    StartEndDayProcessSharedPref.setDownloadSuccess("Y");
                    listener.finished(page);
                    // }
//                    if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
//                        pbMasterDownload.dismiss();
//
//                    }
                    if (pbMasterDownload.isShowing()) {
                        pbMasterDownload.dismiss();
                    }
                }


            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, OpeningBadStockNwJson,
                        Constants.JSON_ARRAY_RESULT);
//                try {
//
//                    if (!res[0][0].equals("")) {
//
//                        //code
//                        LoadHeaderDataModel model = new LoadHeaderDataModel();
//                        model.setLih_TransID(res[0][1]);
//                        model.setDate(res[0][2]);
//                        model.setTime("00:00");
//                        model.setStatus("LD");
//                        model.setLih_ID(res[0][0]);
//                        int pkey = LoadHeaderTableAdapter.insertAllLoadHeaderDetails(model);
//                        if (pkey > 0) {
//                            //DeliveryHeaderTableAdapter.updateIsUpdateStatus(dsp_id, "Y");
//                            ArrayList<LoadDetailsDataModel> Dmodel = new ArrayList<>();
//                            for (int i = 0; i < res.length; i++) {
//                                LoadDetailsDataModel list = new LoadDetailsDataModel();
//                                list.setLoad_header_id(String.valueOf(pkey));
//                                list.setLoad_id(res[i][0]);
//                                list.setItem_id(res[i][3]);
//                                list.setSys_hi_qty("0");
//                                list.setSys_lo_qty("0");
//                                list.setSys_hi_uom("0");
//                                list.setSys_lo_uom("0");
//                                list.setAdj_hi_qty("0");
//                                list.setAdj_lo_qty("0");
//                                list.setAdj_hi_uom("0");
//                                list.setAdj_lo_uom("0");
//                                list.setLoadin_hi_qty("0");
//                                list.setLoadin_lo_qty("0");
//                                list.setLoadin_hi_uom("0");
//                                list.setLoadin_lo_uom("0");
//                                int Hloadinqty = Integer.parseInt(res[i][5]);
//                                int Lloadinqty = Integer.parseInt(res[i][7]);
//                                int HloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(res[i][3], res[i][4]));
//                                int LloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(res[i][3], res[i][6]));
//                                int totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
//                                list.setLoadin_total_qty(String.valueOf(totLoadinQty));
//                                list.setOpen_hi_qty(res[i][5]);
//                                list.setOpen_lo_qty(res[i][7]);
//                                list.setOpen_hi_uom(res[i][4]);
//                                list.setOpen_lo_uom(res[i][6]);
//                                list.setFresh_hi_qty("0");
//                                list.setFresh_lo_qty("0");
//                                list.setFresh_hi_uom("0");
//                                list.setFresh_lo_uom("0");
//                                Dmodel.add(list);
//                            }
//
//                            LoadDetailsTableAdapter.insertAllLoadItemDetails(Dmodel);
//
//                            ArrayList<BadStockDataModel> Smodel = new ArrayList<>();
//                            for (int i = 0; i < res.length; i++) {
//                                BadStockDataModel list = new BadStockDataModel();
//                                list.setItem_id(res[i][3]);
//                                int higherupc = 0;
//                                int lowwerupc = 0;
//
//                                //uomList.clear();
//                                higherupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(res[i][3], res[i][4]));
//                                lowwerupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(res[i][3], res[i][6]));
//                                int qty = (Integer.parseInt(res[i][5]) * higherupc)
//                                        + (Integer.parseInt(res[i][7]) * lowwerupc);
//                                list.setQuantity(String.valueOf(qty));
//                                Smodel.add(list);
//                            }
//                            BadStockTableAdapter.insertAllBadStockDetailsOpen(Smodel);
//                        }
//                        CheckNetworkStatus statusnew = new CheckNetworkStatus(context);
//                        if (statusnew.isConnected() != null) {
////                        if (pbMasterDownload.isShowing()) {
////                            pbMasterDownload.dismiss();
////                        }
//                            insertVanStockPhp();
//                        } else {
//                            if (pbMasterDownload.isShowing()) {
//                                pbMasterDownload.dismiss();
//                            }
//                        }
//
////                    Toast.makeText(context, context.getResources().getString(R.string.Master_syncing_completed), Toast.LENGTH_SHORT).show();
////                    StartEndDayProcessSharedPref.setDownloadSuccess("Y");
////                    listener.finished(page);
////                    // }
////                    if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
////                        pbMasterDownload.dismiss();
////
////                    }
////                    if (pbMasterDownload.isShowing()) {
////                        pbMasterDownload.dismiss();
////                    }
//
//
//                    } else {
//
//                        if (pbMasterDownload.isShowing()) {
//                            pbMasterDownload.dismiss();
//                        }
//                    }
//                }

                try {
                    if (!res[0][0].equals("")) {
                        for (String[] re : res) {

                            int batchinsert = 0;
                            int stockInsert = 0;
                            // ✅ NEW FLAG
                            boolean isAllN = true;
                            android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(context).getWritableDatabase();
                            dbOuter.beginTransaction();
                            try {
                            LoadHeaderDataModel model = new LoadHeaderDataModel();
                            model.setLih_TransID(re[1]);
                            model.setDate(re[2]);
                            model.setTime("00:00");
                            model.setStatus("LD");
                            model.setLih_ID(re[0]);
                            int pkey = LoadHeaderTableAdapter.insertAllLoadHeaderDetails(dbOuter,model);
                            if (pkey > 0) {
                                String batchJson = "{\"RequestDetail\":" + re[3] + "}";

                                String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.OpeningBadStockNwItemJson,
                                        Constants.JSON_ITEM_DETAIL);


                                ArrayList<BatchArrayList> batchArray = new ArrayList<>();

                                ArrayList<LoadDetailsDataModel> Dmodel = new ArrayList<>();
                                for (int i = 0; i < resNew.length; i++) {


                                    LoadDetailsDataModel list = new LoadDetailsDataModel();
                                    list.setLoad_header_id(String.valueOf(pkey));
                                    list.setLoad_id(re[0]);
                                    list.setItem_id(resNew[i][1]);
                                    list.setSys_hi_qty("0");
                                    list.setSys_lo_qty("0");
                                    list.setSys_hi_uom("0");
                                    list.setSys_lo_uom("0");
                                    list.setAdj_hi_qty("0");
                                    list.setAdj_lo_qty("0");
                                    list.setAdj_hi_uom("0");
                                    list.setAdj_lo_uom("0");
                                    list.setLoadin_hi_qty("0");
                                    list.setLoadin_lo_qty("0");
                                    list.setLoadin_hi_uom("0");
                                    list.setLoadin_lo_uom("0");
                                    if(resNew[i][9].equals("Y")) {
                                        double Hloadinqty = Double.parseDouble(resNew[i][3]);
                                        double Lloadinqty = Double.parseDouble(resNew[i][5]);
//                                    int HloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(resNew[i][1], resNew[i][2]));
//                                    int LloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(resNew[i][1], resNew[i][4]));
                                        double HloadinqtyUpc = 0;
                                        double LloadinqtyUpc = 0;
                                        if (resNew[i][10] == null || resNew[i][10].trim().isEmpty()) {
                                            HloadinqtyUpc = 0;
                                        } else {
                                            HloadinqtyUpc = Double.parseDouble(resNew[i][10]);
                                        }
                                        if (resNew[i][11] == null || resNew[i][11].trim().isEmpty()) {
                                            LloadinqtyUpc = 0;
                                        } else {
                                            LloadinqtyUpc = Double.parseDouble(resNew[i][11]);
                                        }
                                        double totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
                                        list.setLoadin_total_qty(String.valueOf(totLoadinQty));
                                        list.setQuantity(String.valueOf(totLoadinQty));
                                    }else {
                                        int Hloadinqty = Integer.parseInt(resNew[i][3]);
                                        int Lloadinqty = Integer.parseInt(resNew[i][5]);
//                                    int HloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(resNew[i][1], resNew[i][2]));
//                                    int LloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(resNew[i][1], resNew[i][4]));
                                        int HloadinqtyUpc = 0;
                                        int LloadinqtyUpc = 0;
                                        if (resNew[i][10] == null || resNew[i][10].trim().isEmpty()) {
                                            HloadinqtyUpc = 0;
                                        } else {
                                            HloadinqtyUpc = Integer.parseInt(resNew[i][10]);
                                        }
                                        if (resNew[i][11] == null || resNew[i][11].trim().isEmpty()) {
                                            LloadinqtyUpc = 0;
                                        } else {
                                            LloadinqtyUpc = Integer.parseInt(resNew[i][11]);
                                        }
                                        int totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
                                        list.setLoadin_total_qty(String.valueOf(totLoadinQty));
                                        list.setQuantity(String.valueOf(totLoadinQty));
                                    }
                                    list.setOpen_hi_qty(resNew[i][3]);
                                    list.setOpen_lo_qty(resNew[i][5]);
                                    list.setOpen_hi_uom(resNew[i][2]);
                                    list.setOpen_lo_uom(resNew[i][4]);
                                    list.setFresh_hi_qty("0");
                                    list.setFresh_lo_qty("0");
                                    list.setFresh_hi_uom("0");
                                    list.setFresh_lo_uom("0");
                                    // ✅ CHECK IF ALL ARE N
                                    if (resNew[i][6] == null || resNew[i][6].equals("N")) {
                                        // still N → do nothing
                                    } else {
                                        isAllN = false; // found Y or S
                                    }
                                    if (resNew[i][6].equals("Y") ||resNew[i][6].equals("S")) {
                                        String batchJsonNw = "{\"RequestBatch\":" + resNew[i][8] + "}";
                                        if (!resNew[i][8].equals("[]")) {
//                                            ArrayList<BatchArrayList> batchArray = new ArrayList<>();
                                            String[][] resNew1 = CustomVolleyRequest.returnResponse(batchJsonNw, Constants.OpeningBadStockNwBatchJson,
                                                    Constants.JSON_BATCH_DETAIL);
                                            for (int j = 0; j < resNew1.length; j++) {
//                                                    if(resNew1[j][8].equals("1")) {
                                                BatchArrayList model1 = new BatchArrayList();
                                                model1.setDspSerialId(resNew1[j][0]);
                                                model1.setDspDetailId(resNew1[j][2]);
                                                model1.setItemId(resNew[i][1]);
                                                model1.setBatch_Code(resNew1[j][3]);
                                                model1.setBatch_Date(resNew1[j][4]);
                                                model1.setBatch_Uom(resNew1[j][5]);
                                                model1.setSysQty(resNew1[j][6]);
                                                model1.setAdjQty(resNew1[j][7]);
                                                model1.setLiQty(resNew1[j][8]);
                                                model1.setLih_id(resNew1[j][1]);
                                                model1.setSpec(resNew[i][6]);
                                                //model1.setLineNumber(re[23]);
                                                batchArray.add(model1);
//                                                    }
                                            }
                                            LoadInBatchTableAdapter.insertAllBatchData(dbOuter,batchArray);
//                                            BadStockBatchTableAdapter.insertAllBatchData(batchArray);
                                        }


                                    }
                                    Dmodel.add(list);

                                }

                                LoadDetailsTableAdapter.insertAllLoadItemDetails(dbOuter,Dmodel);

                                BadStockTableAdapter.deleteStockItemsData(dbOuter);


                                stockInsert = BadStockTableAdapter.insertAllBadStockDetailsOpenNew(dbOuter,Dmodel);

                                if(stockInsert > 0){
                                    batchinsert = BadStockBatchTableAdapter.insertAllBatchData(dbOuter,batchArray);
                                }


//                                ArrayList<BadStockDataModel> Smodel = new ArrayList<>();
//                                for (int i = 0; i < resNew.length; i++) {
//                                    BadStockDataModel list = new BadStockDataModel();
//                                    list.setItem_id(resNew[i][1]);
//                                    int higherupc = 0;
//                                    int lowwerupc = 0;
//
//                                    //uomList.clear();
//                                    higherupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(resNew[i][1], resNew[i][2]));
//                                    lowwerupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(resNew[i][1], resNew[i][4]));
//                                    int qty = (Integer.parseInt(resNew[i][3]) * higherupc)
//                                            + (Integer.parseInt(resNew[i][5]) * lowwerupc);
//                                    logFile.generateHeadLineLog(" ItemId "+resNew[i][1] +" Item hqty "+resNew[i][3] + "higherupc " + higherupc);
//                                    logFile.generateHeadLineLog(" ItemId "+resNew[i][1] +" Item lqty "+resNew[i][5] + "lowwerupc " + lowwerupc);
//                                    logFile.generateHeadLineLog(" ItemId "+resNew[i][1] +" qty : "+qty );
//
//
//                                    list.setQuantity(String.valueOf(qty));
//                                    Smodel.add(list);
//                                }
                                // StockTableAdapter.insertAllStockDetails(Smodel);
//                                BadStockTableAdapter.insertAllBadStockDetailsOpen(Smodel);
                                // UpdateOpenStockLodinStatusStockPhp(res[0][0]);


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

                            }catch (Exception e) {
                                e.printStackTrace();
                                if (logFile != null) {
                                    logFile.generateHeadLineLog("Transaction failed: " + e.getLocalizedMessage());
                                }
                            } finally {
                                if (dbOuter.inTransaction()) {
                                    dbOuter.endTransaction();
                                }
                            }

                            if(isAllN) {
                                if (stockInsert > 0) {
                                    insertVanStockPhp();
                                }
                            }else {
                                if(batchinsert > 0) {
                                    insertVanStockPhp();
                                }
                            }

                        }


                    }


                    else {
                        if (pbMasterDownload.isShowing()) {
                            pbMasterDownload.dismiss();
                        }
                    }

//                        if (!res[0][0].equals("")) {
//                            //code
//                            LoadHeaderDataModel model = new LoadHeaderDataModel();
//                            model.setLih_TransID(res[0][1]);
//                            model.setDate(res[0][2]);
//                            model.setTime("00:00");
//                            model.setStatus("LD");
//                            model.setLih_ID(res[0][0]);
//                            int pkey = LoadHeaderTableAdapter.insertAllLoadHeaderDetails(model);
//                            if (pkey > 0) {
//                                //DeliveryHeaderTableAdapter.updateIsUpdateStatus(dsp_id, "Y");
//                                ArrayList<LoadDetailsDataModel> Dmodel = new ArrayList<>();
//                                for (int i = 0; i < res.length; i++) {
//                                    LoadDetailsDataModel list = new LoadDetailsDataModel();
//                                    list.setLoad_header_id(String.valueOf(pkey));
//                                    list.setLoad_id(res[i][0]);
//                                    list.setItem_id(res[i][3]);
//                                    list.setSys_hi_qty("0");
//                                    list.setSys_lo_qty("0");
//                                    list.setSys_hi_uom("0");
//                                    list.setSys_lo_uom("0");
//                                    list.setAdj_hi_qty("0");
//                                    list.setAdj_lo_qty("0");
//                                    list.setAdj_hi_uom("0");
//                                    list.setAdj_lo_uom("0");
//                                    list.setLoadin_hi_qty("0");
//                                    list.setLoadin_lo_qty("0");
//                                    list.setLoadin_hi_uom("0");
//                                    list.setLoadin_lo_uom("0");
//                                    int Hloadinqty = Integer.parseInt(res[i][5]);
//                                    int Lloadinqty = Integer.parseInt(res[i][7]);
//                                    int HloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(res[i][3], res[i][4]));
//                                    int LloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(res[i][3], res[i][6]));
//                                    int totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
//                                    list.setLoadin_total_qty(String.valueOf(totLoadinQty));
//                                    list.setOpen_hi_qty(res[i][5]);
//                                    list.setOpen_lo_qty(res[i][7]);
//                                    list.setOpen_hi_uom(res[i][4]);
//                                    list.setOpen_lo_uom(res[i][6]);
//                                    list.setFresh_hi_qty("0");
//                                    list.setFresh_lo_qty("0");
//                                    list.setFresh_hi_uom("0");
//                                    list.setFresh_lo_uom("0");
//                                    Dmodel.add(list);
//                                }
//
//                                LoadDetailsTableAdapter.insertAllLoadItemDetails(Dmodel);
//                                ArrayList<StockDataModel> Smodel = new ArrayList<>();
//                                for (int i = 0; i < res.length; i++) {
//                                    StockDataModel list = new StockDataModel();
//                                    list.setItem_id(res[i][3]);
//                                    int higherupc = 0;
//                                    int lowwerupc = 0;
//
//                                    //uomList.clear();
//                                    higherupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(res[i][3], res[i][4]));
//                                    lowwerupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(res[i][3], res[i][6]));
//                                    int qty = (Integer.parseInt(res[i][5]) * higherupc)
//                                            + (Integer.parseInt(res[i][7]) * lowwerupc);
//                                    list.setQuantity(String.valueOf(qty));
//                                    Smodel.add(list);
//                                }
//                                StockTableAdapter.insertAllStockDetails(Smodel);
////                            if (pbMasterDownload.isShowing()) {
////                                pbMasterDownload.dismiss();
////                            }
//                                //openningbadstockqtyupdation();
//                                UpdateOpenStockLodinStatusStockPhp(res[0][0]);
//
//                            } else {
//                                if (pbMasterDownload.isShowing()) {
//                                    pbMasterDownload.dismiss();
//                                }
//                            }
//
//                        } else {
//                            if (pbMasterDownload.isShowing()) {
//                                pbMasterDownload.dismiss();
//                            }
//                        }
                }


                catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("opening bad stock"+OpeningBadStockPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());

                    }
                }

            }
        }
        if (tag == InsVanStockTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
//                showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login",null);


                // Itemsdownload();
                // Itemsuomdownload();
                Toast.makeText(context, context.getResources().getString(R.string.Master_syncing_completed), Toast.LENGTH_SHORT).show();
                StartEndDayProcessSharedPref.setDownloadSuccess("Y");
                listener.finished(page);
                // }
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.dismiss();

                }


            } else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, InsVanStockJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (StockTableAdapter.StockExits()) {
                        Toast.makeText(context, context.getResources().getString(R.string.Master_syncing_completed_with_opening_qty_updated), Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(context, context.getResources().getString(R.string.Master_syncing_completed), Toast.LENGTH_SHORT).show();

                    }
                    //  Itemsdownload();
                    //  Itemsuomdownload();
                    StartEndDayProcessSharedPref.setDownloadSuccess("Y");
                    listener.finished(page);
                    // }
                    if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                        pbMasterDownload.dismiss();

                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("vanstock insertion" + InsVanStockPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }

            }
        }
        if (tag == LoadInListTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
//                showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login",null);
//                if (pbMasterDownload.isShowing()) {
//                    pbMasterDownload.dismiss();
//                }
                updateMasterdatanotification(mdnId);

            } else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, LoadInListJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        if (res[i][3].equals("LD")) {
                            int flag = LoadHeaderTableAdapter.IsLoadExists((res[i][4]));
                            if (flag <= 0) {
                                LoadHeaderDataModel model = new LoadHeaderDataModel();
                                model.setLih_TransID(res[i][0]);
                                model.setDate(res[i][2]);
                                model.setTime(res[i][1]);
                                model.setStatus("LD");
                                model.setLih_ID(res[i][4]);
                                int pkey = LoadHeaderTableAdapter.insertAllLoadHeaderDetails(model);
                                if(pkey > 0)
                                    InsertLoadinDetail(res[i][4],pkey);
                            }
                        }
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("load in list" + LoadInListPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }



                // }
//                    if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
//                        pbMasterDownload.dismiss();
//
//                    }
                updateMasterdatanotification(mdnId);


            }
        }
        if (tag == LoadInDetailLDWebSerivceTag) {
            String[] sup =  (String[]) supplementary;

            if (response.contains(Constants.JSON_NO_DATA)) {


            }
            else {
                handleResponseLoadInDetail(response,sup[0],sup[1]);
            }

        }
        if (tag ==InsDeviceIDApprovalRequestTag){
            if (response.contains(Constants.JSON_NO_DATA)) {
                showAlertDialog(context.getResources().getString(R.string.alert), context.getResources().getString(R.string.Approval_Not_Send_Successfully), context.getResources().getString(R.string.ok), "", "");
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
            else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsDeviceIDApprovalRequestJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            if (progressBar != null && progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                                pbMasterDownload.dismiss();

                            }

                            StartDayApprovalFragment startDayApprovalDialog = new StartDayApprovalFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("TransID", res[0][2]);
                            startDayApprovalDialog.setArguments(bundle);
                            startDayApprovalDialog.show(((AppCompatActivity) context).getSupportFragmentManager(), "startDayApproval");

                            return;


                        } else {
                            showAlertDialog(res[0][1], res[0][2],
                                    context.getResources().getString(R.string.ok), "", "");
                        }

                    } else {
                        showAlertDialog(context.getResources().getString(R.string.error), context.getResources().getString(R.string.an_error_occured_while_sending_data_to_backend), context.getResources().getString(R.string.ok), "", "");
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.InsDeviceIDApprovalRequestPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }

            }
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        else {
            if (isOneOfMasterPHPFunctionCall((String) tag)) {
                JsonParsing(response, keys, values, tag, supplementary, url);
                PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
            }
        }
    }

    private void clearData() {
        item_list.clear();
    }

    private void handleResponseLoadInDetail(String response,String lih_ID,String pkey) {
        try {
            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadInDetailLDWebSerivceJson, Constants.JSON_ARRAY_RESULT);
            if (res.length > 0) {
                clearData();
                int i = 0;
                for (String[] re : res) {
                    LoadDetailsDataModel model = new LoadDetailsDataModel();
                    model.setItem_id(re[0]);
                    model.setItemName(re[1]);
                    model.setArabicItemName(re[2]);
//                    model.setPrd_Code(re[3]);
//                    model.setLid_ID(re[4]);
                    model.setOpen_hi_uom(re[5]);
                    model.setOpen_hi_qty(re[6]);
                    model.setOpen_lo_uom(re[7]);
                    model.setOpen_lo_qty(re[8]);
                    model.setFresh_hi_uom(re[9]);
                    model.setFresh_hi_qty(re[10]);
                    model.setFresh_lo_uom(re[11]);
                    model.setFresh_lo_qty(re[12]);
                    model.setSys_hi_uom(re[13]);
                    model.setSys_hi_qty(re[14]);
                    model.setSys_lo_uom(re[15]);
                    model.setSys_lo_qty(re[16]);
                    model.setAdj_hi_uom(re[17]);
                    model.setAdj_lo_uom(re[18]);
                    model.setAdj_hi_qty(re[19]);
                    model.setAdj_lo_qty(re[20]);
                    model.setLoadin_hi_uom(re[21]);
                    model.setLoadin_hi_qty(re[22]);
                    model.setLoadin_lo_uom(re[23]);
                    model.setLoadin_lo_qty(re[24]);
                    model.setCatId(re[25]);
                    model.setSubCatId(re[26]);
                    model.setIndex(String.valueOf(i));
                    model.setLoad_id(lih_ID);
//                    model.setStatus(status);
                    model.setLoad_header_id(pkey);
                    i++;
                    item_list.add(model);


                }
                LoadDetailsTableAdapter.insertAllLoadItemDetailsLD(item_list);

                for (String[] re : res) {
                    String batchJson = "{\"BatchSerial\":" + re[27] + "}";
                    ArrayList<BatchArrayList> batchArray = new ArrayList<>();
                    String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.SelBatchLDJson,
                            Constants.JSON_ARRAY_LODIN_LD_BATCH);
                    for (int j = 0; j < resNew.length; j++) {
                        BatchArrayList model1 = new BatchArrayList();
                        model1.setDspSerialId(resNew[j][9]);
                        model1.setDspDetailId(resNew[j][1]);
                        model1.setItemId(re[0]);
                        model1.setBatch_Code(resNew[j][2]);
                        model1.setBatch_Date(resNew[j][3]);
                        model1.setBatch_Uom(resNew[j][4]);
                        model1.setSysQty(resNew[j][5]);
                        model1.setAdjQty(resNew[j][6]);
                        model1.setLiQty(resNew[j][7]);
                        model1.setLih_id(lih_ID);
                        model1.setSpec(re[28]);
                        //model1.setLineNumber(re[23]);
                        batchArray.add(model1);

                    }
                    if (re[28].equals("Y") || re[28].equals("S")) {
                        LoadInBatchTableAdapter.insertAllBatchData(batchArray);
                    }


                }

            } else {

            }
        }catch (Exception e) {
            e.printStackTrace();
            if (logFile != null) {
                logFile.generateHeadLineLog("Load in batch details php : " + Constants.LoadInDetailLDWebSerivcePHP);
                logFile.generateKeyValueLog("response", response);
                logFile.generateKeyValueLog("exception", e.toString());
            }

        }
    }



    public void insertVanStockPhp() {


        pbMasterDownload.setCancelable(false);
//        pbMasterDownload.setTitle(context.getResources().getString(R.string.Please_wait));
        pbMasterDownload.setDescription(context.getResources().getString(R.string.Sync_stock_data));

        if ( !pbMasterDownload.isShowing()) {
            pbMasterDownload.show();
        }
        if (logFile != null) {
            logFile.generateHeadLineLog(" stock  insertion calling");
            logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
            logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));

        }
        new CustomVolleyRequest.Builder()
                .with(context)
                .setUrl(URL + Constants.InsVanStockPHP)
                .setTag(Constants.InsVanStockTag)
                .setKeys(Constants.InsVanStockRequestKeys)
                .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getVanStockItemsJson(), LoginSharedPref.getRouteId(), context.getString(R.string.datakey),getVanStockBatchJson(),LoginSharedPref.getRotCompanyCode()})
                .setListener(this)
                .setLogfile(true)
                .start();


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

        Loggable.d("VanStockBatchJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);
    }

    private void InsertLoadinHeader() {
        CheckNetworkStatus status = new CheckNetworkStatus(context);
        if (status.isConnected() != null) {
            pbMasterDownload.setCancelable(false);
//            pbMasterDownload.setTitle(context.getResources().getString(R.string.Please_wait));
            pbMasterDownload.setDescription(context.getResources().getString(R.string.Sync_load));

            //  if (!pbMasterDownload.isShowing()) {
            if ( !pbMasterDownload.isShowing()) {
                pbMasterDownload.show();
            }


            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.LoadInListPHP)
                    .setTag(Constants.LoadInListTag)
                    .setListener(this)
                    .setKeys(Constants.LoadInListRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), context.getString(R.string.datakey)})
                    .start();
        }

    }

    private void InsertLoadinDetail(String lihId,int pkey) {
        CheckNetworkStatus status = new CheckNetworkStatus(context);
        if (status.isConnected() != null) {


            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URLNEW + Constants.LoadInDetailLDWebSerivcePHP)
                    .setTag(Constants.LoadInDetailLDWebSerivceTag)
                    .setKeys(Constants.LoadInDetailLDWebSerivceRequestKeys)
                    .setValues(new String[]{lihId,LoginSharedPref.getRouteId()})
                    .setSupplementary(new String[]{lihId, String.valueOf(pkey)})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        }

    }





    private void InsertVanStock() {

        CheckNetworkStatus status = new CheckNetworkStatus(context);
        if (status.isConnected() != null) {
            pbMasterDownload.setCancelable(false);
//            pbMasterDownload.setTitle(context.getResources().getString(R.string.Please_wait));
            pbMasterDownload.setDescription(context.getResources().getString(R.string.Sync_VanStock));
//            pbMasterDownload.setDescription("3");

            //  if (!pbMasterDownload.isShowing()) {
            if ( !pbMasterDownload.isShowing()) {
                pbMasterDownload.show();
            }


            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.SelVanStockPHP)
                    .setTag(Constants.SelVanStockTag)
                    .setListener(this)
                    .setKeys(Constants.SelVanStockRequestKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), context.getString(R.string.datakey)})
                    .start();
        }

    }


    private void InsertVanStockNwBatch() {

        CheckNetworkStatus status = new CheckNetworkStatus(context);
        if (status.isConnected() != null) {
            pbMasterDownload.setCancelable(false);
//            pbMasterDownload.setTitle(context.getResources().getString(R.string.Please_wait));
            pbMasterDownload.setDescription(context.getResources().getString(R.string.Sync_VanStock));
//            pbMasterDownload.setDescription("1");

            //  if (!pbMasterDownload.isShowing()) {
            if ( !pbMasterDownload.isShowing()) {
                pbMasterDownload.show();
            }


            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URLNEW + Constants.SelVanStockNwPHP)
                    .setTag(Constants.SelVanStockNwTag)
                    .setListener(this)
                    .setKeys(Constants.SelVanStockRequestNwKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), context.getString(R.string.datakey)})
                    .start();
        }

    }
    private void InsertCouponVanStock() {

        CheckNetworkStatus status = new CheckNetworkStatus(context);
        if (status.isConnected() != null) {
            pbMasterDownload.setCancelable(false);
            pbMasterDownload.setDescription(context.getResources().getString(R.string.Sync_VanStock));
//            pbMasterDownload.setDescription("2");

            //  if (!pbMasterDownload.isShowing()) {
            if ( !pbMasterDownload.isShowing()) {
                pbMasterDownload.show();
            }


            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URLNEW + Constants.SelCouponVanStockPHP)
                    .setTag(Constants.SelCouponVanStockTag)
                    .setListener(this)
                    .setKeys(Constants.SelCouponVanStockKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .start();
        }

    }

    private boolean CheckStockExist() {

        return StockTableAdapter.StockExits();

    }

    private void masterdatanotification() {

        CheckNetworkStatus status = new CheckNetworkStatus(context);
        if (status.isConnected() != null) {
           // pbMasterDownload.setCancelable(false);
//            pbMasterDownload.setTitle(context.getResources().getString(R.string.Please_wait));
            pbMasterDownload.setDescription(context.getResources().getString(R.string.Checking_Van_Stock));
//            pbMasterDownload.setDescription("4");
            if (!pbMasterDownload.isShowing()) {
                pbMasterDownload.setCancelable(false);
//                pbMasterDownload.setTitle(context.getResources().getString(R.string.Please_wait));
//                pbMasterDownload.setDescription(context.getResources().getString(R.string.Checking_Van_Stock));
                pbMasterDownload.show();
            }

            //if (!pbMasterDownload.isShowing()) {
//            if (!pbMasterDownload.isShowing()) {
//                pbMasterDownload.show();
//            }

            if (logFile != null) {
                logFile.generateHeadLineLog("master notification calling");
                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));

            }
            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.masterDataNotificationPHP)
                    .setTag(Constants.masterDataNotificationTag)
                    .setListener(this)
                    .setKeys(Constants.masterDataNotificationRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), context.getString(R.string.datakey)})
                    .setLogfile(true)

                    .start();
        }

    }

    private void updateMasterdatanotification(String mdnId) {

        CheckNetworkStatus status = new CheckNetworkStatus(context);
        if (status.isConnected() != null) {
            //   if (!pbMasterDownload.isShowing()) {
            pbMasterDownload.setDescription(context.getResources().getString(R.string.Checking_Van_Stock));
//            pbMasterDownload.setDescription("5");
            if (!pbMasterDownload.isShowing()) {
                pbMasterDownload.setCancelable(false);
//                pbMasterDownload.setTitle(context.getResources().getString(R.string.Please_wait));
//                pbMasterDownload.setDescription(context.getResources().getString(R.string.Checking_Van_Stock));
                pbMasterDownload.show();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog("master notification updating calling");
                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));

            }
            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URL + Constants.UpdateMasterDataNotificationPHP)
                    .setTag(Constants.UpdateMasterDataNotificationTag)
                    .setListener(this)
                    .setKeys(Constants.UpdateMasterDataNotificationRequestKeys)
                    .setValues(new String[]{mdnId, context.getString(R.string.datakey)})
                    //.setSupplementary(isPage)
                    .start();
        }
    }

    private void openningstockqtyupdation() {

        CheckNetworkStatus status = new CheckNetworkStatus(context);
        if (status.isConnected() != null) {
            //   if (!pbMasterDownload.isShowing()) {
            pbMasterDownload.setDescription(context.getResources().getString(R.string.Checking_opening_Stock));
            if (!pbMasterDownload.isShowing()) {
                pbMasterDownload.setCancelable(false);
//                pbMasterDownload.setTitle(context.getResources().getString(R.string.Please_wait));
//                pbMasterDownload.setDescription(context.getResources().getString(R.string.Checking_opening_Stock));
                pbMasterDownload.show();
            }
//            new CustomVolleyRequest.Builder()
//                    .with(context)
//                    .setUrl(URL + OpeningStockPHP)
//                    .setTag(OpeningStockTag)
//                    .setListener(this)
//                    .setKeys(OpeningStockRequestKeys)
//                    .setValues(new String[]{LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(), context.getString(R.string.datakey)})
//                    //.setSupplementary(isPage)
//                    .start();

            if (logFile != null) {
                logFile.generateHeadLineLog("Opening stock  calling");
                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));

            }
            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URLNEW + OpeningStockNwPHP)
                    .setTag(OpeningStockNwTag)
                    .setListener(this)
                    .setKeys(OpeningStockNwRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getUsrId()})
                    //.setSupplementary(isPage)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .start();
        }
    }


    private void openningbadstockqtyupdation() {

        CheckNetworkStatus status = new CheckNetworkStatus(context);
        if (status.isConnected() != null) {
            //   if (!pbMasterDownload.isShowing()) {
            pbMasterDownload.setDescription(context.getResources().getString(R.string.Checking_opening_bad_Stock));
            if (!pbMasterDownload.isShowing()) {
                pbMasterDownload.setCancelable(false);
//                pbMasterDownload.setTitle(context.getResources().getString(R.string.Please_wait));
//                pbMasterDownload.setDescription(context.getResources().getString(R.string.Checking_opening_bad_Stock));
                pbMasterDownload.show();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog("Opening stock bad  calling");
                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));

            }
//            new CustomVolleyRequest.Builder()
//                    .with(context)
//                    .setUrl(URL + OpeningBadStockPHP)
//                    .setTag(OpeningBadStockTag)
//                    .setListener(this)
//                    .setKeys(OpeningBadStockRequestKeys)
//                    .setValues(new String[]{LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(), context.getString(R.string.datakey)})
//                    //.setSupplementary(isPage)
//                    .setLogfile(true)
//                    .setFullResponsePrint(true)
//                    .start();
//        }
            new CustomVolleyRequest.Builder()
                    .with(context)
                    .setUrl(URLNEW + OpeningBadStockNwPHP)
                    .setTag(OpeningBadStockNwTag)
                    .setListener(this)
                    .setKeys(OpeningBadStockNwRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getUsrId()})
                    //.setSupplementary(isPage)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .start();
        }
    }



    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                pbMasterDownload.dismiss();
                PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
                //Toast.makeText(context, context.getResources().getString(R.string.Master_syncing_failed), Toast.LENGTH_SHORT).show();
                new CustomAlertDialog.Builder()
                        .with(context)
                        .setTitle(context.getString(R.string.alert))
                        .setDescription(context.getResources().getString(R.string.Master_syncing_failed))
                        .setPositiveButtonText(context.getResources().getString(R.string.ok))
                        .isCancelable(true)
                        .setListener(this)
                        .setTag("")
                        .show();
            }
        }
        catch (Exception ex)
        {
            PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
            //Toast.makeText(context, context.getResources().getString(R.string.Master_syncing_failed), Toast.LENGTH_SHORT).show();
            new CustomAlertDialog.Builder()
                    .with(context)
                    .setTitle(context.getString(R.string.alert))
                    .setDescription(context.getResources().getString(R.string.Master_syncing_failed))
                    .setPositiveButtonText(context.getResources().getString(R.string.ok))
                    .isCancelable(true)
                    .setListener(this)
                    .setTag("")
                    .show();
        }

        if (tag == InsAppExceptionsRouteSeqTag) {
            seqFlag = "N";
            showAlertDialog(context.getString(R.string.alert), context.getString(R.string.Sequence_number_logging_failed), context.getString(R.string.ok), "", "");


        }
        else if (tag == startDayTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.startDayPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(context.getString(R.string.alert), context.getString(R.string.Start_Day_Failed),
                    context.getString(R.string.ok), "", "");

        }
        else if (tag == masterDataNotificationTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.masterDataNotificationPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(context.getString(R.string.alert), errorMessage, context.getString(R.string.ok), "", "");

        }
        else if (tag == SelVanStockTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.SelVanStockPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(context.getString(R.string.alert), errorMessage, context.getString(R.string.ok), "", "");

        }
        else if (tag == UpdateMasterDataNotificationTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.UpdateMasterDataNotificationPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(context.getString(R.string.alert), errorMessage, context.getString(R.string.ok), "", "");

        }
        else if (tag == OpeningStockTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.OpeningStockPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(context.getString(R.string.alert), errorMessage, context.getString(R.string.ok), "", "");

        }
        else if (tag == OpeningStockNwTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.OpeningStockNwPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(context.getString(R.string.alert), errorMessage, context.getString(R.string.ok), "", "");

        }
        else if (tag == InsUpdateOpenStockLodinStatusTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsUpdateOpenStockLodinStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(context.getString(R.string.alert), errorMessage, context.getString(R.string.ok), "", "");

        }
        else if (tag == OpeningBadStockTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.OpeningBadStockPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(context.getString(R.string.alert), errorMessage, context.getString(R.string.ok), "", "");

        } else if (tag == OpeningBadStockNwTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.OpeningBadStockPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(context.getString(R.string.alert), errorMessage, context.getString(R.string.ok), "", "");

        }
        else if (tag == InsVanStockTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsVanStockPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(context.getString(R.string.alert), errorMessage, context.getString(R.string.ok), "", "");

        }
        else if (tag == LoadInListTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.LoadInListPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(context.getString(R.string.alert), errorMessage, context.getString(R.string.ok), "", "");

        }
        else if (tag == SelCouponVanStockTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.SelCouponVanStockPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(context.getString(R.string.alert), errorMessage, context.getString(R.string.ok), "", "");

        }
        else if (tag == InsDeviceIDApprovalRequestTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsDeviceIDApprovalRequestPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(context.getString(R.string.alert), errorMessage, context.getString(R.string.ok), "", "");

        }
    }
    private boolean isOneOfMasterPHPFunctionCall(String functionCall) {
        String[] fnCalls = Variables.getMasterDataTags();
        for (int i = 0; i < Variables.getMasterDataTags().length; i++) {
            if (fnCalls[i].equals(functionCall))
                return true;
        }
        return false;
    }
    // @RequiresApi(api = Build.VERSION_CODES.O)
    private void JsonParsing(String response, String[] keys, String[] values, Object tag, Object
            supplementary, String url) {
        switch ((String) tag) {
            case routeCustomerTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CustomerTableAdapter.deleteCustomerData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CustomerTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case delrouteCustomerTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CustomerTableAdapter.deleteCustomerData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CustomerTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case fsrouteCustomerTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CustomerTableAdapter.deleteCustomerData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CustomerTableAdapter.insertDataFS(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case GetTransactionTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CustomerTableAdapter.deleteCustomerData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CustomerTransactionMasterTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;


            case GetCouponSecurityHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CustomerTableAdapter.deleteCustomerData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CouponSecurityHeaderTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case GetCouponSecurityDetailsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    CouponSecurityDetailTableAdapter.deleteCustomerData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CouponSecurityDetailTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;



            case GetWebservicesTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CustomerTableAdapter.deleteCustomerData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        GetWebserviceTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;


            case GetAssetLoadInWithStatusTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {

                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        AssetLoadHeaderTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case GetCusDocExpiryTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CustomerTableAdapter.deleteCustomerData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CustomerLicenseExpiryTable.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case settingTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {

                    try {
                        JSONObject root = new JSONObject(response);
                        String jsonArrayString = root.getJSONArray(Constants.JSON_ARRAY_RESULT).toString();

                            // Now call insertData with a clean JSON array
                        RouteSettingTableAdapter.insertData(jsonArrayString);



                    } catch (JSONException e) {
                        e.printStackTrace();
                    }

                    String[][] res = CustomVolleyRequest.returnResponse(response, settingJson,
                            Constants.JSON_ARRAY_RESULT);

                    if(res.length != 0){
                        LoginSharedPref.setRotIsunload(res[0][0]);
                        LoginSharedPref.setIsTracking(res[0][1]);
                        LoginSharedPref.setTrackDuration(res[0][2]);
                        LoginSharedPref.setRouteAllowSettlementDiscrepency(res[0][3]);
                        LoginSharedPref.setRouteEnableOdoMeter(res[0][5]);
                        LoginSharedPref.setIsRoutineCheck(res[0][6]);
                        LoginSharedPref.setEnableLoadinSign(res[0][7]);
                        LoginSharedPref.setEnableLoadtransferSign(res[0][8]);
                        LoginSharedPref.setEnableLoadoutSign(res[0][9]);
                        LoginSharedPref.setEnableSuggestedLODReq(res[0][10]);
//                        LoginSharedPref.setIsLoadTransafer(res[0][11]);
//                        LoginSharedPref.setIsLoadReq(res[0][12]);
                        LoginSharedPref.setIsloadinedit(res[0][11]);
                        LoginSharedPref.setRotIsloadoutedit(res[0][12]);
                        LoginSharedPref.setIsLoadoutExcessallow(res[0][13]);
                        LoginSharedPref.setRotSettlement(res[0][14]);
                        LoginSharedPref.setEnableLoadRejection(res[0][15]);
//                        LoginSharedPref.setEnableVantovan(res[0][18]);
                        LoginSharedPref.setEnableOptCreation(res[0][16]);
                        LoginSharedPref.setIsEndrosementEnabled(res[0][17]);
                        LoginSharedPref.setReturnType(res[0][18]);
                        LoginSharedPref.setEnablePrinterMode(res[0][19]);
                        LoginSharedPref.setSupervisor(res[0][20]);

                        LoginSharedPref.setMobile(res[0][21]);
                        LoginSharedPref.setEnablePrinterInvMode(res[0][22]);
                        LoginSharedPref.setEnablePrinterCusTransactionMode(res[0][23]);
                        LoginSharedPref.setAltRotCode(res[0][24]);
                        LoginSharedPref.setRotInvtrans(res[0][25]);
                        LoginSharedPref.setRotCustrans(res[0][26]);
                        LoginSharedPref.setRotMerchtrans(res[0][27]);
                        LoginSharedPref.setMerchTransName(res[0][28]);
                        LoginSharedPref.setVanStockExcessAllow(res[0][29]);
                        LoginSharedPref.setNonVanStockAllow(res[0][30]);

                        LoginSharedPref.setBadReturnUnload(res[0][31]);
                        LoginSharedPref.setRot_OpnRtnImg(res[0][32]);
                        LoginSharedPref.setRot_RestrictedRtnImg(res[0][33]);
                        LoginSharedPref.setRot_ScheduledRtnImg(res[0][34]);
                        LoginSharedPref.setRotRestrictedReturnApproval(res[0][35]);
                        LoginSharedPref.setRotOpenReturnApproval(res[0][36]);
                        LoginSharedPref.setIsSystemStkEnable(res[0][37]);
                        LoginSharedPref.setRouteType(res[0][38]);
                        LoginSharedPref.setFieldServicetrans(res[0][39]);
                        LoginSharedPref.setProductiveVisit(res[0][40]);

                        LoginSharedPref.setLoadTransferRequest(res[0][41]);
                        LoginSharedPref.setEnforceScheduleVisit(res[0][42]);
                        LoginSharedPref.setJourneyPlanSeq(res[0][43]);
                        LoginSharedPref.setGrImage(res[0][44]);
                        LoginSharedPref.setGRImage_Mandatory(res[0][45]);
                        LoginSharedPref.setBRImage_Mandatory(res[0][46]);
                        LoginSharedPref.setWeekendDays(res[0][47]);
                        LoginSharedPref.setVanToVanApproval(res[0][48]);
                        LoginSharedPref.setRotEnableKpiAstTracking(res[0][49]);
                        LoginSharedPref.setRotEnableKpiServReq(res[0][50]);

                        LoginSharedPref.setEnablePettyCash(res[0][51]);
                        LoginSharedPref.setIsVehicleNoMand(res[0][52]);
                        // LoginSharedPref.setEnableHelper(res[0][56]); //COMMENTED BY ARYA HELPER IS USED IN STARTDAY
                        StartEndDayProcessSharedPref.setSettFrom(res[0][54]);
                        StartEndDayProcessSharedPref.setARManualAlloc(res[0][55]);
                        StartEndDayProcessSharedPref.setEnforceNotification(res[0][56]);
                        StartEndDayProcessSharedPref.setRot_EnableInvReconfApproval(res[0][57]);
                        LoginSharedPref.setIs_Bank_Update(res[0][58]);
                        LoginSharedPref.setrot_SetlmntVarLimit(res[0][60]);

                        LoginSharedPref.setrot_EnableCouponLeaf(res[0][61]);
                        LoginSharedPref.setPettyCashLimit(res[0][62]);
//                        LoginSharedPref.setrot_IsLoadIn(res[0][67]);
//                        LoginSharedPref.setrot_IsLoadOut(res[0][68]);
//                        LoginSharedPref.setrot_IsInventory(res[0][69]);
                        LoginSharedPref.setrot_KpiSetting(res[0][63]);
                        LoginSharedPref.setrot_OverrideOnline(res[0][64]);
                        LoginSharedPref.setRotEnableMultipleUom(res[0][65]);
                        LoginSharedPref.setRotAllowZeroItemPricing(res[0][66]);
                        LoginSharedPref.setRotCustomerExitEnforce(res[0][67]);
                        LoginSharedPref.setRotVanstockChecking(res[0][68]);
                        LoginSharedPref.setRotEnddayLogfileUpload(res[0][69]);

                        LoginSharedPref.setROT_ENABLEPROCESSVERIFICATION(res[0][71]);
                        LoginSharedPref.setRotBatchautoallocation(res[0][72]);
                        LoginSharedPref.setRotEnableRevertrequest(res[0][73]);
                        //rot_EnableRevertRequest
                        LoginSharedPref.setRotBatchautoallocationedit(res[0][74]);
                        LoginSharedPref.setDeliveryTab("0");
                        //rot_EnableCalenderView 81
                        LoginSharedPref.setRotEnableCalenderView(res[0][75]);
//                        LoginSharedPref.setRotIsassetmanagement(res[0][83]);
                       // EnableLogoutafterendday 84
                        LoginSharedPref.setRotEnableDeviceIdApproval(res[0][77]);
                        LoginSharedPref.setRotInvoicePrefix(res[0][78]);
                        LoginSharedPref.setRotOrderPrefix(res[0][79]);
                        LoginSharedPref.setRotGdReturnPrefix(res[0][80]);

                        LoginSharedPref.setRotBdReturnPrefix(res[0][81]);
                        LoginSharedPref.setRotArPrefix(res[0][82]);
                        LoginSharedPref.setRotAdvancePrefix(res[0][83]);
                        LoginSharedPref.setRotEnablebatchitemeditApproval(res[0][84]);
                        LoginSharedPref.setRotImportDatabase(res[0][85]);
                        LoginSharedPref.setRotGdbdReturnPrefix(res[0][87]);
                        LoginSharedPref.setWareHouseStockUpdate(res[0][88]);

                    }


                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case routeItemsUOMTag: {
//                File PrevRoot = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath()
//                        + "/SFA Merchandiser/", "PDF");
//                if (PrevRoot.exists()) {
//                    PrevRoot.delete();
//                }
                //downloadPDF();

                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CustomerTableAdapter.deleteCustomerData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        RouteItemsTableAdapter.insertData(String.valueOf(resultArray));


                        /*
                        String folderPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/";
                                //context.getExternalFilesDir(null) + "/" + folderName + "/";
                        java.io.File folder = new java.io.File(folderPath);
                        if (!folder.exists()) {
                            folder.mkdirs();
                        }

                        // Save the JSON data to a file
                        try {
                            FileOutputStream fos = new FileOutputStream(folderPath + "item" + ".json");
                            fos.write(String.valueOf(resultArray).getBytes());
                            fos.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }

                         */


                    } catch (JSONException e) {
                        e.printStackTrace();
                    }



                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;


            case itemsUOMTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CustomerTableAdapter.deleteCustomerData();
                    ItemsUOMTableAdapter.insertAllBrand(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.itemsUOMJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case routeItemsSelUOMTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                }
                else {
                    //CustomerTableAdapter.deleteCustomerData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        RouteItemsSelUOMTableAdapter.insertData(String.valueOf(resultArray));
                        //count=20;
                        pagecount=pagecount+1;
                        RouteItemsUomTableInsertion(String.valueOf(pagecount));
                        /*
                        String folderPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/";
                        //context.getExternalFilesDir(null) + "/" + folderName + "/";
                        java.io.File folder = new java.io.File(folderPath);
                        if (!folder.exists()) {
                            folder.mkdirs();
                        }

                        // Save the JSON data to a file
                        try {
                            FileOutputStream fos = new FileOutputStream(folderPath + "itemuom" + ".json");
                            fos.write(String.valueOf(resultArray).getBytes());
                            fos.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }

                         */


                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                //if(pagecount==count) {
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
                //}

            }
            break;
            case RoutePrinterTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                    PrinterTableAdapter.delete();
                } else {
                    PrinterTableAdapter.deleteReasonData();
                    PrinterTableAdapter.insertAllRoute(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    RoutePrinterJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case categoryTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CustomerTableAdapter.deleteCustomerData();
                    CategoryTableAdapter.insertCategoryData(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.categoryJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;


            case GetServiceQuestionsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CustomerTableAdapter.deleteCustomerData();
                    ServiceJobDetailTableAdapter.insertQuestions(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.GetServiceQuestionsJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case subCategoryTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CustomerTableAdapter.deleteCustomerData();
                    SubCategoryTableAdapter.insertSubCategoryData(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.subCategoryJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            /*
            case customerItemUOMTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CustomerItemsTableAdapter.deleteCustomerItemsData();
                    CustomerItemsTableAdapter.insertAllCustomerItems(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.customerItemUOMJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                handlePendingMasterPHPCalls();
            }
            break;

             */

            case RecentOrdersTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    RecentOrdersTableAdapter.insertRecentOrderData(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.RecentOrdersJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case RecentSalesTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    RecentSalesTableAdapter.insertRecentSalesData(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.RecentSalesJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case reasonTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //ReasonTableAdapter.deleteReasonData();
                    ReasonTableAdapter.insertAllReason(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.reasonJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

//            case returnItemsTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
//                } else {
//                    //ReturnItemsTableAdapter.deleteReturnItemsData();
//                    try {
//                        JSONObject jsonObject = new JSONObject(response);
//                        JSONArray resultArray = jsonObject.getJSONArray("result");
//                        ReturnItemsTableAdapter.insertData(String.valueOf(resultArray));
//                    } catch (JSONException e) {
//                        e.printStackTrace();
//                    }
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
            case SalesPromoAssignItemTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //ReturnItemsTableAdapter.deleteReturnItemsData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        SalesPromoAssignItemsTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case FocTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                    FocTableAdapter.deleteStockItemsData();
                } else {
                    //ReturnItemsTableAdapter.deleteReturnItemsData();
                    FocTableAdapter.deleteStockItemsData();
                    FocTableAdapter.insertAllFocItems(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.FocJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case arCollectionMasterTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //

                    //    ARCollectionTableMasterAdapter.deleteARData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        ARCollectionTableMasterAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case BankMasterTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    BankListTableAdapter.insertArCollectionData(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.BankMasterJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case transactionsequenceTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    if(!RouteTableAdapter.dataexist()) {
                        RouteTableAdapter.insertAllRoute(
                                CustomVolleyRequest.returnResponse(
                                        response,
                                        transactionsequenceJson,
                                        Constants.JSON_ARRAY_RESULT
                                )
                        );
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case BrandTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    BrandTableAdapter.insertAllBrand(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.BrandJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case ProductLocationTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    ProductLocationMasterAdapter.insertAllLocation(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.ProductLocationJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case PromotionTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
//                    PromotionTableAdapter.deletePromotionData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        PromotionTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case PromoRangeTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                    PromoRangeTableAdapter.deletePromoRangeData();
                } else {
                    PromoRangeTableAdapter.deletePromoRangeData();
                    PromoRangeTableAdapter.insertAllPromoRange(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.PromoRangeJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case PromoQualificationTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                    PromoQualificationTableAdapter.deletePromoQualificationData();

                } else {
                    PromoQualificationTableAdapter.deletePromoQualificationData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        PromoQualificationTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case PromoAssignmentTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                    PromoAssignmentTableAdapter.deletePromoAssignmentData();

                } else {
                    PromoAssignmentTableAdapter.deletePromoAssignmentData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        PromoAssignmentTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case complaintsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    ComplaintsTableAdapter.insertAllComplaints(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.complaintsJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;


            case productUomMasterTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    ProductUomTableAdapter.insertProductUomMaster(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.productUomMasterJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
//                new CustomAlertDialog.Builder()
//                        .with(this)
//                        .setTitle("Success")
//                        .setDescription("Start Day Success")
//                        .setPositiveButtonText("OK")
//                        .isCancelable(true)
//                        .setListener(this)
//                        .setTag("STARTALERT")
//                        .show();

                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();


            }
            break;

            case PreLoadRequestTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    PreviousLoadRequestTableAdapter.insertPreviousLoadRequestData(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.PreLoadRequestJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case AppConfigTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    AppConfigurationTableAdapter.insertAppConfigData(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.AppConfigJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                    String[][] res = CustomVolleyRequest.returnResponse(response,
                            Constants.AppConfigJson, Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        if (res[i][0].equals("DP")) {
                            StartEndDayProcessSharedPref.setDecimalcount(res[i][1]);
                        }
                        if (res[i][0].equals("DC")) {
                            StartEndDayProcessSharedPref.setCurrency(res[i][1]);
                        }
//                        if (res[i][0].equals("SET")) {
//                            StartEndDayProcessSharedPref.setSettFrom(res[i][1]);
//                        }
                        if (res[i][0].equals("CR")) {
                            StartEndDayProcessSharedPref.setCrashReport(res[i][1]);
                        }
                        if (res[i][0].equals("WQC")) {
                            StartEndDayProcessSharedPref.setweighing_decimalcount(res[i][1]);
                        }
                        if (res[i][0].equals("ORQ")) {
                            StartEndDayProcessSharedPref.setOrderRequestQtyMaxDigit(res[i][1]);
                        }
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case CusOrderAmtTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CusOrderAmtTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case CusMapHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CusMapHeaderTableAdapter.insertDataManual(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case CusMapDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                    CusMapDetailTableAdapter.deleteCusMapHeader();
                } else {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CusMapDetailTableAdapter.deleteCusMapHeader();
                        CusMapDetailTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case CusSpecialPriceHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                    CusSpecialPriceHeaderTableAdapter.deleteCustomerItemsData();

                } else {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CusSpecialPriceHeaderTableAdapter.deleteCustomerItemsData();
                        CusSpecialPriceHeaderTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case CusSpecialPriceDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                    CusSpecialPriceDetailTableAdapter.deleteCusMapHeader();

                } else {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CusSpecialPriceDetailTableAdapter.deleteCusMapHeader();
                        CusSpecialPriceDetailTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case typeTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    TypeListTableAdapter.insertAllType(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.typeJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case areaTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    AreaListTableAdapter.insertAllArea(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.areaJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case selBrochureTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    BrochureTableAdapter.insertAllBrochure(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.selBrochureJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case cusTaskTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    CustomerTasksTableAdapter.insertAllTask(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.cusTaskJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case suggestedLoadReqTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CustomerTableAdapter.deleteCustomerData();
                    SuggestedLoadReqTableAdapter.insertAllSuggestLoadReqItems(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    suggestedLoadReqJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case RecentOrderDeliveryHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        RecentOrderDeliveryHeaderTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case RecentOrderDeliveryDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        RecentOrderDeliveryDetailTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;


            case CompetitorBrandTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    CompetitorBrandTableAdapter.insertAllComBrand(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.CompetitorBrandJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case customerSurveyTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    CustomerSurveyTableAdapter.insertAllCustomerSurvey(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.customerSurveyJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }

                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case assetsSurveyTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    CustomerCoolerSurveyTableAdapter.insertAllCustomerCoolerSurvey(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.assetsSurveyJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }

                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case AssetTypeTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    AssetTypeTableAdapter.insertAllAssetType(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.AssetTypeJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }

                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case customerCoolersTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    CustomerCoolersTableAdapter.insertAllCustomerCoolers(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.customerCoolersJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case GetComplaintTypeTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    CustomerComplaintsTypeTableAdapter.insertComplaintsData(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.GetComplaintTypeJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

//            case GetComplaintsTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
//                } else {
//                    CustomerComplaintsTableAdapter.insertComplaintsData(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.GetComplaintsJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;

            case InnerLocationsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    InnerLocationsTableAdapter.insertAllLocation(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.InnerLocationsJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case competitorsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    CompetitorsTableAdapter.insertAllCompetitors(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.competitorsJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case competitorActivityTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    CompetitorActivityTableAdapter.insertAllCompetitorActivity(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.competitorActivityJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case requestTypeTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    NewRequestTypeAdapter.insertAllReqTypeData(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.requestTypeJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case CusRequestResponseDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CustomerRequestResponseTableAdapter.insertAllResponseTypeData(
                    NewRequestTableAdapter.insertAllResponseTypeData(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.CusRequestResponseDetailJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                    CustomerRequestResponseTableAdapter.insertAllResponseTypeData(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.CusRequestResponseDetailJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case selRouteTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //ReasonTableAdapter.deleteReasonData();
                    RouteDetailsTableAdapter.insertAllRoute(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.selRouteJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case CusActivityTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    CustomerActivityTableAdapter.insertAllCustomerActivity(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.CusActivityJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }

            break;

            case ScheduledReturnTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CategoryTableAdapter.deleteCategoryData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        ScheduledReturnTableAdapter.insertData(String.valueOf(resultArray));
                        //SelectItemUomPhpCall();

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case DraftTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
//                    NewCollectionHeaderTableAdapter.insertDraftHeader(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.DraftJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        NewCollectionHeaderTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case ReturnPendingDataTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        RBCouponCountTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case GetCustomerCouponDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        BookCustomerDetailsTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case GetServiceRequestsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
//                    NewCollectionHeaderTableAdapter.insertDraftHeader(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.DraftJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        ServiceRequestMasterTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;

            case GetServiceJobsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
//                    NewCollectionHeaderTableAdapter.insertDraftHeader(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.DraftJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        ServiceJobHeaderTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }

                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case GetCouponMasterDetailsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CouponMasterTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }

                }

                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            //lmd changes

            case SelectAreaTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    AreaListTableAdapter.insertAllArea(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.SelectAreaJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case SelectTypeTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    TypeListTableAdapter.insertAllType(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.SelectTypeJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case CustomerMasterTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CustomerTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }

                }

                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case LoadInPreDeliveryInvoiceMasterDataTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CustomerTableAdapter.deleteCustomerData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        LoadHeaderTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }


//                        String[][] res = CustomVolleyRequest.returnResponse(response, SelectHelperJson,
//                                Constants.JSON_ARRAY_RESULT);
//                        HelperTableAdapter.insertAllHelper(res);

                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case SelectRouteItemUOMTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CategoryTableAdapter.deleteCategoryData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        RouteItemsSelUOMTableAdapter.insertDataFromLoadin(String.valueOf(resultArray));


                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case ReturnRequestsLMDTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        ScheduledReturnTableAdapter.insertReturnData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }

                }

                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case GetLMDTransactionTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //CustomerTableAdapter.deleteCustomerData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CustomerTransactionMasterTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case GetCurrencyMasterTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    //ReasonTableAdapter.deleteReasonData();
                    CurrencyTableAdapter.insertAllReason(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    GetCurrencyMasterJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;
            case GetFSRouteItemsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "Y");
                } else {
                    ServiceChargesTableAdapter.insertAllfieldServicecharges(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    GetFSRouteItemsDetailJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }
                masterPhpCount++;
                if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                    pbMasterDownload.incrementStep("Synced: " + tag);
                }
                handlePendingMasterPHPCalls();
            }
            break;





        }
    }
    public void downloadPDF() {
        ArrayList<CustomerDataModel> list = CustomerTableAdapter.getAllRouteCustomersPdfUrl();
        if (list.size() != 0) {
            for (int i = 0; i < list.size(); i++) {
                new DownloadFile().execute(list.get(i).getCbr_Path(),
                        list.get(i).getCus_Name() + ".pdf");
            }
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("approval")) {
            CheckNetworkStatus status = new CheckNetworkStatus(context);
            if (status.isConnected() != null) {
                if (!progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(context)
                        .setUrl(URLNEW + InsDeviceIDApprovalRequestPHP)
                        .setTag(InsDeviceIDApprovalRequestTag)
                        .setKeys(InsDeviceIDApprovalRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),getDeviceUniqueID(context),LoginSharedPref.getUsrId(),LoginSharedPref.getRotCompanyCode(),udpId})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                // Handle no internet connection
                showAlertDialog(context.getResources().getString(R.string.alert), context.getResources().getString(R.string.No_internet_connection),
                        context.getResources().getString(R.string.ok), "", InsDeviceIDApprovalRequestTag);
            }

        }else if(String.valueOf(tag).equals("sequence")) {
            sequenceIssuePhpCall();
        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("sequence")) {
            seqFlag = "N";
        }
    }

    private static class DownloadFile extends AsyncTask<String, Void, Void> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            //   showpDialog();
        }

        @Override
        protected Void doInBackground(String... strings) {

            String fileUrl = strings[0];
            String fileName = strings[1];


            File folder = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath()
                    + "/SFA Merchandiser/", "PDF");
            folder.mkdir();

            File pdfFile = new File(folder, fileName);

            try {
                pdfFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
            FileDownloader.downloadFile(fileUrl, pdfFile);
            return null;

        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            //   hidepDialog();
            //   Toast.makeText(getApplicationContext(), "Download PDf successfully", Toast.LENGTH_SHORT).show();

            //   Log.d("Download complete", "----------");
        }
    }
    public interface ManualDownloadComplete{
        void finished(String page);

    }

    public void RouteItemsUomTableInsertion(String pageNo) {

        Log.d("rot", LoginSharedPref.getRouteId());
        pbMasterDownload.setDescription(context.getResources().getString(R.string.Syncing_route_items_uom)+"-"+pageNo);
        new CustomVolleyRequest.Builder()
                .with(context)
                .setUrl(URL + routeItemsSelUOMPHP)
                .setListener(this)
                .setKeys(routeItemsSelUOMRequestKeys)
                .setValues(new String[]{
                        LoginSharedPref.getRouteId(),pageNo,
                        context.getString(R.string.datakey)
                })
                .setTag(routeItemsSelUOMTag)
                .setLogfile(true)
                .setFullResponsePrint(false)
                .start();

    }

    public void UpdateOpenStockLodinStatusStockPhp(String lih_id) {

        logFile.generateKeyValueLog("Update Opening Stock Status Called ", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));

        pbMasterDownload.setCancelable(false);
        pbMasterDownload.setTitle(context.getResources().getString(R.string.Please_wait));
        pbMasterDownload.setDescription(context.getResources().getString(R.string.Sync_load));

        if ( !pbMasterDownload.isShowing()) {
            pbMasterDownload.show();
        }
        new CustomVolleyRequest.Builder()
                .with(context)
                .setUrl(URL + InsUpdateOpenStockLodinStatusPHP)
                .setTag(Constants.InsUpdateOpenStockLodinStatusTag)
                .setKeys(Constants.InsUpdateOpenStockLodinStatusRequestKeys)
                .setValues(new String[]{ lih_id,LoginSharedPref.getUsrId(),"LD",LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(), context.getString(R.string.datakey)})
                .setListener(this)
                .setLogfile(true)
                .start();
    }
    public String getDeviceUniqueID(Context context) {
        String device_unique_id = Settings.Secure.getString(context.getContentResolver(),
                Settings.Secure.ANDROID_ID);
        return device_unique_id;
    }
    private void processDetailJson(String detailList,String headerid) {
//        try {
        String detailJson = "{\"DetailList\":" + detailList + "}";
        Log.d("BatchJson", detailJson);
        ArrayList<CouponCollectionDataModel> serialArray = new ArrayList<>();
        ArrayList<SerialArrayList> serialArrayHeader = new ArrayList<>();
        String[][] resNew = CustomVolleyRequest.returnResponse(detailJson, Constants.SelCouponVanStockDetailJson, Constants.JSON_ARRAY_COUPONDETAIL);
        for (String[] res : resNew) {
            CouponCollectionDataModel model = new CouponCollectionDataModel();
            model.setCph_ID(headerid);    //detail id
            model.setCpd_ID(res[0]);    //detail id
            model.setCpd_Cph_ID(res[1]);  //header id
            model.setCpd_Cpm_ID(res[2]);
            model.setCpm_Code(res[3]);
            model.setCpm_Name(res[4]);
            model.setCpd_HigherQty(res[5]);
            model.setCpd_AdjHigherQty(res[6]);
            model.setCpd_FinalHigherQty(res[7]);
            model.setStatus(res[8]);
            serialArray.add(model);
            processBookJson(res[9], res[1],res[2]);
        }
        CouponCollectionDetailTableAdapter.insertCouponCollectionDetails(serialArray);
        CouponVanStockTableAdapter.insertCouponVanStock(serialArray);
//        } catch (Exception e) {
//            Log.e("Error", "Batch JSON Processing Exception: " + e.getMessage());
//        }
    }
    private void processBookJson(String batchJsonString,String headerid,String couponId) {
//        try {
        String batchJson = "{\"BookDetail\":" + batchJsonString + "}";
        Log.d("BatchJson", batchJson);
        ArrayList<SerialArrayList> serialArray = new ArrayList<>();
        ArrayList<SerialArrayList> serialArrayHeader = new ArrayList<>();
        String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.SelCouponVanStockBookDetailJson, Constants.JSON_ARRAY_SERIAL);
        for (String[] res : resNew) {
            SerialArrayList model = new SerialArrayList();
            model.setCph_ID(headerid);
            model.setCpb_ID(res[0]);    //bookid
            model.setCpb_Cph_ID(res[1]);  //headerid
            model.setCpb_Cpd_ID(res[2]);  //detail id
            model.setCpb_Cpm_ID(couponId);
            model.setCpb_BookNumber(res[3]);
            model.setStatus(res[4]);
            model.setIsChecked(res[5]);
            serialArray.add(model);
            processBookLeafJson(res[6],couponId);

        }
//            BookLoadinDetailsTableAdapter.insertBookDetails(serialArray);
        BookDetailsTableAdapter.insertBookDetails(serialArray);
//        } catch (Exception e) {
//            Log.e("Error", "Batch JSON Processing Exception: " + e.getMessage());
//        }

    }
    private void processBookLeafJson(String batchleafJsonString,String couponid) {

        String batchleafJson = "{\"LeafDetail\":" + batchleafJsonString + "}";
        Log.d("LeafDetail", batchleafJson);
        ArrayList<SerialLeafArrayList> serialLeafArray = new ArrayList<>();
        String[][] resNew1 = CustomVolleyRequest.returnResponse(batchleafJson, Constants.SelCouponVanStockLeafDetailJson, Constants.JSON_ARRAY_SERIAL_LEAF);
        for (String[] res1 : resNew1) {
            SerialLeafArrayList model = new SerialLeafArrayList();
            model.setCbl_ID(res1[0]);    //bookid
            model.setCbl_Cph_ID(res1[1]);  //headerid
            model.setCbl_Cpd_ID(res1[2]);  //detail id
            model.setCbl_Cpb_ID(res1[3]);
            model.setCbl_Cpm_ID(couponid);
            model.setCbl_LeafNumber(res1[4]);
            model.setStatus(res1[5]);
            model.setIsCheckedLeaf(res1[6]);
            serialLeafArray.add(model);
        }
        BookLeafDetailsTableAdapter.insertBookLeafDetails(serialLeafArray);

    }
    private void processCouponItemMappingJson(String CouponItemMappingJsonString,String Couponid,String cph_id) {
        try {
            String batchJson = "{\"ItemDetail\":" + CouponItemMappingJsonString + "}";
            Log.d("ItemDetail", CouponItemMappingJsonString);
            ArrayList<ItemMappingArrayList> itemmappingArray = new ArrayList<>();
            String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.SelCouponVanStockItemDetailJson, Constants.JSON_ARRAY_ITEM_DETAIL);
            for (String[] res : resNew) {
                ItemMappingArrayList model = new ItemMappingArrayList();
//                model.setCpm_ID(Couponid);   //couponid
                model.setItm_id(res[0]);    //itmid
                model.setItm_Code(res[1]);
                model.setItm_Name(res[2]);
                model.setItm_Price(res[3]);
                itemmappingArray.add(model);
            }
            CouponItemMappingTableAdapter.insertCouponItemMapping(itemmappingArray);
        } catch (Exception e) {
            Log.e("Error", "Batch JSON Processing Exception: " + e.getMessage());
        }
    }

    private String getDeviceDetail() {


        String manufacturer = Build.MANUFACTURER;
        String model = Build.MODEL;
        String modelNumber = Build.DEVICE;

// internal memory
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSize = statFs.getBlockSizeLong();
        long totalBlocks = statFs.getBlockCountLong();
        long availableBlocks = statFs.getAvailableBlocksLong();

        long totalMemory = totalBlocks * blockSize;
        long remainingMemory = availableBlocks * blockSize;

        // External Memory (SD Card)
        long extTotalMemory = 0;
        long extRemainingMemory = 0;

        File[] externalDirs = ContextCompat.getExternalFilesDirs(context, null);
        for (File file : externalDirs) {
            if (file != null && Environment.isExternalStorageRemovable(file)) {
                StatFs extStat = new StatFs(file.getPath());
                long extBlockSize = extStat.getBlockSizeLong();
                long extTotalBlocks = extStat.getBlockCountLong();
                long extAvailableBlocks = extStat.getAvailableBlocksLong();

                extTotalMemory = extTotalBlocks * extBlockSize;
                extRemainingMemory = extAvailableBlocks * extBlockSize;
                break;
            }
        }

        // ---------------- RAM INFO ----------------
        ActivityManager activityManager = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        ActivityManager.MemoryInfo memInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memInfo);
        long totalRam = memInfo.totalMem;
        long availableRam = memInfo.availMem;

// ---------------- OS INFO ----------------
        String androidVersion = Build.VERSION.RELEASE;      // e.g., 14
        int apiLevel = Build.VERSION.SDK_INT;               // e.g., 34
        String securityPatch = Build.VERSION.SECURITY_PATCH;
        String buildId = Build.ID; //OS Model / Build ID

        Log.d("DEVICE_INFO",
                " Name: " + manufacturer + " " + model +
                        "\nModel Number: " + modelNumber +
                        "\nOS Version: Android " + androidVersion + " (API " + apiLevel + ")" +
                        "\nBuild ID: " + buildId +
                        "\nTotal Memory: " + formatSize(totalMemory) +
                        "\nRemaining Memory: " + formatSize(remainingMemory)+
                        (extTotalMemory == 0 ?
                                "\nExternal Memory: No SD Card Found"
                                :
                                "\nExternal Total Memory: " + formatSize(extTotalMemory) +
                                        "\nExternal Remaining Memory: " + formatSize(extRemainingMemory))
                        +
                        "\nTotal RAM: " + formatSize(totalRam) +
                        "\nAvailable RAM: " + formatSize(availableRam)
        );





        JSONObject obj;
        JSONArray jsonArray = new JSONArray();

        obj = new JSONObject();
        try {
            obj.put("Model", manufacturer + " " + model);
            obj.put("ModelNumber", modelNumber);
            obj.put("InternalMemory", formatSize(totalMemory));
            obj.put("RemainingInternalMemory", formatSize(remainingMemory));
            obj.put("OS_Version", " Android " + androidVersion + " (API " + apiLevel + ")");
            obj.put("OS_Model", buildId );
            obj.put("TotalRAM", formatSize(totalRam));
            obj.put("AvailableRAM", formatSize(availableRam));




//                obj.put("ExternalMemory",formatSize(extTotalMemory));
//                obj.put("RemainingExternalMemory", formatSize(extRemainingMemory));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        jsonArray.put(obj);

        Loggable.d("deviceInfo: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

    private String formatSize(long size) {
        double kb = size / 1024.0;
        double mb = kb / 1024.0;
        double gb = mb / 1024.0;
        return String.format(Locale.US, "%.2f GB", gb);
    }

}
