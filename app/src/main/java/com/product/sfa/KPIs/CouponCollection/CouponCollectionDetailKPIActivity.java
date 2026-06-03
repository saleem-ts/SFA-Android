package com.product.sfa.KPIs.CouponCollection;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelCouponCollectionDetailKeys;
import static com.product.sfa.utils.volley.Constants.SelCouponCollectionDetailPHP;
import static com.product.sfa.utils.volley.Constants.SelCouponCollectionDetailTag;
import static com.product.sfa.utils.volley.Constants.lastThirtyHeaderAPJson;

public class CouponCollectionDetailKPIActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    ImageView ivBack;
    RelativeLayout rlTitle, rlBack;
    TextView tvCphNumber, tvActivityTitle, tvDate, tvTime, tvNoData;
    View albView;
    Button btnConfirm;
    public ProgressBar progressBar;
    private static final int REQUEST_CODE_COUPON_DETAIL = 1;
    private ArrayList<CouponCollectionDataModel> item_list = new ArrayList<>();
    private CouponCollectionDetailsKPIAdapter couponCollectionDetailsAdapter;
    private RecyclerView rvItems;
    private String  transid, date,colctd_qty;
    Animation fadeInAnimation;
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_coupon_collection_detail_kpi);
        cast();
        getIntentValues();
        initValuesToViews();
        initCouponDetailRecyclerView();
        listener();
        getDetailData();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("transid")) {
            transid = getIntent().getStringExtra("transid");
            date = getIntent().getStringExtra("date");


        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        transid = getIntent().getStringExtra("transid");
        date = getIntent().getStringExtra("date");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        transid = getIntent().getStringExtra("transid");
        date = getIntent().getStringExtra("date");

    }

    @Override
    protected void onResume() {
        super.onResume();

//        setInitData();
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void getDetailData() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + SelCouponCollectionDetailPHP)
                    .setListener(this)
                    .setKeys(SelCouponCollectionDetailKeys)
                    .setValues(new String[]{transid})
                    .setTag(SelCouponCollectionDetailTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
        }
    }


    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvCphNumber = findViewById(R.id.tv_transaction_id);
        tvTime = findViewById(R.id.tv_time);
        tvDate = findViewById(R.id.tv_date);
        tvNoData = findViewById(R.id.tv_nodata_loadin_details);

        btnConfirm = findViewById(R.id.btn_confirm_loadin_details);
        rlTitle = albView.findViewById(R.id.rl_title);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);

    }
    private void initValuesToViews() {

        tvActivityTitle.setText(R.string.coupon_collection_detail);

        tvCphNumber.setText(transid);
        tvDate.setText(date);



    }
    private void listener() {
        rlBack.setOnClickListener(view -> {

            finish();
        });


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
    private void initCouponDetailRecyclerView() {
        rvItems = findViewById(R.id.rv_items_loadin_details);
        setCustomerLayoutManager();
        couponCollectionDetailsAdapter = new CouponCollectionDetailsKPIAdapter(this, item_list,transid);
        rvItems.setAdapter(couponCollectionDetailsAdapter);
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }



    @Override

    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
       try{
        switch (String.valueOf(tag)) {
            case SelCouponCollectionDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelCouponCollectionDetailJson,
                                Constants.JSON_ARRAY_RESULT);
                        item_list.clear();

                        for (int i = 0; i < res.length; i++) {
                            CouponCollectionDataModel model = new CouponCollectionDataModel();
                            model.setCpm_ID(res[i][0]);
                            if(languageManager.getLang().equals("en")) {
                                model.setCpm_Name(res[i][1]);
                            }else{
                                model.setCpm_Name(res[i][5]);

                            }
                            model.setCpd_AdjHigherQty(res[i][3]);
                            model.setCpd_HigherQty(res[i][2]);
                            model.setCpd_FinalHigherQty(res[i][4]);
                            item_list.add(model);

                        }
                        couponCollectionDetailsAdapter.notifyDataSetChanged();


                    }
                 catch (Exception e) {
                            Log.e("Error", "Exception in processing response: " + e.getMessage());
                        }
                    }

                   if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
                break;
            }//
       } catch (Exception ex) {
           ex.printStackTrace();
           StackTraceElement element = ex.getStackTrace()[0];
           String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
           String fullMessage = String.valueOf(ex) + "\n" + location;
           showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
       }
        }







    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.GetSelectCouponCollectionDetailTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.LoadInDetailTag, null);

                if (progressBar != null && progressBar.isShowing()){
                    progressBar.dismiss();
                }
            }
            break;

            case Constants.GetConfirmCouponCollectionTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);

                if (progressBar != null && progressBar.isShowing()){
                    progressBar.dismiss();
                }
            }
            break;


        }
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        try{
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_COUPON_DETAIL && resultCode == RESULT_OK && data != null) {
            String cphId = data.getStringExtra("CphID");
            String cpmId = data.getStringExtra("CpmID");
            String cpdID = data.getStringExtra("CpdID");
            String index = data.getStringExtra("Index");
            String cpmName = data.getStringExtra("CpmName");
            String sys = data.getStringExtra("Sys");
            String coll = data.getStringExtra("Coll");


            updateCouponCollectionDetails(cphId, cpmId, cpdID, cpmName, sys, coll,index);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void updateCouponCollectionDetails(String cphId, String cpmId, String cpdID, String cpmName, String sys, String coll, String index) {


              item_list.get(Integer.parseInt(index)).setCpd_FinalHigherQty(coll);
              int adj=Integer.parseInt(sys)-Integer.parseInt(coll);
              item_list.get(Integer.parseInt(index)).setCpd_AdjHigherQty(String.valueOf(adj));


        couponCollectionDetailsAdapter.notifyDataSetChanged();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
}