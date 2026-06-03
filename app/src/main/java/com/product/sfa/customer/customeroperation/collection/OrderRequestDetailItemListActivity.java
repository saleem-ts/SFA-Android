package com.product.sfa.customer.customeroperation.collection;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.DataSynchronizing;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.R;
import com.product.sfa.actionhistory.collection.collectiondetails.CollectionDetailsHistoryActivity;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;

import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class OrderRequestDetailItemListActivity extends AppCompact implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private ArrayList<CollectionReqDetailsDataModel> collection_details = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack, ivSearch, ivClear, ivDot, ivFilter,ivMenu;
    RelativeLayout rl_title,rlBack;
    EditText etSearch;
    String otyId,pos,key="",pass="", pKey,voidFlag,uploadStatus, customerId, clrId, clrNumber = "", vat, subTotal, totalAmount,headId,isPage,collectiondate,collectiontime;
    TextView tvSubTotal, tvVat, tvTotalPrice,tvTotalAmount,tvDiscAmt,tvOrderNumber,tvVoid,tvDate,tvtime,tvCuscode,tvCusname;
    TextView tvActivityTitle, tvNoData;
    View albView;
    RelativeLayout rlPdf;
    CardView cvPdf;
    Handler handler = new Handler();
    String VoidID="",key1="",pass1="",paytype="",createdDate;
    public ProgressBar progressBar;
    private OrderRequestDetailItemListAdapter collection_detail_adapter;
    LanguageManager languageManager;
    private static CollectionDetailsHistoryActivity activity;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    String  pKeyGR = "0", pKeyBR = "0";
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            NewCollectionDetailTableAdapter.init(this);
            CustomerItemsTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            NewCollectionHeaderTableAdapter.init(this);
            FilterTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            LoadOutHeaderTableAdapter.init(this);
            LoadOutBadHeaderTableAdapter.init(this);
            LoadHeaderTableAdapter.init(this);
            StockTableAdapter.init(this);
            BadStockTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_order_request_detail_item_list);
            cast();
            getIntentValues();
            initValuesToViews();
            initCustomerRecyclerView();
            setCategorySpinner();
            listener();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            getcustomerdata("", "", "");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        FilterTableAdapter.clearAllFiltersForPage("OrderReqHistory");
        finish();
    }

    private void getcustomerdata(String catId, String subCatId,String prdName) {
        try {
            collection_details.clear();
            String query = "";


            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }

            if (!prdName.equals("")) {
                if (query.equals("")) {
                    query = query + " (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
                } else {
                    query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
                }
            }
            if (!catId.equals("0")) {
                if (query.equals("")) {
                    query = query + " a.prd_cat_id = " + catId;
                } else {
                    query = query + " and a.prd_cat_id = " + catId;
                }
            }
            if (Integer.parseInt(subCatId) > 0) {
                if (query.equals("")) {
                    query = query + " a.prd_sct_id = " + subCatId;
                } else {
                    query = query + " and a.prd_sct_id = " + subCatId;
                }
            }
            Double discount = 0.0;
            ArrayList<CollectionReqDetailsDataModel> collectionList = new ArrayList<>();
            collectionList.addAll(NewCollectionDetailTableAdapter.getNewCollectionDetailsNew(pKey, query));
            for (int i = 0; i < collectionList.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
//            if(languageManager.getLang().equals("en")){
//                model.setItm_name(RouteItemsTableAdapter.getSingleItemName(collectionList.get(i).getCld_itm_id()));}
//            else {
//                model.setItm_name(RouteItemsTableAdapter.getSingleArabicItemName(collectionList.get(i).getCld_itm_id()));}
                model.setPrdCode(collectionList.get(i).getPrdCode());
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(collectionList.get(i).getItm_name());
                } else {
                    model.setItm_name(collectionList.get(i).getPrd_nameArabic());
                }
                model.setCaseQty(collectionList.get(i).getCaseQty());
                model.setOdd_TransType(collectionList.get(i).getOdd_TransType());
                model.setPieceQty(collectionList.get(i).getPieceQty());
                model.setCasePrice(collectionList.get(i).getCasePrice());
                model.setPiecePrice(collectionList.get(i).getPiecePrice());
                discount = discount + collectionList.get(i).getDiscount();
                model.setUpc(collectionList.get(i).getUpc());

                String type = collectionList.get(i).getOdd_TransType();
                if (type.equals("FG")) {
                    model.setLineTotal("0");
                    model.setVatPercent("0");

                } else {
                    model.setLineTotal(collectionList.get(i).getLineTotal());
                    model.setVatPercent(collectionList.get(i).getVatPercent());
                }
                model.setCatId(collectionList.get(i).getCatId());
                model.setSubCatID(collectionList.get(i).getSubCatID());
                model.setSelectedLowerUom(collectionList.get(i).getSelectedLowerUom());
                model.setSelectedHigherUom(collectionList.get(i).getSelectedHigherUom());
                collection_details.add(model);
            }
            collection_detail_adapter.notifyDataSetChanged();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
