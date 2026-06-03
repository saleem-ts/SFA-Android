package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestWOInvoiceDetail;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Environment;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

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
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeApprovalStatusTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeListener;

import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ReturnReqPriceChange.PriceChangeRetRequestApprovalFragment;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ReturnReqPriceChange.PriceChangeReturnRequestActivity;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ReturnReqPriceChange.RetRequestPriceChangeApprovalStatusTableAdapter;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.ReturnRequestDetailDataModel;
import com.product.sfa.merchandising.schedulereturnrequest.Confirmation.ReturnRequestConfirmActivity;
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

import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.RetReqImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.RetRequestPriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestSingleInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporaryOrderRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderDetailsDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.TransactionIdDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.VolleyMultipartRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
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

import static com.product.sfa.utils.volley.Constants.PostRetRequestPriceUpdateApprovalKeys;
import static com.product.sfa.utils.volley.Constants.PostRetRequestPriceUpdateApprovalPhp;
import static com.product.sfa.utils.volley.Constants.PostRetRequestPriceUpdateApprovalTag;
import static com.product.sfa.utils.volley.Constants.PostScheduledReturnRequestPHP;
import static com.product.sfa.utils.volley.Constants.PostScheduledReturnRequestTag;
import static com.product.sfa.utils.volley.Constants.RetTransAttachmentImagePHP;
import static com.product.sfa.utils.volley.Constants.uploadReturnPHP;
// Return request without invoice activity

public class ScheduleReturnRequestWOInvoiceDetailActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack, ReturnRequestImageListener, CollectionDetailsListener, PriceChangeListener {
    View albView;
    ImageView ivBack,ivMenu;
    RelativeLayout rlBack,rlClear;
    RecyclerView rvReturnReqList;
    Button btn_proceed,btn_approval;
    EditText etSearch;
    TextView tvActivityTitle,tvNoData,tvSubTot,tvVat,tvTotAmt;
    private ScheduleReturnRequestWOInvoiceAdapter returnRequestDetailAdapter;
    private ArrayList<ReturnRequestDetailDataModel> retRqList = new ArrayList<>();
    private ArrayList<ReturnRequestDetailDataModel> retRqList1 = new ArrayList<>();
    String customer_id, transaction_id, fromPage,Qty="N",flag ="N",TransID,RetReqSeq,reasonId,pos,isApproved = "N";
    private ArrayList<RouteItemDataModel> item_list = new ArrayList<>();
    byte[] Array=null;
    private RequestQueue rQueue;
    Context context;
    Boolean alertFlag = false;
    private LogFile logFile;
    byte[] byteArray;
    String priceChangeId = "";

    double subTotal1 = 0.00;
    double vatPercent1 = 0.00;
    double total1 = 0.00;

    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    ProgressBar progressBar;
    CustomerDataModel cusData;

    private ArrayList<CollectionReqDetailsDataModel> collection_details = new ArrayList<>();
    private ArrayList<CollectionReqDetailsDataModel> collection_details1 = new ArrayList<>();
    String[] ItemCode = {"40047977","40047977","40047977","40047977"};
    String[] ItemName = {"Divelle Farfalle Faralle Pasta 500mg Offer Pack","Divelle Farfalle Faralle Pasta 500mg Offer Pack","Divelle Farfalle Faralle Pasta 500mg Offer Pack","Divelle Farfalle Faralle Pasta 500mg Offer Pack"};
    String[] HQty = {"4","3","2","8"};
    String[] LQty = {"4","3","2","8"};
    Spinner transactionSpinner;
    SpinnerAdapter transactionAdapter;
    ArrayList<SpinnerDataModel> transactionList;
    LanguageManager languageManager;

