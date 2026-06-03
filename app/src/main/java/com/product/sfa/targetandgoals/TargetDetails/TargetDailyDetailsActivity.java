package com.product.sfa.targetandgoals.TargetDetails;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.TargetGoalsArrayList;
import com.product.sfa.customer.customeroperation.inventory.selectitem.ProductPriceModel;
import com.product.sfa.customer.customeroperation.inventory.selectitem.TargetDetailsItemsAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.PackageDetailsPHP;
import static com.product.sfa.utils.volley.Constants.PackageDetailsRequestKeys;
import static com.product.sfa.utils.volley.Constants.PackageDetailsTag;

public class TargetDailyDetailsActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack {
    private ArrayList<TargetGoalsArrayList> package_list = new ArrayList<>();
    private ArrayList<ProductPriceModel> item_list = new ArrayList<>();
    ProgressBar progressBar;
    RecyclerView rvItems,rvTargets;
    View albView;
    ImageView ivBack;
    RelativeLayout rl_title,rlBack;
    TextView tvActivityTitle,tvItemCount;
    String targetAmt,AcheivedAmt,RemainingAmt,RemainingAmt1,AcheivedAmtPerc,RemainingAmtPerc,targetQty,AcheivedQty,RemainingQty,RemainingQty1,AcheivedQtyPerc,RemainingQtyPerc,PackageName,tphID;
    String mtdGapAmt,mtdGapQty;
    private LogFile logFile;
    TextView tvPackageName, tvNoOfItems,tvTargetAmt,tvAcheivedAmt,tvAcheivedAmtPercent,tvRemainingAmt,tvRemainingAmt1,tvRemainingQty,tvRemainingQty1;
    TextView tvTargetQty,tvAcheivedQty,tvAcheivedQtyPercent,tvRemainingAmtPercent,tvRemainingQtyPercent,tvMtdGapAmt,tvMtdGapQty;
    LinearLayout liTargetGoals;
    private TargetDetailsItemsAdapter targetItemsAdapter;
    private TargetDetailDailyAdapter targetAndGoalsAdapter;
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_target_daily_details);

        getIntentValues();
        cast();
        initValuesToValues();
        initCustomerRecyclerView();
        getItemsData();
        listeners();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void initValuesToValues() {
        tvActivityTitle.setText(getResources().getString(R.string.PackageName));
        tvTargetAmt.setText(targetAmt);
        tvAcheivedAmt.setText(AcheivedAmt);
        tvRemainingAmt.setText(RemainingAmt);
        tvRemainingAmt1.setText(RemainingAmt1);
        tvAcheivedAmtPercent.setText(AcheivedAmtPerc+"%");
        tvRemainingAmtPercent.setText(RemainingAmtPerc+"%");
        tvTargetQty.setText(targetQty);
        tvAcheivedQty.setText(AcheivedQty);
        tvRemainingQty.setText(RemainingQty);
        tvRemainingQty1.setText(RemainingQty1);
        tvAcheivedQtyPercent.setText(AcheivedQtyPerc+"%");
        tvRemainingQtyPercent.setText(RemainingQtyPerc+"%");
        tvMtdGapAmt.setText(mtdGapAmt+"%");
        tvMtdGapQty.setText(mtdGapQty+"%");
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("targetAmt")) {
            targetAmt = getIntent().getStringExtra("targetAmt");
            AcheivedAmt = getIntent().getStringExtra("AcheivedAmt");
            RemainingAmt = getIntent().getStringExtra("RemainingAmt");
            RemainingAmt1 = getIntent().getStringExtra("RemainingAmt1");
            AcheivedAmtPerc = getIntent().getStringExtra("AcheivedAmtPerc");
            RemainingAmtPerc = getIntent().getStringExtra("RemainingAmtPerc");
            targetQty = getIntent().getStringExtra("targetQty");
            AcheivedQty = getIntent().getStringExtra("AcheivedQty");
            RemainingQty = getIntent().getStringExtra("RemainingQty");
            RemainingQty1 = getIntent().getStringExtra("RemainingQty1");
            AcheivedQtyPerc = getIntent().getStringExtra("AcheivedQtyPerc");
            RemainingQtyPerc = getIntent().getStringExtra("RemainingQtyPerc");
            PackageName = getIntent().getStringExtra("PackageName");
            tphID = getIntent().getStringExtra("tphID");
            mtdGapAmt = getIntent().getStringExtra("mtdGapAmt");
            mtdGapQty = getIntent().getStringExtra("mtdGapQty");
        }
        else {
            throw new RuntimeException("No amount has been send via intent");
        }
    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        targetAmt = savedInstanceState.getString("targetAmt");
        AcheivedAmt = savedInstanceState.getString("AcheivedAmt");
        RemainingAmt = savedInstanceState.getString("RemainingAmt");
        AcheivedAmtPerc = savedInstanceState.getString("AcheivedAmtPerc");
        RemainingAmtPerc = savedInstanceState.getString("RemainingAmtPerc");
        targetQty = savedInstanceState.getString("targetQty");
        AcheivedQty = savedInstanceState.getString("AcheivedQty");
        RemainingQty = savedInstanceState.getString("RemainingQty");
        AcheivedQtyPerc = savedInstanceState.getString("AcheivedQtyPerc");
        RemainingQtyPerc = savedInstanceState.getString("RemainingQtyPerc");
        PackageName = savedInstanceState.getString("PackageName");
        tphID = savedInstanceState.getString("tphID");
        mtdGapAmt = savedInstanceState.getString("mtdGapAmt");
        mtdGapQty = savedInstanceState.getString("mtdGapQty");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("targetAmt", targetAmt);
        outState.putString("AcheivedAmt", AcheivedAmt);
        outState.putString("RemainingAmt", RemainingAmt);
        outState.putString("AcheivedAmtPerc", AcheivedAmtPerc);
        outState.putString("RemainingAmtPerc", RemainingAmtPerc);
        outState.putString("targetQty", targetQty);
        outState.putString("AcheivedQty", AcheivedQty);
        outState.putString("RemainingQty", RemainingQty);
        outState.putString("AcheivedQtyPerc", AcheivedQtyPerc);
        outState.putString("RemainingQtyPerc", RemainingQtyPerc);
        outState.putString("PackageName", PackageName);
        outState.putString("tphID", tphID);
        outState.putString("mtdGapAmt", mtdGapAmt);
        outState.putString("mtdGapQty", mtdGapQty);


    }
    private void getItemsData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + PackageDetailsPHP)
                    .setListener(this)
                    .setKeys(PackageDetailsRequestKeys)
                    .setValues(new String[]{tphID, getString(R.string.datakey)})
                    .setTag(PackageDetailsTag)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }


    private void cast() {
        albView = findViewById(R.id.abl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvItemCount = findViewById(R.id.tv_daily_target_item_count);
        rl_title = albView.findViewById(R.id.rl_title);
            tvTargetAmt = findViewById(R.id.tv_target_amount_target_goals);
            tvAcheivedAmt = findViewById(R.id.tv_acheived_amount_target_goals);
            tvAcheivedAmtPercent = findViewById(R.id.tv_acheived_amt_percent_target_goals);
            tvTargetQty = findViewById(R.id.tv_target_qty_target_goals);
            tvAcheivedQty = findViewById(R.id.tv_acheived_quantity_target_goals);
            tvAcheivedQtyPercent = findViewById(R.id.tv_acheived_qty_percent_target_goals);
            tvRemainingAmt = findViewById(R.id.tv_remaining_amount_target_goals);
            tvRemainingAmt1 = findViewById(R.id.tv_remaining_amount_target_goals1);
            tvRemainingAmtPercent = findViewById(R.id.tv_remaining_amt_percent_target_goals);
            tvRemainingQty = findViewById(R.id.tv_remaining_quantity_target_goal);
            tvRemainingQty1 = findViewById(R.id.tv_remaining_quantity_target_goal1);
            tvRemainingQtyPercent = findViewById(R.id.tv_remaining_qty_percent_target_goals);
        tvMtdGapAmt = findViewById(R.id.tv_remaining_amt_percent_target_goals_adapter1);
        tvMtdGapQty = findViewById(R.id.tv_remaining_qty_percent_target_goals1);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
          languageManager = new LanguageManager(this);

    }


    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_daily_target_details_items);

        rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        targetItemsAdapter = new TargetDetailsItemsAdapter(this, item_list);
        rvItems.setAdapter(targetItemsAdapter);
    }

    private void clearData() {
        item_list.clear();
        targetItemsAdapter.notifyDataSetChanged();
    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {

        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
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
//        if (String.valueOf(tag).equals(Constants.PackageSummaryTag)) {
//            if (response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
//                if (logFile != null) {
//                    logFile.generateHeadLineLog(Constants.PackageSummaryPHP);
//                    logFile.generateKeyValueLog("Response", response);
//                }
//            } else {
////                tvNoData.setVisibility(View.GONE);
//                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.PackageSummaryJson, Constants.JSON_ARRAY_RESULT);
//                if (res.length > 0) {
//                    clearData();
//                    for (int i = 0; i < res.length; i++) {
//                        TargetGoalsArrayList model = new TargetGoalsArrayList();
//                        model.setPackageName(res[i][0]);
//                        model.setTrgtQty(res[i][1]);
//                        model.setTrgtAmount(res[i][2]);
//                        model.setAcheivedQty(res[i][3]);
//                        model.setAcheivedAmt(res[i][4]);
//                        model.setNumOfItems(res[i][5]);
//                        model.setAcheivedAmtPercent(res[i][6]);
//                        model.setAcheivedQtyPercent(res[i][7]);
//                        model.setRemainingAmt(res[i][9]);
//                        model.setRemainingQty(res[i][8]);
//                        model.setRemainigAmtPercent(res[i][10]);
//                        model.setRemainingQtyPercent(res[i][11]);
//                        package_list.add(model);
//                    }
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
//                    targetAndGoalsAdapter.notifyDataSetChanged();
//                } else {
//                    if (logFile != null) {
//                        logFile.generateHeadLineLog(Constants.PackageSummaryPHP);
//                        logFile.generateKeyValueLog("Response", response);
//
//                    }
//                }
//            }
//        }
         if(String.valueOf(tag).equals(PackageDetailsTag)){
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(PackageDetailsPHP);
                    logFile.generateKeyValueLog("Response", response);
                }
            } else {
//                tvNoData.setVisibility(View.GONE);
                try {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.PackageDetailsJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        clearData();
                        for (int i = 0; i < res.length; i++) {
                            ProductPriceModel model = new ProductPriceModel();
                            model.setCode(res[i][0]);
                            if (languageManager.getLang().equals("en")) {
                                model.setProductName(res[i][1]);
                                model.setCategory(res[i][2]);
                                model.setSubCategory(res[i][3]);
                                model.setBrand(res[i][4]);
                            } else {
                                model.setProductName(res[i][7]);
                                model.setCategory(res[i][8]);
                                model.setSubCategory(res[i][9]);
                                model.setBrand(res[i][10]);
                            }

                            item_list.add(model);
                        }
                        tvItemCount.setText(String.valueOf(item_list.size()));
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        targetItemsAdapter.notifyDataSetChanged();
                    } else {

                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.PackageDetailsPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
//        if (String.valueOf(tag).equals(PackageSummaryTag)) {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
//            if (logFile != null) {
//                logFile.generateHeadLineLog(Constants.PackageSummaryPHP);
//                logFile.generateKeyValueLog("Response", errorMessage);
//
//            }
//            showAlertDialog("Alert", errorMessage, "OK", "", "", null);
//        }
        if (String.valueOf(tag).equals(PackageDetailsTag)) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(PackageDetailsPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
    }
}