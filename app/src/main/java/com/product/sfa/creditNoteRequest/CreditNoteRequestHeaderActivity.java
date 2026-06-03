package com.product.sfa.creditNoteRequest;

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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.completedCreditnote.CompletedCreditNoteRequestActivity;
import com.product.sfa.creditNoteRequest.creditNoteRequestComplete.CreditNoteNewRequestActivity;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;


import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetOpenCNRPHP;
import static com.product.sfa.utils.volley.Constants.GetOpenCNRTag;
import static com.product.sfa.utils.volley.Constants.GetOpenCNRrequestKeys;


public class CreditNoteRequestHeaderActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    ProgressBar progressBar;
    View intentView;
    RelativeLayout rlCreditNoteRequest,rlOpenRequest,rlBack;
    TextView tvNewRequest,tvOpenRequest,tvCount,tvTitle,tvNoData;
    ImageView ivNewRequest,ivMenu;
    RecyclerView rvOpenRequest;
    String customerId,transaction_id,fromPage;
    String[] openreqeuestId = {"2000.00","2000.00","2000.00","2000.00"};
    String[] openreqeuestname = {"Ret_Req_123","Ret_Req_123","Ret_Req_123","Ret_Req_123"};
    String[] date = {"16 may 2023","16 may 2023",
            "16 may 2023","16 may 2023"};
    String[] time={"11.30","11.30","11.30","11.30"};
    private LogFile logFile;

    private ArrayList<CreditNoteRequestHeaderDataModel> credList = new ArrayList<>();
    private CreditNoteRequestHeaderAdapter creditNoteRequestHeaderAdapter;
    Animation fadeInAnimation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_credit_note_request_header);
            getIntentValues();
            cast();
            listener();
            initItemRecyclerView();
            initValuestoViews();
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
        super.onResume();
        getItemData();

    }

    private void getIntentValues() {
            if (getIntent().hasExtra("customer_id")) {
                customerId = getIntent().getStringExtra("customer_id");
                transaction_id = getIntent().getStringExtra("transaction_id");
                fromPage= getIntent().getStringExtra("fromPage");

            } else {
                throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
            }
    }

    private void initValuestoViews() {
        tvTitle.setText(getResources().getString(R.string.credit_note_requests));
        ivMenu.setVisibility(View.VISIBLE);


    }

    private void initItemRecyclerView() {
        try {
            rvOpenRequest = findViewById(R.id.rv_add_open_request_home);
            setCustomerLayoutManager();
            creditNoteRequestHeaderAdapter = new CreditNoteRequestHeaderAdapter(this, credList, customerId);
            rvOpenRequest.setAdapter(creditNoteRequestHeaderAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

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
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetOpenCNRPHP)
                    .setTag(GetOpenCNRTag)
                    .setListener(this)
                    .setKeys(GetOpenCNRrequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customerId})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
//        for(int i=0;i< openreqeuestId.length;i++)
//        {
//            CreditNoteRequestHeaderDataModel model = new CreditNoteRequestHeaderDataModel();
//            model.setOpenreqeuestId(openreqeuestId[i]);
//            model.setOpenreqeuestname(openreqeuestname[i]);
//            model.setDate(date[i]);
//            model.setTime(time[i]);
//            credList.add(model); //saving data into arraylist
//        }
//        creditNoteRequestHeaderAdapter.notifyDataSetChanged();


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
                                Intent intent = new Intent(CreditNoteRequestHeaderActivity.this, CompletedCreditNoteRequestActivity.class);
                                intent.putExtra("customer_id", customerId);
                                intent.putExtra("fromPage", fromPage);
                                startActivity(intent);
                        }
                        return true;
                    }
                });
                menuObject.show();
            });

            rlCreditNoteRequest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    rlCreditNoteRequest.startAnimation(fadeInAnimation);

                    Intent intent = new Intent(CreditNoteRequestHeaderActivity.this, CreditNoteNewRequestActivity.class);
                    intent.putExtra("customerId", customerId);
                    intent.putExtra("transaction_id", transaction_id);
                    startActivity(intent);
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




    private void cast() {
        try {
            intentView = findViewById(R.id.abl_title);
            tvTitle = intentView.findViewById(R.id.tv_activity_title);
            rlBack = intentView.findViewById(R.id.rl_back);
            ivMenu = intentView.findViewById(R.id.iv_menu);
            rlCreditNoteRequest = findViewById(R.id.rl_credit_note_request);
            rlOpenRequest = findViewById(R.id.rl_open_request);
            tvNewRequest = findViewById(R.id.tv_add_new_credit_note);
            tvOpenRequest = findViewById(R.id.tv_open_request);
            tvCount = findViewById(R.id.tv_open_number_request_request_count);
            ivNewRequest = findViewById(R.id.iv_credit_note_request);
            tvNoData = findViewById(R.id.tv_nodata);
            progressBar = new ProgressBar(this);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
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
               case GetOpenCNRTag: {
                   if (response.contains(Constants.JSON_NO_DATA)) {
                       if (progressBar.isShowing() && !isFinishing()) {
                           progressBar.dismiss();
                       }
                       tvNoData.setVisibility(View.VISIBLE);

                       creditNoteRequestHeaderAdapter.notifyDataSetChanged();

                   } else {
                       try {
                           tvNoData.setVisibility(View.GONE);
                           credList.clear();
                           String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetOpenCNRJson,
                                   Constants.JSON_ARRAY_RESULT);
                           for (int i = 0; i < res.length; i++) {
                               CreditNoteRequestHeaderDataModel model = new CreditNoteRequestHeaderDataModel();
                               model.setRequestNo(res[i][0]);
                               model.setAmount(res[i][1]);
                               model.setDate(res[i][2]);
                               model.setTime(res[i][3]);
                               model.setOpenreqeuestId(res[i][4]);
                               model.setVat(res[i][5]);
                               model.setSubtotal(res[i][6]);

                               credList.add(model);
                           }
                           creditNoteRequestHeaderAdapter.notifyDataSetChanged();
                           tvCount.setText(String.valueOf(credList.size()));
                           if (progressBar.isShowing() && !isFinishing()) {
                               progressBar.dismiss();
                           }
                       } catch (Exception e) {
                           e.printStackTrace();
                           if (logFile != null) {
                               logFile.generateHeadLineLog(Constants.GetOpenCNRPHP);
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
        if (tag == GetOpenCNRTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetOpenCNRPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetOpenCNRTag);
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