package com.product.sfa.actionhistory.AHitemAvailabilty;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.FilterActivity;
import com.product.sfa.Models.ProductPriceModel;
import com.product.sfa.R;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.LoadRequestDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.home.ItemAvailability.AddItemListener;
import com.product.sfa.merchandising.home.ItemAvailability.Fragmentlistner;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.ReturnRequestDetailDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.ProductUomTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapterTemp;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.AHSelItemAvailDetailKeys;
import static com.product.sfa.utils.volley.Constants.AHSelItemAvailDetailPhp;
import static com.product.sfa.utils.volley.Constants.AHSelItemAvailDetailTag;

public class AHItemAvailabilityDetailActivity extends AppCompact implements Fragmentlistner,CustomAlertDialog.OnAlertButtonClickListeners, AddItemListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack{


    String ahPage = "ah";
    private AHItemAvailabilityAdapter ItemListingAdapter;
    private RecyclerView rv_items;
    TextView tvActivityTitle,tvNoData,tvoutofitemcount;
    ImageView ivBack, iv_filter;
    String customer_id, transaction_id, fromPage;
    EditText etSearch;
    RelativeLayout relClearSearch,rlBack;
    ProgressBar progressBar;
    private LogFile logFile;
    private final ArrayList<CustomerItemDataModel> product_list = new ArrayList<>();
    int i = 1;
    LinearLayoutManager layoutManager;

    LinearLayoutManager layoutManager1;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    boolean userSelectCategory = false;
    boolean userSelectSubCategory = false;
    boolean userSelectBrand = false;
    boolean userRvItems = false;

    private static Handler handler;
    ImageView ivFilterStatus;
    LanguageManager languageManager;

    Animation fadeInAnimation;

