package com.product.sfa.actionhistory.ahloadrequest.ahloadrequestdetail;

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
import com.product.sfa.inventory.loadRequest.loadrequestdetail.LoadRequestDetailDataModel;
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
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadRequestDetailTableAdapter;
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

public class AhLoadRequestDetailActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    LanguageManager languageManager;
    ImageView ivBack, ivClear, ivSearch;
    ImageView iv_filter, ivDot;
    RelativeLayout rl_title, rlBack;
    View albView;
    EditText etSearch;
    TextView tvActivityTitle, tvNoData;
    Handler handler = new Handler();
    ProgressBar progressBar;
    String id;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<LoadRequestDetailDataModel> loadRequestDetailDataModels = new ArrayList<>();
    private AhLoadRequestDetailAdapter ahLoadRequestDetailAdapter;
    private RecyclerView rvLoadDetailList;
    private LogFile logFile;
    private Spinner categorySpinner, subCatSpinner;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            LoadOutHeaderTableAdapter.init(this);
            LoadRequestDetailTableAdapter.init(this);
            FilterTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ah_load_request_detailnew);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getLoadRequestDetail();

            listeners();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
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
        FilterTableAdapter.clearAllFiltersForPage("AhLoadRequest");
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("id")) {
            id = getIntent().getStringExtra("id");
        } else {
            throw new RuntimeException("No id has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        id = savedInstanceState.getString("id");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("id", id);
    }


    //    private void getLoadRequestDetailPhp() {
//
//        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//        if (status.isConnected() != null) {
//            progressBar.setCancelable(false);
//            progressBar.show();
//            new CustomVolleyRequest.Builder()
//                    .with(this)
//                    .setUrl(URL + AhLoadRequestDetailPHP)
//                    .setListener(this)
//                    .setKeys(AhLoadRequestDetailRequestKeys)
//                    .setValues(new String[]{lrh_Id,"",getString(R.string.datakey)})
//                    .setTag(AhLoadRequestDetailTag)
//                    .start();
//        } else {
//            showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.No_internet_connection),
//                    getResources().getString(R.string.ok),"","",null);
//        }
//
//
//    }
    public void getLoadRequestDetail() {
        try{
            loadRequestDetailDataModels.clear();
            ArrayList<LoadRequestDetailDataModel> list = new ArrayList<>();
            list = LoadRequestDetailTableAdapter.getNewItemDetails(String.valueOf(id));
            for (int i = 0; i < list.size(); i++) {
                LoadRequestDetailDataModel model = new LoadRequestDetailDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItemId()));
                } else {
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItemId()));
                }
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItemId()));
                model.setCaseQty(list.get(i).getCaseQty());
                model.setPieceQty(list.get(i).getPieceQty());
                model.setItemId(list.get(i).getItemId());

                model.setSortOrder(Integer.parseInt("0"));
                model.setCatId(list.get(i).getCatId());
                model.setSubCatId(list.get(i).getSubCatId());
                model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getItemId()));
                model.setSelectedHigherUom(list.get(i).getH_uom_id());
                model.setSelectedLowerUom(list.get(i).getL_uom_id());
                model.setLowerUpc(list.get(i).getHigherUpc());
                model.setHigherUpc(list.get(i).getLowerUpc());
                loadRequestDetailDataModels.add(model);
            }
            ahLoadRequestDetailAdapter.notifyDataSetChanged();
            setCategorySpinner();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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

        categoryAdapter = new SpinnerAdapter(AhLoadRequestDetailActivity.this, categoryList);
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

        subCatAdapter = new SpinnerAdapter(AhLoadRequestDetailActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search_load_request_detail);
        etSearch = findViewById(R.id.et_search_load_request_detail);
        ivClear = findViewById(R.id.iv_clear_load_request_detail);
        tvNoData = findViewById(R.id.tv_nodata_load_request_detail);
        iv_filter = findViewById(R.id.iv_filter_load_request_detail);
        ivDot = findViewById(R.id.iv_greendot_load_request_detail);
        rl_title = albView.findViewById(R.id.rl_title);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.rl_load_request_detail_history));
        languageManager = new LanguageManager(this);
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.AH_Load_Request));
    }

    private void initCustomerRecyclerView() {
        rvLoadDetailList = findViewById(R.id.rv_items_load_request_detail);
        setCustomerLayoutManager();
        ahLoadRequestDetailAdapter = new AhLoadRequestDetailAdapter(this, loadRequestDetailDataModels);
        rvLoadDetailList.setAdapter(ahLoadRequestDetailAdapter);
    }


    private void setCustomerLayoutManager() {
        rvLoadDetailList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData() {
        loadRequestDetailDataModels.clear();
        ahLoadRequestDetailAdapter.notifyDataSetChanged();
    }

    private void listeners() {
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
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                        ahLoadRequestDetailAdapter.updateList(filter(editable.toString().toLowerCase()));
                    } else {
                        ahLoadRequestDetailAdapter.updateList(loadRequestDetailDataModels);
                        ivClear.setVisibility(View.INVISIBLE);

                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });

            iv_filter.setOnClickListener(v -> {
                //dl_filter.openDrawer(GravityCompat.END);
                Intent intent = new Intent(this, FilterActivity.class);
                intent.putExtra("fromPage", "AhLoadRequest");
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<LoadRequestDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < loadRequestDetailDataModels.size(); i++) {
            LoadRequestDetailDataModel model = loadRequestDetailDataModels.get(i);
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
        ahLoadRequestDetailAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
    }

    public ArrayList<LoadRequestDetailDataModel> filter(String searchKey) {
        ArrayList<LoadRequestDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < loadRequestDetailDataModels.size(); i++) {
            LoadRequestDetailDataModel model = loadRequestDetailDataModels.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey) || model.getItemCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void filteredData() {

        if (FilterTableAdapter.getAllFiltersForPage("AhLoadRequest", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("AhLoadRequest", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<LoadRequestDetailDataModel> list = new ArrayList<>();
//                list.clear();
            for (int i = 0; i < loadRequestDetailDataModels.size(); i++) {
                LoadRequestDetailDataModel model = loadRequestDetailDataModels.get(i);
                if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatId())) {
                    list.add(model);
                }
            }
            ahLoadRequestDetailAdapter.updateList(list);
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
            ahLoadRequestDetailAdapter.updateList(loadRequestDetailDataModels);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (loadRequestDetailDataModels.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            ivDot.setVisibility(View.INVISIBLE);

        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("AhLoadRequest", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("AhLoadRequest", getString(R.string.flt_type_subcat));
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
                .isCancelable(false)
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
        if (String.valueOf(tag).equals(Constants.AhLoadRequestDetailTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.AhLoadRequestDetailPHP);
                    logFile.generateKeyValueLog("Response", response);
                }
                tvNoData.setVisibility(View.VISIBLE);

            } else {
                tvNoData.setVisibility(View.GONE);
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AhLoadRequestDetailJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    clearData();
                    for (int i = 0; i < res.length; i++) {
                        LoadRequestDetailDataModel model = new LoadRequestDetailDataModel();
                        if (languageManager.getLang().equals("en")) {
                            model.setItemName(res[i][0]);
                        } else {
                            model.setItemName(res[i][5]);
                        }
                        model.setCaseQty(res[i][1]);
                        model.setCaseUom(res[i][2]);
                        model.setPieceQty(res[i][3]);
                        model.setPieceUom(res[i][4]);
                        loadRequestDetailDataModels.add(model);
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    ahLoadRequestDetailAdapter.notifyDataSetChanged();
                    if (FilterTableAdapter.getAllFiltersForPage("AhLoadRequest", getString(R.string.flt_type_cat)).size() > 0 ||
                            FilterTableAdapter.getAllFiltersForPage("AhLoadRequest", getString(R.string.flt_type_subcat)).size() > 0) {

                        ivDot.setVisibility(View.VISIBLE);
                    } else {
                        ivDot.setVisibility(View.INVISIBLE);
                    }
                } else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.AhLoadRequestDetailPHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                }
            }
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

//    private void filteredData() {
//        if (getCategoryQuery().length() > 0 || getSubCategoryQuery().length() > 0) {
//            String query = " and ";
//
//            if (getCategoryQuery().length() != 0) {
//                query = query + getCategoryQuery();
//            }
//            if (getSubCategoryQuery().length() != 0) {
//                if (getCategoryQuery().length() != 0) {
//                    query = query + " and " + getSubCategoryQuery();
//                } else {
//                    query = query + getSubCategoryQuery();
//                }
//            }
//            Log.d("catid",query);
//            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//            if (status.isConnected() != null) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//                new CustomVolleyRequest.Builder()
//                        .with(this)
//                        .setUrl(URL + AhLoadRequestDetailPHP)
//                        .setListener(this)
//                        .setKeys(AhLoadRequestDetailRequestKeys)
//                        .setValues(new String[]{lrh_Id, query, getString(R.string.datakey)})
//                        .setTag(AhLoadRequestDetailTag)
//                        .start();
//            } else {
//                showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.ok),"","",null);
//            }
//
//        }
//        else{
//            CheckNetworkStatus status = new CheckNetworkStatus(this);
//            if (status.isConnected() != null) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//                getLoadRequestDetailPhp();
//            } else {
//                showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.try_again),  getResources().getString(R.string.Discard), Constants.AhLoadRequestDetailTag, null);
//            }
//        }
//    }
//    private String getCategoryQuery() {
//        String query = "";
//        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("AhLoadRequest", getString(R.string.flt_type_cat));
//        for (int i = 0; i < filterCatData.size(); i++) {
//            //if (filterByCategoryArrayLists.get(i).getSelect()) {
//            if (query.length() == 0) {
//                query = String.format("%s%s", query, filterCatData.get(i).getFltID());
//            } else {
//                query = query + "," + filterCatData.get(i).getFltID();
//            }
//            //  }
//        }
//
//        if (query.length() == 0) {
//            return "";
//        } else {
//            return "prd_cat_ID in (" + query + ")";
//        }
//    }
//    private String getSubCategoryQuery() {
//        String query = "";
//        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("AhLoadRequest", getString(R.string.flt_type_subcat));
//        for (int i = 0; i < filterSubCatData.size(); i++) {
//            //  if (filterBySubCategoryArrayLists.get(i).getSelect()) {
//            if (query.length() == 0) {
//                query = String.format("%s%s", query, filterSubCatData.get(i).getFltID());
//            } else {
//                query = query + "," + filterSubCatData.get(i).getFltID();
//            }
//            //   }
//        }
//
//        if (query.length() == 0) {
//            return "";
//        } else {
//            return "prd_sct_ID in (" + query + ")";
//        }
//
//    }

}