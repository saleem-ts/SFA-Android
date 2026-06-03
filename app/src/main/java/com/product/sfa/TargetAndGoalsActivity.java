package com.product.sfa;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.PackageSummaryPHP;
import static com.product.sfa.utils.volley.Constants.PackageSummaryRequestKeys;
import static com.product.sfa.utils.volley.Constants.PackageSummaryTag;


public class TargetAndGoalsActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    private ArrayList<TargetGoalsArrayList> targetGoalsArrayLists = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack;
    TextView tvActivityTitle,tvNoData;
    ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    View albView;
    private TargetAndGoalsAdapter targetAndGoalsAdapter;
    private LogFile logFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification);

        cast();
        initCustomerRecyclerView();
        getTargetdata();
        initValuesToViews();
        listeners();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }

    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void getTargetdata(){
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + PackageSummaryPHP)
                    .setListener(this)
                    .setKeys(PackageSummaryRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),getString(R.string.datakey)})
                    .setTag(PackageSummaryTag)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }


    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvNoData = findViewById(R.id.tv_nodata_notification);
        progressBar = new ProgressBar(this);
        rl_title = albView.findViewById(R.id.rl_title);
        new DismissKeyboard(this, findViewById(R.id.rl_notification));


    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.Targets_nd_Goals));
    }


    private void initCustomerRecyclerView () {
        rvItems = findViewById(R.id.rv_notification);
        setCustomerLayoutManager();
        targetAndGoalsAdapter = new TargetAndGoalsAdapter( this, targetGoalsArrayLists);
        rvItems.setAdapter(targetAndGoalsAdapter);
    }


    private void setCustomerLayoutManager () {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void clearData(){
        targetGoalsArrayLists.clear();
        targetAndGoalsAdapter.notifyDataSetChanged();
    }
    private void listeners(){
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }

    private void showAlertDialog (String title, String description, String postiveBtn, String negtiveBtn, String tag,Object supplementaryValues){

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
        if (String.valueOf(tag).equals(Constants.PackageSummaryTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.PackageSummaryPHP);
                    logFile.generateKeyValueLog("Response", response);
                }
                tvNoData.setVisibility(View.VISIBLE);
            } else {
//                tvNoData.setVisibility(View.GONE);
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.PackageSummaryJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    clearData();
                    for (int i = 0; i < res.length; i++) {
                        TargetGoalsArrayList model = new TargetGoalsArrayList();
                        model.setPackageName(res[i][0]);
                        model.setTrgtQty(res[i][1]);
                        model.setTrgtAmount(res[i][2]);
                        model.setAcheivedQty(res[i][3]);
                        model.setAcheivedAmt(res[i][4]);
                        model.setNumOfItems(res[i][5]);
                        model.setAcheivedAmtPercent(res[i][6]);
                        model.setAcheivedQtyPercent(res[i][7]);
                        targetGoalsArrayLists.add(model);
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    targetAndGoalsAdapter.notifyDataSetChanged();
                } else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.PackageSummaryPHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                }
            }
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(PackageSummaryTag)){
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.PackageSummaryPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
    }
}