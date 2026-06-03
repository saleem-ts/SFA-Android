package com.product.sfa;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class AddScheduleReturnRequestFragment extends AppCompatActivity {
    CardView cvAlert,cvSpinner,cvImage;
    RelativeLayout rlParent,rlHeaderPopup,rlReason,rlImgCapture,rlButton;
    TextView tvHeader,tvContent,tvReason,tvSelectReason,tvAttachImg;
    ImageView ivImageGallery;
    Button btDone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_schedule_return_request_fragment);
        cast();
    }

    private void cast() {
        cvAlert=findViewById(R.id.cv_alert);
        cvSpinner=findViewById(R.id.cv_spinner);
        cvImage=findViewById(R.id.cv_image);
        rlParent=findViewById(R.id.rl_parent);
        rlHeaderPopup=findViewById(R.id.rl_header_popup);
        rlReason=findViewById(R.id.rl_reason);
        rlImgCapture=findViewById(R.id.rl_img_capture);
        rlButton=findViewById(R.id.rl_Button);
        tvHeader=findViewById(R.id.tv_header);
        tvContent=findViewById(R.id.tv_content);
        tvReason=findViewById(R.id.tv_select_reason);
        tvSelectReason=findViewById(R.id.tv_asset_names);
        tvAttachImg=findViewById(R.id.tv_image);
        ivImageGallery=findViewById(R.id.iv_imageGallery);
        btDone=findViewById(R.id.bt_done);
    }
}