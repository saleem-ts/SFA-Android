package com.product.sfa.customer.customeroperation.salesjob;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.tabs.TabItem;
import com.google.android.material.tabs.TabLayout;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.dynamic.NewSalesJobDynamicActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;

import org.checkerframework.checker.nullness.qual.NonNull;

public class ReturnScheduleActivity extends AppCompact implements CustomAlertDialogOld.OnAlertButtonClickListeners {

    TabLayout tabLayout;
    TabItem tabItem1, tabItem2;
    ReturnViewPager viewPager;
    ImageView ivBack,ivMenu;
    TextView tvActivityTitle;
    ReturnPageAdapter pageAdapter;
    RelativeLayout rlTitle,rlBack;
    String pkeyVantovan = "0";
    String pKeyInVanToVan = "0";
    String returnNumber,isType,transactionId,payment_type,PageName,customer_id,invoiceId,invoiceDate,requestId,isPage,retType;


    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transactionId = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
            PageName = getIntent().getStringExtra("PageName");
            retType = getIntent().getStringExtra("retType");





        } else {
            throw new RuntimeException(getResources().getString(R.string.No_intentFlag_intent));
        }

    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent(ReturnScheduleActivity.this, NewSalesJobDynamicActivity.class);
        intent.putExtra("customer_id",customer_id );
        intent.putExtra("transaction_id", transactionId);
        intent.putExtra("payment_type", payment_type);
        intent.putExtra("isPage","BR");
        intent.putExtra("pKey","");
        intent.putExtra("salID","");
        intent.putExtra("headIdRecent","");
        startActivity(intent);
        finish();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_retun_sheduled);
        try {
            getIntentValues();
            tabLayout = (TabLayout) findViewById(R.id.tablayout1);
            tabItem1 = (TabItem) findViewById(R.id.tab1);
            tabItem2 = (TabItem) findViewById(R.id.tab2);
            viewPager = (ReturnViewPager) findViewById(R.id.vpager);
            ivBack = findViewById(R.id.iv_back);
            rlBack = findViewById(R.id.rl_back);
            tvActivityTitle = findViewById(R.id.tv_activity_title);
            rlTitle = findViewById(R.id.rl_title);
            ivMenu = findViewById(R.id.iv_menu);

            pageAdapter = new ReturnPageAdapter(getSupportFragmentManager(), tabLayout.getTabCount(), customer_id, transactionId, retType, payment_type, PageName);
            viewPager.setAdapter(pageAdapter);
            viewPager.setSwipeable(false);

            tabLayout.setOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
                @Override
                public void onTabSelected(TabLayout.Tab tab) {
                    viewPager.setCurrentItem(tab.getPosition());

                    if (tab.getPosition() == 0 || tab.getPosition() == 1)
                        pageAdapter.notifyDataSetChanged();
                }

                @Override
                public void onTabUnselected(TabLayout.Tab tab) {

                }

                @Override
                public void onTabReselected(TabLayout.Tab tab) {

                }

            });

            viewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));
            //listen for scroll or page change
            listeners();
            initValuesToViews();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    protected void onResume() {
        super.onResume();

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    private void initValuesToViews() {

        tvActivityTitle.setText(getResources().getString(R.string.Return));
        ivMenu.setVisibility(View.INVISIBLE);

    }

    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                Intent intent = new Intent(ReturnScheduleActivity.this, NewSalesJobDynamicActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transactionId);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("isPage", "BR");
                intent.putExtra("pKey", "");
                intent.putExtra("salID", "");
                intent.putExtra("headIdRecent", "");
                startActivity(intent);
                finish();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void disableTab(int tabNumber)
    {
        ViewGroup vg = (ViewGroup) tabLayout.getChildAt(0);
        ViewGroup vgTab = (ViewGroup) vg.getChildAt(tabNumber);
        vgTab.setAlpha(0.3f);
        vgTab.setEnabled(false);

    }
    private void enableTab(int tabNumber)
    {
        ViewGroup vg = (ViewGroup) tabLayout.getChildAt(0);
        ViewGroup vgTab = (ViewGroup) vg.getChildAt(tabNumber);
        vgTab.setAlpha(1f);
        vgTab.setEnabled(true);
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transactionId= savedInstanceState.getString("transaction_id");
        payment_type = savedInstanceState.getString("payment_type");
        PageName = savedInstanceState.getString("PageName");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transactionId", transactionId);
        outState.putString("payment_type", payment_type);
        outState.putString("PageName", PageName);

    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}