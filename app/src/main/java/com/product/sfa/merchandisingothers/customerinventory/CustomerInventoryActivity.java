package com.product.sfa.merchandisingothers.customerinventory;

import androidx.constraintlayout.widget.ConstraintLayout;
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
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.inventory.InventoryProductDataModel;
import com.product.sfa.customer.customeroperation.inventory.InventoryProductsTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.InventoryHeaderDataModel;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.customer.customeroperation.inventory.selectitem.OutOfStockDBModel;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.InventoryLocationTable;
import com.product.sfa.utils.sqlite.adapter.mechandising.InventoryProductDetailTable;
import com.product.sfa.utils.sqlite.adapter.mechandising.InventoryProductHeaderTable;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CustomerInventoryActivity extends AppCompact implements InventoryProductListListener, CustomAlertDialog.OnAlertButtonClickListeners {
    ArrayList<OutOfStockDBModel> invProductList = new ArrayList<>();
    ArrayList<InventoryProductArrayList> invProductListNew = new ArrayList<>();
    ArrayList<OutOfStockDBModel> outOfStockRvTempLists = new ArrayList<>();
    Button btConfirm;
    RecyclerView rvItems;
    RelativeLayout rlTitle,rlBack;
    View inventView;
    ImageView ivBack, ivDot, ivClear, iv_filter;
    TextView tvAppBarTitle, tvNodata;
    CustomerInventoryAdapter ItemListAdapters;
    String customer_id, fromPage, transaction_id, locId, locName, pKey = "0",isdone;
    EditText etSearch;
    Spinner spBrand;
    ArrayList<SpinnerDataModel> spinnerBrandList;
    SpinnerAdapter spinnerBrandAdapter;
    ProgressBar progressBar;
    LanguageManager languageManager;
    Handler handler = new Handler();
    String[] BrandName = {"Avion", "DivellaDivellaDivellaDivellaDivella"};
    private String copPage = "customerOperation";
    private LinearLayoutManager linearLayoutManager;
    ConstraintLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RouteItemsTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        FilterTableAdapter.init(this);
        BrandTableAdapter.init(this);
        InventoryProductsTableAdapter.init(this);
        InventoryLocationTable.init(this);
        CustomerTableAdapter.init(this);
        InventoryProductHeaderTable.init(this);
        InventoryHeaderTableAdapter.init(this);
        InventoryProductDetailTable.init(this);
        ItemsUOMTableAdapter.init(this);
        setContentView(R.layout.activity_customer_inventory_merch);
        getIntentValues();
        cast();
        initValue();
        listeners();
        setSpinnerBrand();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
        progressBar.setCancelable(false);
        progressBar.show();

    }

    @Override
    protected void onResume() {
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

    @Override
    protected void onDestroy() {
        super.onDestroy();
        FilterTableAdapter.clearAllFiltersForPage("Inventory");
    }

    @Override
    public void onBackPressed() {
//        if (isDataChangeInAddNew()) {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes), getResources().getString(R.string.Discard), getResources().getString(R.string.no), "back", null);
//        } else {
        if(fromPage.equals("customerOperation") && isdone.equals("Y")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", null);
        }
        else{
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "", null);
            finish();
        }
//        }

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            fromPage = getIntent().getStringExtra("fromPage");
            transaction_id = getIntent().getStringExtra("transaction_id");
            locId = getIntent().getStringExtra("locId");
            locName = getIntent().getStringExtra("locName");
            pKey = getIntent().getStringExtra("pKey");
            isdone = getIntent().getStringExtra("isdone");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        fromPage = savedInstanceState.getString("fromPage");
        transaction_id = savedInstanceState.getString("transaction_id");
        locId = savedInstanceState.getString("locId");
        locName = savedInstanceState.getString("locName");
        pKey = savedInstanceState.getString("pKey");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("fromPage", fromPage);
        outState.putString("transaction_id", transaction_id);
        outState.putString("locId", locId);
        outState.putString("locName", locName);
        outState.putString("pKey", pKey);


    }

    //    private void lisners() {
