package com.product.sfa.KPIs.TodaysServiceJob;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.fieldservice.servicejob.ServiceJobDataModel;
import com.product.sfa.fieldservice.servicejob.ServiceJobHeaderActivity;
import com.product.sfa.fieldservice.servicejob.ServiceJobHeaderAdapter;
import com.product.sfa.fieldservice.servicejob.serviceJobKpi.ServiceJobKPIActivity;
import com.product.sfa.fieldservice.servicerequest.closedrequest.ClosedRequestActivity;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;

import java.util.ArrayList;

public class TodaysServiceJobActivity extends AppCompatActivity {
    RecyclerView rvApprovals, rvItems;
    View inventView;
    private ArrayList<ServiceJobDataModel> service_list = new ArrayList<>();
    private ArrayList<ServiceJobDataModel> service_list_local = new ArrayList<>();
    private ArrayList<ServiceJobDataModel> in_list = new ArrayList<>();
    private TodaysServiceJobAdapter outRangeAdapter;
    String[] approval_code = {"M1234567","Apple juice 500 Ml"};
    RelativeLayout rl_back;
    TextView tvActivityTitle, tv_out_Range_count,tvNoDataInRange,tvNoDataOutRange;
    String flag="N",customer_id, transaction_id, reqid;
    ImageView ivImage,ivAst,ivMenu;
    RelativeLayout rlL,rlMenu;
    ProgressBar progressBar;
    private LogFile logFile;
    LanguageManager languageManager;

    String StatusLocal;
    String customerId;
    private ArrayList<SpinnerDataModel> spReasonList;
    SpinnerAdapter spReasonAdapter;
    Spinner reason;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ServiceJobTableAdapter.init(this);
        ServiceJobHeaderTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        setContentView(R.layout.activity_todays_service_job);
        cast();
        initItemsRecylerView();
        initValuesToViews();
        listners();
//        getstatus();
    }

    private void cast() {
        inventView =findViewById(R.id.abl_customer_selection);
        rl_back =inventView.findViewById(R.id.rl_back);
        ivMenu = inventView.findViewById(R.id.iv_menu);
        tvActivityTitle =inventView.findViewById(R.id.tv_activity_title);
        tv_out_Range_count =findViewById(R.id.tv_out_Range_count);
        tvNoDataOutRange =findViewById(R.id.tv_no_data_out_range_service_job);
        progressBar = new ProgressBar(this);
        spReasonList = new ArrayList<>();
        if (logFile == null)
            logFile = new LogFile(this);
        languageManager=new LanguageManager(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        getItemDatafromDB();
//        getstatus();
    }
    private void getItemDatafromDB() {
        service_list.clear();
        ArrayList<ServiceJobDataModel> list=ServiceJobHeaderTableAdapter.getAllJobHeaderDataforKpi();
        for (int i = 0; i < list.size(); i++) {
            ServiceJobDataModel model = new ServiceJobDataModel();
            model.setServiceNumber(list.get(i).getRequest_id());
            model.setAsset_id(list.get(i).getAsset_id());
            model.setAssetCode(list.get(i).getAssetCode());
            model.setReq_id(list.get(i).getReq_id());
            reqid =(list.get(i).getReq_id());
            if(languageManager.getLang().equals("en")) {
                model.setAssetName(list.get(i).getAssetName());
                model.setComplaint_id(list.get(i).getAssetName());
                model.setStatus(list.get(i).getStatus());
                model.setBackendInstruction(list.get(i).getBackendInstruction());

            }else{
                model.setAssetName(list.get(i).getAssetNameAR());
                model.setComplaint_id(list.get(i).getAssetNameAR());
                model.setStatus(list.get(i).getStatusAr());
                model.setBackendInstruction(list.get(i).getBackendInstruction());

            }
            model.setRemark(list.get(i).getRemark());
            model.setDate(list.get(i).getDate());
            model.setImg(list.get(i).getImg());
            model.setCus_ID(list.get(i).getCus_ID());
            model.setJobId(list.get(i).getJobId());
            model.setJobNumber(list.get(i).getJobNumber());
            model.setComplaintTitle(list.get(i).getComplaintTitle());
            model.setAssetSerialNo(list.get(i).getAssetSerialNo());
            model.setComplaint_id(list.get(i).getComplaint_id());
            model.setScheduled_date(list.get(i).getScheduled_date());
            model.setActualStartTime(list.get(i).getActualStartTime());
            model.setActualEndTime(list.get(i).getActualEndTime());
            model.setEstimateStartTime(list.get(i).getEstimateStartTime());
            model.setEstimateEndTime(list.get(i).getEstimateEndTime());
            model.setActDuration(list.get(i).getActDuration());
            model.setExpDuration(list.get(i).getExpDuration());
            service_list.add(model);

        }
        outRangeAdapter.notifyDataSetChanged();
        if(service_list.size()>0){
            tvNoDataOutRange.setVisibility(View.GONE);
        }
        else {
            tvNoDataOutRange.setVisibility(View.VISIBLE);
        }
        tv_out_Range_count.setText(String.valueOf(service_list.size()));
    }
    private void initItemsRecylerView() {

        rvItems= findViewById(R.id.rv_out_Range);
        rvItems.setLayoutManager(new LinearLayoutManager(this,LinearLayoutManager.VERTICAL,false));
        outRangeAdapter= new TodaysServiceJobAdapter( this,service_list, transaction_id, customer_id);
        rvItems.setAdapter(outRangeAdapter);

    }
    private void listners() {
        rl_back.setOnClickListener(view -> {

            finish();

        });

    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.todays_service_jobs));

    }

}