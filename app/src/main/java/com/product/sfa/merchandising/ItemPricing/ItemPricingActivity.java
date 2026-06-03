package com.product.sfa.merchandising.ItemPricing;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.FilterActivity;
import com.product.sfa.Models.ProductPriceModel;
import com.product.sfa.R;
import com.product.sfa.adapters.ItemListingAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.listeners.RecyclerViewClickListener;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemPricingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.ProductUomTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemPricingModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ItemPricingActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, RecyclerViewClickListener {
    private ArrayList<ProductPriceModel> item_list;
    private ItemListingAdapter adapter;
    private RecyclerView rv_items;
    TextView tvActivityTitle, tvNoRetailPrice,tvNoData;
    ImageView ivBack,ivFilterStatus,ivFilter;
    String customerID, transaction_id, fromPage;
    LinearLayout llBottomBtn;
    CardView cvBtnAddRetailPrice, cvBtnSubmit;
    Spinner spBrand;
    ArrayList<SpinnerDataModel> spinnerBrandList;
    SpinnerAdapter spinnerBrandAdapter;
    EditText etSearch;
    RelativeLayout relClearSearch,rlTitle,rlBack;
    LanguageManager languageManager;
    Animation fadeInAnimation;


    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            FilterTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            setContentView(R.layout.activity_item_pricing);
            getIntentValues();
            cast();
            listeners();
            initView();
            initRecyclerView();
            setCategorySpinner();
            //      setSpinner();
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            loadData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }



    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customerID = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customerID = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customerID);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);
    }

    private void cast() {
        try {
            View albView = findViewById(R.id.abl_survey);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rv_items = findViewById(R.id.rv_added_items);
            item_list = new ArrayList<>();
            cvBtnAddRetailPrice = findViewById(R.id.cv_btn_add_retail_price);
            cvBtnSubmit = findViewById(R.id.cv_btn_submit_retail_price);
            tvNoRetailPrice = findViewById(R.id.tv_no_retail_price);
            llBottomBtn = findViewById(R.id.ll_bottom_btn_item_pricing);
            spBrand = findViewById(R.id.sp_itempricing_brand);
            etSearch = findViewById(R.id.et_item_pricing_search);
            relClearSearch = findViewById(R.id.rel_clear_search_item_pricing);
            tvNoData = findViewById(R.id.tv_nodata_item_pricing_header);
            ivFilter = findViewById(R.id.iv_filter_item_pricing_header);
            ivFilterStatus = findViewById(R.id.iv_filter_status_item_pricing_header);
            rlTitle = findViewById(R.id.rl_title);
            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);
            languageManager = new LanguageManager(this);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);

            CustomerItemsTableAdapter.init(this);
            ItemPricingTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            BrandTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            ProductUomTableAdapter.init(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void setCategorySpinner() {
        try {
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

            categoryAdapter = new SpinnerAdapter(ItemPricingActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void setsubCatSpinner() {
        try {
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

            subCatAdapter = new SpinnerAdapter(ItemPricingActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private void listeners() {
        try {
            rlBack.setOnClickListener(v -> {
                if (fromPage.equals("customerOperation")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
                } else {
                    finish();
                }

            });
            cvBtnAddRetailPrice.setOnClickListener(v -> {
                cvBtnAddRetailPrice.startAnimation(fadeInAnimation);


                Intent intent = new Intent(this, AddItemPricingActivity.class);
                intent.putExtra("customer_id", customerID);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", fromPage);
                startActivity(intent);
            });
            cvBtnSubmit.setOnClickListener(v -> {
                cvBtnSubmit.startAnimation(fadeInAnimation);
                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_proceed), getResources().getString(R.string.yes), getResources().getString(R.string.no), "submit");
            });

            spBrand.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//               if(!spinnerBrandList.get(position).getId().equals("0")){
//                   brandFilterData();
//               }
                    spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    setsubCatSpinner();
                    spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());


                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    if (s.toString().equals("")) {
                        relClearSearch.setVisibility(View.GONE);
                        //   tvNodata.setVisibility(View.GONE);
                    } else {
                        relClearSearch.setVisibility(View.VISIBLE);
                    }
                    adapter.updateList(search(s.toString().toLowerCase()));
                }
            });
            etSearch.setOnEditorActionListener((textView, i, keyEvent) -> {
                etSearch.clearFocus();
                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.hideSoftInputFromWindow(etSearch.getWindowToken(), 0);
                return false;
            });
            relClearSearch.setOnClickListener(view -> {
                etSearch.setText("");
                etSearch.clearFocus();
//            if (product_list.size() > 0) {
//                tvNodata.setVisibility(View.GONE);
//            } else {
//                tvNodata.setVisibility(View.VISIBLE);
//            }

            });
            ivFilter.setOnClickListener(v -> {
                //dl_filter.openDrawer(GravityCompat.END);
                Intent intent = new Intent(this, FilterActivity.class);
                intent.putExtra("fromPage", "ItemPriceHeader");
                intent.putExtra("customer_id", customerID);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    void initView() {
            try{
            if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
                tvActivityTitle.setText(R.string.ah_item_pricing);
                llBottomBtn.setVisibility(View.GONE);
            } else if (fromPage.equals("kpi")) {
                tvActivityTitle.setText(getString(R.string.KPI_item_pricing));
                llBottomBtn.setVisibility(View.GONE);
            } else {
                tvActivityTitle.setText(R.string.item_pricing);
            }
            relClearSearch.setVisibility(View.GONE);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    private void setSpinner() {
//        spinnerBrandList = new ArrayList<>();
//        SpinnerDataModel model1 = new SpinnerDataModel();
//        model1.setName(getString(R.string.Select_Brand));
//        model1.setId("0");
//        spinnerBrandList.add(model1);
//
//        ArrayList<BrandDataModel> brandList = new ArrayList<>(BrandTableAdapter.getAllBrandsWithCompitetor());
//        for (int i = 0; i < brandList.size(); i++) {
//            SpinnerDataModel model2 = new SpinnerDataModel();
//            model2.setName(brandList.get(i).getBrd_name());
//            model2.setId(brandList.get(i).getBrd_id());
//            spinnerBrandList.add(model2);
//        }
//        spinnerBrandAdapter = new SpinnerAdapter(ItemPricingActivity.this, spinnerBrandList);
//        spBrand.setAdapter(spinnerBrandAdapter);
        try {
            spinnerBrandList = new ArrayList<>();
            SpinnerDataModel model1 = new SpinnerDataModel();
            model1.setName(getString(R.string.Select_Brand));
            model1.setId("0");
            spinnerBrandList.add(model1);

            for (int i = 0; i < item_list.size(); i++) {
                SpinnerDataModel model2 = new SpinnerDataModel();
                model2.setName(item_list.get(i).getBrand());
                model2.setId(item_list.get(i).getBrandID());
//            if (!isBrandExits(item_list.get(i).getBrandID())) {
//                spinnerBrandList.add(model2);
//            }
            }
            spinnerBrandAdapter = new SpinnerAdapter(ItemPricingActivity.this, spinnerBrandList);
            spBrand.setAdapter(spinnerBrandAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void loadData() {
        try {
            item_list.clear();
//        if (fromPage.equals("ahHome")) {
//            ArrayList<ItemPricingModel> list = ItemPricingTableAdapter.getAllCustomerProductsForAhHome();
//            for (int i = 0; i < list.size(); i++) {
//                ProductPriceModel data = new ProductPriceModel();
//                data.setId(String.valueOf(list.get(i).getId()));
//                data.setCustomerID(customerID);
//                data.setTransactionID(transaction_id);
//                data.setCatID(list.get(i).getCat_ID());
//                data.setSubCatId(list.get(i).getSct_ID());
//                data.setBrandID(list.get(i).getBrandID());
//                data.setCode(list.get(i).getPrd_code());
//
//                if (languageManager.getLang().equals("en")) {
//                    data.setBrand(BrandTableAdapter.getBrandNameFromID(list.get(i).getBrandID()));
//                    data.setProductName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getPrd_ID()));
//                    data.setCategory(CategoryTableAdapter.getCatNameFromID(list.get(i).getCat_ID()));
//                    data.setSubCategory(SubCategoryTableAdapter.getSubCatNameFromID(list.get(i).getSct_ID()));
//
//                } else {
//                    data.setBrand(BrandTableAdapter.getBrandNameArabicFromID(list.get(i).getBrandID()));
//                    data.setProductName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getPrd_ID()));
//
//                    data.setCategory(CategoryTableAdapter.getCatNameArabicFromID(list.get(i).getCat_ID()));
//                    data.setSubCategory(SubCategoryTableAdapter.getSubCatNameArabicFromID(list.get(i).getSct_ID()));
//
//                }
//
//                data.setBrand(BrandTableAdapter.getBrandNameFromID(list.get(i).getBrandID()));
//                data.setCategory(CategoryTableAdapter.getCatNameFromID(list.get(i).getCat_ID()));
//                data.setSubCategory(SubCategoryTableAdapter.getSubCatNameFromID(list.get(i).getSct_ID()));
//                data.setSellPrice(list.get(i).getSellPrice());
//                data.setRetailPrice(list.get(i).getRetailPrice());
//                data.setUnitOfMeasure(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getUom_ID()));
//                Log.d("unit", ProductUomTableAdapter.getUomNameFromID(list.get(i).getUom_ID()));
//                item_list.add(data);
//            }
//
//            spinnerBrandList = new ArrayList<>();
//            SpinnerDataModel model1 = new SpinnerDataModel();
//            model1.setName(getString(R.string.All_Brand));
//            model1.setId("0");
//            spinnerBrandList.add(model1);
//
//            for (int i = 0; i < item_list.size(); i++) {
//                SpinnerDataModel model2 = new SpinnerDataModel();
//                model2.setName(item_list.get(i).getBrand());
//                model2.setId(item_list.get(i).getBrandID());
//                if (!isBrandExits(item_list.get(i).getBrandID())) {
//                    spinnerBrandList.add(model2);
//                }
//            }
//            spinnerBrandAdapter = new SpinnerAdapter(ItemPricingActivity.this, spinnerBrandList);
//            spBrand.setAdapter(spinnerBrandAdapter);
//
//            if (item_list.size() == 0) {
//                tvNoRetailPrice.setVisibility(View.VISIBLE);
//            } else {
//                tvNoRetailPrice.setVisibility(View.GONE);
//            }
//            adapter.updateList(item_list);
//            //  adapter.notifyDataSetChanged();
//        }
//        else{
            ArrayList<ItemPricingModel> list = ItemPricingTableAdapter.getAllCustomerProducts(customerID,
                    transaction_id);
            for (int i = 0; i < list.size(); i++) {
                ProductPriceModel data = new ProductPriceModel();
                data.setId(String.valueOf(list.get(i).getId()));
                data.setCustomerID(customerID);
                data.setTransactionID(transaction_id);
                data.setCatID(list.get(i).getCat_ID());
                data.setSubCatId(list.get(i).getSct_ID());
                data.setBrandID(list.get(i).getBrandID());
                data.setCode(list.get(i).getPrd_code());

                if (languageManager.getLang().equals("en")) {
                    data.setBrand(BrandTableAdapter.getBrandNameFromID(list.get(i).getBrandID()));
                    data.setProductName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getPrd_ID()));
                    data.setCategory(CategoryTableAdapter.getCatNameFromID(list.get(i).getCat_ID()));
                    data.setSubCategory(SubCategoryTableAdapter.getSubCatNameFromID(list.get(i).getSct_ID()));

                } else {
                    data.setBrand(BrandTableAdapter.getBrandNameArabicFromID(list.get(i).getBrandID()));
                    data.setProductName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getPrd_ID()));
                    data.setCategory(CategoryTableAdapter.getCatNameArabicFromID(list.get(i).getCat_ID()));
                    data.setSubCategory(SubCategoryTableAdapter.getSubCatNameArabicFromID(list.get(i).getSct_ID()));

                }

                data.setSellPrice(list.get(i).getSellPrice());
                data.setRetailPrice(list.get(i).getRetailPrice());
                data.setUnitOfMeasure(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getUom_ID()));
                Log.d("unit", ProductUomTableAdapter.getUomNameFromID(list.get(i).getUom_ID()));
                item_list.add(data);
            }

            spinnerBrandList = new ArrayList<>();
            SpinnerDataModel model1 = new SpinnerDataModel();
            model1.setName(getString(R.string.All_Brand));
            model1.setId("0");
            spinnerBrandList.add(model1);

            for (int i = 0; i < item_list.size(); i++) {
                SpinnerDataModel model2 = new SpinnerDataModel();
                model2.setName(item_list.get(i).getBrand());
                model2.setId(item_list.get(i).getBrandID());
                if (!isBrandExits(item_list.get(i).getBrandID())) {
                    spinnerBrandList.add(model2);
                }
            }
            spinnerBrandAdapter = new SpinnerAdapter(ItemPricingActivity.this, spinnerBrandList);
            spBrand.setAdapter(spinnerBrandAdapter);

            if (item_list.size() == 0) {
                tvNoRetailPrice.setVisibility(View.VISIBLE);
            } else {
                tvNoRetailPrice.setVisibility(View.GONE);
            }
            adapter.updateList(item_list);
            //  adapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        }

    private void spinnerFilter(String catId, String subId,String brdId) {
        try {
            ArrayList<ProductPriceModel> list = new ArrayList<>();
            for (int i = 0; i < item_list.size(); i++) {
                ProductPriceModel model = item_list.get(i);
                if (catId.equals("0") && (subId.equals("") || subId.equals("0")) && brdId.equals("0")) {
                    list.add(model);
                } else if (!catId.equals("0") && (subId.equals("") || subId.equals("0")) && brdId.equals("0")) {
                    if (catId.equals(model.getCatID())) {
                        list.add(model);
                    }
                } else if (catId.equals("0") && (subId.equals("") || subId.equals("0")) && !brdId.equals("0")) {
                    if (brdId.equals(model.getBrandID())) {
                        list.add(model);
                    }
                } else if (!catId.equals("0") && !(subId.equals("") || subId.equals("0")) && brdId.equals("0")) {
                    if (catId.equals(model.getCatID()) && subId.equals(model.getSubCatId())) {
                        list.add(model);
                    }
                } else if (!catId.equals("0") && (subId.equals("") || subId.equals("0")) && !brdId.equals("0")) {
                    if (catId.equals(model.getCatID()) && brdId.equals(model.getBrandID())) {
                        list.add(model);
                    }
                } else if (!catId.equals("0") && !(subId.equals("") || subId.equals("0")) && !brdId.equals("0")) {
                    if (catId.equals(model.getCatID()) && subId.equals(model.getSubCatId()) && brdId.equals(model.getBrandID())) {
                        list.add(model);
                    }
                }
            }
            adapter.updateList(list);

            if (list.size() == 0) {
                tvNoRetailPrice.setVisibility(View.VISIBLE);
            } else {
                tvNoRetailPrice.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }



    private Boolean isBrandExits(String id) {

        for(int i = 0; i<spinnerBrandList.size();i++){
            if(id.equals(spinnerBrandList.get(i).getId())){
                return true;
            }
        }
        return false;
    }


    private void brandFilterData() {
         ArrayList<ProductPriceModel> filterList = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            if(item_list.get(i).getBrandID().equals(spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId())){
                filterList.add(item_list.get(i));
            }
        }

//        ArrayList<ProductPriceModel> list = new ArrayList<>();
//        for (int i = 0; i < item_list.size(); i++) {
//            ProductPriceModel model = item_list.get(i);
//            if (spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId().equals(model.getBrandID())) {
//                list.add(model);
//            }
//        }
        if (filterList.size() == 0) {
            tvNoRetailPrice.setVisibility(View.VISIBLE);
        } else {
            tvNoRetailPrice.setVisibility(View.GONE);
        }
        adapter.updateList(filterList);
    }
    private void initRecyclerView() {
        try {

            LinearLayoutManager layoutManager = new LinearLayoutManager(this,
                    LinearLayoutManager.VERTICAL, false);
            rv_items.setLayoutManager(layoutManager);
            adapter = new ItemListingAdapter(this, item_list,
                    Variables.ITEM_PRICE_LIST_VIEW_TYPE, fromPage);
            rv_items.setAdapter(adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }}

    @Override
    public void onBackPressed() {
        if(fromPage.equals("customerOperation")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
        }
        else{
            finish();
        }
    }
//    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
//        new CustomAlertDialog.Builder()
//                .with(this)
//                .setTitle(title)
//                .setDescription(description)
//                .setPositiveButtonText(postiveBtn)
//                .setNegativeButtonText(negtiveBtn)
//                .setTag(tag)
//                .setListener(this)
//                .isCancelable(true)
//                .show();
//    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("back")) {
                FilterTableAdapter.clearAllFiltersForPage("ItemPriceHeader");
                finish();
            } else if (String.valueOf(tag).equals("submit")) {
                FilterTableAdapter.clearAllFiltersForPage("ItemPriceHeader");
                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onItemRemoveClicked(int pos,String item) {
        try {

            String id = item_list.get(pos).getId();
            ItemPricingTableAdapter.removeItemPricingWithID(id);
            item_list.remove(pos);
            adapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    public ArrayList<ProductPriceModel> search(String searchkey) {
        ArrayList<ProductPriceModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            ProductPriceModel model = item_list.get(i);
            if (model.getProductName().toLowerCase().contains(searchkey)) {
                list.add(model);
            }
//            else if (model.getPrd_Name2().toLowerCase().contains(searchkey)) {
//                list.add(model);
//            }
        }
        if (searchkey.equals("")) {
            return item_list;
        } else {
//            if (list.size() > 0) {
//                tvNodata.setVisibility(View.GONE);
//            } else {
//                tvNodata.setVisibility(View.VISIBLE);
//            }
            return list;
        }
    }
    private void filteredData() {
        if (!spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId().equals("0") || FilterTableAdapter.getAllFiltersForPage("ItemPriceHeader", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("ItemPriceHeader", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<ProductPriceModel> list = new ArrayList<>();
            for (int i = 0; i < item_list.size(); i++) {
                ProductPriceModel model = item_list.get(i);
                if (spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId().equals(model.getBrandID()) || isCategoryExists(model.getCatID()) || isSubCategoryExists(model.getSubCatId())) {
                    list.add(model);
                }
            }
            adapter.updateList(list);
//            if (list.size() == 0) {
//                tvNoData.setVisibility(View.VISIBLE);
//            } else {
//                tvNoData.setVisibility(View.GONE);
//            }
            if (FilterTableAdapter.getAllFiltersForPage("ItemPriceHeader", getString(R.string.flt_type_cat)).size() > 0 ||
                    FilterTableAdapter.getAllFiltersForPage("ItemPriceHeader", getString(R.string.flt_type_subcat)).size() > 0) {
                ivFilterStatus.setVisibility(View.VISIBLE);
            }
        } else {
            loadData();
            adapter.updateList(item_list);
//            if (item_list.size() == 0) {
//                tvNoData.setVisibility(View.VISIBLE);
//            } else {
//                tvNoData.setVisibility(View.GONE);
//            }
            ivFilterStatus.setVisibility(View.INVISIBLE);


        }
    }
    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("ItemPriceHeader", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("ItemPriceHeader", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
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
}