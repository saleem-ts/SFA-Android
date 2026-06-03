package com.product.sfa.customer.customeroperation.merchandisingnew.ActivityManagement.planogram;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.actionhistory.planogram.PlanogramHeaderActivity;
import com.product.sfa.customer.customeroperation.merchandisingnew.ActivityManagement.ActivityManagementActivity;
import com.product.sfa.login.LoginSharedPref;

import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetPlanogramDetailsKeys;
import static com.product.sfa.utils.volley.Constants.GetPlanogramDetailsTag;


public class PlanogramsActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    private TextView tvActivityTitle,tvNoData;
    ProgressBar progressBar;
    RecyclerView rvPlanogram;
    RelativeLayout rel_add,rlBack;
    private ImageView ivBack;
    LanguageManager languageManager;
    Animation fadeInAnimation;
    String transaction_id,customer_id;

    private ArrayList<PlanogramsDataModel> item_list = new ArrayList<>();
    private  PlanogramsAdapter plgAdapter;

    private LogFile logFile;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            CustomerVisitStatusTableAdapter.init(this);
            setContentView(R.layout.activity_planograms);
            cast();
            getIntentValues();
            initView();
            initItemsRecylerView();
            action();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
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

    @Override
    protected void onResume() {
        try {
            super.onResume();
            getItemData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("transaction_id")) {
            transaction_id = getIntent().getStringExtra("transaction_id");
            customer_id = getIntent().getStringExtra("customer_id");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }
    }

    private void getItemData() {
        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + Constants.GetPlanogramDetailsPHP)
                    .setTag(GetPlanogramDetailsTag)
                    .setListener(this)
                    .setKeys(GetPlanogramDetailsKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id,cseID})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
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
        tvActivityTitle.setText(R.string.planograms);

    }

    private void cast() {
        try {
            View ablView = findViewById(R.id.abl_customer_selection);
            ivBack = ablView.findViewById(R.id.iv_back);
            rlBack = ablView.findViewById(R.id.rl_back);
            tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
            rvPlanogram = findViewById(R.id.rv_planogram);
            tvNoData = findViewById(R.id.tv_nodata);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
            if (logFile == null)
                logFile = new LogFile(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void initItemsRecylerView() {
        try {
            setCustomerLayoutManager();
            plgAdapter = new PlanogramsAdapter(this, item_list, transaction_id, customer_id);
            rvPlanogram.setAdapter(plgAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void setCustomerLayoutManager() {
        rvPlanogram.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case GetPlanogramDetailsTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        tvNoData.setVisibility(View.VISIBLE);
                        plgAdapter.notifyDataSetChanged();

                    } else {
                        try {
                            tvNoData.setVisibility(View.GONE);
                            item_list.clear();
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetPlanogramDetailsJson,
                                    Constants.JSON_ARRAY_RESULT);
                            for (int i = 0; i < res.length; i++) {
                                PlanogramsDataModel model = new PlanogramsDataModel();
                                model.setPlg_ID(res[i][0]);
                                model.setPlg_Code(res[i][1]);
                                if (languageManager.getLang().equals("en")) {
                                    model.setPlg_Name(res[i][2]);
                                    model.setCus_Name(res[i][6]);
                                } else {
                                    model.setPlg_Name(res[i][8]);
                                    model.setCus_Name(res[i][9]);
                                }
                                model.setPlg_Img(res[i][3]);
                                model.setRemarks(res[i][4]);
                                model.setCus_Code(res[i][5]);
                                model.setDate(res[i][7]);
                                model.setPlt_Remarks(res[i][10]);
                                model.setPlt_Img(res[i][11]);
                                model.setStatus(res[i][12]);
                                item_list.add(model);
                            }
                            plgAdapter.notifyDataSetChanged();
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetPlanogramDetailsPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }

                    }
                }
                break;

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetPlanogramDetailsTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetPlanogramDetailsPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetPlanogramDetailsTag);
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