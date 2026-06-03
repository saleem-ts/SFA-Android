package com.product.sfa.merchandisingothers.customerrequest.closedRequest;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestDataModel;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImgListener;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.ImageNewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTypeAdapter;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

public class ClosedRequestDetailActivity extends AppCompact implements CustomerRequestImgListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    RecyclerView rvGeneralRequest, rvResponseRequest;
    ClosedResponseRequestAdapter responseRequestAdapter;
    ClosedGeneralRequestAdapter generalRequestAdapter;
    View inventView,view;
    RelativeLayout rl_back,rl_Response,rl_button;
    Button btnButton;
    ImageView ivBack;
    TextView tvAppBarTitle,tvReqType, tvAccepted,tvResponseRemark;
    String req_id,req_type,Date,status,request_response,request_response_remark,Remark,request_desc;
    String[] rei_image,req_res_img;
    LanguageManager languageManager;
    TextView rId, date, remark,time;
    private ArrayList<CustomerRequestDataModel> item_list = new ArrayList<>();
    private ArrayList<CustomerRequestDataModel> item_list_res = new ArrayList<>();

    private ArrayList<CustomerRequestDataModel> reqList = new ArrayList<>();
    String referenceImgUrl = "";
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        NewRequestTableAdapter.init(this);
        NewRequestTypeAdapter.init(this);
        ImageNewRequestTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_closed_request_detail);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();

        listener();
        for(int i=0;i<rei_image.length;i++){
            CustomerRequestDataModel model= new CustomerRequestDataModel();
            model.setRei_image(rei_image[i]);
            item_list.add(model);
        }
        generalRequestAdapter.notifyDataSetChanged();
        if(req_res_img.equals("")){

        }
        else {
            for (int i = 0; i < req_res_img.length; i++) {
                CustomerRequestDataModel model = new CustomerRequestDataModel();
                model.setReq_response_img(req_res_img[i]);
                item_list_res.add(model);
            }
            generalRequestAdapter.notifyDataSetChanged();
        }
    }


    public void onBackPressed() {
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("req_id")) {
            req_id = getIntent().getStringExtra("req_id");
            req_type = getIntent().getStringExtra("req_type");
            Date = getIntent().getStringExtra("date");
            status = getIntent().getStringExtra("status");
            Remark = getIntent().getStringExtra("remark");
            request_response = getIntent().getStringExtra("request_response");
            request_response_remark = getIntent().getStringExtra("request_response_remark");
            rei_image = getIntent().getStringArrayExtra("rei_image");
            req_res_img = getIntent().getStringArrayExtra("req_res_img");
            request_desc = getIntent().getStringExtra("request_desc");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        req_id = savedInstanceState.getString("req_id");
        req_type = savedInstanceState.getString("req_type");
        Date = savedInstanceState.getString("date");
        status = savedInstanceState.getString("status");
        Remark = savedInstanceState.getString("remark");
        request_response = savedInstanceState.getString("request_response");
        request_response_remark = savedInstanceState.getString("request_response_remark");
        rei_image = savedInstanceState.getStringArray("rei_image");
        req_res_img = savedInstanceState.getStringArray("req_res_img");
        request_desc = savedInstanceState.getString("request_desc");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("req_id", req_id);
        outState.putString("req_type", req_type);
        outState.putString("date", Date);
        outState.putString("status", status);
        outState.putString("remark", Remark);
        outState.putString("request_response", request_response);
        outState.putString("request_response_remark", request_response_remark);
        outState.putStringArray("rei_image", rei_image);
        outState.putStringArray("req_res_img", req_res_img);
        outState.putString("request_desc", request_desc);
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
        rl_Response= findViewById(R.id.rl_responce);
        tvAccepted= findViewById(R.id.tv_request_response_type_id_customer_request);
        tvResponseRemark= findViewById(R.id.tv_remarks_Desc_customer_request);
        view= findViewById(R.id.view);
        btnButton= findViewById(R.id.btn_confirm_Customer_request);
        languageManager = new LanguageManager(this);
        progressBar=new ProgressBar(this);
    }

    private void initValuesToViews() {

            tvAppBarTitle.setText(getResources().getString(R.string.Closed_Requests));
            btnButton.setVisibility(View.GONE);
//        }
//        reqList.addAll(NewRequestTableAdapter.getSingleUserData(req_id));
//        if (languageManager.getLang().equals("en")){
//            tvReqType.setText(NewRequestTypeAdapter.getSingleReqTypeName(reqList.get(0).getReq_ID()));}
//        else{
//            tvReqType.setText(NewRequestTypeAdapter.getSingleReqNameArabic(reqList.get(0).getReq_ID()));
//        }
//        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss-SSS", Locale.US);
//        DateTimeModel dateTimeModel3 = new DateTimeModel();
//        dateTimeModel3.setValue(reqList.get(0).getDate());
//        dateTimeModel3.setFromFormat("yyyy-MM-dd-HH-mm-ss-SSS");
//        dateTimeModel3.setToFormat("dd-MM-yyyy");
//        DateTimeModel dateTimeModel4 = new DateTimeModel();
//        dateTimeModel4.setValue(reqList.get(0).getDate());
//        dateTimeModel4.setFromFormat("yyyy-MM-dd-HH-mm-ss-SSS");
//        dateTimeModel4.setToFormat("HH:mm");
//        date.setText(reqList.get(0).getDate());
        // date.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel3) + " | " +DateTimeUtils.parseTwoDateFormats(dateTimeModel4) );
        remark.setText(request_desc);
        if (languageManager.getLang().equals("en")) {

            tvReqType.setText(NewRequestTypeAdapter.getSingleReqTypeName(req_type));
        }else
        {
            tvReqType.setText(NewRequestTypeAdapter.getSingleReqNameArabic(req_type));

        }
        tvAccepted.setText(request_response);
        tvResponseRemark.setText(request_response_remark);
        rId.setText(req_id);
    }

    private void listener() {
        rl_back.setOnClickListener(view -> {
            finish();
        });
    }


    private void initItemsRecylerView() {
        rvGeneralRequest = findViewById(R.id.rv_general_request);
        rvGeneralRequest.setLayoutManager(new GridLayoutManager(this,4));
        generalRequestAdapter = new ClosedGeneralRequestAdapter(this, item_list,req_id);
        rvGeneralRequest.setAdapter(generalRequestAdapter);

        rvResponseRequest = findViewById(R.id.rv_response_image);
        rvResponseRequest.setLayoutManager(new GridLayoutManager(this,  4));
        responseRequestAdapter = new ClosedResponseRequestAdapter(this, item_list_res);
        rvResponseRequest.setAdapter(responseRequestAdapter);
    }

    @Override
    public void captureImage() {

    }

    @Override
    public void showImage(int pos, String flag) {

    }

    @Override
    public void showImage(int pos, String flag,String img) {
        ClosedImageDialogFragment closedImageDialogFragment = new ClosedImageDialogFragment();
        CustomerRequestDataModel list = new CustomerRequestDataModel();
        Bundle bundle = new Bundle();
        if (flag.equals("REQ")){
            list = item_list.get(pos);
        }
        else{
            list = item_list_res.get(pos);
        }
//        Bitmap imageBitmap = list.getImage();
//        if(imageBitmap != null) {
//            ByteArrayOutputStream stream = new ByteArrayOutputStream();
//            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//            byte[] byteArray = stream.toByteArray();
//            bundle.putByteArray("image", byteArray);
//            showImageDialogFragment.setArguments(bundle);
//            showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
//        }
//        String imgString = list.getRei_img();
        if (img != null) {
            // Perform actions if the string is not null
            // For example, setting it in a bundle
            bundle.putString("img", img);
            // Then, you can proceed with other actions
            // like showing a dialog fragment
            closedImageDialogFragment.setArguments(bundle);
            closedImageDialogFragment.show(getSupportFragmentManager(), "myDialog");
        }

        else {
            Toast.makeText(ClosedRequestDetailActivity.this,getResources().getString(R.string.Image_not_found),Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void deleteImage(int pos) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("back")) {
            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

        if (String.valueOf(tag).equals("back")) {
            finish();
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}