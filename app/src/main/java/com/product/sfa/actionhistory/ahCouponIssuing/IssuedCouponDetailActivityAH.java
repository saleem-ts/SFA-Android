package com.product.sfa.actionhistory.ahCouponIssuing;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customercoupon.CouponIssuingAdapter;
import com.product.sfa.inventory.coupons.CouponIssuingDataModel;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.AHIssuedCouponDetailsTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.volley.Constants.AHIssuedCouponDetailKeys;
import static com.product.sfa.utils.volley.Constants.AHIssuedCouponDetailPhp;
import static com.product.sfa.utils.volley.Constants.AHIssuedCouponDetailTag;
import static com.product.sfa.utils.volley.Constants.AHSelIssuedCouponHeaderTag;


public class IssuedCouponDetailActivityAH extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    private IssuedCouponDetailAdapter couponIssuingAdapter;
    private ArrayList<CouponIssuingDataModel> coupon_issue_list=new ArrayList<>();

    ImageView ivBack,ivClear;
    TextView tvActivityTitle,tvNoData;
    TextView tvTotAmountValue,tvTotAmount;
    EditText etSearch;
    Button btProceed;
    RecyclerView rvCoupon;
    private String transactionId,transactionCode,cusId;
    public ProgressBar progressBar;
    private LogFile logFile;
    RelativeLayout rlBack,rlTitle;
    View albView;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_issued_coupon_detail_ah);
            AHIssuedCouponDetailsTableAdapter.init(this);
            getIntentValues();
            cast();
            listeners();
            initValuesToViews();
            initRecyclerView();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getCouponData() {
        try{
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(MyApplication.URLNEW + AHIssuedCouponDetailPhp)
                        .setTag(AHIssuedCouponDetailTag)
                        .setListener(this)
                        .setKeys(AHIssuedCouponDetailKeys)
                        .setValues(new String[]{transactionId,StartEndDayProcessSharedPref.getUdpId()})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("transactionId")) {
            transactionId = getIntent().getStringExtra("transactionId");
            transactionCode = getIntent().getStringExtra("transactionCode");
            cusId = getIntent().getStringExtra("cusId");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        transactionId = savedInstanceState.getString("transactionId");
        transactionCode = savedInstanceState.getString("transactionCode");
        cusId = savedInstanceState.getString("cusId");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("transactionId", transactionId);
        outState.putString("transactionCode", transactionCode);
        outState.putString("cusId", cusId);

    }
    @Override
    public void onBackPressed() {
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        getCouponData();


    }
    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        rlTitle = albView.findViewById(R.id.rl_title);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        etSearch=findViewById(R.id.et_search);
        ivClear=findViewById(R.id.iv_clear);
        btProceed=findViewById(R.id.btn_proceed);
        tvTotAmount=findViewById(R.id.tv_total_amt_coupon);
        tvTotAmountValue=findViewById(R.id.tv_total_amt_coupon_value);
        tvNoData=findViewById(R.id.tv_nodata_coupon);
        rvCoupon=findViewById(R.id.rv_customers);
        if (logFile == null)
            logFile = new LogFile(this);
    }
    private void listeners() {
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
                        couponIssuingAdapter.updateList(filterSearch(editable.toString().toLowerCase()));
                    } else {
                        couponIssuingAdapter.updateList(coupon_issue_list);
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

    private void initValuesToViews() {
        tvActivityTitle.setText(getString(R.string.issued_coupons));
    }
    public ArrayList<CouponIssuingDataModel> filterSearch(String searchKey) {
        ArrayList<CouponIssuingDataModel> list = new ArrayList<>();
        for (int i = 0; i < coupon_issue_list.size(); i++) {
            CouponIssuingDataModel model = coupon_issue_list.get(i);
            if (model.getCouponName().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void initRecyclerView() {
        rvCoupon = findViewById(R.id.rv_customers);
        setCustomerLayoutManager();
        couponIssuingAdapter = new IssuedCouponDetailAdapter(this,coupon_issue_list);
        rvCoupon.setAdapter(couponIssuingAdapter);
    }
    private void setCustomerLayoutManager() {
        rvCoupon.setLayoutManager(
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
    private void clearData() {
        coupon_issue_list.clear();
        couponIssuingAdapter.notifyDataSetChanged();
    }
    private void processBatchJson(String batchJsonString,String transId,String couponCode,String leafCount) {
        try {
            String batchJson = "{\"BookDetail\":" + batchJsonString + "}";
            Log.d("BatchJson", batchJson);
            ArrayList<SerialArrayList> serialArray = new ArrayList<>();
            ArrayList<SerialArrayList> serialArrayHeader = new ArrayList<>();
            String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.AHIssuedCouponBookDetailJson, Constants.JSON_ARRAY_SERIAL);
            for (String[] res : resNew) {
                SerialArrayList model = new SerialArrayList();
//                model.setCpb_ID(res[0]);    //bookid
                model.setCpb_Cph_ID(transId);  //headerid
                model.setCpm_Code(couponCode);  //headerid
                model.setCpm_NoOfLeaf(leafCount);  //headerid
//                model.setCpb_Cpd_ID(res[2]);  //detail id
//                model.setCpb_Cpm_ID(couponid);
                model.setCpb_BookNumber(res[0]);
//                model.setStatus(res[4]);
//                model.setIsChecked(res[5]);
                serialArray.add(model);
            }
            AHIssuedCouponDetailsTableAdapter.insertBookDetails(serialArray);
        } catch (Exception e) {
            Log.e("Error", "Batch JSON Processing Exception: " + e.getMessage());
        }
    }
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case AHIssuedCouponDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.AHIssuedCouponDetailJson, Constants.JSON_ARRAY_RESULT);
                    Double totAmount=0.0;
                    if (res.length > 0) {
                        try {
                            clearData();
                            ArrayList<CouponIssuingDataModel> item_list1 = new ArrayList<>();
                            for (String[] re : res) {
                                CouponIssuingDataModel model = new CouponIssuingDataModel();
                                model.setCih_ID(re[0]);
                                model.setCpm_Code(re[1]);
                                model.setCouponName(re[2]);
                                model.setPrice(re[3]);
                                model.setQty(re[4]);
                                model.setNoOfLeafs(re[6]);

                                model.setTotAmount(String.valueOf(Double.parseDouble(re[3])*Double.parseDouble(re[4])));
                                totAmount=totAmount+(Double.parseDouble(re[3])*Double.parseDouble(re[4]));
                                coupon_issue_list.add(model);
                                item_list1.add(model);
                                processBatchJson(re[5],re[0],re[1],re[6]);
                            }
                            couponIssuingAdapter.notifyDataSetChanged();
                            tvTotAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totAmount) + " ");



                        } catch (Exception e) {
                            Log.e("Error", "Exception in processing response: " + e.getMessage());
                        }
                    } else {
                        Log.d("LoopCheck", "No data found in res array");
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
                break;
            }
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == AHIssuedCouponDetailTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.AHIssuedCouponDetailPhp);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), AHIssuedCouponDetailTag);
        }
    }
}