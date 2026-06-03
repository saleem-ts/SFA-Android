package com.product.sfa.KPIs.SpecialPricing.SpecialPricingDetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.KPIs.SpecialPricing.SpecialPricingCustomerList.SpclPricingCustomerListActivity;
import com.product.sfa.R;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.CusSpecialPriceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class KPISpPricingDetailActivity extends AppCompatActivity {
    View intentView;
    ProgressBar progressBar;
    TextView tvTitle,tvNodata,tvSpclPricing,tvPricingCode;
    RelativeLayout rlBack,rlCustomer;
    RecyclerView rvSpPricing;
    EditText etSearch;
    ImageView ivClear;

    private ArrayList<KPISpPricingDetailDataModel> spList = new ArrayList<>();
    private KPISpPricingDetailAdapter specialPricingAdapter;

    LanguageManager languageManager;

    String[] ItemCode = {"40047977", "40047977", "40047977", "40047977"};
    String[] Item = {"Divella Farfalle Farfalle Pasta 500g Offer Pack", "Natia Natural Mineral Water 12x750ml Expo",
            "Teko Royaltea 6x32g", "Loacker The Best Eid Mubarak 9x400g"};
    String[] hUom = {"Cs", "Cs", "Kg", "Cs"};
    String[] lUom = {"Cs", "Cs", "Cs", "Cs"};
    String[] hStdPrice = {"12.00", "2", "1.250", "3"};
    String[] lStdPrice = {"1", "12.00", "18.00", "1"};
    String[] hSpclPrice = {"1", "2.250", "12.00", "3"};
    String[] lSpclPrice = {"18.00", "12.00", "1", "1"};
    String[] hRetPrice = {"1", "1", "12.00", "1"};
    String[] lRetPrice = {"12.00", "1", "1", "1"};

    String specialpricing,pricingcode,prh_id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_k_p_i_sp_pricing_detail);
        CusSpecialPriceDetailTableAdapter.init(this);
        getIntentValues();
        cast();
        initItemsRecyclerView();
        listener();
        getItemList();
        initValuesToViews();

    }

    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.spcl_pricing));
        tvSpclPricing.setText(specialpricing);
        tvPricingCode.setText(pricingcode);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("prh_id")) {
            specialpricing = getIntent().getStringExtra("specialpricing");
            pricingcode = getIntent().getStringExtra("pricingcode");
            prh_id = getIntent().getStringExtra("prh_id");
        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        specialpricing = getIntent().getStringExtra("specialpricing");
        pricingcode = getIntent().getStringExtra("pricingcode");
        prh_id = getIntent().getStringExtra("prh_id");

    }
    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        specialpricing = getIntent().getStringExtra("specialpricing");
        pricingcode = getIntent().getStringExtra("pricingcode");
        prh_id = getIntent().getStringExtra("prh_id");

    }

    private void getItemList() {
        spList.clear();
        ArrayList<KPISpPricingDetailDataModel> spPricingList = new ArrayList<>();
        spPricingList.addAll(CusSpecialPriceDetailTableAdapter.GetSpecialPricingItems(prh_id));
        for (int i = 0; i < spPricingList.size(); i++) {
            KPISpPricingDetailDataModel model = new KPISpPricingDetailDataModel();
            model.setItemCode(spPricingList.get(i).getItemCode());
            if(languageManager.getLang().equals("en"))
                model.setItemName(spPricingList.get(i).getItemName());
            else
                model.setItemName(RouteItemsTableAdapter.getSingleArabicItemNameUsingCode(spPricingList.get(i).getItemCode()));
            model.setHUOM(spPricingList.get(i).getHUOM());
            model.setHstdPrice(spPricingList.get(i).getHstdPrice());
            model.setHSpclPrice(spPricingList.get(i).getHSpclPrice());
            model.setHRetPrice(spPricingList.get(i).getHRetPrice());

            spList.add(model);
        }
        specialPricingAdapter.notifyDataSetChanged();


//        for(int i=0;i< ItemCode.length;i++)
//        {
//            KPISpPricingDetailDataModel model = new KPISpPricingDetailDataModel();
//            model.setItemCode(ItemCode[i]);
//            model.setItemName(Item[i]);
//            model.setHUOM(hUom[i]);
//            model.setLUOM(lUom[i]);
//            model.setHstdPrice(hStdPrice[i]);
//            model.setLstdPrice(lStdPrice[i]);
//            model.setHSpclPrice(hSpclPrice[i]);
//            model.setLSpclPrice(lSpclPrice[i]);
//            model.setHRetPrice(hRetPrice[i]);
//            model.setLRetPrice(lRetPrice[i]);
//
//            spList.add(model); //saving data into arraylist
//        }
//        specialPricingAdapter.notifyDataSetChanged(); //notify to the adapter
    }

    private void listener() {
        rlBack.setOnClickListener(v ->
                finish()
        );
        rlCustomer.setOnClickListener(view -> {
            Intent intent = new Intent(this, SpclPricingCustomerListActivity.class);
//            intent.putExtra("prh_id",prh_id);
            intent.putExtra("specialpricing",specialpricing);
            intent.putExtra("pricingcode",pricingcode);
            intent.putExtra("prh_id",prh_id);
            startActivity(intent);
        });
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

    private void initItemsRecyclerView() {
        rvSpPricing = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        specialPricingAdapter = new KPISpPricingDetailAdapter( this, spList);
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

    private void cast() {
        progressBar = new ProgressBar(this);
        intentView = findViewById(R.id.abl_special_pricing_activity);
        tvTitle = intentView.findViewById(R.id.tv_activity_title);
        rlBack = intentView.findViewById(R.id.rl_back);
        rlCustomer = findViewById(R.id.rl_Customer_details);
        tvNodata = findViewById(R.id.tv_nodata);
        tvSpclPricing = findViewById(R.id.tv_special_pricing);
        tvPricingCode = findViewById(R.id.tv_price_code);

//        iv_menu = intentView.findViewById(R.id.iv_menu);
        etSearch = findViewById(R.id.et_search_special_pricing_activity);
        ivClear = findViewById(R.id.iv_clear_special_pricing_activity);
        // tvCount=findViewById(R.id.tv_completed_count);
//        tvFromDate = findViewById(R.id.tv_from_date);
//        tvToDate = findViewById(R.id.tv_to_date);
        languageManager = new LanguageManager(this);
    }
    public ArrayList<KPISpPricingDetailDataModel> filter(String searchKey) {
        ArrayList<KPISpPricingDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < spList.size(); i++) {
            KPISpPricingDetailDataModel spPricingList = spList.get(i);
            if ( spPricingList.getItemName().toLowerCase().contains(searchKey) || spPricingList.getItemCode().toLowerCase().contains(searchKey)) {
                list.add(spPricingList);
            }
        }
        return list;
    }
}