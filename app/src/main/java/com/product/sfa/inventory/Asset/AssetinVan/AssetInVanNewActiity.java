package com.product.sfa.inventory.Asset.AssetinVan;


import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.VanToVanTransferViewPager;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;

public class AssetInVanNewActiity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners{
    TextView tvTabReady, tvTabReturned;
    VanToVanTransferViewPager viewPager;
    ImageView ivBack,ivMenu;
    TextView tvActivityTitle;
    AssetInVanAdapter pageAdapter;
    RelativeLayout rlTitle,rlPdf,rlBack;
    String pkeyVantovan = "0";
    String pKeyInVanToVan = "0";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_asset_in_van_new);
            TransferOutHeaderTableAdapter.init(this);
            TransferInHeaderTableAdapter.init(this);
            tvTabReady = findViewById(R.id.tv_tab_ready);
            tvTabReturned = findViewById(R.id.tv_tab_returned);
            viewPager = (VanToVanTransferViewPager) findViewById(R.id.vpager);
            ivBack = findViewById(R.id.iv_back);
            rlBack = findViewById(R.id.rl_back);
            tvActivityTitle = findViewById(R.id.tv_activity_title);
            rlTitle = findViewById(R.id.rl_title);
            ivMenu = findViewById(R.id.iv_menu);
            pageAdapter = new AssetInVanAdapter(getSupportFragmentManager(), 2);
            viewPager.setAdapter(pageAdapter);
            viewPager.setSwipeable(false);
            tvTabReady.setOnClickListener(v -> selectTab(0));
            tvTabReturned.setOnClickListener(v -> selectTab(1));
            selectTab(0);
            viewPager.addOnPageChangeListener(new VanToVanTransferViewPager.OnPageChangeListener() {
                @Override
                public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {}
                @Override
                public void onPageSelected(int position) {
                    updateTabUI(position);
                }
                @Override
                public void onPageScrollStateChanged(int state) {}
            });
            //listen for scroll or page change
            listeners();
            initValuesToViews();
        } catch (Exception ex) {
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
        pkeyVantovan = TransferOutHeaderTableAdapter.getSingleCheckStatus();
        pKeyInVanToVan = TransferInHeaderTableAdapter.getSingleCheckStatus();
        if((Integer.parseInt(pkeyVantovan)) > 0) {
            disableTab(1);
            viewPager.setCurrentItem(0);
        }else{
            enableTab(1);
        }
        if((Integer.parseInt(pKeyInVanToVan)) > 0) {
            disableTab(0);
            viewPager.setCurrentItem(1);
        }else{
            enableTab(0);
        }
    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.asset_in_van));
        ivMenu.setVisibility(View.INVISIBLE);
    }
    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }
    private void selectTab(int position) {
        viewPager.setCurrentItem(position);
        updateTabUI(position);
        pageAdapter.notifyDataSetChanged();
    }
    private void updateTabUI(int position) {
        if (position == 0) {
            tvTabReady.setSelected(true);
            tvTabReturned.setSelected(false);
            tvTabReady.setTextColor(getResources().getColor(R.color.white_one));
            tvTabReady.setBackground(getDrawable(R.drawable.assetinvanbluerectangle));
            tvTabReturned.setBackground(getDrawable(R.drawable.assetinvanrectangle));
            tvTabReturned.setTextColor(getResources().getColor(R.color.grey_four));
        } else {
            tvTabReady.setSelected(false);
            tvTabReturned.setSelected(true);
            tvTabReady.setTextColor(getResources().getColor(R.color.grey_four));
            tvTabReturned.setTextColor(getResources().getColor(R.color.white_one));
           tvTabReturned.setBackground(getDrawable(R.drawable.assetinvanbluerectangle));
            tvTabReady.setBackground(getDrawable(R.drawable.assetinvanrectangle));
        }
    }
    private void disableTab(int tabNumber) {
        if (tabNumber == 0) {
            tvTabReady.setEnabled(false);
            tvTabReady.setAlpha(0.3f);
        } else {
            tvTabReturned.setEnabled(false);
            tvTabReturned.setAlpha(0.3f);
        }
    }
    private void enableTab(int tabNumber) {
        if (tabNumber == 0) {
            tvTabReady.setEnabled(true);
            tvTabReady.setAlpha(1f);
        } else {
            tvTabReturned.setEnabled(true);
            tvTabReturned.setAlpha(1f);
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
                .setListener(this)
                .isCancelable(false)
                .show();
    }
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
    }
    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
    }
}