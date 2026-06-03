package com.product.sfa.lmd.kpi.Return;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.tabs.TabItem;
import com.google.android.material.tabs.TabLayout;
import com.product.sfa.KPIs.OrderDeliveryStatus.KpiOrderDeliveryStatusAdapter;
import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.VanToVanTransferViewPager;
import com.product.sfa.lmd.customer.customeroperation.Return.ReturnDataModel;
import com.product.sfa.lmd.kpi.Return.KPIReturnAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetReturnReqHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetReturnReqHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetReturnReqHeaderTag;

public class KPIReturnActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners{
    private ArrayList<ReturnDataModel> return_List = new ArrayList<>();
    ProgressBar progressBar;
    ImageView ivBack;
    TextView tvActivityTitle;
    RelativeLayout rl_title;
    View albView;
    LanguageManager languageManager;
    KPIReturnAdapter pageAdapter;
    VanToVanTransferViewPager viewPager;
    TabLayout tabLayout;
    TabItem tabItem1, tabItem2;
    String customer_id,frompage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpireturn);
        getIntentValues();
        cast();
        initValuesToViews();
        listeners();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("frompage")) {
            frompage = getIntent().getStringExtra("frompage");
            customer_id = getIntent().getStringExtra("customer_id");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
    }
    @Override
    public void onBackPressed() {
        finish();
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_back);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
//        new DismissKeyboard(this, findViewById(R.id.rl_print_activity));

        tabLayout = (TabLayout) findViewById(R.id.tablayout1);
        tabItem1 = (TabItem) findViewById(R.id.tab1);
        tabItem2 = (TabItem) findViewById(R.id.tab2);
        viewPager = (VanToVanTransferViewPager) findViewById(R.id.vpager);
        pageAdapter = new KPIReturnAdapter(getSupportFragmentManager(), tabLayout.getTabCount(),customer_id);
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


    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.Scheduled_Return));
    }

    private void listeners() {
        rl_title.setOnClickListener(view -> {
            finish();
        });
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

}