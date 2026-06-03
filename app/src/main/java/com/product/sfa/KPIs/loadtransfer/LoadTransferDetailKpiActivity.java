package com.product.sfa.KPIs.loadtransfer;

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

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.actionhistory.loadtransfer.gdheader.gddetails.AhLoadTransferGdDetailActivity;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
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
import static com.product.sfa.utils.volley.Constants.LoadTransferDetailKpiTag;


public class LoadTransferDetailKpiActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    private ArrayList<VanGoodStockArrayList> itemList = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack, ivSearch,ivClear,ivDot,ivFilter;
    RelativeLayout rlTitle,rlBack;
    EditText etSearch;
    TextView tvActivityTitle,tvCurrstk,tvOffLoad,tvBalance,tvQTY;
    View albView;
    TextView tvNoData;
    private LoadTransferDetailKpiAdapter loadTransferDetailKpiAdapter;
    String ltd_lth_ID,page;
    Handler handler = new Handler();
    public ProgressBar progressBar;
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
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ah_load_transfer_detail);
        getIntentValues();
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        getGoodTransferData();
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
//        FilterTableAdapter.clearAllFiltersForPage("LoadTransferGSHistory");
        finish();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("ltd_lth_ID")) {
            ltd_lth_ID = getIntent().getStringExtra("ltd_lth_ID");
            page = getIntent().getStringExtra("page");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        ltd_lth_ID = savedInstanceState.getString("ltd_lth_ID");
        page = savedInstanceState.getString("page");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("ltd_lth_ID", ltd_lth_ID);
        outState.putString("page", page);
    }
    private void getGoodTransferData() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.LoadTransferDetailKpiPHP)
                    .setKeys(Constants.LoadTransferDetailKpiRequestKeys)
                    .setValues(new String[]{ltd_lth_ID,LoginSharedPref.getRouteId()})
                    .setTag(LoadTransferDetailKpiTag)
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

    }


    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search_load_request_detail);
        etSearch = findViewById(R.id.et_search_load_transfer);
        ivClear = findViewById(R.id.iv_clear_load_transfer);
        tvNoData = findViewById(R.id.tv_nodata_load_transfer);
        ivFilter = findViewById(R.id.iv_filter_load_request_detail);
        ivDot = findViewById(R.id.iv_greendot_load_request_detail);
        tvCurrstk = findViewById(R.id.tv_currstock);
        tvOffLoad = findViewById(R.id.sys_qty);
        tvBalance = findViewById(R.id.fin_qty);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
//        tvQTY = findViewById(R.id.rec_qty);
        rlTitle = albView.findViewById(R.id.rl_title);
        progressBar = new ProgressBar(this);
//        new DismissKeyboard(this, findViewById(R.id.rl_load_request_detail_history));
        languageManager = new LanguageManager(this);
        if (logFile == null)
            logFile = new LogFile(this);

    }
    private void initValuesToViews() {
        if(page.equals("LtGdKpi")) {
            tvActivityTitle.setText(R.string.Load_Transfer_Good_Stock);
        }else if(page.equals("LtBdKpi")){
            tvActivityTitle.setText(R.string.Load_Transfer_bad_Stock);
        }
        tvBalance.setVisibility(View.INVISIBLE);
        tvOffLoad.setVisibility(View.VISIBLE);
        tvCurrstk.setVisibility(View.INVISIBLE);
//        tvQTY.setVisibility(View.INVISIBLE);

    }

    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_load_transfer);
        setCustomerLayoutManager();
        loadTransferDetailKpiAdapter = new LoadTransferDetailKpiAdapter(this, itemList,ltd_lth_ID);
        rvItems.setAdapter(loadTransferDetailKpiAdapter);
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
                loadTransferDetailKpiAdapter.updateList(filter(editable.toString().toLowerCase()));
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

//        ivFilter.setOnClickListener(v -> {
//            //dl_filter.openDrawer(GravityCompat.END);
//            Intent intent = new Intent(this, FilterActivity.class);
//            intent.putExtra("fromPage","LoadTransferGSHistory");
//            intent.putExtra("customer_id","0");
//            intent.putExtra("transaction_id","0");
//            startActivity(intent);
//
//        });
    }
    private void spinnerFilter(String catId, String subCatId) {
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
        loadTransferDetailKpiAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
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

        categoryAdapter = new SpinnerAdapter(LoadTransferDetailKpiActivity.this, categoryList);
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

        subCatAdapter = new SpinnerAdapter(LoadTransferDetailKpiActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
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
        if (String.valueOf(tag).equals(LoadTransferDetailKpiTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog(LoadTransferDetailKpiTag);
                    logFile.generateKeyValueLog("Response", response);

                }
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadTransferDetailKpiJson,
                        Constants.JSON_ARRAY_RESULT);
                itemList.clear();
                for (int i = 0; i < res.length; i++) {
                    VanGoodStockArrayList model = new VanGoodStockArrayList();
                    model.setItem_id(res[i][1]);
                    if(languageManager.getLang().equals("en"))
                         model.setItemName(res[i][2]);
                    else
                         model.setItemName(res[i][3]);
                    model.setItemCode(res[i][4]);
                    model.setCatId(res[i][5]);
                    model.setSubCatId(res[i][6]);
                    model.setOffloadUomL(res[i][7]);
                    model.setOffloadLQty(res[i][8]);
                    model.setOffloadUomH(res[i][9]);
                    model.setOffloadHQty(res[i][10]);
                    model.setSpec(res[i][11]);



                    itemList.add(model);
                }
                loadTransferDetailKpiAdapter.notifyDataSetChanged();
                setCategorySpinner();


            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case LoadTransferDetailKpiTag: {
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoadTransferDetailKpiPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
                progressBar.dismiss();
            }
        }
    }
}
