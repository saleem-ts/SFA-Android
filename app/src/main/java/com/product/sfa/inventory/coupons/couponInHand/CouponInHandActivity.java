package com.product.sfa.inventory.coupons.couponInHand;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.CouponsActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import java.util.ArrayList;

public class CouponInHandActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners {
    private CouponInHandAdapter couponInHandAdapter;
    private ArrayList<StockDataModel>coupon_handin_list=new ArrayList<>();
    private ArrayList<StockDataModel>StockList=new ArrayList<>();
    String[] itemName = {"Book of 50", "Book of 20","Book of 10"};
    String[] inHandQty = {"10", "2","1"};
    ImageView ivBack;
    RelativeLayout rlTitle, rlBack;
    RecyclerView rv_items;
    TextView tvItemName, tvActivityTitle, tvINHandQty, tvNoData;
    View albView;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        CouponVanStockTableAdapter.init(this);
        setContentView(R.layout.activity_coupon_in_hand);
        cast();
        initValuesToViews();
        listeners();
        initRecyclerView();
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
        setCouponInHandData();

    }

    private void setCouponInHandData() {
        coupon_handin_list.clear();
         StockList=CouponVanStockTableAdapter.getAllVanstocknew();
        for (int i = 0; i < StockList.size(); i++) {
            StockDataModel list = new StockDataModel();
            list.setItem_id(StockList.get(i).getItem_id());
            list.setQuantity(StockList.get(i).getQuantity());
            if(languageManager.getLang().equals("en"))
                list.setItemName(StockList.get(i).getItemName());
            else
                list.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(StockList.get(i).getItem_id()));
            list.setItemImg(StockList.get(i).getItemImg());
            coupon_handin_list.add(list);
        }
        couponInHandAdapter.notifyDataSetChanged();
    }

    private void initRecyclerView() {
        rv_items = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        couponInHandAdapter = new CouponInHandAdapter(this,coupon_handin_list);
        rv_items.setAdapter(couponInHandAdapter);
    }
    private void setCustomerLayoutManager() {
        rv_items.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );


    }
    public void onBackPressed()
    {
//        Intent intent = new Intent(CouponInHandActivity.this, CouponsActivity.class);
//        startActivity(intent);
        finish();
    }


    private void listeners() {
        rlBack.setOnClickListener(view -> {
//            Intent intent = new Intent(CouponInHandActivity.this, CouponsActivity.class);
//            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
//            startActivity(intent);
            finish();
        });
    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = findViewById(R.id.iv_back);
        rlBack = findViewById(R.id.rl_back);
        tvActivityTitle = findViewById(R.id.tv_activity_title);
        languageManager = new LanguageManager(this);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }


    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.coupon_in_hand);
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