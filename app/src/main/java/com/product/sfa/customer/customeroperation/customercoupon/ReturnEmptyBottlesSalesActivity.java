package com.product.sfa.customer.customeroperation.customercoupon;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customercoupon.rbapproval.ReturnEmptyBottleApprovalActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;
import com.product.sfa.inventory.loadin.loadindetails.LoadInHomeIntentParcelable;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.ReturnEmptyBottleApprovalTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesLeafTempCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesTempCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponItemMappingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerSalesQtyTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailCouponTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderCouponTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleTemTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RBCouponCountTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetInsSalesInvoiceTag;
import static com.product.sfa.utils.volley.Constants.PostEmptyBottleRequestApprovalTag;

public class ReturnEmptyBottlesSalesActivity extends AppCompact implements ReturnEmptyBottlesListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    ImageView ivBack;
    RelativeLayout rlTitle, rlBack;
    TextView tvCouponName, tvActivityTitle, tvCouponCount, tvNoData,tvCollectedQty,tvCurrentRbStockValue;
    View albView;
    Button btnDone,btnApprove;
    String couponid,customer_id,transaction_id,count,Qty;
    private LogFile logFile;
    double retEmpBtlVal=0;
    private ArrayList<SalesHeaderDataModel> item_header_list = new ArrayList<>();
    LoadInHomeIntentParcelable loadInHomeIntentParcelable;
    private ArrayList<CustomerCouponDatamodel> item_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> item_list_sales = new ArrayList<>();
    private ArrayList<CustomerCouponDatamodel> couponitem_list = new ArrayList<>();
    ReturnEmptyBottlesSalesAdapter customerCouponSalesAdapter;
    private RecyclerView rvItems;
    private String couponName,couponImage,ispage;
    Animation fadeInAnimation;
    public ProgressBar progressBar;
    CustomerDataModel cusData;

    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ReturnEmptyBottleTemTableAdapter.init(this);
        ReturnEmptyBottleHeaderTableAdapter.init(this);
        ReturnEmptyBottleDetailTableAdapter.init(this);
        BookCustomerDetailsTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        RouteTableAdapter.init(this);
        BookSalesTempCustomerDetailsTableAdapter.init(this);
        BookSalesCustomerDetailsTableAdapter.init(this);
        BookSalesLeafTempCustomerDetailsTableAdapter.init(this);
        BookSalesLeafCustomerDetailsTableAdapter.init(this);
        BookLeafCustomerDetailsTableAdapter.init(this);
        InvoiceHeaderCouponTableAdapter.init(this);
        InvoiceDetailCouponTableAdapter.init(this);
        InvoiceHeaderTableAdapter.init(this);
        InvoiceDetailTableAdapter.init(this);
        SalesTransactionHeaderTableAdapter.init(this);
        SalesTransactionDetailTableAdapter.init(this);
        ReturnEmptyBottleStockTableAdapter.init(this);
        ReturnEmptyBottleApprovalTableAdapter.init(this);
        RBCouponCountTableAdapter.init(this);
        CouponItemMappingTableAdapter.init(this);
        CustomerVisitStatusTableAdapter.init(this);
        CouponMasterTableAdapter.init(this);
        StockTableAdapter.init(this);
        CustomerSalesQtyTempTableAdapter.init(this);
        CouponSecurityHeaderTableAdapter.init(this);
        setContentView(R.layout.activity_return_empty_bottles_sales);
        getIntentValue();
        cast();
        initValuesToViews();
        initCouponSalesRecyclerView();
        if (getIntent().hasExtra("ispage")) {
            ReturnEmptyBottleApprovalTableAdapter.deleteApprovalTable();
            ReturnEmptyBottleTemTableAdapter.deleteStockItemsData();
        }
        GetReturnItemDetails();
        listener();
        try {
            ReturnEmptyBottleTemTableAdapter.init(this);
            ReturnEmptyBottleHeaderTableAdapter.init(this);
            ReturnEmptyBottleDetailTableAdapter.init(this);
            BookCustomerDetailsTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            RouteTableAdapter.init(this);
            BookSalesTempCustomerDetailsTableAdapter.init(this);
            BookSalesCustomerDetailsTableAdapter.init(this);
            BookSalesLeafTempCustomerDetailsTableAdapter.init(this);
            BookSalesLeafCustomerDetailsTableAdapter.init(this);
            BookLeafCustomerDetailsTableAdapter.init(this);
            InvoiceHeaderCouponTableAdapter.init(this);
            InvoiceDetailCouponTableAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            InvoiceDetailTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            ReturnEmptyBottleStockTableAdapter.init(this);
            ReturnEmptyBottleApprovalTableAdapter.init(this);
            RBCouponCountTableAdapter.init(this);
            CouponItemMappingTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            CouponMasterTableAdapter.init(this);
            StockTableAdapter.init(this);
            CustomerSalesQtyTempTableAdapter.init(this);
            CouponSecurityHeaderTableAdapter.init(this);
            setContentView(R.layout.activity_return_empty_bottles_sales);
            getIntentValue();
            cast();
            initValuesToViews();
            initCouponSalesRecyclerView();
            GetReturnItemDetails();
            listener();

        if (logFile == null)
            logFile = new LogFile(ReturnEmptyBottlesSalesActivity.this);

            if (logFile == null)
                logFile = new LogFile(ReturnEmptyBottlesSalesActivity.this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
//        setInitData();
//        GetReturnItemDetails();
    }

    private void getIntentValue() {
        if (getIntent().hasExtra("transaction_id")) {
            transaction_id = getIntent().getStringExtra("transaction_id");
            customer_id = getIntent().getStringExtra("customer_id");
            couponid = getIntent().getStringExtra("couponid");
            count = getIntent().getStringExtra("count");
            couponName = getIntent().getStringExtra("couponName");
            couponImage = getIntent().getStringExtra("couponImage");
            Qty = getIntent().getStringExtra("Qty");
            ispage = getIntent().getStringExtra("ispage");

        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    private void updateSmallestCount() {
        try {
            //int smallestCount = customerCouponSalesAdapter.getSmallerCount();
            tvCouponCount.setText(CouponSecurityHeaderTableAdapter.getTotCurrRBStockCount(customer_id));
            tvCurrentRbStockValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(CouponSecurityHeaderTableAdapter.getRBStockValue(customer_id)))));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onBackPressed()
    {
        try {
            ReturnEmptyBottleApprovalTableAdapter.deleteApprovalTable();
            Intent intent = new Intent(ReturnEmptyBottlesSalesActivity.this, CustomerLeafActivity.class);
            intent.putExtra("couponid", couponid);
            intent.putExtra("couponName", couponName);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("Qty", Qty);
            intent.putExtra("couponImage", couponImage);
            startActivity(intent);
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
     private void GetReturnItemDetails(){
        try {
            item_list.clear();
            couponitem_list.clear();
            couponitem_list.addAll(BookCustomerDetailsTableAdapter.getAllVanStockEmptBottleCouponRbCountItemDetailsBycust(couponid, customer_id));
            for (int i = 0; i < couponitem_list.size(); i++) {
                CustomerCouponDatamodel model = new CustomerCouponDatamodel();
                if (languageManager.getLang().equals("en")) {
                    model.setPrd_Name(couponitem_list.get(i).getPrd_Name());
                } else {
                    model.setPrd_Name(couponitem_list.get(i).getPrd_NameArabic());

                }
                model.setQty(couponitem_list.get(i).getQty());
                model.setLineTotal("0");
                model.setDepositValue(couponitem_list.get(i).getDepositValue());
                model.setCaseqty(couponitem_list.get(i).getCaseqty());
                model.setPrd_ID(couponitem_list.get(i).getPrd_ID());
                model.setPrdCode(couponitem_list.get(i).getPrdCode());
                if (languageManager.getLang().equals("en")) {

                    model.setCouponName(couponitem_list.get(i).getCpm_Name());
                } else {
                    model.setCouponName(couponitem_list.get(i).getCpm_ArName());

                }
                model.setRbCount(couponitem_list.get(i).getRbCount());
                model.setCes_Inv_ID(couponitem_list.get(i).getCes_Inv_ID());
                model.setInv_InvoiceID(couponitem_list.get(i).getInv_InvoiceID());
                item_list.add(model);
            }
            customerCouponSalesAdapter.notifyDataSetChanged();
            updateSmallestCount();
            updatePicQty();
            initCouponSalesRecyclerView();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


     }

//    private void setInitData() {
//        String[] name = {"OF3CVP","OF$CVP"};
//        String[] id = {"1","2"};
//        String[] desc = {"Romana Water - 5 Gallon","Romana Water - 10 Gallon"};
//        String[] vanstock = {"190","200"};
//        String[] count = {"6","8"};
//        item_list.clear();
//        for (int i = 0; i < id.length; i++) {
//            CustomerCouponDatamodel list = new CustomerCouponDatamodel();
//            list.setCouponName(name[i]);
//            list.setSalesID(id[i]);
//            list.setDesc(desc[i]);
//            list.setVanStock(vanstock[i]);
//            list.setCouponCount(count[i]);
//            item_list.add(list);
//        }
//        customerCouponSalesAdapter.notifyDataSetChanged();
//    }


    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                ReturnEmptyBottleApprovalTableAdapter.deleteApprovalTable();
                //  Intent intent = new Intent(ReturnEmptyBottlesSalesActivity.this, CustomerCouponSalesActivity.class);
                Intent intent = new Intent(ReturnEmptyBottlesSalesActivity.this, CustomerLeafActivity.class);
                intent.putExtra("couponid", couponid);
                intent.putExtra("couponName", couponName);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("Qty", Qty);
                intent.putExtra("count", count);
                intent.putExtra("couponImage", couponImage);
                startActivity(intent);
                finish();
            });
            btnDone.setOnClickListener(view -> {
//            String qtyText = tvCollectedQty.getText().toString();
//            String couponText = tvCouponCount.getText().toString();
//
                for (int i = 0; i < item_list.size(); i++) {
                    retEmpBtlVal += (Double.parseDouble(item_list.get(i).getDepositValue()) * Double.parseDouble(item_list.get(i).getQty()));
                }
//
//            if(Integer.parseInt(qtyText)==Integer.parseInt(couponText)){
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "confirm", null);
//            }else{
//                showAlertDialog(getResources().getString(R.string.Alert), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_enter_same_bottle_count),
//                        getResources().getString(R.string.ok),"", "", null);
//            }


            });
            btnApprove.setOnClickListener(view -> {
                sendReturnDataForApproval();


            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void initCouponSalesRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items_loadin_details);
            setCustomerLayoutManager();
            customerCouponSalesAdapter = new ReturnEmptyBottlesSalesAdapter(this, item_list, count, tvCouponCount.getText().toString());
            rvItems.setAdapter(customerCouponSalesAdapter);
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

    private void initValuesToViews() {
        try {
            tvActivityTitle.setText(R.string.Return_Empty_Bottles);
            Intent intent = getIntent();
            loadInHomeIntentParcelable = intent.getParcelableExtra("data");
            if (loadInHomeIntentParcelable != null) {
                couponName = loadInHomeIntentParcelable.getTransactionId();
                count = loadInHomeIntentParcelable.getDate();
                tvCouponName.setText(couponName);
            } else {
                Log.e("CouponCollection", "LoadInHomeIntentParcelable is null");
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvCouponName = findViewById(R.id.tv_coupon_name);
            tvCouponCount = findViewById(R.id.tv_coupon_count);
            tvNoData = findViewById(R.id.tv_nodata_loadin_details);
            btnDone = findViewById(R.id.btn_confirm_loadin_details);
            btnApprove = findViewById(R.id.btn_approve_loadin_details);
            tvCurrentRbStockValue = findViewById(R.id.tv_rbStock_value);
            tvCollectedQty = findViewById(R.id.coll_qty);
            rlTitle = albView.findViewById(R.id.rl_title);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void PlusMinus(int pos, String id, String value) {
        try {

            updatePicQty();
            int itemExist = ReturnEmptyBottleTemTableAdapter.IsItemExistsInDb(id);

            if (itemExist > 0) {
                ReturnEmptyBottleTemTableAdapter.insertAllDetail(id, value);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }
    public double calculateTotalPrice() {
//        int totalQty = 0;
//        double totalPrice = 0.0;
//
//        for (int i = 0; i < item_list.size(); i++) {
//            int qty = Integer.parseInt(item_list.get(i).getQty());
//            totalQty += qty;
//
//            double price = Double.parseDouble(CouponItemMappingTableAdapter.getItemPriceFromID(item_list.get(i).getPrd_ID()));
//
//            totalPrice += price * qty;
//        }
//
//        return totalPrice;

        int totalQty = 0;
        double totalPrice = 0.0;
        try {
            for (int i = 0; i < item_list.size(); i++) {
                try {
                    int qty = Integer.parseInt(item_list.get(i).getQty());
                    totalQty += qty;

                    String priceStr = CouponItemMappingTableAdapter.getItemPriceFromID(item_list.get(i).getPrd_ID());
                    if (priceStr != null && !priceStr.isEmpty()) {
                        double price = Double.parseDouble(priceStr);
                        totalPrice += price * qty;
                    } else {
                        System.out.println("Invalid price for product ID: " + item_list.get(i).getPrd_ID());
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error parsing number: " + e.getMessage());
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

        return totalPrice;

    }

    public void updatePicQty() {
        try {
            int total = 0;
            for (int i = 0; i < item_list.size(); i++) {
                total = total + Integer.parseInt(item_list.get(i).getQty());

            }

            tvCollectedQty.setText(String.valueOf(total));

            //int smallestCount = customerCouponSalesAdapter.getSmallerCount();
            int smallestCount = Integer.parseInt(CouponSecurityHeaderTableAdapter.getTotCurrRBStockCount(customer_id));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

//        if(total > 0) {
//
//            if (total == smallestCount) {
//                btnDone.setVisibility(View.VISIBLE);
//                btnApprove.setVisibility(View.INVISIBLE);
//            } else {
//                btnDone.setVisibility(View.INVISIBLE);
//                btnApprove.setVisibility(View.VISIBLE);
//            }
//        }

    }

    private void sendReturnDataForApproval() {
        try {

            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.PostEmptyBottleApprovalPHP)
                        .setTag(PostEmptyBottleRequestApprovalTag)
                        .setKeys(Constants.PostEmptyBottleRequestApprovalKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(),LoginSharedPref.getRouteId(),customer_id,getApprovalItemsJson(),LoginSharedPref.getRotCompanyCode()})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "","","");
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private String getApprovalItemsJson() {
        JSONObject obj;
        JSONArray jsonArray1 = new JSONArray();
        for (int i = 0; i < item_list.size(); i++) {
            obj = new JSONObject();
            try {



                obj.put("prdID", item_list.get(i).getPrd_ID());
                obj.put("RtnQty", item_list.get(i).getRbCount());
                obj.put("ColQty", item_list.get(i).getQty());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray1.put(obj);
        }

        return String.valueOf(jsonArray1);

    }
    private void getInsertion() {
        try{
        String cseId = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
        item_header_list = SalesTransactionHeaderTableAdapter.getAllSalesHeaderData(transaction_id);
        String salnumber = "", createdatetime = "";
        Double subtotal = 0.00;
        for (int i = 0; i < item_header_list.size(); i++) {


            salnumber = item_header_list.get(i).getSaleNumber();
            subtotal = item_header_list.get(i).getTotalSalesAmt();
            createdatetime = item_header_list.get(i).getCreatedDateTime();

        }
        CustomerSalesQtyTempTableAdapter.deleteStockItemsData();
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetInsSalesInvoicePHP)
                    .setKeys(Constants.GetInsSalesInvoiceKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), customer_id, LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), cseId,
                            salnumber, createdatetime, String.valueOf(subtotal), "0.00", String.valueOf(subtotal),
                            "Offline", "0.00", String.valueOf(subtotal),
                            getinvoicedetail(), getcoupondetail(),
                            getItemDetail(), "", "", "", LoginSharedPref.getRotCompanyCode(), "[]"})
                    .setTag(GetInsSalesInvoiceTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "", null);
        }
    }
    catch (Exception ex) {
        StackTraceElement element = ex.getStackTrace()[0];
        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
        String fullMessage = String.valueOf(ex) + "\n" + location;
        showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
    }
    }

    private String getinvoicedetail() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        long headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(transaction_id);
        item_list_sales.clear();
        item_list_sales = SalesTransactionDetailTableAdapter.getAllSalesDetails(String.valueOf(headerkey));
        for (int i = 0; i < item_list_sales.size(); i++) {
            if (!item_list_sales.get(i).getH_uom_qty().equals("0")) {

                obj = new JSONObject();
                try {

                    obj.put("sld_itm_ID", item_list_sales.get(i).getCld_itm_id());
                    obj.put("sld_HigherUOM", item_list_sales.get(i).getH_uom_id());
                    obj.put("sld_LowerUOM", item_list_sales.get(i).getL_uom_id());
                    obj.put("sld_HigherQty", item_list_sales.get(i).getH_uom_qty());
                    obj.put("sld_LowerQty", item_list_sales.get(i).getL_uom_qty());
                    obj.put("sld_HigherPrice", item_list_sales.get(i).getH_uom_price());
                    obj.put("sld_LowerPrice", item_list_sales.get(i).getL_uom_price());
                    obj.put("sld_LineTotal", item_list_sales.get(i).getLineTotal());
                    obj.put("sld_TotalQty", item_list_sales.get(i).getOdd_TotalQty());
                    obj.put("sld_VatPercent", "0.00");
                    obj.put("sld_Discount", item_list_sales.get(i).getDiscount());
                    obj.put("sld_GrandTotal", item_list_sales.get(i).getLineTotal());
                    obj.put("sld_VatAmount", "0.00");
                    obj.put("prd_SecurityDepositAmount", item_list_sales.get(i).getPrd_SecurityDepositAmount());



                } catch (Exception ex) {
                    StackTraceElement element = ex.getStackTrace()[0];
                    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                    String fullMessage = String.valueOf(ex) + "\n" + location;
                    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
                }
                jsonArray.put(obj);
            }
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }
    private String getcoupondetail() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        ArrayList<SerialLeafArrayList> dataSerialLeaf = new ArrayList<>();
        dataSerialLeaf = BookSalesLeafTempCustomerDetailsTableAdapter.getAllBookDetailsDataWithchecked();
        for (int i = 0; i < dataSerialLeaf.size(); i++) {

                obj = new JSONObject();
                try {

                    obj.put("cpb_ID", dataSerialLeaf.get(i).getCbl_Cpb_ID());
                    obj.put("cpl_ID", dataSerialLeaf.get(i).getCbl_ID());
                } catch (Exception ex) {
                    StackTraceElement element = ex.getStackTrace()[0];
                    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                    String fullMessage = String.valueOf(ex) + "\n" + location;
                    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
                }
                jsonArray.put(obj);

        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }
    private String getItemDetail() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        ArrayList<CustomerCouponDatamodel> dataItemDetail = new ArrayList<>();

        dataItemDetail = ReturnEmptyBottleApprovalTableAdapter.getItemDetails();

        for (int i = 0; i < dataItemDetail.size(); i++) {
            if (!dataItemDetail.get(i).getQty().equals("0")) {

                obj = new JSONObject();
                try {

                    obj.put("itmID", dataItemDetail.get(i).getPrd_ID());
                    obj.put("Qty", dataItemDetail.get(i).getQty());
                    obj.put("prd_SecurityDepositAmount", dataItemDetail.get(i).getPrd_SecurityDepositAmount());
                    obj.put("inv_ID", dataItemDetail.get(i).getCes_Inv_ID());
                } catch (Exception ex) {
                    StackTraceElement element = ex.getStackTrace()[0];
                    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                    String fullMessage = String.valueOf(ex) + "\n" + location;
                    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
                }
                jsonArray.put(obj);
            }
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }
//    public void saveToDB(){
//        for (int i = 0; i < item_list.size(); i++) {
//
//            if (!item_list.get(i).getQty().equals("0")) {
//                ReturnEmptyBottleStockTableAdapter.insertReturnBottleStock(item_list.get(i).getPrd_ID(), item_list.get(i).getPrd_Name(),item_list.get(i).getPrdCode(), item_list.get(i).getQty());
//            }
//        }
//        String header = "RE"+"-"+ DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
//        String createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);
//
//        CustomerCouponDatamodel model = new CustomerCouponDatamodel();
//            model.setRetTransNumber(header);
//            model.setCusId(customer_id);
//            model.setTransactionId(transaction_id);
//            model.setDate(createdDate);
//
//            int pkey = ReturnEmptyBottleHeaderTableAdapter.insertAllHeaderData(model);
//            if (pkey > 0) {
//                ArrayList<CustomerCouponDatamodel> Dmodel = new ArrayList<>();
//                for (int i = 0; i < item_list.size(); i++) {
//                    CustomerCouponDatamodel list = new CustomerCouponDatamodel();
//                    list.setHeaderId(String.valueOf(pkey));
//                    list.setCusId(customer_id);
//                    list.setPrd_ID(item_list.get(i).getPrd_ID());
//                    list.setPrdCode(item_list.get(i).getPrdCode());
//                    list.setPrd_Name(item_list.get(i).getPrd_Name());
//                    list.setQty(item_list.get(i).getQty());
//                    Dmodel.add(list);
//                }
//                ReturnEmptyBottleDetailTableAdapter.insertAllDetailsData(Dmodel);
//
//
//
//            }
//
//    }

    public void saveToDB() {
    try {
        ReturnEmptyBottleApprovalTableAdapter.deleteApprovalTable1();

        ArrayList<CustomerCouponDatamodel> Dmodel = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            CustomerCouponDatamodel list = new CustomerCouponDatamodel();
            list.setCusId(customer_id);
            list.setPrd_ID(item_list.get(i).getPrd_ID());
            list.setPrdCode(item_list.get(i).getPrdCode());
            list.setPrd_Name(item_list.get(i).getPrd_Name());
            list.setQty(item_list.get(i).getQty());
            list.setRbCount(item_list.get(i).getRbCount());
            list.setDepositValue(item_list.get(i).getDepositValue());
            list.setCes_Inv_ID(item_list.get(i).getCes_Inv_ID());
            list.setInv_InvoiceID(item_list.get(i).getInv_InvoiceID());
            Dmodel.add(list);
        }
        ReturnEmptyBottleApprovalTableAdapter.insertAllDetailsData(Dmodel);
    }
    catch (Exception ex) {
        StackTraceElement element = ex.getStackTrace()[0];
        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
        String fullMessage = String.valueOf(ex) + "\n" + location;
        showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
    }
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
    try {
        if (String.valueOf(tag).equals("confirm")) {
            try {
                String cusCurSecurity = CustomerTableAdapter.getCurrentSecurityAmount(customer_id);
                double currentSecurityAmount = Double.parseDouble(cusCurSecurity);
                double total = calculateTotalPrice();

                Double price = CouponMasterTableAdapter.getleafprice(couponid);
                double salestotal = Double.parseDouble(count) * price;
                salestotal = salestotal - total;
                double amountToCollected = currentSecurityAmount - salestotal;
                amountToCollected = Math.abs(amountToCollected);
                String amountToCollectedStr = String.valueOf(amountToCollected);
                String page = "done";
                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                saveToDB();
//                ReturnEmptyBottleStockTableAdapter.deleteCusMapHeader();
                for (int i = 0; i < item_list.size(); i++) {

                    if (!item_list.get(i).getQty().equals("0")) {
                        // ReturnEmptyBottleStockTableAdapter.deleteCusMapHeader();
                        ReturnEmptyBottleStockTableAdapter.insertReturnBottleStock(item_list.get(i).getPrd_ID(), item_list.get(i).getPrd_Name(), item_list.get(i).getPrdCode(), item_list.get(i).getQty(), item_list.get(i).getRbCount());
                        int rbQty = Integer.parseInt(item_list.get(i).getRbCount());
                        int rtnQty = Integer.parseInt(item_list.get(i).getQty());
                        int netQty = rbQty - rtnQty;
                        RBCouponCountTableAdapter.update_Total_qty(item_list.get(i).getPrd_ID(), customer_id, String.valueOf(netQty));

                    }
                }
                if (cusData.getEnable_cash_deposit().equals("Y")) {

                    Intent intent = new Intent(this, SecurityDepositActivity.class);
                    intent.putExtra("currentSecurity", cusCurSecurity);
                    intent.putExtra("amountToCollected", amountToCollectedStr);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("page", page);
                    intent.putExtra("couponid", couponid);
                    intent.putExtra("Qty", Qty);
                    intent.putExtra("couponName", couponName);
                    intent.putExtra("count", count);
                    intent.putExtra("couponImage", couponImage);
                    // intent.putExtra("retEmpBtlVal", retEmpBtlVal);
                    intent.putExtra("retEmpBtlVal", String.valueOf(retEmpBtlVal));
                    startActivity(intent);
                    finish();

                } else {
                    getInsertion();

                }
            } catch (Exception e) {
                showAlertDialog(getResources().getString(R.string.alert)
                        , String.valueOf(e), getResources().getString(R.string.ok)
                        , "", "", "");
                e.printStackTrace();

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
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
    try {
        if (String.valueOf(tag).equals(GetInsSalesInvoiceTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetInsSalesInvoiceJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    try {
                        if (res[0][1].contains("Success")) {

                            ArrayList<SerialArrayList> dataSerial = new ArrayList<>();
                            ArrayList<SerialLeafArrayList> dataSerialLeaf = new ArrayList<>();

                            dataSerialLeaf = BookSalesLeafTempCustomerDetailsTableAdapter.getAllBookDetailsDataWithchecked();
                            dataSerial = BookSalesTempCustomerDetailsTableAdapter.getAllBookDetailsDatawithchecked();
//                            BookSalesLeafCustomerDetailsTableAdapter.insertAllSerialLeaf(dataSerialLeaf);


                            BookLeafCustomerDetailsTableAdapter.deletedata(dataSerialLeaf);
                            //BookCustomerDetailsTableAdapter.deletedata(dataSerial);
                            BookCustomerDetailsTableAdapter.deletedataNew();


//                            BookSalesTempCustomerDetailsTableAdapter.deleteStockItemsData();
//                            BookSalesLeafTempCustomerDetailsTableAdapter.deleteStockItemsData();


                            int pKey = 0;
                            int OrderID = 0;
                            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
                            chmodel.setTransactionID(transaction_id);
                            chmodel.setCusId(customer_id);
                            chmodel.setUsrId(LoginSharedPref.getUsrId());
                            Double invamt1 = 0.0;
                            String salnumber = "";

                            item_header_list = SalesTransactionHeaderTableAdapter.getAllSalesHeaderData(transaction_id);
                            for (int i = 0; i < item_header_list.size(); i++) {

                                chmodel.setSaleNumber(item_header_list.get(i).getSaleNumber());
                                salnumber = item_header_list.get(i).getSaleNumber();
                                chmodel.setTotalSalesAmt(item_header_list.get(i).getTotalSalesAmt());
                                chmodel.setPayment_type(item_header_list.get(i).getPayment_type());
                                chmodel.setTotalSalesVatAmt(item_header_list.get(i).getTotalSalesVatAmt());
                                chmodel.setTotalPaidAmt(item_header_list.get(i).getSubTotal());
                                chmodel.setTotalInvoiceAmt(item_header_list.get(i).getSubTotal());
                                invamt1 = item_header_list.get(i).getTotalInvoiceAmt();
                                chmodel.setVat(0.00);
                                chmodel.setSubTotal(item_header_list.get(i).getSubTotal());
                                chmodel.setSubTotalWithoutDisc(item_header_list.get(i).getSubTotal());
                            }

                            pKey = InvoiceHeaderCouponTableAdapter.insertInvoiceHeader(chmodel);
                            RouteTableAdapter.UpdateInvSequence();
                            DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                            String date = df.format(Calendar.getInstance().getTime());
                            logFile.generateHeadLineLog("Invoice sequence number updation creation    Time: " + date);
                            logFile.generateValueLog("inv seq updated");
                            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                            Double TotDiscount = 0.0;
                            if (pKey > 0) {
                                ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                                long headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(transaction_id);
                                item_list_sales.clear();
                                item_list_sales = SalesTransactionDetailTableAdapter.getAllSalesDetails(String.valueOf(headerkey));
                                for (int i = 0; i < item_list_sales.size(); i++) {
                                    //     SalesDetailDataModel model = new SalesDetailDataModel ();
                                    SalesDetailDataModel list = new SalesDetailDataModel();
                                    list.setCld_clr_id(String.valueOf(pKey));
                                    list.setCld_itm_id(item_list_sales.get(i).getCld_itm_id());
                                    list.setCasePrice(item_list_sales.get(i).getH_uom_price());
                                    list.setTransactionType(item_list_sales.get(i).getTransactionType());
                                    list.setPiecePrice(item_list_sales.get(i).getL_uom_price());
                                    list.setCaseQty(item_list_sales.get(i).getH_uom_qty());
                                    list.setPieceQty(item_list_sales.get(i).getL_uom_qty());
                                    list.setSelectedHigherUom(item_list_sales.get(i).getH_uom_id());
                                    list.setSelectedLowerUom(item_list_sales.get(i).getL_uom_id());
                                    list.setHigherUpc(item_list_sales.get(i).getH_uom_upc());
                                    list.setLowerUpc(item_list_sales.get(i).getL_uom_upc());
                                    list.setLineTotal(item_list_sales.get(i).getLineTotal());
                                    list.setOdd_TotalQty(item_list_sales.get(i).getOdd_TotalQty());
                                    list.setVatPercent(item_list_sales.get(i).getVatPercent());
                                    list.setDiscount(item_list_sales.get(i).getDiscount());
                                    model.add(list);
                                }
                                InvoiceDetailCouponTableAdapter.insertAllSalesDetails(model);
                                BookSalesLeafCustomerDetailsTableAdapter.insertAllSerialLeaf(dataSerialLeaf, String.valueOf(pKey));
                                BookSalesCustomerDetailsTableAdapter.insertAllSerial(dataSerial, String.valueOf(pKey));


                                BookSalesTempCustomerDetailsTableAdapter.deleteStockItemsData();
                                BookSalesLeafTempCustomerDetailsTableAdapter.deleteStockItemsData();

                                long headerkey1 = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(transaction_id);
                                item_list_sales.clear();
                                item_list_sales = SalesTransactionDetailTableAdapter.getAllSalesDetails(String.valueOf(headerkey1));
                                for (int i = 0; i < item_list_sales.size(); i++) {
                                    if (!item_list_sales.get(i).getH_uom_qty().equals("0")) {
                                        StockTableAdapter.updateStockQty(Integer.parseInt(item_list_sales.get(i).getCld_itm_id()), Integer.parseInt(item_list_sales.get(i).getOdd_TotalQty()));
                                    }
                                }
//                                ReturnEmptyBottleStockTableAdapter.deleteCusMapHeader();
                                //InvoiceHeaderTableAdapter.updateTotDsicount(pKey, TotDiscount);
                                for (int i = 0; i < item_list.size(); i++) {

                                    if (!item_list.get(i).getQty().equals("0")) {
                                        ReturnEmptyBottleStockTableAdapter.insertReturnBottleStock(item_list.get(i).getPrd_ID(), item_list.get(i).getPrd_Name(), item_list.get(i).getPrdCode(), item_list.get(i).getQty(), item_list.get(i).getRbCount());
                                        int rbQty = Integer.parseInt(item_list.get(i).getRbCount());
                                        int rtnQty = Integer.parseInt(item_list.get(i).getQty());
                                        int netQty = rbQty - rtnQty;
                                        RBCouponCountTableAdapter.update_Total_qty(item_list.get(i).getPrd_ID(), customer_id, String.valueOf(netQty));
                                    }
                                }

                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }

                                Toast.makeText(this, getResources().getString(R.string.Coupon_Sales_has_been_done_successfully), Toast.LENGTH_SHORT).show();
                                finish();

                            }
                        } else {
                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                        }
                    } catch (Exception e) {
                        showAlertDialog(getResources().getString(R.string.alert)
                                , String.valueOf(e), getResources().getString(R.string.ok)
                                , "", "", "");
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetInsSalesInvoicePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                if (progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
        } else if (tag == PostEmptyBottleRequestApprovalTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                //masterdatanotification( String.valueOf(supplementary));
                progressBar.dismiss();

            } else {
                int smallestRtnCount = customerCouponSalesAdapter.getSmallerCount();
                progressBar.dismiss();
                try {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.PostEmptyBottleRequestApprovalJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            saveToDB();
                            for (int i = 0; i < item_list.size(); i++) {
                                retEmpBtlVal += Double.parseDouble(item_list.get(i).getLineTotal());
                            }

                            Intent intent = new Intent(ReturnEmptyBottlesSalesActivity.this, ReturnEmptyBottleApprovalActivity.class);
                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("transaction_id", transaction_id);
                            intent.putExtra("rtnCount", String.valueOf(smallestRtnCount));
                            intent.putExtra("returnId", res[0][3]);
                            intent.putExtra("retEmpBtlVal", String.valueOf(retEmpBtlVal));

                            startActivity(intent);
                            finish();
                        } else {
                            showAlertDialog(res[0][1], res[0][2],
                                    getResources().getString(R.string.ok)
                                    , "", "", "");
                        }

                    } else {

                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.PostEmptyBottleApprovalPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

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
    try {
        switch (String.valueOf(tag)) {
            case GetInsSalesInvoiceTag:
                showAlertDialog(getResources().getString(R.string.alert),errorMessage, getResources().getString(R.string.ok), "", "", "");
                if (progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.GetInsSalesInvoicePHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                break;

            case PostEmptyBottleRequestApprovalTag:
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", "");
                if (progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.PostEmptyBottleApprovalPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                break;

        }
    }
    catch (Exception ex) {
        StackTraceElement element = ex.getStackTrace()[0];
        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
        String fullMessage = String.valueOf(ex) + "\n" + location;
        showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
    }
    }
}