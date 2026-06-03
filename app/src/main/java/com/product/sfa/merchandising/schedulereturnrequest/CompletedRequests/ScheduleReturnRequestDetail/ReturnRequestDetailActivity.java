package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.Volley;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailsListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ReturnReqPriceChange.RetRequestPriceChangeApprovalStatusTableAdapter;
import com.product.sfa.merchandising.schedulereturnrequest.Confirmation.ReturnRequestConfirmActivity;
import com.product.sfa.merchandising.schedulereturnrequest.ReturnRequestImageFragment;
import com.product.sfa.merchandising.schedulereturnrequest.ReturnRequestImageListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.RetReqImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestSingleInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnRequestSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporaryOrderRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderDetailsDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.TransactionIdDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.VolleyMultipartRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetActionTakenScheduleRtnDetailTag;
import static com.product.sfa.utils.volley.Constants.GetScheduleRtnDetailDataPHP;
import static com.product.sfa.utils.volley.Constants.GetScheduleRtnDetailDataTag;
import static com.product.sfa.utils.volley.Constants.PostScheduledReturnRequestPHP;
import static com.product.sfa.utils.volley.Constants.PostScheduledReturnRequestTag;
import static com.product.sfa.utils.volley.Constants.RetTransAttachmentImagePHP;
import static com.product.sfa.utils.volley.Constants.uploadReturnPHP;


public class ReturnRequestDetailActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack, ReturnRequestImageListener,CollectionDetailsListener {

    View albView;
    ImageView ivBack, ivMenu;
    RelativeLayout rlBack;
    RecyclerView rvReturnReqList;
    TextView tvActivityTitle, tvNoData, tvInvoiceNo, tvSubTot, tvVat, tvTotAmt;
    EditText etSearch;
    RelativeLayout rlClear;
    String invoiceNumber, transaction_id, cusID, RequestID, subtotal, vat1, total, invId, TransID, RetReqSeq, flag = "N", Qty = "N";
    ProgressBar progressBar;
    private RequestQueue rQueue;
    Context context;
    Boolean alertFlag = false;
    String Huom,HuomVal,Luom,LuomVal,PrdId,HUomName,LUomName,Index,weighingItem;
    private LogFile logFile;
    LanguageManager languageManager;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;

    private ReturnRequestDetailAdapter returnRequestDetailAdapter;
    private ArrayList<ReturnRequestDetailDataModel> retRqList = new ArrayList<>();
    private ArrayList<ReturnRequestDetailDataModel> retRqList1 = new ArrayList<>();

    double subTotal1 = 0.00;
    double vatPercent1 = 0.00;
    double total1 = 0.00;

    String[] ItemCode = {"40047977", "40047977", "40047977", "40047977"};
    String[] ItemName = {"Divelle Farfalle Faralle Pasta 500mg Offer Pack", "Divelle Farfalle Faralle Pasta 500mg Offer Pack", "Divelle Farfalle Faralle Pasta 500mg Offer Pack", "Divelle Farfalle Faralle Pasta 500mg Offer Pack"};
    String[] HQty = {"4", "3", "2", "8"};
    String[] LQty = {"4", "3", "2", "8"};

    ArrayList<ReturnRequestDetailDataModel> list = new ArrayList<>();

    Spinner transactionSpinner;
    SpinnerAdapter transactionAdapter;
    ArrayList<SpinnerDataModel> transactionList;
    Button btn_proceed;
    byte[] array = null;
    double subTotal = 0.00;
    double vatPercent = 0.00;
    double vat = 0.00;

