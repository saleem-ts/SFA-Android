package com.product.sfa.actionhistory.loadin.loadindetails;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Build;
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
import com.product.sfa.FilterActivity;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.Print;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsArrayList;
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
import com.product.sfa.utils.sqlite.adapter.LoadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class LoadInDetailsHistoryActivity extends AppCompact implements  CustomAlertDialog.OnAlertButtonClickListeners,Print.PrintCallBack {
    private ArrayList<LoadInDetailsArrayList> item_list = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack, ivSearch, ivClear, ivDot, ivFilter, ivMenu;
    RelativeLayout rlTitle,rlBack;
    EditText etSearch;
    TextView tvTransactionId, tvActivityTitle, tvDate, tvTime, tvNoData;
    View albView, albView2;
    private LoadInDetailsHistoryAdapter loadInDetailsHistoryAdapter;
    public ProgressBar progressBar;
    String lih_id, transaction_id, date, time,batchId;
    RelativeLayout rlPdf;
    CardView cvPdf;
    Handler handler = new Handler();
    LanguageManager languageManager;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    private static LoadInDetailsHistoryActivity activity;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            LoadDetailsTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            FilterTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_load_in_details_history);
            cast();
            getIntentValues();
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
        FilterTableAdapter.clearAllFiltersForPage("LoadInHistory");
        finish();
