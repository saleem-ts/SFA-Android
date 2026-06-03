package com.product.sfa.KPIs.loadoutkpi.gdstockkpi.gdstockdetailkpi;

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

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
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
import com.product.sfa.utils.sqlite.adapter.AHLoadoutBADTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AHLoadoutGDTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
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
import static com.product.sfa.utils.volley.Constants.LoadOutBDDetailKpiTag;
import static com.product.sfa.utils.volley.Constants.LoadOutGDDetailKpiTag;

public class LoadOutGdDetailKpiActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    private ArrayList<VanGoodStockArrayList> itemList = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack, ivSearch,ivClear,ivDot,ivFilter,ivMenu;
    RelativeLayout rlTitle,rlBack;
    EditText etSearch;
    TextView tvActivityTitle,tvEndStock;
    View albView;
    TextView tvNoData,tvId,tvDate,tvTime;
    private LoadOutGdDetailKpiAdapter loadOutGdDetailKpiAdapter;
    public ProgressBar progressBar;
    String date,time,headerId,page,Id;
    Handler handler = new Handler();
    LanguageManager languageManager;
    private LogFile logFile;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;

    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        LoadOutDetailsTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        FilterTableAdapter.init(this);
        AHLoadoutGDTableAdapter.init(this);
        AHLoadoutBADTableAdapter.init(this);
        AHLoadoutBADTableAdapter.deleteTempTable();
        AHLoadoutGDTableAdapter.deleteTempTable();
        AHLoadoutGDTableAdapter.deleteStockItemsData();
        AHLoadoutGDTableAdapter.deleteStockItemsData();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ah_good_stock);
        getIntentValues();
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        getLoadOutDetailData();
        listener();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }
