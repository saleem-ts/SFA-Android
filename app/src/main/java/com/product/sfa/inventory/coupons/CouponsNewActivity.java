package com.product.sfa.inventory.coupons;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.GoodReturnHomeDynamic.DynamicArrayList;
import com.product.sfa.inventory.coupons.copuonReturn.couponReturnNew.CouponReturnNewActivity;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.couponcollectionnew.CouponCollectionNewActivity;
import com.product.sfa.inventory.coupons.couponInHand.newcouponinhand.NewCouponinHandActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTempTableAdapter;

import java.util.ArrayList;

public class CouponsNewActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners {
    TextView tvActivityTitle;
    RelativeLayout rlBack;
    View albView;
    RecyclerView rv_dynamic;
    RecyclerView.LayoutManager layoutManager;
    private ArrayList<DynamicArrayList> couponArrayLists = new ArrayList<>();
    CouponsAdapter dynamicCouponAdaptor;
    private boolean returnOptionsEnabled = true;
    LinearLayout ll_coupon_collection,ll_coupon_in_hand,ll_coupon_return;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            CouponVanStockTableAdapter.init(this);
            CouponVanStockTempTableAdapter.init(this);
            setContentView(R.layout.activity_coupons_inventory_new);
            cast();
//            setDynamicRv();
            listeners();
            initValuesToViews();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
//    public void setDynamicRv() {
//        rv_dynamic = findViewById(R.id.rv_dynamic);
//        layoutManager = new LinearLayoutManager(this,
//                LinearLayoutManager.VERTICAL,
//                false) {
//
//        };
//        rv_dynamic.setHasFixedSize(true);
//        rv_dynamic.setLayoutManager(layoutManager);
//        dynamicCouponAdaptor = new CouponsAdapter(this, couponArrayLists);
//        rv_dynamic.setAdapter(dynamicCouponAdaptor);
//    }

    @Override
    protected void onResume() {
        super.onResume();
//        setInitData();
    }
    @Override
    public void onBackPressed() {
        finish();
    }
//    private void setInitData() {
//        try{
//        String[] name = {getResources().getString(R.string.coupon_collection), getResources().getString(R.string.coupon_in_hand), getResources().getString(R.string.coupon_return)};
//        String[] id = {"1", "2", "3"};
//        String[] desc = {getResources().getString(R.string.coupon_collection_desc), getResources().getString(R.string.coupon_in_hand_desc), getResources().getString(R.string.coupon_return_desc)};
//        int[] img = {R.drawable.collectionnn, R.drawable.inhanddd, R.drawable.returnnn};
//
//        couponArrayLists.clear();
//        for (int i = 0; i < id.length; i++) {
//            DynamicArrayList list = new DynamicArrayList();
//            list.setFnName(name[i]);
//            list.setDesc(desc[i]);
//            list.setId(id[i]);
//            list.setImg(img[i]);
//            couponArrayLists.add(list);
//        }
//        dynamicCouponAdaptor.notifyDataSetChanged();
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }
//    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.coupon));

    }
    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        ll_coupon_collection.setOnClickListener(view -> {
            if (returnOptionsEnabled) {
                Intent intent = new Intent(CouponsNewActivity.this, CouponCollectionNewActivity.class);
                intent.putExtra("empID", "0");
                startActivity(intent);
            }
        });
        ll_coupon_in_hand.setOnClickListener(view -> {
            if (returnOptionsEnabled) {
                Intent intent = new Intent(CouponsNewActivity.this, NewCouponinHandActivity.class);
                startActivity(intent);
            }
        });
        ll_coupon_return.setOnClickListener(view -> {
            if (returnOptionsEnabled) {
                CouponVanStockTempTableAdapter.delete();
                ArrayList<CouponCollectionDataModel> coupon_listtable = new ArrayList<>();
                boolean allChecked = true;
                coupon_listtable.clear();
                coupon_listtable.addAll(CouponVanStockTableAdapter.getAllVanStockDetails());
                int i=0;
                CouponVanStockTempTableAdapter.insertAllCouponVanStock(coupon_listtable);

                Intent intent = new Intent(CouponsNewActivity.this, CouponReturnNewActivity.class);
                startActivity(intent);
            }
        });

    }
    private void cast() {

        albView = findViewById(R.id.abl_customer_selection);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlBack = albView.findViewById(R.id.rl_back);
        ll_coupon_collection = findViewById(R.id.ll_coupon_collection);
        ll_coupon_in_hand = findViewById(R.id.ll_coupon_in_hand);
        ll_coupon_return = findViewById(R.id.ll_coupon_return);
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