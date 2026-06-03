package com.product.sfa.merchandisingothers.brochure;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.BrochureTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrochureDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class BrochureActivity extends AppCompact {

    private ArrayList<BrochureDataModel> brochure_list = new ArrayList<>();
    private  BrochureAdapter brochureAdapters;
    RecyclerView rvBrochures;
    View ablView;
    ImageView ivBack;
    TextView tvActivityTitle,tvNoData;
    String customer_id;
    LanguageManager languageManager;
    RelativeLayout rlBack;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        BrochureTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_brochure);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        getItemData();
        action();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }


    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    private void action() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
//        tvActivityTitle.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                finish();
//            }
//        });

    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.Brochure));
    }

    private void cast() {
        ablView = findViewById(R.id.abl_brochure);
        ivBack = ablView.findViewById(R.id.iv_back);
        rlBack = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        tvNoData = findViewById(R.id.tv_nodata_brochure);
        languageManager = new LanguageManager(this);

    }

    private void getItemData() {
        brochure_list.addAll(BrochureTableAdapter.getAllBrochure(customer_id));
        brochureAdapters.notifyDataSetChanged();
        if(brochure_list.size() == 0){
            tvNoData.setVisibility(View.VISIBLE);
        }else{
            tvNoData.setVisibility(View.GONE);
        }
    }

    private void initItemsRecylerView() {
        rvBrochures= findViewById(R.id.rv_Brochures);
        setCustomerLayoutManager();
        brochureAdapters = new BrochureAdapter( this, brochure_list,customer_id);
        rvBrochures.setAdapter(brochureAdapters);
    }

    private void setCustomerLayoutManager() {
        rvBrochures.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
}