//    @Override
//    protected void onResume() {
//        super.onResume();
//        progressBar.setCancelable(false);
//        progressBar.show();
//        handler.postDelayed(new Runnable() {
//            @Override
//            public void run() {
//                // loadItemMasterData();
//                filteredData();
//            }
//        }, 1);
//    }
    @Override
    public void onBackPressed() {
//        FilterTableAdapter.clearAllFiltersForPage("LoadOutGSHistory");
        finish();
//        showAlertDialog("Alert", "Do you want to exit", "Yes", "No", "back");
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("date")) {
            date = getIntent().getStringExtra("date");
            time = getIntent().getStringExtra("time");
            headerId = getIntent().getStringExtra("headerId");
            page = getIntent().getStringExtra("page");
            Id = getIntent().getStringExtra("Id");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        date = savedInstanceState.getString("date");
        time = savedInstanceState.getString("time");
        headerId = savedInstanceState.getString("headerId");
        page = savedInstanceState.getString("page");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("date", date);
        outState.putString("time", time);
        outState.putString("headerId", headerId);
        outState.putString("page", page);
    }

    private void getLoadOutDetailData(){
        if(page.equals("loadOutGd")){
            getGoodStockData();
            tvEndStock.setVisibility(View.VISIBLE);
        }else if(page.equals("loadOutBd")){
            getBadStockData();
            tvEndStock.setVisibility(View.VISIBLE);
        }
    }
    private void getGoodStockData() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.LoadOutGDDetailKpiPHP)
                    .setKeys(Constants.LoadOutGDDetailKpiRequestKeys)
                    .setValues(new String[]{headerId, LoginSharedPref.getRouteId(),"",getString(R.string.datakey)})
                    .setTag(LoadOutGDDetailKpiTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "");
        }

        tvId.setText(Id);
        tvDate.setText(date);
        tvTime.setText(time);

    }

    private void getBadStockData() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.LoadOutBDDetailKpiPHP)
                    .setKeys(Constants.LoadOutBDDetailKpiRequestKeys)
                    .setValues(new String[]{headerId, LoginSharedPref.getRouteId(),"",getString(R.string.datakey)})
                    .setTag(LoadOutBDDetailKpiTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "");
        }

        tvId.setText(Id);
        tvDate.setText(date);
        tvTime.setText(time);

    }


    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        rlTitle = albView.findViewById(R.id.rl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        ivMenu = albView.findViewById(R.id.iv_menu);
        rlBack = albView.findViewById(R.id.rl_back);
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
        tvEndStock = findViewById(R.id.tv_currstock);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        if (logFile == null)
            logFile = new LogFile(this);


        new DismissKeyboard(this, findViewById(R.id.rl_ah_good_stock));

    }
    private void initValuesToViews() {
        if(page.equals("loadOutGd")){
            tvActivityTitle.setText(R.string.Load_Out_Good_Stock);
            ivMenu.setVisibility(View.INVISIBLE);
        }else if(page.equals("loadOutBd")){
            tvActivityTitle.setText(R.string.Load_Out_Bad_Stock);
            ivMenu.setVisibility(View.INVISIBLE);
        }
    }

    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_ah_good_stock);
        setCustomerLayoutManager();
        loadOutGdDetailKpiAdapter = new LoadOutGdDetailKpiAdapter(this, itemList,page);
        rvItems.setAdapter(loadOutGdDetailKpiAdapter);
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
        loadOutGdDetailKpiAdapter.notifyDataSetChanged();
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
                loadOutGdDetailKpiAdapter.updateList(filter(editable.toString().toLowerCase()));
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
    }
    public ArrayList<VanGoodStockArrayList> filter (String searchKey){
        ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            VanGoodStockArrayList model = itemList.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey)|| model.getItemCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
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
        if (String.valueOf(tag).equals(LoadOutGDDetailKpiTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog(LoadOutGDDetailKpiTag);
                    logFile.generateKeyValueLog("Response", response);

                }
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadOutGDDetailKpiJson,
                        Constants.JSON_ARRAY_RESULT);
                itemList.clear();
                for (int i = 0; i < res.length; i++) {
                    VanGoodStockArrayList model = new VanGoodStockArrayList();
                    model.setItem_id(res[i][0]);
                    model.setLod_ID(res[i][4]);
                    model.setItemCode(res[i][3]);
                    model.setItemName(res[i][1]);
                    model.setArabicItemName(res[i][2]);
                    model.setCsEndStockUomId(res[i][5]);
                    model.setCsEndStockUom(res[i][6]);
                    model.setCsEndStock(res[i][7]);
                    model.setPcEndStockUomId(res[i][8]);
                    model.setPcEndStockUom(res[i][9]);
                    model.setPcEndStock(res[i][10]);
                    model.setCsOffloadUomId(res[i][11]);
                    model.setCsOffloadUom(res[i][12]);
                    model.setCsOffload(res[i][13]);
                    model.setPcOffloadUomId(res[i][14]);
                    model.setPcOffloadUom(res[i][15]);
                    model.setPcOffload(res[i][16]);
                    model.setCsAdjQtyUomId(res[i][17]);
                    model.setCsAdjQtyUom(res[i][18]);
                    model.setCsAdjQty(res[i][19]);
                    model.setPcAdjQtyUomId(res[i][20]);
                    model.setPcAdjQtyUom(res[i][21]);
                    model.setPcAdjQty(res[i][22]);
                    model.setCatId(res[i][23]);
                    model.setSubCatId(res[i][24]);
                    model.setSpec(res[i][26]);

                    itemList.add(model);
                }
                setCategorySpinner();
                loadOutGdDetailKpiAdapter.notifyDataSetChanged();
                for (String[] re : res) {
                    String batchJson = "{\"BatchSerial\":" + re[25] + "}";
                    ArrayList<BatchArrayList> batchArray = new ArrayList<>();
                    String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.LoadOutGDBatchDetailKpiJson,
                            Constants.JSON_ARRAY_BATCH);
                    for (int j = 0; j < resNew.length; j++) {
                        BatchArrayList model1 = new BatchArrayList();

                        model1.setLgb_ID(resNew[j][0]);
                        model1.setLgb_Code(resNew[j][1]);
                        model1.setLgb_loh_ID(resNew[j][2]);
                        model1.setLgb_lod_ID(resNew[j][3]);
                        model1.setLgb_Qty(resNew[j][4]);
                        model1.setLgb_prd_ID(resNew[j][5]);
                        model1.setBatchDate(resNew[j][6]);
                        batchArray.add(model1);

                    }
                    if (re[26].equals("Y")||re[26].equals("S")) {
                        AHLoadoutGDTableAdapter.insertAllBatchData(batchArray);
                    }

                }

            }
        }
        else if (String.valueOf(tag).equals(LoadOutBDDetailKpiTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog(LoadOutBDDetailKpiTag);
                    logFile.generateKeyValueLog("Response", response);

                }
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadOutBDDetailKpiJson,
                        Constants.JSON_ARRAY_RESULT);
                itemList.clear();
                for (int i = 0; i < res.length; i++) {
                    VanGoodStockArrayList model = new VanGoodStockArrayList();
                    model.setItem_id(res[i][0]);
                    model.setLod_ID(res[i][4]);
                    model.setItemCode(res[i][3]);
                    model.setItemName(res[i][1]);
                    model.setArabicItemName(res[i][2]);
                    model.setCsEndStockUomId(res[i][5]);
                    model.setCsEndStockUom(res[i][6]);
                    model.setCsEndStock(res[i][7]);
                    model.setPcEndStockUomId(res[i][8]);
                    model.setPcEndStockUom(res[i][9]);
                    model.setPcEndStock(res[i][10]);
                    model.setCsOffloadUomId(res[i][11]);
                    model.setCsOffloadUom(res[i][12]);
                    model.setCsOffload(res[i][13]);
                    model.setPcOffloadUomId(res[i][14]);
                    model.setPcOffloadUom(res[i][15]);
                    model.setPcOffload(res[i][16]);
                    model.setCsAdjQtyUomId(res[i][17]);
                    model.setCsAdjQtyUom(res[i][18]);
                    model.setCsAdjQty(res[i][19]);
                    model.setPcAdjQtyUomId(res[i][20]);
                    model.setPcAdjQtyUom(res[i][21]);
                    model.setPcAdjQty(res[i][22]);
                    model.setCatId(res[i][23]);
                    model.setSubCatId(res[i][24]);
                    model.setSpec(res[i][26]);

                    itemList.add(model);
                }
                setCategorySpinner();
                loadOutGdDetailKpiAdapter.notifyDataSetChanged();
                for (String[] re : res) {
                    String batchJson = "{\"BatchSerial\":" + re[25] + "}";
                    ArrayList<BatchArrayList> batchArray = new ArrayList<>();
                    String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.LoadOutBadBatchDetailKpiJson,
                            Constants.JSON_ARRAY_BATCH);
                    for (int j = 0; j < resNew.length; j++) {
                        BatchArrayList model1 = new BatchArrayList();

                        model1.setLgb_ID(resNew[j][0]);
                        model1.setLgb_Code(resNew[j][1]);
                        model1.setLgb_loh_ID(resNew[j][2]);
                        model1.setLgb_lod_ID(resNew[j][3]);
                        model1.setLgb_Qty(resNew[j][4]);
                        model1.setLgb_prd_ID(resNew[j][5]);
                        model1.setBatchDate(resNew[j][6]);
                        batchArray.add(model1);

                    }
                    if (re[26].equals("Y")||re[26].equals("S")) {
                        AHLoadoutBADTableAdapter.insertAllBatchData(batchArray);
                    }

                }

            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.LoadOutGDDetailKpiTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.LoadOutGDDetailKpiPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        } else if (String.valueOf(tag).equals(Constants.LoadOutBDDetailKpiTag)) {
            if (logFile != null) {
                logFile.generateHeadLineLog(Constants.LoadOutBDDetailKpiPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
            progressBar.dismiss();
        }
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

        categoryAdapter = new SpinnerAdapter(LoadOutGdDetailKpiActivity.this, categoryList);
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

        subCatAdapter = new SpinnerAdapter(LoadOutGdDetailKpiActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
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
        loadOutGdDetailKpiAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if(list.size() == 0){
            tvNoData.setVisibility(View.VISIBLE);
        }else{
            tvNoData.setVisibility(View.GONE);
        }
    }
}