//        showAlertDialog("Alert", "Do you want to exit", "Yes", "No", "back");
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("lih_id")) {
            lih_id = getIntent().getStringExtra("lih_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            date = getIntent().getStringExtra("date");
            time = getIntent().getStringExtra("time");
            batchId = getIntent().getStringExtra("batchId");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        lih_id = savedInstanceState.getString("lih_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        date = savedInstanceState.getString("date");
        time = savedInstanceState.getString("time");
        batchId = savedInstanceState.getString("batchId");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("lih_id", lih_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("date", date);
        outState.putString("time", time);
        outState.putString("batchId", batchId);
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

            categoryAdapter = new SpinnerAdapter(LoadInDetailsHistoryActivity.this, categoryList);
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
            subCatAdapter = new SpinnerAdapter(LoadInDetailsHistoryActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getCustomerData() {
        try{
            item_list.clear();
            ArrayList<LoadInDetailsArrayList> loadList = new ArrayList<>();
            item_list.addAll(LoadDetailsTableAdapter.getAllLoadDetails(lih_id));

    //        for (int i = 0; i < loadList.size(); i++) {
    //            LoadDetailsDataModel model = new LoadDetailsDataModel();
    //            if (languageManager.getLang().equals("en")) {
    //                model.setItemName(RouteItemsTableAdapter.getSingleItemName(loadList.get(i).getItem_id()));
    //            } else {
    //                model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(loadList.get(i).getItem_id()));
    //            }
    //
    //            model.setAdj_case_qty(loadList.get(i).getAdj_case_qty());
    //            model.setAdj_piece_qty(loadList.get(i).getAdj_piece_qty());
    //            model.setFresh_case_qty(loadList.get(i).getFresh_case_qty());
    //            model.setFresh_piece_qty(loadList.get(i).getFresh_piece_qty());
    //            model.setOpen_case_qty(loadList.get(i).getOpen_case_qty());
    //            model.setOpen_piece_qty(loadList.get(i).getOpen_piece_qty());
    //            model.setLoadin_case_qty(loadList.get(i).getLoadin_case_qty());
    //            model.setLoadin_piece_qty(loadList.get(i).getLoadin_piece_qty());
    //            model.setSys_case_qty(loadList.get(i).getSys_case_qty());
    //            model.setSys_piece_qty(loadList.get(i).getSys_piece_qty());
    //            model.setCatId(loadList.get(i).getCatId());
    //            model.setSubCatId(loadList.get(i).getSubCatId());
    //            item_list.add(model);
    //        }

            loadInDetailsHistoryAdapter.notifyDataSetChanged();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (item_list.size() > 0) {
                tvNoData.setVisibility(View.GONE);
            } else {
                tvNoData.setVisibility(View.VISIBLE);
            }
            tvTransactionId.setText(transaction_id);
            tvDate.setText(date);
            tvTime.setText(time);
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
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivMenu = albView.findViewById(R.id.iv_menu);
        tvTransactionId = findViewById(R.id.tv_transaction_id_loadin_details_action_history);
        tvTime = findViewById(R.id.tv_time_loadin_details_action_history);
        tvDate = findViewById(R.id.tv_date_loadin_details_action_history);
        tvNoData = findViewById(R.id.tv_nodata_loadin_details_action_history);
        ivSearch = findViewById(R.id.iv_search_loadin_details_action_history);
        etSearch = findViewById(R.id.et_search_loadin_details_action_history);
        ivClear = findViewById(R.id.iv_greendot_loadin_details_action_history);
        ivDot = findViewById(R.id.iv_clear_loadin_details_action_history);
        ivFilter = findViewById(R.id.iv_filter_loadin_details_action_history);
        rlTitle = albView.findViewById(R.id.rl_title);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        new DismissKeyboard(this, findViewById(R.id.rl_transaction_loadin_details_action_history));
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void initValuesToViews() {

        tvActivityTitle.setText(getResources().getString(R.string.AH_Load_In_Detail));
        ivMenu.setVisibility(View.VISIBLE);
    }

    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_loadin_details_action_history);
        setCustomerLayoutManager();
        loadInDetailsHistoryAdapter = new LoadInDetailsHistoryAdapter(this, item_list,batchId);
        rvItems.setAdapter(loadInDetailsHistoryAdapter);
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
        item_list.clear();
        loadInDetailsHistoryAdapter.notifyDataSetChanged();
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
                    loadInDetailsHistoryAdapter.updateList(filter(editable.toString().toLowerCase()));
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
    //        cvPdf.setOnClickListener(v -> {
    //            cvPdf.setVisibility(View.GONE);
    //            Intent intent = new Intent(LoadInDetailsHistoryActivity.this, PdfCreatorActivity.class);
    //            intent.putExtra("pkey","1");
    //            intent.putExtra("custid","0");
    //            intent.putExtra("pageFlag","loadin");
    //            startActivity(intent);
    //        });

            ivMenu.setOnClickListener(v -> {
                PopupMenu menuObject = new PopupMenu(this, v);
                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    menuObject.inflate(R.menu.view_as_pdf);
                }else{
                    menuObject.inflate(R.menu.print_menu);
                }

                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {
                            case R.id.pdf:
                                if (LoginSharedPref.getEnablePrinterInvMode().equals("pdf")) {
                                    Intent intent = new Intent(LoadInDetailsHistoryActivity.this, PdfCreatorActivity.class);
                                    intent.putExtra("pkey", "1");
                                    intent.putExtra("custid", "0");
                                    intent.putExtra("pageFlag", "loadin");
                                    startActivity(intent);
                                }
                                else {
                                    printerlist.clear();
                                    printerlist.addAll(PrinterTableAdapter.getPrinterDetails("DP"));
                                    if (printerlist.size() == 1) {
                                        if (printerlist.get(0).getPrinterModel().equals("6824")) {
                                            Print print = new Print(LoadInDetailsHistoryActivity.this, lih_id, "", LoadInDetailsHistoryActivity.activity, "duplicate", printerlist.get(0).getMacID(), "LoadInReport");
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
    //        ivMenu.setOnClickListener(v -> {
    //            PopupMenu menuObject = new PopupMenu(this, v);
    //            menuObject.inflate(R.menu.pdf_menu);
    //
    //            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
    //                @Override
    //                public boolean onMenuItemClick(MenuItem item) {
    //                    switch ((item.getItemId())) {
    //                        case R.id.pdf:
    //                            if (LoginSharedPref.getEnablePrinterInvMode().equals("pdf")) {
    //                            Intent intent = new Intent(LoadInDetailsHistoryActivity.this, PdfCreatorActivity.class);
    //                            intent.putExtra("pkey", "1");
    //                            intent.putExtra("custid", "0");
    //                            intent.putExtra("pageFlag", "loadin");
    //                            startActivity(intent);
    //                            }
    //                            else {
    //                                printerlist.clear();
    //                                printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
    //                                if (printerlist.size() == 1) {
    //                                    if (printerlist.get(0).getPrinterModel().equals("6824")) {
    //                                        Print print = new Print(LoadInDetailsHistoryActivity.this, lih_id, "", LoadInDetailsHistoryActivity.activity, "duplicate", printerlist.get(0).getMacID(), "LoadInReport");
    //                                        print.printData();
    //                                    }
    //                                }
    //                            }
    //
    //
    //                            return true;
    //                    }
    //                    return true;
    //                }
    //            });
    //            menuObject.show();
    //        });
            ivFilter.setOnClickListener(v -> {
                //dl_filter.openDrawer(GravityCompat.END);
                Intent intent = new Intent(this, FilterActivity.class);
                intent.putExtra("fromPage", "LoadInHistory");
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
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<LoadInDetailsArrayList> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            LoadInDetailsArrayList model = item_list.get(i);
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
        loadInDetailsHistoryAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
    }

    public ArrayList<LoadInDetailsArrayList> filter(String searchKey) {
        ArrayList<LoadInDetailsArrayList> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            LoadInDetailsArrayList model = item_list.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey) || model.getPrd_Code().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void filteredData() {
        try{
            if (FilterTableAdapter.getAllFiltersForPage("LoadInHistory", getString(R.string.flt_type_cat)).size() > 0 ||
                    FilterTableAdapter.getAllFiltersForPage("LoadInHistory", getString(R.string.flt_type_subcat)).size() > 0) {
                ArrayList<LoadInDetailsArrayList> list = new ArrayList<>();
    //                list.clear();
                for (int i = 0; i < item_list.size(); i++) {
                    LoadInDetailsArrayList model = item_list.get(i);
                    if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatId())) {
                        list.add(model);
                    }
                }
                loadInDetailsHistoryAdapter.updateList(list);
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
                loadInDetailsHistoryAdapter.updateList(item_list);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (item_list.size() == 0) {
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

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("LoadInHistory", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("LoadInHistory", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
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