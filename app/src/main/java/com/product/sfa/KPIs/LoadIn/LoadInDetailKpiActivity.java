package com.product.sfa.KPIs.LoadIn;

import android.content.Intent;
import android.os.Build;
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

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.FilterActivity;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.actionhistory.loadin.loadindetails.LoadInDetailsHistoryActivity;
import com.product.sfa.actionhistory.loadin.loadindetails.LoadInDetailsHistoryAdapter;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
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
import com.product.sfa.utils.sqlite.adapter.LoadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;

public class LoadInDetailKpiActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {
    public ProgressBar progressBar;
    ImageView ivBack, ivSearch, ivClear, ivMenu;
    ImageView ivDot, ivFilter;
    RelativeLayout rlTitle, rlBack;
    EditText etSearch;
    ProgressBar pbDownload;
    TextView tvTransactionId, tvActivityTitle, tvDate, tvTime, tvNoData;
    View albView, albView2;
    Handler handler = new Handler();
    LanguageManager languageManager;
    private ArrayList<LoadInDetailsArrayList> item_list = new ArrayList<>();
    private RecyclerView rvItems;
    private LoadInDetailsHistoryAdapter loadInItemsAdapter;
    private LogFile logFile;
    private String transaction_id, date, time, status, lih_id, emp_ID,batchId;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        LoadHeaderTableAdapter.init(this);
        LoadDetailsTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        StockTableAdapter.init(this);
        FilterTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_load_in_details_history);
        getIntentValues();
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        listener();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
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
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        FilterTableAdapter.clearAllFiltersForPage("LoadInKpi");
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("lih_id")) {
            lih_id = getIntent().getStringExtra("lih_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            date = getIntent().getStringExtra("date");
            time = getIntent().getStringExtra("time");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        lih_id = savedInstanceState.getString("lih_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        date = savedInstanceState.getString("date");
        time = savedInstanceState.getString("time");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("lih_id", lih_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("date", date);
        outState.putString("time", time);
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
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.rl_transaction_loadin_details_action_history));
        languageManager = new LanguageManager(this);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);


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

        categoryAdapter = new SpinnerAdapter(LoadInDetailKpiActivity.this, categoryList);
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
        subCatAdapter = new SpinnerAdapter(LoadInDetailKpiActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }


    private void initValuesToViews() {

        tvActivityTitle.setText(R.string.Load_In_Detail);

        tvTransactionId.setText(transaction_id);
        tvTime.setText(time);
        tvDate.setText(date);
    }

    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_loadin_details_action_history);
        setCustomerLayoutManager();
        loadInItemsAdapter = new LoadInDetailsHistoryAdapter(this, item_list,lih_id);
        rvItems.setAdapter(loadInItemsAdapter);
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
        loadInItemsAdapter.notifyDataSetChanged();
    }

    private void listener() {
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
                loadInItemsAdapter.updateList(filter(editable.toString().toLowerCase()));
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
            intent.putExtra("fromPage", "LoadInKpi");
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
        loadInItemsAdapter.updateList(list);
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
            if (model.getPrd_Name().toLowerCase().contains(searchKey) || model.getPrd_NameArabic().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void loadInDetailPhpCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.LoadInDetailWebSerivcePHP)
                    .setTag(Constants.LoadInDetailWebSerivceTag)
                    .setKeys(Constants.LoadInDetailWebSerivceRequestKeys)
                    .setValues(new String[]{lih_id,LoginSharedPref.getRouteId()})
                    // .setValues(new String[]{"557", "", "1", getString(R.string.datakey)})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
//            new CustomVolleyRequest.Builder()
//                    .with(this)
//                    .setUrl(URL + Constants.LoadInDetailPHP)
//                    .setTag(Constants.LoadInDetailTag)
//                    .setKeys(Constants.LoadInDetailRequestKeys)
//                    .setValues(new String[]{lih_id, "", LoginSharedPref.getRouteId(), getString(R.string.datakey)})
//                    .setListener(this)
//                    .setLogfile(true)
//                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            setCategorySpinner();

            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "");
        }

    }


    private void handleResponseLoadInDetail(String response) {
        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadInDetailWebSerivceJson, Constants.JSON_ARRAY_RESULT);
        if (res.length > 0) {
            clearData();
            int i = 0;
            for (String[] re : res) {
                LoadInDetailsArrayList model = new LoadInDetailsArrayList();
                model.setLid_prd_ID(re[0]);
                model.setPrd_Name(re[1]);
                model.setPrd_NameArabic(re[2]);
                model.setPrd_Code(re[3]);
                model.setLid_ID(re[4]);
                model.setEndStock_H_UOM(re[5]);
                model.setLod_EndStock_H_Qty(re[6]);
                model.setEndStock_L_UOM(re[7]);
                model.setLod_EndStock_L_Qty(re[8]);
                model.setFresh_H_UOM(re[9]);
                model.setFresh_HigherQty(re[10]);
                model.setFresh_L_UOM(re[11]);
                model.setFresh_LowerQty(re[12]);
                model.setFinal_H_UOM(re[13]);
                model.setFinal_H_Qty(re[14]);
                model.setFinal_L_UOM(re[15]);
                model.setFinal_L_Qty(re[16]);
                model.setAdj_H_UOM(re[17]);
                model.setAdj_L_UOM(re[18]);
                model.setLid_AdjHigherQty(re[19]);
                model.setLid_AdjLowerQty(re[20]);
                model.setLI_H_UOM(re[21]);
                model.setLI_H_Qty(re[22]);
                model.setLI_L_UOM(re[23]);
                model.setLI_L_Qty(re[24]);
                model.setCatId(re[25]);
                model.setSubCatId(re[26]);
                model.setSpec(re[28]);
                model.setWeighingItem(re[29]);
                model.setLih_id(lih_id);
                model.setIndex(String.valueOf(i));
                i++;
                item_list.add(model);


            }
            loadInItemsAdapter.notifyDataSetChanged();
        } else {
            if (logFile != null) {
                logFile.generateHeadLineLog(Constants.LoadInDetailWebSerivceTag);
                logFile.generateKeyValueLog("Response", response);

            }
        }
    }

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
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

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.LoadInDetailWebSerivceTag: {

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.LoadInDetailWebSerivceTag);
                        logFile.generateKeyValueLog("Response", response);

                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    clearData();
                    setCategorySpinner();

                    loadInItemsAdapter.notifyDataSetChanged();
                } else {
                    tvNoData.setVisibility(View.GONE);
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    clearData();
                    setCategorySpinner();


                    loadInItemsAdapter.notifyDataSetChanged();
                    handleResponseLoadInDetail(response);
                }
                if (FilterTableAdapter.getAllFiltersForPage("LoadInKpi", getString(R.string.flt_type_cat)).size() > 0 ||
                        FilterTableAdapter.getAllFiltersForPage("LoadInKpi", getString(R.string.flt_type_subcat)).size() > 0) {

                    ivDot.setVisibility(View.VISIBLE);
                } else {
                    ivDot.setVisibility(View.INVISIBLE);
                }
                break;
            }

            default:
                break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.LoadInDetailWebSerivceTag:
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoadInDetailWebSerivceTag);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.LoadInDetailWebSerivceTag);
                progressBar.setCancelable(true);
                progressBar.dismiss();

        }

    }

    private void filteredData() {

        if (FilterTableAdapter.getAllFiltersForPage("LoadInKpi", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("LoadInKpi", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<LoadInDetailsArrayList> list = new ArrayList<>();
            for (int i = 0; i < item_list.size(); i++) {
                LoadInDetailsArrayList model = item_list.get(i);
                if (isCategoryExists(model.getCatId()) || isSubCategoryExists(model.getSubCatId())) {
                    list.add(model);
                }
            }
            loadInItemsAdapter.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            if (FilterTableAdapter.getAllFiltersForPage("LoadInKpi", getString(R.string.flt_type_cat)).size() > 0 ||
                    FilterTableAdapter.getAllFiltersForPage("LoadInKpi", getString(R.string.flt_type_subcat)).size() > 0) {
                ivDot.setVisibility(View.VISIBLE);
            }
        } else {

            loadInDetailPhpCall();


            loadInItemsAdapter.updateList(item_list);
            if (item_list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            ivDot.setVisibility(View.INVISIBLE);


        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("LoadInKpi", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("LoadInKpi", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }

}