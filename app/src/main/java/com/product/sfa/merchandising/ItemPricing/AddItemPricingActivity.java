package com.product.sfa.merchandising.ItemPricing;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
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
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.ProductUomTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;
import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AddItemPricingActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, ItemPricingListener {

    private ArrayList<ProductPriceModel> item_list;
    private ItemListingAdapter adapter;
    private RecyclerView rv_items;
    TextView tvActivityTitle,tvNodata;
    ImageView ivBack, iv_filter;
    String customerID, transaction_id, fromPage;
    EditText etSearch;
    RelativeLayout relClearSearch,rlTitle,rlBack;
    ProgressBar progressBar;
    LanguageManager languageManager;

    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;

    CardView cv_done;
    private static Handler handler;
    /// For Filter content begins here

    ImageView  ivFilterStatus;
    Spinner spBrand;
    ArrayList<SpinnerDataModel> spinnerBrandList;
    SpinnerAdapter spinnerBrandAdapter;
    Boolean oneTime = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_add_item_pricing);

            getIntentValues();
            cast();
            listeners();
            initView();
            initRecyclerView();
            setSpinner();
            setCategorySpinner();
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
            View albView = findViewById(R.id.abl_add_item_pricing);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rlTitle = albView.findViewById(R.id.rl_title);
            relClearSearch = findViewById(R.id.rel_clear_search_item_list);
            rv_items = findViewById(R.id.rv_items);
            item_list = new ArrayList<>();
            progressBar = new ProgressBar(this);
            cv_done = findViewById(R.id.cv_btn_done_add_item);
            etSearch = findViewById(R.id.et_search);
            iv_filter = findViewById(R.id.iv_filter);
            spBrand = findViewById(R.id.sp_additem_brand);
            tvNodata = findViewById(R.id.tv_nodata_item_pricing);
            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);
            CustomerItemsTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            BrandTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            ProductUomTableAdapter.init(this);
            FilterTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            languageManager = new LanguageManager(this);
            //filter
            ivFilterStatus = findViewById(R.id.iv_filter_status_dcd);
            handler = new Handler();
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

            categoryAdapter = new SpinnerAdapter(AddItemPricingActivity.this, categoryList);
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

            subCatAdapter = new SpinnerAdapter(AddItemPricingActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }



    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler = null;
    }

    @Override
    protected void onPause() {
        super.onPause();
        handler.removeCallbacksAndMessages(null);
    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
//        progressBar.setCancelable(false);
//        progressBar.show();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
//                if(!oneTime){
//                adapter.notifyDataSetChanged();
//                    filteredData();
//                    oneTime = true;
//                }
                }
            }, 1);
            loadItemMasterData("", "", "", "");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void initView() {
        try {
            tvActivityTitle.setText(R.string.select_item);

            if (etSearch.getText().toString().length() > 0) {
                relClearSearch.setVisibility(View.VISIBLE);
            } else {
                relClearSearch.setVisibility(View.GONE);
            }
            ivFilterStatus.setVisibility(View.GONE);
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
//        ivBack.setOnClickListener(v ->
//                onBackPressed());
            rlBack.setOnClickListener(v -> {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
            });
            cv_done.setOnClickListener(v -> {
                FilterTableAdapter.clearAllFiltersForPage("ItemPrice");
                finish();
            });

            //    tvActivityTitle.setOnClickListener(v -> onBackPressed());

            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    if (etSearch.getText().length() > 0) {
                        relClearSearch.setVisibility(View.VISIBLE);

                    } else {
                        relClearSearch.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable s) {
//                if (s.toString().equals("")) {
//                    relClearSearch.setVisibility(View.GONE);
//
//                } else {
//                    relClearSearch.setVisibility(View.VISIBLE);
//                }
//                adapter.updateList(search(s.toString().toLowerCase()));
                    if (etSearch.getText().length() > 0) {
                        relClearSearch.setVisibility(View.VISIBLE);
                        loadItemMasterData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(), etSearch.getText().toString());


                    } else {
                        relClearSearch.setVisibility(View.INVISIBLE);
                        rv_items.scrollToPosition(0);

                        loadItemMasterData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(), etSearch.getText().toString());


                    }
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
            });


            //filter
            iv_filter.setOnClickListener(v -> {
                //dl_filter.openDrawer(GravityCompat.END);
                Intent intent = new Intent(this, FilterActivity.class);
                intent.putExtra("fromPage", "ItemPrice");
                intent.putExtra("customer_id", customerID);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);

            });
            spBrand.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                filteredData();
                    loadItemMasterData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(), etSearch.getText().toString());

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    setsubCatSpinner();
                    loadItemMasterData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(), etSearch.getText().toString());


                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    loadItemMasterData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(), etSearch.getText().toString());


                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void setSpinner() {
        try {
            spinnerBrandList = new ArrayList<>();
            SpinnerDataModel model1 = new SpinnerDataModel();
            model1.setName(getString(R.string.Select_Brand));
            model1.setId("0");
            spinnerBrandList.add(model1);

            ArrayList<BrandDataModel> brandList = new ArrayList<>(BrandTableAdapter.getAllBrandsWithCompitetor());
            for (int i = 0; i < brandList.size(); i++) {
                SpinnerDataModel model2 = new SpinnerDataModel();
                if (languageManager.getLang().equals("en")) {
                    model2.setName(brandList.get(i).getBrd_name());
                } else {
                    model2.setName(brandList.get(i).getBrd_name_arabic());
                }

                // model2.setName(brandList.get(i).getBrd_name());
                //model2.setName(brandList.get(i).getBrd_name_arabic());
                model2.setId(brandList.get(i).getBrd_id());
                spinnerBrandList.add(model2);
            }
            spinnerBrandAdapter = new SpinnerAdapter(AddItemPricingActivity.this, spinnerBrandList);
            spBrand.setAdapter(spinnerBrandAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void loadItemMasterData(String catId, String subCatId,String brdIdId,String prdName) {
        try {
            item_list.clear();

            if (brdIdId.equals("")) {
                brdIdId = "0";
            }
            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }
            String query = "c.cus_id in (" + customerID + ")";
            if (!prdName.equals("")) {
                query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
            }
            if (!catId.equals("0")) {
                query = query + " and rt.prd_cat_id = " + catId;
            }
            if (Integer.parseInt(subCatId) > 0) {
                query = query + " and rt.prd_sct_id = " + subCatId;
            }

            if (Integer.parseInt(brdIdId) > 0) {

                query = query + " and rt.prd_brd_id = " + brdIdId;

            }

//        ArrayList<CustomerItemDataModel> list = RouteItemsTableAdapter.getAllCustomerProductsItemPrice(customerID);
            ArrayList<CustomerItemDataModel> list = RouteItemsTableAdapter.getAllCustomerProductsItemPriceForDbFilteration(customerID, query);
            for (int i = 0; i < list.size(); i++) {
                ProductPriceModel data = new ProductPriceModel();
                data.setBrandID(list.get(i).getBrdId());
                data.setCatID(list.get(i).getCatID());
                data.setSubCatId(list.get(i).getSubCatID());
                if (languageManager.getLang().equals("en")) {
                    data.setProductName(list.get(i).getItm_name());
                    data.setBrand(list.get(i).getBrdName());
                    data.setCategory(list.get(i).getCatName());
                    data.setSubCategory(list.get(i).getSubCatName());

                } else {
                    data.setProductName(list.get(i).getItm_name_arabic());
                    data.setBrand(list.get(i).getBrdNameArabic());
                    data.setCategory(list.get(i).getCatNameArabic());
                    data.setSubCategory(list.get(i).getSubCatNameArabic());
                }

//            data.setProductName(list.get(i).getPrdName());
//            data.setProductNameArabic(list.get(i).getPrdName_Arabic());
                data.setPrdID(list.get(i).getPrd_id());
                data.setCode(list.get(i).getPrd_code());
                data.setCustomerID(customerID);
                data.setTransactionID(transaction_id);

                data.setCatID(list.get(i).getCatID());
                data.setSubCatId(list.get(i).getSubCatID());
                data.setBrandID(list.get(i).getBrdId());
                data.setSellPrice(list.get(i).getCasePrice());


                item_list.add(data);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            adapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void initRecyclerView() {
        try {
            item_list.clear();
            LinearLayoutManager layoutManager = new LinearLayoutManager(this,
                    LinearLayoutManager.VERTICAL, false);
            rv_items.setLayoutManager(layoutManager);
            adapter = new ItemListingAdapter(this, item_list, Variables.ITEM_PRICE_ADD_ITEM_LIST_VIEW_TYPE, fromPage);
            rv_items.setAdapter(adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onBackPressed() {
        showAlertDialog(getResources().getString(R.string.alert),  getResources().getString(R.string.Do_you_want_to_Exit),  getResources().getString(R.string.yes),  getResources().getString(R.string.no), "back");
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("back")) {
                FilterTableAdapter.clearAllFiltersForPage("ItemPrice");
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

    public ArrayList<ProductPriceModel> search(String searchKey) {
        ArrayList<ProductPriceModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            ProductPriceModel model = item_list.get(i);
            if (model.getProductName().toLowerCase().contains(searchKey)) {
                list.add(model);
            }

        }
        if (searchKey.equals("")) {
            return item_list;
        } else {
            return list;
        }
    }

    @Override
    public void reloadData() {
        adapter.notifyDataSetChanged();
    }

private void filteredData() {

    if (!spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId().equals("0") || FilterTableAdapter.getAllFiltersForPage("ItemPrice", getString(R.string.flt_type_cat)).size() > 0 ||
            FilterTableAdapter.getAllFiltersForPage("ItemPrice", getString(R.string.flt_type_subcat)).size() > 0) {
        ArrayList<ProductPriceModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            ProductPriceModel model = item_list.get(i);
            if (spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId().equals(model.getBrandID()) || isCategoryExists(model.getCatID()) || isSubCategoryExists(model.getSubCatId())) {
                list.add(model);
            }
        }
        adapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (list.size() == 0) {
            tvNodata.setVisibility(View.VISIBLE);
        } else {
            tvNodata.setVisibility(View.GONE);
        }
        if (FilterTableAdapter.getAllFiltersForPage("ItemPrice", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("ItemPrice", getString(R.string.flt_type_subcat)).size() > 0) {
            ivFilterStatus.setVisibility(View.VISIBLE);
        }
    } else {
//        loadItemMasterData();
        adapter.updateList(item_list);
        if (item_list.size() == 0) {
            tvNodata.setVisibility(View.VISIBLE);
        } else {
            tvNodata.setVisibility(View.GONE);
        }
        ivFilterStatus.setVisibility(View.INVISIBLE);


    }

}

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("ItemPrice", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("ItemPrice", getString(R.string.flt_type_subcat));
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
