package com.product.sfa.customer.customeroperation.customercoupon;

//import androidx.annotation.NonNull;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BookCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerSalesQtyTempTableAdapter;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerActiveCouponActivity extends AppCompact implements CouponListener {
    private ArrayList<CustomerCouponDatamodel> coupon_collection_list = new ArrayList<>();
    private RecyclerView rvCustomer;
    private CustomerActiveCouponAdapter couponActiveAdapter;
    private ArrayList<StockDataModel>coupon_handin_list=new ArrayList<>();
    private ArrayList<StockDataModel>StockList=new ArrayList<>();

    ImageView ivBack;
    TextView tvActivityTitle,tvNoData;
    public ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    View albView;
    LanguageManager languageManager;
    private String customer_id, transaction_id,payment_type;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            BookCustomerDetailsTableAdapter.init(this);
            CustomerSalesQtyTempTableAdapter.init(this);
            CouponMasterTableAdapter.init(this);
            setContentView(R.layout.activity_customer_active_coupon);
            getIntentValues();
            cast();
            listeners();
            initValuesToViews();
            initCouponRecyclerView();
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
        setCouponInHandData();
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
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_intent));
        }

    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        payment_type = savedInstanceState.getString("payment_type");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("payment_type", payment_type);

    }


    private void setCouponInHandData() {
        try {
            coupon_handin_list.clear();
            StockList.clear();
            StockList = BookCustomerDetailsTableAdapter.getAllVanstockforcustomer(customer_id);
            for (int i = 0; i < StockList.size(); i++) {
                StockDataModel list = new StockDataModel();
                list.setItem_id(StockList.get(i).getItem_id());
                list.setQuantity(StockList.get(i).getQuantity());
                int leafcount = CouponMasterTableAdapter.getleafcount(StockList.get(i).getItem_id());
                list.setLeaf_count(String.valueOf(leafcount));
                if (languageManager.getLang().equals("en")) {

                    list.setItemName(StockList.get(i).getItemName());
                } else {
                    list.setItemName(StockList.get(i).getItemNameAR());
                }
                list.setItemImg(StockList.get(i).getItemImg());
                list.setCus_id(customer_id);
                list.setTrans_id(transaction_id);
                coupon_handin_list.add(list);
            }
            couponActiveAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void setInitData() {
        String[] name = {"5 Gallon Coupon", "10 Gallon Coupon"};
        String[] id = {"1", "2"};
        String[] count = {"16","20"};

        coupon_collection_list.clear();
        for (int i = 0; i < id.length; i++) {
            CustomerCouponDatamodel list = new CustomerCouponDatamodel();
            list.setCouponName(name[i]);
            list.setCouponCount(count[i]);
            list.setSalesID(id[i]);
            coupon_collection_list.add(list);
        }
        couponActiveAdapter.notifyDataSetChanged();
    }

    private void initCouponRecyclerView() {
        try {
            rvCustomer = findViewById(R.id.rv_customers);
            setCustomerLayoutManager();
            couponActiveAdapter = new CustomerActiveCouponAdapter(this, coupon_handin_list);
            rvCustomer.setAdapter(couponActiveAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void setCustomerLayoutManager() {
        rvCustomer.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getString(R.string.select_coupon));
    }



    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvNoData = findViewById(R.id.tv_nodata_loadin_home);
            rl_title = albView.findViewById(R.id.rl_title);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void PlusPressed(int pos) {

    }

    @Override
    public void click(String itemid, String position, String itemname, String qty, String cusid, String transactionid,String Img,String Leafcount) {
        try {
            CustomerSalesQtyTempTableAdapter.deleteStockItemsData();
            Intent intent = new Intent(CustomerActiveCouponActivity.this, CustomerCouponSalesActivity.class);
            intent.putExtra("couponid", itemid);
            intent.putExtra("Index", position);
            intent.putExtra("couponName", itemname);
            intent.putExtra("couponImage", Img);
            intent.putExtra("Qty", qty);
            intent.putExtra("LeafQty", Leafcount);
            intent.putExtra("customer_id", cusid);
            intent.putExtra("transaction_id", transactionid);
            intent.putExtra("payment_type", payment_type);
            startActivity(intent);
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
}