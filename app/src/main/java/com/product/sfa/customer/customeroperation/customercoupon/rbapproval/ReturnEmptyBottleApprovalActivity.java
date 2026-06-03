package com.product.sfa.customer.customeroperation.customercoupon.rbapproval;

import android.content.Intent;
import android.os.Bundle;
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
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.customer.customeroperation.customercoupon.SecurityDepositActivity;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.ReturnEmptyBottleApprovalTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesLeafTempCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesTempCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponItemMappingTableAdapter;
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
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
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
import static com.product.sfa.utils.volley.Constants.GetEmptyBottleApprovalItemStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetEmptyBottleApprovalItemStatusTag;
import static com.product.sfa.utils.volley.Constants.GetEmptyBottleApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetEmptyBottleApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.GetInsSalesInvoiceTag;

public class ReturnEmptyBottleApprovalActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    ImageView ivBack;
    RelativeLayout rlTitle, rlBack,rl_refresh;
    TextView tvCouponName, tvActivityTitle, tvCouponCount, tvNoData, tvCollectedQty,tvRetNumber,tv_status;
    View albView;
    Button btnProceed;
    String customer_id, transaction_id,rtnCount,returnId,retEmpBtlVal;
    private ArrayList<CustomerCouponDatamodel> item_list = new ArrayList<>();
    private ArrayList<CustomerCouponDatamodel> couponitem_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> item_list_sales = new ArrayList<>();
    private ReturnEmptyBottleApprovalAdapter customerCouponSalesAdapter;
    private RecyclerView rvItems;
    private String couponName, count;
    Animation fadeInAnimation;
    public ProgressBar progressBar;
    private LogFile logFile;
    private ArrayList<SalesHeaderDataModel> item_header_list = new ArrayList<>();
    CustomerDataModel cusData;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            ReturnEmptyBottleTemTableAdapter.init(this);
            ReturnEmptyBottleStockTableAdapter.init(this);
            ReturnEmptyBottleHeaderTableAdapter.init(this);
            ReturnEmptyBottleDetailTableAdapter.init(this);
            BookCustomerDetailsTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            RouteTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            BookSalesTempCustomerDetailsTableAdapter.init(this);
            BookSalesCustomerDetailsTableAdapter.init(this);
            BookSalesLeafTempCustomerDetailsTableAdapter.init(this);
            BookSalesLeafCustomerDetailsTableAdapter.init(this);
            BookCustomerDetailsTableAdapter.init(this);
            BookLeafCustomerDetailsTableAdapter.init(this);
            InvoiceHeaderCouponTableAdapter.init(this);
            InvoiceDetailCouponTableAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            InvoiceDetailTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            ReturnEmptyBottleApprovalTableAdapter.init(this);
            RBCouponCountTableAdapter.init(this);
            CouponSecurityHeaderTableAdapter.init(this);
            StockTableAdapter.init(this);
            CouponItemMappingTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            setContentView(R.layout.activity_return_empty_bottle_approval);
            getIntentValue();
            cast();
            initValuesToViews();
            initCouponSalesRecyclerView();
            GetReturnItemDetails();
            listener();
            int smallestCount = Integer.parseInt(CouponSecurityHeaderTableAdapter.getTotCurrRBStockCount(customer_id));
            tvCouponCount.setText(String.valueOf(smallestCount));
            btnProceed.setVisibility(View.GONE);
            if (logFile == null)
                logFile = new LogFile(com.product.sfa.customer.customeroperation.customercoupon.rbapproval.ReturnEmptyBottleApprovalActivity.this);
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
//        GetReturnItemDetails();
    }

    private void getIntentValue() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            rtnCount = getIntent().getStringExtra("rtnCount");
            returnId = getIntent().getStringExtra("returnId");
            retEmpBtlVal = getIntent().getStringExtra("retEmpBtlVal");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent)
            );
        }
    }
    private void GetReturnItemDetails() {
        try {
            item_list.clear();
            couponitem_list.clear();
            couponitem_list.addAll(ReturnEmptyBottleApprovalTableAdapter.getItemDetails());
            for (int i = 0; i < couponitem_list.size(); i++) {
                CustomerCouponDatamodel model = new CustomerCouponDatamodel();
                model.setPrd_Name(couponitem_list.get(i).getPrd_Name());
                model.setQty(couponitem_list.get(i).getQty());
                model.setPrd_ID(couponitem_list.get(i).getPrd_ID());
                model.setPrdCode(couponitem_list.get(i).getPrdCode());
                model.setRbCount(couponitem_list.get(i).getRbCount());
                model.setApprovalReasonId(couponitem_list.get(i).getApprovalReasonId());
                model.setApprovalStatus(couponitem_list.get(i).getApprovalStatus());
                item_list.add(model);
            }
            customerCouponSalesAdapter.notifyDataSetChanged();
            updatePicQty();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    public void updatePicQty() {
        try {
            int total = 0;
            for (int i = 0; i < item_list.size(); i++) {
                total = total + Integer.parseInt(item_list.get(i).getQty());

            }
            tvCollectedQty.setText(String.valueOf(total));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    public Boolean isData() {
        for (int i = 0; i < item_list.size(); i++) {
            if (!(item_list.get(i).getQty().equals("0"))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void onBackPressed() {
        try {
            ReturnEmptyBottleApprovalTableAdapter.deleteApprovalTable();
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_cancel_this_approval), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                ReturnEmptyBottleApprovalTableAdapter.deleteApprovalTable();

                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_cancel_this_approval), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
            });

            rl_refresh.setOnClickListener(view -> {
                getApprovalStatus();
            });

            btnProceed.setOnClickListener(view -> {
                if (!isData()) {
                    //showAlertDialog("Alert", "There is no return quantity", getResources().getString(R.string.ok), "", "","");
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.you_can_not_continue_with_cancelled_approval), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");

                } else {
//                condition
                    showAlertDialog("", getResources().getString(R.string.do_u_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "confirm", null);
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

    private void initCouponSalesRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items_loadin_details);
            setCustomerLayoutManager();
            customerCouponSalesAdapter = new ReturnEmptyBottleApprovalAdapter(this, item_list);
            rvItems.setAdapter(customerCouponSalesAdapter);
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

    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.Return_Empty_Bottles);
//        tvCouponCount.setText(rtnCount);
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
            tvRetNumber = findViewById(R.id.tv_header_request_details);
            rl_refresh = findViewById(R.id.rl_refresh);
            tv_status = findViewById(R.id.tv_pending_approval);
            btnProceed = findViewById(R.id.btn_confirm_loadin_details);
            tvCollectedQty = findViewById(R.id.coll_qty);
            rlTitle = albView.findViewById(R.id.rl_title);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
            progressBar = new ProgressBar(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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

    private void getApprovalStatus() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
//            if (!progressBar.isShowing()) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//            }
            progressBar.setCancelable(false);
            if (!progressBar.isShowing()) {
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(getApplicationContext())
                    .setUrl(URLNEW + GetEmptyBottleApprovalStatusPHP)
                    .setTag(GetEmptyBottleApprovalStatusTag)
                    .setKeys(Constants.GetEmptyBottleApprovalStatusKeys)
                    .setValues(new String[]{customer_id,LoginSharedPref.getRouteId(),returnId})
                    .setListener(this)
                    .setLogfile(true)
                    //.setSupplementary(i)
                    .start();
        } else {
            //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
            //        getResources().getString(R.string.ok), "", Constants.UserListTag);
        }
    }

    private void getApprovalItemLevelStatus() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
//            if (!progressBar.isShowing()) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//            }
            progressBar.setCancelable(false);
            if (!progressBar.isShowing()) {
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(getApplicationContext())
                    .setUrl(URLNEW + GetEmptyBottleApprovalItemStatusPHP)
                    .setTag(GetEmptyBottleApprovalItemStatusTag)
                    .setKeys(Constants.GetEmptyBottleApprovalItemStatusKeys)
                    .setValues(new String[]{customer_id,LoginSharedPref.getRouteId(),returnId})
                    .setListener(this)
                    .setLogfile(true)
                    //.setSupplementary(i)
                    .start();
        } else {
            //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
            //        getResources().getString(R.string.ok), "", Constants.UserListTag);
        }
    }

    private void getInsertion() {
        try {
            String cseId = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            item_header_list = SalesTransactionHeaderTableAdapter.getAllSalesHeaderData(transaction_id);
            String salnumber = "", createdatetime = "";
            Double subtotal = 0.00;
            for (int i = 0; i < item_header_list.size(); i++) {


                salnumber = item_header_list.get(i).getSaleNumber();
                subtotal = item_header_list.get(i).getTotalSalesAmt();
                createdatetime = item_header_list.get(i).getCreatedDateTime();

            }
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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



                } catch (JSONException e) {
                    e.printStackTrace();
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
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);

        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }
    private String getItemDetail() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < item_list.size(); i++) {
            if (!item_list.get(i).getQty().equals("0")) {

                obj = new JSONObject();
                try {

                    obj.put("itmID", item_list.get(i).getPrd_ID());
                    obj.put("Qty", item_list.get(i).getQty());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

//    public double calculateTotalPrice() {
//        int totalQty = 0;
//        double totalPrice = 0.0;
//
//        for (int i = 0; i < item_list.size(); i++) {
//            int qty = Integer.parseInt(item_list.get(i).getQty());
//            totalQty += qty;
//
//            double price = Double.parseDouble(RouteItemsSelUOMTableAdapter.getItemCasePrice(customer_id, item_list.get(i).getPrd_ID()));
//
//            totalPrice += price * qty;
//        }
//
//        return totalPrice;
//    }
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

    return totalPrice;
}


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("back")) {
                finish();
            } else if (String.valueOf(tag).equals("confirm")) {
                String cusCurSecurity = CustomerTableAdapter.getCurrentSecurityAmount(customer_id);
                double currentSecurityAmount = Double.parseDouble(cusCurSecurity);
                double total = calculateTotalPrice();
                double amountToCollected = currentSecurityAmount - total;
                amountToCollected = Math.abs(amountToCollected);
                String amountToCollectedStr = String.valueOf(amountToCollected);
                String page = "approval";
                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                if (cusData.getEnable_cash_deposit().equals("Y")) {
                    Intent intent = new Intent(this, SecurityDepositActivity.class);
                    intent.putExtra("currentSecurity", cusCurSecurity);
                    intent.putExtra("amountToCollected", amountToCollectedStr);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("retEmpBtlVal", retEmpBtlVal);
                    intent.putExtra("page", page);
                    startActivity(intent);
                    finish();

                } else {
                    getInsertion();
                }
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
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == GetEmptyBottleApprovalStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetEmptyBottleApprovalStatusJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][0].equals("Action Taken")) {
                                btnProceed.setVisibility(View.INVISIBLE);
                                tv_status.setText(getResources().getString(R.string.Action_Taken));

                                getApprovalItemLevelStatus();
                                rl_refresh.setVisibility(View.GONE);
                            } else {
                                tv_status.setText(getResources().getString(R.string.pending));
                                btnProceed.setVisibility(View.INVISIBLE);

                            }
                        }
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetEmptyBottleApprovalStatusPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            } else if (tag == GetEmptyBottleApprovalItemStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    progressBar.dismiss();
                    GetReturnItemDetails();
                } else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetEmptyBottleApprovalItemStatusJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {

                            ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
                            for (int i = 0; i < res.length; i++) {
                                ApprovalStatusList model = new ApprovalStatusList();
                                model.setStatus(res[i][0]);
                                model.setItemId(res[i][1]);
                                model.setReasonId(res[i][2]);
                                if (res[i][0].equals("Rejected")) {
                                    ReturnEmptyBottleApprovalTableAdapter.update_Total_qty(res[i][1], res[i][0], res[i][2], "0");
                                } else {
                                    ReturnEmptyBottleApprovalTableAdapter.updateQtyWithReason(res[i][1], res[i][0], res[i][2]);
                                }
                                approvalList.add(model);
                            }
                            progressBar.dismiss();
                            GetReturnItemDetails();
                            btnProceed.setText(getString(R.string.Proceed));
                            btnProceed.setVisibility(View.VISIBLE);

                        } else {
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetEmptyBottleApprovalItemStatusPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
//                GetReturnItemDetails();

                }
            } else if (String.valueOf(tag).equals(GetInsSalesInvoiceTag)) {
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
                                    ReturnEmptyBottleApprovalTableAdapter.deleteApprovalTable();
                                    finish();

                                }
                            } else {
                                showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                            }
                        } catch (Exception e) {
                            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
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
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if(tag == GetEmptyBottleApprovalStatusTag) {
            if (progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetEmptyBottleApprovalStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }else if(tag == GetEmptyBottleApprovalItemStatusTag){
            if (progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetEmptyBottleApprovalItemStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        else if(tag == GetInsSalesInvoiceTag){
            showAlertDialog(getResources().getString(R.string.alert),  errorMessage, getResources().getString(R.string.ok), "", "", "");
            if (progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetInsSalesInvoicePHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
    }
}