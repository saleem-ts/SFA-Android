package com.product.sfa.actionhistory.assetLoadOut;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.assetLoadOut.assetLOReturn.AssetLOReturnAHActivity;
import com.product.sfa.actionhistory.assetLoadOut.assetLoadOutND.AHAssetLONotDeliveredActivity;
import com.product.sfa.actionhistory.assetLoadOut.assetLoadOutND.AssetLOAHNotDeliveredActivity;
import com.product.sfa.actionhistory.assetLoadOut.assetLoadOutNP.AssetLOAHNotProcessedActivity;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLONotDeliveredActivity;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLONotProcessedActivity;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLOReturnedActivity;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

public class AssetLoadoutActivity extends AppCompatActivity {

    CardView cvNotProcessed,cvNotDelivered,cvReturnedAssets;
    TextView tvActivityTitle;
    ImageView ivBack;
    RelativeLayout rl_title,rlBack;
    View albView;
    public ProgressBar progressBar;

    Animation fadeInAnimation;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_asset_loadout);
            cast();
            listeners();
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
        initValuesToViews();

    }

    private void initValuesToViews() {

        tvActivityTitle.setText(getText(R.string.Assets_LoadOut));
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        cvNotProcessed = findViewById(R.id.cv_loadout_not_processed);
        cvNotDelivered = findViewById(R.id.cv_loadout_not_delivered);
        cvReturnedAssets = findViewById(R.id.cv_loadout_returned_assets);
        rl_title = albView.findViewById(R.id.rl_title);
        progressBar = new ProgressBar(this);
        fadeInAnimation= AnimationUtils.loadAnimation(this,R.anim.dim_and_restore);
    }

    private void listeners() {
        try{

            rlBack.setOnClickListener(view -> {
                finish();
            });
            cvNotProcessed.setOnClickListener(v -> {
                cvNotProcessed.startAnimation(fadeInAnimation);
                Intent intent = new Intent(AssetLoadoutActivity.this, AssetLOAHNotProcessedActivity.class);
                startActivity(intent);


            });

            cvNotDelivered.setOnClickListener(v -> {
                cvNotDelivered.startAnimation(fadeInAnimation);
                Intent intent = new Intent(AssetLoadoutActivity.this, AHAssetLONotDeliveredActivity.class);
                startActivity(intent);

            });
            cvReturnedAssets.setOnClickListener(view -> {
                cvReturnedAssets.startAnimation(fadeInAnimation);

                Intent intent = new Intent(AssetLoadoutActivity.this, AssetLOReturnAHActivity.class);
                startActivity(intent);
            });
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
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(false)
                .show();
    }
}