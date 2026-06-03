package com.product.sfa.merchandisingothers.customerfoc;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailAdapter;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionSummaryActivity;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.OrderRequestConfirmationActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDeliveryActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.ItemDataModel;
import com.product.sfa.utils.spinner.ItemUOMDataModel;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempOrderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporaryCustomerFocDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporaryOrderRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderDetailsDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;

public class FOCRequestAddActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,FocListener{
    String customer_id,transaction_id,fromPage;
    private ArrayList<RouteItemDataModel> item_list = new ArrayList<>();
    private ArrayList<ItemUOMDataModel> ItemUOM = new ArrayList<>();
    private ArrayList<ItemDataModel> Item = new ArrayList<>();

    private ArrayList<CustomerFocDatamodel> item_list_new = new ArrayList<>();
    private ArrayList<CustomerFocDatamodel> item_header_list = new ArrayList<>();
    LanguageManager languageManager;
    private RecyclerView rvItems;
    private ArrayList<SpinnerDataModel> orderTypeList, itemList;
    ImageView ivBack, ivSearch, ivClear, ivFilter, ivDot, ivMenu;
    Button btnProceed;
    RelativeLayout rl_title, rlBack;
    EditText etSearch;
    TextView tvActivityTitle ,tvNoData;
    View albView;
    private FOCRequestAddAdapter foc_ItemsAdapter;
    public ProgressBar progressBar;
    public ProgressBar progressBarNew;
    String isPage, payment_type;
    Handler handler = new Handler();
    private FusedLocationProviderClient client;
    private LogFile logFile;
    CustomerDataModel cusData;
    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();
    LinearLayoutManager layoutManager;
    private Spinner categorySpinner, subCatSpinner;
    boolean userSelectCategory = false;
    boolean userSelectSubCategory = false;
    int i = 1;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        TemporaryCustomerFocDetailsTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        RouteItemsTableAdapter.init(this);
        TemporaryCustomerFocDetailsTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        setContentView(R.layout.activity_focrequest_add);
        getIntentValues();
        cast();
        initValuesToViews();

