package com.product.sfa.KPIs.SpecialPricing;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;

import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.sqlite.adapter.master.CusSpecialPriceHeaderTableAdapter;


import java.util.ArrayList;

public class KPISpecialPricingActivity extends AppCompatActivity {
    View intentView;
    ProgressBar progressBar;
    TextView tvTitle;
    RelativeLayout rlBack;
    RecyclerView rvSpPricing;
    EditText etSearch;
    ImageView ivClear;

    private ArrayList<KPISpecialPricingDataModel> spList = new ArrayList<>();
    private KPISpecialPricingAdapter specialPricingAdapter;

    String[] SpclPricing = {"Special pricing 01", "Special pricing 02", "Special pricing 03", "Special pricing 04"};
    String[] FromDate = {"21 Feb 2021", "21 Feb 2021", "21 Feb 2021", "21 Feb 2021"};
    String[] ToDate = {"24 Feb 2021", "24 Feb 2021", "24 Feb 2021", "24 Feb 2021"};
    String[] PriceCode = {"PR10021", "PR10021", "PR10021", "PR10021"};

    String SpCode,SpName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CusSpecialPriceHeaderTableAdapter.init(this);
        setContentView(R.layout.activity_k_p_i_special_pricing);
        cast();
        initItemsRecyclerView();
        getSpecialPricingList();
        initValuesToViews();
        listener();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }

    }

    private void cast() {
        progressBar = new ProgressBar(this);
        intentView = findViewById(R.id.abl_spcl_pricing);
        tvTitle = intentView.findViewById(R.id.tv_activity_title);
        rlBack = intentView.findViewById(R.id.rl_back);
        etSearch = findViewById(R.id.et_search_loadin_details);
        ivClear = findViewById(R.id.iv_clear_loadin_details);

    }

    private void initItemsRecyclerView() {
        rvSpPricing = findViewById(R.id.rv_items_spcl_pricing);
        setCustomerLayoutManager();
        specialPricingAdapter = new KPISpecialPricingAdapter(this, spList);
        rvSpPricing.setAdapter(specialPricingAdapter);
    }

    private void setCustomerLayoutManager() {
        rvSpPricing.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void listener() {
        rlBack.setOnClickListener(v ->
                finish()
        );
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                    specialPricingAdapter.updateList(filter(editable.toString().toLowerCase()));
                } else {
                    specialPricingAdapter.updateList(spList);
                    ivClear.setVisibility(View.INVISIBLE);

                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });

    }

    private void getSpecialPricingList() {
        clearData();
        ArrayList<KPISpecialPricingDataModel> spPricingList = new ArrayList<>();
        spPricingList.addAll(CusSpecialPriceHeaderTableAdapter.GetAllSpecialPricing());
        for (int i = 0; i < spPricingList.size(); i++) {
            KPISpecialPricingDataModel model = new KPISpecialPricingDataModel();
            model.setSpCode(spPricingList.get(i).getSpCode());
            model.setSpName(spPricingList.get(i).getSpName());
            model.setPrh_id(spPricingList.get(i).getPrh_id());

            spList.add(model);
        }
        specialPricingAdapter.notifyDataSetChanged();

//        for (int i = 0; i < SpclPricing.length; i++) {
//            KPISpecialPricingDataModel model = new KPISpecialPricingDataModel();
//            model.setSpName(SpclPricing[i]);
//            model.setSpCode(PriceCode[i]);
//
//            spList.add(model); //saving data into arraylist
//        }
//        specialPricingAdapter.notifyDataSetChanged(); //notify to the adapter
    }

    private void clearData() {
        spList.clear();
        specialPricingAdapter.notifyDataSetChanged();
    }

    private void initValuesToViews()
    {
        tvTitle.setText(getResources().getString(R.string.spcl_pricing));
    }
    public ArrayList<KPISpecialPricingDataModel> filter(String searchKey) {
        ArrayList<KPISpecialPricingDataModel> list = new ArrayList<>();
        for (int i = 0; i < spList.size(); i++) {
            KPISpecialPricingDataModel model = spList.get(i);
            if ( model.getSpName().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
}
