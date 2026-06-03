package com.product.sfa.merchandisingothers.SpecialPrice;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.SpecialPricerRequestTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import java.util.ArrayList;

public class SpecialPriceItemSelectionActivity extends AppCompact implements   CustomAlertDialog.OnAlertButtonClickListeners {
    RelativeLayout rlBack;
    RecyclerView rvRequest;
    View albView;
    ImageView ivBack,ivClear;
    EditText et_search;
    CardView cv_spinner1,cv_spinner2;
    TextView tvActivityTitle,tvNoData,tvcount;

    Spinner spUom;
    private ArrayList<SpinnerDataModel> spinnerUomList;
    SpinnerAdapter spinnerUomAdapter;
    TextView count;

    String customer_id,transaction_id,fromPage,payment_mode;
    private ArrayList<SpecialPriceDataModel> itemList = new ArrayList<>();
    private SpecialPriceItemSelectionAdapter specialPriceItemSelectionAdapter;

    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;


    LanguageManager languageManager;

    CustomerDataModel cusData;
    Button btnProceed;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CustomerItemsTableAdapter.init(this);

        CategoryTableAdapter.init(this);
        BrandTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        SpecialPricerRequestTableAdapter.init(this);
        setContentView(R.layout.activity_special_price_item_selection);
        cast();
        getIntentValues();
        initValuesToViews();
        setSpinnerCash();
        initCustomerRecyclerView();
        listeners();

