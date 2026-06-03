package com.product.sfa.settlement.payment;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialNumberListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BookSalesLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.RedeemCouponSettlementTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ReturnRedeemcouponsActivity extends AppCompatActivity implements SerialNumberListener , CustomAlertDialog.OnAlertButtonClickListeners{

    ImageView ivBack;
    RelativeLayout rlTitle,rlBack,rlCheckall;
    TextView tvRedeemcoupon;
    TextView tvActivityTitle;
    TextView tvNoData;
    TextView tvCollectedcoupon;
    int Count;
    View albView;
    Button btnDone;
    String Checked  = "N";
    ImageView iv_un_checked;
    private ArrayList<SerialArrayList> coupon_list = new ArrayList<>();

    private ReturnRedeemcouponsAdapter returnRedeemAdapter;
    private RecyclerView rvItems;
    Animation fadeInAnimation;
    LanguageManager languageManager;
    String RedeemCouponFlag;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            BookSalesLeafCustomerDetailsTableAdapter.init(this);
            RedeemCouponSettlementTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_return_redeemcoupons);
            cast();
            getIntentValues();
            initValuesToViews();
            initIssuingRecyclerView();
            listener();
            CouponReturnRedeemData();
            checkedCount();
        }catch(Exception ex) {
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
    @Override
    public void onBackPressed() {
        finish();
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.retun_redeem_coupons);
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlCheckall = findViewById(R.id.rl_reason_serial);
        iv_un_checked = findViewById(R.id.iv_check_all);
        tvRedeemcoupon = findViewById(R.id.tv_coupons);
        tvCollectedcoupon = findViewById(R.id.tv_collected_qty);
        rvItems = findViewById(R.id.rv_items);
        tvNoData = findViewById(R.id.tv_nodata_loadin_details);
        btnDone = findViewById(R.id.btn_confirm_loadin_details);
        rlTitle = albView.findViewById(R.id.rl_title);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        languageManager = new LanguageManager(this);
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("RedeemCouponFlag")) {
            RedeemCouponFlag = getIntent().getStringExtra("RedeemCouponFlag");


        } else {
            throw new RuntimeException("No Coupon has been send via intent");
        }
    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        RedeemCouponFlag = savedInstanceState.getString("RedeemCouponFlag");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("RedeemCouponFlag", RedeemCouponFlag);

    }


    private void initIssuingRecyclerView() {
        rvItems = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        returnRedeemAdapter = new ReturnRedeemcouponsAdapter(this, coupon_list);
        rvItems.setAdapter(returnRedeemAdapter);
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

    private void listener() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
            });
            btnDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ArrayList<SerialArrayList> list = new ArrayList<>();

                    for (int i = 0; i < coupon_list.size(); i++) {
                        SerialArrayList model1 = coupon_list.get(i);
                        if (model1.getIsChecked().equals("Y")) {
                            list.add(model1);
                        }
                    }

                   Count = (list.size());
                    if(Count==0){
//                        if (languageManager.getLang().equals("en")) {
                            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_proceed_without_coupon), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Confirm", null);
//                        } else {
//                            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_proceed_without_coupon), getResources().getString(R.string.no), getResources().getString(R.string.yes), "ConfirmA", null);
//                        }

                    }
                    else {
//                        if (languageManager.getLang().equals("en")) {
                            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_proceed), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Confirm", null);
