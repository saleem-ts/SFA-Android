package com.product.sfa;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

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
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.CashInvoiceSummaryListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.CashReceptListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceConfirmationActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryArrayList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.startexitprocess.RestrictedPromtionCheckFragment;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ActivityCollector;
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
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.ReturnEmptyBottleApprovalTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FGValueTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FGValueTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FOCTempBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FocTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempBatchAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempPromoTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoicePrintingStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OrderARInvoiceImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailAssignmentTableAdapterSL;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailQualificationTableAdapterSL;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailSlabRangeSLTableAdapter;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnFreeDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SlabRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempBuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempScheduledReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CurrencyModel;
import com.product.sfa.utils.sqlite.adapter.master.CurrencyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SalesPromoAssignItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnTableAdapter;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.AssignmentQtyDataModel;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.FGValueDataModel;
import com.product.sfa.utils.sqlite.model.LineItemDiscDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.QualificationQtyDataModel;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;
import com.product.sfa.utils.sqlite.model.ReturnFreeDetailsDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalTag;
import static com.product.sfa.utils.volley.Constants.SelRestrictedPromoCheckTag;
import static com.product.sfa.utils.volley.Constants.salesInsertTag;

public class CashCustomerInvoiceFragment extends DialogFragmentChild implements CustomAlertDialogOld.OnAlertButtonClickListeners,GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener,CustomVolleyRequest.OnCustomVolleyRequestCallBack {
    private Button btnConfirm, btnCancel;
    String payment_type;
    String Prm_Value="0.00";
    private ArrayList<RecentSalesHomeModel> recent_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    private Boolean isImageSet,isImageSet2;
    public ProgressBar progressBar;
    private LogFile logFile;

    private ArrayList<InvoiceSummaryArrayList> summaryList = new ArrayList<>();
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private ArrayList<AssignmentQtyDataModel> Assign_list_temp = new ArrayList<>();
    private ArrayList<BatchArrayList> batch_listFC = new ArrayList<>();
    private ArrayList<BatchArrayList> batch_listFC1 = new ArrayList<>();
    private ArrayList<BatchArrayList> batch_listFG = new ArrayList<>();
    private ArrayList<BatchArrayList> batch_listFG1 = new ArrayList<>();
    private ArrayList<BatchArrayList> batchList = new ArrayList<>();
    private ArrayList<BatchArrayList> batchList2 = new ArrayList<>();

    private ArrayList<SalesDetailDataModel> item_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> item_listForBBF = new ArrayList<>();
    private ArrayList<QualificationQtyDataModel> Qual_list = new ArrayList<>();
    private ArrayList<QualificationQtyDataModel> Slab_list = new ArrayList<>();
    private ArrayList<AssignmentQtyDataModel> Assign_list = new ArrayList<>();
    private ArrayList<LineItemDiscDataModel> LineItem_list = new ArrayList<>();
    private ArrayList<FGValueDataModel> FGValue_list = new ArrayList<>();
    private ArrayList<ReturnFreeDetailsDataModel> ReturnFreeItem_list = new ArrayList<>();
    private ArrayList<SalesHeaderDataModel> item_header_list = new ArrayList<>();
    private static final String IMAGE_DIRECTORY = "/demonuts";
    private final int GALLERY = 1;
    private final int CAMERA = 2;
    Bitmap chequeImageBitmap,chequeImageBitmap2;
    String imageFlag = "";
    TextView tvCustomer, tvTotal, tvTotalAmount, tvAmount, etBalAmount,etAmount, amount, tvPaymentType,
            tvEqviAmt,tvSelectedCurrency,tvEquvAmtText,tvConversionFactor;
    RelativeLayout rlCashCustomer, rlReceipt,rlReceipt2;
    View view;
    String total, customer_id, paymentType,transaction_id;
    CustomerDataModel cusData;
    CardView cvReceipt,cvReceipt2;
    private FusedLocationProviderClient client;
    ImageView ivImageReciept,ivDelete,ivImageReciept2,ivDelete2;
    private final ArrayList<ArCollectionArrayList> item_list_AR = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    LanguageManager languageManager;
    CashInvoiceSummaryListener listener;
    CashReceptListener receptListener;
    Context mContext;
    Bitmap img;
    byte[] byteArray,byteArray2;
    String ImageReceipt1="N",ImageReceipt2="N";
    int flag;
    Spinner spCurrency;
    ArrayList<SpinnerDataModel> spinnerCurrencyList;
    SpinnerAdapter spinnerCurrency;
    String currency="";
    CurrencyModel currencyData;
    double aedAmount=0.0;



    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(mContext);
        listener = (CashInvoiceSummaryListener) mContext;
        receptListener=(CashReceptListener) mContext;
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }

    private void clearDataAR() {
        item_list_AR.clear();
    }

    private void getCustomerDataAR() {
        clearDataAR();
        for (int i = 0; i < masterList.size(); i++) {
            ArCollectionArrayList model = new ArCollectionArrayList();
            model.setInvoiceID(masterList.get(i).getInvId());
            model.setInvoiceNo(masterList.get(i).getInvNumber());
            model.setInvAmount(masterList.get(i).getInvTotalAmt());
            model.setBalAmount(masterList.get(i).getInvBalance());
            model.setAllocatedAmount("0");
            model.setDate(masterList.get(i).getDate());
            item_list_AR.add(model);
        }
    }

    private void getCustomerARDataFromDB(String cusID) {
        masterList.clear();
        masterList = ARCollectionTableMasterAdapter.getARMasterData(cusID);
        getCustomerDataAR();
        if (masterList.isEmpty()) {
            //customAlertDialog("", "No Collection Data available for this customer", "OK", "", null, "Nodata");
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_cash_customer_invoice, container, false);
        if (logFile == null)
            logFile = new LogFile(mContext);
        new DismissKeyboard(getActivity(), view.findViewById(R.id.rl_cash_customer_invoice));
        Bundle bundle = getArguments();
        total = bundle.getString("total", "");
        customer_id = bundle.getString("customer_id", "");
        transaction_id = bundle.getString("transaction_id", "");
        paymentType = bundle.getString("payment_type", paymentType);
        btnCancel = view.findViewById(R.id.btn_cancel_cash_customer);
        btnConfirm = view.findViewById(R.id.btn_confirm_cash_customer);
        tvCustomer = view.findViewById(R.id.tv_customer_cash_customer);
        tvTotalAmount = view.findViewById(R.id.tv_total_amount_cash_customer);
        rlCashCustomer = view.findViewById(R.id.rl_cash_customer_invoice);
        etAmount = view.findViewById(R.id.et_amount_paid_cash_invoice);
        amount = view.findViewById(R.id.tv_amount_paid_cash_invoice);
        tvPaymentType = view.findViewById(R.id.tv_payment_type_cash_customer);
        cvReceipt = view.findViewById(R.id.cv_receipt_cash_invoice_fragment);
        cvReceipt2 = view.findViewById(R.id.cv_receipt2_cash_invoice_fragment);
        ivImageReciept = view.findViewById(R.id.iv_add_receipt_Cash_customer_fragment);
        ivImageReciept2 = view.findViewById(R.id.iv_add_receipt2_Cash_customer_fragment);
        rlReceipt = view.findViewById(R.id.rl_receipt_Cash_Customer_invoice);
        rlReceipt2 = view.findViewById(R.id.rl_receipt_2_Cash_Customer_invoice);
        ivDelete = view.findViewById(R.id.iv_delete_cash_customer_invoice);
        ivDelete2 = view.findViewById(R.id.iv_delete2_cash_customer_invoice);
        etBalAmount = view.findViewById(R.id.et_balance_amount_cash_customer);
        tvEqviAmt = view.findViewById(R.id.tv_equi_amt_in_aed_value);
        tvSelectedCurrency = view.findViewById(R.id.tv_selected_currency_value);
        tvEquvAmtText = view.findViewById(R.id.tv_equi_amt_in_aed);
        tvConversionFactor = view.findViewById(R.id.tv_conversion_value);
        spCurrency = view.findViewById(R.id.sp_currency);
        spinnerCurrencyList = new ArrayList<>();
        progressBar = new ProgressBar(mContext);

        // getCustomerARDataFromDB(customer_id);
        initValuesToValues();
        checkLocationPermission();
        client = LocationServices.getFusedLocationProviderClient(mContext);
        setLocationListener();


//        etAmount.requestFocus();
//        showSoftKeyboard(etAmount);
        StartDayFunction();
        setCurrencySpinner();
        if (Double.parseDouble(total) == 0.0) {
//            if(cusData.getRcs_IsSignatureInvoice().equals("Y")) {
            CustomerDataModel cusData = CustomerTableAdapter.getInvoiceData(customer_id);

            if(cusData.getRcs_IsSignatureInvoice().equals("N") && cusData.getRcs_IsRemarkInvoice().equals("N") && cusData.getRCS_IsAttachmentsInvoice().equals("N") && cusData.getEnableLPONumber().equals("N"))
            {
                String Comment="";
                String Amount="0.00";
                String imgset="N";
                String imgReceipt="";
                String imgReceipt2="";
//                receptListener.saveReceptWithoutImageAttach(customer_id,imgReceipt,imgReceipt2,total,paymentType,transaction_id,imgset);
//                dismiss();

                Bitmap receiptImageBitmap = null,receiptImageBitmap2 = null;
                //String Comment="";
                String lponum="";
                saveDataToTablewithoutAttach();
                Bitmap img=null;
                if (imgReceipt!="") {
                    receiptImageBitmap = decodeBase64ToBitmap(imgReceipt);
                }
                if (imgReceipt2!="") {
                    receiptImageBitmap2 = decodeBase64ToBitmap(imgReceipt);
                }
                saveToDb(Comment,lponum,Amount,img, receiptImageBitmap,receiptImageBitmap2,transaction_id,customer_id,"","","");

            }else if (cusData.getRcs_IsSignatureInvoice().equals("N") && cusData.getRcs_IsRemarkInvoice().equals("N") && cusData.getRCS_IsAttachmentsInvoice().equals("N") && cusData.getEnableLPONumber().equals("Y")) {

                Boolean Issales=  SalesTransactionDetailTableAdapter.IsSalesdataexist();
                if(!Issales)
                {
                    String Comment="";
                    String Amount="0.00";
                    String imgset="N";
                    String imgReceipt="";
                    String imgReceipt2="";
//                    receptListener.saveReceptWithoutImageAttach(customer_id,imgReceipt,imgReceipt2,total,paymentType,transaction_id,imgset);
//                    dismiss();
                    Bitmap receiptImageBitmap = null,receiptImageBitmap2 = null;
                    //String Comment="";
                    String lponum="";
                    saveDataToTablewithoutAttach();
                    Bitmap img=null;
                    if (imgReceipt!="") {
                        receiptImageBitmap = decodeBase64ToBitmap(imgReceipt);
                    }
                    if (imgReceipt2!="") {
                        receiptImageBitmap2 = decodeBase64ToBitmap(imgReceipt);
                    }
                    saveToDb(Comment,lponum,Amount,img, receiptImageBitmap,receiptImageBitmap2,transaction_id,customer_id,"","","");

                }else {
                    Intent intent = new Intent(getContext(), InvoiceConfirmationActivity.class);
                    intent.putExtra("isImageSet", "N");
                    intent.putExtra("amount", "0");
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    startActivity(intent);
                    dismiss();
                    // requireActivity().finish();

                }
            }
            else {
                Intent intent = new Intent(getContext(), InvoiceConfirmationActivity.class);
                intent.putExtra("isImageSet", "N");
                intent.putExtra("amount", "0");
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);
//                InvoiceSummaryCommentDialogFragment newDialogFragment = new InvoiceSummaryCommentDialogFragment();
//                Bundle bundle1 = new Bundle();
//                bundle1.putString("amount", "0");
//                bundle1.putString("isImageSet", "N");
//                newDialogFragment.setArguments(bundle1);
//                FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
//                newDialogFragment.show(transaction, "New_Dialog_Fragment");
                dismiss();
                //  requireActivity().finish();
            }
//            }
//            else
//            {
//                listener.SaveDataWithoutConfirmfromCashscreen("", "0.00", null, null,"","","");
//                dismiss();
//            }
        }
        isImageSet = false;
        isImageSet2=false;
        return view;

    }

    public void saveToDb(String Comment,String LPONumber, String amount, Bitmap img, Bitmap imgReceipt, Bitmap imgReceipt2, String transactionId, String customerId,String overridetype,String transCurrency,String transAmt){
        checkLocationPermission();
        setLocationListener();
        boolean shouldUpload = false;
        boolean shouldFinish = false;
        android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(mContext).getWritableDatabase();
        dbOuter.beginTransaction();

        try {
            SalesTransactionHeaderTableAdapter.updateCreditlimitOverrideData(dbOuter, "", "", overridetype);


            LocationDBModel geoData = LocationTableAdapter.getLocationData(dbOuter, LoginSharedPref.getUsrId());

            progressBar.setCancelable(false);
            progressBar.show();
            int pKey = 0;
            int OrderID = 0;
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
            chmodel.setTransactionID(transactionId);
            chmodel.setCusId(customerId);
            chmodel.setUsrId(LoginSharedPref.getUsrId());
            chmodel.setRemarks(Comment);
            chmodel.setLPO_NUMBER(LPONumber);
            chmodel.setGeoCode(geoData.getLatLong());
            chmodel.setGeoName(geoData.getAddress());

            if (img != null) {
                // Bitmap img is not null, perform operations here
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] byteArray2 = stream.toByteArray();
                img = null;
                String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                chmodel.setSignature(encoded2);

            } else {
                chmodel.setSignature("");
            }

            if (imgReceipt == null) {
                chmodel.setImgCashReceipt("");
            } else {

                ByteArrayOutputStream streamReceipt = new ByteArrayOutputStream();
                imgReceipt.compress(Bitmap.CompressFormat.JPEG, 100, streamReceipt);
                byte[] byteArrayReceipt = streamReceipt.toByteArray();
                imgReceipt = null;
                String encodedReceipt = Base64.encodeToString(byteArrayReceipt, Base64.DEFAULT);
                chmodel.setImgCashReceipt(encodedReceipt);
            }
            if (imgReceipt2 == null) {
                chmodel.setImgCashReceipt2("");
            } else {

                ByteArrayOutputStream streamReceipt = new ByteArrayOutputStream();
                imgReceipt2.compress(Bitmap.CompressFormat.JPEG, 100, streamReceipt);
                byte[] byteArrayReceipt2 = streamReceipt.toByteArray();
                imgReceipt2 = null;
                String encodedReceipt2 = Base64.encodeToString(byteArrayReceipt2, Base64.DEFAULT);
                chmodel.setImgCashReceipt2(encodedReceipt2);
            }

            CheckNetworkStatus status = new CheckNetworkStatus(mContext);
            if (status.isConnected() != null) {
                chmodel.setMode(Variables.ONLINE);
            } else {
                chmodel.setMode(Variables.OFFLINE);
            }
            Double invamt1 = 0.0;
            String salnumber = "";
            String paytypenew = "";
            String Overridetypenew="";

            item_header_list = SalesTransactionHeaderTableAdapter.getAllSalesHeaderData(dbOuter, transactionId);
            for (int i = 0; i < item_header_list.size(); i++) {

                chmodel.setSaleNumber(item_header_list.get(i).getSaleNumber());
                salnumber = item_header_list.get(i).getSaleNumber();
                Overridetypenew=SalesTransactionHeaderTableAdapter.getOverridetype(dbOuter, salnumber);
                chmodel.setTotalSalesAmt(item_header_list.get(i).getTotalSalesAmt());
                chmodel.setPayment_type(item_header_list.get(i).getPayment_type());
                paytypenew=item_header_list.get(i).getPayment_type();
                chmodel.setTotalSalesVatAmt(item_header_list.get(i).getTotalSalesVatAmt());
                Double subSalesTotalWithDisc = item_header_list.get(i).getSubTotal();
                Double SalesVatTotal = item_header_list.get(i).getTotalSalesVatAmt();

                chmodel.setTotalGoodReturnAmt(item_header_list.get(i).getTotalGoodReturnAmt());
                chmodel.setTotalGoodReturnVatAmt(item_header_list.get(i).getTotalGoodReturnVatAmt());
                Double subGrTotal = item_header_list.get(i).getTotalGoodReturnAmt();
                Double GrVatTotal = item_header_list.get(i).getTotalGoodReturnVatAmt();

                chmodel.setTotalBadReturnAmt(item_header_list.get(i).getTotalBadReturnAmt());
                chmodel.setTotalBadReturnVatAmt(item_header_list.get(i).getTotalBadReturnVatAmt());
                chmodel.setTotalPaidAmt(Double.parseDouble(amount));
                Double subBrTotal = item_header_list.get(i).getTotalBadReturnAmt();
                Double BrVatTotal = item_header_list.get(i).getTotalBadReturnVatAmt();

                Double SubTotal = subSalesTotalWithDisc + subGrTotal + subBrTotal;
                SubTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", SubTotal));

                Double vat = SalesVatTotal + GrVatTotal + BrVatTotal;
                vat = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat));

                chmodel.setTotalInvoiceAmt(item_header_list.get(i).getTotalInvoiceAmt());
                invamt1 = item_header_list.get(i).getTotalInvoiceAmt();
                chmodel.setVat(vat);
                chmodel.setSubTotal(SubTotal);
                chmodel.setOrd_ID(item_header_list.get(i).getOrd_ID());
                OrderID = Integer.parseInt(item_header_list.get(i).getOrd_ID());

                chmodel.setKey(item_header_list.get(i).getKey());
                chmodel.setPass(item_header_list.get(i).getPass());
//                chmodel.setOverridetype(item_header_list.get(i).getOverridetype());
                chmodel.setOverridetype(Overridetypenew);
                chmodel.setCreditlimitkey(item_header_list.get(i).getCreditlimitkey());
                chmodel.setCreditlimitpass(item_header_list.get(i).getCreditlimitpass());
                chmodel.setAltinvnumber(item_header_list.get(i).getAltinvnumber());
                chmodel.setScheduledRequestNumber(item_header_list.get(i).getScheduledRequestNumber());
                chmodel.setMust_sell_transId(item_header_list.get(i).getMust_sell_transId());
                chmodel.setRetType(item_header_list.get(i).getRetType());
                chmodel.setInvType(item_header_list.get(i).getInvType());
                chmodel.setDelNoteInvoiceType(item_header_list.get(i).getDelNoteInvoiceType());
                chmodel.setGr_Res_Returnapproval_headerid(item_header_list.get(i).getGr_Res_Returnapproval_headerid());
                chmodel.setBr_Res_Returnapproval_headerid(item_header_list.get(i).getBr_Res_Returnapproval_headerid());
                chmodel.setPch_ID(item_header_list.get(i).getPch_ID());
                chmodel.setMsa_id(item_header_list.get(i).getMsa_id());
                chmodel.setOoa_ID(item_header_list.get(i).getOoa_ID());
                chmodel.setGROp_SC_ReturnApprovalHeaderId(item_header_list.get(i).getGROp_SC_ReturnApprovalHeaderId());
                chmodel.setBROp_Sc_ReturnApprovalHeaderId(item_header_list.get(i).getBROp_Sc_ReturnApprovalHeaderId());
                chmodel.setGRPriceChangeReturnApprovalHeaderId(item_header_list.get(i).getGRPriceChangeReturnApprovalHeaderId());
                chmodel.setBRPriceChangeReturnApprovalHeaderId(item_header_list.get(i).getBRPriceChangeReturnApprovalHeaderId());
                chmodel.setDocumentTypeChangeApprovalID(item_header_list.get(i).getDocumentTypeChangeApprovalID());
                chmodel.setPaymentTermsChangeApprovalID(item_header_list.get(i).getPaymentTermsChangeApprovalID());
                chmodel.setPdApprovalID(item_header_list.get(i).getPdApprovalID());
            }
            //cusData = CustomerTableAdapter.getSingleCustomerType(dbOuter, customerId);
            // if(cusData.getFGSeperate().equals("Y"))
            if(CustomerTableAdapter.getFGSeperate(dbOuter, customerId).equals("Y"))
            {
                chmodel.setFgseperate("Y");
            }
            else
            {
                chmodel.setFgseperate("N");
            }
            if(!transCurrency.equals(null)) {
                chmodel.setTransactionCurrency(transCurrency);
                chmodel.setTransactionAmt(transAmt);

                if (!transCurrency.equals("")) {
                    String conversionFactor = CurrencyTableAdapter.getConversionValue(dbOuter, transCurrency);
                    chmodel.setConversionFactor(conversionFactor);
                } else {
                    chmodel.setConversionFactor("");
                }
            }

            pKey = InvoiceHeaderTableAdapter.insertInvoiceHeader(dbOuter, chmodel);
