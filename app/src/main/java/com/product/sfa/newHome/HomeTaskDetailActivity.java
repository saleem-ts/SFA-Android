package com.product.sfa.newHome;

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

import com.product.sfa.KPIs.Tasks.KPIMerchCompletedAdapter;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.tasks.taskheader.TasksHeaderArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerTasksTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompletedTaskTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompleteTasksDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerTasksDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchCompletedTasksTag;

public class HomeTaskDetailActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,CustomAlertDialog.OnAlertButtonClickListeners{
    private ImageView ivBack;
    private TextView tvActivityTitle, tvNodata,tvCount;
    private RecyclerView rv_task;
    HomeTaskDetailAdapter taskDetailAdapter;
    private ArrayList<CustomerTasksDataModel> dataModel = new ArrayList<>();
    LanguageManager languageManager;
    RelativeLayout rlBack;
    String captureDate,customer_id,frompage;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_new_home_completed_task);
            getintentvalue();
            cast();
            initValueToView();
            initRecyclerView();
            listener();
            loadData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[1];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void getintentvalue() {
        if (getIntent().hasExtra("from_page")) {
            customer_id = getIntent().getStringExtra("customer_id");
            frompage = getIntent().getStringExtra("from_page");
        }

    }

    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }

    private void cast() {
        try {
            View ablView = findViewById(R.id.abl_task_header);
            ivBack = ablView.findViewById(R.id.iv_back);
            tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
            rv_task = findViewById(R.id.rv_task_header);
            tvNodata = findViewById(R.id.tv_tash_header_nodata);
            tvCount = findViewById(R.id.tv_request_count);
            rlBack = ablView.findViewById(R.id.rl_back);
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void initValueToView() {
        tvActivityTitle.setText(getText(R.string.tasks_detail));
    }

    private void initRecyclerView() {
        try {
            LinearLayoutManager linearLayoutManager;
            linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                    false);
            rv_task.setLayoutManager(linearLayoutManager);
            taskDetailAdapter = new HomeTaskDetailAdapter(HomeTaskDetailActivity.this, dataModel);
            rv_task.setAdapter(taskDetailAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void loadData() {
        try {
            if (frompage.equals("insideCustomer")) {
                ArrayList<CustomerTasksDataModel> model = new ArrayList<>();
                model.addAll(CustomerTasksTableAdapter.getAllTaskDetailByCustomer(customer_id));

                dataModel.clear();
                for (int i = 0; i < model.size(); i++) {
                    CustomerTasksDataModel list = new CustomerTasksDataModel();
                    list.setCst_ID(model.get(i).getCst_ID());
                    if (languageManager.getLang().equals("en")) {
                        list.setCst_cus_ID(BrandTableAdapter.getBrandNameFromID(model.get(i).getCst_brd_ID()));
                        list.setCst_name(model.get(i).getCst_name());
                        list.setCus_name(CustomerTableAdapter.getCustomerName(model.get(i).getCst_cus_ID()));
                    } else {
                        list.setCst_cus_ID(BrandTableAdapter.getBrandNameArabicFromID(model.get(i).getCst_brd_ID()));
                        list.setCst_name(model.get(i).getCst_name_ar());
                        list.setCus_name(CustomerTableAdapter.getSingleCustomerNameArabic(model.get(i).getCst_cus_ID()));
                    }
                    list.setCreatedDate(model.get(i).getCreatedDate());
                    list.setDueDate(model.get(i).getDueDate());
                    list.setCst_MandColumns(model.get(i).getCst_MandColumns());
                    list.setChecked(model.get(i).getChecked());
                    dataModel.add(list);
                }
                tvCount.setText(String.valueOf(dataModel.size()));
                taskDetailAdapter.notifyDataSetChanged();
            } else {
                ArrayList<CustomerTasksDataModel> model = new ArrayList<>();
                model.addAll(CustomerTasksTableAdapter.getAllTaskDetail());

                dataModel.clear();
                for (int i = 0; i < model.size(); i++) {
                    CustomerTasksDataModel list = new CustomerTasksDataModel();
                    list.setCst_ID(model.get(i).getCst_ID());
                    if (languageManager.getLang().equals("en")) {
                        list.setCst_cus_ID(BrandTableAdapter.getBrandNameFromID(model.get(i).getCst_brd_ID()));
                        list.setCst_name(model.get(i).getCst_name());
                        list.setCus_name(CustomerTableAdapter.getCustomerName(model.get(i).getCst_cus_ID()));
                    } else {
                        list.setCst_cus_ID(BrandTableAdapter.getBrandNameArabicFromID(model.get(i).getCst_brd_ID()));
                        list.setCst_name(model.get(i).getCst_name_ar());
                        list.setCus_name(CustomerTableAdapter.getSingleCustomerNameArabic(model.get(i).getCst_cus_ID()));
                    }
                    list.setCreatedDate(model.get(i).getCreatedDate());
                    list.setDueDate(model.get(i).getDueDate());
                    list.setCst_MandColumns(model.get(i).getCst_MandColumns());
                    list.setChecked(model.get(i).getChecked());
                    dataModel.add(list);
                }
                tvCount.setText(String.valueOf(dataModel.size()));
                taskDetailAdapter.notifyDataSetChanged();

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
    private void showAlertDialog (String title, String description, String postiveBtn, String negtiveBtn, String tag){

        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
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