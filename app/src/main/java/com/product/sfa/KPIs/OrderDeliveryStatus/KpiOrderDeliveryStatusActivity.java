package com.product.sfa.KPIs.OrderDeliveryStatus;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.google.android.material.tabs.TabItem;
import com.google.android.material.tabs.TabLayout;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customerprofile.securityDeposit.SecurityDepositHeaderAdapter;
import com.product.sfa.inventory.VanToVanTransfer.VanToVanTransferViewPager;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityHeaderTableAdapter;

public class KpiOrderDeliveryStatusActivity extends AppCompatActivity {
    TabLayout tabLayout;
    TabItem tabItem1, tabItem2;
    ImageView ivBack;
    TextView tvActivityTitle;
    RelativeLayout rlTitle,rlBack;
    String type;
    ProgressBar progressBar;
    KpiOrderDeliveryStatusAdapter pageAdapter;
    VanToVanTransferViewPager viewPager;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpi_order_delivery_status);
        getIntentValues();
        cast();
        initValuesToViews();
        listeners();
    }

    private void cast() {
        tabLayout = (TabLayout) findViewById(R.id.tablayout1);
        tabItem1 = (TabItem) findViewById(R.id.tab1);
        tabItem2 = (TabItem) findViewById(R.id.tab2);
        viewPager = (VanToVanTransferViewPager) findViewById(R.id.vpager);

        ivBack = findViewById(R.id.iv_back);
        rlBack = findViewById(R.id.rl_back);
        tvActivityTitle = findViewById(R.id.tv_activity_title);
        rlTitle = findViewById(R.id.rl_title);
        progressBar = new ProgressBar(this);
        pageAdapter = new KpiOrderDeliveryStatusAdapter(getSupportFragmentManager(), tabLayout.getTabCount(),type);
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
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("type")) {
            type = getIntent().getStringExtra("type");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.Order_Delivery));

    }
    private void listeners() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}