    private void getIntentValues() {
        if (getIntent().hasExtra("invoiceNumber")) {
            invoiceNumber = getIntent().getStringExtra("invoiceNumber");
            RequestID = getIntent().getStringExtra("RequestID");
            transaction_id = getIntent().getStringExtra("transaction_id");
            subtotal = getIntent().getStringExtra("subtotal");
            vat1 = getIntent().getStringExtra("vat");
            total = getIntent().getStringExtra("total");
            invId = getIntent().getStringExtra("invId");
            cusID = getIntent().getStringExtra("cusID");
            RetReqSeq = getIntent().getStringExtra("RetReqSeq");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            ReturnRequestImageTableAdapter.init(this);
            TemporaryOrderRequestTableAdapter.init(this);
            TransactionIDTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            ReturnRequestSingleInvoiceBatchTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            TempReturnRequestSerialAdjustTableAdapter.init(this);
            setContentView(R.layout.activity_return_request_detail);
            TempReturnRequestSerialAdjustTableAdapter.deleteDetail();
            getIntentValues();
            cast();
            listener();
            initValuesToViews();
            initRecyclerView();
            getItemData();
            setSpinnerForAllTransaction();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        try {
            ReturnRequestSingleInvoiceBatchTableAdapter.deleteBatchTable();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setSpinnerForAllTransaction() {
        try {
            String[] sections = {getResources().getString(R.string.Select_Return_Type), getResources().getString(R.string.good_return), getResources().getString(R.string.bad_return)};
            for (int i = 0; i < 3; i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                model.setName(sections[i]);
                model.setId(String.valueOf(i));
                transactionList.add(model);
            }
            transactionAdapter = new SpinnerAdapter(this, transactionList);
            transactionSpinner.setAdapter(transactionAdapter);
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
                ReturnRequestSingleInvoiceBatchTableAdapter.deleteBatchTable();
                finish();
            });

            btn_proceed.setOnClickListener(view -> {
                String id = transactionList.get(transactionSpinner.getSelectedItemPosition()).getId();
                if (id.equals("0")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Select_Return_Type), getResources().getString(R.string.Ok), "", "", null);
                } else {
                    for (int i = 0; i < retRqList.size(); i++) {
                        Log.d("getCaseQty ", retRqList.get(i).getCaseQty());
                        Log.d("getCaseQty ", retRqList.get(i).getPieceQty());
                        if (!retRqList.get(i).getCaseQty().equals("0") || !retRqList.get(i).getPieceQty().equals("0")) {
                            Qty = "Y";
                            break;
                        }

                    }
                    if (Qty.equals("Y")) {
                        showAlertDialog("", getResources().getString(R.string.do_u_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed", null);
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_add_requested_quantity), getResources().getString(R.string.Ok), "", "", null);
                    }
                }
            });
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                    if (etSearch.getText().length() > 0) {
                        rlClear.setVisibility(View.VISIBLE);
                    } else {
                        rlClear.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {


                    if (etSearch.getText().length() > 0) {
                        returnRequestDetailAdapter.updateList(filter(editable.toString().toLowerCase()));
                        rlClear.setVisibility(View.VISIBLE);
                    } else {
                        returnRequestDetailAdapter.updateList(retRqList);
                        tvNoData.setVisibility(View.GONE);

                        rlClear.setVisibility(View.INVISIBLE);
                    }
                }

            });
            rlClear.setOnClickListener(view -> {
                etSearch.setText("");
                tvNoData.setVisibility(View.GONE);
//            tvCount.setText(String.valueOf(invList.size()));
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    public ArrayList<ReturnRequestDetailDataModel> filter(String searchKey) {
        ArrayList<ReturnRequestDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < retRqList.size(); i++) {
            ReturnRequestDetailDataModel model = retRqList.get(i);
            if (model.getItemCode().toLowerCase().contains(searchKey) || model.getItemName().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        if (searchKey.equals("")) {
            tvNoData.setVisibility(View.GONE);

            return retRqList;

        } else {
            if (list.size() > 0) {
                tvNoData.setVisibility(View.GONE);
            } else {
                tvNoData.setVisibility(View.VISIBLE);
//                tvCount.setText("0");
            }
        }
        return list;
    }


    private void cast() {
        try {
            albView = findViewById(R.id.abl_schedule_return_request_w_invoice);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivMenu = albView.findViewById(R.id.iv_menu);
            tvNoData = findViewById(R.id.tv_nodata_return_retuest);
            tvInvoiceNo = findViewById(R.id.tv_invoive_number);
            tvSubTot = findViewById(R.id.tv_sub_total_amount);
            tvVat = findViewById(R.id.tv_vat_amount);
            tvTotAmt = findViewById(R.id.tv_total_amount);
            rvReturnReqList = findViewById(R.id.rv_return_requests);
            etSearch = findViewById(R.id.et_search);
            rlClear = findViewById(R.id.rel_clear_search_item_list);
            transactionSpinner = findViewById(R.id.sp_additem_brand);
            btn_proceed = findViewById(R.id.btn_proceed);
            progressBar = new ProgressBar(this);
            transactionList = new ArrayList<>();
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

    private void initValuesToViews() {
        try {
            tvActivityTitle.setText(getResources().getString(R.string.invoice_no_colon) + "  " + invoiceNumber);
            tvInvoiceNo.setText(invoiceNumber);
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
            returnRequestDetailAdapter = new ReturnRequestDetailAdapter(this, retRqList, cusID);
            rvReturnReqList.setAdapter(returnRequestDetailAdapter);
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
                    .setUrl(MyApplication.URLNEW + GetScheduleRtnDetailDataPHP)
                    .setTag(GetScheduleRtnDetailDataTag)
                    .setListener(this)
                    .setKeys(Constants.GetScheduleRtnDetailDataKeys)
                    .setValues(new String[]{RequestID})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    private void Insertion(String Signature, String Remark) {
        try {
            for (int i = 0; i < retRqList.size(); i++) {
                byte[] Array = (retRqList.get(i).getItem_img());
                if (Array != null && Array.length > 0) {
                    flag = "Y";
                    break;
                }

            }
            retRqList1.clear();
            retRqList1.addAll(retRqList);
            String date = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);
            String Trans = String.valueOf(CustomerVisitStatusTableAdapter.getSingleTrans(cusID));
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(Trans);
            String value = CustomerTableAdapter.getReturnRequestBatch(cusID);
            String type = transactionList.get(transactionSpinner.getSelectedItemPosition()).getName();
            String jsonApprovalIdArray = createApprovalIdDetailJson();
            if (type.equals("Good Return")) {
                type = "GR";
            } else {
                type = "BR";
            }
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(MyApplication.URLNEW + PostScheduledReturnRequestPHP)
                        .setTag(PostScheduledReturnRequestTag)
                        .setListener(this)
                        .setKeys(Constants.PostScheduledReturnRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), cseID, cusID, StartEndDayProcessSharedPref.getUdpId(), type, date, Remark, returnReqJson(), invId, LoginSharedPref.getUsrId(), String.valueOf(subTotal1), String.valueOf(vatPercent1), String.valueOf(total1), Signature, RetReqSeq, getBatchJson(), LoginSharedPref.getRotCompanyCode(), value,jsonApprovalIdArray})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
        try {
            if (String.valueOf(tag).equals("proceed")) {
                Intent intent = new Intent(ReturnRequestDetailActivity.this, ReturnRequestConfirmActivity.class);
                intent.putExtra("customer_id", cusID);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("RetReqSeq", RetReqSeq);
                startActivityForResult(intent, 2);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            if (requestCode == 2) {
                if (resultCode == RESULT_OK) {
                    String signature, Comment;
                    signature = data.getStringExtra("signature");
                    Comment = data.getStringExtra("Comment");
                    cusID = data.getStringExtra("customer_id");
                    RetReqSeq = data.getStringExtra("RetReqSeq");
                    transaction_id = data.getStringExtra("transaction_id");
                    Insertion(signature, Comment);
                }
            } else if (requestCode == 1) {
                if (resultCode == RESULT_OK) {
                    Huom = data.getStringExtra("Huom");
                    HuomVal = data.getStringExtra("HuomVal");
                    Luom = data.getStringExtra("Luom");
                    LuomVal = data.getStringExtra("LuomVal");
                    PrdId = data.getStringExtra("PrdId");
                    HUomName = data.getStringExtra("HUomName");
                    LUomName = data.getStringExtra("LUomName");
                    Index = data.getStringExtra("Index");
                    weighingItem = data.getStringExtra("weighingItem");
                    retRqList.get(Integer.parseInt(Index)).setCaseQty(HuomVal);
                    retRqList.get(Integer.parseInt(Index)).setPieceQty(LuomVal);
                    returnRequestDetailAdapter.notifyDataSetChanged();

                    footerPriceCalculation(Integer.parseInt(Index));
                }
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
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }


    public void imageUploadDocumentlatest(String ReqID) {
        try {
            ArrayList<ReturnRequestDetailDataModel> imageData = ReturnRequestImageTableAdapter.getAllListByImageNotUploaded();
            if (imageData.size() != 0) {
                byte[] byteArray;
                if (imageData.size() == 0) {

                    byteArray = new byte[0];
                } else {
                    String imgBase64 = Base64.encodeToString(imageData.get(0).getItem_img(), Base64.DEFAULT);
                    byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                }

//            if (!progressBar.isShowing()) {
//                progressBar.show();
//            }
                SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
                Calendar toCalendar = Calendar.getInstance();
                String date = dateFormat.format(toCalendar.getTime());
                VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + uploadReturnPHP,
                        new Response.Listener<NetworkResponse>() {
                            @Override
                            public void onResponse(NetworkResponse response) {
                                rQueue.getCache().clear();
                                String resultResponse = new String(response.data);
//                            try {
                                if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                    Alert(resultResponse);
                                } else {
                                    if (!isFinishing()) {
                                        progressBar.dismiss();
                                    }
                                    Log.d("image status", "success");
                                    ReturnRequestImageTableAdapter.updateUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                    imageUploadDocumentlatest(ReqID);
                                }

//                            }catch (Exception e){
//                                showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//                            }

                            }
                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(error.getLocalizedMessage());
                            }
                        }) {

                    @Override
                    protected Map<String, String> getParams() throws AuthFailureError {
                        Map<String, String> params = new HashMap<>();
                        params.put("prdID", imageData.get(0).getPrd_id());
                        params.put("TransID", ReqID);

                        return params;
                    }

                    @Override
                    protected Map<String, DataPart> getByteData() {
                        Map<String, DataPart> params = new HashMap<>();

                        params.put("img", new DataPart("imgCapture" + date + ".jpg", byteArray));//imageData.get(0).getImage()
                        return params;
                    }
                };

                volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                        0,
                        DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                        DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
                rQueue = Volley.newRequestQueue(this);
                rQueue.add(volleyMultipartRequest);

            } else {
                imageUploadOrderArInvoiceOtherAttachData(ReqID);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

//        new CustomAlertDialog.Builder()
//                .with(this)
//                .setTitle("")
//                .setDescription("Settlement successfully initiated")
//                .setPositiveButtonText(getResources().getString(R.string.ok))
//                .isCancelable(false)
//                .setListener(this)
//                .setTag("uploadsuccess")
//                .show();

    }
    public void imageUploadOrderArInvoiceOtherAttachData(String ReqID) {

        try {
            ArrayList<CollectionHeaderDataModel> imageData = RetReqImageAndPdfTableAdapter.getAllListByAttachImageNotUploaded();
            Log.d("imageData.size()", String.valueOf(imageData.size()));
            //    progressBar.setDescription(context.getResources().getString(R.string.Syncing_images));
            if (imageData.size() != 0) {
                Log.d("imageData.size()", String.valueOf(imageData.size()));
                SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
                Calendar toCalendar = Calendar.getInstance();
                String date = dateFormat.format(toCalendar.getTime());


                VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + RetTransAttachmentImagePHP,
                        new Response.Listener<NetworkResponse>() {
                            @Override
                            public void onResponse(NetworkResponse response) {
                                rQueue.getCache().clear();
                                String resultResponse = new String(response.data);
                                try {
                                    if (resultResponse.contains(Constants.JSON_NO_DATA)) {

                                        Log.d("JSON_NO_DATA", String.valueOf(imageData.size()));
                                        Log.d("attachment status","attachment failed");
                                        //   Log.d("imageData.size()", String.valueOf(imageData.size()));
//                                        if (progressBar.isShowing()) {
//                                            progressBar.dismiss();
//                                        }
                                        RetReqImageAndPdfTableAdapter.updateErrorUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
                                        imageUploadOrderArInvoiceOtherAttachData(ReqID);
                                        //Alert(resultResponse);
                                    }
                                    else{

                                        if (resultResponse.contains("Success")) {
                                            Log.d("attachment status","attachment succeeded");
                                            RetReqImageAndPdfTableAdapter.updateUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
                                            String ordNumber = RetReqImageAndPdfTableAdapter.getOrderNumber();
                                            String path1 = "/SFA/OrderArInvoice/";
                                            deleteFile(ordNumber,path1);
                                            imageUploadOrderArInvoiceOtherAttachData(ReqID);
                                        } else {

//                                            if (progressBar.isShowing()) {
//                                                progressBar.dismiss();
//                                            }
//                                            Log.d("hai","error");
                                            Log.d("attachment status","attachment failed");

                                            RetReqImageAndPdfTableAdapter.updateErrorUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
                                            imageUploadOrderArInvoiceOtherAttachData(ReqID);
                                            // showAlertDialog("Alert", context.getResources().getString(R.string.image_upload_failed_please_try_again), "OK", "", "","");
                                        }
                                    }


                                } catch (Exception e) {
//                                    if (progressBar.isShowing()) {
//                                        progressBar.dismiss();
//                                    }
//                                    Log.d("log3","Hai");
                                    RetReqImageAndPdfTableAdapter.updateErrorUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
                                    Log.d("attachment status","attachment failed");

                                    imageUploadOrderArInvoiceOtherAttachData(ReqID);
                                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
                                }
                            }

                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
//                                if (progressBar.isShowing()) {
//                                    progressBar.dismiss();
//                                }
                                RetReqImageAndPdfTableAdapter.updateErrorUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
                                imageUploadOrderArInvoiceOtherAttachData(ReqID);
                                //Alert(error.getLocalizedMessage());
                            }
                        }) {

                    @Override
                    protected Map<String, String> getParams() throws AuthFailureError {
                        Map<String, String> params = new HashMap<>();
                        params.put("TransID", ReqID);
                        params.put("UserID",  LoginSharedPref.getUsrId());
//                        params.put("CusOperation",  imageData.get(0).getAttachType());
                        return params;
                    }

                    @Override
                    protected Map<String, DataPart> getByteData() {
                        Map<String, DataPart> params = new HashMap<>();

                        String fileName;
                        byte[] byteArray;

                        String collectionNumber = imageData.get(0).getClr_collection_number();
                        String pdfFilePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/OrderArInvoice/" + collectionNumber + ".pdf";
                        String path = "/SFA/OrderArInvoice/";
                        // Check if PDF file exists for the collection number
                        boolean pdfExists = checkPdfExists(pdfFilePath);

                        if (pdfExists) {
                            byteArray = convertPdfToByteArray(imageData.get(0).getClr_collection_number(),path); // Convert PDF file to byte array
                            fileName = "pdfCapture" + date + ".pdf";
                        }else {
                            fileName = "imgCapture" + date + ".jpg";
                            String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
                            byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                        }
                        params.put("file", new DataPart(fileName, byteArray)); // Add the data part
                        return params;

                    }
                };

                volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                        0,
                        DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                        DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
                rQueue = Volley.newRequestQueue(this);
                rQueue.add(volleyMultipartRequest);


            }
            else {
                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    public byte[] base64ToByteArray(String base64Data) {
        return Base64.decode(base64Data, Base64.DEFAULT);
    }
    public void deleteFile(String fileName,String path) {
        try {

            String destinationPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + path + fileName + ".pdf";

            File destinationFolder = new File(destinationPath);

// Check if the folder exists before attempting to delete
            if (destinationFolder.exists()) {
                // Delete all files inside the folder first (if needed)
                File[] files = destinationFolder.listFiles();
                if (files != null) {
                    for (File file : files) {
                        file.delete();
                    }
                }

                // Delete the folder itself
                if (destinationFolder.delete()) {
                    // Folder deleted successfully
//                Toast.makeText(this, "PDF folder deleted successfully", Toast.LENGTH_SHORT).show();
                } else {
                    // Unable to delete the folder
//                Toast.makeText(this, "Failed to delete PDF folder", Toast.LENGTH_SHORT).show();
                }
            } else {
                // Folder does not exist
//            Toast.makeText(this, "PDF folder does not exist", Toast.LENGTH_SHORT).show();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private boolean checkPdfExists(String filePath) {
        File file = new File(filePath);
        return file.exists() && file.isFile();
    }
    private byte[] convertPdfToByteArray(String fileName,String path) {

        File savedFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + path+fileName+".pdf");
        byte[] pdfByteArray = null;

        try {
            InputStream inputStream = new FileInputStream(savedFile);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) > 0) {
                byteArrayOutputStream.write(buffer, 0, length);
            }
            pdfByteArray = byteArrayOutputStream.toByteArray();

            // Close streams
            byteArrayOutputStream.close();
            inputStream.close();

            // File content successfully read into byte array
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(context, getResources().getString(R.string.failed_to_read_file_content), Toast.LENGTH_SHORT).show();
        }
        return pdfByteArray;
    }

    private void Alert(String response) {
        if (alertFlag) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle(context.getResources().getString(R.string.alert));
            builder.setMessage(response);
            builder.setCancelable(true);
            builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.cancel();
                }
            });
            builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    // callAllOfflineData();
                }
            });
            AlertDialog alert = builder.create();
            alert.show();
        }
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case GetScheduleRtnDetailDataTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }

                    } else {
                        try {
                            retRqList.clear();
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetScheduleRtnDetailDataJson,
                                    Constants.JSON_ARRAY_RESULT);
                            ReturnRequestSingleInvoiceBatchTableAdapter.deleteTempTable();
                            for (int i = 0; i < res.length; i++) {
                                ReturnRequestDetailDataModel model = new ReturnRequestDetailDataModel();
                                model.setHuom(res[i][1]);
                                model.setPrd_id(res[i][0]);
                                model.setHQty(res[i][2]);
                                model.setCaseQty("0");
                                model.setPieceQty("0");
                                model.setLuom(res[i][3]);
                                model.setLQty(res[i][4]);
                                if (languageManager.getLang().equals("en")) {
                                    model.setItemName(res[i][5]);
                                } else if (languageManager.getLang().equals("ar")) {
                                    model.setItemName(res[i][11]);
                                }
                                model.setItemCode(res[i][6]);
                                model.setCasePrice(res[i][14]);
                                model.setPiecePrice(res[i][15]);
                                model.setVatPercent(res[i][16]);
                                model.setSpec(res[i][17]);
                                model.setTransType(res[i][19]);
                                model.setItem_img(array);
                                model.setIndex(String.valueOf(i));
                                model.setReasonId("0");
                                model.setWeighingItem(RouteItemsTableAdapter.getWeighingItem(res[i][0]));
                                retRqList.add(model);
                            }

                            for (String[] re : res) {
                                String batchJson = "{\"BatchSerial\":" + re[18] + "}";
                                if (re[17].equals("Y") || re[17].equals("S")) {
                                    ArrayList<BatchArrayList> batchArray = new ArrayList<>();
                                    String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.GetScheduleRtnDetailBatchJson,
                                            Constants.JSON_PRD_SCHEDULE_RTN_DETAIL);
                                    for (int j = 0; j < resNew.length; j++) {
                                        BatchArrayList model1 = new BatchArrayList();
                                        model1.setBatch_Code(resNew[j][0]);
                                        model1.setBatch_Date(resNew[j][1]);
                                        model1.setBatch_Uom(resNew[j][2]);
                                        model1.setSysQty(resNew[j][3]);
                                        model1.setItemId(resNew[j][6]);
                                        model1.setSalId(resNew[j][7]);
                                        model1.setSpec(re[17]);
                                        model1.setTransType(re[19]);
                                        batchArray.add(model1);

                                    }
                                    ReturnRequestSingleInvoiceBatchTableAdapter.insertReturnAllBatchDatas(batchArray);

                                }
                            }
                            returnRequestDetailAdapter.notifyDataSetChanged();
                            progressBar.dismiss();
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetScheduleRtnDetailDataPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                }
                break;

                case Constants.PostScheduledReturnRequestTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                                getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.PostScheduledReturnRequestTag, null);
                    } else {
                        try {
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.PostScheduledReturnRequestJson, Constants.JSON_ARRAY_RESULT);
                            if (res.length > 0) {
                                if (res[0][1].contains("Success")) {
                                    Log.d("return request added", res[0][1]);
                                    Toast.makeText(this, getResources().getString(R.string.return_request_added), Toast.LENGTH_SHORT).show();
                                    TransID = res[0][2];
                                    if (flag.equals("Y"))
                                        imageUploadDocumentlatest(TransID);
                                    else
                                        imageUploadOrderArInvoiceOtherAttachData(TransID);

                                    TransactionIdDataModel model = new TransactionIdDataModel();
                                    model.setTransactionId(transaction_id);
                                    model.setType("SHWI");
                                    TransactionIDTableAdapter.insertTransaction(model);
//                            Intent intent = new Intent(this, ReturnRequestHeaderActivity.class);
//                            intent.putExtra("customer_id", cusID);
//                            intent.putExtra("transaction_id", transaction_id);
//                            startActivity(intent);
                                    finish();
                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Invoice) + " " + res[0][1], getResources().getString(R.string.ok), "", "", null);
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.PostScheduledReturnRequestPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                    break;
                }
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
        if (tag == GetScheduleRtnDetailDataTag) {
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetScheduleRtnDetailDataPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetScheduleRtnDetailDataTag);
        }
        else if (tag == PostScheduledReturnRequestTag) {
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.PostScheduledReturnRequestPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), PostScheduledReturnRequestTag);
        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    private void footerPriceCalculation(int pos){
//        for (int i = 0; i < retRqList.size(); i++) {
            double lineTotal = 0.00;
            try {


                lineTotal = (Double.parseDouble(retRqList.get(pos).getCaseQty()) * Double.parseDouble(retRqList.get(pos).getCasePrice())) +
                        (Double.parseDouble(retRqList.get(pos).getPieceQty()) * Double.parseDouble(retRqList.get(pos).getPiecePrice()));
            } catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
            }
            //double lineTotal = 0.00;

            subTotal = subTotal + lineTotal;
            String enabled = CustomerTableAdapter.getVatEnabled(cusID);
            if (enabled.equals("Y") && !retRqList.get(pos).getVatPercent().equals("0.00")) {
                double vat = 0.00;
                try {


                    vat = (Double.parseDouble(retRqList.get(pos).getVatPercent()) / 100) * lineTotal;
                } catch (Exception ex) {
                    StackTraceElement element = ex.getStackTrace()[0];
                    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                    String fullMessage = String.valueOf(ex) + "\n" + location;
                    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
                }


                vatPercent = vatPercent + vat;
            }
