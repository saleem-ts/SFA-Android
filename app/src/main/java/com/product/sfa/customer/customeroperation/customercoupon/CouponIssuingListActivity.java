package com.product.sfa.customer.customeroperation.customercoupon;


//import androidx.annotation.NonNull;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.CashTypeCouponFragment;
import com.product.sfa.R;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerCouponIssuingTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CouponIssuingListActivity extends AppCompact implements  CustomAlertDialog.OnAlertButtonClickListeners{
    private String customer_id, transaction_id;
    private RecyclerView rvCouponIssuingList;
    ImageView ivBack;
    TextView tvActivityTitle,tvCouponIssuingCount;
    RelativeLayout rl_title, relAddNew,rlBack;
    View albView;
    LanguageManager languageManager;
    ProgressBar progressBar;
    RecyclerView.LayoutManager layoutManager;
    private ArrayList<CustomerCouponDatamodel> coupon_collection_list = new ArrayList<>();
    private CouponIssuingListAdapter CouponIssuingAdapter;
    Animation fadeInAnimation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            CustomerCouponIssuingTableAdapter.init(this);
            setContentView(R.layout.activity_coupon_issuing_list);
            getIntentValues();
            cast();
            initCouponIssuingRecyclerView();
            listeners();
            initValuesToViews();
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
        try {
            getIssuingData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIssuingData() {
        try {
            coupon_collection_list.clear();
            ArrayList<CustomerCouponDatamodel> dataSerial = new ArrayList<>();
            dataSerial = CustomerCouponIssuingTableAdapter.getCouponIssuingcustomerdatabytranid(transaction_id);
            double total = 0.0;
            String amt;
            for (int i = 0; i < dataSerial.size(); i++) {
                CustomerCouponDatamodel model = new CustomerCouponDatamodel();
                model.setHeaderId(dataSerial.get(i).getHeaderId());
                model.setCreated_date(dataSerial.get(i).getCreated_date());
                model.setCreated_time(dataSerial.get(i).getCreated_time());
                coupon_collection_list.add(model);
            }
            CouponIssuingAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_intent));
        }

    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);

    }

    @Override
    public void onBackPressed() {
        finish();
    }
    private void cast() {
        try {
            albView = findViewById(R.id.abl_title);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            tvCouponIssuingCount = findViewById(R.id.tv_coupon_issuing_sales_job_home);
            rvCouponIssuingList = findViewById(R.id.rv_coupon_issuing_list_home);
            relAddNew = findViewById(R.id.rl_add_new_coupon_issuing_home);
            languageManager = new LanguageManager(this);
            progressBar = new ProgressBar(this);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.coupon_issuing));

    }
    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
//                if (languageManager.getLang().equals("en")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Exit", null);
//                } else {
//                    showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit), getResources().getString(R.string.no), getResources().getString(R.string.yes), "ExitA", null);
//                }
            });
            relAddNew.setOnClickListener(v -> {
                relAddNew.startAnimation(fadeInAnimation);
                CashTypeCouponFragment cashTypeDialog = new CashTypeCouponFragment();
                Bundle bundle = new Bundle();
                bundle.putString("customer_id", customer_id);
                bundle.putString("transaction_id", transaction_id);
                bundle.putString("isPage", "addNew");
                cashTypeDialog.setArguments(bundle);
                cashTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");


//            Intent intent = new Intent(CouponIssuingListActivity.this, CouponIssuingActivity.class);
//            intent.putExtra("customer_id", customer_id);
//            intent.putExtra("transaction_id", transaction_id);
//            startActivity(intent);
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void initCouponIssuingRecyclerView() {
        try {
            setCustomerLayoutManager();
            CouponIssuingAdapter = new CouponIssuingListAdapter(this, coupon_collection_list);
            rvCouponIssuingList.setAdapter(CouponIssuingAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void setCustomerLayoutManager() {
        rvCouponIssuingList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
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
        if (String.valueOf(tag).equals("Exit")) {
            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("ExitA")) {
            finish();
        }
    }
}