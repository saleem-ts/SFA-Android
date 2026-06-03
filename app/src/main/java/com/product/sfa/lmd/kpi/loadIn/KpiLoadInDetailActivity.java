package com.product.sfa.lmd.kpi.loadIn;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsArrayList;
import com.product.sfa.lmd.action_history.AHLoadIn.AHLoadInBatchTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;

public class KpiLoadInDetailActivity extends AppCompatActivity implements  CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners{

    private KpiLoadInDetailAdapter loadInItemsAdapter;
    private ArrayList<LoadInDetailsArrayList> item_list = new ArrayList<>();

    private RecyclerView rvItems;
    ImageView ivBack,ivSearch,ivClear,ivFilter,ivDot;
    Button btnAlphabet;
    RelativeLayout rl_title;
    EditText etSearch;
    String cs_name,dspId,date,orderId,cusCode,customerID,time;
    ProgressBar progressBar;
    private LogFile logFile;
    ImageView iv_menu;
    TextView tvActivityTitle,tvId,tvName,tvPhone,tvDate,tvTime,tvOrderType,tvNoData,tvCusCode,tvStatus;
    View albView;
    LanguageManager languageManager;
    Handler handler = new Handler();
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;



    @Override
    protected void onCreate(Bundle savedInstanceState) {

        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpi_load_in_detail);
        AHLoadInBatchTableAdapter.init(this);
        AHLoadInBatchTableAdapter.deleteTempTable();
        getIntentValues();
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        getLoadIndata();
        listener();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void listener() {
        try {
            rl_title.setOnClickListener(view -> {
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
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }
    private void spinnerFilter(String catId, String subCatId) {
        try {
            ArrayList<LoadInDetailsArrayList> list = new ArrayList<>();
            for (int i = 0; i < item_list.size(); i++) {
                LoadInDetailsArrayList model = item_list.get(i);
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
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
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

            subCatAdapter = new SpinnerAdapter(KpiLoadInDetailActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }
    public ArrayList<LoadInDetailsArrayList> filter(String searchKey) {
        ArrayList<LoadInDetailsArrayList> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            LoadInDetailsArrayList model = item_list.get(i);
            if (model.getPrd_Name().toLowerCase().contains(searchKey) || model.getPrd_NameArabic().toLowerCase().contains(searchKey) || model.getPrd_Code().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_load_in_details_history);
        setCustomerLayoutManager();
        loadInItemsAdapter = new KpiLoadInDetailAdapter(this, item_list);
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
    private void getLoadIndata() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            String id = LoginSharedPref.getRouteId();

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.SelKpiLoadInDetail)
                    .setTag(Constants.SelKpiLoadInDetailTag)
                    .setKeys(Constants.SelKpiLoadInDetailKeys)
                    .setValues(new String[]{dspId})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            setCategorySpinner();
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", Constants.UserListTag, null);
        }
    }

    @Override
    public void onBackPressed() {
        FilterTableAdapter.clearAllFiltersForPage("FilterFlag");
        finish();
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

            categoryAdapter = new SpinnerAdapter(KpiLoadInDetailActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }

    }
    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        iv_menu = albView.findViewById(R.id.iv_menu);
        iv_menu.setVisibility(View.VISIBLE);
        ivSearch = findViewById(R.id.iv_search_load_in_details_history);
        etSearch = findViewById(R.id.tv_search_load_in_details_history);
        ivClear = findViewById(R.id.iv_clear_load_in_details_history);
        ivDot = findViewById(R.id.iv_greendot_load_in_details_history);
        ivFilter = findViewById(R.id.iv_filter_load_in_details_history);
        tvId = findViewById(R.id.tv_dispatch_id_fully_container);
        tvName = findViewById(R.id.tv_customer_name_fully_container);
        tvPhone =findViewById(R.id.tv_customer_id_fully_container);
        tvDate = findViewById(R.id.tv_customer_date_fully_container);
        tvCusCode = findViewById(R.id.tv_cus_code_fully_container);
        tvStatus = findViewById(R.id.tv_Active_loadin_history_adapter);
//        tvSepartor = findViewById(R.id.tv_customer_code_sep_fully_container);
        btnAlphabet = findViewById(R.id.btn_customer_icon_fully_container);
        tvTime = findViewById(R.id.tv_customer_time_fully_container);
//        tvDivider = findViewById(R.id.tv_divider1_fully_container);
        tvNoData = findViewById(R.id.tv_nodata_loadin_details_history);
        rl_title = albView.findViewById(R.id.rl_back);
        tvOrderType = findViewById(R.id.tv_order_type_loadin_detail_history);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);

        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.rl_load_in_details_history));


    }
    private void initValuesToViews() {
    try {
        tvActivityTitle.setText(getResources().getString(R.string.KPI_Load_In_Detail));
        iv_menu.setVisibility(View.GONE);
        tvTime.setVisibility(View.VISIBLE);
        tvPhone.setText(orderId);
        tvDate.setText(date);
        tvTime.setText(time);
        tvCusCode.setText(cusCode);
        tvName.setText(cs_name);
    }
    catch (Exception e){
        showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
}
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("orderId")) {
            cs_name = getIntent().getStringExtra("cs_name");
            orderId = getIntent().getStringExtra("orderId");
            dspId = getIntent().getStringExtra("dsp_id");
            date = getIntent().getStringExtra("date");
            cusCode = getIntent().getStringExtra("cusCode");
            customerID = getIntent().getStringExtra("customerID");
            time = getIntent().getStringExtra("time");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void handleResponseLoadInDetail(String response) {
        try {
            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelKpiLoadInDetailJson, Constants.JSON_ARRAY_RESULT);
            if (res.length > 0) {
                clearData();
                int i = 0;
                for (String[] re : res) {
                    LoadInDetailsArrayList model = new LoadInDetailsArrayList();
                    model.setLid_prd_ID(re[0]);
                    model.setPrd_Code(re[1]);
                    model.setPrd_Name(re[2]);
                    model.setLI_H_UOM(re[3]);
                    model.setLI_H_Qty(re[4]);
                    model.setLI_L_UOM(re[5]);
                    model.setLI_L_Qty(re[6]);
                    model.setAdj_H_UOM(re[7]);
                    model.setCsAdjQty(re[8]);
                    model.setAdj_L_UOM(re[9]);
                    model.setPcAdjQty(re[10]);
                    model.setFinal_H_UOM(re[11]);
                    model.setFinal_H_Qty(re[12]);
                    model.setFinal_L_UOM(re[13]);
                    model.setFinal_L_Qty(re[14]);
                    model.setTotal_Qty(re[15]);
                    model.setDsdId(re[16]);
                    model.setDsd_dsp_ID(re[17]);
                    model.setPrd_NameArabic(re[18]);
                    model.setSpec(re[19]);
                    model.setCatId(re[20]);
                    model.setSubCatId(re[21]);
                    model.setEnableOrderHold(re[22]);
                    model.setEnableReturnHold(re[23]);
                    model.setEnableDeliveryHold(re[24]);
                    model.setVatPercent(re[25]);
                    model.setPru_Price(re[26]);
                    model.setBaseUom(re[28]);
                    model.setTransType(re[29]);
                    model.setHigherPrice(re[30]);
                    model.setLowerPrice(re[31]);
                    model.setReasonId(re[32]);
                    model.setWeighingItem(re[33]);
                    i++;
                    item_list.add(model);


                }
                loadInItemsAdapter.notifyDataSetChanged();

                if (item_list.size() == 0) {
                    tvNoData.setVisibility(View.VISIBLE);
//                    btnConfirm.setVisibility(View.INVISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                }
                for (String[] re : res) {
                    String batchJson = "{\"DispatchBatch\":" + re[27] + "}";
                    ArrayList<BatchArrayList> batchArray = new ArrayList<>();
                    String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.SelKpiLoadInDetailBatchJson,
                            Constants.JSON_ARRAY_DISPATCH_BATCH);

                    for (int j = 0; j < resNew.length; j++) {
                        BatchArrayList model1 = new BatchArrayList();
                        model1.setLih_id(resNew[j][0]);
                        model1.setDspSerialId(resNew[j][1]);
                        model1.setDspDetailId(resNew[j][2]);
                        model1.setBatch_Code(resNew[j][3]);
                        model1.setBatch_Date(resNew[j][4]);
                        model1.setBatch_Uom(resNew[j][5]);
                        model1.setOrderedQty(resNew[j][6]);
                        model1.setAdjQty(resNew[j][7]);
                        model1.setLiQty(resNew[j][8]);
                        model1.setItemId(re[0]);
                        model1.setSpec(re[19]);
                        model1.setTransType(re[29]);
                        batchArray.add(model1);

                    }
                    if (re[19].equals("Y") || re[19].equals("S")) {
                        AHLoadInBatchTableAdapter.insertAllBatchData(batchArray);
                    }

                }
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }

            }
            else {
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoadInDetailTag);
                    logFile.generateKeyValueLog("Response", response);

                }
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
       try{
        switch (String.valueOf(tag)) {
            case Constants.SelKpiLoadInDetailTag: {

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.SelKpiLoadInDetailTag);
                        logFile.generateKeyValueLog("Response", response);

                    }

                    tvNoData.setVisibility(View.VISIBLE);
                    clearData();
                    loadInItemsAdapter.notifyDataSetChanged();
                    setCategorySpinner();
//                    btnConfirm.setVisibility(View.INVISIBLE);
//                    btnReject.setVisibility(View.INVISIBLE);

                }
                else {
                    setCategorySpinner();
                    tvNoData.setVisibility(View.GONE);

                    clearData();

                    loadInItemsAdapter.notifyDataSetChanged();
                    handleResponseLoadInDetail(response);
                }
                if (FilterTableAdapter.getAllFiltersForPage("LoadIn", getString(R.string.flt_type_cat)).size() > 0 ||
                        FilterTableAdapter.getAllFiltersForPage("LoadIn", getString(R.string.flt_type_subcat)).size() > 0) {

                    ivDot.setVisibility(View.VISIBLE);
                } else {
                    ivDot.setVisibility(View.INVISIBLE);
                }
                break;
            }

            default:
                break;
        }
       } catch (Exception ex) {
           ex.printStackTrace();
           StackTraceElement element = ex.getStackTrace()[0];
           String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
           String fullMessage = String.valueOf(ex) + "\n" + location;
           showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
       }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.SelKpiLoadInDetailTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.SelKpiLoadInDetailTag, null);
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.SelKpiLoadInDetail);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
        }

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }
}