    ArrayList<ReturnRequestDetailDataModel> list = new ArrayList<>();
    String img="N",reason="N";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            ReturnRequestImageTableAdapter.init(this);
            RetReqImageAndPdfTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            TransactionIDTableAdapter.init(this);
            TempReturnRequestTableAdapter.init(this);
            TemporaryOrderRequestTableAdapter.init(this);
            RetRequestPriceChangeTempTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            RetRequestPriceChangeApprovalStatusTableAdapter.init(this);
            RouteTableAdapter.init(this);
            setContentView(R.layout.activity_schedule_return_request_w_o_invoice_detail);
            getIntentValues();
            cast();
            initValuesToViews();
            initRecyclerView("");
//            getItemData("normal", "", 1);
            setSpinnerForAllTransaction();
            listener();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage", getResources().getString(R.string.ok), "", "","");
        }
    }


    @Override
    protected void onResume() {
        super.onResume();
//        registerReceiver(broadcastReceiver, new IntentFilter("backClick"));
        try {
            getItemData("normal", "", 1);
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

//            String approvalNeeded = cusData.getRcs_EnableRetPriceChangeApproval();
            String approvalNeeded = CustomerTableAdapter.getIsRetReqPriceChangeApprovalEnabled(customer_id);
            if (isApproved.equals("N")) {
                if (CustomerTableAdapter.getIsRetReqPriceChangeEnabled(customer_id).equals("Y")) {
                    if (approvalNeeded.equals("Y")) {   // approval based on setting
                        if (RetRequestPriceChangeTempTableAdapter.IsPriceChange() > 0) {
                            ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
                            list = TempReturnRequestTableAdapter.getDataForPriceChangeCheck();
                            for (int i = 0; i < list.size(); i++) {
                                String priceChangeStatus = RetRequestPriceChangeApprovalStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_ID());

                                if (RetRequestPriceChangeTempTableAdapter.IsUomExist(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id()) > 0 && (!priceChangeStatus.equals("R") || !priceChangeStatus.equals("A"))) {
                                    approvalNeeded = "Y";
                                    break;
                                } else if (RetRequestPriceChangeTempTableAdapter.IsUomExist(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id()) > 0 && (!priceChangeStatus.equals("R") || !priceChangeStatus.equals("A"))) {
                                    approvalNeeded = "Y";
                                    break;
                                } else {
                                    approvalNeeded = "N";
                                }
                            }

                            if (approvalNeeded.equals("Y")) {
                                btn_proceed.setVisibility(View.GONE);
                                btn_approval.setVisibility(View.VISIBLE);
                            } else {
                                btn_proceed.setVisibility(View.VISIBLE);
                                btn_approval.setVisibility(View.GONE);
                            }

                        } else {
                            btn_proceed.setVisibility(View.VISIBLE);
                            btn_approval.setVisibility(View.GONE);
                        }
                    } else {
                        btn_proceed.setVisibility(View.VISIBLE);
                        btn_approval.setVisibility(View.GONE);
                    }
                } else {
                    btn_proceed.setVisibility(View.VISIBLE);
                    btn_approval.setVisibility(View.GONE);
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage1", getResources().getString(R.string.ok), "", "","");
        }
    }

//    @Override
//    protected void onPause() {
//        super.onPause();
//        unregisterReceiver(broadcastReceiver);
//    }
//    BroadcastReceiver broadcastReceiver = new BroadcastReceiver() {
//        @Override
//        public void onReceive(Context context, Intent intent) {
//            if ("backClick".equals(intent.getAction())) {
//                byte[] byteArray = intent.getByteArrayExtra("img");
//                String reasonId = intent.getStringExtra("reason");
//                String pos = intent.getStringExtra("pos");
//
//                collection_details.get(Integer.parseInt(pos)).setItem_img(byteArray);
//                collection_details.get(Integer.parseInt(pos)).setReasonId(reasonId);
//
//                if (byteArray != null && byteArray.length > 0) {
//                    ReturnRequestDetailDataModel model = new ReturnRequestDetailDataModel();
//                    model.setItem_img(byteArray);
//                    model.setPrd_id(collection_details.get(Integer.parseInt(pos)).getCld_itm_id());
//                    model.setReasonId(reasonId);
//                    ReturnRequestImageTableAdapter.insertAllCaptureImage(model);
//                    TempReturnRequestTableAdapter.updateUploadStatus(byteArray, reasonId, collection_details.get(Integer.parseInt(pos)).getCld_itm_id());
//                }
//
//                returnRequestDetailAdapter.notifyDataSetChanged();
//                returnRequestDetailAdapter.notifyItemChanged(Integer.parseInt(pos));
//            }
//        }
//    };

    //    @Override
//    protected void onResume() {
//        super.onResume();
//        this.registerReceiver(broadcastReceiver, new IntentFilter("backClick"));
//        broadcastReceiver = new BroadcastReceiver() {
//            @Override
//            public void onReceive(Context arg0, Intent intent) {
//
//                String action = intent.getAction();
//                if (action.equals("backClick")) {
//                    byteArray = intent.getByteArrayExtra("img");
//                    reasonId = intent.getStringExtra("reason");
//                    pos = intent.getStringExtra("pos");
//                    // unregisterReceiver(broadcast_reciever3);
//
//
//                }
//                collection_details.get(Integer.parseInt(pos)).setItem_img(byteArray);
//                collection_details.get(Integer.parseInt(pos)).setReasonId(reasonId);
//                if (byteArray != null) {
//                    if (byteArray.length > 0) {
//                        ReturnRequestDetailDataModel model = new ReturnRequestDetailDataModel();
//                        model.setItem_img(byteArray);
//                        model.setPrd_id( collection_details.get(Integer.parseInt(pos)).getCld_itm_id());
//                        model.setReasonId(reasonId);
//                        ReturnRequestImageTableAdapter.insertAllCaptureImage(model);
//                        TempReturnRequestTableAdapter.updateUploadStatus(byteArray,reasonId,collection_details.get(Integer.parseInt(pos)).getCld_itm_id());
//                    }
//                }
//                returnRequestDetailAdapter.notifyDataSetChanged();
//
//                returnRequestDetailAdapter.notifyItemChanged(Integer.parseInt(pos));
//            }
//        };
////        try {
//            getItemData("normal","",1);
//            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
//
//            String approvalNeeded = cusData.getRcs_EnableRetPriceChangeApproval();
//            if (isApproved.equals("N")) {
//                if (CustomerTableAdapter.getIsRetReqPriceChangeEnabled(customer_id).equals("Y")) {
//                    if(approvalNeeded.equals("Y")) {   // approval based on setting
//                        if (RetRequestPriceChangeTempTableAdapter.IsPriceChange() > 0) {
//                            ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
//                            list = TempReturnRequestTableAdapter.getDataForPriceChangeCheck();
//                            for (int i = 0; i < list.size(); i++) {
//                                if (RetRequestPriceChangeTempTableAdapter.IsUomExist(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id()) > 0) {
//                                    approvalNeeded = "Y";
//                                    break;
//                                } else if (RetRequestPriceChangeTempTableAdapter.IsUomExist(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id()) > 0) {
//                                    approvalNeeded = "Y";
//                                    break;
//                                } else {
//                                    approvalNeeded = "N";
//                                }
//                            }
//
//                            if (approvalNeeded.equals("Y")) {
//                                btn_proceed.setVisibility(View.GONE);
//                                btn_approval.setVisibility(View.VISIBLE);
//                            } else {
//                                btn_proceed.setVisibility(View.VISIBLE);
//                                btn_approval.setVisibility(View.GONE);
//                            }
//
//                        } else {
//                            btn_proceed.setVisibility(View.VISIBLE);
//                            btn_approval.setVisibility(View.GONE);
//                        }
//                    }
//                    else{
//                        btn_proceed.setVisibility(View.VISIBLE);
//                        btn_approval.setVisibility(View.GONE);
//                    }
//                } else {
//                    btn_proceed.setVisibility(View.VISIBLE);
//                    btn_approval.setVisibility(View.GONE);
//                }
//            }
//
//
////        } catch (Exception ex) {
////            showAlertDialog(getResources().getString(R.string.alert), ex.getLocalizedMessage(), getResources().getString(R.string.ok), "", "");
////        }
//    }
    @Override
    public void finishPriceChange(String pch_ID) {
        try {
            getItemData("normal", "", 1);
            btn_proceed.setVisibility(View.VISIBLE);
            btn_approval.setVisibility(View.GONE);
            initRecyclerView("approved");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage2", getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        try {
            if (getIntent().hasExtra("customer_id")) {
                customer_id = getIntent().getStringExtra("customer_id");
                transaction_id = getIntent().getStringExtra("transaction_id");
                fromPage = getIntent().getStringExtra("fromPage");
                RetReqSeq = getIntent().getStringExtra("RetReqSeq");
            } else {
                throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage4", getResources().getString(R.string.ok), "", "","");
        }
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_schedule_return_request_wo_invoice);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivMenu = albView.findViewById(R.id.iv_menu);
            tvNoData = findViewById(R.id.tv_nodata_return_retuest);
            tvSubTot = findViewById(R.id.tv_sub_total_amount);
            tvVat = findViewById(R.id.tv_vat_amount);
            tvTotAmt = findViewById(R.id.tv_total_amount);
            rvReturnReqList = findViewById(R.id.rv_items);
            transactionSpinner = findViewById(R.id.sp_additem_brand);
            btn_proceed = findViewById(R.id.btn_proceed);
            btn_approval = findViewById(R.id.btn_send_for_approval);
            etSearch = findViewById(R.id.et_search);
            rlClear = findViewById(R.id.rel_clear_search_item_list);
            transactionList = new ArrayList<>();
            rvReturnReqList = findViewById(R.id.rv_items);

            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
            if (logFile == null)
                logFile = new LogFile(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage5", getResources().getString(R.string.ok), "", "","");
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
    public void onBackPressed() {
        try {
            TempReturnRequestTableAdapter.deleteTempOrderRequestTable();
            RetRequestPriceChangeTempTableAdapter.deletePriceChangeTable();
            RetRequestPriceChangeApprovalStatusTableAdapter.deleteApprovalTable();
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage6", getResources().getString(R.string.ok), "", "","");
        }
    }


    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {

                TempReturnRequestTableAdapter.deleteTempOrderRequestTable();
                RetRequestPriceChangeTempTableAdapter.deletePriceChangeTable();
                RetRequestPriceChangeApprovalStatusTableAdapter.deleteApprovalTable();
                finish();
            });

            btn_proceed.setOnClickListener(view -> {
                String id = transactionList.get(transactionSpinner.getSelectedItemPosition()).getId();
                if (id.equals("0")) {
                    showAlertDialog(getResources().getString(R.string.alert)
                            , getResources().getString(R.string.Select_Return_Type)
                            , getResources().getString(R.string.Ok), "", "", null);
                } else {


                    ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();

                    list = TempReturnRequestTableAdapter.getNewCollectionDetails();
                    for (int i = 0; i < list.size(); i++) {
                        Log.d("getCaseQty ", list.get(i).getH_uom_qty());
                        Log.d("getCaseQty ", list.get(i).getL_uom_qty());
                        if (!list.get(i).getH_uom_qty().equals("0") || !list.get(i).getL_uom_qty().equals("0")) {
                            Qty = "Y";
                            break;
                        }

                    }
                    if (Qty.equals("Y")) {
                        showAlertDialog("", getResources().getString(R.string.do_u_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed", null);
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert)
                                , getResources().getString(R.string.please_add_requested_quantity)
                                , getResources().getString(R.string.Ok), "", "", null);
                    }
                }
            });
            btn_approval.setOnClickListener(v -> {




                if (!isDataChangeInAddNew()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "");
                }
                else if (!isDataChangeInPriceChange()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity_for_price_change), getResources().getString(R.string.ok), "", "");
                } else {
                    sendPriceChangeApprovalPhp();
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
                        returnRequestDetailAdapter.updateList(collection_details);
                        tvNoData.setVisibility(View.GONE);

                        rlClear.setVisibility(View.INVISIBLE);
                        rvReturnReqList.scrollToPosition(0);
                    }
                }

            });

            etSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                    if (actionId == EditorInfo.IME_ACTION_DONE) {
                        if (etSearch.getText().length() > 0) {
                            rlClear.setVisibility(View.VISIBLE);

                            getItemData("normal", etSearch.getText().toString(), 1);


                        } else {
                            rlClear.setVisibility(View.INVISIBLE);
                            rvReturnReqList.scrollToPosition(0);

                            getItemData("normal", "", 1);

                        }
                        return true; // Return true to indicate you have handled the action
                    }
                    return false; // Return false if you have not handled the action
                }
            });
            rlClear.setOnClickListener(view -> {
                etSearch.setText("");
                i = 1;
                getItemData("normal", "", 1);
                tvNoData.setVisibility(View.GONE);
//            tvCount.setText(String.valueOf(invList.size()));
            });


            //Pagination process
            rvReturnReqList.addOnScrollListener(new RecyclerView.OnScrollListener() {

                @Override
                public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                    super.onScrolled(recyclerView, dx, dy);
                    // Check if the last item is visible
                    int lastVisibleItemPosition = layoutManager.findLastCompletelyVisibleItemPosition();
                    int itemCount = layoutManager.getItemCount();
                    if (lastVisibleItemPosition == itemCount - 1) {
                        // End of list is reached
                        // Perform the desired action here
                        if (etSearch.getText().toString().length() <= 0) {
                            if (stopFunctionCall.equals("0")) {
                                progressFlag = "1";
                                i++;
                                getItemData("scroll", "", i);
                            }
                        } else if (etSearch.getText().toString().length() > 0) {
                            if (stopFunctionCall.equals("0")) {
                                progressFlag = "1";
                                i++;
                                getItemData("scroll", etSearch.getText().toString(), i);
                            }
                        }
                    }

                }

                public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                    super.onScrollStateChanged(recyclerView, newState);
                    switch (newState) {
                        case RecyclerView.SCROLL_STATE_IDLE:
                            //The RecyclerView is not scrolling
                            btn_proceed.setAlpha(1.0f);
                            btn_proceed.setEnabled(true);

                            break;
                        case RecyclerView.SCROLL_STATE_DRAGGING:
                            //Scrolling now
                            btn_proceed.setAlpha(0.5f);
                            btn_proceed.setEnabled(false);

                            break;
                        case RecyclerView.SCROLL_STATE_SETTLING:
                            //Scroll Settling
                            btn_proceed.setAlpha(0.5f);
                            btn_proceed.setEnabled(false);
                            break;
                    }
                }

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage7", getResources().getString(R.string.ok), "", "","");
        }
    }


    public Boolean isDataChangeInAddNew() {
        ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
        list = TemporaryOrderRequestTableAdapter.getNewCollectionDetails();
        if(list.size()>0) {
            try {
                for (int i = 0; i < list.size(); i++) {
                    if (!((list.get(i).getH_uom_qty().equals("0")) & (list.get(i).getL_uom_qty().equals("0")))) {
                        return true;
                    }
                }
            }
            catch (Exception e){
                showAlertDialog("Alert4", String.valueOf(e), getString(R.string.ok), "", "","");
            }
            return false;
        }
        else {
            try {
                for (int i = 0; i < collection_details.size(); i++) {
                    if (!((collection_details.get(i).getCaseQty().equals("0")) & (collection_details.get(i).getPieceQty().equals("0")))) {
                        return true;
                    }
                }
            }
            catch (Exception e){
                showAlertDialog("Alert5", String.valueOf(e), getString(R.string.ok), "", "","");
            }
            return false;
        }
    }

    public ArrayList<CollectionReqDetailsDataModel> filter(String searchKey) {

        ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
        try{
            for (int i = 0; i < collection_details.size(); i++) {
                CollectionReqDetailsDataModel model = collection_details.get(i);
                if (model.getPrdCode().toLowerCase().contains(searchKey) || model.getItm_name().toLowerCase().contains(searchKey)) {
                    list.add(model);
                }
            }
            if (searchKey.equals("")) {
                tvNoData.setVisibility(View.GONE);

                return collection_details;

            } else {
                if (list.size() > 0) {
                    tvNoData.setVisibility(View.GONE);
                } else {
                    tvNoData.setVisibility(View.VISIBLE);
//                tvCount.setText("0");
                }
            }
        }
        catch (Exception e){
            showAlertDialog("Alert6", String.valueOf(e), getString(R.string.ok), "", "","");
        }
        return list;
    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.without_invoice));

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
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage8", getResources().getString(R.string.ok), "", "","");
        }
    }
    private void initRecyclerView(String isApproved) {
        try {

            SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rvReturnReqList.getItemAnimator();
            itemAnimator.setSupportsChangeAnimations(false);
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvReturnReqList.setLayoutManager(layoutManager);

            returnRequestDetailAdapter = new ScheduleReturnRequestWOInvoiceAdapter(this, collection_details, customer_id, total1, isApproved);
            rvReturnReqList.setAdapter(returnRequestDetailAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage9", getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getItemData(String type,String prdName,int count) {
        try {
            if (type.equals("normal")) {
                collection_details.clear();

            }
            if (progressBar != null && !isFinishing() && !isDestroyed()) {
                progressBar.show();
            }


            String query = "c.cus_id in (" + customer_id + ")";
            if (!prdName.equals("")) {
                query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
            }
//            item_list = (RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeOrderForSpinnerRet(count, query, customer_id));

            item_list = (RouteItemsTableAdapter.getAllItemRetRequestWO(count, query, customer_id));

            for (int i = 0; i < item_list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
//                if (!item_list.get(i).getPrd_ID().equals("847")) {
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_name(item_list.get(i).getPrd_Name());
                    } else {
                        model.setItm_name(item_list.get(i).getPrd_nameArabic());
                    }
                    model.setPrdCode(item_list.get(i).getPrd_code());
                    model.setPrdID(item_list.get(i).getPrd_ID());
                    model.setReasonId(item_list.get(i).getReasonId());
                    model.setItem_img(item_list.get(i).getItem_img());
                    model.setSpec(item_list.get(i).getSpec());
                    model.setIndex(i);

                    model.setIsVatEnabled(item_list.get(i).getIsVat());
                    if (item_list.get(i).getIsVat().equals("Y")) {
                        model.setVatPercent(item_list.get(i).getVatPerc());
                    } else {
                        model.setVatPercent("0.00");
                    }
                    model.setCaseQty(item_list.get(i).getH_uom_Qty());
                    model.setPieceQty(item_list.get(i).getL_uom_Qty());
                    model.setCld_itm_id(item_list.get(i).getPrd_ID());
                    model.setUpc(item_list.get(i).getPrd_upc());
                    model.setCatId(item_list.get(i).getPrd_cat_id());
                    model.setSubCatID(item_list.get(i).getPrd_sct_id());
                    model.setH_uom_name(item_list.get(i).getH_uom_name());
                    model.setL_uom_name(item_list.get(i).getL_uom_name());
//            model.setL_uom_name(RouteItemsSelUOMTableAdapter.getUomName(item_list.get(i).getPrd_ID(),item_list.get(i).getL_uom_id()));
////
//            model.setH_uom_name(RouteItemsSelUOMTableAdapter.getUomName(item_list.get(i).getPrd_ID(),item_list.get(i).getH_uom_id()));
//            model.setL_uom_name(RouteItemsSelUOMTableAdapter.getUomName(item_list.get(i).getPrd_ID(),item_list.get(i).getL_uom_id()));
////                model.setL_uom_name(item_list.get(i).getL_uom_name());

                    model.setSortOrder(0);
                    if (model.getH_uom_name() != null &&
                        model.getH_uom_name().equals(model.getL_uom_name()))  {
                        model.setL_uom_name("");
                        model.setPieceQty("0");
                        model.setLowerUpc("0");
                        model.setPiecePrice("-");
                    }
                    model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                    model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                    model.setCasePrice(item_list.get(i).getCasePrice());
                    model.setPiecePrice(item_list.get(i).getPiecePrice());
                    model.setLowerUpc(item_list.get(i).getL_uom_upc());
                    model.setHigherUpc(item_list.get(i).getH_uom_upc());
                    model.setWeighingItem(item_list.get(i).getWeighingItem());

                    model.setItmImage(item_list.get(i).getPrd_Image());
                    model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
                    model.setIs_promotion(item_list.get(i).getIs_promotion());
                    model.setIndex(i);
                    model.setReasonId(item_list.get(i).getReasonId());

                    String priceChangeStatus = RetRequestPriceChangeApprovalStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_ID());
                    if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                        model.setPriceChangeStatus("");
                    } else {
                        model.setPriceChangeStatus(priceChangeStatus);
                    }
                String HeaderID = RetRequestPriceChangeApprovalStatusTableAdapter.getHeaderIdIfNotRejected();
                    model.setApprovalHeaderId(HeaderID);



                if (RetRequestPriceChangeTempTableAdapter.IsItemExistsInDbSales(item_list.get(i).getPrd_ID()) > 0) {

                        if (priceChangeStatus.equals("R") || priceChangeStatus.equals("A")) {
                            model.setIsPriceChange("Y");
                        } else {
                            model.setIsPriceChange("N");
                        }
                        if (priceChangeStatus.equals("R")) {
                            model.setCasePrice(item_list.get(i).getCasePrice());
                            model.setPiecePrice(item_list.get(i).getPiecePrice());
                        } else {
//                        if(RetRequestPriceChangeTempTableAdapter.IsUOMItemExistsInDb(item_list.get(i).getPrd_ID(),item_list.get(i).getH_uom_id()) > 0)
                            model.setCasePrice(RetRequestPriceChangeTempTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getH_uom_id()));
                            //   try {
//                            if(RetRequestPriceChangeTempTableAdapter.IsUOMItemExistsInDb(item_list.get(i).getPrd_ID(),item_list.get(i).getL_uom_id()) > 0)
                            model.setPiecePrice(RetRequestPriceChangeTempTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getL_uom_id()));
//                        } catch (Exception ex) {
////                            if(RetRequestPriceChangeTempTableAdapter.IsUOMItemExistsInDb(item_list.get(i).getPrd_ID(),item_list.get(i).getL_uom_id()) > 0)
//                            model.setPiecePrice(RetRequestPriceChangeTempTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getH_uom_id()));
//
//                        }
                        }
                    } else {
                        model.setIsPriceChange("N");

                        model.setCasePrice(item_list.get(i).getCasePrice());
                        if (item_list.get(i).getCasePrice() == (null)) {
                            model.setCasePrice("0");
                        }
                        model.setPiecePrice(item_list.get(i).getPiecePrice());
                        if (item_list.get(i).getPiecePrice() == (null)) {
                            model.setPiecePrice("0");
                        }
                    }

