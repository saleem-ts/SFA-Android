package com.product.sfa.customer.customeroperation.collection.ourOfStock;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.common.util.Strings;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.CollectionActivity;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailActivity;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailAdapter;
//import com.product.sfa.customer.customeroperation.salesjob.offtakeSales.OfftakeSalesAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.outofstk.outofstockdetail.OutOfStockListener;
import com.product.sfa.merchandisingothers.outofstock.OutOfStockProductDetailArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OrderARInvoiceImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempOrderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporaryOrderRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.InnerLocationsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OrderOutOfStockPricingDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OuOfStockItemPricingHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockPricingDetailTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemPricingProductDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.OutOfStockPricingHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class OrderOutOfStockItemsActivity extends AppCompact implements CustomAlertDialogOld.OnAlertButtonClickListeners,OutOfStockListener {
    TextView tvActivityTitle, tvNoData;
    View albView;
    EditText etSearch;
    RelativeLayout rl_Merchandising_data,rl_title, rlBack;
    TextView tvSubmit,tvInstock,tvOutofstock,tvoutofitemcount;
    ImageView ivBack, ivSearch, ivClear, ivMenu;
    private RecyclerView rvItems;
    String orderNumber,customer_id,isPage,transaction_id,payment_type;
    RecyclerView rlItem;
    boolean userSelectCategory = false;
    ArrayList<CustomerItemDataModel> invProductList = new ArrayList<>();
    boolean userSelectSubCategory = false;
    LinearLayout llClearSelection,llOutOfStk,llInstock;
    ImageView iv_filter,ivAllYesImage,ivAllNoImage,ivDeselectAllImage,ivDeselectAll,ivShowUnselectedImage;
    private ArrayList<OutOfStockProductDetailArrayList> item_list = new ArrayList<>();
    private OrderOutOfStockAdapter collection_ItemsAdapter;


    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    LanguageManager languageManager;
    public ProgressBar progressBar;
    LogFile logFile;

    String[] prdID={"1","2"};
    String[] prdCode={"OPSC4P","OPSR4P"};
    String[] prdName={"Divalle Farfalle Farfelle Pasta 500g Offer Pack","Divalle Farfalle Farfelle Pasta 500g Offer Pack"};
    String[] cat={"Dairy","Dairy"};
    String[] Sub={"Milk","Milk"};
    String[] brand={"Al Rawabi","Al Rawabi"};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_out_of_stock_items_order);
        try {
            OrderOutOfStockPricingDetailTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            setCategorySpinner();
            rl_Merchandising_data.setVisibility(View.GONE);
            tvoutofitemcount.setText(getResources().getString(R.string.out_of_item_Selected));
            tvInstock.setText(getResources().getString(R.string.In_stock_items_count));
            tvOutofstock.setText(getResources().getString(R.string.Out_stock_items_count));
            getCustomerData();
            listener();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getCustomerData() {

//            if (Integer.parseInt(pKey) > 0) {
//                getNewItems();
//            } else {
        try {
            getItemData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
 //           }

    }
    private void getItemData() {
//        for(int i=0;i< Item_Code.length;i++)
//        {
//            OutOfStockProductDetailArrayList model = new OutOfStockProductDetailArrayList();
//            model.setProduct_Name(Item_Name[i]);
//            model.setP_code(Item_Code[i]);
//            model.setPlace(Place[i]);
//            item_list.add(model); //saving data into arraylist
//
//        }
//        ActAdapter.notifyDataSetChanged(); //notify to the adapater
        try {

            invProductList.clear();

            invProductList = RouteItemsTableAdapter.getAllCustomerProductsPricingWithoutBrand(customer_id);
            for (int i = 0; i < invProductList.size(); i++) {
                OutOfStockProductDetailArrayList model = new OutOfStockProductDetailArrayList();
                if (languageManager.getLang().equals("en")) {
                    model.setProduct_Name(invProductList.get(i).getItm_name());
                    model.setBrand_name(invProductList.get(i).getBrdName());
                    model.setCatName(invProductList.get(i).getCatName());
                    model.setSubName(invProductList.get(i).getSubCatName());

                } else {
                    model.setProduct_Name(invProductList.get(i).getItm_name_arabic());
                    model.setBrand_name(invProductList.get(i).getBrdNameArabic());
                    model.setCatName(invProductList.get(i).getCatNameArabic());
                    model.setSubName(invProductList.get(i).getSubCatNameArabic());

                }
                model.setP_code(invProductList.get(i).getPrd_code());
                model.setPrdId(invProductList.get(i).getPrd_id());
                model.setCatId(invProductList.get(i).getCatID());
                model.setSubId(invProductList.get(i).getSubCatID());
                model.setBrand(invProductList.get(i).getBrdId());

                model.setStockType(" ");
                item_list.add(model); //saving data into arraylist


            }
            collection_ItemsAdapter.notifyDataSetChanged(); //notify to the adapater
            tvInstock.setText(getResources().getString(R.string.In_stock_items_count) + " ");
            tvOutofstock.setText(getResources().getString(R.string.Out_stock_items_count) + " ");
            tvoutofitemcount.setText(getResources().getString(R.string.zero_out_of) + " " + item_list.size() + " " + getResources().getString(R.string.items_selected));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    public void onResume() {
        super.onResume();
       // getItemDataOLD();

    }
    private void getItemDataOLD() {
        for(int i=0;i< prdCode.length;i++)
        {
            OutOfStockProductDetailArrayList model = new OutOfStockProductDetailArrayList();
            model.setP_code(prdCode[i]);
            model.setProduct_Name(prdName[i]);
            model.setCatName(cat[i]);
            model.setSubName(Sub[i]);
            model.setBrand(brand[i]);

            item_list.add(model); //saving data into arraylist
        }
        collection_ItemsAdapter.notifyDataSetChanged(); //notify to the adapter
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.select_out_ofitems));

    }
    private void initCustomerRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            collection_ItemsAdapter = new OrderOutOfStockAdapter(this, item_list);
            rvItems.setAdapter(collection_ItemsAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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
    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();

            });
//        tvSubmit.setOnClickListener(view -> {
//
//                });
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
                    collection_ItemsAdapter.updateList(filter(editable.toString().toLowerCase()));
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
            categorySpinner.setOnTouchListener((v, event) -> {
                userSelectCategory = true;
                return false;
            });
            subCatSpinner.setOnTouchListener((v, event) -> {
                userSelectSubCategory = true;
                return false;
            });

            tvSubmit.setOnClickListener(v -> {
                int type = 0;
                for (int i = 0; i < item_list.size(); i++) {
                    if (!((item_list.get(i).getStockType().equals("In")) || (item_list.get(i).getStockType().equals("Out")))) {
                        type = 1;
                        break;
                    }
                }

                if (type == 1) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_checked_all_items), getResources().getString(R.string.ok), "", "");
                } else {
                    if (isRadioChecked()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_checked_a_single_item), getResources().getString(R.string.ok), "", "");
                    }
