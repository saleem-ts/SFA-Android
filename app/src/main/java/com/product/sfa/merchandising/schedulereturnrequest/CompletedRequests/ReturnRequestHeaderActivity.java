package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests;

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
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ReturnReqPriceChange.RetRequestPriceChangeApprovalStatusTableAdapter;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestWOInvoiceDetail.ScheduleReturnRequestWOInvoiceDetailActivity;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.RetRequestPriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestMultipleInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestSingleInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnRequestSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporaryOrderRequestTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetMultipleInvoiceItemDetailTag;
import static com.product.sfa.utils.volley.Constants.GetScheduleRtnDataPHP;
import static com.product.sfa.utils.volley.Constants.GetScheduleRtnDataTag;

public class ReturnRequestHeaderActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    View albView;
    CardView cvWithInvoice,cvWithOutInvoice,cvMultipleInvoice;
    RecyclerView rvReturnReqList;
    TextView tvCount,tvNoData,tvActivityTitle;
    ImageView ivBack,ivMenu;
    RelativeLayout rlBack;
    private ReturnRequestHeaderAdapter returnRequestHeaderAdapter;
    private ArrayList<ReturnRequestHeaderDataModel> retRqList = new ArrayList<>();
    String customer_id, transaction_id, fromPage;

    String[] ReturnTyp = {"Good Return","Good Return","Bad Return","Bad Return"};
    String[] HeaderId = {"Ret_Req_123","Ret_Req_124","Ret_Req_125","Ret_Req_126"};
    String[] InvoiceId = {"40047977","40047977","40047977","40047977"};
    ProgressBar progressBar;
    Animation fadeInAnimation;
    private LogFile logFile;
    LanguageManager languageManager;


    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            TemporaryOrderRequestTableAdapter.init(this);
            TempReturnRequestTableAdapter.init(this);
            ReturnRequestMultipleInvoiceBatchTableAdapter.init(this);
            ReturnRequestSingleInvoiceBatchTableAdapter.init(this);
            TempReturnRequestSerialAdjustTableAdapter.init(this);
            TempReturnRequestSerialAdjustTableAdapter.init(this);
            RetRequestPriceChangeTempTableAdapter.init(this);
            RetRequestPriceChangeApprovalStatusTableAdapter.init(this);
            setContentView(R.layout.activity_return_request_header);
            TempReturnRequestSerialAdjustTableAdapter.deleteTempTable();
            getIntentValues();
            cast();
            listener();
            initValuesToViews();
            initRecyclerView();
            getItemData();
            listeners();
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
        try {
            getItemData();
            super.onResume();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });

            cvWithOutInvoice.setOnClickListener(view -> {
                cvWithOutInvoice.startAnimation(fadeInAnimation);
                if (progressBar != null && !isFinishing() && !isDestroyed()) {
                    progressBar.show();
                }
                String RetReqSeq = "RR-" + LoginSharedPref.getRouteCode() + "_" + customer_id + "_" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);

                TempReturnRequestTableAdapter.deleteTempOrderRequestTable();
                RetRequestPriceChangeTempTableAdapter.deletePriceChangeTable();
                ReturnRequestSingleInvoiceBatchTableAdapter.deleteTempTable();
                RetRequestPriceChangeApprovalStatusTableAdapter.deleteApprovalTable();


                Intent intent = new Intent(ReturnRequestHeaderActivity.this, ScheduleReturnRequestWOInvoiceDetailActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", fromPage);
                intent.putExtra("RetReqSeq", RetReqSeq);
                startActivity(intent);

                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            });
            cvMultipleInvoice.setOnClickListener(view -> {
                cvMultipleInvoice.startAnimation(fadeInAnimation);
                String RetReqSeq = "RR-" + LoginSharedPref.getRouteCode() + "_" + customer_id + "_" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);

//            TempReturnRequestTableAdapter.deleteTempOrderRequestTable();
                ReturnRequestMultipleInvoiceBatchTableAdapter.deleteTempTable();
                TempReturnRequestSerialAdjustTableAdapter.deleteDetail();
                Intent intent = new Intent(ReturnRequestHeaderActivity.this, MultipleInvoiceActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", fromPage);
                intent.putExtra("RetReqSeq", RetReqSeq);
                startActivity(intent);
            });

            cvWithInvoice.setOnClickListener(view -> {

                cvWithInvoice.startAnimation(fadeInAnimation);
                String RetReqSeq = "RR-" + LoginSharedPref.getRouteCode() + "_" + customer_id + "_" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);

                TemporaryOrderRequestTableAdapter.deleteTempOrderRequestTable();
                Intent intent = new Intent(ReturnRequestHeaderActivity.this, WithInvoiceActivity.class);
                intent.putExtra("cusID", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", fromPage);
                intent.putExtra("RetReqSeq", RetReqSeq);

//            Cmnted By Arya
//            intent.putExtra("RequestID",retRqList.get(0).getReq_id());
//            intent.putExtra("subtotal",retRqList.get(0).getSubtotal());
//            intent.putExtra("vat",retRqList.get(0).getVat());
//            intent.putExtra("total",retRqList.get(0).getTotal());
                startActivity(intent);
            });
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
            ivMenu.setOnClickListener(v -> {
                PopupMenu menuObject = new PopupMenu(this, v);

                menuObject.inflate(R.menu.completed_return_requests);

                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {

                            case R.id.requests:
                                Intent intent = new Intent(ReturnRequestHeaderActivity.this, CompletedRequestHeaderActivity.class);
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

    private void getItemData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetScheduleRtnDataPHP)
                    .setTag(GetScheduleRtnDataTag)
                    .setListener(this)
                    .setKeys(Constants.GetScheduleRtnDataKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId()})
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

        returnRequestHeaderAdapter.notifyDataSetChanged(); //noti
        // fy to the adapter
    }


    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivMenu = albView.findViewById(R.id.iv_menu);
            cvWithInvoice = findViewById(R.id.cv_with_invoice);
            cvWithOutInvoice = findViewById(R.id.cv_without_invoice);
            cvMultipleInvoice = findViewById(R.id.cv_multiple_invoice);
            rvReturnReqList = findViewById(R.id.rv_return_requests);
            tvCount = findViewById(R.id.tv_request_count);
            tvNoData = findViewById(R.id.tv_nodata_return_retuest);
            progressBar = new ProgressBar(this);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.anim_item);
            if (logFile == null)
                logFile = new LogFile(this);
            languageManager = new LanguageManager(this);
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
            returnRequestHeaderAdapter = new ReturnRequestHeaderAdapter(this, retRqList, customer_id);
            rvReturnReqList.setAdapter(returnRequestHeaderAdapter);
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

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.ReturnRequest));
        ivMenu.setVisibility(View.VISIBLE);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case GetScheduleRtnDataTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        tvNoData.setVisibility(View.VISIBLE);
                        tvCount.setText("0");


                    } else {
                        try {
                            tvNoData.setVisibility(View.GONE);
                            retRqList.clear();
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetScheduleRtnDataJson,
                                    Constants.JSON_ARRAY_RESULT);
                            for (int i = 0; i < res.length; i++) {
                                ReturnRequestHeaderDataModel model = new ReturnRequestHeaderDataModel();
                                model.setInvoiceId(res[i][6]);
                                model.setReq_id(res[i][5]);
                                model.setHeaderId(res[i][2]);
                                model.setDate(res[i][3]);
                                model.setRetType(res[i][7]);
                                model.setInvoiceNumber(res[i][1]);
                                model.setSubtotal(res[i][8]);
                                model.setVat(res[i][9]);
                                model.setTotal(res[i][10]);
                                model.setRquest_id(res[i][0]);
                                model.setCus_Code(res[i][12]);
                                model.setInvoiceType(res[i][19]);
                                model.setReturnBatchSetting(res[i][20]);
                                if (languageManager.getLang().equals("en"))
                                    model.setCus_Name(res[i][13]);
                                else
                                    model.setCus_Name(res[i][18]);
                                model.setSignature(res[i][14]);
                                model.setAttachment(res[i][15]);
                                model.setRemark(res[i][16]);
                                model.setTime(res[i][17]);
                                if (res[i][4].equals(customer_id))
                                    retRqList.add(model);
                            }
                            if (retRqList.size() == 0)
                                tvNoData.setVisibility(View.VISIBLE);

                            tvCount.setText(String.valueOf(retRqList.size()));
                            returnRequestHeaderAdapter.notifyDataSetChanged();
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetScheduleRtnDataPHP);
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
        if (tag ==GetScheduleRtnDataTag ) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }

            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetScheduleRtnDataPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetScheduleRtnDataTag);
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