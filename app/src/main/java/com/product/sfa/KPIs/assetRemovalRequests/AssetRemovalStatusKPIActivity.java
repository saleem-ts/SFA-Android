package com.product.sfa.KPIs.assetRemovalRequests;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch.AddBatchManualResReturnActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch.RestrictedReturnInvoiceNewListingActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalStatusCountKPIKeys;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalStatusCountKPIPHP;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalStatusCountKPITag;
import static com.product.sfa.utils.volley.Constants.SelAssetLODataInAHTag;
import static com.product.sfa.utils.volley.Constants.settlementTotalPHP;
import static com.product.sfa.utils.volley.Constants.settlementTotalRequestKeys;
import static com.product.sfa.utils.volley.Constants.settlementTotalTag;

public class AssetRemovalStatusKPIActivity extends AppCompatActivity implements  CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    ImageView ivBack;
    RelativeLayout rl_title,rlBack;
    TextView tvTodayAssignedCount,tvAssignedCount,tvNotCollectedCount,tvNotCollectedCusCount,tvCollectedCount,tvCollectedCusCount,
    tvLoDoneCount,tvLoDoneCusCount,tvLoPendingCount,tvLoPendingCusCount;
    TextView tvActivityTitle;
    CardView cvtodayassigned,cvnotcollected,cvcollected,cvloadoutdone,cvloadoutpending;
    View albView;
    ProgressBar progressBar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asset_removal_status_kpiactivity);
        cast();
        initValuesToViews();
        getcustomerdata();
        listener();
        } catch (Exception ex) {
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

    private void getcustomerdata() {
        try{

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetAssetRemovalStatusCountKPIPHP)
                    .setListener(this)
                    .setKeys(GetAssetRemovalStatusCountKPIKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId()
                    })
                    .setTag(GetAssetRemovalStatusCountKPITag)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void cast() {
        albView = findViewById(R.id.abl_title_layout);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);

        tvTodayAssignedCount = findViewById(R.id.tv_todays_assigned_count);
        tvAssignedCount = findViewById(R.id.tv_all_customers_assigned_count);
        tvNotCollectedCount = findViewById(R.id.tv_not_collected_count);
        tvNotCollectedCusCount = findViewById(R.id.tv_visited_customers_not_collected_count);
        tvCollectedCount = findViewById(R.id.tv_collected_count);
        tvCollectedCusCount = findViewById(R.id.tv_collected_all_customers_count);
        tvLoDoneCount = findViewById(R.id.tv_lo_done_count);
        tvLoDoneCusCount = findViewById(R.id.tv_lo_visited_customers_count);
        tvLoPendingCount = findViewById(R.id.tv_lo_pending_count);
        tvLoPendingCusCount = findViewById(R.id.tv_lo_pending_all_customers_count);
        cvtodayassigned = findViewById(R.id.rl_todays_assigned);
        cvcollected = findViewById(R.id.rl_collected);
        cvnotcollected = findViewById(R.id.rl_not_collected);
        cvloadoutdone = findViewById(R.id.rl_load_out_done);
        cvloadoutpending = findViewById(R.id.rl_lo_pending);

        progressBar = new ProgressBar(this);

    }


    private void initValuesToViews() {

        tvActivityTitle.setText(getText(R.string.asset_removal_status));
    }

    private void listener() {
        try{
        rlBack.setOnClickListener(view -> {
            finish();
        });
        cvtodayassigned.setOnClickListener(view -> {
            Intent intent = new Intent(AssetRemovalStatusKPIActivity.this, AssetRemovalTodaysAssignedActivity.class);
            intent.putExtra("page", "Today");
            startActivity(intent);

        });
        cvcollected.setOnClickListener(view -> {
            Intent intent = new Intent(AssetRemovalStatusKPIActivity.this, AssetRemovalTodaysAssignedActivity.class);
            intent.putExtra("page", "collected");
            startActivity(intent);
        });
        cvnotcollected.setOnClickListener(view -> {
            Intent intent = new Intent(AssetRemovalStatusKPIActivity.this, AssetRemovalTodaysAssignedActivity.class);
            intent.putExtra("page", "notcollected");
            startActivity(intent);
        });
        cvloadoutdone.setOnClickListener(view -> {
            Intent intent = new Intent(AssetRemovalStatusKPIActivity.this, AssetRemovalTodaysAssignedActivity.class);
            intent.putExtra("page", "Ldone");
            startActivity(intent);
        });
        cvloadoutpending.setOnClickListener(view -> {
            Intent intent = new Intent(AssetRemovalStatusKPIActivity.this, AssetRemovalTodaysAssignedActivity.class);
            intent.putExtra("page", "Lpending");
            startActivity(intent);
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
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

        try{
        switch ((String) tag) {

            case GetAssetRemovalStatusCountKPITag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetAssetRemovalStatusCountKPIJson,
                            Constants.JSON_ARRAY_RESULT);

                        tvTodayAssignedCount.setText(res[0][0]);
                        tvAssignedCount.setText(res[0][1]);
                        tvCollectedCount.setText(res[0][2]);
                        tvCollectedCusCount.setText(res[0][3]);
                        tvNotCollectedCount.setText(res[0][4]);
                        tvNotCollectedCusCount.setText(res[0][5]);
                        tvLoDoneCount.setText(res[0][6]);
                        tvLoDoneCusCount.setText(res[0][7]);
                        tvLoPendingCount.setText(res[0][8]);
                        tvLoPendingCusCount.setText(res[0][9]);

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            }
            break;

        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case GetAssetRemovalStatusCountKPITag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetAssetRemovalStatusCountKPITag, null);

                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
            break;

        }
    }
}