package com.product.sfa.KPIs.Orders;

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
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.DataSynchronizing;
import com.product.sfa.FilterActivity;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.R;
import com.product.sfa.actionhistory.collection.CollectionListenerAH;
import com.product.sfa.actionhistory.collection.collectiondetails.CollectionDetailsHistoryActivity;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.MyApplication;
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

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.GetSalesOrderDetail;
import static com.product.sfa.utils.volley.Constants.GetSalesOrderDetailRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetSalesOrderDetailTag;
import static com.product.sfa.utils.volley.Constants.voidOrderReqKeys;
import static com.product.sfa.utils.volley.Constants.voidOrderReqTag;

public class SalesOrderAndQuotationDetailActivity extends AppCompact implements VoidListener, CollectionListenerAH, CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    private ArrayList<CollectionReqDetailsDataModel> collection_details = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack, ivSearch, ivClear, ivDot, ivFilter,ivMenu;
    RelativeLayout rl_title,rlBack;
    EditText etSearch;
    String otyId,orderNum,orderId,pos,discount,key="",pass="", pKey,voidFlag,uploadStatus, customerId, clrId, clrNumber = "", vat, subTotal, totalAmount,headId,page;
    String transactionNo,customerCode,customerName,date,time,grandTotal;
    TextView tvTransactionNo,tvCusCode,tvCusName,tvDate,tvTime;
    TextView tvSubTotal, tvVat, tvTotalPrice,tvTotalAmount,tvDiscAmt;
    TextView tvActivityTitle, tvNoData,tvVoid;
    View albView;
    RelativeLayout rlPdf;
    CardView cvPdf;
    Handler handler = new Handler();
    String VoidID="",key1="",pass1="",paytype="",createdDate,type;
    public ProgressBar progressBar;
    private SalesOrdersAndQuotationAdapter salesOrdersAndQuotationAdapter;
    LanguageManager languageManager;
    private static CollectionDetailsHistoryActivity activity;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    String  pKeyGR = "0", pKeyBR = "0";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        NewCollectionDetailTableAdapter.init(this);
        CustomerItemsTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        PrinterTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        NewCollectionHeaderTableAdapter.init(this);
        FilterTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        CusOrderAmtTableAdapter.init(this);
        LoadOutHeaderTableAdapter.init(this);
        LoadOutBadHeaderTableAdapter.init(this);
        LoadHeaderTableAdapter.init(this);
        StockTableAdapter.init(this);
        BadStockTableAdapter.init(this);
        CustomerVisitStatusTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_quotation_details_history);
        cast();
        getIntentValues();
        initValuesToViews();
        initCustomerRecyclerView();
        getcustomerdata();

        listener();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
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
        progressBar.show();
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetSalesOrderDetail)
                    .setTag(GetSalesOrderDetailTag)
                    .setListener(this)
                    .setKeys(GetSalesOrderDetailRequestKeys)
                    .setValues(new String[]{orderId})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
