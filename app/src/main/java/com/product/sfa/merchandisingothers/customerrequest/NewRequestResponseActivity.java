package com.product.sfa.merchandisingothers.customerrequest;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.ImageNewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTypeAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;

public class NewRequestResponseActivity extends AppCompact implements CustomerRequestImgListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    RecyclerView rvGeneralRequest, rvResponseRequest;
    ResponseRequestAdapter responseRequestAdapter;
    GeneralRequestAdapter generalRequestAdapter;
    View inventView,view;
    RelativeLayout rl_back,rl_Response,rl_button;
    Button btnButton;
    ImageView ivBack;
    TextView tvAppBarTitle,tvReqType, tvAccepted,tvResponseRemark;
    String req_id,customer_id,transaction_id, fromPage;
    LanguageManager languageManager;
    TextView rId, date, remark,time;
    private ArrayList<CustomerRequestDataModel> item_list = new ArrayList<>();
    private ArrayList<CustomerRequestDataModel> item_list_res = new ArrayList<>();

    private ArrayList<CustomerRequestDataModel> reqList = new ArrayList<>();
    String referenceImgUrl = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        NewRequestTableAdapter.init(this);
        NewRequestTypeAdapter.init(this);
        ImageNewRequestTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_request_response);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        listener();
    }

    public void onBackPressed() {
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("req_id")) {
            req_id = getIntent().getStringExtra("req_id");
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");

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
        rl_Response= findViewById(R.id.rl_responce);
        tvAccepted= findViewById(R.id.tv_request_response_type_id_customer_request);
        tvResponseRemark= findViewById(R.id.tv_remarks_Desc_customer_request);
        view= findViewById(R.id.view);
        btnButton= findViewById(R.id.btn_confirm_Customer_request);
        languageManager = new LanguageManager(this);
    }

    private void initValuesToViews() {
        if (fromPage.equals("ah") || fromPage.equals("ahHome")){
            tvAppBarTitle.setText(getResources().getString(R.string.ah_New_Requests));
            btnButton.setVisibility(View.GONE);
        }
        else if(fromPage.equals("kpi")){
            tvAppBarTitle.setText(getResources().getString(R.string.Customer_Request_kpi));
            btnButton.setVisibility(View.GONE);
        }
        else{
            tvAppBarTitle.setText(getResources().getString(R.string.New_Requests));
//            btnButton.setVisibility(View.GONE);
        }
        reqList.addAll(NewRequestTableAdapter.getSingleUserData(req_id));
        if (languageManager.getLang().equals("en")){
            tvReqType.setText(NewRequestTypeAdapter.getSingleReqTypeName(reqList.get(0).getReq_ID()));}
        else{
            tvReqType.setText(NewRequestTypeAdapter.getSingleReqNameArabic(reqList.get(0).getReq_ID()));
        }
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss-SSS", Locale.US);
        DateTimeModel dateTimeModel3 = new DateTimeModel();
        dateTimeModel3.setValue(reqList.get(0).getDate());
        dateTimeModel3.setFromFormat("yyyy-MM-dd-HH-mm-ss-SSS");
        dateTimeModel3.setToFormat("dd-MM-yyyy");
        DateTimeModel dateTimeModel4 = new DateTimeModel();
        dateTimeModel4.setValue(reqList.get(0).getDate());
        dateTimeModel4.setFromFormat("yyyy-MM-dd-HH-mm-ss-SSS");
        dateTimeModel4.setToFormat("HH:mm");
        date.setText(reqList.get(0).getDate());
        // date.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel3) + " | " +DateTimeUtils.parseTwoDateFormats(dateTimeModel4) );
        remark.setText(reqList.get(0).getRemark());
        tvAccepted.setText(reqList.get(0).getRequest_Response());
        tvResponseRemark.setText(reqList.get(0).getResponse_Remark());
        rId.setText(reqList.get(0).getReq_code());
        String status= reqList.get(0).getStaus();
        if (status.equals("Open")){

            rl_Response.setVisibility(View.GONE);
            view.setVisibility(View.GONE);
        }
        getItemData();
        getItemDataRes();
        //referenceImgUrl = ImageNewRequestTableAdapter.getSingleImage(req_id);
    }

    private void getItemData() {
        item_list.clear();
        ArrayList<ImageDataModel> list = ImageNewRequestTableAdapter.getListOfImage2(req_id,"REQ");
        for (int i = 0; i < list.size(); i++) {
            CustomerRequestDataModel model = new CustomerRequestDataModel();
            if (list.get(i).getImage() == null){
                model.setImgUrl(list.get(i).getImgUrl());
            }else{
                ByteArrayInputStream imageStream = new ByteArrayInputStream(list.get(i).getImage());
                Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
                model.setImage(bitmapImage);
                model.setImgUrl(list.get(i).getImgUrl());
            }
            model.setImg_flg("REQ");
            item_list.add(model);
        }

    }

    private void getItemDataRes() {
        item_list_res.clear();
        ArrayList<ImageDataModel> list1 = ImageNewRequestTableAdapter.getListOfImage1(req_id,"RES");
        for (int i = 0; i < list1.size(); i++) {
            CustomerRequestDataModel model = new CustomerRequestDataModel();
            if (list1.get(i).getImage() == null){
                model.setImgUrl(list1.get(i).getImgUrl());
            }else{
                ByteArrayInputStream imageStream = new ByteArrayInputStream(list1.get(i).getImage());
                Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
                model.setImage(bitmapImage);
                model.setImgUrl(list1.get(i).getImgUrl());
            }
            model.setImg_flg("RES");
            item_list_res.add(model);
        }

    }
    public void UpdateToDb(String req_id,String flag){
        NewRequestTableAdapter.updateStatus(flag,req_id);
        NewRequestTableAdapter.updateUploadStatus("N",req_id);
        Toast.makeText(this, getResources().getString(R.string.Request_has_been_closed_successfully), Toast.LENGTH_SHORT).show();
        finish();
    }

    private void listener() {
        rl_back.setOnClickListener(view -> {
            finish();
        });
        btnButton.setOnClickListener(view -> {
            new CustomAlertDialog.Builder()
                    .with(this)
                    .setTitle("")
                    .setDescription(getResources().getString(R.string.Do_you_want_to_close_request))
                    .setPositiveButtonText(getString(R.string.yes))
                    .setNegativeButtonText(getString(R.string.no))
                    .isCancelable(true)
                    .setTag("save")
                    .setListener(this)
                    .show();


        });
    }


    private void initItemsRecylerView() {
        rvGeneralRequest = findViewById(R.id.rv_general_request);
        rvGeneralRequest.setLayoutManager(new GridLayoutManager(this,4));
        generalRequestAdapter = new GeneralRequestAdapter(this, item_list,req_id);
        rvGeneralRequest.setAdapter(generalRequestAdapter);

        rvResponseRequest = findViewById(R.id.rv_response_image);
        rvResponseRequest.setLayoutManager(new GridLayoutManager(this,  4));
        responseRequestAdapter = new ResponseRequestAdapter(this, item_list_res);
        rvResponseRequest.setAdapter(responseRequestAdapter);
    }

    @Override
    public void captureImage() {

    }

    @Override
    public void showImage(int pos, String flag) {
        ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
        CustomerRequestDataModel list = new CustomerRequestDataModel();
        Bundle bundle = new Bundle();
        if (flag.equals("REQ")){
            list = item_list.get(pos);
        }
        else{
            list = item_list_res.get(pos);
        }
        Bitmap imageBitmap = list.getImage();
        if(imageBitmap != null) {
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
            bundle.putByteArray("image", byteArray);
            showImageDialogFragment.setArguments(bundle);
            showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
        }else {
            Toast.makeText(NewRequestResponseActivity.this,getResources().getString(R.string.Image_not_found),Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void showImage(int pos, String flag, String img) {

    }

    @Override
    public void deleteImage(int pos) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("save")) {
            UpdateToDb(req_id, "C");

        } else if (String.valueOf(tag).equals("success")) {
            finish();
        }  else if (String.valueOf(tag).equals("back")) {
            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("save")) {

        }
        else if (String.valueOf(tag).equals("back")) {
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