//            RouteTableAdapter.UpdateInvSequence(dbOuter);
            // if (salnumber.contains("INV"))
            if (salnumber.contains(LoginSharedPref.getRotInvoicePrefix()))
                RouteTableAdapter.UpdateInvSequence(dbOuter);
            else{
                RouteTableAdapter.UpdateRetInvSequence(dbOuter);
            }
            DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
            String date = df.format(Calendar.getInstance().getTime());
            logFile.generateHeadLineLog("Invoice sequence number updation creation    Time: " + date);
            logFile.generateValueLog("inv seq updated");
            //  cusData = CustomerTableAdapter.getSingleCustomerType(dbOuter, customerId);
            if(CustomerTableAdapter.getAltInvReqForInvoice(dbOuter, customerId).equals("Y")) {
                RouteTableAdapter.UpdateAltInvSequence(dbOuter);
                DateFormat df1 = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                String date1 = df1.format(Calendar.getInstance().getTime());
                logFile.generateHeadLineLog("AlternateInvoice sequence number updation creation    Time: " + date1);
                logFile.generateValueLog("alt inv seq updated");
            }
            Double TotDiscount = 0.0;
            if (pKey > 0) {
                ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                long headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(dbOuter, transactionId);
                item_list.clear();
                item_list = SalesTransactionDetailTableAdapter.getAllSalesDetails(dbOuter, String.valueOf(headerkey));
                for (int i = 0; i < item_list.size(); i++) {
                    //     SalesDetailDataModel model = new SalesDetailDataModel ();
                    SalesDetailDataModel list = new SalesDetailDataModel();
                    list.setCld_clr_id(String.valueOf(pKey));
                    list.setCld_itm_id(item_list.get(i).getCld_itm_id());
                    list.setCasePrice(item_list.get(i).getH_uom_price());
                    list.setTransactionType(item_list.get(i).getTransactionType());
                    list.setPiecePrice(item_list.get(i).getL_uom_price());
                    list.setCaseQty(item_list.get(i).getH_uom_qty());
                    list.setPieceQty(item_list.get(i).getL_uom_qty());
                    list.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                    list.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                    list.setHigherUpc(item_list.get(i).getH_uom_upc());
                    list.setLowerUpc(item_list.get(i).getL_uom_upc());
                    list.setElgretcaseQty(item_list.get(i).getElgretcaseQty());
                    list.setElgretpieceQty(item_list.get(i).getElgretpieceQty());
                    list.setLineTotal(item_list.get(i).getLineTotal());
                    Double tot = Double.parseDouble(item_list.get(i).getLineTotal());
                    Double discamt =0.00;
                    discamt = Double.parseDouble(item_list.get(i).getDiscount());
                    tot=tot-discamt;
                    Double vatper = Double.parseDouble(item_list.get(i).getVatPercent());
                    Double vat = tot * vatper / 100;
                    vat = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat));

                    list.setVat_amt(String.format(Locale.US, "%.2f", vat));

                    list.setOdd_TotalQty(item_list.get(i).getOdd_TotalQty());
                    list.setVatPercent(item_list.get(i).getVatPercent());
                    //list.setUpc(item_list.get(i).getUpc());
                    list.setSal_id(item_list.get(i).getSal_id());
                    list.setSpa_prm_id(item_list.get(i).getSpa_prm_id());
                    list.setRsn_id(item_list.get(i).getRsn_id());
                    list.setRet_Invoice_No(item_list.get(i).getRet_Invoice_No());
                    list.setDiscount(item_list.get(i).getDiscount());
                    //list.setVat_amt(item_list.get(i).getVat_amt());
                    list.setRetType(item_list.get(i).getRetType());
                    list.setItem_img(item_list.get(i).getItem_img());
                    list.setPrd_SecurityDepositAmount(item_list.get(i).getPrd_SecurityDepositAmount());
//                list.setSpec(RouteItemsTableAdapter.getSpec(dbOuter, item_list.get(i).getCld_itm_id()));
//                list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(dbOuter, item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id()));
//                list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(dbOuter, item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id()));
//                list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(dbOuter, item_list.get(i).getCld_itm_id(),item_list.get(i).getH_uom_id(), customerId, payment_type));
//                list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(dbOuter, item_list.get(i).getCld_itm_id(),item_list.get(i).getL_uom_id(), customerId, payment_type));
//                list.sethUomreturnPrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(dbOuter, item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id(), customerId, payment_type));
//                list.setlUomreturnPrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(dbOuter, item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id(), customerId, payment_type));
                    list.setSpec(item_list.get(i).getSpec());
                    list.setStdCasePiece(item_list.get(i).getStdCasePiece());
                    list.setStdPiecePrice(item_list.get(i).getStdPiecePrice());
                    list.setSellingCasePrice(item_list.get(i).getSellingCasePrice());
                    list.setSellingPiecePrice(item_list.get(i).getSellingPiecePrice());
                    list.sethUomreturnPrice(item_list.get(i).gethUomreturnPrice());
                    list.setlUomreturnPrice(item_list.get(i).getlUomreturnPrice());

                    TotDiscount = TotDiscount + Double.parseDouble(item_list.get(i).getDiscount());
                    TotDiscount = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TotDiscount));
                    list.setWeighing_item(item_list.get(i).getWeighing_item());
                    if (item_list.get(i).getHigherSpclPriceId() == null || item_list.get(i).getHigherSpclPriceId().equals("null")) {
                        list.setHigherSpclPriceId("0");
                    }else {
                        list.setHigherSpclPriceId(item_list.get(i).getHigherSpclPriceId());
                    }
                    if (item_list.get(i).getLowerSpclPriceId() == null || item_list.get(i).getLowerSpclPriceId().equals("null")) {
                        list.setLowerSpclPriceId("0");
                    }else {
                        list.setLowerSpclPriceId(item_list.get(i).getLowerSpclPriceId());
                    }
                    model.add(list);
                }
                InvoiceDetailTableAdapter.insertAllSalesDetails(dbOuter, model);
                InvoiceHeaderTableAdapter.updateTotDsicount(dbOuter, pKey, TotDiscount);
                /////////////////////////////
                //batch change
                ArrayList<BatchArrayList> modelBatch = SalesBatchTableAdapter.getAllBatchDataForInvoice(dbOuter);