    private Spinner categorySpinner, subCatSpinner,spBrand;
    SpinnerAdapter categoryAdapter, subCatAdapter,spinnerBrandAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    private ArrayList<SpinnerDataModel> spinnerBrandList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ah_item_availablity);
            getIntentValues();
            cast();
            initView();
            initRecyclerView();
            listeners();
            getCustomerData();

            setCategorySpinner();
    //        setsubCatSpinner();
            setBrandSpinner();

    //        tvoutofitemcount.setText(getResources().getString(R.string.out_of_item_Selected));
    //        LocalBroadcastManager.getInstance(AHItemAvailabilityDetailActivity.this).registerReceiver(brocastMethod,
    //                new IntentFilter("itemAvail"));

            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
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


    private void getCustomerData() {
        try {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(MyApplication.URLNEW + AHSelItemAvailDetailPhp)
                        .setTag(AHSelItemAvailDetailTag)
                        .setListener(this)
                        .setKeys(AHSelItemAvailDetailKeys)
                        .setValues(new String[]{transaction_id})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);
    }

    private void cast() {
        View albView = findViewById(R.id.abl_add_item_pricing);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        relClearSearch = findViewById(R.id.rel_clear_search_item_list);
        progressBar = new ProgressBar(this);
        etSearch = findViewById(R.id.et_search);
        tvNoData = findViewById(R.id.tv_nodata_item_availability);
        iv_filter = findViewById(R.id.iv_filter);
        spBrand = findViewById(R.id.sp_item_avil_brand);
        tvoutofitemcount = findViewById(R.id.tv_out_of_item_count);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        CustomerItemsTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        BrandTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        ProductUomTableAdapter.init(this);
        FilterTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        ItemAvilabiltyTableAdapter.init(this);
        ItemAvilabiltyTableAdapterTemp.init(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        if (logFile == null)
            logFile = new LogFile(this);

        //filter
        ivFilterStatus = findViewById(R.id.iv_filter_status_dcd);
        handler = new Handler();
        languageManager = new LanguageManager(this);
    }
    private void initView() {
        try {

                tvActivityTitle.setText(getText(R.string.AH_Item_Availability));

                if (etSearch.getText().toString().length() > 0) {
                relClearSearch.setVisibility(View.VISIBLE);
            } else {
                relClearSearch.setVisibility(View.GONE);
            }
            ivFilterStatus.setVisibility(View.GONE);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }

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

            categoryAdapter = new SpinnerAdapter(AHItemAvailabilityDetailActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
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

            subCatAdapter = new SpinnerAdapter(AHItemAvailabilityDetailActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }
    }


    private void setBrandSpinner() {
        try {
            spinnerBrandList = new ArrayList<>();
            SpinnerDataModel model1 = new SpinnerDataModel();
            model1.setName(getString(R.string.select_brnd));
            model1.setId("0");
            spinnerBrandList.add(model1);

            ArrayList<BrandDataModel> brandList = new ArrayList<>(BrandTableAdapter.getAllBrands());
            for (int i = 0; i < brandList.size(); i++) {
                SpinnerDataModel model2 = new SpinnerDataModel();
                model2.setId(brandList.get(i).getBrd_id());

                if (languageManager.getLang().equals("en")) {
                    model2.setName(brandList.get(i).getBrd_name());
                } else {
                    model2.setName(brandList.get(i).getBrd_name_arabic());
                }


                spinnerBrandList.add(model2);
            }
            spinnerBrandAdapter = new SpinnerAdapter(AHItemAvailabilityDetailActivity.this, spinnerBrandList);
            spBrand.setAdapter(spinnerBrandAdapter);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }
    }

    private void listeners() {
        try{
            rlBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    onBackPressed();
                }
            });

            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    if (etSearch.getText().length() > 0) {
                        relClearSearch.setVisibility(View.VISIBLE);
                    } else {
                        relClearSearch.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable s) {

                    if (etSearch.getText().length() > 0) {
                        relClearSearch.setVisibility(View.VISIBLE);
                        ItemListingAdapter.updateList(filter(s.toString().trim()));
                    } else {
                        relClearSearch.setVisibility(View.INVISIBLE);
                        ItemListingAdapter.updateList(product_list);
                    }
                }
            });
            etSearch.setOnEditorActionListener((textView, i, keyEvent) -> {
                etSearch.clearFocus();
                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.hideSoftInputFromWindow(etSearch.getWindowToken(), 0);

                return false;
            });
            relClearSearch.setOnClickListener(view -> {
                etSearch.setText("");
    //            tvNoData.setVisibility(View.GONE);
            });


            //filter
    //        iv_filter.setOnClickListener(v -> {
    //            //dl_filter.openDrawer(GravityCompat.END);
    //            Intent intent = new Intent(this, FilterActivity.class);
    //            intent.putExtra("fromPage", "ItemAvailability");
    //            intent.putExtra("customer_id", customer_id);
    //            intent.putExtra("transaction_id", transaction_id);
    //            startActivity(intent);
    //
    //        });
            categorySpinner.setOnTouchListener((v, event) -> {
                userSelectCategory = true;
                return false;
            });
            subCatSpinner.setOnTouchListener((v, event) -> {
                userSelectSubCategory = true;
                return false;
            });
            spBrand.setOnTouchListener((v, event) -> {
                userSelectBrand = true;
                return false;
            });
            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    setsubCatSpinner();
                    if (userSelectCategory) {

                        spinnerFilter(categoryList.get(position).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                        userSelectCategory = false;
                    }
               }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

            subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    if (userSelectSubCategory) {

                        spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(),spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());

                        userSelectSubCategory = false;
                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            spBrand.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    if (userSelectBrand) {
                        spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),  subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),spinnerBrandList.get(position).getId());
                        userSelectBrand = false;

                    }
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
    public ArrayList<CustomerItemDataModel> filter(String searchKey) {
        ArrayList<CustomerItemDataModel> list = new ArrayList<>();
        for (int i = 0; i < product_list.size(); i++) {
            CustomerItemDataModel model = product_list.get(i);
            if (model.getPrd_code().toLowerCase().contains(searchKey) || model.getPrd_name().toLowerCase().contains(searchKey) ) {
                list.add(model);
            }
        }
        if (searchKey.equals("")) {
            return product_list;
        } else {
            return list;
        }
    }
    private void spinnerFilter(String catId, String subCatId,String brdId) {
        ArrayList<CustomerItemDataModel> list = new ArrayList<>();
        for (int i = 0; i < product_list.size(); i++) {
            CustomerItemDataModel model = product_list.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0")) && brdId.equals("0")) {
                list.add(model);
            }
            else if(!catId.equals("0") && (subCatId.equals("") || subCatId.equals("0")) && brdId.equals("0")){
                if(catId.equals(model.getCatID())){
                    list.add(model);
                }
            }else if(catId.equals("0") && (subCatId.equals("") || subCatId.equals("0")) && !brdId.equals("0")){
                if(brdId.equals(model.getBrdId())){
                    list.add(model);
                }
            }else if(!catId.equals("0") && !(subCatId.equals("") || subCatId.equals("0")) && brdId.equals("0")){
                if(catId.equals(model.getCatID()) && subCatId.equals(model.getSubCatID())){
                    list.add(model);
                }
            }
            else if(!catId.equals("0") && (subCatId.equals("") || subCatId.equals("0")) && !brdId.equals("0")){
                if(catId.equals(model.getCatID()) && brdId.equals(model.getBrdId())){
                    list.add(model);
                }
            }else if(!catId.equals("0") && !(subCatId.equals("") || subCatId.equals("0")) && !brdId.equals("0")){
                if(catId.equals(model.getCatID()) && subCatId.equals(model.getSubCatID()) && brdId.equals(model.getBrdId())){
                    list.add(model);
                }
            }
        }
        ItemListingAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