        setCategorySpinner();

    }
    private void setCategorySpinner() {
        categoryList = new ArrayList<>();
        ArrayList<CategoryDataModel> cateList = CategoryTableAdapter.getAllCategoryItems();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.all_category));
        categoryList.add(dataModel);
        for (int i = 0; i < cateList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(cateList.get(i).getId());
            if (languageManager.getLang().equals("en")) {
                data.setName(cateList.get(i).getName());
            } else if (languageManager.getLang().equals("ar")) {
                data.setName(cateList.get(i).getCatArabicName());
            }
            categoryList.add(data);
        }

        categoryAdapter = new SpinnerAdapter(SpecialPriceItemSelectionActivity.this, categoryList);
        categorySpinner.setAdapter(categoryAdapter);

    }

    private void setsubCatSpinner() {
        subCatList = new ArrayList<>();
        ArrayList<SubCategoryDataModel> subCateList = SubCategoryTableAdapter.getAllSubCatWithCatID(categoryList.get(categorySpinner.getSelectedItemPosition()).getId());
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.all_Subcategory));
        subCatList.add(dataModel);
        for (int i = 0; i < subCateList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(subCateList.get(i).getId());
            if (languageManager.getLang().equals("en")) {
                data.setName(subCateList.get(i).getName());
            } else if (languageManager.getLang().equals("ar")) {
                data.setName(subCateList.get(i).getSubArabicName());
            }
            subCatList.add(data);
        }

        subCatAdapter = new SpinnerAdapter(SpecialPriceItemSelectionActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }


    @Override
    public void onResume() {
        super.onResume();

        if (categoryList.get(categorySpinner.getSelectedItemPosition()).getId().equals("0"))
        getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),"0","0",et_search.getText().toString(),1,"normal");
        else
        getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),"0",et_search.getText().toString(),1,"normal");




        count.setText(String.valueOf(SpecialPricerRequestTableAdapter.getCount()));
    }


    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage= getIntent().getStringExtra("fromPage");

        } else {
            throw new RuntimeException("No customerId has been send via intent");
        }
    }

    private void getProductData(String catId , String subCatId, String brand,String prdName,int count,String type) {
        itemList.clear();
       // item_list.clear();
        if (subCatId.equals("")) {
            subCatId = "0";
        }
        if (catId.equals("")) {
            catId = "0";
        }
        if (brand.equals("")) {
            brand = "0";
        }
        String query = "";
        if (!prdName.equals("")) {
            query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
        }
        if (!catId.equals("0")) {
            query = query + " and rt.prd_cat_id = " + catId;
        }
        if (Integer.parseInt(subCatId) > 0) {
            query = query + " and rt.prd_sct_id = " + subCatId;
        }
        if (Integer.parseInt(brand) > 0) {
            query = query + " and rt.prd_brd_id = " + brand;
        }
        int totcount = 0, Selectedcount = 0;
        // product_list.addAll(RouteItemsTableAdapter.getAllCustomerProducts3(customer_id,transaction_id));
        itemList.addAll(RouteItemsTableAdapter.getAllCustomerProductsIADbFilterForSpPrice(customer_id, transaction_id, query, 1));
        tvcount.setText(String.valueOf(itemList.size()));
        specialPriceItemSelectionAdapter.notifyDataSetChanged();


    }


    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        spUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                SpinnerDataModel selectedItem = (SpinnerDataModel) parent.getItemAtPosition(position);
                if (selectedItem != null) {
                    payment_mode = selectedItem.getName();
                }
                if (specialPriceItemSelectionAdapter != null) {
                    specialPriceItemSelectionAdapter.setPaymentMode(payment_mode); // Create this method in Adapter
                    specialPriceItemSelectionAdapter.notifyDataSetChanged(); // Refresh UI
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                setsubCatSpinner();
                getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),"0",et_search.getText().toString(),1,"normal");
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),"0",et_search.getText().toString(),1,"normal");

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });


        et_search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                if (s.toString().equals("")) {
                    ivClear.setVisibility(View.GONE);

                } else {
                    ivClear.setVisibility(View.VISIBLE);
                    getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),"0",et_search.getText().toString(),1,"normal");

                }
                //  adapter.updateList(search(s.toString().toLowerCase()));
            }
        });

        ivClear.setOnClickListener(view -> {
            et_search.setText("");
            et_search.clearFocus();
            getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),"0",et_search.getText().toString(),1,"normal");

        });
        btnProceed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (SpecialPricerRequestTableAdapter.getCount()==0){
                    showAlertDialog("", getResources().getString(R.string.You_have_not_added_a_single_Item), getResources().getString(R.string.Ok), "", "");

                }else{
                Intent intent = new Intent(SpecialPriceItemSelectionActivity.this, SpecialPriceSummaryActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", fromPage);
                startActivity(intent);
                    finish();
                }

            }
        });


    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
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

    private void initCustomerRecyclerView() {
        rvRequest = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        specialPriceItemSelectionAdapter = new SpecialPriceItemSelectionAdapter(this, itemList,customer_id,payment_mode,transaction_id);
        rvRequest.setAdapter(specialPriceItemSelectionAdapter);
    }
    private void setCustomerLayoutManager() {
        rvRequest.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(String.format((String) getText(R.string.spcl_price_request_select)));

    }

    private void cast() {
        albView = findViewById(R.id.abl_add_item_pricing);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
//        cv_spinner1 = findViewById(R.id.cv_spinner1);
//        cv_spinner2 = findViewById(R.id.cv_spinner2);

        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        ivClear = findViewById(R.id.iv_clear);
        et_search = findViewById(R.id.et_search);
        tvcount = findViewById(R.id.tv_open_request_count);
        count = findViewById(R.id.tv_bal_van_qty_pcs);
        btnProceed = findViewById(R.id.btnProceed);

        spUom = findViewById(R.id.sp_uom);
        spinnerUomList = new ArrayList<>();
        languageManager = new LanguageManager(this);
    }

    private void setSpinnerCash() {
        String HC = "",POS = "",OP = "",Credit = "";
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        if(cusData.getRcs_CusType().equals("CR")){
            Credit = getResources().getString(R.string.Credit);
            if(cusData.getCashPayEnable().equals("Y")) {
                if(cusData.getPaymentModes().contains("HC")){
                    HC =  getResources().getString(R.string.Hard_Cash);
                }
                if(cusData.getPaymentModes().contains("OP")){
                    OP =  getResources().getString(R.string.online_payment);
                }
                if(cusData.getPaymentModes().contains("POS")){
                    POS =  getResources().getString(R.string.POS);
                }
            }

        }
        else if(cusData.getRcs_CusType().equals("CS")){
            if(cusData.getPaymentModes().contains("HC")){
                HC =  getResources().getString(R.string.Hard_Cash);
            }
            if(cusData.getPaymentModes().contains("OP")){
                OP =  getResources().getString(R.string.online_payment);
            }
            if(cusData.getPaymentModes().contains("POS")){
                POS =  getResources().getString(R.string.POS);
            }
        }
        else if(cusData.getRcs_CusType().equals("TC")){
            if(cusData.getPaymentModes().contains("HC")){
                HC =  getResources().getString(R.string.Hard_Cash);
            }
            if(cusData.getPaymentModes().contains("OP")){
                OP =  getResources().getString(R.string.online_payment);
            }
            if(cusData.getPaymentModes().contains("POS")){
                POS =  getResources().getString(R.string.POS);
            }
            Credit = getResources().getString(R.string.Credit);
        }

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
        spinnerUomAdapter = new SpinnerAdapter(SpecialPriceItemSelectionActivity.this, spinnerUomList);
        spUom.setAdapter(spinnerUomAdapter);
        if (!spinnerUomList.isEmpty()) {
            spUom.setSelection(0);
            payment_mode = spinnerUomList.get(0).getName(); // Set initial payment mode
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}