//                ArrayList<BatchArrayList> modelBatch2 = ReturnBatchDataTableAdapter.getAllBatchDataForInvoice(dbOuter);
//
//                modelBatch.addAll(modelBatch2);Return

                if(modelBatch.size()>0) {
                    for (int i = 0; i < modelBatch.size(); i++) {
                        BatchArrayList data = new BatchArrayList();
                        data.setBatch_Code(modelBatch.get(i).getBatch_Code());
                        data.setBatch_Date(modelBatch.get(i).getBatch_Date());
                        data.setBatchUomId(modelBatch.get(i).getBatch_Uom());
                        data.setDspSerialId(modelBatch.get(i).getDspSerialId());
                        data.setSysQty(modelBatch.get(i).getSysQty());
                        data.setLiQty(modelBatch.get(i).getLiQty());
                        data.setItemId(modelBatch.get(i).getItemId());
                        data.setRetType(modelBatch.get(i).getTransType());
                        data.setSpec(modelBatch.get(i).getSpec());
//                        data.setRetType("SL");
                        data.setHeader_id(String.valueOf(pKey));
                        batch_list.add(data); //saving data into arraylist
                    }
                    InvoiceBatchTableAdapter.insertAllBatchData(dbOuter, batch_list);
                }

                SalesBatchTableAdapter.deleteBatchTable(dbOuter);



                //batch change
                ArrayList<BatchArrayList> modelBatchFG = FreeGoodTempBatchAdapter.getAllBatchDataForInvoice(dbOuter);

                if(modelBatchFG.size()>0) {
                    for (int i = 0; i < modelBatchFG.size(); i++) {
                        BatchArrayList data = new BatchArrayList();
                        data.setBatch_Code(modelBatchFG.get(i).getBatch_Code());
                        data.setBatch_Date(modelBatchFG.get(i).getBatch_Date());
                        data.setBatchUomId(modelBatchFG.get(i).getBatch_Uom());
                        data.setDspSerialId(modelBatchFG.get(i).getDspSerialId());
                        data.setSysQty(modelBatchFG.get(i).getSysQty());
                        data.setLiQty(modelBatchFG.get(i).getLiQty());
                        data.setItemId(modelBatchFG.get(i).getItemId());
                        data.setSpec(RouteItemsTableAdapter.getSpec(dbOuter, modelBatchFG.get(i).getItemId()));
                        data.setRetType("FG");
                        data.setHeader_id(String.valueOf(pKey));
                        batch_listFG.add(data); //saving data into arraylist
                    }
                    InvoiceBatchTableAdapter.insertAllBatchData(dbOuter, batch_listFG);
                }
                ActivityCollector.finishAll();

                FreeGoodTempBatchAdapter.deleteBatchTable(dbOuter);
                FreeGoodTempPromoTableAdapter.deleteBatchTable(dbOuter);

                //batch change
                ArrayList<BatchArrayList> modelBatchFC = FOCTempBatchTableAdapter.getAllBatchDataForFC(dbOuter);

                if(modelBatchFC.size()>0) {
                    for (int i = 0; i < modelBatchFC.size(); i++) {
                        BatchArrayList data = new BatchArrayList();
                        data.setBatch_Code(modelBatchFC.get(i).getBatch_Code());
                        data.setBatch_Date(modelBatchFC.get(i).getBatch_Date());
                        data.setBatchUomId(modelBatchFC.get(i).getBatch_Uom());
                        data.setDspSerialId(modelBatchFC.get(i).getDspSerialId());
                        data.setSysQty(modelBatchFC.get(i).getSysQty());
                        data.setLiQty(modelBatchFC.get(i).getLiQty());
                        data.setItemId(modelBatchFC.get(i).getItemId());
                        data.setSpec(modelBatchFC.get(i).getSpec());
                        data.setRetType("FC");
                        data.setHeader_id(String.valueOf(pKey));
                        batch_listFC.add(data); //saving data into arraylist
                    }
                    InvoiceBatchTableAdapter.insertAllBatchData(dbOuter, batch_listFC);
                }

                FOCTempBatchTableAdapter.deleteBatchTable(dbOuter);
                //
                //QualificationDetails start
                ArrayList<QualificationQtyDataModel> Qualmodel = new ArrayList<>();
                Qual_list.clear();
                Qual_list = QualificationQtyTableAdapter.getAllQualDetails(dbOuter);
                for (int i = 0; i < Qual_list.size(); i++) {
                    QualificationQtyDataModel Quallist = new QualificationQtyDataModel();
                    Quallist.setCld_clr_id(String.valueOf(pKey));
                    Quallist.setPrm_ID(Qual_list.get(i).getPrm_ID());
                    Quallist.setItm_ID(Qual_list.get(i).getItm_ID());
                    Quallist.setTotQty(Qual_list.get(i).getTotQty());
                    Quallist.setCsQty(Qual_list.get(i).getCsQty());
                    Quallist.setPcQty(Qual_list.get(i).getPcQty());
                    Quallist.setSelectedHigherUom(Qual_list.get(i).getSelectedHigherUom());
                    Quallist.setSelectedLowerUom(Qual_list.get(i).getSelectedLowerUom());
                    Qualmodel.add(Quallist);
                }
                if (Qual_list.size() > 0) {
                    PromotionDetailQualificationTableAdapterSL.insertAllQualificationItems(dbOuter, Qualmodel);

                }
                ArrayList<QualificationQtyDataModel> Qualmodelslab = new ArrayList<>();
                Slab_list.clear();
                Slab_list = SlabRangeTableAdapter.getAllQualDetails(dbOuter);
                for (int i = 0; i < Slab_list.size(); i++) {
                    QualificationQtyDataModel Quallistslab = new QualificationQtyDataModel();
                    Quallistslab.setCld_clr_id(String.valueOf(pKey));
                    Quallistslab.setPrm_ID(Slab_list.get(i).getPrm_ID());
                    Quallistslab.setMin_range(Slab_list.get(i).getMin_range());
                    Quallistslab.setMax_range(Slab_list.get(i).getMax_range());
                    Qualmodelslab.add(Quallistslab);
                }
                if (Slab_list.size() > 0) {
                    PromotionDetailSlabRangeSLTableAdapter.insertAllQualificationItems(dbOuter, Qualmodelslab);
                }
                //QualificationDetails end

                //AssignmentDetails FG start
                ArrayList<AssignmentQtyDataModel> Assignmodel = new ArrayList<>();
                Assign_list.clear();
                Assign_list = AssignmentQtyTableAdapter.getAllAssignDetails(dbOuter);
                for (int i = 0; i < Assign_list.size(); i++) {
                    AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
                    Assignlist.setCld_clr_id(String.valueOf(pKey));
                    Assignlist.setPrm_ID(Assign_list.get(i).getPrm_ID());
                    Assignlist.setItm_ID(Assign_list.get(i).getItm_ID());
                    Assignlist.setTotQty(Assign_list.get(i).getTotQty());
                    Assignlist.setCsQty(Assign_list.get(i).getCsQty());
                    Assignlist.setPcQty(Assign_list.get(i).getPcQty());
                    Assignlist.setHuomid(Assign_list.get(i).getHuomid());
                    Assignlist.setLuomid(Assign_list.get(i).getLuomid());
                    Assignlist.setPrm_Type(Assign_list.get(i).getPrm_Type());
                    Assignlist.setDisc_value(Assign_list.get(i).getDisc_value());
                    Assignlist.setDisc_amt(Assign_list.get(i).getDisc_amt());
                    Assignmodel.add(Assignlist);
                }
                if (Assign_list.size() > 0) {
                    PromotionDetailAssignmentTableAdapterSL.insertAllPromotionDetailAssignmentItems(dbOuter, Assignmodel);
                }
                //AssignmentDetails FG End

                //AssignmentDetails Lineitem start
                ArrayList<AssignmentQtyDataModel> lineitemmodel = new ArrayList<>();
                LineItem_list.clear();
                LineItem_list = LineItemDiscTableAdapter.getAllAssignDetails(dbOuter);
                for (int i = 0; i < LineItem_list.size(); i++) {
                    AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
                    Assignlist.setCld_clr_id(String.valueOf(pKey));
                    Assignlist.setPrm_ID(LineItem_list.get(i).getPrm_ID());
                    Assignlist.setItm_ID(LineItem_list.get(i).getItm_ID());
                    Assignlist.setTotQty(LineItem_list.get(i).getTotQty());
                    Assignlist.setCsQty(LineItem_list.get(i).getCsQty());
                    Assignlist.setPcQty(LineItem_list.get(i).getPcQty());
                    Assignlist.setPrm_Type(LineItem_list.get(i).getPrm_Type());
                    Assignlist.setDisc_value(String.valueOf(LineItem_list.get(i).getDiscvalue()));
                    Assignlist.setDisc_amt(String.valueOf(LineItem_list.get(i).getDisc()));
                    lineitemmodel.add(Assignlist);
                }
                if (LineItem_list.size() > 0) {
                    PromotionDetailAssignmentTableAdapterSL.insertAllPromotionDetailAssignmentItems(dbOuter, lineitemmodel);
                }
                //AssignmentDetails Lineitem End

                //FGValue
                ArrayList<FGValueDataModel> FGValuemodel = new ArrayList<>();
                FGValue_list.clear();
                FGValue_list = FGValueTempTableAdapter.getAllAssignDetails(dbOuter);
                for (int i = 0; i < FGValue_list.size(); i++) {
                    FGValueDataModel FgValuelist = new FGValueDataModel();
                    FgValuelist.setSal_ID(String.valueOf(pKey));
                    FgValuelist.setPrm_ID(FGValue_list.get(i).getPrm_ID());
                    FgValuelist.setCus_ID(FGValue_list.get(i).getCus_ID());
                    FgValuelist.setTotal_value(FGValue_list.get(i).getTotal_value());
                    FgValuelist.setRemaining_value(FGValue_list.get(i).getRemaining_value());
                    FGValuemodel.add(FgValuelist);
                }
                if (FGValue_list.size() > 0) {
                    FGValueTableAdapter.insertLineItemDisc(dbOuter, FGValuemodel);
                }
                FGValueTempTableAdapter.deletePromoRangeData(dbOuter);


                ArrayList<ReturnFreeDetailsDataModel> ReturnFreeItemmodel = new ArrayList<>();
                item_listForBBF.clear();
                item_listForBBF = SalesTransactionDetailTableAdapter.getAllSalesDetailsForBuyBackFree(dbOuter, String.valueOf(headerkey));
                for (int i = 0; i < item_listForBBF.size(); i++) {
                    //     SalesDetailDataModel model = new SalesDetailDataModel ();
                    ReturnFreeDetailsDataModel list = new ReturnFreeDetailsDataModel();
                    list.setCld_clr_id(String.valueOf(pKey));
                    list.setItm_ID(item_listForBBF.get(i).getCld_itm_id());
                    list.setH_uom_qty(item_listForBBF.get(i).getH_uom_qty());
                    list.setL_uom_qty(item_listForBBF.get(i).getL_uom_qty());
                    list.setH_uom_id(item_listForBBF.get(i).getH_uom_id());
                    list.setL_uom_id(item_listForBBF.get(i).getL_uom_id());
                    list.setTotQty(item_listForBBF.get(i).getOdd_TotalQty());
                    list.setSal_ID(item_listForBBF.get(i).getSal_id());
                    list.setPrm_ID(item_listForBBF.get(i).getSpa_prm_id());
                    SalesPromoAssignItemsTableAdapter.updateUsedFreeQty(dbOuter, Integer.parseInt(item_listForBBF.get(i).getCld_itm_id()), item_listForBBF.get(i).getSal_id(), item_listForBBF.get(i).getSpa_prm_id(), Integer.parseInt(item_listForBBF.get(i).getOdd_TotalQty()));
                    ReturnFreeItemmodel.add(list);
                }
                if (item_listForBBF.size() > 0) {
                    ReturnFreeDetailsTableAdapter.insertAllReturnFreeItems(dbOuter, ReturnFreeItemmodel);
                }
                /////////////////////////////
                for (int i = 0; i < item_list.size(); i++) {
                    int qty = 0;
                    double qtyDb = 0;
                    if (item_list.get(i).getTransactionType().equals("SL") || item_list.get(i).getTransactionType().equals("FC") || item_list.get(i).getTransactionType().equals("FG")) {
                        // qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                        if (item_list.get(i).getTransactionType().equals("FC")) {
                            FocTableAdapter.updateStockQtySales(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), item_list.get(i).getOdd_TotalQty(),customer_id,item_list.get(i).getWeighing_item());
                        }
                    } else {
                        if(item_list.get(i).getWeighing_item().equals("Y")){
                            qtyDb = Double.parseDouble(item_list.get(i).getOdd_TotalQty());
                            qtyDb = -qtyDb;
                            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR")) {
                                double caseqty = Double.parseDouble(item_list.get(i).getElgretcaseQty()) - Double.parseDouble(item_list.get(i).getH_uom_qty());
                                double pieceqty = Double.parseDouble(item_list.get(i).getElgretpieceQty()) - Double.parseDouble(item_list.get(i).getL_uom_qty());
                                ReturnItemsTableAdapter.updateQty(dbOuter, String.valueOf(caseqty), String.valueOf(pieceqty), item_list.get(i).getCld_itm_id(),
                                        item_list.get(i).getRet_Invoice_No());
                            }
                        }
                        else {
                            qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                            qty = -qty;
                            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR")) {
                                int caseqty = Integer.parseInt(item_list.get(i).getElgretcaseQty()) - Integer.parseInt(item_list.get(i).getH_uom_qty());
                                int pieceqty = Integer.parseInt(item_list.get(i).getElgretpieceQty()) - Integer.parseInt(item_list.get(i).getL_uom_qty());
                                ReturnItemsTableAdapter.updateQty(dbOuter, String.valueOf(caseqty), String.valueOf(pieceqty), item_list.get(i).getCld_itm_id(),
                                        item_list.get(i).getRet_Invoice_No());
                            }
                        }
                    }
                    if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                        int ItmCodebad = BadStockTableAdapter.IsItemExits(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()));
                        ArrayList<BadStockDataModel> Smodelbad = new ArrayList<>();
                        if (ItmCodebad == 0) {
                            BadStockDataModel list = new BadStockDataModel();
                            list.setItem_id(item_list.get(i).getCld_itm_id());
                            list.setCase_qty("0");
                            list.setPiece_qty("0");
                            list.setUpc(item_list.get(i).getUpc());
                            list.setWeighingItem(item_list.get(i).getWeighing_item());
                            list.setSpec(RouteItemsTableAdapter.getSpec(dbOuter, item_list.get(i).getCld_itm_id()));
                            list.setQuantity("0");
                            Smodelbad.add(list);
                            BadStockTableAdapter.insertAllBadStockDetails(dbOuter, Smodelbad);

                        }
                    } else {
                        int ItmCode = StockTableAdapter.IsItemExits(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()));
                        ArrayList<StockDataModel> Smodel = new ArrayList<>();
                        if (ItmCode == 0) {
                            StockDataModel list = new StockDataModel();
                            list.setItem_id(item_list.get(i).getCld_itm_id());
                            list.setCase_qty("0");
                            list.setPiece_qty("0");
                            list.setUpc(item_list.get(i).getUpc());
                            list.setWeighingItem(item_list.get(i).getWeighing_item());
                            list.setSpec(RouteItemsTableAdapter.getSpec(dbOuter, item_list.get(i).getCld_itm_id()));
                            list.setQuantity("0");
                            Smodel.add(list);
                            StockTableAdapter.insertAllStockDetails(dbOuter, Smodel);
                        }
                    }


                    if (item_list.get(i).getTransactionType().equals("SL") || item_list.get(i).getTransactionType().equals("FC") || item_list.get(i).getTransactionType().equals("FG")) {

                        StockTableAdapter.updateStockQtySales(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), item_list.get(i).getOdd_TotalQty(),item_list.get(i).getWeighing_item());
                        //batch change
                        if(RouteItemsTableAdapter.getSpec(dbOuter, item_list.get(i).getCld_itm_id()).equals("Y") ){
                            if(item_list.get(i).getTransactionType().equals("SL")){
                                batchList.clear();
                                batchList = InvoiceBatchTableAdapter.getAllBatchDataForSpecificInvoice(dbOuter, String.valueOf(pKey), item_list.get(i).getCld_itm_id(),"SL");
                                for (int k = 0; k < batchList.size(); k++) {
                                    StockBatchTableAdapter.update_Total_qty_subInvoice(dbOuter, batchList.get(k).getItemId(), batchList.get(k).getBatch_Code(), batchList.get(k).getLiQty(), batchList.get(k).getDspSerialId(),item_list.get(i).getWeighing_item());
                                }
                            }else if(item_list.get(i).getTransactionType().equals("FG")) {
                                batch_listFG1.clear();
                                batch_listFG1 = InvoiceBatchTableAdapter.getAllBatchDataForSpecificInvoice(dbOuter, String.valueOf(pKey), item_list.get(i).getCld_itm_id(), "FG");
                                for (int k = 0; k < batch_listFG1.size(); k++) {
                                    StockBatchTableAdapter.update_Total_qty_subInvoice(dbOuter, batch_listFG1.get(k).getItemId(), batch_listFG1.get(k).getBatch_Code(), batch_listFG1.get(k).getLiQty(), batch_listFG1.get(k).getDspSerialId(),item_list.get(i).getWeighing_item());
                                }
                            }
                            else if(item_list.get(i).getTransactionType().equals("FC")) {
                                batch_listFC1.clear();
                                batch_listFC1 = InvoiceBatchTableAdapter.getAllBatchDataForSpecificInvoice(dbOuter, String.valueOf(pKey), item_list.get(i).getCld_itm_id(), "FC");
                                for (int k = 0; k < batch_listFC1.size(); k++) {
                                    StockBatchTableAdapter.update_Total_qty_subInvoice(dbOuter, batch_listFC1.get(k).getItemId(), batch_listFC1.get(k).getBatch_Code(), batch_listFC1.get(k).getLiQty(), batch_listFC1.get(k).getDspSerialId(),item_list.get(i).getWeighing_item());
                                }
                            }
                        }else if (RouteItemsTableAdapter.getSpec(dbOuter, item_list.get(i).getCld_itm_id()).equals("S")){
                            if(item_list.get(i).getTransactionType().equals("SL")){
                                batchList.clear();
                                batchList = InvoiceBatchTableAdapter.getAllBatchDataForSpecificInvoice(dbOuter, String.valueOf(pKey), item_list.get(i).getCld_itm_id(),"SL");
                                for (int k = 0; k < batchList.size(); k++) {
                                    StockBatchTableAdapter.deleteSerial(dbOuter, batchList.get(k).getItemId(), batchList.get(k).getBatch_Code(),batchList.get(k).getDspSerialId());
                                }
                            }else if(item_list.get(i).getTransactionType().equals("FG")) {
                                batch_listFG1.clear();
                                batch_listFG1 = InvoiceBatchTableAdapter.getAllBatchDataForSpecificInvoice(dbOuter, String.valueOf(pKey), item_list.get(i).getCld_itm_id(), "FG");
                                for (int k = 0; k < batch_listFG1.size(); k++) {
                                    StockBatchTableAdapter.deleteSerial(dbOuter, batch_listFG1.get(k).getItemId(), batch_listFG1.get(k).getBatch_Code(), batch_listFG1.get(k).getDspSerialId());
                                }
                            }
                            else if(item_list.get(i).getTransactionType().equals("FC")) {
                                batch_list.clear();
                                batch_list = InvoiceBatchTableAdapter.getAllBatchDataForSpecificInvoice(dbOuter, String.valueOf(pKey), item_list.get(i).getCld_itm_id(), "FC");
                                for (int k = 0; k < batch_list.size(); k++) {
                                    StockBatchTableAdapter.deleteSerial(dbOuter, batch_list.get(k).getItemId(), batch_list.get(k).getBatch_Code(), batch_list.get(k).getDspSerialId());
                                }
                            }
                        }
                        //
                    } else {
                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                            if(item_list.get(i).getWeighing_item().equals("Y"))
                                BadStockTableAdapter.updateStockQtyWeighing(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), qtyDb);
                            else
                                BadStockTableAdapter.updateStockQty(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);
                        } else {
                            if(item_list.get(i).getWeighing_item().equals("Y"))
                                StockTableAdapter.updateStockQtyWeighing(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), qtyDb);
                            else
                                StockTableAdapter.updateStockQty(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);
                        }

                        //batch change
                        if ((!(item_list.get(i).getRetType()==null) && item_list.get(i).getRetType().equals("OP")) && (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR"))){
                            ArrayList<BatchArrayList> batchModel = new ArrayList<>();
                            batchModel = TempOpenReturnBatchTableAdapter.getAllBatchData(dbOuter, item_list.get(i).getCld_itm_id(),item_list.get(i).getTransactionType());
                            // Initialize a counter for unique IDs
                            long baseUniqueId = System.nanoTime(); // Use nanoTime for finer granularity
                            int counter = 0;
                            ArrayList<BatchArrayList> batchList1 = new ArrayList<>();
                            batchList1.clear();
                            for (int k = 0; k < batchModel.size(); k++) {
                                BatchArrayList list = new BatchArrayList();
                                list.setBatch_Code(batchModel.get(k).getBatch_Code());
                                DateTimeModel model2 = new DateTimeModel();
                                model2.setValue(batchModel.get(k).getBatch_Date());
                                model2.setFromFormat(DateTimeModel.DDMMMYYYY);
                                model2.setToFormat(DateTimeModel.DD_MMM_YYYY_3);
                                String expdate = DateTimeUtils.parseTwoDateFormats(model2);
                                list.setBatch_Date(expdate);
                                list.setBatchQty(batchModel.get(k).getBatchQty());
                                list.setBatch_Uom(batchModel.get(k).getBatch_Uom());
                                list.setItemId(batchModel.get(k).getItemId());
                                list.setCusID(batchModel.get(k).getCusID());
                                list.setSalesNumber(batchModel.get(k).getSalesNumber());
                                list.setCld_clr_id(String.valueOf(pKey));
                                list.setRetType(item_list.get(i).getRetType());
                                list.setTransType(batchModel.get(k).getPageRetType());
                                list.setPageRetType(batchModel.get(k).getPageRetType());
                                list.setWeighingItem(batchModel.get(k).getWeighingItem());
                                list.setSlbSalId("0");
                                // Generate a unique numeric ID
                                long uniqueId = baseUniqueId + counter++; // Increment the counter for each loop iteration
                                list.setSalId(String.valueOf(uniqueId));
                                list.setRequestNumber("");
                                list.setDelQty("0");
                                list.setSpec(batchModel.get(k).getSpec());
                                list.setIsChecked(batchModel.get(k).getIsChecked());
                                list.setReqId("");
                                batchList1.add(list);
                            }
                            int pkeybatch = ReturnBatchDataTableAdapter.insertOpenAllBatchDatas(dbOuter, batchList1);
                            if(pkeybatch > 0) {
                                batchList2.clear();
                                batchList2 = ReturnBatchDataTableAdapter.getAllBatchData(dbOuter, String.valueOf(pKey),item_list.get(i).getCld_itm_id(),item_list.get(i).getTransactionType());
                                for (int k = 0; k < batchList2.size(); k++) {
                                    if (batchList2.get(k).getPageRetType().equals("BR") || batchList2.get(k).getPageRetType().equals("BBFBR")) {
                                        int batchBad = BadStockBatchTableAdapter.IsBatchExists(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
                                        if (batchBad == 0) {
                                            BadStockBatchTableAdapter.insertAllResBatchData(dbOuter, batchList2.get(k));
                                        }else {
                                            if(batchList2.get(k).getWeighingItem().equals("N")) {
                                                int batchQty = BadStockBatchTableAdapter.getBatchQty(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getBatchQty());
                                                BadStockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }else {
                                                double batchQty = BadStockBatchTableAdapter.getBatchQtyD(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                double totalQty = batchQty + Double.parseDouble(batchList2.get(k).getBatchQty());
                                                BadStockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }
                                        }
                                    } else {
                                        int batch = StockBatchTableAdapter.IsBatchExists(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
                                        if (batch == 0) {
                                            StockBatchTableAdapter.insertAllResBatchData(dbOuter, batchList2.get(k));
                                        } else {
                                            if(batchList2.get(k).getWeighingItem().equals("N")) {
                                                int batchQty = StockBatchTableAdapter.getBatchQty(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getBatchQty());
                                                StockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }else {
                                                double batchQty = StockBatchTableAdapter.getBatchQtyD(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                double totalQty = batchQty + Double.parseDouble(batchList2.get(k).getBatchQty());
                                                StockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }
                                        }
                                    }
                                }
                            }
                        }else if ((!(item_list.get(i).getRetType()==null) && item_list.get(i).getRetType().equals("RE")) && (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR"))){
                            batchList.clear();
                            ArrayList<BatchArrayList> batchModel = new ArrayList<>();
                            batchModel = TempRestrictedReturnBatchTableAdapter.getAllBatchData(dbOuter, item_list.get(i).getCld_itm_id(),item_list.get(i).getTransactionType());
                            for (int k = 0; k < batchModel.size(); k++) {
                                BatchArrayList list = new BatchArrayList();
                                list.setBatch_Code(batchModel.get(k).getBatch_Code());
                                list.setBatch_Date(batchModel.get(k).getBatch_Date());
                                DateTimeModel model2 = new DateTimeModel();
                                model2.setValue(batchModel.get(k).getBatch_Date());
                                model2.setFromFormat(DateTimeModel.DDMMMYYYY);
                                model2.setToFormat(DateTimeModel.DD_MMM_YYYY_3);
                                String expdate = DateTimeUtils.parseTwoDateFormats(model2);
                                list.setBatch_Date(expdate);
                                list.setBatchQty(batchModel.get(k).getBatchQty());
                                list.setBatch_Uom(batchModel.get(k).getBatch_Uom());
                                list.setItemId(batchModel.get(k).getItemId());
                                list.setCusID(batchModel.get(k).getCusID());
                                list.setSalesNumber(batchModel.get(k).getSalesNumber());
                                list.setPageRetType(batchModel.get(k).getPageRetType());
                                list.setRetType(item_list.get(i).getRetType());
                                list.setTransType(batchModel.get(k).getPageRetType());
                                list.setSlbSalId(batchModel.get(k).getSlbSalId());
                                list.setSalId(batchModel.get(k).getSalId());
                                list.setInvoiceNumber(batchModel.get(k).getInvoiceNumber());
                                list.setCld_clr_id(String.valueOf(pKey));
                                list.setRequestNumber("");
//                            int retQty = Integer.parseInt(batchModel.get(k).getBatchQty());
//                            int reqQty = Integer.parseInt(batchModel.get(k).getDelQty());
//                            int diffReqQty = reqQty - retQty;
                                list.setDelQty(batchModel.get(k).getDelQty());
                                list.setSpec(batchModel.get(k).getSpec());
                                list.setIsChecked(batchModel.get(k).getIsChecked());
                                list.setRequestNumber(batchModel.get(k).getRequestNumber());
                                list.setWeighingItem(batchModel.get(k).getWeighingItem());
                                list.setReqId("");
                                batchList.add(list);
                            }
                            int pkeybatch = ReturnBatchDataTableAdapter.insertResReturnAllBatchDatas(dbOuter, batchList);
                            if(pkeybatch > 0){
                                batchList2.clear();
                                batchList2 = ReturnBatchDataTableAdapter.getAllBatchData(dbOuter, String.valueOf(pKey),item_list.get(i).getCld_itm_id(),item_list.get(i).getTransactionType());
                                for (int k = 0; k < batchList2.size(); k++) {
                                    if (batchList2.get(k).getPageRetType().equals("BR") || batchList2.get(k).getPageRetType().equals("BBFBR")) {
                                        int batchBad = BadStockBatchTableAdapter.IsBatchExists(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
                                        if (batchBad == 0) {
                                            BadStockBatchTableAdapter.insertAllResBatchData(dbOuter, batchList2.get(k));
                                        }else {
                                            if(batchList2.get(k).getWeighingItem().equals("N")) {
                                                int batchQty = BadStockBatchTableAdapter.getBatchQty(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getBatchQty());
                                                BadStockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }else {
                                                double batchQty = BadStockBatchTableAdapter.getBatchQtyD(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                double totalQty = batchQty + Double.parseDouble(batchList2.get(k).getBatchQty());
                                                BadStockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }
                                        }
                                    } else {
                                        int batch = StockBatchTableAdapter.IsBatchExists(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
                                        if (batch == 0) {
                                            StockBatchTableAdapter.insertAllResBatchData(dbOuter, batchList2.get(k));
                                        } else {
                                            if(batchList2.get(k).getWeighingItem().equals("N")) {
                                                int batchQty = StockBatchTableAdapter.getBatchQty(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getBatchQty());
                                                StockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }else {
                                                double batchQty = StockBatchTableAdapter.getBatchQtyD(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                double totalQty = batchQty + Double.parseDouble(batchList2.get(k).getBatchQty());
                                                StockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }
                                        }
                                    }
                                }
                            }
                        }else if ((!(item_list.get(i).getRetType()==null) && item_list.get(i).getRetType().equals("SC")) && (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR"))){
                            batchList.clear();
                            ArrayList<BatchArrayList> batchModel = new ArrayList<>();
                            batchModel = TempScheduledReturnBatchTableAdapter.getAllBatchData(dbOuter, item_list.get(i).getCld_itm_id(),item_list.get(i).getTransactionType());
                            // Initialize a counter for unique IDs
                            long baseUniqueId = System.nanoTime(); // Use nanoTime for finer granularity
                            int counter = 0;
                            for (int k = 0; k < batchModel.size(); k++) {
                                BatchArrayList list = new BatchArrayList();
                                list.setBatch_Code(batchModel.get(k).getBatch_Code());
//                            list.setBatch_Date(batchModel.get(k).getBatch_Date());
                                DateTimeModel model2 = new DateTimeModel();
                                model2.setValue(batchModel.get(k).getBatch_Date());
                                model2.setFromFormat(DateTimeModel.DDMMMYYYY);
                                model2.setToFormat(DateTimeModel.DD_MMM_YYYY_3);
                                String expdate = DateTimeUtils.parseTwoDateFormats(model2);
                                list.setBatch_Date(expdate);
                                list.setBatchQty(batchModel.get(k).getBatchQty());
                                list.setBatch_Uom(batchModel.get(k).getBatch_Uom());
                                list.setItemId(batchModel.get(k).getItemId());
                                list.setCusID(batchModel.get(k).getCusID());
                                list.setInvoiceNumber(batchModel.get(k).getInvoiceNumber());
                                list.setPageRetType(batchModel.get(k).getPageRetType());
                                list.setRetType(item_list.get(i).getRetType());
                                list.setTransType(batchModel.get(k).getPageRetType());
                                list.setCld_clr_id(String.valueOf(pKey));
                                list.setRequestNumber(batchModel.get(k).getRequestNumber());
                                list.setSlbSalId(batchModel.get(k).getSlbSalId());
                                if(batchModel.get(k).getSalId().equals("0")){
                                    // Generate a unique numeric ID
                                    long uniqueId = baseUniqueId + counter++; // Increment the counter for each loop iteration
                                    list.setSalId(String.valueOf(uniqueId));
                                }else {
                                    list.setSalId(batchModel.get(k).getSalId());
                                }
                                list.setDelQty("0");
                                list.setSpec(batchModel.get(k).getSpec());
                                list.setIsChecked(batchModel.get(k).getIsChecked());
                                list.setReqId("");
                                batchList.add(list);

                            }
                            int pkeybatch = ReturnBatchDataTableAdapter.insertResAllBatchDatas(dbOuter, batchList);
                            if(pkeybatch > 0) {
                                batchList2.clear();
                                batchList2 = ReturnBatchDataTableAdapter.getAllBatchData(dbOuter, String.valueOf(pKey),item_list.get(i).getCld_itm_id(),item_list.get(i).getTransactionType());
                                for (int k = 0; k < batchList2.size(); k++) {
                                    if (batchList2.get(k).getPageRetType().equals("BR") || batchList2.get(k).getPageRetType().equals("BBFBR")) {
                                        int batchBad = BadStockBatchTableAdapter.IsBatchExists(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
                                        if (batchBad == 0) {
                                            BadStockBatchTableAdapter.insertAllResBatchData(dbOuter, batchList2.get(k));
                                        }else {
                                            int batchQty = BadStockBatchTableAdapter.getBatchQty(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(),batchList2.get(k).getSpec());
                                            int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getBatchQty());
                                            BadStockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(),batchList2.get(k).getSpec());
                                        }
                                    } else {
                                        int batch = StockBatchTableAdapter.IsBatchExists(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
                                        if (batch == 0) {
                                            StockBatchTableAdapter.insertAllResBatchData(dbOuter, batchList2.get(k));
                                        } else {
                                            int batchQty = StockBatchTableAdapter.getBatchQty(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(),batchList2.get(k).getSpec());
                                            int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getBatchQty());
                                            StockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(),batchList2.get(k).getSpec());
                                        }
                                    }
                                }
                            }
                        }
                        if ((item_list.get(i).getRetType().equals("RE") && item_list.get(i).getTransactionType().equals("BBFGR")) || (item_list.get(i).getRetType().equals("RE") && item_list.get(i).getTransactionType().equals("BBFBR"))) {
                            batchList.clear();
                            ArrayList<BatchArrayList> batchModel = new ArrayList<>();
                            batchModel = TempBuyBackReturnBatchTableAdapter.getAllBatchData(dbOuter, item_list.get(i).getCld_itm_id(),item_list.get(i).getTransactionType());
                            for (int k = 0; k < batchModel.size(); k++) {
                                BatchArrayList list = new BatchArrayList();
                                list.setBatch_Code(batchModel.get(k).getBatch_Code());
                                list.setBatch_Date(batchModel.get(k).getBatch_Date());
                                DateTimeModel model2 = new DateTimeModel();
                                model2.setValue(batchModel.get(k).getBatch_Date());
                                model2.setFromFormat(DateTimeModel.DDMMMYYYY);
                                model2.setToFormat(DateTimeModel.DD_MMM_YYYY_3);
                                String expdate = DateTimeUtils.parseTwoDateFormats(model2);
                                list.setBatch_Date(expdate);
                                list.setBatchQty(batchModel.get(k).getBatchQty());
                                list.setBatch_Uom(batchModel.get(k).getBatch_Uom());
                                list.setItemId(batchModel.get(k).getItemId());
                                list.setCusID(batchModel.get(k).getCusID());
                                list.setSalesNumber(batchModel.get(k).getSalesNumber());
                                list.setPageRetType(batchModel.get(k).getPageRetType());
                                list.setRetType("RE");
                                list.setTransType(batchModel.get(k).getRetType());
                                list.setSlbSalId(batchModel.get(k).getSlbSalId());
                                list.setSalId(batchModel.get(k).getSalId());
                                list.setInvoiceNumber(batchModel.get(k).getInvoiceNumber());
                                list.setCld_clr_id(String.valueOf(pKey));
                                list.setRequestNumber("");
                                int retQty = Integer.parseInt(batchModel.get(k).getBatchQty());
                                int reqQty = Integer.parseInt(batchModel.get(k).getDelQty());
                                int diffReqQty = reqQty - retQty;
                                list.setDelQty(String.valueOf(diffReqQty));
                                list.setSpec(batchModel.get(k).getSpec());
                                list.setIsChecked(batchModel.get(k).getIsChecked());
                                list.setReqId("");
                                list.setPrmId(batchModel.get(k).getPrmId());
                                list.setWeighingItem(batchModel.get(k).getWeighingItem());
                                batchList.add(list);
                            }
                            int pkeybatch = ReturnBatchDataTableAdapter.insertResBBFAllBatchDatas(dbOuter, batchList);
                            if(pkeybatch > 0){
                                batchList2.clear();
                                batchList2 = ReturnBatchDataTableAdapter.getAllBatchData(dbOuter, String.valueOf(pKey),item_list.get(i).getCld_itm_id(),item_list.get(i).getTransactionType());
                                for (int k = 0; k < batchList2.size(); k++) {
                                    if (batchList2.get(k).getPageRetType().equals("BR") || batchList2.get(k).getPageRetType().equals("BBFBR")) {
                                        int batchBad = BadStockBatchTableAdapter.IsBatchExists(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
                                        if (batchBad == 0) {
                                            BadStockBatchTableAdapter.insertAllResBatchData(dbOuter, batchList2.get(k));
                                        }else {
                                            if(batchList2.get(k).getWeighingItem().equals("N")) {
                                                int batchQty = BadStockBatchTableAdapter.getBatchQty(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getBatchQty());
                                                BadStockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }else {
                                                double batchQty = BadStockBatchTableAdapter.getBatchQtyD(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                double totalQty = batchQty + Double.parseDouble(batchList2.get(k).getBatchQty());
                                                BadStockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }
                                        }
                                    } else {
                                        int batch = StockBatchTableAdapter.IsBatchExists(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
                                        if (batch == 0) {
                                            StockBatchTableAdapter.insertAllResBatchData(dbOuter, batchList2.get(k));
                                        } else {
                                            if(batchList2.get(k).getWeighingItem().equals("N")) {
                                                int batchQty = StockBatchTableAdapter.getBatchQty(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getBatchQty());
                                                StockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }else {
                                                double batchQty = StockBatchTableAdapter.getBatchQtyD(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                double totalQty = batchQty + Double.parseDouble(batchList2.get(k).getBatchQty());
                                                StockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    //batch change end
                }
                String cusType = CustomerTableAdapter.getCustomerType(dbOuter, customerId);

                if (cusType.equals("CR") || (cusType.equals("TC") && invamt1 != Double.parseDouble(amount))) {

                    if (invamt1 != 0.0 && paytypenew.equals("CR") ) {
                        ArCollectionMasterModel armodel = new ArCollectionMasterModel();
                        Double Bal = invamt1 - Double.parseDouble(amount);
                        Double allocated = 0.0;
                        armodel.setCusID(customerId);
                        armodel.setInvBalance(String.valueOf(Bal));
                        armodel.setInvTotalAmt(String.valueOf(invamt1));
                        armodel.setPdcAmount("0.00");
                        armodel.setInvNumber(salnumber);
                        armodel.setInvId(transactionId + pKey);
                        armodel.setDate(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_3));
                        ARCollectionTableMasterAdapter.insertArCollectionDataByTransaction(dbOuter, armodel);
                    }
                }

                if (OrderID > 0) {
                    Double Orderamount = 0.0;
                    Orderamount=Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getOrderTotalAmount(dbOuter, customerId,String.valueOf(OrderID)));
                    //Orderamount = invamt1;
                    if (Orderamount > 0) {
                        CusOrderAmtTableAdapter.updateOrderAmount(dbOuter, customer_id, -Orderamount);
                    }
                    RecentOrderDeliveryHeaderTableAdapter.updateIsDelivered(dbOuter, String.valueOf(OrderID), "Y");
                    String Deliverystatus = "";
                    if (getOrderDeliveryQtychange(dbOuter,String.valueOf(OrderID))) {

                        Deliverystatus = "PD";
                    } else {
                        Deliverystatus = "FD";
                    }
                    RecentOrderDeliveryHeaderTableAdapter.updateNotDeliveredtoDelivered(dbOuter, String.valueOf(OrderID), Deliverystatus);
                }

                ScheduledReturnTableAdapter.updateStatusForTransaction(dbOuter, customerId);
                //LineItemDiscTableAdapter.deletePromoRangeData(dbOuter);
                //AssignmentQtyTableAdapter.deletetempAssignmentData(dbOuter);
                QualificationQtyTableAdapter.deletetempAssignmentData(dbOuter);
//            String  = CustomerTableAdapter.getSingleCustomerType(dbOuter, customerId);
                String msg = "";
                if (cusType.equals("CS")) {
                    if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
                        msg = getResources().getString(R.string.Cash_Invoice_created_successfully_Do_you_want_to_share_pdf);
                    }else {
                        msg = getResources().getString(R.string.Cash_Invoice_created_successfully_Do_you_want_to_share_print);
                    }

                } else {
                    if (cusType.equals("CR")) {

                        if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
                            msg = getResources().getString(R.string.Credit_Invoice_created_successfully_Do_you_want_to_share_pdf);
                        }else {
                            msg = getResources().getString(R.string.Credit_Invoice_created_successfully_Do_you_want_to_share_print);
                        }
                    } else {
                        if (invamt1 == Double.parseDouble(amount)) {
                            if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
                                msg = getResources().getString(R.string.Cash_Invoice_created_successfully_Do_you_want_to_share_pdf);
                            }else {
                                msg = getResources().getString(R.string.Cash_Invoice_created_successfully_Do_you_want_to_share_print);
                            }
                        } else {
                            if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
                                msg = getResources().getString(R.string.Credit_Invoice_created_successfully_Do_you_want_to_share_pdf);
                            }else {
                                msg = getResources().getString(R.string.Credit_Invoice_created_successfully_Do_you_want_to_share_print);
                            }

                        }
                    }
                }


                Assign_list.clear();
                Assign_list = AssignmentQtyTableAdapter.getRestrictedPromotiondetails(dbOuter);
                AssignmentQtyTableAdapter.deletetempAssignmentData(dbOuter);

                LineItem_list.clear();
                LineItem_list = LineItemDiscTableAdapter.getRestrictedPromotiondetails(dbOuter);
                LineItemDiscTableAdapter.deletePromoRangeData(dbOuter);
                if(isRbItem()  || Assign_list.size()>0 || LineItem_list.size()>0){
                    shouldUpload = true;
                }
                else {
                    shouldFinish = true;
                }
            }

            dbOuter.setTransactionSuccessful();
        } catch (Exception e) {
            e.printStackTrace();
            android.util.Log.e("CashCustomerInvoice", "Transaction failed", e);
        } finally {
            if (dbOuter.inTransaction()) {
                dbOuter.endTransaction();
            }
        }

        if (shouldUpload) {
            uploadSalesData();
        } else if (shouldFinish) {
            Intent intent = new Intent("endSummary");
            intent.setPackage(requireActivity().getPackageName());
            requireActivity().sendBroadcast(intent);

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            TempOpenReturnBatchTableAdapter.deleteTempTable();
            TempRestrictedReturnBatchTableAdapter.deleteTempTable();
            TempScheduledReturnBatchTableAdapter.deleteTempTableBatch();
            TempBuyBackReturnBatchTableAdapter.deleteTempTableBatch();
            SalesTransactionHeaderTableAdapter.deletetrxnhdr();
            SalesTransactionDetailTableAdapter.deletetrxndetail();
            Toast.makeText(mContext, getResources().getString(R.string.Invoice_added_successfully), Toast.LENGTH_SHORT).show();
            //dismiss();
            ActivityCollector.finishAll();
            dismiss();
        }

        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
    }

    private void saveDataToTablewithoutAttach() {
        CollectionHeaderDataModel data = new CollectionHeaderDataModel();

        data.setOtherAttachImage("");
        data.setAttachType("");

        String invoiceNumber;
        invoiceNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
        OrderARInvoiceImageAndPdfTableAdapter.insertNewCollectionHeader(data, invoiceNumber);

    }


    public Boolean isRbItem() {

        for (int i = 0; i < summaryList.size(); i++) {
            if ((summaryList.get(i).getIsRbItem().equals("Y"))) {
                return true;
            }
        }
        return false;

    }
    public void uploadSalesData() {
        String geoCode = "";
        String geoName = "";
        String type = "";
        String platform = "App";// "Android" + versionLabeling;
        String jsonRetBatch = "";
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {

            ArrayList<SalesHeaderDataModel> salesHeaderDataModels = new ArrayList<>();
            salesHeaderDataModels.addAll(InvoiceHeaderTableAdapter.getNotUploadData());
            progressBar.setDescription(getResources().getString(R.string.Syncing_sales));
            if (salesHeaderDataModels.size() != 0) {
                SalesHeaderDataModel model = salesHeaderDataModels.get(0);
                String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(model.getTransactionID());
                if (cseID.length() == 0) {
                    cseID = "0";
                }
                //CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(model.getCusId());
                String jsonArray = createSalesDetailJson(String.valueOf(model.getpKey()));
                String jsonApprovalIdArray = createApprovalIdDetailJson(String.valueOf(model.getpKey()));
                String jsonArrayQual = createPromotionDetailQualificationJsonSL(String.valueOf(model.getpKey()));
                String jsonArrayAssign = createPromotionDetailAssignmentJsonSL(String.valueOf(model.getpKey()));
                String jsonArrayBBF = createReturnFreeDetailJson(String.valueOf(model.getpKey()));
                String jsonPrintStatus = createPrintingStatusJson(String.valueOf(model.getpKey()), cseID);
                String jsonArrayFgDetail = createPromotionDetailFGJsonSL(String.valueOf(model.getpKey()));
                String jsonArrayFgValueDetail = createFGValueJsonSL(String.valueOf(model.getpKey()));
                String securityDepoJson="[]";
                String jsonArrayRestrictedPromoDataDetail = createRestrictedPromoJsonSL(String.valueOf(model.getpKey()),model.getCusId(),cusData.getCsh_id());
                if(CustomerTableAdapter.getIsCashDeposit(model.getCusId()).equals("Y")){
                    securityDepoJson = getSecurityDeposit();
                }


                try {
                    // Create a combined JSON array to hold data from both methods
                    JSONArray combinedArray = new JSONArray();

                    // Get JSON data from open return batch details if available
                    String openRetnBatchData = createOpenRetnBatchDetailJson(String.valueOf(model.getpKey()));
                    if (openRetnBatchData != null && !openRetnBatchData.isEmpty()) {
                        JSONArray openRetnBatchArray = new JSONArray(openRetnBatchData);
                        for (int i = 0; i < openRetnBatchArray.length(); i++) {
                            combinedArray.put(openRetnBatchArray.getJSONObject(i));
                        }
                    }

                    // Get JSON data from sales batch details if available
                    String salesBatchData = createSalesBatchDetailJson(String.valueOf(model.getpKey()));
                    if (salesBatchData != null && !salesBatchData.isEmpty()) {
                        JSONArray salesBatchArray = new JSONArray(salesBatchData);
                        for (int i = 0; i < salesBatchArray.length(); i++) {
                            combinedArray.put(salesBatchArray.getJSONObject(i));
                        }
                    }

                    // Convert combined array to a string for uploading
                    jsonRetBatch = combinedArray.toString();
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                String Comment = model.getRemarks();
                String receiptImg = "";
                if (model.getImgCashReceipt() != null) {
                    receiptImg = model.getImgCashReceipt();
                }
                String receiptImg2 = "";
                if (model.getImgCashReceipt2() != null) {
                    receiptImg2 = model.getImgCashReceipt2();
                }
                if (model.getGeoCode() != null) {
                    geoCode = model.getGeoCode();
                }
                if (model.getGeoName() != null) {
                    geoName = model.getGeoName();
                }
                String voidflag = "N";
                String voiduser = "";
                String voidtime = "";
                String voidmode = "";
                String voidplatform = "";
                String mustSellTransId = "";
                String conversionFactor = "0";
                String transactionAmt = "0";
                String InvType = "";
                if (!model.getConversionFactor().equals("") || model.getConversionFactor() == null) {
                    conversionFactor = model.getConversionFactor();
                }
                if (!model.getTransactionAmt().equals("") || model.getTransactionAmt() == null) {
//                transactionAmt=model.getTransactionAmt();
                    transactionAmt = model.getTransactionAmt().replace(",", "");
                }
                if (model.getVoidFlag().equals("1")) {
                    voidflag = "Y";
                    voiduser = LoginSharedPref.getUsrId();
                    voidtime = model.getVoidDate();
                    voidmode = "Offline";
                    voidplatform = "App";
                } else {
                    voidflag = "N";
                    voiduser = "";
                    voidtime = "";
                    voidmode = "";
                    voidplatform = "";
                }
                String paytype = "";
                if (model.getPayment_type().equals("CR")) {
                    paytype = "CR";
                } else {
                    paytype = "CS";
                }
                if (model.getMust_sell_transId() == null) {
                    mustSellTransId = "";
                } else {
                    mustSellTransId = model.getMust_sell_transId();
                }
                if (model.getInvType() == null) {
                    InvType = "SL";
                } else if (model.getInvType().equals("GBR")) {
                    InvType = "GBR";
                } else if (model.getInvType().equals("GR")) {
                    InvType = "GR";
                } else if (model.getInvType().equals("BR")) {
                    InvType = "BR";
                }
                String signatureImg = "";
                if (model.getSignature() != null) {
                    signatureImg = model.getSignature();
                }
                Log.d("signaturehere", signatureImg);


                new CustomVolleyRequest.Builder()
                        .with(mContext)
                        .setUrl(URL + Constants.salesInsertPHP)
                        .setKeys(Constants.salesInsertRequestKeys)
                        .setValues(new String[]{
                                model.getCusId(),
                                Comment,
                                LoginSharedPref.getRouteId(),
                                LoginSharedPref.getUsrId(),
                                model.getCreatedDateTime(),
                                jsonArray,
                                model.getSaleNumber(),
//                            model.getSubTotal().toString(),
                                String.valueOf(Double.parseDouble(model.getTotalSalesAmt().toString()) +
                                        Double.parseDouble(model.getTotalGoodReturnAmt().toString()) +
                                        Double.parseDouble(model.getTotalBadReturnAmt().toString()) -
                                        Double.parseDouble(model.getTotalDiscountAmt().toString())),
                                model.getVat().toString(),
                                //model.getTotalSalesAmt().toString(),
                                platform,
                                cseID,
                                StartEndDayProcessSharedPref.getUdpId(),
                                "Offline",//model.getMode(),
                                geoCode,
                                geoName,
                                model.getTotalSalesAmt().toString(),
                                String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", model.getTotalInvoiceAmt()),
                                model.getTotalGoodReturnAmt().toString(),
                                model.getTotalBadReturnAmt().toString(),
                                model.getTotalFreeSampleAmt().toString(),
                                model.getTotalPaidAmt().toString(),
                                //cusData.getRcs_CusType(),
                                paytype,
                                // model.getSignature(),
                                signatureImg,
                                jsonArrayQual,
                                jsonArrayAssign,
                                model.getTotalDiscountAmt().toString(),
                                //String.valueOf(Double.parseDouble(model.getSubTotal().toString())+Double.parseDouble(model.getTotalDiscountAmt().toString())),
                                String.valueOf(Double.parseDouble(model.getTotalSalesAmt().toString()) +
                                        Double.parseDouble(model.getTotalGoodReturnAmt().toString()) +
                                        Double.parseDouble(model.getTotalBadReturnAmt().toString())),
                                jsonArrayBBF,
                                model.getOrd_ID().toString(),
                                model.getPayment_type(),
                                receiptImg,
                                voidmode,
                                voidtime,
                                model.getCreditlimitkey(), model.getCreditlimitpass(), model.getKey(), model.getPass(), model.getVoidkey(), model.getVoidpass(), voidflag, voiduser, voidplatform, model.getAltinvnumber(), jsonPrintStatus, model.getFgseperate(), model.getDelivery_status(), model.getScheduledRequestNumber(), receiptImg2,
                                getString(R.string.datakey), mustSellTransId, model.getLPO_NUMBER(), jsonArrayFgDetail, jsonRetBatch, LoginSharedPref.getRotCompanyCode(), model.getOverridetype(), LoginSharedPref.getBaseCurrency(), conversionFactor,
                                model.getTransactionCurrency(), transactionAmt, InvType, jsonArrayFgValueDetail, getItemDetail(), securityDepoJson,jsonArrayRestrictedPromoDataDetail,cusData.getCsh_id(),model.getDelNoteInvoiceType(),jsonApprovalIdArray})

                        .setTag(salesInsertTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setFullResponsePrint(true)
                        .setExcludePrinting("sal_Signature,Reciept")
                        .setSupplementary(model.getpKey())
                        .start();

            } else {
                TempOpenReturnBatchTableAdapter.deleteTempTable();
                TempRestrictedReturnBatchTableAdapter.deleteTempTable();
                TempScheduledReturnBatchTableAdapter.deleteTempTableBatch();
                TempBuyBackReturnBatchTableAdapter.deleteTempTableBatch();
                SalesTransactionHeaderTableAdapter.deletetrxnhdr();
                SalesTransactionDetailTableAdapter.deletetrxndetail();
                Toast.makeText(mContext, getResources().getString(R.string.Invoice_added_successfully), Toast.LENGTH_SHORT).show();
                //  ActivityCollector.finishAll();
                //dismiss();
                ActivityCollector.finishAll();
                dismiss();

            }
        }
        else {
            Assign_list.clear();
            Assign_list = AssignmentQtyTableAdapter.getRestrictedPromotiondetails();
            if (languageManager.getLang().equals("en")) {
                if(Assign_list.size()>0)
                {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection_for_restricted_promotion),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "salesInsert");
                }
                else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection_for_coupon),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "salesInsert");
                }
            } else {
                if(Assign_list.size()>0)
                {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection_for_restricted_promotion),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "salesInsert");
                }
                else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection_for_coupon),
                            getResources().getString(R.string.Discard), getResources().getString(R.string.try_again), "salesInsertA");
                }
            }
        }

    }
    private String createSalesDetailJson(String clrId) {
        ArrayList<SalesDetailDataModel> data = InvoiceDetailTableAdapter.getSalesDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                Double lRtnPrice = 0.00,hRtnPrice = 0.00;
                obj.put("sld_itm_ID", data.get(i).getCld_itm_id());
                //obj.put("sld_HigherQty", data.get(i).getCaseQty());
                //obj.put("sld_LowerQty", data.get(i).getPieceQty());
                if(data.get(i).getSelectedHigherUom().equals("0"))
                {
                    obj.put("sld_HigherQty", "0");
                }
                else {
                    obj.put("sld_HigherQty", data.get(i).getCaseQty());
                }
                if(data.get(i).getSelectedLowerUom().equals("0"))
                {
                    obj.put("sld_LowerQty", "0");
                }
                else {
                    obj.put("sld_LowerQty", data.get(i).getPieceQty());
                }
                obj.put("sld_HigherPrice", data.get(i).getCasePrice());
                obj.put("sld_LowerPrice", data.get(i).getPiecePrice());
                obj.put("sld_HigherUOM", data.get(i).getSelectedHigherUom());
                obj.put("sld_LowerUOM", data.get(i).getSelectedLowerUom());
                obj.put("sld_ReasonID", data.get(i).getRsn_id());
                if(data.get(i).getTransactionType().equals("BR")  || data.get(i).getTransactionType().equals("GR")){
                    obj.put("sld_LineTotal", "-"+data.get(i).getLineTotal());
                }
                else {
                    obj.put("sld_LineTotal", data.get(i).getLineTotal());
                }

                obj.put("sld_TransType", data.get(i).getTransactionType());
                obj.put("sld_TotalQty", data.get(i).getOdd_TotalQty());
                obj.put("sld_VatPercent", data.get(i).getVatPercent());
                if((data.get(i).getTransactionType().equals("BR")  || data.get(i).getTransactionType().equals("GR")) && Double.parseDouble(data.get(i).getDiscount()) > 0){
                    obj.put("sld_Discount", "-"+data.get(i).getDiscount());
                }
                else {
                    obj.put("sld_Discount", data.get(i).getDiscount());
                }

                obj.put("sld_HUOMRtnAmount", data.get(i).gethUomreturnPrice());
                obj.put("sld_LUOMRtnAmount", data.get(i).getlUomreturnPrice());
                if(!(data.get(i).getlUomreturnPrice().equals(""))){
                    lRtnPrice = Double.parseDouble(data.get(i).getlUomreturnPrice());
                }
                if(!(data.get(i).gethUomreturnPrice().equals(""))){
                    hRtnPrice = Double.parseDouble(data.get(i).gethUomreturnPrice());
                }
                Double lineTotal = 0.00;
                Double discount = 0.00;


                Double Subtotalwithdisc=Double.parseDouble(data.get(i).getLineTotal())
                        -Double.parseDouble(data.get(i).getDiscount());

                Double vatamt=0.00;
                Double piecedisc=0.00;
                if(Double.parseDouble(data.get(i).getVatPercent())>0)
                {
                    vatamt=Subtotalwithdisc*Double.parseDouble(data.get(i).getVatPercent())/100;
                    if(Double.parseDouble(data.get(i).getOdd_TotalQty())>0) {
                        piecedisc = Double.parseDouble(data.get(i).getDiscount()) / Double.parseDouble(data.get(i).getOdd_TotalQty());
                    }
                    else {
                        piecedisc =0.00;
                    }

                }
                if(data.get(i).getTransactionType().equals("BR")  || data.get(i).getTransactionType().equals("GR")) {
                    obj.put("sld_VatAmount", "-"+String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f",vatamt));
                    obj.put("prd_SecurityDepositAmount",data.get(i).getPrd_SecurityDepositAmount());
                    obj.put("sld_SubTotalWD", "-"+String.valueOf(Subtotalwithdisc));
                    Double Grandtot = vatamt + Subtotalwithdisc;
                    obj.put("sld_GrandTotal", "-"+String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f",Grandtot));
                    if (piecedisc <= 0) {
                        obj.put("sld_PieceDiscount", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", piecedisc));
                    } else {
                        obj.put("sld_PieceDiscount", "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", piecedisc));
                    }
                    obj.put("ReturnAmount", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", Grandtot));

                }
                else {
                    obj.put("sld_VatAmount", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", vatamt));
                    obj.put("prd_SecurityDepositAmount",data.get(i).getPrd_SecurityDepositAmount());
                    obj.put("sld_SubTotalWD", String.valueOf(Subtotalwithdisc));
                    Double Grandtot = vatamt + Subtotalwithdisc;
                    obj.put("sld_GrandTotal", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", Grandtot));
                    obj.put("sld_PieceDiscount", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", piecedisc));
                    obj.put("ReturnAmount", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", Grandtot));

                }
                //obj.put("ReturnAmount", Double.parseDouble(data.get(i).getPieceQty())*lRtnPrice + Double.parseDouble(data.get(i).getCaseQty()) * hRtnPrice);

                if(data.get(i).getSal_id()==null || data.get(i).getSal_id().equals("")){
                    obj.put("sal_ID", "0");
                }
                else {
                    obj.put("sal_ID", data.get(i).getSal_id());
                }
                obj.put("sld_StdHigherPrice", data.get(i).getStdCasePiece());
                obj.put("sld_StdLowerPrice", data.get(i).getStdPiecePrice());
                obj.put("sld_SellingHigherPrice", data.get(i).getSellingCasePrice());
                obj.put("sld_SellingLowerPrice", data.get(i).getSellingPiecePrice());
                if(data.get(i).getTransactionType().equals("SL")  || data.get(i).getTransactionType().equals("FC") || data.get(i).getTransactionType().equals("FG")) {
                    obj.put("ReturnType", "N");
                }else {
                    obj.put("ReturnType", data.get(i).getRetType());
                }



            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }
    private String createApprovalIdDetailJson(String clrId) {

        ArrayList<SalesHeaderDataModel> data = InvoiceHeaderTableAdapter.getArrovalIdDetails(clrId);
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        if(data.size()>0) {
            for (int i = 0; i < data.size(); i++) {
                obj = new JSONObject();
                try {
                    obj.put("pch_ID", data.get(i).getPch_ID());
                    obj.put("pcr_IDGR", data.get(i).getGROp_SC_ReturnApprovalHeaderId());
                    obj.put("pcr_IDBR", data.get(i).getBROp_Sc_ReturnApprovalHeaderId());
                    obj.put("rah_IDGR", data.get(i).getGr_Res_Returnapproval_headerid());
                    obj.put("rah_IDBR", data.get(i).getBr_Res_Returnapproval_headerid());
                    obj.put("ooa_ID", data.get(i).getOoa_ID());
                    obj.put("msa_id", data.get(i).getMsa_id());
                    obj.put("rah_IDSCGR",data.get(i).getGROp_SC_ReturnApprovalHeaderId());
                    obj.put("rah_IDSCBR", data.get(i).getBROp_Sc_ReturnApprovalHeaderId());
                    obj.put("dct_ID", data.get(i).getDocumentTypeChangeApprovalID());
                    obj.put("cso_ID", data.get(i).getPaymentTermsChangeApprovalID());
                    obj.put("dah_ID", data.get(i).getPdApprovalID());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }

        return String.valueOf(jsonArray);
    }
    private String createPromotionDetailQualificationJsonSL(String clrId) {
        ArrayList<QualificationQtyDataModel> data = PromotionDetailQualificationTableAdapterSL.getQualificationDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("prd_ID", data.get(i).getItm_ID());
                obj.put("prm_ID", data.get(i).getPrm_ID());
                obj.put("HihgerQty", data.get(i).getCsQty());
                obj.put("LowerQty", data.get(i).getPcQty());
                obj.put("HigherUOM",data.get(i).getSelectedHigherUom());
                obj.put("LowerUOM", data.get(i).getSelectedLowerUom());
                obj.put("TotalQty", data.get(i).getTotQty());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }
    private String createPromotionDetailAssignmentJsonSL(String clrId) {
        ArrayList<AssignmentQtyDataModel> data = PromotionDetailAssignmentTableAdapterSL.getAssignmentDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("prm_ID", data.get(i).getPrm_ID());
                obj.put("prd_ID", data.get(i).getItm_ID());
                obj.put("HihgerQty", data.get(i).getCsQty());
                obj.put("LowerQty", data.get(i).getPcQty());
                obj.put("HigherUOM",data.get(i).getHuomid());
                obj.put("LowerUOM", data.get(i).getLuomid());
                obj.put("TotalQty", data.get(i).getTotQty());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return String.valueOf(jsonArray);
    }
    private String createReturnFreeDetailJson(String clrId) {
        ArrayList<ReturnFreeDetailsDataModel> data = ReturnFreeDetailsTableAdapter.getDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("prm_ID", data.get(i).getPrm_ID());
                obj.put("sld_itm_ID", data.get(i).getItm_ID());
                obj.put("sal_ID", data.get(i).getSal_ID());
                obj.put("spa_ReturnHQty", data.get(i).getH_uom_qty());
                obj.put("spa_ReturnLQty", data.get(i).getL_uom_qty());
                obj.put("spa_ReturnHUOM",data.get(i).getH_uom_id());
                obj.put("spa_ReturnLUOM", data.get(i).getL_uom_id());

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return String.valueOf(jsonArray);
    }
    private String createPrintingStatusJson(String clrId,String cseId) {
        ArrayList<SalesHeaderDataModel> data = InvoicePrintingStatusTableAdapter.getPrintStatusDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("cse_ID", cseId);
                obj.put("udp_ID", StartEndDayProcessSharedPref.getUdpId());
                obj.put("inv_ID", data.get(i).getSalId());
                obj.put("inv_Number", data.get(i).getSaleNumber());
                obj.put("original_duplicateStatus", data.get(i).getOrgDupStatus());
                obj.put("CreatedDateTime",data.get(i).getCreatedDateTime());
                obj.put("PrinterName",data.get(i).getPrinterName());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }
    private String createPromotionDetailFGJsonSL(String clrId) {
        ArrayList<AssignmentQtyDataModel> data = PromotionDetailAssignmentTableAdapterSL.getFGDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("spi_prm_ID", data.get(i).getPrm_ID());
                obj.put("spi_QualificationItems", data.get(i).getQualitems());
                obj.put("spi_PromotionalItems", data.get(i).getAssignitems());
                obj.put("spi_SlabRangeFrom", data.get(i).getSlabfrom());
                obj.put("spi_SlabRangeTo",data.get(i).getSlabto());
                obj.put("spi_QualifiedQty", data.get(i).getTotqualqty());
                obj.put("spi_PromotionalQty", data.get(i).getTotassignqty());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }
    private String createFGValueJsonSL(String clrId) {
        ArrayList<FGValueDataModel> data = FGValueTableAdapter.getAllAssignDetailsByid(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("sfp_prm_ID", data.get(i).getPrm_ID());
                obj.put("sfp_cus_ID", data.get(i).getCus_ID());
                //obj.put("sfp_sal_ID", data.get(i).getSal_ID());
                obj.put("sfp_TotalValue", data.get(i).getTotal_value());
                obj.put("sfp_RemainingValue", data.get(i).getRemaining_value());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }
    private String createRestrictedPromoJsonSL(String clrId,String cus_id,String csh_id) {
        ArrayList<AssignmentQtyDataModel> data = PromotionDetailAssignmentTableAdapterSL.getRestrictedPromotionDetails(String.valueOf(clrId),cus_id);

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                //prm_ID,rpd_csh_ID,rpd_cus_ID,Value
                obj.put("prm_ID", data.get(i).getPrm_ID());
                obj.put("rpd_csh_ID", csh_id);
                obj.put("rpd_cus_ID", cus_id);
                obj.put("Value", data.get(i).getTotQty());

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return String.valueOf(jsonArray);
    }
    private String createOpenRetnBatchDetailJson(String salNumber) {
        ArrayList<BatchArrayList> data = ReturnBatchDataTableAdapter.getAllBatchOpenDataNotUpload(salNumber);


        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            if (Double.parseDouble(data.get(i).getBatchQty()) > 0) {
                obj = new JSONObject();
                try {
                    DateTimeModel model2 = new DateTimeModel();
                    model2.setValue(data.get(i).getBatch_Date());
                    model2.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
                    model2.setToFormat(DateTimeModel.YYYYMMDD);
                    String date = DateTimeUtils.parseTwoDateFormats(model2);
                    obj.put("dnsNumber", data.get(i).getBatch_Code());
                    obj.put("itmID", data.get(i).getItemId());
                    obj.put("ExpDate", date);
                    obj.put("baseUOM", data.get(i).getBatch_Uom());
                    obj.put("OrdQty", data.get(i).getBatchQty());
                    obj.put("AdjQty", "0");
                    obj.put("LIQty", "0");
                    if(!(data.get(i).getSlbSalId().equals("0")) && (data.get(i).getRetType().equals("RE") || data.get(i).getRetType().equals("SC"))) {
                        obj.put("slb_id", data.get(i).getSalId());
                    }else {
                        obj.put("slb_id", "0");
                    }
                    obj.put("slb_sal_ID", data.get(i).getSlbSalId());
                    obj.put("TransType", data.get(i).getTransType());
                    obj.put("ReturnType", data.get(i).getRetType());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }

        return String.valueOf(jsonArray);

    }
    private String createSalesBatchDetailJson(String headId) {
        ArrayList<BatchArrayList> data = InvoiceBatchTableAdapter.getAllBatchUploadData(headId);
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            if (Double.parseDouble(data.get(i).getLiQty()) > 0) {
                obj = new JSONObject();
                try {
                    DateTimeModel model2 = new DateTimeModel();
                    model2.setValue(data.get(i).getBatch_Date());
                    model2.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
                    model2.setToFormat(DateTimeModel.YYYYMMDD);
                    String date = DateTimeUtils.parseTwoDateFormats(model2);
                    obj.put("dnsNumber", data.get(i).getBatch_Code());
                    obj.put("itmID", data.get(i).getItemId());
                    obj.put("ExpDate", date);
                    obj.put("baseUOM", data.get(i).getBatch_Uom());
                    obj.put("OrdQty", data.get(i).getLiQty());
                    obj.put("AdjQty", "0");
                    obj.put("LIQty", "0");
                    obj.put("slb_id", "0");
                    obj.put("slb_sal_ID", "0");
                    obj.put("TransType", data.get(i).getTransType());
                    obj.put("ReturnType", "N");
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }

        return String.valueOf(jsonArray);

    }
    private String getItemDetail() {
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        ArrayList<CustomerCouponDatamodel> dataItemDetail = new ArrayList<>();
        dataItemDetail = ReturnEmptyBottleApprovalTableAdapter.getItemDetails();
        for (int i = 0; i < dataItemDetail.size(); i++) {
            if (!dataItemDetail.get(i).getQty().equals("0")) {
                obj = new JSONObject();
                try {
                    obj.put("itmID", dataItemDetail.get(i).getPrd_ID());
                    obj.put("Qty", dataItemDetail.get(i).getQty());
                    obj.put("prd_SecurityDepositAmount", dataItemDetail.get(i).getPrd_SecurityDepositAmount());
                    obj.put("inv_ID", dataItemDetail.get(i).getCes_Inv_ID());
                    //   obj.put("inv_InvoiceID", dataItemDetail.get(i).getInv_InvoiceID());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }
        Loggable.d("CouponReturnXML : ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);



    }

    private String getSecurityDeposit() {
        ArrayList<SalesDetailDataModel> itemList = new ArrayList<>();

        itemList.addAll(SalesTransactionDetailTableAdapter.getSecuritDepositSaleItems());
        JSONArray jsonArray = new JSONArray();
        for (SalesDetailDataModel model : itemList) {
            JSONObject obj = new JSONObject();
            try {
                double qty = Double.parseDouble(model.getH_uom_qty())-Double.parseDouble(model.getRetQty());
                obj.put("csd_cpm_ID", model.getCld_clr_id());
                obj.put("csd_prd_ID", model.getCld_itm_id());
                obj.put("csd_Qty", Double.parseDouble(model.getH_uom_qty())-Double.parseDouble(model.getRetQty()));
                obj.put("csd_prd_SecurityDeposit", model.getItemPrice());
                obj.put("csd_LineTotal", qty*Double.parseDouble(model.getItemPrice()));
                if(payment_type.equals("CR")) {
                    obj.put("csd_UnPaid", "Y");
                }
                else {
                    obj.put("csd_UnPaid", "Y");

                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", jsonArray.toString());
        return jsonArray.toString();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    private boolean getOrderDeliveryQtychange(String salID) {

        recent_list.clear();
        recent_list = RecentOrderDeliveryDetailTableAdapter.getRecentSalesItemsAllitem(salID);

        for (int i = 0; i < recent_list.size(); i++) {
            for (int j = 0; j < item_list.size(); j++) {
                if (item_list.get(j).getCld_itm_id().equals(recent_list.get(i).getCld_itm_id())) {
                    String hupc = RouteItemsSelUOMTableAdapter.getUPC(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getH_uom_id());
                    String lupc = RouteItemsSelUOMTableAdapter.getUPC(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getL_uom_id());
                    String csqty = recent_list.get(i).getCaseQty();
                    String pcqty = recent_list.get(i).getPieceQty();
                    if(recent_list.get(i).getWeighingItem().equals("Y")) {

                        double total = Double.parseDouble(hupc) * Double.parseDouble(csqty) + Double.parseDouble(lupc) * Double.parseDouble(pcqty);
                        String newcsqty = item_list.get(j).getH_uom_qty();
                        String newpcqty = item_list.get(j).getL_uom_qty();
                        String newhupc = RouteItemsSelUOMTableAdapter.getUPC(item_list.get(j).getCld_itm_id(), item_list.get(j).getH_uom_id());
                        String newlupc = RouteItemsSelUOMTableAdapter.getUPC(item_list.get(j).getCld_itm_id(), item_list.get(j).getL_uom_id());
                        double newtotal = Double.parseDouble(newhupc) * Double.parseDouble(newcsqty) + Double.parseDouble(newlupc) * Double.parseDouble(newpcqty);

                        if (newtotal != total) {
                            return true;
                        }
                    }
                    else{
                        int total = Integer.parseInt(hupc) * Integer.parseInt(csqty) + Integer.parseInt(lupc) * Integer.parseInt(pcqty);
                        String newcsqty = item_list.get(j).getH_uom_qty();
                        String newpcqty = item_list.get(j).getL_uom_qty();
                        String newhupc = RouteItemsSelUOMTableAdapter.getUPC(item_list.get(j).getCld_itm_id(), item_list.get(j).getH_uom_id());
                        String newlupc = RouteItemsSelUOMTableAdapter.getUPC(item_list.get(j).getCld_itm_id(), item_list.get(j).getL_uom_id());
                        int newtotal = Integer.parseInt(newhupc) * Integer.parseInt(newcsqty) + Integer.parseInt(newlupc) * Integer.parseInt(newpcqty);

                        if (newtotal != total) {
                            return true;
                        }
                    }

                }
            }


        }
        if (item_list.size() != recent_list.size()) {
            return true;
        }
        return false;
    }
    private boolean getOrderDeliveryQtychange(SQLiteDatabase dbOuter, String salID) {

        recent_list.clear();
        recent_list = RecentOrderDeliveryDetailTableAdapter.getRecentSalesItemsAllitem(dbOuter, salID);

        for (int i = 0; i < recent_list.size(); i++) {
            for (int j = 0; j < item_list.size(); j++) {
                if (item_list.get(j).getCld_itm_id().equals(recent_list.get(i).getCld_itm_id())) {
                    String hupc = RouteItemsSelUOMTableAdapter.getUPC(dbOuter, recent_list.get(i).getCld_itm_id(), recent_list.get(i).getH_uom_id());
                    String lupc = RouteItemsSelUOMTableAdapter.getUPC(dbOuter, recent_list.get(i).getCld_itm_id(), recent_list.get(i).getL_uom_id());
                    String csqty = recent_list.get(i).getCaseQty();
                    String pcqty = recent_list.get(i).getPieceQty();
                    if(recent_list.get(i).getWeighingItem().equals("Y")) {

                        double total = Double.parseDouble(hupc) * Double.parseDouble(csqty) + Double.parseDouble(lupc) * Double.parseDouble(pcqty);
                        String newcsqty = item_list.get(j).getH_uom_qty();
                        String newpcqty = item_list.get(j).getL_uom_qty();
                        String newhupc = RouteItemsSelUOMTableAdapter.getUPC(dbOuter, item_list.get(j).getCld_itm_id(), item_list.get(j).getH_uom_id());
                        String newlupc = RouteItemsSelUOMTableAdapter.getUPC(dbOuter, item_list.get(j).getCld_itm_id(), item_list.get(j).getL_uom_id());
                        double newtotal = Double.parseDouble(newhupc) * Double.parseDouble(newcsqty) + Double.parseDouble(newlupc) * Double.parseDouble(newpcqty);

                        if (newtotal != total) {
                            return true;
                        }
                    }
                    else{
                        int total = Integer.parseInt(hupc) * Integer.parseInt(csqty) + Integer.parseInt(lupc) * Integer.parseInt(pcqty);
                        String newcsqty = item_list.get(j).getH_uom_qty();
                        String newpcqty = item_list.get(j).getL_uom_qty();
                        String newhupc = RouteItemsSelUOMTableAdapter.getUPC(dbOuter, item_list.get(j).getCld_itm_id(), item_list.get(j).getH_uom_id());
                        String newlupc = RouteItemsSelUOMTableAdapter.getUPC(dbOuter, item_list.get(j).getCld_itm_id(), item_list.get(j).getL_uom_id());
                        int newtotal = Integer.parseInt(newhupc) * Integer.parseInt(newcsqty) + Integer.parseInt(newlupc) * Integer.parseInt(newpcqty);

                        if (newtotal != total) {
                            return true;
                        }
                    }

                }
            }


        }
        if (item_list.size() != recent_list.size()) {
            return true;
        }
        return false;
    }

    private Bitmap decodeBase64ToBitmap(String encodedImage) {
        byte[] decodedBytes = Base64.decode(encodedImage, Base64.DEFAULT);
        return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
    }
    private void setCurrencySpinner() {
        //  ArrayList<ReasonModel> sections = CurrencyTableAdapter.getAllReason(Type);
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        currency = CustomerTableAdapter.getCurrency(customer_id);
//        for (int i = 0; i < 2; i++) {
//            SpinnerDataModel model = new SpinnerDataModel();
//            if(i==0) {
//                model.setName(LoginSharedPref.getBaseCurrency());
//                model.setId(String.valueOf(i));
//            }
//            if(i==1){
//                if(!currency.equals("")) {
//                    model.setName(currency);
//                    model.setId("1");
//                }
//            }
//            spinnerCurrencyList.add(model);
//        }
        ArrayList<CurrencyModel> currencylist = CurrencyTableAdapter.getAllCurrrency();
        spinnerCurrencyList.clear();

        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(LoginSharedPref.getBaseCurrency());
        spinnerCurrencyList.add(dataModel);
        // if(!LoginSharedPref.getBaseCurrency().equals(currency)) {
        if(!(LoginSharedPref.getBaseCurrency().equals(currency)) && cusData.getRcs_EnableMultipleCurrencySL().equals("Y")) {
            for (int i = 0; i < currencylist.size(); i++) {
                SpinnerDataModel model = new SpinnerDataModel();
//                if (i == 0) {
//                    model.setName(LoginSharedPref.getBaseCurrency());
//                    model.setId(String.valueOf(i));
//                } else {

                if (!currencylist.get(i).getCurrencyCode().equals(LoginSharedPref.getBaseCurrency())) {
                    model.setName(currencylist.get(i).getCurrencyCode());
                    model.setId(String.valueOf(i));
                } else {
                    continue;
                }

//                }
                spinnerCurrencyList.add(model);
                //}
            }
        }


        spinnerCurrency = new SpinnerAdapter(getContext(), spinnerCurrencyList);
        spCurrency.setAdapter(spinnerCurrency);
    }

    private void initValuesToValues() {
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        currency= CustomerTableAdapter.getCurrency(customer_id);
        if(LoginSharedPref.getBaseCurrency().equals(currency) && cusData.getRcs_EnableMultipleCurrencySL().equals("N")){
            tvSelectedCurrency.setVisibility(View.GONE);
            tvEqviAmt.setVisibility(View.GONE);
            tvEquvAmtText.setVisibility(View.GONE);
            tvConversionFactor.setVisibility(View.GONE);
        }
        else {
            tvSelectedCurrency.setVisibility(View.VISIBLE);
            tvEqviAmt.setVisibility(View.VISIBLE);
            tvEquvAmtText.setVisibility(View.GONE);
            tvConversionFactor.setVisibility(View.VISIBLE);
        }

        tvPaymentType.setText(paymentType);
        if(paymentType.equals("CR"))
        {
            tvPaymentType.setText(paymentType);
            etBalAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(total) ));

        }
        else
        {
            etBalAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",0.00 ));
            tvPaymentType.setText(getString(R.string.CASH)+paymentType);
        }
        if ((cusData.getRcs_CusType().equals("TC") && paymentType.equals("CR"))) {
            rlReceipt.setVisibility(View.GONE);
            rlReceipt2.setVisibility(View.GONE);
        } else {
            rlReceipt.setVisibility(View.VISIBLE);
            rlReceipt2.setVisibility(View.VISIBLE);
        }

        if (cusData.getRcs_CusType().equals("TC") && paymentType.equals("CR")) {
            if (Double.parseDouble(total) < 0) {
                amount.setEnabled(false);
                etAmount.setEnabled(false);
            }
            amount.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
            tvCustomer.setText(getResources().getString(R.string.TC_Customer));
        } else {
            if (cusData.getRcs_CusType().equals("TC")) {
                tvCustomer.setText(getResources().getString(R.string.TC_Customer));
            }
            else {
                tvCustomer.setText(getResources().getString(R.string.cash_customer));
            }
            if (Double.parseDouble(total) < 0) {
                amount.setText("-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));
//            amount.setText("-0.00");
            } else {
                amount.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));
            }
        }
    }


    private String addCurrencySign(String digits) {

        int minussign = 0;
        String string = ""; // Your currency
        if (digits.toString().contains("-")) {
            digits = digits.toString().replace("-", "");
            minussign = 1;

        }


        if (digits.length() == 0) {
            string += "0.00";

        }
        // Amount length greater than 2 means we need to add a decimal point
        if (digits.length() > 2) {
            String pound = digits.substring(0, digits.length() - 2); // Pound
            // part
            String pence = digits.substring(digits.length() - 2); // Pence part
            string += pound + "." + pence;
        } else if (digits.length() == 1) {
            string += "0.0" + digits;
            Log.d("TextWatcher", "length 1 " + string);
        } else if (digits.length() == 2) {
            string += "0." + digits;
            Log.d("TextWatcher", "length 2 " + string);
        }


        if (minussign == 1) {
            string = "-" + string;
        }
        return string;
    }



    private String addCurrencySignfor3decimalplaces(String digits) {

        int minussign = 0;
        String string = ""; // Your currency
        if (digits.toString().contains("-")) {
            digits = digits.toString().replace("-", "");
            minussign = 1;

        }


        if (digits.length() == 0) {
            string += "0.000";

        }
        // Amount length greater than 2 means we need to add a decimal point
        if (digits.length() > 3) {
            String pound = digits.substring(0, digits.length() - 3); // Pound
            // part
            String pence = digits.substring(digits.length() - 3); // Pence part
            string += pound + "." + pence;
        } else if (digits.length() == 1) {
            string += "0.00" + digits;
            Log.d("TextWatcher", "length 1 " + string);
        } else if (digits.length() == 2) {
            string += "0.0" + digits;
            Log.d("TextWatcher", "length 2 " + string);
        }
        else if (digits.length() == 3) {
            string += "0." + digits;
            Log.d("TextWatcher", "length 3 " + string);
        }


        if (minussign == 1) {
            string = "-" + string;
        }
        return string;
    }





    public void showSoftKeyboard(View view) {
        if (view.requestFocus()) {
            InputMethodManager imm = (InputMethodManager)
                    mContext.getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT);
        }
    }


    private int getInvoiceCount() {
        if (item_list_AR.size() > 0) {
            double total = 0.0;
            int count = 0;
            for (int i = 0; i < item_list_AR.size(); i++) {
                total = 0.0;
                total = Double.parseDouble(item_list_AR.get(i).getBalAmount());
                if (total != 0) {
                    count = count + 1;
                }

            }
            return count;
        } else {
            return 0;
        }
    }

    private void StartDayFunction() {
        setTotalAmt();
//        tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(total)));
//        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
//        if (cusData.getRcs_CusType().equals("TC") &&  paymentType.equals("CR")) {
//            etAmount.setEnabled(true);
//            amount.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
//
//        } else {
//            amount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(total)));
//
//            etAmount.setEnabled(false);
//        }
        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double invamt = Double.parseDouble(total);
                double entereramt =0.00;
                if(paymentType.equals("CR")) {
                    entereramt = Double.parseDouble(amount.getText().toString());
                }
                if(paymentType.equals("CR") && invamt<=entereramt && invamt>0)
                {
                    String s=String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(total));
                    showAlertDialog(getResources().getString(R.string.alert), "You have selected payment type as Credit. Please enter the amount less than "+s, getResources().getString(R.string.ok),
                            "", "exceeded", null);

                }
                else {
                    byte[] byteArray = null;
                    byte[] byteArray2 = null;
                    if (isImageSet) {
                        try {
                            // Your image processing code
                            Bitmap imageBitmap = chequeImageBitmap;
                            int maxSize = 1024; // Set your desired max size
                            ByteArrayOutputStream stream = new ByteArrayOutputStream();
                            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 70, stream);
                            byteArray = stream.toByteArray();
//                            ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                            byteArray = stream.toByteArray();
                        } catch (OutOfMemoryError e) {
                            // Release resources or perform GC to free up memory
                            System.gc(); // Request garbage collection
                            // Optionally, reduce image size or use smaller images
                        }
                    } else {
                        byteArray = null;
                    }
                    if (isImageSet2) {
                        try {
                            // Your image processing code
                            Bitmap imageBitmap2 = chequeImageBitmap2;
                            int maxSize = 1024; // Set your desired max size
                            ByteArrayOutputStream stream = new ByteArrayOutputStream();
                            imageBitmap2.compress(Bitmap.CompressFormat.JPEG, 70, stream);
                            byteArray2 = stream.toByteArray();
//                            ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                            byteArray = stream.toByteArray();
                        } catch (OutOfMemoryError e) {
                            // Release resources or perform GC to free up memory
                            System.gc(); // Request garbage collection
                            // Optionally, reduce image size or use smaller images
                        }
                    } else {
                        byteArray2 = null;
                    }
                    cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

//                double d1 = Double.parseDouble(amount.getText().toString().trim());
//                double d2 = Double.parseDouble(total);
                    if (cusData.getRcs_CusType().equals("TC") && paymentType.equals("CR")) {
//                        if(cusData.getRcs_IsSignatureInvoice().equals("Y")) {
                        try {
                            CustomerDataModel cusData = CustomerTableAdapter.getInvoiceData(customer_id);
                            if(cusData.getRcs_IsSignatureInvoice().equals("N") && cusData.getRcs_IsRemarkInvoice().equals("N") && cusData.getRCS_IsAttachmentsInvoice().equals("N") && cusData.getEnableLPONumber().equals("N"))
                            {
                                String Comment="";
                                String Amount="0.00";
                                String imgset="N";
                                String imgReceipt="";
                                String imgReceipt2="";
                                if (byteArray != null) {
                                    imgReceipt = Base64.encodeToString(byteArray, Base64.DEFAULT);
                                }
                                if (byteArray2 != null) {
                                    // Convert byteArray to Base64 String
                                    imgReceipt2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                                }

//                                receptListener.saveReceptWithoutImageAttach(customer_id,imgReceipt,imgReceipt2,total,paymentType,transaction_id,imgset);
//                                dismiss();
                                Bitmap receiptImageBitmap = null,receiptImageBitmap2 = null;
                                //String Comment="";
                                String lponum="";
                                saveDataToTablewithoutAttach();
                                Bitmap img=null;
                                if (imgReceipt!="") {
                                    receiptImageBitmap = decodeBase64ToBitmap(imgReceipt);
                                }
                                if (imgReceipt2!="") {
                                    receiptImageBitmap2 = decodeBase64ToBitmap(imgReceipt);
                                }
                                saveToDb(Comment,lponum,Amount,img, receiptImageBitmap,receiptImageBitmap2,transaction_id,customer_id,"","","");

                            }else if (cusData.getRcs_IsSignatureInvoice().equals("N") && cusData.getRcs_IsRemarkInvoice().equals("N") && cusData.getRCS_IsAttachmentsInvoice().equals("N") && cusData.getEnableLPONumber().equals("Y")) {

                                Boolean Issales=  SalesTransactionDetailTableAdapter.IsSalesdataexist();
                                if(!Issales)
                                {
                                    String Comment="";
                                    String Amount="0.00";
                                    String imgset="N";
                                    String imgReceipt="";
                                    String imgReceipt2="";
                                    if (byteArray != null) {
                                        imgReceipt = Base64.encodeToString(byteArray, Base64.DEFAULT);
                                    }
                                    if (byteArray2 != null) {
                                        // Convert byteArray to Base64 String
                                        imgReceipt2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                                    }

//                                    receptListener.saveReceptWithoutImageAttach(customer_id,imgReceipt,imgReceipt2,total,paymentType,transaction_id,imgset);
//                                    dismiss();
                                    Bitmap receiptImageBitmap = null,receiptImageBitmap2 = null;
                                    //String Comment="";
                                    String lponum="";
                                    saveDataToTablewithoutAttach();
                                    Bitmap img=null;
                                    if (imgReceipt!="") {
                                        receiptImageBitmap = decodeBase64ToBitmap(imgReceipt);
                                    }
                                    if (imgReceipt2!="") {
                                        receiptImageBitmap2 = decodeBase64ToBitmap(imgReceipt);
                                    }
                                    saveToDb(Comment,lponum,Amount,img, receiptImageBitmap,receiptImageBitmap2,transaction_id,customer_id,"","","");

                                }else {
                                    Intent intent = new Intent(getContext(), InvoiceConfirmationActivity.class);
                                    if (isImageSet) {
                                        intent.putExtra("isImageSet", "Y");
                                        if (byteArray != null) {
                                            // Convert byteArray to Base64 String
                                            String encodedImage = Base64.encodeToString(byteArray, Base64.DEFAULT);
                                            intent.putExtra("imageAsBase64", encodedImage);
                                        }
                                    } else {
                                        intent.putExtra("isImageSet", "N");
                                    }
                                    if (isImageSet2) {
                                        intent.putExtra("isImageSet2", "Y");
                                        if (byteArray2 != null) {
                                            // Convert byteArray to Base64 String
                                            String encodedImage2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                                            intent.putExtra("imageAsBase64_2", encodedImage2);
                                        }
                                    } else {
                                        intent.putExtra("isImageSet2", "N");
                                    }
                                    String amt = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(amount.getText().toString()));

                                    intent.putExtra("amount", amt);
                                    intent.putExtra("transaction_id", transaction_id);
                                    intent.putExtra("customer_id", customer_id);
                                    startActivity(intent);
                                    dismiss();
                                }
                            }
                            else {
                                Intent intent = new Intent(getContext(), InvoiceConfirmationActivity.class);
                                if (isImageSet) {
                                    intent.putExtra("isImageSet", "Y");
                                    if (byteArray != null) {
                                        // Convert byteArray to Base64 String
                                        String encodedImage = Base64.encodeToString(byteArray, Base64.DEFAULT);
                                        intent.putExtra("imageAsBase64", encodedImage);
                                    }
                                } else {
                                    intent.putExtra("isImageSet", "N");
                                }
                                if (isImageSet2) {
                                    intent.putExtra("isImageSet2", "Y");
                                    if (byteArray2 != null) {
                                        // Convert byteArray to Base64 String
                                        String encodedImage2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                                        intent.putExtra("imageAsBase64_2", encodedImage2);
                                    }
                                } else {
                                    intent.putExtra("isImageSet2", "N");
                                }
                                String amt = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(amount.getText().toString()));

                                intent.putExtra("amount", amt);
                                intent.putExtra("transaction_id", transaction_id);
                                intent.putExtra("customer_id", customer_id);
                                startActivity(intent);
                                dismiss();
                                // requireActivity().finish();
                            }
//                            InvoiceSummaryCommentDialogFragment newDialogFragment = new InvoiceSummaryCommentDialogFragment();
//                            Bundle bundle = new Bundle();
//                            String amt=String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(amount.getText().toString()));
//
//                            //bundle.putString("amount", total);
//                            bundle.putString("amount", amt);
//                            if (isImageSet) {
//                                bundle.putString("isImageSet", "Y");
//                                bundle.putByteArray("image", byteArray);
//                            } else {
//                                bundle.putString("isImageSet", "N");
//                            }
//                            newDialogFragment.setArguments(bundle);
//                            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
//                            newDialogFragment.show(transaction, "New_Dialog_Fragment");
//                            dismiss();
                        } catch (Exception ex) {
                            ex.printStackTrace();
                            Log.e("IntentCreation", "Error creating intent or starting activity: " + ex.getMessage());
                        }
//                        }
//                        else
//                        {
//                            String amt=String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(amount.getText().toString()));
//                            if(isImageSet) {
//                                //byteArray = bundle.getByteArray("image");
//                                ByteArrayInputStream imageStream = new ByteArrayInputStream(byteArray);
//                                img = BitmapFactory.decodeStream(imageStream);
//                            }
//                            else {
//                                img = null;
//                            }
//                            listener.c("", amt, null, img,"","","");
//                            dismiss();
//                        }


                    } else {
                        CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                        if (amount.getText().toString().equals("")) {
                            amount.setError(getResources().getString(R.string.enter_amount));
                        }
//                        } else if (!(Double.parseDouble(amount.getText().toString().trim()) == (Double.parseDouble(total)))) {
//                            amount.setError(getResources().getString(R.string.enter_correct_amount));
//                        }
//                        else if (Double.parseDouble(amount.getText().toString()) < 0 && (paymentType.equals("POS") || paymentType.equals("OP"))) {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.amount_less_than_zero), getResources().getString(R.string.ok),
//                                        "", "amountZero", null);
//                            }
                        if(paymentType.equals("HC")){
                            if(cusData.getINV_HCRcpt_img_Mand().equals("0")){
                                flag=1;
                            }
                            else if(cusData.getINV_HCRcpt_img_Mand().equals("1")){
                                if (!isImageSet) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_receipt), getResources().getString(R.string.ok),
                                            "", "receipt", null);
                                    flag=0;
                                }
                                else{
                                    flag=1;
                                }
                            }
                            else if(cusData.getINV_HCRcpt_img_Mand().equals("2")){
                                if (!isImageSet || !isImageSet2) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_receipt_2), getResources().getString(R.string.ok),
                                            "", "receipt", null);
                                    flag=0;
                                }
                                else
                                    flag=1;
                            }
                        }
                        else if(paymentType.equals("POS")){
                            if(cusData.getINV_POSRcpt_img_Mand().equals("0")){
                                flag=1;
                            }
                            else if(cusData.getINV_POSRcpt_img_Mand().equals("1")){
                                if (!isImageSet) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_receipt), getResources().getString(R.string.ok),
                                            "", "receipt", null);
                                    flag=0;
                                }
                                else
                                    flag=1;
                            }
                            else if(cusData.getINV_POSRcpt_img_Mand().equals("2")){
                                if (!isImageSet || !isImageSet2) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_receipt_2), getResources().getString(R.string.ok),
                                            "", "receipt", null);
                                    flag=0;
                                }
                                else
                                    flag=1;
                            }
                        }
                        else if(paymentType.equals("OP")){
                            if(cusData.getINV_OPRcpt_img_Mand().equals("0")){
                                flag=1;
                            }
                            else if(cusData.getINV_OPRcpt_img_Mand().equals("1")){
                                if (!isImageSet) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_receipt), getResources().getString(R.string.ok),
                                            "", "receipt", null);
                                    flag=0;
                                }
                                else
                                    flag=1;
                            }
                            else if(cusData.getINV_OPRcpt_img_Mand().equals("2")){
                                if (!isImageSet || !isImageSet2) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_receipt_2), getResources().getString(R.string.ok),
                                            "", "receipt", null);
                                    flag=0;
                                }
                                else
                                    flag=1;
                            }
                        }
