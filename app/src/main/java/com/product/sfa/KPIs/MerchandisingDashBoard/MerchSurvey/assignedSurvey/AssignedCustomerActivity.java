package com.product.sfa.KPIs.MerchandisingDashBoard.MerchSurvey.assignedSurvey;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.volley.Constants.GetAssignedSurveyCustomerKeys;
import static com.product.sfa.utils.volley.Constants.GetAssignedSurveyCustomerPHP;
import static com.product.sfa.utils.volley.Constants.GetAssignedSurveyCustomerTag;
import static com.product.sfa.utils.volley.Constants.GetAssignedSurveyTag;

public class AssignedCustomerActivity extends AppCompatActivity implements  CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        DatePickerDialog.OnDateSetListener{
    private TextView tvActivityTitle, tvCount, tvNodata,tvDate;
    ImageView ivBack;
    RecyclerView rv_survey;
    ProgressBar progressBar;

    AssignedCustomerAdapter assignedCustomerAdapter;
    private ArrayList<AssignedSurveyDatamodel> surveyList = new ArrayList<>();
    LanguageManager languageManager;
    RelativeLayout rlBack;
    String srm_id,captureDate,cusid;
    CardView cvDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_assigned_customer);
        getIntentValues();

        cast();
        initView();
        action();
        initRecyclerView();
        getSurveyData();

//        Calendar calendar = Calendar.getInstance();
//        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy", Locale.getDefault());
//        String todayDate = dateFormat.format(calendar.getTime());
//        tvDate.setText(todayDate);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("srm_id")) {
            srm_id = getIntent().getStringExtra("srm_id");
            cusid = getIntent().getStringExtra("cusid");
        }
        else {
            throw new RuntimeException("No customerID has been send via intent");
        }
    }

    private void getSurveyData() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetAssignedSurveyCustomerPHP)
                    .setTag(GetAssignedSurveyCustomerTag)
                    .setListener(this)
                    .setKeys(GetAssignedSurveyCustomerKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),srm_id,cusid})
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
        assignedCustomerAdapter = new AssignedCustomerAdapter(this, surveyList,srm_id);
        rv_survey.setAdapter(assignedCustomerAdapter);
    }

    private void initView() {
        tvActivityTitle.setText(R.string.assigned_surveys);
    }

    private void action() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        cvDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
            }
        });
    }

    private void showDatePickerDialog(){

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                this,
                Calendar.getInstance().get(Calendar.YEAR),
                Calendar.getInstance().get(Calendar.MONTH),
                Calendar.getInstance().get(Calendar.DAY_OF_MONTH)
        );
//        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis()+24*60*60*1000);
        Calendar currentDate = Calendar.getInstance();
        currentDate.add(Calendar.DAY_OF_MONTH, -30);
        Date minimumDate = currentDate.getTime();
//
//            // Set the minimum date to the calculated minimumDate
        datePickerDialog.getDatePicker().setMinDate(minimumDate.getTime());
        datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());


        datePickerDialog.show();
    }


    @Override
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {

        String date = + dayOfMonth + "/" + (month+1) + "/" + year;
        DateTimeModel model4 = new DateTimeModel();
        model4.setValue(date);
        model4.setFromFormat(DateTimeModel.DD_MM_YYYY3);
        model4.setToFormat(DateTimeModel.DD_MMM_YYYY);
//        tvDate.setText(date);
        String dateText = DateTimeUtils.parseTwoDateFormats(model4);
        tvDate.setText(dateText);
        captureDate = DateTimeUtils.parseTwoDateFormats(model4);
//        flag=1;
        assignedCustomerAdapter.updateList(filterDate(captureDate));
    }

    public ArrayList<AssignedSurveyDatamodel> filterDate(String dateCapture) {
        ArrayList<AssignedSurveyDatamodel> list = new ArrayList<>();
        for (int i = 0; i < surveyList.size(); i++) {
            AssignedSurveyDatamodel model = surveyList.get(i);
            if (model.getCreatedDate().contains(dateCapture)) {
                list.add(model);
            }

        }
        tvCount.setText(String.valueOf(list.size()));

        if (list.size() == 0) {
            tvNodata.setVisibility(View.VISIBLE);
        }else {
            tvNodata.setVisibility(View.GONE);

        }
        return list;
    }

    private void cast() {
        View ablView = findViewById(R.id.abl_survey_header);
        ivBack = ablView.findViewById(R.id.iv_back);
        rlBack = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        tvCount = findViewById(R.id.tv_survey_header_count);
        rv_survey = findViewById(R.id.rv_survey_header);
        tvNodata = findViewById(R.id.tv_survey_header_nodata);
        cvDate=findViewById(R.id.cv_date);
        tvDate=findViewById(R.id.tv_date);
        languageManager = new LanguageManager(this);
        progressBar = new  ProgressBar(this);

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
            case GetAssignedSurveyCustomerTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNodata.setVisibility(View.VISIBLE);
                    tvCount.setText("0");

                } else {

                    tvNodata.setVisibility(View.GONE);
                    surveyList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetAssignedSurveyCustomerJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        AssignedSurveyDatamodel model = new AssignedSurveyDatamodel();
                        model.setSrm_Name(res[i][0]);
                        model.setCus_Code(res[i][1]);
                        model.setCus_Name(res[i][2]);
                        model.setCreatedDate(res[i][3]);
                        model.setSrm_Number(res[i][4]);
                        model.setStatus(res[i][5]);


                        surveyList.add(model);
                    }
//                    if (retRqList.size()==0)
//                        tvNoData.setVisibility(View.VISIBLE);

//                    ArrayList<AssignedSurveyDatamodel> todayData = filterDate(tvDate.getText().toString());
//
//                    assignedCustomerAdapter.updateList(todayData);

                    tvCount.setText(String.valueOf(surveyList.size()));
                    assignedCustomerAdapter.notifyDataSetChanged();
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
}