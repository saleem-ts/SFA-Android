package com.product.sfa.inventory.Asset;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.ConstantsNew.GetAssetLoadOutStatusTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetAssetTodaysActivityCountTag;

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
import androidx.cardview.widget.CardView;

import com.product.sfa.R;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLoadoutActivity;
import com.product.sfa.inventory.Asset.AssetinVan.AssetInVanActiity;
import com.product.sfa.inventory.Asset.AssetinVan.AssetInVanNewActiity;
import com.product.sfa.inventory.Asset.Lonew.AssetInventoryNewActivityLoadOut;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

public class AssetInventoryNewActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners  {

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
        setContentView(R.layout.activity_asset_inventory_action);
        cast();
        listeners();
        getCountData();
        } catch (Exception ex) {

        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        initValuesToViews();
        getCountData();

    }

    private void initValuesToViews() {

        tvActivityTitle.setText(getText(R.string.Asset_inventory));
    }
    private void getCountData() {
//        try{

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + ConstantsNew.GetAssetTodaysActivityCountPHP)
                    .setTag(GetAssetTodaysActivityCountTag)
                    .setListener(this)
                    .setKeys(ConstantsNew.GetAssetTodaysActivityCountKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.UserListTag, null);
        }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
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
            Intent intent = new Intent(AssetInventoryNewActivity.this, AssetLoadInHeaderNewActivity.class);
            startActivity(intent);


        });

        cvLoadOut.setOnClickListener(v -> {
            cvLoadOut.startAnimation(fadeInAnimation);
            Intent intent = new Intent(AssetInventoryNewActivity.this, AssetInventoryNewActivityLoadOut.class);
            startActivity(intent);

        });
        cvVanStock.setOnClickListener(view -> {
            cvVanStock.startAnimation(fadeInAnimation);

            Intent intent = new Intent(AssetInventoryNewActivity.this, AssetInVanNewActiity.class);
            startActivity(intent);
        });


    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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
                .setListener(this)
                .isCancelable(false)
                .show();
    }
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (GetAssetTodaysActivityCountTag.equals(String.valueOf(tag))) {

            if (response.contains(ConstantsNew.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }



            } else {


                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                String res[][] = CustomVolleyRequest.returnResponse(
                        response,
                        ConstantsNew.GetAssetTodaysActivityCountJson,
                        Constants.JSON_ARRAY_RESULT
                );

                if (res.length > 0) {
                    for (int i = 0; i < res.length; i++) {
                        tvloadoutcount.setText(res[i][0]);
                        tvloadincount.setText(res[i][1]);
                        tvassetinvancount.setText(res[i][2]);
                    }
                }
            }}
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}