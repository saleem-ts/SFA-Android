package com.product.sfa.KPIs.InvoicesKPI;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.SalesJobHomeListener;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageMerchandisingTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetInvRecHeader;
import static com.product.sfa.utils.volley.Constants.GetInvRecHeaderRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetInvRecHeaderTag;
import static com.product.sfa.utils.volley.Constants.GetInvoiceHeaderKPI;
import static com.product.sfa.utils.volley.Constants.GetInvoiceHeaderKPIKeys;
import static com.product.sfa.utils.volley.Constants.GetInvoiceHeaderKPITag;

public class InvoiceKPIActivity extends AppCompatActivity implements SalesJobHomeListener, CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    private ArrayList<SalesHeaderDataModel> item_list = new ArrayList<>();
    RecyclerView rvItems;
    View inventView;
    RelativeLayout rlBack;
    TextView tvAppBarTitle, tvSalesCount, tvFOCCount, tvGRCount, tvBRCount,tvNoData;
    InvoiceKPIAdapter InvoiceAdapter;
    LanguageManager languageManager;
    Boolean salesChecked = true,gdRtnChecked = true,bdRtnChecked = true,focChecked = true;
    ImageView ivSalesChecked,ivGdRtnChecked,ivBdRtnChecked,ivFocChecked;
    ProgressBar progressBar;
    String salesCount,goodReturnCount,badReturnCount,freeCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        InvoiceHeaderTableAdapter.init(this);
        CaptureImageMerchandisingTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        setContentView(R.layout.activity_invoice_kpiactivity);
        cast();
        getIntentValues();
        initValuestoviews();
        initItemsRecylerView();
        getInvoiceData();
        lisners();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void initValuestoviews() {
        tvAppBarTitle.setText(R.string.invoices);
        ivSalesChecked.setImageResource(R.drawable.selected);
        ivGdRtnChecked.setImageResource(R.drawable.selected);
        ivBdRtnChecked.setImageResource(R.drawable.selected);
        ivFocChecked.setImageResource(R.drawable.selected);

//        int salesCount = InvoiceHeaderTableAdapter.getSaleJobCount("SL");
//        int goodReturnCount = InvoiceHeaderTableAdapter.getSaleJobCount("GR");
//        int badReturnCount = InvoiceHeaderTableAdapter.getSaleJobCount("BR");
//        int freeCount = InvoiceHeaderTableAdapter.getSaleJobCount("FC");

        tvSalesCount.setText("(" +salesCount+ ")");
        tvGRCount.setText("(" +goodReturnCount+ ")");
        tvBRCount.setText("(" +badReturnCount+ ")");
        tvFOCCount.setText("(" +freeCount+ ")");
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("salesCount")) {
            salesCount = getIntent().getStringExtra("salesCount");
            goodReturnCount = getIntent().getStringExtra("goodReturnCount");
            badReturnCount = getIntent().getStringExtra("badReturnCount");
            freeCount = getIntent().getStringExtra("freeCount");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        salesCount = savedInstanceState.getString("salesCount");
        goodReturnCount = savedInstanceState.getString("goodReturnCount");
        badReturnCount = savedInstanceState.getString("badReturnCount");
        freeCount = savedInstanceState.getString("freeCount");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("salesCount", salesCount);
        outState.putString("goodReturnCount", goodReturnCount);
        outState.putString("badReturnCount", badReturnCount);
        outState.putString("freeCount", freeCount);


    }

    private void lisners() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