//        rlTitle.setOnClickListener(view -> {
//           CustomerInventoryFragment menuDialog = new CustomerInventoryFragment();
//            menuDialog.show(getSupportFragmentManager(), "MenuAlert");
//
//        });
    private void listeners() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(fromPage.equals("customerOperation")){
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", null);
                }
                else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "", null);

                    finish();
                }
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

                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                    ItemListAdapters.updateList(filter(s.toString().toLowerCase()));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    ItemListAdapters.updateList(invProductListNew);
                }

//                if (s.toString().equals("")) {
//                    ivClear.setVisibility(View.GONE);
//                    tvNodata.setVisibility(View.GONE);
//                } else {
//                    ivClear.setVisibility(View.VISIBLE);
//                }
//                ItemListAdapters.updateList(search(s.toString().toLowerCase()));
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
        ivClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                etSearch.setText("");
                etSearch.clearFocus();
                if (invProductListNew.size() > 0) {
                    tvNodata.setVisibility(View.GONE);
                } else {
                    tvNodata.setVisibility(View.VISIBLE);
                }

            }
        });

//        iv_filter.setOnClickListener(v -> {
//            Intent intent = new Intent(this, FilterActivity.class);
//            intent.putExtra("fromPage", "Inventory");
//            intent.putExtra("customer_id", customer_id);
//            intent.putExtra("transaction_id", transaction_id);
//            startActivity(intent);
//
//        });

        spBrand.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if(!spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId().equals("0")){
                    ItemListAdapters.updateList(filterByBrand());
                }else{
                    ItemListAdapters.updateList(invProductListNew);
                }
