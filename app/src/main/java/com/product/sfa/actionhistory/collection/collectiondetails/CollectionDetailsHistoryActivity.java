package com.product.sfa.actionhistory.collection.collectiondetails;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentTransaction;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.MenuItem;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.DataSynchronizing;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.actionhistory.collection.CollectionListenerAH;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragment;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragmentNew;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsAHVoidDataKeys;
import static com.product.sfa.utils.volley.Constants.InsAHVoidPHP;
import static com.product.sfa.utils.volley.Constants.InsAHVoidTag;
import static com.product.sfa.utils.volley.Constants.SelectOrderPDFPHP;
import static com.product.sfa.utils.volley.Constants.SelectOrderPDFTag;
import static com.product.sfa.utils.volley.Constants.voidOrderReqKeys;
import static com.product.sfa.utils.volley.Constants.voidOrderReqTag;

public class CollectionDetailsHistoryActivity extends AppCompact implements VoidListener, CollectionListenerAH,CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    private ArrayList<CollectionReqDetailsDataModel> collection_details = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack, ivSearch, ivClear, ivDot, ivFilter,ivMenu;
    RelativeLayout rl_title,rlBack;
    EditText etSearch;
    String otyId,pos,key="",pass="", pKey,voidFlag,uploadStatus, customerId, clrId, clrNumber = "", vat, subTotal, totalAmount,headId,page;
    TextView tvSubTotal, tvVat, tvTotalPrice,tvTotalAmount,tvDiscAmt;
    TextView tvActivityTitle, tvNoData,tvVoid;
    View albView;
    RelativeLayout rlPdf;
    CardView cvPdf;
    Handler handler = new Handler();
    String VoidID="",key1="",pass1="",paytype="",createdDate;
    public ProgressBar progressBar;
    private CollectionHistoryDetailAdapter collection_detail_adapter;
    LanguageManager languageManager;
    private static CollectionDetailsHistoryActivity activity;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    String  pKeyGR = "0", pKeyBR = "0";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            NewCollectionDetailTableAdapter.init(this);
            CustomerItemsTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            NewCollectionHeaderTableAdapter.init(this);
            FilterTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            CusOrderAmtTableAdapter.init(this);
            CustomerTableAdapter.init(this);

            LoadOutHeaderTableAdapter.init(this);
            LoadOutBadHeaderTableAdapter.init(this);
            LoadHeaderTableAdapter.init(this);
            StockTableAdapter.init(this);
            BadStockTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_collection_details_history);
            cast();
            getIntentValues();
            initValuesToViews();
            initCustomerRecyclerView();
            getcustomerdata();
            listener();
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
    @Override
    protected void onResume() {
        super.onResume();
        progressBar.setCancelable(false);
        progressBar.show();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                // loadItemMasterData();
                filteredData();
            }
        }, 1);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        FilterTableAdapter.clearAllFiltersForPage("OrderReqHistory");
        finish();
    }

    private void getcustomerdata() {
        try{
            collection_details.clear();
            Double discount=0.0;
            ArrayList<CollectionReqDetailsDataModel> collectionList = new ArrayList<>();
            collectionList.addAll(NewCollectionDetailTableAdapter.getNewCollectionDetailsActionHistory(pKey));
            for (int i = 0; i < collectionList.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                if(languageManager.getLang().equals("en")){
                model.setItm_name(RouteItemsTableAdapter.getSingleItemName(collectionList.get(i).getCld_itm_id()));}
                else {
                model.setItm_name(RouteItemsTableAdapter.getSingleArabicItemName(collectionList.get(i).getCld_itm_id()));}
                model.setPrdCode(RouteItemsTableAdapter.getSingleItemCode(collectionList.get(i).getCld_itm_id()));
                model.setCaseQty(collectionList.get(i).getCaseQty());
                model.setOdd_TransType(collectionList.get(i).getOdd_TransType());
                model.setPieceQty(collectionList.get(i).getPieceQty());
                model.setCasePrice(collectionList.get(i).getCasePrice());
                model.setPiecePrice(collectionList.get(i).getPiecePrice());
                discount=discount+collectionList.get(i).getDiscount();
                model.setUpc(collectionList.get(i).getUpc());
                model.setLineTotal(collectionList.get(i).getLineTotal());
                model.setVatPercent(collectionList.get(i).getVatPercent());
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
            tvTotalAmount.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",discount+Double.parseDouble(subTotal)));
            tvDiscAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",discount));
            tvVat.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(vat)));
            tvSubTotal.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(subTotal)));
            tvTotalPrice.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(totalAmount)));
            if (collection_details.size() > 0) {
                tvNoData.setVisibility(View.GONE);
            } else {
                tvNoData.setVisibility(View.VISIBLE);
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void cast() {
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
        tvVoid = findViewById(R.id.tv_void_flag_order_request_details);
        rl_title = albView.findViewById(R.id.rl_title);
//        rlPdf = albView.findViewById(R.id.rl_pdf);
//        cvPdf = albView.findViewById(R.id.cv_pdf);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);


        new DismissKeyboard(this, findViewById(R.id.rl_collection_details_history));



    }

    private void initValuesToViews() {
        if (page.equals("orderKpi")) {
            tvActivityTitle.setText(getResources().getString(R.string.orders));
            ivMenu.setVisibility(View.INVISIBLE);
            if (voidFlag.equals("0")) {
                tvVoid.setText(getResources().getString(R.string.Active));
                tvVoid.setTextColor(Color.parseColor("#33C81B"));
//                ivMenu.setVisibility(View.VISIBLE);
            } else {
                tvVoid.setText(getResources().getString(R.string.Void));
                tvVoid.setTextColor(Color.parseColor("#F7350A"));
//                ivMenu.setVisibility(View.GONE);
            }
        }
        else if (page.equals("orderAh")){
            tvActivityTitle.setText(getResources().getString(R.string.AH_Order_Request) + " - " + clrNumber);
            ivMenu.setVisibility(View.VISIBLE);

            if (voidFlag.equals("0")) {
                tvVoid.setText(getResources().getString(R.string.Active));
                tvVoid.setTextColor(Color.parseColor("#33C81B"));
                ivMenu.setVisibility(View.VISIBLE);
            } else {
                tvVoid.setText(getResources().getString(R.string.Void));
                tvVoid.setTextColor(Color.parseColor("#F7350A"));
                ivMenu.setVisibility(View.GONE);
            }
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
            page = getIntent().getStringExtra("page");
            createdDate = getIntent().getStringExtra("createdDate");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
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
        page = savedInstanceState.getString("page");
        createdDate = savedInstanceState.getString("createdDate");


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
        outState.putString("page", page);
        outState.putString("createdDate", createdDate);
    }

    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_collection_details_history);
        setCustomerLayoutManager();
        collection_detail_adapter = new CollectionHistoryDetailAdapter(this, collection_details);
        rvItems.setAdapter(collection_detail_adapter);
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
        try{
    //        ivFilter.setOnClickListener(v -> {
    //            FilterFragment menuDialog = new FilterFragment();
    //            menuDialog.show(getSupportFragmentManager(), "MenuAlert");
    //        });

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
                        collection_detail_adapter.updateList(filter(editable.toString().trim()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        collection_detail_adapter.updateList(collection_details);
                    }

                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
            ivMenu.setOnClickListener(v -> {
                PopupMenu menuObject = new PopupMenu(this,v);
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
                CustomerDataModel cusData= CustomerTableAdapter.getSingleCustomerType(customerId);

                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    if (cusData.getRcs_VoidEnable().equals("Y"))
                    {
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
                                    MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                                    SpannableString spanString = new SpannableString(menuItem.getTitle());
                                    spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                                    menuItem.setTitle(spanString);
                                }
                            } else {
                                menuObject.inflate(R.menu.my_options_menu);
                                MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                                SpannableString spanString = new SpannableString(menuItem.getTitle());
                                spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                                menuItem.setTitle(spanString);
                            }
                        }
                }else {
                    menuObject.inflate(R.menu.my_options_void_menu);
                }
            }
            else {
                    if (cusData.getRcs_VoidEnable().equals("Y"))
                    {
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
                            }
    //                        else if (((Integer.parseInt(pKeyGR) > 0 || StockList.size() <= 0) && (Integer.parseInt(pKeyBR) > 0 || BadStockList.size() <= 0))) {

                            else if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                    menuObject.inflate(R.menu.print_menu);
                             }
    //                        else {
    //                                menuObject.inflate(R.menu.my_options_menu_print_sales);
    //                                MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
    //                                SpannableString spanString = new SpannableString(menuItem.getTitle());
    //                                spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
    //                                menuItem.setTitle(spanString);
    //
    //                            }
    //                        }
                            else {
                                menuObject.inflate(R.menu.my_options_menu_print_sales);
                                MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                                SpannableString spanString = new SpannableString(menuItem.getTitle());
                                spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                                menuItem.setTitle(spanString);
                            }
                        }
                }else{
                    menuObject.inflate(R.menu.print_menu);
                }
            }

                // Hide the document_upload menu item
                MenuItem documentUploadItem = menuObject.getMenu().findItem(R.id.document_upload);
                documentUploadItem.setVisible(false);  // Hide the menu item
          /////////////////////////

                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {
                            case R.id.pdf:
                                if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                                    String isCustomerExits = CustomerVisitStatusTableAdapter.getCustomerExit(customerId);
                                    if (isCustomerExits.equals("N")) {
                                        showCustomerExitAlert();

                                    } else {

                                        viewPdf(clrNumber);
    //                                Intent intent = new Intent(CollectionDetailsHistoryActivity.this, PdfCreatorActivity.class);
    //                                intent.putExtra("pkey", String.valueOf(pKey));
    //                                intent.putExtra("custid", customerId);
    //                                intent.putExtra("pageFlag", "orderRequest");
    //                                startActivity(intent);
                                    }
                                }
                                else{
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
                                                getResources().getString(R.string.ok), "", "",null);

                                    }

                                }
                                return true;
                            case R.id.delete:
                                ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
                                onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
                                if(onGoingTransaction_list.size() > 0){
                                    showAlertDialog(getString(R.string.alert), CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress),
                                            getResources().getString(R.string.ok), "", "", "");
                                }
                                else {
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                        registerReceiver(broadcast_reciever, new IntentFilter("OrderRequestAH"),Context.RECEIVER_NOT_EXPORTED);

                                    } else {
                                        registerReceiver(broadcast_reciever, new IntentFilter("OrderRequestAH"));
                                    }