//        if(isPage.equals("freeSample")){
//            tvTotalAmount.setText("0.00");
//            tvDiscAmt.setText("0.00");
//            tvVat.setText("0.00");
//            tvSubTotal.setText("0.00");
//            tvTotalPrice.setText("0.00");
//        }else {
            tvTotalAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", discount + Double.parseDouble(subTotal)));
            tvDiscAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", discount));
            tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(vat)));
            tvSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(subTotal)));
            tvTotalPrice.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalAmount)));
//        }
            if (collection_details.size() > 0) {
                tvNoData.setVisibility(View.GONE);
            } else {
                tvNoData.setVisibility(View.VISIBLE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivMenu = albView.findViewById(R.id.iv_menu);
            ivSearch = findViewById(R.id.iv_search_collection_details_history);
            etSearch = findViewById(R.id.et_search_collection_details_history);
            ivClear = findViewById(R.id.iv_clear_collection_details_history);
            ivDot = findViewById(R.id.iv_greendot_collection_details_history);
            ivFilter = findViewById(R.id.iv_filter_collection_details_history);
            tvTotalPrice = findViewById(R.id.tv_grand_total_val_order_rqst_detail_history);
            tvSubTotal = findViewById(R.id.tv_sub_total_val_order_rqst_detail_history);
            tvVat = findViewById(R.id.tv_vat_val_order_rqst_detail_history);
            tvNoData = findViewById(R.id.tv_nodata_collection_detail_history);
            tvTotalAmount = findViewById(R.id.tv_total_val_order_rqst_detail_history);
            tvDiscAmt = findViewById(R.id.tv_discount_val_order_rqst_detail_history);
            rl_title = albView.findViewById(R.id.rl_title);
            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);
            tvOrderNumber = findViewById(R.id.tv_invoice_number_invoice_list_adapter);
            tvVoid = findViewById(R.id.tv_void_invoice_list_adapter);
            tvDate = findViewById(R.id.tv_date_invoice_list_adapter);
            tvtime = findViewById(R.id.tv_time_invoice_list_adapter);
            tvCuscode = findViewById(R.id.tv_cus_code_invoice_list_adapter);
            tvCusname = findViewById(R.id.tv_customer_name_invoice_list_adapter);

            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);


            new DismissKeyboard(this, findViewById(R.id.rl_collection_details_history));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
  }

    private void initValuesToViews() {
        try {
            tvActivityTitle.setText(getResources().getString(R.string.Order_Request));
            ivMenu.setVisibility(View.INVISIBLE);
            tvOrderNumber.setText(clrNumber);
            tvDate.setText(collectiondate);
            tvtime.setText(collectiontime);
            tvCuscode.setText(CustomerTableAdapter.getCustomerCode(customerId));
            tvCusname.setText(CustomerTableAdapter.getCustomerName(customerId));
            if (voidFlag.equals("0")) {
                tvVoid.setText(getResources().getString(R.string.Active));
                tvVoid.setTextColor(Color.parseColor("#33C81B"));
                ivMenu.setVisibility(View.INVISIBLE);
            } else {
                tvVoid.setText(getResources().getString(R.string.Void));
                tvVoid.setTextColor(Color.parseColor("#F7350A"));
                ivMenu.setVisibility(View.INVISIBLE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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

            categoryAdapter = new SpinnerAdapter(OrderRequestDetailItemListActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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

            subCatAdapter = new SpinnerAdapter(OrderRequestDetailItemListActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void getIntentValues() {
        if (getIntent().hasExtra("pKey")) {
            otyId = getIntent().getStringExtra("oty_id");
            pKey = getIntent().getStringExtra("pKey");
            customerId = getIntent().getStringExtra("customer_id");
            clrId = getIntent().getStringExtra("clr_id");
            clrNumber = getIntent().getStringExtra("clr_number");
            vat = getIntent().getStringExtra("vat");
            totalAmount = getIntent().getStringExtra("totalAmount");
            paytype = getIntent().getStringExtra("paytype");
            subTotal = getIntent().getStringExtra("subTotal");
            headId = getIntent().getStringExtra("pkey");
            voidFlag = getIntent().getStringExtra("voidFlag");
            uploadStatus = getIntent().getStringExtra("uploadStatus");
            pos = getIntent().getStringExtra("pos");
            createdDate = getIntent().getStringExtra("createdDate");
            collectiondate = getIntent().getStringExtra("collectiondate");
            collectiontime = getIntent().getStringExtra("collectiontime");
            isPage = getIntent().getStringExtra("isPage");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        pKey = savedInstanceState.getString("pKey");
        otyId = savedInstanceState.getString("oty_id");
        customerId = savedInstanceState.getString("customer_id");
        clrId = savedInstanceState.getString("clr_id");
        clrNumber = savedInstanceState.getString("clr_number");
        vat = savedInstanceState.getString("vat");
        totalAmount = savedInstanceState.getString("totalAmount");
        paytype = savedInstanceState.getString("paytype");
        subTotal = savedInstanceState.getString("subTotal");
        headId = savedInstanceState.getString("pkey");
        voidFlag = savedInstanceState.getString("voidFlag");
        uploadStatus = savedInstanceState.getString("uploadStatus");
        pos = savedInstanceState.getString("pos");
        createdDate = savedInstanceState.getString("createdDate");
        collectiondate = savedInstanceState.getString("collectiondate");
        collectiontime = savedInstanceState.getString("collectiontime");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("pKey", pKey);
        outState.putString("oty_id", otyId);
        outState.putString("customer_id", customerId);
        outState.putString("clr_id", clrId);
        outState.putString("clr_number", clrNumber);
        outState.putString("vat", vat);
        outState.putString("totalAmount", totalAmount);
        outState.putString("paytype", paytype);
        outState.putString("subTotal", subTotal);
        outState.putString("pkey", headId);
        outState.putString("voidFlag", voidFlag);
        outState.putString("uploadStatus", uploadStatus);
        outState.putString("pos", pos);
        outState.putString("createdDate", createdDate);
        outState.putString("collectiondate", collectiondate);
        outState.putString("collectiontime", collectiontime);
    }

    private void initCustomerRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items_collection_details_history);
            setCustomerLayoutManager();
            collection_detail_adapter = new OrderRequestDetailItemListAdapter(this, collection_details);
            rvItems.setAdapter(collection_detail_adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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

    private void clearData() {
        collection_details.clear();
        collection_detail_adapter.notifyDataSetChanged();
    }

    private void listener() {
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
                        getcustomerdata(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());

//                    collection_detail_adapter.updateList(filter(editable.toString().trim()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        getcustomerdata(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
//                    collection_detail_adapter.updateList(collection_details);
                    }

                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
            ivMenu.setOnClickListener(v -> {
                PopupMenu menuObject = new PopupMenu(this, v);
//        if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
//            if (voidFlag.equals("0")) {
//                if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
//                    menuObject.inflate(R.menu.my_options_void_menu);
//                }else {
//                    menuObject.inflate(R.menu.my_options_menu);
//                }
//            } else {
//                menuObject.inflate(R.menu.my_options_void_menu);
//            }
//        }
//        else{
//            if (voidFlag.equals("0")) {
//                if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
//                    menuObject.inflate(R.menu.print_menu);
//                }else {
//                    menuObject.inflate(R.menu.my_options_menu_print_sales);
//                }
//            }else{
//                menuObject.inflate(R.menu.print_menu);
//            }
//        }
//

                ///////////////////////
                CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customerId);

                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    if (cusData.getRcs_VoidEnable().equals("Y")) {
                        if (voidFlag.equals("0")) {
                            pKeyGR = LoadOutHeaderTableAdapter.getStatus();
                            pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();
                            ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
                            BadStockList = BadStockTableAdapter.getAllItems();
                            ArrayList<StockDataModel> StockList = new ArrayList<>();
                            //StockList = StockTableAdapter.getAllItems();
                            StockList = StockTableAdapter.getAllItemstock();
                            ArrayList<LoadHeaderDataModel> LoadList = new ArrayList<>();
                            LoadList = LoadHeaderTableAdapter.getAllLoadHeaderData();
                            //if (Integer.parseInt(pKeyGR) > 0 && Integer.parseInt(pKeyBR) > 0) {
                            if (Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0) {
                                menuObject.inflate(R.menu.my_options_void_menu);
                            } else if (((Integer.parseInt(pKeyGR) > 0 || StockList.size() <= 0) && (Integer.parseInt(pKeyBR) > 0 || BadStockList.size() <= 0))) {

                                if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                    menuObject.inflate(R.menu.my_options_void_menu);
                                } else {
                                    menuObject.inflate(R.menu.my_options_menu);
                                }
                            } else {
                                menuObject.inflate(R.menu.my_options_menu);
                            }
                        }
                    } else {
                        menuObject.inflate(R.menu.my_options_void_menu);
                    }
                } else {
                    if (cusData.getRcs_VoidEnable().equals("Y")) {
                        if (voidFlag.equals("0")) {
                            pKeyGR = LoadOutHeaderTableAdapter.getStatus();
                            pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();
                            ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
                            BadStockList = BadStockTableAdapter.getAllItems();
                            ArrayList<StockDataModel> StockList = new ArrayList<>();
                            //StockList = StockTableAdapter.getAllItems();
                            StockList = StockTableAdapter.getAllItemstock();
                            ArrayList<LoadHeaderDataModel> LoadList = new ArrayList<>();
                            LoadList = LoadHeaderTableAdapter.getAllLoadHeaderData();
                            //if (Integer.parseInt(pKeyGR) > 0 && Integer.parseInt(pKeyBR) > 0) {
                            if (Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0) {
                                menuObject.inflate(R.menu.print_menu);
                            } else if (((Integer.parseInt(pKeyGR) > 0 || StockList.size() <= 0) && (Integer.parseInt(pKeyBR) > 0 || BadStockList.size() <= 0))) {

                                if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                    menuObject.inflate(R.menu.print_menu);
                                } else {
                                    menuObject.inflate(R.menu.my_options_menu_print_sales);
                                }
                            } else {
                                menuObject.inflate(R.menu.my_options_menu_print_sales);
                            }
                        }
                    } else {
                        menuObject.inflate(R.menu.print_menu);
                    }
                }
                /////////////////////////

                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {
                            case R.id.pdf:
                                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                                    Intent intent = new Intent(OrderRequestDetailItemListActivity.this, PdfCreatorActivity.class);
                                    intent.putExtra("pkey", String.valueOf(pKey));
                                    intent.putExtra("custid", customerId);
                                    intent.putExtra("pageFlag", "orderRequest");
                                    startActivity(intent);
                                } else {
                                    printerlist.clear();
                                    printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                                    if (printerlist.size() == 1) {
//                    String dupl_status = ARCollectionHeaderTableAdapter.getDuplicateStatus( String.valueOf(APHeaderArrayList.get(Pos).getpKey()));
//                    if (printerlist.get(0).getPrinterModel().equals("6824")) {
//                        progressBar.setCancelable(false);
//                        progressBar.setTitle("");
//                        progressBar.setDescription("Printing Advance Collection...");
//                        progressBar.show();
//                        Print print = new Print(col.this,  String.valueOf(APHeaderArrayList.get(Pos).getpKey()),  APHeaderArrayList.get(Pos).getCusID(), AdvPaymentHomeHistoryActivity.activity, dupl_status, printerlist.get(0).getMacID(), "ARReport");
//                        print.printData();
//                    } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
//                        progressBar.setCancelable(false);
//                        progressBar.setTitle("");
//                        progressBar.setDescription("Printing Advance Collection...");
//                        progressBar.show();
//                        String macAdd = printerlist.get(0).getMacID();
//                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
//                        Rp4Printer printer = new Rp4Printer(AdvPaymentHomeHistoryActivity.this, path, macAdd, "ar", String.valueOf(APHeaderArrayList.get(Pos).getpKey()), APHeaderArrayList.get(Pos).getCusID(), dupl_status);
//                        printer.print();
//                    }

                                    } else {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                                                getResources().getString(R.string.ok), "", "", null);

                                    }

                                }
                                return true;
                            case R.id.delete:
                                ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
                                onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
                                if (onGoingTransaction_list.size() > 0) {
                                    showAlertDialog(getString(R.string.alert), CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress),
                                            getResources().getString(R.string.ok), "", "", "");
                                } else {
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                        registerReceiver(broadcast_reciever, new IntentFilter("OrderRequestAH"),Context.RECEIVER_NOT_EXPORTED);

                                    } else {
                                        registerReceiver(broadcast_reciever, new IntentFilter("OrderRequestAH"));

                                    }
                                    CheckNetworkStatus status = new CheckNetworkStatus(OrderRequestDetailItemListActivity.this);
                                    if (status.isConnected() != null) {
                                        DataSynchronizing dataSynchronizing = new DataSynchronizing(OrderRequestDetailItemListActivity.this, "OrderRequestAH", OrderRequestDetailItemListActivity.activity);
                                        dataSynchronizing.callAllOfflineData();


                                    } else {
                                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                                    }
                                    return true;
                                }
                        }
                        return true;
                    }
                });
                menuObject.show();
            });
