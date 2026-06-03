package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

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
import static com.product.sfa.utils.volley.Constants.GetActionTakenScheduleRtnDataPHP;
import static com.product.sfa.utils.volley.Constants.GetActionTakenScheduleRtnDataTag;

public class CompletedRequestHeaderActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    View albView;
    RecyclerView rvReturnReqList;
    TextView tvCount,tvNoData,tvActivityTitle;
    ImageView ivBack,ivMenu;
    RelativeLayout rlBack;
    ProgressBar progressBar;
    private Spinner allSpinner;
    private Spinner typeSpinner;
    private Spinner returnSpinner;
    private ArrayList<SpinnerDataModel> spinnerList1;
    private ArrayList<SpinnerDataModel> spinnerList2;
    private ArrayList<SpinnerDataModel> spinnerList3;
    SpinnerAdapter spAdapter1;
    SpinnerAdapter spAdapter2;
    SpinnerAdapter spAdapter3;
    private LogFile logFile;


    private CompletedRequestHeaderAdapter completedRequestHeaderAdapter;
    private ArrayList<CompletedRequestHeaderDataModel> retRqList = new ArrayList<>();

    String[] ReturnTyp = {"Good Return","Good Return","Bad Return","Bad Return"};
    String[] HeaderId = {"Ret_Req_123","Ret_Req_124","Ret_Req_125","Ret_Req_126"};
    String[] InvoiceId = {"40047977","40047977","40047977","40047977"};
    String[] Date = {"16 May 2023 | 10:35","16 May 2023 | 10:35","16 May 2023 | 10:35","16 May 2023 | 10:35"};
    String[] Status = {"Approved","Rejected","Approved","Rejected"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_completed_request_header);
            cast();
            listener();
            initValuesToViews();
            initRecyclerView();

            getItemData();
            setSpinnerAllStatus();
            setSpinnerReturnType();
            setSpinner3();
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
            progressBar = new ProgressBar(this);
            albView = findViewById(R.id.abl_schedule_return_request_completed);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivMenu = albView.findViewById(R.id.iv_menu);
            rvReturnReqList = findViewById(R.id.rv_return_requests);
            tvCount = findViewById(R.id.tv_request_count);
            tvNoData = findViewById(R.id.tv_nodata_return_retuest);
            allSpinner = findViewById(R.id.sp_all_status);
            typeSpinner = findViewById(R.id.sp_all_return_type);
            returnSpinner = findViewById(R.id.sp_good_return);
            spinnerList1 = new ArrayList<>();
            spinnerList2 = new ArrayList<>();
            spinnerList3 = new ArrayList<>();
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
    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
            allSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    spinnerFilter(spinnerList1.get(position).getId(), spinnerList2.get(typeSpinner.getSelectedItemPosition()).getId(), spinnerList3.get(returnSpinner.getSelectedItemPosition()).getId());
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            typeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    spinnerFilter(spinnerList1.get(allSpinner.getSelectedItemPosition()).getId(), spinnerList2.get(position).getId(), spinnerList3.get(returnSpinner.getSelectedItemPosition()).getId());
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            returnSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    spinnerFilter(spinnerList1.get(allSpinner.getSelectedItemPosition()).getId(), spinnerList2.get(typeSpinner.getSelectedItemPosition()).getId(), spinnerList3.get(position).getId());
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

    private void spinnerFilter(String status, String type,String mode) {
        try {
            ArrayList<CompletedRequestHeaderDataModel> list = new ArrayList<>();
            for (int i = 0; i < retRqList.size(); i++) {
                CompletedRequestHeaderDataModel model = retRqList.get(i);

                if (status.equals("All") && type.equals("All") && mode.equals("All")) {
                    list.add(model);
                } else if (status.equals("All") && type.equals("All") && !(mode.equals("All"))) {
                    if (mode.equals("All")) {
                        list.add(model);
                    } else if (mode.equals(model.getReturnType())) {
                        list.add(model);
                    }
                } else if (status.equals("All") && !(type.equals("All")) && mode.equals("All")) {
                    if (type.equals("All")) {
                        list.add(model);
                    } else if (type.equals(model.getInvoiceStatus())) {
                        list.add(model);
                    }
                } else if (status.equals("All") && !(type.equals("All")) && !(mode.equals("All"))) {
                    if ((type.equals(model.getInvoiceStatus())) && (mode.equals(model.getReturnType()))) {
                        list.add(model);
                    }
                } else if (!(status.equals("All")) && type.equals("All") && mode.equals("All")) {
                    if (status.equals("All")) {
                        list.add(model);
                    } else if (status.equals(model.getStatus())) {
                        list.add(model);
                    }
                } else if (!(status.equals("All")) && type.equals("All") && !(mode.equals("All"))) {
                    if ((status.equals(model.getStatus())) && (mode.equals(model.getReturnType()))) {
                        list.add(model);
                    }
                } else if (!(status.equals("All")) && !(type.equals("All")) && mode.equals("All")) {
                    if ((status.equals(model.getStatus())) && (type.equals(model.getInvoiceStatus()))) {
                        list.add(model);
                    }
                } else if (!(status.equals("All")) && !(type.equals("All")) && !(mode.equals("All"))) {
                    if ((status.equals(model.getStatus())) && (type.equals(model.getInvoiceStatus())) && (mode.equals(model.getReturnType()))) {
                        list.add(model);
                    }
                }
            }
            completedRequestHeaderAdapter.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);

            } else {
                tvNoData.setVisibility(View.GONE);

            }
            tvCount.setText(String.valueOf(list.size()));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setSpinnerAllStatus() {
        try {
            String[] sections = {getResources().getString(R.string.All_status), getResources().getString(R.string.Approved), getResources().getString(R.string.Rejected)};
            String[] id = {"All", "A", "R"};
            for (int i = 0; i < 3; i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                model.setName(sections[i]);
                model.setId(id[i]);
                spinnerList1.add(model);
            }
            spAdapter1 = new SpinnerAdapter(CompletedRequestHeaderActivity.this, spinnerList1);
            allSpinner.setAdapter(spAdapter1);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setSpinnerReturnType() {
        try {
            String[] sections = {getResources().getString(R.string.All_invoices), getResources().getString(R.string.With_invoice), getResources().getString(R.string.WithOut_invoice)};
            String[] id = {"All", "Y", "N"};

            for (int i = 0; i < 3; i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                model.setName(sections[i]);
                model.setId(id[i]);
                spinnerList2.add(model);
            }
            spAdapter2 = new SpinnerAdapter(CompletedRequestHeaderActivity.this, spinnerList2);
            typeSpinner.setAdapter(spAdapter2);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void setSpinner3() {
        try {
            String[] sections = {getResources().getString(R.string.All_return_type), getResources().getString(R.string.Good_Return), getResources().getString(R.string.Bad_Return)};
            String[] id = {"All", "GR", "BR"};

            for (int i = 0; i < 3; i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                model.setName(sections[i]);
                model.setId(id[i]);
                spinnerList3.add(model);
            }
            spAdapter3 = new SpinnerAdapter(CompletedRequestHeaderActivity.this, spinnerList3);
            returnSpinner.setAdapter(spAdapter3);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void initRecyclerView() {
        try {
            setCustomerLayoutManager();
            completedRequestHeaderAdapter = new CompletedRequestHeaderAdapter(this, retRqList);
            rvReturnReqList.setAdapter(completedRequestHeaderAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setCustomerLayoutManager() {
        rvReturnReqList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void getItemData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW+GetActionTakenScheduleRtnDataPHP)
                    .setTag(GetActionTakenScheduleRtnDataTag)
                    .setListener(this)
                    .setKeys(Constants.GetActionTakenScheduleRtnDataKeys)
                    .setValues(new String[]{String.valueOf(Long.parseLong(LoginSharedPref.getRouteId())),String.valueOf(Long.parseLong(LoginSharedPref.getUsrId()))})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
//        for(int i=0;i< HeaderId.length;i++)
//        {
//            CompletedRequestHeaderDataModel model = new CompletedRequestHeaderDataModel();
//            model.setRetType(ReturnTyp[i]);
//            model.setHeaderId(HeaderId[i]);
//            model.setInvoiceId(InvoiceId[i]);
//            model.setDate(Date[i]);
//            model.setStatus(Status[i]);
//
//            retRqList.add(model); //saving data into arraylist
//        }
//        completedRequestHeaderAdapter.notifyDataSetChanged(); //notify to the adapter
    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.completed_return_requests));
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
                case GetActionTakenScheduleRtnDataTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        tvNoData.setVisibility(View.VISIBLE);
                        tvCount.setText("");
                        retRqList.clear();
                        completedRequestHeaderAdapter.notifyDataSetChanged();

                    } else {
                        try {
                            tvNoData.setVisibility(View.GONE);
                            retRqList.clear();
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetActionTakenScheduleRtnDataJson, Constants.JSON_ARRAY_RESULT);

                            for (int i = 0; i < res.length; i++) {

                                CompletedRequestHeaderDataModel model = new CompletedRequestHeaderDataModel();
                                model.setRequestID(res[i][0]);
                                model.setInvoiceNumber(res[i][1]);
                                model.setRequestNumber(res[i][2]);
                                model.setDate(res[i][3]);
                                model.setCus_ID(res[i][4]);
                                model.setRequest_ID(res[i][5]);
                                model.setInv_ID(res[i][6]);
                                if ((res[i][6]).equals("0")) {
                                    model.setInvoiceStatus("N");
                                } else {
                                    model.setInvoiceStatus("Y");
                                }
                                model.setReturnType(res[i][7]);
                                model.setSubTotal(res[i][8]);
                                model.setVat(res[i][9]);
                                model.setTotal(res[i][10]);
                                model.setStatus(res[i][11]);

                                retRqList.add(model);
                            }
                            completedRequestHeaderAdapter.notifyDataSetChanged();
                            spinnerFilter("All", "All", "All");
                            tvCount.setText(String.valueOf(retRqList.size()));
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetActionTakenScheduleRtnDataPHP);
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
        if (tag == GetActionTakenScheduleRtnDataTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetActionTakenScheduleRtnDataPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetActionTakenScheduleRtnDataTag);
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