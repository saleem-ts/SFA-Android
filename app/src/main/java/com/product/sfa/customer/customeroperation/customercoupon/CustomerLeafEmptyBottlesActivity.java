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

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.loadindetails.LoadInHomeIntentParcelable;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;

import java.util.ArrayList;

public class CustomerLeafEmptyBottlesActivity extends AppCompact {
    ImageView ivBack;
    RelativeLayout rlTitle, rlBack;
    TextView tvCouponName, tvActivityTitle, tvCouponCount, tvNoData;
    View albView;
    Button btnDone;
    LoadInHomeIntentParcelable loadInHomeIntentParcelable;
    private ArrayList<CustomerCouponDatamodel> item_list = new ArrayList<>();
    private CustomerLeafEmptyBottlesAdapter customerCouponSalesAdapter;
    private RecyclerView rvItems;
    private String couponName, count;
    Animation fadeInAnimation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_empty_bottles);
            cast();
            initValuesToViews();
            initCouponSalesRecyclerView();
            listener();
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
        setInitData();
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
    @Override
    public void onBackPressed() {
        finish();
    }

    private void setInitData() {
        String[] name = {"OF3CVP","OF$CVP"};
        String[] id = {"1","2"};
        String[] desc = {getResources().getString(R.string.Romana_Water5),getResources().getString(R.string.Romana_Water10)};
        String[] vanstock = {"190","200"};
        String[] count = {"6","8"};
        item_list.clear();
        for (int i = 0; i < id.length; i++) {
            CustomerCouponDatamodel list = new CustomerCouponDatamodel();
            list.setCouponName(name[i]);
            list.setSalesID(id[i]);
            list.setDesc(desc[i]);
            list.setVanStock(vanstock[i]);
            list.setCouponCount(count[i]);
            item_list.add(list);
        }
        customerCouponSalesAdapter.notifyDataSetChanged();
    }


    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
            btnDone.setOnClickListener(view -> {
                Intent intent = new Intent(CustomerLeafEmptyBottlesActivity.this, CustomerCouponHomeActivity.class);
                startActivity(intent);
                finish();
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
            customerCouponSalesAdapter = new CustomerLeafEmptyBottlesAdapter(this, item_list);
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
                tvCouponCount.setText(count);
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
            rlTitle = albView.findViewById(R.id.rl_title);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
}