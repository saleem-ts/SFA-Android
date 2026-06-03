package com.product.sfa.completedCreditnote;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetPreviousCNRPHP;
import static com.product.sfa.utils.volley.Constants.GetPreviousCNRRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetPreviousCNRTag;

public class CompletedCreditNoteRequestActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    View intentView;
    ProgressBar progressBar;
    RelativeLayout rlCompletedCredit,rlOpenRequest,rlBack;
    TextView tvRequestName,tvOpenRequest,tvOpenRequestCount,tvTitle,tvNoData;
    RecyclerView rvOpenRequest;
    String customerId,fromPage,reqID,RequestNumber,date,time,Vat,SubTotal,Amount;
    private LogFile logFile;

    private Spinner spCategories;
    ArrayList<SpinnerDataModel> spinnerList;
    SpinnerAdapter SpinnerAdapter;
    String spinnerValue;


    private ArrayList<CompletedCreditNoteRequestDataModel> credList = new ArrayList<>() ;
    private CompletedCreditNoteRequestAdapter completedCreditNoteRequestAdapter;

//    String[] openreqeuestId = {"2000.00","2000.00","2000.00","2000.00"};
//    String[] openreqeuestname = {"Ret_Req_123","Ret_Req_123","Ret_Req_123","Ret_Req_123"};
//    String[] date = {"16 may 2023","16 may 2023",
//            "16 may 2023","16 may 2023"};
//    String[] time={"11.30","11.30","11.30","11.30"};
//    String[] status={"Approved","Approved","Approved","Approved"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_completed_credit_note_request);
            getIntentValues();
            cast();
            listener();
            initValuestoViews();
            initItemRecyclerView();
            getItemData();
            setSpinnerData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    protected void onResume() {
        getItemData();
        super.onResume();
    }

    private void setSpinnerData() {
        try {
            String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.Approved), getResources().getString(R.string.Rejected)};
            spinnerList.clear();
            for (int i = 0; i < 3; i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                model.setName(sections[i]);
                model.setId(String.valueOf(i));
                spinnerList.add(model);
            }
            SpinnerAdapter = new SpinnerAdapter(CompletedCreditNoteRequestActivity.this, spinnerList);
            spCategories.setAdapter(SpinnerAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
            spCategories.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    spinnerValue = spinnerList.get(position).getName();
                    if (spinnerValue.equals("All")) {

                        completedCreditNoteRequestAdapter.updateList(credList);
                    } else {

                        completedCreditNoteRequestAdapter.updateList(spinner(position));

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
    private ArrayList<CompletedCreditNoteRequestDataModel> spinner(int position) {

        ArrayList<CompletedCreditNoteRequestDataModel> spinnerList = new ArrayList<>();
        if (position == 1) {
            for (int i = 0; i < credList.size(); i++) {
                if (credList.get(i).getStatus().equalsIgnoreCase("Approved")) {
                    spinnerList.add(credList.get(i));
                }
            }
            tvOpenRequestCount.setText(String.valueOf(spinnerList.size()));
            return spinnerList;
        }
        else if (position == 2) {
            for (int i = 0; i < credList.size(); i++) {
                if (credList.get(i).getStatus().equalsIgnoreCase("Rejected")) {
                    spinnerList.add(credList.get(i));
                }
            }
            tvOpenRequestCount.setText(String.valueOf(spinnerList.size()));
            return spinnerList;
        } else {
            tvOpenRequestCount.setText(String.valueOf(spinnerList.size()));
            return credList;
        }

    }

    private void initValuestoViews() {
        tvTitle.setText(getResources().getString(R.string.cmpltd_credit_note_reqt));

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customerId = getIntent().getStringExtra("customer_id");
            fromPage = getIntent().getStringExtra("fromPage");
//            reqID = getIntent().getStringExtra("reqID");
//            RequestNumber = getIntent().getStringExtra("RequestNumber");
//            date = getIntent().getStringExtra("date");
//            time = getIntent().getStringExtra("time");
//            Vat = getIntent().getStringExtra("Vat");
//            SubTotal = getIntent().getStringExtra("SubTotal");
//            Amount = getIntent().getStringExtra("Amount");
        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    private void initItemRecyclerView() {
        try {
            rvOpenRequest = findViewById(R.id.rv_add_open_request_home);
            setCustomerLayoutManager();
            completedCreditNoteRequestAdapter = new CompletedCreditNoteRequestAdapter(this, credList, customerId);
            rvOpenRequest.setAdapter(completedCreditNoteRequestAdapter);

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

    private void getItemData() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if(fromPage.equals("ahHome")){
            customerId = "";
        }
        else {
            customerId = customerId;

        }

        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetPreviousCNRPHP)
                    .setTag(GetPreviousCNRTag)
                    .setListener(this)
                    .setKeys(GetPreviousCNRRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customerId})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
//        for(int i=0;i< openreqeuestId.length;i++)
//        {
//            CompletedCreditNoteRequestDataModel model = new CompletedCreditNoteRequestDataModel();
//            model.setOpenreqeuestId(openreqeuestId[i]);
//            model.setOpenreqeuestname(openreqeuestname[i]);
//            model.setDate(date[i]);
//            model.setTime(time[i]);
//            model.setStatus(status[i]);
//
//            credList.add(model); //saving data into arraylist
//        }
//        completedCreditNoteRequestAdapter.notifyDataSetChanged();
    }


    private void cast() {
        try {
            intentView = findViewById(R.id.abl_title);
            tvTitle = intentView.findViewById(R.id.tv_activity_title);
            rlBack = intentView.findViewById(R.id.rl_back);
            rlCompletedCredit = intentView.findViewById(R.id.rl_completed_credit_note_request);
            rlOpenRequest = findViewById(R.id.rl_open_request);
            tvOpenRequest = findViewById(R.id.tv_open_request);
            tvOpenRequestCount = findViewById(R.id.tv_open_number_request_count);
            spCategories = findViewById(R.id.sp_categories);
            spinnerList = new ArrayList<>();
            tvNoData = findViewById(R.id.tv_nodata);
            progressBar = new ProgressBar(this);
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case GetPreviousCNRTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        tvNoData.setVisibility(View.VISIBLE);
                        completedCreditNoteRequestAdapter.notifyDataSetChanged();

                    } else {
                        try {
                            tvNoData.setVisibility(View.GONE);
                            credList.clear();
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetPreviousCNRJson,
                                    Constants.JSON_ARRAY_RESULT);
                            for (int i = 0; i < res.length; i++) {
                                CompletedCreditNoteRequestDataModel model = new CompletedCreditNoteRequestDataModel();
                                model.setRequestNo(res[i][0]);
                                model.setAmount(res[i][1]);
                                model.setVat(res[i][2]);
                                model.setSubTotal(res[i][3]);
                                model.setDate(res[i][4]);
                                model.setTime(res[i][5]);
                                model.setStatus(res[i][6]);
                                model.setOpenreqeuestId(res[i][7]);
                                credList.add(model);
                            }
                            completedCreditNoteRequestAdapter.notifyDataSetChanged();
                            tvOpenRequestCount.setText(String.valueOf(credList.size()));
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetPreviousCNRPHP);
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
        if (tag == GetPreviousCNRTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetPreviousCNRPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetPreviousCNRTag);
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
}
