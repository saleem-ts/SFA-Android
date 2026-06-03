package com.product.sfa.merchandising.messagebroadcasting.outofstock;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.merchandising.FilterModule.FilterWithBrandActivity;
import com.product.sfa.R;
import com.product.sfa.merchandising.adapters.OutOfStockProductListAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockSelectItemTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.OutOfStockDBModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.OutOfStockSelItemModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class OutOfStockProductListActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners{

    String customer_id = "0";
    View albView;
    ImageView iv_back, iv_filter, ivFilterStatus;
    TextView tvActTitle;
    ProgressBar progressBar;
    EditText etSearch;
    RelativeLayout relClearSearch,rlBack;
    TextView tvNodata;
    ArrayList<OutOfStockDBModel> outOfStockSelectedLists = new ArrayList<>();
    ArrayList<OutOfStockDBModel> outOfStockRvLists = new ArrayList<>();
    private OutOfStockProductListAdapter productAdapter;
    RecyclerView rvProductComplaints;
    private static Handler handler;
    CardView cvAddBtn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            CustomerItemsTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            BrandTableAdapter.init(this);
            FilterTableAdapter.init(this);
            OutOfStockSelectItemTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_complaint_product_list);
            getIntentValues();
            cast();
            action();
            initValue();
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
    protected void onDestroy() {
        super.onDestroy();
        handler = null;
        FilterTableAdapter.clearAllFiltersForPage("OutOfStock");
        OutOfStockSelectItemTableAdapter.deleteAllItemWithType("OutOfStock");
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
    protected void onPause() {
        super.onPause();
        handler.removeCallbacksAndMessages(null);
    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            progressBar.setCancelable(false);
            progressBar.show();
            handler.postDelayed(() -> filteredData(), 1);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        outOfStockSelectedLists = (ArrayList<OutOfStockDBModel>) savedInstanceState.getSerializable("item_list");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putSerializable("item_list", outOfStockSelectedLists);

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            outOfStockSelectedLists = (ArrayList<OutOfStockDBModel>) getIntent().getSerializableExtra("item_list");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    public void onBackPressed() {
        finish();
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
            handler = new Handler();
            cvAddBtn = findViewById(R.id.cv_btn_itemselect_outofstock);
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

//        tvActTitle.setOnClickListener(v -> finish());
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
                if (outOfStockRvLists.size() > 0) {
                    tvNodata.setVisibility(View.GONE);
                } else {
                    tvNodata.setVisibility(View.VISIBLE);
                }

            });
            cvAddBtn.setOnClickListener(v -> addBtnClicked());
            //filter
            iv_filter.setOnClickListener(v -> {
                Intent intent = new Intent(this, FilterWithBrandActivity.class);
                intent.putExtra("fromPage", "OutOfStock");
                intent.putExtra("customer_id", customer_id);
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
            tvActTitle.setText(getString(R.string.select_item));
            tvNodata.setVisibility(View.GONE);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager
                    (this, LinearLayoutManager.VERTICAL,
                            false);
            rvProductComplaints.setLayoutManager(linearLayoutManager);
            productAdapter = new OutOfStockProductListAdapter(this, outOfStockRvLists, "OutOfStock");
            rvProductComplaints.setAdapter(productAdapter);
            ivFilterStatus.setVisibility(View.GONE);
            relClearSearch.setVisibility(View.GONE);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        //filter


    }

    private void getProductData() {
        try {
            //   product_list.clear();
            outOfStockRvLists.clear();

            //  product_list.addAll(CustomerProductsTableAdapter.getAllCustomerProducts2(customer_id));

            outOfStockRvLists.addAll(outOfStockSelectedLists);
            for (int i = 0; i < outOfStockRvLists.size(); i++) {
                outOfStockRvLists.get(i).setIsSelected("Y");
            }
            ArrayList<OutOfStockDBModel> outOfStockRvTempLists = CustomerItemsTableAdapter
                    .getAllProducts4OutOfStock(customer_id);

            for (int i = 0; i < outOfStockRvTempLists.size(); i++) {

                if (!IsExits(outOfStockRvTempLists.get(i).getPrd_ID())) {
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
                    model.setIsSelected("N");
                    outOfStockRvLists.add(model);
                }
            }

            productAdapter.notifyDataSetChanged();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            if (outOfStockRvLists.size() == 0) {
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

    public ArrayList<OutOfStockDBModel> search(String searchkey) {
        ArrayList<OutOfStockDBModel> list = new ArrayList<>();
        for (int i = 0; i < outOfStockRvLists.size(); i++) {
            OutOfStockDBModel model = outOfStockRvLists.get(i);
            if (model.getPrd_Name().toLowerCase().contains(searchkey)) {
                list.add(model);
            }
        }
        if (searchkey.equals("")) {
            return outOfStockRvLists;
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
        for (int j = 0; j < outOfStockSelectedLists.size(); j++) {
            if (id.equals(outOfStockSelectedLists.get(j).getPrd_ID())) {
                return true;
            }
        }
        return false;
    }

    private void addBtnClicked() {
        try {
            outOfStockSelectedLists.clear();
            for (int i = 0; i < outOfStockRvLists.size(); i++) {
                if (outOfStockRvLists.get(i).getIsSelected().equals("Y")) {
                    outOfStockSelectedLists.add(outOfStockRvLists.get(i));
                }
            }
            Intent intent = new Intent("outofstock");
            intent.putExtra("item_list", outOfStockSelectedLists);
            LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private String getCategoryQuery() {
        String query = "";
        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("OutOfStock", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            //if (filterByCategoryArrayLists.get(i).getSelect()) {
            if (query.length() == 0) {
                query = String.format("%s%s", query, filterCatData.get(i).getFltID());
            } else {
                query = query + "," + filterCatData.get(i).getFltID();
            }
            //  }
        }

        if (query.length() == 0) {
            return "";
        } else {
            return "prd_cat_ID in (" + query + ")";
        }

    }

    private String getSubCategoryQuery() {
        String query = "";
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("OutOfStock", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            //  if (filterBySubCategoryArrayLists.get(i).getSelect()) {
            if (query.length() == 0) {
                query = String.format("%s%s", query, filterSubCatData.get(i).getFltID());
            } else {
                query = query + "," + filterSubCatData.get(i).getFltID();
            }
            //   }
        }

        if (query.length() == 0) {
            return "";
        } else {
            return "prd_sct_ID in (" + query + ")";
        }

    }

    private String getBrandQuery() {
        String query = "";
        ArrayList<FilterDataModel> filterBrandData = FilterTableAdapter
                .getAllFiltersForPage("OutOfStock", getString(R.string.flt_type_brand));
        for (int i = 0; i < filterBrandData.size(); i++) {

            if (query.length() == 0) {
                query = String.format("%s%s", query, filterBrandData.get(i).getFltID());
            } else {
                query = query + "," + filterBrandData.get(i).getFltID();
            }

        }

        if (query.length() == 0) {
            return "";
        } else {
            return "prd_brd_ID in (" + query + ")";
        }

    }

    private void filteredData() {
        try {
            if (getBrandQuery().length() > 0 || getCategoryQuery().length() > 0 || getSubCategoryQuery().length() > 0) {
                String query = "cust_id in (" + customer_id + ")";
                if (getBrandQuery().length() != 0) {
                    query = query + " and " + getBrandQuery();
                }
                if (getCategoryQuery().length() != 0) {
                    query = query + " and " + getCategoryQuery();
                }
                if (getSubCategoryQuery().length() != 0) {
                    query = query + " and " + getSubCategoryQuery();
                }

                //   product_list.clear();
                outOfStockRvLists.clear();
                outOfStockRvLists.addAll(outOfStockSelectedLists);
                for (int i = 0; i < outOfStockRvLists.size(); i++) {
                    outOfStockRvLists.get(i).setIsSelected("Y");
                }
                ArrayList<OutOfStockDBModel> outOfStockRvTempLists = CustomerItemsTableAdapter.getFilterCustomerProducts2(query);
                for (int i = 0; i < outOfStockRvTempLists.size(); i++) {
                    if (!IsExits(outOfStockRvTempLists.get(i).getPrd_ID())) {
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
                        model.setIsSelected("N");
                        outOfStockRvLists.add(model);
                    }
                }
                productAdapter.notifyDataSetChanged();
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                if (outOfStockRvLists.size() == 0) {
                    tvNodata.setVisibility(View.VISIBLE);
                }
                ivFilterStatus.setVisibility(View.VISIBLE);
            } else {
                getProductData();
                ivFilterStatus.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void fetchSelectedItems() {
        ArrayList<OutOfStockSelItemModel> itemID = OutOfStockSelectItemTableAdapter.getSelectItemForType("OutOfStock");
        for (int i = 0; i < outOfStockRvLists.size(); i++){
            for(int j = 0; j <itemID.size(); j++){
                if(itemID.get(j).getItemID().equals(outOfStockRvLists.get(i).getPrd_ID())){
                    outOfStockRvLists.get(i).setIsSelected("Y");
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