//        if (list.size() == 0) {
//            tvNoData.setVisibility(View.VISIBLE);
//        } else {
//            tvNoData.setVisibility(View.GONE);
//        }
    }

    private void initRecyclerView() {
        product_list.clear();
        rv_items = findViewById(R.id.rv_items);
        SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rv_items.getItemAnimator();
        itemAnimator.setSupportsChangeAnimations(false);
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rv_items.setLayoutManager(layoutManager);
        ItemListingAdapter = new AHItemAvailabilityAdapter(this, product_list, Variables.ITEM_AVAILABLITY_LIST_VIEW_TYPE, fromPage,transaction_id);
        rv_items.setAdapter(ItemListingAdapter);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
//        FilterTableAdapter.clearAllFiltersForPage("ItemAvailability");
        finish();
    }


    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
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
    public void reloadData() {

    }

    @Override
    public void SelectionChanged(int pos) {

    }






    @Override
    public void callPopup() {
//        getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(),etSearch.getText().toString(),1,"normal");
       // adapter.notify();
       // adapter.notifyDataSetChanged();
       // notifyAll();
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case AHSelItemAvailDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    product_list.clear();
//                    tvNodata.setVisibility(View.VISIBLE);
                    ItemListingAdapter.notifyDataSetChanged();


                } else {
                    try {
//                        tvNodata.setVisibility(View.GONE);
                        product_list.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.AHSelItemAvailDetailJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            CustomerItemDataModel model = new CustomerItemDataModel();
                            model.setPrd_code(res[i][0]);
                            model.setCatID(res[i][3]);
                            model.setIs_available(res[i][5]);
                            model.setSubCatID(res[i][6]);
                            model.setReason(res[i][8]);
                            model.setRemark(res[i][9]);
                            model.setAvailableStock(res[i][10]);
                            model.setBrdId(res[i][11]);
                            if(languageManager.getLang().equals("en")){
                                model.setPrd_name(res[i][1]);
                                model.setPrd_desc(res[i][2]);
                                model.setCatName(res[i][4]);
                                model.setSubCatName(res[i][7]);
                                model.setBrdName(res[i][12]);
                            }
                            else{
                                model.setPrd_name(res[i][12]);
                                model.setPrd_desc(res[i][13]);
                                model.setCatName(res[i][16]);
                                model.setSubCatName(res[i][15]);
                                model.setBrdName(res[i][14]);
                            }

                            product_list.add(model);
                        }
                        ItemListingAdapter.notifyDataSetChanged();
//                        tvCount.setText(String.valueOf(product_list.size()));
                        if (progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.AHSelIssuedCouponHeader);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == AHSelItemAvailDetailTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.AHSelItemAvailDetailPhp);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), AHSelItemAvailDetailTag);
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