//                filteredData();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        btConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                    showAlertDialog("", getResources().getString(R.string.do_u_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "confirm", null);


            }
        });
    }

    private ArrayList<InventoryProductArrayList> filterByBrand(){
        ArrayList<InventoryProductArrayList> list = new ArrayList<>();
        for (int i = 0; i < invProductListNew.size(); i++) {
            InventoryProductArrayList model = invProductListNew.get(i);
            if(model.getBrdID().equals(spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId())){
                list.add(model);
            }
        }
        return list;
    }


    private void initValue() {

        if (fromPage.equals(copPage)) {
            tvAppBarTitle.setText(getString(R.string.Customer_Inventory));
            btConfirm.setVisibility(View.VISIBLE);
        } else if (fromPage.equals("kpi")) {
            tvAppBarTitle.setText(getString(R.string.KPI_Customer_Inventory));
            btConfirm.setVisibility(View.GONE);
        }
        else {
            tvAppBarTitle.setText(getString(R.string.AH_Customer_Inventory));
            btConfirm.setVisibility(View.GONE);
        }

        tvNodata.setVisibility(View.GONE);
        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                false);
        rvItems.setLayoutManager(linearLayoutManager);
        ItemListAdapters = new CustomerInventoryAdapter(this, invProductListNew, fromPage,transaction_id);
        rvItems.setAdapter(ItemListAdapters);
        ivDot.setVisibility(View.GONE);
        ivClear.setVisibility(View.GONE);
    }

    private void cast() {
        inventView = findViewById(R.id.abl_inv_list);
        rlTitle = inventView.findViewById(R.id.rl_title);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        rlBack = inventView.findViewById(R.id.rl_back);
        ivBack = inventView.findViewById(R.id.iv_back);
        spBrand = findViewById(R.id.sp_item_avil_brand);
        tvNodata = findViewById(R.id.tv_nodata_inv_prd_list);
        ivDot = findViewById(R.id.iv_filter_dot_inv_list);
        btConfirm = findViewById(R.id.btn_proceed_collection_detail);
        etSearch = findViewById(R.id.et_search_inv_list);
        rvItems = findViewById(R.id.rv_items_inv_prd_list);
        iv_filter = findViewById(R.id.iv_filter_inv_list);
        ivClear = findViewById(R.id.iv_clear_inv_list);
        layout = findViewById(R.id.layout5);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);

    }

    private void getProductData() {

        invProductListNew.clear();
        outOfStockRvTempLists.clear();

        outOfStockRvTempLists = RouteItemsTableAdapter.getAllInventoryItemDataNew(customer_id,locId,transaction_id);
        for (int i = 0; i < outOfStockRvTempLists.size(); i++) {

            InventoryProductArrayList model = new InventoryProductArrayList();
            model.setIndex(i);
            model.setPrdID(outOfStockRvTempLists.get(i).prd_ID);
            if (languageManager.getLang().equals("en")) {
                model.setPrdName(outOfStockRvTempLists.get(i).prd_Name);
                model.setBrdName(outOfStockRvTempLists.get(i).brd_Name);
            } else {
                model.setPrdName(outOfStockRvTempLists.get(i).prd_Name_arabic);
                model.setBrdName(outOfStockRvTempLists.get(i).brd_Name_arabic);
            }
            model.setPrdCode(outOfStockRvTempLists.get(i).prd_code);
            model.setBrdID(outOfStockRvTempLists.get(i).brd_ID);
            model.setUomID(outOfStockRvTempLists.get(i).cpr_uom_ID);
            model.setUomName(outOfStockRvTempLists.get(i).uom_name);
            model.setCatID(outOfStockRvTempLists.get(i).cat_ID);
            model.setSctID(outOfStockRvTempLists.get(i).sct_ID);
            model.setLocId(locId);
            model.setCaseQty(outOfStockRvTempLists.get(i).tot_qty);
            if(outOfStockRvTempLists.get(i).isdone.equals("N"))
            {
                model.setIsDone("N");
            }
            else
            {
                model.setIsDone("Y");
            }


//            ArrayList<InventoryProductDataModel> doneList = new ArrayList<>();
//            doneList.addAll(InventoryProductsTableAdapter.getSingleInventoryProducts2(pKey, outOfStockRvTempLists.get(i).prd_ID, locId, outOfStockRvTempLists.get(i).cpr_uom_ID));
//            doneList.addAll(InventoryProductHeaderTable.getSingleInventoryProducts2(outOfStockRvTempLists.get(i).prd_ID, locId, outOfStockRvTempLists.get(i).cpr_uom_ID,transaction_id));
//            if (doneList.size() > 0) {
//                model.setCaseQty(doneList.get(0).getCase_qty());
//            } else {
//                model.setCaseQty("0");
//            }

    //        ArrayList<InventoryProductDataModel> list = new ArrayList<>();


            //list.addAll(InventoryProductDetailTable.getSingleInventoryProducts(transaction_id,outOfStockRvTempLists.get(i).prd_ID, locId, outOfStockRvTempLists.get(i).cpr_uom_ID));
//            if (list.size() > 0) {
//                model.setIsDone("Y");
//            }else{
//                model.setIsDone("N");
//            }

            invProductListNew.add(model);
        }
        ItemListAdapters.notifyDataSetChanged();

        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }

    }

    private void getHistoryData() {

        invProductListNew.clear();
        outOfStockRvTempLists.clear();
        if(fromPage.equals("ahHome")) {
            invProductListNew = InventoryProductHeaderTable.getSingleInventoryHistory(locId,transaction_id);
            for (int i = 0; i < invProductListNew.size(); i++) {
                invProductListNew.get(i).setIndex(i);
                invProductListNew.get(i).setPrdCode(RouteItemsTableAdapter.getSingleItemCode(invProductListNew.get(i).getPrdID()));
                invProductListNew.get(i).setUomName(ItemsUOMTableAdapter.getSingleUomName(invProductListNew.get(i).getUomID()));
                if (languageManager.getLang().equals("en")) {
                    invProductListNew.get(i).setPrdName(RouteItemsTableAdapter.getSingleItemName(invProductListNew.get(i).getPrdID()));
                    invProductListNew.get(i).setBrdName(BrandTableAdapter.getBrandNameFromID(invProductListNew.get(i).getBrdID()));

                } else {
                    invProductListNew.get(i).setPrdName(RouteItemsTableAdapter.getSingleArabicItemName(invProductListNew.get(i).getPrdID()));
                    invProductListNew.get(i).setBrdName(BrandTableAdapter.getBrandNameArabicFromID(invProductListNew.get(i).getBrdID()));

                }


                ArrayList<InventoryProductDataModel> lista = new ArrayList<>();

                lista.addAll(InventoryProductDetailTable.getSingleInventoryProductsForAhHome( invProductListNew.get(i).getPrdID(), locId, invProductListNew.get(i).getUomID()));
                if (lista.size() > 0) {
                    invProductListNew.get(i).setIsDone("Y");
                } else {
                    invProductListNew.get(i).setIsDone("N");
                }
            }
            ItemListAdapters.notifyDataSetChanged();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        else{
            invProductListNew  = InventoryProductHeaderTable.getSingleInventoryHistory(locId,transaction_id);
            for (int i = 0; i < invProductListNew.size(); i++) {
                invProductListNew.get(i).setIndex(i);
                invProductListNew.get(i).setPrdCode(RouteItemsTableAdapter.getSingleItemCode(invProductListNew.get(i).getPrdID()));
                invProductListNew.get(i).setUomName(ItemsUOMTableAdapter.getSingleUomName(invProductListNew.get(i).getUomID()));
                if (languageManager.getLang().equals("en")) {
                    invProductListNew.get(i).setPrdName(RouteItemsTableAdapter.getSingleItemName(invProductListNew.get(i).getPrdID()));
                    invProductListNew.get(i).setBrdName(BrandTableAdapter.getBrandNameFromID(invProductListNew.get(i).getBrdID()));

                } else {
                    invProductListNew.get(i).setPrdName(RouteItemsTableAdapter.getSingleArabicItemName(invProductListNew.get(i).getPrdID()));
                    invProductListNew.get(i).setBrdName(BrandTableAdapter.getBrandNameArabicFromID(invProductListNew.get(i).getBrdID()));

                }


                ArrayList<InventoryProductDataModel> lista = new ArrayList<>();

                lista.addAll(InventoryProductDetailTable.getSingleInventoryProducts(transaction_id,invProductListNew.get(i).getPrdID(), locId, invProductListNew.get(i).getUomID()));
                if (lista.size() > 0) {
                    invProductListNew.get(i).setIsDone("Y");
                }else{
                    invProductListNew.get(i).setIsDone("N");
                }
//            ArrayList<InventoryProductDataModel> doneList = new ArrayList<>();
////          doneList.addAll(InventoryProductsTableAdapter.getSingleInventoryProducts2(pKey, outOfStockRvTempLists.get(i).getPrd_ID(), locId, outOfStockRvTempLists.get(i).getCpr_uom_ID()));
//            doneList.addAll(InventoryProductHeaderTable.getSingleInventoryProducts2(outOfStockRvTempLists.get(i).prd_ID, locId, outOfStockRvTempLists.get(i).cpr_uom_ID,transaction_id));
//            if (doneList.size() > 0) {
//                list.setCaseQty(doneList.get(0).getCase_qty());
//                invProductListNew.add(list);
//
//        }

//        for (int i = 0; i < outOfStockRvTempLists.size(); i++) {
//            InventoryProductArrayList list = new InventoryProductArrayList();
//            list.setIndex(i);
//            list.setPrdID(outOfStockRvTempLists.get(i).getPrd_ID());
//            list.setPrdCode(outOfStockRvTempLists.get(i).getPrd_code());
//            list.setBrdID(outOfStockRvTempLists.get(i).getBrd_ID());
//            list.setCatID(outOfStockRvTempLists.get(i).getCat_ID());
//            list.setSctID(outOfStockRvTempLists.get(i).getSct_ID());
//            list.setUomID(outOfStockRvTempLists.get(i).getCpr_uom_ID());
////            list.setUomName(outOfStockRvTempLists.get(i).getUom_name());
//
//
//            if (languageManager.getLang().equals("en")) {
//                list.setPrdName(RouteItemsTableAdapter.getSingleItemName(outOfStockRvTempLists.get(i).getPrd_ID()));
//            } else {
//                list.setPrdName(RouteItemsTableAdapter.getSingleArabicItemName(outOfStockRvTempLists.get(i).getPrd_ID()));
//            }
//
//            if (languageManager.getLang().equals("en")) {
//                list.setBrdName(BrandTableAdapter.getBrandNameFromID(outOfStockRvTempLists.get(i).getBrd_ID()));
//            } else {
//                list.setBrdName(BrandTableAdapter.getBrandNameArabicFromID(outOfStockRvTempLists.get(i).getBrd_ID()));
//            }
//
//
//            }
            }
            ItemListAdapters.notifyDataSetChanged();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }

    }

    private void setSpinnerBrand() {
        spinnerBrandList = new ArrayList<>();
        SpinnerDataModel model1 = new SpinnerDataModel();
        model1.setName(getString(R.string.select_brnd));
        model1.setId("0");
        spinnerBrandList.add(model1);

        ArrayList<BrandDataModel> brandList = new ArrayList<>(BrandTableAdapter.getAllBrandsWithCompitetor());
        for (int i = 0; i < brandList.size(); i++) {
            SpinnerDataModel model2 = new SpinnerDataModel();
            model2.setId(brandList.get(i).getBrd_id());
            if (languageManager.getLang().equals("en")) {
                model2.setName(brandList.get(i).getBrd_name());
            } else {
                model2.setName(brandList.get(i).getBrd_name_arabic());
            }


            spinnerBrandList.add(model2);
        }
        spinnerBrandAdapter = new SpinnerAdapter(CustomerInventoryActivity.this, spinnerBrandList);
        spBrand.setAdapter(spinnerBrandAdapter);
    }


    public ArrayList<InventoryProductArrayList> search(String searchkey) {
        ArrayList<InventoryProductArrayList> list = new ArrayList<>();
        for (int i = 0; i < invProductListNew.size(); i++) {
            InventoryProductArrayList model = invProductListNew.get(i);
            if (model.getPrdName().toLowerCase().contains(searchkey)) {
                list.add(model);
            }
        }
        if (searchkey.equals("")) {
            return invProductListNew;
        } else {
            if (list.size() > 0) {
                tvNodata.setVisibility(View.GONE);
            } else {
                tvNodata.setVisibility(View.VISIBLE);
            }
            return list;
        }
    }
//    private void initItemsRecylerView() {
//        rvItems= findViewById(R.id.rv_items);
//        setCustomerLayoutManager();
//        ItemListAdapters= new CustomerInventoryAdapter(this,invProductListNew);
//        rvItems.setAdapter(ItemListAdapters);
//    }

//    private void setCustomerLayoutManager() {
//        rvItems.setLayoutManager(
//                new LinearLayoutManager(
//                        this,
//                        LinearLayoutManager.VERTICAL,
//                        false
//                )
//        );
//    }

    private void filteredData() {

        if (!spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId().equals("0") || FilterTableAdapter.getAllFiltersForPage("Inventory", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("Inventory", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<InventoryProductArrayList> list = new ArrayList<>();
            for (int i = 0; i < invProductListNew.size(); i++) {
                InventoryProductArrayList model = invProductListNew.get(i);
                if (spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId().equals(model.getBrdID()) || isCategoryExists(model.getCatID()) || isSubCategoryExists(model.getSctID())) {
                    list.add(model);
                }
            }
            ItemListAdapters.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNodata.setVisibility(View.VISIBLE);
            } else {
                tvNodata.setVisibility(View.GONE);
            }
            if (FilterTableAdapter.getAllFiltersForPage("Inventory", getString(R.string.flt_type_cat)).size() > 0 ||
                    FilterTableAdapter.getAllFiltersForPage("Inventory", getString(R.string.flt_type_subcat)).size() > 0) {
                ivDot.setVisibility(View.VISIBLE);
            }
        } else {
            if (fromPage.equals(copPage)) {
                getProductData();
            } else {
                getHistoryData();
            }

            ItemListAdapters.updateList(invProductListNew);
            if (invProductListNew.size() == 0) {
                tvNodata.setVisibility(View.VISIBLE);
            } else {
                tvNodata.setVisibility(View.GONE);
            }
            ivDot.setVisibility(View.INVISIBLE);


        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("Inventory", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("Inventory", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void PlusPressed(int pos, int index, String value) {
        invProductListNew.get(index).setCaseQty(value);
        ItemListAdapters.notifyItemChanged(pos);
    }

    @Override
    public void MinusPressed(int pos, int index, String value) {
        invProductListNew.get(index).setCaseQty(value);
        ItemListAdapters.notifyItemChanged(pos);
    }

    @Override
    public void updateDoneFlag(int pos, int index) {
        invProductListNew.get(index).setIsDone("Y");
        ItemListAdapters.notifyItemChanged(pos);
    }

    @Override
    public void callPopup(InventoryProductArrayList inventoryProductArrayList,int pos,int index) {


        if(fromPage.equals(copPage)) {

            if (Integer.parseInt(invProductListNew.get(pos).getCaseQty()) > 0) {
                CustomerInventoryFragment dialog = new CustomerInventoryFragment();
                Bundle bundle = new Bundle();
                bundle.putSerializable("model", inventoryProductArrayList);
                bundle.putString("transID", transaction_id);
                bundle.putString("cusID", customer_id);
                bundle.putString("brdID", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                bundle.putString("brdName", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getName());
                bundle.putString("locId", locId);
                bundle.putString("locName", locName);
                bundle.putString("fromPage", fromPage);
                bundle.putInt("pos", pos);
                bundle.putInt("index", index);
                dialog.setArguments(bundle);
                dialog.show(getSupportFragmentManager(), "AddItemDetail");
            }
        }else if(fromPage.equals("ah")){
            int doneList = InventoryProductDetailTable.getSingleData(locId,invProductListNew.get(pos).getPrdID(),invProductListNew.get(pos).getUomID(),transaction_id);

                if(doneList> 0){
                    CustomerInventoryFragment dialog = new CustomerInventoryFragment();
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("model", inventoryProductArrayList);
                    bundle.putString("transID", transaction_id);
                    bundle.putString("cusID", customer_id);
                    bundle.putString("brdID", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                    bundle.putString("brdName", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getName());
                    bundle.putString("locId", locId);
                    bundle.putString("locName", locName);
                    bundle.putString("fromPage", fromPage);
                    bundle.putInt("pos", pos);
                    bundle.putInt("index", index);
                    dialog.setArguments(bundle);
                    dialog.show(getSupportFragmentManager(), "AddItemDetail");
                }else {

                }


        }

    }

    @Override
    public void confirm() {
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


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("confirm")) {
            saveData();
            finish();
        }
        else if(String.valueOf(tag).equals("back")){
            progressBar.setCancelable(false);
            progressBar.show();

            ExecutorService executor = Executors.newSingleThreadExecutor();
            executor.execute(() -> {
                // Background thread
                for (int i = 0; i < outOfStockRvTempLists.size(); i++) {
                    ArrayList<InventoryProductDataModel> doneList = new ArrayList<>();
                    doneList.addAll(InventoryProductHeaderTable.getSingleHeader(
                            locId,
                            outOfStockRvTempLists.get(i).getPrd_ID(),
                            outOfStockRvTempLists.get(i).getCpr_uom_ID(),
                            transaction_id));

                    if (doneList.size() <= 0) {
                        InventoryProductDetailTable.deleteItem(
                                locId,
                                outOfStockRvTempLists.get(i).getPrd_ID(),
                                outOfStockRvTempLists.get(i).getCpr_uom_ID(),
                                transaction_id);
                    }
                }

                // Back to main thread to update UI
                runOnUiThread(() -> {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    finish();
                });
            });

//            progressBar.setCancelable(false);
//            progressBar.show();
//            for (int i = 0; i < outOfStockRvTempLists.size(); i++) {
//                ArrayList<InventoryProductDataModel> doneList = new ArrayList<>();
//                doneList.addAll(InventoryProductHeaderTable.getSingleHeader(locId,outOfStockRvTempLists.get(i).getPrd_ID(),outOfStockRvTempLists.get(i).getCpr_uom_ID(),transaction_id));
//
//                if(doneList.size() <= 0){
//                    InventoryProductDetailTable.deleteItem(locId,outOfStockRvTempLists.get(i).getPrd_ID(),outOfStockRvTempLists.get(i).getCpr_uom_ID(),transaction_id);
//                }
//            }
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
//            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public void saveData() {
        long pKey1 = 0;
        InventoryHeaderDataModel chmodel = new InventoryHeaderDataModel();
        chmodel.setTransactionID(transaction_id);
        chmodel.setCusId(customer_id);
        chmodel.setUsrId(LoginSharedPref.getUsrId());
        chmodel.setLocId(locId);
        chmodel.setLocName(locName);
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            chmodel.setMode(Variables.ONLINE);
        } else {
            chmodel.setMode(Variables.OFFLINE);
        }
        pKey1 = InventoryHeaderTableAdapter.insertNewInventoryHeader(chmodel);
        String headerkey = InventoryHeaderTableAdapter.getSingleId(transaction_id);
        if (Integer.parseInt(headerkey) > 0) {
            InventoryLocationTable.insertAllInventoryLocation(headerkey, chmodel);

            String locHeaderKey = InventoryLocationTable.getSingleId(transaction_id,locId);

            String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(customer_id)
                    + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + headerkey;

            InventoryHeaderTableAdapter.updateInventoryNumber(Integer.parseInt(headerkey), orderNumber);

            ArrayList<InventoryProductDataModel> model = new ArrayList<>();
            for (int i = 0; i < invProductListNew.size(); i++) {
                if (!((invProductListNew.get(i).getCaseQty().equals("0")))) {
                    InventoryProductDataModel list = new InventoryProductDataModel();
                    list.setPrd_id(invProductListNew.get(i).getPrdID());
                    list.setPrd_cat_ID(invProductListNew.get(i).getCatID());
                    list.setPrd_sct_ID(invProductListNew.get(i).getSctID());
                    list.setPrd_brd_ID(invProductListNew.get(i).getBrdID());
                    list.setUomId(invProductListNew.get(i).getUomID());
                    list.setCase_qty(invProductListNew.get(i).getCaseQty());
                    list.setPrd_loc_id(locId);
                    list.setTransactionId(transaction_id);
                    model.add(list);
                }
            }
            InventoryProductHeaderTable.insertAllInventoryPrdHeaderData(model, locHeaderKey);


        }

    }
    public ArrayList<InventoryProductArrayList> filter(String searchKey) {
        ArrayList<InventoryProductArrayList> list = new ArrayList<>();
        for (int i = 0; i < invProductListNew.size(); i++) {
            InventoryProductArrayList model = invProductListNew.get(i);
            if (model.getPrdCode().toLowerCase().contains(searchKey)||(model.getBrdName().toLowerCase().contains(searchKey))) {
                list.add(model);
            }
        }
        return list;
    }
}