package com.product.sfa.actionhistory.ahCouponIssuing;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customercoupon.CouponIssuingDetailAdapter;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.AHBookLeafLoadinDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AHBookLoadinDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AHIssuedCouponDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafTempCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookTempCustomerDetailsTableAdapter;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class IssuedCouponBookDetailAHActivity extends AppCompatActivity {

    ImageView ivBack, ivSearch, ivClear,ivImage;
    RelativeLayout rlTitle, rlReason,rlBack;
    TextView tvIssuedqty,tvAmount,tvItemName,tvPrice,tvqty, tvActivityTitle, tvNoData;
    View albView;
    int LeafCount = 0;
    EditText etSearch;
    Button btnDone;
    String Checked  = "N",amount,cih_Id,cpm_code;
    ImageView iv_un_checked;
    private ArrayList<SerialArrayList> coupon_list = new ArrayList<>();
    private ArrayList<CustomerCouponDatamodel> item_list = new ArrayList<>();
    private ArrayList<SerialLeafArrayList> StockList = new ArrayList<>();
    private IssuedCouponBookDetailAdapter couponIssuingDetailAdapter;
    private RecyclerView rvItems;
    Animation fadeInAnimation;
    private String index,cpmId,cpmName, qty,price,customer_id,CpmImage,CpmName;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_issued_coupon_book_detail_ahactivity);
            AHIssuedCouponDetailsTableAdapter.init(this);
            cast();
            getIntentValues();
            initValuesToViews();
            initIssuingRecyclerView();
            listener();
    //        setInitData();
    //        tvPrice.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(price)));

            tvAmount.setText(amount);
            tvIssuedqty.setText(qty);
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("cih_Id")) {
//            cpmId = getIntent().getStringExtra("CpmID");
//            index = getIntent().getStringExtra("Index");
//            cpmName = getIntent().getStringExtra("CpmName");
//            CpmImage = getIntent().getStringExtra("CpmImage");
            qty = getIntent().getStringExtra("Qty");
            CpmName = getIntent().getStringExtra("CpmName");
            cpm_code = getIntent().getStringExtra("cpm_code");
            amount = getIntent().getStringExtra("amount");
            cih_Id = getIntent().getStringExtra("cih_Id");


        } else {
            throw new RuntimeException(getResources().getString(R.string.No_Coupon_intent));
        }
    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        qty = getIntent().getStringExtra("Qty");
        cpm_code = getIntent().getStringExtra("cpm_code");
        amount = getIntent().getStringExtra("amount");
        cih_Id = getIntent().getStringExtra("cih_Id");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("Qty", qty);
        outState.putString("cpm_code", cpm_code);
        outState.putString("amount", amount);
        outState.putString("cih_Id", cih_Id);

    }

    @Override
    protected void onResume() {
        super.onResume();
        getDetailData();
    }
    private void getDetailData() {
        try{
            item_list.clear();
            ArrayList<SerialArrayList> itemList = new ArrayList<>();

    //        boolean allChecked = true;
            itemList.addAll(AHIssuedCouponDetailsTableAdapter.getAllBookDetailsDataByID(cih_Id,cpm_code));
            for (int i = 0; i < itemList.size(); i++) {
                SerialArrayList model = new SerialArrayList();
                model.setCpb_BookNumber(itemList.get(i).getCpb_BookNumber());
                model.setCpb_Cph_ID(itemList.get(i).getCpb_Cph_ID());
                model.setCpm_Code(itemList.get(i).getCpm_Code());
                model.setCpm_NoOfLeaf(itemList.get(i).getCpm_NoOfLeaf());

                coupon_list.add(model);

    //            if (!"Y".equals(itemList.get(i).getIsChecked())) {
    //                allChecked = false;
    //            }
            }

    //        if (allChecked) {
    //            iv_un_checked.setImageDrawable(getDrawable(R.drawable.checked));
    //        } else {
    //            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unchecked));
    //        }

            couponIssuingDetailAdapter.notifyDataSetChanged();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    @Override
    public void onBackPressed() {
        finish();
    }
    private void listener() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
            });
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                        couponIssuingDetailAdapter.updateList(filterSearch(editable.toString().toLowerCase()));
                    } else {
                        couponIssuingDetailAdapter.updateList(coupon_list);
                        ivClear.setVisibility(View.INVISIBLE);

                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    public ArrayList<SerialArrayList> filterSearch(String searchKey) {
        ArrayList<SerialArrayList> list = new ArrayList<>();
        for (int i = 0; i < coupon_list.size(); i++) {
            SerialArrayList model = coupon_list.get(i);
            if (model.getCpb_BookNumber().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void initIssuingRecyclerView() {
        rvItems = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        couponIssuingDetailAdapter = new IssuedCouponBookDetailAdapter(this, coupon_list);
        rvItems.setAdapter(couponIssuingDetailAdapter);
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
        tvActivityTitle.setText(R.string.issued_coupons);
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        rlReason = findViewById(R.id.rl_reason_serial);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        iv_un_checked = findViewById(R.id.iv_must_sell);
        tvPrice = findViewById(R.id.tv_price);
        tvIssuedqty = findViewById(R.id.coll_qty);
        tvAmount = findViewById(R.id.amt);
        ivSearch = albView.findViewById(R.id.iv_search);
        etSearch = findViewById(R.id.tv_search);
        ivClear = findViewById(R.id.iv_clear);
        ivImage = findViewById(R.id.iv_item);
        tvNoData = findViewById(R.id.tv_nodata_loadin_details);
        btnDone = findViewById(R.id.btn_confirm_loadin_details);
        rlTitle = albView.findViewById(R.id.rl_title);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        languageManager = new LanguageManager(this);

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