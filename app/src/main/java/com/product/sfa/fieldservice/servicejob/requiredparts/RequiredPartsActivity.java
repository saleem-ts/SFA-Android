package com.product.sfa.fieldservice.servicejob.requiredparts;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.RequiredPartsDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class RequiredPartsActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners{

    View ablCustomerSelection;
    CardView cvSpinnerCat,cvSpinnerSubCat,cvSearch;
    TextView tvCategory,tvBrand,tvItem,tvUom,tvTitle,tvQty;
    Button btnConfirm;
    String customerId,reqId,transaction_id;
    RecyclerView rvItemInvoice;
    RelativeLayout rlBack;
    ImageView ivClear,ivMenu;
    EditText etSearch,etRemarks;
    LanguageManager languageManager;
    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();
    ProgressBar progressBar;
    private LogFile logFile;
    String pKey = "0";
    String[] itemName = {"Divella Farfelle Pasta 500g offer Pack","Divella Farfelle Pasta 500g offer Pack2","Divella Farfelle Pasta 500g offer Pack3","Divella Farfelle Pasta 500g offer Pack3"};
    String[] itemCode = {"IC35826","IC35827","IC35828","IC35829"};


    private Spinner categorySpinner, subCatSpinner;
    ArrayList<SpinnerDataModel> categoryList, subCatList;
    SpinnerAdapter categoryAdapter,subCatAdapter;


    private ArrayList<RouteItemDataModel> item_list = new ArrayList<>();
    private RequiredPartsAdapter requiredPartsAdapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_required_parts);
        RequiredPartsDetailTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        BrandTableAdapter.init(this);
        getIntentValues();
        cast();
        initItemsRecyclerView();
        initValuesToViews();
        setCategorySpinner();
        setsubCatSpinner();
        getCustomerData();
        listners();


    }

    private void getCustomerData() {
        try {
            pKey = RequiredPartsDetailTableAdapter.getSingleIdServiceJob(transaction_id);
            if (Integer.parseInt(pKey) > 0) {
                getEditRequiredPartsData();
            } else {
               getItemData();
            }
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customerId = getIntent().getStringExtra("customer_id");
            reqId = getIntent().getStringExtra("req_id");
            transaction_id = getIntent().getStringExtra("transaction_id");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customerId = savedInstanceState.getString("customer_id");
        reqId = savedInstanceState.getString("req_id");
        transaction_id = savedInstanceState.getString("transaction_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customerId);
        outState.putString("req_id",reqId);
        outState.putString("transaction_id",transaction_id);

    }

    private void initItemsRecyclerView() {
        rvItemInvoice = findViewById(R.id.rv_items_invoice);
        setCustomerLayoutManager();
        requiredPartsAdapter = new RequiredPartsAdapter(this, sales_details);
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
        ivMenu.setVisibility(View.VISIBLE);
    }


    private void getItemData() {
//        for(int i=0;i< itemName.length;i++)
//        {
//            RequiredPartsModel model = new RequiredPartsModel();
//            model.setItem_Name(itemName[i]);
//            model.setItem_Code(itemCode[i]);
//
//            itemList.add(model); //saving data into arraylist
//
//        }
//        requiredPartsAdapter.notifyDataSetChanged(); //notify to the adapater

        try {
            String query = "c.cus_id in (" + customerId + ")";
            progressBar.setCancelable(false);
            progressBar.show();
            item_list.clear();
            sales_details.clear();
            ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
            item_list = RouteItemsTableAdapter.getAllRouteItemDataRequiredParts(query);//customer_id, payment_type);
            for (int i = 0; i < item_list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(item_list.get(i).getItm_name());
                } else {
                    model.setItm_name(item_list.get(i).getPrd_nameArabic());
                }
                model.setItm_code(item_list.get(i).getPrd_code());
                model.setItmId(item_list.get(i).getPrd_id());
                model.setItm_name_arabic(item_list.get(i).getPrd_nameArabic());
                model.setCaseQty("0");
                model.setCld_itm_id(item_list.get(i).getPrd_id());
                model.setCatID(item_list.get(i).getCatID());
                model.setSubCatID(item_list.get(i).getSubCatID());
                model.setBrandId(item_list.get(i).getPrd_brd_id());
                model.setSortOrder(Integer.parseInt("0"));
                model.setH_uom_id(item_list.get(i).getH_uom_id());
                model.setHuomname(ItemsUOMTableAdapter.getUomNameFromID(item_list.get(i).getH_uom_id()));
                model.setIndex(i);
                sales_details.add(model);
            }

            //priceCalculation();
            requiredPartsAdapter.updateList(sales_details);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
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

            categoryAdapter = new SpinnerAdapter(RequiredPartsActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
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

            subCatAdapter = new SpinnerAdapter(RequiredPartsActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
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

    private void cast() {

        ablCustomerSelection = findViewById(R.id.abl_customer_selection);
        rlBack = ablCustomerSelection.findViewById(R.id.rl_back);
        tvTitle = ablCustomerSelection.findViewById(R.id.tv_activity_title);
        cvSearch = findViewById(R.id.cv_search);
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
        etRemarks = findViewById(R.id.et_comment_details);
        categoryList = new ArrayList<>();
        subCatList = new ArrayList<>();
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        if (logFile == null)
            logFile = new LogFile(this);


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
        btnConfirm.setOnClickListener(v -> {
            saveData();
        });
        ivMenu.setOnClickListener(v -> {
            PopupMenu menuObject = new PopupMenu(getApplicationContext(), v);
            menuObject.inflate(R.menu.menu_delete);
            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                @Override
                public boolean onMenuItemClick(MenuItem item) {

                    switch ((item.getItemId())) {
                        case R.id.delete:
                            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_delete), getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete","");

                            return true;
                    }
                    return true;


                }
            });
            menuObject.show();
        });
    }

    private void saveData() {
        if (Integer.parseInt(pKey) > 0) {
            RequiredPartsDetailTableAdapter.deleteTableRequiredItem(reqId,transaction_id);
        }
        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
//
        for (int i = 0; i < sales_details.size(); i++) {
            if (!(sales_details.get(i).getCaseQty().equals("0"))) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(sales_details.get(i).getCld_itm_id());
                list.setH_uom_qty(sales_details.get(i).getCaseQty());
                list.setH_uom_id(sales_details.get(i).getH_uom_id());
                list.setH_uom_name(sales_details.get(i).getHuomname());
                list.setReq_id(reqId);
                list.setRemarks(etRemarks.getText().toString());
                list.setTransactionId(transaction_id);
                model.add(list);
            }
        }

        RequiredPartsDetailTableAdapter.insertAllSalesDetails(model);
        if (logFile != null) {
            logFile.generateHeadLineLog("Invoice data");

            logFile.generateKeyValueLog("CustomerID", customerId);
            logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
            logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
            logFile.generateKeyValueLog("Status", "success");

            String head = "\n\t" + "ItemId"  + "   " + "CaseQty";
            logFile.generateValueLog(head);
            for (int i = 0; i < sales_details.size(); i++) {
                if ((!(sales_details.get(i).getCaseQty().equals("0")))) {
                    String value = " " + sales_details.get(i).getCld_itm_id() +
                            sales_details.get(i).getCaseQty();
                    logFile.generateValueLog(value);
                }
            }
        }
        finish();

//
//        if (isApproval.equals("Y")) {
//            ApprovalPendingMsgFragment newDialogFragment = new ApprovalPendingMsgFragment();
//            FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
//            newDialogFragment.show(transaction, "New_Dialog_Fragment");
//        } else {
//            finish();
//        }
    }
    private void getEditRequiredPartsData() {
        try {

            sales_details.clear();

            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            list = RequiredPartsDetailTableAdapter.getNewOrderRequestData(String.valueOf(transaction_id), customerId);
            for (int i = 0; i < list.size(); i++) {

                    SalesDetailDataModel model = new SalesDetailDataModel();
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_name(list.get(i).getItm_name());
                    } else {
                        model.setItm_name(list.get(i).getItm_name_arabic());
                    }

                    model.setItmId(list.get(i).getCld_itm_id());
                    model.setItm_code(list.get(i).getItm_code());
                    model.setCaseQty(list.get(i).getH_uom_qty());
                    model.setCld_itm_id(list.get(i).getCld_itm_id());
                    model.setCatID(list.get(i).getCatID());
                    model.setSubCatID(list.get(i).getSubCatID());
//
                    model.setH_uom_id(list.get(i).getH_uom_id());
                    model.setHuomname(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getH_uom_id()));
                    model.setBrandId(list.get(i).getBrandId());
                    model.setIndex(i);
                    sales_details.add(model);
                    etRemarks.setText(list.get(0).getRemarks());

            }

            // SalesTransactionDetailServiceJobTableAdapter.deletetrxndetail();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            requiredPartsAdapter.notifyDataSetChanged();
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("delete")) {
            RequiredPartsDetailTableAdapter.deleteRequiredParts(reqId);
            finish();
        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}