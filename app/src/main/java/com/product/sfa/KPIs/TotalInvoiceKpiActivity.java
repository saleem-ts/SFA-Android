package com.product.sfa.KPIs;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.SalesJobHomeListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.volley.Constants.GetInvoiceHeaderKPI;
import static com.product.sfa.utils.volley.Constants.GetInvoiceHeaderKPIKeys;
import static com.product.sfa.utils.volley.Constants.GetInvoiceHeaderKPITag;

public class TotalInvoiceKpiActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    ArrayList<SalesHeaderDataModel> item_list = new ArrayList<>();
    RecyclerView rvItems;
    View inventView;
    RelativeLayout rlBack;
    CardView cvHardCash,cvPos,cvOP,cvCredit;
    TextView tvAppBarTitle,tvNoData,tvTotalAmount,tvTotalCount,tvCredit;
    TotalInvoiceKpiAdapter InvoiceAdapter;
    LanguageManager languageManager;
    TextView tvHcCount,tvPosCount,tvOpCount,tvCreditCount,tvHcAmount,tvPosAmount,tvOpAmount,tvCreditAmount;
    Boolean hardCash = true,pos = true,onlinePayment = true,credit = true;
    ProgressBar progressBar;
    String TotInvoiceAmt,TotHardCashAmt,TotPOSAmt,TotOnlinePayAmt,TotCreditAmt,InvoiceHCCount,InvoiceOnlinePayCount,
            InvoicePOSCount,InvoiceCreditCount;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        InvoiceHeaderTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        setContentView(R.layout.activity_arcollection_kpi);
        getIntentValues();
        cast();
        initValuestoviews();
        lisners();
        initItemsRecylerView();
        getInvoiceData();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("TotInvoiceAmt")) {
            TotInvoiceAmt = getIntent().getStringExtra("TotInvoiceAmt");
            TotHardCashAmt = getIntent().getStringExtra("TotHardCashAmt");
            TotPOSAmt = getIntent().getStringExtra("TotPOSAmt");
            TotOnlinePayAmt = getIntent().getStringExtra("TotOnlinePayAmt");
            TotCreditAmt = getIntent().getStringExtra("TotCreditAmt");
            InvoiceHCCount = getIntent().getStringExtra("InvoiceHCCount");
            InvoiceOnlinePayCount = getIntent().getStringExtra("InvoiceOnlinePayCount");
            InvoicePOSCount = getIntent().getStringExtra("InvoicePOSCount");
            InvoiceCreditCount = getIntent().getStringExtra("InvoiceCreditCount");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }
    private void initValuestoviews() {
        tvAppBarTitle.setText(R.string.invoices);
        tvCredit.setText(R.string.Credit);

        cvHardCash.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvPos.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvOP.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvCredit.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));

//        float totalAmout = InvoiceHeaderTableAdapter.getInvoiceTotalAmount();
//        tvTotalAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalAmout));

//        int totalCount = InvoiceHeaderTableAdapter.getTotalInvoiceCount();
//        int HcCount = InvoiceHeaderTableAdapter.getPaymentTypeCount("HC");
//        int POSCount = InvoiceHeaderTableAdapter.getPaymentTypeCount("POS");
//        int onlinePayCount = InvoiceHeaderTableAdapter.getPaymentTypeCount("OP");
//        int creditCount = InvoiceHeaderTableAdapter.getPaymentTypeCount("CR");

//        tvTotalCount.setText(String.valueOf(totalCount));
//        tvHcCount.setText(String.valueOf(HcCount));
//        tvPosCount.setText(String.valueOf(POSCount));
//        tvOpCount.setText(String.valueOf(onlinePayCount));
//        tvCreditCount.setText(String.valueOf(creditCount));

