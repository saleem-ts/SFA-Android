package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.returnreqdeatil;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailsListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.ReturnRequestDetailDataModel;
import com.product.sfa.merchandising.schedulereturnrequest.ReasonImageFragment;
import com.product.sfa.merchandising.schedulereturnrequest.ReturnRequestImageListener;
import com.product.sfa.merchandising.schedulereturnrequest.ShowImageUrlDialogFragment;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.OrderARInvoiceImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestMultipleInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestTempBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetActionTakenScheduleRtnDetailTag;
import static com.product.sfa.utils.volley.Constants.GetScheduleRtnDetailDataPHP;
import static com.product.sfa.utils.volley.Constants.GetScheduleRtnDetailDataTag;
import static com.product.sfa.utils.volley.Constants.GetScheduleRtnDetailDatasPHP;
import static com.product.sfa.utils.volley.Constants.GetScheduleRtnDetailDatasTag;

public class ReturnRequestDetailActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack, ReturnRequestImageListener, CollectionDetailsListener {


    View albView;
    ImageView ivBack,ivMenu,ivSignature,ivAttachment;
    RelativeLayout rlBack,rl_signature,rlAttachment;
    LinearLayout lin_layout;
    RecyclerView rvReturnReqList;
    TextView tvActivityTitle,tvNoData,tvInvoiceNo,tvDate,tvType,tvSubTot,tvVat,tvTotAmt,tvCusCode,tvCusName,tvTime,tvRemarks,tvTotal,tvSubTotal;
    private ReturnReqAdapter returnRequestDetailAdapter;
    private ArrayList<ReturnRequestDetailDataModel> retRqList = new ArrayList<>();
    String ReturnBatchSetting,cusId,invId, invoicetype, fromPage,RequestID,Date,ReturnType,InvoiceNumber,CusCode,CusName,SubTotal,Vat,Total,Signature,Attachment,Remark,Time;

