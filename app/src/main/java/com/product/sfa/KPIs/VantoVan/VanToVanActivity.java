package com.product.sfa.KPIs.VantoVan;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.google.android.material.tabs.TabItem;
import com.google.android.material.tabs.TabLayout;
import com.product.sfa.R;
import com.product.sfa.actionhistory.VanToVanTransfer.VanToVanPageAHAdapter;
import com.product.sfa.inventory.VanToVanTransfer.VanToVanTransferViewPager;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;

public class VanToVanActivity extends AppCompatActivity {
    TabLayout tabLayout;
    TabItem tabItem1, tabItem2;
    VanToVanTransferViewPager viewPager;
    ImageView ivBack,ivMenu;
    TextView tvActivityTitle;
    VanToVanAdapter pageAdapter;
    RelativeLayout rlTitle,rlPdf,rlBack;
    String pkeyVantovan = "0";
    String pKeyInVanToVan = "0";
    String isPage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_van_to_van);
        TransferOutHeaderTableAdapter.init(this);
        TransferInHeaderTableAdapter.init(this);
        tabLayout = (TabLayout) findViewById(R.id.tablayout1);
        tabItem1 = (TabItem) findViewById(R.id.tab1);
        tabItem2 = (TabItem) findViewById(R.id.tab2);
        viewPager = (VanToVanTransferViewPager) findViewById(R.id.vpager);
        ivBack = findViewById(R.id.iv_back);
        rlBack = findViewById(R.id.rl_back);
        tvActivityTitle = findViewById(R.id.tv_activity_title);
        rlTitle = findViewById(R.id.rl_title);
        ivMenu = findViewById(R.id.iv_menu);

        pageAdapter = new VanToVanAdapter(getSupportFragmentManager(), tabLayout.getTabCount());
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
    @Override
    protected void onResume() {
        super.onResume();

    }

    private void initValuesToViews() {

        tvActivityTitle.setText(getResources().getString(R.string.Van_To_Van_Transfer));
        ivMenu.setVisibility(View.INVISIBLE);

    }

    private void listeners() {

        rlBack.setOnClickListener(view -> {
            finish();
        });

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


}