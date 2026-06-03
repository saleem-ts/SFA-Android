package com.product.sfa.customer.customeroperation.customercoupon.returnbottleconfirm;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.inventory.loadin.loadindetails.LoadInHomeIntentParcelable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleTemTableAdapter;

import java.util.ArrayList;


public class ReturnBottleConfirmDataDetailActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners{

    ImageView ivBack;
    RelativeLayout rlTitle, rlBack;
    TextView tvCouponName, tvActivityTitle, tvCouponCount, tvNoData, tvCollectedQty,tvRetNumber;
    View albView;
    String id, retTransNumber;
    LoadInHomeIntentParcelable loadInHomeIntentParcelable;
    private ArrayList<CustomerCouponDatamodel> item_list = new ArrayList<>();
    private ArrayList<CustomerCouponDatamodel> couponitem_list = new ArrayList<>();
    private ReturnEmptyBottlesConfirrrmDetailAdapter customerCouponSalesAdapter;
    private RecyclerView rvItems;
    private String couponName, count;
    Animation fadeInAnimation;
    public ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            ReturnEmptyBottleTemTableAdapter.init(this);
            ReturnEmptyBottleStockTableAdapter.init(this);
            ReturnEmptyBottleHeaderTableAdapter.init(this);
            ReturnEmptyBottleDetailTableAdapter.init(this);
            setContentView(R.layout.activity_return_bottle_confirm_data_detail);
            getIntentValue();
            cast();
            initValuesToViews();
            initCouponSalesRecyclerView();
            GetReturnItemDetails();
            listener();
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
        if (getIntent().hasExtra("retTransNumber")) {
            retTransNumber = getIntent().getStringExtra("retTransNumber");
            id = getIntent().getStringExtra("id");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent)
            );
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void GetReturnItemDetails() {
        try {
            couponitem_list.addAll(ReturnEmptyBottleDetailTableAdapter.getNewItemDetails(String.valueOf(id)));
            for (int i = 0; i < couponitem_list.size(); i++) {
                CustomerCouponDatamodel model = new CustomerCouponDatamodel();
                model.setPrd_Name(couponitem_list.get(i).getPrd_Name());
                model.setQty(couponitem_list.get(i).getQty());
                model.setPrd_ID(couponitem_list.get(i).getPrd_ID());
                model.setPrdCode(couponitem_list.get(i).getPrdCode());
                item_list.add(model);
            }
            customerCouponSalesAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }

    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }

    private void initCouponSalesRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items_loadin_details);
            setCustomerLayoutManager();
            customerCouponSalesAdapter = new ReturnEmptyBottlesConfirrrmDetailAdapter(this, item_list);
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
        try {
            tvActivityTitle.setText(R.string.Return_Empty_Bottles);
            tvRetNumber.setText(retTransNumber);
            Intent intent = getIntent();
            loadInHomeIntentParcelable = intent.getParcelableExtra("data");
            if (loadInHomeIntentParcelable != null) {
                couponName = loadInHomeIntentParcelable.getTransactionId();
                count = loadInHomeIntentParcelable.getDate();
                tvCouponName.setText(couponName);
                tvCouponCount.setText(count);
            } else {
                Log.e("CouponCollection", "LoadInHomeIntentParcelable is null");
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
            tvCouponName = findViewById(R.id.tv_coupon_name);
            tvCouponCount = findViewById(R.id.tv_coupon_count);
            tvNoData = findViewById(R.id.tv_nodata_loadin_details);
            tvRetNumber = findViewById(R.id.tv_header_request_details);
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


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}