//        ivSalesChecked.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                if(salesChecked) {
//                    salesChecked = false;
//                    ivSalesChecked.setImageResource(R.drawable.unselected);
//                }else{
//                    salesChecked = true;
//                    ivSalesChecked.setImageResource(R.drawable.selected);
//                }
//                InvoiceAdapter.updateList(checkBoxFilter());
//            }
//
//        });
//        ivBdRtnChecked.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                if(bdRtnChecked) {
//                    bdRtnChecked = false;
//                    ivBdRtnChecked.setImageResource(R.drawable.unselected);
//                }else{
//                    bdRtnChecked = true;
//                    ivBdRtnChecked.setImageResource(R.drawable.selected);
//                }
//                InvoiceAdapter.updateList(checkBoxFilter());
//            }
//
//        });
//        ivGdRtnChecked.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                if(gdRtnChecked) {
//                    gdRtnChecked = false;
//                    ivGdRtnChecked.setImageResource(R.drawable.unselected);
//                }else{
//                    gdRtnChecked = true;
//                    ivGdRtnChecked.setImageResource(R.drawable.selected);
//                }
//                InvoiceAdapter.updateList(checkBoxFilter());
//            }
//
//        });
//        ivFocChecked.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                if(focChecked) {
//                    focChecked = false;
//                    ivFocChecked.setImageResource(R.drawable.unselected);
//                }else{
//                    focChecked = true;
//                    ivFocChecked.setImageResource(R.drawable.selected);
//                }
//                InvoiceAdapter.updateList(checkBoxFilter());
//            }
//        });
        ivSalesChecked.setOnClickListener(v -> {

            salesChecked = !salesChecked;
            ivSalesChecked.setImageResource(salesChecked ? R.drawable.selected : R.drawable.unselected);

            ArrayList<SalesHeaderDataModel> list = checkBoxFilter();
            InvoiceAdapter.updateList(list);
            tvNoData.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
        });

        ivBdRtnChecked.setOnClickListener(v -> {

            bdRtnChecked = !bdRtnChecked;
            ivBdRtnChecked.setImageResource(bdRtnChecked ? R.drawable.selected : R.drawable.unselected);

            ArrayList<SalesHeaderDataModel> list = checkBoxFilter();
            InvoiceAdapter.updateList(list);
            tvNoData.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
        });

        ivGdRtnChecked.setOnClickListener(v -> {
            gdRtnChecked = !gdRtnChecked;
            ivGdRtnChecked.setImageResource(gdRtnChecked ? R.drawable.selected : R.drawable.unselected);
            ArrayList<SalesHeaderDataModel> list = checkBoxFilter();
            InvoiceAdapter.updateList(list);
            tvNoData.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
        });

        ivFocChecked.setOnClickListener(v -> {
            focChecked = !focChecked;
            ivFocChecked.setImageResource(focChecked ? R.drawable.selected : R.drawable.unselected);
            ArrayList<SalesHeaderDataModel> list = checkBoxFilter();
            InvoiceAdapter.updateList(list);
            tvNoData.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
        });
    }
    private ArrayList<SalesHeaderDataModel> checkBoxFilter() {

        ArrayList<SalesHeaderDataModel> filterList = new ArrayList<>();

        // ✅ All unchecked → NO DATA
        if (!salesChecked && !bdRtnChecked && !gdRtnChecked && !focChecked) {
            return filterList; // empty list
        }

        for (SalesHeaderDataModel model : item_list) {

            boolean addItem = false;
            String transType = model.getTransType();

            if (salesChecked && transType.contains("SL")) {
                addItem = true;
            }

            if (bdRtnChecked && transType.contains("BR")) {
                addItem = true;
            }

            if (gdRtnChecked && transType.contains("GR")) {
                addItem = true;
            }

            if (focChecked && transType.contains("FC")) {
                addItem = true;
            }

            if (addItem) {
                filterList.add(model);
            }
        }

        return filterList;
    }

    private void cast() {
        inventView =findViewById(R.id.rl_Order_kpi_activity_parent);
        tvAppBarTitle=inventView.findViewById(R.id.tv_activity_title);
        rlBack=inventView.findViewById(R.id.rl_back);
        tvSalesCount=inventView.findViewById(R.id.tv_no_of_Invoice_hard_cash);
        tvBRCount=inventView.findViewById(R.id.tv_no_of_Invoice_online_pay);
        tvGRCount=inventView.findViewById(R.id.tv_no_of_Invoice_pos_cash);
        tvFOCCount=inventView.findViewById(R.id.tv_no_of_Invoice_cheque);
        tvNoData=inventView.findViewById(R.id.tv_nodata_Invoice_kpi);
        ivSalesChecked = findViewById(R.id.iv_sales_checked_invoice_list);
        ivGdRtnChecked = findViewById(R.id.iv_gd_return_checked_invoice_list);
        ivBdRtnChecked = findViewById(R.id.iv_bd_return_checked_invoice_list);
        ivFocChecked = findViewById(R.id.iv_foc_checked_invoice_list);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
    }

    private void initItemsRecylerView() {
        rvItems= findViewById(R.id.rv_Invoice_kpi);
        setCustomerLayoutManager();
        InvoiceAdapter= new InvoiceKPIAdapter( this, item_list);
        rvItems.setAdapter( InvoiceAdapter);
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

    private String getWhereQuery(){
        // String qry = "'SL','GR','BR','FC'";
        String qry = "";
        if(salesChecked){
            qry = "'SL'";
        }
        if(gdRtnChecked){
            if(qry.length() == 0){
                qry = "'GR'";
            }else{
                qry = qry + ",'GR'";
            }
        }
        if(bdRtnChecked){
            if(qry.length() == 0){
                qry = "'BR'";
            }else{
                qry = qry + ",'BR'";
            }
        }
        if(focChecked){
            if(qry.length() == 0){
                qry = "'FC'";
            }else{
                qry = qry + ",'FC'";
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
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId()})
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
//        salesArrayList.addAll(InvoiceHeaderTableAdapter.getInvoiceDataKpi(getWhereQuery()));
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


    @Override
    public void deleteInvoice(int pos, String invNo) {

    }

    @Override
    public void viewPDFInvoice(int pos, String invNo, String DelNoteInvoiceType) {

    }

    @Override
    public void deleteOnlineInvoice(int pos, String invNo) {

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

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
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetInvoiceHeaderKPITag);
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