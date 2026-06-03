package com.product.sfa.actionhistory.FieldServiceActionHistory.AssetRemoving.AhAssetRemovingDetail;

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
import com.product.sfa.R;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AssetAddingRequest.assetAddingRequestDetail.AhAssetAddingRequestDetailAdapter;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AssetAddingRequest.assetAddingRequestDetail.AhAssetAddingRequestDetailDataModel;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import java.util.ArrayList;

public class AhAssetRemovingDetailActivity extends AppCompatActivity implements CustomerRequestImageListener {
    CardView cvSearch;
    RelativeLayout rlBack;
    View ablView;
    TextView tvTitle,tvnodata,tvActivityTitle, tvId, tvName, btnSubmit,tvAssetType,tvReason;
    ImageView ivAttachImg;
    RecyclerView rv_imageTaken;
    EditText etRemark, etId, etName;
    ProgressBar progressBar;
    SpinnerAdapter spReasonAdapter;
    SpinnerAdapter spinnerAreaAdapter;
    private ArrayList<SpinnerDataModel> spReasonList;
    private ArrayList<AhAssetRemovingDetailDataModel> itemList = new ArrayList<AhAssetRemovingDetailDataModel>();

    Spinner reason;
    RecyclerView.LayoutManager layoutManager;

    private Spinner spinnerCat, spinnerSubCat, spinnerAreaType;
    ArrayList<SpinnerDataModel> spinnerCatList, spinnerSubCatList, spinnerAreaList;
    private RequestQueue rQueue;
    Boolean alertFlag = false;
    String assetUniqueId;

    private AhAssetRemovingDetailAdapter captureImageAssetTrackingDetailAdapter;
    String Cooler_id, Cooler_Name, customerId, transaction_id,id, img,page;

    ArrayList<AhAssetAddingRequestDetailDataModel> addedRequestData;
    String AssetType,AssetReference,Reason,Remarks,image;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ah_asset_removing_detail);
            getIntentValues();
            cast();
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
        tvAssetType.setText(AssetType);
        etName.setText(AssetReference);
        tvReason.setText(Reason);
        etRemark.setText(Remarks);

        if ((image.equals("") )) {
//            tv_no_image.setVisibility(View.VISIBLE);
            rv_imageTaken.setVisibility(View.GONE);
        } else {
//            tv_no_image.setVisibility(View.GONE);
            rv_imageTaken.setVisibility(View.VISIBLE);

            loadData();
        }
        tvActivityTitle.setText(R.string.Asset_Removing_Request_Detail);

    }

    private void loadData() {
        try{
            String[] picture = image.split(",");
            for (String imageJob : picture) {
                AhAssetRemovingDetailDataModel model = new AhAssetRemovingDetailDataModel();
                model.setArq_img(imageJob);
                itemList.add(model);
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
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("AssetType")) {
            AssetType = getIntent().getStringExtra("AssetType");
            AssetReference = getIntent().getStringExtra("AssetReference");
            Reason = getIntent().getStringExtra("Reason");
            Remarks=getIntent().getStringExtra("Remarks");
            image=getIntent().getStringExtra("image");
        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    private void cast() {
        ablView = findViewById(R.id.abl_customer_selection);
        rlBack = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        btnSubmit = findViewById(R.id.btn_submit);
        tvAssetType = findViewById(R.id.tv_select_part_brand);
        tvReason = findViewById(R.id.tv_reasn);
        //etId = findViewById(R.id.tv_id);
        etRemark = findViewById(R.id.et_notes_capture);
        etName = findViewById(R.id.tv_cooler_detail);
        rv_imageTaken = findViewById(R.id.rv_imageTaken);
        spinnerAreaType = findViewById(R.id.sp_sub_categories);
        reason = findViewById(R.id.sp_categories);
        layoutManager = new GridLayoutManager(this, 4);
        rv_imageTaken.setLayoutManager(layoutManager);
        rv_imageTaken.setAdapter(captureImageAssetTrackingDetailAdapter);
        captureImageAssetTrackingDetailAdapter = new AhAssetRemovingDetailAdapter(itemList, this, img,page);
        rv_imageTaken.setAdapter(captureImageAssetTrackingDetailAdapter);
        progressBar= new ProgressBar(this);
        spReasonList = new ArrayList<>();
        tvnodata=findViewById(R.id.tv_nodata);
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
}