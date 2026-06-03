package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.CompletedReturnRequestsDetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;

import com.product.sfa.merchandising.schedulereturnrequest.ReasonImageFragment;
import com.product.sfa.merchandising.schedulereturnrequest.ReturnRequestImageListener;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetActionTakenScheduleRtnDataPHP;
import static com.product.sfa.utils.volley.Constants.GetActionTakenScheduleRtnDataTag;
import static com.product.sfa.utils.volley.Constants.GetActionTakenScheduleRtnDetailPHP;
import static com.product.sfa.utils.volley.Constants.GetActionTakenScheduleRtnDetailTag;

public class CompletedRequestsDetailActivity extends AppCompact implements ReturnRequestImageListener,CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    View albView;
    ImageView ivBack,ivMenu;
    RelativeLayout rlBack;
    RecyclerView rvReturnReqList;
    EditText etSearch;
    RelativeLayout rlClear;
    TextView tvActivityTitle,tvNoData,tvInvoiceNo,tvSubTot,tvVat,tvTotAmt,tvApproved,tvRejected,tvHeaderId,tvGoodRet,tvBadRet,tvInvNo,tvInvNoLabel,tvDate;
    ProgressBar progressBar;
    private LogFile logFile;

    String requestID,subTot,vat,total,status,retType,invNo,headerId,date,invoiceStatus;

    private CompletedRequestsDetailAdapter completedRequestsDetailAdapter;
    private ArrayList<CompletedRequestsDetailDataModel> retRqList = new ArrayList<>();
    LanguageManager languageManager;
    String[] ItemCode = {"40047977","40047977","40047977","40047977"};
    String[] ItemName = {"Divelle Farfalle Faralle Pasta 500mg Offer Pack","Divelle Farfalle Faralle Pasta 500mg Offer Pack","Divelle Farfalle Faralle Pasta 500mg Offer Pack","Divelle Farfalle Faralle Pasta 500mg Offer Pack"};
    String[] HQty = {"4","3","2","8"};
    String[] LQty = {"4","3","2","8"};
    String[] Huom = {"Cs","Pc","Cs","Pc"};
    String[] Luom = {"Cs","Pc","Cs","Pc"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_completed_requests_detail);
            getIntentValues();
            cast();
            listener();
            initValuesToViews();
            initRecyclerView();
            getItemData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("headerId")) {
            requestID = getIntent().getStringExtra("requestID");
            subTot = getIntent().getStringExtra("subTot");
            vat = getIntent().getStringExtra("vat");
            total = getIntent().getStringExtra("total");
            status = getIntent().getStringExtra("status");
            retType = getIntent().getStringExtra("retType");
            invNo = getIntent().getStringExtra("invNo");
            headerId = getIntent().getStringExtra("headerId");
            date = getIntent().getStringExtra("date");
            invoiceStatus = getIntent().getStringExtra("invoiceStatus");
        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }
    }
    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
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
                        completedRequestsDetailAdapter.updateList(filter(editable.toString().toLowerCase()));
                        rlClear.setVisibility(View.VISIBLE);
                    } else {
                        completedRequestsDetailAdapter.updateList(retRqList);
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
    public ArrayList<CompletedRequestsDetailDataModel> filter(String searchKey) {
        ArrayList<CompletedRequestsDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < retRqList.size(); i++) {
            CompletedRequestsDetailDataModel model = retRqList.get(i);
            if (model.getPrd_code().toLowerCase().contains(searchKey)) {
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
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
            albView = findViewById(R.id.abl_schedule_return_request_completed);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivMenu = albView.findViewById(R.id.iv_menu);
            tvNoData = findViewById(R.id.tv_nodata_return_retuest);
            tvSubTot = findViewById(R.id.tv_sub_total_amount);
            tvApproved = findViewById(R.id.tv_status_approval_adapter_approved);
            tvRejected = findViewById(R.id.tv_status_approval_adapter_rejected);
            tvVat = findViewById(R.id.tv_vat_amount);
            tvTotAmt = findViewById(R.id.tv_total_amount);
            rvReturnReqList = findViewById(R.id.rv_return_requests);
            tvHeaderId = findViewById(R.id.tv_return_header_number);
            tvGoodRet = findViewById(R.id.tv_return_type_return_adapter_gr);
            tvBadRet = findViewById(R.id.tv_return_type_return_adapter_br);
            tvInvNo = findViewById(R.id.tv_return_invoice_number);
            tvInvNoLabel = findViewById(R.id.tv_return_invoice);
            tvDate = findViewById(R.id.tv_date_time);
            etSearch = findViewById(R.id.et_search);
            rlClear = findViewById(R.id.rel_clear_search_item_list);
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
        try {
            tvActivityTitle.setText(getResources().getString(R.string.return_request_detail));
            tvSubTot.setText(subTot);
            tvVat.setText(vat);
            tvTotAmt.setText(total);
            tvHeaderId.setText(headerId);
            tvInvNo.setText(invNo);
            tvDate.setText(date);
            if (status.equals("A")) {
                tvApproved.setVisibility(View.VISIBLE);

            } else if (status.equals("R")) {
                tvRejected.setVisibility(View.VISIBLE);
            }

            if (retType.equals("GR")) {
                tvGoodRet.setVisibility(View.VISIBLE);
                tvBadRet.setVisibility(View.INVISIBLE);


            } else if (retType.equals("BR")) {
                tvBadRet.setVisibility(View.VISIBLE);
                tvGoodRet.setVisibility(View.INVISIBLE);

            }

            if (invoiceStatus.equals("N")) {
                tvInvNo.setVisibility(View.GONE);
                tvInvNoLabel.setVisibility(View.GONE);
            } else {
                tvInvNo.setText(invNo);

            }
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
            completedRequestsDetailAdapter = new CompletedRequestsDetailAdapter(this, retRqList);
            rvReturnReqList.setAdapter(completedRequestsDetailAdapter);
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
                    .setUrl(URLNEW +GetActionTakenScheduleRtnDetailPHP)
                    .setTag(GetActionTakenScheduleRtnDetailTag)
                    .setListener(this)
                    .setKeys(Constants.GetActionTakenScheduleRtnDetailKeys)
                    .setValues(new String[]{requestID})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
//        for(int i=0;i< ItemCode.length;i++)
//        {
//            CompletedRequestsDetailDataModel model = new CompletedRequestsDetailDataModel();
//            model.setItemCode(ItemCode[i]);
//            model.setItemName(ItemName[i]);
//            model.setHQty(HQty[i]);
//            model.setLQty(LQty[i]);
//            model.setHuom(Huom[i]);
//            model.setLuom(Luom[i]);
//
//            retRqList.add(model); //saving data into arraylist
//        }
//        completedRequestsDetailAdapter.notifyDataSetChanged(); //notify to the adapter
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
                case GetActionTakenScheduleRtnDetailTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        tvNoData.setVisibility(View.VISIBLE);
//                    tvCount.setText("");
                        retRqList.clear();
                        completedRequestsDetailAdapter.notifyDataSetChanged();

                    } else {
                        try {
                            tvNoData.setVisibility(View.GONE);
                            retRqList.clear();
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetActionTakenScheduleRtnDetailJson, Constants.JSON_ARRAY_RESULT);

                            for (int i = 0; i < res.length; i++) {

                                CompletedRequestsDetailDataModel model = new CompletedRequestsDetailDataModel();
                                model.setPrd_ID(res[i][0]);
                                model.setHUOM(res[i][1]);
                                model.setHQty(res[i][2]);
                                model.setLUOM(res[i][3]);
                                model.setLQty(res[i][4]);
                                if (languageManager.getLang().equals("en")) {
                                    model.setPrd_Name(res[i][5]);
                                    model.setPrd_LongDesc(res[i][7]);

                                } else if (languageManager.getLang().equals("ar")) {
                                    model.setPrd_Name(res[i][11]);
                                    model.setPrd_LongDesc(res[i][12]);

                                }
                                model.setPrd_code(res[i][6]);
                                model.setPrd_cat_id(res[i][8]);
                                model.setPrd_sub_ID(res[i][9]);
                                model.setPrd_brd_ID(res[i][10]);
                                model.setPrd_Image(res[i][13]);
                                model.setInvoiceNumber(res[i][14]);
                                model.setInv_ID(res[i][15]);
                                model.setImage(res[i][16]);
                                model.setReason(res[i][17]);
                                model.setStatus(res[i][18]);
                                retRqList.add(model);
                            }
                            completedRequestsDetailAdapter.notifyDataSetChanged();
//                    tvCount.setText(String.valueOf(retRqList.size()));
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetActionTakenScheduleRtnDetailPHP);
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
        if (tag == GetActionTakenScheduleRtnDetailTag) {
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetActionTakenScheduleRtnDetailPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetActionTakenScheduleRtnDetailTag);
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
            bundle.putString("itemcode", retRqList.get(pos).getPrd_code());
            bundle.putString("itemname", retRqList.get(pos).getPrd_Name());
            bundle.putString("pos", String.valueOf(pos));
            bundle.putString("Reason", retRqList.get(pos).getReason());

            bundle.putString("itemImg", retRqList.get(pos).getImage());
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
}