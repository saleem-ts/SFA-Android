package com.product.sfa.customer.customeroperation.customercoupon;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

public class CouponSecurityDepositPaymentActivity extends AppCompatActivity {
    View albView;
    ImageView ivBack;
    RelativeLayout rlBack;
    TextView tvActivityTitle,tvpayemnt;
    Button btnconfirm;
    String amount;
    String page;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_coupon_security_deposit_payment);
            getIntentvalue();
            cast();
            InitValues();
            listener();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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

    private void listener() {
        try {
            btnconfirm.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (page.equals("issuing")) {
                        Toast.makeText(v.getContext(), getResources().getString(R.string.Coupon_Issuing_has_been_done_successfully), Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(v.getContext(), getResources().getString(R.string.Coupon_Sales_has_been_done_successfully), Toast.LENGTH_SHORT).show();

                    }
                    finish();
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
    @Override
    public void onBackPressed() {
    }
    private void InitValues() {
        tvActivityTitle.setText(getResources().getString(R.string.deposit_payment));
        tvpayemnt.setText(amount);

    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvpayemnt = findViewById(R.id.tv_payment_value);
            btnconfirm = findViewById(R.id.btn_confirm_cash_customer);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentvalue() {
        if (getIntent().hasExtra("amount")) {
            amount = getIntent().getStringExtra("amount");
            page = getIntent().getStringExtra("page");
        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent)
            );
        }
    }
}