//                                    registerReceiver(broadcast_reciever, new IntentFilter("OrderRequestAH"));
                                    CheckNetworkStatus status = new CheckNetworkStatus(CollectionDetailsHistoryActivity.this);
                                    if (status.isConnected() != null) {
                                        DataSynchronizing dataSynchronizing = new DataSynchronizing(CollectionDetailsHistoryActivity.this, "OrderRequestAH", CollectionDetailsHistoryActivity.activity);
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


            ivFilter.setOnClickListener(v -> {
                //dl_filter.openDrawer(GravityCompat.END);
                Intent intent = new Intent(this, FilterActivity.class);
                intent.putExtra("fromPage","OrderReqHistory");
                intent.putExtra("customer_id","0");
                intent.putExtra("transaction_id","0");
                startActivity(intent);

            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void showCustomerExitAlert() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(R.string.customer_exit_required));
        builder.setMessage(getResources().getString(R.string.please_do_customer_pdf));
        builder.setPositiveButton(getResources().getString(R.string.ok), null);
        builder.show();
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
                        showAlertDialog(getResources().getString(R.string.alert),  getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
                                getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", "");
//                    }else {
//                        showAlertDialog("", getResources().getString(R.string.You_can_delete_only_latest_transaction_for_this_customer),
//                                getResources().getString(R.string.ok), "", "", "");
//                    }

                }

            }
            catch(Exception ex)
            {

            }

        }
    };

    private void viewPdf(String orderNo){
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + SelectOrderPDFPHP)
                        .setTag(SelectOrderPDFTag)
                        .setListener(this)
                        .setKeys(Constants.SelectInvoicePDFKeys)
                        .setValues(new String[]{orderNo})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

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

    private void filteredData() {

        if (FilterTableAdapter.getAllFiltersForPage("OrderReqHistory", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("OrderReqHistory", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
//                list.clear();
            for (int i = 0; i < collection_details.size(); i++) {
                CollectionReqDetailsDataModel model = collection_details.get(i);
                if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatID())) {
                    list.add(model);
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
            ivDot.setVisibility(View.VISIBLE);
        }
        else {
            collection_detail_adapter.updateList(collection_details);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(collection_details.size() == 0){
                tvNoData.setVisibility(View.VISIBLE);
            }else{
                tvNoData.setVisibility(View.GONE);
            }
            ivDot.setVisibility(View.INVISIBLE);

        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("OrderReqHistory", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("OrderReqHistory", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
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
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
//        if (String.valueOf(tag).equals("delete")) {
//                CheckNetworkStatus status = new CheckNetworkStatus(this);
//                if (status.isConnected() != null) {
//                    callVoidPhp();
//                } else {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                            getResources().getString(R.string.ok), "", "", "");
//                }
//            }

        if (String.valueOf(tag).equals("delete")) {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customerId);
                VoidID=(String) supplementaryValues;
                if(cusData.getCus_enforce_void().equals("Y")) {
                    if(LoginSharedPref.getrot_OverrideOnline().equals("Y")){
                        sendahvoidApprovalPhp(Integer.parseInt(pos));
                    }else {
                        VoidDialogFragment voidDialog = new VoidDialogFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("customer_id", customerId);
                        bundle.putString("feature_name", "Void");
                        bundle.putString("index", pos);
                        voidDialog.setArguments(bundle);
                        voidDialog.show(getSupportFragmentManager(), "Void");
                        return;
                    }

                }
                else {
                    callVoidPhp(0);
                }
            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
        }
    }


    private void sendahvoidApprovalPhp(int indx) {


        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + InsAHVoidPHP)
                        .setTag(InsAHVoidTag)
                        .setKeys(InsAHVoidDataKeys)
                        .setValues(new String[]{clrNumber,StartEndDayProcessSharedPref.getUdpId(),"OR",LoginSharedPref.getUsrId(),customerId,LoginSharedPref.getRotCompanyCode()})
                        .setListener(this)
                        .setLogfile(true)
                        .setSupplementary(indx)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", InsAHVoidTag,"");
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }


    public void callVoidPhp(int i) {
        try{
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.voidOrderReqPHP)
                    .setKeys(voidOrderReqKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getUsrId(),
                            StartEndDayProcessSharedPref.getUdpId(),
                            clrNumber,"","",
                            getString(R.string.datakey)
                    })
                    .setTag(voidOrderReqTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }



    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case voidOrderReqTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.alert), response,
                            getResources().getString(R.string.ok), "", "", "");
                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.voidOrderReqJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (Integer.parseInt(res[0][0]) > 0) {
                        NewCollectionHeaderTableAdapter.updatevoidflagAH(Integer.parseInt(pKey),key,pass);
                        if(paytype.equals("CR"))
                        {
                            CusOrderAmtTableAdapter.updateOrderAmount(customerId, -Double.parseDouble(totalAmount));
                        }
                        Intent intent = new Intent("voidORBM");
                        intent.putExtra("pos", pos);
                        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
                        finish();
                    } else {
                        showAlertDialog(res[0][1], res[0][2],
                                getResources().getString(R.string.ok), "", "", "");
                    }
                }
            }
            break;

            case Constants.InsAHVoidTag: {
                int sup = (int) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsAHVoidTag, null);
                } else {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsAHVoidJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            //int sup = (int) supplementary;
                            //invoiceListAdapter.notifyItemChanged(sup);
//                            AHvoidApprovalFragment newDialogFragment = new AHvoidApprovalFragment();
                            AHvoidApprovalFragmentNew newDialogFragment = new AHvoidApprovalFragmentNew();
                            Bundle bundle1 = new Bundle();
                            bundle1.putString("cusId",customerId);
                            bundle1.putString("TrnNumber",clrNumber);
                            bundle1.putString("index",String.valueOf(sup));
                            newDialogFragment.setArguments(bundle1);
                            FragmentTransaction transaction =this.getSupportFragmentManager().beginTransaction();
                            newDialogFragment.show(transaction, "New_Dialog_Fragment");

                        } else {
                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                        }
                    }
                }

            }
            break;

            case SelectOrderPDFTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
                } else {
                    String res = response;
                    try {
                        JSONObject jsonObject = new JSONObject(res);
                        // Extract values from the JSON
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        JSONObject resultObject = resultArray.getJSONObject(0); // Assuming there's only one PDF URL
                        String pdfUrl = resultObject.getString("PDFurl");

                        if (URLUtil.isValidUrl(pdfUrl)) {
                            try {
                                Intent intent = new Intent(Intent.ACTION_VIEW);
                                intent.setDataAndType(Uri.parse(pdfUrl), "application/pdf");
                                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                startActivity(intent);
                            } catch (ActivityNotFoundException e) {
                                Toast.makeText(this, getResources().getString(R.string.No_PDF_viewer_found), Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(this, getResources().getString(R.string.Invalid_URL_format), Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
//                    progressBar.dismiss();
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        switch (String.valueOf(tag)) {
            case voidOrderReqTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }

            case SelectOrderPDFTag: {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }
        }
    }

    @Override
    public void delete(int pos) {

    }

    @Override
    public void viewPdf(int pos) {

    }

    @Override
    public void edit(int pos, int pkey, String requestNo) {

    }

    @Override
    public void callVoidPhpNew(int pos, String key, String pass) {
        try{
            key1=key;
            pass1=pass;
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.voidOrderReqPHP)
                    .setKeys(voidOrderReqKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getUsrId(),
                            StartEndDayProcessSharedPref.getUdpId(),
                            clrNumber,key1,pass1,
                            getString(R.string.datakey)
                    })
                    .setTag(voidOrderReqTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void callback(String salno, String index) {
        pos=index;
        NewCollectionHeaderTableAdapter.updatevoidflagAH(Integer.parseInt(pKey),key,pass);
        if(paytype.equals("CR"))
        {
            CusOrderAmtTableAdapter.updateOrderAmount(customerId, -Double.parseDouble(totalAmount));
        }
        Intent intent = new Intent("voidORBM");
        intent.putExtra("pos", pos);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
        finish();
    }
}