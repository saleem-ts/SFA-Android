package com.product.sfa.KPIs.SpecialPricing.SpecialPricingCustomerList;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import java.util.ArrayList;

public class SpclPricingCustomerListActivity extends AppCompact {
    View intentView;
    ProgressBar progressBar;
    TextView tvTitle,tvSpclPricing,tvPricingCode,tvListCount;
    RelativeLayout rlBack;
    RecyclerView rvSpPricing;
    EditText etSearchCustomer;
    ImageView ivClear;

    CustomerDataModel cusData;
    LanguageManager languageManager;

    private ArrayList<SpclPricingCustomerListDataModel> spList = new ArrayList<>();
    private SpclPricingCustomerListAdapter specialPricingAdapter;

    String[] CusCode = {"A029004", "A029005", "A029006", "A029007"};
    String[] CusName = {"Mosciski-Connelly", "Mosciski-Connelly", "Mosciski-Connelly", "Mosciski-Connelly"};
    String[] ClassName={"supermarket","supermarket","supermarket","supermarket"};
    String[] Route={"Dubai","Dubai","Dubai","Dubai"};
    String[] FromDate = {"21 Feb 2021", "21 Feb 2021", "21 Feb 2021", "21 Feb 2021"};
    String[] ToDate = {"24 Feb 2021", "24 Feb 2021", "24 Feb 2021", "24 Feb 2021"};

    String specialpricing,pricingcode,prh_id;

    Spinner spUom;
    private ArrayList<SpinnerDataModel> spinnerUomList;
    SpinnerAdapter spinnerUomAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_spcl_pricing_customer_list);
        CustomerTableAdapter.init(this);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecyclerView();
        setSpinnerCash();
        getItemData("HC");
        listener();

    }
    private void cast() {
        progressBar = new ProgressBar(this);
        intentView=findViewById(R.id.abl_special_pricing_activity);
        tvTitle =intentView.findViewById(R.id.tv_activity_title);
        rlBack=intentView.findViewById(R.id.rl_back);
        tvSpclPricing=findViewById(R.id.tv_special_pricing);
        tvPricingCode=findViewById(R.id.tv_price_code);
        tvListCount=findViewById(R.id.tv_assigned_customers_count);
        spUom = findViewById(R.id.sp_cash_type);
        etSearchCustomer=findViewById(R.id.et_search_customer_details);
        ivClear=findViewById(R.id.iv_clear_customer_details);
        spinnerUomList = new ArrayList<>();
        languageManager=new LanguageManager(this);

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("specialpricing")) {
            specialpricing = getIntent().getStringExtra("specialpricing");
            pricingcode = getIntent().getStringExtra("pricingcode");
            prh_id = getIntent().getStringExtra("prh_id");

        }
    }
    private void initItemsRecyclerView() {
        rvSpPricing = findViewById(R.id.rv_special_pricing_customer_list);
        setCustomerLayoutManager();
        specialPricingAdapter = new SpclPricingCustomerListAdapter( this, spList);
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
        etSearchCustomer.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (etSearchCustomer.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (etSearchCustomer.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                    specialPricingAdapter.updateList(filter(editable.toString().toLowerCase()));

                } else {
                    tvListCount.setText(String.valueOf(spList.size()));
                    specialPricingAdapter.updateList(spList);
                    ivClear.setVisibility(View.INVISIBLE);

                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearchCustomer.setText("");
        });
        spUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (spinnerUomList.get(position).getName().equals(getResources().getString(R.string.hard_cash))) {
                    getItemData("HC");
                } else if (spinnerUomList.get(position).getName().equals(getResources().getString(R.string.online_payment))) {
                    getItemData("OP");
                }
                else if (spinnerUomList.get(position).getName().equals(getResources().getString(R.string.Credit))) {
                    getItemData("CR");
                }
                else if (spinnerUomList.get(position).getName().equals(getResources().getString(R.string.POS))) {
                    getItemData("POS");
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

    }
    private void setSpinnerCash() {
        String HC = "",POS = "",OP = "",Credit = "";
        HC =  getResources().getString(R.string.Hard_Cash);
        OP =  getResources().getString(R.string.online_payment);
        POS =  getResources().getString(R.string.POS);
        Credit = getResources().getString(R.string.Credit);

        String[] sections = {HC,POS,OP,Credit};
        for (int i = 0; i < sections.length; i++) {
            if(sections[i].equals("")){
                continue;
            }
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerUomList.add(model);
        }
        spinnerUomAdapter = new SpinnerAdapter(SpclPricingCustomerListActivity.this, spinnerUomList);
        spUom.setAdapter(spinnerUomAdapter);
    }

    private void getItemData(String paytype) {

        spList.clear();
        ArrayList<SpclPricingCustomerListDataModel> spPricingList = new ArrayList<>();
        spPricingList.addAll(CustomerTableAdapter.GetSpecialPricingCustomerList(prh_id,paytype));
        for (int i = 0; i < spPricingList.size(); i++) {
            SpclPricingCustomerListDataModel model = new SpclPricingCustomerListDataModel();
            model.setCusCode(spPricingList.get(i).getCusCode());
            if(languageManager.getLang().equals("en"))
                model.setCusName(spPricingList.get(i).getCusName());
            else
                model.setCusName(spPricingList.get(i).getCusNameArabic());
            model.setClassName(spPricingList.get(i).getClassName());
            model.setRoute(spPricingList.get(i).getRoute());
            model.setFromDate(spPricingList.get(i).getFromDate());
            model.setToDate(spPricingList.get(i).getToDate());

            spList.add(model);
        }
        tvListCount.setText(String.valueOf(spList.size()));
        specialPricingAdapter.notifyDataSetChanged();
//        for(int i=0;i< CusCode.length;i++)
//        {
//            SpclPricingCustomerListDataModel model = new SpclPricingCustomerListDataModel();
//            model.setCusCode(CusCode[i]);
//            model.setCusName(CusName[i]);
//            model.setName(Name[i]);
//            model.setClassName(ClassName[i]);
//            model.setRoute(Route[i]);
//            model.setFromDate(FromDate[i]);
//            model.setToDate(ToDate[i]);
//
//            spList.add(model); //saving data into arraylist
//        }
//        specialPricingAdapter.notifyDataSetChanged(); //notify to the adapter
    }

    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.spcl_pricing));
        tvSpclPricing.setText(specialpricing);
        tvPricingCode.setText(pricingcode);
    }
    public ArrayList<SpclPricingCustomerListDataModel> filter(String searchKey) {
        ArrayList<SpclPricingCustomerListDataModel> list = new ArrayList<>();
        for (int i = 0; i < spList.size(); i++) {
            SpclPricingCustomerListDataModel model = spList.get(i);
            if (model.getCusName().toLowerCase().contains(searchKey) || model.getCusCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        tvListCount.setText(String.valueOf(list.size()));
        return list;
    }
}