package com.product.sfa.actionhistory.ahcustomercomplaint;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.merchandising.customercomplaints.ComplaintListener;
import com.product.sfa.merchandising.customercomplaints.CustomerComplaintsActivity;
import com.product.sfa.merchandising.customercomplaints.CustomerComplaintsAdapter;
import com.product.sfa.merchandising.customercomplaints.CustomerComplaintsListActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerGenComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerProdComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerGeneralComplaintDBModel;

import java.util.ArrayList;

public class AHCustomerComplaintsListActivity extends AppCompact implements ComplaintListener,
        CustomAlertDialog.OnAlertButtonClickListeners{

    private static final String TAG = "HomeActivity";


    private ArrayList<CustomerGeneralComplaintDBModel> customer_list = new ArrayList<>();
    private RecyclerView rvCustomerComplaints;
    private AHCustomerComplaintsListAdapter customerAdapter;

    private ImageView ivBackBtn;
    private TextView tvActivityTitle,tv_count,tvComplaint;
    RelativeLayout addNewComplaint;
    LinearLayout llSepration;

    private String customer_id,transaction_id,fromPage;
    RelativeLayout rlBack;
    LanguageManager languageManager;


    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            CustomerGenComplaintsTableAdapter.init(this);
            CustomerGenComplaintsTableAdapter.init(this);
            CustomerProdComplaintsTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_customer_complaints_list);

            getIntentValues();
            cast();
            initValuesToViews();
            action();
            initCustomerRecyclerView();

            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void action() {
        try{
            rlBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    finish();
                }
            });
    //        tvActivityTitle.setOnClickListener(new View.OnClickListener() {
    //            @Override
    //            public void onClick(View view) {
    //                finish();
    //            }
    //        });
            addNewComplaint.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    long rowId =  createBlankRow();
                    Intent intent = new Intent(AHCustomerComplaintsListActivity.this, CustomerComplaintsActivity.class);
                    intent.putExtra("BlankRowID", rowId);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("isEdit", false);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        getCustomerData();
    }

    private void cast() {
        View abView = findViewById(R.id.ab_customer_complaint_list);
        ivBackBtn = abView.findViewById(R.id.iv_back);
        rlBack = abView.findViewById(R.id.rl_back);
        tvActivityTitle = abView.findViewById(R.id.tv_activity_title);
        tv_count = findViewById(R.id.tv_count_complaints);
        addNewComplaint = findViewById(R.id.ll_add_new_complaint);
        llSepration = findViewById(R.id.ll_seperation_complaint);
        tvComplaint = findViewById(R.id.tv_subhead_complain);
        languageManager = new LanguageManager(this);
    }

    private void initValuesToViews() {

        if(fromPage.equals("ah") || fromPage.equals("ahHome")){
            tvActivityTitle.setText(getResources().getString(R.string.AH_Customer_Complaints));
            addNewComplaint.setVisibility(View.GONE);
            llSepration.setVisibility(View.GONE);
        } else if(fromPage.equals("kpi") ){
            tvActivityTitle.setText(getResources().getString(R.string.KPI_Customer_Complaints));
            addNewComplaint.setVisibility(View.GONE);
            llSepration.setVisibility(View.GONE);
        }else{
            tvActivityTitle.setText(getResources().getString(R.string.customer_Complaints));
            addNewComplaint.setVisibility(View.VISIBLE);
            llSepration.setVisibility(View.VISIBLE);
        }

    }
    private void initCustomerRecyclerView() {
        rvCustomerComplaints = findViewById(R.id.rv_customer_complaints);
        setCustomerLayoutManager();
        customerAdapter = new AHCustomerComplaintsListAdapter(AHCustomerComplaintsListActivity.this, customer_list,fromPage);
        rvCustomerComplaints.setAdapter(customerAdapter);
    }
    private void setCustomerLayoutManager() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvCustomerComplaints.setLayoutManager(linearLayoutManager);
    }


    private void getCustomerData() {
        try{
            removeBlankRowsInTable();
            customer_list.clear();
            if (fromPage.equals("ahHome")||fromPage.equals("kpi")) {
                ArrayList<CustomerGeneralComplaintDBModel> list = CustomerGenComplaintsTableAdapter.getAllUserDataForAhHome();
                for (int i = 0; i < list.size(); i++) {
                    CustomerGeneralComplaintDBModel model = new CustomerGeneralComplaintDBModel();
                    model.setID(list.get(i).getID());
                    model.setGenComp_Cus_ID(list.get(i).getGenComp_Cus_ID());
                    model.setTransactionID(list.get(i).getTransactionID());
                    model.setGenComp_Cus_Name(list.get(i).getGenComp_Cus_Name());
                    model.setGenComp_Cus_Mob(list.get(i).getGenComp_Cus_Mob());
                    model.setGenComp_Date(list.get(i).getGenComp_Date());
                    model.setGenComp_Time(list.get(i).getGenComp_Time());
                    model.setDate(list.get(i).getDate());
                    model.setTime(list.get(i).getDate());
                    if(languageManager.getLang().equals("en")) {
                        model.setCusName(CustomerTableAdapter.getSingleCustomerName(list.get(i).getGenComp_Cus_ID()));
                    }else {
                        model.setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(list.get(i).getGenComp_Cus_ID()));
                    }
                    model.setCusCode(CustomerTableAdapter.getSingleCustomerCode(list.get(i).getGenComp_Cus_ID()));

                    customer_list.add(model);
                }
                tv_count.setText(String.valueOf(customer_list.size()));
                customerAdapter.notifyDataSetChanged();
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void removeBlankRowsInTable(){
        ArrayList<CustomerGeneralComplaintDBModel> list = CustomerGenComplaintsTableAdapter.getAllNullRow();
        if(list.size() != 0){
            long pKey = (long) Integer.parseInt(list.get(0).getID());
            CustomerGenComplaintsTableAdapter.deleteBlankRows(String.valueOf(pKey));
            CustomerProdComplaintsTableAdapter.deleteRows(String.valueOf(pKey));
        }

    }

    private long createBlankRow(){
        CustomerGeneralComplaintDBModel data = new CustomerGeneralComplaintDBModel();
        long blankRowId = CustomerGenComplaintsTableAdapter.insertSingleGeneralComplaint(data);
        Loggable.d("Blank row id is "+ blankRowId +" in GenComplaints Table");
        return blankRowId;
    }


    @Override
    public void delete(int pos) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(getResources().getString(R.string.alert))
                .setDescription(getResources().getString(R.string.Do_you_want_to_delete))
                .setPositiveButtonText(getResources().getString(R.string.yes))
                .setNegativeButtonText(getResources().getString(R.string.no))
                .isCancelable(true)
                .setListener(this)
                .setTag("delete")
                .setSupplementValues(pos)
                .show();

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if(String.valueOf(tag).equals("delete")){
            int pos = (int) supplementaryValues;
            CustomerGenComplaintsTableAdapter.deleteOneRecord(customer_list.get(pos).getID(),customer_list.get(pos).getTransactionID());
            CustomerProdComplaintsTableAdapter.deleteOneRecord(customer_list.get(pos).getID(),customer_list.get(pos).getTransactionID());
            customer_list.remove(pos);
            tv_count.setText(String.valueOf(customer_list.size()));
            customerAdapter.notifyDataSetChanged();
            Toast.makeText(this,getResources().getString(R.string.Delete_successfully_done),Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }
}
