package com.product.sfa.actionhistory.ahloadout.ahbadstock.ahbadstkdetails;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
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
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.FilterActivity;
import com.product.sfa.Print;
import com.product.sfa.R;
import com.product.sfa.actionhistory.ahloadout.ahbadstock.AhBadStkHeaderActivity;
import com.product.sfa.inventory.vanstock.badstock.VanBadStockArrayList;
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
import com.product.sfa.utils.sqlite.adapter.LoadOutBadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import java.util.ArrayList;

public class AhBadStockActivity extends AppCompact   implements CustomAlertDialog.OnAlertButtonClickListeners, Print.PrintCallBack {


    private ArrayList<VanBadStockArrayList> itemList = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack, ivSearch,ivClear,ivDot,ivFilter,ivMenu;
    RelativeLayout rlTitle,rlPdf,rlBack;
    CardView cvPdf;
    EditText etSearch;
    TextView tvActivityTitle,tvNoData,tvId,tvDate,tvTime,tvTitle;
    View albView,albView2;
    Button btnConfirm;
    private AhBadStockAdapter ahBadStockAdapter;
    public ProgressBar progressBar;
    String id,date,time,headerId;
    Handler handler = new Handler();
    LanguageManager languageManager;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    private static AhBadStkHeaderActivity activity;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    private LogFile logFile;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            LoadOutBadDetailsTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            FilterTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ah_bad_stock_new);
            cast();
            getIntentValues();
            initValuesToViews();
            initCustomerRecyclerView();
            getcustomerdata();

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
        FilterTableAdapter.clearAllFiltersForPage("LoadOutBSHistory");
        finish();
