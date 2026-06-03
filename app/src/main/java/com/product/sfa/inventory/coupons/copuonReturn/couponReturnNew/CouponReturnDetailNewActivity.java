package com.product.sfa.inventory.coupons.copuonReturn.couponReturnNew;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.copuonReturn.SerialListener;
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

public class CouponReturnDetailNewActivity extends AppCompact implements SerialListener, CouponReturnBookDetailNewAdapter.OnCheckedCountChangeListener {
    ImageView ivBack;
    RelativeLayout rlTitle, rlBack,rlClear;
    TextView tvActivityTitle, tvInHand, tvRet, tvNoData,tvAdjQty,tvOffloadQty,tvCouponCode,tvCouponName;
    View albView,detailFooter;
    Button btnDone;
    EditText etSearch;
    public ProgressBar progressBar;
    String Checked  = "Y";
    ImageView iv_un_checked;
    ImageView ivImage;
    private ArrayList<CouponCollectionDataModel> coupon_list = new ArrayList<>();
    private ArrayList<SerialArrayList> item_list = new ArrayList<>();
    private CouponReturnBookDetailNewAdapter couponReturnDetailAdapter;
    private RecyclerView rvItems;
    private String CpmCode, index,cpdID,cpmId,bookName, inHand,ret,adj,offloadQty,Sys,CpmImage;
    Animation fadeInAnimation;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_coupon_return_detail_new);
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
            cpmId = getIntent().getStringExtra("CpmID");
            index = getIntent().getStringExtra("Index");
            bookName = getIntent().getStringExtra("CpmName");
            CpmImage = getIntent().getStringExtra("CpmImage");
            inHand = getIntent().getStringExtra("Sys");
            ret = getIntent().getStringExtra("Coll");
            adj = getIntent().getStringExtra("adj");
            offloadQty = getIntent().getStringExtra("offloadQty");
            Sys = getIntent().getStringExtra("Sys");
            CpmCode = getIntent().getStringExtra("CpmCode");


        } else {
            throw new RuntimeException("No Coupon has been send via intent");
        }
    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cpmId = savedInstanceState.getString("CpmID");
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
        outState.putString("CpmID", cpmId);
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
//        iv_un_checked.setImageDrawable(getDrawable(allChecked ? R.drawable.checked : R.drawable.unchecked));
    }

    @Override
    public void SerialDataupdate(int pos, String bookid, String status) {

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
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                if (etSearch.getText().length() > 0) {
                    rlClear.setVisibility(View.VISIBLE);
                } else {
                    rlClear.setVisibility(View.INVISIBLE);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {
                couponReturnDetailAdapter.updateList(filter(editable.toString().toLowerCase()));
                if (etSearch.getText().length() > 0) {
                    rlClear.setVisibility(View.VISIBLE);
                } else {
                    rlClear.setVisibility(View.INVISIBLE);
                }
            }

        });
        rlClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    public ArrayList<CouponCollectionDataModel> filter(String searchKey) {
        ArrayList<CouponCollectionDataModel> list = new ArrayList<>();
        for (int i = 0; i < coupon_list.size(); i++) {
            CouponCollectionDataModel model = coupon_list.get(i);
            if (model.getCpb_BookNumber().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void saveDataAndFinish() {
        try{
        for (CouponCollectionDataModel model : coupon_list) {
            CouponVanStockTempTableAdapter.updateBookCheckedStatusUpdate(model.getCpb_ID(),model.getIs_checked(),model.getAdjChecked(),model.getOffloadChecked());

        }

        Intent resultIntent = new Intent();
        resultIntent.putExtra("CpmID", cpmId);
        resultIntent.putExtra("CpmName", bookName);
        resultIntent.putExtra("Index", index);
        resultIntent.putExtra("Sys", tvInHand.getText().toString());
        resultIntent.putExtra("offLoad", tvOffloadQty.getText().toString());
        resultIntent.putExtra("adjQty", tvAdjQty.getText().toString());
        setResult(RESULT_OK, resultIntent);
        finish();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void initCouponReturnDetailRecyclerView() {
        rvItems = findViewById(R.id.rv_couponitems);
        rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        couponReturnDetailAdapter = new CouponReturnBookDetailNewAdapter(this, coupon_list,this);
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
        tvCouponCode.setText(CpmCode);
        tvCouponName.setText(bookName);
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
        iv_un_checked = findViewById(R.id.iv_must_sell);
        btnDone = findViewById(R.id.btn_confirm_loadin_details);
        rlTitle = albView.findViewById(R.id.rl_title);
        tvCouponCode = findViewById(R.id.tv_coupon_code);
        tvCouponName = findViewById(R.id.tv_coupon_name);
        ivImage = findViewById(R.id.iv_item);
            detailFooter = findViewById(R.id.footerLayout);
            tvOffloadQty = detailFooter.findViewById(R.id.tv_offload_qty);
            tvAdjQty = detailFooter.findViewById(R.id.tv_adj_qty);
            btnDone = detailFooter.findViewById(R.id.btn_done_coupon_return_detail);
            etSearch = findViewById(R.id.et_search_coupon_return);
            rlClear = findViewById(R.id.rl_clear);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        progressBar = new ProgressBar(this);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }


    @Override
    public void delete(int pos) {

    }

    @Override
    public void onCheckedCountChange(int inHandCount, int adjustCount, int offloadCount) {
        tvAdjQty.setText(String.valueOf(adjustCount));
        tvOffloadQty.setText(String.valueOf(offloadCount));
    }

}