//        cvPdf.setOnClickListener(v -> {
//            cvPdf.setVisibility(View.GONE);
//
//        });

            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    setsubCatSpinner();

//                if(!categoryList.get(position).getId().equals(0))
                    getcustomerdata(categoryList.get(position).getId(), "", etSearch.getText().toString());
//                    spinnerFilter(categoryList.get(position).getId(), "");


                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    getcustomerdata(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());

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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }
    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {
            try {
                String action = intent.getAction();
                if (action.equals("OrderRequestAH")) {
//                    unregisterReceiver(broadcast_reciever);
//                    int count = ARCollectionHeaderTableAdapter.getCountWithConditionForLast(createdDate,customerId);
//
//                    if (count == 0) {
                    showAlertDialog("", getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
                            getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", "");
//                    }else {
//                        showAlertDialog("", getResources().getString(R.string.You_can_delete_only_latest_transaction_for_this_customer),
//                                getResources().getString(R.string.ok), "", "", "");
//                    }

                }

            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
            }

        }
    };
    public ArrayList<CollectionReqDetailsDataModel> filter(String searchKey) {
        ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
        for (int i = 0; i < collection_details.size(); i++) {
            CollectionReqDetailsDataModel model = collection_details.get(i);
            if (model.getItm_name().toLowerCase().contains(searchKey) || model.getPrdCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
        for (int i = 0; i < collection_details.size(); i++) {
            CollectionReqDetailsDataModel model = collection_details.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            }else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
                if (catId.equals(model.getCatId())) {
                    list.add(model);
                }
            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatID())) {
                    list.add(model);
                }
            }
        }
        collection_detail_adapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }


        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
    }



    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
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



}