package com.product.sfa.customer.customeroperation.inventory;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.inventory.selectitem.SelectItemActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;

import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerInventoryItemActivity extends AppCompatActivity implements InventoryConfirmListener{

    private ArrayList<InventoryProductDataModel> itemList = new ArrayList<>();
    private RecyclerView rvItems;

    ImageView ivBack, ivClear;
    ImageView ivFilterStatus, iv_filter,ivDot;
    Button btnProceed;
    RelativeLayout rlTitle;
    EditText etSearch;
    TextView tvActivityTitle, tvNoData;
    View albView;
    private InventoryListAdapter inventoryAdapter;
    InventoryConfirmListener listener;
    ProgressBar progressBar;
    CardView cvAddItem, cvSubmit;
    String customer_id, transaction_id, fromPage,pKey = "0";
    Handler handler = new Handler();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            InventoryProductsTableAdapter.init(this);
            BrandTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            FilterTableAdapter.init(this);
            InventoryHeaderTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_inventory_list);
            new DismissKeyboard(this, findViewById(R.id.dl_inv_list));
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            listener();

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

    @Override
    protected void onResume() {
        try {
            super.onResume();

            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    filteredData();
                }
            }, 5);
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

    protected void onDestroy() {
        super.onDestroy();
        handler = null;
        FilterTableAdapter.clearAllFiltersForPage("Inventory");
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
//        fromPage = savedInstanceState.getString("fromPage");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("transaction_id", transaction_id);
        outState.putString("customer_id", customer_id);
//        outState.putString("fromPage", fromPage);
    }


    private void cast() {
        try {
            albView = findViewById(R.id.abl_inv_list);
            ivBack = albView.findViewById(R.id.iv_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            etSearch = findViewById(R.id.et_search_inv_list);
            ivClear = findViewById(R.id.iv_clear_inv_list);
            iv_filter = findViewById(R.id.iv_filter_inv_list);
            tvNoData = findViewById(R.id.tv_nodata_inv_list);
            cvAddItem = findViewById(R.id.cv_btn_add_item_inv_list);
            cvSubmit = findViewById(R.id.cv_btn_submit_inv_list);
            ivDot = findViewById(R.id.iv_filter_dot_inv_list);
            rlTitle = albView.findViewById(R.id.rl_title);

            progressBar = new ProgressBar(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }


    private void initValuesToViews() {
        try {

            tvActivityTitle.setText(getText(R.string.Customer_Inventory));
            tvNoData.setVisibility(View.GONE);
            ivDot.setVisibility(View.INVISIBLE);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }


    private void initCustomerRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items_inv_list);
            rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            inventoryAdapter = new InventoryListAdapter(this, itemList);
            rvItems.setAdapter(inventoryAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getAllStockCountingData() {
        try {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            itemList.clear();
            pKey = InventoryHeaderTableAdapter.getSingleId(transaction_id);
            itemList.addAll(InventoryProductsTableAdapter.getAllInventoryProducts(pKey));
            inventoryAdapter.notifyDataSetChanged();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (itemList.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void clearData() {
        itemList.clear();
        inventoryAdapter.notifyDataSetChanged();
    }

    private void listener() {
        try {

            rlTitle.setOnClickListener(view -> finish());
            ivBack.setOnClickListener(view -> finish());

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
                    inventoryAdapter.updateList(filter(editable.toString().toLowerCase()));
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

            });
            ivClear.setOnClickListener(view -> etSearch.setText(""));
            cvAddItem.setOnClickListener(view -> {
                Intent intent = new Intent(CustomerInventoryItemActivity.this, SelectItemActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
//            intent.putExtra("fromPage", fromPage);
                startActivity(intent);
            });

            cvSubmit.setOnClickListener(v -> {
                InventoryConfirmFragment confirmDialog = new InventoryConfirmFragment();
                Bundle bundle = new Bundle();
                bundle.putString("cusID", customer_id);
                bundle.putString("transID", transaction_id);
                confirmDialog.setArguments(bundle);
                confirmDialog.show(getSupportFragmentManager(), "InventoryConfirm");
            });


            //filter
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

    public ArrayList<InventoryProductDataModel> filter(String searchKey) {
        ArrayList<InventoryProductDataModel> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            InventoryProductDataModel model = itemList.get(i);
            if (model.getPrd_name().toLowerCase().contains(searchKey) || model.getPrd_code().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }


    private void filteredData() {
        try {

            if (FilterTableAdapter.getAllFiltersForPage("sales", getString(R.string.flt_type_cat)).size() > 0 ||
                    FilterTableAdapter.getAllFiltersForPage("sales", getString(R.string.flt_type_subcat)).size() > 0) {
                ArrayList<InventoryProductDataModel> list = new ArrayList<>();
                list.clear();
                for (int i = 0; i < itemList.size(); i++) {
                    InventoryProductDataModel model = itemList.get(i);
                    if (isCategoryExists(model.getPrd_cat_ID()) || isSubCategoryExists(model.getPrd_sct_ID())) {
                        list.add(model);
                    }
                }
                inventoryAdapter.updateList(list);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (list.size() == 0) {
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                }
                ivDot.setVisibility(View.VISIBLE);
            } else {
                inventoryAdapter.updateList(itemList);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (itemList.size() == 0) {
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                }
                ivDot.setVisibility(View.INVISIBLE);
                getAllStockCountingData();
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

    @Override
    public void confirm() {
        finish();
    }
}