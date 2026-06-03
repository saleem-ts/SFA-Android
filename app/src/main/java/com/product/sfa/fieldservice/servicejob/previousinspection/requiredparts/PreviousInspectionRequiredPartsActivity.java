package com.product.sfa.fieldservice.servicejob.previousinspection.requiredparts;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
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
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;

import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetServiceJobRequiredPartsKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceJobRequiredPartsPHP;
import static com.product.sfa.utils.volley.Constants.GetServiceJobRequiredPartsTag;

public class PreviousInspectionRequiredPartsActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    String jobId;
    EditText etSearch;
    ImageView ivClear;
    View ablCustomerSelection;
    CardView cvSpinnerCat,cvSpinnerSubCat,cvSearch;
    TextView tvCategory,tvBrand,tvItem,tvUom,tvTitle,tvQty,tvNoData,etRemarks;
    Button btnConfirm;
    RecyclerView rvItemInvoice;
    RelativeLayout rlBack,rlBottom;
    ImageView ivMenu;
    LanguageManager languageManager;
    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();
    ProgressBar progressBar;
    private LogFile logFile;


    private Spinner categorySpinner, subCatSpinner;
    ArrayList<SpinnerDataModel> categoryList, subCatList;
    SpinnerAdapter categoryAdapter,subCatAdapter;


    private PreviousInspectionRequiredPartsAdapter requiredPartsAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CategoryTableAdapter.init(this);
        BrandTableAdapter.init(this);
        setContentView(R.layout.activity_previous_inspection_required_parts);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecyclerView();
//        setCategorySpinner();
//        setsubCatSpinner();
        getDetailData();
        listners();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("jobId")) {
            jobId = getIntent().getStringExtra("jobId");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
    private void cast(){
        ablCustomerSelection = findViewById(R.id.abl_customer_selection);
        rlBack = ablCustomerSelection.findViewById(R.id.rl_back);
        tvTitle = ablCustomerSelection.findViewById(R.id.tv_activity_title);
        ivMenu = findViewById(R.id.iv_menu);
        cvSearch = findViewById(R.id.cv_search);
        rlBottom = findViewById(R.id.rl_bottom);
        cvSpinnerCat = findViewById(R.id.cv_spinner_cat);
        cvSpinnerSubCat = findViewById(R.id.cv_spinner_subCat);
        tvBrand = findViewById(R.id.tv_select_part_brand);
        tvCategory = findViewById(R.id.tv_select_part_category);
        tvItem = findViewById(R.id.tv_item);
        tvUom = findViewById(R.id.tv_uom);
        tvQty = findViewById(R.id.tv_qty);
        ivClear = findViewById(R.id.iv_clear);
        btnConfirm = findViewById(R.id.btn_confirm_loadin);
        etSearch = findViewById(R.id.et_search);
        ivMenu = findViewById(R.id.iv_menu);
        rvItemInvoice = findViewById(R.id.rv_items_invoice);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        tvNoData = findViewById(R.id.tv_nodata);
        etRemarks = findViewById(R.id.et_comment_details);
        categoryList = new ArrayList<>();
        subCatList = new ArrayList<>();
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        if (logFile == null)
            logFile = new LogFile(this);
    }

    public void getDetailData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetServiceJobRequiredPartsPHP)
                    .setListener(this)
                    .setKeys(GetServiceJobRequiredPartsKeys)
                    .setValues(new String[]{jobId})
                    .setTag(GetServiceJobRequiredPartsTag)
                    .setLogfile(true)
                    .start();

        } else {
            setCategorySpinner();
            setsubCatSpinner();

            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }

        }
    }

    private void listners(){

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
                    requiredPartsAdapter.updateList(filter(editable.toString().trim()));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    requiredPartsAdapter.updateList(sales_details);
                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                spinnerFilter(categoryList.get(position).getId(),subCatList.get(subCatSpinner.getSelectedItemPosition()).getId());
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
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < sales_details.size(); i++) {
            SalesDetailDataModel model = sales_details.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            }else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
                if (catId.equals(model.getCatID())) {
                    list.add(model);
                }
            }
            else if(catId.equals("0") && !(subCatId.equals("0"))){
                if(subCatId.equals(model.getBrandId())){
                    list.add(model);
                }
            }
            else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getCatID()) && subCatId.equals(model.getBrandId())) {
                    list.add(model);
                }
            }

        }
        requiredPartsAdapter.updateList(list);