//                }
                collection_details.add(model);
            }


            if (collection_details.size() > 0) {
                if (progressFlag.equals("1")) {
                    stopFunctionCall = "0";
                }
            } else {
                if (progressFlag.equals("1")) {
                    stopFunctionCall = "1";
                }
            }
            priceCalculation();
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }

            returnRequestDetailAdapter.notifyDataSetChanged(); //notify to the adapter
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage10", getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void PlusPressed(int pos) {
        try {

            int itemExist = TempReturnRequestTableAdapter.IsItemExistsInDb(collection_details.get(pos).getCld_itm_id());

            ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
            if (itemExist > 0) {
                SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
                list.setCld_itm_id(collection_details.get(pos).getCld_itm_id());
                list.setH_uom_price(collection_details.get(pos).getCasePrice());
                list.setL_uom_price(collection_details.get(pos).getPiecePrice());
                list.setH_uom_qty(collection_details.get(pos).getCaseQty());
                list.setL_uom_qty(collection_details.get(pos).getPieceQty());
                list.setH_uom_id(collection_details.get(pos).getSelectedHigherUom());
                list.setL_uom_id(collection_details.get(pos).getSelectedLowerUom());
                list.setH_uom_upc(collection_details.get(pos).getHigherUpc());
                list.setL_uom_upc(collection_details.get(pos).getLowerUpc());
                list.setLineTotal(collection_details.get(pos).getLineTotal());
                list.setOdd_TotalQty(collection_details.get(pos).getOdd_TotalQty());
                list.setCatId(collection_details.get(pos).getCatId());
                list.setSubCatId(collection_details.get(pos).getSubCatID());
                list.setDiscount(0.00);
                list.setIsVatEnabled(collection_details.get(pos).getIsVatEnabled());
                if (collection_details.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));

                } else {
                    list.setVatPercent("0.00");
                }
                //list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));
                list.setUpc(collection_details.get(pos).getUpc());
                list.setIs_mus_sell_item(collection_details.get(pos).getIs_mus_sell_item());
                model.add(list);
                TempReturnRequestTableAdapter.insertAllTempOrderRequest(model);
            } else if (Double.parseDouble(collection_details.get(pos).getCaseQty()) > 0 || Double.parseDouble(collection_details.get(pos).getPieceQty()) > 0) {
                SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
                list.setCld_itm_id(collection_details.get(pos).getCld_itm_id());
                list.setH_uom_price(collection_details.get(pos).getCasePrice());
                list.setL_uom_price(collection_details.get(pos).getPiecePrice());
                list.setH_uom_qty(collection_details.get(pos).getCaseQty());
                list.setL_uom_qty(collection_details.get(pos).getPieceQty());
                list.setH_uom_id(collection_details.get(pos).getSelectedHigherUom());
                list.setL_uom_id(collection_details.get(pos).getSelectedLowerUom());
                list.setH_uom_upc(collection_details.get(pos).getHigherUpc());
                list.setL_uom_upc(collection_details.get(pos).getLowerUpc());
                list.setLineTotal(collection_details.get(pos).getLineTotal());
                list.setOdd_TotalQty(collection_details.get(pos).getOdd_TotalQty());
                list.setCatId(collection_details.get(pos).getCatId());
                list.setSubCatId(collection_details.get(pos).getSubCatID());
                list.setDiscount(0.00);
                list.setIsVatEnabled(collection_details.get(pos).getIsVatEnabled());
                if (collection_details.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));

                } else {
                    list.setVatPercent("0.00");
                }
                //list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));
                list.setUpc(collection_details.get(pos).getUpc());
                list.setIs_mus_sell_item(collection_details.get(pos).getIs_mus_sell_item());
                model.add(list);
                TempReturnRequestTableAdapter.insertAllTempOrderRequest(model);

            }
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage11", getResources().getString(R.string.ok), "", "","");
        }



    }

    @Override
    public void SaveData(String Comment, String isPage, String date, String pKey) {

    }

    @Override
    public void confirm1(byte[] byteArray, String reasonId) {

    }

    @Override
    public void confirms(byte[] byteArray,String reasonId,String Pos) {
        try
        {
            collection_details.get(Integer.parseInt(Pos)).setItem_img(byteArray);
            collection_details.get(Integer.parseInt(Pos)).setReasonId(reasonId);
            if (byteArray != null) {
                if (byteArray.length > 0) {
                    ReturnRequestDetailDataModel model = new ReturnRequestDetailDataModel();
                    model.setItem_img(byteArray);
                    model.setPrd_id(collection_details.get(Integer.parseInt(Pos)).getCld_itm_id());
                    model.setReasonId(reasonId);
                    ReturnRequestImageTableAdapter.insertAllCaptureImage(model);
                    TempReturnRequestTableAdapter.updateUploadStatus(byteArray, reasonId, collection_details.get(Integer.parseInt(Pos)).getCld_itm_id());
                }
            }
            returnRequestDetailAdapter.notifyDataSetChanged();

            returnRequestDetailAdapter.notifyItemChanged(Integer.parseInt(Pos));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage13", getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void callPopup(int pos) {
        try {
            Intent intent = new Intent(this, PriceChangeReturnRequestActivity.class);
            intent.putExtra("itemId", collection_details.get(pos).getPrdID());
            intent.putExtra("itemCode", collection_details.get(pos).getPrdCode());
            intent.putExtra("item_image", collection_details.get(pos).getItem_img());
            intent.putExtra("itemName", collection_details.get(pos).getItm_name());
            intent.putExtra("cusId", customer_id);
            intent.putExtra("payType", cusData.getRcs_CusType());
            intent.putExtra("Reason", collection_details.get(pos).getReasonId());
            intent.putExtra("isPriceChange", cusData.getRcs_EnableRetPriceChange());
//        intent.putExtra("higherPrice", collection_details.get(pos).getCasePrice());
//        intent.putExtra("lowerPrice", collection_details.get(pos).getPiecePrice());
            intent.putExtra("fromPage", "returnRequest");
//        intent.putExtra("isApproved", collection_details.get(pos).getPriceChangeStatus());
            intent.putExtra("caseQty", collection_details.get(pos).getCaseQty());
            intent.putExtra("pieceQty", collection_details.get(pos).getPieceQty());
            intent.putExtra("higherUom", collection_details.get(pos).getSelectedHigherUom());
            intent.putExtra("lowerUom", collection_details.get(pos).getSelectedLowerUom());


            intent.putExtra("isApproved", "");
            intent.putExtra("pos", String.valueOf(pos));
//        intent.putExtra("caseQty",  etCsRtnQty.getText().toString().trim());
//        intent.putExtra("pieceQty",etPcRtnQty.getText().toString().trim());
//        intent.putExtra("higherUom", higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getId());
//        if(lowerUomList.size() > 0){
//            intent.putExtra("lowerPrice", lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
//            intent.putExtra("lowerUom", lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getId());
//
//        }
//        intent.putExtra("reasonName", reasonList.get(reasonSpinner.getSelectedItemPosition()).getName());
//        intent.putExtra("reasonId", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
            startActivityForResult(intent, 4);
//        this.startActivity(intent);


//        ReturnRequestImageFragment returnRequestFragment = new ReturnRequestImageFragment();
//        Bundle bundle = new Bundle();
//        bundle.putString("itemcode", collection_details.get(pos).getPrdCode());
//        bundle.putString("itemname", collection_details.get(pos).getItm_name());
//        bundle.putString("pos", String.valueOf(pos));
//        bundle.putString("Reason", collection_details.get(pos).getReasonId());
//
//        bundle.putByteArray("itemImg", collection_details.get(pos).getItem_img());
//        returnRequestFragment.setArguments(bundle);
//        returnRequestFragment.show(getSupportFragmentManager(), "ImageFragment");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage14", getResources().getString(R.string.ok), "", "","");
        }
    }


    private void Insertion(String Signature,String Remark) {
        try {
            ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
            boolean hasSpecY = false;
            list = TempReturnRequestTableAdapter.getNewCollectionDetails();
            for (int i = 0; i < list.size(); i++) {
                byte[] Array = (list.get(i).getItem_img());
                if (Array != null && Array.length > 0) {
                    flag = "Y";
                    break;
                }
                String itemId = list.get(i).getCld_itm_id();
                String spec = RouteItemsTableAdapter.getSpec(itemId);

                if ("Y".equalsIgnoreCase(spec)) {
                    hasSpecY = true;
                }

            }
            retRqList1.clear();
            collection_details1.addAll(collection_details);
            String date = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);
            String Trans = String.valueOf(CustomerVisitStatusTableAdapter.getSingleTrans(customer_id));
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(Trans);
            String value = CustomerTableAdapter.getReturnRequestBatch(customer_id);
            String type = transactionList.get(transactionSpinner.getSelectedItemPosition()).getName();
            if (type.equals("Good Return")) {
                type = "GR";
            } else {
                type = "BR";
            }
            String jsonApprovalIdArray = createApprovalIdDetailJson();

            String batchJson = hasSpecY ? getBatchJson() : "[]";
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
                        .setValues(new String[]{LoginSharedPref.getRouteId(), cseID, customer_id, StartEndDayProcessSharedPref.getUdpId(), type, date, Remark, returnReqJson(), "0", LoginSharedPref.getUsrId(), String.valueOf(subTotal1), String.valueOf(vatPercent1), String.valueOf(total1), Signature, RetReqSeq, batchJson, LoginSharedPref.getRotCompanyCode(), value,jsonApprovalIdArray})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
//        }
//        catch (Exception e){
//            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
//        }
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage15", getResources().getString(R.string.ok), "", "", "");
        }
    }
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
                    obj.put("BaseUOM", "2");
                    obj.put("OrderedQty", "0");
                    obj.put("AdjustedQty", "0");
                    obj.put("LoadInQty", data.get(i).getBatchQty());
                    obj.put("itm_ID", data.get(i).getItemId());
                    obj.put("InvID", "0");
                    obj.put("TransType", "SL");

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
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage16", getResources().getString(R.string.ok), "", "","");
        }
        return String.valueOf(jsonArray);
    }

    private String returnReqJson() {

        ArrayList<SalesOrderDetailsDataModel> list1 = new ArrayList<>();
        list1.clear();

        list1 = TempReturnRequestTableAdapter.getNewCollectionDetails();
        ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
        for (int i = 0; i < list1.size(); i++) {
            SalesOrderDetailsDataModel model = list1.get(i);
            if (!model.getH_uom_qty().equals("0")  || !model.getL_uom_qty().equals("0"))
            {
                list.add(model);
            }
        }
        Log.d("size", String.valueOf(list.size()));

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            double lineTotal=0.0;
            lineTotal = (Double.parseDouble(list.get(i).getH_uom_qty()) * Double.parseDouble(list.get(i).getH_uom_price())) +
                    (Double.parseDouble(list.get(i).getL_uom_qty()) * Double.parseDouble(list.get(i).getL_uom_price()));

            obj = new JSONObject();
            try {
                // if (!retRqList.get(i).getPrd_id().equals("0") || !retRqList.get(i).getTrnOutLUomQty().equals("0")) {
                obj.put("prdID", list.get(i).getCld_itm_id());
                obj.put("HigherUOM", list.get(i).getH_uom_id());
                obj.put("HigherQty", list.get(i).getH_uom_qty());
                obj.put("LowerUOM", list.get(i).getL_uom_id());
                obj.put("LowerQty", list.get(i).getL_uom_qty());
                obj.put("reason", list.get(i).getReasonId());
                obj.put("HigherPrice", list.get(i).getH_uom_price());
                obj.put("LowerPrice", list.get(i).getL_uom_price());
                obj.put("LineTotal", String.valueOf(lineTotal));
                obj.put("Vat", list.get(i).getVatPercent());
                obj.put("GrandTotal", String.valueOf(lineTotal));
                obj.put("TransType", "SL");
                //   }

            } catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//                showAlertDialog(getResources().getString(R.string.alert), "fullMessage17", getResources().getString(R.string.ok), "", "","");
            }
            jsonArray.put(obj);
        }
        Loggable.d("json: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("proceed")) {
                // Insertion();
                Intent intent = new Intent(ScheduleReturnRequestWOInvoiceDetailActivity.this, ReturnRequestConfirmActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("RetReqSeq", RetReqSeq);
                startActivityForResult(intent, 1);
            }
            if (String.valueOf(tag).equals("set")) {
                img = "N";
                reason = "N";
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage18", getResources().getString(R.string.ok), "", "","");
        }
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            if (requestCode == 1) {
                if (resultCode == RESULT_OK) {
                    String signature, Comment;
                    signature = data.getStringExtra("signature");
                    Comment = data.getStringExtra("Comment");
                    customer_id = data.getStringExtra("customer_id");
                    transaction_id = data.getStringExtra("transaction_id");
                    RetReqSeq = data.getStringExtra("RetReqSeq");
                    Insertion(signature, Comment);
                }
            }
            if (requestCode == 2) {
                if (resultCode == RESULT_OK) {
                    String Huom, Huomname, HuomVal, Luom, Luomname, LuomVal, ItemId, hprice, lprice;
                    String Index, pos;
                    Huom = data.getStringExtra("Huom");
                    Huomname = data.getStringExtra("DelHUomName");
                    HuomVal = data.getStringExtra("HuomVal");
                    Luomname = data.getStringExtra("DelLUomName");
                    Luom = data.getStringExtra("Luom");
                    LuomVal = data.getStringExtra("LuomVal");
                    ItemId = data.getStringExtra("PrdId");
                    Index = data.getStringExtra("Index");
                    hprice = data.getStringExtra("hprice");
                    lprice = data.getStringExtra("lprice");
                    pos = data.getStringExtra("index");

                    int indexValue = Integer.parseInt(pos);
                    confirmData(Huom, Huomname, Luom, Luomname, HuomVal, LuomVal, indexValue, ItemId, hprice, lprice, indexValue);
                }
            }
            if (requestCode == 4) {
                try {
                    if (resultCode == RESULT_OK) {

                        byteArray = data.getByteArrayExtra("img");
                        reasonId = data.getStringExtra("reason");
                        pos = data.getStringExtra("pos");

                        collection_details.get(Integer.parseInt(pos)).setItem_img(byteArray);
                        collection_details.get(Integer.parseInt(pos)).setReasonId(reasonId);

//                        Log.d("DEBUG", "Updating pos=" + pos + ", reasonId=" + reasonId);

//                        if (byteArray != null) {
//                            if (byteArray.length > 0) {
//                                ReturnRequestDetailDataModel model = new ReturnRequestDetailDataModel();
//                                model.setItem_img(byteArray);
//                                model.setPrd_id(collection_details.get(Integer.parseInt(pos)).getCld_itm_id());
//                                model.setReasonId(reasonId);
//                                ReturnRequestImageTableAdapter.insertAllCaptureImage(model);
                        TempReturnRequestTableAdapter.updateUploadStatus(byteArray, reasonId, collection_details.get(Integer.parseInt(pos)).getCld_itm_id());
//                            }
//                        }
                        returnRequestDetailAdapter.notifyDataSetChanged();
//                returnRequestDetailAdapter.notifyItemChanged(Integer.parseInt(pos));

                    }
                }
                catch (Exception e){
                    showAlertDialog("Alert10", String.valueOf(e), getString(R.string.ok), "", "","");
                }
            }

            if (requestCode == 3) {
                if(resultCode == RESULT_OK) {
                    String Huom,Huomname, HuomVal, Luom,Luomname, LuomVal ,ItemId,hprice,lprice;
                    String Index, pos;
                    Huom = data.getStringExtra("Huom");
                    HuomVal = data.getStringExtra("HuomVal");
                    Luom = data.getStringExtra("Luom");
                    LuomVal = data.getStringExtra("LuomVal");
                    ItemId = data.getStringExtra("PrdId");
                    Huomname = data.getStringExtra("HUomName");
                    Luomname = data.getStringExtra("LUomName");
                    Index = data.getStringExtra("Index");
                    collection_details.get(Integer.parseInt(Index)).setCaseQty(HuomVal);
                    collection_details.get(Integer.parseInt(Index)).setPieceQty(LuomVal);
                    returnRequestDetailAdapter.notifyDataSetChanged();
                    PlusPressed(Integer.parseInt(Index),HuomVal,LuomVal);

                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage19", getResources().getString(R.string.ok), "", "","");
        }

    }


    public void PlusPressed(int pos,String HuomVal,String LuomVal) {
        try {

            int itemExist = TempReturnRequestTableAdapter.IsItemExistsInDb(collection_details.get(pos).getCld_itm_id());

            ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
            if (itemExist > 0) {
                SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
                list.setCld_itm_id(collection_details.get(pos).getCld_itm_id());
                list.setH_uom_price(collection_details.get(pos).getCasePrice());
                list.setL_uom_price(collection_details.get(pos).getPiecePrice());
//            list.setH_uom_qty(collection_details.get(pos).getCaseQty());
//            list.setL_uom_qty(collection_details.get(pos).getPieceQty());
                list.setH_uom_qty(HuomVal);
                list.setL_uom_qty(LuomVal);
                list.setH_uom_id(collection_details.get(pos).getSelectedHigherUom());
                list.setL_uom_id(collection_details.get(pos).getSelectedLowerUom());
                list.setH_uom_upc(collection_details.get(pos).getHigherUpc());
                list.setL_uom_upc(collection_details.get(pos).getLowerUpc());
                list.setLineTotal(collection_details.get(pos).getLineTotal());
                list.setOdd_TotalQty(collection_details.get(pos).getOdd_TotalQty());
                list.setCatId(collection_details.get(pos).getCatId());
                list.setSubCatId(collection_details.get(pos).getSubCatID());
                list.setDiscount(0.00);
                list.setIsVatEnabled(collection_details.get(pos).getIsVatEnabled());
                list.setReasonId(collection_details.get(pos).getReasonId());
                list.setItem_img(collection_details.get(pos).getItem_img());
                if (collection_details.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));

                } else {
                    list.setVatPercent("0.00");
                }
                //list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));
                list.setUpc(collection_details.get(pos).getUpc());
                list.setIs_mus_sell_item(collection_details.get(pos).getIs_mus_sell_item());
                model.add(list);
                TempReturnRequestTableAdapter.insertRetRequest(model);
            } else if (Double.parseDouble(collection_details.get(pos).getCaseQty()) > 0 || Double.parseDouble(collection_details.get(pos).getPieceQty()) > 0) {
                SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
                list.setCld_itm_id(collection_details.get(pos).getCld_itm_id());
                list.setH_uom_price(collection_details.get(pos).getCasePrice());
                list.setL_uom_price(collection_details.get(pos).getPiecePrice());
                list.setH_uom_qty(HuomVal);
                list.setL_uom_qty(LuomVal);
                list.setH_uom_id(collection_details.get(pos).getSelectedHigherUom());
                list.setL_uom_id(collection_details.get(pos).getSelectedLowerUom());
                list.setH_uom_upc(collection_details.get(pos).getHigherUpc());
                list.setL_uom_upc(collection_details.get(pos).getLowerUpc());
                list.setLineTotal(collection_details.get(pos).getLineTotal());
                list.setOdd_TotalQty(collection_details.get(pos).getOdd_TotalQty());
                list.setCatId(collection_details.get(pos).getCatId());
                list.setSubCatId(collection_details.get(pos).getSubCatID());
                list.setDiscount(0.00);
                list.setIsVatEnabled(collection_details.get(pos).getIsVatEnabled());

                if (collection_details.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));

                } else {
                    list.setVatPercent("0.00");
                }
                //list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));
                list.setUpc(collection_details.get(pos).getUpc());
                list.setIs_mus_sell_item(collection_details.get(pos).getIs_mus_sell_item());
                model.add(list);
                TempReturnRequestTableAdapter.insertAllTempOrderRequest(model);

            }
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage21", getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }



    public void imageUploadDocumentlatest(String ReqID) {
        ArrayList<ReturnRequestDetailDataModel> imageData = ReturnRequestImageTableAdapter.getAllListByImageNotUploaded();
        try {
            if (imageData.size() != 0) {
                byte[] byteArray;
                if (imageData.size() == 0) {

                    byteArray = new byte[0];
                } else {
                    String imgBase64 = Base64.encodeToString(imageData.get(0).getItem_img(), Base64.DEFAULT);
                    byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                }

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
//                                if (progressBar.isShowing()) {
//                                    progressBar.dismiss();
//                                }
                                    Alert(resultResponse);
                                } else {
                                    if (!isFinishing()) {
                                        //  progressBar.dismiss();
                                    }
                                    Log.d("Sucess", "Sucess");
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
//                            if (progressBar.isShowing()) {
//                                progressBar.dismiss();
//                            }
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
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage22", getResources().getString(R.string.ok), "", "","");
        }

    }
    public byte[] base64ToByteArray(String base64Data) {
        return Base64.decode(base64Data, Base64.DEFAULT);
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
//                                        if (progressBar.isShowing()) {
//                                            progressBar.dismiss();
//                                        }
                                        RetReqImageAndPdfTableAdapter.updateErrorUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
                                        imageUploadOrderArInvoiceOtherAttachData(ReqID);
                                        //Alert(resultResponse);
                                    }
                                    else{

                                        if (resultResponse.contains("Success")) {
                                            Log.d("hai","Hai");
                                            RetReqImageAndPdfTableAdapter.updateUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
                                            String ordNumber = RetReqImageAndPdfTableAdapter.getOrderNumber();
                                            String path1 = "/SFA/OrderArInvoice/";
                                            deleteFile(ordNumber,path1);
                                            imageUploadOrderArInvoiceOtherAttachData(ReqID);
                                        } else {

//                                            if (progressBar.isShowing()) {
//                                                progressBar.dismiss();
//                                            }
                                            Log.d("hai","error");
                                            RetReqImageAndPdfTableAdapter.updateErrorUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
                                            imageUploadOrderArInvoiceOtherAttachData(ReqID);
                                            // showAlertDialog("Alert", context.getResources().getString(R.string.image_upload_failed_please_try_again), "OK", "", "","");
                                        }
                                    }


                                } catch (Exception e) {
//                                    if (progressBar.isShowing()) {
//                                        progressBar.dismiss();
//                                    }
                                    Log.d("log3","Hai");
                                    RetReqImageAndPdfTableAdapter.updateErrorUploadStatus("Y",Integer.valueOf(imageData.get(0).getpKey()));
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


            } else {
                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage24", getResources().getString(R.string.ok), "", "","");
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
    public void deleteFile(String fileName,String path) {

        String destinationPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + path+fileName+".pdf";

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
                case Constants.PostScheduledReturnRequestTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar != null && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                                getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.PostScheduledReturnRequestTag, null);
                    } else {
                        if (progressBar != null && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        try {
                            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.PostScheduledReturnRequestJson, Constants.JSON_ARRAY_RESULT);
                            if (res.length > 0) {
                                if (res[0][1].contains("Success")) {
                                    Toast.makeText(this, getResources().getString(R.string.return_request_added), Toast.LENGTH_SHORT).show();
                                    ReturnRequestSingleInvoiceBatchTableAdapter.deleteTempTable();
                                    ;
                                    TransID = res[0][2];
                                    if (flag.equals("Y"))
                                        imageUploadDocumentlatest(TransID);
                                    else
                                        imageUploadOrderArInvoiceOtherAttachData(TransID);
                                    TransactionIdDataModel model = new TransactionIdDataModel();
                                    model.setTransactionId(transaction_id);
                                    model.setType("SHWOI");
                                    TransactionIDTableAdapter.insertTransaction(model);
                                    finish();
                                } else {
                                    showAlertDialog(getResources().getString(R.string.failed), res[0][2], getResources().getString(R.string.ok), "", "", null);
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
                case Constants.PostRetRequestPriceUpdateApprovalTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    } else {
                        try {
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.PostRetRequestPriceUpdateApprovalJson,
                                    Constants.JSON_ARRAY_RESULT);
                            if (res.length > 0) {
                                if (res[0][1].contains("success")) {
//
                                    PriceChangeRetRequestApprovalFragment newDialogFragment = new PriceChangeRetRequestApprovalFragment();
                                    Bundle bundle1 = new Bundle();
                                    bundle1.putString("cusId", customer_id);
                                    bundle1.putString("priceChangeId", res[0][2]);
                                    newDialogFragment.setArguments(bundle1);
                                    FragmentTransaction transaction = this.getSupportFragmentManager().beginTransaction();
                                    newDialogFragment.show(transaction, "New_Dialog_Fragment");

                                } else {
                                    showAlertDialog(res[0][0], res[0][1],
                                            "OK", "", "priceChangeApproval");
                                }

                            }
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.PostRetRequestPriceUpdateApprovalPhp);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }
                        }
                    }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage26", getResources().getString(R.string.ok), "", "","");
        }


    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == PostScheduledReturnRequestTag) {
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.PostScheduledReturnRequestPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), PostScheduledReturnRequestTag);
        }
        if (tag == PostRetRequestPriceUpdateApprovalTag) {
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.PostRetRequestPriceUpdateApprovalPhp);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), PostRetRequestPriceUpdateApprovalTag);
        }
    }

    private void confirmData(String HUom, String Huomname, String LUom, String Luomname,
                             String HuomVal, String LuomVal, int index, String ItemId,
                             String hprice, String lprice,int indexValue) {

//    if (Huomname != null && Huomname.equals("null")) {
//    } else if(Huomname.equals("PCS")) {
//    }
//    else
//    {
//
//    }
//
//    if (Luomname != null && Luomname.equals("null")) {
//        // Do nothing if Luomname is "null"
//        collection_details.get(index).setL_uom_name("PCS");
//
//    } else {
//        // If not null, set L_uom_name
//        collection_details.get(index).setL_uom_name(Luomname);
//    }

        try {
            collection_details.get(index).setH_uom_name(Huomname);
            collection_details.get(index).setSelectedHigherUom(HUom);

            collection_details.get(index).setL_uom_name(Luomname);
            collection_details.get(index).setSelectedLowerUom(LUom);

            collection_details.get(index).setCaseQty(HuomVal);
            collection_details.get(index).setPieceQty(LuomVal);
            collection_details.get(index).setIndex(index);
            collection_details.get(index).setCld_itm_id(ItemId);
            collection_details.get(index).setCasePrice(hprice);
            collection_details.get(index).setPiecePrice(lprice);


            // Notify the adapter to update the UI
            returnRequestDetailAdapter.notifyDataSetChanged();
            PlusPressed(indexValue);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage28", getResources().getString(R.string.ok), "", "","");
        }
        // Call price calculation
//    priceCalculation();
    }

    private void priceCalculation() {
        try {

            double subTotal = 0.00;
            double vatPercent = 0.00;
            ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
            list = TempReturnRequestTableAdapter.getNewCollectionDetails();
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
                        try {
                            vat = (Double.parseDouble(list.get(i).getVatPercent()) / 100) * lineTotal;
                        } catch (Exception ex) {

                        }
                        vatPercent = vatPercent + vat;
                    }
                }
            } else {
                for (int i = 0; i < collection_details.size(); i++) {
                    double lineTotal = 0.00;
                    try {


                        lineTotal = (Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice())) +
                                (Double.parseDouble(collection_details.get(i).getPieceQty()) * Double.parseDouble(collection_details.get(i).getPiecePrice()));
                    } catch (Exception ex) {

                    }
                    //double lineTotal = 0.00;

                    subTotal = subTotal + lineTotal;
                    //  if (collection_details.get(i).getIsVatEnabled().equals("Y")) {
                    double vat = 0.00;
                    try {


                        vat = (Double.parseDouble(collection_details.get(i).getVatPercent()) / 100) * lineTotal;
                    } catch (Exception ex) {

                    }


                    vatPercent = vatPercent + vat;
                    //}
//            Double tot = Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice());
                }
