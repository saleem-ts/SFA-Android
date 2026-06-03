package com.product.sfa.customer.customeroperation.customercoupon;

//import androidx.annotation.NonNull;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.GoodReturnHomeDynamic.DynamicArrayList;
import com.product.sfa.customer.customeroperation.salesjob.GoodReturnHomeDynamic.DynamicListener;
import com.product.sfa.inventory.coupons.CouponRedeemDataModel;
import com.product.sfa.inventory.coupons.CouponsAdapter;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BookCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafTempCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookTempCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerCouponHomeActivity extends AppCompact implements DynamicListener , CustomAlertDialog.OnAlertButtonClickListeners{
    TextView tvActivityTitle;
    RelativeLayout rlBack;
    View albView;
    RecyclerView rv_dynamic,rv_activecoupon;
    RelativeLayout rl_ActiveCoupon;
    RecyclerView.LayoutManager layoutManager;
    private ArrayList<DynamicArrayList> couponArrayLists = new ArrayList<>();
    private ArrayList<CustomerCouponDatamodel> activecoupon=new ArrayList<>();
    ArrayList<CouponCollectionDataModel> coupon_listtable = new ArrayList<>();
    CouponsAdapter dynamicCouponAdaptor;
    com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponHomeAdapter activecouponadapter;
    private boolean returnOptionsEnabled = true;
    private String customer_id, transaction_id;
    private ArrayList<CouponCollectionDataModel> coupon_list = new ArrayList<>();
    private ArrayList<CouponRedeemDataModel> item_list = new ArrayList<>();
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            CouponVanStockTableAdapter.init(this);
            BookLeafTempCustomerDetailsTableAdapter.init(this);
            BookCustomerDetailsTableAdapter.init(this);
            BookTempCustomerDetailsTableAdapter.init(this);
            setContentView(R.layout.activity_customer_coupon_home);
            getIntentValues();
            cast();
            setDynamicRv();
            setActiveCouponDyamicRv();
            listeners();
            initValuesToViews();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    public void setActiveCouponDyamicRv() {
        try {
            rv_activecoupon = findViewById(R.id.rv_activecoupon_dynamic);

            layoutManager = new LinearLayoutManager(this,
                    LinearLayoutManager.VERTICAL,
                    false) {

            };
            rv_activecoupon.setLayoutManager(layoutManager);
            activecouponadapter = new CustomerCouponHomeAdapter(this, coupon_list, customer_id);
            rv_activecoupon.setAdapter(activecouponadapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    public void setDynamicRv() {
        rv_dynamic = findViewById(R.id.rv_dynamic);
        layoutManager = new LinearLayoutManager(this,
                LinearLayoutManager.VERTICAL,
                false) {

        };
        rv_dynamic.setHasFixedSize(true);
        rv_dynamic.setLayoutManager(layoutManager);
        dynamicCouponAdaptor = new CouponsAdapter(this, couponArrayLists);
        rv_dynamic.setAdapter(dynamicCouponAdaptor);
    }

    @Override
    protected void onResume() {
        try {
            super.onResume();
            setInitData();
            CouponInhandDetailData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent)
            );
        }

    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);

    }


    @Override
    public void onBackPressed() {
        finish();
    }

    private void SetActiveCouponData(){
        String[] coupon = {"5 gallon", "10 gallon", "16 gallon"};
        String[] book = {"1", "1", "1"};
        String[] leaf = {"16", "20", "32"};
        activecoupon.clear();
        for (int i = 0; i < book.length; i++) {
            CustomerCouponDatamodel list= new CustomerCouponDatamodel();
            list.setCoupon(coupon[i]);
            list.setBook(book[i]);
            list.setLeaf(leaf[i]);
            activecoupon.add(list);
        }

        activecouponadapter.notifyDataSetChanged();

    }



    private void CouponInhandDetailData() {
        try {
            coupon_listtable.clear();
            coupon_list.clear();
            coupon_listtable.addAll(BookCustomerDetailsTableAdapter.getAllVanstockforcustomerActive(customer_id));
            for (int i = 0; i < coupon_listtable.size(); i++) {
                CouponCollectionDataModel model = new CouponCollectionDataModel();
                model.setQty(coupon_listtable.get(i).getCount());
                model.setCus_ID(customer_id);
                model.setCount(coupon_listtable.get(i).getLeaf_count());
                model.setCpb_Cpm_ID(coupon_listtable.get(i).getCpm_ID());
                if (languageManager.getLang().equals("en")) {

                    model.setCpm_Name(coupon_listtable.get(i).getCpm_Name());
                } else {
                    model.setCpm_Name(coupon_listtable.get(i).getCpm_ArName());

                }
                model.setCpb_ID(coupon_listtable.get(i).getCpb_ID());
                model.setCpm_Image(coupon_listtable.get(i).getCpm_Image());
                coupon_list.add(model);
            }
            activecouponadapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void setInitData() {
        String[] name = {getResources().getString(R.string.Redeem_Coupon), getResources().getString(R.string.Coupon_Issuing)};
        String[] id = {"1", "2"};
        String[] desc = {getResources().getString(R.string.redeem_coupon), getResources().getString(R.string.return_bottle)};
        int[] img = {R.drawable.inhanddd,  R.drawable.couponsss};

        couponArrayLists.clear();
        for (int i = 0; i < id.length; i++) {
            DynamicArrayList list = new DynamicArrayList();
                list.setFnName(name[i]);
                list.setDesc(desc[i]);
                list.setId(id[i]);
                list.setImg(img[i]);
                if(i==0 && (LoginSharedPref.getRouteType().equals("OR") || LoginSharedPref.getRouteType().equals("AR") || LoginSharedPref.getRouteType().equals("OA")))
               {

               }
               else
               {
                   couponArrayLists.add(list);
               }
        }

        dynamicCouponAdaptor.notifyDataSetChanged();
    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.Coupons));

    }
    private void listeners() {
        rlBack.setOnClickListener(view -> {
//            if(languageManager.getLang().equals("en")) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Exit", null);
//            }else {
//                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit), getResources().getString(R.string.no), getResources().getString(R.string.yes),"ExitA", null);
//            }
        });
    }
    private void cast() {
        try {

            albView = findViewById(R.id.abl_customer_selection);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rlBack = albView.findViewById(R.id.rl_back);
            rl_ActiveCoupon = findViewById(R.id.rl_active_coupon);
            rv_activecoupon = findViewById(R.id.rv_activecoupon_dynamic);
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void OnClick(String id) {
        try {
            switch (id) {
                case "1": {
                    if (returnOptionsEnabled) {
                        Intent intent = new Intent(CustomerCouponHomeActivity.this, RedeemCouponListActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        startActivity(intent);
                        //finish();
                    }
                }
                break;
                case "2": {
                    if (returnOptionsEnabled) {
                        BookLeafTempCustomerDetailsTableAdapter.deleteStockItemsData();
                        BookTempCustomerDetailsTableAdapter.deleteStockItemsData();
                        Intent intent = new Intent(CustomerCouponHomeActivity.this, CouponIssuingListActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        startActivity(intent);
                        //finish();
                    }
                }
                break;

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Exit")) {
            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("ExitA")) {
            finish();
        }

    }
}