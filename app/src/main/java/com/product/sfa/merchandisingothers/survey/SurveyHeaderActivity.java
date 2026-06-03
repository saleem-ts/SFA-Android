package com.product.sfa.merchandisingothers.survey;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerSurveyHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerSurveyTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class SurveyHeaderActivity extends AppCompact {

    private String copPage = "customerOperation";
    private String ahPage = "ah";
    private ImageView ivBack;
    private TextView tvActivityTitle, tvCount, tvNodata;
    RecyclerView rv_survey;
    String customer_id, fromPage, transaction_id;
    SurveyHeaderAdapter surveyHeaderAdapter;
    private ArrayList<SurveyHeaderArrayList> dataModel = new ArrayList<>();
    LanguageManager languageManager;
    RelativeLayout rlBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        CustomerSurveyTableAdapter.init(this);
        CustomerSurveyHeaderTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_survey_header);
        getIntentValues();
        cast();
        initView();
        action();
        initRecyclerView();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (fromPage.equals(copPage)) {
            loadData();
        }
//        else if(fromPage.equals("ahHome")){
//            loadHistoryDataForAhHome();
//        }
            else {
            loadHistoryData();
        }
    }


    private void loadHistoryDataForAhHome() {
        ArrayList<CustomerSurveyDataModel> model = new ArrayList<>();
        model.addAll(CustomerSurveyTableAdapter.getSurveyheaderHistoryDetailsForAhHome());

        dataModel.clear();
        for (int i = 0; i < model.size(); i++) {
            SurveyHeaderArrayList list = new SurveyHeaderArrayList();
            if (languageManager.getLang().equals("en")) {
                list.setSrm_name(CustomerSurveyTableAdapter.getSingleSurveyName(model.get(i).getSrm_ID()));
            } else {
                list.setSrm_name(CustomerSurveyTableAdapter.getSingleSurveyNameArabic(model.get(i).getSrm_ID()));
            }
            list.setSrmID(model.get(i).getSrm_ID());
            list.setIsDone("N");
            list.setDate(model.get(i).getCreateDate());
            list.setTime(model.get(i).getCreateDate());
            list.setTransaction_id(transaction_id);
            list.setCustomer_id(model.get(i).getCus_ID());
            dataModel.add(list);
        }
        tvCount.setText(String.valueOf(dataModel.size()));
        if (dataModel.size() == 0) {
            tvNodata.setVisibility(View.VISIBLE);
        } else {
            tvNodata.setVisibility(View.GONE);
        }
        surveyHeaderAdapter.notifyDataSetChanged();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            fromPage = getIntent().getStringExtra("fromPage");
            transaction_id = getIntent().getStringExtra("transaction_id");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        fromPage = savedInstanceState.getString("fromPage");
        transaction_id = savedInstanceState.getString("transaction_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("fromPage", fromPage);
        outState.putString("transaction_id", transaction_id);
    }

    private void cast() {
        View ablView = findViewById(R.id.abl_survey_header);
        ivBack = ablView.findViewById(R.id.iv_back);
        rlBack = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        tvCount = findViewById(R.id.tv_survey_header_count);
        rv_survey = findViewById(R.id.rv_survey_header);
        tvNodata = findViewById(R.id.tv_survey_header_nodata);
        languageManager = new LanguageManager(this);

    }


    private void initView() {
        if (fromPage.equals(copPage)) {
            tvActivityTitle.setText(getString(R.string.Survey));
        } else {
            tvActivityTitle.setText(getString(R.string.AH_Survey));
        }


    }

    private void initRecyclerView() {
        LinearLayoutManager linearLayoutManager;
        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                false);
        rv_survey.setLayoutManager(linearLayoutManager);
        surveyHeaderAdapter = new SurveyHeaderAdapter(SurveyHeaderActivity.this, dataModel, fromPage);
        rv_survey.setAdapter(surveyHeaderAdapter);
    }

    private void action() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
