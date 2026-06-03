package com.product.sfa.actionhistory.VanToVanTransfer.TransferOutAH;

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

import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutDataModel;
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
import com.product.sfa.utils.sqlite.adapter.TransferOutDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import java.util.ArrayList;


public class TransferOutReconfirmAHActivity extends AppCompact{
    public ProgressBar progressBar;
    RecyclerView rvItems;
    View inventView;
    TextView tvAppBarTitle, tvRouteName,tvNoData,tvDate,tvTransferCode;
    TranOutReconfirmAHAdapter tranOutReconfirmAdapter;
    EditText etSearch;
    ImageView ivFilter, ivClear;
    TextView btnReConfirm, btnReject;
    RelativeLayout rl_Back;
    LanguageManager languageManager;
    String page, transferID, transDate, transStatus, routeName,route;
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
        try{
            super.onCreate(savedInstanceState);
            RouteItemsTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            TransferOutHeaderTableAdapter.init(this);
            TransferOutDetailTableAdapter.init(this);
            FilterTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            setContentView(R.layout.activity_transfer_out_reconfirm);
            getIntentValues();
            cast();
            initValuesToViews();
            listners();
            initItemsRecyclerView();
            getTransferOutItemData();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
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
            route = getIntent().getStringExtra("route");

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
        tvDate = findViewById(R.id.tv_date);
        tvTransferCode = findViewById(R.id.tv_code);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.rl_transfer_out_activity));

        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);

    }

    private void initValuesToViews() {
        tvAppBarTitle.setText(getResources().getString(R.string.Ah_Trasfer_Out));
        tvRouteName.setText(routeName);
        if(transStatus.equals("SR") || transStatus.equals("SJ") || transStatus.equals("RM")){
            rlButton.setVisibility(View.GONE);
        }else {
            rlButton.setVisibility(View.VISIBLE);
        }
        tvTransferCode.setText(transferID);
        tvDate.setText(transDate);
        tvRouteName.setText(getResources().getString(R.string.To_Route)+" : " +route+ " ( " +  routeName +" ) " );

    }

    private void listners() {
        try{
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
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setCategorySpinner() {
        try{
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

            categoryAdapter = new SpinnerAdapter(TransferOutReconfirmAHActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void setsubCatSpinner() {
        try{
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

            subCatAdapter = new SpinnerAdapter(TransferOutReconfirmAHActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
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
        tranOutReconfirmAdapter = new TranOutReconfirmAHAdapter(this, item_list,transStatus,transferID);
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
        try{
            item_list.clear();
            ArrayList<TransferOutDataModel> list = new ArrayList<>();
            list.addAll(TransferOutDetailTableAdapter.getAllTransferOutDetailsReconfirmAHData(transferID));
            for (int i = 0; i < list.size(); i++) {
                TransferOutDataModel model = new TransferOutDataModel();
                if(languageManager.getLang().equals("en")) {
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItmId()));
                }else {
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItmId()));
                }
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItmId()));
                model.setItmId(list.get(i).getItmId());
                model.setCatId(list.get(i).getCatId());
                model.setSubCatId(list.get(i).getSubCatId());
                model.setTrnOutHUomQty(list.get(i).getTrnOutHUomQty());
                model.setTrnOutHUom(list.get(i).getTrnOutHUom());
                model.setTrnOutLUomQty(list.get(i).getTrnOutLUomQty());
                model.setTrnOutLUom(list.get(i).getTrnOutLUom());
                model.setConfirmHQty(list.get(i).getConfirmHQty());
                model.setConfirmLQty(list.get(i).getConfirmLQty());
                model.setConfirmHUOM(list.get(i).getConfirmHUOM());
                model.setConfirmLUOM(list.get(i).getConfirmLUOM());
                model.setAdjHQty(list.get(i).getAdjHQty());
                model.setAdjLQty(list.get(i).getAdjLQty());
                model.setAdjHUOM(list.get(i).getAdjHUOM());
                model.setAdjLUOM(list.get(i).getAdjLUOM());
                model.setSpec(RouteItemsTableAdapter.getSpecUsingItemCode(list.get(i).getItmId()));
                item_list.add(model);

            }
            tranOutReconfirmAdapter.notifyDataSetChanged();
            setCategorySpinner();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(false)
                .show();
    }

}
