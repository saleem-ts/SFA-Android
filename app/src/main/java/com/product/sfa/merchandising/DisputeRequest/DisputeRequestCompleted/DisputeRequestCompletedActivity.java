package com.product.sfa.merchandising.DisputeRequest.DisputeRequestCompleted;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;

import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.CompletedDisputeReqDetailDataTag;
import static com.product.sfa.utils.volley.Constants.CompletedDisputeReqHeaderDataPHP;
import static com.product.sfa.utils.volley.Constants.CompletedDisputeReqHeaderDataTag;


public class DisputeRequestCompletedActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {

    View ablView;
    RelativeLayout rl_back;
    TextView tvTitle,tvRange,tvRangeCount,tvNodata;
    RecyclerView rvDisputeCompleted;

    private Spinner spinnerCat;
    ArrayList<SpinnerDataModel> spinnerCatList;
    SpinnerAdapter SpinnerCatAdapter;
    String spinner;
    ProgressBar progressBar;
    private LogFile logFile;

    private DisputeRequestCompletedAdapter disputeRequestCompletedAdapter;
    private ArrayList<DisputeRequestCompletedModel> statusList = new ArrayList<>();


    String[] itemName = {"2000.00", "4521.00", "5524.00", "1545.00"};
    String[] itemCode = {"IC35826", "IC35827", "IC35828", "IC35829"};
    String[] itemLabel = {"Invoice", "Other", "Invoice", "Other"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_dispute_request_completed);
            cast();
            initValuesToViews();
            initItemsRecyclerView();
            getItemData();
            listners();
            setSpinnerCat();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void cast() {
        try {
            ablView = findViewById(R.id.abl_customer_selection);
            tvTitle = ablView.findViewById(R.id.tv_activity_title);
            rl_back = ablView.findViewById(R.id.rl_back);

            tvRange = findViewById(R.id.tv_In_Range);
            tvRangeCount = findViewById(R.id.tv_In_Range_count);
            progressBar = new ProgressBar(this);
            tvNodata = findViewById(R.id.tv_no_data);

            spinnerCat = findViewById(R.id.sp_dispute_type);
            spinnerCatList = new ArrayList<>();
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
        tvTitle.setText(getResources().getString(R.string.completed_request));

    }
    private void initItemsRecyclerView() {
        try {
            rvDisputeCompleted = findViewById(R.id.rv_completed_request);
            setCustomerLayoutManager();
            disputeRequestCompletedAdapter = new DisputeRequestCompletedAdapter(this, statusList);
            rvDisputeCompleted.setAdapter(disputeRequestCompletedAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void setCustomerLayoutManager() {
        rvDisputeCompleted.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void getItemData() {

//        for(int i=0;i< itemName.length;i++)
//        {
//            DisputeRequestCompletedModel model = new DisputeRequestCompletedModel();
//
//            model.setDrAmount(itemName[i]);
//            model.setDrNumber(itemCode[i]);
//            model.setStatus(itemLabel[i]);
//
//            statusList.add(model); //saving data into arraylist
//
//        }
//        disputeRequestCompletedAdapter.notifyDataSetChanged(); //notify to the adapater

//        try {
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + CompletedDisputeReqHeaderDataPHP)
                        .setKeys(Constants.CompletedDisputeReqHeaderDataRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId()})
                        .setTag(CompletedDisputeReqHeaderDataTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            }
//            else {
//                showAlertDialog("", "Alert", "No internet connection",
//                        "Ok", "", "");
//            }
//        }catch (Exception e){}
            progressBar.dismiss();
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



    private void setSpinnerCat() {
        try {
            String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.Approved), getResources().getString(R.string.rejected)};
            spinnerCatList.clear();
            for (int i = 0; i < 3; i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                model.setName(sections[i]);
                model.setId(String.valueOf(i));
                spinnerCatList.add(model);
            }
            SpinnerCatAdapter = new SpinnerAdapter(DisputeRequestCompletedActivity.this, spinnerCatList);
            spinnerCat.setAdapter(SpinnerCatAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private ArrayList<DisputeRequestCompletedModel> spiner(int position) {

        ArrayList<DisputeRequestCompletedModel> spinnerList = new ArrayList<>();
        if (position == 1) {
            for (int i = 0; i < statusList.size(); i++) {
                if (statusList.get(i).getStatus().equalsIgnoreCase("A")) {
                    spinnerList.add(statusList.get(i));
                }
            }
            return spinnerList;
        }
        else if (position == 2) {
            for (int i = 0; i < statusList.size(); i++) {
                if (statusList.get(i).getStatus().equalsIgnoreCase("R")) {
                    spinnerList.add(statusList.get(i));
                }
            }
            return spinnerList;
        } else {
            return statusList;
        }

    }
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case CompletedDisputeReqHeaderDataTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
//                        if (progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
                        statusList.clear();
                        tvRangeCount.setVisibility(View.VISIBLE);
                        disputeRequestCompletedAdapter.notifyDataSetChanged();
                    } else {
                        try {
                            tvRangeCount.setVisibility(View.VISIBLE);

                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.CompletedDisputeReqHeaderDataJson, Constants.JSON_ARRAY_RESULT);

                            statusList.clear();

                            for (int i = 0; i < res.length; i++) {

                                DisputeRequestCompletedModel model = new DisputeRequestCompletedModel();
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
                                model.setResponseRemark(res[i][10]);
                                model.setStatus(res[i][11]);
                                statusList.add(model);
                            }
                            disputeRequestCompletedAdapter.notifyDataSetChanged();
                            tvRangeCount.setText(String.valueOf(statusList.size()));
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.CompletedDisputeReqHeaderDataPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
//                        progressBar.dismiss();
                    }
                }
                break;

            }
        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == CompletedDisputeReqHeaderDataTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.CompletedDisputeReqHeaderDataPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), CompletedDisputeReqHeaderDataTag);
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
    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void listners() {
        try {

            rl_back.setOnClickListener(view -> {
                finish();
            });

            spinnerCat.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    spinner = spinnerCatList.get(position).getName();
                    if (spinner.equals("All")) {
                        disputeRequestCompletedAdapter.updateList(statusList);
                    } else {
                        disputeRequestCompletedAdapter.updateList(spiner(position));
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
}