package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStatusCodes;
import com.google.android.gms.tasks.OnSuccessListener;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.dynamic.NewSalesJobDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch.ResReturnApprovalListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch.RestrictedReturnApprovalFragment;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BuyBackTempReturnBatchSerialTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempBuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RestrictedReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SalesPromoAssignItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetResReturnApprovalBatchStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetResReturnApprovalBatchStatusTag;
import static com.product.sfa.utils.volley.Constants.GetReturnApprovalBatchStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetReturnApprovalBatchStatusTag;
import static com.product.sfa.utils.volley.Constants.PostResReturnRequestBatchitemeditApprovalTag;
import static com.product.sfa.utils.volley.Constants.PostReturnRequestBatchitemeditApprovalTag;

public class RestrictedReturnInvNewActivity extends AppCompatActivity implements CustomAlertDialogOld.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack,NewPreviousReturnListener, GoogleApiClient.ConnectionCallbacks,
        GoogleApiClient.OnConnectionFailedListener, ResReturnApprovalListener {

    public ProgressBar progressBar;
    String pKey = "0",payment_type,retType;
    ImageView ivBack;
    TextView tvActivityTitle,tvHeaderTotalAmount, tvSubTotalAmt, tvVatAmt;
    Button btnProceed;
    String PageName = "";
    String customer_id, transaction_id,stvSubTotalAmt,stvVatAmt,stvHeaderTotalAmount;
    RelativeLayout rl_title;
    View albView;
    RelativeLayout  rlBack;
    LanguageManager languageManager;
    private ArrayList<ReturnArrayList> itemList = new ArrayList<>();
    private RecyclerView rvItems;
    private LogFile logFile;
    private ArrayList<ReturnArrayList> vanStockBatchList = new ArrayList<>();
    private RestrictedReturnInvNewAdapter returnAdapter;
    private ArrayList<BatchArrayListInvoice> batchList2 = new ArrayList<>();
    private ArrayList<ReturnArrayList> vanStockBatchList1 = new ArrayList<>();
    private ArrayList<ReturnPromoDetailDataModel> return_promo_details = new ArrayList<>();
    private ArrayList<ReturnArrayList> itemListBuyBack = new ArrayList<>();
    private FusedLocationProviderClient client;
    Context mContext;
    String subtotalnew="0.00",vatnew="0.00",totalamtnew="0.00";
    int position;
    BroadcastReceiver broadcast_reciever_retpromo;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restricted_return_inv_new);
        try{
        ReasonTableAdapter.init(this);
        LocationTableAdapter.init(this);
        SalesTransactionHeaderTableAdapter.init(this);
        SalesTransactionDetailTableAdapter.init(this);
        CustomerItemsTableAdapter.init(this);
        ReturnItemsTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        SalesPromoAssignItemsTableAdapter.init(this);
        TempReturnDetailTableAdapter.init(this);
        TempReturnDetailTableAdapter.deletetrxndetail();
        InvoiceHeaderTableAdapter.init(this);
        InvoiceDetailTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        RestrictedReturnBatchDataTableAdapter.init(this);
        TempRestrictedReturnBatchTableAdapter.init(this);
        TempBuyBackReturnBatchTableAdapter.init(this);
        BuyBackReturnBatchTableAdapter.init(this);
        TempRestrictedReturnTableAdapter.init(this);
        CustomerVisitStatusTableAdapter.init(this);
        BuyBackTempReturnBatchSerialTableAdapter.init(this);
        TempReturnDetailTableAdapter.deletetrxndetail();

        BuyBackTempReturnBatchSerialTableAdapter.deletetrxndetail();

        cast();

        getIntentValues();
        initCustomerRecyclerView();
        getItemdata();
        listeners();
        initValuesToViews();


        client = LocationServices.getFusedLocationProviderClient(this);


        String returnApproval = "";
        String bApprovalString = "";

        boolean hasRestrictedReturn = (LoginSharedPref.getRotRestrictedReturnApproval().contains("GR") && PageName.equals("GR")) ||
                (LoginSharedPref.getRotRestrictedReturnApproval().contains("BR") && PageName.equals("BR"));

        boolean hasBatchEdit = (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("GR") && PageName.equals("GR")) ||
                (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("BR") && PageName.equals("BR"));

        if (hasRestrictedReturn) {
            returnApproval = "R";
        }
        if (hasBatchEdit) {
            bApprovalString = "B";
        }
        int manualCount = TempRestrictedReturnBatchTableAdapter.IsManualaBtchExists(PageName,"M");

        if(returnApproval.equals("R") || (bApprovalString.equals("B") && manualCount >0)){
            btnProceed.setText(getResources().getString(R.string.send_for_approval));
        }
        else
        {
            btnProceed.setText(getResources().getString(R.string.proceed));
        }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        try{
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                this.registerReceiver(broadcast_reciever_retpromo, new IntentFilter("ret"),Context.RECEIVER_NOT_EXPORTED);

            } else {
                this.registerReceiver(broadcast_reciever_retpromo, new IntentFilter("ret"));

            }

            getItemdata();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }


    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        this.unregisterReceiver(broadcast_reciever_retpromo);
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("payment_type", payment_type);
        outState.putString("retType", retType);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
            PageName = getIntent().getStringExtra("PageName");
            retType = getIntent().getStringExtra("retType");
        } else {
            throw new RuntimeException("No Page Name has been send via intent");
        }

    }
    private void initCustomerRecyclerView() {
        try {

            rvItems = findViewById(R.id.rv_items_return);
            setCustomerLayoutManager();
            returnAdapter = new RestrictedReturnInvNewAdapter(this, itemList, customer_id, payment_type, PageName);
            rvItems.setAdapter(returnAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }


    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void getItemdata() {
        try {
            ArrayList<ReturnArrayList> list = new ArrayList<>();
            itemList.clear();
            list = TempRestrictedReturnTableAdapter.getSalesDetailsData();
            for (int i = 0; i < list.size(); i++) {
                ReturnArrayList model = new ReturnArrayList();
                model.setTransType(list.get(i).getTransactionType());
                if (languageManager.getLang().equals("en")) {
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItemId()));
                    model.setReason(ReasonTableAdapter.getSingleReasonName(list.get(i).getRsn_id()));
                } else {
                    model.setArabicName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItemId()));
                    model.setReason(ReasonTableAdapter.getSingleArabicReasonName(list.get(i).getRsn_id()));
                }
                model.setCaseQty(list.get(i).getCaseQty());
                model.setPieceQty(list.get(i).getPieceQty());
                model.setConfirmFlag(list.get(i).getConfirmFlag());
                model.setConfirmFlagN(list.get(i).getConfirmFlagN());
                model.setH_uom_id(list.get(i).getH_uom_id());
                model.setL_uom_id(list.get(i).getL_uom_id());
                model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getH_uom_id()));
                model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getL_uom_id()));
                Double subTotal = (Double.parseDouble(list.get(i).getCaseQty()) * Double.parseDouble(list.get(i).getCasePrice()) +
                        Double.parseDouble(list.get(i).getPieceQty()) * Double.parseDouble(list.get(i).getPiecePrice()))
                        - Double.parseDouble(list.get(i).getDiscount());
                String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                model.setAmount(SubTot);
                model.setH_uom_upc(list.get(i).getH_uom_upc());
                model.setL_uom_upc(list.get(i).getL_uom_upc());
                model.setCasePrice(list.get(i).getCasePrice());
                model.setPiecePrice(list.get(i).getPiecePrice());
                model.setTotalQty(list.get(i).getTotalQty());
                model.setItemId(list.get(i).getItemId());
                model.setInvoiceNo(list.get(i).getInvoiceNo());
                model.setSal_id(list.get(i).getSal_id());
                model.setMode("Offline");
                int prmid = 0;
                prmid = ReturnItemsTableAdapter.getprm_id(list.get(i).getInvoiceNo(), list.get(i).getItemId());
                String prn_trn_id ="";
                if(prmid == 0){
                    prn_trn_id = "";
                }else {
                    prn_trn_id = list.get(i).getSal_id() + "0" + String.valueOf(prmid);
                }
                model.setPrn_trn_id(prn_trn_id);
                model.setPrm_id(String.valueOf(prmid));
                model.setSpec(list.get(i).getSpec());
                model.setItem_img(list.get(i).getItem_img());
                model.setEcaseqty(list.get(i).getEcaseqty());
                model.setEpieceqty(list.get(i).getEpieceqty());
                model.setElgHUom(list.get(i).getElgHUom());
                model.setElgLUom(list.get(i).getElgLUom());
                model.setRsn_id(list.get(i).getRsn_id());
                model.setTransactionType(list.get(i).getTransactionType());
                model.setTransTypenew(list.get(i).getTransTypenew());
                model.setDiscount(list.get(i).getDiscount());
                model.setApprovalStatus(list.get(i).getApprovalStatus());
                model.setApprovalReasonId(list.get(i).getApprovalReasonId());
                String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                if (enabled.equals("Y")) {
                    model.setIsVatEnabled("Y");
                } else {
                    model.setIsVatEnabled("N");
                }
                model.setVatPercentage(list.get(i).getVatPercentage());
                model.setOrdId(list.get(i).getInvoiceNo());
                model.setApprovalStatus(list.get(i).getApprovalStatus());
                model.setApprovalReasonId(list.get(i).getApprovalReasonId());
                model.setWeighing_item(list.get(i).getWeighing_item());
                model.setEcaseInvqty(list.get(i).getEcaseInvqty());
                model.setEpieceInvqty(list.get(i).getEpieceInvqty());
                model.setElgInvHuom(list.get(i).getElgInvHuom());
                model.setElgInvLUom(list.get(i).getElgInvLUom());
                model.setInvoice_item(list.get(i).getInvoice_item());
                model.setVatPercentage(RouteItemsTableAdapter.getvatpercentage(customer_id, list.get(i).getItemId()));
                model.setIndex(String.valueOf(i));
                itemList.add(model);

            }

            returnAdapter.notifyDataSetChanged();
            priceCalculation(1);

        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }

    public void priceCalculation(int pageload) {

        try{

            double subTotal = 0;
            double vatPercent = 0.00;
            double subTotalNew = 0;
            double vatNew = 0.00;
            double subTot = subTotalNew;
            double vatLast = vatNew;
            ArrayList<ReturnArrayList> list = new ArrayList<>();
            list.clear();
            list = TempRestrictedReturnTableAdapter.getReturnDataForCalculation();
            for (int i = 0; i < list.size(); i++) {
                double lineTotal = (( Double.parseDouble(list.get(i).getCaseQty()) *
                        Float.parseFloat(list.get(i).getCasePrice()) +  Double.parseDouble(list.get(i).getPieceQty()) *
                        Float.parseFloat(list.get(i).getPiecePrice())) - Float.parseFloat(list.get(i).getDiscount()));
                subTotal = subTotal + lineTotal;
                String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                if (enabled.equals("Y")) {
                    String vatPercentage = RouteItemsTableAdapter.getvatpercentage(customer_id, list.get(i).getItemId());
                    double vat = (Double.parseDouble(vatPercentage) / 100) * lineTotal;
                    vatPercent = vatPercent + vat;
                }
            }


            tvSubTotalAmt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            stvSubTotalAmt=("-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            tvVatAmt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            stvVatAmt=("-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            tvHeaderTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " -" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
            stvHeaderTotalAmount=(StartEndDayProcessSharedPref.getCurrency() + " -" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");


        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }

    public Boolean isRejectedData() {
        int flag = 1; // Assume no rejected data
        try {
            for (int i = 0; i < itemList.size(); i++) {
                String status = itemList.get(i).getApprovalStatus();
                if ("R".equals(status)) {
                    flag = 0; // Found a rejected item
                    break;    // No need to check further
                }
            }
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
        }

        return flag == 0; // true if rejected data found
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(RestrictedReturnInvNewActivity.this, ReturnActivity.class);
        intent.putExtra("customer_id", customer_id);
        intent.putExtra("transaction_id", transaction_id);
        intent.putExtra("payment_type", payment_type);
        intent.putExtra("PageName", PageName);
        intent.putExtra("retType", "RE");
        startActivity(intent);
        finish();
    }

    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                super.onBackPressed();
                Intent intent = new Intent(RestrictedReturnInvNewActivity.this, ReturnActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("PageName", PageName);
                intent.putExtra("retType", "RE");
                startActivity(intent);
                finish();
            });
            btnProceed.setOnClickListener(view -> {
                if (itemList.size() > 0) {
                    if (!isRejectedData()) {
                        showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
                    } else {
                        showAlertDialog("", getResources().getString(R.string.Some_items_in_the_list_have_been_rejected_You_cannot_continue), getResources().getString(R.string.ok), "", "");
                    }

                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Add_some_items), getResources().getString(R.string.ok), "", "alert");
                }
            });

            broadcast_reciever_retpromo = new BroadcastReceiver() {
                @Override
                public void onReceive(Context arg0, Intent intent) {
                    String action = intent.getAction();
                    if (action.equals("ret")) {

                        String inv_no = intent.getStringExtra("inv_no");
                        String prn_trn_id = intent.getStringExtra("prn_trn_id");
                        String rsnid = intent.getStringExtra("rsnid");
                        String rsn = intent.getStringExtra("rsn");
                        return_promo_details.clear();
                        return_promo_details = TempReturnDetailTableAdapter.getReturnPromoDetails();
                        itemListBuyBack.clear();
                        for (int i = 0; i < return_promo_details.size(); i++) {
                            ReturnArrayList rwModel = new ReturnArrayList();
                            //rwModel.setOrderType(orderList.get(orderTypeSpinner.getSelectedItemPosition()).getName());
                            rwModel.setItemName(return_promo_details.get(i).getCld_itm_name());
                            rwModel.setInvoiceNo(inv_no);
                            rwModel.setReason(rsn);
                            rwModel.setRsn_id(rsnid);
                            rwModel.setPrm_id(return_promo_details.get(i).getPrm_id());
                            rwModel.setSal_id(return_promo_details.get(i).getSal_id());
                            rwModel.setSpa_prm_id(return_promo_details.get(i).getSpa_prm_id());
                            rwModel.setPrn_trn_id(prn_trn_id);
                            rwModel.setCaseQty(return_promo_details.get(i).getRcaseqty());
                            rwModel.setPieceQty(return_promo_details.get(i).getRpieceqty());
                            rwModel.setTotalQty(return_promo_details.get(i).getTotalQty());
                            rwModel.setH_uom_id(return_promo_details.get(i).getH_uom_id());
                            rwModel.setL_uom_id(return_promo_details.get(i).getL_uom_id());
                            rwModel.setItemId(return_promo_details.get(i).getCld_itm_id());
                            rwModel.setSpec(return_promo_details.get(i).getSpec());
                            rwModel.setWeighing_item(return_promo_details.get(i).getWeighing_item());
                            rwModel.setH_uom_upc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(return_promo_details.get(i).getCld_itm_id(), return_promo_details.get(i).getH_uom_id()));
                            rwModel.setL_uom_upc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(return_promo_details.get(i).getCld_itm_id(), return_promo_details.get(i).getL_uom_id()));
                            rwModel.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(return_promo_details.get(i).getH_uom_id()));
                            rwModel.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(return_promo_details.get(i).getL_uom_id()));
                            rwModel.setEcaseqty("0");
                            rwModel.setEcaseInvqty("0");
                            rwModel.setEpieceqty("0");
                            rwModel.setEpieceInvqty("0");
                            rwModel.setElgHUom("0");
                            rwModel.setElgLUom("0");
                            rwModel.setCasePrice("0");
                            rwModel.setPiecePrice("0");
                            rwModel.setIsVatEnabled("N");
                            rwModel.setVatPercentage("0");
                            rwModel.setMode("Online");
                            rwModel.setDln_delivery_no(return_promo_details.get(i).getInv_no());
                            Double subTotal = 0.0;
                            String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                            rwModel.setAmount(SubTot);
                            Double Disc1 = 0.0;
                            rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc1));
                            rwModel.setOrdId(return_promo_details.get(i).getOrdId());
                            rwModel.setTransTypenew("BBF" + PageName);
                            rwModel.setTransactionType("BBF");
                            rwModel.setDisc("0");
                            rwModel.setConfirmFlagN("N");
                            rwModel.setConfirmFlag("Y");
