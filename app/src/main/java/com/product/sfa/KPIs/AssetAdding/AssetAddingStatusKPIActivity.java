package com.product.sfa.KPIs.AssetAdding;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.product.sfa.KPIs.KPIsActivity;
import com.product.sfa.KPIs.standardprice.StandardPricingActivity;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetAssetAddStatusCountKpiKeys;
import static com.product.sfa.utils.volley.Constants.GetAssetAddStatusCountKpiPHP;
import static com.product.sfa.utils.volley.Constants.GetAssetAddStatusCountKpiTag;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalStatusCountKPIKeys;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalStatusCountKPIPHP;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalStatusCountKPITag;

public class AssetAddingStatusKPIActivity extends AppCompatActivity implements  CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    ImageView ivBack;
    RelativeLayout rl_title,rlBack;
    TextView tvTodayDeliveryCount,tvTodaysDeliveryAllCount,tvLiPendingCount,tvLiPendingVisitedCount,tvLiCompletedCount,tvLiCompletedAllCount,
            tvDeliveredCount,tvDeliveredVisitedCount,tvNotDeliveredCount,tvNotDeliveredAllCount,tvNotProcessedCount,tvNotProcessedVisitedCount,
            tvCarryForwardCount,tvCarryForwardAllCount,tvLODoneCount,tvLODoneVisitedCount;
    TextView tvActivityTitle;
    CardView cvTodaysDelivery,cvLiPending,cvLiCompleted,cvDelivered,cvNotDelivered,cvNotProcessed,cvCarryForward,cvLODone;
    View albView;
    ProgressBar progressBar;
    LogFile logFile;
    Animation fadeInAnimation;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asset_adding_status_kpi);
        cast();
        initValuesToViews();
        getAssetdata();
        listener();
    }
    @Override
    public void onBackPressed() {
        finish();
    }

    private void getAssetdata() {

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetAssetAddStatusCountKpiPHP)
                    .setListener(this)
                    .setKeys(GetAssetAddStatusCountKpiKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId()
                    })
                    .setTag(GetAssetAddStatusCountKpiTag)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }


    }

    private void cast() {
        albView = findViewById(R.id.abl_title_layout);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);

        tvTodayDeliveryCount = findViewById(R.id.tv_todays_assigned_count);
        tvTodaysDeliveryAllCount = findViewById(R.id.tv_all_customers_assigned_count);
        tvLiPendingCount = findViewById(R.id.tv_li_pending_count);
        tvLiPendingVisitedCount = findViewById(R.id.tv_visited_customers_li_pending_count);
        tvLiCompletedCount = findViewById(R.id.tv_li_completed_count);
        tvLiCompletedAllCount = findViewById(R.id.tv_li_completed_all_customers_count);
        tvDeliveredCount = findViewById(R.id.tv_delivered_count);
        tvDeliveredVisitedCount = findViewById(R.id.tv_delivered_customers_count);
        tvNotDeliveredCount = findViewById(R.id.tv_not_delivered_count);
        tvNotDeliveredAllCount = findViewById(R.id.tv_not_delivered_all_customers_count);
        tvNotProcessedCount = findViewById(R.id.tv_not_processed_count);
        tvNotProcessedVisitedCount = findViewById(R.id.tv_np_visited_customers_count);
        tvCarryForwardCount = findViewById(R.id.tv_carry_forward_count);
        tvCarryForwardAllCount = findViewById(R.id.tv_carry_forward_all_customers_count);
        tvLODoneCount = findViewById(R.id.tv_lo_done_count);
        tvLODoneVisitedCount = findViewById(R.id.tv_lo_done_visited_customers_count);

        cvTodaysDelivery = findViewById(R.id.rl_todays_delivery);
        cvLiPending = findViewById(R.id.rl_li_pending);
        cvLiCompleted = findViewById(R.id.rl_li_completed);
        cvDelivered = findViewById(R.id.rl_delivered);
        cvNotDelivered = findViewById(R.id.rl_not_delivered);
        cvNotProcessed = findViewById(R.id.rl_not_processed);
        cvCarryForward = findViewById(R.id.rl_carry_forward);
        cvLODone = findViewById(R.id.rl_lo_done);

        progressBar = new ProgressBar(this);
        logFile = new LogFile(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);


    }


    private void initValuesToViews() {

        tvActivityTitle.setText(getText(R.string.asset_adding_status));
    }

    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        cvTodaysDelivery.setOnClickListener(v -> {
            cvTodaysDelivery.startAnimation(fadeInAnimation);

            Intent intent = new Intent(AssetAddingStatusKPIActivity.this, AssetAddingDetailKpiActivity.class);
            intent.putExtra("fromPage","TD");
            startActivity(intent);
        });
        cvLiPending.setOnClickListener(v -> {
            cvLiPending.startAnimation(fadeInAnimation);

            Intent intent = new Intent(AssetAddingStatusKPIActivity.this, AssetAddingDetailKpiActivity.class);
            intent.putExtra("fromPage","LIP");
            startActivity(intent);
        });
        cvLiCompleted.setOnClickListener(v -> {
            cvLiCompleted.startAnimation(fadeInAnimation);

            Intent intent = new Intent(AssetAddingStatusKPIActivity.this, AssetAddingDetailKpiActivity.class);
            intent.putExtra("fromPage","LIC");
            startActivity(intent);
        });
        cvDelivered.setOnClickListener(v -> {
            cvDelivered.startAnimation(fadeInAnimation);

            Intent intent = new Intent(AssetAddingStatusKPIActivity.this, AssetAddingDetailKpiActivity.class);
            intent.putExtra("fromPage","D");
            startActivity(intent);
        });
        cvNotDelivered.setOnClickListener(v -> {
            cvNotDelivered.startAnimation(fadeInAnimation);

            Intent intent = new Intent(AssetAddingStatusKPIActivity.this, AssetAddingDetailKpiActivity.class);
            intent.putExtra("fromPage","ND");
            startActivity(intent);
        });
        cvNotProcessed.setOnClickListener(v -> {
            cvNotProcessed.startAnimation(fadeInAnimation);

            Intent intent = new Intent(AssetAddingStatusKPIActivity.this, AssetAddingDetailKpiActivity.class);
            intent.putExtra("fromPage","NP");
            startActivity(intent);
        });
        cvCarryForward.setOnClickListener(v -> {
            cvCarryForward.startAnimation(fadeInAnimation);

            Intent intent = new Intent(AssetAddingStatusKPIActivity.this, AssetAddingDetailKpiActivity.class);
            intent.putExtra("fromPage","CF");
            startActivity(intent);
        });
        cvLODone.setOnClickListener(v -> {
            cvLODone.startAnimation(fadeInAnimation);

            Intent intent = new Intent(AssetAddingStatusKPIActivity.this, AssetAddingDetailKpiActivity.class);
            intent.putExtra("fromPage","LOD");
            startActivity(intent);
        });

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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {

            case GetAssetAddStatusCountKpiTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetAssetAddStatusCountKpiJson,
                            Constants.JSON_ARRAY_RESULT);

                    tvTodayDeliveryCount.setText(res[0][0]);
                    tvTodaysDeliveryAllCount.setText(res[0][1]);
                    tvLiPendingCount.setText(res[0][2]);
                    tvLiPendingVisitedCount.setText(res[0][3]);
                    tvLiCompletedCount.setText(res[0][4]);
                    tvLiCompletedAllCount.setText(res[0][5]);
                    tvDeliveredCount.setText(res[0][6]);
                    tvDeliveredVisitedCount.setText(res[0][7]);
                    tvNotDeliveredCount.setText(res[0][8]);
                    tvNotDeliveredAllCount.setText(res[0][9]);
                    tvNotProcessedCount.setText(res[0][10]);
                    tvNotProcessedVisitedCount.setText(res[0][11]);
                    tvCarryForwardCount.setText(res[0][12]);
                    tvCarryForwardAllCount.setText(res[0][13]);
                    tvLODoneCount.setText(res[0][14]);
                    tvLODoneVisitedCount.setText(res[0][15]);

                    if (progressBar != null && progressBar.isShowing() ) {
                        progressBar.dismiss();
                    }
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case GetAssetAddStatusCountKpiTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetAssetAddStatusCountKpiTag, null);
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.GetAssetAddStatusCountKpiTag);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
            }
            break;

        }
    }
}