package com.product.sfa.inventory.coupons.copuonReturn;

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
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BookDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTempTableAdapter;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CouponReturnDetailActivity extends AppCompact implements SerialListener,CouponReturnBookDetailAdapter.OnCheckedCountChangeListener {
    ImageView ivBack;
    RelativeLayout rlTitle, rlReason, rlBack;
    TextView tvItemName, tvActivityTitle, tvInHand, tvRet, tvNoData,tvAdjQty,tvOffloadQty;
    View albView;
    Button btnDone;
    public ProgressBar progressBar;
    String Checked  = "Y";
    ImageView iv_un_checked;
    ImageView ivImage;
    private ArrayList<CouponCollectionDataModel> coupon_list = new ArrayList<>();
    private ArrayList<SerialArrayList> item_list = new ArrayList<>();
    private CouponReturnBookDetailAdapter couponReturnDetailAdapter;
    private RecyclerView rvItems;
    private String cphId, index,cpdID,cpmId,bookName, inHand,ret,adj,offloadQty,Sys,CpmImage;
    Animation fadeInAnimation;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_coupon_return_detail);
        BookDetailsTableAdapter.init(this);
        CouponVanStockTableAdapter.init(this);
        CouponVanStockTempTableAdapter.init(this);
        cast();
        getIntentValues();
        initValuesToViews();
        initCouponReturnDetailRecyclerView();
        listener();
        getDetailData();
        } catch (Exception ex) {
            ex.printStackTrace();
            }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("CpmID")) {
            //cphId = getIntent().getStringExtra("CphID");
            cpmId = getIntent().getStringExtra("CpmID");
            //cpdID = getIntent().getStringExtra("CpdID");
            index = getIntent().getStringExtra("Index");
            bookName = getIntent().getStringExtra("CpmName");
            CpmImage = getIntent().getStringExtra("CpmImage");
            inHand = getIntent().getStringExtra("Sys");
            ret = getIntent().getStringExtra("Coll");
            adj = getIntent().getStringExtra("adj");
            offloadQty = getIntent().getStringExtra("offloadQty");
            Sys = getIntent().getStringExtra("Sys");


        } else {
            throw new RuntimeException("No Coupon has been send via intent");
        }
    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
//        cphId = savedInstanceState.getString("CphID");
        cpmId = savedInstanceState.getString("CpmID");
//        cpdID = savedInstanceState.getString("CpdID");
        index = getIntent().getStringExtra("Index");
        bookName = getIntent().getStringExtra("CpmName");
        CpmImage = getIntent().getStringExtra("CpmImage");
        inHand = getIntent().getStringExtra("Sys");
        ret = getIntent().getStringExtra("Coll");
        adj = getIntent().getStringExtra("adj");
        offloadQty = getIntent().getStringExtra("offloadQty");
        Sys = getIntent().getStringExtra("Sys");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
//        outState.putString("CphID", cphId);
        outState.putString("CpmID", cpmId);
