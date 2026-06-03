package com.product.sfa.KPIs.CustomerRequests;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestDataModel;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetCustomerRequestDetailPHP;
import static com.product.sfa.utils.volley.Constants.GetCustomerRequestDetailTag;

public class KPIRequestResponseActivity extends AppCompatActivity implements  CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    RecyclerView rvGeneralRequest, rvResponseRequest;
    View inventView,view;
    RelativeLayout rl_back,rl_Response,rl_button;
    ImageView ivBack;
    TextView tvAppBarTitle,tvReqType, tvAccepted,tvResponseRemark;
    String req_id,customer_id,transaction_id, fromPage,status,ReqCode,ReqDate;
    LanguageManager languageManager;
    TextView rId, date, remark,time;
    LinearLayoutManager layoutManager;
    RelativeLayout rl_attach_img,rl_response_attach_img;
    private ArrayList<CaptureImageAssetTrackingArrayList> reqresimage = new ArrayList<>();
    private ArrayList<CaptureImageAssetTrackingArrayList> responseimage = new ArrayList<>();

    private ArrayList<CustomerRequestDataModel> item_list_res = new ArrayList<>();
    private KPIReqResImageAdapter ReqimageAdapter;
    private KPIReqResImageAdapter ResimageAdapter;

    private ArrayList<CustomerRequestDataModel> reqList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpirequest_response);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        listener();
        getItemData();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("req_id")) {
            req_id = getIntent().getStringExtra("req_id");
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
            status = getIntent().getStringExtra("status");
            ReqCode=getIntent().getStringExtra("ReqCode");
            ReqDate=getIntent().getStringExtra("Date");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        req_id = savedInstanceState.getString("req_id");
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("req_id", req_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("customer_id", customer_id);
        outState.putString("fromPage", fromPage);
    }

    private void cast() {
        inventView = findViewById(R.id.customer_Activity_app_bar);
        rl_back = inventView.findViewById(R.id.rl_back);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        ivBack = inventView.findViewById(R.id.iv_back);
        rId= findViewById(R.id.tv_request_type_id_customer_request);
        date= findViewById(R.id.tv_date_customer_request);
        remark= findViewById(R.id.tv_Desc_customer_request);
        time= findViewById(R.id.tv_time_customer_request);
        tvReqType= findViewById(R.id.tv_request_type_customer_request);
        rl_attach_img= findViewById(R.id.rl_attach_img);
        rl_response_attach_img= findViewById(R.id.rl_response_attach_img);
        rl_Response= findViewById(R.id.rl_responce);
        tvAccepted= findViewById(R.id.tv_request_response_type_id_customer_request);
        tvResponseRemark= findViewById(R.id.tv_remarks_Desc_customer_request);
        view= findViewById(R.id.view);
        languageManager = new LanguageManager(this);
    }
    private void listener() {
        rl_back.setOnClickListener(view -> {
            finish();
        });
    }
    private void initValuesToViews() {

            tvAppBarTitle.setText(getResources().getString(R.string.cus_requests));
            rId.setText(ReqCode);
            date.setText(ReqDate);
            if(status.equals("New")){
                rl_Response.setVisibility(View.GONE);
                view.setVisibility(View.GONE);
            }

    }
    private void getItemData() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetCustomerRequestDetailPHP)
                    .setKeys(Constants.GetCustomerRequestDetailKeys)
                    .setValues(new String[]{req_id})
                    .setTag(GetCustomerRequestDetailTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        }
    }


    private void initItemsRecylerView() {
        rvGeneralRequest = findViewById(R.id.rv_general_request);
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        rvGeneralRequest.setLayoutManager(layoutManager);
        ReqimageAdapter = new KPIReqResImageAdapter(reqresimage, this);
        rvGeneralRequest.setAdapter(ReqimageAdapter);

        rvResponseRequest = findViewById(R.id.rv_response_image);
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        rvResponseRequest.setLayoutManager(layoutManager);
        ResimageAdapter = new KPIReqResImageAdapter(responseimage, this);
        rvResponseRequest.setAdapter(ResimageAdapter);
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
            case GetCustomerRequestDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetCustomerRequestDetailsJson, Constants.JSON_ARRAY_RESULT);
                    if (!(res[0][2].equals(""))) {
                        reqresimage.clear();
                        if (res.length > 0) {
                            String[] imageUrlJob = res[0][2].split(",");
                            for (String imageJob : imageUrlJob) {
                                CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                                model.setImageUrl(imageJob.trim());
                                reqresimage.add(model);
                            }
                            ReqimageAdapter.notifyDataSetChanged();
                        }
                    }
                    else {
                        rl_attach_img.setVisibility(View.GONE);
                    }
                    tvReqType.setText(res[0][0]);
                    remark.setText(res[0][3]);
                    tvAccepted.setText(res[0][5]);
                    tvResponseRemark.setText(res[0][1]);
                    if (!(res[0][4].equals(""))) {
                        responseimage.clear();
                        if (res.length > 0) {
                            String[] imageUrlJob = res[0][4].split(",");
                            for (String imageJob : imageUrlJob) {
                                CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                                model.setImageUrl(imageJob.trim());
                               responseimage.add(model);
                            }
                            ResimageAdapter.notifyDataSetChanged();
                        }
                    } else {
                        rl_response_attach_img.setVisibility(View.GONE);
                    }


                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}