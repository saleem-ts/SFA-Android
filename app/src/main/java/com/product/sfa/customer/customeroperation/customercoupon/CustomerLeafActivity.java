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

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialNumberListener;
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
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetInsSalesInvoiceTag;

public class CustomerLeafActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners,  SerialNumberListener {
    ImageView ivBack,ivImage;
    RelativeLayout rlReason,rlTitle, rlBack,rlCheck ;
    TextView tvItemName, tvActivityTitle, tvNoData,tvAvailableQty,tvRedeemQty,tvCollectedQty;
    View albView;
    Button btnDone;
    private ArrayList<CustomerCouponDatamodel> item_list = new ArrayList<>();
    private CustomerLeafAdapter customerLeafAdapter;
    private RecyclerView rvItems;
    Animation fadeInAnimation;
    private ArrayList<SalesHeaderDataModel> item_header_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> item_list_sales = new ArrayList<>();
    private String couponName, transaction_id,count,couponid,customer_id,couponImage,Qty,payment_type;
    String Checked  = "N";
    ImageView iv_un_checked;
    public ProgressBar progressBar;
    private LogFile logFile;
    LanguageManager languageManager;

    CustomerDataModel cusData;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try{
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
        CouponSecurityHeaderTableAdapter.init(this);
        ReturnEmptyBottleTemTableAdapter.init(this);
        ReturnEmptyBottleStockTableAdapter.init(this);
        ReturnEmptyBottleHeaderTableAdapter.init(this);
        ReturnEmptyBottleDetailTableAdapter.init(this);
        ReturnEmptyBottleStockTableAdapter.init(this);
        ReturnEmptyBottleStockTableAdapter.init(this);
        ReturnEmptyBottleApprovalTableAdapter.init(this);
        RBCouponCountTableAdapter.init(this);
        CouponItemMappingTableAdapter.init(this);
        CustomerVisitStatusTableAdapter.init(this);
        CouponMasterTableAdapter.init(this);
        StockTableAdapter.init(this);
        CustomerSalesQtyTempTableAdapter.init(this);
        CouponSecurityHeaderTableAdapter.init(this);
        setContentView(R.layout.activity_customer_leaf);
        getIntentValues();
        cast();
        initValuesToViews();
        initLeafRecyclerView();
        listener();
        CouponBookDetailsData();}
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
//        ReturnEmptyBottleStockTableAdapter.deleteCusMapHeader();
    }
    @Override
    protected void onResume() {
        super.onResume();
//        setInitData();

    }
    @Override
    public void onBackPressed() {
        try {

            BookSalesTempCustomerDetailsTableAdapter.updateBookCheckedStatusBycpmid(couponid, "N");
            BookSalesLeafTempCustomerDetailsTableAdapter.updateBookCheckedStatusBycpmid(couponid, "N");
            finish();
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
            count = getIntent().getStringExtra("count");
            couponName = getIntent().getStringExtra("couponName");
            couponImage = getIntent().getStringExtra("couponImage");
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id= getIntent().getStringExtra("transaction_id");
            Qty= getIntent().getStringExtra("Qty");
            payment_type= getIntent().getStringExtra("payment_type");
        } else {
            throw new RuntimeException("No Coupon Book  has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        couponid = savedInstanceState.getString("couponid");
        count = savedInstanceState.getString("count");
        couponName = savedInstanceState.getString("couponName");
        couponImage = savedInstanceState.getString("couponImage");
        customer_id = getIntent().getStringExtra("customer_id");
        transaction_id = getIntent().getStringExtra("transaction_id");
        payment_type = getIntent().getStringExtra("payment_type");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("couponid", couponid);
        outState.putString("count", count);
        outState.putString("couponName", couponName);
        outState.putString("couponImage", couponImage);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("payment_type", payment_type);

    }
    private void CouponBookDetailsData() {
        try {
            ArrayList<CustomerCouponDatamodel> coupon_listtable = new ArrayList<>();
            //coupon_listtable.addAll(BookCustomerDetailsTableAdapter.getCouponBookDetailsBycust(couponid,customer_id));
            coupon_listtable.addAll(BookLeafCustomerDetailsTableAdapter.getCouponBookDetailsBycust(couponid, customer_id));

            for (int i = 0; i < coupon_listtable.size(); i++) {
                CustomerCouponDatamodel model = new CustomerCouponDatamodel();
                model.setBookname(coupon_listtable.get(i).getBookname());
                model.setBookid(coupon_listtable.get(i).getBookid());
//            if(coupon_listtable.get(i).getLeafChecked().equals("Y"))
//                model.setIs_checked(coupon_listtable.get(i).getLeafChecked());
//            else
                model.setIs_checked(coupon_listtable.get(i).getIs_checked());
                model.setCpm_ID(coupon_listtable.get(i).getCpm_ID());
                if (languageManager.getLang().equals("en")) {
                    model.setCpm_Name(coupon_listtable.get(i).getCpm_Name());
                } else {
                    model.setCpm_Name(coupon_listtable.get(i).getCpm_ArName());
                }

                model.setCpm_Image(coupon_listtable.get(i).getCpm_Image());
                model.setRedeemQty(count);
                item_list.add(model);
            }

            ArrayList<SerialArrayList> dataSerial = new ArrayList<>();
            ArrayList<SerialLeafArrayList> dataSerialLeaf = new ArrayList<>();

            dataSerialLeaf = BookLeafCustomerDetailsTableAdapter.getAllBookDetailsDataList();
            dataSerial = BookCustomerDetailsTableAdapter.getAllBookDetailsDataList();
            BookSalesLeafTempCustomerDetailsTableAdapter.insertAllSerialLeaf(dataSerialLeaf, customer_id);
            BookSalesTempCustomerDetailsTableAdapter.insertAllSerial(dataSerial, customer_id);

            customerLeafAdapter.notifyDataSetChanged();
            tvAvailableQty.setText(String.valueOf(coupon_listtable.size()));

            checkedCount();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
//    private void checkedCount() {
//        try {
//            //Double amt=0.0;
//            ArrayList<CustomerCouponDatamodel> list = new ArrayList<>();
//            for (int i = 0; i < item_list.size(); i++) {
//                CustomerCouponDatamodel model1 = item_list.get(i);
//                if (model1.getIs_checked().equals("Y")) {
//                    list.add(model1);
//                }
//            }
//
//            int Count = (list.size());
//            tvCollectedQty.setText(String.valueOf(Count));
//            if (Count == item_list.size()) {
//                Checked = "Y";
//                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
//
//            } else {
//                Checked = "N";
//                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
//            }
//        }
//        catch (Exception e){
//            //showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }
//
//
//
//    }
    private void checkedCount() {
    try {
        ArrayList<CustomerCouponDatamodel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            CustomerCouponDatamodel model1 = item_list.get(i);
            if (model1.getIs_checked().equals("Y")) {
                list.add(model1);
            }
        }

        int Count = list.size();
        tvCollectedQty.setText(String.valueOf(Count));
        int redeemQty = 0;
        try {
            redeemQty = Integer.parseInt(tvRedeemQty.getText().toString().trim());
        } catch (Exception e) {
            redeemQty = 0;
        }

        if (Count == redeemQty && redeemQty > 0) {
            Checked = "Y";
            iv_un_checked.setImageDrawable(
                    getApplication().getResources().getDrawable(R.drawable.checked, null));
        } else {
            Checked = "N";
            iv_un_checked.setImageDrawable(
                    getApplication().getResources().getDrawable(R.drawable.unchecked, null));
        }
    }
    catch (Exception ex) {
        StackTraceElement element = ex.getStackTrace()[0];
        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
        String fullMessage = String.valueOf(ex) + "\n" + location;
        showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
    }
}



    private void setInitData() {
        String[] name = {"BE125126543", "BE125126546","BE125126548","BE125126543", "BE125126546","BE125126548","BE125126543", "BE125126546","BE125126548"};
        String[] id = {"1", "2","3","4", "5","6","7", "8","9"};
        item_list.clear();
        for (int i = 0; i < id.length; i++) {
            CustomerCouponDatamodel list = new CustomerCouponDatamodel();
            list.setCouponName(name[i]);
            list.setSalesID(id[i]);
            item_list.add(list);
        }
        customerLeafAdapter.notifyDataSetChanged();
    }

    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                BookSalesTempCustomerDetailsTableAdapter.updateBookCheckedStatusBycpmid(couponid, "N");
                BookSalesLeafTempCustomerDetailsTableAdapter.updateBookCheckedStatusBycpmid(couponid, "N");
                Intent intent = new Intent(CustomerLeafActivity.this, CustomerCouponSalesActivity.class);
                intent.putExtra("couponid", couponid);
                intent.putExtra("couponName", couponName);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("Qty", Qty);
                intent.putExtra("couponImage", couponImage);
                startActivity(intent);
                finish();

            });
//        rlReason.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                try {
//                    if (Checked.equals("N")) {
//                        Checked = "Y";
//                        iv_un_checked.setImageDrawable(getDrawable(R.drawable.checked));
//                        //ArrayList<SerialArrayList> item_list = new ArrayList<>();
//                        for (int i = 0; i < item_list.size(); i++) {
//                            CustomerCouponDatamodel model = item_list.get(i);
//                            model.setIs_checked("Y");
//                        }
//
//                        customerLeafAdapter.notifyDataSetChanged();
//                        checkedCount();
//                        BookSalesTempCustomerDetailsTableAdapter.updateBookCheckedStatusBycpmid(couponid,"Y");
//                        BookSalesLeafTempCustomerDetailsTableAdapter.updateBookCheckedStatusBycpmid(couponid,"Y");
//
////                        updateTotal();
//                    } else {
//
//                        Checked = "N";
//                        iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
//                        ArrayList<SerialArrayList> list = new ArrayList<>();
//                        for (int i = 0; i < item_list.size(); i++) {
//                            CustomerCouponDatamodel model = item_list.get(i);
//                            model.setIs_checked("N");
//                        }
//                        customerLeafAdapter.notifyDataSetChanged();
//                        checkedCount();
//                        BookSalesTempCustomerDetailsTableAdapter.updateBookCheckedStatusBycpmid(couponid,"N");
//                        BookSalesLeafTempCustomerDetailsTableAdapter.updateBookCheckedStatusBycpmid(couponid,"N");
//                        // updateTotal();
//                    }
//                } catch (Exception e) {
//                    //showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
//                }
//            }
//        });
            rlReason.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        int redeemCount = 0;
                        try {
                            redeemCount = Integer.parseInt(tvRedeemQty.getText().toString().trim());
                        } catch (Exception e) {
                            redeemCount = 0;
                        }

                        if (Checked.equals("N")) {
                            Checked = "Y";
                            iv_un_checked.setImageDrawable(getDrawable(R.drawable.checked));
                            for (int i = 0; i < item_list.size(); i++) {
                                CustomerCouponDatamodel model = item_list.get(i);
                                if (i < redeemCount) {
                                    model.setIs_checked("Y");
                                } else {
                                    model.setIs_checked("N");
                                }
                                BookSalesTempCustomerDetailsTableAdapter.updateBookCheckedStatus(couponid, model.getIs_checked());
                                BookSalesLeafTempCustomerDetailsTableAdapter.updateBookCheckedStatus(couponid, model.getIs_checked());
                            }
                            customerLeafAdapter.notifyDataSetChanged();
                            checkedCount();

                        } else {
                            Checked = "N";
                            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
                            for (CustomerCouponDatamodel model : item_list) {
                                model.setIs_checked("N");
                                BookSalesTempCustomerDetailsTableAdapter.updateBookCheckedStatus(couponid, "N");
                                BookSalesLeafTempCustomerDetailsTableAdapter.updateBookCheckedStatus(couponid, "N");
                            }
                            customerLeafAdapter.notifyDataSetChanged();
                            checkedCount();
                        }
                    } catch (Exception e) {
                        //showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
                    }
                }
            });

            btnDone.setOnClickListener(view -> {
                String page = "done";
                if (Integer.parseInt(tvRedeemQty.getText().toString()) == Integer.parseInt(tvCollectedQty.getText().toString())) {
                    {
                        int RBcount = Integer.parseInt(CouponSecurityHeaderTableAdapter.getTotCurrRBStockCount(customer_id));
                        if (RBcount > 0) {
                            Intent intent = new Intent(CustomerLeafActivity.this, ReturnEmptyBottlesSalesActivity.class);
                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("transaction_id", transaction_id);
                            intent.putExtra("payment_type", payment_type);
                            intent.putExtra("couponid", couponid);
                            intent.putExtra("count", count);
                            intent.putExtra("couponName", couponName);
                            intent.putExtra("couponImage", couponImage);
                            intent.putExtra("Qty", Qty);
                            intent.putExtra("ispage", "Sale");

                            startActivity(intent);
                            finish();
                        } else {

                            if (cusData.getEnable_cash_deposit().equals("Y")) {
//                    saveToDB();
                                Intent intent = new Intent(this, SecurityDepositActivity.class);
                                intent.putExtra("currentSecurity", "0");
                                intent.putExtra("amountToCollected", "0");
                                intent.putExtra("transaction_id", transaction_id);
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("page", page);
                                intent.putExtra("couponid", couponid);
                                intent.putExtra("Qty", Qty);
                                intent.putExtra("couponName", couponName);
                                intent.putExtra("count", count);
                                intent.putExtra("couponImage", couponImage);
                                intent.putExtra("retEmpBtlVal", "0");
                                startActivity(intent);
                                finish();

                            } else {
                                getInsertion();

                            }
                        }
                    }
                } else {
                    showAlertDialog(
                            getResources().getString(R.string.alert), getResources().getString(R.string.Please_Select) + " " + tvRedeemQty.getText() + " " + getResources().getString(R.string.Coupon_Lef_Proceed), getResources().getString(R.string.ok), "", "", null);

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
            //   CustomerSalesQtyTempTableAdapter.deleteStockItemsData();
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



                }  catch (Exception ex) {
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
            }  catch (Exception ex) {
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
                }  catch (Exception ex) {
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

    private void deleteSalesTable() {
        SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
        SalesTransactionHeaderTableAdapter.deletetrxnhdr();
        SalesTransactionDetailTableAdapter.deletetrxndetail();

        try {


            if (InvoiceHeaderTableAdapter.isdataexist().equals("1")) {
                String lastseq = InvoiceHeaderTableAdapter.getlastsequencenumber();
                if (!lastseq.equals("0")) {
                    RouteTableAdapter.UpdateInvSequencewithlatestdata(Integer.parseInt(lastseq));
                }

                //val inputString = "ORD_BRSH01_000029"
                //val lastSixDigits = inputString.takeLast(6)
                SalesHeaderEntry();
            } else {
                SalesHeaderEntry();
            }
        }
        catch (Exception ex)
        {
            SalesHeaderEntry();
        }


    }

    private void SalesHeaderEntry() {
        try {
            long pKey = 0;
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
            chmodel.setTransactionID(transaction_id);
            chmodel.setCusId(customer_id);
            chmodel.setUsrId(LoginSharedPref.getUsrId());
            chmodel.setOrd_ID("0");
            chmodel.setPayment_type(payment_type);
            chmodel.setRetType("");
            chmodel.setScheduledRequestNumber("0");
            chmodel.setDelNoteInvoiceType("INV");

//        if ((isPage.equals("edit"))){

//        }
            pKey = SalesTransactionHeaderTableAdapter.insertNewSalesHeader(chmodel);
//        String orderNumber =  CustomerTableAdapter.getSingleCustomerShortName(cusId)
//                + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;
            String invseq = RouteTableAdapter.GetNextInvSequence();
            DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
            String date = df.format(Calendar.getInstance().getTime());
            // logFile.generateHeadLineLog("Invoice sequence number creation    Time: " + date);
            // logFile.generateValueLog(String.valueOf(invseq));
            String invoiceNumber = "INV_" + LoginSharedPref.getRouteCode() + "_" + invseq;

            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);


            SalesTransactionHeaderTableAdapter.updateSalesNumber(pKey, invoiceNumber, "");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

//
    }




    private void initLeafRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            customerLeafAdapter = new CustomerLeafAdapter(this, item_list);
            rvItems.setAdapter(customerLeafAdapter);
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
            tvActivityTitle.setText(R.string.select_leaf);
            tvRedeemQty.setText(count);
            if (!couponImage.equals("")) {
                Picasso.get().load(couponImage).into(ivImage);
            } else {
                ivImage.setImageDrawable(getResources().getDrawable(R.drawable.image, null));

            }
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            if (cusData.getRcs_AutoAllctnCouponRedeem().equals("Y")) {
                rlReason.setVisibility(View.VISIBLE);
                iv_un_checked.setVisibility(View.VISIBLE);
            } else {
                rlReason.setVisibility(View.INVISIBLE);
                iv_un_checked.setVisibility(View.INVISIBLE);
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
            rlReason = findViewById(R.id.rl_reason_serial);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvItemName = findViewById(R.id.tv_item_name);
            tvAvailableQty = findViewById(R.id.tv_available_qty);
            progressBar = new ProgressBar(this);
            tvRedeemQty = findViewById(R.id.tv_qty);
            iv_un_checked = findViewById(R.id.iv_must_sell);
            tvCollectedQty = findViewById(R.id.coll_qty);
            tvNoData = findViewById(R.id.tv_nodata_loadin_details);
            btnDone = findViewById(R.id.btn_confirm_loadin_details);
            rlTitle = albView.findViewById(R.id.rl_title);
            ivImage = findViewById(R.id.iv_item);
            rlCheck = findViewById(R.id.layout5);
            if (logFile == null)
                logFile = new LogFile(this);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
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
    public void SerialDataupdate(int pos, String leafid, String status) {
        try {

            BookSalesTempCustomerDetailsTableAdapter.updateBookCheckedStatus(leafid, status);
            checkedCount();
            BookSalesLeafTempCustomerDetailsTableAdapter.updateBookCheckedStatus(leafid, status);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void delete(int pos) {

    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case GetInsSalesInvoiceTag: {
                    Log.d("VolleyResponse", response);
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    } else {
                        try {
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetInsSalesInvoiceJson, Constants.JSON_ARRAY_RESULT);
                            Log.d("ParsedResponse", Arrays.deepToString(res));
                            if (res.length > 0) {
                                try {


//                            try {
//
//
//                                new CustomVolleyRequest.Builder()
//                                        .with(this)
//                                        .setUrl(URLNEW + Constants.GetInsSalesInvoicePHP)
//                                        .setTag(GetInsSalesInvoiceTag)
//                                        .setKeys(GetInsSalesInvoiceKeys)
//                                "sal_rot_ID",
//                                        "sal_cus_ID",
//                                        "sal_usr_ID",
//                                        "sal_udp_ID",
//                                        "sal_cse_ID",
//                            .setValues(new String[]
//                                        {LoginSharedPref.getRouteId(),customer_id,LoginSharedPref.getUsrId(),
//                                                StartEndDayProcessSharedPref.getUdpId(),
//                                                CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id)
//                                                getCouponItemsSerialJson()})
//                                        .setListener(this)
//                                        .setLogfile(true)
//                                        .setFullResponsePrint(true)
//                                        .setExcludePrinting("")
//                                        .start();
//
//
//
//                            }
//                            catch (Exception ex)
//                            {
//                                showAlertDialog("Alert", ex.getLocalizedMessage(), getResources().getString(R.string.ok), null,null, null);
//
//                            }


                                } catch (Exception e) {
                                    Log.e("Error", "Exception in processing response: " + e.getMessage());
                                }
                            } else {
                                Log.d("LoopCheck", "No data found in res array");
                            }
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetInsSalesInvoicePHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                    break;
                }//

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
        switch (String.valueOf(tag)) {
            case GetInsSalesInvoiceTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.LoadInDetailTag, null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.GetInsSalesInvoicePHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }
            }
            break;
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}