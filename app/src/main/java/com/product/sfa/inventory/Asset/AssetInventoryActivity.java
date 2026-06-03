package com.product.sfa.inventory.Asset;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.DataSynchronizing;
import com.product.sfa.R;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLoadoutActivity;
import com.product.sfa.inventory.Asset.AssetinVan.AssetInVanActiity;
import com.product.sfa.inventory.InventoryActivity;
import com.product.sfa.inventory.InventoryDynamicActivity;
import com.product.sfa.inventory.vanstock.VanStockActivity;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;

import java.util.ArrayList;

public class AssetInventoryActivity extends AppCompatActivity {

    CardView cvLoadIn,cvLoadOut,cvVanStock;//,cvLoadTransfer,cvLoadRequest,cvVantovan,cvInventoryReconfirmation,cvCoupon;
    TextView tvActivityTitle;
    ImageView ivBack;
    RelativeLayout rl_title,rlBack;
    View albView;
    public ProgressBar progressBar;

    Animation fadeInAnimation;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try{
        setContentView(R.layout.activity_asset_inventory);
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

        tvActivityTitle.setText(getText(R.string.Asset_inventory));
    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        cvLoadIn = findViewById(R.id.cv_load_in_inventory);
        cvVanStock = findViewById(R.id.cv_van_to_van);
        cvLoadOut = findViewById(R.id.cv_load_out_inventory);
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
            Intent intent = new Intent(AssetInventoryActivity.this, AssetLoadInHeaderActivity.class);
            startActivity(intent);


        });

        cvLoadOut.setOnClickListener(v -> {
            cvLoadOut.startAnimation(fadeInAnimation);
            Intent intent = new Intent(AssetInventoryActivity.this, AssetLoadoutActivity.class);
            startActivity(intent);

        });
        cvVanStock.setOnClickListener(view -> {
            cvVanStock.startAnimation(fadeInAnimation);

            Intent intent = new Intent(AssetInventoryActivity.this, AssetInVanActiity.class);
            startActivity(intent);
        });


    }
}