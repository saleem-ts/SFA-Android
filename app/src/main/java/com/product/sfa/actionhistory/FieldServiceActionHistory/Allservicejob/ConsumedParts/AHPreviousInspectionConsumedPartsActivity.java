package com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.ConsumedParts;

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

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.fieldservice.servicejob.ServiceChargeInvoiceAdapter;
import com.product.sfa.fieldservice.servicejob.previousinspection.consumedparts.PreviousInspectionConsumedPartsAdapter;
import com.product.sfa.fieldservice.servicejob.servicecharge.ServiceChargeArrayList;
import com.product.sfa.fieldservice.servicejob.servicecharge.ServiceChargeTempTableAdapter;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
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
import static com.product.sfa.utils.volley.Constants.GetServiceJobInvoiceKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceJobInvoicePHP;
import static com.product.sfa.utils.volley.Constants.GetServiceJobInvoiceTag;

public class AHPreviousInspectionConsumedPartsActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    View ablCustomerSelection;
    CardView cvSpinnerCat,cvSpinnerSubCat,cvSearch;
    TextView tvCategory,tvNoData,tvBrand,tvItem,tvUom,tvTitle,tvQty,tvChargeable,tvTotalItem,tvTotalVal,tvDisc,
            tvSubtotal,tvSubtotalVal,tvVat,tvVatVal,tvGrandTotal,tvGrandTotalVal,tvServiceCharge,tvServiceChargeTxt,tvServiceAmt;
    Button btnConfirm,btnPendingApproval,btnOverride;
    RecyclerView rvItemInvoice,rvServiceCharge;
    RelativeLayout rlBack,rlInvoiceHeaderSection,rlServiceChargeHeader;
    String customerId,transaction_id,reqId,isPage="",jobId;
    ImageView ivClear,ivMenu;
    EditText etSearch,etDiscVal;
    public ProgressBar progressBar;

    LanguageManager languageManager;

    private Spinner categorySpinner, subCatSpinner;
    ArrayList<SpinnerDataModel> categoryList, subCatList;
    SpinnerAdapter categoryAdapter,subCatAdapter;

    private ArrayList<ServiceChargeArrayList> service_charge_rv_list = new ArrayList<>();
    ServiceChargeInvoiceAdapter serviceChargeAdapter;


    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();
    private PreviousInspectionConsumedPartsAdapter serviceJobItemPartAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            BrandTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            setContentView(R.layout.activity_a_h_previous_inspection_consumed_parts);

            getIntentValues();
            cast();
            initValuesToViews();
            setCategorySpinner();
            setsubCatSpinner();
            initItemsRecyclerView();
            getDetailData();
            listners();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("jobId")) {
            jobId = getIntent().getStringExtra("jobId");

        } else {
            throw new RuntimeException("No customerId has been send via intent");
        }

    }

    private void initValuesToViews() {

            tvTitle.setText(R.string.Consumed_Parts);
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
        rvServiceCharge = findViewById(R.id.rv_service_charge);
        setCustomerLayoutManager();
        serviceJobItemPartAdapter = new PreviousInspectionConsumedPartsAdapter( this, sales_details);
        rvItemInvoice.setAdapter(serviceJobItemPartAdapter);
        serviceChargeAdapter = new ServiceChargeInvoiceAdapter( this, service_charge_rv_list);
        rvServiceCharge.setAdapter(serviceChargeAdapter);
    }


    private void setCustomerLayoutManager() {
        rvItemInvoice.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
        rvServiceCharge.setLayoutManager(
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
            tvServiceCharge = findViewById(R.id.tv_service_amt_val_invoice_details_history);
            rlInvoiceHeaderSection = findViewById(R.id.layout5);
            rlServiceChargeHeader = findViewById(R.id.layout_service_charge);
            tvServiceChargeTxt = findViewById(R.id.tv_service_charge);
            tvServiceAmt = findViewById(R.id.tv_service_amt_val_invoice_action_history);
            categoryList = new ArrayList<>();
            subCatList = new ArrayList<>();
            languageManager = new LanguageManager(this);
            progressBar = new ProgressBar(this);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e), "OK", "", "","");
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

            categoryAdapter = new SpinnerAdapter(AHPreviousInspectionConsumedPartsActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), "OK", "", "", "");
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

            subCatAdapter = new SpinnerAdapter(AHPreviousInspectionConsumedPartsActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), "OK", "", "","");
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
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), "OK", "", "", "");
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
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), "OK", "", "","");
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
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetServiceJobInvoicePHP)
                        .setListener(this)
                        .setKeys(GetServiceJobInvoiceKeys)
                        .setValues(new String[]{jobId})
                        .setTag(GetServiceJobInvoiceTag)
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
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void clearData() {
        sales_details.clear();
        serviceJobItemPartAdapter.notifyDataSetChanged();
        service_charge_rv_list.clear();
        serviceChargeAdapter.notifyDataSetChanged();
    }


    private void handleResponseLoadInDetail(String response) {
        try{
            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceJobInvoiceJson,
                    Constants.JSON_ARRAY_RESULT);
            tvVatVal.setText(res[0][0]);
            tvGrandTotalVal.setText(res[0][1]);
            tvTotalVal.setText(res[0][2]);
            tvSubtotalVal.setText(res[0][2]);
            tvServiceAmt.setText(res[0][8]);


            for (String[] re : res) {
                String JobHeaderJson = "{\"ItemData\":" + re[5] + "}";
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

    //                if (sales_details.size() == 0) {
    //                    tvNoData.setVisibility(View.VISIBLE);
    //                } else {
    //                    tvNoData.setVisibility(View.GONE);
    //                }
                String ServiceJson = "{\"FSCData\":" + re[7] + "}";
                String[][] newRes = CustomVolleyRequest.returnResponse(ServiceJson, Constants.GetServiceChargeJson,
                        Constants.JSON_ARRAY_SER_CHARGE);
    //            if (resNew.length > 0) {
                for (int j = 0; j < newRes.length; j++) {
                    ServiceChargeArrayList model = new ServiceChargeArrayList();
                    model.setServiceId(newRes[j][0]);
                    model.setServiceName(newRes[j][1]);
                    model.setPrice(newRes[j][2]);
                    service_charge_rv_list.add(model);
                }

                serviceChargeAdapter.notifyDataSetChanged();

    //            }
            }

            if(sales_details.size()==0){
                rlInvoiceHeaderSection.setVisibility(View.GONE);
            }
            else {
                rlInvoiceHeaderSection.setVisibility(View.VISIBLE);
            }
            if(service_charge_rv_list.size()==0){
                rlServiceChargeHeader.setVisibility(View.GONE);
                tvServiceChargeTxt.setVisibility(View.GONE);
            }
            else {
                rlServiceChargeHeader.setVisibility(View.VISIBLE);
                tvServiceChargeTxt.setVisibility(View.VISIBLE);
            }
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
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
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetServiceJobInvoiceTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    tvNoData.setVisibility(View.VISIBLE);
                    setCategorySpinner();
                    setsubCatSpinner();

                } else {
                    setCategorySpinner();
                    setsubCatSpinner();
                    tvNoData.setVisibility(View.GONE);

                    clearData();

                    handleResponseLoadInDetail(response);
                }

                break;
            }

            default:
                break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case GetServiceJobInvoiceTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "","","");
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }
    }
}