//            Double tot = Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice());
//        }
        String subtotals;
        subtotals = (String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
        tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
        tvTotAmt.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
        tvSubTot.setText(subtotals);
        //

        subTotal1 = subTotal;
        vatPercent1 = vatPercent;
        total1 = subTotal + vatPercent;
    }


    private void priceCalculation() {


        double subTotal = 0.00;
        double vatPercent = 0.00;
        ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
        list = TemporaryOrderRequestTableAdapter.getNewCollectionDetails();
        if (list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                double lineTotal = 0.00;
                try {
                    lineTotal = (Double.parseDouble(list.get(i).getH_uom_qty()) * Double.parseDouble(list.get(i).getH_uom_price())) +
                            (Double.parseDouble(list.get(i).getL_uom_qty()) * Double.parseDouble(list.get(i).getL_uom_price()));
                } catch (Exception ex) {

                }
                subTotal = subTotal + lineTotal;
                if (list.get(i).getIsVatEnabled().equals("Y")) {
                    double vat = 0.00;
//                    try {
//                        vat = (Double.parseDouble(list.get(i).getVatPercent()) / 100) * lineTotal;
//                    } catch (Exception ex) {
//
//                    }
                    vatPercent = vatPercent + vat;
                }
            }
        } else {
            for (int i = 0; i < retRqList.size(); i++) {
                double lineTotal = 0.00;
                try {


                    lineTotal = (Double.parseDouble(retRqList.get(i).getCaseQty()) * Double.parseDouble(retRqList.get(i).getCasePrice())) +
                            (Double.parseDouble(retRqList.get(i).getPieceQty()) * Double.parseDouble(retRqList.get(i).getPiecePrice()));
                } catch (Exception ex) {

                }
                //double lineTotal = 0.00;

                subTotal = subTotal + lineTotal;
                // if (retRqList.get(i).getIsVatEnabled().equals("Y")) {
                double vat = 0.00;
//                    try {
//
//
//                        vat = (Double.parseDouble(retRqList.get(i).getVatPercent()) / 100) * lineTotal;
//                    } catch (Exception ex) {
//
//                    }


                vatPercent = vatPercent + vat;
                //}
//            Double tot = Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice());
            }
//
        }
