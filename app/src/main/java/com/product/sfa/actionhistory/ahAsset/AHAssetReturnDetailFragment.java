package com.product.sfa.actionhistory.ahAsset;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.RequestQueue;
import com.product.sfa.Asset.DeliverNewAsset.DeliverNewAssetImageAdapter;
import com.product.sfa.Asset.DeliverNewAsset.DelivernewAssetArraylist;
import com.product.sfa.Asset.Return.AssetReturnArrayList;
import com.product.sfa.Asset.Return.ReturnAssetUpdateFragment;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.DeliverNewAssetTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

public class AHAssetReturnDetailFragment extends DialogFragment implements CustomerRequestImageListener , CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    Context mContext;
    View view;
    ImageView ivCancel;
    TextView tvAssetCodeLabel, tvAssetName, tvReferenceValue, tvRequestedOnValue;
    RecyclerView rvImageTaken;
    EditText etRemarks;
    Button btnCancel, btnDeliver;
    ImageView ivCloseLoadOutFragment;
    byte[] img;
    String ItemId,remarks;
    String image;
    ArrayList<String> imageList=new ArrayList<>();
    RecyclerView.LayoutManager layoutManager;
    private AHAssetReturnDetailImageAdapter AssetReturnImageAdapter;
    String currentPhotoPath = "",assetcode,assetname,ref_name,req_date,dispatchno,cusid,ast_id,adhID,transid;
    private static final int REQUEST_IMAGE_CAPTURE = 101;
    private static final int REQUEST_GALLERY_IMAGE = 102;
    ArrayList<AssetReturnArrayList> imgdata=new ArrayList<>();
    private RequestQueue rQueue;
    Boolean alertFlag = false;
    ProgressBar progressBar;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RouteItemsTableAdapter.init(mContext);
        DeliverNewAssetTableAdapter.init(mContext);
        Bundle bundle = getArguments();
        if (bundle != null) {

            assetcode = bundle.getString("asset_code");
            assetname = bundle.getString("asst_name");
            ref_name=bundle.getString("refere_name");
            req_date=bundle.getString("req_date");
            dispatchno=bundle.getString("dispatchno");
            cusid=bundle.getString("cusid");
            transid=bundle.getString("transid");
            ast_id=bundle.getString("ast_id");
            adhID=bundle.getString("adhID");
            image = bundle.getString("image");
            remarks=bundle.getString("remarks");

        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putByteArray("img", img);
        outState.putString("itemId", ItemId);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {


        view = inflater.inflate(R.layout.ah_fragment_return_new, container, false);

        cast(view);
        initData();
        action();


        return view;
    }




    private void initData() {
        tvAssetCodeLabel.setText(assetcode);
        tvAssetName.setText(assetname);
        tvReferenceValue.setText(ref_name);
        tvRequestedOnValue.setText(req_date);
    }


    private void action() {
//        ivImageReciept.setOnClickListener(v -> {
//            // showPictureDialog(isImageSet)
//            AskPermission();
//        });
        btnCancel.setOnClickListener(v -> {
            dismiss();
        });
        ivCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });


    }
    private void customAlert(String desc) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(getString(R.string.alert))
                .setDescription(desc)
                .setPositiveButtonText(getString(R.string.ok))
                .isCancelable(true)
                .setListener(AHAssetReturnDetailFragment.this)
                .setTag("Mandatory")
                .show();
    }
    private boolean checkIdDataFilled() {
        if (etRemarks.getText().toString().equals("")) {
            customAlert(getResources().getString(R.string.Enter_Remarks));
            return false;
        }
        if (imgdata == null || imgdata.size() == 0) {
            customAlert("Please attach at least one image.");
            return false;
        }
        return true;
    }

    private void cast(View view) {

        ivCancel = view.findViewById(R.id.iv_close_load_out_fragment);
        tvAssetCodeLabel = view.findViewById(R.id.tv_asset_code_label);
        tvAssetName = view.findViewById(R.id.tv_asset_name);
        tvReferenceValue = view.findViewById(R.id.tv_reference_value);
        tvRequestedOnValue = view.findViewById(R.id.tv_requested_on_value);
        rvImageTaken = view.findViewById(R.id.rv_imageTaken);
        etRemarks = view.findViewById(R.id.et_remarks);
        btnCancel = view.findViewById(R.id.btn_cancel_delivery_detail_fragment);
        btnDeliver = view.findViewById(R.id.btn_deliver_delivery_detail_fragment);
        layoutManager = new GridLayoutManager(mContext, 2);
        rvImageTaken.setLayoutManager(layoutManager);
        AssetReturnImageAdapter = new AHAssetReturnDetailImageAdapter(this, image);
        rvImageTaken.setAdapter(AssetReturnImageAdapter);
        progressBar= new ProgressBar(mContext);

    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;

    }
    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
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

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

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
}
