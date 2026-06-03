package com.product.sfa.merchandisingothers.displayagreement;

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
import static com.product.sfa.utils.volley.Constants.displayAgreementHistoryKPIPHP;
import static com.product.sfa.utils.volley.Constants.displayAgreementHistoryKPITag;
import static com.product.sfa.utils.volley.Constants.displayAgreementHistoryRequestKPIKeys;
import static com.product.sfa.utils.volley.Constants.displayAgreementHistoryRequestKeys;
import static com.product.sfa.utils.volley.Constants.displayAgreementHistoryTag;
import static com.product.sfa.utils.volley.Constants.displayAgreementRequestKeys;
import static com.product.sfa.utils.volley.Constants.displayAgreementTag;

public class DisplayAgreementHomeActivity extends AppCompact implements
        CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{


    private String copPage = "customerOperation";
    private String ahPage = "ah";
    private ImageView ivBack;
    private TextView tvActivityTitle, tvCount, tvNodata;
    String customer_id, transaction_id;
    ProgressBar progressBar;
    RecyclerView rvAgreement;
    RelativeLayout rel_add,rlBack;
    private ArrayList<DisplayAgreementArrayList> item_list = new ArrayList<>();
    private  DisplayAgreementHomeAdapter displayAdapter;
    String fromPage;
    LanguageManager languageManager;
    Animation fadeInAnimation;
    private LogFile logFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display_agreement_home);
        getIntentValues();
        cast();
        initView();
        initItemsRecylerView();
        action();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (fromPage.equals(copPage)) {
            DisplayAgreementPhpCall();
        }
        else if (fromPage.equals("ahHome")){
            DisplayAgreementKPIPhpCall();
        }
        else if(fromPage.equals("kpi")){
            DisplayAgreementKPIPhpCall();
        }
        else {
            DisplayAgreementHistoryPhpCall();
        }

    }

    private void DisplayAgreementKPIPhpCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + displayAgreementHistoryKPIPHP)
                    .setKeys(displayAgreementHistoryRequestKPIKeys)
                    .setValues(new String[]{
                            StartEndDayProcessSharedPref.getUdpId(),
                            getString(R.string.datakey)
                    })
                    .setTag(displayAgreementHistoryKPITag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");

        } else {
            throw new RuntimeException(getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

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


    private void cast() {
        View ablView = findViewById(R.id.abl_customer_selection);
        ivBack = ablView.findViewById(R.id.iv_back);
        rlBack = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        tvCount = findViewById(R.id.tv_agreement_count);
        tvNodata = findViewById(R.id.tv_dah_nodata);
        rvAgreement= findViewById(R.id.rv_Agreement);
        rel_add= findViewById(R.id.rl_add_agreements);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        if (logFile == null)
            logFile = new LogFile(this);
    }

    private void initView() {
        if (fromPage.equals(copPage)) {
            tvActivityTitle.setText(getText(R.string.Display_Agreement));
            rel_add.setVisibility(View.VISIBLE);
        }
        else if(fromPage.equals("kpi")){
            tvActivityTitle.setText(getText(R.string.kpi_Display_Agreement));
            rel_add.setVisibility(View.GONE);
        }
        else {
            tvActivityTitle.setText(getText(R.string.Ah_Display_Agreement));
            rel_add.setVisibility(View.GONE);
        }

    }

    private void initItemsRecylerView() {

        setCustomerLayoutManager();
        displayAdapter = new DisplayAgreementHomeAdapter( this, item_list, fromPage);
        rvAgreement.setAdapter(displayAdapter);
    }

    private void setCustomerLayoutManager() {
        rvAgreement.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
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
        rel_add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rel_add.startAnimation(fadeInAnimation);

                Intent intent = new Intent(DisplayAgreementHomeActivity.this, DisplayAgreementHeaderActivity.class);
                intent.putExtra("customer_id",customer_id);
                intent.putExtra("transaction_id",transaction_id);
                startActivity(intent);
            }
        });
    }

    private void DisplayAgreementPhpCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.displayAgreementPHP)
                    .setKeys(displayAgreementRequestKeys)
                    .setValues(new String[]{
                            customer_id,
                            getString(R.string.datakey)
                    })
                    .setTag(displayAgreementTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void DisplayAgreementHistoryPhpCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.displayAgreementHistoryPHP)
                    .setKeys(displayAgreementHistoryRequestKeys)
                    .setValues(new String[]{
                            customer_id,
                            StartEndDayProcessSharedPref.getUdpId(),
                            getString(R.string.datakey)
                    })
                    .setTag(displayAgreementHistoryTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void DisplayAgreementHistoryPhpCallForAhHome() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.displayAgreementHistoryKPIPHP)
                    .setKeys(displayAgreementHistoryRequestKPIKeys)
                    .setValues(new String[]{
                            StartEndDayProcessSharedPref.getUdpId(),
                            getString(R.string.datakey)
                    })
                    .setTag(displayAgreementHistoryKPITag)
                    .setListener(this)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }


    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case displayAgreementTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    tvNodata.setVisibility(View.VISIBLE);
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.displayAgreementJson, Constants.JSON_ARRAY_RESULT);
                        item_list.clear();
                        for (int i = 0; i < res.length; i++) {
                            DisplayAgreementArrayList list = new DisplayAgreementArrayList();
                            list.setAgreementNumber(res[i][0]);
                            list.setDate(res[i][6]);
                            list.setAgreementId(res[i][1]);
                            if (languageManager.getLang().equals("en")) {

                                list.setApproved(res[i][2]);
                                list.setTerm(res[i][4]);
                            } else {
                                list.setApproved(res[i][3]);
                                list.setTerm(res[i][5]);
                            }

                            item_list.add(list);
                        }
                        if (item_list.size() == 0) {
                            tvNodata.setVisibility(View.VISIBLE);
                        }
                        tvCount.setText(String.valueOf(item_list.size()));
                        displayAdapter.notifyDataSetChanged();
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.displayAgreementPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            }
            break;
            case displayAgreementHistoryTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    tvNodata.setVisibility(View.VISIBLE);
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.displayAgreementHistoryJson, Constants.JSON_ARRAY_RESULT);
                        item_list.clear();
                        for (int i = 0; i < res.length; i++) {
                            DisplayAgreementArrayList list = new DisplayAgreementArrayList();
                            list.setAgreementNumber(res[i][0]);
                            list.setDate(res[i][6]);
                            if (languageManager.getLang().equals("en")) {
                                list.setApproved(res[i][2]);
                                list.setTerm(res[i][4]);
                            } else {
                                list.setApproved(res[i][3]);
                                list.setTerm(res[i][5]);
                            }
                            list.setAgreementId(res[i][1]);

                            item_list.add(list);
                        }
                        if (item_list.size() == 0) {
                            tvNodata.setVisibility(View.VISIBLE);
                        }
                        tvCount.setText(String.valueOf(item_list.size()));
                        displayAdapter.notifyDataSetChanged();
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.displayAgreementHistoryPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            }
            break;
            case displayAgreementHistoryKPITag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    tvNodata.setVisibility(View.VISIBLE);
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.displayAgreementHistoryKPIJson, Constants.JSON_ARRAY_RESULT);
                        item_list.clear();
                        for (int i = 0; i < res.length; i++) {
                            DisplayAgreementArrayList list = new DisplayAgreementArrayList();
                            list.setAgreementNumber(res[i][0]);
                            list.setDate(res[i][6]);
                            if (languageManager.getLang().equals("en")) {
                                list.setApproved(res[i][2]);
                                list.setTerm(res[i][4]);
                                list.setCusName(res[i][9]);
                            } else {
                                list.setApproved(res[i][3]);
                                list.setTerm(res[i][5]);
                                list.setCusName(res[i][10]);
                            }
                            list.setAgreementId(res[i][1]);
                            list.setCusCode(res[i][8]);

                            item_list.add(list);
                        }
                        if (item_list.size() == 0) {
                            tvNodata.setVisibility(View.VISIBLE);
                        }
                        tvCount.setText(String.valueOf(item_list.size()));
                        displayAdapter.notifyDataSetChanged();
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.displayAgreementHistoryKPIPHP);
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
        switch (String.valueOf(tag)) {

            case displayAgreementTag:{
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.displayAgreementPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                showAlertDialog(getString(R.string.alert), errorMessage,
                        getString(R.string.ok), "", "");
            }
            case displayAgreementHistoryTag: {
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.displayAgreementHistoryPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                showAlertDialog(getString(R.string.alert), errorMessage,
                        getString(R.string.ok), "", "");
            }
            case displayAgreementHistoryKPITag: {
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.displayAgreementHistoryKPIPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                showAlertDialog(getString(R.string.alert), errorMessage,
                        getString(R.string.ok), "", "");
            }
        }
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }



}