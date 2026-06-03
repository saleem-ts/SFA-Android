package com.product.sfa.actionhistory.loadtransfer.gdheader.gddetails;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.FilterActivity;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.R;
import com.product.sfa.inventory.loadtransfer.LoadTransferGdFragment;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferAdapter;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import java.util.ArrayList;

public class AhLoadTransferGdDetailActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<VanGoodStockArrayList> itemList = new ArrayList<>();
    private ArrayList<StockDataModel> StockList = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack, ivSearch, ivClear;
    ImageView ivDot, ivFilter;
    Button btnConfirm, btnApproval;
    RelativeLayout rlTitle, rlBack;
    EditText etSearch;
    String isPage, Id;
    TextView tvTitle, tvNoData;
    View albView, albView2;
    private LogFile logFile;
    String comment1;
    Bitmap SignImageBitmap;
    private AhLoadTransferDetailGdAdapter ahLoadTransferDetailGdAdapter;
    public ProgressBar progressBar;
    Handler handler = new Handler();
    LanguageManager languageManager;
    //    LoadTransferGdFragment loadTransferGdFragment;
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    String page="GD";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            LoadOutDetailsTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            FilterTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ah_load_request_detail);
            cast();
            getIntentValues();
            initValuesToViews();
            initCustomerRecyclerView();
            getGoodTransferData();

            listener();
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
//        showAlertDialog("Alert", "Do you want to exit", "Yes", "No", "back");
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("id")) {
            Id = getIntent().getStringExtra("id");
//            page = getIntent().getStringExtra("page");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        Id = savedInstanceState.getString("id");
//        page = savedInstanceState.getString("page");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("id", Id);
//        outState.putString("page", page);
    }

    private void getGoodTransferData() {
        try{
            ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
            list = LoadOutDetailsTableAdapter.getConfirmData(String.valueOf(Id));
            for (int i = 0; i < list.size(); i++) {
                VanGoodStockArrayList model = new VanGoodStockArrayList();
                if (languageManager.getLang().equals("en")) {
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItem_id()));
                } else {
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItem_id()));
                }
                model.setArabicItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItem_id()));
                model.setItem_id(list.get(i).getItem_id());
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItem_id()));
                model.setSpec(RouteItemsTableAdapter.getSpecValue(list.get(i).getItem_id()));
                model.setCatId(list.get(i).getCatId());
                model.setSubCatId(list.get(i).getSubCatId());

                model.setCurntStkUomH(list.get(i).getCurntStkUomH());
                model.setCurntStkQtyH(list.get(i).getCurntStkQtyH());
                model.setBalVanUomH(list.get(i).getBalVanUomH());
                model.setBalVanHQty(list.get(i).getBalVanHQty());

                model.setCurntStkUomL(list.get(i).getCurntStkUomL());
                model.setCurntStkQtyL(list.get(i).getCurntStkQtyL());
                model.setBalVanUomL(list.get(i).getBalVanUomL());
                model.setBalVanLQty(list.get(i).getBalVanLQty());

                model.setOffloadUomH(list.get(i).getOffloadUomH());
                model.setOffloadUomL(list.get(i).getOffloadUomL());
                model.setOffloadHQty(list.get(i).getOffloadHQty());
                model.setOffloadLQty(list.get(i).getOffloadLQty());

                model.setIndex(String.valueOf(i));

                itemList.add(model);
            }
            ahLoadTransferDetailGdAdapter.notifyDataSetChanged();
            setCategorySpinner();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        albView2 = findViewById(R.id.rl_transaction_details);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = findViewById(R.id.iv_search_load_transfer);
        etSearch = findViewById(R.id.et_search_load_transfer);
        ivClear = findViewById(R.id.iv_clear_load_transfer);
        btnConfirm = findViewById(R.id.btn_confirm_load_transfer);
        btnApproval = findViewById(R.id.btn_Send_load_transfer);
        ivDot = findViewById(R.id.iv_greendot_load_transfer);
        tvNoData = findViewById(R.id.tv_nodata_load_transfer);
        ivFilter = findViewById(R.id.iv_filter_load_transfer);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        rlTitle = albView.findViewById(R.id.rl_title);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);


        new DismissKeyboard(this, findViewById(R.id.dl_load_transfer));
    }

    private void setCategorySpinner() {
        try{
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

            categoryAdapter = new SpinnerAdapter(AhLoadTransferGdDetailActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setsubCatSpinner() {
        try{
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

            subCatAdapter = new SpinnerAdapter(AhLoadTransferGdDetailActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initValuesToViews() {
        tvTitle.setText(String.format(getText(R.string.load_transfer) + "  " + getText(R.string.good_stock)));
        btnConfirm.setVisibility(View.INVISIBLE);
        btnApproval.setVisibility(View.INVISIBLE);
    }

    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_load_transfer);
        setCustomerLayoutManager();
        ahLoadTransferDetailGdAdapter = new AhLoadTransferDetailGdAdapter(this, itemList,Id,page);
        rvItems.setAdapter(ahLoadTransferDetailGdAdapter);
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
        try{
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
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void spinnerFilter(String catId, String subCatId) {
        try{
            ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
            for (int i = 0; i < itemList.size(); i++) {
                VanGoodStockArrayList model = itemList.get(i);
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
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    public ArrayList<VanGoodStockArrayList> filter(String searchKey) {
        ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            VanGoodStockArrayList model = itemList.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey) || model.getItemCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void filteredData() {
        try{
            if (FilterTableAdapter.getAllFiltersForPage("LoadTransferGSHistory", getString(R.string.flt_type_cat)).size() > 0 ||
                    FilterTableAdapter.getAllFiltersForPage("LoadTransferGSHistory", getString(R.string.flt_type_subcat)).size() > 0) {
                ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
    //                list.clear();
                for (int i = 0; i < itemList.size(); i++) {
                    VanGoodStockArrayList model = itemList.get(i);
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
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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