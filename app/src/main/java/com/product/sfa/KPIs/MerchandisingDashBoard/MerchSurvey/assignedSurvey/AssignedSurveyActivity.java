package com.product.sfa.KPIs.MerchandisingDashBoard.MerchSurvey.assignedSurvey;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetAssignedSurveyKeys;
import static com.product.sfa.utils.volley.Constants.GetAssignedSurveyPHP;
import static com.product.sfa.utils.volley.Constants.GetAssignedSurveyTag;

public class AssignedSurveyActivity extends AppCompatActivity implements  CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {
    private ImageView ivBack;
    private TextView tvActivityTitle, tvCount, tvNodata;
    RecyclerView rv_survey;
    RelativeLayout rlBack;
    ProgressBar progressBar;
    private AssignedSurveyAdapter assignedSurveyAdapter;
    private ArrayList<AssignedSurveyDatamodel> surveyList = new ArrayList<>();
    String customer_id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_assigned_survey);
        getintentvalues();
        cast();
        initView();
        action();
        initRecyclerView();
        getSurveyData();
    }

    private void getintentvalues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
//            frompage = getIntent().getStringExtra("frompage");


        } else {
            customer_id = "0";
        }
    }

    private void getSurveyData() {
        String cusid;
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetAssignedSurveyPHP)
                    .setTag(GetAssignedSurveyTag)
                    .setListener(this)
                    .setKeys(GetAssignedSurveyKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    private void initRecyclerView() {
        rv_survey = findViewById(R.id.rv_survey_header);
        LinearLayoutManager linearLayoutManager;
        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                false);
        rv_survey.setLayoutManager(linearLayoutManager);
        assignedSurveyAdapter = new AssignedSurveyAdapter(this, surveyList);
        rv_survey.setAdapter(assignedSurveyAdapter);
    }

    private void action() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void initView() {
        tvActivityTitle.setText(R.string.assigned_surveys);
    }

    private void cast() {
        View ablView = findViewById(R.id.abl_survey_header);
        ivBack = ablView.findViewById(R.id.iv_back);
        rlBack = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        tvCount = findViewById(R.id.tv_survey_header_count);
        tvNodata = findViewById(R.id.tv_survey_header_nodata);
        progressBar = new  ProgressBar(this);

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetAssignedSurveyTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNodata.setVisibility(View.VISIBLE);
                    tvCount.setText("0");

                } else {

                    tvNodata.setVisibility(View.GONE);
                    surveyList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetAssignedSurveyJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        AssignedSurveyDatamodel model = new AssignedSurveyDatamodel();
                        model.setSrm_Name(res[i][0]);
                        model.setTotalCustomers(res[i][1]);
                        model.setSrm_ID(res[i][2]);
                        model.setCus_Code(customer_id);

                        surveyList.add(model);
                    }
//                    if (retRqList.size()==0)
//                        tvNoData.setVisibility(View.VISIBLE);

                    tvCount.setText(String.valueOf(surveyList.size()));
                    assignedSurveyAdapter.notifyDataSetChanged();
                    progressBar.dismiss();
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetAssignedSurveyTag) {
            progressBar.dismiss();
//            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetOpenCNRTag);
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





    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

}
}
