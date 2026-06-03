package com.product.sfa.actionhistory.ahinventory;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.inventory.InventoryProductDataModel;
import com.product.sfa.customer.customeroperation.inventory.InventoryProductsTableAdapter;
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

import java.util.ArrayList;

public class InventoryHistoryActivity extends AppCompatActivity {

    private ArrayList<InventoryProductDataModel> itemList = new ArrayList<>();
    private RecyclerView rvItems;

    ImageView ivBack, ivClear;
    ImageView iv_filter,ivDot,ivMenu;
    RelativeLayout rlTitle;
    EditText etSearch;
    View albView;
    TextView tvActivityTitle, tvNoData;
    private InventoryHistoryAdapter inventoryHistoryAdapter;
    Handler handler = new Handler();
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            InventoryProductsTableAdapter.init(this);
            BrandTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            FilterTableAdapter.init(this);
            InventoryHeaderTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_inventory_history);
            new DismissKeyboard(this, findViewById(R.id.rl_inventory_history));
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getCustomerData();
            listener();
            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    protected void onResume() {
        super.onResume();

        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                filteredData();
            }
        }, 5);

    }

    protected void onDestroy() {
        super.onDestroy();
        handler = null;
        FilterTableAdapter.clearAllFiltersForPage("InventoryHistory");
    }



    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlTitle = albView.findViewById(R.id.rl_title);
        ivMenu = albView.findViewById(R.id.iv_menu);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        etSearch = findViewById(R.id.et_search_inv_history);
        ivClear = findViewById(R.id.iv_clear_inv_history);
        iv_filter = findViewById(R.id.iv_filter_inv_history);
        tvNoData = findViewById(R.id.tv_nodata_inv_history);
        ivDot = findViewById(R.id.iv_filter_dot_inv_history);
        rlTitle = findViewById(R.id.rl_title);

        progressBar = new ProgressBar(this);


    }

    private void initValuesToViews() {

        tvActivityTitle.setText(getText(R.string.AH_Customer_Inventory));
        ivDot.setVisibility(View.INVISIBLE);
    }


    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_inv_history);
        rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        inventoryHistoryAdapter = new InventoryHistoryAdapter(this, itemList);
        rvItems.setAdapter(inventoryHistoryAdapter);
    }
    private void getCustomerData() {
        try{
            itemList.clear();
            ArrayList<InventoryProductDataModel> list = new ArrayList<>();
            list.addAll(InventoryProductsTableAdapter.getAllHistoryDetails());
            for (int i = 0; i < list.size(); i++) {
                InventoryProductDataModel model = new InventoryProductDataModel();
                model.setPrd_code(list.get(i).getPrd_code());
                model.setId(list.get(i).getId());
                model.setPrd_id(list.get(i).getPrd_id());
                model.setPrd_brd_name(list.get(i).getPrd_brd_name());
                model.setPrd_name(list.get(i).getPrd_name());
                model.setPrd_cat_name(list.get(i).getPrd_cat_name());
                model.setPrd_sct_name(list.get(i).getPrd_sct_name());
                model.setPrd_loc_name(list.get(i).getPrd_loc_name());
                model.setBatch_code(list.get(i).getBatch_code());
                model.setExp_date(list.get(i).getExp_date());
                model.setCase_qty(list.get(i).getCase_qty());
                model.setPieces_qty(list.get(i).getPieces_qty());
                model.setPrd_cat_ID(list.get(i).getPrd_cat_ID());
                model.setPrd_sct_ID(list.get(i).getPrd_sct_ID());
                itemList.add(model);
            }
            inventoryHistoryAdapter.notifyDataSetChanged();
            if(itemList.size()>0){
                tvNoData.setVisibility(View.GONE);
            }
            else {
                tvNoData.setVisibility(View.VISIBLE);
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void clearData() {
        itemList.clear();
        inventoryHistoryAdapter.notifyDataSetChanged();
    }

    private void listener() {
        try{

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
                    inventoryHistoryAdapter.updateList(filter(editable.toString().toLowerCase()));
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

            });
            ivClear.setOnClickListener(view -> etSearch.setText(""));

            ivMenu.setOnClickListener(v -> {

             PopupMenu menuObject = new PopupMenu(this,v);
                menuObject.inflate(R.menu.pdf_menu);
                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {
                            case R.id.pdf:
                                return true;
                        }
                        return true;
                    }
                });
                menuObject.show();
            });

            //filter
            iv_filter.setOnClickListener(v -> {
                //dl_filter.openDrawer(GravityCompat.END);
                Intent intent = new Intent(this, FilterActivity.class);
                intent.putExtra("fromPage","InventoryHistory");
                intent.putExtra("customer_id","0");
                intent.putExtra("transaction_id","0");
                startActivity(intent);

            });
        }catch(Exception ex) {
            ex.printStackTrace();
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
        try{
            if (FilterTableAdapter.getAllFiltersForPage("InventoryHistory", getString(R.string.flt_type_cat)).size() > 0 ||
                    FilterTableAdapter.getAllFiltersForPage("InventoryHistory", getString(R.string.flt_type_subcat)).size() > 0) {
                ArrayList<InventoryProductDataModel> list = new ArrayList<>();
                list.clear();
                for (int i = 0; i < itemList.size(); i++) {
                    InventoryProductDataModel model = itemList.get(i);
                    if (isCategoryExists(model.getPrd_cat_ID()) || isSubCategoryExists(model.getPrd_sct_ID())) {
                        list.add(model);
                    }
                }
                inventoryHistoryAdapter.updateList(list);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if(list.size() == 0){
                    tvNoData.setVisibility(View.VISIBLE);
                }else{
                    tvNoData.setVisibility(View.GONE);
                }
                ivDot.setVisibility(View.VISIBLE);
            } else {
                inventoryHistoryAdapter.updateList(itemList);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if(itemList.size() == 0){
                    tvNoData.setVisibility(View.VISIBLE);
                }else{
                    tvNoData.setVisibility(View.GONE);
                }
                ivDot.setVisibility(View.INVISIBLE);

                getCustomerData();
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("InventoryHistory", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("InventoryHistory", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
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
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(false)
                .show();
    }

}