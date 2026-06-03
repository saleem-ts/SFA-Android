package com.product.sfa.inventory.loadRequest.loadrequestdetail.lditemlisting;

import androidx.appcompat.app.AppCompatActivity;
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
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.LoadRequestDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempLoadRequestDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;

import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;

import java.util.ArrayList;

public class LoadRequestItemViewActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners {

    LanguageManager languageManager;
    ImageView ivBack, ivClear, ivSearch;
    ImageView iv_filter, ivDot;
    RelativeLayout rl_title, rlBack;
    View albView;
    EditText etSearch;
    TextView tvActivityTitle, tvNoData,tvTotalItemCount;
    Handler handler = new Handler();
    ProgressBar progressBar;
    String id;
    SpinnerAdapter categoryAdapter, subCatAdapter,spinnerBrandAdapter;
    private ArrayList<LoadRequestDetailDataModel> loadRequestDetailDataModels = new ArrayList<>();
    private LoadRequestItemListingAdapter ahLoadRequestDetailAdapter;
    private RecyclerView rvLoadDetailList;
    private LogFile logFile;
    private Spinner categorySpinner, subCatSpinner,spBrand;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    ArrayList<SpinnerDataModel> spinnerBrandList;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        LoadRequestDetailTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        BrandTableAdapter.init(this);
        TempLoadRequestDetailTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_load_request_item_view);
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
//        getLoadRequestDetail("","","","");

        setCategorySpinner();
        setSpinner();
        listeners();

        if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        getLoadRequestDetail("","","","");
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    public void getLoadRequestDetail(String catId, String subCatId,String brdIdId,String prdName) {
        loadRequestDetailDataModels.clear();

        String query = "";
        if(brdIdId.equals("")){
            brdIdId = "0";
        }
        if (subCatId.equals("")) {
            subCatId = "0";
        }
        if (catId.equals("")) {
            catId = "0";
        }

        if (!prdName.equals("")) {

            if(query.equals("")) {
                query = query + " (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
            }else {
                query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
            }
        }
        if (!catId.equals("0")) {
            if(query.equals("")) {
                query = query + " a.prd_cat_id = " + catId;
            }else {
                query = query + " and a.prd_cat_id = " + catId;

            }
        }
        if (Integer.parseInt(subCatId) > 0) {
            if(query.equals("")) {
                query = query + " a.prd_sct_id = " + subCatId;
            }else {
                query = query + " and a.prd_sct_id = " + subCatId;
            }
        }

        if (Integer.parseInt(brdIdId) > 0) {
            if(query.equals("")) {
                query = query + " a.prd_brd_id = " + brdIdId;
            }else {
                query = query + " and a.prd_brd_id = " + brdIdId;
            }

        }

        ArrayList<LoadRequestDetailDataModel> list = new ArrayList<>();
        list = TempLoadRequestDetailTableAdapter.getNewItemDetails(query);
        for (int i = 0; i < list.size(); i++) {
            LoadRequestDetailDataModel model = new LoadRequestDetailDataModel();
            if (languageManager.getLang().equals("en")) {
                model.setItemName(list.get(i).getItemName());
            } else {
//                model.setItemName(list.get(i).getArabicItemName());
                model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItemId()));
            }
            model.setItemCode(list.get(i).getItemCode());
            model.setCaseQty(list.get(i).getCaseQty());
            model.setPieceQty(list.get(i).getPieceQty());
            model.setItemId(list.get(i).getItemId());
            model.setCatId(list.get(i).getCatId());
            model.setSubCatId(list.get(i).getSubCatId());
            model.setPrd_brd_id(list.get(i).getPrd_brd_id());
            model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getItemId()));

            if(list.get(i).getL_uom_id() == null) {
                model.setSelectedHigherUom(list.get(i).getH_uom_id());
                model.setSelectedLowerUom(list.get(i).getH_uom_id());
            }else {
                model.setSelectedHigherUom(list.get(i).getH_uom_id());
                model.setSelectedLowerUom(list.get(i).getL_uom_id());
            }

            loadRequestDetailDataModels.add(model);
        }
        ahLoadRequestDetailAdapter.notifyDataSetChanged();

        tvTotalItemCount.setText(String.valueOf(loadRequestDetailDataModels.size()));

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

        categoryAdapter = new SpinnerAdapter(LoadRequestItemViewActivity.this, categoryList);
        categorySpinner.setAdapter(categoryAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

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

        subCatAdapter = new SpinnerAdapter(LoadRequestItemViewActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }

    private void setSpinner() {
        spinnerBrandList = new ArrayList<>();
        ArrayList<BrandDataModel> brandList = new ArrayList<>(BrandTableAdapter.getAllBrandsForLoadrequest());

        SpinnerDataModel model1 = new SpinnerDataModel();
        model1.setId("0");
        model1.setName(getString(R.string.Select_Brand));
        spinnerBrandList.add(model1);

        for (int i = 0; i < brandList.size(); i++) {
            SpinnerDataModel model2 = new SpinnerDataModel();
            model2.setId(brandList.get(i).getBrd_id());
            if(languageManager.getLang().equals("en")){
                model2.setName(brandList.get(i).getBrd_name());}
            else {
                model2.setName(brandList.get(i).getBrd_name_arabic());}
            spinnerBrandList.add(model2);
        }
        spinnerBrandAdapter = new SpinnerAdapter(LoadRequestItemViewActivity.this, spinnerBrandList);
        spBrand.setAdapter(spinnerBrandAdapter);
    }


    private void cast() {
        try{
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
        spBrand = findViewById(R.id.sp_additem_brand);
        tvTotalItemCount = findViewById(R.id.tv_item_count);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.rl_load_request_detail_history));
        languageManager = new LanguageManager(this);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.load_request));
    }

    private void initCustomerRecyclerView() {
        try{
        rvLoadDetailList = findViewById(R.id.rv_items_load_request_detail);
        setCustomerLayoutManager();
        ahLoadRequestDetailAdapter = new LoadRequestItemListingAdapter(this, loadRequestDetailDataModels);
        rvLoadDetailList.setAdapter(ahLoadRequestDetailAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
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
                    getLoadRequestDetail("","","",etSearch.getText().toString());
//                    ahLoadRequestDetailAdapter.updateList(filter(editable.toString().toLowerCase()));
                } else {
                    getLoadRequestDetail("","","",etSearch.getText().toString());
//                    ahLoadRequestDetailAdapter.updateList(loadRequestDetailDataModels);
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
                getLoadRequestDetail(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "",spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(),etSearch.getText().toString());
//                spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "",spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                getLoadRequestDetail(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(),etSearch.getText().toString());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        spBrand.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                getLoadRequestDetail(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(),etSearch.getText().toString());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void spinnerFilter(String catId, String subCatId,String brdId) {
        ArrayList<LoadRequestDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < loadRequestDetailDataModels.size(); i++) {
            LoadRequestDetailDataModel model = loadRequestDetailDataModels.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0")) && brdId.equals("0")) {
                list.add(model);
            }else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
                if (catId.equals(model.getCatId())) {
                    list.add(model);
                }
            }else if(catId.equals("0") && (subCatId.equals("") || subCatId.equals("0")) && !(brdId.equals("0"))){
                if (brdId.equals(model.getPrd_brd_id())) {
                    list.add(model);
                }
            }
            else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0")) && !(brdId.equals("0"))){
                if (catId.equals(model.getCatId()) && brdId.equals(model.getPrd_brd_id())) {
                    list.add(model);
                }
            }
            else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")) && brdId.equals("0"))) {
                if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatId()) && brdId.equals(model.getPrd_brd_id())) {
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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