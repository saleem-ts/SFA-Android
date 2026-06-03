package com.product.sfa.actionhistory.ahreturnemptybottle.ahreturnemptybottledetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.customer.customeroperation.customercoupon.returnbottleconfirm.ReturnEmptyBottlesConfirrrmDetailAdapter;
import com.product.sfa.inventory.loadin.loadindetails.LoadInHomeIntentParcelable;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleTemTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AHSelCouponReturnEmptyBottleDetailTag;
import static com.product.sfa.utils.volley.Constants.AHSelCouponReturnEmptyBottleHeaderTag;

public class AHReturnBottleConfirmDataDetailActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    ImageView ivBack;
    RelativeLayout rlTitle, rlBack;
    TextView tvCouponName, tvActivityTitle, tvCouponCount, tvNoData, tvCollectedQty,tvRetNumber;
    View albView;
    String id, retTransNumber;
    LoadInHomeIntentParcelable loadInHomeIntentParcelable;
    private ArrayList<CustomerCouponDatamodel> item_list = new ArrayList<>();
    private ArrayList<CustomerCouponDatamodel> couponitem_list = new ArrayList<>();
    private AHReturnBottleConfirmDataDetailAdapter customerCouponSalesAdapter;
    private RecyclerView rvItems;
    private String couponName, count;
    Animation fadeInAnimation;
    public ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            ReturnEmptyBottleTemTableAdapter.init(this);
            ReturnEmptyBottleStockTableAdapter.init(this);
            ReturnEmptyBottleHeaderTableAdapter.init(this);
            ReturnEmptyBottleDetailTableAdapter.init(this);
            setContentView(R.layout.activity_ahreturn_bottle_confirm_data_detail);
            getIntentValue();
            cast();
            initValuesToViews();
            initCouponSalesRecyclerView();
            listener();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        GetReturnItemDetails();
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
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.AHSelCouponReturnEmptyBottleDetailPhp)
                        .setTag(AHSelCouponReturnEmptyBottleDetailTag)
                        .setListener(this)
                        .setKeys(Constants.AHSelCouponReturnEmptyBottleDetailKeys)
                        .setValues(new String[]{retTransNumber})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }

    private void initCouponSalesRecyclerView() {
        rvItems = findViewById(R.id.rv_items_loadin_details);
        setCustomerLayoutManager();
        customerCouponSalesAdapter = new AHReturnBottleConfirmDataDetailAdapter(this, item_list);
        rvItems.setAdapter(customerCouponSalesAdapter);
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
        tvActivityTitle.setText(R.string.AH_Return_Empty_Bottles);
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

    private void cast() {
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
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(AHSelCouponReturnEmptyBottleDetailTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                tvNoData.setVisibility(View.VISIBLE);
                item_list.clear();
                customerCouponSalesAdapter.notifyDataSetChanged();
            } else {

                try {
                    tvNoData.setVisibility(View.GONE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponReturnEmptyBottleDetailJson,
                            Constants.JSON_ARRAY_RESULT);
                    item_list.clear();
                    for (int i = 0; i < res.length; i++) {
                        CustomerCouponDatamodel model = new CustomerCouponDatamodel();
                        model.setQty(res[i][1]);
                        model.setPrdCode(res[i][2]);
                        model.setPrd_Name(res[i][3]);
                        item_list.add(model);
                    }
                    customerCouponSalesAdapter.notifyDataSetChanged();
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }catch (Exception e){
                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");

                }

            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case AHSelCouponReturnEmptyBottleDetailTag: {

                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "","");
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }
    }
}