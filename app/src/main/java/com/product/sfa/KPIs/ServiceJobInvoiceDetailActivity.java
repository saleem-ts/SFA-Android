package com.product.sfa.KPIs;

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

import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailServiceJobTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

public class ServiceJobInvoiceDetailActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners{

    View ablCustomerSelection;
    CardView cvSpinnerCat,cvSpinnerSubCat,cvSearch;
    TextView tvCategory,tvNoData,tvPayType,tvBrand,tvItem,tvUom,tvTitle,tvQty,tvChargeable,tvTotalItem,tvTotalVal,tvDisc,tvSubtotal,tvSubtotalVal,tvVat,tvVatVal,tvGrandTotal,tvGrandTotalVal;
    Button btnConfirm,btnPendingApproval,btnOverride;
    RecyclerView rvItemInvoice;
    RelativeLayout rlBack;
    String customerId,PayType,transaction_id,reqId,isPage="",jobId,pKey="",Vat,TotalInvoiceAmt,SubTotal,TotalSalesAmt;
    ImageView ivClear,ivMenu;
    EditText etSearch,etDiscVal;
    public ProgressBar progressBar;

    LanguageManager languageManager;

    private Spinner categorySpinner, subCatSpinner;
    ArrayList<SpinnerDataModel> categoryList, subCatList;
    SpinnerAdapter categoryAdapter,subCatAdapter;


    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();
    private ServiceJobInvoiceKpiDetailAdapter serviceJobItemPartAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ItemsUOMTableAdapter.init(this);
        InvoiceDetailServiceJobTableAdapter.init(this);
        BrandTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        setContentView(R.layout.activity_previous_inspection_consumed_parts);

