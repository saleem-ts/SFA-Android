package com.product.sfa.customer.customeroperation.customercoupon;

//import androidx.annotation.NonNull;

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

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.inventory.loadin.loadindetails.LoadInHomeIntentParcelable;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BookCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesLeafTempCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesTempCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerSalesQtyTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporarySalesRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.volley.Constants.GetCouponSecurityDetailsKeys;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityDetailsPHP;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityDetailsTag;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderTag;

public class CustomerCouponSalesActivity extends AppCompact implements CouponListener,CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {
    ImageView ivBack;
    RelativeLayout rlTitle, rlBack;
    TextView tvCouponLeafCount,tvRedeemedQty,tvCouponName, tvActivityTitle, tvCouponCount, tvNoData,tvTotalAmt;
    View albView;
    Button btnDone;
    private LogFile logFile;
    LoadInHomeIntentParcelable loadInHomeIntentParcelable;
    private ArrayList<CustomerCouponDatamodel> item_list = new ArrayList<>();
    private ArrayList<CustomerCouponDatamodel> item_couponlist = new ArrayList<>();
    private CustomerCouponSalesAdapter customerCouponSalesAdapter;
    private RecyclerView rvItems;
    CustomerDataModel cusData;
    private String couponName,transaction_id, count,couponid,index,customer_id,Qty,couponImage,LeafQty,payment_type;
    Animation fadeInAnimation;
    public ProgressBar progressBar;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            BookCustomerDetailsTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            BookSalesLeafTempCustomerDetailsTableAdapter.init(this);
            BookSalesTempCustomerDetailsTableAdapter.init(this);
            CouponMasterTableAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            TemporarySalesRequestTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            CustomerSalesQtyTempTableAdapter.init(this);
            CouponSecurityHeaderTableAdapter.init(this);
            CouponSecurityDetailTableAdapter.init(this);
            BookLeafCustomerDetailsTableAdapter.init(this);
            // CustomerSalesQtyTempTableAdapter.deleteStockItemsData();
            setContentView(R.layout.activity_customer_coupon_sales);
            getIntentValues();
            cast();
            payment_type = "HC";
            initValuesToViews();
            initCouponSalesRecyclerView();
            listener();
            setItemDataofCoupon();
            if (logFile == null)
                logFile = new LogFile(CustomerCouponSalesActivity.this);
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
            ArrayList<CustomerCouponDatamodel> coupon_listtable = new ArrayList<>();
            coupon_listtable.addAll(BookLeafCustomerDetailsTableAdapter.getCouponBookDetailsBycust(couponid, customer_id));
            tvCouponLeafCount.setText(String.valueOf(coupon_listtable.size()));
            BookLeafCustomerDetailsTableAdapter.resetAllLeafChecked();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

//        int leafcount=CouponMasterTableAdapter.getleafcount(couponid);
//        tvCouponLeafCount.setText(String.valueOf(leafcount));

      //  tb_Coupon_Master

