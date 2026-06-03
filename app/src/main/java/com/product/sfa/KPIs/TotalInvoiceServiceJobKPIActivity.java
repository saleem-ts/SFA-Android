package com.product.sfa.KPIs;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderServiceJobTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import java.util.ArrayList;
import java.util.Locale;

public class TotalInvoiceServiceJobKPIActivity extends AppCompatActivity {

    ArrayList<SalesHeaderDataModel> item_list = new ArrayList<>();
    RecyclerView rvItems;
    View inventView;
    RelativeLayout rlBack;
    CardView cvHardCash,cvPos,cvOP,cvCredit;
    TextView tvAppBarTitle,tvNoData,tvTotalAmount,tvTotalCount,tvCredit;
    TotalInvoiceServiceJobKpiAdapter InvoiceAdapter;
    LanguageManager languageManager;
    TextView tvHcCount,tvPosCount,tvOpCount,tvCreditCount,tvHcAmount,tvPosAmount,tvOpAmount,tvCreditAmount;
    Boolean hardCash = true,pos = true,onlinePayment = true,credit = true;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        InvoiceHeaderServiceJobTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        setContentView(R.layout.activity_total_invoice_service_job_k_p_i);
        cast();
        initValuestoviews();
        lisners();
        initItemsRecylerView();
        getInvoiceData();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }
    private void initValuestoviews() {
        tvAppBarTitle.setText(R.string.invoices);
        tvCredit.setText(R.string.Credit);

        cvHardCash.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvPos.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvOP.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvCredit.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));

        float totalAmout = InvoiceHeaderServiceJobTableAdapter.getInvoiceTotalAmount();
        tvTotalAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalAmout));

        int totalCount = InvoiceHeaderServiceJobTableAdapter.getTotalInvoiceCount();
        int HcCount = InvoiceHeaderServiceJobTableAdapter.getPaymentTypeCount("HC");
        int POSCount = InvoiceHeaderServiceJobTableAdapter.getPaymentTypeCount("POS");
        int onlinePayCount = InvoiceHeaderServiceJobTableAdapter.getPaymentTypeCount("OP");
        int creditCount = InvoiceHeaderServiceJobTableAdapter.getPaymentTypeCount("CR");

        tvTotalCount.setText(String.valueOf(totalCount));
        tvHcCount.setText(String.valueOf(HcCount));
        tvPosCount.setText(String.valueOf(POSCount));
        tvOpCount.setText(String.valueOf(onlinePayCount));
        tvCreditCount.setText(String.valueOf(creditCount));

        float HcTotalAmt = InvoiceHeaderServiceJobTableAdapter.getInvoiceTotalAmountwithType("HC");
        float POSTotalAmt = InvoiceHeaderServiceJobTableAdapter.getInvoiceTotalAmountwithType("POS");
        float onlinePayTotalAmt = InvoiceHeaderServiceJobTableAdapter.getInvoiceTotalAmountwithType("OP");
        float creditTotalAmt = InvoiceHeaderServiceJobTableAdapter.getInvoiceTotalAmountwithType("CR");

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
                getInvoiceData();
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
                getInvoiceData();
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
                getInvoiceData();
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
                getInvoiceData();
            }

        });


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

        clearData();
        ArrayList<SalesHeaderDataModel> salesArrayList = new ArrayList<>();
        salesArrayList.addAll(InvoiceHeaderServiceJobTableAdapter.getInvoicePaymentDataKpi(getWhereQuery()));

        for ( int j = 0; j < salesArrayList.size(); j++)
        {
            SalesHeaderDataModel SalesArray = new SalesHeaderDataModel();
            SalesArray.setCusCode(CustomerTableAdapter.getSingleCustomerCode(salesArrayList.get(j).getCusId()));
            if(languageManager.getLang().equals("en")){
                SalesArray.setCusName(CustomerTableAdapter.getSingleCustomerName(salesArrayList.get(j).getCusId()));}
            else {
                SalesArray.setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(salesArrayList.get(j).getCusId()));}
            SalesArray.setUsrId(salesArrayList.get(j).getUsrId());
            SalesArray.setCusId(salesArrayList.get(j).getCusId());
            SalesArray.setSaleNumber(salesArrayList.get(j).getSaleNumber());
            SalesArray.setTransactionID(salesArrayList.get(j).getTransactionID());
            SalesArray.setTransactionTime(salesArrayList.get(j).getTransactionTime());
            SalesArray.setTransactiobDate(salesArrayList.get(j).getTransactiobDate());
            SalesArray.setpKey(salesArrayList.get(j).getpKey());
            SalesArray.setTotalInvoiceAmt(salesArrayList.get(j).getTotalInvoiceAmt());
            SalesArray.setVat(salesArrayList.get(j).getVat());
            SalesArray.setSubTotal(salesArrayList.get(j).getSubTotal());
            SalesArray.setTotalSalesAmt(salesArrayList.get(j).getTotalSalesAmt());
            SalesArray.setTotalBadReturnAmt(salesArrayList.get(j).getTotalBadReturnAmt());
            SalesArray.setTotalGoodReturnAmt(salesArrayList.get(j).getTotalGoodReturnAmt());
            SalesArray.setTotalFreeSampleAmt(salesArrayList.get(j).getTotalFreeSampleAmt());
            SalesArray.setTotalSalesVatAmt(salesArrayList.get(j).getTotalSalesVatAmt());
            SalesArray.setTotalBadReturnVatAmt(salesArrayList.get(j).getTotalBadReturnVatAmt());
            SalesArray.setTotalGoodReturnVatAmt(salesArrayList.get(j).getTotalGoodReturnVatAmt());
            SalesArray.setCreatedDate(salesArrayList.get(j).getCreatedDate());
            SalesArray.setVoidFlag(salesArrayList.get(j).getVoidFlag());
            SalesArray.setUploadStatus(salesArrayList.get(j).getUploadStatus());
            SalesArray.setPayment_type(salesArrayList.get(j).getPayment_type());
            SalesArray.setPayment_typeSub(salesArrayList.get(j).getPayment_typeSub());
            SalesArray.setTotalAmoutPaid(salesArrayList.get(j).getTotalAmoutPaid());
            item_list.add(SalesArray);

        }

        InvoiceAdapter.notifyDataSetChanged();

        if(item_list.size()>0){
            tvNoData.setVisibility(View.GONE);
        }
        else {
            tvNoData.setVisibility(View.VISIBLE);
        }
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
    }

    private void initItemsRecylerView() {
        rvItems= findViewById(R.id.rv_Ar_collection_kpi);
        setCustomerLayoutManager();
        InvoiceAdapter= new TotalInvoiceServiceJobKpiAdapter( this, item_list);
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

}
