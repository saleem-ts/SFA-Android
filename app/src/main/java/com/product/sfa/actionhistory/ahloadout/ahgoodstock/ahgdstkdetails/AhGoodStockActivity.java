package com.product.sfa.actionhistory.ahloadout.ahgoodstock.ahgdstkdetails;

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
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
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
import com.product.sfa.utils.sqlite.model.LoadOutDetailsDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import java.util.ArrayList;

public class AhGoodStockActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,Print.PrintCallBack {

    private AhGoodStockActivity activity;
    private ArrayList<VanGoodStockArrayList> itemList = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack, ivSearch,ivClear,ivDot,ivFilter,ivMenu;
    RelativeLayout rlTitle,rlBack;
    EditText etSearch;
    TextView tvActivityTitle;
    View albView,albView2;
    TextView tvNoData,tvId,tvDate,tvTime;
    private AhGoodStockAdapter ahGoodStockAdapter;
    public ProgressBar progressBar;
    RelativeLayout rlPdf;
    CardView cvPdf;
    String id,date,time,headerId;
    Handler handler = new Handler();
    LanguageManager languageManager;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            LoadOutDetailsTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            FilterTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ah_good_stock);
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
        FilterTableAdapter.clearAllFiltersForPage("LoadOutGSHistory");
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
            ArrayList<LoadOutDetailsDataModel> loadList = new ArrayList<>();
            loadList.addAll(LoadOutDetailsTableAdapter.getAllLoadOutGdStkDataForAction(id));
            for (int i = 0; i < loadList.size(); i++) {
                VanGoodStockArrayList model = new VanGoodStockArrayList();
                if(languageManager.getLang().equals("en")){
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(loadList.get(i).getItem_id()));}
                else {
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(loadList.get(i).getItem_id()));
                }
                model.setItem_id(loadList.get(i).getItem_id());
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(loadList.get(i).getItem_id()));
                model.setSpec(RouteItemsTableAdapter.getSpecValue(loadList.get(i).getItem_id()));

                model.setCatId(loadList.get(i).getCatID());
                model.setSubCatId(loadList.get(i).getSubCatID());
    //            model.setQuantity("0");
                model.setCase_qty(loadList.get(i).getCurr_stk_case_qty());
                model.setCase_uom(loadList.get(i).getCurr_stk_case_uom());
                model.setPiece_qty(loadList.get(i).getCurr_stk_piece_qty());
                model.setPiece_uom(loadList.get(i).getCurr_stk_piece_uom());
                model.setCsEndStock(loadList.get(i).getEnd_Stk_case_qty());
                model.setCsEndStockUom(loadList.get(i).getEnd_Stk_case_uom());
                model.setPcEndStock(loadList.get(i).getEnd_Stk_piece_qty());
                model.setPcEndStockUom(loadList.get(i).getEnd_Stk_piece_uom());
                model.setCsOffload(loadList.get(i).getOffload_case_qty());
                model.setCsOffloadUom(loadList.get(i).getOffload_case_uom());
                model.setPcOffload(loadList.get(i).getOffload_piece_qty());
                model.setPcOffloadUom(loadList.get(i).getOffload_piece_uom());
                model.setCsAdjQty(loadList.get(i).getAdj_case_qty());
                model.setCsAdjQtyUom(loadList.get(i).getAdj_case_uom());
                model.setPcAdjQty(loadList.get(i).getAdj_piece_qty());
                model.setPcAdjQtyUom(loadList.get(i).getAdj_piece_uom());
                model.setExcessQty(loadList.get(i).getExcessQty());
                model.setWeighingItem(loadList.get(i).getWeighing());

    //            LoadOutDetailsDataModel model = new LoadOutDetailsDataModel();
    //            if(languageManager.getLang().equals("en")){
    //            model.setItemName(RouteItemsTableAdapter.getSingleItemName(loadList.get(i).getItem_id()));}
    //            else {
    //            model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(loadList.get(i).getItem_id()));}
    //
    //            model.setCurr_stk_case_qty(loadList.get(i).getCurr_stk_case_qty());
    //            model.setCurr_stk_piece_qty(loadList.get(i).getCurr_stk_piece_qty());
    //            model.setEnd_Stk_case_qty(loadList.get(i).getEnd_Stk_case_qty());
    //            model.setEnd_Stk_piece_qty(loadList.get(i).getEnd_Stk_piece_qty());
    //            model.setOffload_case_qty(loadList.get(i).getOffload_case_qty());
    //            model.setOffload_piece_qty(loadList.get(i).getOffload_piece_qty());
    //            model.setAdj_case_qty(loadList.get(i).getAdj_case_qty());
    //            model.setAdj_piece_qty(loadList.get(i).getAdj_piece_qty());
    //            model.setBal_stk_case_qty(loadList.get(i).getBal_stk_case_qty());
    //            model.setBal_stk_piece_qty(loadList.get(i).getBal_stk_piece_qty());
    //            model.setCatID(loadList.get(i).getCatID());
    //            model.setSubCatID(loadList.get(i).getSubCatID());
                itemList.add(model);
            }
            ahGoodStockAdapter.notifyDataSetChanged();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(itemList.size()>0){
                tvNoData.setVisibility(View.GONE);
            }
            else{
                tvNoData.setVisibility(View.VISIBLE);
            }

            tvId.setText(headerId);
            tvDate.setText(date);
            tvTime.setText(time);
            setCategorySpinner();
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
        rlTitle = albView.findViewById(R.id.rl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        ivMenu = albView.findViewById(R.id.iv_menu);
        rlBack = albView.findViewById(R.id.rl_back);
//        rlPdf = albView.findViewById(R.id.rl_pdf);
//        cvPdf = albView.findViewById(R.id.cv_pdf);
        tvId = findViewById(R.id.tv_transaction_id_ah_good_stock);
        tvTime = findViewById(R.id.tv_time_ah_good_stock);
        tvDate = findViewById(R.id.tv_date_ah_good_stock);
        tvActivityTitle = findViewById(R.id.tv_activity_title);
        tvNoData = findViewById(R.id.tv_nodata_ah_good_stock);
        ivSearch = findViewById(R.id.iv_search_ah_good_stock);
        etSearch = findViewById(R.id.et_search_ah_good_stock);
        ivClear = findViewById(R.id.iv_clear_ah_good_stock);
        ivDot = findViewById(R.id.iv_greendot_ah_good_stock);
        ivFilter = findViewById(R.id.iv_filter_ah_good_stock);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);

        new DismissKeyboard(this, findViewById(R.id.rl_ah_good_stock));

    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.AH_Load_Out_Good_Stock));
        ivMenu.setVisibility(View.VISIBLE);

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

        categoryAdapter = new SpinnerAdapter(AhGoodStockActivity.this, categoryList);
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

        subCatAdapter = new SpinnerAdapter(AhGoodStockActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }

    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_ah_good_stock);
        setCustomerLayoutManager();
        ahGoodStockAdapter = new AhGoodStockAdapter(this, itemList,headerId);
        rvItems.setAdapter(ahGoodStockAdapter);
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
        ahGoodStockAdapter.notifyDataSetChanged();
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
                    ahGoodStockAdapter.updateList(filter(editable.toString().toLowerCase()));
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
    //        rlPdf.setOnClickListener(v -> {
    //            cvPdf.setVisibility(View.VISIBLE);
    //        });
            ivFilter.setOnClickListener(v -> {
                //dl_filter.openDrawer(GravityCompat.END);
                Intent intent = new Intent(this, FilterActivity.class);
                intent.putExtra("fromPage","LoadOutGSHistory");
                intent.putExtra("customer_id","0");
                intent.putExtra("transaction_id","0");
                startActivity(intent);

            });
            ivMenu.setOnClickListener(v -> {

                PopupMenu menuObject = new PopupMenu(this, v);
                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    menuObject.inflate(R.menu.pdf_menu);

                }else{
                    menuObject.inflate(R.menu.print_menu);
                }
                //menuObject.inflate(R.menu.pdf_menu);

                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {
                            case R.id.pdf:
                                if (LoginSharedPref.getEnablePrinterInvMode().equals("pdf")){
                                    Intent intent = new Intent(AhGoodStockActivity.this, PdfCreatorActivity.class);
                                    intent.putExtra("pkey",id);
                                    intent.putExtra("custid","1");
                                    intent.putExtra("pageFlag","loadoutg");
                                    startActivity(intent);
                                }
                                else{
                                    printerlist.clear();
                                    printerlist.addAll(PrinterTableAdapter.getPrinterDetails("DP"));
                                    if (printerlist.size() == 1) {
                                        if (printerlist.get(0).getPrinterModel().equals("6824")) {
                                            progressBar.setCancelable(false);
                                            progressBar.setTitle("");
                                            progressBar.setDescription(getResources().getString(R.string.Printing_LoadOut_Good_Stock));
                                            progressBar.show();
                                            Print print = new Print(AhGoodStockActivity.this, id, "",activity, "duplicate", printerlist.get(0).getMacID(), "LoadOutReport");
                                            print.printData();
                                        }
                                    }
                                    else
                                    {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_DP_Added),
                                                getResources().getString(R.string.ok), "", "", null);
                                    }
                                }

                                return true;
                        }
                        return true;
                    }
                });
                menuObject.show();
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    public ArrayList<VanGoodStockArrayList> filter (String searchKey){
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

        if (FilterTableAdapter.getAllFiltersForPage("LoadOutGSHistory", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("LoadOutGSHistory", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
//                list.clear();
            for (int i = 0; i < itemList.size(); i++) {
                VanGoodStockArrayList model = itemList.get(i);
                if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatId())) {
                    list.add(model);
                }
            }
            ahGoodStockAdapter.updateList(list);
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
            ahGoodStockAdapter.updateList(itemList);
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

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("LoadOutGSHistory", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("LoadOutGSHistory", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }
    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            VanGoodStockArrayList model = itemList.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            }else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
                if (catId.equals(model.getCatId())) {
                    list.add(model);
                }
            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatId())) {
                    list.add(model);
                }
            }
        }
        ahGoodStockAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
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