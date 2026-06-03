package com.product.sfa.inventory.coupons;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

public class CouponRedeemActivity extends AppCompatActivity implements  CustomAlertDialog.OnAlertButtonClickListeners{
    private CouponRedeemAdapter couponRedeemAdapter;
    private ArrayList<CouponRedeemDataModel>coupon_redeem_list=new ArrayList<>();
    ImageView ivBack;
    RelativeLayout rlTitle, rlBack;
    RecyclerView rvCoupon;
    TextView tvItemName, tvActivityTitle, tvQty, tvColl, tvNoData;
    View albView;
    Button btnDone;
    String[] CouponName = {"Book of 50", "Book of 20"};
    String[] AvlCoupon = {"53", "20"};
    String[] Selected = {"3","3"};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_coupon_redeem);
        cast();
        initValuesToViews();
        listeners();
        initRecyclerView();
        setCouponRedeemData();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
    }

    private void setCouponRedeemData() {
        try{
        coupon_redeem_list.clear();
        for (int i = 0; i < CouponName.length; i++) {
            CouponRedeemDataModel list = new CouponRedeemDataModel();
            list.setCouponName(CouponName[i]);
            list.setAvlCoupon(AvlCoupon[i]);
            list.setSelected(Selected[i]);
            coupon_redeem_list.add(list);
        }
        couponRedeemAdapter.notifyDataSetChanged();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initRecyclerView() {
        rvCoupon = findViewById(R.id.rv_items_loadin_details);
        setCustomerLayoutManager();
        couponRedeemAdapter = new CouponRedeemAdapter(this,coupon_redeem_list);
        rvCoupon.setAdapter(couponRedeemAdapter);
    }
    private void setCustomerLayoutManager() {
        rvCoupon.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );


    }


    private void listeners() {
    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.active_coupon);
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