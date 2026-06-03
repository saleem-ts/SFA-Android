package com.product.sfa.merchandising.home.ItemAvailability;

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
import android.widget.LinearLayout;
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
import com.product.sfa.adapters.ItemListingAdapter;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.ProductUomTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapterTemp;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;
import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ItemAvailabilityActivity extends AppCompact implements Fragmentlistner,CustomAlertDialog.OnAlertButtonClickListeners, AddItemListener {


    String ahPage = "ah";
    private ItemListingAdapter adapter;
    private RecyclerView rv_items;
    int Unselected=0;
    TextView tvActivityTitle,tvNoData,tvoutofitemcount;
    ImageView ivBack, iv_filter;
    String customer_id, transaction_id, fromPage;
    EditText etSearch;
    LinearLayout ivAllYes,ivAllNo,ivDeselectAll,ivShowUnselected,llDivider;
    ImageView ivAllYesImage,ivAllNoImage,ivDeselectAllImage,ivShowUnselectedImage;
    RelativeLayout relClearSearch,rlBack,rlSelected,rlDone;
    ProgressBar progressBar;
    private ArrayList<ProductPriceModel> item_list;
    private final ArrayList<CustomerItemDataModel> product_list = new ArrayList<>();
    int i = 1;
    LinearLayoutManager layoutManager;

    LinearLayoutManager layoutManager1;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    boolean userSelectCategory = false;
    boolean userSelectSubCategory = false;
    boolean userSelectBrand = false;

    Spinner spBrand;
    ArrayList<SpinnerDataModel> spinnerBrandList;
    SpinnerAdapter spinnerBrandAdapter;

    TextView tv_done;
    private static Handler handler;
    ImageView ivFilterStatus;
    LanguageManager languageManager;

    Animation fadeInAnimation;

    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_item_availablity);
            getIntentValues();
            cast();
            initView();
            initRecyclerView();
            listeners();
            setCategorySpinner();
            tvoutofitemcount.setText(getResources().getString(R.string.out_of_item_Selected));
            getCustomerData();
            setSpinner();
            LocalBroadcastManager.getInstance(ItemAvailabilityActivity.this).registerReceiver(brocastMethod,
                    new IntentFilter("itemAvail"));

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }


    private void getCustomerData() {
        try {
            if (fromPage.equals(ahPage) || fromPage.equals("ahHome")) {
                getProductHistoryData();
            } else {
                getProductData("", "", "", "", 1, "normal");
            }
        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
    }


    private BroadcastReceiver brocastMethod = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            try {
                int pos = Integer.parseInt(intent.getStringExtra("pos"));
                int index = Integer.parseInt(intent.getStringExtra("index"));
                item_list.get(index).setIsAvailable(intent.getStringExtra("isAvailable"));
                item_list.get(index).setDesc(intent.getStringExtra("desc"));
                item_list.get(index).setReasonId(intent.getStringExtra("reasonID"));
                adapter.notifyItemChanged(pos);
                adapter.notifyDataSetChanged();
            }catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
            }
        }
    };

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
        try {
            View albView = findViewById(R.id.abl_add_item_pricing);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            relClearSearch = findViewById(R.id.rel_clear_search_item_list);
            item_list = new ArrayList<>();
            progressBar = new ProgressBar(this);
            tv_done = findViewById(R.id.tv_submit);
            etSearch = findViewById(R.id.et_search);
            tvNoData = findViewById(R.id.tv_nodata_item_availability);
            iv_filter = findViewById(R.id.iv_filter);
            spBrand = findViewById(R.id.sp_item_avil_brand);
            tvoutofitemcount = findViewById(R.id.tv_out_of_item_count);
            ivAllYes = findViewById(R.id.ll_item_available_yes);
            ivAllYesImage = findViewById(R.id.iv_radio_yes_item_available);
            ivAllNo = findViewById(R.id.ll_item_available_no);
            ivAllNoImage = findViewById(R.id.iv_radio_no_item_available);
            ivDeselectAll = findViewById(R.id.ll_deselect_item_available);
            ivShowUnselected = findViewById(R.id.ll_show_unselected_item_available);
            ivShowUnselectedImage = findViewById(R.id.iv_show_unselected_item_available);
            rlSelected = findViewById(R.id.rl_selected_item_availability);
            llDivider = findViewById(R.id.lin_divider);
            rlDone = findViewById(R.id.rl_done_layout);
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


            //filter
            ivFilterStatus = findViewById(R.id.iv_filter_status_dcd);
            handler = new Handler();
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler = null;
        LocalBroadcastManager.getInstance(ItemAvailabilityActivity.this).unregisterReceiver(brocastMethod);
        FilterTableAdapter.clearAllFiltersForPage("ItemAvailability");
    }

    @Override
    protected void onPause() {
        super.onPause();
        handler.removeCallbacksAndMessages(null);
    }

    private void initView() {
        try {
            if (fromPage.equals(ahPage) || fromPage.equals("ahHome")) {
                tvActivityTitle.setText(getText(R.string.AH_Item_Availability));
                tv_done.setVisibility(View.GONE);
                rlSelected.setVisibility(View.GONE);
                llDivider.setVisibility(View.GONE);

            } else if (fromPage.equals("kpi")) {
                tvActivityTitle.setText(getString(R.string.kpi_Item_Availability));
                tv_done.setVisibility(View.GONE);
                rlSelected.setVisibility(View.GONE);
                llDivider.setVisibility(View.GONE);
            } else {
                tvActivityTitle.setText(getText(R.string.Item_Availability));
                rlSelected.setVisibility(View.VISIBLE);
                llDivider.setVisibility(View.VISIBLE);
            }


            if (etSearch.getText().toString().length() > 0) {
                relClearSearch.setVisibility(View.VISIBLE);
            } else {
                relClearSearch.setVisibility(View.GONE);
            }
            ivFilterStatus.setVisibility(View.GONE);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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

            categoryAdapter = new SpinnerAdapter(ItemAvailabilityActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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

            subCatAdapter = new SpinnerAdapter(ItemAvailabilityActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private void setSpinner() {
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
            spinnerBrandAdapter = new SpinnerAdapter(ItemAvailabilityActivity.this, spinnerBrandList);
            spBrand.setAdapter(spinnerBrandAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getProductData(String catId , String subCatId, String brand,String prdName,int count,String type) {
        try {
            product_list.clear();
            item_list.clear();
            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }
            if (brand.equals("")) {
                brand = "0";
            }
            String query = "";
            if (!prdName.equals("")) {
                query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
            }
            if (!catId.equals("0")) {
                query = query + " and rt.prd_cat_id = " + catId;
            }
            if (Integer.parseInt(subCatId) > 0) {
                query = query + " and rt.prd_sct_id = " + subCatId;
            }
            if (Integer.parseInt(brand) > 0) {
                query = query + " and rt.prd_brd_id = " + brand;
            }
            int totcount = 0, Selectedcount = 0;
            // product_list.addAll(RouteItemsTableAdapter.getAllCustomerProducts3(customer_id,transaction_id));
            product_list.addAll(RouteItemsTableAdapter.getAllCustomerProductsIADbFilter(customer_id, transaction_id, query, 1));
            for (int i = 0; i < product_list.size(); i++) {
                ProductPriceModel data = new ProductPriceModel();
                data.setIndex(i);
                data.setCustomerID(customer_id);
                data.setTransactionID(transaction_id);
//            data.setStock("0");
                data.setPrdID(product_list.get(i).getPrd_id());
                data.setCatID(product_list.get(i).getCatID());
                data.setCode(product_list.get(i).getPrd_code());
                data.setSubCatId(product_list.get(i).getSubCatID());
                data.setBrandID(product_list.get(i).getBrdId());
                data.setCategory(product_list.get(i).getCatName());
                data.setBrand(product_list.get(i).getBrdName());
                data.setProductCode(product_list.get(i).getPrd_code());
                data.setSubCategory(product_list.get(i).getSubCatName());
                data.setIsAvailable(product_list.get(i).getIs_available());
                data.setStock(product_list.get(i).getStock());
                int z = ItemAvilabiltyTableAdapterTemp.IsIdExits(product_list.get(i).getPrd_id(), data.getTransactionID());
                String avail = ItemAvilabiltyTableAdapterTemp.IsIdExitsAvail(product_list.get(i).getPrd_id(), data.getTransactionID());
                String desc = ItemAvilabiltyTableAdapterTemp.IsIdExitsDesc(product_list.get(i).getPrd_id(), data.getTransactionID());
                String reason = ItemAvilabiltyTableAdapterTemp.IsIdExitsReason(product_list.get(i).getPrd_id(), data.getTransactionID());
//            String stock = ItemAvilabiltyTableAdapterTemp.IsIdExitsStock(product_list.get(i).getPrd_id(),data.getTransactionID());
                if (z != 0) {
                    if ((desc != null && desc.length() != 0) || (reason != null && reason.length() != 0 && !reason.equals("0")))
                        data.setNotify("Y");
                    else
                        data.setNotify("N");
                    data.setIsAvailable(avail);
                    data.setDesc(desc);
                    data.setReasonId(reason);
//                data.setStock(stock);
                } else {
                    if (LoginSharedPref.getDeselect().equals("Y"))
//                    data.setIsAvailable("O");
                        data.setIsAvailable(product_list.get(i).getIs_available());

                    else
                        data.setIsAvailable(product_list.get(i).getIs_available());
                    data.setNotify("N");
                    data.setDesc(product_list.get(i).getRemark());
                    data.setReasonId(product_list.get(i).getRsn_id());
//                data.setStock(product_list.get(i).getStock());
                }

                if (languageManager.getLang().equals("en")) {
                    data.setProductName(product_list.get(i).getItm_name());
                    data.setCategory(product_list.get(i).getCatName());
                    data.setBrand(product_list.get(i).getBrdName());
                    data.setSubCategory(product_list.get(i).getSubCatName());
                } else if (languageManager.getLang().equals("ar")) {
                    data.setProductName(product_list.get(i).getItm_name_arabic());
                    data.setCategory(product_list.get(i).getCatNameArabic());
                    data.setBrand(product_list.get(i).getBrdNameArabic());
                    data.setSubCategory(product_list.get(i).getSubCatNameArabic());
                }


                //ArrayList<ItemAvailabilityDataModel> model = new ArrayList<>();
                //model.addAll(ItemAvilabiltyTableAdapter.getData(product_list.get(i).getPrd_id(),transaction_id));
                //if(model.size() != 0){
                if (product_list.get(i).getIs_available().equals("Y") || product_list.get(i).getIs_available().equals("N")) {
                    Selectedcount = Selectedcount + 1;
                }


                //}else{
                //    data.setIsAvailable("0");
                //    data.setDesc("");
                //    data.setReasonId("");
                //}

                item_list.add(data);
            }
            tvoutofitemcount.setText(" " + Selectedcount + " " + getResources().getString(R.string.out_of) + " " + item_list.size() + " " + getResources().getString(R.string.items_selected));
            adapter.notifyDataSetChanged();
            if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }
    private void getProductData() {
        product_list.clear();
        item_list.clear();
//        if (subCatId.equals("")) {
//            subCatId = "0";
//        }
//        if (catId.equals("")) {
//            catId = "0";
//        }
//        String query ="";
//        if (!catId.equals("0")) {
//            query = query + " and rt.prd_cat_id = " + catId;
//        }
//        if (Integer.parseInt(subCatId) > 0) {
//            query = query + " and rt.prd_sct_id = " + subCatId;
//        }
        int totcount=0,Selectedcount=0;
        product_list.addAll(RouteItemsTableAdapter.getAllCustomerProducts3(customer_id,transaction_id));
       // product_list.addAll(RouteItemsTableAdapter.getAllCustomerProductsIADbFilter(customer_id,transaction_id,query));
        for (int i = 0; i < product_list.size(); i++) {
            ProductPriceModel data = new ProductPriceModel();
            data.setIndex(i);
            data.setCustomerID(customer_id);
            data.setTransactionID(transaction_id);
            data.setPrdID(product_list.get(i).getPrd_id());
            data.setCatID(product_list.get(i).getCatID());
            data.setCode(product_list.get(i).getPrd_code());
            data.setSubCatId(product_list.get(i).getSubCatID());
            data.setBrandID(product_list.get(i).getBrdId());
            data.setCategory(product_list.get(i).getCatName());
            data.setBrand(product_list.get(i).getBrdName());
            data.setProductCode(product_list.get(i).getPrd_code());
            data.setSubCategory(product_list.get(i).getSubCatName());
            if (languageManager.getLang().equals("en")) {
                data.setProductName(product_list.get(i).getItm_name());
                data.setCategory(product_list.get(i).getCatName());
                data.setBrand(product_list.get(i).getBrdName());
                data.setSubCategory(product_list.get(i).getSubCatName());
            }
            else if(languageManager.getLang().equals("ar")) {
                data.setProductName(product_list.get(i).getItm_name_arabic());
                data.setCategory(product_list.get(i).getCatNameArabic());
                data.setBrand(product_list.get(i).getBrdNameArabic());
                data.setSubCategory(product_list.get(i).getSubCatNameArabic());
            }


            //ArrayList<ItemAvailabilityDataModel> model = new ArrayList<>();
            //model.addAll(ItemAvilabiltyTableAdapter.getData(product_list.get(i).getPrd_id(),transaction_id));
            //if(model.size() != 0){
                if(product_list.get(i).getIs_available().equals("Y") || product_list.get(i).getIs_available().equals("N"))
                {
                    Selectedcount=Selectedcount+1;
                }
                data.setIsAvailable(product_list.get(i).getIs_available());
                data.setDesc(product_list.get(i).getRemark());
                data.setReasonId(product_list.get(i).getRsn_id());
//                data.setStock(product_list.get(i).getStock());
            //}else{
            //    data.setIsAvailable("0");
            //    data.setDesc("");
            //    data.setReasonId("");
            //}

            item_list.add(data);
        }
        tvoutofitemcount.setText(" " + Selectedcount + " " + getResources().getString(R.string.out_of) + " " + item_list.size() + " " + getResources().getString(R.string.items_selected));
        if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
            progressBar.dismiss();
        }


    }

    private void getProductHistoryData() {
        try {
            spinnerBrandList = new ArrayList<>();
            SpinnerDataModel model1 = new SpinnerDataModel();
            model1.setName(getString(R.string.select_brnd));
            model1.setId("0");
            spinnerBrandList.add(model1);
            int totcount = 0, Selectedcount = 0;

            product_list.clear();
            item_list.clear();
//        if (fromPage.equals("ahHome")) {
//            product_list.addAll(RouteItemsTableAdapter.getAllCustomerProducts2ForAhHome());
//            for (int i = 0; i < product_list.size(); i++) {
//                ProductPriceModel data = new ProductPriceModel();
//                data.setIndex(i);
//                totcount = totcount + 1;
//                data.setPrdID(product_list.get(i).getPrd_id());
//                data.setCode(product_list.get(i).getPrd_code());
//                data.setProductCode(product_list.get(i).getPrd_code());
//                data.setCatID(product_list.get(i).getCatID());
//                // data.setCode(product_list.get(i).getPrd_Code());
//                data.setSubCatId(product_list.get(i).getSubCatID());
//                data.setBrandID(product_list.get(i).getBrdId());
//                data.setCategory(product_list.get(i).getCatName());
//                data.setBrand(product_list.get(i).getBrdName());
//                data.setSubCategory(product_list.get(i).getSubCatName());
//                data.setCategory(CategoryTableAdapter.getSingleCategoryName(product_list.get(i).getCatID()));
//                data.setSubCategory(SubCategoryTableAdapter.getSingleSubCategoryName(product_list.get(i).getSubCatID()));
//                data.setBrand(BrandTableAdapter.getSingleBrandName(product_list.get(i).getBrdId()));
//
//                if (languageManager.getLang().equals("en")) {
//                    data.setProductName(product_list.get(i).getItm_name());
//                } else {
//                    data.setProductName(product_list.get(i).getItm_name_arabic());
//                }
//
//
//                ArrayList<ItemAvailabilityDataModel> model = new ArrayList<>();
//                model.addAll(ItemAvilabiltyTableAdapter.getDataForAhHome(product_list.get(i).getPrd_id()));
//                if (model.size() != 0) {
//
//                    data.setIsAvailable(model.get(0).getIs_available());
//                    if (model.get(0).getIs_available().equals("Y") || model.get(0).getIs_available().equals("N")) {
//                        Selectedcount = Selectedcount + 1;
//                    }
//                    data.setDesc(model.get(0).getRemark());
//                    data.setReasonId(model.get(0).getRsn_id());
//                    item_list.add(data);
//
//                    if (!isBrandExits(product_list.get(i).getBrdId())) {
//                        SpinnerDataModel model2 = new SpinnerDataModel();
//                        model2.setId(product_list.get(i).getBrdId());
//                        if (languageManager.getLang().equals("en")) {
//                            model2.setName(product_list.get(i).getBrdName());
//                        } else {
//                            model2.setName(product_list.get(i).getBrdNameArabic());
//                        }
//                        spinnerBrandList.add(model2);
//                    }
//
//                } else {
//
//                }
//
//            }
//        }
//        else{
            product_list.addAll(RouteItemsTableAdapter.getAllCustomerProducts2(customer_id));
            for (int i = 0; i < product_list.size(); i++) {
                ProductPriceModel data = new ProductPriceModel();
                data.setIndex(i);
                totcount = totcount + 1;
                data.setPrdID(product_list.get(i).getPrd_id());
                data.setCode(product_list.get(i).getPrd_code());
                data.setProductCode(product_list.get(i).getPrd_code());
                data.setCatID(product_list.get(i).getCatID());
                // data.setCode(product_list.get(i).getPrd_Code());
                data.setSubCatId(product_list.get(i).getSubCatID());
                data.setBrandID(product_list.get(i).getBrdId());
                data.setCategory(product_list.get(i).getCatName());
                data.setBrand(product_list.get(i).getBrdName());
                data.setSubCategory(product_list.get(i).getSubCatName());
//                data.setCategory(CategoryTableAdapter.getSingleCategoryName(product_list.get(i).getCatID()));
//                data.setSubCategory(SubCategoryTableAdapter.getSingleSubCategoryName(product_list.get(i).getSubCatID()));
//                data.setBrand(BrandTableAdapter.getSingleBrandName(product_list.get(i).getBrdId()));

                if (languageManager.getLang().equals("en")) {
                    data.setProductName(product_list.get(i).getItm_name());
                } else {
                    data.setProductName(product_list.get(i).getItm_name_arabic());
                }

//                data.setProductName(product_list.get(i).getPrdName());
//                data.setCategory(product_list.get(i).getCat_Name());
//                data.setBrand(product_list.get(i).getBrd_Name());
//                data.setSubCategory(product_list.get(i).getSct_code());

//            else {
//                data.setProductName(product_list.get(i).getPrd_name_arabic());
//                data.setCategory(product_list.get(i).getCat_name_arabic());
//                data.setSubCategory(product_list.get(i).getSub_name_arabic());
//                data.setBrand(product_list.get(i).getBrd_name_arabic());

                ArrayList<ItemAvailabilityDataModel> model = new ArrayList<>();
                model.addAll(ItemAvilabiltyTableAdapter.getData(product_list.get(i).getPrd_id(), transaction_id));
                if (model.size() != 0) {

                    data.setIsAvailable(model.get(0).getIs_available());
                    if (model.get(0).getIs_available().equals("Y") || model.get(0).getIs_available().equals("N")) {
                        Selectedcount = Selectedcount + 1;
                    }
                    data.setDesc(model.get(0).getRemark());
                    data.setReasonId(model.get(0).getRsn_id());
//                    data.setStock(model.get(0).getStock());
                    if (model.get(0).getRemark() == null || model.get(0).getRsn_id() == null)
                        data.setNotify("N");
                    else
                        data.setNotify("Y");
                    item_list.add(data);

                    if (!isBrandExits(product_list.get(i).getBrdId())) {
                        SpinnerDataModel model2 = new SpinnerDataModel();
                        model2.setId(product_list.get(i).getBrdId());
                        if (languageManager.getLang().equals("en")) {
                            model2.setName(product_list.get(i).getBrdName());
                        } else {
                            model2.setName(product_list.get(i).getBrdNameArabic());
                        }
                        spinnerBrandList.add(model2);
                    }

                } else {

                }

                // }
            }
            //Selectedcount
            // tvoutofitemcount.setText(" + Selectedcount+ " out of "+String.valueOf(item_list.size())+ " item selected");
//        tvoutofitemcount.setText(" " + Selectedcount + " " + getResources().getString(R.string.out_of) + " " + item_list.size() + " " + getResources().getString(R.string.items_selected));
//        tvoutofitemcount.setVisibility(View.GONE);
            rlDone.setVisibility(View.GONE);
        if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
            progressBar.dismiss();
        }
            spinnerBrandAdapter = new SpinnerAdapter(ItemAvailabilityActivity.this, spinnerBrandList);
            spBrand.setAdapter(spinnerBrandAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getProductHistoryDataForAhHome() {
        try {
            spinnerBrandList = new ArrayList<>();
            SpinnerDataModel model1 = new SpinnerDataModel();
            model1.setName(getString(R.string.select_brnd));
            model1.setId("0");
            spinnerBrandList.add(model1);
            int totcount = 0, Selectedcount = 0;

            product_list.clear();
            item_list.clear();
            product_list.addAll(RouteItemsTableAdapter.getAllCustomerProducts2ForAhHome());
            for (int i = 0; i < product_list.size(); i++) {
                ProductPriceModel data = new ProductPriceModel();
                data.setIndex(i);
                totcount = totcount + 1;
                data.setPrdID(product_list.get(i).getPrd_id());
                data.setCode(product_list.get(i).getPrd_code());
                data.setProductCode(product_list.get(i).getPrd_code());
                data.setCatID(product_list.get(i).getCatID());
                // data.setCode(product_list.get(i).getPrd_Code());
                data.setSubCatId(product_list.get(i).getSubCatID());
                data.setBrandID(product_list.get(i).getBrdId());
                data.setCategory(product_list.get(i).getCatName());
                data.setBrand(product_list.get(i).getBrdName());
                data.setSubCategory(product_list.get(i).getSubCatName());
                data.setCategory(CategoryTableAdapter.getSingleCategoryName(product_list.get(i).getCatID()));
                data.setSubCategory(SubCategoryTableAdapter.getSingleSubCategoryName(product_list.get(i).getSubCatID()));
                data.setBrand(BrandTableAdapter.getSingleBrandName(product_list.get(i).getBrdId()));

                if (languageManager.getLang().equals("en")) {
                    data.setProductName(product_list.get(i).getItm_name());
                } else {
                    data.setProductName(product_list.get(i).getItm_name_arabic());
                }

//                data.setProductName(product_list.get(i).getPrdName());
//                data.setCategory(product_list.get(i).getCat_Name());
//                data.setBrand(product_list.get(i).getBrd_Name());
//                data.setSubCategory(product_list.get(i).getSct_code());

//            else {
//                data.setProductName(product_list.get(i).getPrd_name_arabic());
//                data.setCategory(product_list.get(i).getCat_name_arabic());
//                data.setSubCategory(product_list.get(i).getSub_name_arabic());
//                data.setBrand(product_list.get(i).getBrd_name_arabic());

                ArrayList<ItemAvailabilityDataModel> model = new ArrayList<>();
                model.addAll(ItemAvilabiltyTableAdapter.getDataForAhHome(product_list.get(i).getPrd_id()));
                if (model.size() != 0) {

                    data.setIsAvailable(model.get(0).getIs_available());
                    if (model.get(0).getIs_available().equals("Y") || model.get(0).getIs_available().equals("N")) {
                        Selectedcount = Selectedcount + 1;
                    }
                    data.setDesc(model.get(0).getRemark());
                    data.setReasonId(model.get(0).getRsn_id());
//                data.setStock(model.get(0).getStock());
                    item_list.add(data);

                    if (!isBrandExits(product_list.get(i).getBrdId())) {
                        SpinnerDataModel model2 = new SpinnerDataModel();
                        model2.setId(product_list.get(i).getBrdId());
                        if (languageManager.getLang().equals("en")) {
                            model2.setName(product_list.get(i).getBrdName());
                        } else {
                            model2.setName(product_list.get(i).getBrdNameArabic());
                        }
                        spinnerBrandList.add(model2);
                    }

                }

            }
            //Selectedcount
            // tvoutofitemcount.setText(" + Selectedcount+ " out of "+String.valueOf(item_list.size())+ " item selected");
//        tvoutofitemcount.setText(" " + Selectedcount + " " + getResources().getString(R.string.out_of) + " " + item_list.size() + " " + getResources().getString(R.string.items_selected));
//        tvoutofitemcount.setVisibility(View.GONE);
            rlDone.setVisibility(View.GONE);
            if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            spinnerBrandAdapter = new SpinnerAdapter(ItemAvailabilityActivity.this, spinnerBrandList);
            spBrand.setAdapter(spinnerBrandAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }




    private void listeners() {
        try {
            tv_done.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        tv_done.startAnimation(fadeInAnimation);

                        ArrayList<ItemAvailabilityDataModel> model = new ArrayList<>();
                        model.addAll(ItemAvilabiltyTableAdapterTemp.getAllData(transaction_id));
                        if (model.size() == 0) {
                            showAlertDialog(getString(R.string.alert), getResources().getString(R.string.you_have_not_added_a_single_item), getString(R.string.ok), "", "");
                        } else
                            showAlertDialog(getString(R.string.alert), getString(R.string.Do_you_want_to_proceed), getString(R.string.yes), getString(R.string.no), "submit");
                    } catch (Exception e) {
                        showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
                    }
                }
            });

            rlBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    onBackPressed();
                }
            });
//        tvActivityTitle.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                onBackPressed();
//            }
//        });


            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    if (s.toString().equals("")) {
                        relClearSearch.setVisibility(View.GONE);

                    } else {
                        relClearSearch.setVisibility(View.VISIBLE);
                        getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");

                    }
                    //  adapter.updateList(search(s.toString().toLowerCase()));
                }
            });
            etSearch.setOnEditorActionListener((textView, i, keyEvent) -> {
                etSearch.clearFocus();
                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.hideSoftInputFromWindow(etSearch.getWindowToken(), 0);

                return false;
            });

            rv_items.addOnScrollListener(new RecyclerView.OnScrollListener() {
                @Override
                public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                    super.onScrolled(recyclerView, dx, dy);
                    // Check if the last item is visible
                    try {
                        int lastVisibleItemPosition = layoutManager.findLastCompletelyVisibleItemPosition();
                        int itemCount = layoutManager.getItemCount();
                        if (lastVisibleItemPosition == itemCount - 1) {
                            // End of list is reached
                            // Perform the desired action here
                            if (etSearch.getText().toString().length() <= 0) {
                                if (stopFunctionCall.equals("0")) {
                                    progressFlag = "1";
                                    i++;
                                    getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll");


                                }
                            } else if (etSearch.getText().toString().length() > 0) {
                                if (stopFunctionCall.equals("0")) {
                                    progressFlag = "1";
                                    i++;
                                    getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll");

                                }

                            }
                        }
                    } catch (Exception ex) {
                        StackTraceElement element = ex.getStackTrace()[0];
                        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                        String fullMessage = String.valueOf(ex) + "\n" + location;
                        showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
                    }

                }
            });