//
            }

            String subtotals;

//        if(collection_details.size()>0) {
//            for (int i = 0; i < collection_details.size(); i++) {
//                double lineTotal = 0.00;
//                try {
//                    lineTotal = (Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice())) +
//                            (Double.parseDouble(collection_details.get(i).getPieceQty()) * Double.parseDouble(collection_details.get(i).getPiecePrice()));
//                } catch (Exception ex) {
//
//                }
//                subTotal = subTotal + lineTotal;
//                if (collection_details.get(i).getIsVatEnabled().equals("Y")) {
//                    double vat = 0.00;
//                    try {
//                        vat = (Double.parseDouble(collection_details.get(i).getVatPercent()) / 100) * lineTotal;
//                    } catch (Exception ex) {
//
//                    }
//                    vatPercent = vatPercent + vat;
//                }
//            }
//        }
//        else {
//            for (int i = 0; i < collection_details.size(); i++) {
//                double lineTotal = 0.00;
//                try {
//
//
//                    lineTotal = (Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice())) +
//                            (Double.parseDouble(collection_details.get(i).getPieceQty()) * Double.parseDouble(collection_details.get(i).getPiecePrice()));
//                } catch (Exception ex) {
//
//                }
//                //double lineTotal = 0.00;
//
//                subTotal = subTotal + lineTotal;
//                if (collection_details.get(i).getIsVatEnabled().equals("Y")) {
//                    double vat = 0.00;
//                    try {
//
//
//                        vat = (Double.parseDouble(collection_details.get(i).getVatPercent()) / 100) * lineTotal;
//                    } catch (Exception ex) {
//
//                    }
//
//
//                    vatPercent = vatPercent + vat;
//                }
////            Double tot = Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice());
//            }

            subtotals = (String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            tvTotAmt.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
            tvSubTot.setText(subtotals);
            //
            subTotal1 = subTotal;
            vatPercent1 = vatPercent;
            total1 = subTotal + vatPercent;
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage30", getResources().getString(R.string.ok), "", "","");
        }

    }
    public Boolean isDataChangeInPriceChange() {
        String changeFlag = "N";
        try{
            ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
            list = TempReturnRequestTableAdapter.getNewCollectionDetails();
            for (int i = 0; i < list.size(); i++) {
                if (RetRequestPriceChangeTempTableAdapter.IsItemExistsInDbSales(list.get(i).getCld_itm_id()) > 0) {
                    if (RetRequestPriceChangeTempTableAdapter.IsUomExist(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id()) > 0) {
                        if (Double.parseDouble(list.get(i).getH_uom_qty()) > 0) {
                            changeFlag = "Y";
                        } else {
                            changeFlag = "N";
                            break;

                        }
                    }
                    if (RetRequestPriceChangeTempTableAdapter.IsUomExist(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id()) > 0) {
                        if (Double.parseDouble(list.get(i).getL_uom_qty()) > 0) {
                            changeFlag = "Y";

                        } else {
                            changeFlag = "N";
                            break;

                        }
                    }
                } else {
                    if (!((list.get(i).getH_uom_qty().equals("0")) & (list.get(i).getL_uom_qty().equals("0")))) {
                        changeFlag = "Y";
                    }
                }
            }
        }
        catch (Exception e){
            showAlertDialog("Alert18", String.valueOf(e), getString(R.string.ok), "", "","");
        }
        if(changeFlag.equals("Y")){
            return  true;
        }
        else {
            return false;
        }

    }
    private void sendPriceChangeApprovalPhp() {

//        String priceChangeSeq=CustomerTableAdapter.getSingleCustomerShortName(customer_id)
//                + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;
//        String creditlimit = "";
                String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
        if (cseID.length() == 0) {
            cseID = "0";
        }
        String priceReqNumber = RouteTableAdapter.GetPriceChangeSequence();

        priceChangeId = "PCS_" + LoginSharedPref.getRouteCode() + "_" + priceReqNumber;
//        creditlimit = cusData.getRcs_TotalCreditLimit();
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + PostRetRequestPriceUpdateApprovalPhp)
                    .setTag(PostRetRequestPriceUpdateApprovalTag)
                    .setKeys(PostRetRequestPriceUpdateApprovalKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), customer_id, StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getUsrId(), priceChangeId, getPriceChangeApprovalJson(),LoginSharedPref.getRotCompanyCode(),cseID})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", PostRetRequestPriceUpdateApprovalTag);
        }
    }
    private String getPriceChangeApprovalJson() {

        String hLimit = "", lLimit = "";
        JSONObject obj;
        JSONArray jsonArray1 = new JSONArray();
        try {
            ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
            list = TempReturnRequestTableAdapter.getNewCollectionDetails();
            for (int i = 0; i < list.size(); i++) {
                if (Double.parseDouble(list.get(i).getH_uom_qty()) > 0 || Double.parseDouble(list.get(i).getL_uom_qty()) > 0) {
                    obj = new JSONObject();
                    try {
                        hLimit = RouteItemsTableAdapter.getPrdHigherPercent(list.get(i).getCld_itm_id());
                        lLimit = RouteItemsTableAdapter.getPrdLowerPercent(list.get(i).getCld_itm_id());

                        if (RetRequestPriceChangeTempTableAdapter.IsItemExistsInDbpricechange(list.get(i).getCld_itm_id()) > 0) {
                            String changedHigherprice, changedLowerPrice = "";
                            String stdHprice = RetRequestPriceChangeTempTableAdapter.getSellingPrice(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id());
                            String chngdHprice = RetRequestPriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id());
                            String stdLprice = RetRequestPriceChangeTempTableAdapter.getSellingPrice(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id());
                            String chngdLprice = RetRequestPriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id());
                            if (stdHprice.equals(chngdHprice) || Double.parseDouble(list.get(i).getH_uom_qty()) <= 0) {
                                changedHigherprice = "";
                            } else {
                                changedHigherprice = chngdHprice;
                            }
                            if (stdLprice.equals(chngdLprice) || Double.parseDouble(list.get(i).getL_uom_qty()) <= 0) {
                                changedLowerPrice = "";
                            } else {
                                changedLowerPrice = chngdLprice;
                            }
                            obj.put("ItemId", list.get(i).getCld_itm_id());
                            obj.put("HigherUOM", list.get(i).getH_uom_id());
                            obj.put("HigherQty", list.get(i).getH_uom_qty());
                            obj.put("stdHprice", stdHprice);
                            obj.put("chngdHprice", changedHigherprice);
                            obj.put("LowerUOM", list.get(i).getL_uom_id());
                            obj.put("LowerQty", list.get(i).getL_uom_qty());
                            obj.put("stdLprice", stdLprice);
                            obj.put("chngdLprice", changedLowerPrice);
                            obj.put("ReasonId", "");
                            obj.put("Flag", "Y");
                            obj.put("HigherLimitPercent", hLimit);
                            obj.put("LowerLimtPercent", lLimit);
                        } else {
                            obj.put("ItemId", list.get(i).getCld_itm_id());
                            obj.put("HigherUOM", list.get(i).getH_uom_id());
                            obj.put("HigherQty", list.get(i).getH_uom_qty());
                            obj.put("stdHprice", list.get(i).getH_uom_price());
                            obj.put("chngdHprice", "");
                            obj.put("LowerUOM", list.get(i).getL_uom_id());
                            obj.put("LowerQty", list.get(i).getL_uom_qty());
                            obj.put("stdLprice", list.get(i).getL_uom_price());
                            obj.put("chngdLprice", "");
                            obj.put("ReasonId", "");
                            obj.put("Flag", "N");
                            obj.put("HigherLimitPercent", hLimit);
                            obj.put("LowerLimtPercent", lLimit);
                        }


                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    jsonArray1.put(obj);
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage31", getResources().getString(R.string.ok), "", "","");
        }
        return String.valueOf(jsonArray1);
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