//        float HcTotalAmt = InvoiceHeaderTableAdapter.getInvoiceTotalAmountwithType("HC");
//        float POSTotalAmt = InvoiceHeaderTableAdapter.getInvoiceTotalAmountwithType("POS");
//        float onlinePayTotalAmt = InvoiceHeaderTableAdapter.getInvoiceTotalAmountwithType("OP");
//        float creditTotalAmt = InvoiceHeaderTableAdapter.getInvoiceTotalAmountwithType("CR");

        float totalAmout = Float.parseFloat(TotInvoiceAmt.replace(",", "").trim());
        tvTotalAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalAmout));

        int totalCount = Integer.parseInt(InvoiceHCCount)+Integer.parseInt(InvoiceOnlinePayCount)+Integer.parseInt(InvoicePOSCount)+Integer.parseInt(InvoiceCreditCount);
        int HcCount = Integer.parseInt(InvoiceHCCount);
        int POSCount = Integer.parseInt(InvoicePOSCount);
        int onlinePayCount = Integer.parseInt(InvoiceOnlinePayCount);
        int creditCount = Integer.parseInt(InvoiceCreditCount);

        tvTotalCount.setText(String.valueOf(totalCount));
        tvHcCount.setText(String.valueOf(HcCount));
        tvPosCount.setText(String.valueOf(POSCount));
        tvOpCount.setText(String.valueOf(onlinePayCount));
        tvCreditCount.setText(String.valueOf(creditCount));



        float HcTotalAmt = Float.parseFloat(TotHardCashAmt.replace(",", "").trim());
        float POSTotalAmt = Float.parseFloat(TotPOSAmt.replace(",", "").trim());
        float onlinePayTotalAmt = Float.parseFloat(TotOnlinePayAmt.replace(",", "").trim());
        float creditTotalAmt = Float.parseFloat(TotCreditAmt.replace(",", "").trim());

        tvHcAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", HcTotalAmt));
        tvPosAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", POSTotalAmt));
        tvOpAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", onlinePayTotalAmt));
        tvCreditAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", creditTotalAmt));

    }

    private void lisners() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        cvHardCash.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(hardCash) {
                    hardCash = false;
                    cvHardCash.setBackground(getResources().getDrawable(R.drawable.background_ar));
                }else{
                    hardCash = true;
                    cvHardCash.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
                }
                InvoiceAdapter.updateList(checkBoxFilter());
            }

        });
        cvPos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(pos) {
                    pos = false;
                    cvPos.setBackground(getResources().getDrawable(R.drawable.background_ar));
                }else{
                    pos = true;
                    cvPos.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
                }
                InvoiceAdapter.updateList(checkBoxFilter());
            }

        });
        cvOP.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(onlinePayment) {
                    onlinePayment = false;
                    cvOP.setBackground(getResources().getDrawable(R.drawable.background_ar));
                }else{
                    onlinePayment = true;
                    cvOP.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
                }
                InvoiceAdapter.updateList(checkBoxFilter());
            }

        });
        cvCredit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(credit) {
                    credit = false;
                    cvCredit.setBackground(getResources().getDrawable(R.drawable.background_ar));
                }else{
                    credit = true;
                    cvCredit.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
                }
                InvoiceAdapter.updateList(checkBoxFilter());
            }

        });


    }
    private ArrayList<SalesHeaderDataModel> checkBoxFilter() {
        ArrayList<SalesHeaderDataModel> filerList = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            if (hardCash) {
                if (item_list.get(i).getPayment_type().equals("HC")) {
                    filerList.add(item_list.get(i));
                }
            }

            if (pos) {
                if (item_list.get(i).getPayment_type().equals("POS")) {
                    filerList.add(item_list.get(i));
                }
            }
            if (onlinePayment) {
                if (item_list.get(i).getPayment_type().equals("OP")) {
                    filerList.add(item_list.get(i));
                }
            }
            if (credit) {
                if (item_list.get(i).getPayment_type().equals("CR")) {
                    filerList.add(item_list.get(i));
                }
            }

        }
        return filerList;
    }
    private String getWhereQuery(){
        // String qry = "'HC','POS','OP','CR'";
        String qry = "";
        if(hardCash){
            qry = "'HC'";
        }
        if(pos){
            if(qry.length() == 0){
                qry = "'POS'";
            }else{
                qry = qry + ",'POS'";
            }
        }
        if(onlinePayment){
            if(qry.length() == 0){
                qry = "'OP'";
            }else{
                qry = qry + ",'OP'";
            }
        }
        if(credit){
            if(qry.length() == 0){
                qry = "'CR'";
            }else{
                qry = qry + ",'CR'";
            }
        }
        return qry;
    }

    private void getInvoiceData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetInvoiceHeaderKPI)
                    .setTag(GetInvoiceHeaderKPITag)
                    .setListener(this)
                    .setKeys(GetInvoiceHeaderKPIKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

//        clearData();
//        ArrayList<SalesHeaderDataModel> salesArrayList = new ArrayList<>();
//        salesArrayList.addAll(InvoiceHeaderTableAdapter.getInvoicePaymentDataKpi(getWhereQuery()));
//
//        for ( int j = 0; j < salesArrayList.size(); j++)
//        {
//            SalesHeaderDataModel SalesArray = new SalesHeaderDataModel();
//            SalesArray.setCusCode(CustomerTableAdapter.getSingleCustomerCode(salesArrayList.get(j).getCusId()));
//            if(languageManager.getLang().equals("en")){
//                SalesArray.setCusName(CustomerTableAdapter.getSingleCustomerName(salesArrayList.get(j).getCusId()));}
//            else {
//                SalesArray.setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(salesArrayList.get(j).getCusId()));}
//            SalesArray.setUsrId(salesArrayList.get(j).getUsrId());
//            SalesArray.setCusId(salesArrayList.get(j).getCusId());
//            SalesArray.setSaleNumber(salesArrayList.get(j).getSaleNumber());
//            SalesArray.setTransactionID(salesArrayList.get(j).getTransactionID());
//            SalesArray.setTransactionTime(salesArrayList.get(j).getTransactionTime());
//            SalesArray.setTransactiobDate(salesArrayList.get(j).getTransactiobDate());
//            SalesArray.setpKey(salesArrayList.get(j).getpKey());
//            SalesArray.setTotalInvoiceAmt(salesArrayList.get(j).getTotalInvoiceAmt());
//            SalesArray.setVat(salesArrayList.get(j).getVat());
//            SalesArray.setSubTotal(salesArrayList.get(j).getSubTotal());
//            SalesArray.setTotalSalesAmt(salesArrayList.get(j).getTotalSalesAmt());
//            SalesArray.setTotalBadReturnAmt(salesArrayList.get(j).getTotalBadReturnAmt());
//            SalesArray.setTotalGoodReturnAmt(salesArrayList.get(j).getTotalGoodReturnAmt());
//            SalesArray.setTotalFreeSampleAmt(salesArrayList.get(j).getTotalFreeSampleAmt());
//            SalesArray.setTotalSalesVatAmt(salesArrayList.get(j).getTotalSalesVatAmt());
//            SalesArray.setTotalBadReturnVatAmt(salesArrayList.get(j).getTotalBadReturnVatAmt());
//            SalesArray.setTotalGoodReturnVatAmt(salesArrayList.get(j).getTotalGoodReturnVatAmt());
//            SalesArray.setCreatedDate(salesArrayList.get(j).getCreatedDate());
//            SalesArray.setVoidFlag(salesArrayList.get(j).getVoidFlag());
//            SalesArray.setUploadStatus(salesArrayList.get(j).getUploadStatus());
//            SalesArray.setPayment_type(salesArrayList.get(j).getPayment_type());
//            SalesArray.setTotalAmoutPaid(salesArrayList.get(j).getTotalAmoutPaid());
//            SalesArray.setLPO_NUMBER(salesArrayList.get(j).getLPO_NUMBER());
//            item_list.add(SalesArray);
//
//        }
//
//        InvoiceAdapter.notifyDataSetChanged();
//
//        if(item_list.size()>0){
//            tvNoData.setVisibility(View.GONE);
//        }
//        else {
//            tvNoData.setVisibility(View.VISIBLE);
//        }
    }

    private void clearData() {
        item_list.clear();
        InvoiceAdapter.notifyDataSetChanged();
    }


    private void cast() {
        inventView =findViewById(R.id.rl_ar_kpi_activity_parent);
        tvAppBarTitle=inventView.findViewById(R.id.tv_activity_title);
        rlBack=inventView.findViewById(R.id.rl_back);
        tvNoData=findViewById(R.id.tv_nodata_Ar_collection_kpi);
        tvTotalAmount=findViewById(R.id.tv_total_ar_value);
        tvTotalCount=findViewById(R.id.tv_no_of_total_ar);
        tvHcCount=findViewById(R.id.tv_no_of_ar_hard_cash);
        tvPosCount=findViewById(R.id.tv_no_of_ar_pos_cash);
        tvOpCount=findViewById(R.id.tv_no_of_ar_online_pay);
        tvCreditCount=findViewById(R.id.tv_no_of_ar_cheque);
        tvHcAmount=findViewById(R.id.tv_ar_hard_cash_value);
        tvPosAmount=findViewById(R.id.tv_total_pos_cash_ar_report);
        tvOpAmount=findViewById(R.id.tv_total_online_pay_cash_ar_report);
        tvCreditAmount=findViewById(R.id.tv_ar_cheque_value);
        tvCredit=findViewById(R.id.tv_cheque_label);
        cvHardCash=findViewById(R.id.cv_hard_cash_ar_report);
        cvPos=findViewById(R.id.cv_pos);
        cvOP=findViewById(R.id.cv_online_payment);
        cvCredit=findViewById(R.id.cv_cheque);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
    }

    private void initItemsRecylerView() {
        rvItems= findViewById(R.id.rv_Ar_collection_kpi);
        setCustomerLayoutManager();
        InvoiceAdapter= new TotalInvoiceKpiAdapter( this, item_list);
        rvItems.setAdapter(InvoiceAdapter);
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetInvoiceHeaderKPITag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    InvoiceAdapter.notifyDataSetChanged();

                } else {
                    tvNoData.setVisibility(View.GONE);
                    item_list.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetInvoiceHeaderKPIJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        SalesHeaderDataModel model = new SalesHeaderDataModel();
                        model.setTransactionID(res[i][0]);
                        model.setSaleNumber(res[i][1]);
                        model.setCusName(res[i][2]);
                        model.setCusNameArabic(res[i][3]);
                        model.setCusCode(res[i][4]);
                        model.setTransactiobDate(res[i][5]);
                        model.setTransactionTime(res[i][6]);
                        model.setVoidFlag(res[i][7]);
                        model.setPayment_type(res[i][8]);
                        model.setAttachment(res[i][9]);
                        model.setPaid_Amount(res[i][10]);
                        model.setInv_Amount(res[i][11]);
                        model.setBalance(res[i][12]);
                        model.setSignature(res[i][13]);
                        model.setTransType(res[i][14]);
                        model.setDelNoteInvoiceType(res[i][15]);

                        item_list.add(model);
                    }
                    InvoiceAdapter.notifyDataSetChanged();
//                    tvCount.setText(String.valueOf(customer_list.size()));
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetInvoiceHeaderKPITag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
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
}
