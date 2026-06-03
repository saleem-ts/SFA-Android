package com.product.sfa.actionhistory.ahCouponReturn;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.AHBookLeafLoadinDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AHBookLoadinDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AHReturnBookDetailsTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Arrays;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AHSelCouponCollectionDetailKeys;
import static com.product.sfa.utils.volley.Constants.AHSelCouponCollectionDetailPhp;
import static com.product.sfa.utils.volley.Constants.AHSelCouponCollectionDetailTag;
import static com.product.sfa.utils.volley.Constants.AHSelCouponReturnDetailKeys;
import static com.product.sfa.utils.volley.Constants.AHSelCouponReturnDetailPhp;
import static com.product.sfa.utils.volley.Constants.AHSelCouponReturnDetailTag;

public class AHCouponReturnDetailActivity extends AppCompatActivity  implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    ImageView ivBack;
    RelativeLayout rlTitle, rlBack;
    TextView tvCphNumber, tvActivityTitle, tvDate, tvTime, tvNoData;
    View albView;
    public ProgressBar progressBar;
    private ArrayList<CouponCollectionDataModel> item_list = new ArrayList<>();
    private AHCouponReturnDetailAdapter couponCollectionDetailsAdapter;
    private RecyclerView rvItems;
    private String cphId, cphNumber, date, time,status,empID;
    Animation fadeInAnimation;
    LanguageManager languageManager;
    private static final int REQUEST_CODE_COUPON_DETAIL = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            AHReturnBookDetailsTableAdapter.init(this);  // <-- call this before insertAllSerial()
            setContentView(R.layout.activity_ahcoupon_return_detail);
            cast();
            getIntentValues();
            initValuesToViews();
            initCouponDetailRecyclerView();
            listener();
            clearData();
            getDetailData();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("CphID")) {
            cphId = getIntent().getStringExtra("CphID");
            cphNumber = getIntent().getStringExtra("CphNumber");
            date = getIntent().getStringExtra("Date");
            time = getIntent().getStringExtra("Time");
            status = getIntent().getStringExtra("Status");
            empID = getIntent().getStringExtra("empID");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cphId = savedInstanceState.getString("CphID");
        cphNumber = savedInstanceState.getString("CphNumber");
        date = savedInstanceState.getString("Date");
        time = getIntent().getStringExtra("Time");
        status = getIntent().getStringExtra("Status");
        empID = getIntent().getStringExtra("empID");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("CphID", cphId);
        outState.putString("CphNumber", cphNumber);
        outState.putString("Date", date);
        outState.putString("Time", time);
        outState.putString("Status", status);
        outState.putString("empID", empID);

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
                        .setUrl(URLNEW + AHSelCouponReturnDetailPhp)
                        .setListener(this)
                        .setKeys(AHSelCouponReturnDetailKeys)
                        .setValues(new String[]{cphId, LoginSharedPref.getUsrId()})
                        .setTag(AHSelCouponReturnDetailTag)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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

        rlTitle = albView.findViewById(R.id.rl_title);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);

    }
    private void initValuesToViews() {

        tvActivityTitle.setText(R.string.ah_Return_Coupon_detail);

        tvCphNumber.setText(cphNumber);
        tvTime.setText(time);
        tvDate.setText(date);
    }
    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }
    private void initCouponDetailRecyclerView() {
        rvItems = findViewById(R.id.rv_items_loadin_details);
        setCustomerLayoutManager();
        couponCollectionDetailsAdapter = new AHCouponReturnDetailAdapter(this, item_list,cphId);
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
    private void clearData() {
        item_list.clear();
        couponCollectionDetailsAdapter.notifyDataSetChanged();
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
    private void processBatchJson(String batchJsonString,String couponid) {
        try {
            String batchJson = "{\"BookDetail\":" + batchJsonString + "}";
            Log.d("BatchJson", batchJson);
            ArrayList<SerialArrayList> serialArray = new ArrayList<>();
            String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.GetAHSelCouponReturnDetailBookJson, Constants.JSON_ARRAY_SERIAL);
            for (String[] res : resNew) {
                SerialArrayList model = new SerialArrayList();
                model.setCrb_ID(res[0]);
                model.setCrb_crh_ID(res[1]);
                model.setCrb_crd_ID(res[2]);
                model.setCpb_Cpm_ID(couponid);
                model.setCrb_BookNumber(res[3]);
                model.setIsChecked(res[4]);
                serialArray.add(model);
//                processBatchLeafJson(res[6], couponid);

            }
            AHReturnBookDetailsTableAdapter.insertAllSerial(serialArray);
        } catch (Exception e) {
            Log.e("Error", "Batch JSON Processing Exception: " + e.getMessage());
        }
    }
    private void processBatchLeafJson(String batchleafJsonString,String couponid) {

        String batchleafJson = "{\"LeafDetail\":" + batchleafJsonString + "}";
        Log.d("LeafDetail", batchleafJson);
        ArrayList<SerialLeafArrayList> serialLeafArray = new ArrayList<>();
        String[][] resNew1 = CustomVolleyRequest.returnResponse(batchleafJson, Constants.GetAHCouponCollectionBookLeafJson, Constants.JSON_ARRAY_SERIAL_LEAF);
        for (String[] res1 : resNew1) {
            SerialLeafArrayList model = new SerialLeafArrayList();
            model.setCbl_ID(res1[0]);    //bookid
            model.setCbl_Cph_ID(res1[1]);  //headerid
            model.setCbl_Cpd_ID(res1[2]);  //detail id
            model.setCbl_Cpb_ID(res1[3]);
            model.setCbl_Cpm_ID(couponid);
            model.setCbl_LeafNumber(res1[4]);
            model.setStatus(res1[5]);
            model.setIsCheckedLeaf(res1[6]);
            serialLeafArray.add(model);
        }
        AHBookLeafLoadinDetailsTableAdapter.insertAllSerialLeaf(serialLeafArray);

    }
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case AHSelCouponReturnDetailTag: {
                Log.d("VolleyResponse", response);
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponReturnDetailJson, Constants.JSON_ARRAY_RESULT);
                    Log.d("ParsedResponse", Arrays.deepToString(res));
                    if (res.length > 0) {
                        try {
                            clearData();
                            ArrayList<CouponCollectionDataModel> item_list1 = new ArrayList<>();
                            for (String[] re : res) {
                                Log.d("LoopCheck", "Processing item: " + Arrays.toString(re));
                                CouponCollectionDataModel model = new CouponCollectionDataModel();

                                model.setCph_ID(cphId);
                                model.setCrd_ID(re[0]);
                                model.setCrd_crh_ID(re[1]);
                                model.setCrd_cpm_ID(re[2]);
                                model.setCpm_Code(re[3]);
                                if (languageManager.getLang().equals("en")) {
                                    model.setCpm_Name(re[4]);
                                } else {
                                    model.setCpm_Name(re[14]);

                                }
                                model.setCrd_HigherQty(re[5]);
                                model.setCrd_AdjHigherQty(re[6]);
                                model.setCrd_FinalHigherQty(re[7]);
                                model.setCrd_OffloadQty(re[8]);
                                model.setStatus(re[8]);
                                model.setCpm_Price(re[11]);
                                model.setLeaf_count(re[12]);
                                model.setCpm_Image(re[13]);
                                item_list.add(model);
                                processBatchJson(re[10], re[2]);
                            }
                            couponCollectionDetailsAdapter.notifyDataSetChanged();
//                            CouponMasterTableAdapter.insertCouponMasterDetails(item_list1);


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

    }
}