//                        itemList.add(rwModel);
                            itemListBuyBack.add(rwModel);


//                        returnAdapter.notifyDataSetChanged();

                        }
//                    TempRestrictedReturnTableAdapter.insertBuyBackReturnDetail(itemListBuyBack,PageName);


                        for (int k = 0; k < itemListBuyBack.size(); k++) {
                            int itmId = 0;
                            if (PageName.equals("GR")) {
                                itmId = TempRestrictedReturnTableAdapter.IsItemBuyBackExits(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFGR", "S");
                            } else {
                                itmId = TempRestrictedReturnTableAdapter.IsItemBuyBackExits(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFBR", "S");
                            }

                            if (itmId == 0) {
                                TempRestrictedReturnTableAdapter.insertReturnDetail(itemListBuyBack.get(k), PageName, "S");
                            } else {
                                if (PageName.equals("GR")) {
                                    if (itemListBuyBack.get(k).getWeighing_item().equals("N")) {
                                        int caseQty = TempRestrictedReturnTableAdapter.getCaseQty(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFGR", "S");
                                        int piecyQty = TempRestrictedReturnTableAdapter.getPieceQty(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFGR", "S");
                                        int totalCQty = caseQty + Integer.parseInt(itemListBuyBack.get(k).getCaseQty());
                                        int totalPQty = piecyQty + Integer.parseInt(itemListBuyBack.get(k).getPieceQty());
                                        TempRestrictedReturnTableAdapter.updateQtyNew(itemListBuyBack.get(k).getItemId(), String.valueOf(totalCQty), String.valueOf(totalPQty), itemListBuyBack.get(k).getInvoiceNo(), "BBFGR", "S");
                                    } else {
                                        double caseQty = TempRestrictedReturnTableAdapter.getCaseQtyDb(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFGR", "S");
                                        double piecyQty = TempRestrictedReturnTableAdapter.getPieceQtyDb(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFGR", "S");
                                        double totalCQty = caseQty + Double.parseDouble(itemListBuyBack.get(k).getCaseQty());
                                        double totalPQty = piecyQty + Double.parseDouble(itemListBuyBack.get(k).getPieceQty());
                                        TempRestrictedReturnTableAdapter.updateQtyNew(itemListBuyBack.get(k).getItemId(), String.valueOf(totalCQty), String.valueOf(totalPQty), itemListBuyBack.get(k).getInvoiceNo(), "BBFGR", "S");
                                    }
                                } else {
                                    if (itemListBuyBack.get(k).getWeighing_item().equals("N")) {
                                        int caseQty = TempRestrictedReturnTableAdapter.getCaseQty(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFBR", "S");
                                        int piecyQty = TempRestrictedReturnTableAdapter.getPieceQty(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFBR", "S");
                                        int totalCQty = caseQty + Integer.parseInt(itemListBuyBack.get(k).getCaseQty());
                                        int totalPQty = piecyQty + Integer.parseInt(itemListBuyBack.get(k).getPieceQty());
                                        TempRestrictedReturnTableAdapter.updateQtyNew(itemListBuyBack.get(k).getItemId(), String.valueOf(totalCQty), String.valueOf(totalPQty), itemListBuyBack.get(k).getInvoiceNo(), "BBFBR", "S");
                                    } else {
                                        double caseQty = TempRestrictedReturnTableAdapter.getCaseQtyDb(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFBR", "S");
                                        double piecyQty = TempRestrictedReturnTableAdapter.getPieceQtyDb(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFBR", "S");
                                        double totalCQty = caseQty + Double.parseDouble(itemListBuyBack.get(k).getCaseQty());
                                        double totalPQty = piecyQty + Double.parseDouble(itemListBuyBack.get(k).getPieceQty());
                                        TempRestrictedReturnTableAdapter.updateQtyNew(itemListBuyBack.get(k).getItemId(), String.valueOf(totalCQty), String.valueOf(totalPQty), itemListBuyBack.get(k).getInvoiceNo(), "BBFBR", "S");
                                    }
                                }
                            }
//                        TempRestrictedReturnTableAdapter.insertBuyReturnDetail(itemListBuyBack, PageName);

                            if (PageName.equals("GR")) {
                                batchList2.clear();
                                batchList2 = BuyBackTempReturnBatchSerialTableAdapter.getAllBatchBuyData(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), itemListBuyBack.get(k).getSpec(), "BBFGR");
                            } else {
                                batchList2.clear();
                                batchList2 = BuyBackTempReturnBatchSerialTableAdapter.getAllBatchBuyData(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), itemListBuyBack.get(k).getSpec(), "BBFBR");
                            }
                            for (int j = 0; j < batchList2.size(); j++) {
                                int batchBad = TempBuyBackReturnBatchTableAdapter.IsBatchExists(batchList2.get(j).getItemId(), batchList2.get(j).getBatch_Code(), batchList2.get(j).getSpec(), batchList2.get(j).getInvoiceNumber());
                                if (batchBad == 0) {
                                    TempBuyBackReturnBatchTableAdapter.insertAllResBatchData(batchList2.get(j));
                                } else {
                                    if (batchList2.get(k).getWeighingItem().equals("N")) {
                                        int batchQty = TempBuyBackReturnBatchTableAdapter.getBatchQty(batchList2.get(j).getItemId(), batchList2.get(j).getBatch_Code(), batchList2.get(j).getSpec(), batchList2.get(j).getInvoiceNumber());
                                        int totalQty = batchQty + Integer.parseInt(batchList2.get(j).getBatchQty());
                                        TempBuyBackReturnBatchTableAdapter.updateBatchQtyOp(batchList2.get(j).getItemId(), String.valueOf(totalQty), batchList2.get(j).getBatch_Code(), batchList2.get(j).getSpec(), batchList2.get(j).getInvoiceNumber());
                                    } else {
                                        double batchQty = TempBuyBackReturnBatchTableAdapter.getBatchQtyD(batchList2.get(j).getItemId(), batchList2.get(j).getBatch_Code(), batchList2.get(j).getSpec(), batchList2.get(j).getInvoiceNumber());
                                        double totalQty = batchQty + Double.parseDouble(batchList2.get(j).getBatchQty());
                                        TempBuyBackReturnBatchTableAdapter.updateBatchQtyOp(batchList2.get(j).getItemId(), String.valueOf(totalQty), batchList2.get(j).getBatch_Code(), batchList2.get(j).getSpec(), batchList2.get(j).getInvoiceNumber());
                                    }
                                }
                            }
                        }

                        getItemdata();
                        TempReturnDetailTableAdapter.deletetrxndetail();
                        BuyBackTempReturnBatchSerialTableAdapter.deletetrxndetail();


                    }

                }
            };
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }


    private void sendReturnDataForApproval() {
        try {
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            String approvalString = "";

            boolean hasRestrictedReturn = (LoginSharedPref.getRotRestrictedReturnApproval().contains("GR") && PageName.equals("GR")) ||
                    (LoginSharedPref.getRotRestrictedReturnApproval().contains("BR") && PageName.equals("BR"));

            boolean hasBatchEdit = (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("GR") && PageName.equals("GR")) ||
                    (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("BR") && PageName.equals("BR"));

            if (hasRestrictedReturn) {
                approvalString += "R";
            }

            if (hasBatchEdit) {
                if (!approvalString.isEmpty()) {
                    approvalString += ",";
                }
                approvalString += "B";
            }

            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.PostResReturnRequestBatchitemeditApprovalPHP)
                        .setTag(PostResReturnRequestBatchitemeditApprovalTag)
                        .setKeys(Constants.PostResReturnRequestBatchitemeditApprovalKeys)
                        .setValues(new String[]{"0",approvalString,LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(),PageName,customer_id,"","P",getItemBatchJson(),LoginSharedPref.getRotCompanyCode(),cseID})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", Constants.UserListTag);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }

    private String getItemBatchJson() {
        String approvalString = "";

        boolean hasRestrictedReturn = (LoginSharedPref.getRotRestrictedReturnApproval().contains("GR") && PageName.equals("GR")) ||
                (LoginSharedPref.getRotRestrictedReturnApproval().contains("BR") && PageName.equals("BR"));

        boolean hasBatchEdit = (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("GR") && PageName.equals("GR")) ||
                (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("BR") && PageName.equals("BR"));

        if (hasRestrictedReturn) {
            approvalString += "R";
        }

        if (hasBatchEdit) {
            if (!approvalString.isEmpty()) {
                approvalString += ",";
            }
            approvalString += "B";
        }

        String RTApprovalString = "";
        String BTApprovalString = "";

        boolean RestrictedReturnAp = LoginSharedPref.getRotRestrictedReturnApproval().contains("GR") ||
                LoginSharedPref.getRotRestrictedReturnApproval().contains("BR");

        boolean BatchEditAP = LoginSharedPref.getRotEnablebatchitemeditApproval().contains("GR") ||
                LoginSharedPref.getRotEnablebatchitemeditApproval().contains("BR");

        if (RestrictedReturnAp) {
            RTApprovalString = "R";
        }
        if (BatchEditAP) {
            BTApprovalString = "B";
        }
        int manualCount = TempRestrictedReturnBatchTableAdapter.IsManualaBtchExists(PageName,"M");

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        if(RTApprovalString.equals("R") && BTApprovalString.equals("B")) {
            vanStockBatchList1 = TempRestrictedReturnTableAdapter.getSalesDetailsReturnNewApp();
        }else if(RTApprovalString.equals("R") && BTApprovalString.equals("")) {
            vanStockBatchList1 = TempRestrictedReturnTableAdapter.getSalesDetailsReturnNewApp();
        }else if(RTApprovalString.equals("") && BTApprovalString.equals("B")) {
            if(manualCount >0){
                vanStockBatchList1 = TempRestrictedReturnTableAdapter.getManualDetailsReturn(PageName);
            }
        }
        for (int i = 0; i < vanStockBatchList1.size(); i++) {
            obj = new JSONObject();
            try {
                Double total = (Double.parseDouble(vanStockBatchList1.get(i).getCaseQty()) * Double.parseDouble(vanStockBatchList1.get(i).getCasePrice()) +
                        (Double.parseDouble(vanStockBatchList1.get(i).getPieceQty()) * Double.parseDouble(vanStockBatchList1.get(i).getPiecePrice())));
//                Double vat1 = (Double.parseDouble(vanStockBatchList1.get(i).getVatPercentage()) / 100) * total;

                String vatStr = vanStockBatchList1.get(i).getVatPercentage();

                double vatPercent = 0.0;

                if (vatStr != null && !vatStr.trim().isEmpty()) {
                    vatPercent = Double.parseDouble(vatStr);
                }

                Double vat1 = (vatPercent / 100) * total;
                String VatTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat1);

                DateTimeModel model2 = new DateTimeModel();
                model2.setValue(vanStockBatchList1.get(i).getBatch_Date());
                model2.setFromFormat(DateTimeModel.DDMMMYYYY);
                model2.setToFormat(DateTimeModel.YYYYMMDD);
                String date = DateTimeUtils.parseTwoDateFormats(model2);
                obj.put("ItemId", vanStockBatchList1.get(i).getItemId());
                obj.put("HigherUOM", vanStockBatchList1.get(i).getH_uom_id());
                obj.put("HigherQty", vanStockBatchList1.get(i).getCaseQty());
                obj.put("LowerUOM", vanStockBatchList1.get(i).getL_uom_id());
                obj.put("LowerQty", vanStockBatchList1.get(i).getPieceQty());
                obj.put("invId",  vanStockBatchList1.get(i).getSal_id());
                obj.put("batchno", vanStockBatchList1.get(i).getBatch_Code());
                obj.put("Expirydate", date);
                obj.put("BatchQty", vanStockBatchList1.get(i).getBatchQty());
                obj.put("Type", approvalString);
                obj.put("Batchtype", vanStockBatchList1.get(i).getAddNewBatchFlag());
                obj.put("radVAT", VatTot);
                obj.put("radGrandTotal", vanStockBatchList1.get(i).getAmount());
                obj.put("ReasonId", vanStockBatchList1.get(i).getRsn_id());
                obj.put("TransType", vanStockBatchList1.get(i).getTransTypenew());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }


    private void cast() {
        try {

            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            btnProceed = findViewById(R.id.btn_proceed_return);
            rl_title = albView.findViewById(R.id.rl_title);
            tvSubTotalAmt = findViewById(R.id.tv_sub_total_val_return);
            tvVatAmt = findViewById(R.id.tv_vat_val_return);
            tvHeaderTotalAmount = findViewById(R.id.tv_total_val_return_detail);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);

            if (logFile == null)
                logFile = new LogFile(this);


            new DismissKeyboard(this, findViewById(R.id.rl_return_activity));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }

    }

    private void initValuesToViews() {
        try {
            if (String.valueOf(PageName).equals("GR")) {
                tvActivityTitle.setText(getText(R.string.good_return));
            } else {
                tvActivityTitle.setText(getText(R.string.bad_return));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    private String getCalculatedBatchNew() {

        String result = "";

        try {
            for (int i = 0; i < itemList.size(); i++) {

                if (itemList.get(i).getSpec().equals("Y")
                        && itemList.get(i).getWeighing_item().equals("N") && itemList.get(i).getInvoice_item().equals("S")) {

                    int OldHQty = Integer.parseInt(
                            InvoiceDetailTableAdapter.GetgetHUomQtSum(
                                    itemList.get(i).getInvoiceNo(),
                                    itemList.get(i).getItemId()
                            )
                    );

                    int OldLQty = Integer.parseInt(
                            InvoiceDetailTableAdapter.GetgetLUomQtySum(
                                    itemList.get(i).getInvoiceNo(),
                                    itemList.get(i).getItemId()
                            )
                    );

                    if (itemList.get(i).getConfirmFlagN().equals("N")) {

                    } else {

                        String pair = itemList.get(i).getItemId()
                                + "|" + itemList.get(i).getInvoiceNo();

                        if (result.isEmpty()) {
                            result = pair;
                        } else {
                            result = result + "," + pair;
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result.isEmpty() ? "Y" : result;
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("proceed")) {
                if (itemList.size() > 0) {
                    String itemFlag = "";
//                for (int i = 0; i < itemList.size(); i++) {
//                    if (itemList.get(i).getSpec().equals("Y") && itemList.get(i).getWeighing_item().equals("N") && (itemList.get(i).getTransTypenew().equals("GR") || itemList.get(i).getTransTypenew().equals("BR"))) {
//                        if ((Integer.parseInt(itemList.get(i).getCaseQty()) <= Integer.parseInt(itemList.get(i).getEcaseqty()) && Integer.parseInt(itemList.get(i).getPieceQty()) <= Integer.parseInt(itemList.get(i).getEpieceqty())) && (Integer.parseInt(itemList.get(i).getH_uom_id()) == Integer.parseInt(itemList.get(i).getElgHUom()) && Integer.parseInt(itemList.get(i).getL_uom_id()) == Integer.parseInt(itemList.get(i).getElgLUom()))) {
//                            itemFlag = "N";
//                        } else {
//                            itemFlag = "Y";
//                            position = i;
//                            break;
//                        }
//                    }else if (itemList.get(i).getSpec().equals("Y") && itemList.get(i).getWeighing_item().equals("Y") && (itemList.get(i).getTransTypenew().equals("GR") || itemList.get(i).getTransTypenew().equals("BR"))) {
//
//                        if ((Double.parseDouble(itemList.get(i).getCaseQty()) <= Double.parseDouble(itemList.get(i).getEcaseqty()) && Double.parseDouble(itemList.get(i).getPieceQty()) <= Double.parseDouble(itemList.get(i).getEpieceqty())) && (Integer.parseInt(itemList.get(i).getH_uom_id()) == Integer.parseInt(itemList.get(i).getElgHUom()) && Integer.parseInt(itemList.get(i).getL_uom_id()) == Integer.parseInt(itemList.get(i).getElgLUom()))) {
//                            itemFlag = "N";
//                        } else {
//                            itemFlag = "Y";
//                            position = i;
//                            break;
//                        }
//                    }
//                    else {
//                        itemFlag = "N";
//                    }
//                }
                    for (int i = 0; i < itemList.size(); i++) {
                        int OldHQty = 0,OldLQty=0;
                        OldHQty = Integer.parseInt(InvoiceDetailTableAdapter.GetgetHUomQtSum(itemList.get(i).getInvoiceNo(), itemList.get(i).getItemId()));
                        OldLQty = Integer.parseInt(InvoiceDetailTableAdapter.GetgetLUomQtySum(itemList.get(i).getInvoiceNo(), itemList.get(i).getItemId()));
                        if (itemList.get(i).getSpec().equals("Y") && (itemList.get(i).getTransTypenew().equals("GR") || itemList.get(i).getTransTypenew().equals("BR"))) {
                            if (itemList.get(i).getConfirmFlagN().equals("N") && (OldHQty <= Integer.parseInt(itemList.get(i).getEcaseInvqty()) && OldLQty <= Integer.parseInt(itemList.get(i).getEpieceInvqty()))) {
                                itemFlag = "N";
                            } else {
                                itemFlag = "Y";
                                position = i;
                                break;
                            }
                        } else {
                            itemFlag = "N";
                        }
                    }
//                    if (itemFlag.equals("Y")) {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.The_qty_taken_along_the_following_invoice) + " " + itemList.get(position).getInvoiceNo() + " " + getResources().getString(R.string.is_not_matching_the_sold_qty_and_its_UOMs_Kindly_check_and_adjust_the_qty_accordingly), getResources().getString(R.string.ok), "", "");
//
//                    }
                    if (!getCalculatedBatchNew().equals("Y")) {
                        ResReturnInvoiceErrorFragment undoDialogFragment = new ResReturnInvoiceErrorFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("isPage", "Return");
                        bundle.putString("itemInvoice", getCalculatedBatchNew());
                        bundle.putString("isIssue", "finalQtyIssue");
                        undoDialogFragment.setArguments(bundle);
                        undoDialogFragment.show(getSupportFragmentManager(), "undo");
                    }
                    else {
//                    if ((LoginSharedPref.getRotRestrictedReturnApproval().contains("GR") && PageName.equals("GR"))
//                            || (LoginSharedPref.getRotRestrictedReturnApproval().contains("BR") && PageName.equals("BR"))) {
//
//                        Double subtotamt = -Double.parseDouble(stvSubTotalAmt.trim());
//                        Double subtotal = subtotamt;
//                        Double vat = Double.parseDouble(stvVatAmt.trim());
//                        Double tot = subtotal + vat;
//
//                        CheckNetworkStatus status2 = new CheckNetworkStatus(getApplicationContext());
//                        if (status2.isConnected() != null) {
//                            subtotalnew = String.valueOf(subtotal);
//                            vatnew = String.valueOf(vat);
//                            totalamtnew = String.valueOf(tot);
//                            sendReturnDataForApproval();
//
//                        }
//                    } else {

//                        saveData();
//                    }
                        String flag = "N";
                        ArrayList<BatchArrayListInvoice> model;
                        model = TempRestrictedReturnBatchTableAdapter.getAllBatchDataWithFlag(customer_id, PageName, "N");
                        for (int i = 0; i < model.size(); i++) {
                            boolean allApprovedN = TempRestrictedReturnBatchTableAdapter.isAllApprovalStatusEmptyOrNull(model.get(i).getItemId(), model.get(i).getInvoiceNumber(), model.get(i).getSpec(), customer_id, PageName, "N");
                            if (allApprovedN) {
                                flag = "Y";
                                break;
                            } else {
                                flag = "N";
                            }

                        }

                        String flagBuyBack = "N";
                        ArrayList<BatchArrayListInvoice> model1;
                        model1 = TempBuyBackReturnBatchTableAdapter.getAllBatchDataWithFlag("N");
                        for (int i = 0; i < model1.size(); i++) {
                            boolean allApprovedN = TempBuyBackReturnBatchTableAdapter.isAllApprovalStatusEmptyOrNull(model1.get(i).getItemId(), model1.get(i).getInvoiceNumber(), model1.get(i).getSpec(), PageName, "N");
                            if (allApprovedN) {
                                flagBuyBack = "Y";
                                break;
                            } else {
                                flagBuyBack = "N";
                            }

                        }

                        String approvalString = "";
                        String batchApprovalString = "";

                        boolean hasRestrictedReturn = (LoginSharedPref.getRotRestrictedReturnApproval().contains("GR") && PageName.equals("GR")) ||
                                (LoginSharedPref.getRotRestrictedReturnApproval().contains("BR") && PageName.equals("BR"));

                        boolean hasBatchEdit = (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("GR") && PageName.equals("GR")) ||
                                (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("BR") && PageName.equals("BR"));

                        if (hasRestrictedReturn) {
                            approvalString = "R";
                        }
                        if (hasBatchEdit) {
                            batchApprovalString = "B";
                        }
                        int manualCount = TempRestrictedReturnBatchTableAdapter.IsManualaBtchExists(PageName, "M");
                        int manualApprovalStatus = TempRestrictedReturnBatchTableAdapter.getNullOrEmptyApprovalStatusCount("M", "Y", PageName);

                        int returnCount = TempRestrictedReturnTableAdapter.IsExists();
                        int getNullOrEmptyApprovalStatusCount = TempRestrictedReturnTableAdapter.getNullOrEmptyApprovalStatusCount(PageName);


                        if ((approvalString.equals("R") && returnCount > 0 && (getNullOrEmptyApprovalStatusCount > 0 || (flag.equals("Y") || flagBuyBack.equals("Y")))) || (batchApprovalString.equals("B") && manualCount > 0 && manualApprovalStatus > 0)) {

                            Double subtotamt = -Double.parseDouble(stvSubTotalAmt.trim());
                            Double subtotal = subtotamt;
                            Double vat = Double.parseDouble(stvVatAmt.trim());
                            Double tot = subtotal + vat;

                            CheckNetworkStatus status2 = new CheckNetworkStatus(getApplicationContext());
                            if (status2.isConnected() != null) {
                                subtotalnew = String.valueOf(subtotal);
                                vatnew = String.valueOf(vat);
                                totalamtnew = String.valueOf(tot);
                                sendReturnDataForApproval();

                            }
                        } else {

                            saveData();
                        }
                    }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {

            if (tag == PostResReturnRequestBatchitemeditApprovalTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    progressBar.dismiss();

                }
                else {
                    try {
                        progressBar.dismiss();
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.PostResReturnRequestBatchitemeditApprovalJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
//                                save();

                                RestrictedReturnApprovalFragment restrictedReturnApprovalFragment = new RestrictedReturnApprovalFragment();
                                Bundle bundle = new Bundle();
                                bundle.putString("customer_id", customer_id);
                                bundle.putString("transaction_id", transaction_id);
                                bundle.putString("payment_type", payment_type);
                                bundle.putString("retType", retType);
                                bundle.putString("isPage", "salesNew");
                                bundle.putString("PageName", String.valueOf(PageName));
                                bundle.putString("Subtotal", String.valueOf(subtotalnew));
                                bundle.putString("Vat", String.valueOf(vatnew));
                                bundle.putString("Total", String.valueOf(totalamtnew));
                                bundle.putString("transId", res[0][2]);
                                restrictedReturnApprovalFragment.setArguments(bundle);
                                restrictedReturnApprovalFragment.show(getSupportFragmentManager(), "resRequestApprovalFragment");
                                return;
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), res[0][1],
                                        "OK", "", "returnApproval");
                            }

                        } else {

                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.PostReturnRequestBatchitemeditApprovalPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            else if (tag == GetResReturnApprovalBatchStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    progressBar.dismiss();
                    getItemdata();
                } else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetResReturnApprovalBatchStatusJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {

                            ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
                            for (int i = 0; i < res.length; i++) {
                                ApprovalStatusList model = new ApprovalStatusList();
                                model.setStatus(res[i][0]);
                                model.setItemId(res[i][1]);
                                model.setReasonId(res[i][2]);
                                model.setInvoiceNo(res[i][3]);
                                model.setBatch_Code(res[i][4]);
                                model.setAddNewBatchFlag(res[i][5]);
                                model.setTransType(res[i][6]);
                                model.setSpec(res[i][7]);
//                            if (retType.equals("OP")) {
//                                SalesTransactionDetailTableAdapter.updateQtyWithReason(res[i][1], res[i][0], res[i][2], PageName, retType);
//                            } else if (retType.equals("RE")) {
                                if(res[i][5].equals("M")){
                                    TempRestrictedReturnBatchTableAdapter.updateQtyWithReasonInvoice(res[i][4],res[i][1], res[i][3],res[i][7], res[i][0], res[i][2], PageName, retType,"M");
                                }else if (res[i][5].equals("N")){
                                    if(res[i][6].equals("BBFGR") || res[i][6].equals("BBFBR")){
                                        TempBuyBackReturnBatchTableAdapter.updateQtyWithReasonInvoice(res[i][4], res[i][1], res[i][3], res[i][7],res[i][0], res[i][2], PageName, res[i][6], "N");
                                    }else {
                                        TempRestrictedReturnBatchTableAdapter.updateQtyWithReasonInvoice(res[i][4], res[i][1], res[i][3],res[i][7], res[i][0], res[i][2], PageName, retType, "N");
                                    }
                                }else {
                                    if(res[i][6].equals("BBFGR") || res[i][6].equals("BBFBR")) {
                                        TempRestrictedReturnTableAdapter.updateStatusWithReasonInvoice(res[i][1], res[i][3], res[i][0], res[i][2], PageName, res[i][6]);
                                    }else {
                                        TempRestrictedReturnTableAdapter.updateStatusWithReasonInvoice(res[i][1], res[i][3], res[i][0], res[i][2], PageName, retType);
                                    }
                                }
//                            }

//                            RouteTableAdapter.UpdateOpnRetSequence();
                                approvalList.add(model);
                                if (String.valueOf(PageName).equals("GR")) {
                                    LoginSharedPref.setIsapprovedReturnGr("Y");
                                } else if (String.valueOf(PageName).equals("BR")) {
                                    LoginSharedPref.setIsapprovedReturnBr("Y");

                                }
                            }
                            progressBar.dismiss();
                            getItemdata();
                            btnProceed.setText(getString(R.string.proceed));
                            btnProceed.setVisibility(View.VISIBLE);

                        } else {

                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetReturnApprovalBatchStatusPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                    getItemdata();


                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == PostResReturnRequestBatchitemeditApprovalTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.PostResReturnRequestBatchitemeditApprovalPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), PostResReturnRequestBatchitemeditApprovalTag);
        }else if(tag == GetResReturnApprovalBatchStatusTag){
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog(GetResReturnApprovalBatchStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
    }

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }

    @Override
    public void resReturnApproval(String transId) {
        getApprovalItemLevelStatus(transId);
    }
    @Override
    public void TextChange(int pos, int index, String val) {

    }

    @Override
    public void cancel(int pos, String prmtrnid, int type) {
        String pKey2 = SalesTransactionDetailTableAdapter.getSingleGRReturnId(pKey, PageName);
        pKey = "0";

        try {
            itemList.remove(pos);

            getItemdata();



        } catch (Exception ex) {


        }

        priceCalculation(0);

        String approvalString = "";
        String batchApprovalString = "";

        boolean hasRestrictedReturn = (LoginSharedPref.getRotRestrictedReturnApproval().contains("GR") && PageName.equals("GR")) ||
                (LoginSharedPref.getRotRestrictedReturnApproval().contains("BR") && PageName.equals("BR"));
        boolean hasBatchEdit = (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("GR") && PageName.equals("GR")) ||
                (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("BR") && PageName.equals("BR"));

        if (hasRestrictedReturn) {
            approvalString = "R";
        }
        if (hasBatchEdit) {
            batchApprovalString = "B";
        }
        int manualCount = TempRestrictedReturnBatchTableAdapter.IsManualaBtchExists(PageName,"M");
        int manualApprovalStatus = TempRestrictedReturnBatchTableAdapter.getNullOrEmptyApprovalStatusCount("M","Y",PageName);

        int returnCount = TempRestrictedReturnTableAdapter.IsExists();
        int getNullOrEmptyApprovalStatusCount = TempRestrictedReturnTableAdapter.getNullOrEmptyApprovalStatusCount(PageName);

        if((approvalString.equals("R") && returnCount > 0 && getNullOrEmptyApprovalStatusCount > 0 )|| batchApprovalString.equals("B") && manualCount > 0 && manualApprovalStatus > 0){
            btnProceed.setText(getResources().getString(R.string.send_for_approval));
        }
        else
        {
            btnProceed.setText(getResources().getString(R.string.proceed));
        }
    }

    @Override
    public void PopUp(int pos) {

    }
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            if (requestCode == 1) {
                if (resultCode == RESULT_OK) {

                    String Huom, HuomVal, Luom, LuomVal, weighingItem, delNumber;
                    String Index;
//                PrdId = data.getStringExtra("PrdId");
//                delNumber = data.getStringExtra("delNumber");
                    Huom = data.getStringExtra("Huom");
                    weighingItem = data.getStringExtra("weighingItem");
                    HuomVal = data.getStringExtra("HuomVal");
                    Luom = data.getStringExtra("Luom");
                    LuomVal = data.getStringExtra("LuomVal");
                    Index = data.getStringExtra("Index");
                    ;
                    confirmData(Huom, Luom, HuomVal, LuomVal, weighingItem, Integer.parseInt(Index), Integer.parseInt(Index));

                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }
    private void confirmData(String HUom, String LUom, String HQty, String LQty,String weighingItem,int pos, int index) {

        try{
            String huomId = "0",lUomId = "0",huomQty = "0",lUomQty = "0";
            if(HUom.equals("")) {
                huomId = "0";
                huomQty = "0";
            }
            else {
                huomId = HUom;
                huomQty = HQty;
            }
            if(LUom.equals("")) {
                lUomId = "0";
                lUomQty = "0";
            }
            else {
                lUomId = LUom;
                lUomQty = LQty;
            }
            itemList.get(index).setH_uom_id(huomId);
            itemList.get(index).setL_uom_id(lUomId);
            itemList.get(index).setCaseQty(huomQty);
            itemList.get(index).setPieceQty(lUomQty);
            itemList.get(index).setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(huomId));
            itemList.get(index).setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(lUomId));
            itemList.get(index).setCasePrice(ReturnItemsTableAdapter.getHUomPrice(itemList.get(index).getInvoiceNo(), itemList.get(index).getItemId()));
            itemList.get(index).setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(itemList.get(index).getInvoiceNo(), itemList.get(index).getItemId()));

            double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(itemList.get(index).getInvoiceNo(), itemList.get(index).getItemId()));
            double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(itemList.get(index).getInvoiceNo(), itemList.get(index).getItemId()));
            double piecedisc = 0.0;
            piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(itemList.get(index).getInvoiceNo(), itemList.get(index).getItemId()));
            double tot = (Huomupc * Double.parseDouble(huomQty)) +
                    (Luomupc * Double.parseDouble(lUomQty));
            Double Disc = tot * piecedisc;
            itemList.get(index).setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
            Double subTotal = (Double.parseDouble(huomQty)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(itemList.get(index).getInvoiceNo(), itemList.get(index).getItemId())) +
                    Double.parseDouble(lUomQty) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(itemList.get(index).getInvoiceNo(), itemList.get(index).getItemId()))
                    - Disc;
            String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
            itemList.get(index).setAmount(SubTot);
            returnAdapter.notifyItemChanged(pos);

            TempRestrictedReturnTableAdapter.updateQtyNew(itemList.get(index).getItemId(),itemList.get(index).getInvoiceNo(),itemList.get(index).getH_uom_id(),itemList.get(index).getL_uom_id(),itemList.get(index).getH_uom_name(),itemList.get(index).getL_uom_name(),itemList.get(index).getCaseQty(),itemList.get(index).getPieceQty(),itemList.get(index).getCasePrice(),itemList.get(index).getPiecePrice(),itemList.get(index).getDiscount(),itemList.get(index).getAmount(),"N",PageName,"S");

            getItemdata();


//            String SalID = ReturnItemsTableAdapter.getSalID(itemList.get(index).getInvoiceNo());
//            int exist = SalesPromoAssignItemsTableAdapter.exitsSalID(SalID, itemList.get(index).getPrm_id());
//            int EcsQtyoldupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemList.get(index).getItemId(), itemList.get(index).getH_uom_id()));
//            int EpcQtyoldupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemList.get(index).getItemId(), itemList.get(index).getL_uom_id()));
//
//
//            int EcsQty = 0;
//
//            if (HQty.equals(""))
//                EcsQty = 0;
//            else
//                EcsQty = Integer.parseInt(HQty);
//
//            int EpcQty = 0;
//            if (LQty.equals(""))
//                EpcQty = 0;
//            else
//                EpcQty = Integer.parseInt(LQty);
//
//
//            int EQty = (EcsQty * EcsQtyoldupc) + (EpcQty * EpcQtyoldupc);
//
//            int qty = 0;
//            int offlineqty = 0;
//            int newEQty = 0;
//            int qualqty = 0;
//
//            try {
//                qty = SalesPromoAssignItemsTableAdapter.GetDataNew(SalID, itemList.get(index).getPrm_id(), customer_id);
//                offlineqty = InvoiceHeaderTableAdapter.GetDataNew(SalID, itemList.get(index).getPrm_id(), customer_id);
//                qty = qty - offlineqty;
//                qualqty = SalesPromoAssignItemsTableAdapter.GetQualQty(SalID, itemList.get(index).getPrm_id(), customer_id);
//
//                if (qualqty > 0) {
//                    Double tmpqty = Double.parseDouble(String.valueOf(qty)) / Double.parseDouble(String.valueOf(qualqty));
//                    Double d1 = Double.parseDouble(String.valueOf(EQty)) * tmpqty;
//                    newEQty = d1.intValue();
//                } else {
//                    newEQty = 0;
//                }
//            } catch (Exception ex) {
//
//            }
//
//            if (exist != 0 && newEQty > 0) {
//                Intent intent = new Intent(RestrictedReturnInvNewActivity.this, ReturnPromotionActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("sal_id", SalID);
//                intent.putExtra("newEQty", String.valueOf(newEQty));
//                intent.putExtra("prm_id", itemList.get(index).getPrm_id());
//                intent.putExtra("item_id", itemList.get(index).getItemId());
//                intent.putExtra("inv_no", itemList.get(index).getInvoiceNo());
//                intent.putExtra("rsnid", itemList.get(index).getRsn_id());
//                intent.putExtra("rsn", itemList.get(index).getReason());
//                if (PageName.equals("GR")) {
//                    intent.putExtra("PageName", "GR");
//                } else {
//                    intent.putExtra("PageName", "BR");
//                }
//                startActivity(intent);
//                //finish();
//            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }

    private void checkLocationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager
                    .PERMISSION_GRANTED) {
                if (SingleRunTimePermissionHandler.neverAskAgainSelected(this, Manifest.permission.ACCESS_FINE_LOCATION)) {
                    displayNeverAskAgainDialog("location");
                } else {
                    ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                            Variables.FINE_LOCATION_PERMISSION_REQUEST_CODE);
                }

            } else {
                checkGPSService();
            }
        } else {
            checkGPSService();
        }
    }

    private void displayNeverAskAgainDialog(String permissionName) {

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(mContext);
        builder.setMessage("We need the " + permissionName.toUpperCase() + " permission. Please permit the permission through "
                + "Settings screen.\n\nSelect Permissions -> Enable permission");
        builder.setCancelable(false);
        builder.setPositiveButton(getResources().getString(R.string.Permit_Manually), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                Intent intent = new Intent();
                intent.setAction(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                Uri uri = Uri.fromParts("package", mContext.getPackageName(), null);
                intent.setData(uri);
                startActivity(intent);
            }
        });
        builder.setNegativeButton(getResources().getString(R.string.cancel), null);
        builder.show();
    }

    private void checkGPSService() {
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(RestrictedReturnInvNewActivity.this)
                .addApi(LocationServices.API)
                .addConnectionCallbacks(this)
                .addOnConnectionFailedListener(this).build();
        googleApiClient.connect();

        LocationRequest locationRequest = LocationRequest.create();
        locationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        locationRequest.setInterval(5 * 1000);
        locationRequest.setFastestInterval(2 * 1000);
        LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder()
                .addLocationRequest(locationRequest);

        //**************************
        builder.setAlwaysShow(true); //this is the key ingredient
        //**************************

        PendingResult<LocationSettingsResult> result =
                LocationServices.SettingsApi.checkLocationSettings(googleApiClient, builder.build());
        result.setResultCallback(new ResultCallback<LocationSettingsResult>() {
            @Override
            public void onResult(@NonNull LocationSettingsResult result) {
                final Status status = result.getStatus();
//                final LocationSettingsStates state = result.getLocationSettingsStates();

                switch (status.getStatusCode()) {
                    case LocationSettingsStatusCodes.SUCCESS:
                        client = LocationServices.getFusedLocationProviderClient(RestrictedReturnInvNewActivity.this);
                        setLocationListener();
//                        listener.SaveData(etComments.getText().toString().trim(),amount,signaturePad.getSignatureBitmap());
//                        dismiss();
                        break;
                    case LocationSettingsStatusCodes.RESOLUTION_REQUIRED:

                        // Location settings are not satisfied. But could be fixed by showing the user
                        // a dialog.

                        try {
                            // Show the dialog by calling startResolutionForResult(),
                            // and check the result in onActivityResult().
                            status.startResolutionForResult(
                                    RestrictedReturnInvNewActivity.this, 1000);
                        } catch (IntentSender.SendIntentException e) {
                            // Ignore the error.

                        }


                        break;


                    case LocationSettingsStatusCodes.SETTINGS_CHANGE_UNAVAILABLE:

                        break;
                }
            }
        });
    }


    @Override
    public void onConnected(@Nullable Bundle bundle) {
        Loggable.d("Start - Location Service", "onConnected");
    }

    @Override
    public void onConnectionSuspended(int i) {
        Loggable.d("Start - Location Service", "onConnectionSuspended i :" + i);

    }

    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        Loggable.d("Start - Location Service", "onConnectionFailed connectionResult :" + connectionResult.getErrorMessage());

    }

    private void setLocationListener() {

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            return;
        }
        client.getLastLocation().addOnSuccessListener(this, new OnSuccessListener<Location>() {
            @Override
            public void onSuccess(Location location) {
                if (location != null) {
                    double lat = location.getLatitude();
                    double longi = location.getLongitude();
                    String msg = "New Latitude: " + lat + "New Longitude: " + longi;
                    Loggable.d(msg);

                    LocationDBModel data = new LocationDBModel();
                    data.setUsrID(LoginSharedPref.getUsrId());
                    data.setLocacuracy("" + location.getAccuracy());
                    data.setLatitude("" + location.getLatitude());
                    data.setLongitude("" + location.getLongitude());
                    data.setGeoCode("" + location.getLatitude() + "," + location.getLongitude());
                    if (LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId()).getLatitude() == null) {
                        LocationTableAdapter.insertGeoCode(data);
                    } else {
                        LocationTableAdapter.updateGeoCode(data);
                    }
                    fetchAddress(lat, longi,String.valueOf(location.getAccuracy()));
                }
            }
        });
    }

    private void fetchAddress(double latitude, double longitude,String locaccuracy) {
        String msg = "New Latitude: " + latitude + "New Longitude: " + longitude;
        Loggable.d(msg);
        Geocoder geocoder;
        List<Address> addresses;
        geocoder = new Geocoder(this, Locale.getDefault());
        //  Toast r = Toast.makeText(this, msg, Toast.LENGTH_LONG);
        // r.show();
        try {
            addresses = geocoder.getFromLocation(latitude, longitude, 1); // Here 1 represent max location result to returned, by documents it recommended 1 to 5
            String address = ((addresses.get(0).getAddressLine(0) == null) ? "" : addresses.get(0).getAddressLine(0)); // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
            String city = addresses.get(0).getLocality();
            String state = addresses.get(0).getAdminArea();
            String country = addresses.get(0).getCountryName();
            String postalCode = addresses.get(0).getPostalCode();
            String knownName = addresses.get(0).getFeatureName();
            String subLocality = addresses.get(0).getSubLocality();
            String locality = addresses.get(0).getLocality();
            String fullAddress = "" + knownName + ", " + subLocality + ", " + locality + ", " + city + ", " + state + ", " + country + ", " + postalCode;
            Loggable.d("locationservice", "knownName : " + knownName
                    + "\n address : " + URLEncoder.encode(address, "UTF-8")
                    + "\n city : " + city
                    + "\n state : " + state
                    + "\n country : " + country
                    + "\n postalCode : " + postalCode);
            LocationDBModel data = new LocationDBModel();
            data.setUsrID(LoginSharedPref.getUsrId());
            data.setAddress(fullAddress);
            data.setLocacuracy(locaccuracy);
            LocationTableAdapter.updateGeoLocation(data);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }
    private void saveData() {
      try{
        if (itemList.size() > 0) {
            SalesTransactionDetailTableAdapter.deletetrxndetailwithType(PageName);
            SalesTransactionDetailTableAdapter.deletetrxndetailwithType("BBF" + PageName);
            checkLocationPermission();
            setLocationListener();
            LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());

            //progressBar.show();
            long pKey = 0;

            SalesHeaderDataModel model = new SalesHeaderDataModel();
            model.setTransactionID(transaction_id);
            model.setCusId(customer_id);
            //model.setOty_id(orderList.get(orderTypeSpinner.getSelectedItemPosition()).getId());
            model.setType(String.valueOf(PageName).toString().trim());

            model.setGeoCode(geoData.getLatLong());
            model.setGeoName(geoData.getAddress());
//        model.setRemarks(remark);
            Double subtotamt = -Double.parseDouble(stvSubTotalAmt.trim());
            model.setSubTotal(subtotamt);
            model.setVat(Double.parseDouble(stvVatAmt.trim()));
            // String s=tvTotalAmt.getText().toString().trim();
            Double subtotal = subtotamt;
            Double vat = Double.parseDouble(stvVatAmt.trim());
            Double tot = subtotal + vat;
            model.setTotalReturnAmt(tot);
            model.setPayment_type(payment_type);
            model.setScheduledRequestNumber("0");
            model.setRetType(retType);
            model.setDelNoteInvoiceType("INV");

            //model.setTotalSalesAmt(0.0);
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                model.setMode(Variables.ONLINE);
            } else {
                model.setMode(Variables.OFFLINE);
            }
            pKey = SalesTransactionHeaderTableAdapter.insertNewSalesHeader(model);

            long headerkey = 0;
            headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(String.valueOf(pKey));
            if (String.valueOf(PageName).toString().trim().equals("GR")) {
                SalesTransactionHeaderTableAdapter.updateGoodReturnAmount(headerkey, Double.parseDouble(stvSubTotalAmt.trim()));
                SalesTransactionHeaderTableAdapter.updateGoodReturnVatAmount(headerkey, vat);
            } else {
                SalesTransactionHeaderTableAdapter.updateBadReturnAmount(headerkey, Double.parseDouble(stvSubTotalAmt.trim()));
                SalesTransactionHeaderTableAdapter.updateBadReturnVatAmount(headerkey, vat);
            }

            if (headerkey > 0) {
                ArrayList<SalesDetailDataModel> chmodel = new ArrayList<>();
                ArrayList<ReturnArrayList> list = new ArrayList<>();
                list.clear();
                list = TempRestrictedReturnTableAdapter.getReturnData();
                for (int i = 0; i < list.size(); i++) {
                    if (!(list.get(i).getCaseQty().equals("0")) || !(list.get(i).getPieceQty().equals("0"))) {
                        SalesDetailDataModel list1 = new SalesDetailDataModel();
                        list1.setCld_clr_id(String.valueOf(headerkey));

                        //totdiscnew=totdiscnew+Double.parseDouble(sales_details.get(i).getDiscount());
                        list1.setCld_itm_id(list.get(i).getItemId());
                        list1.setRsn_id(list.get(i).getRsn_id());
                        list1.setRet_Invoice_No(list.get(i).getInvoiceNo());
                        list1.setH_uom_price(list.get(i).getCasePrice());
                        if (list.get(i).getPrn_trn_id() == null || list.get(i).getPrn_trn_id().equals("null")) {
                            list1.setPrm_trn_id("");
                        } else {
                            list1.setPrm_trn_id(list.get(i).getPrn_trn_id());
                        }

                        if (String.valueOf(PageName).toString().trim().equals("GR")) {
                            if (list.get(i).getCasePrice().equals("0")) {
                                list1.setTransactionType("BBFGR");
                            } else {
                                list1.setTransactionType("GR");

                            }
                        } else {
                            if (list.get(i).getCasePrice().equals("0")) {
                                list1.setTransactionType("BBFBR");
                            } else {

                                list1.setTransactionType("BR");
                            }
                        }
                        list1.setRetType("RE");
                        list1.setTransTypenew(list.get(i).getTransTypenew());
                        list1.setL_uom_price(list.get(i).getPiecePrice());
                        list1.setH_uom_qty(list.get(i).getCaseQty());
                        list1.setL_uom_qty(list.get(i).getPieceQty());
                        list1.setH_uom_upc(list.get(i).getH_uom_upc());
                        list1.setL_uom_upc(list.get(i).getL_uom_upc());
                        list1.setH_uom_id(list.get(i).getH_uom_id());
                        list1.setL_uom_id(list.get(i).getL_uom_id());
                        list1.setApprovalStatus(list.get(i).getApprovalStatus());
                        list1.setApprovalReasonId(list.get(i).getApprovalReasonId());
                        list1.setConfirmFlagN(list.get(i).getConfirmFlagN());
                        list1.setConfirmFlag(list.get(i).getConfirmFlag());

                        list1.setSal_id(list.get(i).getSal_id());
                        list1.setSpa_prm_id(list.get(i).getPrm_id());

                        list1.setElgretcaseQty(list.get(i).getEcaseqty());
                        list1.setElgretpieceQty(list.get(i).getEpieceqty());
                        list1.setElgHUom(list.get(i).getElgHUom());
                        list1.setElgLUom(list.get(i).getElgLUom());
                        list1.setEcaseInvqty(list.get(i).getEcaseInvqty());
                        list1.setEpieceInvqty(list.get(i).getEpieceInvqty());
                        list1.setElgInvHuom(list.get(i).getElgInvHuom());
                        list1.setElgInvLUom(list.get(i).getElgInvLUom());


                        list1.setLineTotal(list.get(i).getAmount());
                        list1.setWeighing_item(list.get(i).getWeighing_item());
                        list1.setInvoice_item(list.get(i).getInvoice_item());
//                        int oddTotalQty = Integer.parseInt(list.get(i).getCaseQty()) * Integer.parseInt(list.get(i).getH_uom_upc()) + (Integer.parseInt(list.get(i).getPieceQty()) * Integer.parseInt(list.get(i).getL_uom_upc()));
//                        list1.setOdd_TotalQty(String.valueOf(oddTotalQty));
                        if(list.get(i).getWeighing_item().equals("N")){
                            int oddTotalQty = Integer.parseInt(list.get(i).getCaseQty()) * Integer.parseInt(list.get(i).getH_uom_upc()) + (Integer.parseInt(list.get(i).getPieceQty()) * Integer.parseInt(list.get(i).getL_uom_upc()));
                            list1.setOdd_TotalQty(String.valueOf(oddTotalQty));
                        } else{
                            double oddTotalQty = Double.parseDouble(list.get(i).getCaseQty()) * Double.parseDouble(list.get(i).getH_uom_upc()) + (Double.parseDouble(list.get(i).getPieceQty()) * Double.parseDouble(list.get(i).getL_uom_upc()));
                            list1.setOdd_TotalQty(String.valueOf(oddTotalQty));
                        }
                        //list.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id, sales_details.get(i).getCld_itm_id()));
                        list1.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, list.get(i).getItemId()));
//                        list.setUpc(sales_details.get(i).getUpc());
                        list1.setSpec(list.get(i).getSpec());
                        list1.setTotalpcs(list.get(i).getTotalQty());
                        list1.setDiscount("-" + list.get(i).getDiscount());
                        //totdiscnew=totdiscnew+Double.parseDouble(sales_details.get(i).getDiscount());
                        if (!(list.get(i).getItem_img() == null)) {

                            list1.setItem_img(list.get(i).getItem_img());
                        } else {
                            list1.setItem_img(null);
                        }
                        chmodel.add(list1);
                    }

                }
                SalesTransactionDetailTableAdapter.insertAllResReturnDetails(chmodel);

                if (logFile != null) {
                    logFile.generateHeadLineLog("Good Return data");
                    logFile.generateKeyValueLog("CustomerID", customer_id);
                    logFile.generateKeyValueLog("TransactionID", transaction_id);
//                    logFile.generateKeyValueLog("Remark", remark);
                    logFile.generateKeyValueLog("Subtotal", tvSubTotalAmt.getText().toString().trim());
                    logFile.generateKeyValueLog("Vat", tvVatAmt.getText().toString().trim());
                    logFile.generateKeyValueLog("Total", stvHeaderTotalAmount.trim());
                    logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                    logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                    logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                    logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                    logFile.generateKeyValueLog("Status", "success");

                    String head = "\n\t" + "ItemId" + "\t" + "salId" + "\t" + "ReasonID" + "\t"
                            + "casePrice" + "\t" + "piecePrice" + "\t" + "EQty" + "\t" + "RQty";
                    logFile.generateValueLog(head);
                    for (int i = 0; i < itemList.size(); i++) {
                        String value = " " + itemList.get(i).getItemId() + "\t      " +
                                itemList.get(i).getSal_id() + "\t         " +
                                itemList.get(i).getRsn_id() + "\t          " +
                                itemList.get(i).getCasePrice() + "\t        " +
                                itemList.get(i).getPiecePrice();

                        logFile.generateValueLog(value);
                    }

                }
                TempRestrictedReturnTableAdapter.deleteTempTable();


                Intent intent = new Intent(RestrictedReturnInvNewActivity.this, NewSalesJobDynamicActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("isPage", "salesNew");
                startActivity(intent);
                this.finish();


            }
        }
      }
      catch (Exception ex) {
          StackTraceElement element = ex.getStackTrace()[0];
          String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
          String fullMessage = String.valueOf(ex) + "\n" + location;
          showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
      }
    }

    @Override
    public void resReturnError() {

    }

    private void getApprovalItemLevelStatus(String transId) {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            if (!progressBar.isShowing()) {
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(getApplicationContext())
                    .setUrl(URLNEW + GetResReturnApprovalBatchStatusPHP)
                    .setTag(GetResReturnApprovalBatchStatusTag)
                    .setKeys(Constants.GetResReturnApprovalBatchStatusKeys)
                    .setValues(new String[]{transId,LoginSharedPref.getUsrId()})
                    .setListener(this)
                    .setLogfile(true)
                    //.setSupplementary(i)
                    .start();
        } else {
            //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
            //        getResources().getString(R.string.ok), "", Constants.UserListTag);
        }
    }
}