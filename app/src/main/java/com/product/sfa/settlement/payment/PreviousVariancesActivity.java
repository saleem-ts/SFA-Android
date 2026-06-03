package com.product.sfa.settlement.payment;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.settlement.arcollection.ArCollectionSettlementArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;

import static com.product.sfa.utils.volley.Constants.PreviousVariancesPHP;
import static com.product.sfa.utils.volley.Constants.PreviousVariancesRequestKeys;
import static com.product.sfa.utils.volley.Constants.PreviousVariancesTag;

public class PreviousVariancesActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,CustomAlertDialog.OnAlertButtonClickListeners {
    private RecyclerView rvPreviousVariances;
    ImageView ivBack,ivMenu;
    TextView tvActivityTitle;
    RelativeLayout rl_title, rlBack;
    View albView;
    ProgressBar progressBar;
    String customer_id;
    private PreviousVarianceAdapter previousVarianceAdapter;
    private ArrayList<ArCollectionSettlementArrayList> varianceList = new ArrayList<>();
    private LogFile logFile;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_previous_variances);
            cast();
            getIntentValues();
            initValuesToViews();
            initItemsRecyclerView();
            getItemData();
            listners();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }

//    @Override
//    protected void onResume() {
//        super.onResume();
//        getItemData();
//
//    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        ivMenu = albView.findViewById(R.id.iv_menu);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);

    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.previous_variances));
        ivMenu.setVisibility(View.INVISIBLE);

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {

            customer_id = getIntent().getStringExtra("customer_id");
        }
    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);

    }


    private void getItemData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + PreviousVariancesPHP)
                        .setKeys(PreviousVariancesRequestKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId()})
                        .setTag(PreviousVariancesTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Check_your_network), getResources().getString(R.string.ok), "", "");

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void initItemsRecyclerView() {
        rvPreviousVariances = findViewById(R.id.rv_settlement);
        setCustomerLayoutManager();
        previousVarianceAdapter = new PreviousVarianceAdapter(this, varianceList);
        rvPreviousVariances.setAdapter(previousVarianceAdapter);
    }


    private void setCustomerLayoutManager() {
        rvPreviousVariances.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void listners() {

        rlBack.setOnClickListener(view -> {
            finish();


        });
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case PreviousVariancesTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    varianceList.clear();
                    previousVarianceAdapter.notifyDataSetChanged();
                } else {

                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.PreviousVariancesJson, Constants.JSON_ARRAY_RESULT);

                        varianceList.clear();

                        for (int i = 0; i < res.length; i++) {

                            ArCollectionSettlementArrayList model = new ArCollectionSettlementArrayList();
                            model.setDateTime(res[i][1]);
                            model.setVariance(res[i][0]);

                            varianceList.add(model);
                        }
                        previousVarianceAdapter.notifyDataSetChanged();
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e){
                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.PreviousVariancesPHP);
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
        if (tag == PreviousVariancesTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}