        listerners();
        setCategorySpinner();
        initCustomerRecyclerView();
        getCustomerDataAddNew("", "", "", 1, "normal",0);
    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.foc_request));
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
    public void onBackPressed() {

            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Exit");

    }
    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivMenu = albView.findViewById(R.id.iv_menu);
        ivSearch = findViewById(R.id.iv_search);
        etSearch = findViewById(R.id.tv_search);
        ivClear = findViewById(R.id.iv_clear);
        btnProceed = findViewById(R.id.btn_proceed_collection_detail);
        ivFilter = findViewById(R.id.iv_filter_collection_detail);
        ivDot = findViewById(R.id.iv_greendot_collection_detail);
        rl_title = albView.findViewById(R.id.rl_title);
        tvNoData = findViewById(R.id.tv_nodata_collection_detail);
        orderTypeList = new ArrayList<>();
        itemList = new ArrayList<>();
        progressBar = new ProgressBar(this);
        progressBarNew = new ProgressBar(this);
        new DismissKeyboard(this, findViewById(R.id.const_collection_details));
        if (logFile == null)
            logFile = new LogFile(this);

        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        languageManager = new LanguageManager(this);

    }
    private void listerners(){

        rlBack.setOnClickListener(view -> {
                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Exit");


                });
        btnProceed.setOnClickListener(view -> {
            if (!isDataChangeInAddNew()) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "");
            }
            else {
                if (languageManager.getLang().equals("en")) {
                    showAlertDialog("", getResources().getString(R.string.Do_you_want_to_proceed), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
                } else {
                    showAlertDialog("", getResources().getString(R.string.Do_you_want_to_proceed), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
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

        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                setsubCatSpinner();
                if (userSelectCategory) {
                        getCustomerDataAddNew(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal",0);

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
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal",0);

                    userSelectSubCategory = false;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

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
                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),etSearch.getText().toString(),1,"normal",0);


                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    rvItems.scrollToPosition(0);

                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),etSearch.getText().toString(),1,"normal",0);


                }

            }

        });
        etSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == EditorInfo.IME_ACTION_DONE) {
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                            getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal",0);


                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        rvItems.scrollToPosition(0);

                            getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal",0);


                    }
                    return true; // Return true to indicate you have handled the action
                }
                return false; // Return false if you have not handled the action
            }
        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
            i = 1;
                getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal",0);


        });

    }
    public Boolean isDataChangeInAddNew() {
        ArrayList<CustomerFocDatamodel> list = new ArrayList<>();
        list = TemporaryCustomerFocDetailsTableAdapter.getNewCollectionDetailsToSave();
        if (list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                if (!((list.get(i).getCaseQty().equals("0")) && (list.get(i).getPieceQty().equals("0")))) {
                    return true;
                }
            }
        }
        return false;

    }


    private void setCategorySpinner() {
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

        categoryAdapter = new SpinnerAdapter(FOCRequestAddActivity.this, categoryList);
        categorySpinner.setAdapter(categoryAdapter);

    }
    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items);
        SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rvItems.getItemAnimator();
        itemAnimator.setSupportsChangeAnimations(false);
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvItems.setLayoutManager(layoutManager);
        foc_ItemsAdapter = new FOCRequestAddAdapter(this, item_list_new);
        rvItems.setAdapter(foc_ItemsAdapter);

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

        subCatAdapter = new SpinnerAdapter(FOCRequestAddActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }



    private void getCustomerDataAddNew(String catId, String subCatId, String prdName, int count, String type,int mustSellFlag) {
        try {
            item_list_new.clear();
            String priceChangeStatus="";
            String query="";
            if (type.equals("normal")) {
                item_list_new.clear();
            }
            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }
            if(mustSellFlag==1){
                query = "b.IsMustSellItem='Y' and c.cus_id in (" + customer_id + ")";
            }
            else {
                query = "c.cus_id in (" + customer_id + ")";
            }
            if (!prdName.equals("")) {
                query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
            }
            if (!catId.equals("0")) {
                query = query + " and a.prd_cat_id = " + catId;
            }
            if (Integer.parseInt(subCatId) > 0) {
                query = query + " and a.prd_sct_id = " + subCatId;
            }

            item_list = RouteItemsTableAdapter.getAllItemNewOrder(count, query, customer_id,payment_type);
            for (int i = 0; i < item_list.size(); i++) {
                CustomerFocDatamodel model = new CustomerFocDatamodel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(item_list.get(i).getPrd_Name());
                } else {
                    model.setItm_name(item_list.get(i).getPrd_nameArabic());
                }
                model.setPrdCode(item_list.get(i).getPrd_code());

                model.setCaseQty(item_list.get(i).getH_uom_Qty());
                model.setPieceQty(item_list.get(i).getL_uom_Qty());
                model.setCld_itm_id(item_list.get(i).getPrd_ID());
                model.setUpc(item_list.get(i).getPrd_upc());
                model.setCatId(item_list.get(i).getPrd_cat_id());
                model.setSubCatID(item_list.get(i).getPrd_sct_id());


                    model.setCasePrice(item_list.get(i).getCasePrice());
                    model.setPiecePrice(item_list.get(i).getPiecePrice());

                model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                model.setSelectedLowerUom(item_list.get(i).getL_uom_id());

                model.sethUomName(item_list.get(i).getH_uom_name());
                model.setlUomName(item_list.get(i).getL_uom_name());
                model.setLowerUpc(item_list.get(i).getL_uom_upc());
                model.setHigherUpc(item_list.get(i).getH_uom_upc());

                item_list_new .add(model);
            }
            foc_ItemsAdapter.notifyDataSetChanged();

            if (progressBarNew.isShowing()) {
                progressBarNew.dismiss();
            }
