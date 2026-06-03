package com.product.sfa.actionhistory.disputeRequest;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.merchandising.DisputeRequest.DisputeRequestHomeModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetDisputeRequestHeaderTag;

public class DisputeRequestActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    private RecyclerView rvOpenRequest;
    ImageView ivBack,ivMenu;
    TextView tvActivityTitle, tvArCount, tvArAmount, tvAmount;
    RelativeLayout rl_title, rlBack;
    View albView;
    ProgressBar progressBar;
    Animation fadeInAnimation;
    private DisputeRequestAdapter disputeRequestHomeAdapter;
    private ArrayList<DisputeRequestHomeModel> requestList = new ArrayList<>();
    String customer_id,transaction_id,fromPage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            CustomerVisitStatusTableAdapter.init(this);
            setContentView(R.layout.activity_dispute_request);
            cast();
            getIntentValues();
            initValuesToViews();
            initItemsRecyclerView();
            listners();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        getDisputeRequestData();
    }

    private void cast() {
        albView = findViewById(R.id.abl_DisputeRequest);
        ivBack = albView.findViewById(R.id.iv_back);
        ivMenu = albView.findViewById(R.id.iv_menu);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);
        tvArCount = findViewById(R.id.tv_ar_collection_count_ar_collection_home);
        tvArAmount = findViewById(R.id.tv_collected_total_ar_collection_home);
        progressBar = new ProgressBar(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
    }
    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.dispute_request);
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        }
    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);
    }
    private void initItemsRecyclerView() {
        rvOpenRequest = findViewById(R.id.rv_add_open_request_home);
        setCustomerLayoutManager();
        disputeRequestHomeAdapter = new DisputeRequestAdapter(this, requestList,customer_id);
        rvOpenRequest.setAdapter(disputeRequestHomeAdapter);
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

    private void listners() {

        rlBack.setOnClickListener(view -> {
            finish();


        });
    }
    private void getDisputeRequestData() {
        try{
    //        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            String customerId,cseID;
            if(fromPage.equals("ah")){
                customerId = customer_id;
                cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            }else {
                customerId = "";
                cseID="";
            }
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetDisputeRequestHeaderPHP)
                        .setTag(GetDisputeRequestHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.GetDisputeRequestHeaderKeys)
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
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetDisputeRequestHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    requestList.clear();
                    tvArCount.setVisibility(View.VISIBLE);
                    disputeRequestHomeAdapter.notifyDataSetChanged();
                } else {

                    tvArCount.setVisibility(View.VISIBLE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetDisputeRequestHeaderJson, Constants.JSON_ARRAY_RESULT);

                    requestList.clear();

                    for (int i = 0; i < res.length; i++) {

                        DisputeRequestHomeModel model = new DisputeRequestHomeModel();
                        model.setRequestID(res[i][0]);
                        model.setRequestNumber(res[i][1]);
                        model.setRot_ID(res[i][2]);
                        model.setCus_ID(res[i][3]);
                        model.setOtherInfo(res[i][4]);
                        model.setRemark(res[i][5]);
                        model.setImage(res[i][6]);
                        model.setAmount(res[i][7]);
                        model.setType(res[i][8]);
                        model.setCreatedDate(res[i][9]);
                        model.setStatus(res[i][10]);
//                        if (res[i][3].equals(customer_id))
                            requestList.add(model);
                    }
                    disputeRequestHomeAdapter.notifyDataSetChanged();
                    tvArCount.setText(String.valueOf(requestList.size()));
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}