//                showAlertDialog("", "Do you wish to continue?", "Yes", "No", "proceed");
                }


            });

            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    setsubCatSpinner();
                    if (userSelectCategory) {
                        spinnerFilter(categoryList.get(position).getId(), "");

                    }
                    userSelectCategory = false;

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    if (userSelectSubCategory) {
                        spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId());

                        userSelectSubCategory = false;
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

            llClearSelection = findViewById(R.id.ll_clear_selection);
            llOutOfStk = findViewById(R.id.ll_all_oos);
            llInstock = findViewById(R.id.ll_all_instock);
            llOutOfStk.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {

//                ivShowUnselectedImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
//                Unselected=0;

                    for (int i = 0; i < item_list.size(); i++) {
                        item_list.get(i).setStockType("Out");
                    }
                    collection_ItemsAdapter.updateList(item_list);
                    ivAllNoImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.selected_radio, null));
                    ivAllYesImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unselected_radio, null));

                    tvInstock.setText(getResources().getString(R.string.In_stock_items_count) + " ");
                    tvOutofstock.setText(getResources().getString(R.string.Out_stock_items_desc) + " : " + item_list.size());
                    tvoutofitemcount.setText(" " + item_list.size() + " " + getResources().getString(R.string.out_of) + " " + item_list.size() + " " + getResources().getString(R.string.items_selected));
                }
            });
            llInstock.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {

//                ivShowUnselectedImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
//                Unselected=0;

                    for (int i = 0; i < item_list.size(); i++) {
                        item_list.get(i).setStockType("In");
                    }
                    collection_ItemsAdapter.updateList(item_list);
                    ivAllYesImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.selected_radio, null));
                    ivAllNoImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unselected_radio, null));
                    tvInstock.setText(getResources().getString(R.string.In_stock_items_desc) + " : " + item_list.size());
                    tvOutofstock.setText(getResources().getString(R.string.Out_stock_items_count) + " ");
                    tvoutofitemcount.setText("" + item_list.size() + " " + getResources().getString(R.string.out_of) + " " + item_list.size() + " " + getResources().getString(R.string.items_selected));
                }
            });
            llClearSelection.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {

//                ivShowUnselectedImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
//                Unselected=0;
                    for (int i = 0; i < item_list.size(); i++) {
                        item_list.get(i).setStockType("0");
                    }
                    collection_ItemsAdapter.updateList(item_list);
                    ivAllNoImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unselected_radio, null));
                    ivAllYesImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unselected_radio, null));
                    tvInstock.setText(getResources().getString(R.string.In_stock_items_count) + " ");
                    tvOutofstock.setText(getResources().getString(R.string.Out_stock_items_count) + " ");
                    tvoutofitemcount.setText(getResources().getString(R.string.zero_out_of) + " " + item_list.size() + " " + getResources().getString(R.string.items_selected));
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
    public ArrayList<OutOfStockProductDetailArrayList> filter(String searchKey) {
        ArrayList<OutOfStockProductDetailArrayList> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            OutOfStockProductDetailArrayList model = item_list.get(i);
            if (model.getP_code().toLowerCase().contains(searchKey) || model.getProduct_Name().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivMenu = albView.findViewById(R.id.iv_menu);
            ivSearch = findViewById(R.id.iv_search);
            etSearch = findViewById(R.id.tv_search);
            ivClear = findViewById(R.id.iv_clear);
            ivAllYesImage = findViewById(R.id.iv_radio_yes_item_available);
            ivAllNoImage = findViewById(R.id.iv_radio_no_item_available);
            ivDeselectAll = findViewById(R.id.iv_deselect_item_available);
            tvSubmit = findViewById(R.id.tv_submit);

            rl_title = albView.findViewById(R.id.rl_title);
            tvNoData = findViewById(R.id.tv_nodata_item_availability);
            rlItem = findViewById(R.id.rv_items);
            rl_Merchandising_data = findViewById(R.id.rl_merchansiser_detail);

            llClearSelection = findViewById(R.id.ll_clear_selection);
            llOutOfStk = findViewById(R.id.ll_all_oos);
            llInstock = findViewById(R.id.ll_all_instock);
            tvInstock = findViewById(R.id.tv_item_in_stock);
            tvOutofstock = findViewById(R.id.tv_item_out_of_stock);
            tvoutofitemcount = findViewById(R.id.tv_out_of_item_count);

            progressBar = new ProgressBar(this);
            new DismissKeyboard(this, findViewById(R.id.const_collection_details));
            if (logFile == null)
                logFile = new LogFile(this);

            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);
            languageManager = new LanguageManager(this);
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

            categoryAdapter = new SpinnerAdapter(OrderOutOfStockItemsActivity.this, categoryList);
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

            subCatAdapter = new SpinnerAdapter(OrderOutOfStockItemsActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void spinnerFilter(String catId, String subCatId) {
        try {
            ArrayList<OutOfStockProductDetailArrayList> list = new ArrayList<>();
            for (int i = 0; i < item_list.size(); i++) {
                OutOfStockProductDetailArrayList model = item_list.get(i);
                if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                    list.add(model);
                } else if (!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))) {
                    if (catId.equals(model.getCatId())) {
                        list.add(model);
                    }
                } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                    if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubId())) {
                        list.add(model);
                    }
                }
            }
            collection_ItemsAdapter.updateList(list);
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            isPage = getIntent().getStringExtra("isPage");
            transaction_id = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
            orderNumber = getIntent().getStringExtra("orderNumber");


        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        isPage = savedInstanceState.getString("isPage");
        payment_type = savedInstanceState.getString("payment_type");
        orderNumber = savedInstanceState.getString("orderNumber");


    }
    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("isPage", isPage);
        outState.putString("payment_type", payment_type);
        outState.putString("orderNumber", orderNumber);
    }
    @Override
    public void SelectionChanged(int pos) {
        try {
            int Selectedcount = 0;
            int SelectedcountYes = 0;
            int SelectedcountNo = 0;
            for (int i = 0; i < item_list.size(); i++) {
                if (item_list.get(i).getStockType().equals("In") || item_list.get(i).getStockType().equals("Out")) {
                    Selectedcount = Selectedcount + 1;
                }
                if (item_list.get(i).getStockType().equals("In")) {
                    SelectedcountYes = SelectedcountYes + 1;
                }
                if (item_list.get(i).getStockType().equals("Out")) {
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
            tvInstock.setText(getResources().getString(R.string.In_stock_items_desc) + " : " + String.valueOf(SelectedcountYes));
            tvOutofstock.setText(getResources().getString(R.string.Out_stock_items_desc) + " : " + String.valueOf(SelectedcountNo));

            tvoutofitemcount.setText("" + Selectedcount + " " + getResources().getString(R.string.out_of) + " " + item_list.size() + " " + getResources().getString(R.string.items_selected));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("proceed")) {
                saveData();
            } else if (String.valueOf(tag).equals("back")) {
                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void saveData() {
        try {
            OrderOutOfStockPricingDetailTableAdapter.deletebycustomerid(customer_id);
            ArrayList<ItemPricingProductDataModel> model = new ArrayList<>();
            for (int i = 0; i < item_list.size(); i++) {
                ItemPricingProductDataModel data = new ItemPricingProductDataModel();
                //data.setPricing_header_id(String.valueOf(pKey1));
                data.setCust_id(customer_id);
                data.setTransaction_id(transaction_id);
                data.setPrd_id(item_list.get(i).getPrdId());
                data.setPrd_id(item_list.get(i).getPrdId());
                data.setPrd_name(item_list.get(i).getProduct_Name());
                data.setPrd_code(item_list.get(i).getP_code());
                data.setPrd_cat_ID(item_list.get(i).getCatId());
                data.setPrd_sct_ID(item_list.get(i).getSubId());
                data.setStock_type(item_list.get(i).getStockType());
                data.setPrd_loc_name(item_list.get(i).getPlace());
                model.add(data);
            }
            OrderOutOfStockPricingDetailTableAdapter.insertAllItemPricingProducts(model);

            //Toast.makeText(this, getResources().getString(R.string.Item_added_successfully), Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(OrderOutOfStockItemsActivity.this, CollectionDetailActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("payment_type", payment_type);
            intent.putExtra("isPage", "OOS");
            intent.putExtra("orderNumber", orderNumber);
            startActivity(intent);
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    public Boolean isRadioChecked() {
        for (int i = 0; i < item_list.size(); i++) {
            if (((item_list.get(i).getStockType().equals("In")) || (item_list.get(i).getStockType().equals("Out")))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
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

}