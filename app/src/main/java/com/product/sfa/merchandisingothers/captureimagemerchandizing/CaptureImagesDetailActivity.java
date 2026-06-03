package com.product.sfa.merchandisingothers.captureimagemerchandizing;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CaptureImagesDetailActivity extends AppCompact {

    TextView tvCaptureType,tvRemarks,tvAppBarTitle;
    RecyclerView rvImages;
    RelativeLayout rlImage,rlRemark,rlBack;
    View inventView;
    String type,image,remark,date;
    LinearLayoutManager layoutManager;
    private ArrayList<CaptureImageAssetTrackingArrayList> ImageList = new ArrayList<>();
    private CaptureImagesDetailAdapter disReqDetailCompletedImageAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_capture_images_detail);

        getIntentValues();
        cast();
        iniRecyclerview();
        initValuestoviews();
        lisners();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("type")) {
            type = getIntent().getStringExtra("type");
            image = getIntent().getStringExtra("image");
            remark = getIntent().getStringExtra("remark");
            date = getIntent().getStringExtra("date");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        type = savedInstanceState.getString("type");
        image = savedInstanceState.getString("image");
        remark = savedInstanceState.getString("remark");
        date = savedInstanceState.getString("date");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("type", type);
        outState.putString("image", image);
        outState.putString("remark", remark);
        outState.putString("date", date);
    }


    @Override
    public void onBackPressed() {
        finish();
    }

    private void iniRecyclerview(){
        layoutManager =  new LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL,false);
        rvImages.setLayoutManager(layoutManager);
        disReqDetailCompletedImageAdapter = new CaptureImagesDetailAdapter(ImageList, this);
        rvImages.setAdapter(disReqDetailCompletedImageAdapter);

    }

    private void cast() {
        inventView =findViewById(R.id.abl_customer_selection);
        tvAppBarTitle=inventView.findViewById(R.id.tv_activity_title);
        rlBack=inventView.findViewById(R.id.rl_back);
        rvImages = findViewById(R.id.rv_imageTaken);
        tvCaptureType = findViewById(R.id.tv_capture_type);
        tvRemarks = findViewById(R.id.tv_capture_remarks);
        rlImage = findViewById(R.id.rl_images);
        rlRemark = findViewById(R.id.rl_remarks);


    }

    private void initValuestoviews() {
        tvAppBarTitle.setText(date);

        if(type.equals("G")){
            tvCaptureType.setText(getResources().getString(R.string.General));
        }else if(type.equals("F")){
            tvCaptureType.setText(getResources().getString(R.string.Flyer));
        }

        if (image.equals("") || image.equals(null)) {
            rlImage.setVisibility(View.GONE);
        } else {
            rlImage.setVisibility(View.VISIBLE);

            imageData();
        }

        if (remark.equals("") || remark.equals(null)) {
            rlRemark.setVisibility(View.GONE);
        } else {
            rlRemark.setVisibility(View.VISIBLE);
            tvRemarks.setText(remark);

        }

    }

    private void imageData() {

        String[] Image = image.split(",");
        for(String imageJob : Image) {
            CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
            model.setImageUrl(imageJob);
            ImageList.add(model);
        }


        disReqDetailCompletedImageAdapter.notifyDataSetChanged();
    }

    private void lisners() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}