package com.product.sfa.KPIs.FieldserviceKpi.AssetRemovalKpi.AssetRemoveDetailKpi;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.android.volley.RequestQueue;
import com.product.sfa.KPIs.FieldserviceKpi.AssetTrackingHeaderDetail.CaptureImageAssetTrackingDetailKpiAdapter;
import com.product.sfa.R;
import com.product.sfa.fieldservice.servicerequest.closedrequest.ClosedRequestModel;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

public class AssetRemoveDetailKpiActivity extends AppCompatActivity implements CustomerRequestImageListener,   CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {


    CardView cvSearch;
    RelativeLayout rl_attach_image,rlBack;
    View ablView;
    TextView tvActivityTitle, tvId, tvName, btnSubmit, tv_no_data,tvAssetType, tv_no_image,tvReference,tvRemark,tvReason;
    ImageView ivAttachImg;
    RecyclerView rv_imageTaken;
    RecyclerView.LayoutManager layoutManager;
    private ArrayList<CaptureImageAssetTrackingArrayList> itemList = new ArrayList<>();
    private ArrayList<ClosedRequestModel> assetTypeList = new ArrayList<>();
    private CaptureImageAssetRemoveDetailKpiAdapter captureImageAssetRemoveDetailKpiAdapter;

    ArrayList<CaptureImageAssetTrackingArrayList> addedRequestData;

    String AssetRemoveReqID,Aah_Remarks,Rsn_Name,ast_Name,Ast_Code,Arq_img,Atm_name;

    String Cooler_id, Cooler_Name, customerId, transaction_id, id, img, page;
    String currentPhotoPath = "";
    EditText etRemark, etId, etName;
    ProgressBar progressBar;
    SpinnerAdapter spReasonAdapter;
    SpinnerAdapter spinnerAreaAdapter;
    private ArrayList<SpinnerDataModel> spReasonList;
    Spinner reason;
    private Spinner spinnerCat, spinnerSubCat, spinnerAreaType;
    ArrayList<SpinnerDataModel> spinnerCatList, spinnerSubCatList, spinnerAreaList;
    private RequestQueue rQueue;
    Boolean alertFlag = false;
    String assetUniqueId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asset_remove_detail_kpi);
        getIntentValues();
        cast();
        initValuesToViews();
        listners();

    }
    private void cast() {

        ablView = findViewById(R.id.abl_customer_selection);
        rlBack = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        btnSubmit = findViewById(R.id.btn_submit);
        tvAssetType = findViewById(R.id.tv_select_part_brand);
        tvReason = findViewById(R.id.tv_reasn);
        //etId = findViewById(R.id.tv_id);
        tvRemark = findViewById(R.id.tv_notes_capture);
        tvReference = findViewById(R.id.tv_cooler_detail);
        rv_imageTaken = findViewById(R.id.rv_imageTaken);
        tv_no_data = findViewById(R.id.tv_no_data);
        rl_attach_image = findViewById(R.id.rl_attach_image);
//        tv_no_image = findViewById(R.id.tv_no_capture);
        spinnerAreaType = findViewById(R.id.sp_sub_categories);
        reason = findViewById(R.id.sp_categories);
        layoutManager = new GridLayoutManager(this, 4);
        rv_imageTaken.setLayoutManager(layoutManager);
        rv_imageTaken.setAdapter(captureImageAssetRemoveDetailKpiAdapter);
        captureImageAssetRemoveDetailKpiAdapter = new CaptureImageAssetRemoveDetailKpiAdapter(itemList, this, img);
        rv_imageTaken.setAdapter(captureImageAssetRemoveDetailKpiAdapter);
        progressBar = new ProgressBar(this);
        spReasonList = new ArrayList<>();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("AssetRemoveReqID")) {
            AssetRemoveReqID = getIntent().getStringExtra("AssetRemoveReqID");
            Aah_Remarks = getIntent().getStringExtra("Aah_Remarks");
            Rsn_Name = getIntent().getStringExtra("Rsn_Name");
            ast_Name = getIntent().getStringExtra("ast_Name");
            Ast_Code = getIntent().getStringExtra("Ast_Code");
            Arq_img = getIntent().getStringExtra("Arq_img");
            Atm_name = getIntent().getStringExtra("Atm_name");

        } else {
            throw new RuntimeException("No Cooler_id has been send via intent");
        }

    }

    private void initValuesToViews() {

        tvActivityTitle.setText(getResources().getString(R.string.new_asset));
        tvAssetType.setText(ast_Name);
        tvReference.setText(Atm_name);
        tvReason.setText(Rsn_Name);
        tvRemark.setText(Aah_Remarks);

        if ((Arq_img.equals("") )) {
            tv_no_data.setVisibility(View.VISIBLE);
            rv_imageTaken.setVisibility(View.GONE);
        } else {
            tv_no_data.setVisibility(View.GONE);
            rv_imageTaken.setVisibility(View.VISIBLE);

            loadData();
        }
    }
    private void loadData() {

        String[] image = Arq_img.split(",");
        for(String imageJob : image) {
            CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
            model.setImageUrl(imageJob);
            itemList.add(model);
        }


        captureImageAssetRemoveDetailKpiAdapter.notifyDataSetChanged();
    }
    private void listners() {
        rlBack.setOnClickListener(view -> {

            finish();

        });
    }

    @Override
    public void captureImage() {

    }

    @Override
    public void showImage(int pos) {

    }

    @Override
    public void deleteImage(int pos) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}