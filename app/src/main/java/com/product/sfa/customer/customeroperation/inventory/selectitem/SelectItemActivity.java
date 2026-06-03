package com.product.sfa.customer.customeroperation.inventory.selectitem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.inventory.InventoryProductsTableAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ProductLocationMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class SelectItemActivity extends AppCompatActivity implements InventoryProductListListener {

    String customer_id, transaction_id, fromPage,pKey = "0";
    View albView;
    ImageView iv_back, iv_filter, ivDot;
    TextView tvActTitle;
    ProgressBar progressBar;
    EditText etSearch;
    RelativeLayout relClearSearch;
    TextView tvNodata;
    ArrayList<String> invSelectedLists = new ArrayList<>();
    ArrayList<OutOfStockDBModel> invProductList = new ArrayList<>();
//    private ArrayList<CustomerProductsDataModel> product_list = new ArrayList<>();
    ArrayList<OutOfStockDBModel> outOfStockRvTempLists = new ArrayList<>();
    private LinearLayoutManager linearLayoutManager;
    private InventoryProductListAdapter productAdapter;
    RecyclerView rvProductComplaints;

    CardView cvDoneBtn;
    Spinner sp_inv;
    ArrayList<SpinnerDataModel> spModel;
    SpinnerAdapter spAdapter;
    Handler handler = new Handler();
    //filter
    DrawerLayout dl_filter;
    View filter_layout;
    ImageView ivFilterClose, ivArrow_status;
    RecyclerView rvFilterByStatus;
    RecyclerView rvFilterByCategory;
//    private ArrayList<FilterByStatusArrayList> filterByStatusArrayLists;
//    private ArrayList<FilterByStatusArrayList> filterByStatusArrayListsBackup;
//    private ArrayList<FilterByCategoryArrayList> filterByCategoryArrayLists;
//    private ArrayList<FilterByCategoryArrayList> filterByCategoryArrayListsBackup;
//    private ArrayList<FilterBySubCategoryArrayList> filterBySubCategoryArrayLists;
//    private ArrayList<FilterBySubCategoryArrayList> filterBySubCategoryArrayListsBackup;
//    private FilterByStatusAdapter filterByStatusAdapter;
//    private FilterByCategoryAdapter filterByCategoryAdapter;
//    TextView tvClearFilterByStatus, tvClearFilterByLocation, tvClearFilterByCategory;
//    TextView tvClearAll, tvApplyFilter, tvFilterByStatus;
//    ExpandableLayout exFilterByStatus;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            RouteItemsTableAdapter.init(this);
            ProductLocationMasterAdapter.init(this);
            InventoryProductsTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            BrandTableAdapter.init(this);
            InventoryHeaderTableAdapter.init(this);
            FilterTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_inventory_product_list);
            new DismissKeyboard(this, findViewById(R.id.dl_inv_prd_list_parent));
            getIntentValues();
            cast();
            action();
            initValue();
            initSpinner();
            progressBar.setCancelable(false);
            progressBar.show();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }

    @Override
    protected void onResume() {
        try {
            super.onResume();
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();

    }

    @Override
    protected void onPause() {
        super.onPause();

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("transaction_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        transaction_id = savedInstanceState.getString("transaction_id");
        customer_id = savedInstanceState.getString("customer_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("transaction_id", transaction_id);
        outState.putString("customer_id", customer_id);
    }

    private void cast() {
        try {

            albView = findViewById(R.id.abl_inv_prd_list);
            tvActTitle = albView.findViewById(R.id.tv_activity_title);
            iv_back = albView.findViewById(R.id.iv_back);
            rvProductComplaints = findViewById(R.id.rv_inv_prd_list);
            progressBar = new ProgressBar(this);
            etSearch = findViewById(R.id.et_inv_prd_list_search);
            relClearSearch = findViewById(R.id.rel_clear_search_inv_prd_list);
            tvNodata = findViewById(R.id.tv_nodata_inv_prd_list);
            iv_filter = findViewById(R.id.iv_filter_inv_prd_list);
            ivDot = findViewById(R.id.iv_filter_dot_inv_prd_list);
            dl_filter = findViewById(R.id.dl_inv_prd_list_parent);
            cvDoneBtn = findViewById(R.id.cv_btn_itemselect_inv);
            sp_inv = findViewById(R.id.sp_inv);
            spModel = new ArrayList<>();

        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }


    private void action() {
        try {

            tvActTitle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();

                }
            });
            iv_back.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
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
                        tvNodata.setVisibility(View.GONE);
                    } else {
                        relClearSearch.setVisibility(View.VISIBLE);
                    }
                    productAdapter.updateList(search(s.toString().toLowerCase()));
                }
            });
            etSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    etSearch.clearFocus();
                    InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                    imm.hideSoftInputFromWindow(etSearch.getWindowToken(), 0);

                    return false;
                }
            });
            relClearSearch.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    etSearch.setText("");
                    etSearch.clearFocus();
                    if (invProductList.size() > 0) {
                        tvNodata.setVisibility(View.GONE);
                    } else {
                        tvNodata.setVisibility(View.VISIBLE);
                    }

                }
            });
            cvDoneBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });

            sp_inv.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    etSearch.setText("");
                    invSelectedLists.clear();
                    pKey = InventoryHeaderTableAdapter.getSingleId(transaction_id);
                    invSelectedLists.addAll(InventoryProductsTableAdapter.getAllInventoryProductsID(pKey, spModel.get(position).getId()));
                    dataAssigning();
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            iv_filter.setOnClickListener(v -> {
                //dl_filter.openDrawer(GravityCompat.END);
                Intent intent = new Intent(this, FilterActivity.class);
                intent.putExtra("fromPage", "sales");
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void initValue() {
        try {
            tvActTitle.setText(getText(R.string.select_item));
            tvNodata.setVisibility(View.GONE);
            linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                    false);
            rvProductComplaints.setLayoutManager(linearLayoutManager);
            productAdapter = new InventoryProductListAdapter(this, invProductList, transaction_id, customer_id);
            rvProductComplaints.setAdapter(productAdapter);
            ivDot.setVisibility(View.GONE);
            relClearSearch.setVisibility(View.GONE);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void initSpinner() {
        try {
            spModel.clear();
            spModel.addAll(ProductLocationMasterAdapter.getAllLocation(customer_id));
            spAdapter = new SpinnerAdapter(SelectItemActivity.this, spModel);
            sp_inv.setAdapter(spAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getProductData() {

        try {
            outOfStockRvTempLists.clear();

            outOfStockRvTempLists = RouteItemsTableAdapter.getAllProducts4OutOfStock(customer_id);

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (invProductList.size() == 0) {
                tvNodata.setVisibility(View.VISIBLE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    public ArrayList<OutOfStockDBModel> search(String searchkey) {
        ArrayList<OutOfStockDBModel> list = new ArrayList<>();
        for (int i = 0; i < invProductList.size(); i++) {
            OutOfStockDBModel model = invProductList.get(i);
            if (model.getPrd_Name().toLowerCase().contains(searchkey)) {
                list.add(model);
            }
        }
        if (searchkey.equals("")) {
            return invProductList;
        } else {
            if (list.size() > 0) {
                tvNodata.setVisibility(View.GONE);
            } else {
                tvNodata.setVisibility(View.VISIBLE);
            }
            return list;
        }
    }

    private Boolean IsExits(String id) {
        for (int j = 0; j < invSelectedLists.size(); j++) {
            if (id.equals(invSelectedLists.get(j))) {
                return true;
            }
        }
        return false;
    }

    private void dataAssigning() {
        try {
            invProductList.clear();
            for (int i = 0; i < outOfStockRvTempLists.size(); i++) {

                OutOfStockDBModel model = new OutOfStockDBModel();
                model.setPrd_code(outOfStockRvTempLists.get(i).getPrd_code());
                model.setPrd_ID(outOfStockRvTempLists.get(i).getPrd_ID());
                model.setPrd_Name(outOfStockRvTempLists.get(i).getPrd_Name());
                model.setBrd_ID(outOfStockRvTempLists.get(i).getBrd_ID());
                model.setBrd_Name(outOfStockRvTempLists.get(i).getBrd_Name());
                model.setCat_ID(outOfStockRvTempLists.get(i).getCat_ID());
                model.setCat_Name(outOfStockRvTempLists.get(i).getCat_Name());
                model.setSct_ID(outOfStockRvTempLists.get(i).getSct_ID());
                model.setSct_Name(outOfStockRvTempLists.get(i).getSct_Name());
                model.setSct_code(outOfStockRvTempLists.get(i).getSct_code());
                model.setIndex(i);
                if (IsExits(outOfStockRvTempLists.get(i).getPrd_ID())) {
                    model.setIsSelected("Y");
                } else {
                    model.setIsSelected("N");
                }

                invProductList.add(model);
            }
            productAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void callPopup(int pos, int index) {
        try {
            AddItemDialogFragment dialog = new AddItemDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("model", invProductList.get(index));
            bundle.putString("transID", transaction_id);
            bundle.putInt("pos", pos);
            bundle.putInt("index", index);
            bundle.putString("cusID", customer_id);
            bundle.putString("locID", spModel.get(sp_inv.getSelectedItemPosition()).getId());
            bundle.putString("locName", spModel.get(sp_inv.getSelectedItemPosition()).getName());
            dialog.setArguments(bundle);
            dialog.show(getSupportFragmentManager(), "AddItemDetail");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void submitBtnPressed(int pos, int index) {
        invProductList.get(index).setIsSelected("Y");
        productAdapter.notifyItemChanged(pos);
    }

    //filter
//    private void setFilterByStatusOpAdapterLayoutManager() {
//        LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false);
//        rvFilterByStatus.setLayoutManager(layoutManager);
//        filterByStatusAdapter = new FilterByStatusAdapter(this, filterByStatusArrayLists);
//        rvFilterByStatus.setAdapter(filterByStatusAdapter);
//    }
//
//    private void setFilterByCategoryAdapterLayoutManager() {
//        LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false);
//        rvFilterByCategory.setLayoutManager(layoutManager);
//        filterByCategoryAdapter = new FilterByCategoryAdapter(this, filterByCategoryArrayLists, filterBySubCategoryArrayLists);
//        rvFilterByCategory.setAdapter(filterByCategoryAdapter);
//        ((SimpleItemAnimator) rvFilterByCategory.getItemAnimator()).setSupportsChangeAnimations(false);
//    }
//
//    private void clearFilterByStatus() {
//        for (int i = 0; i < filterByStatusArrayLists.size(); i++) {
//            filterByStatusArrayLists.get(i).setSelect(false);
//        }
//        filterByStatusAdapter.notifyDataSetChanged();
//    }
//
//    private void clearAllCategory() {
//        for (int i = 0; i < filterBySubCategoryArrayLists.size(); i++) {
//            filterBySubCategoryArrayLists.get(i).setSelect(false);
//        }
//        for (int i = 0; i < filterByCategoryArrayLists.size(); i++) {
//            filterByCategoryArrayLists.get(i).setSelect(false);
//        }
//
//        filterByCategoryAdapter.notifyDataSetChanged();
//    }
//
//    private String getCategoryQuery() {
//        String query = "";
//        for (int i = 0; i < filterByCategoryArrayLists.size(); i++) {
//            if (filterByCategoryArrayLists.get(i).getSelect()) {
//                if (query.length() == 0) {
//                    query = query + filterByCategoryArrayLists.get(i).getId();
//                } else {
//                    query = query + "," + filterByCategoryArrayLists.get(i).getId();
//                }
//            }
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
//        for (int i = 0; i < filterBySubCategoryArrayLists.size(); i++) {
//            if (filterBySubCategoryArrayLists.get(i).getSelect()) {
//                if (query.length() == 0) {
//                    query = query + filterBySubCategoryArrayLists.get(i).getId();
//                } else {
//                    query = query + "," + filterBySubCategoryArrayLists.get(i).getId();
//                }
//            }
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
//        for (int i = 0; i < filterByStatusArrayLists.size(); i++) {
//            if (filterByStatusArrayLists.get(i).getSelect()) {
//                if (query.length() == 0) {
//                    query = query + filterByStatusArrayLists.get(i).getId();
//                } else {
//                    query = query + "," + filterByStatusArrayLists.get(i).getId();
//                }
//            }
//        }
//
//        if (query.length() == 0) {
//            return "";
//        } else {
//            return "prd_brd_ID in (" + query + ")";
//        }
//
//    }
//
//    private void filteredData() {
//        String query = "cust_id in (" + customer_id + ")";
//        if (getBrandQuery().length() != 0) {
//            query = query + " and " + getBrandQuery();
//        }
//        if (getCategoryQuery().length() != 0) {
//            query = query + " and " + getCategoryQuery();
//        }
//        if (getSubCategoryQuery().length() != 0) {
//            query = query + " and " + getSubCategoryQuery();
//        }
//
//        //   product_list.clear();
//        invProductList.clear();
//        ArrayList<OutOfStockDBModel> outOfStockRvTempLists = CustomerProductsTableAdapter.getFilterCustomerProducts2(query);
//        for (int i = 0; i < outOfStockRvTempLists.size(); i++) {
//            OutOfStockDBModel model = new OutOfStockDBModel();
//            model.setPrd_code(outOfStockRvTempLists.get(i).getPrd_code());
//            model.setPrd_ID(outOfStockRvTempLists.get(i).getPrd_ID());
//            model.setPrd_Name(outOfStockRvTempLists.get(i).getPrd_Name());
//            model.setBrd_ID(outOfStockRvTempLists.get(i).getBrd_ID());
//            model.setBrd_Name(outOfStockRvTempLists.get(i).getBrd_Name());
//            model.setCat_ID(outOfStockRvTempLists.get(i).getCat_ID());
//            model.setCat_Name(outOfStockRvTempLists.get(i).getCat_Name());
//            model.setSct_ID(outOfStockRvTempLists.get(i).getSct_ID());
//            model.setSct_Name(outOfStockRvTempLists.get(i).getSct_Name());
//            model.setSct_code(outOfStockRvTempLists.get(i).getSct_code());
//            if (!IsExits(outOfStockRvTempLists.get(i).getPrd_ID())) {
//                model.setIsSelected("N");
//            } else {
//                model.setIsSelected("N");
//
//            }
//            invProductList.add(model);
//        }
//        productAdapter.notifyDataSetChanged();
//        if (progressBar.isShowing()) {
//            progressBar.dismiss();
//        }
//
//        if (invProductList.size() == 0) {
//            tvNodata.setVisibility(View.VISIBLE);
//        }
//        ivFilterStatus.setVisibility(View.VISIBLE);
//        dl_filter.closeDrawer(GravityCompat.END);
//
//    }
    private void filteredData() {
        try {

            if (FilterTableAdapter.getAllFiltersForPage("sales", getString(R.string.flt_type_cat)).size() > 0 ||
                    FilterTableAdapter.getAllFiltersForPage("sales", getString(R.string.flt_type_subcat)).size() > 0) {
                ArrayList<OutOfStockDBModel> list = new ArrayList<>();
                list.clear();
                for (int i = 0; i < invProductList.size(); i++) {
                    OutOfStockDBModel model = invProductList.get(i);
                    if (isCategoryExists(model.getCat_ID()) || isSubCategoryExists(model.getSct_ID())) {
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
                ivDot.setVisibility(View.VISIBLE);
            } else {
                productAdapter.updateList(invProductList);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (invProductList.size() == 0) {
                    tvNodata.setVisibility(View.VISIBLE);
                } else {
                    tvNodata.setVisibility(View.GONE);
                }
                ivDot.setVisibility(View.INVISIBLE);
                getProductData();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("sales", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("sales", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }
}