//        showAlertDialog("Alert", "Do you want to exit", "Yes", "No", "back");
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("id")) {
            id = getIntent().getStringExtra("id");
            date = getIntent().getStringExtra("date");
            time = getIntent().getStringExtra("time");
            headerId = getIntent().getStringExtra("headerId");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        id = savedInstanceState.getString("id");
        date = savedInstanceState.getString("date");
        time = savedInstanceState.getString("time");
        headerId = savedInstanceState.getString("headerId");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("id", id);
        outState.putString("date", date);
        outState.putString("time", time);
        outState.putString("headerId", headerId);
    }


    private void getcustomerdata() {
        try{
            itemList.clear();
            ArrayList<VanBadStockArrayList> loadList = new ArrayList<>();
            loadList.addAll(LoadOutBadDetailsTableAdapter.getAllLoadOutBdStkDataForAction(id));
            for (int i = 0; i < loadList.size(); i++) {
                VanBadStockArrayList model = new VanBadStockArrayList();
                if(languageManager.getLang().equals("en")){
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(loadList.get(i).getItem_id()));}
                else {
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(loadList.get(i).getItem_id()));}
                model.setItem_id(loadList.get(i).getItem_id());
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(loadList.get(i).getItem_id()));
                model.setUpc(loadList.get(i).getUpc());
                model.setCase_qty(loadList.get(i).getCase_qty());
                model.setCase_uom(loadList.get(i).getCase_uom());
                model.setPiece_qty(loadList.get(i).getPiece_qty());
                model.setPiece_uom(loadList.get(i).getPiece_uom());
                model.setCsOffloadQty(loadList.get(i).getCsOffloadQty());
                model.setCsOffloadUom(loadList.get(i).getCsOffloadUom());
                model.setPcOffloadQty(loadList.get(i).getPcOffloadQty());
                model.setPcOffloadUom(loadList.get(i).getPcOffloadUom());
                model.setCsAdjQty(loadList.get(i).getCsAdjQty());
                model.setCsAdjUom(loadList.get(i).getCsAdjUom());
                model.setPcAdjQty(loadList.get(i).getPcAdjQty());
                model.setPcAdjUom(loadList.get(i).getPcAdjUom());
                model.setCatId(loadList.get(i).getCatId());
                model.setSubCatId(loadList.get(i).getSubCatId());
                model.setExcessQty(loadList.get(i).getExcessQty());
                model.setSpec(RouteItemsTableAdapter.getSpecValue(loadList.get(i).getItem_id()));

                itemList.add(model);
            }
            ahBadStockAdapter.notifyDataSetChanged();

            if(itemList.size()>0){
                tvNoData.setVisibility(View.GONE);
            }
            else{
                tvNoData.setVisibility(View.VISIBLE);
            }
    //        if (progressBar.isShowing()) {
    //            progressBar.dismiss();
    //        }
    //        tvId.setText(headerId);
    //        tvDate.setText(date);
    //        tvTime.setText(time);
    //        setCategorySpinner();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        albView2 = findViewById(R.id.rl_transaction_details);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = findViewById(R.id.iv_search_bad_stock);
        etSearch = findViewById(R.id.et_search_bad_stock);
        ivClear = findViewById(R.id.iv_clear_bad_stock);
        btnConfirm = findViewById(R.id.btn_confirm_bad_stock);
        ivDot = findViewById(R.id.iv_greendot_bad_stock);
        tvNoData = findViewById(R.id.tv_nodata_loadout_bs);
        ivFilter = findViewById(R.id.iv_filter_bad_stock);
        rlTitle = albView.findViewById(R.id.rl_title);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        logFile = new LogFile(this);

        new DismissKeyboard(this, findViewById(R.id.rl_transaction_selection_bad_stock));

        languageManager = new LanguageManager(this);

    }
    private void setCategorySpinner() {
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

        categoryAdapter = new SpinnerAdapter(AhBadStockActivity.this, categoryList);
        categorySpinner.setAdapter(categoryAdapter);

    }

    private void setsubCatSpinner() {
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

        subCatAdapter = new SpinnerAdapter(AhBadStockActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }
    private void initValuesToViews() {
        tvTitle.setText(getText(R.string.AH_Load_Out_Bad_Stock));
//        ivMenu.setVisibility(View.VISIBLE);
    }

    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_bad_stock);
        setCustomerLayoutManager();
        ahBadStockAdapter = new AhBadStockAdapter(this, itemList,headerId);
        rvItems.setAdapter(ahBadStockAdapter);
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
        ahBadStockAdapter.notifyDataSetChanged();
    }

    private void listener() {

        rlBack.setOnClickListener(view -> {
            finish();
        });
//
    }
    public ArrayList<VanBadStockArrayList> filter (String searchKey){
        ArrayList<VanBadStockArrayList> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            VanBadStockArrayList model = itemList.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey) || model.getItemCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void filteredData() {

        if (FilterTableAdapter.getAllFiltersForPage("LoadOutBSHistory", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("LoadOutBSHistory", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<VanBadStockArrayList> list = new ArrayList<>();
//                list.clear();
            for (int i = 0; i < itemList.size(); i++) {
                VanBadStockArrayList model = itemList.get(i);
                if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatId())) {
                    list.add(model);
                }
            }
            ahBadStockAdapter.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            ivDot.setVisibility(View.VISIBLE);
        }
        else {
            ahBadStockAdapter.updateList(itemList);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(itemList.size() == 0){
                tvNoData.setVisibility(View.VISIBLE);
            }else{
                tvNoData.setVisibility(View.GONE);
            }
            ivDot.setVisibility(View.INVISIBLE);

        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("LoadOutBSHistory", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("LoadOutBSHistory", getString(R.string.flt_type_subcat));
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
    public void OnSuccessPrinting(String msg) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.alert),msg, getResources().getString(R.string.ok),
                        "", "","");
            }
        });
    }

    @Override
    public void OnErrorPrinting(String msg) {
        runOnUiThread(new Runnable(){
            @Override
            public void run(){
                if(progressBar.isShowing()){
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.alert),msg, getResources().getString(R.string.ok),
                        "", "","");
            }
        });
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}