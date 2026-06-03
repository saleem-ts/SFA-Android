package com.product.sfa.merchandising.DisputeRequest.DisputeRequestCompleted.DisputeRequestCompletedDetailInvoice;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.CompletedDisputeReqDetailDataPHP;
import static com.product.sfa.utils.volley.Constants.CompletedDisputeReqDetailDataTag;


public class DisReqCompleteDetailInvoiceActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners{
    View ablView;
    TextView tvTitle,tvNodata;
    ImageView ivMenu, ivClear;
    EditText etSearch;
    int selectedCount=0;
    CardView cvSearch;
    RelativeLayout rlBack;

    RecyclerView rvDetail;
    String Checked = "N";
    ProgressBar progressBar;
    String RequestID;
    private LogFile logFile;


    private ArrayList<DisReqCompletedDetailInvoiceModel> itemList = new ArrayList<>();
    private DisReqCompletedDetailInvoiceAdapter disReqCompletedDetailInvoiceAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dis_req_complete_detail_invoice2);
        try {
            getIntentValues();
            cast();
            initValuesToViews();
            getItemData();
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
    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.outstandinginvoices));

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("RequestID")) {
            RequestID = getIntent().getStringExtra("RequestID");
        }
    }

    private void cast() {
        try {
            ablView = findViewById(R.id.abl_title);
            ivMenu = ablView.findViewById(R.id.iv_menu);
            tvTitle = ablView.findViewById(R.id.tv_activity_title);
            rlBack = ablView.findViewById(R.id.rl_back);
            etSearch = findViewById(R.id.et_search);
            ivClear = findViewById(R.id.iv_clear);
            cvSearch = findViewById(R.id.cv_search);

            progressBar = new ProgressBar(this);
            tvNodata = findViewById(R.id.tv_no_data);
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
    private void initItemsRecyclerView() {
        try {
            rvDetail = findViewById(R.id.rv_details);
            setCustomerLayoutManager();
            disReqCompletedDetailInvoiceAdapter = new DisReqCompletedDetailInvoiceAdapter(this, itemList);
            rvDetail.setAdapter(disReqCompletedDetailInvoiceAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void setCustomerLayoutManager() {
        rvDetail.setLayoutManager(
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
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                        disReqCompletedDetailInvoiceAdapter.updateList(filter(editable.toString().trim()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        disReqCompletedDetailInvoiceAdapter.updateList(itemList);
                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
                tvNodata.setVisibility(View.GONE);
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    public ArrayList<DisReqCompletedDetailInvoiceModel> filter(String searchKey) {
        ArrayList<DisReqCompletedDetailInvoiceModel> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            DisReqCompletedDetailInvoiceModel model = itemList.get(i);
            if (model.getInvoiceID().toLowerCase().contains(searchKey) || model.getRequestID().toLowerCase().contains(searchKey) ) {
                list.add(model);
            }
        }
        return list;
    }
    private void getItemData() {

//        try {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
//                progressBar.setCancelable(false);
//                progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + CompletedDisputeReqDetailDataPHP)
                    .setKeys(Constants.CompletedDisputeReqDetailDataRequestKeys)
                    .setValues(new String[]{RequestID})
                    .setTag(CompletedDisputeReqDetailDataTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog("", getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection)
                    , getResources().getString(R.string.ok), "", "");
        }
//        }catch (Exception e){}
//            progressBar.dismiss();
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case CompletedDisputeReqDetailDataTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
//                        if (progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
                        itemList.clear();
                        tvNodata.setVisibility(View.VISIBLE);
                        disReqCompletedDetailInvoiceAdapter.notifyDataSetChanged();
                    } else {
                        try {
                            tvNodata.setVisibility(View.GONE);

                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.CompletedDisputeReqDetailDataJson, Constants.JSON_ARRAY_RESULT);

                            itemList.clear();

                            for (int i = 0; i < res.length; i++) {

                                DisReqCompletedDetailInvoiceModel model = new DisReqCompletedDetailInvoiceModel();
                                model.setRequestID(res[i][0]);
                                model.setOid_ID(res[i][1]);
                                model.setBalance(res[i][2]);
                                model.setInvoicedDate(res[i][3]);
                                model.setInvoiceID(res[i][4]);
                                model.setInvoiceAmount(res[i][5]);


                                itemList.add(model);
                            }
                            disReqCompletedDetailInvoiceAdapter.notifyDataSetChanged();
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.CompletedDisputeReqDetailDataPHP);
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
        if (tag == CompletedDisputeReqDetailDataTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.CompletedDisputeReqDetailDataPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), CompletedDisputeReqDetailDataTag);
        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}