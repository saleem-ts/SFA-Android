package com.product.sfa.actionhistory.CreditNote;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.completedCreditnote.CompleteCreditnoteDetail.CompletedCreditNoteDetailedAdapter;
import com.product.sfa.completedCreditnote.CompleteCreditnoteDetail.CompletedCreditNoteDetailedDataModel;
import com.product.sfa.merchandising.schedulereturnrequest.ReasonImageFragment;
import com.product.sfa.merchandising.schedulereturnrequest.ReturnRequestImageListener;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetCNRDetailPHP;
import static com.product.sfa.utils.volley.Constants.GetCNRDetailRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetCNRDetailTag;
import static com.product.sfa.utils.volley.Constants.GetCreditNoteDetailKeys;
import static com.product.sfa.utils.volley.Constants.GetCreditNoteDetailPHP;
import static com.product.sfa.utils.volley.Constants.GetCreditNoteDetailTag;
import static com.product.sfa.utils.volley.Constants.GetPreviousCNRTag;

public class CreditNoteDetailActivity extends AppCompatActivity   implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack, ReturnRequestImageListener {
    TextView tvNoData,tvRejected,tvRequestHeader,tvApproved,tvTitle,tvDate,tvTime,tvStatus,tvItems,tvInvoice,tvQty,tvAmount,tvSubtotal,tvSubTotalVal,tvVat,tvVatVal,tvTotalAmount;
    RelativeLayout rlRequestAdapter,rlTotal,rlBack;
    RecyclerView rvRequest;
    View intentView;
    ProgressBar progressBar;
    String RequestNumber,Status,Date,Time, Amount,Vat,SubTotal,customerId,reqID;
    String page;
    private ArrayList<CompletedCreditNoteDetailedDataModel> credList = new ArrayList<>() ;
    private CreditNoteDetailAdapter creditNoteDetailAdapter;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_credit_note_detail);
            getIntentValue();
            cast();
            initItemRecyclerView();
            getItemData();
            listener();
            initValuesToView();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void initValuesToView() {
        if(page.equals("approved")) {
            tvTitle.setText(R.string.cmpltd_credit_note_reqt);
            if (Status.equals("Approved")) {
                tvApproved.setVisibility(View.VISIBLE);

            } else if (Status.equals("Rejected")) {
                tvRejected.setVisibility(View.VISIBLE);
            }
        }
        else if(page.equals("requested")) {
            tvTitle.setText(R.string.on_cmpltd_credit_note_reqt);
        }
        else{
            tvTitle.setText(R.string.on_cmpltd_credit_note_reqt);

        }
        tvRequestHeader.setText(RequestNumber);
        tvDate.setText(Date);
        tvTime.setText(Time);
        tvSubtotal.setText(SubTotal);
        tvVat.setText(Vat);
        tvTotalAmount.setText(Amount);
    }
    private void getIntentValue() {
        if (getIntent().hasExtra("page")) {
            RequestNumber = getIntent().getStringExtra("RequestNumber");
            Status = getIntent().getStringExtra("Status");
            Date = getIntent().getStringExtra("date");
            Time = getIntent().getStringExtra("time");
            Amount = getIntent().getStringExtra("Amount");
            Vat = getIntent().getStringExtra("Vat");
            SubTotal = getIntent().getStringExtra("SubTotal");
            customerId = getIntent().getStringExtra("customerId");
            reqID = getIntent().getStringExtra("reqID");
            page = getIntent().getStringExtra("page");

        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }
    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }
    private void initItemRecyclerView() {
        rvRequest=findViewById(R.id.rv_add_open_request_home);
        setCustomerLayoutManager();
        creditNoteDetailAdapter = new CreditNoteDetailAdapter( this, credList);
        rvRequest.setAdapter(creditNoteDetailAdapter);
    }

    private void setCustomerLayoutManager() {
        rvRequest.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void getItemData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(MyApplication.URLNEW + GetCreditNoteDetailPHP)
                        .setTag(GetCreditNoteDetailTag)
                        .setListener(this)
                        .setKeys(GetCreditNoteDetailKeys)
                        .setValues(new String[]{reqID})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void cast() {
        intentView=findViewById(R.id.abl_title);
        tvTitle =intentView.findViewById(R.id.tv_activity_title);
        rlBack=intentView.findViewById(R.id.rl_back);
        tvRequestHeader=findViewById(R.id.tv_open_request_header);
        rlRequestAdapter=findViewById(R.id.rl_open_request_adapter);
        rlTotal=findViewById(R.id.const_total);
        tvApproved= findViewById(R.id.tv_Request_status_approved);
        tvRejected=findViewById(R.id.tv_Request_status_rejected);
        tvNoData=findViewById(R.id.tv_nodata);
        tvDate=findViewById(R.id.tv_date);
        tvTime=findViewById(R.id.tv_time);
        tvSubtotal=findViewById(R.id.tv_sub_total_val_collection_detail);
        tvVat=findViewById(R.id.tv_vat_val_collection_Detail);
        tvTotalAmount=findViewById(R.id.tv_total_value_collection_detail);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);

    }


        @Override
    public void confirm1(byte[] byteArray, String reasonId) {

    }

    @Override
    public void confirms(byte[] byteArray, String reasonId, String Pos) {

    }

    @Override
    public void callPopup(int pos) {
        ReasonImageFragment returnRequestFragment = new ReasonImageFragment();
        Bundle bundle = new Bundle();
        bundle.putString("itemcode", credList.get(pos).getPrdcode());
        bundle.putString("itemname", credList.get(pos).getPrdname());
        bundle.putString("pos", String.valueOf(pos));
        bundle.putString("Reason", credList.get(pos).getRsnid());

        bundle.putString("itemImg", credList.get(pos).getCnrimage());
        returnRequestFragment.setArguments(bundle);
        returnRequestFragment.show(getSupportFragmentManager(), "ImageFragment");

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetCreditNoteDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    creditNoteDetailAdapter.notifyDataSetChanged();

                } else {

                    tvNoData.setVisibility(View.GONE);
                    credList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetCreditNRDetailJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++)
                    {
                        CompletedCreditNoteDetailedDataModel model = new CompletedCreditNoteDetailedDataModel();
                        model.setInvid(res[i][0]);
                        model.setItmid(res[i][1]);
                        model.setPrdcode(res[i][2]);
                        if (languageManager.getLang().equals("en")) {
                            model.setPrdname(res[i][3]);
                        }else {
                            model.setPrdname(res[i][12]);
                        }
                        model.setHuom(res[i][4]);
                        model.setHqty(res[i][5]);
                        model.setLuom(res[i][6]);
                        model.setLqty(res[i][7]);
                        model.setAmount(res[i][8]);
                        model.setRsnid(res[i][9]);
                        model.setCnrimage(res[i][10]);
                        model.setInvno(res[i][11]);

                        credList.add(model);
                    }
                    creditNoteDetailAdapter.notifyDataSetChanged();
                    progressBar.dismiss();
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetPreviousCNRTag) {
            progressBar.dismiss();
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetPreviousCNRTag);
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }
}