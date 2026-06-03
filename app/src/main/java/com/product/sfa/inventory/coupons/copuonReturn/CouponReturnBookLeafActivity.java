package com.product.sfa.inventory.coupons.copuonReturn;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BookLeafDetailsTableAdapter;

import java.util.ArrayList;

public class CouponReturnBookLeafActivity extends AppCompatActivity {
    ImageView ivBack;
    RelativeLayout rlTitle, rlBack;
    TextView tvActivityTitle, tvNoData,tvCouponName,tvBookName;
    View albView;
    public ProgressBar progressBar;
    private ArrayList<SerialLeafArrayList> item_list = new ArrayList<>();
    private ArrayList<SerialLeafArrayList> StockList = new ArrayList<>();
    private CouponReturnBookLeafAdapter couponLeafAdapter;
    private RecyclerView rvItems;
    ImageView  ivSearch, ivClear;
    EditText etSearch;
    Animation fadeInAnimation;
    LanguageManager languageManager;
    String CpbID,booknumber,CpmName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        BookLeafDetailsTableAdapter.init(this);
        setContentView(R.layout.activity_coupon_return_book_leaf);
        cast();
        getIntentValues();
        initValuesToViews();
        listener();
        initCouponLeafDetailRecyclerView();
        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("CpbID")) {

            CpbID = getIntent().getStringExtra("CpbID");
            booknumber = getIntent().getStringExtra("booknumber");
            CpmName = getIntent().getStringExtra("CpmName");

        } else {
            throw new RuntimeException("No Coupon has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        CpbID = savedInstanceState.getString("CpbID");
        booknumber = savedInstanceState.getString("booknumber");
        CpmName = savedInstanceState.getString("CpmName");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("CpbID", CpbID);
        outState.putString("booknumber", booknumber);
        outState.putString("CpmName", CpmName);
    }


    @Override
    protected void onResume() {
        super.onResume();
        getDetailData();
    }


    @Override
    public void onBackPressed() {
        finish();
    }
    private void getDetailData(){
        try{
        StockList.addAll(BookLeafDetailsTableAdapter.getAllBookLeafDetailsDataByID(CpbID));
        for (int i = 0; i < StockList.size(); i++) {
            SerialLeafArrayList list = new SerialLeafArrayList();
            list.setCbl_LeafNumber(StockList.get(i).getCbl_LeafNumber());
            item_list.add(list);

        }
        couponLeafAdapter.notifyDataSetChanged();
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
        tvCouponName = findViewById(R.id.tv_item_name);
        tvBookName = findViewById(R.id.tv_book_name);
        ivSearch = albView.findViewById(R.id.iv_search);
        etSearch = findViewById(R.id.tv_search);
        ivClear = findViewById(R.id.iv_clear);
        tvNoData = findViewById(R.id.tv_nodata_loadin_details);
        rlTitle = albView.findViewById(R.id.rl_title);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }
    private void initValuesToViews() {

        tvActivityTitle.setText(R.string.Book_Leaf_Details);
        tvCouponName.setText(booknumber);
        tvBookName.setText(CpbID);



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
                    couponLeafAdapter.updateList(filterSearch(editable.toString().toLowerCase()));
                } else {
                    couponLeafAdapter.updateList(item_list);
                    ivClear.setVisibility(View.INVISIBLE);

                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }
    private void initCouponLeafDetailRecyclerView() {
        rvItems = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        couponLeafAdapter = new CouponReturnBookLeafAdapter(this, item_list);
        rvItems.setAdapter(couponLeafAdapter);
    }

    public ArrayList<SerialLeafArrayList> filterSearch(String searchKey) {
        ArrayList<SerialLeafArrayList> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            SerialLeafArrayList model = item_list.get(i);
            if (model.getCbl_LeafNumber().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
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
}