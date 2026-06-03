package com.product.sfa.KPIs.Tasks;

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
import com.product.sfa.merchandisingothers.tasks.taskheader.TasksHeaderArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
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

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchCompletedTasksTag;

public class KPIMerchCompletedTaskActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,DatePickerDialog.OnDateSetListener{
    private ImageView ivBack;
    private TextView tvActivityTitle, tvNodata,tvDate,tvCount;
    private RecyclerView rv_task;
    KPIMerchCompletedAdapter kpiMerchCompletedAdapter;
    private ArrayList<TasksHeaderArrayList> dataModel = new ArrayList<>();
    LanguageManager languageManager;
    RelativeLayout rlBack;
    CardView cvDate;
    String captureDate,customer_id;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpimerch_completed_task);
        getintentvalue();
        cast();
        initValueToView();
        initRecyclerView();
        listener();
        getCompletedTasks();

//        Calendar calendar = Calendar.getInstance();
//        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy", Locale.getDefault());
//        String todayDate = dateFormat.format(calendar.getTime());
//        tvDate.setText(todayDate);
    }

    private void getintentvalue() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
//            frompage = getIntent().getStringExtra("frompage");


        } else {
            customer_id = "0";
        }    }

    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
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
        kpiMerchCompletedAdapter.updateList(filterDate(captureDate));
    }

    public ArrayList<TasksHeaderArrayList> filterDate(String dateCapture) {
        ArrayList<TasksHeaderArrayList> list = new ArrayList<>();
        for (int i = 0; i < dataModel.size(); i++) {
            TasksHeaderArrayList model = dataModel.get(i);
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
        View ablView = findViewById(R.id.abl_task_header);
        ivBack = ablView.findViewById(R.id.iv_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        rv_task = findViewById(R.id.rv_task_header);
        cvDate=findViewById(R.id.cv_date);
        tvDate=findViewById(R.id.tv_date);
        tvNodata = findViewById(R.id.tv_tash_header_nodata);
        tvCount = findViewById(R.id.tv_request_count);
        rlBack = ablView.findViewById(R.id.rl_back);
        languageManager = new LanguageManager(this);
    }
    private void initValueToView() {
        tvActivityTitle.setText(getText(R.string.Completed_Tasks));
    }

    private void initRecyclerView() {
        LinearLayoutManager linearLayoutManager;
        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                false);
        rv_task.setLayoutManager(linearLayoutManager);
        kpiMerchCompletedAdapter = new KPIMerchCompletedAdapter(KPIMerchCompletedTaskActivity.this, dataModel);
        rv_task.setAdapter(kpiMerchCompletedAdapter);
    }
    private void getCompletedTasks() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetKPIMerchCompletedTasksPHP)
                    .setTag(GetKPIMerchCompletedTasksTag)
                    .setListener(this)
                    .setKeys(Constants.GetKPIMerchCompletedTasksKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetKPIMerchCompletedTasksTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    tvNodata.setVisibility(View.VISIBLE);
                    tvCount.setText("0");
                    dataModel.clear();
                    kpiMerchCompletedAdapter.notifyDataSetChanged();
                } else {

                    tvNodata.setVisibility(View.GONE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetKPIMerchCompletedTasksJson, Constants.JSON_ARRAY_RESULT);

                    dataModel.clear();

                    for (int i = 0; i < res.length; i++) {

                        TasksHeaderArrayList model = new TasksHeaderArrayList();
                        model.setCst_ID(res[i][0]);
                        model.setCst_cus_ID(res[i][1]);
                        model.setCst_brd_ID(res[i][2]);
                        model.setCst_Name(res[i][3]);
                        model.setCreatedDate(res[i][4]);
                        model.setDueDate(res[i][5]);
                        model.setCst_Status(res[i][6]);
                        model.setCst_cusName(res[i][7]);
                        model.setCst_brd_Name(res[i][8]);
                        model.setCst_Desc(res[i][9]);
                        model.setCst_ReferenceImage(res[i][10]);
                        model.setImage(res[i][11]);
                        model.setRemarks(res[i][12]);

                        dataModel.add(model);
                    }

//                    ArrayList<TasksHeaderArrayList> todayData = filterDate(tvDate.getText().toString());

//                    kpiMerchCompletedAdapter.updateList(todayData);

                    kpiMerchCompletedAdapter.notifyDataSetChanged();
                    tvCount.setText(String.valueOf(dataModel.size()));

                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}