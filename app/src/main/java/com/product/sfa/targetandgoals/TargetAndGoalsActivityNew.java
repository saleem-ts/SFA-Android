package com.product.sfa.targetandgoals;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.google.android.material.tabs.TabItem;
import com.google.android.material.tabs.TabLayout;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;

public class TargetAndGoalsActivityNew extends AppCompatActivity {

    TabLayout tabLayout;
    TabItem tabItem1, tabItem2;
    ViewPager viewPager;
    ImageView iv_back;
    TextView tvActivityTitle;
    PageAdapterTarget pageAdapter;
    RelativeLayout rl_title,rlBack;
    LinearLayout li_dailymonthly;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_target_and_goals);

        tabLayout = (TabLayout) findViewById(R.id.tablayout1);
        tabItem1 = (TabItem) findViewById(R.id.tab1);
        tabItem2 = (TabItem) findViewById(R.id.tab2);
        viewPager = (ViewPager) findViewById(R.id.vpager);
        iv_back = findViewById(R.id.iv_back);
        tvActivityTitle = findViewById(R.id.tv_activity_title);
        rl_title = findViewById(R.id.rl_title);
        rlBack = findViewById(R.id.rl_back);



        pageAdapter = new PageAdapterTarget(getSupportFragmentManager(), tabLayout.getTabCount());
        viewPager.setAdapter(pageAdapter);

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

        //added by Hrishi on 10Mar23 for disble toggle btn and view monthly only
        tabLayout.getTabAt(1).select();
        tabLayout.setVisibility(View.GONE);

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }
    @Override
    public void onBackPressed() {
        finish();
    }
    private void listeners(){
        rlBack.setOnClickListener(view -> {
            finish();
        });


    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.Target_Goals));
    }


}