//                double lineTotal = 0.00;
//                try {
//                    lineTotal = (Double.parseDouble(retRqList.get(pos).getCaseQty()) * Double.parseDouble(retRqList.get(pos).getCasePrice())) +
//                            (Double.parseDouble(retRqList.get(pos).getPieceQty()) * Double.parseDouble(retRqList.get(pos).getPiecePrice()));
//                } catch (Exception ex) {
//
//                }
//                subTotal = subTotal + lineTotal;
//
//        vat = (Double.parseDouble(retRqList.get(pos).getVatPercent()) / 100) * lineTotal;
//        vatPercent = vatPercent + vat;
        String subtotals;
        subtotals = (String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
        tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
        tvTotAmt.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
        tvSubTot.setText(subtotals);
        //

        subTotal1 = subTotal;
        vatPercent1 = vatPercent;
        total1 = subTotal + vatPercent;
    }



    @Override
    public void PlusPressed(int pos) {

//        int itemExist = TemporaryOrderRequestTableAdapter.IsItemExistsInDb(retRqList.get(pos).getPrd_id());
//
//        ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
//        if (itemExist > 0) {
//            SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
//            list.setCld_itm_id(retRqList.get(pos).getPrd_id());
//            list.setH_uom_price(retRqList.get(pos).getCasePrice());
//            list.setL_uom_price(retRqList.get(pos).getPiecePrice());
//            list.setH_uom_qty(retRqList.get(pos).getCaseQty());
//            list.setL_uom_qty(retRqList.get(pos).getPieceQty());
////            list.setH_uom_id(collection_details.get(pos).getSelectedHigherUom());
////            list.setL_uom_id(collection_details.get(pos).getSelectedLowerUom());
////            list.setH_uom_upc(collection_details.get(pos).getHigherUpc());
////            list.setL_uom_upc(collection_details.get(pos).getLowerUpc());
////            list.setLineTotal(collection_details.get(pos).getLineTotal());
////            list.setOdd_TotalQty(collection_details.get(pos).getOdd_TotalQty());
////            list.setCatId(collection_details.get(pos).getCatId());
////            list.setSubCatId(collection_details.get(pos).getSubCatID());
//            list.setDiscount(0.00);
//            list.setIsVatEnabled("Y");
////            if(collection_details.get(pos).getIsVatEnabled().equals("Y")) {
////                list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));
////
////            }
////            else
////            {
//            list.setVatPercent(retRqList.get(pos).getVatPercent());
//            //}
//            //list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));
////            list.setUpc(retRqList.get(pos).getUpc());
////            list.setIs_mus_sell_item(retRqList.get(pos).getIs_mus_sell_item());
//            model.add(list);
//            TemporaryOrderRequestTableAdapter.insertAllTempOrderRequest(model);
//        } else if (Integer.parseInt(retRqList.get(pos).getCaseQty()) > 0 || Integer.parseInt(retRqList.get(pos).getPieceQty()) > 0) {
//            SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
//            list.setCld_itm_id(retRqList.get(pos).getPrd_id());
//            list.setH_uom_price(retRqList.get(pos).getCasePrice());
//            list.setL_uom_price(retRqList.get(pos).getPiecePrice());
//            list.setH_uom_qty(retRqList.get(pos).getCaseQty());
//            list.setL_uom_qty(retRqList.get(pos).getPieceQty());
////            list.setH_uom_id(collection_details.get(pos).getSelectedHigherUom());
////            list.setL_uom_id(collection_details.get(pos).getSelectedLowerUom());
////            list.setH_uom_upc(collection_details.get(pos).getHigherUpc());
////            list.setL_uom_upc(collection_details.get(pos).getLowerUpc());
////            list.setLineTotal(collection_details.get(pos).getLineTotal());
////            list.setOdd_TotalQty(collection_details.get(pos).getOdd_TotalQty());
////            list.setCatId(collection_details.get(pos).getCatId());
////            list.setSubCatId(collection_details.get(pos).getSubCatID());
//            list.setDiscount(0.00);
//            list.setIsVatEnabled("Y");
////            if(collection_details.get(pos).getIsVatEnabled().equals("Y")) {
////                list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));
////
////            }
////            else
////            {
//            list.setVatPercent(retRqList.get(pos).getVatPercent());
//            //}
//            //list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));
////            list.setUpc(collection_details.get(pos).getUpc());
////            list.setIs_mus_sell_item(collection_details.get(pos).getIs_mus_sell_item());
//            model.add(list);
//            TemporaryOrderRequestTableAdapter.insertAllTempOrderRequest(model);
//
//        }
//        priceCalculation();

//        retRqList.get(pos).setCaseQty(HuomVal);
//        retRqList.get(pos).setPieceQty(LuomVal);
        returnRequestDetailAdapter.notifyItemChanged(pos);
        footerPriceCalculation(pos);


    }

    @Override
    public void SaveData(String Comment, String isPage, String date, String pKey) {

    }


    @Override
    public void confirm1(byte[] byteArray, String reasonId) {

    }

    @Override
    public void confirms(byte[] byteArray, String reasonId, String Pos) {
        try {
            retRqList.get(Integer.parseInt(Pos)).setItem_img(byteArray);
            retRqList.get(Integer.parseInt(Pos)).setReasonId(reasonId);
            if (byteArray != null) {
                if (byteArray.length > 0) {
                    ReturnRequestDetailDataModel model = new ReturnRequestDetailDataModel();
                    model.setItem_img(byteArray);
                    model.setPrd_id(retRqList.get(Integer.parseInt(Pos)).getPrd_id());
                    model.setReasonId(reasonId);
                    ReturnRequestImageTableAdapter.insertAllCaptureImage(model);
                }
            }
            returnRequestDetailAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void callPopup(int pos) {
        try {
            ReturnRequestImageFragment returnRequestFragment = new ReturnRequestImageFragment();
            Bundle bundle = new Bundle();
            bundle.putString("itemcode", retRqList.get(pos).getItemCode());
            bundle.putString("itemname", retRqList.get(pos).getItemName());
            bundle.putString("pos", String.valueOf(pos));
            bundle.putString("Reason", retRqList.get(pos).getReasonId());

            bundle.putByteArray("itemImg", retRqList.get(pos).getItem_img());
            returnRequestFragment.setArguments(bundle);
            returnRequestFragment.show(getSupportFragmentManager(), "ImageFragment");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


//        private String returnReqJson() {
//
//        ArrayList<ReturnRequestDetailDataModel> list = new ArrayList<>();
//        for (int i = 0; i < retRqList.size(); i++) {
//            ReturnRequestDetailDataModel model = retRqList.get(i);
//            if (!model.getCaseQty().equals("0") || !model.getPieceQty().equals("0"))
//            {
//                list.add(model);
//            }
//        }
//
//
//        JSONObject obj;
//        JSONArray jsonArray = new JSONArray();
//        for (int i = 0; i < list.size(); i++) {
//            double lineTotal=0.0;
//            lineTotal = (Double.parseDouble(list.get(i).getCaseQty()) * Double.parseDouble(list.get(i).getCasePrice())) +
//                    (Double.parseDouble(list.get(i).getPieceQty()) * Double.parseDouble(list.get(i).getPiecePrice()));
//
//            obj = new JSONObject();
//            try {
//               // if (!retRqList.get(i).getPrd_id().equals("0") || !retRqList.get(i).getTrnOutLUomQty().equals("0")) {
//                    obj.put("prdID", list.get(i).getPrd_id());
//                    obj.put("HigherUOM", list.get(i).getHuom());
//                    obj.put("HigherQty", list.get(i).getCaseQty());
//                    obj.put("LowerUOM", list.get(i).getLuom());
//                    obj.put("LowerQty", list.get(i).getPieceQty());
//                    obj.put("reason", list.get(i).getReasonId());
//                obj.put("HigherPrice", list.get(i).getCasePrice());
//                obj.put("LowerPrice", list.get(i).getPiecePrice());
//                obj.put("LineTotal", String.valueOf(lineTotal));
//                obj.put("Vat", list.get(i).getVatPercent());
//                obj.put("GrandTotal", String.valueOf(lineTotal));
//                //   }
//
//            } catch (JSONException e) {
//                e.printStackTrace();
//            }
//            jsonArray.put(obj);
//        }
//        Loggable.d("json: ", String.valueOf(jsonArray));
//        return String.valueOf(jsonArray);
//
//    }
//
//}
private String getBatchJson() {
    JSONArray jsonArray = new JSONArray();//null;
        try {
            ArrayList<BatchArrayList> data = ReturnRequestSingleInvoiceBatchTableAdapter.getAllBatchDataForUpload();
            JSONObject obj;
            jsonArray = new JSONArray();
            for (int i = 0; i < data.size(); i++) {
                obj = new JSONObject();
                try {
                    obj.put("BatchNumber", data.get(i).getBatchNumber());
                    obj.put("ExpiryDate", data.get(i).getBatch_Date());
                    obj.put("BaseUOM", data.get(i).getBatch_Uom());
                    obj.put("OrderedQty", "0");
                    obj.put("AdjustedQty", "0");
                    obj.put("LoadInQty", data.get(i).getBatchQty());
                    obj.put("itm_ID", data.get(i).getItemId());
                    obj.put("InvID", data.get(i).getSalId());
                    obj.put("TransType", data.get(i).getTransType());

                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    return String.valueOf(jsonArray);
}
    private String returnReqJson() {
        ArrayList<ReturnRequestDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < retRqList.size(); i++) {
            ReturnRequestDetailDataModel model = retRqList.get(i);
            if (!model.getCaseQty().equals("0") || !model.getPieceQty().equals("0")) {
                list.add(model);
            }
        }

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            double lineTotal = 0.0;
            ReturnRequestDetailDataModel item = list.get(i);

            double caseQty = parseDoubleSafely(item.getCaseQty());
            double casePrice = parseDoubleSafely(item.getCasePrice());
            double pieceQty = parseDoubleSafely(item.getPieceQty());
            double piecePrice = parseDoubleSafely(item.getPiecePrice());

            lineTotal = (caseQty * casePrice) + (pieceQty * piecePrice);

            obj = new JSONObject();
            try {
                obj.put("prdID", item.getPrd_id());
                obj.put("HigherUOM", item.getHuom());
                obj.put("HigherQty", item.getCaseQty());
                obj.put("LowerUOM", item.getLuom());
                obj.put("LowerQty", item.getPieceQty());
                obj.put("reason", item.getReasonId());
                obj.put("HigherPrice", item.getCasePrice());
                obj.put("LowerPrice", item.getPiecePrice());
                obj.put("LineTotal", String.valueOf(lineTotal));
                obj.put("Vat", item.getVatPercent());
                obj.put("GrandTotal", String.valueOf(lineTotal));
                obj.put("TransType", item.getTransType());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        Loggable.d("json: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);
    }

    private double parseDoubleSafely(String value) {
        if (value == null || value.trim().isEmpty()) {
            return 0.0;
        }
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            // Handle the exception or log the error
            Log.e("", "Invalid number format: " + value, e);
            return 0.0;
        }
    }
    private String createApprovalIdDetailJson() {

        JSONArray jsonArray = new JSONArray();
        JSONObject obj;

        String headerId = RetRequestPriceChangeApprovalStatusTableAdapter.getHeaderIdIfNotRejected();

        if (headerId != null && !headerId.isEmpty()) {
            try {
                obj = new JSONObject();
                obj.put("pch_ID", headerId); // ✅ only header id
                jsonArray.put(obj);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        return jsonArray.toString();
    }

}
