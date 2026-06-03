package com.product.sfa.customer.customeroperation.customercoupon;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.BookCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafCustomerDetailsTableAdapter;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerActiveCouponDetailsActivity extends AppCompact {

    ImageView ivBack,ivImage;
    RelativeLayout rlTitle, rlBack;
    TextView tvActivityTitle, tvNoData, tvCouponName, tvBookName, tvLeafCount;
    View albView;
    public ProgressBar progressBar;
    private RecyclerView rvItems;
    private ArrayList<SerialLeafArrayList> coupon_list = new ArrayList<>();
    ArrayList<CouponCollectionDataModel> coupon_listtable = new ArrayList<>();
    private ArrayList<SerialLeafArrayList> item_list = new ArrayList<>();
    private CustomerActiveCouponDetailsAdapter couponLeafAdapter;
    String CpmId, customer_id,couponname,CpmImg;

    Spinner customerSpinner;
    SpinnerAdapter spinnerAdapterCustomer;
    ArrayList<SpinnerDataModel> customerList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            BookLeafCustomerDetailsTableAdapter.init(this);
            BookCustomerDetailsTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_customer_active_coupon_details);
            cast();
            getIntentValues();
            initValuesToViews();
            lisners();
            CouponActiveDetailData();
            initCouponLeafDetailRecyclerView();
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
    private  void initValuesToViews(){
        try {
            tvActivityTitle.setText(getResources().getString(R.string.Active_Coupon_Details));
            tvCouponName.setText(couponname);
            if (!CpmImg.equals("")) {
                Picasso.get().load(CpmImg).into(ivImage);
            } else {
                ivImage.setImageDrawable(getResources().getDrawable(R.drawable.image, null));

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvCouponName = findViewById(R.id.tv_item_name);
            ivImage = findViewById(R.id.iv_item);
            customerSpinner = findViewById(R.id.sp_couponbook);
            customerList = new ArrayList<>();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("CpmId")) {

            CpmId = getIntent().getStringExtra("CpmId");
            Log.d("ccccc",CpmId);
            customer_id = getIntent().getStringExtra("customer_id");
            couponname = getIntent().getStringExtra("couponname");
            CpmImg = getIntent().getStringExtra("CpmImg");

        } else {
            throw new RuntimeException("No Coupon has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        CpmId = savedInstanceState.getString("CpmId");
        customer_id = savedInstanceState.getString("customer_id");
        couponname = savedInstanceState.getString("couponname");
        CpmImg = savedInstanceState.getString("CpmImg");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("CpbID", CpmId);
        outState.putString("booknumber", customer_id);
        outState.putString("couponname", couponname);
        outState.putString("CpmImg", CpmImg);
    }
    private void initCouponLeafDetailRecyclerView() {
        rvItems = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        couponLeafAdapter = new CustomerActiveCouponDetailsAdapter(this, item_list);
        rvItems.setAdapter(couponLeafAdapter);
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





    @Override
    public void onBackPressed() {
        finish();
    }


    private void CouponActiveDetailData() {
        try {
            customerList.clear();
            coupon_listtable.addAll(BookCustomerDetailsTableAdapter.getAllCouponBookforcustomerActive(customer_id, CpmId));
            SpinnerDataModel dataModel = new SpinnerDataModel();
            for (int i = 0; i < coupon_listtable.size(); i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                model.setName(coupon_listtable.get(i).getCpb_BookNumber());
                model.setId(coupon_listtable.get(i).getCpb_ID());
                customerList.add(model);
            }
            coupon_list.addAll(BookLeafCustomerDetailsTableAdapter.getAllBookDetailsDataByID(coupon_listtable.get(0).getCpb_ID()));
            for (int i = 0; i < coupon_list.size(); i++) {
                SerialLeafArrayList list = new SerialLeafArrayList();
                list.setCbl_LeafNumber(coupon_list.get(i).getCbl_LeafNumber());
                item_list.add(list);
            }
            spinnerAdapterCustomer = new SpinnerAdapter(CustomerActiveCouponDetailsActivity.this, customerList);
            customerSpinner.setAdapter(spinnerAdapterCustomer);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void lisners() {
        try {
            rlBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });

            customerSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    spinnerFilter(customerList.get(customerSpinner.getSelectedItemPosition()).getName(), customerList.get(customerSpinner.getSelectedItemPosition()).getId());
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void spinnerFilter(String Bookname, String bookId) {
        try {
            coupon_list.clear();
            item_list.clear();
            coupon_list.addAll(BookLeafCustomerDetailsTableAdapter.getAllBookDetailsDataByID(bookId));
            for (int i = 0; i < coupon_list.size(); i++) {
                SerialLeafArrayList list = new SerialLeafArrayList();
                list.setCbl_LeafNumber(coupon_list.get(i).getCbl_LeafNumber());
                item_list.add(list);

            }
            couponLeafAdapter.notifyDataSetChanged();
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


}


