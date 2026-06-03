package com.product.sfa.inventory.coupons.couponCollection.couponcollectionnew;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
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
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionBookLeafAdapter;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BookLeafDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafLoadinDetailsTableAdapter;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class NewCouponCollectionBookLeafListActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners{


    ImageView ivBack;
    Button btndone;
    RelativeLayout rlTitle, rlBack;
    TextView tvActivityTitle, tvNoData,tvCouponName,tvBookName,tvLeafCount;
    View albView;
    public ProgressBar progressBar;
    private ArrayList<SerialLeafArrayList> item_list = new ArrayList<>();
    private ArrayList<SerialLeafArrayList> StockList = new ArrayList<>();
    private NewCouponCollectionBookLeafListAdapter couponLeafAdapter;
    private RecyclerView rvItems;
    ImageView  ivSearch, ivClear,ivImage;
    EditText etSearch;
    int LeafCount;
    Animation fadeInAnimation;
    LanguageManager languageManager;
    String CpbID,booknumber,CpmName,CpmImage,CpmCode;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            BookLeafDetailsTableAdapter.init(this);
            BookLeafLoadinDetailsTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_new_coupon_collection_book_leaf_list);
            cast();
            getIntentValues();
            initValuesToViews();
            listener();
            initCouponLeafDetailRecyclerView();
            getDetailData();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("CpbID")) {

            CpbID = getIntent().getStringExtra("CpbID");
            booknumber = getIntent().getStringExtra("booknumber");
            CpmName = getIntent().getStringExtra("CpmName");
            CpmImage = getIntent().getStringExtra("CpmImage");
            CpmCode = getIntent().getStringExtra("CpmCode");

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
        CpmImage = savedInstanceState.getString("CpmImage");
        CpmCode = savedInstanceState.getString("CpmCode");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("CpbID", CpbID);
        outState.putString("booknumber", booknumber);
        outState.putString("CpmName", CpmName);
        outState.putString("CpmImage", CpmImage);
        outState.putString("CpmCode", CpmCode);
    }


    @Override
    protected void onResume() {
        super.onResume();
//        getDetailData();
    }


    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
    private void getDetailData(){
        try{
            StockList.addAll(BookLeafLoadinDetailsTableAdapter.getAllBookLeafDetailsDataByID(CpbID));
            Log.d("fooo", String.valueOf(StockList));
            LeafCount = StockList.size();
            for (int i = 0; i < StockList.size(); i++) {
                SerialLeafArrayList list = new SerialLeafArrayList();
                list.setCbl_LeafNumber(StockList.get(i).getCbl_LeafNumber());
                item_list.add(list);
                Log.d("fooo12345", item_list.get(i).getCbl_LeafNumber());

            }
            tvLeafCount.setText(String.valueOf(LeafCount));
            Log.d("LeafCount", String.valueOf(LeafCount));
            couponLeafAdapter.notifyDataSetChanged();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void cast() {
        try{
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvBookName = findViewById(R.id.tv_book_name);
             tvCouponName= findViewById(R.id.tv_coupon_name);
            tvLeafCount = findViewById(R.id.tv_leafletcount);
            ivSearch = albView.findViewById(R.id.iv_search);
            etSearch = findViewById(R.id.tv_search);
            ivClear = findViewById(R.id.iv_clear);
            btndone = findViewById(R.id.btn_confirm_good_stock);
            tvNoData = findViewById(R.id.tv_nodata_loadin_details);
            rlTitle = albView.findViewById(R.id.rl_title);
            ivImage = findViewById(R.id.img_couponimage);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void initValuesToViews() {
        btndone.setText(getResources().getString(R.string.done));
        tvActivityTitle.setText(getResources().getString(R.string.coupon_collection)
                +"-"+getResources().getString(R.string.Leaflets));
        tvCouponName.setText(CpmCode+" - "+CpmName);
        tvBookName.setText(booknumber);
        if(!CpmImage.equals("")) {
            Picasso.get().load(CpmImage).into(ivImage);
        }else {
            ivImage.setImageDrawable(getResources().getDrawable(R.drawable.image,null) );

        }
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
            btndone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void initCouponLeafDetailRecyclerView() {
        rvItems = findViewById(R.id.rv_couponitems);
        setCustomerLayoutManager();
        couponLeafAdapter = new NewCouponCollectionBookLeafListAdapter(this, item_list);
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