package com.product.sfa.customer.customeroperation.customercoupon;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;

import java.util.ArrayList;

public class CouponIssuingLeafActivity extends AppCompact {
    ImageView ivBack,ivClear;
    RelativeLayout rlTitle,rlBack;
    TextView tvBookName,tvItemName, tvActivityTitle, tvNoData;
    EditText etSearch;
    View albView;

    private ArrayList<CustomerCouponDatamodel> item_list = new ArrayList<>();
    private com.product.sfa.customer.customeroperation.customercoupon.CouponIssuingLeafAdapter couponIssuingLeafAdapter;
    private RecyclerView rvItems;
    Animation fadeInAnimation;
    private String item_name,cpmId,cpmName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_coupon_issuing_leaf);
            cast();
            getIntentValues();
            initValuesToViews();
            initRecyclerView();
            listener();
            tvItemName.setText(item_name);
            tvBookName.setText(cpmName);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("CpmID")) {
            cpmId = getIntent().getStringExtra("CpmID");
            cpmName = getIntent().getStringExtra("CpmName");
            item_name = getIntent().getStringExtra("ItemName");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_Coupon_intent));
        }
    }
    private void listener() {
        try {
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
                        couponIssuingLeafAdapter.updateList(filterSearch(editable.toString().toLowerCase()));
                    } else {
                        couponIssuingLeafAdapter.updateList(item_list);
                        ivClear.setVisibility(View.INVISIBLE);

                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    public ArrayList<CustomerCouponDatamodel> filterSearch(String searchKey) {
        ArrayList<CustomerCouponDatamodel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            CustomerCouponDatamodel model = item_list.get(i);
            if (model.getCouponName().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void initRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            couponIssuingLeafAdapter = new CouponIssuingLeafAdapter(this, item_list);
            rvItems.setAdapter(couponIssuingLeafAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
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
        tvActivityTitle.setText(R.string.coupon_leaf);
    }
    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvItemName = findViewById(R.id.tv_item_name);
            tvBookName = findViewById(R.id.tv_book_name);
            tvNoData = findViewById(R.id.tv_nodata_loadin_details);
            rlTitle = albView.findViewById(R.id.rl_title);
            etSearch = findViewById(R.id.et_search);
            ivClear = findViewById(R.id.iv_clear);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
}