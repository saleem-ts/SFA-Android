package com.product.sfa.actionhistory;

//import androidx.annotation.NonNull;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.ahCouponIssuing.AHIssuedCouponHeaderAcitvity;
import com.product.sfa.actionhistory.ahCouponRedeem.CouponRedeemAhHeaderActivity;
import com.product.sfa.customer.customeroperation.customercoupon.CouponIssuingListActivity;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponHomeAdapter;
import com.product.sfa.customer.customeroperation.customercoupon.RedeemCouponListActivity;
import com.product.sfa.customer.customeroperation.salesjob.GoodReturnHomeDynamic.DynamicArrayList;
import com.product.sfa.customer.customeroperation.salesjob.GoodReturnHomeDynamic.DynamicListener;
import com.product.sfa.inventory.coupons.CouponRedeemDataModel;
import com.product.sfa.inventory.coupons.CouponsAdapter;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BookCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafTempCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookTempCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedHeaderKeys;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedHeaderPhp;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedHeaderTag;

public class AHCustomerCouponHomeActivity extends AppCompact implements DynamicListener , CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    TextView tvActivityTitle;
    RelativeLayout rlBack;
    View albView;
    RecyclerView rv_dynamic;
    RelativeLayout rl_ActiveCoupon;
    RecyclerView.LayoutManager layoutManager;
    private ArrayList<DynamicArrayList> couponArrayLists = new ArrayList<>();
    private ArrayList<CustomerCouponDatamodel> activecoupon=new ArrayList<>();
    ArrayList<CouponCollectionDataModel> coupon_listtable = new ArrayList<>();
    CouponsAdapter dynamicCouponAdaptor;
    CustomerCouponHomeAdapter activecouponadapter;
//    private boolean returnOptionsEnabled = true;
    private String customer_id, transaction_id;
    private ArrayList<CouponCollectionDataModel> coupon_list = new ArrayList<>();
    private ArrayList<CouponRedeemDataModel> item_list = new ArrayList<>();
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);

            setContentView(R.layout.activity_ah_customer_coupon_home);
            getIntentValues();
            cast();
            setDynamicRv();
            listeners();
            initValuesToViews();
            getIssuedCouponData();
            getCouponRedeemData();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void getCouponRedeemData() {
        try{
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
    //            progressBar.setCancelable(false);
    //            progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + AHSelCouponRedeemedHeaderPhp)
                        .setListener(this)
                        .setKeys(AHSelCouponRedeemedHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),customer_id,cseID})
                        .setTag(AHSelCouponRedeemedHeaderTag)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
    //                if (progressBar.isShowing()) {
    //                    progressBar.dismiss();
    //                }
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
        super.onResume();
        setInitData();
//        CouponInhandDetailData();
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
            list.setEnable(false);
            list.setVisible(false);
            couponArrayLists.add(list);

        }

        dynamicCouponAdaptor.notifyDataSetChanged();
    }
    private void getIssuedCouponData() {
        try{
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.AHSelIssuedCouponHeader)
                        .setTag(Constants.AHSelIssuedCouponHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.AHSelIssuedCouponHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode(),customer_id,LoginSharedPref.getRouteId(),cseID})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                couponArrayLists.get(1).setVisible(false);
                couponArrayLists.get(1).setEnable(false);
                dynamicCouponAdaptor.updateList(filter());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private ArrayList<DynamicArrayList> filter() {
        ArrayList<DynamicArrayList> Alist = new ArrayList<>();
        for (int i = 0; i < couponArrayLists.size(); i++) {
            if (couponArrayLists.get(i).isVisible()) {
                Alist.add(couponArrayLists.get(i));
            }
        }
        return Alist;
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

        albView = findViewById(R.id.abl_customer_selection);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlBack = albView.findViewById(R.id.rl_back);
        rl_ActiveCoupon=findViewById(R.id.rl_active_coupon);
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
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void OnClick(String id) {
        switch (id) {
            case "1": {
                Intent intent = new Intent(AHCustomerCouponHomeActivity.this, CouponRedeemAhHeaderActivity.class);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("fromPage", "ah");
                startActivity(intent);
            }
            break;
//            }
//            break;
            case "2": {
//                if (returnOptionsEnabled) {

                    Intent intent = new Intent(AHCustomerCouponHomeActivity.this, AHIssuedCouponHeaderAcitvity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", "ahCusVisit");

                startActivity(intent);
                    //finish();
//                }
            }
            break;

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

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.AHSelIssuedCouponHeaderTag)) {

            if (response.contains(Constants.JSON_NO_DATA)) {
                couponArrayLists.get(1).setVisible(false);
                couponArrayLists.get(1).setEnable(false);
                dynamicCouponAdaptor.updateList(filter());

            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AHSelIssuedCouponHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                   String settings=LoginSharedPref.getRotInvtrans();
                        if(settings.contains("CC") || settings.contains("CR")){
                        couponArrayLists.get(1).setVisible(true);
                        couponArrayLists.get(1).setEnable(true);

                    }
                    else {
                        couponArrayLists.get(1).setVisible(false);
                        couponArrayLists.get(1).setEnable(false);
                    }
                }
                dynamicCouponAdaptor.updateList(filter());

            }
        }
        if (String.valueOf(tag).equals(Constants.AHSelCouponRedeemedHeaderTag)) {

            if (response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
//                    progressBar.dismiss();
//                }
                couponArrayLists.get(0).setVisible(false);
                couponArrayLists.get(0).setVisible(false);
                dynamicCouponAdaptor.updateList(filter());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponRedeemedHeaderJson, Constants.JSON_ARRAY_RESULT);
//                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
//                    progressBar.dismiss();
//                }
                if (res.length > 0) {

                    couponArrayLists.get(0).setVisible(true);
                    couponArrayLists.get(0).setVisible(true);

                }
                dynamicCouponAdaptor.updateList(filter());

            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.AHSelIssuedCouponHeaderTag)) {
            couponArrayLists.get(1).setVisible(false);
            couponArrayLists.get(1).setEnable(false);
            dynamicCouponAdaptor.updateList(filter());

        }
    }
}