        getIntentValues();
        cast();
        initValuesToViews();
        setCategorySpinner();
        setsubCatSpinner();
        initItemsRecyclerView();
        getDetailData();
        listners();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("pKey")) {
            pKey = getIntent().getStringExtra("pKey");
            Vat = getIntent().getStringExtra("Vat");
            TotalInvoiceAmt = getIntent().getStringExtra("TotalInvoiceAmt");
            SubTotal = getIntent().getStringExtra("SubTotal");
            TotalSalesAmt = getIntent().getStringExtra("TotalSalesAmt");
            PayType = getIntent().getStringExtra("PayType");

        } else {
            throw new RuntimeException("No customerId has been send via intent");
        }

    }

    private void initValuesToViews() {

        tvTitle.setText(getString(R.string.Consumed_Parts));

        tvGrandTotalVal.setText(" AED "+TotalSalesAmt);
        tvVatVal.setText(Vat);
        tvTotalVal.setText(SubTotal);
        tvSubtotalVal.setText(SubTotal);
        if (PayType.equals("CR"))
        tvPayType.setText(getString(R.string.Credit));
        else
        tvPayType.setText(getString(R.string.cash_)+PayType);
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

    private void initItemsRecyclerView() {
        rvItemInvoice = findViewById(R.id.rv_items_invoice_details_history);
        setCustomerLayoutManager();
        serviceJobItemPartAdapter = new ServiceJobInvoiceKpiDetailAdapter( this, sales_details);
        rvItemInvoice.setAdapter(serviceJobItemPartAdapter);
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
    private void cast() {
        try {
            ablCustomerSelection = findViewById(R.id.abl_customer_selection);
            rlBack = ablCustomerSelection.findViewById(R.id.rl_back);
            tvTitle = ablCustomerSelection.findViewById(R.id.tv_activity_title);
            cvSearch = findViewById(R.id.cv_search);
            cvSpinnerCat = findViewById(R.id.cv_spinner_cat);
            cvSpinnerSubCat = findViewById(R.id.cv_spinner_subCat);
            tvBrand = findViewById(R.id.tv_select_part_brand);
            tvCategory = findViewById(R.id.tv_select_part_category);
            tvNoData = findViewById(R.id.tv_nodata);
            tvPayType = findViewById(R.id.tv_PayType);
            tvItem = findViewById(R.id.tv_item);
            tvUom = findViewById(R.id.tv_uom);
            tvQty = findViewById(R.id.tv_qty);
            ivClear = findViewById(R.id.iv_clear);
            tvChargeable = findViewById(R.id.tv_chargeable);
            tvTotalItem = findViewById(R.id.tv_total_item_part);
            tvTotalVal = findViewById(R.id.tv_total_val_invoice_details_history);
            tvDisc = findViewById(R.id.tv_discount_invoice_details_history);
            etDiscVal = findViewById(R.id.et_discount_val_invoice_details_history);
            tvSubtotal = findViewById(R.id.tv_subtotal_details_history);
            tvSubtotalVal = findViewById(R.id.tv_sub_total_val_invoice_details_history);
            tvVat = findViewById(R.id.tv_vat_details_history);
            tvVatVal = findViewById(R.id.tv_vat_val_invoice_details_history);
            tvGrandTotal = findViewById(R.id.tv_grand_total_invoice_detail_history);
            tvGrandTotalVal = findViewById(R.id.tv_grand_total_val_invoice_detail_history);
            btnOverride = findViewById(R.id.btn_override);
            btnPendingApproval = findViewById(R.id.btn_send_for_approval);
            btnConfirm = findViewById(R.id.btn_confirm_loadin);
            etSearch = findViewById(R.id.et_search);
            ivMenu = findViewById(R.id.iv_menu);
            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);
            categoryList = new ArrayList<>();
            subCatList = new ArrayList<>();
            languageManager = new LanguageManager(this);
            progressBar = new ProgressBar(this);
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }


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

            categoryAdapter = new SpinnerAdapter(ServiceJobInvoiceDetailActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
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

            subCatAdapter = new SpinnerAdapter(ServiceJobInvoiceDetailActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }


    private void listners() {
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
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                        serviceJobItemPartAdapter.updateList(filter(editable.toString().trim()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        serviceJobItemPartAdapter.updateList(sales_details);
                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });

            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    spinnerFilter(categoryList.get(position).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId());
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
        } catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
        }
    }
    public ArrayList<SalesDetailDataModel> filter(String searchKey) {
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        try {
            for (int i = 0; i < sales_details.size(); i++) {
                SalesDetailDataModel model = sales_details.get(i);
                if (model.getItm_code().toLowerCase().contains(searchKey) || model.getItm_name().toLowerCase().contains(searchKey)) {
                    list.add(model);
                }
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
        return list;
    }

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < sales_details.size(); i++) {
            SalesDetailDataModel model = sales_details.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            } else if (!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))) {
                if (catId.equals(model.getCatID())) {
                    list.add(model);
                }
            } else if (catId.equals("0") && !(subCatId.equals("0"))) {
                if (subCatId.equals(model.getBrandId())) {
                    list.add(model);
                }
            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getCatID()) && subCatId.equals(model.getBrandId())) {
                    list.add(model);
                }
            }

        }
        serviceJobItemPartAdapter.updateList(list);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public void getDetailData() {
        try {

            sales_details.clear();

            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            list = InvoiceDetailServiceJobTableAdapter.getNewOrderRequestData(pKey);
            for (int i = 0; i < list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                model.setItm_code(list.get(i).getItm_code());
                model.setItm_name(list.get(i).getItm_name());
                model.setCatID(list.get(i).getCatID());
                model.setBrandId(list.get(i).getBrandId());
                model.setHuomname(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getH_uom_id()));
                model.setCaseQty(list.get(i).getH_uom_qty());
                model.setCasePrice(list.get(i).getH_uom_price());
                model.setLineTotal(list.get(i).getLineTotal());
                model.setDiscAmt(list.get(i).getDiscAmt());
                model.setIsChargable(RouteItemsSelUOMTableAdapter.getIsChargable(list.get(i).getH_uom_id()));
                sales_details.add(model);


            }
            serviceJobItemPartAdapter.notifyDataSetChanged();
            serviceJobItemPartAdapter.updateList(sales_details);


            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }


            if(sales_details.size()>0){
                tvNoData.setVisibility(View.GONE);
            }
            else {
                tvNoData.setVisibility(View.VISIBLE);
            }
            // priceCalculation();
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "","","");
        }
    }

    private void clearData() {
        sales_details.clear();
        serviceJobItemPartAdapter.notifyDataSetChanged();
    }


    private void handleResponseLoadInDetail(String response) {

        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceJobInvoiceJson,
                Constants.JSON_ARRAY_RESULT);
        tvVatVal.setText(res[0][0]);
        tvGrandTotalVal.setText(res[0][1]);
        tvTotalVal.setText(res[0][2]);
        tvSubtotalVal.setText(res[0][2]);


        for (String[] re : res) {
            String JobHeaderJson = "{\"ItemData\":" + re[3] + "}";
            String[][] resNew = CustomVolleyRequest.returnResponse(JobHeaderJson, Constants.GetServiceJobInvoiceItemsJson,
                    Constants.JSON_ARRAY_ITEM);
//            if (resNew.length > 0) {
            clearData();
            for (int j = 0; j < resNew.length; j++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                model.setItm_code(resNew[j][0]);
                model.setItm_name(resNew[j][1]);
                model.setCatID(resNew[j][3]);
                model.setBrandId(resNew[j][4]);
                model.setHuomname(resNew[j][6]);
                model.setCaseQty(resNew[j][7]);
                model.setCasePrice(resNew[j][8]);
                model.setLineTotal(resNew[j][9]);
                model.setDiscAmt(resNew[j][10]);
                model.setIsChargable(resNew[j][5]);
                sales_details.add(model);


            }
            serviceJobItemPartAdapter.notifyDataSetChanged();
            serviceJobItemPartAdapter.updateList(sales_details);

            if (sales_details.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
//            }
        }

        if (progressBar != null && progressBar.isShowing()){
            progressBar.dismiss();
        }
    }


//    @Override
//    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
//        switch (String.valueOf(tag)) {
//            case GetServiceJobInvoiceTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    if (progressBar != null && progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
//
//                    tvNoData.setVisibility(View.VISIBLE);
//                    setCategorySpinner();
//                    setsubCatSpinner();
//
//                } else {
//                    setCategorySpinner();
//                    setsubCatSpinner();
//                    tvNoData.setVisibility(View.GONE);
//
//                    clearData();
//
//                    handleResponseLoadInDetail(response);
//                }
//
//                break;
//            }
//
//            default:
//                break;
//
//        }
//    }
//
//    @Override
//    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
//        switch ((String) tag) {
//            case GetServiceJobInvoiceTag: {
//                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "","","");
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
//            }
//        }
//    }
}