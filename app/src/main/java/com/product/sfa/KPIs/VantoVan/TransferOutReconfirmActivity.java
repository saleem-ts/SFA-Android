package com.product.sfa.KPIs.VantoVan;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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

import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TempTrOutBatchTableAdapter;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutDataModel;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.KPIBatchDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetInvRecHeader;
import static com.product.sfa.utils.volley.Constants.GetInvRecHeaderRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetInvRecHeaderTag;
import static com.product.sfa.utils.volley.Constants.GetTransferDetail;
import static com.product.sfa.utils.volley.Constants.GetTransferDetailKeys;
import static com.product.sfa.utils.volley.Constants.GetTransferDetailTag;

public class TransferOutReconfirmActivity  extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    public ProgressBar progressBar;
    RecyclerView rvItems;
    View inventView;
    TextView tvAppBarTitle, tvRouteName,tvNoData;
    TransferOutReconfirmAdapter tranOutReconfirmAdapter;
    EditText etSearch;
    ImageView ivFilter, ivClear;
    TextView btnReConfirm, btnReject;
    RelativeLayout rl_Back;
    LanguageManager languageManager;
    String page, transferID, transDate, transStatus, routeName;
    private ArrayList<TransferOutDataModel> item_list = new ArrayList<>();
    private LogFile logFile;
    RelativeLayout rlButton;
    Handler handler = new Handler();
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RouteItemsTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        TransferOutHeaderTableAdapter.init(this);
        TransferOutDetailTableAdapter.init(this);
        FilterTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        KPIBatchDetailsTableAdapter.init(this);
        setContentView(R.layout.activity_transfer_out_complete);
        getIntentValues();
        cast();
        initValuesToViews();
        listners();
        initItemsRecyclerView();
        getTransferOutItemData();
    }
    @Override
    public void onResume() {
        super.onResume();
    }
    public void onBackPressed()
    {
        FilterTableAdapter.clearAllFiltersForPage("TrOutReCnfrm");
        {
            finish();
        }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("page")) {
            page = getIntent().getStringExtra("page");
            transferID = getIntent().getStringExtra("transferID");
            transDate = getIntent().getStringExtra("transDate");
            transStatus = getIntent().getStringExtra("transStatus");
            routeName = getIntent().getStringExtra("routeName");

        } else {
            throw new RuntimeException("No page has been send via intent");
        }

    }

    private void cast() {

        inventView = findViewById(R.id.abl_customer_selection);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        rl_Back = inventView.findViewById(R.id.rl_back);
        tvRouteName = findViewById(R.id.tv_route);
        etSearch = findViewById(R.id.et_search_transfer_out_activity);
        ivFilter = findViewById(R.id.iv_filter_Transfer_out_Activity);
        ivClear = findViewById(R.id.iv_clear_transfer_out_activity);
        btnReConfirm = findViewById(R.id.tv_reconfirm_tran_out_details);
        btnReject = findViewById(R.id.tv_reject_tran_out_details);
        rlButton = findViewById(R.id.rl_button_transfer_out_activity);
        tvNoData = findViewById(R.id.tv_nodata_transfer_out_activity);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.rl_transfer_out_activity));

        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);

    }

    private void initValuesToViews() {
        tvAppBarTitle.setText(getResources().getString(R.string.Trasfer_Out));
        tvRouteName.setText(routeName);
        if(transStatus.equals("SR") || transStatus.equals("SJ") || transStatus.equals("RM")){
            rlButton.setVisibility(View.GONE);
        }else {
            rlButton.setVisibility(View.VISIBLE);
        }
    }

    private void listners() {
        rl_Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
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
                tranOutReconfirmAdapter.updateList(filter(editable.toString().toLowerCase()));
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
            intent.putExtra("fromPage", "TrOutReCnfrm");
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

        categoryAdapter = new SpinnerAdapter(TransferOutReconfirmActivity.this, categoryList);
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

        subCatAdapter = new SpinnerAdapter(TransferOutReconfirmActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<TransferOutDataModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            TransferOutDataModel model = item_list.get(i);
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
        tranOutReconfirmAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
    }

    private void filteredData() {

        if (FilterTableAdapter.getAllFiltersForPage("TrOutReCnfrm", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("TrOutReCnfrm", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<TransferOutDataModel> list = new ArrayList<>();
            for (int i = 0; i < item_list.size(); i++) {
                TransferOutDataModel model = item_list.get(i);
                if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatId())) {
                    list.add(model);
                }
            }
            tranOutReconfirmAdapter.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            //  ivDot.setVisibility(View.VISIBLE);
        }
        else {
            tranOutReconfirmAdapter.updateList(item_list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(item_list.size() == 0){
                tvNoData.setVisibility(View.VISIBLE);
            }else{
                tvNoData.setVisibility(View.GONE);
            }
            //  ivDot.setVisibility(View.INVISIBLE);

        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("TrOutReCnfrm", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("TrOutReCnfrm", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }


    public ArrayList<TransferOutDataModel> filter(String searchKey) {
        ArrayList<TransferOutDataModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            TransferOutDataModel model = item_list.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey) || model.getItemCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void initItemsRecyclerView() {

        rvItems = findViewById(R.id.rv_items_transfer_out_activity);
        setCustomerLayoutManager();
        tranOutReconfirmAdapter = new TransferOutReconfirmAdapter(this, item_list,transferID,transStatus);
        rvItems.setAdapter(tranOutReconfirmAdapter);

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

    private void getTransferOutItemData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetTransferDetail)
                    .setTag(GetTransferDetailTag)
                    .setListener(this)
                    .setKeys(GetTransferDetailKeys)
                    .setValues(new String[]{transferID})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
//        item_list.clear();
//        ArrayList<TransferOutDataModel> list = new ArrayList<>();
//        list.addAll(TransferOutDetailTableAdapter.getAllTransferOutDetailsReconfirmAHData(transferID));
//        for (int i = 0; i < list.size(); i++) {
//            TransferOutDataModel model = new TransferOutDataModel();
//            if(languageManager.getLang().equals("en")) {
//                model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItmId()));
//            }else {
//                model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItmId()));
//            }
//            model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItmId()));
//            model.setItmId(list.get(i).getItmId());
//            model.setCatId(list.get(i).getCatId());
//            model.setSubCatId(list.get(i).getSubCatId());
//            model.setTrnOutHUomQty(list.get(i).getTrnOutHUomQty());
//            model.setTrnOutHUom(list.get(i).getTrnOutHUom());
//            model.setTrnOutLUomQty(list.get(i).getTrnOutLUomQty());
//            model.setTrnOutLUom(list.get(i).getTrnOutLUom());
//            model.setConfirmHQty(list.get(i).getConfirmHQty());
//            model.setConfirmLQty(list.get(i).getConfirmLQty());
//            model.setAdjHQty(list.get(i).getAdjHQty());
//            model.setAdjLQty(list.get(i).getAdjLQty());
//            item_list.add(model);
//
//        }
//        tranOutReconfirmAdapter.notifyDataSetChanged();
//        setCategorySpinner();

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
            case GetTransferDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    tranOutReconfirmAdapter.notifyDataSetChanged();

                } else {
                    tvNoData.setVisibility(View.GONE);
                    item_list.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetTransferDetailJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        try {
                            for (String[] re : res) {
                                TransferOutDataModel model = new TransferOutDataModel();
                                if(languageManager.getLang().equals("en"))
                                    model.setItemName(re[0]);
                                else
                                    model.setItemName(re[15]);
                                model.setItemCode(re[1]);
                                model.setTrnOutHUom(re[2]);
                                model.setTrnOutLUom(re[3]);
                                model.setTrnOutHUomQty(re[4]);
                                model.setTrnOutLUomQty(re[5]);
                                model.setConfirmHQty(re[6]);
                                model.setConfirmLQty(re[7]);
                                model.setAdjHQty(re[8]);
                                model.setAdjLQty(re[9]);
                                model.setCatId(re[10]);
                                model.setSubCatId(re[11]);
                                model.setItmId(re[12]);
                                model.setTransferCode(transferID);
                                model.setSpec(re[14]);
                                item_list.add(model);
                                batchDetail(re[13], re[12],re[14]);

                            }
                            tranOutReconfirmAdapter.notifyDataSetChanged();
                        }catch (Exception e) {
                            Log.e("Error", "Exception in processing response: " + e.getMessage());
                        }
                    }else {
                        Log.d("LoopCheck", "No data found in res array");
                    }

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    setCategorySpinner();

                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetTransferDetailTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetTransferDetailTag);
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }

    private void batchDetail(String batchJsonString,String item_id,String spec) {
        try {
            String batchJson = "{\"TransferBatchDetail\":" + batchJsonString + "}";
            Log.d("BatchJson", batchJson);
            ArrayList<BatchArrayList> batchArray = new ArrayList<>();
            String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.VantoVanBatchDetailKpiJson, Constants.JSON_ARRAY_BATCH_SERIAL_DETIAL);
            for (String[] res : resNew) {
                BatchArrayList model = new BatchArrayList();
                model.setItemId(item_id);
                model.setItemCode(res[0]);
                if(languageManager.getLang().equals("en"))
                    model.setItemName(res[1]);
                else
                     model.setItemName(res[11]);
                model.setBatch_Code(res[2]);
                model.setBatch_Date(res[3]);
                model.setBatch_Uom(res[5]);
                model.setSysQty(res[6]);
                model.setAdj_Qty(res[7]);
                model.setLiQty(res[8]);
                model.setBatchID(res[10]);
                model.setSpec(spec);
                model.setInvoiceNumber(transferID);
                batchArray.add(model);
            }
            KPIBatchDetailsTableAdapter.insertAllBatch(batchArray);
        } catch (Exception e) {
            Log.e("Error", "Batch JSON Processing Exception: " + e.getMessage());
        }
    }
}