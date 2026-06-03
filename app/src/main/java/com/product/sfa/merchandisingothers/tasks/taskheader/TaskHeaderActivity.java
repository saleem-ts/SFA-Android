package com.product.sfa.merchandisingothers.tasks.taskheader;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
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
import com.product.sfa.utils.sqlite.adapter.mechandising.CompletedTaskTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerTasksTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompleteTasksDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerTasksDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class TaskHeaderActivity extends AppCompact {

    String customerOperationPage = "customerOperation";
    private ImageView ivBack;
    private TextView tvActivityTitle, tvNodata;
    private RecyclerView rv_task;
    String customer_id, transaction_id, fromPage;
    TaskHeaderAdapter taskHeaderAdapter;
    private ArrayList<TasksHeaderArrayList> dataModel = new ArrayList<>();
    LanguageManager languageManager;
    RelativeLayout rlBack;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        CustomerTasksTableAdapter.init(this);
        CompletedTaskTableAdapter.init(this);
        BrandTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_header);
        getIntentValues();
        cast();
        initValueToView();
        initRecyclerView();
        action();
        if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (fromPage.equals(customerOperationPage)) {
            loadData();
        } else if (fromPage.equals("ahHome")) {
            loadHistoryDataForAhHome();
        }
        else if(fromPage.equals("kpi")){
        loadKPIData();
        }
        else {
            loadHistoryData();
        }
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

    @Override
    public void onBackPressed() {
        finish();
    }

    private void cast() {
        View ablView = findViewById(R.id.abl_task_header);
        ivBack = ablView.findViewById(R.id.iv_back);
        rlBack = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        rv_task = findViewById(R.id.rv_task_header);
        tvNodata = findViewById(R.id.tv_tash_header_nodata);
        languageManager = new LanguageManager(this);

    }

    private void initValueToView() {
        if (fromPage.equals(customerOperationPage)) {
            tvActivityTitle.setText(getText(R.string.Tasks));
        }
        else if(fromPage.equals("kpi")){
            tvActivityTitle.setText(getText(R.string.kpi_Tasks));
        }
        else {
            tvActivityTitle.setText(getText(R.string.Ah_Tasks));
        }
    }

    private void initRecyclerView() {
        LinearLayoutManager linearLayoutManager;
        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                false);
        rv_task.setLayoutManager(linearLayoutManager);
        taskHeaderAdapter = new TaskHeaderAdapter(TaskHeaderActivity.this, dataModel, fromPage);
        rv_task.setAdapter(taskHeaderAdapter);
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
        ArrayList<CustomerTasksDataModel> model = new ArrayList<>();
        model.addAll(CustomerTasksTableAdapter.getAllTask(customer_id));

        dataModel.clear();
        for (int i = 0; i < model.size(); i++) {
            TasksHeaderArrayList list = new TasksHeaderArrayList();
            list.setCst_ID(model.get(i).getCst_ID());
            if (languageManager.getLang().equals("en")) {
                list.setCst_cus_ID(BrandTableAdapter.getBrandNameFromID(model.get(i).getCst_brd_ID()));
                list.setCst_Name(model.get(i).getCst_name());

            } else {
                list.setCst_cus_ID(BrandTableAdapter.getBrandNameArabicFromID(model.get(i).getCst_brd_ID()));
                list.setCst_Name(model.get(i).getCst_name_ar());

            }
            //list.setCst_cus_ID(BrandTableAdapter.getBrandNameFromID(model.get(i).getCst_brd_ID()));
            //list.setCst_cus_ID_arabic(BrandTableAdapter.getBrandNameArabicFromID(model.get(i).getCst_brd_ID()));
            list.setCreatedDate(model.get(i).getCreatedDate());
            list.setDueDate(model.get(i).getDueDate());
            list.setCst_MandColumns(model.get(i).getCst_MandColumns());
            ArrayList<CompleteTasksDataModel> model2 = new ArrayList<>();
            model2.addAll(CompletedTaskTableAdapter.getSingleTask(transaction_id, model.get(i).getCst_ID()));
            if (model2.size() == 0) {
                list.setIs_Done("N");
            } else {
                list.setIs_Done("Y");
            }
            list.setTransaction_id(transaction_id);
            dataModel.add(list);
        }
        if (dataModel.size() == 0) {

            tvNodata.setVisibility(View.VISIBLE);
        } else {
            tvNodata.setVisibility(View.GONE);
        }
        taskHeaderAdapter.notifyDataSetChanged();
    }

    private void loadHistoryData() {
        ArrayList<CustomerTasksDataModel> model = new ArrayList<>();
        model.addAll(CustomerTasksTableAdapter.getAllTaskHistory(transaction_id));

        dataModel.clear();
        for (int i = 0; i < model.size(); i++) {
            TasksHeaderArrayList list = new TasksHeaderArrayList();
            list.setCst_ID(model.get(i).getCst_ID());
            if(languageManager.getLang().equals("en"))
            {
                list.setCst_Name(model.get(i).getCst_name());
                list.setCst_cus_ID(BrandTableAdapter.getBrandNameFromID(model.get(i).getCst_brd_ID()));

            }else{
                list.setCst_Name(model.get(i).getCst_name_ar());
                list.setCst_cus_ID_arabic(BrandTableAdapter.getBrandNameArabicFromID(model.get(i).getCst_brd_ID()));


            }
            list.setCreatedDate(model.get(i).getCreatedDate());
            list.setDueDate(model.get(i).getDueDate());
            list.setIs_Done("N");
            list.setTransaction_id(transaction_id);
            dataModel.add(list);
        }

        if (dataModel.size() == 0) {

            tvNodata.setVisibility(View.VISIBLE);
        } else {
            tvNodata.setVisibility(View.GONE);
        }
        taskHeaderAdapter.notifyDataSetChanged();
    }
    private void loadKPIData() {
        ArrayList<CustomerTasksDataModel> model = new ArrayList<>();
        model.addAll(CustomerTasksTableAdapter.getAllTaskHistoryKPI());

        dataModel.clear();
        for (int i = 0; i < model.size(); i++) {
            TasksHeaderArrayList list = new TasksHeaderArrayList();
            list.setCst_ID(model.get(i).getCst_ID());
            list.setCreatedDate(model.get(i).getCreatedDate());
            list.setDueDate(model.get(i).getDueDate());
            list.setCusCode(CustomerTableAdapter.getSingleCustomerCode(model.get(i).getCst_cus_ID()));
            if(languageManager.getLang().equals("en")) {
                list.setCusName(CustomerTableAdapter.getSingleCustomerName(model.get(i).getCst_cus_ID()));
                list.setCst_Name(model.get(i).getCst_name());
                list.setCst_cus_ID(BrandTableAdapter.getBrandNameFromID(model.get(i).getCst_brd_ID()));

            }
            else {
                list.setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(model.get(i).getCst_cus_ID()));
                list.setCst_Name(model.get(i).getCst_name_ar());
                list.setCst_cus_ID_arabic(BrandTableAdapter.getBrandNameArabicFromID(model.get(i).getCst_brd_ID()));

            }
            list.setIs_Done("N");
            list.setTransaction_id(transaction_id);
            dataModel.add(list);
        }

        if (dataModel.size() == 0) {

            tvNodata.setVisibility(View.VISIBLE);
        } else {
            tvNodata.setVisibility(View.GONE);
        }
        taskHeaderAdapter.notifyDataSetChanged();
    }

    private void loadHistoryDataForAhHome() {
        ArrayList<CustomerTasksDataModel> model = new ArrayList<>();
        model.addAll(CustomerTasksTableAdapter.getAllTaskHistoryForAhHome());

        dataModel.clear();
        for (int i = 0; i < model.size(); i++) {
            TasksHeaderArrayList list = new TasksHeaderArrayList();
            list.setCst_ID(model.get(i).getCst_ID());
            list.setCreatedDate(model.get(i).getCreatedDate());
            list.setDueDate(model.get(i).getDueDate());
            list.setCusCode(CustomerTableAdapter.getSingleCustomerCode(model.get(i).getCst_cus_ID()));
            if(languageManager.getLang().equals("en")) {
                list.setCusName(CustomerTableAdapter.getSingleCustomerName(model.get(i).getCst_cus_ID()));
                list.setCst_cus_ID(BrandTableAdapter.getBrandNameFromID(model.get(i).getCst_brd_ID()));
                list.setCst_Name(model.get(i).getCst_name());


            }
            else {
                list.setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(model.get(i).getCst_cus_ID()));
                list.setCst_cus_ID_arabic(BrandTableAdapter.getBrandNameArabicFromID(model.get(i).getCst_brd_ID()));
                list.setCst_Name(model.get(i).getCst_name_ar());


            }
            list.setIs_Done("N");
            list.setTransaction_id(transaction_id);
            dataModel.add(list);
        }

        if (dataModel.size() == 0) {

            tvNodata.setVisibility(View.VISIBLE);
        } else {
            tvNodata.setVisibility(View.GONE);
        }
        taskHeaderAdapter.notifyDataSetChanged();
    }

}