//                        else if ((!isImageSet) && (paymentType.equals("POS") || paymentType.equals("OP"))) {
//                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_receipt), getResources().getString(R.string.ok),
//                                    "", "receipt", null);
//                        }
//                        else if ((!isImageSet2) && (paymentType.equals("POS") || paymentType.equals("OP"))) {
//                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_receipt), getResources().getString(R.string.ok),
//                                    "", "receipt", null);
//                        }
//                            if(cusData.getRcs_IsSignatureInvoice().equals("Y")) {
                        if(flag==1)
                        {
                            try {
                                CustomerDataModel cusData1= CustomerTableAdapter.getInvoiceData(customer_id);

                                if(cusData1.getRcs_IsSignatureInvoice().equals("N") && cusData1.getRcs_IsRemarkInvoice().equals("N") && cusData1.getRCS_IsAttachmentsInvoice().equals("N") && cusData1.getEnableLPONumber().equals("N"))
                                {
                                    String Comment="";
                                    String Amount="0.00";
                                    String imgset="N";
                                    String imgReceipt="";
                                    String imgReceipt2="";
                                    if (byteArray != null) {
                                        imgReceipt = Base64.encodeToString(byteArray, Base64.DEFAULT);
                                    }
                                    if (byteArray2 != null) {
                                        // Convert byteArray to Base64 String
                                        imgReceipt2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                                    }

//                                    receptListener.saveReceptWithoutImageAttach(customer_id,imgReceipt,imgReceipt2,total,paymentType,transaction_id,imgset);
//                                    dismiss();
                                    Bitmap receiptImageBitmap = null,receiptImageBitmap2 = null;
                                    //String Comment="";
                                    String lponum="";
                                    saveDataToTablewithoutAttach();
                                    Bitmap img=null;
                                    if (imgReceipt!="") {
                                        receiptImageBitmap = decodeBase64ToBitmap(imgReceipt);
                                    }
                                    if (imgReceipt2!="") {
                                        receiptImageBitmap2 = decodeBase64ToBitmap(imgReceipt);
                                    }
                                    saveToDb(Comment,lponum,Amount,img, receiptImageBitmap,receiptImageBitmap2,transaction_id,customer_id,"","","");

                                }else if (cusData1.getRcs_IsSignatureInvoice().equals("N") && cusData1.getRcs_IsRemarkInvoice().equals("N") && cusData1.getRCS_IsAttachmentsInvoice().equals("N") && cusData1.getEnableLPONumber().equals("Y")) {

                                    Boolean Issales = SalesTransactionDetailTableAdapter.IsSalesdataexist();
                                    if (!Issales) {
                                        String Comment="";
                                        String Amount="0.00";
                                        String imgset="N";
                                        String imgReceipt="";
                                        String imgReceipt2="";
                                        if (byteArray != null) {
                                            imgReceipt = Base64.encodeToString(byteArray, Base64.DEFAULT);
                                        }
                                        if (byteArray2 != null) {
                                            // Convert byteArray to Base64 String
                                            imgReceipt2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                                        }

//                                        receptListener.saveReceptWithoutImageAttach(customer_id,imgReceipt,imgReceipt2,total,paymentType,transaction_id,imgset);
//                                        dismiss();
                                        Bitmap receiptImageBitmap = null,receiptImageBitmap2 = null;
                                        //String Comment="";
                                        String lponum="";
                                        saveDataToTablewithoutAttach();
                                        Bitmap img=null;
                                        if (imgReceipt!="") {
                                            receiptImageBitmap = decodeBase64ToBitmap(imgReceipt);
                                        }
                                        if (imgReceipt2!="") {
                                            receiptImageBitmap2 = decodeBase64ToBitmap(imgReceipt);
                                        }
                                        saveToDb(Comment,lponum,Amount,img, receiptImageBitmap,receiptImageBitmap2,transaction_id,customer_id,"","","");

                                    } else {
                                        Intent intent = new Intent(getContext(), InvoiceConfirmationActivity.class);
                                        if (isImageSet) {
                                            intent.putExtra("isImageSet", "Y");
                                            if (byteArray != null) {
                                                // Convert byteArray to Base64 String
                                                String encodedImage = Base64.encodeToString(byteArray, Base64.DEFAULT);
                                                intent.putExtra("imageAsBase64", encodedImage);
                                            }
                                        } else {
                                            intent.putExtra("isImageSet", "N");
                                        }
                                        if (isImageSet2) {
                                            intent.putExtra("isImageSet2", "Y");
                                            if (byteArray2 != null) {
                                                // Convert byteArray to Base64 String
                                                String encodedImage2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                                                intent.putExtra("imageAsBase64_2", encodedImage2);
                                            }
                                        } else {
                                            intent.putExtra("isImageSet2", "N");
                                        }
                                        intent.putExtra("amount", total);
                                        intent.putExtra("transaction_id", transaction_id);
                                        intent.putExtra("customer_id", customer_id);
                                        //remove ! by Afna
                                        if(spinnerCurrencyList.get(spCurrency.getSelectedItemPosition()).getName().equals(LoginSharedPref.getBaseCurrency())) {
                                            intent.putExtra("transaction_currency", "");
                                            intent.putExtra("transaction_amt", "");
                                        }
                                        else {
                                            intent.putExtra("transaction_currency",spinnerCurrencyList.get(spCurrency.getSelectedItemPosition()).getName());
                                            intent.putExtra("transaction_amt", String.format(Locale.US, "%,." + currencyData.getDecimalPlaces() + "f", aedAmount));
                                        }
                                        startActivity(intent);
                                    }
                                }
                                else {
                                    Intent intent = new Intent(getContext(), InvoiceConfirmationActivity.class);
                                    if (isImageSet) {
                                        intent.putExtra("isImageSet", "Y");
                                        if (byteArray != null) {
                                            // Convert byteArray to Base64 String
                                            String encodedImage = Base64.encodeToString(byteArray, Base64.DEFAULT);
                                            intent.putExtra("imageAsBase64", encodedImage);
                                        }
                                    } else {
                                        intent.putExtra("isImageSet", "N");
                                    }
                                    if (isImageSet2) {
                                        intent.putExtra("isImageSet2", "Y");
                                        if (byteArray2 != null) {
                                            // Convert byteArray to Base64 String
                                            String encodedImage2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                                            intent.putExtra("imageAsBase64_2", encodedImage2);
                                        }
                                    } else {
                                        intent.putExtra("isImageSet2", "N");
                                    }
                                    intent.putExtra("amount", total);
                                    intent.putExtra("transaction_id", transaction_id);
                                    intent.putExtra("customer_id", customer_id);
                                    if(spinnerCurrencyList.get(spCurrency.getSelectedItemPosition()).getName().equals(LoginSharedPref.getBaseCurrency())) {
                                        intent.putExtra("transaction_currency", "");
                                        intent.putExtra("transaction_amt", "");
                                    }
                                    else {
                                        intent.putExtra("transaction_currency",spinnerCurrencyList.get(spCurrency.getSelectedItemPosition()).getName());
                                        intent.putExtra("transaction_amt", String.format(Locale.US, "%,." + currencyData.getDecimalPlaces() + "f", aedAmount));
                                    }
                                    startActivity(intent);

                                }
//                                InvoiceSummaryCommentDialogFragment newDialogFragment = new InvoiceSummaryCommentDialogFragment();
//                                Bundle bundle = new Bundle();
//                                bundle.putString("amount", total);
//                                if (isImageSet) {
//                                    bundle.putString("isImageSet", "Y");
//                                    bundle.putByteArray("image", byteArray);
//                                } else {
//                                    bundle.putString("isImageSet", "N");
//                                }
//                                newDialogFragment.setArguments(bundle);
//                                FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
//                                newDialogFragment.show(transaction, "New_Dialog_Fragment");
                                dismiss();
                                //  requireActivity().finish();
                            } catch (NullPointerException | IllegalArgumentException ex) {
                                ex.printStackTrace();
                                Log.e("IntentCreation", "Error creating intent or starting activity: " + ex.getMessage());
                                // Handle specific exceptions as needed
                            } catch (Exception ex) {
                                ex.printStackTrace();
                                Log.e("IntentCreation", "Unknown error: " + ex.getMessage());
                            }
//                            }
//                            else
//                            {
//                                if(isImageSet) {
//                                    //byteArray = bundle.getByteArray("image");
//                                    ByteArrayInputStream imageStream = new ByteArrayInputStream(byteArray);
//                                    img = BitmapFactory.decodeStream(imageStream);
//                                }
//                                else {
//                                    img = null;
//                                }
//                                listener.SaveDataWithoutConfirmfromCashscreen("", total, null, img,"","","");
//                                dismiss();
//                            }

                        }
                    }
                }
            }
        });

        btnCancel.setOnClickListener(v -> {
            dismiss();
        });

        amount.setOnClickListener(v -> {
            etAmount.requestFocus();
            showSoftKeyboard(etAmount);
            //amount.setVisibility(View.GONE);
            //amount.setEnabled(false);
            //etPayableAmt.setSelection(etPayableAmt.getText().length());

        });
        etAmount.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                //amount.setVisibility(View.VISIBLE);
                //etPayableAmt.setSelection(etPayableAmt.getText().length());
                //amount.setText(addCurrencySign(s.toString()));
                // Toast.makeText(getApplicationContext(),"0", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // amount.setText(addCurrencySign(s.toString()));
                if(StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
                    amount.setText(addCurrencySign(s.toString()));
                }
                else {
                    amount.setText(addCurrencySignfor3decimalplaces(s.toString()));
                }

            }

            @Override
            public void afterTextChanged(Editable s) {
                try {


                    double invamt = Double.parseDouble(total);
                    double entereramt = Double.parseDouble(amount.getText().toString());
                    etBalAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", invamt - entereramt));
                }
                catch (Exception ex)
                {

                }
            }
        });
        cvReceipt.setOnClickListener(v -> {
            ImageReceipt1="Y";
            ImageReceipt2="N";
            AskPermission();
        });
        cvReceipt2.setOnClickListener(v -> {
            if(isImageSet) {
                ImageReceipt2 = "Y";
                ImageReceipt1 = "N";
                AskPermission();
            }
            else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_receipt_1), getResources().getString(R.string.ok),
                        "", "receipt", null);
            }
        });
        ivImageReciept.setOnClickListener(v -> {
            ShowImage();

        });
        ivImageReciept2.setOnClickListener(v -> {
            ShowImage2();

        });
        ivDelete.setOnClickListener(v -> {
            ivImageReciept.setImageResource(R.drawable.addimage);
            chequeImageBitmap = null;
            isImageSet = false;
            ivImageReciept.setVisibility(View.GONE);
            ivDelete.setVisibility(View.GONE);
            cvReceipt.setVisibility(View.VISIBLE);
        });
        ivDelete2.setOnClickListener(v -> {
            ivImageReciept2.setImageResource(R.drawable.addimage);
            chequeImageBitmap2 = null;
            isImageSet2 = false;
            ivImageReciept2.setVisibility(View.GONE);
            ivDelete2.setVisibility(View.GONE);
            cvReceipt2.setVisibility(View.VISIBLE);
        });
        spCurrency.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                convertToTransactionCurrency(spinnerCurrencyList.get(spCurrency.getSelectedItemPosition()).getName());


            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

    }


    private void convertToTransactionCurrency(String currencyCode) {
        currencyData = CurrencyTableAdapter.getSingleCurrencyDetails(currencyCode);
        tvConversionFactor.setText("( " + currencyCode + " 1 = " + LoginSharedPref.getBaseCurrency() + " " +
                String.format(Locale.US, "%." + Integer.parseInt(currencyData.getDecimalPlaces()) + "f",
                        Double.parseDouble(currencyData.getConversionValue())) + " )");

// Step 1: Calculate AED
        aedAmount = Double.parseDouble(total)* Double.parseDouble(currencyData.getConversionValue());

// Step 2: Split into Dirhams and Fils
//        int dirhams = (int) aedAmount;
//        int fils = (int) Math.round((aedAmount - dirhams) * 100);

// Result
        //String result = dirhams + " Dirhams and " + fils + " Fils";
        // String finalAmount = dirhams + " " +currencyData.getLowerDeno() + " and "+ fils + " " + currencyData.getUpperDeno();
        //  tvTotalAmount.setText(finalAmount);
        tvSelectedCurrency.setText("( "+StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + currencyData.getDecimalPlaces() + "f", Double.parseDouble(total))+" )");

        tvTotalAmount.setText(String.format(Locale.US, "%,." + currencyData.getDecimalPlaces() + "f", aedAmount));
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        if (cusData.getRcs_CusType().equals("TC") &&  paymentType.equals("CR")) {
            etAmount.setEnabled(true);
            amount.setText(String.format(Locale.US, "%." + currencyData.getDecimalPlaces() + "f", 0.00));

        } else {
            amount.setText(String.format(Locale.US, "%." + currencyData.getDecimalPlaces() + "f", aedAmount));
            tvEqviAmt.setText("( "+StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + currencyData.getDecimalPlaces() + "f", Double.parseDouble(total))+" )");
            etAmount.setEnabled(false);
        }
    }
    private void setTotalAmt() {
//        tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(total)));
        tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(total)));

        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        if (cusData.getRcs_CusType().equals("TC") &&  paymentType.equals("CR")) {
            etAmount.setEnabled(true);
            amount.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));

        } else {
            amount.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(total)));

            etAmount.setEnabled(false);
        }
    }


    private void ShowImage() {
        ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
        Bundle bundle = new Bundle();
        Bitmap imageBitmap = chequeImageBitmap;
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        bundle.putByteArray("image", byteArray);
        showImageDialogFragment.setArguments(bundle);
        showImageDialogFragment.show(getActivity().getSupportFragmentManager(), "showImage");
    }
    private void ShowImage2() {
        ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
        Bundle bundle = new Bundle();
        Bitmap imageBitmap = chequeImageBitmap2;
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        bundle.putByteArray("image", byteArray);
        showImageDialogFragment.setArguments(bundle);
        showImageDialogFragment.show(getActivity().getSupportFragmentManager(), "showImage");
    }

    //image picker related function
    private void AskPermission() {
        Dexter.withContext(mContext)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            showImagePickerOptions();
                        }
                        if (report.isAnyPermissionPermanentlyDenied()) {
                            //  showSettingsDialog();
                            openSettings();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions,
                                                                   PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }

    private void showImagePickerOptions() {
        AlertDialog.Builder builder = new AlertDialog.Builder(mContext);
        builder.setTitle(getResources().getString(R.string.Choose));
        String[] options = {getResources().getString(R.string.Camera),getResources().getString(R.string.Gallery)};
        builder.setItems(options, (dialog, selection) -> {

            switch (selection) {
                case 0:
                    takeCameraImage();
                    break;
                case 1:
                    chooseImageFromGallery();
                    break;
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void takeCameraImage() {
        Dexter.withContext(mContext)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            //  fileName = System.currentTimeMillis() + ".jpg";
//                            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//                            //  takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, getCacheImagePath(fileName));
//                            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
//                                startActivityForResult(takePictureIntent, 101);
//                            }
                            dispatchTakePictureIntent();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions,
                                                                   PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }

    private void chooseImageFromGallery() {
        Dexter.withContext(mContext)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            Intent pickPhoto = new Intent(Intent.ACTION_PICK,
                                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                            startActivityForResult(pickPhoto, 102);
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions,
                                                                   PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();

    }

    private void setResultCancelled() {
        Intent intent = new Intent();
        getActivity().setResult(Activity.RESULT_CANCELED, intent);
    }

    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", mContext.getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
    }


    private void dispatchTakePictureIntent() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        // Ensure that there's a camera activity to handle the intent
        if (takePictureIntent.resolveActivity(mContext.getPackageManager()) != null) {
            // Create the File where the photo should go
            File photoFile = null;
            try {
                photoFile = createImageFile();
            } catch (IOException ex) {
                // Error occurred while creating the File
                Loggable.d("Image Capture exception:", "" + ex);
            }
            // Continue only if the File was successfully created
            if (photoFile != null) {
                Uri photoURI = FileProvider.getUriForFile(mContext,
                        BuildConfig.APPLICATION_ID + ".fileprovider",
                        photoFile);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                startActivityForResult(takePictureIntent, 101);
            }
        }
    }

    String currentPhotoPath = "";
    private File createImageFile() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        // String imageFileName = "JPEG_" + timeStamp + "_";
        String imageFileName = "JPEG_";
        File storageDir = getActivity().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );

        // Save a file: path for use with ACTION_VIEW intents
        currentPhotoPath = image.getAbsolutePath();
        return image;
    }
    public static Bitmap rotateImage(Bitmap source, float angle) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(),
                matrix, true);
    }
    public Bitmap getResizedBitmap(Bitmap image, int maxSize) {
        int width = image.getWidth();
        int height = image.getHeight();

        float bitmapRatio = (float) width / (float) height;
        if (bitmapRatio > 1) {
            width = maxSize;
            height = (int) (width / bitmapRatio);
        } else {
            height = maxSize;
            width = (int) (height * bitmapRatio);
        }
        return Bitmap.createScaledBitmap(image, width, height, true);
    }
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode != Activity.RESULT_OK) {
            return;
        }

        switch (requestCode) {
            case 101: // Camera
                processImageInBackground(true, null);
                break;

            case 102: // Gallery
                if (data != null && data.getData() != null) {
                    processImageInBackground(false, data.getData());
                }
                break;
        }
    }

    private void checkLocationPermission() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {

            if (ContextCompat.checkSelfPermission(requireContext(),
                    Manifest.permission.ACCESS_FINE_LOCATION)
                    != PackageManager.PERMISSION_GRANTED) {

                if (SingleRunTimePermissionHandler.neverAskAgainSelected(
                        requireActivity(),
                        Manifest.permission.ACCESS_FINE_LOCATION)) {

                    displayNeverAskAgainDialog("location");

                } else {
                    requestPermissions(
                            new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                            Variables.FINE_LOCATION_PERMISSION_REQUEST_CODE
                    );
                }

            } else {
                checkGPSService();
            }

        } else {
            checkGPSService();
        }
    }


    private void displayNeverAskAgainDialog(String permissionName) {

        androidx.appcompat.app.AlertDialog.Builder builder =
                new androidx.appcompat.app.AlertDialog.Builder(requireActivity());

        builder.setMessage(getResources().getString(R.string.we_need_the)
                + permissionName.toUpperCase()
                + getResources().getString(R.string.permission_please_permit_the_permission_through)
                + getResources().getString(R.string.permissionInstructions));

        builder.setCancelable(false);

        builder.setPositiveButton(getResources().getString(R.string.Permit_Manually),
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();

                        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                        Uri uri = Uri.fromParts("package",
                                requireActivity().getPackageName(), null);
                        intent.setData(uri);
                        startActivity(intent);
                    }
                });

        builder.setNegativeButton(getResources().getString(R.string.cancel), null);

        builder.show();
    }

    // TODO:: Calling this Function will update the location to db


    private void setLocationListener() {

        if (!isAdded() || getActivity() == null) {
            return;
        }
        client.getLastLocation()
                .addOnSuccessListener(requireActivity(), new OnSuccessListener<Location>() {
                    @Override
                    public void onSuccess(Location location) {
                        if (location != null) {

                            double lat = location.getLatitude();
                            double longi = location.getLongitude();

                            String msg = "New Latitude: " + lat + " New Longitude: " + longi;
                            Loggable.d(msg);

                            LocationDBModel data = new LocationDBModel();
                            data.setUsrID(LoginSharedPref.getUsrId());
                            data.setLocacuracy(String.valueOf(location.getAccuracy()));
                            data.setLatitude(String.valueOf(lat));
                            data.setLongitude(String.valueOf(longi));
                            data.setGeoCode(lat + "," + longi);

                            if (LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId()).getLatitude() == null) {
                                LocationTableAdapter.insertGeoCode(data);
                            } else {
                                LocationTableAdapter.updateGeoCode(data);
                            }

                            fetchAddress(lat, longi, String.valueOf(location.getAccuracy()));
                        }
                    }
                });
    }


    private void fetchAddress(double latitude, double longitude, String locaccuracy) {

        if (!isAdded()) return;

        String msg = "New Latitude: " + latitude + " New Longitude: " + longitude;
        Loggable.d(msg);

        Geocoder geocoder = new Geocoder(requireContext(), Locale.getDefault());
        List<Address> addresses;

        try {
            addresses = geocoder.getFromLocation(latitude, longitude, 1);

            if (addresses != null && !addresses.isEmpty()) {

                Address addr = addresses.get(0);

                String address = addr.getAddressLine(0);
                String city = addr.getLocality();
                String state = addr.getAdminArea();
                String country = addr.getCountryName();
                String postalCode = addr.getPostalCode();
                String knownName = addr.getFeatureName();
                String subLocality = addr.getSubLocality();
                String locality = addr.getLocality();

                String fullAddress = knownName + ", " + subLocality + ", " +
                        locality + ", " + city + ", " + state + ", " +
                        country + ", " + postalCode;

                Loggable.d("locationservice", "knownName : " + knownName
                        + "\n address : " + address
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

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void checkGPSService() {

        if (!isAdded()) return;

        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(requireActivity())
                .addApi(LocationServices.API)
                .addConnectionCallbacks((GoogleApiClient.ConnectionCallbacks) requireActivity())
                .addOnConnectionFailedListener((GoogleApiClient.OnConnectionFailedListener) requireActivity())
                .build();

        googleApiClient.connect();

        LocationRequest locationRequest = LocationRequest.create();
        locationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        locationRequest.setInterval(5 * 1000);
        locationRequest.setFastestInterval(2 * 1000);

        LocationSettingsRequest.Builder builder =
                new LocationSettingsRequest.Builder().addLocationRequest(locationRequest);

        builder.setAlwaysShow(true);

        PendingResult<LocationSettingsResult> result =
                LocationServices.SettingsApi.checkLocationSettings(
                        googleApiClient, builder.build());

        result.setResultCallback(new ResultCallback<LocationSettingsResult>() {
            @Override
            public void onResult(@NonNull LocationSettingsResult result) {
                if (!isAdded() || getActivity() == null) {
                    return;
                }
                final Status status = result.getStatus();

                switch (status.getStatusCode()) {

                    case LocationSettingsStatusCodes.SUCCESS:
                        setLocationListener();
                        break;

                    case LocationSettingsStatusCodes.RESOLUTION_REQUIRED:
                        try {
                            status.startResolutionForResult(requireActivity(), 1000);
                        } catch (IntentSender.SendIntentException e) {
                            e.printStackTrace();
                        }
                        break;

                    case LocationSettingsStatusCodes.SETTINGS_CHANGE_UNAVAILABLE:
                        break;
                }
            }
        });
    }

    private void processImageInBackground(boolean isCamera, Uri contentUri) {
        // Use a Toast to indicate processing started instead of a blocking loader
        // This avoids any risk of the loader getting stuck.
        try {
            Toast.makeText(mContext, "Processing Image...", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 2. Start Background Thread
        new Thread(() -> {
            Bitmap finalBitmap = null;
            try {
                Bitmap originalBitmap = null;

                if (isCamera) {
                    if (currentPhotoPath != null) {
                        File imgFile = new File(currentPhotoPath);
                        if (imgFile.exists()) {
                            // Decode
                            originalBitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());

                            // Check Orientation
                            ExifInterface ei = new ExifInterface(imgFile.getAbsolutePath());
                            int orientation = ei.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL);

                            Bitmap rotatedBitmap = originalBitmap;
                            switch (orientation) {
                                case ExifInterface.ORIENTATION_ROTATE_90:
                                    rotatedBitmap = rotateImage(originalBitmap, 90);
                                    break;
                                case ExifInterface.ORIENTATION_ROTATE_180:
                                    rotatedBitmap = rotateImage(originalBitmap, 180);
                                    break;
                                case ExifInterface.ORIENTATION_ROTATE_270:
                                    rotatedBitmap = rotateImage(originalBitmap, 270);
                                    break;
                            }

                            // Recycle if needed
                            if (originalBitmap != rotatedBitmap && originalBitmap != null) {
                                originalBitmap.recycle();
                            }
                            originalBitmap = rotatedBitmap;
                        }
                    }
                } else {
                    // Gallery
                    if (contentUri != null && mContext != null) {
                        originalBitmap = MediaStore.Images.Media.getBitmap(mContext.getContentResolver(), contentUri);
                    }
                }

                // Resize to 1024px to prevent OutOfMemory and Freezing
                if (originalBitmap != null) {
                    finalBitmap = getResizedBitmap(originalBitmap, 1024);

                    if (originalBitmap != finalBitmap) {
                        originalBitmap.recycle();
                    }
                }

            } catch (Exception | OutOfMemoryError e) {
                e.printStackTrace();
                finalBitmap = null;
            }

            // 3. Update UI
            Bitmap bitmapToSet = finalBitmap;
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {


                    // No loader to dismiss, just update the views
                    if (bitmapToSet != null) {
                        if ("Y".equals(ImageReceipt1)) {
                            ivImageReciept.setImageBitmap(bitmapToSet);
                            ivImageReciept.setVisibility(View.VISIBLE);
                            cvReceipt.setVisibility(View.GONE);
                            ivDelete.setVisibility(View.VISIBLE);
                            chequeImageBitmap = bitmapToSet;
                            isImageSet = true;
                        } else if ("Y".equals(ImageReceipt2)) {
                            ivImageReciept2.setImageBitmap(bitmapToSet);
                            ivImageReciept2.setVisibility(View.VISIBLE);
                            cvReceipt2.setVisibility(View.GONE);
                            ivDelete2.setVisibility(View.VISIBLE);
                            chequeImageBitmap2 = bitmapToSet;
                            isImageSet2 = true;
                        }
                        Toast.makeText(mContext, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(mContext, "Error processing image", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        }).start();
    }
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, String supp) {
        new CustomAlertDialogOld.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supp)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onConnected(@androidx.annotation.Nullable Bundle bundle) {

    }

    @Override
    public void onConnectionSuspended(int i) {

    }

    @Override
    public void onConnectionFailed(@androidx.annotation.NonNull ConnectionResult connectionResult) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == SelRestrictedPromoCheckTag)
        {
            if (response.contains(Constants.JSON_NO_DATA)) {
                // if (response.contains("Success")) {
                // progressBar.dismiss();
                showAlertDialog("Alert", response, "OK", "", "");

                //return;
                //showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.For_Restricted_Promotion_Internet_should_be_there), getResources().getString(R.string.ok), "", "Restricted_Promotion");

            }
            else {
                try {
                    //   progressBar.dismiss();
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SelRestrictedPromoCheckJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {

                        try
                        {
                            String promoJson = "{\"result\":" + res[0] + "}";
                            String[][] resNew = CustomVolleyRequest.returnResponse(promoJson, Constants.SelRestrictedPromoCheckJson,
                                    Constants.JSON_ARRAY_BATCH);
                            for (int j = 0; j < res.length; j++) {
                                //BatchArrayList model1 = new BatchArrayList();
                                //model1.setDspSerialId(resNew[j][9]);
                                // model1.setDspDetailId(resNew[j][1]);
                                String prm_ID_new = res[j][0].toString();
                                String Value_new = res[j][1].toString();
                                Double val_new = Double.parseDouble(Value_new);
                                Double prm_val_new = Double.parseDouble(Prm_Value);
                                //   Double prm_val_new = 0.00;
                                //   Double val_new = 0.00;


//                          if (hasDecimal(val_new)) {
//                              // decimal exists
//                          }
//                          if (!hasDecimal(val_new)) {
//                              // no decimal
//                          }
                                try {
                                    String jsonStr = values[2];
                                    String comparePrmId = prm_ID_new;   // the prm_ID you want to match

                                    JSONArray jsonArray = new JSONArray(jsonStr);

                                    String resultValue = null;

                                    for (int i = 0; i < jsonArray.length(); i++) {
                                        JSONObject obj = jsonArray.getJSONObject(i);

                                        if (comparePrmId.equals(obj.getString("prm_ID"))) {
                                            resultValue = obj.getString("Value");
                                            break;
                                        }
                                    }
                                    prm_val_new=Double.parseDouble(resultValue);

                                }
                                catch (Exception ex)
                                {

                                }

                                if (prm_val_new > val_new) {
                                    RestrictedPromtionCheckFragment creditDialog = new RestrictedPromtionCheckFragment();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("prm_ID", prm_ID_new);
                                    bundle.putString("customer_id", customer_id);
                                    bundle.putString("enter_value", String.valueOf(prm_val_new));
                                    bundle.putString("avail_value", String.valueOf(val_new));
                                    bundle.putString("Pageno","0");

                                    creditDialog.setArguments(bundle);
                                    creditDialog.show(getParentFragmentManager(), "CreditLimitAmt");
                                    return;
                                } else
                                {
                                    int isReturnApproval = ScheduledReturnTableAdapter.isPending(customer_id);
                                    if (isReturnApproval <= 0) {
//                                        if (languageManager.getLang().equals("en")) {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
//                                        } else {
//                                            showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.no), getResources().getString(R.string.yes), "proceedA");
//                                        }
                                    } else {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.There_is_pending_data_in_approval), getResources().getString(R.string.ok),
                                                "", "");
                                    }
                                }
                            }


                        }
                        catch (Exception ex)
                        {

                        }





                    }
                    else {
                        showAlertDialog("Alert", response, "OK", "", "");
                        //return;
                    }
                }catch (Exception e) {
                    e.printStackTrace();


                }
            }
        }
        if (tag == OverrideOnlineApprovalTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                showAlertDialog(getString(R.string.alert), getString(R.string.Approval_Not_Send_Successfully), getString(R.string.ok), "", "login");
                if (progressBar != null && progressBar.isShowing() ) {
                    progressBar.dismiss();
                }
            }
            else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.OverrideOnlineApprovalJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            if (progressBar != null && progressBar.isShowing() ) {
                                progressBar.dismiss();
                            }

                            CustomerCreditLimitApprovalFragmentNew creditApprovalDialog = new CustomerCreditLimitApprovalFragmentNew();
                            String OverrideType= String.valueOf(supplementary);

                            Bundle bundle = new Bundle();
                            bundle.putString("customer_id", customer_id);
                            bundle.putString("transaction_id", transaction_id);
                            bundle.putString("headerId", res[0][3]);
                            bundle.putString("OverrideType", String.valueOf(supplementary));
                            creditApprovalDialog.setArguments(bundle);
                            creditApprovalDialog.show(getParentFragmentManager(), "CreditLimitApproval");
                            return;


                        } else {
                            showAlertDialog(res[0][1], res[0][2],
                                    "OK", "", "Approval");
                        }

                    } else {
                        showAlertDialog(getResources().getString(R.string.error), getResources().getString(R.string.an_error_occured_while_sending_data_to_backend), getResources().getString(R.string.ok), "", OverrideOnlineApprovalTag);
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.OverrideOnlineApprovalPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }

            }
            if (progressBar != null && progressBar.isShowing() ) {
                progressBar.dismiss();
            }
        }
        else if(tag == salesInsertTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                TempOpenReturnBatchTableAdapter.deleteTempTable();
                TempRestrictedReturnBatchTableAdapter.deleteTempTable();
                TempScheduledReturnBatchTableAdapter.deleteTempTableBatch();
                TempBuyBackReturnBatchTableAdapter.deleteTempTableBatch();
                SalesTransactionHeaderTableAdapter.deletetrxnhdr();
                SalesTransactionDetailTableAdapter.deletetrxndetail();
                Toast.makeText(requireContext(), getResources().getString(R.string.Invoice_added_successfully), Toast.LENGTH_SHORT).show();
                ActivityCollector.finishAll();
                dismiss();


                //  showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.Sales_details_upload_failed_please_try_again), getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),Constants.salesInsertTag);

            }
            else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.salesInsertJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res[0][0].equals("0")) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        TempOpenReturnBatchTableAdapter.deleteTempTable();
                        TempRestrictedReturnBatchTableAdapter.deleteTempTable();
                        TempScheduledReturnBatchTableAdapter.deleteTempTableBatch();
                        TempBuyBackReturnBatchTableAdapter.deleteTempTableBatch();
                        SalesTransactionHeaderTableAdapter.deletetrxnhdr();
                        SalesTransactionDetailTableAdapter.deletetrxndetail();
                        Toast.makeText(requireActivity(), getResources().getString(R.string.Invoice_added_successfully), Toast.LENGTH_SHORT).show();
                        ActivityCollector.finishAll();
                        dismiss();

                        // showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.Sales_details_upload_failed_please_try_again), getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),Constants.salesInsertTag);

                    } else {
                        InvoiceHeaderTableAdapter.updateUploadStatus((int) supplementary);
                        ReturnBatchDataTableAdapter.updateUploadStatus((int) supplementary);
                        Intent intent = new Intent("endSummary");
                        intent.setPackage(requireContext().getPackageName());
                        requireContext().sendBroadcast(intent);

                        if (progressBar != null && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }

                        uploadSalesData();

                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("sales insertion php called : " + Constants.salesInsertPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.OverrideOnlineApprovalTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),Constants.OverrideOnlineApprovalTag);
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.OverrideOnlineApprovalTag);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        else if (tag == Constants.salesInsertTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),Constants.salesInsertTag);
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.salesInsertTag);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        if (tag == SelRestrictedPromoCheckTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok),"", Constants.SelRestrictedPromoCheckTag);
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.SelRestrictedPromoCheckTag);
                logFile.generateKeyValueLog("Response", errorMessage);
            }

        }
    }
}