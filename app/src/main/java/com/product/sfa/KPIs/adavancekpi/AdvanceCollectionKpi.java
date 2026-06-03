package com.product.sfa.KPIs.adavancekpi;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BankListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.AdvPaymentHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.volley.Constants.GetAdvPaymentKPI;
import static com.product.sfa.utils.volley.Constants.GetAdvPaymentKPIKeys;
import static com.product.sfa.utils.volley.Constants.GetAdvPaymentKPITag;
import static com.product.sfa.utils.volley.Constants.GetInvRecHeader;
import static com.product.sfa.utils.volley.Constants.GetInvRecHeaderRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetInvRecHeaderTag;

public class AdvanceCollectionKpi extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    ArrayList<AdvPaymentHeaderDataModel> ARHeaderArrayList = new ArrayList<>();
    RecyclerView rvItems;
    View inventView;
    RelativeLayout rlBack;
    CardView cvHardCash,cvPos,cvOP,cvCheque;
    TextView tvAppBarTitle,tvNoData,tvTotalAmount,tvTotalCount;
    TextView tvHcCount,tvPosCount,tvOpCount,tvChequeCount,tvHcAmount,tvPosAmount,tvOpAmount,tvChequeAmount,tvCheque;
    AdavanceCollectionKpiAdapter ARAdapter;
    LanguageManager languageManager;
    Boolean hardCash = true,pos = true,onlinePayment = true,cheque = true;
    ProgressBar progressBar;

    String[] CusName = {"Jw Marious Marquit Hotel","Jw Marious Marquit Hotel ","Jw Marious Marquit Hotel","Jw Marious Marquit Hotel","Jw Marious Marquit Hotel"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AdvancePaymentHeaderTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        BankListTableAdapter.init(this);
        setContentView(R.layout.activity_arcollection_kpi);
        cast();
        initValuestoviews();
        lisners();
        initItemsRecylerView();
        getAdvanceData();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void initValuestoviews() {
        tvAppBarTitle.setText(R.string.advance_payment);
        tvCheque.setText(R.string.Cheque);

        cvHardCash.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvPos.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvOP.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvCheque.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));

        float totalCollectedAdvance = AdvancePaymentHeaderTableAdapter.getArTotalAmount();
        float chequeTotalAdvance = AdvancePaymentHeaderTableAdapter.getArTotalChequeAmount("CH");
        float hardCashTotalAdvance = AdvancePaymentHeaderTableAdapter.getArTotalCashAmountWithType("HC");
        float posTotalAdvance = AdvancePaymentHeaderTableAdapter.getArTotalCashAmountWithType("POS");
        float onlinePayTotalAdvance = AdvancePaymentHeaderTableAdapter.getArTotalCashAmountWithType("OP");

        tvTotalAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalCollectedAdvance));
        tvChequeAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", chequeTotalAdvance));
        tvHcAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", hardCashTotalAdvance));
        tvPosAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", posTotalAdvance));
        tvOpAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", onlinePayTotalAdvance));

        int totalCountAdvance = AdvancePaymentHeaderTableAdapter.getTotalCount();
        int HcArCountAdvance = AdvancePaymentHeaderTableAdapter.getPaymentTypeCountWithType("HC");
        int POSArCountAdvance = AdvancePaymentHeaderTableAdapter.getPaymentTypeCountWithType("POS");
        int onlinePayArCountAdvance = AdvancePaymentHeaderTableAdapter.getPaymentTypeCountWithType("OP");
        int chequArCountAdvance = AdvancePaymentHeaderTableAdapter.getChequeTypeCount("CH");

        tvTotalCount.setText(String.valueOf(totalCountAdvance));
        tvHcCount.setText(String.valueOf(HcArCountAdvance));
        tvPosCount.setText(String.valueOf(POSArCountAdvance));
        tvOpCount.setText(String.valueOf(onlinePayArCountAdvance));
        tvChequeCount.setText(String.valueOf(chequArCountAdvance));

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
                ARAdapter.updateList(checkBoxFilter());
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
                ARAdapter.updateList(checkBoxFilter());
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
                ARAdapter.updateList(checkBoxFilter());
            }

        });
        cvCheque.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(cheque) {
                    cheque = false;
                    cvCheque.setBackground(getResources().getDrawable(R.drawable.background_ar));
                }else{
                    cheque = true;
                    cvCheque.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
                }
                ARAdapter.updateList(checkBoxFilter());
            }

        });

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
        tvChequeCount=findViewById(R.id.tv_no_of_ar_cheque);
        tvHcAmount=findViewById(R.id.tv_ar_hard_cash_value);
        tvPosAmount=findViewById(R.id.tv_total_pos_cash_ar_report);
        tvOpAmount=findViewById(R.id.tv_total_online_pay_cash_ar_report);
        tvChequeAmount=findViewById(R.id.tv_ar_cheque_value);
        tvCheque=findViewById(R.id.tv_cheque_label);
        cvHardCash=findViewById(R.id.cv_hard_cash_ar_report);
        cvPos=findViewById(R.id.cv_pos);
        cvOP=findViewById(R.id.cv_online_payment);
        cvCheque=findViewById(R.id.cv_cheque);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
    }