      //          leaf_count
    }
    @Override
    protected void onResume() {
        super.onResume();
        try {
            setInitHeaderData();
            setInitDetailData();
            setItemDataofCoupon();
            payment_type = "HC";
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("couponid")) {
            couponid = getIntent().getStringExtra("couponid");
            index = getIntent().getStringExtra("Index");
            couponName = getIntent().getStringExtra("couponName");
            couponImage = getIntent().getStringExtra("couponImage");
            Qty = getIntent().getStringExtra("Qty");
            LeafQty = getIntent().getStringExtra("LeafQty");
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");

        } else {
            throw new RuntimeException("No Coupon has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        couponid = savedInstanceState.getString("CpmID");
        index = savedInstanceState.getString("Index");
        couponName = savedInstanceState.getString("CpmName");
        couponImage = savedInstanceState.getString("CpmImg");
        Qty = getIntent().getStringExtra("Qty");
        LeafQty = getIntent().getStringExtra("LeafQty");
        customer_id = getIntent().getStringExtra("customer_id");
        transaction_id = getIntent().getStringExtra("transaction_id");
        payment_type = getIntent().getStringExtra("payment_type");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("CpmID", couponid);
        outState.putString("Index", index);
        outState.putString("CpmName", couponName);
        outState.putString("CpmImg", couponImage);
        outState.putString("Qty", Qty);
        outState.putString("LeafQty", LeafQty);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("payment_type", payment_type);

    }


    private void setItemDataofCoupon() {
        try {
            item_list.clear();
            String coupon_leaf_price = CouponMasterTableAdapter.getleafPrice(couponid);
            item_couponlist = BookCustomerDetailsTableAdapter.getAllVanStockCouponItemDetailsBycust(couponid, customer_id, payment_type);
            for (int i = 0; i < item_couponlist.size(); i++) {
                CustomerCouponDatamodel list = new CustomerCouponDatamodel();
                list.setVanStock(item_couponlist.get(i).getVanStock());
                list.setQty(item_couponlist.get(i).getQty());
                list.setEnteredqty(item_couponlist.get(i).getEnteredqty());
          /*  list.setPrice(RouteItemsSelUOMTableAdapter.getPiecePrice(item_couponlist.get(i).getPrd_ID()));
            list.setUomID(RouteItemsSelUOMTableAdapter.getPieceuomid(item_couponlist.get(i).getPrd_ID())); Cmnted By Arya  */
                if (languageManager.getLang().equals("en")) {
                    list.setPrd_Name(item_couponlist.get(i).getPrd_Name());
                    list.setCpm_Name(item_couponlist.get(i).getCpm_Name());

                } else {
                    list.setPrd_Name(item_couponlist.get(i).getPrd_NameArabic());
                    list.setCpm_Name(item_couponlist.get(i).getCpm_ArName());

                }
                list.setPrdCode(item_couponlist.get(i).getPrdCode());
                list.setPrd_ID(item_couponlist.get(i).getPrd_ID());
                list.setCpm_ID(item_couponlist.get(i).getCpm_ID());
                // list.setPrice(item_couponlist.get(i).getPrice());
                list.setPrice(coupon_leaf_price);

                list.setUomID(item_couponlist.get(i).getUomID());
                list.setIndex(String.valueOf(i));

                item_list.add(list);
            }
            int tot = 0;
            double amt = 0.00;
            for (int i = 0; i < item_list.size(); i++) {
                tot = tot + Integer.parseInt(item_list.get(i).getEnteredqty());
                amt = amt + (Double.parseDouble(item_list.get(i).getPrice()) *
                        Double.parseDouble(item_list.get(i).getEnteredqty()));
            }
            tvRedeemedQty.setText(String.valueOf(tot));
            customerCouponSalesAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void setInitHeaderData() {
//        String[] name = {"OF3CVP"};
//        String[] id = {"1"};
//        String[] desc = {"Romana Water - 5 Gallon"};
//        String[] vanstock = {"190"};
//        String[] count = {"6"};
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
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetCouponSecurityHeaderPHP)
                    .setTag(GetCouponSecurityHeaderTag)
                    .setListener(this)
                    .setKeys(GetCouponSecurityHeaderKeys)
                    .setValues(new String[]{
                            "0"
                    })
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
    private void setInitDetailData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetCouponSecurityDetailsPHP)
                    .setTag(GetCouponSecurityDetailsTag)
                    .setListener(this)
                    .setKeys(GetCouponSecurityDetailsKeys)
                    .setValues(new String[]{
                            "0"
                    })
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
    @Override
    public void onBackPressed() {
        Intent intent = new Intent(CustomerCouponSalesActivity.this, com.product.sfa.customer.customeroperation.customercoupon.CustomerActiveCouponActivity.class);
        intent.putExtra("customer_id", customer_id);
        intent.putExtra("transaction_id", transaction_id);
        intent.putExtra("payment_type", payment_type);
        startActivity(intent);
        finish();

    }



    private void saveData() {
        try {
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            long pKey1 = 0;
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
            chmodel.setTransactionID(transaction_id);
            chmodel.setCusId(customer_id);
            chmodel.setUsrId(LoginSharedPref.getUsrId());
            chmodel.setOrd_ID("0");
            // chmodel.setPayment_type("COUPON");
            chmodel.setPayment_type(payment_type);
            Log.d("setPayment_type", payment_type);
            chmodel.setRetType("");
            chmodel.setScheduledRequestNumber("0");
            chmodel.setSubTotal(Double.parseDouble(tvTotalAmt.getText().toString()));
            chmodel.setDelNoteInvoiceType("INV");

            Double subtotal = Double.parseDouble(tvTotalAmt.getText().toString().trim());
            Double vat = Double.parseDouble("0.00");
            Double tot = subtotal + vat;

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                chmodel.setMode(Variables.ONLINE);
            } else {
                chmodel.setMode(Variables.OFFLINE);
            }
//        if (Integer.parseInt(pKey) > 0) {
//            SalesTransactionDetailTableAdapter.deleteCollectionForSL(Integer.parseInt(pKey));
//        }
            SalesTransactionDetailTableAdapter.deletetrxndetail();
            pKey1 = SalesTransactionHeaderTableAdapter.insertNewSalesHeader(chmodel);


            long headerkey = 0;
            headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(String.valueOf(pKey1));
//            SalesTransactionHeaderTableAdapter.updateSalesAmount(headerkey, Double.parseDouble(stvSubTotal.trim()));
//
//            SalesTransactionHeaderTableAdapter.updateSalesVatAmount(headerkey, vat);

            if (headerkey > 0) {
                ArrayList<SalesDetailDataModel> model = new ArrayList<>();
//
                Double grandtotalline = 0.0;
                Double grandvatline = 0.0;

                for (int i = 0; i < item_list.size(); i++) {
                    if (!((item_list.get(i).getEnteredqty().equals("0")))) {
                        SalesDetailDataModel list = new SalesDetailDataModel();
                        list.setCld_clr_id(String.valueOf(headerkey));
                        list.setCld_itm_id(item_list.get(i).getPrd_ID());
                        list.setTransactionType("COUPON");//
                        list.setH_uom_price(item_list.get(i).getPrice());
                        list.setL_uom_price("0.00");
                        list.setH_uom_qty(item_list.get(i).getEnteredqty());
                        list.setL_uom_qty("0");
                        list.setH_uom_id(item_list.get(i).getUomID());
                        list.setL_uom_id("0");
                        list.setH_uom_upc("1");
                        list.setL_uom_upc("0");
                        list.setElgretcaseQty("0");
                        list.setElgretpieceQty("0");
                        Double totalline = (Double.parseDouble(item_list.get(i).getEnteredqty()) * Double.parseDouble(item_list.get(i).getPrice()));


                        grandtotalline = grandtotalline + totalline;
                        //list.setLineTotal(sales_details.get(i).getLineTotal());
                        list.setLineTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalline));
                        list.setOdd_TotalQty(item_list.get(i).getEnteredqty());

                        list.setVatPercent("0.00");

                        double vatline = 0.00;
                        grandvatline = grandvatline + vatline;

                        //list.setVatPercent(sales_details.get(i).getVatPercent());
                        //list.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id, sales_details.get(i).getCld_itm_id()));
//                            Log.d("lineTotal", sales_details.get(i).getLineTotal());
                        list.setUpc("1");
                        list.setIsPriceChange("0");
                        list.setRet_Invoice_No("0");
                        list.setHigherSpclPriceId("0");
                        list.setLowerSpclPriceId("0");
                        model.add(list);
                    }
                }

//
                SalesTransactionDetailTableAdapter.insertAllSalesDetails(model);


                SalesTransactionHeaderTableAdapter.updateSalesAmount(headerkey, grandtotalline);

                SalesTransactionHeaderTableAdapter.updateSalesVatAmount(headerkey, grandvatline);

                BookSalesLeafTempCustomerDetailsTableAdapter.deleteStockItemsData();
                BookSalesTempCustomerDetailsTableAdapter.deleteStockItemsData();
                Intent intent = new Intent(CustomerCouponSalesActivity.this, CustomerLeafActivity.class);
                intent.putExtra("couponid", couponid);
                intent.putExtra("count", tvRedeemedQty.getText().toString());
                intent.putExtra("couponName", couponName);
                intent.putExtra("couponImage", couponImage);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("Qty", Qty);

                startActivity(intent);
                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                Intent intent = new Intent(CustomerCouponSalesActivity.this, CustomerActiveCouponActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);
                finish();
            });

            btnDone.setOnClickListener(view -> {
                if (Integer.parseInt(tvRedeemedQty.getText().toString()) > 0) {


                    saveData();

                } else {
                    showAlertDialog(this.getResources().getString(R.string.alert), getResources().getString(R.string.Please_enter_atleast_one_coupon_qty), this.getResources().getString(R.string.ok), "", "", "");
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

    private void initCouponSalesRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items_loadin_details);
            setCustomerLayoutManager();
            customerCouponSalesAdapter = new CustomerCouponSalesAdapter(this, item_list);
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
        tvActivityTitle.setText(R.string.sales_coupon);

            tvCouponName.setText(couponName);
            tvCouponCount.setText(Qty);

    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            progressBar = new ProgressBar(this);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvCouponName = findViewById(R.id.tv_coupon_name);
            tvCouponCount = findViewById(R.id.tv_coupon_count);
            tvCouponLeafCount = findViewById(R.id.tv_coupon_leaf_count);

            tvNoData = findViewById(R.id.tv_nodata_loadin_details);
            btnDone = findViewById(R.id.btn_confirm_loadin_details);
            tvRedeemedQty = findViewById(R.id.coll_qty);
            tvTotalAmt = findViewById(R.id.tvTotal);

            rlTitle = albView.findViewById(R.id.rl_title);
            languageManager = new LanguageManager(this);

            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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

    @Override
    public void PlusPressed(int pos) {
        try {
            ArrayList<SalesDetailDataModel> model = new ArrayList<>();
            SalesDetailDataModel list = new SalesDetailDataModel();

            list.setCld_itm_id(item_list.get(pos).getPrd_ID());
            list.setSelectedHigherUom(item_list.get(pos).getEnteredqty());

            model.add(list);
            CustomerSalesQtyTempTableAdapter.insertAllBookDetails(model);

            int tot = 0;
            double amt = 0.00;
            for (int i = 0; i < item_list.size(); i++) {
                tot = tot + Integer.parseInt(item_list.get(i).getEnteredqty());
                amt = amt + (Double.parseDouble(item_list.get(i).getPrice()) *
                        Double.parseDouble(item_list.get(i).getEnteredqty()));
            }
            tvRedeemedQty.setText(String.valueOf(tot));
            String stvTotal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", amt) + " ");

            tvTotalAmt.setText(String.valueOf(stvTotal));
            if (tot > (Integer.parseInt(tvCouponCount.getText().toString()) * Integer.parseInt(tvCouponLeafCount.getText().toString()))) {
                showAlertDialog(this.getResources().getString(R.string.alert), getResources().getString(R.string.couponqty_greater_than_available_coupon_stock),
                        this.getResources().getString(R.string.ok), "", "", "");
                btnDone.setVisibility(View.INVISIBLE);
            } else {
                btnDone.setVisibility(View.VISIBLE);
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
    public void click(String itemid, String position, String itemname, String qty, String cusid, String transactionid,String Img,String Leafqty) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case GetCouponSecurityHeaderTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        CouponSecurityHeaderTableAdapter.deleteCustomerData();

                    } else {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
                            CouponSecurityHeaderTableAdapter.insertData(String.valueOf(resultArray));
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
                break;
                case GetCouponSecurityDetailsTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        CouponSecurityDetailTableAdapter.deleteCustomerData();

                    } else {
                        CouponSecurityDetailTableAdapter.deleteCustomerData();
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
                            CouponSecurityDetailTableAdapter.insertData(String.valueOf(resultArray));
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }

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

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}