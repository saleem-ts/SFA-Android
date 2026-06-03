package com.product.sfa.customer.customeroperation.customercoupon;

//import androidx.annotation.NonNull;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.actionhistory.salesjob.AHSalesJobListener;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragment;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragmentNew;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidListener;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.InventoryHeaderDataModel;
import com.product.sfa.utils.sqlite.adapter.BookCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesTempCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailCouponTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderCouponTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsAHVoidDataKeys;
import static com.product.sfa.utils.volley.Constants.InsAHVoidPHP;
import static com.product.sfa.utils.volley.Constants.InsAHVoidTag;
import static com.product.sfa.utils.volley.Constants.InsVanStockTag;
import static com.product.sfa.utils.volley.Constants.PostResReturnRequestBatchitemeditApprovalTag;
import static com.product.sfa.utils.volley.ConstantsNew.voidCouponReqKeys;
import static com.product.sfa.utils.volley.ConstantsNew.voidCouponTag;
import static com.product.sfa.utils.volley.Constants.voidSalesReqKeys;
import static com.product.sfa.utils.volley.Constants.voidSalesReqTag;

public class RedeemCouponListActivity extends AppCompact implements  CustomAlertDialog.OnAlertButtonClickListeners, AHSalesJobListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack, VoidListener {
    private String customer_id, transaction_id,payment_type;
    private RecyclerView rvRedeemCouponList;
    ImageView ivBack;
    TextView tvActivityTitle,tvRedeemCouponCount;
    RelativeLayout rl_title, relAddNew,rlBack;
    View albView;
    LanguageManager languageManager;
    ProgressBar progressBar;
    private ArrayList<SalesHeaderDataModel> invoiceList = new ArrayList<>();
    RecyclerView.LayoutManager layoutManager;
    private LogFile logFile;
    private ArrayList<CustomerCouponDatamodel> coupon_collection_list = new ArrayList<>();
    private com.product.sfa.customer.customeroperation.customercoupon.RedeemCouponListAdapter RedeemCouponAdapter;
    Animation fadeInAnimation;
    CustomerDataModel cusData;
    int indexValue;
    private ArrayList<SalesDetailDataModel> item_list = new ArrayList<>();
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    String salno="",VoidID = "";





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try{
        CustomerTableAdapter.init(this);
        SalesTransactionDetailTableAdapter.init(this);
        SalesTransactionHeaderTableAdapter.init(this);
        InvoiceHeaderTableAdapter.init(this);
        InvoiceHeaderCouponTableAdapter.init(this);
        RouteTableAdapter.init(this);
        BookCustomerDetailsTableAdapter.init(this);
        BookLeafCustomerDetailsTableAdapter.init(this);
        BookSalesCustomerDetailsTableAdapter.init(this);
        BookSalesLeafCustomerDetailsTableAdapter.init(this);
        InvoiceDetailCouponTableAdapter.init(this);
        StockBatchTableAdapter.init(this);
        StockTableAdapter.init(this);
        setContentView(R.layout.activity_redeem_coupon_list);
        getIntentValues();
        cast();
       initRedeemCouponRecyclerView();
        listeners();
        initValuesToViews();
        if (logFile == null)
            logFile = new LogFile(RedeemCouponListActivity.this);
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
        getcustomerdata();
    }
    private void getcustomerdata() {
        try{
        invoiceList.clear();
        invoiceList.addAll(InvoiceHeaderCouponTableAdapter.getAllSalesHeaderData(transaction_id));
        //tvInvoiceCount.setText(String.valueOf(invoiceList.size()));
        RedeemCouponAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent)
            );
        }

    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        payment_type = savedInstanceState.getString("payment_type");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("payment_type", payment_type);

    }

    @Override
    public void onBackPressed() {
        finish();
    }
    private void cast() {
        try {
            albView = findViewById(R.id.abl_title);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            tvRedeemCouponCount = findViewById(R.id.tv_redeem_coupon_sales_job_home);
            rvRedeemCouponList = findViewById(R.id.rv_redeem_coupon_list_home);
            relAddNew = findViewById(R.id.rl_add_new_redeem_coupon_home);
            languageManager = new LanguageManager(this);
            progressBar = new ProgressBar(this);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.Redeem_Coupons));

    }

    private void deleteSalesTable() {
        try {
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
            SalesTransactionHeaderTableAdapter.deletetrxnhdr();
            SalesTransactionDetailTableAdapter.deletetrxndetail();
            try {


//            if (InvoiceHeaderTableAdapter.isdataexist().equals("1")) {
//                String lastseq = InvoiceHeaderTableAdapter.getlastsequencenumber();
//                if (!lastseq.equals("0")) {
//                    RouteTableAdapter.UpdateInvSequencewithlatestdata(Integer.parseInt(lastseq));
//                }
//            }

//                if (InvoiceHeaderCouponTableAdapter.isdataexist().equals("1")) {
//                    String lastseq = InvoiceHeaderCouponTableAdapter.getlastsequencenumber();
//                    String InvName = InvoiceHeaderCouponTableAdapter.getlastInvoiceName();
//                    if (!lastseq.equals("0") && (InvName.contains(LoginSharedPref.getRotInvoicePrefix()))) {
//                        RouteTableAdapter.UpdateInvSequencewithlatestdata(Integer.parseInt(lastseq));
//                    }
//                //val inputString = "ORD_BRSH01_000029"
//                //val lastSixDigits = inputString.takeLast(6)
//                SalesHeaderEntry();
//            } else {
//                SalesHeaderEntry();
//            }
                if (InvoiceHeaderCouponTableAdapter.isdataexist().equals("1") || InvoiceHeaderTableAdapter.isdataexist().equals("1")) {
                    String lastseq = InvoiceHeaderCouponTableAdapter.getlastsequencenumber();
                    String lastseqInv = InvoiceHeaderTableAdapter.getlastsequencenumber();

                    String InvNameCoupon = InvoiceHeaderCouponTableAdapter.getlastInvoiceName();
                    String InvNameInvoice = InvoiceHeaderTableAdapter.getlastInvoiceName();

                    // Get the required prefix
                    String prefix = LoginSharedPref.getRotInvoicePrefix();
                    // 1. Parse Coupon Sequence ONLY if its name matches the prefix
                    int seqCoupon = 0;
                    if (InvNameCoupon != null && InvNameCoupon.contains(prefix)) {
                        try {
                            seqCoupon = Integer.parseInt(lastseq);
                        } catch (NumberFormatException e) {
                            seqCoupon = 0;
                        }
                    }
                    // 2. Parse Invoice Sequence ONLY if its name matches the prefix
                    int seqInvoice = 0;
                    if (InvNameInvoice != null && InvNameInvoice.contains(prefix)) {
                        try {
                            seqInvoice = Integer.parseInt(lastseqInv);
                        } catch (NumberFormatException e) {
                            seqInvoice = 0;
                        }
                    }
                    // 3. Take the largest of the VALID sequences
                    int maxSeq = Math.max(seqCoupon, seqInvoice);
                    // 4. Update if we found a valid sequence
                    if (maxSeq > 0) {
                        RouteTableAdapter.UpdateInvSequencewithlatestdata(maxSeq);
                    }
                    SalesHeaderEntry();
                } else {
                    SalesHeaderEntry();
                }
            } catch (Exception ex) {
                SalesHeaderEntry();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    private void SalesHeaderEntry() {
        try {
            long pKey = 0;
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
            chmodel.setTransactionID(transaction_id);
            chmodel.setCusId(customer_id);
            chmodel.setUsrId(LoginSharedPref.getUsrId());
            chmodel.setOrd_ID("0");
            //chmodel.setPayment_type("COUPON");
            chmodel.setPayment_type(payment_type);
            chmodel.setScheduledRequestNumber("0");
            chmodel.setRetType("");
            chmodel.setDelNoteInvoiceType("INV");

            pKey = SalesTransactionHeaderTableAdapter.insertNewSalesHeader(chmodel);
            String invseq = RouteTableAdapter.GetNextInvSequence();
            DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
            String date = df.format(Calendar.getInstance().getTime());
            logFile.generateHeadLineLog("Invoice sequence number creation    Time: " + date);
            logFile.generateValueLog(String.valueOf(invseq));
//        String invoiceNumber = "INV_"+ LoginSharedPref.getRouteCode()+"_"+invseq;
            String invoiceNumber = LoginSharedPref.getRotInvoicePrefix() + LoginSharedPref.getRouteCode() + "_" + invseq;

            String altinvoiceNumber = "";
            SalesTransactionHeaderTableAdapter.updateSalesNumber(pKey, invoiceNumber, altinvoiceNumber);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void listeners() {
        try{
        rlBack.setOnClickListener(view -> {
//            if(languageManager.getLang().equals("en")) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Exit", null);
//            }else {
//                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit), getResources().getString(R.string.no), getResources().getString(R.string.yes),"ExitA", null);
//            }
        });
        relAddNew.setOnClickListener(v -> {
            relAddNew.startAnimation(fadeInAnimation);
            deleteSalesTable();

            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

//            if(cusData.getRcs_CusType().contains("CS")){
//                String fieldValue = CustomerTableAdapter.getPaymentSubTypes(customer_id);
//                if(fieldValue.contains("POS")){
//                    payment_type = "POS";
//                }
//                else if(fieldValue.contains("HC")){
//                    payment_type = "HC";
//                }
//                else if(fieldValue.contains("OP")){
//                    payment_type = "OP";
//                }
//
//// Use regex to check if the fieldValue contains only one of the values
//                if (fieldValue.matches("(HC|POS|OP){1}") || fieldValue.matches("(HC-|POS-|OP-){1}"))
//                {

                    Intent intent = new Intent(RedeemCouponListActivity.this, CustomerActiveCouponActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", "HC");//payment_type
                    startActivity(intent);




//                } else {
//                    //System.out.println("Contains more than one value");
//
//                    CashTypeFragment cashTypeDialog = new CashTypeFragment();
//                    Bundle bundle = new Bundle();
//                    bundle.putString("customer_id", customer_id);
//                    bundle.putString("transaction_id", transaction_id);
//                    bundle.putString("isPage", "AddNewRedeemCoupon");
//                    cashTypeDialog.setArguments(bundle);
//                    cashTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
//
//                }
//
//
//            }
//            else if((cusData.getRcs_CusType().contains("CR") && cusData.getCashPayEnable().equals("Y")) || cusData.getRcs_CusType().contains("TC")){
//
//                CustomerTypeFragment customerTypeDialog = new CustomerTypeFragment();
//                Bundle bundle = new Bundle();
//                bundle.putString("customer_id", customer_id);
//                bundle.putString("transaction_id", transaction_id);
//                bundle.putString("isPage", "AddNewRedeemCoupon");
//                customerTypeDialog.setArguments(bundle);
//                customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
//
//            }
//            else {
//
//                Intent intent = new Intent(RedeemCouponListActivity.this, CustomerActiveCouponActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("payment_type", cusData.getRcs_CusType());
//                intent.putExtra("isPage", "AddNewRedeemCoupon");
//                startActivity(intent);
//            }



//            Intent intent = new Intent(RedeemCouponListActivity.this, CustomerActiveCouponActivity.class);
//            intent.putExtra("customer_id", customer_id);
//            intent.putExtra("transaction_id", transaction_id);
//            startActivity(intent);
            //finish();
        });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void initRedeemCouponRecyclerView() {
        try {
            setCustomerLayoutManager();
            RedeemCouponAdapter = new RedeemCouponListAdapter(this, invoiceList);
            rvRedeemCouponList.setAdapter(RedeemCouponAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void setCustomerLayoutManager() {
        rvRedeemCouponList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }


    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }
    public void callVoidPhp(int pos) {
        progressBar.setCancelable(false);
        progressBar.show();
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + ConstantsNew.voidCouponPHP)
                .setKeys(voidCouponReqKeys)
                .setValues(new String[]{
                        invoiceList.get(pos).getSaleNumber(),
                        StartEndDayProcessSharedPref.getUdpId(),
                        LoginSharedPref.getUsrId(),"Online","App",LoginSharedPref.getRotCompanyCode()
                })
                .setTag(voidCouponTag)
                .setListener(this)
                .setLogfile(true)
                .setSupplementary(pos)
                .start();

    }
    private void sendahvoidApprovalPhp(int indx) {


        salno = invoiceList.get(indx).getSaleNumber();
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + InsAHVoidPHP)
                    .setTag(InsAHVoidTag)
                    .setKeys(InsAHVoidDataKeys)
                    .setValues(new String[]{invoiceList.get(indx).getSaleNumber(),StartEndDayProcessSharedPref.getUdpId(),"CP",LoginSharedPref.getUsrId(),customer_id,LoginSharedPref.getRotCompanyCode()})
                    .setListener(this)
                    .setLogfile(true)
                    .setSupplementary(indx)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", InsAHVoidTag,"");
        }
    }


    @Override
        public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try{
            if (String.valueOf(tag).equals("Exit")) {
                finish();
            }else if (String.valueOf(tag).equals("delete")) {
                String cusEnforce = CustomerTableAdapter.getCusEnforcVoid(customer_id);

                if (cusEnforce.equals("Y")) {
                    if(LoginSharedPref.getrot_OverrideOnline().equals("Y")){
                        sendahvoidApprovalPhp(Integer.parseInt((String) supplementaryValues));
                    }else {

                        VoidDialogFragment voidDialog = new VoidDialogFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("customer_id", customer_id);
                        bundle.putString("feature_name", "Void");
                        bundle.putString("index", (String) supplementaryValues);
                        voidDialog.setArguments(bundle);
                        voidDialog.show(getSupportFragmentManager(), "Void");
                        return;
                    }
                    //return;

                } else {

                    CheckNetworkStatus status = new CheckNetworkStatus(this);
                    if (status.isConnected() != null) {
                        callVoidPhp(Integer.parseInt((String) supplementaryValues));

                    }else {
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                    }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
        }

        @Override
        public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
            if (String.valueOf(tag).equals("ExitA")) {
                finish();
            }
        }


    @Override
    public void viewPDFInvoice(int pos, String invNo, String viewPDFInvoice) {

    }

    @Override
    public void delete(int pos) {
        indexValue = pos;

        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
                getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete",String.valueOf(indexValue));
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == voidCouponTag) {
                int sup = (int) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.alert), response,
                            getResources().getString(R.string.ok), "", "", "");
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.voidCouponJson,
                                Constants.JSON_ARRAY_RESULT);

                        if (Integer.parseInt(res[0][0]) > 0) {
                            item_list.clear();
                            item_list = InvoiceDetailCouponTableAdapter.getSalesDetails(String.valueOf(invoiceList.get(sup).getpKey()));
                            for (int i = 0; i < item_list.size(); i++) {
                                int qty = 0;
                                qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                                qty = -qty;
                                StockTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);

                                ArrayList<SerialLeafArrayList> dataSerialLeaf = new ArrayList<>();
                                dataSerialLeaf = BookSalesLeafCustomerDetailsTableAdapter.getAllBatchUploadData(String.valueOf(invoiceList.get(sup).getpKey()));
                                BookLeafCustomerDetailsTableAdapter.insertAllSerialLeaf(dataSerialLeaf, transaction_id);

                                ArrayList<SerialArrayList> dataSerial = new ArrayList<>();
                                InventoryHeaderDataModel chmodel = new InventoryHeaderDataModel();

                                dataSerial = BookSalesCustomerDetailsTableAdapter.getCouponBookData(String.valueOf(invoiceList.get(sup).getpKey()));
                                for (int j = 0; j < dataSerialLeaf.size(); j++) {
                                    int bookCount = BookCustomerDetailsTableAdapter.getBookCount(dataSerialLeaf.get(j).getCbl_Cpb_ID());
                                    if (bookCount <= 0) {
                                        BookCustomerDetailsTableAdapter.insertAllSerialBook(dataSerial, transaction_id);
                                    }
                                }

                            }
                            InvoiceHeaderCouponTableAdapter.updatevoidflagAH(invoiceList.get(sup).getpKey());

                            invoiceList.get(sup).setVoidFlag("1");

                            insertVanStockPhp(sup);


                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            showAlertDialog(res[0][1], res[0][2],
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    } catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(ConstantsNew.voidCouponPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            } else if (tag == InsVanStockTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadInTag, null);
                } else {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsVanStockJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            int sup = (int) supplementary;
                            RedeemCouponAdapter.notifyItemChanged(sup);

                            getcustomerdata();
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                        }
                    }
                }
            } else if (tag == InsAHVoidTag) {
                int sup = (int) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsAHVoidTag, null);
                } else {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsAHVoidJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            //int sup = (int) supplementary;
                            //invoiceListAdapter.notifyItemChanged(sup);
//                            AHvoidApprovalFragment newDialogFragment = new AHvoidApprovalFragment();
                            AHvoidApprovalFragmentNew newDialogFragment = new AHvoidApprovalFragmentNew();
                            Bundle bundle1 = new Bundle();
                            bundle1.putString("cusId", customer_id);
                            bundle1.putString("TrnNumber", salno);
                            bundle1.putString("index", String.valueOf(sup));
                            newDialogFragment.setArguments(bundle1);
                            FragmentTransaction transaction = this.getSupportFragmentManager().beginTransaction();
                            newDialogFragment.show(transaction, "New_Dialog_Fragment");

                        } else {
                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                        }
                    }
                }

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (tag == voidCouponTag) {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }
        else if(tag == InsVanStockTag){
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }
        else if(tag == InsAHVoidTag){
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok), "", "", "");
        }
    }
    public void insertVanStockPhp(int pos) {
        progressBar.setCancelable(false);
        progressBar.show();
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.InsVanStockPHP)
                .setTag(InsVanStockTag)
                .setKeys(Constants.InsVanStockRequestKeys)
                .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getVanStockItemsJson(), LoginSharedPref.getRouteId(), getString(R.string.datakey),getVanStockBatchJson(),LoginSharedPref.getRotCompanyCode()})
                .setListener(this)
                .setLogfile(true)
                .setSupplementary(pos)
                .start();

    }
    private String getVanStockItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
