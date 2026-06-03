package com.product.sfa.KPIs;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.survey.SurveyHeaderArrayList;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerSurveyHeaderTableAdapter;

import java.util.ArrayList;

public class SurveyHeaderKPIActivity extends AppCompact {
    private ImageView ivBack;
    private TextView tvActivityTitle, tvCount, tvNodata;
    RecyclerView rv_survey;
    SurveyHeaderKpiAdapter surveyHeaderAdapter;
    private ArrayList<SurveyHeaderArrayList> dataModel = new ArrayList<>();
    LanguageManager languageManager;
    Spinner spSurvey;
    ArrayList<SpinnerDataModel> spinnerSurveyList;
    SpinnerAdapter spinnerSurveyAdapter;
    ArrayList<SpinnerDataModel> spModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        CustomerSurveyTableAdapter.init(this);
        CustomerSurveyHeaderTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_survey_header_k_p_i);
        cast();
        initView();
        action();
        initRecyclerView();
        surveyHeaderKpiData();
        setSpinnerSurvey();
    }
    private void cast() {
        View ablView = findViewById(R.id.abl_survey_header);
        ivBack = ablView.findViewById(R.id.iv_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        tvCount = findViewById(R.id.tv_survey_header_count);
        rv_survey = findViewById(R.id.rv_survey_header);
        tvNodata = findViewById(R.id.tv_survey_header_nodata);
        languageManager = new LanguageManager(this);
        spModel = new ArrayList<>();
        spSurvey = findViewById(R.id.sp_survey);

    }

    private void setSpinnerSurvey() {
        spinnerSurveyList = new ArrayList<>();
        SpinnerDataModel model1 = new SpinnerDataModel();
        model1.setName(getString(R.string.select_Survey));
        model1.setId("0");
        spinnerSurveyList.add(model1);

        ArrayList<SurveyHeaderArrayList> surveyList = new ArrayList<>(CustomerSurveyTableAdapter.getAllSurvey());
        for (int i = 0; i < surveyList.size(); i++) {
            SpinnerDataModel model2 = new SpinnerDataModel();
            model2.setId(surveyList.get(i).getSrmID());
            if (languageManager.getLang().equals("en")) {
                model2.setName(surveyList.get(i).getSrm_name());
            } else {
                model2.setName(surveyList.get(i).getSrm_name_arabic());
            }


            spinnerSurveyList.add(model2);
        }
        spinnerSurveyAdapter = new SpinnerAdapter(SurveyHeaderKPIActivity.this, spinnerSurveyList);
        spSurvey.setAdapter(spinnerSurveyAdapter);
        surveyHeaderAdapter.notifyDataSetChanged();
    }


    private void initView() {
        tvActivityTitle.setText(getString(R.string.kpi_survey));
    }

    private void initRecyclerView() {
        LinearLayoutManager linearLayoutManager;
        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                false);
        rv_survey.setLayoutManager(linearLayoutManager);
        surveyHeaderAdapter = new SurveyHeaderKpiAdapter(SurveyHeaderKPIActivity.this, dataModel);
        rv_survey.setAdapter(surveyHeaderAdapter);
    }

    private void action() {
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        tvActivityTitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        spSurvey.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if(!spinnerSurveyList.get(spSurvey.getSelectedItemPosition()).getId().equals("0")){
                    surveyHeaderAdapter.updateList(filterBySurvey());
                    tvCount.setText(String.valueOf(filterBySurvey().size()));
                }else{
                    surveyHeaderAdapter.updateList(dataModel);
                    tvCount.setText(String.valueOf(dataModel.size()));
                }
//                surveyHeaderKpiData();

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    private ArrayList<SurveyHeaderArrayList> filterBySurvey(){
        ArrayList<SurveyHeaderArrayList> list = new ArrayList<>();
        for (int i = 0; i < dataModel.size(); i++) {
            SurveyHeaderArrayList model = dataModel.get(i);
            if(model.getSrmID().equals(spinnerSurveyList.get(spSurvey.getSelectedItemPosition()).getId())){
                list.add(model);
            }

        }
        return list;
    }

    private void surveyHeaderKpiData() {
        ArrayList<SurveyHeaderArrayList> model = new ArrayList<>();
        model.addAll(CustomerSurveyHeaderTableAdapter.getSurveyHeaderKpi());

        dataModel.clear();
        for (int i = 0; i < model.size(); i++) {
            SurveyHeaderArrayList list = new SurveyHeaderArrayList();
            if(languageManager.getLang().equals("en")) {
                list.setSrm_name(CustomerSurveyTableAdapter.getSingleSurveyName(model.get(i).getSrmID()));
                list.setCusName(CustomerTableAdapter.getSingleCustomerName(model.get(i).getCustomer_id()));

            }else {
                list.setSrm_name(CustomerSurveyTableAdapter.getSingleSurveyNameArabic(model.get(i).getSrmID()));
                list.setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(model.get(i).getCustomer_id()));
            }
            list.setCusCode(CustomerTableAdapter.getSingleCustomerCode(model.get(i).getCustomer_id()));
            list.setSrmID(model.get(i).getSrmID());
            list.setCustomer_id(model.get(i).getCustomer_id());
            list.setDate(model.get(i).getDate());
            list.setTime(model.get(i).getDate());
            list.setTransaction_id(model.get(i).getTransaction_id());
            list.setCustomer_id(model.get(i).getCustomer_id());
            dataModel.add(list);
        }
        if (dataModel.size() == 0) {
            tvNodata.setVisibility(View.VISIBLE);
        } else {
            tvNodata.setVisibility(View.GONE);
        }
        surveyHeaderAdapter.notifyDataSetChanged();
        tvCount.setText(String.valueOf(dataModel.size()));

    }

}