package com.product.sfa.KPIs.PromotionNormal.PromotionCustomer;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.model.PromoRangeDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerActivity extends AppCompact {
    ImageView ivBack,ivClear,ivSearch;
    View albView;
    RecyclerView rvCustomer;
    RelativeLayout rl_title, rlBack;
    TextView tvActivityTitle, tvNoData,tvRangeCOunt;
    //CustomerDetail
    TextView tvPromtionId, tvPromotionDesc, tvPromotionDate;
    CardView PromotionList;
    RelativeLayout rlDetails;
    Button customer_promotion;
    EditText etSearch;

    LanguageManager languageManager;
    private ArrayList<PromoRangeDataModel> rangeList = new ArrayList<>();
    private ArrayList<PromoRangeDataModel> PromoRangeList = new ArrayList<>();
    private ArrayList<PromotionListDataModel> customerList = new ArrayList<>();

    String  prm_id,prm_desc,prm_prt_id,prm_Number,prm_arabic_name,prmPrtId;
    private CustomerAdapter customerAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        PromotionTableAdapter.init(this);
        PromoRangeTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer);
        getIntentValues();
        cast();
        initCustomerRecyclerView();
        getcustomerdata();
        listeners();
        initValuesToViews();

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("prm_id")) {
            prm_id = getIntent().getStringExtra("prm_id");
            prm_desc = getIntent().getStringExtra("prm_desc");
            prm_Number = getIntent().getStringExtra("prm_Number");
//            prm_start_date = getIntent().getStringExtra("prm_start_date");
//            prm_end_date = getIntent().getStringExtra("prm_end_date");
            prm_prt_id = getIntent().getStringExtra("prm_prt_id");
            prm_arabic_name = getIntent().getStringExtra("prm_arabic_name");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        prm_id = savedInstanceState.getString("prm_id");
        prm_desc = savedInstanceState.getString("prm_desc");
        prm_Number = savedInstanceState.getString("prm_Number");
//        prm_start_date = savedInstanceState.getString("prm_start_date");
//        prm_end_date = savedInstanceState.getString("prm_end_date");
        prm_prt_id = savedInstanceState.getString("prm_prt_id");
        prm_arabic_name = savedInstanceState.getString("prm_arabic_name");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("prm_id", prm_id);
        outState.putString("prm_desc", prm_desc);
        outState.putString("prm_Number", prm_Number);
//        outState.putString("prm_start_date", prm_start_date);
//        outState.putString("prm_end_date", prm_end_date);
        outState.putString("prm_prt_id", prm_prt_id);
        outState.putString("prm_arabic_name", prm_arabic_name);


    }

    private void cast() {
        albView = findViewById(R.id.abl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);
        tvNoData = findViewById(R.id.tv_nodata_qualification_group);
        tvRangeCOunt = findViewById(R.id.tv_In_Range_items_count);
        rvCustomer = findViewById(R.id.rv_qualification_group);
        etSearch = findViewById(R.id.et_search_sales);
        ivClear = findViewById(R.id.iv_clear_sales);
        ivSearch = findViewById(R.id.iv_search_sales);


        new DismissKeyboard(this, findViewById(R.id.rl_promotion_details));
        languageManager = new LanguageManager(this);


        //CustomerDetail

        customer_promotion = findViewById(R.id.btn_customer_icon_profile);
        tvPromtionId = findViewById(R.id.tv_prm_id_promotion_list_adaptera);
        tvPromotionDesc = findViewById(R.id.tv_prm_description_promotion_list_adapter);
//        tvPromotionDate = findViewById(R.id.tv_prm_date_promotion_list_adapter);
        PromotionList = findViewById(R.id.cv_promotion_list_adapter);
        rlDetails = findViewById(R.id.rl_details_promotion_list);


    }
    private void getcustomerdata() {
        clearData();
        tvPromtionId.setText(prm_Number);
        if (languageManager.getLang().equals("en")) {
            tvPromotionDesc.setText(prm_desc);
        }
        else {
            tvPromotionDesc.setText(prm_arabic_name);
        }
//        tvStartDate.setText(prm_start_date);
//        tvEndDate.setText(prm_end_date);
        if (prm_prt_id.equals("1")) {
            //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
            customer_promotion.setBackgroundResource(R.drawable.fg);
        }
        if (prm_prt_id.equals("2")) {
            //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
            customer_promotion.setBackgroundResource(R.drawable.pl);
        }
        if (prm_prt_id.equals("3")) {
            //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
            customer_promotion.setBackgroundResource(R.drawable.al);
        }
        if (prm_prt_id.equals("4")) {
            //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
            customer_promotion.setBackgroundResource(R.drawable.pl1);
        }
        if (prm_prt_id.equals("5")) {
            //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
            customer_promotion.setBackgroundResource(R.drawable.al1);
        }
        if (prm_prt_id.equals("6")) {
            //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
            customer_promotion.setBackgroundResource(R.drawable.plq);
        }
        if (prm_prt_id.equals("7")) {
            //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
            customer_promotion.setBackgroundResource(R.drawable.alq);
        }
//        int Type=PromotionTableAdapter.GetType(prm_id);
//        if(Type!=1)
//        {
//            cvAssignDetail.setVisibility(View.GONE);
//        }
//        else
//        {
//            cvAssignDetail.setVisibility(View.VISIBLE);
//        }
//        clearData();
//        customerList.clear();
//        customerList.addAll(PromotionTableAdapter.GetAllKPiCustomerPromotion(prm_prt_id));
//        for (int i = 0; i < customerList.size(); i++) {
//
//            String promoQual = customerList.get(i).getPromoQualID();
//            String promoAssign = customerList.get(i).getPromoAssignID();
//
//        }
        customerList.clear();
        ArrayList<PromotionListDataModel> invoiceList = new ArrayList<>();
       // invoiceList.addAll(PromotionTableAdapter.GetAllKPiCustomerPromotion(prm_prt_id)); by arya shows all customers with promotion
        invoiceList.addAll(PromotionTableAdapter.GetAllKPiCustomerPromotion(prm_Number));
        for (int i = 0; i < invoiceList.size(); i++) {
            PromotionListDataModel model = new PromotionListDataModel();
            model.setCust_ID(invoiceList.get(i).getCust_ID());
            model.setPrmStartDate(invoiceList.get(i).getPrmStartDate());
            model.setPrmEndDate(invoiceList.get(i).getPrmEndDate());
            if(languageManager.getLang().equals("en"))
                model.setCust_name(invoiceList.get(i).getCust_name());
            else
                model.setCust_name(invoiceList.get(i).getCusNameArabic());
            model.setCust_code(invoiceList.get(i).getCust_code());
            customerList.add(model);
        }
//        PromoRangeList.clear();
//        PromoRangeList.addAll(PromoRangeTableAdapter.GetRangeValue(prm_prt_id));
//        ArrayList<PromoRangeDataModel> PromoRangeArray = new ArrayList<>();
//        for (int j = 0; j < PromoRangeList.size(); j++) {
//            PromoRangeDataModel model = new PromoRangeDataModel();
//            model.setPrr_MinValue(PromoRangeList.get(j).getPrr_MinValue());
//            model.setPrr_MaxValue(PromoRangeList.get(j).getPrr_MaxValue());
//            model.setPrr_Value(PromoRangeList.get(j).getPrr_Value());
//            rangeList.add(model);
//
//        }

        customerAdapter.notifyDataSetChanged();
        tvRangeCOunt.setText(String.valueOf(customerList.size()));

        if(customerList.size()>0){
            tvNoData.setVisibility(View.GONE);
        }
        else {
            tvNoData.setVisibility(View.VISIBLE);
        }


    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.assigned_customers));
    }
    private void initCustomerRecyclerView() {
        rvCustomer.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        customerAdapter = new CustomerAdapter(this, customerList);
        rvCustomer.setAdapter(customerAdapter);
    }
    private void clearData() {
        customerList.clear();
        customerAdapter.notifyDataSetChanged();
    }
    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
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
                    customerAdapter.updateList(filter(editable.toString().toLowerCase()));
                    ivClear.setVisibility(View.VISIBLE);
                } else {
                    customerAdapter.updateList(customerList);
                    tvNoData.setVisibility(View.GONE);

                    ivClear.setVisibility(View.INVISIBLE);
                }

            }


        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
            tvNoData.setVisibility(View.GONE);
            tvRangeCOunt.setText(String.valueOf(customerList.size()));
        });
    }

    public ArrayList<PromotionListDataModel> filter(String searchKey) {
        ArrayList<PromotionListDataModel> list = new ArrayList<>();
        for (int i = 0; i < customerList.size(); i++) {
            PromotionListDataModel model = customerList.get(i);
            if (model.getCust_code().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        if (searchKey.equals("")) {
            tvNoData.setVisibility(View.GONE);

            return customerList;

        } else {
            if (list.size() > 0) {
                tvNoData.setVisibility(View.GONE);
            } else {
                tvNoData.setVisibility(View.VISIBLE);
                tvRangeCOunt.setText("0");
            }
        }
        tvRangeCOunt.setText(String.valueOf(list.size()));
        return list;
    }


}
