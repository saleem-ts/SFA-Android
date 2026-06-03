package com.product.sfa.actionhistory.CreditNote;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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

import com.product.sfa.R;
import com.product.sfa.completedCreditnote.CompletedCreditNoteRequestActivity;
import com.product.sfa.creditNoteRequest.CreditNoteRequestHeaderActivity;
import com.product.sfa.creditNoteRequest.CreditNoteRequestHeaderAdapter;
import com.product.sfa.creditNoteRequest.CreditNoteRequestHeaderDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetOpenCNRPHP;
import static com.product.sfa.utils.volley.Constants.GetOpenCNRTag;
import static com.product.sfa.utils.volley.Constants.GetOpenCNRrequestKeys;
import static com.product.sfa.utils.volley.Constants.SelCreditNoteHeaderKeys;
import static com.product.sfa.utils.volley.Constants.SelCreditNoteHeaderPHP;
import static com.product.sfa.utils.volley.Constants.SelCreditNoteHeaderTag;

public class CreditNoteHeaderActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    ProgressBar progressBar;
    View intentView;
    RelativeLayout rlCreditNoteRequest,rlOpenRequest,rlBack;
    TextView tvNewRequest,tvOpenRequest,tvCount,tvTitle,tvNoData;
    ImageView ivNewRequest,ivMenu;
    RecyclerView rvOpenRequest;
    String fromPage,customer_id,transaction_id;

    private ArrayList<CreditNoteRequestHeaderDataModel> credList = new ArrayList<>();
    private CreditNoteHeaderAdapter creditNoteHeaderAdapter;
    Animation fadeInAnimation;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            CustomerVisitStatusTableAdapter.init(this);
            setContentView(R.layout.activity_credit_note_header);
            getIntentValues();
            cast();
            listener();
            initItemRecyclerView();
            initValuestoViews();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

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
    protected void onResume() {
        super.onResume();
        getItemData();

    }
    private void initValuestoViews() {
        tvTitle.setText(R.string.credit_note_request);
        ivMenu.setVisibility(View.VISIBLE);
    }
    private void initItemRecyclerView() {
        rvOpenRequest=findViewById(R.id.rv_add_open_request_home);
        setCustomerLayoutManager();
        creditNoteHeaderAdapter = new CreditNoteHeaderAdapter( this, credList,customer_id);
        rvOpenRequest.setAdapter(creditNoteHeaderAdapter);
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
        try{
    //        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

            String customerId,cseID;
            if(fromPage.equals("ah")){
                customerId = customer_id;
                cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            }   else {
                customerId = "";
                cseID = "";
            }
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(MyApplication.URLNEW + SelCreditNoteHeaderPHP)
                        .setTag(SelCreditNoteHeaderTag)
                        .setListener(this)
                        .setKeys(SelCreditNoteHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),customerId,cseID})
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
    private void listener() {
        try{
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
                                Intent intent = new Intent(CreditNoteHeaderActivity.this, CompletedCreditNoteRequestActivity.class);
                                intent.putExtra("customer_id",customer_id);
                                intent.putExtra("fromPage",fromPage);
                                startActivity(intent);
                        }
                        return true;
                    }
                });
                menuObject.show();
            });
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
        ivMenu = intentView.findViewById(R.id.iv_menu);
        rlCreditNoteRequest=findViewById(R.id.rl_credit_note_request);
        rlOpenRequest=findViewById(R.id.rl_open_request);
        tvNewRequest=findViewById(R.id.tv_add_new_credit_note);
        tvOpenRequest=findViewById(R.id.tv_open_request);
        tvCount=findViewById(R.id.tv_open_number_request_request_count);
        ivNewRequest=findViewById(R.id.iv_credit_note_request);
        tvNoData=findViewById(R.id.tv_nodata);
        progressBar = new ProgressBar(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);


    }
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case SelCreditNoteHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);

                    creditNoteHeaderAdapter.notifyDataSetChanged();

                } else {

                    tvNoData.setVisibility(View.GONE);
                    credList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelCreditNoteHeaderJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        CreditNoteRequestHeaderDataModel model = new CreditNoteRequestHeaderDataModel();
                        model.setRequestNo(res[i][0]);
                        model.setAmount(res[i][1]);
                        model.setDate(res[i][4]);
                        model.setTime(res[i][5]);
                        model.setOpenreqeuestId(res[i][7]);
                        model.setVat(res[i][2]);
                        model.setSubtotal(res[i][3]);

                        credList.add(model);
                    }
                    creditNoteHeaderAdapter.notifyDataSetChanged();
                    tvCount.setText(String.valueOf(credList.size()));
                    progressBar.dismiss();
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == SelCreditNoteHeaderTag) {
            progressBar.dismiss();
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetOpenCNRTag);
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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