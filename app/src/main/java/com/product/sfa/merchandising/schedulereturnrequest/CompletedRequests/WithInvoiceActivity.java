package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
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
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetScheduleRtnDataTag;
import static com.product.sfa.utils.volley.Constants.GetScheduleRtnInvoiceHeaderDataPHP;
import static com.product.sfa.utils.volley.Constants.GetScheduleRtnInvoiceHeaderDataTag;

public class WithInvoiceActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    View intentView;
    TextView tvInvoice,tvNodata,tvTitle;
    RelativeLayout rlBack,rlClear;
    RecyclerView rvInvoice;
    EditText etSearch;
    ImageView ivSearch,ivClear;
    String[] invoiceId = {"IV086764","IV086765","IV086766","IV086767"};
    String[] date = {"16 may 2023","16 may 2023",
            "16 may 2023","16 may 2023"};
    String[] time={"11.30","11.30","11.30","11.30"};
    ProgressBar progressBar;
    String invoiceNumber, transaction_id, subtotal, vat, total,cusID,RetReqSeq;
    private LogFile logFile;


    private ArrayList<WithInvoiceDataModel> loadList = new ArrayList<>();
    private WithInvoiceAdapter withInvoiceAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_with_invoice);
            getIntentValues();
            cast();
            listener();
            initItemsRecyclerView();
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
        if (getIntent().hasExtra("transaction_id")) {
            transaction_id  = getIntent().getStringExtra("transaction_id");
            subtotal  = getIntent().getStringExtra("subtotal");
            vat  = getIntent().getStringExtra("vat");
            total  = getIntent().getStringExtra("total");
            cusID  = getIntent().getStringExtra("cusID");
            RetReqSeq  = getIntent().getStringExtra("RetReqSeq");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }

    }
    private void initItemsRecyclerView() {
        try {
            rvInvoice = findViewById(R.id.rv_invoice_activity);
            setCustomerLayoutManager();
            withInvoiceAdapter = new WithInvoiceAdapter(this, loadList, transaction_id, subtotal, vat, total, cusID, RetReqSeq);
            rvInvoice.setAdapter(withInvoiceAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void setCustomerLayoutManager() {
        rvInvoice.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    @Override
    public void onBackPressed() {

        finish();
    }

    private void getItemData() {
        //  String FromDate= DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetScheduleRtnInvoiceHeaderDataPHP)
                    .setTag(GetScheduleRtnInvoiceHeaderDataTag)
                    .setListener(this)
                    .setKeys(Constants.GetScheduleRtnInvoiceHeaderDataKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),cusID})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }
    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
            tvTitle.setText(getResources().getString(R.string.Select_Invoices));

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
                        withInvoiceAdapter.updateList(filter(editable.toString().toLowerCase()));
                        rlClear.setVisibility(View.VISIBLE);
                    } else {
                        withInvoiceAdapter.updateList(loadList);
                        tvNodata.setVisibility(View.GONE);

                        rlClear.setVisibility(View.INVISIBLE);
                    }
                }

            });
            rlClear.setOnClickListener(view -> {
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

    public ArrayList<WithInvoiceDataModel> filter(String searchKey) {
        ArrayList<WithInvoiceDataModel> list = new ArrayList<>();
        for (int i = 0; i < loadList.size(); i++) {
            WithInvoiceDataModel model = loadList.get(i);
            if (model.getInvNumber().toLowerCase().contains(searchKey) || model.getDate().toLowerCase().contains(searchKey) ) {
                list.add(model);
            }
        }
        if (searchKey.equals("")) {
            tvNodata.setVisibility(View.GONE);

            return loadList ;

        } else {
            if (list.size() > 0) {
                tvNodata.setVisibility(View.GONE);
            } else {
                tvNodata.setVisibility(View.VISIBLE);
//                tvCount.setText("0");
            }
        }
        return list;
    }


    private void cast() {
        try {
            intentView = findViewById(R.id.abl_schedule_return_request_w_invoice);
            tvTitle = intentView.findViewById(R.id.tv_activity_title);
            rlBack = intentView.findViewById(R.id.rl_back);
            ivSearch = intentView.findViewById(R.id.iv_search_invoice_activity);
            etSearch = findViewById(R.id.et_search_invoice_activity);
            rlClear = findViewById(R.id.rl_clear_invoice_activity);
            tvNodata = findViewById(R.id.tv_no_data);
            ivClear = findViewById(R.id.iv_clear_invoice_activity);
            tvInvoice = findViewById(R.id.tv_invoices);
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
                case GetScheduleRtnInvoiceHeaderDataTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        tvNodata.setVisibility(View.VISIBLE);


                    } else {
                        try {
//                    tvNodata.setVisibility(View.GONE);
                            loadList.clear();
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetScheduleRtnInvoiceHeaderDataJson,
                                    Constants.JSON_ARRAY_RESULT);
                            for (int i = 0; i < res.length; i++) {
                                WithInvoiceDataModel model = new WithInvoiceDataModel();
                                model.setInvoiceId(res[i][4]);
                                model.setDate(res[i][1]);
                                model.setInvNumber(res[i][0]);
                                if (res[i][3].equals(cusID))
                                    loadList.add(model);
                            }
                            if (loadList.size() == 0)
                                tvNodata.setVisibility(View.VISIBLE);
                            withInvoiceAdapter.notifyDataSetChanged();
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetScheduleRtnInvoiceHeaderDataPHP);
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
        if (tag ==GetScheduleRtnInvoiceHeaderDataTag ) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }

            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetScheduleRtnInvoiceHeaderDataPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetScheduleRtnInvoiceHeaderDataTag);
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
