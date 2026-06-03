package com.product.sfa.inventory.coupons.couponInHand.newcouponinhand;

import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponInHand.CouponInHandAdapter;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import java.util.ArrayList;

public class NewCouponinHandActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners {

    private NewCouponinHandAdapter couponInHandAdapter;
    private ArrayList<StockDataModel> coupon_handin_list=new ArrayList<>();
    private ArrayList<StockDataModel>StockList=new ArrayList<>();
    ImageView ivBack,ivClear;
    RelativeLayout rlTitle, rlBack;
    EditText etSearch;
    RecyclerView rv_items;
    TextView tvCouponInhandCount, tvActivityTitle, tvNoData,tvCouponCount;
    View albView;
    LanguageManager languageManager;

    double totalinhand=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            CouponVanStockTableAdapter.init(this);
            setContentView(R.layout.activity_new_couponin_hand);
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
        totalinhand=0;
        StockList=CouponVanStockTableAdapter.getAllVanstocknew();
        if(StockList.size()<=0)
            tvNoData.setVisibility(VISIBLE);
        for (int i = 0; i < StockList.size(); i++) {
            StockDataModel list = new StockDataModel();
            list.setItem_id(StockList.get(i).getItem_id());
            list.setQuantity(StockList.get(i).getQuantity());
            list.setItemCode(StockList.get(i).getItemCode());
            if(languageManager.getLang().equals("en"))
                list.setItemName(StockList.get(i).getItemName());
            else
                list.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(StockList.get(i).getItem_id()));
            list.setItemImg(StockList.get(i).getItemImg());
            totalinhand+=Double.parseDouble(list.getQuantity());
            coupon_handin_list.add(list);
        }
        tvCouponCount.setText(String.valueOf(StockList.size()));
        tvCouponInhandCount.setText(String.valueOf((int) totalinhand));
        if (couponInHandAdapter != null) {
            couponInHandAdapter.notifyDataSetChanged();
        }
    }

    private void initRecyclerView() {
        rv_items = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        couponInHandAdapter = new NewCouponinHandAdapter(this,coupon_handin_list);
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
        super.onBackPressed();
        finish();
    }


    private void listeners() {
        rlBack.setOnClickListener(view -> {
//            Intent intent = new Intent(CouponInHandActivity.this, CouponsActivity.class);
//            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
//            startActivity(intent);
            finish();
        });
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(VISIBLE);
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(VISIBLE);
                    couponInHandAdapter.updateList(filterSearch(editable.toString().toLowerCase()));
                } else {
                    couponInHandAdapter.updateList(coupon_handin_list);
                    ivClear.setVisibility(View.INVISIBLE);

                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
    }

    private void cast() {
        try{
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            etSearch = findViewById(R.id.tv_search);
            ivClear = findViewById(R.id.iv_clear);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvCouponInhandCount = findViewById(R.id.couponinhandcount);
            tvCouponCount = findViewById(R.id.tv_couponheadcount);
            tvNoData = findViewById(R.id.tv_nodata_coupon_home);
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
    public ArrayList<StockDataModel> filterSearch(String searchKey) {
        ArrayList<StockDataModel> list = new ArrayList<>();
        for (int i = 0; i < coupon_handin_list.size(); i++) {
            StockDataModel model = coupon_handin_list.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}