//                        } else {
//                            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_proceed), getResources().getString(R.string.no), getResources().getString(R.string.yes), "ConfirmA", null);
//                        }
                    }


                }
            });
            rlCheckall.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        if (Checked.equals("N")) {
                            Checked = "Y";
                            iv_un_checked.setImageDrawable(getDrawable(R.drawable.checked));
                            for (int i = 0; i < coupon_list.size(); i++) {
                                SerialArrayList model = coupon_list.get(i);
                                model.setIsChecked("Y");
                            }

                            returnRedeemAdapter.notifyDataSetChanged();
                            checkedCount();
                        } else {

                            Checked = "N";
                            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
                            ArrayList<SerialArrayList> list = new ArrayList<>();
                            for (int i = 0; i < coupon_list.size(); i++) {
                                SerialArrayList model = coupon_list.get(i);
                                model.setIsChecked("N");
                            }
                            returnRedeemAdapter.notifyDataSetChanged();
                            checkedCount();
                        }
                    } catch (Exception e) {
                        //showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
                    }
                }
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void CouponReturnRedeemData() {
        try{
            ArrayList<SerialArrayList> invList = new ArrayList<>();
            boolean allChecked = true;
            if(LoginSharedPref.getrot_RedeemCouponFlag().equals("Y")){
                invList.addAll(RedeemCouponSettlementTableAdapter.getAllBookDetailsData());
                for (int i = 0; i < invList.size(); i++) {
                    SerialArrayList model = new SerialArrayList();
                    model.setCbl_ID(invList.get(i).getCbl_ID());
                    model.setCbl_BookLeaf(invList.get(i).getCbl_BookLeaf());
                    model.setCpb_ID(invList.get(i).getCpb_ID());
                    model.setCpb_Cpm_ID(invList.get(i).getCpb_Cpm_ID());
                    model.setIsChecked(invList.get(i).getIsChecked());
                    coupon_list.add(model);
                    if (!"Y".equals(invList.get(i).getIsChecked())) {
                        allChecked = false;
                    }
                }

            }
            else {
                invList.addAll(BookSalesLeafCustomerDetailsTableAdapter.getAllBookDetailsData());
                for (int i = 0; i < invList.size(); i++) {
                    SerialArrayList model = new SerialArrayList();
                    model.setCbl_ID(invList.get(i).getCbl_ID());
                    model.setCbl_BookLeaf(invList.get(i).getCbl_BookLeaf());
                    model.setCpb_ID(invList.get(i).getCpb_ID());
                    model.setCpb_Cpm_ID(invList.get(i).getCpb_Cpm_ID());
                    model.setIsChecked("N");
                    coupon_list.add(model);
                    if (!"Y".equals(invList.get(i).getIsChecked())) {
                        allChecked = false;
                    }
                }

            }
            tvRedeemcoupon.setText("Total Redeem Coupons : " + String.valueOf(invList.size()));
            returnRedeemAdapter.notifyDataSetChanged();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    @Override
    public void SerialDataupdate(int pos, String bookid,String status) {
        coupon_list.get(pos).setIsChecked(status);
        returnRedeemAdapter.notifyDataSetChanged();
        checkedCount();
    }

    @Override
    public void delete(int pos) {

    }

    private void checkedCount() {
        try {
            ArrayList<SerialArrayList> list = new ArrayList<>();
            for (int i = 0; i < coupon_list.size(); i++) {
                SerialArrayList model1 = coupon_list.get(i);
                if (model1.getIsChecked().equals("Y")) {
                    list.add(model1);
                }
            }

          Count = (list.size());
            tvCollectedcoupon.setText(getString(R.string.Collected_Coupons)+String.valueOf(Count));
            String couponText = tvCollectedcoupon.getText().toString();

            if (Count == coupon_list.size()) {
                Checked = "Y";
                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));

            } else {
                Checked = "N";
                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
            }
        }
        catch (Exception e){
            //showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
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
        if (String.valueOf(tag).equals("Confirm")) {
            RedeemCouponSettlementTableAdapter.deleteStockItemsData();

            RedeemCouponSettlementTableAdapter.insertAllSerialLeaf(coupon_list);
            LoginSharedPref.setrot_RedeemCouponFlag("Y");

            Intent intent = new Intent();
            intent.putExtra("isRedeemCoupn_Select","Y" );
            intent.putExtra("collectedcoupon", String.valueOf(Count));
            setResult(RESULT_OK, intent);
            finish();


        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}
