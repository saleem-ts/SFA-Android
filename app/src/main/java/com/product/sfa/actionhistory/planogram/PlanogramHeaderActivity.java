package com.product.sfa.actionhistory.planogram;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.merchandisingnew.ActivityManagement.planogram.PlanogramsAdapter;
import com.product.sfa.customer.customeroperation.merchandisingnew.ActivityManagement.planogram.PlanogramsDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.feedback.FeedbackDataModel;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetPlanogramDetailsTag;
import static com.product.sfa.utils.volley.Constants.GetPlanogramHeaderTag;

public class PlanogramHeaderActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    private TextView tvActivityTitle,tvNoData;
    ProgressBar progressBar;
    RecyclerView rvPlanogram;
    RelativeLayout rel_add,rlBack;
    private ImageView ivBack;
    LanguageManager languageManager;
    Animation fadeInAnimation;
    private ArrayList<PlanogramsDataModel> item_list = new ArrayList<>();
    private PlanogramHeaderAdapter plgAdapter;
    private LogFile logFile;
    String customer_id,transaction_id,fromPage,cseID;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_planogram_header);
            cast();
            getIntentValues();
            initView();
            initItemsRecylerView();
            action();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void initView() {
        tvActivityTitle.setText(R.string.planograms);

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("fromPage")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    private void cast() {
        View ablView = findViewById(R.id.abl_customer_selection);
        ivBack = ablView.findViewById(R.id.iv_back);
        rlBack = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        rvPlanogram= findViewById(R.id.rv_planogram);
        tvNoData= findViewById(R.id.tv_nodata);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        if (logFile == null)
            logFile = new LogFile(this);
    }
    private void initItemsRecylerView() {
        setCustomerLayoutManager();
        plgAdapter = new PlanogramHeaderAdapter( this, item_list);
        rvPlanogram.setAdapter(plgAdapter);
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
    public void onBackPressed() {
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        getItemData();
    }
    private void action() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void getItemData() {
        try{
            if(fromPage.equals("ahHome")) {
                customer_id = "";
                cseID = "";
            }
            else {
                cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            }

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetPlanogramHeaderPHP)
                        .setTag(GetPlanogramHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.GetPlanogramHeaderKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id,cseID})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            }else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }



    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetPlanogramHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    plgAdapter.notifyDataSetChanged();

                } else {
                    try {
                        tvNoData.setVisibility(View.GONE);
                        item_list.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetPlanogramHeaderJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            PlanogramsDataModel model = new PlanogramsDataModel();
                            model.setPlg_ID(res[i][0]);
                            model.setPlg_Code(res[i][1]);
                            if (languageManager.getLang().equals("en")) {
                                model.setPlg_Name(res[i][2]);
                                model.setCus_Name(res[i][4]);

                            }else
                            {
                                model.setPlg_Name(res[i][6]);
                                model.setCus_Name(res[i][7]);

                            }
                            model.setCus_Code(res[i][3]);
                            model.setDate(res[i][5]);
                            model.setCus_Id(res[i][8]);
                            model.setPlg_Img(res[i][9]);
                            model.setRemarks(res[i][10]);
//                            model.setPlt_Img(res[i][11]);
                            if (res[i][11] != null && !res[i][11].isEmpty()) {
                                String[] images = res[i][11].split(",");
                                Log.d("DEBUG", "Total images extracted: " + images.length); // Check how many images are extracted
                                model.setHeaderImage(res[i][11]); // Ensure all image URLs are stored
                            }

                            item_list.add(model);
                        }
                        plgAdapter.notifyDataSetChanged();
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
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

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(true)
                .show();
    }
}