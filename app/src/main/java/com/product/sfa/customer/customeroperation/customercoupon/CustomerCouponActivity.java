package com.product.sfa.customer.customeroperation.customercoupon;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;

import java.util.ArrayList;

public class CustomerCouponActivity extends AppCompact {
    CardView cvActiveCoupon;
    TextView tvActivityTitle, tvAddNew,tvCouponCount;
    RelativeLayout rl_title, relAddNew,relSuggested,rlRepeatPreviousInvoice,rlOrderDelivery,rl_info_layout,rlBack;
    View albView;
    ImageView ivBack;
    private RecyclerView recCoupon;
    String[] salesID={"M1261745","M1261745","M1261745"};
    String[] status={"void","active","void"};
    String[] Credit={"cr","cr","cr"};
    String[] Date={"7-jul-2024","7-jul-2024","7-jul-2024"};
    String[] Time={"11.05","11.05","11.05"};
    private ArrayList<CustomerCouponDatamodel> coupon_data = new ArrayList<>();
    CustomerCouponAdapter customerCouponAdapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_customer_coupon);
            cast();
            initCouponRecyclerView();
            getCouponData();
            listeners();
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
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }
    @Override
    public void onBackPressed() {
        finish();
    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }

    private void getCouponData() {

        for(int i=0;i< salesID.length;i++)
        {
            CustomerCouponDatamodel model = new CustomerCouponDatamodel();
            model.setSalesID(salesID[i]);
            model.setSalesID(status[i]);
            model.setCredit(Credit[i]);
            model.setDate(Date[i]);
            model.setTime(Time[i]);
            coupon_data.add(model); //saving data into arraylist

        }
        customerCouponAdapter.notifyDataSetChanged(); //notify to the adapater
    }

    private void initCouponRecyclerView() {
        recCoupon = findViewById(R.id.rv_invoice_list_sales_job_home);
        setCustomerLayoutManager();
        customerCouponAdapter = new CustomerCouponAdapter( this, coupon_data);
        recCoupon.setAdapter(customerCouponAdapter);
    }


    private void setCustomerLayoutManager() {
        recCoupon.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }




    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_info_layout = albView.findViewById(R.id.rl_info_layout);
        cvActiveCoupon = findViewById(R.id.cv_customer_coupon);
        relAddNew = findViewById(R.id.rl_add_new_sales_job_home);
        tvCouponCount = findViewById(R.id.tv_coupon_count);
    }
}