//        tvActivityTitle.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                finish();
//            }
//        });
    }


    private void loadData() {
        ArrayList<CustomerSurveyDataModel> model = new ArrayList<>();
        model.addAll(CustomerSurveyTableAdapter.getSurveyheaderDetails(customer_id));

        dataModel.clear();
        for (int i = 0; i < model.size(); i++) {
            SurveyHeaderArrayList list = new SurveyHeaderArrayList();
            list.setSrmID(model.get(i).getSrm_ID());
            Log.d("Srm_ID",model.get(i).getSrm_ID());
            list.setCrs_MandColumns(model.get(i).getCrs_MandColumns());
            list.setTransaction_id(transaction_id);
            list.setCustomer_id(customer_id);
            if(languageManager.getLang().equals("en")){
            list.setSrm_name(model.get(i).getSrm_Name());}
           else{
                list.setSrm_name(model.get(i).getSrm_Name_arabic());
            }

            ArrayList<CustomerSurveyHeaderDataModel> model1 = new ArrayList<>();
            model1.addAll(CustomerSurveyHeaderTableAdapter.getSurveyHeaderIsDone(transaction_id, model.get(i).getSrm_ID()));
            if (model1.size() != 0) {
                list.setIsDone("Y");
                list.setDate(model1.get(0).getCreated_date());
                list.setTime(model1.get(0).getCreated_date());
                list.setSurveyNumber(model1.get(0).getSurveyNumber());
            } else {
                list.setIsDone("N");
                list.setDate("");
                list.setTime("");
                list.setSurveyNumber("");
            }
            dataModel.add(list);
        }
        tvCount.setText(String.valueOf(dataModel.size()));
        if (dataModel.size() == 0) {
            tvNodata.setVisibility(View.VISIBLE);
        } else {
            tvNodata.setVisibility(View.GONE);
        }

        surveyHeaderAdapter.notifyDataSetChanged();
    }
    private void loadHistoryData() {
        ArrayList<CustomerSurveyDataModel> model = new ArrayList<>();
        if (fromPage.equals("ahHome")) {
            model.addAll(CustomerSurveyTableAdapter.getSurveyheaderHistoryDetailsForAhHome());

            dataModel.clear();
            for (int i = 0; i < model.size(); i++) {
                SurveyHeaderArrayList list = new SurveyHeaderArrayList();
                if (languageManager.getLang().equals("en")) {
                    list.setSrm_name(CustomerSurveyTableAdapter.getSingleSurveyName(model.get(i).getSrm_ID()));
                    list.setCusName(CustomerTableAdapter.getSingleCustomerName(model.get(i).getCus_ID()));

                } else {
                  //  list.setCusName(CustomerTableAdapter.getSingleCustomerShortNameArabic(model.get(i).getCus_ID()));
                    list.setSrm_name(CustomerSurveyTableAdapter.getSingleSurveyNameArabic(model.get(i).getSrm_ID()));
                    list.setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(model.get(i).getCus_ID()));
                }
                list.setCusCode(CustomerTableAdapter.getSingleCustomerCode(model.get(i).getCus_ID()));
                list.setSrmID(model.get(i).getSrm_ID());
                list.setIsDone("N");
                list.setDate(model.get(i).getCreateDate());
                list.setTime(model.get(i).getCreateDate());
                list.setTransaction_id(transaction_id);
                list.setCustomer_id(model.get(i).getCus_ID());
                dataModel.add(list);
            }
        }
        else {
            model.addAll(CustomerSurveyTableAdapter.getSurveyheaderHistoryDetails(transaction_id));

            dataModel.clear();
            for (int i = 0; i < model.size(); i++) {
                SurveyHeaderArrayList list = new SurveyHeaderArrayList();
                if (languageManager.getLang().equals("en")) {
                    list.setSrm_name(CustomerSurveyTableAdapter.getSingleSurveyName(model.get(i).getSrm_ID()));
                } else {
                       list.setSrm_name(CustomerSurveyTableAdapter.getSingleSurveyNameArabic(model.get(i).getSrm_ID()));
                }
                list.setSrmID(model.get(i).getSrm_ID());
                list.setIsDone("N");
                list.setDate(model.get(i).getCreateDate());
                list.setTime(model.get(i).getCreateDate());
                list.setTransaction_id(transaction_id);
                list.setCustomer_id(model.get(i).getCus_ID());
                dataModel.add(list);
            }
        }
        tvCount.setText(String.valueOf(dataModel.size()));
        if (dataModel.size() == 0) {
            tvNodata.setVisibility(View.VISIBLE);
        } else {
            tvNodata.setVisibility(View.GONE);
        }
        surveyHeaderAdapter.notifyDataSetChanged();
    }

//    private void loadHistoryData() {
//            ArrayList<CustomerSurveyDataModel> model = new ArrayList<>();
//            model.addAll(CustomerSurveyTableAdapter.getSurveyheaderHistoryDetails(transaction_id));
//
//        dataModel.clear();
//        for (int i = 0; i < model.size(); i++) {
//            SurveyHeaderArrayList list = new SurveyHeaderArrayList();
//            if(languageManager.getLang().equals("en")) {
//                list.setSrm_name(CustomerSurveyTableAdapter.getSingleSurveyName(model.get(i).getSrm_ID()));
//            }else {
//                list.setSrm_name(CustomerSurveyTableAdapter.getSingleSurveyNameArabic(model.get(i).getSrm_ID()));
//            }
//            list.setSrmID(model.get(i).getSrm_ID());
//            list.setIsDone("N");
//            list.setDate(model.get(i).getCreateDate());
//            list.setTime(model.get(i).getCreateDate());
//            list.setTransaction_id(transaction_id);
//            list.setCustomer_id(customer_id);
//            dataModel.add(list);
//        }
//        tvCount.setText(String.valueOf(dataModel.size()));
//        if (dataModel.size() == 0) {
//            tvNodata.setVisibility(View.VISIBLE);
//        } else {
//            tvNodata.setVisibility(View.GONE);
//        }
//        surveyHeaderAdapter.notifyDataSetChanged();
//    }

}