//        collection_details.clear();
//        Double discount=0.0;
//        ArrayList<CollectionReqDetailsDataModel> collectionList = new ArrayList<>();
//        collectionList.addAll(NewCollectionDetailTableAdapter.getNewCollectionDetailsActionHistory(pKey));
//        for (int i = 0; i < collectionList.size(); i++) {
//            CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
//            if(languageManager.getLang().equals("en")){
//                model.setItm_name(RouteItemsTableAdapter.getSingleItemName(collectionList.get(i).getCld_itm_id()));}
//            else {
//                model.setItm_name(RouteItemsTableAdapter.getSingleArabicItemName(collectionList.get(i).getCld_itm_id()));}
//            model.setPrdCode(RouteItemsTableAdapter.getSingleItemCode(collectionList.get(i).getCld_itm_id()));
//            model.setCaseQty(collectionList.get(i).getCaseQty());
//            model.setOdd_TransType(collectionList.get(i).getOdd_TransType());
//            model.setPieceQty(collectionList.get(i).getPieceQty());
//            model.setCasePrice(collectionList.get(i).getCasePrice());
//            model.setPiecePrice(collectionList.get(i).getPiecePrice());
//            discount=discount+collectionList.get(i).getDiscount();
//            model.setUpc(collectionList.get(i).getUpc());
//            model.setLineTotal(collectionList.get(i).getLineTotal());
//            model.setVatPercent(collectionList.get(i).getVatPercent());
//            model.setCatId(collectionList.get(i).getCatId());
//            model.setSubCatID(collectionList.get(i).getSubCatID());
//            model.setSelectedLowerUom(collectionList.get(i).getSelectedLowerUom());
//            model.setSelectedHigherUom(collectionList.get(i).getSelectedHigherUom());
//            collection_details.add(model);
//        }
//        salesOrdersAndQuotationAdapter.notifyDataSetChanged();
//        if (progressBar.isShowing()) {
//            progressBar.dismiss();
//        }
//
//        if (collection_details.size() > 0) {
//            tvNoData.setVisibility(View.GONE);
//        } else {
//            tvNoData.setVisibility(View.VISIBLE);
//        }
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
        tvTransactionNo=findViewById(R.id.tv_transaction_no);
        tvCusCode=findViewById(R.id.tv_cus_code);
        tvCusName=findViewById(R.id.tv_cus_name);
        tvDate=findViewById(R.id.tv_date);
        tvTime=findViewById(R.id.tv_time);

        new DismissKeyboard(this, findViewById(R.id.rl_collection_details_history));



    }

    private void initValuesToViews() {
        if (type.equals("D")) {
            tvActivityTitle.setText(getResources().getString(R.string.quotations));
            ivMenu.setVisibility(View.INVISIBLE);
            if (voidFlag.equals("Active")) {
                tvVoid.setText(getResources().getString(R.string.Active));
                tvVoid.setTextColor(Color.parseColor("#33C81B"));
//                ivMenu.setVisibility(View.VISIBLE);
            } else {
                tvVoid.setText(getResources().getString(R.string.Void));
                tvVoid.setTextColor(Color.parseColor("#F7350A"));
//                ivMenu.setVisibility(View.GONE);
            }
        }else {
            tvActivityTitle.setText(getResources().getString(R.string.sales_orders));
            ivMenu.setVisibility(View.INVISIBLE);
            if (voidFlag.equals("Active")) {
                tvVoid.setText(getResources().getString(R.string.Active));
                tvVoid.setTextColor(Color.parseColor("#33C81B"));
//                ivMenu.setVisibility(View.VISIBLE);
            } else {
                tvVoid.setText(getResources().getString(R.string.Void));
                tvVoid.setTextColor(Color.parseColor("#F7350A"));
//                ivMenu.setVisibility(View.GONE);
            }
        }
        tvTransactionNo.setText(orderNum+" | ");
        tvCusCode.setText(customerCode+" | ");
        tvCusName.setText(customerName);
        tvDate.setText(" | "+date+" | ");
        tvTime.setText(time);


        tvTotalAmount.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(totalAmount)));
        tvDiscAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(discount)));
        tvVat.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(vat)));
        tvSubTotal.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(subTotal)));
        tvTotalPrice.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(totalAmount)));

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("orderId")) {
            customerId = getIntent().getStringExtra("customer_id");
            orderId = getIntent().getStringExtra("orderId");
            orderNum = getIntent().getStringExtra("orderNum");
            customerCode = getIntent().getStringExtra("customerCode");
            customerName = getIntent().getStringExtra("customerName");
            date = getIntent().getStringExtra("date");
            time = getIntent().getStringExtra("time");
            voidFlag = getIntent().getStringExtra("voidFlag");

            vat = getIntent().getStringExtra("vat");
            discount = getIntent().getStringExtra("discount");
            totalAmount = getIntent().getStringExtra("totalAmount");
            subTotal = getIntent().getStringExtra("subTotal");
            grandTotal = getIntent().getStringExtra("grandTotal");
            pos = getIntent().getStringExtra("pos");
            page = getIntent().getStringExtra("page");
            type = getIntent().getStringExtra("type");

//            otyId = getIntent().getStringExtra("oty_id");
//            pKey = getIntent().getStringExtra("pKey");
//            clrId = getIntent().getStringExtra("clr_id");
//            clrNumber = getIntent().getStringExtra("clr_number");
//
//            paytype = getIntent().getStringExtra("paytype");
//            headId = getIntent().getStringExtra("pkey");
//            uploadStatus = getIntent().getStringExtra("uploadStatus");
//
//            createdDate = getIntent().getStringExtra("createdDate");
//            transactionNo = getIntent().getStringExtra("transactionNo");


        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customerId = savedInstanceState.getString("customer_id");
        orderId = savedInstanceState.getString("orderId");
        orderNum = savedInstanceState.getString("orderNum");
        customerCode = savedInstanceState.getString("customerCode");
        customerName = savedInstanceState.getString("customerName");
        date = savedInstanceState.getString("date");
        time = savedInstanceState.getString("time");
        discount = savedInstanceState.getString("discount");

        vat = savedInstanceState.getString("vat");
        totalAmount = savedInstanceState.getString("totalAmount");
        grandTotal = savedInstanceState.getString("grandTotal");
        subTotal = savedInstanceState.getString("subTotal");
        voidFlag = savedInstanceState.getString("voidFlag");
        pos = savedInstanceState.getString("pos");

        page = savedInstanceState.getString("page");
        type = savedInstanceState.getString("type");
//        createdDate = savedInstanceState.getString("createdDate");
//        uploadStatus = savedInstanceState.getString("uploadStatus");
//        headId = savedInstanceState.getString("pkey");
//        paytype = savedInstanceState.getString("paytype");
//        clrId = savedInstanceState.getString("clr_id");
//        clrNumber = savedInstanceState.getString("clr_number");
//        otyId = savedInstanceState.getString("oty_id");
//        pKey = savedInstanceState.getString("pKey");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);

        outState.putString("customer_id", customerId);
        outState.putString("orderId", orderId);
        outState.putString("orderNum", orderNum);
        outState.putString("customerCode", customerCode);
        outState.putString("customerName", customerName);
        outState.putString("date", date);
        outState.putString("time", time);
        outState.putString("discount", discount);

        outState.putString("vat", vat);
        outState.putString("totalAmount", totalAmount);
        outState.putString("subTotal", subTotal);
        outState.putString("grandTotal", grandTotal);
        outState.putString("voidFlag", voidFlag);
        outState.putString("pos", pos);
        outState.putString("page", page);
        outState.putString("type", type);
        //        outState.putString("pKey", pKey);
//        outState.putString("oty_id", otyId);
        //        outState.putString("clr_id", clrId);
//        outState.putString("clr_number", clrNumber);
        //        outState.putString("paytype", paytype);
        //        outState.putString("pkey", headId);
        //        outState.putString("uploadStatus", uploadStatus);
        //        outState.putString("createdDate", createdDate);




    }

    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_collection_details_history);
        setCustomerLayoutManager();
        salesOrdersAndQuotationAdapter = new SalesOrdersAndQuotationAdapter(this, collection_details,type);
        rvItems.setAdapter(salesOrdersAndQuotationAdapter);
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
        salesOrdersAndQuotationAdapter.notifyDataSetChanged();
    }

    private void listener() {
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
                    salesOrdersAndQuotationAdapter.updateList(filter(editable.toString().trim()));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    salesOrdersAndQuotationAdapter.updateList(collection_details);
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
            if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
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

                        if(StartEndDayProcessSharedPref.getAppProcessComplete()){
                            menuObject.inflate(R.menu.my_options_void_menu);
                        }
                        else {
                            menuObject.inflate(R.menu.my_options_menu);
                        }
                    }
                    else
                    {
                        menuObject.inflate(R.menu.my_options_menu);
                    }
                } else {
                    menuObject.inflate(R.menu.my_options_void_menu);
                }
            }
            else{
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

                        if(StartEndDayProcessSharedPref.getAppProcessComplete()){
                            menuObject.inflate(R.menu.print_menu);
                        }
                        else {
                            menuObject.inflate(R.menu.my_options_menu_print_sales);
                        }
                    }
                    else
                    {
                        menuObject.inflate(R.menu.my_options_menu_print_sales);
                    }
                }else{
                    menuObject.inflate(R.menu.print_menu);
                }
            }
            /////////////////////////

            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                @Override
                public boolean onMenuItemClick(MenuItem item) {
                    switch ((item.getItemId())) {
                        case R.id.pdf:
                            if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                                Intent intent = new Intent(SalesOrderAndQuotationDetailActivity.this, PdfCreatorActivity.class);
                                intent.putExtra("pkey", String.valueOf(pKey));
                                intent.putExtra("custid", customerId);
                                intent.putExtra("pageFlag", "orderRequest");
                                startActivity(intent);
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
                                CheckNetworkStatus status = new CheckNetworkStatus(SalesOrderAndQuotationDetailActivity.this);
                                if (status.isConnected() != null) {
                                    DataSynchronizing dataSynchronizing = new DataSynchronizing(SalesOrderAndQuotationDetailActivity.this, "OrderRequestAH", SalesOrderAndQuotationDetailActivity.activity);
                                    dataSynchronizing.callAllOfflineData();


                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                                            getResources().getString(R.string.ok), "", "", "");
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
            catch(Exception ex)
            {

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
            salesOrdersAndQuotationAdapter.updateList(list);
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
            salesOrdersAndQuotationAdapter.updateList(collection_details);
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
                .isCancelable(true)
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
                    VoidDialogFragment voidDialog = new VoidDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("customer_id", customerId);
                    bundle.putString("feature_name", "Void");
                    bundle.putString("index", pos);
                    voidDialog.setArguments(bundle);
                    voidDialog.show(getSupportFragmentManager(), "Void");
                    return;

                }
                else {
                    callVoidPhp(0);
                }
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "", "");
            }
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }


    public void callVoidPhp(int i) {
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
            case GetSalesOrderDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    salesOrdersAndQuotationAdapter.notifyDataSetChanged();

                } else {
                    tvNoData.setVisibility(View.GONE);
                    collection_details.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetSalesOrderDetailJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                        model.setOrderId(res[i][1]);
                        model.setCld_itm_id(res[i][2]);
                        model.setPrdCode(res[i][3]);
                        if(languageManager.getLang().equals("en")) {
                            model.setItm_name(res[i][4]);
                        }else
                        {
                            model.setItm_name(res[i][13]);

                        }
                        model.setOddHuom(res[i][5]);
                        model.setOddLuom(res[i][6]);
                        model.setOddHqty(res[i][7]);
                        model.setOddLqty(res[i][8]);
                        model.setOddHprice(res[i][9]);
                        model.setOddLprice(res[i][10]);
                        model.setPrice(res[i][11]);
                        model.setOdd_TotalQty(res[i][12]);
                        collection_details.add(model);
                    }
                    salesOrdersAndQuotationAdapter.notifyDataSetChanged();
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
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
        }
        if (tag == GetSalesOrderDetailTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetSalesOrderDetailTag);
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

    }

    @Override
    public void callback(String salno, String index) {

    }
}