//        rv_items.addOnScrollListener(new RecyclerView.OnScrollListener() {
//            @Override
//            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
//                super.onScrolled(recyclerView, dx, dy);
//                // Check if the last item is visible
//                int lastVisibleItemPosition = layoutManager.findLastCompletelyVisibleItemPosition();
//                int itemCount = layoutManager.getItemCount();
//                if (lastVisibleItemPosition == itemCount - 1) {
//                    // End of list is reached
//                    // Perform the desired action here
//                    if(etSearch.getText().toString().length()<=0) {
//                        if (stopFunctionCall.equals("0")) {
//                            progressFlag = "1";
//                            i++;
//                            getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(),etSearch.getText().toString(),i,"scroll");
//                        }
//                    }
//                    else if(etSearch.getText().toString().length()>0){
//                        if (stopFunctionCall.equals("0")) {
//                            progressFlag = "1";
//                            i++;
//                            getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(),etSearch.getText().toString(),i,"scroll");
//                        }
//                    }
//                }
//
//            }
//        });


//        etSearch.setOnEditorActionListener((textView, i, keyEvent) -> {
//            etSearch.clearFocus();
//            InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
//            imm.hideSoftInputFromWindow(etSearch.getWindowToken(), 0);
//
//            return false;
            //      });
            relClearSearch.setOnClickListener(view -> {
                try {
                    etSearch.setText("");
                    etSearch.clearFocus();
                    getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                } catch (Exception e) {
                    showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
                }
            });
            spBrand.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                if(!spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId().equals("0")){
//                    adapter.updateList(filterByBrand());
//                }else{
//                    adapter.updateList(item_list);
//                }
//                filteredData();
//                getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(),etSearch.getText().toString(),1,"normal");
                    if (userSelectBrand) {
                        getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        userSelectBrand = false;

                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

            //filter
            iv_filter.setOnClickListener(v -> {
                //dl_filter.openDrawer(GravityCompat.END);
                Intent intent = new Intent(this, FilterActivity.class);
                intent.putExtra("fromPage", "ItemAvailability");
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);

            });
            ivAllYes.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {
                    try {

                        ivShowUnselectedImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                        Unselected = 0;

                        for (int i = 0; i < item_list.size(); i++) {
                            ItemAvilabiltyTableAdapterTemp.UpdateDataAllYes(item_list.get(i).getPrdID(), "Y", transaction_id, customer_id, item_list.get(i).getStock());

                            //    item_list.get(i).setIsAvailable("Y");
                        }
                        getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");

                        adapter.updateList(item_list);
                        ivAllYesImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.selected_radio, null));
                        ivAllNoImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unselected_radio, null));
                        tvoutofitemcount.setText(" " + item_list.size() + " " + getResources().getString(R.string.out_of) + " " + item_list.size() + " " + getResources().getString(R.string.items_selected));
                    } catch (Exception e) {
                        showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
                    }
                }
            });
            ivAllNo.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {
                    try {

                        ivShowUnselectedImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                        Unselected = 0;

                        for (int i = 0; i < item_list.size(); i++) {
                            ItemAvilabiltyTableAdapterTemp.UpdateDataAllYes(item_list.get(i).getPrdID(), "N", transaction_id, customer_id, item_list.get(i).getStock());

                            //  item_list.get(i).setIsAvailable("N");
                        }
                        getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");

                        adapter.updateList(item_list);
                        ivAllNoImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.selected_radio, null));
                        ivAllYesImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unselected_radio, null));
                        tvoutofitemcount.setText(" " + item_list.size() + " " + getResources().getString(R.string.out_of) + " " + item_list.size() + " " + getResources().getString(R.string.items_selected));
                    } catch (Exception e) {
                        showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
                    }
                }
            });
            ivDeselectAll.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {
                    try {

                        ItemAvilabiltyTableAdapterTemp.deleteRecord(transaction_id);
                        getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");

                        ivShowUnselectedImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                        Unselected = 0;
//                for(int i=0;i<item_list.size();i++)
//                {
//                    item_list.get(i).setIsAvailable("0");
//                }
                        // adapter.updateList(item_list);
                        ivAllNoImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unselected_radio, null));
                        ivAllYesImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unselected_radio, null));
                        tvoutofitemcount.setText(getResources().getString(R.string.zero_out_of) + " " + item_list.size() + " " + getResources().getString(R.string.items_selected));
                    } catch (Exception e) {
                        showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
                    }
                }
            });
            ivShowUnselected.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {

//                for(int i=0;i<item_list.size();i++)
//                {
//                    item_list.get(i).setIsAvailable("");
//                }
//                adapter.updateList(item_list);
                    try {

                        if (Unselected == 0) {
                            ivShowUnselectedImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
                            Unselected = 1;
                            int count = 0;
                            getProductData("", "", "", "", 1, "normal");

                            ArrayList<ProductPriceModel> list = new ArrayList<>();
                            for (int i = 0; i < item_list.size(); i++) {
                                ProductPriceModel model = item_list.get(i);
                                if (!model.getIsAvailable().equals("Y") && !model.getIsAvailable().equals("N")) {
                                    list.add(model);

                                } else {
                                    count = count + 1;
                                }
                            }
                            adapter.updateList(list);
                            tvoutofitemcount.setText(" " + count + " " + getResources().getString(R.string.out_of) + " " + item_list.size() + " " + getResources().getString(R.string.items_selected));
                        } else {
                            ivShowUnselectedImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                            Unselected = 0;
                            getProductData("", "", "", "", 1, "normal");

                            int count = 0;
                            for (int i = 0; i < item_list.size(); i++) {
                                ProductPriceModel model = item_list.get(i);
                                if (model.getIsAvailable().equals("Y") || model.getIsAvailable().equals("N")) {
                                    count = count + 1;
                                }
                            }
                            adapter.updateList(item_list);
                            tvoutofitemcount.setText(" " + count + " " + getResources().getString(R.string.out_of) + " " + item_list.size() + " " + getResources().getString(R.string.items_selected));
                        }
                    } catch (Exception e) {
                        showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
                    }


                }
            });
            categorySpinner.setOnTouchListener((v, event) -> {
                userSelectCategory = true;
                return false;
            });
            subCatSpinner.setOnTouchListener((v, event) -> {
                userSelectSubCategory = true;
                return false;
            });
            spBrand.setOnTouchListener((v, event) -> {
                userSelectSubCategory = true;
                return false;
            });
            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    setsubCatSpinner();
                    if (userSelectCategory) {

                        getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");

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
                        getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        userSelectSubCategory = false;
                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }


    private Boolean isBrandExits(String id){
        try {
            for (int i = 0; i < spinnerBrandList.size(); i++) {
                if (id.equals(spinnerBrandList.get(i).getId())) {
                    return true;
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        return false;
    }
    private void initRecyclerView() {
        try {
            item_list.clear();
            rv_items = findViewById(R.id.rv_items);
            SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rv_items.getItemAnimator();
            itemAnimator.setSupportsChangeAnimations(false);
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rv_items.setLayoutManager(layoutManager);
            adapter = new ItemListingAdapter(this, item_list, Variables.ITEM_AVAILABLITY_LIST_VIEW_TYPE, fromPage);
            rv_items.setAdapter(adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        FilterTableAdapter.clearAllFiltersForPage("ItemAvailability");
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
        if (String.valueOf(tag).equals("submit")) {
            insertToDB();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public ArrayList<ProductPriceModel> search(String searchKey) {

        ArrayList<ProductPriceModel> list = new ArrayList<>();
        try {
            for (int i = 0; i < item_list.size(); i++) {
                ProductPriceModel model = item_list.get(i);
                if (model.getProductName().toLowerCase().contains(searchKey) || model.getProductCode().toLowerCase().contains(searchKey)) {
                    list.add(model);
                }

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
            if (searchKey.equals("")) {
                return item_list;
            } else {
                return list;
            }

    }


    @Override
    public void reloadData() {

    }

    @Override
    public void SelectionChanged(int pos) {
        try {
            int Selectedcount = 0;
            int SelectedcountYes = 0;
            int SelectedcountNo = 0;
            for (int i = 0; i < item_list.size(); i++) {
                if (item_list.get(i).getIsAvailable().equals("Y") || item_list.get(i).getIsAvailable().equals("N")) {
                    Selectedcount = Selectedcount + 1;
                }
                if (item_list.get(i).getIsAvailable().equals("Y")) {
                    SelectedcountYes = SelectedcountYes + 1;
                }
                if (item_list.get(i).getIsAvailable().equals("N")) {
                    SelectedcountNo = SelectedcountNo + 1;
                }

            }
            if (SelectedcountNo == item_list.size()) {
                ivAllNoImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.selected_radio, null));
            } else {
                ivAllNoImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unselected_radio, null));
            }
            if (SelectedcountYes == item_list.size()) {
                ivAllYesImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.selected_radio, null));
            } else {
                ivAllYesImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unselected_radio, null));
            }
            tvoutofitemcount.setText(" " + Selectedcount + " " + getResources().getString(R.string.out_of) + " " + item_list.size() + " " + getResources().getString(R.string.items_selected));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }



    private void insertToDB(){
        try {
            ItemAvilabiltyTableAdapter.deleteRecord(transaction_id);
            ArrayList<ItemAvailabilityDataModel> item_list1 = new ArrayList<>();
            item_list1.addAll(ItemAvilabiltyTableAdapterTemp.getData(transaction_id));
//        for(int i = 0; i< item_list.size();i++){
//            if(!item_list.get(i).getIsAvailable().equals("O")){
//                ItemAvailabilityDataModel model = new ItemAvailabilityDataModel();
//                model.setTransaction_id(transaction_id);
//                model.setCus_id(customer_id);
//                model.setIs_available(item_list.get(i).getIsAvailable());
//                model.setRemark(item_list.get(i).getDesc());
//                model.setRsn_id(item_list.get(i).getReasonId());
//                model.setPrd_id(item_list.get(i).getPrdID());
//                ItemAvilabiltyTableAdapter.insertAllData(model);
//            }
//        }
            for (int i = 0; i < item_list1.size(); i++) {

                ItemAvailabilityDataModel model = new ItemAvailabilityDataModel();
                model.setTransaction_id(transaction_id);
                model.setCus_id(customer_id);
                model.setIs_available(item_list1.get(i).getIs_available());
                model.setRemark(item_list1.get(i).getRemark());
                model.setRsn_id(item_list1.get(i).getRsn_id());
                model.setPrd_id(item_list1.get(i).getPrd_id());
                model.setStock(item_list1.get(i).getStock());
                ItemAvilabiltyTableAdapter.insertAllData(model);

            }

            Toast.makeText(this, getString(R.string.Item_availability_successfully_added), Toast.LENGTH_SHORT).show();
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private ArrayList<ProductPriceModel> filterByBrand(){
        ArrayList<ProductPriceModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            ProductPriceModel model = item_list.get(i);
            if(model.getBrandID().equals(spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId())){
                list.add(model);
            }
        }
        return list;
    }
    private void filteredData() {

        if (!spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId().equals("0") || FilterTableAdapter.getAllFiltersForPage("ItemAvailability", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("ItemAvailability", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<ProductPriceModel> list = new ArrayList<>();
            for (int i = 0; i < item_list.size(); i++) {
                ProductPriceModel model = item_list.get(i);
                if (spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId().equals(model.getBrandID()) || isCategoryExists(model.getCatID()) || isSubCategoryExists(model.getSubCatId())) {
                    list.add(model);
                }
            }
            adapter.updateList(list);
            if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            if (FilterTableAdapter.getAllFiltersForPage("ItemAvailability", getString(R.string.flt_type_cat)).size() > 0 ||
                    FilterTableAdapter.getAllFiltersForPage("ItemAvailability", getString(R.string.flt_type_subcat)).size() > 0) {
                ivFilterStatus.setVisibility(View.VISIBLE);
            }
        } else {


            adapter.updateList(item_list);
            if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if (item_list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            ivFilterStatus.setVisibility(View.INVISIBLE);


        }

    }

    private Boolean isCategoryExists(String catID) {
        try {
            ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("ItemAvailability", getString(R.string.flt_type_cat));
            for (int i = 0; i < filterCatData.size(); i++) {
                if (filterCatData.get(i).getFltID().equals(catID)) {
                    return true;
                }
            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        try {
            ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("ItemAvailability", getString(R.string.flt_type_subcat));
            for (int i = 0; i < filterSubCatData.size(); i++) {
                if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                    return true;
                }
            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }
        return false;
    }

    @Override
    public void callPopup() {
        try {
            getProductData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
}