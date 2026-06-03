package com.product.sfa.inventory.coupons.couponCollection.couponcollectionnew;

import static android.view.View.VISIBLE;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetSelectCouponCollectionHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetSelectCouponCollectionHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetSelectCouponCollectionHeaderTag;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.CouponsActivity;
import com.product.sfa.inventory.coupons.CouponsNewActivity;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionActivity;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionAdapter;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CouponCollectionNewActivity  extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{



    private ArrayList<CouponCollectionDataModel> coupon_collection_list=new ArrayList<>();
    private RecyclerView rvCustomer;
    private CouponCollectionNewAdapter couponCollectionAdapter;

    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle,tvNoData,tvPendingCount,tvApprovalPendingCount,tvCompletedcount,tvTotalLoadsCount;
    EditText etSearch;
    public ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    SwipeRefreshLayout loadInSwipeRefresh;
    View albView;
    private String empID;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_coupon_collection_new);
            getIntentValues();
            cast();
            listeners();
            initValuesToViews();
            initCouponRecyclerView();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        clearData();
        getDetailData();
    }

    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        empID = savedInstanceState.getString("empID");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("empID", empID);

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("empID")) {
            empID = getIntent().getStringExtra("empID");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }
    }

    private void clearData() {
        coupon_collection_list.clear();
        couponCollectionAdapter.notifyDataSetChanged();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(this, CouponsNewActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }

    public void getDetailData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetSelectCouponCollectionHeaderPHP)
                        .setListener(this)
                        .setKeys(GetSelectCouponCollectionHeaderKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId()})
                        .setTag(GetSelectCouponCollectionHeaderTag)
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void cast() {
        try{

            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivSearch = albView.findViewById(R.id.iv_search);
            etSearch = findViewById(R.id.tv_search);
            ivClear = findViewById(R.id.iv_clear);
            tvNoData = findViewById(R.id.tv_nodata_couponloadin_home);
            tvCompletedcount = findViewById(R.id.tv_completed_count);
            tvPendingCount = findViewById(R.id.tv_pending_count);
            tvApprovalPendingCount = findViewById(R.id.tv_approvalpending_count);
            tvTotalLoadsCount = findViewById(R.id.tvTotalLoadsCount);
            rl_title = albView.findViewById(R.id.rl_title);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
            loadInSwipeRefresh = findViewById(R.id.sr_refresh_layout);
            new DismissKeyboard(this, findViewById(R.id.const_load_selection_parent));

        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }
    private void listeners() {
        try{
            rlBack.setOnClickListener(view -> {
                Intent intent = new Intent(CouponCollectionNewActivity.this, CouponsNewActivity.class);
                startActivity(intent);
                finish();

            });
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(VISIBLE);
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(VISIBLE);
                        couponCollectionAdapter.updateList(filterSearch(editable.toString().toLowerCase()));
                    } else {
                        couponCollectionAdapter.updateList(coupon_collection_list);
                        ivClear.setVisibility(View.INVISIBLE);

                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
            loadInSwipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                @Override
                public void onRefresh() {
                    clearData();
                    getDetailData();
                    loadInSwipeRefresh.setRefreshing(false);
                }
            });
        } catch (Exception ex) {
            ex.printStackTrace();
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

    public ArrayList<CouponCollectionDataModel> filterSearch(String searchKey) {
        ArrayList<CouponCollectionDataModel> list = new ArrayList<>();
        for (int i = 0; i < coupon_collection_list.size(); i++) {
            CouponCollectionDataModel model = coupon_collection_list.get(i);
            if (model.getCph_Number().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getString(R.string.coupon_collection));
    }
    private void initCouponRecyclerView() {
        rvCustomer = findViewById(R.id.rv_couponlist);
        setCustomerLayoutManager();
        couponCollectionAdapter = new CouponCollectionNewAdapter(this,coupon_collection_list,empID);
        rvCustomer.setAdapter(couponCollectionAdapter);
    }
    private void setCustomerLayoutManager() {
        rvCustomer.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );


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
        try{
            switch (String.valueOf(tag)) {
                case GetSelectCouponCollectionHeaderTag: {
                    int complete=0,approval=0,pending=0;
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        tvNoData.setVisibility(VISIBLE);
                        tvCompletedcount.setText(String.valueOf(complete));
                        tvPendingCount.setText(String.valueOf(pending));
                        tvApprovalPendingCount.setText(String.valueOf(approval));

                    } else {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetSelectCouponCollectionHeaderJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            CouponCollectionDataModel model = new CouponCollectionDataModel();
                            model.setCph_ID(res[i][0]);
                            model.setCph_Number(res[i][1]);
                            model.setCph_rot_ID(res[i][2]);
                            model.setDate(res[i][3]);
                            model.setTime(res[i][4]);
                            model.setStatus(res[i][5]);

                            if (model.getStatus().equals("AR")) {
                                approval++;
                            } else if (model.getStatus().equals("C")) {
                                complete++;
                            } else {
                                pending++;
                            }
                            int total=complete+pending+approval;
                            tvCompletedcount.setText(String.valueOf(complete));
                            tvPendingCount.setText(String.valueOf(pending));
                            tvApprovalPendingCount.setText(String.valueOf(approval));
                            tvTotalLoadsCount.setText(String.valueOf(total));

                            coupon_collection_list.add(model);
                        }
                        couponCollectionAdapter.notifyDataSetChanged();
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }

                    }
                }
                break;

            }

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.GetSelectCouponCollectionHeaderTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.GetSelectCouponCollectionHeaderTag, null);

                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
            break;
        }
    }
}