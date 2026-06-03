package com.product.sfa.actionhistory.ahCouponRedeem;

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

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponSalesActivity;
import com.product.sfa.customer.customeroperation.customercoupon.ReturnEmptyBottlesSalesActivity;
import com.product.sfa.inventory.loadin.loadindetails.LoadInHomeIntentParcelable;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.ReturnEmptyBottleApprovalTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedDetailKeys;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedDetailPhp;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedDetailTag;

public class CouponItemAHActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack {
    {}
    ImageView ivBack;
    RelativeLayout rlTitle, rlBack,rl_view_bottles_returned;
    TextView tvCouponLeafCount,tvRedeemedQty,tvCouponName, tvActivityTitle, tvCouponCount, tvNoData,tvTotalAmt;
    View albView;
    Button btnDone;
    private LogFile logFile;
    LoadInHomeIntentParcelable loadInHomeIntentParcelable;
    private ArrayList<CouponRedeemDataModel> item_list = new ArrayList<>();
    private CouponRedeemItemAhAdapter customerCouponSalesAdapter;
    private RecyclerView rvItems;
    CustomerDataModel cusData;
    private String couponName,transaction_id, securityamnt,couponid,index,customer_id,Qty,couponImage,LeafQty;
    Animation fadeInAnimation;
    public ProgressBar progressBar;
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_coupon_item_ahactivity);
            getIntentValues();
            cast();
            initValuesToViews();
            initCouponSalesRecyclerView();
            listener();
            setItemDataofCoupon();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void setItemDataofCoupon() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + AHSelCouponRedeemedDetailPhp)
                        .setListener(this)
                        .setKeys(AHSelCouponRedeemedDetailKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(),couponid})
                        .setTag(AHSelCouponRedeemedDetailTag)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("invoiceno")) {
            couponid = getIntent().getStringExtra("invoiceno");
            LeafQty = getIntent().getStringExtra("leaftcount");
            securityamnt = getIntent().getStringExtra("securityDeposit");
            couponName = getIntent().getStringExtra("cpmName");

        } else {
            throw new RuntimeException("No Coupon has been send via intent");
        }
    }
    private void initCouponSalesRecyclerView() {
        rvItems = findViewById(R.id.rv_items_loadin_details);
        setCustomerLayoutManager();
        customerCouponSalesAdapter = new CouponRedeemItemAhAdapter(this, item_list,couponid);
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
        tvActivityTitle.setText(R.string.sales_coupon);

        tvCouponName.setText(couponName);
        tvCouponCount.setText(Qty);
        tvCouponLeafCount.setText(LeafQty);
        tvTotalAmt.setText(securityamnt);

    }

    private void cast() {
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
        tvRedeemedQty= findViewById(R.id.coll_qty);
        tvTotalAmt= findViewById(R.id.tvTotal);
        rl_view_bottles_returned= findViewById(R.id.rl_view_bottles_returned);

        rlTitle = albView.findViewById(R.id.rl_title);
        languageManager = new LanguageManager(this);

        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
    }
    private void listener() {
        try{
        rlBack.setOnClickListener(view -> {
            finish();
        });

        rl_view_bottles_returned.setOnClickListener(view -> {
            Intent intent = new Intent(CouponItemAHActivity.this, AHCouponRedeemBottleActivity.class);
            intent.putExtra("couponid", couponid);
            startActivity(intent);
            finish();
        });

//        btnDone.setOnClickListener(view -> {
//            if(Integer.parseInt(tvRedeemedQty.getText().toString())>0) {
//
//
//                saveData();
//
//            }
//            else
//            {
//                showAlertDialog(this.getResources().getString(R.string.alert),getResources().getString(R.string.Please_enter_atleast_one_coupon_qty), this.getResources().getString(R.string.ok),"", "","");
//            }
//        });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case AHSelCouponRedeemedDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
//                    tvNodata.setVisibility(View.VISIBLE);
                } else {
                    try {
//                        tvNodata.setVisibility(View.GONE);
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }

                        String[][] itemRes = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponRedeemedDetail_ItemKeys, Constants.JSON_ARRAY_RESULT);
                        String[][] leafRes = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponRedeemedDetail_LeafKeys, Constants.JSON_ARRAY_LEAFDETAIL);

                        for (int i = 0; i < itemRes.length; i++) {
                            CouponRedeemDataModel model = new CouponRedeemDataModel();

                            // Item data
                            model.setItemID(itemRes[i][0]);
                            model.setItemCode(itemRes[i][1]);
                            model.setItemName(itemRes[i][2]);
//                            tvTotalAmt.setText(itemRes[i][3]);
                            model.setQty(itemRes[i][3]);
                            model.setUOM(itemRes[i][4]);

                            // Leaf data (ensure bounds safety)
                            if (i < leafRes.length) {
                                model.setBookID(leafRes[i][0]);
                                model.setBookNumber(leafRes[i][1]);
                                model.setLeafID(leafRes[i][2]);
                                model.setLeafNumber(leafRes[i][3]);
                            }

                            item_list.add(model);
                        }
                        customerCouponSalesAdapter.notifyDataSetChanged();
//                        tvcount.setText(String.valueOf(expiryAlertDataModels.size()));
                        progressBar.dismiss();
                    }catch (Exception e) {
                        e.printStackTrace();

                    }

                }
                break;
            }

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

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
}