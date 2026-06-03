package com.product.sfa.actionhistory.invreconfirmation.invrecondetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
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
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class InvReconfirmationDetailAhActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners{

    private ArrayList<InvReconfirmDataModel> itemList = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack, ivSearch, ivClear, ivDot, ivFilter, ivMenu;
    RelativeLayout rlTitle, rlBack;
    EditText etSearch;
    TextView tvActivityTitle, tvCurrstk, tvOffLoad, tvBalance, tvQTY;
    View albView;
    TextView tvNoData;
    private AhInvReconfirmationDetailAdapter ahLoadTransferDetailGdAdapter;
    String id, page;
    Handler handler = new Handler();
    public ProgressBar progressBar;
    LanguageManager languageManager;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();

    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            InvReconfirmationDetailTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            FilterTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_inv_reconfirmation_detail_ah);
            cast();
            getIntentValues();
            initValuesToViews();
            initCustomerRecyclerView();
            getInvReconfirmationDetailData();

            listener();
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok),  "","","");

        }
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
    public void onBackPressed() {
        FilterTableAdapter.clearAllFiltersForPage("LoadTransferGSHistory");
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("id")) {
            id = getIntent().getStringExtra("id");
            page = getIntent().getStringExtra("page");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        id = savedInstanceState.getString("id");
        page = savedInstanceState.getString("page");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("id", id);
        outState.putString("page", page);
    }

    private void getInvReconfirmationDetailData() {
        try {
            itemList.clear();
            ArrayList<InvReconfirmDataModel> loadList = new ArrayList<>();
            loadList.addAll(InvReconfirmationDetailTableAdapter.getAllInvReconfirmationDetails(id));
            for (int i = 0; i < loadList.size(); i++) {
                InvReconfirmDataModel model = new InvReconfirmDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(loadList.get(i).getItmId()));
                } else {
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(loadList.get(i).getItmId()));
                }
                model.setItmId(loadList.get(i).getItmId());
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(loadList.get(i).getItmId()));
                model.setCurrStkHUom(loadList.get(i).getCurrStkHUom());
                model.setCurrStkLUom(loadList.get(i).getCurrStkLUom());
                model.setCurrStkHUomQty(loadList.get(i).getCurrStkHUomQty());
                model.setCurrStkLUomQty(loadList.get(i).getCurrStkLUomQty());
                model.setPhyHUom(loadList.get(i).getPhyHUom());
                model.setPhyLUom(loadList.get(i).getPhyLUom());
                model.setPhyHQty(loadList.get(i).getPhyHQty());
                model.setPhyLQty(loadList.get(i).getPhyLQty());
                model.setDescHUom(loadList.get(i).getDescHUom());
                model.setDescLUom(loadList.get(i).getDescLUom());
                model.setDescHQty(loadList.get(i).getDescHQty());
                model.setDescLQty(loadList.get(i).getDescLQty());
                model.setCatId(loadList.get(i).getCatId());
                model.setSubCatId(loadList.get(i).getSubCatId());
                model.setNewlyAdded(loadList.get(i).getNewlyAdded());
                model.setSpec(RouteItemsTableAdapter.getSpecUsingItemCode(loadList.get(i).getItmId()));
                model.setWeighing_item(loadList.get(i).getWeighing_item());

                itemList.add(model);
            }
            ahLoadTransferDetailGdAdapter.notifyDataSetChanged();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (itemList.size() > 0) {
                tvNoData.setVisibility(View.GONE);
            } else {
                tvNoData.setVisibility(View.VISIBLE);
            }
            setCategorySpinner();
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok),  "","","");

        }
    }


    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        ivMenu = albView.findViewById(R.id.iv_menu);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search_load_request_detail);
        etSearch = findViewById(R.id.et_search_load_request_detail);
        ivClear = findViewById(R.id.iv_clear_load_request_detail);
        tvNoData = findViewById(R.id.tv_nodata_load_request_detail);
        ivFilter = findViewById(R.id.iv_filter_load_request_detail);
        ivDot = findViewById(R.id.iv_greendot_load_request_detail);
        tvCurrstk = findViewById(R.id.tv_currstock);
        tvOffLoad = findViewById(R.id.tv_offload_qty);
        tvBalance = findViewById(R.id.fin_qty);
        tvQTY = findViewById(R.id.rec_qty);
        rlTitle = albView.findViewById(R.id.rl_title);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        progressBar = new ProgressBar(this);
        new DismissKeyboard(this, findViewById(R.id.rl_load_request_detail_history));
        languageManager = new LanguageManager(this);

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

            categoryAdapter = new SpinnerAdapter(InvReconfirmationDetailAhActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok),  "","","");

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

            subCatAdapter = new SpinnerAdapter(InvReconfirmationDetailAhActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok),  "","","");

        }
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.AH_Inv_Reconfirmation);
        ivMenu.setVisibility(View.INVISIBLE);
        String s= LoginSharedPref.getIsSystemStkEnable();
        if (LoginSharedPref.getIsSystemStkEnable().equals("N")){
            tvCurrstk.setVisibility(View.INVISIBLE);
            tvBalance.setVisibility(View.INVISIBLE);
        }
        else{
            tvCurrstk.setVisibility(View.VISIBLE);
            tvBalance.setVisibility(View.VISIBLE);
        }
    }

    private void initCustomerRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items_load_request_detail);
            setCustomerLayoutManager();
            ahLoadTransferDetailGdAdapter = new AhInvReconfirmationDetailAdapter(this, itemList, id);
            rvItems.setAdapter(ahLoadTransferDetailGdAdapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok),  "","","");

        }
    }


    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData() {
        itemList.clear();
        ahLoadTransferDetailGdAdapter.notifyDataSetChanged();
    }

    private void listener() {
        try {

            rlBack.setOnClickListener(view -> {
                finish();
            });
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
                    ahLoadTransferDetailGdAdapter.updateList(filter(editable.toString().toLowerCase()));
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });

            ivFilter.setOnClickListener(v -> {
                //dl_filter.openDrawer(GravityCompat.END);
                Intent intent = new Intent(this, FilterActivity.class);
                intent.putExtra("fromPage", "LoadTransferGSHistory");
                intent.putExtra("customer_id", "0");
                intent.putExtra("transaction_id", "0");
                startActivity(intent);

            });
            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    setsubCatSpinner();

                    spinnerFilter(categoryList.get(position).getId(), "");
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId());
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok),  "","","");

        }

    }

    private void spinnerFilter(String catId, String subCatId) {
        try {
            ArrayList<InvReconfirmDataModel> list = new ArrayList<>();
            for (int i = 0; i < itemList.size(); i++) {
                InvReconfirmDataModel model = itemList.get(i);
                if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                    list.add(model);
                } else if (!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))) {
                    if (catId.equals(model.getCatId())) {
                        list.add(model);
                    }
                } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                    if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatId())) {
                        list.add(model);
                    }
                }
            }
            ahLoadTransferDetailGdAdapter.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok),  "","","");

        }
    }

    public ArrayList<InvReconfirmDataModel> filter(String searchKey) {
        ArrayList<InvReconfirmDataModel> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            InvReconfirmDataModel model = itemList.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey) || model.getItemCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void filteredData() {

        if (FilterTableAdapter.getAllFiltersForPage("LoadTransferGSHistory", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("LoadTransferGSHistory", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<InvReconfirmDataModel> list = new ArrayList<>();
//                list.clear();
            for (int i = 0; i < itemList.size(); i++) {
                InvReconfirmDataModel model = itemList.get(i);
                if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatId())) {
                    list.add(model);
                }
            }
            ahLoadTransferDetailGdAdapter.updateList(list);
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
            ahLoadTransferDetailGdAdapter.updateList(itemList);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (itemList.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            ivDot.setVisibility(View.INVISIBLE);

        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("LoadTransferGSHistory", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("LoadTransferGSHistory", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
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