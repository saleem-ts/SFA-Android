package com.product.sfa.inventory.Asset.Lonew;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.product.sfa.R;
import com.product.sfa.inventory.Asset.AssetLoadInHeaderNewActivity;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLOReturnedActivity;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLoadoutActivity;
import com.product.sfa.inventory.Asset.AssetinVan.AssetInVanNewActiity;
import com.product.sfa.utils.ProgressBar;

public class AssetInventoryNewActivityLoadOut extends AppCompatActivity {

    LinearLayout cvLoadIn,cvLoadOut,cvVanStock;
    TextView tvActivityTitle,tvloadincount,tvloadoutcount,tvassetinvancount;
    ImageView ivBack;
    RelativeLayout rl_title,rlBack;
    View albView;
    public ProgressBar progressBar;

    Animation fadeInAnimation;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try{
        setContentView(R.layout.activity_asset_inventory_action_lo);
        cast();
        listeners();
        } catch (Exception ex) {

        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        initValuesToViews();

    }

    private void initValuesToViews() {

        tvActivityTitle.setText(getText(R.string.assetslo));
    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        cvLoadIn = findViewById(R.id.ll_good_stock);
        cvVanStock = findViewById(R.id.ll_bad_stock);
        cvLoadOut = findViewById(R.id.ll_empty_bottles);
        tvloadincount = findViewById(R.id.assetloadin);
        tvloadoutcount = findViewById(R.id.tv_asset_loadout_count);
        tvassetinvancount = findViewById(R.id.tv_assetinvan_count);
        rl_title = albView.findViewById(R.id.rl_title);
        progressBar = new ProgressBar(this);
        fadeInAnimation= AnimationUtils.loadAnimation(this,R.anim.dim_and_restore);
        } catch (Exception ex) {

        }
    }

    private void listeners() {

        rlBack.setOnClickListener(view -> {
            finish();
        });

        cvLoadIn.setOnClickListener(v -> {
            cvLoadIn.startAnimation(fadeInAnimation);
            Intent intent = new Intent(AssetInventoryNewActivityLoadOut.this, AssetLONotProcessedActivityNew.class);
            startActivity(intent);


        });

        cvLoadOut.setOnClickListener(v -> {
            cvLoadOut.startAnimation(fadeInAnimation);
            Intent intent = new Intent(AssetInventoryNewActivityLoadOut.this, AssetLOReturnedActivityNew.class);
            startActivity(intent);

        });
        cvVanStock.setOnClickListener(view -> {
            cvVanStock.startAnimation(fadeInAnimation);

            Intent intent = new Intent(AssetInventoryNewActivityLoadOut.this, AssetLONotDeliveredNewActivity.class);
            startActivity(intent);
        });


    }
}