//        ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
//        vanStock_list = StockTableAdapter.getAllItemsGRBR();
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

        Loggable.d("LoadInBatchJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);
    }

    @Override
    public void callVoidPhpNew(int pos, String key, String pass) {
        progressBar.setCancelable(false);
        progressBar.show();
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + ConstantsNew.voidCouponPHP)
                .setKeys(voidCouponReqKeys)
                .setValues(new String[]{
                        invoiceList.get(pos).getSaleNumber(),
                        StartEndDayProcessSharedPref.getUdpId(),
                        LoginSharedPref.getUsrId(),"Online","App",LoginSharedPref.getRotCompanyCode()
                })
                .setTag(voidCouponTag)
                .setListener(this)
                .setSupplementary(pos)
                .start();
    }

    @Override
    public void callback(String salno, String index) {
        try {
            int sup = Integer.parseInt(index);

            item_list.clear();
            item_list = InvoiceDetailCouponTableAdapter.getSalesDetails(String.valueOf(invoiceList.get(sup).getpKey()));
            for (int i = 0; i < item_list.size(); i++) {
                int qty = 0;
                qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                qty = -qty;
                StockTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);

                ArrayList<SerialLeafArrayList> dataSerialLeaf = new ArrayList<>();
                dataSerialLeaf = BookSalesLeafCustomerDetailsTableAdapter.getAllBatchUploadData(String.valueOf(invoiceList.get(sup).getpKey()));
                BookLeafCustomerDetailsTableAdapter.insertAllSerialLeaf(dataSerialLeaf, transaction_id);

                ArrayList<SerialArrayList> dataSerial = new ArrayList<>();
                InventoryHeaderDataModel chmodel = new InventoryHeaderDataModel();

                dataSerial = BookSalesCustomerDetailsTableAdapter.getCouponBookData(String.valueOf(invoiceList.get(sup).getpKey()));
                for (int j = 0; j < dataSerialLeaf.size(); j++) {
                    int bookCount = BookCustomerDetailsTableAdapter.getBookCount(dataSerialLeaf.get(j).getCbl_Cpb_ID());
                    if (bookCount <= 0) {
                        BookCustomerDetailsTableAdapter.insertAllSerialBook(dataSerial, transaction_id);
                    }
                }

            }
            InvoiceHeaderCouponTableAdapter.updatevoidflagAH(invoiceList.get(sup).getpKey());

            invoiceList.get(sup).setVoidFlag("1");

            insertVanStockPhp(sup);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
}
