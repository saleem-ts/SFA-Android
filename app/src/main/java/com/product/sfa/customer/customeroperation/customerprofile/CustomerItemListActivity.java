package com.product.sfa.customer.customeroperation.customerprofile;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.inventory.selectitem.OutOfStockDBModel;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;

import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.FrequentlyBoughtItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.FrequentlyBoughtOrderItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.FrequentlyBoughtItemsOrderPHP;
import static com.product.sfa.utils.volley.Constants.FrequentlyBoughtItemsOrderRequestKeys;
import static com.product.sfa.utils.volley.Constants.FrequentlyBoughtItemsOrderTag;
import static com.product.sfa.utils.volley.Constants.FrequentlyBoughtItemsPHP;
import static com.product.sfa.utils.volley.Constants.FrequentlyBoughtItemsRequestKeys;
import static com.product.sfa.utils.volley.Constants.FrequentlyBoughtItemsTag;

public class CustomerItemListActivity extends AppCompact implements CusItemListUomListener,CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    private ArrayList<OutOfStockDBModel> item_list = new ArrayList<>();
    ArrayList<OutOfStockDBModel> invProductList = new ArrayList<>();
    ArrayList<OutOfStockDBModel> invProductListNew = new ArrayList<>();
    CustomerItemListAdapter customerAdapter;
    private RecyclerView rvItems;
    String customer_id, transaction_id, fromPage, pKey = "0";
    View albView;
    ImageView iv_back, iv_filter, ivDot, ivClear;
    TextView tvActTitle,tvcount;
    ProgressBar progressBar;
    EditText etSearch;
    RelativeLayout relClearSearch,rlBack;
    LinearLayout rlVanstock,rlNonVanstock;
    TextView tvNodata,tvAllitemCount,tvVanstockcount,tvNonVanstockCount,tvPromoCount,tvmussellCount,tvFreqBoughtCount
            ;
    LanguageManager languageManager;
    LinearLayout llAllItems,llMustsellItems,llPromoItems,llVanstockItems;
   RadioButton rbAllAtems,rbVanstockItems,rbNonVanStock;
   CheckBox CBMustSell,CBPromotion,CBFreqBought;
   LinearLayout llFreqBought;
   Boolean isMustsellcheck=false,isPromocheck=false,isAllCBcheck=false,isFreqcheck=false;
   String RouteType;
    private LogFile logFile;




    protected void onCreate(Bundle savedInstanceState) {
        try {
            CustomerTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            FrequentlyBoughtItemsTableAdapter.init(this);
            FrequentlyBoughtOrderItemsTableAdapter.init(this);
            FilterTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_customer_item);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
            getProductData();
            listeners();
            // Initially select "All Items"
            rbAllAtems.setChecked(true);
            rbAllAtems.setTag(true);
            rbVanstockItems.setTag(false);
            rbNonVanStock.setTag(false);

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        FilterTableAdapter.clearAllFiltersForPage("customerItemList");
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onBackPressed() {

        FilterTableAdapter.clearAllFiltersForPage("customerItemList");
        finish();
    }

    @Override
    protected void onResume() {
        try {
            super.onResume();
            filteredData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private void listeners() {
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
                        customerAdapter.updateList(filter(editable.toString().toLowerCase()));
                    } else {
                        customerAdapter.updateList(invProductListNew);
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
                intent.putExtra("fromPage", "customerItemList");
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);

            });


            rbAllAtems.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    boolean isAlreadyChecked = rbAllAtems.getTag() != null && (boolean) rbAllAtems.getTag();

                    // Uncheck all buttons first
                    rbAllAtems.setChecked(false);
                    rbAllAtems.setTag(false);
                    rbVanstockItems.setChecked(false);
                    rbVanstockItems.setTag(false);
                    rbNonVanStock.setChecked(false);
                    rbNonVanStock.setTag(false);

                    if (!isAlreadyChecked) {
                        // Check this button and call its function
                        rbAllAtems.setChecked(true);
                        rbAllAtems.setTag(true);
                        item_list = getProductData();

                        refreshFilteredList();
                    }
                }
            });

            rbVanstockItems.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    boolean isAlreadyChecked = rbVanstockItems.getTag() != null && (boolean) rbVanstockItems.getTag();

                    rbAllAtems.setChecked(false);
                    rbAllAtems.setTag(false);
                    rbVanstockItems.setChecked(false);
                    rbVanstockItems.setTag(false);
                    rbNonVanStock.setChecked(false);
                    rbNonVanStock.setTag(false);

                    if (!isAlreadyChecked) {
                        rbVanstockItems.setChecked(true);
                        rbVanstockItems.setTag(true);
                        item_list = getVanStockProductlData();

                        refreshFilteredList();
                    }
                }
            });
            rbNonVanStock.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    boolean isAlreadyChecked = rbNonVanStock.getTag() != null && (boolean) rbNonVanStock.getTag();

                    rbAllAtems.setChecked(false);
                    rbAllAtems.setTag(false);
                    rbVanstockItems.setChecked(false);
                    rbVanstockItems.setTag(false);

                    if (!isAlreadyChecked) {
                        rbNonVanStock.setChecked(true);
                        rbNonVanStock.setTag(true);
                        item_list = getNonVanStockProductlData();

                        refreshFilteredList();
                    }
                }
            });

            CBPromotion.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    if (isChecked) {
                        isPromocheck = true;
                        if (isPromocheck && isMustsellcheck && isFreqcheck.equals(true))
                            isAllCBcheck = true;
                        ArrayList<OutOfStockDBModel> filteredList = filterProducts(item_list, isMustsellcheck, isPromocheck, isFreqcheck);

                        // Update your adapter or UI with filteredList
                        customerAdapter.updateList(filteredList);
                    } else {
                        isPromocheck = false;
                        if (isPromocheck && isMustsellcheck && isFreqcheck.equals(false))
                            isAllCBcheck = false;
                        ArrayList<OutOfStockDBModel> filteredList = filterProducts(item_list, isMustsellcheck, isPromocheck, isFreqcheck);

                        // Update your adapter or UI with filteredList
                        customerAdapter.updateList(filteredList);
                        tvPromoCount.setText("");
                    }
                }
            });

            CBMustSell.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    if (isChecked) {

                        isMustsellcheck = true;
                        if (isPromocheck && isMustsellcheck && isFreqcheck.equals(true))
                            isAllCBcheck = true;
                        ArrayList<OutOfStockDBModel> filteredList = filterProducts(item_list, isMustsellcheck, isPromocheck, isFreqcheck);

                        // Update your adapter or UI with filteredList
                        customerAdapter.updateList(filteredList);
                    } else {

                        isMustsellcheck = false;
                        if (isPromocheck && isMustsellcheck && isFreqcheck.equals(false))
                            isAllCBcheck = false;
                        ArrayList<OutOfStockDBModel> filteredList = filterProducts(item_list, isMustsellcheck, isPromocheck, isFreqcheck);

                        // Update your adapter or UI with filteredList
                        customerAdapter.updateList(filteredList);
                        tvmussellCount.setText("");
                    }
                }
            });


            // Only attach listener if the view is visible (exists in layout)
            CBFreqBought.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    if (isChecked) {

                        isFreqcheck = true;
                        if (isPromocheck && isMustsellcheck && isFreqcheck.equals(true))
                            isAllCBcheck = true;
                        ArrayList<OutOfStockDBModel> filteredList = filterProducts(item_list, isMustsellcheck, isPromocheck, isFreqcheck);

                        // Update your adapter or UI with filteredList
                        customerAdapter.updateList(filteredList);
                    } else {

                        isFreqcheck = false;
                        if (isPromocheck && isMustsellcheck && isFreqcheck.equals(false))
                            isAllCBcheck = false;
                        ArrayList<OutOfStockDBModel> filteredList = filterProducts(item_list, isMustsellcheck, isPromocheck, isFreqcheck);

                        // Update your adapter or UI with filteredList
                        customerAdapter.updateList(filteredList);
                        tvFreqBoughtCount.setText("");
                    }

                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    public ArrayList<OutOfStockDBModel> filter(String searchKey) {
        ArrayList<OutOfStockDBModel> list = new ArrayList<>();
        for (int i = 0; i < invProductListNew.size(); i++) {
            OutOfStockDBModel model = invProductListNew.get(i);
            if (model.getPrd_code().toLowerCase().contains(searchKey) || model.getPrd_Name().toLowerCase().contains(searchKey) ||
                    (model.getPrd_Name_arabic().toLowerCase().contains(searchKey))) {
                list.add(model);
            }
        }

        return list;

    }


    // paas values
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
    }


    private void initValuesToViews() {
        try {
            tvActTitle.setText(getText(R.string.Customer_Item_List));
            RouteType = LoginSharedPref.getRouteType();
            if ("OR".equalsIgnoreCase(RouteType) || "OA".equalsIgnoreCase(RouteType) || "MER".equalsIgnoreCase(RouteType)) {
                rlNonVanstock.setVisibility(View.INVISIBLE);
                rlVanstock.setVisibility(View.INVISIBLE);
            }
            // replace this with your actual setting check for rc-freqbought
            String isFreqBoughtEnabled = CustomerTableAdapter.getEnableCustomerFrequentlyBoughtItems(customer_id);
            if (("Y").equals(isFreqBoughtEnabled)) {
//            if ("OR".equalsIgnoreCase(RouteType) || "OA".equalsIgnoreCase(RouteType) || "DL".equalsIgnoreCase(RouteType)) {
//               CustomerFrequentlyBoughtItemsOrder();
//            }
//            else {
//                CustomerFrequentlyBoughtItems();
//            }
                llFreqBought.setVisibility(View.VISIBLE);
            } else {
                llFreqBought.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private ArrayList<OutOfStockDBModel> getProductData() {


        invProductList.clear();
        invProductListNew.clear();
        try {

            invProductList = RouteItemsTableAdapter.getAllCustomerProductList(customer_id, RouteType);
            for (int i = 0; i < invProductList.size(); i++) {

                OutOfStockDBModel model = new OutOfStockDBModel();
                model.setPrd_ID(invProductList.get(i).prd_ID);
                model.setPrd_code(invProductList.get(i).prd_code);
                model.setPrd_Name(invProductList.get(i).prd_Name);
                model.setBrd_Name(invProductList.get(i).brd_Name);
                model.setCat_Name(invProductList.get(i).cat_Name);
                model.setSct_Name(invProductList.get(i).sct_Name);
                model.setPrd_Name_arabic(invProductList.get(i).prd_Name_arabic);
                model.setBrd_Name_arabic(invProductList.get(i).brd_Name_arabic);
                model.setCat_Name_arabic(invProductList.get(i).cat_Name_arabic);
                model.setSub_Name_arabic(invProductList.get(i).sub_Name_arabic);
                model.setCat_ID(invProductList.get(i).cat_ID);
                model.setSct_ID(invProductList.get(i).sct_ID);
                model.setEnablesaleshold(invProductList.get(i).enablesaleshold);
                model.setEnableOrderhold(invProductList.get(i).enableOrderhold);
                model.setEnableReturnshold(invProductList.get(i).enableReturnshold);
                model.setIs_must_sell(invProductList.get(i).is_must_sell);
                model.setIsPromo(invProductList.get(i).IsPromo);
                model.setIsFreqBoughtitem(invProductList.get(i).IsFreqBoughtitem);
                model.setIndex(i);
                invProductListNew.add(model);
                item_list.add(model);


            }
//        if (progressBar.isShowing()) {
//            progressBar.dismiss();
//        }
            tvAllitemCount.setText(String.valueOf(invProductListNew.size()));
            tvVanstockcount.setText("");
            tvNonVanstockCount.setText("");
            if (invProductListNew.size() <= 0) {
                tvNodata.setVisibility(View.VISIBLE);
            } else {
                tvNodata.setVisibility(View.GONE);
            }
            customerAdapter.notifyDataSetChanged();
            tvcount.setText(String.valueOf(invProductListNew.size()));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
        // ✅ return this list for filtering later
        return new ArrayList<>(invProductListNew);

    }

    private void cast() {
        try {

            albView = findViewById(R.id.abl_Cus_item_list_);
            tvActTitle = albView.findViewById(R.id.tv_activity_title);
            iv_back = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            rvItems = findViewById(R.id.rv_Cus_item_list);
            progressBar = new ProgressBar(this);
            etSearch = findViewById(R.id.et_Cus_item_list_search);
            ivClear = findViewById(R.id.iv_clear_search_cc_prd_list);
            tvNodata = findViewById(R.id.tv_nodata_Cus_item_list);
            tvcount = findViewById(R.id.tv_new_item_list_count);
            iv_filter = findViewById(R.id.iv_filter_cus_item_list_);
            ivDot = findViewById(R.id.iv_filter_dot_cus_item_list);

            rbAllAtems = findViewById(R.id.rbAllItems);
            rbNonVanStock = findViewById(R.id.rbNonVanstock);
            rbVanstockItems = findViewById(R.id.rbVanstock);
            CBPromotion = findViewById(R.id.cbPromotion);
            CBMustSell = findViewById(R.id.cbMustSell);
            CBFreqBought = findViewById(R.id.cbFreqBought);

            tvAllitemCount = findViewById(R.id.tvAllItemsCount);
            tvVanstockcount = findViewById(R.id.tvVanstockCount);
            tvNonVanstockCount = findViewById(R.id.tvNonVanstockCount);
            tvPromoCount = findViewById(R.id.tvPromotionCount);
            tvmussellCount = findViewById(R.id.tvMustSellCount);
            tvFreqBoughtCount = findViewById(R.id.tvFreqBoughtCount);

            llFreqBought = findViewById(R.id.llFreqBought);
            rlVanstock = findViewById(R.id.rlVanstock);
            rlNonVanstock = findViewById(R.id.rlNonVanstock);


            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void initItemsRecylerView() {
        try {
            setCustomerLayoutManager();
            customerAdapter = new CustomerItemListAdapter(this, invProductListNew);
            rvItems.setAdapter(customerAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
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

    private void filteredData() {
        try {

            if (FilterTableAdapter.getAllFiltersForPage("customerItemList", getString(R.string.flt_type_cat)).size() > 0 ||
                    FilterTableAdapter.getAllFiltersForPage("customerItemList", getString(R.string.flt_type_subcat)).size() > 0) {
                ArrayList<OutOfStockDBModel> list = new ArrayList<>();
//                list.clear();
                for (int i = 0; i < invProductListNew.size(); i++) {
                    OutOfStockDBModel model = invProductListNew.get(i);
                    if (isCategoryExists(model.getCat_ID()) && isSubCategoryExists(model.getSct_ID())) {
                        list.add(model);
                    }
                }
                customerAdapter.updateList(list);
                if (list.size() == 0) {
                    tvNodata.setVisibility(View.VISIBLE);
                } else {
                    tvNodata.setVisibility(View.GONE);
                }
                ivDot.setVisibility(View.VISIBLE);

            } else {
                customerAdapter.updateList(invProductListNew);
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
                if (invProductListNew.size() == 0) {
                    tvNodata.setVisibility(View.VISIBLE);
                } else {
                    tvNodata.setVisibility(View.GONE);
                }
                ivDot.setVisibility(View.INVISIBLE);

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("customerItemList", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("customerItemList", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }


    @Override
    public void filtered(int count) {
        tvcount.setText(String.valueOf(count));
    }

    @Override
    public void OpenPopup(int pos, int index) {
        try {
            CustomerListUomFragment dialog = new CustomerListUomFragment();
            Bundle bundle = new Bundle();
            bundle.putString("prd_ID", invProductListNew.get(index).getPrd_ID());
            bundle.putString("prd_Name", invProductListNew.get(index).getPrd_Name());
            bundle.putString("prd_NameArabic", invProductListNew.get(index).getPrd_Name_arabic());
            bundle.putString("prd_Code", invProductListNew.get(index).getPrd_code());
            bundle.putString("customer_id", customer_id);
            dialog.setArguments(bundle);
            dialog.show(getSupportFragmentManager(), "AddItemDetail");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private ArrayList<OutOfStockDBModel> getVanStockProductlData() {


        invProductList.clear();
        invProductListNew.clear();
        try {

            invProductList = RouteItemsTableAdapter.getAllCustomerVanStockProductList(customer_id, RouteType);
            for (int i = 0; i < invProductList.size(); i++) {

                OutOfStockDBModel model = new OutOfStockDBModel();
                model.setPrd_ID(invProductList.get(i).prd_ID);
                model.setPrd_code(invProductList.get(i).prd_code);
                model.setPrd_Name(invProductList.get(i).prd_Name);
                model.setBrd_Name(invProductList.get(i).brd_Name);
                model.setCat_Name(invProductList.get(i).cat_Name);
                model.setSct_Name(invProductList.get(i).sct_Name);
                model.setPrd_Name_arabic(invProductList.get(i).prd_Name_arabic);
                model.setBrd_Name_arabic(invProductList.get(i).brd_Name_arabic);
                model.setCat_Name_arabic(invProductList.get(i).cat_Name_arabic);
                model.setSub_Name_arabic(invProductList.get(i).sub_Name_arabic);
                model.setCat_ID(invProductList.get(i).cat_ID);
                model.setSct_ID(invProductList.get(i).sct_ID);
                model.setEnablesaleshold(invProductList.get(i).enablesaleshold);
                model.setEnableOrderhold(invProductList.get(i).enableOrderhold);
                model.setEnableReturnshold(invProductList.get(i).enableReturnshold);
                model.setIs_must_sell(invProductList.get(i).is_must_sell);
                model.setIsPromo(invProductList.get(i).IsPromo);
                model.setIsFreqBoughtitem(invProductList.get(i).IsFreqBoughtitem);
                model.setIndex(i);
                invProductListNew.add(model);
                item_list.add(model);
            }
            tvVanstockcount.setText(String.valueOf(invProductListNew.size()));
            tvAllitemCount.setText("");
            tvNonVanstockCount.setText("");
//        if (progressBar.isShowing()) {
//            progressBar.dismiss();
//        }
            if (invProductListNew.size() <= 0) {
                tvNodata.setVisibility(View.VISIBLE);
            } else {
                tvNodata.setVisibility(View.GONE);
            }
            customerAdapter.notifyDataSetChanged();
            tvcount.setText(String.valueOf(invProductListNew.size()));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
        // ✅ return this list for filtering later
        return new ArrayList<>(invProductListNew);

    }


    private ArrayList<OutOfStockDBModel>getNonVanStockProductlData() {


        invProductList.clear();
        invProductListNew.clear();
        try {

            invProductList = RouteItemsTableAdapter.getAllCustomerNonVanStockProductList(customer_id, RouteType);
            for (int i = 0; i < invProductList.size(); i++) {

                OutOfStockDBModel model = new OutOfStockDBModel();
                model.setPrd_ID(invProductList.get(i).prd_ID);
                model.setPrd_code(invProductList.get(i).prd_code);
                model.setPrd_Name(invProductList.get(i).prd_Name);
                model.setBrd_Name(invProductList.get(i).brd_Name);
                model.setCat_Name(invProductList.get(i).cat_Name);
                model.setSct_Name(invProductList.get(i).sct_Name);
                model.setPrd_Name_arabic(invProductList.get(i).prd_Name_arabic);
                model.setBrd_Name_arabic(invProductList.get(i).brd_Name_arabic);
                model.setCat_Name_arabic(invProductList.get(i).cat_Name_arabic);
                model.setSub_Name_arabic(invProductList.get(i).sub_Name_arabic);
                model.setCat_ID(invProductList.get(i).cat_ID);
                model.setSct_ID(invProductList.get(i).sct_ID);
                model.setEnablesaleshold(invProductList.get(i).enablesaleshold);
                model.setEnableOrderhold(invProductList.get(i).enableOrderhold);
                model.setEnableReturnshold(invProductList.get(i).enableReturnshold);
                model.setIs_must_sell(invProductList.get(i).is_must_sell);
                model.setIsPromo(invProductList.get(i).IsPromo);
                model.setIsFreqBoughtitem(invProductList.get(i).IsFreqBoughtitem);
                model.setIndex(i);
                invProductListNew.add(model);
                item_list.add(model);
            }
            tvNonVanstockCount.setText(String.valueOf(invProductListNew.size()));
            tvVanstockcount.setText("");
            tvAllitemCount.setText("");
//        if (progressBar.isShowing()) {
//            progressBar.dismiss();
//        }
            if (invProductListNew.size() <= 0) {
                tvNodata.setVisibility(View.VISIBLE);
            } else {
                tvNodata.setVisibility(View.GONE);
            }
            customerAdapter.notifyDataSetChanged();
            tvcount.setText(String.valueOf(invProductListNew.size()));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
        // ✅ return this list for filtering later
        return new ArrayList<>(invProductListNew);

    }
//    private ArrayList<OutOfStockDBModel> filterProducts(ArrayList<OutOfStockDBModel> originalList, boolean mustSellChecked, boolean promoChecked) {
//        ArrayList<OutOfStockDBModel> filteredList = new ArrayList<>();
//
//        for(int i=0;i<originalList.size();i++){
//            OutOfStockDBModel model = originalList.get(i);
//            if(mustSellChecked&&promoChecked){
//                if(!originalList.get(i).getIsPromo().equals("0")&&originalList.get(i).getIs_must_sell().equals("Y")){
//                    filteredList.add(model);
//                }
//            }
//            else  if(mustSellChecked&&!promoChecked){
//                if(originalList.get(i).getIsPromo().equals("0")&&originalList.get(i).getIs_must_sell().equals("Y")){
//                    filteredList.add(model);
//                }
//            }
//            else  if(!mustSellChecked&&promoChecked){
//                if(!originalList.get(i).getIsPromo().equals("0")&&originalList.get(i).getIs_must_sell().equals("N")){
//                    filteredList.add(model);
//                }
//            }
//            else if(!(mustSellChecked&&promoChecked)){
//               filteredList.add(model);
//            }
//        }
//
//        return filteredList;
//    }
private ArrayList<OutOfStockDBModel> filterProducts(ArrayList<OutOfStockDBModel> originalList,
                                                    boolean mustSellChecked,
                                                    boolean promoChecked,
                                                    boolean freqCheck) {

    ArrayList<OutOfStockDBModel> filteredList = new ArrayList<>();
    try {

        int mustSellCount = 0;
        int promoCount = 0;
        int freqBoughtCount = 0;

        for (OutOfStockDBModel model : originalList) {
            String isPromo = model.getIsPromo();
            String isMustSell = model.getIs_must_sell();
            String isFreqBought = model.getIsFreqBoughtitem(); // "1" if true, "0" if not

            boolean addItem = false;

            // 🔹 If multiple filters are active, include only items matching all checked filters
            if (mustSellChecked || promoChecked || freqCheck) {

                boolean matchesMustSell = !mustSellChecked || isMustSell.equals("Y");
                boolean matchesPromo = !promoChecked || !isPromo.equals("0");
                boolean matchesFreq = !freqCheck || isFreqBought.equals("1");

                if (matchesMustSell && matchesPromo && matchesFreq) {
                    addItem = true;
                }

            } else {
                // No filters checked → include all
                addItem = true;
            }

            if (addItem) {
                filteredList.add(model);

                if (isMustSell.equals("Y")) mustSellCount++;
                if (!isPromo.equals("0")) promoCount++;
                if (isFreqBought.equals("1")) freqBoughtCount++;
            }
        }
    }
    catch (Exception ex) {
        StackTraceElement element = ex.getStackTrace()[0];
        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
        String fullMessage = String.valueOf(ex) + "\n" + location;
        showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
    }

//    // 🔹 Update counters safely
//    if (tvmussellCount != null)
//        tvmussellCount.setText(String.valueOf(mustSellCount));
//
//    if (tvPromoCount != null)
//        tvPromoCount.setText(String.valueOf(promoCount));
//
//    if (tvFreqBoughtCount != null)
//        tvFreqBoughtCount.setText(String.valueOf(freqBoughtCount)); // ✅ new TextView for freq count

    return filteredList;
}

    private void refreshFilteredList() {
        ArrayList<OutOfStockDBModel> filteredList = filterProducts(item_list, isMustsellcheck, isPromocheck,isFreqcheck);
        customerAdapter.updateList(filteredList);

    }

    private void CustomerFrequentlyBoughtItems() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + FrequentlyBoughtItemsPHP)
                    .setListener(this)
                    .setKeys(FrequentlyBoughtItemsRequestKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId(),customer_id
                    })
                    .setTag(FrequentlyBoughtItemsTag)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        }


    }
    private void CustomerFrequentlyBoughtItemsOrder() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + FrequentlyBoughtItemsOrderPHP)
                    .setListener(this)
                    .setKeys(FrequentlyBoughtItemsOrderRequestKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId(),customer_id
                    })
                    .setTag(FrequentlyBoughtItemsOrderTag)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        }


    }
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == FrequentlyBoughtItemsTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(FrequentlyBoughtItemsTag);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    FrequentlyBoughtItemsTableAdapter.deleteData();
                } else {

                    try {

                        String value = CustomerTableAdapter.getFrequentlyBoughtitems(customer_id);

                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        try {
                            if (value.equals("Y")) {
                                JSONObject jsonObject = new JSONObject(response);
                                JSONArray resultArray = jsonObject.getJSONArray("result");
                                FrequentlyBoughtItemsTableAdapter.insertData(String.valueOf(resultArray));
                            } else {
                                FrequentlyBoughtItemsTableAdapter.deleteData();
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    } catch (Exception ex) {
                        logFile.generateHeadLineLog(ex.getLocalizedMessage());
                    }
                }
            }
            if (tag == FrequentlyBoughtItemsOrderTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(FrequentlyBoughtItemsOrderTag);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    FrequentlyBoughtOrderItemsTableAdapter.deleteData();
                } else {

                    try {

                        String value = CustomerTableAdapter.getFrequentlyBoughtitems(customer_id);

                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        try {
                            if (value.equals("Y")) {
                                JSONObject jsonObject = new JSONObject(response);
                                JSONArray resultArray = jsonObject.getJSONArray("result");
                                FrequentlyBoughtOrderItemsTableAdapter.insertData(String.valueOf(resultArray));
                            } else {
                                FrequentlyBoughtOrderItemsTableAdapter.deleteData();
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    } catch (Exception ex) {
                        logFile.generateHeadLineLog(ex.getLocalizedMessage());
                    }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == FrequentlyBoughtItemsTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            FrequentlyBoughtItemsTableAdapter.deleteData();
        }
        if (tag == FrequentlyBoughtItemsOrderTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            FrequentlyBoughtOrderItemsTableAdapter.deleteData();
        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}
