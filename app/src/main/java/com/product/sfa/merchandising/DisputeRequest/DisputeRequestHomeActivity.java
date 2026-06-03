package com.product.sfa.merchandising.DisputeRequest;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.DisputeRequest.DisputeRequestCompleted.DisputeRequestCompletedActivity;
import com.product.sfa.merchandising.DisputeRequest.DisputeRequestForm.DisputeRequestFormActivity;

import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.CompletedDisputeReqHeaderDataTag;
import static com.product.sfa.utils.volley.Constants.DisputeReqHeaderDataPHP;
import static com.product.sfa.utils.volley.Constants.DisputeReqHeaderDataRequestKeys;
import static com.product.sfa.utils.volley.Constants.DisputeReqHeaderDataTag;
import static com.product.sfa.utils.volley.Constants.OutstandingInvoiceTag;

public class DisputeRequestHomeActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack ,CustomAlertDialog.OnAlertButtonClickListeners{
    private RecyclerView rvOpenRequest;
    ImageView ivBack,ivMenu;
    TextView tvActivityTitle, tvAddNew, tvArCount, tvArAmount, tvAmount;
    RelativeLayout rl_title, relAddNewCollection, rlBack;
    View albView,viewPopUp;
    ProgressBar progressBar;
    String transaction_id;

    String pid_pih_ID = "nodata",customer_id;
    String RequestID;
    private DisputeRequestHomeAdapter disputeRequestHomeAdapter;
    private ArrayList<DisputeRequestHomeModel> requestList = new ArrayList<>();

    String[] itemName = {"2000.00", "4521.00", "5524.00", "1545.00"};
    String[] itemCode = {"IC35826", "IC35827", "IC35828", "IC35829"};
    String[] itemLabel = {"Invoice", "Other", "Invoice", "Other"};
    Animation fadeInAnimation;
    private LogFile logFile;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_dispute_request_home);
            cast();
            getIntentValues();
            initValuesToViews();
            initItemsRecyclerView();
            listners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    protected void onResume() {
        getItemData();
        super.onResume();
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_DisputeRequest);
            ivBack = albView.findViewById(R.id.iv_back);
            ivMenu = albView.findViewById(R.id.iv_menu);

            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            tvArCount = findViewById(R.id.tv_ar_collection_count_ar_collection_home);
            tvArAmount = findViewById(R.id.tv_collected_total_ar_collection_home);
            relAddNewCollection = findViewById(R.id.rl_add_ar_collection_home);
            progressBar = new ProgressBar(this);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
            if (logFile == null)
                logFile = new LogFile(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.dispute_request));
        ivMenu.setVisibility(View.VISIBLE);

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {

            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
        }
    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);

    }


    private void getItemData() {

//        for(int i=0;i< itemName.length;i++)
//        {
//            DisputeRequestHomeModel model = new DisputeRequestHomeModel();
//
//            model.setTvRequestNum(itemName[i]);
//            model.setTvDrAmount(itemCode[i]);
//            model.setTvInvoice(itemLabel[i]);
//
//            requestList.add(model); //saving data into arraylist
//
//        }
//        disputeRequestHomeAdapter.notifyDataSetChanged(); //notify to the adapater

        try {
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
//                progressBar.setCancelable(false);
//                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + DisputeReqHeaderDataPHP)
                        .setKeys(DisputeReqHeaderDataRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId()})
                        .setTag(DisputeReqHeaderDataTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog("", getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "");
            }
        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
//            progressBar.dismiss();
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


    private void initItemsRecyclerView() {
        try {
            rvOpenRequest = findViewById(R.id.rv_add_open_request_home);
            setCustomerLayoutManager();
            disputeRequestHomeAdapter = new DisputeRequestHomeAdapter(this, requestList, customer_id);
            rvOpenRequest.setAdapter(disputeRequestHomeAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void setCustomerLayoutManager() {
        rvOpenRequest.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void listners() {
        try {

            rlBack.setOnClickListener(view -> {
                finish();


            });
            relAddNewCollection.setOnClickListener(view -> {
                relAddNewCollection.startAnimation(fadeInAnimation);


                Intent intent = new Intent(DisputeRequestHomeActivity.this, DisputeRequestFormActivity.class);
                intent.putExtra("FromPage", "customerOperation");
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("pid_pih_ID", pid_pih_ID);

                startActivity(intent);
            });
            ivMenu.setOnClickListener(v -> {
                PopupMenu menuObject = new PopupMenu(this, v);

                menuObject.inflate(R.menu.dispute_request_completed);

                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {

                            case R.id.View_completeRequests:
                                Intent intent = new Intent(DisputeRequestHomeActivity.this, DisputeRequestCompletedActivity.class);
//                            intent.putExtra("customer_id",customerId);
                                startActivity(intent);
                        }
                        return true;
                    }
                });
                menuObject.show();


            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case DisputeReqHeaderDataTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
//                        if (progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
                        requestList.clear();
                        tvArCount.setVisibility(View.VISIBLE);
                        disputeRequestHomeAdapter.notifyDataSetChanged();
                    } else {
                        try {
                            tvArCount.setVisibility(View.VISIBLE);

                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.DisputeReqHeaderDataJson, Constants.JSON_ARRAY_RESULT);

                            requestList.clear();

                            for (int i = 0; i < res.length; i++) {

                                DisputeRequestHomeModel model = new DisputeRequestHomeModel();
                                model.setRequestID(res[i][0]);
                                model.setRequestNumber(res[i][1]);
                                model.setRot_ID(res[i][2]);
                                model.setCus_ID(res[i][3]);
                                model.setOtherInfo(res[i][4]);
                                model.setRemark(res[i][5]);
                                model.setImage(res[i][6]);
                                model.setAmount(res[i][7]);
                                model.setType(res[i][8]);
                                model.setCreatedDate(res[i][9]);
                                model.setStatus(res[i][10]);

                                if (res[i][3].equals(customer_id))
                                    requestList.add(model);
                            }
                            disputeRequestHomeAdapter.notifyDataSetChanged();
                            tvArCount.setText(String.valueOf(requestList.size()));
//                        progressBar.dismiss();
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.DisputeReqHeaderDataPHP);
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == DisputeReqHeaderDataTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.DisputeReqHeaderDataPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), DisputeReqHeaderDataTag);
        }

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}