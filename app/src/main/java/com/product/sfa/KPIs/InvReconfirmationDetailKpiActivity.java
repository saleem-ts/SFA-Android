package com.product.sfa.KPIs;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.actionhistory.invreconfirmation.invrecondetail.AhInvReconfirmationDetailAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.KpiInventoryReconfirmationBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetInvReconfirmDetail;
import static com.product.sfa.utils.volley.Constants.GetInvReconfirmDetailRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetInvReconfirmDetailTag;

public class InvReconfirmationDetailKpiActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    private ArrayList<InvReconfirmDataModel> itemList = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack, ivSearch, ivClear, ivDot, ivFilter, ivMenu;
    RelativeLayout rlTitle, rlBack;
    EditText etSearch;
    TextView tvActivityTitle, tvCurrstk, tvOffLoad, tvBalance, tvQTY;
    View albView;
    TextView tvNoData;
    private InvReconfirmationDetailKpiAdapter ahLoadTransferDetailGdAdapter;
    String id, page,time,date,transid;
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
            KpiInventoryReconfirmationBatchTableAdapter.init(this);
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
            transid = getIntent().getStringExtra("transid");
            date = getIntent().getStringExtra("date");
            time = getIntent().getStringExtra("time");
        } else {
            throw new RuntimeException("No ID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        id = savedInstanceState.getString("id");
        page = savedInstanceState.getString("page");
        date = savedInstanceState.getString("date");
        time = savedInstanceState.getString("time");
        transid = savedInstanceState.getString("transid");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("id", id);
        outState.putString("page", page);
        outState.putString("transid", transid);
        outState.putString("date", date);
        outState.putString("time", time);
    }

    private void getInvReconfirmationDetailData() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetInvReconfirmDetail)
                    .setTag(GetInvReconfirmDetailTag)
                    .setListener(this)
                    .setKeys(GetInvReconfirmDetailRequestKeys)
                    .setValues(new String[]{id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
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

            categoryAdapter = new SpinnerAdapter(InvReconfirmationDetailKpiActivity.this, categoryList);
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

            subCatAdapter = new SpinnerAdapter(InvReconfirmationDetailKpiActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok),  "","","");

        }
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.KPI)+" - "+getResources().getString(R.string.inv_reconfirmation_detail));
        ivMenu.setVisibility(View.INVISIBLE);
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
            Log.d("size", String.valueOf(itemList.size()));

            ahLoadTransferDetailGdAdapter = new InvReconfirmationDetailKpiAdapter(this, itemList,id);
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

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetInvReconfirmDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    ahLoadTransferDetailGdAdapter.notifyDataSetChanged();

                } else {
                    tvNoData.setVisibility(View.GONE);
                    itemList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetInvReconfirmDetailJson, Constants.JSON_ARRAY_RESULT);

                    if (res == null || res.length == 0) {
                        Log.e("InvReconfirmDetail", "Response parsing failed or empty result array");
                        if (progressBar.isShowing()) progressBar.dismiss();
                        tvNoData.setVisibility(View.VISIBLE);
                        return;
                    }

                    for (int i = 0; i < res.length; i++) {
                        InvReconfirmDataModel model = new InvReconfirmDataModel();
                        model.setItmId(res[i][0]);
                        model.setItemCode(res[i][1]);
                        if (languageManager.getLang().equals("en")) {
                            model.setItemName(res[i][2]);
                        } else {
                            model.setItemName(res[i][18]);
                        }
                        model.setCurrStkLUom(res[i][3]);
                        model.setCurrStkHUom(res[i][4]);
                        model.setCurrStkLUomQty(res[i][5]);
                        model.setCurrStkHUomQty(res[i][6]);
                        model.setPhyLUom(res[i][7]);
                        model.setPhyHUom(res[i][8]);
                        model.setPhyLQty(res[i][9]);
                        model.setPhyHQty(res[i][10]);
                        model.setDescLUom(res[i][11]);
                        model.setDescHUom(res[i][12]);
                        model.setDescLQty(res[i][13]);
                        model.setDescHQty(res[i][14]);
                        model.setCatId(res[i][15]);
                        model.setSubCatId(res[i][16]);
                        model.setNewlyAdded(res[i][17]);
                        model.setSpec(res[i][19]);
                        model.setWeighing_item(RouteItemsTableAdapter.getWeighingItem(res[i][0]));

                        itemList.add(model);
                    }

                    ahLoadTransferDetailGdAdapter.notifyDataSetChanged();

                    for (String[] re : res) {
                        if (re[20] != null && !re[20].equals("[]")) {
                            String batchJson = "{\"BatchList\":" + re[20] + "}";
                            String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.invBatchJson, Constants.JSON_ARRAY_BATCHLIST);

                            if (resNew != null) {
                                ArrayList<BatchArrayList> batchArray = new ArrayList<>();
                                for (int j = 0; j < resNew.length; j++) {
                                    BatchArrayList model1 = new BatchArrayList();
                                    model1.setItemId(re[0]);
                                    model1.setBatch_Code(resNew[j][1]);
                                    model1.setBatch_Date(resNew[j][3]);
                                    model1.setBatch_Uom(resNew[j][5]);
                                    model1.setSysQty(resNew[j][4]);
                                    model1.setLih_id(id);
                                    model1.setSpec(re[19]);
                                    batchArray.add(model1);
                                }

                                if (re[19].equals("Y") || re[19].equals("S")) {
                                    KpiInventoryReconfirmationBatchTableAdapter.insertAllBatchData(batchArray);
                                }
                            }
                        }
                    }
//                    }
//                    catch (Exception e){
//                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok),  "","","");
//
//                    }

                    setCategorySpinner();


//                    tvCount.setText(String.valueOf(customer_list.size()));
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            }
            break;
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetInvReconfirmDetailTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
        }
    }
}