//        if (progressBar.isShowing()) {
//            progressBar.dismiss();
//        }
//        if (list.size() == 0) {
//            tvNoData.setVisibility(View.VISIBLE);
//        } else {
//            tvNoData.setVisibility(View.GONE);
//        }
    }
    public ArrayList<SalesDetailDataModel> filter(String searchKey) {
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < sales_details.size(); i++) {
            SalesDetailDataModel model = sales_details.get(i);
            if (model.getItm_code().toLowerCase().contains(searchKey) || model.getItm_name().toLowerCase().contains(searchKey) ) {
                list.add(model);
            }
        }
        return list;
    }

    private void initItemsRecyclerView() {
        rvItemInvoice = findViewById(R.id.rv_items_invoice);
        setCustomerLayoutManager();
        requiredPartsAdapter = new PreviousInspectionRequiredPartsAdapter(this, sales_details);
        rvItemInvoice.setAdapter(requiredPartsAdapter);
    }


    private void setCustomerLayoutManager() {
        rvItemInvoice.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.required_parts));
        ivMenu.setVisibility(View.INVISIBLE);
    }

    private void setCategorySpinner() {
        try {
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

            categoryAdapter = new SpinnerAdapter(PreviousInspectionRequiredPartsActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
        }

    }

    private void setsubCatSpinner() {
        try {
            subCatList.clear();
            ArrayList<BrandDataModel> subCateList = BrandTableAdapter.getAllBrands();
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.all_brand));
            subCatList.add(dataModel);
            for (int i = 0; i < subCateList.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(subCateList.get(i).getBrd_id());
                if (languageManager.getLang().equals("en")) {
                    data.setName(subCateList.get(i).getBrd_name());
                } else if (languageManager.getLang().equals("ar")) {
                    data.setName(subCateList.get(i).getBrd_name_arabic());
                }
                subCatList.add(data);
            }

            subCatAdapter = new SpinnerAdapter(PreviousInspectionRequiredPartsActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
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

    private void handleResponseLoadInDetail(String response) {
        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceJobRequiredPartsJson, Constants.JSON_ARRAY_RESULT);
        if (res.length > 0) {
            clearData();
            int i = 0;
            for (String[] re : res) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                model.setItm_code(re[2]);
                model.setItm_name(re[3]);
                model.setHuomname(re[4]);
                model.setCaseQty(re[5]);
                model.setCatID(re[8]);
                model.setBrandId(re[9]);
                i++;
                sales_details.add(model);

                if(re[7].equals("0")){
                    rlBottom.setVisibility(View.GONE);
                }else {
                    rlBottom.setVisibility(View.VISIBLE);
                    etRemarks.setText(re[7]);

                }


            }
            requiredPartsAdapter.notifyDataSetChanged();
            requiredPartsAdapter.updateList(sales_details);

            if (sales_details.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            if (progressBar != null && progressBar.isShowing()){
                progressBar.dismiss();
            }
        } else {

            if (progressBar != null && progressBar.isShowing()){
                progressBar.dismiss();
            }
        }
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void clearData() {
        sales_details.clear();
        requiredPartsAdapter.notifyDataSetChanged();
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetServiceJobRequiredPartsTag: {

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }

                    tvNoData.setVisibility(View.VISIBLE);
                    clearData();
                    requiredPartsAdapter.notifyDataSetChanged();
                    setCategorySpinner();
                    setsubCatSpinner();

                } else {
                    try {
                        setCategorySpinner();
                        setsubCatSpinner();
                        tvNoData.setVisibility(View.GONE);

                        clearData();

                        requiredPartsAdapter.notifyDataSetChanged();
                        handleResponseLoadInDetail(response);
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetServiceJobRequiredPartsPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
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
            case GetServiceJobRequiredPartsTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.GetServiceJobRequiredPartsPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
        }
    }
}