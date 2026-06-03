package com.product.sfa.actionhistory.ahloadout.ahBottleReturnLO;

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
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AHSelCouponLOEmptyBottlesDetailKeys;
import static com.product.sfa.utils.volley.Constants.AHSelCouponLOEmptyBottlesDetailPhp;
import static com.product.sfa.utils.volley.Constants.AHSelCouponLOEmptyBottlesDetailTag;

public class AHBottleReturnLODetailActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners{
    ImageView ivBack;
    RelativeLayout rlTitle, rlBack;
    TextView tvCphNumber, tvActivityTitle, tvDate, tvTime, tvNoData;
    View albView;
    public ProgressBar progressBar;
    private ArrayList<CouponCollectionDataModel> item_list = new ArrayList<>();
    private AHBottleReturnLODetailAdapter bottleReturnLODetailAdapter;
    private RecyclerView rvItems;
    private String cphId, cphNumber, date, time;
    Animation fadeInAnimation;
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahbottle_return_lodetail);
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
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("CphID", cphId);
        outState.putString("CphNumber", cphNumber);
        outState.putString("Date", date);
        outState.putString("Time", time);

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
                        .setUrl(URLNEW + AHSelCouponLOEmptyBottlesDetailPhp)
                        .setListener(this)
                        .setKeys(AHSelCouponLOEmptyBottlesDetailKeys)
                        .setValues(new String[]{cphNumber})
                        .setTag(AHSelCouponLOEmptyBottlesDetailTag)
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
        tvActivityTitle.setText(R.string.ah_load_out_empty_bottles);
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
        bottleReturnLODetailAdapter = new AHBottleReturnLODetailAdapter(this, item_list,cphId);
        rvItems.setAdapter(bottleReturnLODetailAdapter);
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
        bottleReturnLODetailAdapter.notifyDataSetChanged();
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

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case AHSelCouponLOEmptyBottlesDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponLOEmptyBottlesDetailJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        try {
                            clearData();
                            ArrayList<CouponCollectionDataModel> item_list1 = new ArrayList<>();
                            for (String[] re : res) {
                                CouponCollectionDataModel model = new CouponCollectionDataModel();
                                model.setCph_ID(cphId);   //headerid
                                model.setCpd_HigherQty(re[0]);
                                model.setItem_Code(re[1]);
                                model.setItem_Name(re[2]);
                                model.setCpd_AdjHigherQty(re[3]);
                                model.setCpd_FinalHigherQty(re[4]);
                                item_list.add(model);
                                item_list1.add(model);
                            }
                            bottleReturnLODetailAdapter.notifyDataSetChanged();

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
        switch (String.valueOf(tag)) {
            case Constants.AHSelCouponLOEmptyBottlesDetailTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.AHSelCouponLOEmptyBottlesDetailTag, null);

                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
            break;
        }
    }
}