//            if (collection_details.size() > 0) {
//                if (progressFlag.equals("1")) {
//                    stopFunctionCall = "0";
//                }
//            } else {
//                if (progressFlag.equals("1")) {
//                    stopFunctionCall = "1";
//                }
//            }

        } catch (Exception ex) {
            showAlertDialog(getResources().getString(R.string.alert), ex.getLocalizedMessage(), getResources().getString(R.string.ok), "", "");
        }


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
    private void savetodb(){
        item_header_list = TemporaryCustomerFocDetailsTableAdapter.getNewCollectionDetailsToSave();//customer_id, payment_type);

    }
    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Exit")) {
            TemporaryCustomerFocDetailsTableAdapter.deleteTempOrderRequestTable();
            finish();
        }
        if (String.valueOf(tag).equals("proceed")) {
            savetodb();
            Intent intent = new Intent(FOCRequestAddActivity.this, FOCRequestConfirmActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("fromPage", fromPage);
            startActivityForResult(intent, 1);
//            startActivity(intent);
        }

    }
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {

            if (resultCode == RESULT_OK) {
                finish();
            }
        }



    }


    @Override
    public void PlusPressed(int pos) {
        int itemExist = TemporaryCustomerFocDetailsTableAdapter.IsItemExistsInDb(item_list_new.get(pos).getCld_itm_id());

        ArrayList<CustomerFocDatamodel> model = new ArrayList<>();
        if(itemExist>0){
            CustomerFocDatamodel list = new CustomerFocDatamodel();
            list.setCld_itm_id(item_list_new.get(pos).getCld_itm_id());
            list.setCasePrice(item_list_new.get(pos).getCasePrice());
            list.setPiecePrice(item_list_new.get(pos).getPiecePrice());
            list.setCaseQty(item_list_new.get(pos).getCaseQty());
            list.setPieceQty(item_list_new.get(pos).getPieceQty());
            list.setSelectedHigherUom(item_list_new.get(pos).getSelectedHigherUom());
            list.setSelectedLowerUom(item_list_new.get(pos).getSelectedLowerUom());
            list.setHigherUpc(item_list_new.get(pos).getHigherUpc());
            list.setLowerUpc(item_list_new.get(pos).getLowerUpc());
            list.setOdd_TotalQty(item_list_new.get(pos).getOdd_TotalQty());
            list.setCatId(item_list_new.get(pos).getCatId());
            list.setSubCatID(item_list_new.get(pos).getSubCatID());

            list.setUpc(item_list_new.get(pos).getUpc());
            model.add(list);
            TemporaryCustomerFocDetailsTableAdapter.insertAllTempOrderRequest(model);
        }
        else if(Integer.parseInt(item_list_new.get(pos).getCaseQty())>0 || Integer.parseInt(item_list_new.get(pos).getPieceQty())>0) {
            CustomerFocDatamodel list = new CustomerFocDatamodel();
            list.setCld_itm_id(item_list_new.get(pos).getCld_itm_id());
            list.setCasePrice(item_list_new.get(pos).getCasePrice());
            list.setPiecePrice(item_list_new.get(pos).getPiecePrice());
            list.setCaseQty(item_list_new.get(pos).getCaseQty());
            list.setPieceQty(item_list_new.get(pos).getPieceQty());
            list.setSelectedHigherUom(item_list_new.get(pos).getSelectedHigherUom());
            list.setSelectedLowerUom(item_list_new.get(pos).getSelectedLowerUom());
            list.setHigherUpc(item_list_new.get(pos).getHigherUpc());
            list.setLowerUpc(item_list_new.get(pos).getLowerUpc());
            list.setOdd_TotalQty(item_list_new.get(pos).getOdd_TotalQty());
            list.setCatId(item_list_new.get(pos).getCatId());
            list.setSubCatID(item_list_new.get(pos).getSubCatID());

            list.setUpc(item_list_new.get(pos).getUpc());
            model.add(list);
            TemporaryCustomerFocDetailsTableAdapter.insertAllTempOrderRequest(model);

        }


    }
}