    String[] ItemCode = {"40047977","40047977","40047977","40047977"};
    String[] ItemName = {"Divelle Farfalle Faralle Pasta 500mg Offer Pack","Divelle Farfalle Faralle Pasta 500mg Offer Pack","Divelle Farfalle Faralle Pasta 500mg Offer Pack","Divelle Farfalle Faralle Pasta 500mg Offer Pack"};
    String[] HQty = {"4","3","2","8"};
    String[] LQty = {"4","3","2","8"};
    Spinner transactionSpinner;
    SpinnerAdapter transactionAdapter;
    ArrayList<SpinnerDataModel> transactionList;
    String spinner, RequestNumber,rettype;
    ProgressBar progressBar;
    EditText etSearch;
    RelativeLayout rlClear;
    private LogFile logFile;
    LanguageManager languageManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            ItemsUOMTableAdapter.init(this);
            ReturnRequestTempBatchTableAdapter.init(this);
            setContentView(R.layout.activity_return_request_detail2);
            getIntentValues();
            cast();
            initValuesToViews();
            initRecyclerView();
            getItemData();
            setSpinnerForAllTransaction();
            listener();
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
            rlAttachment.setOnClickListener(v -> {
                if (Attachment != null) {

                    ShowImageUrlDialogFragment showImageDialogFragment = new ShowImageUrlDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("image", Attachment);
                    showImageDialogFragment.setArguments(bundle);
                    showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
                } else {
                    showAlertDialog("", getResources().getString(R.string.Image_not_found),
                            getResources().getString(R.string.ok), "", "", "");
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
            if (model.getItemCode().toLowerCase().contains(searchKey) || model.getItemName().toLowerCase().contains(searchKey) ) {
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

    private void getIntentValues() {
        if (getIntent().hasExtra("RequestID")) {
            RequestID = getIntent().getStringExtra("RequestID");
            RequestNumber = getIntent().getStringExtra("RequestNumber");
            Date = getIntent().getStringExtra("Date");
            ReturnType = getIntent().getStringExtra("ReturnType");
            cusId = getIntent().getStringExtra("cusId");
            CusCode = getIntent().getStringExtra("CusCode");
            CusName = getIntent().getStringExtra("CusName");
            SubTotal = getIntent().getStringExtra("SubTotal");
            Vat = getIntent().getStringExtra("Vat");
            Total = getIntent().getStringExtra("Total");
            Signature = getIntent().getStringExtra("Signature");
            Attachment = getIntent().getStringExtra("Attachment");
            Remark = getIntent().getStringExtra("Remark");
            Time = getIntent().getStringExtra("Time");
            invId = getIntent().getStringExtra("invId");
            rettype = getIntent().getStringExtra("rettype");
            invoicetype = getIntent().getStringExtra("invoicetype");
            ReturnBatchSetting = getIntent().getStringExtra("ReturnBatchSetting");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_schedule_return_request_wo_invoice);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivMenu = albView.findViewById(R.id.iv_menu);
            tvNoData = findViewById(R.id.tv_nodata_return_retuest);
            //  tvInvoiceNo=findViewById(R.id.tv_invoive_number);
            tvSubTot = findViewById(R.id.tv_sub_total_amount);
//        tvVat=findViewById(R.id.tv_vat_amount);
            tvTotAmt = findViewById(R.id.tv_total_amount);
            rvReturnReqList = findViewById(R.id.rv_items);
            transactionSpinner = findViewById(R.id.sp_additem_brand);
            tvInvoiceNo = findViewById(R.id.tv_customer_id_fully_container);
            tvDate = findViewById(R.id.tv_customer_date_fully_container);
            tvType = findViewById(R.id.tv_Active_loadin_history_adapter);
            tvTime = findViewById(R.id.tv_customer_time_fully_container);
            tvCusCode = findViewById(R.id.tv_cus_code_fully_container);
            tvCusName = findViewById(R.id.tv_customer_name_fully_container);
            tvTotal = findViewById(R.id.tv_total);
            tvVat = findViewById(R.id.tv_mode_value_vat_amount);
            tvSubTotal = findViewById(R.id.tv_sub_total);
            rlAttachment = findViewById(R.id.rl_view_file);
            ivAttachment = findViewById(R.id.iv_imageAttachment);
            ivSignature = findViewById(R.id.iv_imageGallery);
            tvRemarks = findViewById(R.id.tv_remarks_ar_collection_details_history);
            rl_signature = findViewById(R.id.rl_signature);
            lin_layout = findViewById(R.id.lin_layout);

            etSearch = findViewById(R.id.et_search);
            rlClear = findViewById(R.id.rel_clear_search_item_list);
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
            tvActivityTitle.setText(getResources().getString(R.string.ReturnRequest) + " - " + RequestNumber);
            tvInvoiceNo.setText(RequestNumber);
            tvDate.setText(Date);
            if (ReturnType.equals("GR")) {
                tvType.setText(getResources().getString(R.string.good_return));
                tvType.setTextColor(Color.GREEN);
            } else {
                tvType.setText(getResources().getString(R.string.bad_return));
                tvType.setTextColor(Color.RED);
            }
            tvTime.setText(Time);
            tvCusCode.setText(CusCode);
            tvCusName.setText(CusName);
            tvVat.setText(Vat);
            tvSubTotal.setText(SubTotal);
            tvTotal.setText(Total);
            if (Remark.equals(""))
                lin_layout.setVisibility(View.GONE);
            else
                tvRemarks.setText(Remark);
            if (Signature.equals(""))
                rl_signature.setVisibility(View.GONE);
            else
                Picasso.get().load(Signature).into(ivSignature);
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
            String[] sections = {getResources().getString(R.string.good_return), getResources().getString(R.string.bad_return)};
            for (int i = 0; i < 2; i++) {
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
    private void initRecyclerView() {
        try {
            setCustomerLayoutManager();
            returnRequestDetailAdapter = new ReturnReqAdapter(this, retRqList, invId, cusId, invoicetype, RequestID, ReturnBatchSetting);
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

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetScheduleRtnDetailDatasPHP)
                    .setTag(GetScheduleRtnDetailDatasTag)
                    .setListener(this)
                    .setKeys(Constants.GetScheduleRtnDetailDatasKeys)
                    .setValues(new String[]{RequestID})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }

    @Override
    public void PlusPressed(int pos) {

    }

    @Override
    public void SaveData(String Comment, String isPage, String date, String pKey) {

    }

    @Override
    public void confirm1(byte[] byteArray, String reasonId) {

    }

    @Override
    public void confirms(byte[] byteArray, String reasonId, String Pos) {

    }



    @Override
    public void callPopup(int pos) {
        try {
            ReasonImageFragment returnRequestFragment = new ReasonImageFragment();
            Bundle bundle = new Bundle();
            bundle.putString("itemcode", retRqList.get(pos).getItemCode());
            bundle.putString("itemname", retRqList.get(pos).getItemName());
            bundle.putString("pos", String.valueOf(pos));
            bundle.putString("Reason", retRqList.get(pos).getReasonId());

            bundle.putString("itemImg", retRqList.get(pos).getImg());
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
                case GetScheduleRtnDetailDatasTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {

                    } else {
                        try {
                            retRqList.clear();
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetScheduleRtnDetailDatasJson,
                                    Constants.JSON_ARRAY_RESULT);
                            for (int i = 0; i < res.length; i++) {
                                ReturnRequestDetailDataModel model = new ReturnRequestDetailDataModel();
                                model.setHuom(ItemsUOMTableAdapter.getUomNameFromID(res[i][1]));
                                model.setPrd_id(res[i][0]);
                                model.setHQty(res[i][2]);
                                model.setLuom(ItemsUOMTableAdapter.getUomNameFromID(res[i][3]));
                                model.setLQty(res[i][4]);
                                if (languageManager.getLang().equals("en")) {
                                    model.setItemName(res[i][5]);
                                } else if (languageManager.getLang().equals("ar")) {
                                    model.setItemName(res[i][11]);
                                }
                                model.setItemCode(res[i][6]);
                                model.setImg(res[i][16]);
                                model.setInvoice_no(res[i][14]);
                                model.setINV_ID(res[i][15]);
                                model.setReasonId(res[i][17]);
                                model.setVatPercent(res[i][19]);
                                model.setH_uom_price(res[i][21]);
                                model.setL_uom_price(res[i][22]);
                                model.setSpec(res[i][23]);
                                model.setTransType(res[i][25]);
                                retRqList.add(model);
                            }
                            for (String[] re : res) {
                                String batchJson = "{\"BatchSerial\":" + re[24] + "}";
                                if (re[23].equals("Y") || re[23].equals("S")) {
                                    ArrayList<BatchArrayList> batchArray = new ArrayList<>();
                                    String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.GetScheduleRtnDetailDatasBatchJson,
                                            Constants.JSON_PRD_SCHEDULE_RTN_DETAIL);
                                    for (int j = 0; j < resNew.length; j++) {
                                        BatchArrayList model1 = new BatchArrayList();
                                        model1.setBatch_Code(resNew[j][0]);
                                        model1.setBatch_Date(resNew[j][1]);
                                        model1.setBatch_Uom(resNew[j][2]);
                                        model1.setBatchQty(resNew[j][3]);
                                        model1.setSalId(resNew[j][4]);
                                        model1.setItemId(resNew[j][5]);
                                        model1.setInvoiceType(invoicetype);
                                        model1.setReqId(RequestID);
                                        model1.setTransType(re[25]);
                                        batchArray.add(model1);
                                    }
                                    ReturnRequestTempBatchTableAdapter.insertReturnAllBatchDatas(batchArray);

                                }
                            }
                            returnRequestDetailAdapter.notifyDataSetChanged();
                            // progressBar.dismiss();
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetScheduleRtnDetailDatasPHP);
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
        if (tag == GetScheduleRtnDetailDatasTag) {
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetScheduleRtnDetailDatasPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetScheduleRtnDetailDatasTag);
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
}