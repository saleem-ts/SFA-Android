package com.product.sfa.customer.customeroperation.KPI.lastvisit.arheaderlv.ardetaillv;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.arheaderlv.ARCollectionLastVisitAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.model.ARCollectionDetailDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.lastVisitDetailArPHP;
import static com.product.sfa.utils.volley.Constants.lastVisitDetailArRequestKeys;
import static com.product.sfa.utils.volley.Constants.lastVisitDetailArTag;

public class ARLastVisitDetailActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<ARCollectionDetailDataModel> arlist = new ArrayList<>();
    ImageView ivBack;
    RelativeLayout rl_title,rlBack;
    private RecyclerView rvArList;
    TextView tvActivityTitle, tvTransactionId, tvDate, tvTime, tvTotalCollectionAmt, tvMode, tvBankName, tvChequeNoVal, tvChequeDateVal, tvDivide1, tvDivider2,
            tvBank, tvChequeNo, tvChequeDate, tvNoData, tvPreviewImage;
    View albView;
    ProgressBar progressBar;
    String transactionId, date, time, chequeNo, chequeDate, bankName, paymentMode, collectedAmount, totalCollectedAmt, arhId,page,image;
    private ARCollectionLastVisitAdapter ar_collection_ItemsAdapter;
    private LogFile logFile;


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_a_r_last_visit_detail);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getLastVisitDetailData();
            listener();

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


    private void getIntentValues() {
        if (getIntent().hasExtra("transaction_id")) {
            transactionId = getIntent().getStringExtra("transaction_id");
            date = getIntent().getStringExtra("date");
            time = getIntent().getStringExtra("time");
            paymentMode = getIntent().getStringExtra("mode");
            bankName = getIntent().getStringExtra("bankname");
            chequeNo = getIntent().getStringExtra("chequeno");
            chequeDate = getIntent().getStringExtra("chequedate");
            collectedAmount = getIntent().getStringExtra("collectedamount");
            arhId = getIntent().getStringExtra("arhId");
            page = getIntent().getStringExtra("page");
            image = getIntent().getStringExtra("image");


        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        transactionId = savedInstanceState.getString("transaction_id");
        date = savedInstanceState.getString("date");
        time = savedInstanceState.getString("time");
        paymentMode = savedInstanceState.getString("mode");
        bankName = savedInstanceState.getString("bankname");
        chequeNo = savedInstanceState.getString("chequeno");
        chequeDate = savedInstanceState.getString("chequedate");
        collectedAmount = savedInstanceState.getString("collectedamount");
        arhId = savedInstanceState.getString("arhId");
        page = savedInstanceState.getString("page");
        image = savedInstanceState.getString("image");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("transaction_id", transactionId);
        outState.putString("date", date);
        outState.putString("time", time);
        outState.putString("mode", paymentMode);
        outState.putString("bankname", bankName);
        outState.putString("chequeno", chequeNo);
        outState.putString("chequedate", chequeDate);
        outState.putString("collectedamount", collectedAmount);
        outState.putString("arhId", arhId);
        outState.putString("page", page);
        outState.putString("image", image);
    }

    private void getLastVisitDetailData() {
        try {

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + lastVisitDetailArPHP)
                        .setListener(this)
                        .setKeys(lastVisitDetailArRequestKeys)
                        .setValues(new String[]{arhId, getString(R.string.datakey)})
                        .setTag(lastVisitDetailArTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "", null);
            }

            tvBankName.setText(" : " + bankName);
            tvChequeNoVal.setText(" : " + chequeNo);
            tvChequeDateVal.setText(chequeDate);
            tvTime.setVisibility(View.VISIBLE);
            tvDate.setText(date);
            tvTime.setText(time);
            tvTransactionId.setText(transactionId);
            totalCollectedAmt = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(collectedAmount));
            Loggable.d("date", " " + totalCollectedAmt);
            tvTotalCollectionAmt.setText(" : " + totalCollectedAmt);
            if (paymentMode.equals("Cash")) {
                tvMode.setText(getText(R.string.cashh));
                tvBank.setVisibility(View.GONE);
                tvChequeNo.setVisibility(View.GONE);
                tvChequeDate.setVisibility(View.GONE);
                tvBankName.setVisibility(View.GONE);
                tvChequeDateVal.setVisibility(View.GONE);
                tvChequeNoVal.setVisibility(View.GONE);
//            tvPreviewImage.setVisibility(View.GONE);
            } else {
                tvMode.setText(getText(R.string.chequee));
                tvBank.setVisibility(View.VISIBLE);
                tvChequeNo.setVisibility(View.VISIBLE);
                tvChequeDate.setVisibility(View.VISIBLE);
                tvBankName.setVisibility(View.VISIBLE);
                tvChequeDateVal.setVisibility(View.VISIBLE);
                tvChequeNoVal.setVisibility(View.VISIBLE);
                tvPreviewImage.setVisibility(View.VISIBLE);
            }

            if (arlist.size() > 0) {
                tvNoData.setVisibility(View.GONE);
            } else {
                tvNoData.setVisibility(View.VISIBLE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvTransactionId = findViewById(R.id.tv_transaction_id_ar_collection_last_visit_details);
            tvDate = findViewById(R.id.tv_date_ar_collection_last_visit_details);
            tvTime = findViewById(R.id.tv_time_ar_collection_last_visit_details);
            tvTotalCollectionAmt = findViewById(R.id.tv_total_ar_amount_ar_collection_last_visit_details);
            tvMode = findViewById(R.id.tv_mode_value_ar_collection_last_visit_details);
            tvBankName = findViewById(R.id.tv_bank_name_ar_collection_last_visit_details);
            tvNoData = findViewById(R.id.tv_nodata_ar_collection_last_visit_details);
            tvChequeNoVal = findViewById(R.id.tv_cheque_no_ar_collection_last_visit_details);
            tvChequeDateVal = findViewById(R.id.tv_check_date_value_ar_collection_last_visit_details);
            tvChequeNo = findViewById(R.id.tv_cheque_ar_collection_last_visit_details);
            tvChequeDate = findViewById(R.id.tv_check_date_ar_collection_last_visit_details);
            tvBank = findViewById(R.id.tv_bank_ar_collection_last_visit_details);
            tvPreviewImage = findViewById(R.id.tv_prev_img_ar_collection_last_visit_details);
            rvArList = findViewById(R.id.rv_items_last_visit_details);
            rl_title = albView.findViewById(R.id.rl_title);
            new DismissKeyboard(this, findViewById(R.id.rl_ar_collection_last_visit_details));
            progressBar = new ProgressBar(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void initValuesToViews() {
        try {
            if (page.equals("arLastVisit")) {
                tvActivityTitle.setText(getResources().getString(R.string.Last_Visit));
            } else if (page.equals("arLastThirty")) {
                tvActivityTitle.setText(getResources().getString(R.string.Last_Thirty));
            } else if (page.equals("arMonthTillDate")) {
                tvActivityTitle.setText(getResources().getString(R.string.Month_Till_Date));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void initCustomerRecyclerView() {
        try {
            setCustomerLayoutManager();
            ar_collection_ItemsAdapter = new ARCollectionLastVisitAdapter(this, arlist);
            rvArList.setAdapter(ar_collection_ItemsAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private void setCustomerLayoutManager() {
        rvArList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData() {
        arlist.clear();
        ar_collection_ItemsAdapter.notifyDataSetChanged();
    }

    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
            tvPreviewImage.setOnClickListener(v -> {
                if (image != null && !image.isEmpty()) {
                    // Image is available, so show it in the dialog
                    ImageDialogFragment imageDialogFragment = new ImageDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("image", image);
                    imageDialogFragment.setArguments(bundle);
                    imageDialogFragment.show(getSupportFragmentManager(), "showImage");
                } else {
                    // Show an alert if image is null or empty
                    showAlertDialog(
                            "",
                            getResources().getString(R.string.Image_not_found),
                            getResources().getString(R.string.ok),
                            "", "", ""
                    );
                }
            });
        }
        catch (Exception ex) {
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
        try {
            if (String.valueOf(tag).equals(Constants.lastVisitDetailArTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.lastVisitDetailArPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.lastVisitDetailArJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        tvNoData.setVisibility(View.GONE);
                        clearData();
                        for (int i = 0; i < res.length; i++) {
                            ARCollectionDetailDataModel model = new ARCollectionDetailDataModel();
                            model.setInvNumber(res[i][0]);
                            model.setAllocatedAmt(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][1]))));
                            model.setInvAmt(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][2]))));
                            model.setInvDate(res[i][3]);
                            arlist.add(model);

                        }
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        ar_collection_ItemsAdapter.notifyDataSetChanged();
                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.lastVisitDetailArPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                    }
                }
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
        if (String.valueOf(tag).equals(lastVisitDetailArTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(Constants.lastVisitDetailArPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
    }
}