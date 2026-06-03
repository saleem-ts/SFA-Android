package com.product.sfa.KPIs.MerchandisingDashBoard.MerchSurvey.assignedSurvey;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandising.coolertracking.CheckBoxArrayList;
import com.product.sfa.merchandising.coolertracking.RadioButtonArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchSurveyDetailKeys;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchSurveyDetailPHP;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchSurveyDetailTag;

public class SurveyDetailActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners  {
    View ablView;
    RelativeLayout rl_back;
    TextView tvTitle;
    ProgressBar progressBar;
    RecyclerView RvSurveyUpdates;
    String SurveyHeaderID;
    private SurveyDetailAdapter surveyDetailAdapter;
    private ArrayList<AssignedSurveyDatamodel> surveyList = new ArrayList<>();
    private ArrayList<CheckBoxArrayList> optionList = new ArrayList<>();
    private ArrayList<RadioButtonArrayList> radioList = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_survey_detail);
        cast();
        getIntentValue();
        initValuesToViews();
        initItemsRecyclerView();
        getDetailData();
        listners();
    }
    private void initItemsRecyclerView() {
        RvSurveyUpdates = findViewById(R.id.rv_survey_update);
        setCustomerLayoutManager();
        surveyDetailAdapter = new SurveyDetailAdapter(this,surveyList,optionList,radioList);
        RvSurveyUpdates.setAdapter(surveyDetailAdapter);
    }
    private void setCustomerLayoutManager() {
        RvSurveyUpdates.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void cast() {
        ablView = findViewById(R.id.abl_survey);
        tvTitle = ablView.findViewById(R.id.tv_activity_title);
        rl_back = ablView.findViewById(R.id.rl_back);
        progressBar = new ProgressBar(this);

    }
    private void initValuesToViews() {
        tvTitle.setText(R.string.Survey_Detail);

    }
    private void getIntentValue(){
        if (getIntent().hasExtra("srh_ID")) {
            SurveyHeaderID =getIntent().getStringExtra("srh_ID");

        }else {
            throw new RuntimeException("No Asset has been send via intent");
        }

    }
    private void listners() {
        rl_back.setOnClickListener(view -> {
            finish();
        });
    }
    public void getDetailData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetKPIMerchSurveyDetailPHP)
                    .setListener(this)
                    .setKeys(GetKPIMerchSurveyDetailKeys)
                    .setValues(new String[]{SurveyHeaderID})
                    .setTag(GetKPIMerchSurveyDetailTag)
                    .setLogfile(true)
                    .start();

        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetKPIMerchSurveyDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetKPIMerchSurveyDetailJson, Constants.JSON_ARRAY_RESULT);

                    for (int i = 0; i < res.length; i++) {
                        AssignedSurveyDatamodel model = new AssignedSurveyDatamodel();
                        model.setSurveyHeaderID(res[i][0]);
                        model.setSurveyDetailID(res[i][1]);
                        model.setQuestion(res[i][2]);
                        model.setAnswer(res[i][3]);
                        model.setType(res[i][4]);
                        model.setRemarks(res[i][5]);
                        model.setQst_Name(res[i][6]);
                        model.setOptions(res[i][7]);
                        if(res[i][4].equals("RB")){
                            String options = "1 Star,2 Star,3 Star";
                            radioList.clear();
                            String[] optionsArray = options.split(",");
                            for(int j = 0; j<optionsArray.length; j++){
                                RadioButtonArrayList model3 = new RadioButtonArrayList();
                                model3.setOptID(j);
                                model3.setName(optionsArray[j]);
                                if(res[i][3].equals(optionsArray[j])){
                                    model3.setSelect(true);
                                } else {
                                    model3.setSelect(false);
                                }
                                radioList.add(model3);
                            }
                            model.setRadioList(radioList);
                        }
                        if(res[i][4].equals("CB")) {
                            String optionsString = model.getOptions();
                            optionList.clear();
                            String[] optionsArray = optionsString.split(",");
                            for (int j = 0; j < optionsArray.length; j++) {
                                CheckBoxArrayList model2 = new CheckBoxArrayList();
                                model2.setOpt_ID(j);
                                model2.setName(optionsArray[j]);
                                if (res[i][3].equals(optionsArray[j])) {
                                    model2.setSelect(true);
                                } else {
                                    model2.setSelect(false);
                                }
                                optionList.add(model2);
                            }
                            model.setCheckList(optionList);
                        }
                        surveyList.add(model);
                    }
                    surveyDetailAdapter.notifyDataSetChanged();
                    progressBar.dismiss();
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.GetKPIMerchSurveyDetailTag) {
            progressBar.dismiss();
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}