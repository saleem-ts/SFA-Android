package com.product.sfa.actionhistory.ahCouponReturn;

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
import com.product.sfa.inventory.coupons.copuonReturn.CouponReturnBookDetailAdapter;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.AHBookLeafLoadinDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AHBookLoadinDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AHReturnBookDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTempTableAdapter;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHCouponReturnBookDetailActivity extends AppCompatActivity {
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
    private AHCouponReturnBookDetailAdapter couponReturnDetailAdapter;
    private RecyclerView rvItems;
    private String cphId, index,cpdID,cpmId,bookName, inHand,ret,adj,offloadQty,Sys,CpmImage,crdId,CrhId,leafCount;
    Animation fadeInAnimation;
    LanguageManager languageManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahcoupon_return_book_detail);
            BookDetailsTableAdapter.init(this);
            CouponVanStockTableAdapter.init(this);
            CouponVanStockTempTableAdapter.init(this);
            cast();
            getIntentValues();
            initValuesToViews();
            initCouponReturnDetailRecyclerView();
            listener();
            getDetailData();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("CphID")) {
            cphId = getIntent().getStringExtra("CphID");
            cpmId = getIntent().getStringExtra("cpmId");
            crdId = getIntent().getStringExtra("crdId");
            CrhId = getIntent().getStringExtra("CrhId");
            index = getIntent().getStringExtra("Index");
            bookName = getIntent().getStringExtra("CpmName");
            CpmImage = getIntent().getStringExtra("CpmImage");
            Sys =getIntent().getStringExtra("Sys");
            adj =getIntent().getStringExtra("Adj");
            inHand = getIntent().getStringExtra("Coll");
            offloadQty = getIntent().getStringExtra("offloadQty");
            leafCount = getIntent().getStringExtra("leafCount");


        } else {
            throw new RuntimeException("No Coupon has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cphId = savedInstanceState.getString("CphID");
        cpmId = savedInstanceState.getString("CpmID");
        cpdID = savedInstanceState.getString("CpdID");
        index = getIntent().getStringExtra("Index");
        bookName = getIntent().getStringExtra("CpmName");
        CpmImage = getIntent().getStringExtra("CpmImage");
        inHand = getIntent().getStringExtra("Coll");
        adj = getIntent().getStringExtra("adj");
        offloadQty = getIntent().getStringExtra("offloadQty");
        Sys = getIntent().getStringExtra("Sys");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("CphID", cphId);
        outState.putString("CpmID", cpmId);
        outState.putString("CpdID", cpdID);
        outState.putString("Index", index);
        outState.putString("CpmName", bookName);
        outState.putString("CpmImage", CpmImage);
        outState.putString("Sys", Sys);
        outState.putString("Coll", inHand);
        outState.putString("adj", adj);
        outState.putString("offloadQty", offloadQty);
    }


    protected void onResume() {
        super.onResume();

        //setInitData();
    }

    private void getDetailData() {
        try{
            item_list.clear();
            ArrayList<SerialArrayList> itemList = new ArrayList<>();

            boolean allChecked = true;
            itemList.addAll(AHReturnBookDetailsTableAdapter.getAllBookDetailsDataByID(crdId));
            for (int i = 0; i < itemList.size(); i++) {
                SerialArrayList model = new SerialArrayList();
                model.setCrb_ID(itemList.get(i).getCrb_ID());
                model.setCrb_BookNumber(itemList.get(i).getCrb_BookNumber());
                model.setStatus(itemList.get(i).getStatus());
                model.setIsChecked(itemList.get(i).getIsChecked());
                model.setCrb_crd_ID(itemList.get(i).getCrb_crd_ID());
    //            StockList.clear();
    //            StockList.addAll(AHBookLeafLoadinDetailsTableAdapter.getAllBookLeafDetailsDataByID(itemList.get(i).getCpb_ID()));
    //            LeafCount = StockList.size();
    //            model.setLeafCount(String.valueOf(LeafCount));
    //            model.setHeaderstatus(status);
                item_list.add(model);

            }


            couponReturnDetailAdapter.notifyDataSetChanged();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void listener() {
        rlBack.setOnClickListener(view -> finish());

    }



    private void initCouponReturnDetailRecyclerView() {
        rvItems = findViewById(R.id.rv_items);
        rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        couponReturnDetailAdapter = new AHCouponReturnBookDetailAdapter(this, item_list,bookName,CpmImage,leafCount);
        rvItems.setAdapter(couponReturnDetailAdapter);
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.ah_Return_Coupon_detail);
        tvInHand.setText(inHand);
        tvAdjQty.setText(adj);
        tvOffloadQty.setText(offloadQty);
        if(!CpmImage.equals("")) {
            Picasso.get().load(CpmImage).into(ivImage);
        }else {
            ivImage.setImageDrawable(getResources().getDrawable(R.drawable.image,null) );

        }

    }

    private void cast() {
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
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(false)
                .show();
    }

}