//    private void getItemData() {
//
//
//        for(int i=0;i< CusName.length;i++)
//        {
//            CustomerDataModel model = new CustomerDataModel();
//            model.setCus_Name(CusName[i]);
//            ARHeaderArrayList.add(model); //saving data into arraylist
//
//        }
//        ARAdapter.notifyDataSetChanged(); //notify to the adapater
//    }

    private void initItemsRecylerView() {
        rvItems= findViewById(R.id.rv_Ar_collection_kpi);
        setCustomerLayoutManager();
        ARAdapter= new AdavanceCollectionKpiAdapter( this, ARHeaderArrayList);
        rvItems.setAdapter( ARAdapter);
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
        if(cheque){
            if(qry.length() == 0){
                qry = "'CH'";
            }else{
                qry = qry + ",'CH'";
            }
        }
        return qry;
    }
    private ArrayList<AdvPaymentHeaderDataModel> checkBoxFilter() {
        ArrayList<AdvPaymentHeaderDataModel> filerList = new ArrayList<>();
        for (int i = 0; i < ARHeaderArrayList.size(); i++) {
            if (hardCash) {
                if (ARHeaderArrayList.get(i).getStatus().equals("HC")) {
                    filerList.add(ARHeaderArrayList.get(i));
                }
            }

            if (pos) {
                if (ARHeaderArrayList.get(i).getStatus().equals("POS")) {
                    filerList.add(ARHeaderArrayList.get(i));
                }
            }
            if (onlinePayment) {
                if (ARHeaderArrayList.get(i).getStatus().equals("OP")) {
                    filerList.add(ARHeaderArrayList.get(i));
                }
            }
            if (cheque) {
                if (ARHeaderArrayList.get(i).getStatus().equals("CH")) {
                    filerList.add(ARHeaderArrayList.get(i));
                }
            }

        }
        //       count.setText(String.valueOf(filerList.size()));
        return filerList;
    }


    private void getAdvanceData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetAdvPaymentKPI)
                    .setTag(GetAdvPaymentKPITag)
                    .setListener(this)
                    .setKeys(GetAdvPaymentKPIKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

//        clearData();
//        ArrayList<AdvPaymentHeaderDataModel> arArrayList1 = new ArrayList<>();
//        arArrayList1.addAll(AdvancePaymentHeaderTableAdapter.getAllAdvPaymentKpiData(getWhereQuery()));
//        for (int j = 0; j < arArrayList1.size(); j++) {
//            AdvPaymentHeaderDataModel arArray1 = new AdvPaymentHeaderDataModel();
//            if (languageManager.getLang().equals("en")) {
//                arArray1.setBankName(BankListTableAdapter.getSingleBankName(arArrayList1.get(j).getBankID()));
//                arArray1.setCustomerName(CustomerTableAdapter.getSingleCustomerName(arArrayList1.get(j).getCusID()));
//            } else {
//                arArray1.setBankName(BankListTableAdapter.getSingleBankNameArabic(arArrayList1.get(j).getBankID()));
//                arArray1.setCustomerName(CustomerTableAdapter.getSingleCustomerNameArabic(arArrayList1.get(j).getCusID()));
//            }
//            arArray1.setCustomerCode(CustomerTableAdapter.getSingleCustomerCode(arArrayList1.get(j).getCusID()));
//            arArray1.setCreatedDate(arArrayList1.get(j).getCreatedDate());
//            arArray1.setpKey(arArrayList1.get(j).getpKey());
//            arArray1.setCusID(arArrayList1.get(j).getCusID());
//            arArray1.setBankID(arArrayList1.get(j).getBankID());
//            arArray1.setPaymentMode(arArrayList1.get(j).getPaymentMode());
//            arArray1.setChequeNo(arArrayList1.get(j).getChequeNo());
//            arArray1.setChequeDate(arArrayList1.get(j).getChequeDate());
//            arArray1.setTotalCollectedAmount(arArrayList1.get(j).getTotalCollectedAmount());
//            arArray1.setTransactionID(arArrayList1.get(j).getTransactionID());
//            arArray1.setComment(arArrayList1.get(j).getComment());
//            arArray1.setVoidFlag(arArrayList1.get(j).getVoidFlag());
//            arArray1.setStatus(arArrayList1.get(j).getStatus());
//            arArray1.setAdvPaymentID(arArrayList1.get(j).getAdvPaymentID());
//            arArray1.setPaymentModeSub(arArrayList1.get(j).getPaymentModeSub());
//            arArray1.setDate(arArrayList1.get(j).getDate());
//            arArray1.setTime(arArrayList1.get(j).getTime());
//            ARHeaderArrayList.add(arArray1);
//
//        }
//        ARAdapter.notifyDataSetChanged();
//
//        if (ARHeaderArrayList.size() > 0) {
//            tvNoData.setVisibility(View.GONE);
//        } else {
//            tvNoData.setVisibility(View.VISIBLE);
//        }
    }

    private void clearData() {
        ARHeaderArrayList.clear();
        ARAdapter.notifyDataSetChanged();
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
            case GetAdvPaymentKPITag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    ARAdapter.notifyDataSetChanged();

                } else {
                    tvNoData.setVisibility(View.GONE);
                    ARHeaderArrayList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetAdvPaymentKPIJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        AdvPaymentHeaderDataModel model = new AdvPaymentHeaderDataModel();
                        model.setId(res[i][0]);
                        model.setTransId(res[i][1]);
                        if(languageManager.getLang().equals("en"))
                            model.setCustomerName(res[i][2]);
                        else
                            model.setCustomerName(res[i][3]);
                        model.setCustomerCode(res[i][4]);
                        model.setDate(res[i][5]);
                        model.setTime(res[i][6]);
                        model.setPaymentType(res[i][7]);
                        model.setPaymentMode(res[i][8]);
                        model.setChequeNo(res[i][9]);
                        model.setChequeDate(res[i][10]);
                        model.setCashReceiptImage(res[i][11]);
                        model.setAttachment(res[i][12]);
                        model.setSignature(res[i][13]);
                        model.setComment(res[i][14]);
                        model.setVoidFlag(res[i][15]);
                        model.setBankName(res[i][16]);
                        model.setTotalCollectedAmount(res[i][17]);
                        ARHeaderArrayList.add(model);

                    }
                    ARAdapter.notifyDataSetChanged();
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
        if (tag == GetAdvPaymentKPITag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetAdvPaymentKPITag);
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
