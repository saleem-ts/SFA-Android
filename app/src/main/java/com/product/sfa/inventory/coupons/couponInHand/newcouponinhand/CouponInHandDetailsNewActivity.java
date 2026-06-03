package com.product.sfa.inventory.coupons.couponInHand.newcouponinhand;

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

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.CouponRedeemDataModel;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;
import com.product.sfa.inventory.coupons.couponInHand.CouponInHandDetailAdapter;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.BookLeafDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTableAdapter;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class CouponInHandDetailsNewActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners{



    ImageView ivBack;
    RelativeLayout rlTitle, rlBack;
    TextView tvCouponcode,tvCouponName,tvQty, tvActivityTitle, tvNoData;
    View albView;
    Button btnDone;
    int LeafCount = 0;
    ImageView ivImage;
    private ArrayList<CouponCollectionDataModel> coupon_list = new ArrayList<>();
    private ArrayList<CouponRedeemDataModel> item_list = new ArrayList<>();
    private ArrayList<SerialLeafArrayList> StockList = new ArrayList<>();
    private CouponInHandDetailsNewAdapter couponInHandDetailAdapter;
    private RecyclerView rvItems;
    private String bookName,qty,CpmID,CpmName,CpmImage,CpmCode;
    Animation fadeInAnimation;
    ImageView  ivSearch, ivClear;
    EditText etSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            CouponVanStockTableAdapter.init(this);
            BookLeafDetailsTableAdapter.init(this);
            setContentView(R.layout.activity_coupon_in_hand_details_new);
            cast();
            getIntentValues();
            initValuesToViews();
            initCouponInHandDetailRecyclerView();
            listener();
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
        CouponInhandDetailData();
//        setInitData();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("CpmID")) {
            CpmID = getIntent().getStringExtra("CpmID");
            qty = getIntent().getStringExtra("Quantity");
            CpmName = getIntent().getStringExtra("CpmName");
            CpmCode = getIntent().getStringExtra("CpmCode");
            CpmImage = getIntent().getStringExtra("CpmImage");
        } else {
            throw new RuntimeException("No Coupon Book  has been send via intent");
        }
    }
    private void CouponInhandDetailData() {
        try{
            ArrayList<CouponCollectionDataModel> coupon_listtable = new ArrayList<>();
            coupon_list.clear();
            coupon_listtable.addAll(CouponVanStockTableAdapter.getAllVanStockDetailsNameById(CpmID));
            for (int i = 0; i < coupon_listtable.size(); i++) {
                CouponCollectionDataModel model = new CouponCollectionDataModel();
                model.setCpb_BookNumber(coupon_listtable.get(i).getCpb_BookNumber());
                model.setQty(coupon_listtable.get(i).getQty());
                model.setIs_checked(coupon_listtable.get(i).getIs_checked());
                model.setCpm_Name(coupon_listtable.get(i).getCpm_Name());
                model.setCpb_ID(coupon_listtable.get(i).getCpb_ID());
                model.setCpm_Image(coupon_listtable.get(i).getCpm_Image());
                model.setCpm_Code(coupon_listtable.get(i).getCpm_Code());
                StockList.clear();
                StockList.addAll(BookLeafDetailsTableAdapter.getAllBookLeafDetailsDataByID(coupon_listtable.get(i).getCpb_ID()));
                LeafCount = StockList.size();
                model.setLeaf_count(String.valueOf(LeafCount));
                coupon_list.add(model);
            }
            couponInHandDetailAdapter.notifyDataSetChanged();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }



    private void listener() {
        try{
            btnDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });
            rlBack.setOnClickListener(view -> {
//            Intent intent = new Intent(CouponInHandDetailActivity.this, CouponInHandActivity.class);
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
                        ivClear.setVisibility(View.VISIBLE);
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                        couponInHandDetailAdapter.updateList(filterSearch(editable.toString().toLowerCase()));
                    } else {
                        couponInHandDetailAdapter.updateList(coupon_list);
                        ivClear.setVisibility(View.INVISIBLE);

                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    public ArrayList<CouponCollectionDataModel> filterSearch(String searchKey) {
        ArrayList<CouponCollectionDataModel> list = new ArrayList<>();
        for (int i = 0; i < coupon_list.size(); i++) {
            CouponCollectionDataModel model = coupon_list.get(i);
            if (model.getCpb_BookNumber().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }


    private void initCouponInHandDetailRecyclerView() {
        rvItems = findViewById(R.id.rv_couponitems);
        setCustomerLayoutManager();
        couponInHandDetailAdapter = new CouponInHandDetailsNewAdapter(this, coupon_list,CpmName);
        rvItems.setAdapter(couponInHandDetailAdapter);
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
            tvActivityTitle.setText(R.string.coupon_inhand_detail);
            btnDone.setText(getResources().getString(R.string.done));
            tvCouponcode.setText(CpmCode);
            tvCouponName.setText(CpmName);
            tvQty.setText(qty);
            if(!CpmImage.equals("")) {
                Picasso.get().load(CpmImage).into(ivImage);
            }else {
                ivImage.setImageDrawable(getResources().getDrawable(R.drawable.image,null) );

            }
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
            tvCouponcode = findViewById(R.id.tv_coupon_code);
            tvCouponName = findViewById(R.id.tv_coupon_name);
            tvQty = findViewById(R.id.tv_qty);
            tvNoData = findViewById(R.id.tv_nodata_loadin_details);
            btnDone = findViewById(R.id.btn_confirm_good_stock);

            etSearch = findViewById(R.id.tv_search);
            ivClear = findViewById(R.id.iv_clear);
            ivImage = findViewById(R.id.img_couponimage);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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
}