//        outState.putString("CpdID", cpdID);
        outState.putString("Index", index);
        outState.putString("CpmName", bookName);
        outState.putString("CpmImage", CpmImage);
        outState.putString("Sys", inHand);
        outState.putString("Coll", ret);
        outState.putString("adj", adj);
        outState.putString("offloadQty", offloadQty);
        outState.putString("Sys", Sys);

    }
    protected void onResume() {
        super.onResume();

        //setInitData();
    }
    private void getDetailData() {
        coupon_list.clear();
        ArrayList<CouponCollectionDataModel> coupon_listtable = CouponVanStockTempTableAdapter.getAllVanStockDetailsNameById(cpmId);
        boolean allChecked = true;

        for (CouponCollectionDataModel data : coupon_listtable) {
            coupon_list.add(data);
            if (!"Y".equals(data.getIs_checked())) {
                allChecked = false;
            }
        }

        updateCheckAllState(allChecked);
        couponReturnDetailAdapter.notifyDataSetChanged();
    }

    private void updateCheckAllState(boolean allChecked) {
        iv_un_checked.setImageDrawable(getDrawable(allChecked ? R.drawable.checked : R.drawable.unchecked));
    }

    @Override
    public void SerialDataupdate(int pos, String bookid, String status) {
//        if(status.equals("Offload")){
//            BookDetailsTableAdapter.updateBookCheckedStatusUpdate(bookid, "N","N","Y");
//            CouponVanStockTempTableAdapter.updateBookCheckedStatusUpdate(bookid, "N","N","Y");
//
//        }else if(status.equals("Adjust")){
//            BookDetailsTableAdapter.updateBookCheckedStatusUpdate(bookid, "N","Y","N");
//            CouponVanStockTempTableAdapter.updateBookCheckedStatusUpdate(bookid, "N","Y","N");
//        }else {
//            BookDetailsTableAdapter.updateBookCheckedStatusUpdate(bookid, "Y","N","N");
//            CouponVanStockTempTableAdapter.updateBookCheckedStatusUpdate(bookid, "Y","N","N");
//        }
//        checkedCount();
    }

    private void checkedCount() {
        int checkedCount = 0;

        for (CouponCollectionDataModel model : coupon_list) {
            if ("Y".equals(model.getIs_checked())) {
                checkedCount++;
            }
        }

        tvRet.setText(String.valueOf(checkedCount));
        updateCheckAllState(checkedCount == coupon_list.size());
    }

    private void listener() {
        try{
        rlBack.setOnClickListener(view -> finish());
        btnDone.setOnClickListener(view -> saveDataAndFinish());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void saveDataAndFinish() {
        try{
        for (CouponCollectionDataModel model : coupon_list) {
//            CouponVanStockTempTableAdapter.udateChecked(model.getIs_checked(), model.getCpb_BookNumber());
            CouponVanStockTempTableAdapter.updateBookCheckedStatusUpdate(model.getCpb_ID(),model.getIs_checked(),model.getAdjChecked(),model.getOffloadChecked());
//            BookDetailsTableAdapter.updateBookCheckedStatusUpdate(model.getCpb_ID(), model.getIs_checked(),model.getAdjChecked(),model.getOffloadChecked());

        }

        Intent resultIntent = new Intent();
        resultIntent.putExtra("CpmID", cpmId);
        resultIntent.putExtra("CpmName", bookName);
        resultIntent.putExtra("Index", index);
        resultIntent.putExtra("Sys", tvInHand.getText().toString());
        resultIntent.putExtra("Coll", tvRet.getText().toString());
        resultIntent.putExtra("offLoad", tvOffloadQty.getText().toString());
        resultIntent.putExtra("adjQty", tvAdjQty.getText().toString());
        setResult(RESULT_OK, resultIntent);
        finish();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void initCouponReturnDetailRecyclerView() {
        rvItems = findViewById(R.id.rv_items);
        rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        couponReturnDetailAdapter = new CouponReturnBookDetailAdapter(this, coupon_list,this);
        rvItems.setAdapter(couponReturnDetailAdapter);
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
        try{
        tvActivityTitle.setText(R.string.coupon_return_detail);
        tvInHand.setText(Sys);
        tvRet.setText(ret);
        tvAdjQty.setText(adj);
        tvOffloadQty.setText(offloadQty);
        if(!CpmImage.equals("")) {
            Picasso.get().load(CpmImage).into(ivImage);
        }else {
            ivImage.setImageDrawable(getResources().getDrawable(R.drawable.image,null) );

        }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvInHand = findViewById(R.id.tv_qty);
        tvNoData = findViewById(R.id.tv_nodata_loadin_details);
        tvRet = findViewById(R.id.coll_qty);
        iv_un_checked = findViewById(R.id.iv_must_sell);
        btnDone = findViewById(R.id.btn_confirm_loadin_details);
        rlTitle = albView.findViewById(R.id.rl_title);
        rlReason = findViewById(R.id.rl_reason_serial);
        tvAdjQty = findViewById(R.id.tv_adj_qty);
        tvOffloadQty = findViewById(R.id.tv_offload_qty);
        ivImage = findViewById(R.id.iv_item);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        progressBar = new ProgressBar(this);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
//    @Override
//    public void SerialDataupdate(int pos, String bookid,String status) {
//        BookDetailsTableAdapter.updateBookCheckedStatus(bookid,status);
//
//        checkedCount();
//    }

    @Override
    public void delete(int pos) {

    }

    @Override
    public void onCheckedCountChange(int inHandCount, int adjustCount, int offloadCount) {
        tvRet.setText(String.valueOf(inHandCount));
        tvAdjQty.setText(String.valueOf(adjustCount));
        tvOffloadQty.setText(String.valueOf(offloadCount));
    }

}