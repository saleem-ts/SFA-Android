package com.product.sfa.merchandising.FilterModule;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.filter.FilterByCategoryAdapter;
import com.product.sfa.customer.customeroperation.filter.FilterByCategoryArrayList;
import com.product.sfa.customer.customeroperation.filter.FilterByStatusAdapter;
import com.product.sfa.customer.customeroperation.filter.FilterByStatusArrayList;
import com.product.sfa.customer.customeroperation.filter.FilterBySubCategoryArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import net.cachapa.expandablelayout.ExpandableLayout;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class FilterWithBrandActivity extends AppCompact implements  CustomAlertDialog.OnAlertButtonClickListeners{


    CardView cv_done;
    private static Handler handler;
    /// For Filter content begins here
    DrawerLayout dl_filter;
    View filter_layout;
    ImageView ivFilterClose, ivArrow_status, ivFilterStatus;
    RecyclerView rvFilterByStatus;
    RecyclerView rvFilterByCategory;
    private ArrayList<FilterByStatusArrayList> filterByStatusArrayLists;
    private ArrayList<FilterByCategoryArrayList> filterByCategoryArrayLists;
    private ArrayList<FilterBySubCategoryArrayList> filterBySubCategoryArrayLists;
    private FilterByStatusAdapter filterByStatusAdapter;
    private FilterByCategoryAdapter filterByCategoryAdapter;
    TextView tvClearFilterByStatus, tvClearFilterByLocation, tvClearFilterByCategory;
    TextView tvClearAll, tvApplyFilter, tvFilterByStatus;
    ExpandableLayout exFilterByStatus;
    /// Ends here
    private String fromPage, customerID, transaction_id;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_filter_brand);
            FilterTableAdapter.init(this);
            BrandTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            getIntentValues();
            cast();
            initListeners();
            setFilterByCategoryAdapterLayoutManager();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void onBackPressed() {
        finish();
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }


    private void cast() {
        try {
            //filter
            progressBar = new ProgressBar(this);
            handler = new Handler();
            dl_filter = findViewById(R.id.dl_parent);
            filter_layout = findViewById(R.id.item_list_filter);
            ivFilterClose = filter_layout.findViewById(R.id.iv_close_filter);
            rvFilterByStatus = filter_layout.findViewById(R.id.rv_filter_by_status);
            rvFilterByCategory = filter_layout.findViewById(R.id.rv_filter_by_category);
            tvClearFilterByStatus = filter_layout.findViewById(R.id.tv_clear_filter_by_status);
            tvClearFilterByLocation = filter_layout.findViewById(R.id.tv_clear_filter_by_location);
            tvClearFilterByCategory = filter_layout.findViewById(R.id.tv_clear_filter_by_category);
            exFilterByStatus = filter_layout.findViewById(R.id.exp_filter_by_status);
            tvClearAll = filter_layout.findViewById(R.id.tv_clearall_filter);
            tvApplyFilter = filter_layout.findViewById(R.id.tv_apply_filter);
            tvFilterByStatus = filter_layout.findViewById(R.id.tv_filter_by_status);
            ivArrow_status = filter_layout.findViewById(R.id.iv_expand_arrow_status);
            filterByStatusArrayLists = new ArrayList<>();
            filterBySubCategoryArrayLists = new ArrayList<>();
            filterByCategoryArrayLists = new ArrayList<>();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initListeners() {
        //filter
        try {

            ivFilterClose.setOnClickListener(v -> finish());
            tvClearFilterByStatus.setOnClickListener(v -> clearFilterByStatus());
            tvClearFilterByCategory.setOnClickListener(v -> clearAllCategory());
            tvClearAll.setOnClickListener(v -> {
                progressBar.setCancelable(false);
                progressBar.show();
                handler.postDelayed(() -> {
                    // ivFilterStatus.setVisibility(View.GONE);
                    // dl_filter.closeDrawer(GravityCompat.END);
                    finish();
                    clearFilterByStatus();
                    clearAllCategory();

                }, 1);
            });
            tvApplyFilter.setOnClickListener(v -> {
//            progressBar.show();
//            filteredData();
                finish();

            });
            tvFilterByStatus.setOnClickListener(v -> {
                exFilterByStatus.toggle();
                if (exFilterByStatus.isExpanded()) {

                    handler.postDelayed(() -> {
                        progressBar.setCancelable(false);
                        progressBar.show();
                        setFilterByStatusOpAdapterLayoutManager();
                        ivArrow_status.animate().rotation(90).start();
                    }, 1);
                } else {
                    filterByStatusArrayLists.clear();
                    filterByStatusAdapter.notifyDataSetChanged();
                    ivArrow_status.animate().rotation(0).start();
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customerID = getIntent().getStringExtra("customer_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customerID = savedInstanceState.getString("customer_id");
        fromPage = savedInstanceState.getString("fromPage");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customerID);
        outState.putString("fromPage", fromPage);
    }


    //filter
    private void setFilterByStatusOpAdapterLayoutManager() {
        try {
            loadFilterByStatusMasterData();
            LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false);
            rvFilterByStatus.setLayoutManager(layoutManager);
            filterByStatusAdapter = new FilterByStatusAdapter(this, filterByStatusArrayLists, fromPage);
            rvFilterByStatus.setAdapter(filterByStatusAdapter);
            checkIfFilterAlreadySelectedInTableFilter();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setFilterByCategoryAdapterLayoutManager() {
        try {
            loadFilterByCategoryMasterData();
            LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false);
            rvFilterByCategory.setLayoutManager(layoutManager);
            filterByCategoryAdapter = new FilterByCategoryAdapter(this, filterByCategoryArrayLists, filterBySubCategoryArrayLists, fromPage);
            rvFilterByCategory.setAdapter(filterByCategoryAdapter);
            ((SimpleItemAnimator) rvFilterByCategory.getItemAnimator()).setSupportsChangeAnimations(false);
            checkIfFilterAlreadySelectedInTableFilterCat();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void loadFilterByStatusMasterData() {
        try {

            filterByStatusArrayLists.clear();
            ArrayList<BrandDataModel> models = new ArrayList<>(BrandTableAdapter.getAllBrandsWithCompitetor());
            for (int i = 0; i < models.size(); i++) {
                FilterByStatusArrayList list2 = new FilterByStatusArrayList();
                list2.setSelect(false);
                list2.setId(models.get(i).getBrd_id());
                list2.setName(models.get(i).getBrd_name());
                filterByStatusArrayLists.add(list2);

            }
            Loggable.d("StatusArrayListSize: " + filterByStatusArrayLists.size());
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
//        filterByStatusAdapter.notifyDataSetChanged();

    }

    private void loadFilterByCategoryMasterData() {
        try {
            filterByCategoryArrayLists.clear();
            filterBySubCategoryArrayLists.clear();
            ArrayList<CategoryDataModel> categoryDataModels = new ArrayList<>(CategoryTableAdapter.getAllCategory());
            ArrayList<SubCategoryDataModel> subCategoryDataModels = new ArrayList<>();
            for (int i = 0; i < categoryDataModels.size(); i++) {

                FilterByCategoryArrayList list1 = new FilterByCategoryArrayList();
                list1.setName(categoryDataModels.get(i).getName());
                list1.setId(categoryDataModels.get(i).getId());
                list1.setExpand(false);
                list1.setSelect(false);
                filterByCategoryArrayLists.add(list1);
                subCategoryDataModels.addAll(SubCategoryTableAdapter.getAllSubCatWithCatID(categoryDataModels.get(i).getId()));
            }

            for (int i = 0; i < subCategoryDataModels.size(); i++) {
                FilterBySubCategoryArrayList list3 = new FilterBySubCategoryArrayList();
                list3.setName(subCategoryDataModels.get(i).getName());
                list3.setId(subCategoryDataModels.get(i).getId());
                list3.setCatID(subCategoryDataModels.get(i).getCatID());
                list3.setSelect(false);
                filterBySubCategoryArrayLists.add(list3);
            }
            Loggable.d("CategoryArrayListSize: " + filterByCategoryArrayLists.size());
            Loggable.d("SubCatArrayListSize: " + filterBySubCategoryArrayLists.size());
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        //  filterByCategoryAdapter.notifyDataSetChanged();

    }

    private void clearFilterByStatus() {
        try {
            if (filterByStatusArrayLists.size() > 0) {
                for (int i = 0; i < filterByStatusArrayLists.size(); i++) {
                    filterByStatusArrayLists.get(i).setSelect(false);
                }
                filterByStatusAdapter.notifyDataSetChanged();
            }
            FilterTableAdapter.deleteAllFilterWithType(fromPage, getString(R.string.flt_type_brand));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void clearAllCategory() {
        try {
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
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

    private String getBrandQuery() {
        String query = "";
        for (int i = 0; i < filterByStatusArrayLists.size(); i++) {
            if (filterByStatusArrayLists.get(i).getSelect()) {
                if (query.length() == 0) {
                    query = String.format("%s%s", query, filterByStatusArrayLists.get(i).getId());
                } else {
                    query = query + "," + filterByStatusArrayLists.get(i).getId();
                }
            }
        }

        if (query.length() == 0) {
            return "";
        } else {
            return "prd_brd_ID in (" + query + ")";
        }

    }

    private void filteredData() {
        String query = "cust_id in (" + customerID + ")";
        if (getBrandQuery().length() != 0) {
            query = query + " and " + getBrandQuery();
        }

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

    private void checkIfFilterAlreadySelectedInTableFilter() {
        try {
            ArrayList<FilterDataModel> brandList = FilterTableAdapter.getAllFiltersForPage(fromPage, getString(R.string.flt_type_brand));

            Loggable.d("SizeBrand: " + brandList.size());
            Loggable.d("SizeFBrand: " + filterByStatusArrayLists.size());
            for (int i = 0; i < filterByStatusArrayLists.size(); i++) {
                Loggable.d("FltBrand", filterByStatusArrayLists.get(i).getId());
                for (int j = 0; j < brandList.size(); j++) {
                    Loggable.d("Brand", brandList.get(j).getFltID());
                    if (brandList.get(j).getFltID().equals(filterByStatusArrayLists.get(i).getId())) {
                        filterByStatusArrayLists.get(i).setSelect(true);
                        tvFilterByStatus.performClick();
                    }

                    // Loggable.d("BrandSelected", "" + brandList.get(j).getFltID().equals(filterByStatusArrayLists.get(i).getId()));
                }
            }
            filterByStatusAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void checkIfFilterAlreadySelectedInTableFilterCat() {
        try {
            ArrayList<FilterDataModel> catList = FilterTableAdapter.getAllFiltersForPage(fromPage, getString(R.string.flt_type_cat));
            ArrayList<FilterDataModel> subCatList = FilterTableAdapter.getAllFiltersForPage(fromPage, getString(R.string.flt_type_subcat));
            outerLoop:
            for (int j = 0; j < catList.size(); j++) {
                for (int i = 0; i < filterByCategoryArrayLists.size(); i++) {
                    Loggable.d("FltCat", filterByCategoryArrayLists.get(i).getId());
                    Loggable.d("Cat", catList.get(j).getFltID());
                    if (catList.get(j).getFltID().equals(filterByCategoryArrayLists.get(i).getId())) {
                        filterByCategoryArrayLists.get(i).setSelect(true);
                        filterByCategoryArrayLists.get(i).setExpand(true);
                        Loggable.d("CatExpanded", "" + catList.get(j).getFltID().equals(filterByCategoryArrayLists.get(i).getId()));
                    }
                }
            }
            for (int j = 0; j < subCatList.size(); j++) {
                for (int i = 0; i < filterBySubCategoryArrayLists.size(); i++) {
                    if (subCatList.get(j).getFltID().equals(filterBySubCategoryArrayLists.get(i).getId())) {
                        Loggable.d("FltSubCat", filterBySubCategoryArrayLists.get(i).getId());
                        Loggable.d("SubCat", subCatList.get(j).getFltID());
                        filterBySubCategoryArrayLists.get(i).setSelect(true);
                        Loggable.d("SubCatSelected", "" + subCatList.get(j).getFltID().equals(filterBySubCategoryArrayLists.get(i).getId()));
                    }
                }
            }
            for (int i = 0; i < catList.size(); i++) {
                for (int j = 0; j < filterBySubCategoryArrayLists.size(); j++) {
                    if (filterBySubCategoryArrayLists.get(j).getCatID().equals(catList.get(i).getFltID()))
                        filterBySubCategoryArrayLists.get(j).setSelect(true);
                }
            }
            filterByCategoryAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void checkIfAllSubCatRemoved() {
        ArrayList<FilterDataModel> catList = FilterTableAdapter.getAllFiltersForPage(fromPage, getString(R.string.flt_type_cat));
        int index = -1;
        for (int i = 0; i < filterBySubCategoryArrayLists.size(); i++) {
            for (int j = 0; j < catList.size(); j++) {
                if (catList.get(j).getFltID().equals(filterBySubCategoryArrayLists.get(i).getCatID())) {
                    if (filterBySubCategoryArrayLists.get(i).getSelect()) {
                        index = i;
                        break;
                    }
                }
            }
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}