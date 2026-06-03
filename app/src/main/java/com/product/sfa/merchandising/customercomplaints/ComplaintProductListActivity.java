package com.product.sfa.merchandising.customercomplaints;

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

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.merchandising.FilterModule.FilterActivityBrand;
import com.product.sfa.merchandising.adapters.ProductListAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;

import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ComplaintProductListActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners{

    String customer_id = "0",transactionId;
    View albView;
    ImageView iv_back, iv_filter, ivFilterStatus;
    TextView tvActTitle;
    ProgressBar progressBar;
    EditText etSearch;
    RelativeLayout relClearSearch,rlBack;
    TextView tvNodata;
    RelativeLayout relBottomButton;

    private final ArrayList<CustomerItemDataModel> product_list = new ArrayList<>();
    private ProductListAdapter productAdapter;
    RecyclerView rvProductComplaints;
    private static Handler handler;
    String fromPage;
    Spinner spBrand;
    ArrayList<SpinnerDataModel> spinnerBrandList;
    SpinnerAdapter spinnerBrandAdapter;
    Boolean oneTime = true;

    LanguageManager languageManager;

    //filter
  //  DrawerLayout dl_filter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            CustomerItemsTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            BrandTableAdapter.init(this);
            FilterTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_complaint_product_list);
            getIntentValues();
            cast();
            action();
            initValue();
            setSpinner();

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
//        progressBar.setCancelable(false);
//        progressBar.show();
        //      getProductData();


        //  getProductData();
    }

    @Override
    public void onBackPressed() {
        finish();
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler = null;
        FilterTableAdapter.clearAllFiltersForPage("ProdComplaint");
    }

    @Override
    protected void onPause() {
        super.onPause();
        handler.removeCallbacksAndMessages(null);
    }

    @Override
    protected void onResume() {
        super.onResume();

//        handler.postDelayed(new Runnable() {
//            @Override
//            public void run() {
//                if(!oneTime){
//                    filteredData();
//                    oneTime = true;
//                }
//
//            }
//        }, 5);
        progressBar.setCancelable(false);
        progressBar.show();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                // loadItemMasterData();
                filteredData();
            }
        }, 1);
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transactionId = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transactionId);
        outState.putString("fromPage", fromPage);

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transactionId = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    private void cast() {
        try {

            albView = findViewById(R.id.abl_cc_prd_list);
            tvActTitle = albView.findViewById(R.id.tv_activity_title);
            iv_back = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            rvProductComplaints = findViewById(R.id.rv_cc_prd_list);
            progressBar = new ProgressBar(this);
            etSearch = findViewById(R.id.et_dcd_search);
            relClearSearch = findViewById(R.id.rel_clear_search_dcd);
            tvNodata = findViewById(R.id.tv_nodata_cc_prd_list);
            iv_filter = findViewById(R.id.iv_filter_dcd);
            ivFilterStatus = findViewById(R.id.iv_filter_status_dcd);
            spBrand = findViewById(R.id.sp_cc_brand);
            handler = new Handler();
            relBottomButton = findViewById(R.id.rel_bottom_out);

            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void action() {
        try {

            rlBack.setOnClickListener(v -> finish());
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
                        tvNodata.setVisibility(View.GONE);
                    } else {
                        relClearSearch.setVisibility(View.VISIBLE);
                    }
                    productAdapter.updateList(search(s.toString().toLowerCase()));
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
                if (product_list.size() > 0) {
                    tvNodata.setVisibility(View.GONE);
                } else {
                    tvNodata.setVisibility(View.VISIBLE);
                }

            });

            spBrand.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    filteredData();
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            iv_filter.setOnClickListener(v -> {
                //dl_filter.openDrawer(GravityCompat.END);
                Intent intent = new Intent(this, FilterActivityBrand.class);
                intent.putExtra("fromPage", "ProdComplaint");
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transactionId);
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

    private void initValue() {
        try {
            tvActTitle.setText(getResources().getString(R.string.Select_Item));
            tvNodata.setVisibility(View.GONE);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                    false);
            rvProductComplaints.setLayoutManager(linearLayoutManager);
            productAdapter = new ProductListAdapter(this, product_list, fromPage);
            rvProductComplaints.setAdapter(productAdapter);
            ivFilterStatus.setVisibility(View.GONE);
            relBottomButton.setVisibility(View.GONE);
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
        try {
            spinnerBrandList = new ArrayList<>();
            SpinnerDataModel model1 = new SpinnerDataModel();
            model1.setName(getResources().getString(R.string.Select_Brand));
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
                model2.setId(brandList.get(i).getBrd_id());
                spinnerBrandList.add(model2);
            }
            spinnerBrandAdapter = new SpinnerAdapter(ComplaintProductListActivity.this, spinnerBrandList);
            spBrand.setAdapter(spinnerBrandAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getProductData() {
        try {
            product_list.clear();
            product_list.addAll(RouteItemsTableAdapter.getAllCustomerProducts2(customer_id));
            productAdapter.notifyDataSetChanged();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            if (product_list.size() == 0) {
                tvNodata.setVisibility(View.VISIBLE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    public ArrayList<CustomerItemDataModel> search(String searchkey) {
        ArrayList<CustomerItemDataModel> list = new ArrayList<>();
        for (int i = 0; i < product_list.size(); i++) {
            CustomerItemDataModel model = product_list.get(i);
            if (model.getItm_name().toLowerCase().contains(searchkey)) {
                list.add(model);
            }
//            else if (model.getPrd_Name2().toLowerCase().contains(searchkey)) {
//                list.add(model);
//            }
        }
        if (searchkey.equals("")) {
            return product_list;
        } else {
            if (list.size() > 0) {
                tvNodata.setVisibility(View.GONE);
            } else {
                tvNodata.setVisibility(View.VISIBLE);
            }
            return list;
        }
    }


//    private String getCategoryQuery() {
//        String query = "";
//        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("ProdComplaint", getString(R.string.flt_type_cat));
//        for (int i = 0; i < filterCatData.size(); i++) {
//            //if (filterByCategoryArrayLists.get(i).getSelect()) {
//            if (query.length() == 0) {
//                query = String.format("%s%s", query, filterCatData.get(i).getFltID());
//            } else {
//                query = query + "," + filterCatData.get(i).getFltID();
//            }
//            //  }
//        }
//
//        if (query.length() == 0) {
//            return "";
//        } else {
//            return "prd_cat_ID in (" + query + ")";
//        }
//
//    }
//
//    private String getSubCategoryQuery() {
//        String query = "";
//        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("ProdComplaint", getString(R.string.flt_type_subcat));
//        for (int i = 0; i < filterSubCatData.size(); i++) {
//            //  if (filterBySubCategoryArrayLists.get(i).getSelect()) {
//            if (query.length() == 0) {
//                query = String.format("%s%s", query, filterSubCatData.get(i).getFltID());
//            } else {
//                query = query + "," + filterSubCatData.get(i).getFltID();
//            }
//            //   }
//        }
//
//        if (query.length() == 0) {
//            return "";
//        } else {
//            return "prd_sct_ID in (" + query + ")";
//        }
//
//    }
//
//    private String getBrandQuery() {
//        String query = "";
//        ArrayList<FilterDataModel> filterBrandData = FilterTableAdapter.getAllFiltersForPage("ProdComplaint", getString(R.string.flt_type_brand));
//        for (int i = 0; i < filterBrandData.size(); i++) {
//
//            if (query.length() == 0) {
//                query = String.format("%s%s", query, filterBrandData.get(i).getFltID());
//            } else {
//                query = query + "," + filterBrandData.get(i).getFltID();
//            }
//
//        }
//
//        if (query.length() == 0) {
//            return "";
//        } else {
//            return "prd_brd_ID in (" + query + ")";
//        }
//
//    }
//    private String getBrandQuery() {
//        String query = "";
//        ArrayList<FilterDataModel> filterBrandData = FilterTableAdapter.getAllFiltersForPage("ProdComplaint", getString(R.string.flt_type_brand));
//        for (int i = 0; i < filterBrandData.size(); i++) {
//
//            if (query.length() == 0) {
//                query = String.format("%s%s", query, filterBrandData.get(i).getFltID());
//            } else {
//                query = query + "," + filterBrandData.get(i).getFltID();
//            }
//
//        }
//
//        if (query.length() == 0) {
//            return "";
//        } else {
//            return "prd_brd_ID in (" + query + ")";
//        }
//
//    }

//    private void filteredData() {
//        if (!spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId().equals("0") || getCategoryQuery().length() > 0 || getSubCategoryQuery().length() > 0) {
//            String query = "cust_id in (" + customer_id + ")";
//            if (!spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId().equals("0")) {
//                query = query + " and " + "prd_brd_ID in (" + spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId() + ")";
//            }
//            if (getCategoryQuery().length() != 0) {
//                query = query + " and " + getCategoryQuery();
//            }
//            if (getSubCategoryQuery().length() != 0) {
//                query = query + " and " + getSubCategoryQuery();
//            }
//
//            product_list.clear();
//            product_list.addAll(CustomerProductsTableAdapter.getFilterCustomerProducts(query));
//            for (int i = 0; i < product_list.size(); i++) {
//                product_list.get(i).setCat_Name(CategoryTableAdapter.getSingleCategoryName(product_list.get(i).getCat_ID()));
//                product_list.get(i).setSct_Name(SubCategoryTableAdapter.getSingleSubCategoryName(product_list.get(i).getSct_ID(),
//                        product_list.get(i).getCat_ID()));
//                product_list.get(i).setSct_code(SubCategoryTableAdapter.getSingleSubCategoryName(product_list.get(i).getSct_ID(),
//                        product_list.get(i).getCat_ID()));
//                product_list.get(i).setBrd_Name(BrandTableAdapter.getSingleBrandName(product_list.get(i).getBrd_ID()));
//            }
//            productAdapter.notifyDataSetChanged();
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
//
//            if (product_list.size() == 0) {
//                tvNodata.setVisibility(View.VISIBLE);
//            }
//            if(getCategoryQuery().length() > 0 || getSubCategoryQuery().length() > 0){
//                ivFilterStatus.setVisibility(View.VISIBLE);
//            }
//
//
//
//        } else {
//            getProductData();
//            ivFilterStatus.setVisibility(View.GONE);
//        }
//    }
//    private void filteredData() {
//        if (getBrandQuery().length() > 0 || getCategoryQuery().length() > 0 || getSubCategoryQuery().length() > 0) {
//            String query = "cust_id in (" + customer_id + ")";
//            if (getBrandQuery().length() != 0) {
//                query = query + " and " + getBrandQuery();
//            }
//
//            if (getCategoryQuery().length() != 0) {
//                query = query + " and " + getCategoryQuery();
//            }
//            if (getSubCategoryQuery().length() != 0) {
//                query = query + " and " + getSubCategoryQuery();
//            }
//
//            product_list.clear();
//            product_list.addAll(CustomerProductsTableAdapter.getFilterCustomerProducts(query));
//            for (int i = 0; i < product_list.size(); i++) {
//                product_list.get(i).setCat_Name(CategoryTableAdapter.getSingleCategoryName(product_list.get(i).getCat_ID()));
//                product_list.get(i).setSct_Name(SubCategoryTableAdapter.getSingleSubCategoryName(product_list.get(i).getSct_ID(),
//                        product_list.get(i).getCat_ID()));
//                product_list.get(i).setSct_code(SubCategoryTableAdapter.getSingleSubCategoryName(product_list.get(i).getSct_ID(),
//                        product_list.get(i).getCat_ID()));
//                product_list.get(i).setBrd_Name(BrandTableAdapter.getSingleBrandName(product_list.get(i).getBrd_ID()));
//            }
//            productAdapter.notifyDataSetChanged();
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
//
//            if (product_list.size() == 0) {
//                tvNodata.setVisibility(View.VISIBLE);
//            }
//            ivFilterStatus.setVisibility(View.VISIBLE);
//            //dl_filter.closeDrawer(GravityCompat.END);
//
//        } else {
//            getProductData();
//            ivFilterStatus.setVisibility(View.GONE);
//        }
//    }
private void filteredData() {
        try {

            if (!spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId().equals("0") || FilterTableAdapter.getAllFiltersForPage("ProdComplaint", getString(R.string.flt_type_cat)).size() > 0 ||
                    FilterTableAdapter.getAllFiltersForPage("ProdComplaint", getString(R.string.flt_type_subcat)).size() > 0) {
                ArrayList<CustomerItemDataModel> list = new ArrayList<>();
                for (int i = 0; i < product_list.size(); i++) {
                    CustomerItemDataModel model = product_list.get(i);
                    if (spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId().equals(model.getBrd_ID()) || isCategoryExists(model.getCat_ID()) || isSubCategoryExists(model.getSct_ID())) {
                        list.add(model);
                    }
                }
                productAdapter.updateList(list);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (list.size() == 0) {
                    tvNodata.setVisibility(View.VISIBLE);
                } else {
                    tvNodata.setVisibility(View.GONE);
                }
                if (FilterTableAdapter.getAllFiltersForPage("ProdComplaint", getString(R.string.flt_type_cat)).size() > 0 ||
                        FilterTableAdapter.getAllFiltersForPage("ProdComplaint", getString(R.string.flt_type_subcat)).size() > 0) {
                    ivFilterStatus.setVisibility(View.VISIBLE);
                }
            } else {
//        if (fromPage.equals(copPage)) {

//        }else{
//            getHistoryData();
//        }

                productAdapter.updateList(product_list);
                if (product_list.size() == 0) {
                    tvNodata.setVisibility(View.VISIBLE);
                } else {
                    tvNodata.setVisibility(View.GONE);
                }
                ivFilterStatus.setVisibility(View.INVISIBLE);
                getProductData();


            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

}
    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("ProdComplaint", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("ProdComplaint", getString(R.string.flt_type_subcat));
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}