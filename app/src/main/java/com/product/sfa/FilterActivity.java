package com.product.sfa;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.customer.customeroperation.filter.FilterByCategoryAdapter;
import com.product.sfa.customer.customeroperation.filter.FilterByCategoryArrayList;
import com.product.sfa.customer.customeroperation.filter.FilterBySubCategoryArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import net.cachapa.expandablelayout.ExpandableLayout;

import java.util.ArrayList;

public class FilterActivity extends AppCompact {
    CardView cv_done;
    private static Handler handler;
    /// For Filter content begins here
    DrawerLayout dl_filter;
    View filter_layout;
    ImageView ivFilterClose, ivArrow_status, ivFilterStatus;
    RecyclerView rvFilterByStatus;
    RecyclerView rvFilterByCategory;
    private ArrayList<FilterByCategoryArrayList> filterByCategoryArrayLists;
    private ArrayList<FilterBySubCategoryArrayList> filterBySubCategoryArrayLists;
    private FilterByCategoryAdapter filterByCategoryAdapter;
    TextView tvClearFilterByStatus, tvClearFilterByLocation, tvClearFilterByCategory;
    TextView tvClearAll, tvApplyFilter, tvFilterByStatus;
    ExpandableLayout exFilterByStatus;
    /// Ends here
    private String fromPage, customerID, transaction_id;
    ProgressBar progressBar;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_filter);
        FilterTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        getIntentValues();
        cast();
        initListeners();
        setFilterByCategoryAdapterLayoutManager();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }
    @Override
    public void onBackPressed() {
        finish();
    }

    private void cast() {
        //filter
        progressBar = new ProgressBar(this);
        //  ivFilterStatus = findViewById(R.id.iv_filter_status_cc_prd_list);
        handler = new Handler();
//        dl_filter = findViewById(R.id.const_collection_details);
        filter_layout = findViewById(R.id.item_list_filter);
        ivFilterClose = filter_layout.findViewById(R.id.iv_close_filter);
        rvFilterByCategory = filter_layout.findViewById(R.id.rv_filter_by_category);
        tvClearAll = filter_layout.findViewById(R.id.tv_clearall_filter);
        tvApplyFilter = filter_layout.findViewById(R.id.tv_apply_filter);
        filterBySubCategoryArrayLists = new ArrayList<>();
        filterByCategoryArrayLists = new ArrayList<>();
        languageManager = new LanguageManager(this);
    }

    private void initListeners() {
        //filter

        ivFilterClose.setOnClickListener(v -> finish());
//        tvClearFilterByCategory.setOnClickListener(v -> clearAllCategory());
        tvClearAll.setOnClickListener(v -> {
            progressBar.setCancelable(false);
            progressBar.show();
            handler.postDelayed(() -> {
                // ivFilterStatus.setVisibility(View.GONE);
                // dl_filter.closeDrawer(GravityCompat.END);
                finish();
                clearAllCategory();

            }, 1);
        });
        tvApplyFilter.setOnClickListener(v -> {
//            progressBar.show();
//            filteredData();
            finish();

        });
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("fromPage")) {
            customerID = getIntent().getStringExtra("customer_id");
            // transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException("No intentFlag and customerID has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customerID = savedInstanceState.getString("customer_id");
        // transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customerID);
        //  outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);
    }


    //filter

    private void setFilterByCategoryAdapterLayoutManager() {
        loadFilterByCategoryMasterData();
        LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false);
        rvFilterByCategory.setLayoutManager(layoutManager);
        filterByCategoryAdapter = new FilterByCategoryAdapter(this, filterByCategoryArrayLists, filterBySubCategoryArrayLists, fromPage);
        rvFilterByCategory.setAdapter(filterByCategoryAdapter);
        ((SimpleItemAnimator) rvFilterByCategory.getItemAnimator()).setSupportsChangeAnimations(false);
        checkIfFilterAlreadySelectedInTableFilterCat();
    }

    private void loadFilterByCategoryMasterData() {
        filterByCategoryArrayLists.clear();
        filterBySubCategoryArrayLists.clear();
        ArrayList<CategoryDataModel> categoryDataModels = new ArrayList<>(CategoryTableAdapter.getAllCategoryItems());
        ArrayList<SubCategoryDataModel> subCategoryDataModels = new ArrayList<>();
        for (int i = 0; i < categoryDataModels.size(); i++) {

            FilterByCategoryArrayList list1 = new FilterByCategoryArrayList();
            if(languageManager.getLang().equals("en")) {
                list1.setName(categoryDataModels.get(i).getName());
            }else {
                list1.setName(categoryDataModels.get(i).getCatArabicName());
            }
            list1.setId(categoryDataModels.get(i).getId());
            list1.setExpand(false);
            list1.setSelect(false);
            filterByCategoryArrayLists.add(list1);
            subCategoryDataModels.addAll(SubCategoryTableAdapter.getAllSubCatWithCatID(categoryDataModels.get(i).getId()));
        }

        for (int i = 0; i < subCategoryDataModels.size(); i++) {
            FilterBySubCategoryArrayList list3 = new FilterBySubCategoryArrayList();
            if(languageManager.getLang().equals("en")) {
                list3.setName(subCategoryDataModels.get(i).getName());
            }else {
                list3.setName(subCategoryDataModels.get(i).getSubArabicName());
            }
            list3.setId(subCategoryDataModels.get(i).getId());
            list3.setCatID(subCategoryDataModels.get(i).getCatID());
            list3.setSelect(false);
            filterBySubCategoryArrayLists.add(list3);
        }
        //  filterByCategoryAdapter.notifyDataSetChanged();

    }
    private void clearAllCategory() {
        for (int i = 0; i < filterBySubCategoryArrayLists.size(); i++) {
            filterBySubCategoryArrayLists.get(i).setSelect(false);
        }
        for (int i = 0; i < filterByCategoryArrayLists.size(); i++) {
            filterByCategoryArrayLists.get(i).setSelect(false);
        }

        filterByCategoryAdapter.notifyDataSetChanged();
        FilterTableAdapter.deleteAllFilterWithType(fromPage, getString(R.string.flt_type_cat));
        FilterTableAdapter.deleteAllFilterWithType(fromPage, getString(R.string.flt_type_subcat));
    }

    private String getCategoryQuery() {
        String query = "";
        for (int i = 0; i < filterByCategoryArrayLists.size(); i++) {
            if (filterByCategoryArrayLists.get(i).getSelect()) {
                if (query.length() == 0) {
                    query = String.format("%s%s", query, filterByCategoryArrayLists.get(i).getId());
                } else {
                    query = query + "," + filterByCategoryArrayLists.get(i).getId();
                }
            }
        }

        if (query.length() == 0) {
            return "";
        } else {
            return "prd_cat_ID in (" + query + ")";
        }

    }

    private String getSubCategoryQuery() {
        String query = "";
        for (int i = 0; i < filterBySubCategoryArrayLists.size(); i++) {
            if (filterBySubCategoryArrayLists.get(i).getSelect()) {
                if (query.length() == 0) {
                    query = String.format("%s%s", query, filterBySubCategoryArrayLists.get(i).getId());
                } else {
                    query = query + "," + filterBySubCategoryArrayLists.get(i).getId();
                }
            }
        }

        if (query.length() == 0) {
            return "";
        } else {
            return "prd_sct_ID in (" + query + ")";
        }

    }


    private void filteredData() {
        String query = "cust_id in (" + customerID + ")";

        if (getCategoryQuery().length() != 0) {
            query = query + " and " + getCategoryQuery();
        }
        if (getSubCategoryQuery().length() != 0) {
            query = query + " and " + getSubCategoryQuery();
        }

        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }

        // ivFilterStatus.setVisibility(View.VISIBLE);
        // dl_filter.closeDrawer(GravityCompat.END);
        finish();

    }
    private void checkIfFilterAlreadySelectedInTableFilterCat() {
        ArrayList<FilterDataModel> catList = FilterTableAdapter.getAllFiltersForPage(fromPage, getString(R.string.flt_type_cat));
        ArrayList<FilterDataModel> subCatList = FilterTableAdapter.getAllFiltersForPage(fromPage, getString(R.string.flt_type_subcat));
        outerLoop:
        for (int j = 0; j < catList.size(); j++) {
            for (int i = 0; i < filterByCategoryArrayLists.size(); i++) {
                Loggable.d("FltCat", filterByCategoryArrayLists.get(i).getId());
                Loggable.d("Cat", catList.get(j).getFltID());
                if(catList.get(j).getFltID().equals(filterByCategoryArrayLists.get(i).getId())) {
                    filterByCategoryArrayLists.get(i).setSelect(true);
                    filterByCategoryArrayLists.get(i).setExpand(true);
                    Loggable.d("CatExpanded", "" + catList.get(j).getFltID().equals(filterByCategoryArrayLists.get(i).getId()));
                }
            }
        }
        for (int j = 0; j < subCatList.size(); j++) {
            for (int i = 0; i < filterBySubCategoryArrayLists.size(); i++) {
                if(subCatList.get(j).getFltID().equals(filterBySubCategoryArrayLists.get(i).getId())) {
                    Loggable.d("FltSubCat", filterBySubCategoryArrayLists.get(i).getId());
                    Loggable.d("SubCat", subCatList.get(j).getFltID());
                    filterBySubCategoryArrayLists.get(i).setSelect(true);
                    Loggable.d("SubCatSelected", "" + subCatList.get(j).getFltID().equals(filterBySubCategoryArrayLists.get(i).getId()));
                }
            }
        }
//        for (int i = 0; i < catList.size(); i++) {
//            for (int j = 0; j < filterBySubCategoryArrayLists.size(); j++) {
//                if(filterBySubCategoryArrayLists.get(j).getCatID().equals(catList.get(i).getFltID()))
//                    filterBySubCategoryArrayLists.get(j).setSelect(true);
//            }
//        }
        filterByCategoryAdapter.notifyDataSetChanged();
    }


//    @Override
//    public void clearCategory(String catId) {
//        String flag = "0";
//            for (int i = 0; i < filterBySubCategoryArrayLists.size(); i++) {
//                FilterBySubCategoryArrayList list = filterBySubCategoryArrayLists.get(i);
//                if(list.getSelect()){
//
//                }
//                else{
//                    flag = "1";
//                }
////                if (list.getCatID().equals(catId)) {
////                    list.setSelect(false);
//
////                }
//            }
//            for(int i = 0; i< filterByCategoryArrayLists.size();i++){
//                if (flag.equals("1")) {
//                    FilterByCategoryArrayList list1 = filterByCategoryArrayLists.get(i);
//                    if (list1.getId().equals(catId)) {
//                        list1.setSelect(Boolean.FALSE);
//                        FilterTableAdapter.deleteAllFilterWithType("collection", getString(R.string.flt_type_subcat));
//                    }
//                }
//            }
//    }
}