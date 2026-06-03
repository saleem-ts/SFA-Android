package com.product.sfa.actionhistory.assetLoadIn;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.inventory.Asset.AssetLoadInArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelAssetActionHistoryLoadInTag;

public class AssetLoadInAHActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {
    private ArrayList<AssetLoadInArrayList> customer_list = new ArrayList<>();
    private RecyclerView rvCustomer;
    private AssetLoadInAHAdapter assetLoadInAHAdapter;
    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle,tvNoData;
    EditText etSearch;
    public ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    SwipeRefreshLayout loadInSwipeRefresh;
    View albView;
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_asset_load_in_ahactivity);
            cast();
            listeners();
            initValuesToViews();
            initCouponRecyclerView();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        clearData();
        getDetailData();
    }
    private void clearData() {
        customer_list.clear();
        assetLoadInAHAdapter.notifyDataSetChanged();
    }
    @Override
    public void onBackPressed() {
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
                        .setUrl(URLNEW + Constants.SelAssetActionHistoryLoadInPHP)
                        .setTag(SelAssetActionHistoryLoadInTag)
                        .setListener(this)
                        .setKeys(Constants.SelAssetActionHistoryLoadInKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getRotCompanyCode()})
                        .setSupplementary(null)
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
        ivSearch = albView.findViewById(R.id.iv_search);
        etSearch = findViewById(R.id.tv_search);
        ivClear = findViewById(R.id.iv_clear);
        tvNoData = findViewById(R.id.tv_nodata_loadin_home);
        rl_title = albView.findViewById(R.id.rl_title);
        loadInSwipeRefresh = findViewById(R.id.sr_refresh_layout);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);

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
                        assetLoadInAHAdapter.updateList(filterSearch(editable.toString().toLowerCase()));
                    } else {
                        assetLoadInAHAdapter.updateList(customer_list);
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

    public ArrayList<AssetLoadInArrayList> filterSearch(String searchKey) {
        ArrayList<AssetLoadInArrayList> list = new ArrayList<>();
        for (int i = 0; i < customer_list.size(); i++) {
            AssetLoadInArrayList model = customer_list.get(i);
            if ( model.getAdh_DispatchNo().toLowerCase().contains(searchKey) || model.getAst_Code().toLowerCase().contains(searchKey) || model.getAst_Name().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getString(R.string.ah_asset_loadin));
    }
    private void initCouponRecyclerView() {
        rvCustomer = findViewById(R.id.rv_customers);
        setCustomerLayoutManager();
        assetLoadInAHAdapter = new AssetLoadInAHAdapter(this,customer_list);
        rvCustomer.setAdapter(assetLoadInAHAdapter);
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

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case SelAssetActionHistoryLoadInTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelAssetActionHistoryLoadInJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        AssetLoadInArrayList model = new AssetLoadInArrayList();
                        model.setAst_Code(res[i][5]);
                        if(languageManager.getLang().equals("en"))
                        {
                            model.setAst_Name(res[i][4]);
                            model.setCus_Name(res[i][17]);

                        }else
                        {
                            model.setAst_Name(res[i][18]);
                            model.setCus_Name(res[i][19]);
                        }
                        model.setCus_Code(res[i][7]);
                        model.setCreatedDate(res[i][14]);
                        model.setAdh_LOStatus(res[i][11]);
                        model.setStatus(res[i][15]);
                        model.setAdh_DispatchNo(res[i][16]);

                        customer_list.add(model);
                    }
                    assetLoadInAHAdapter.notifyDataSetChanged();
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case SelAssetActionHistoryLoadInTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SelAssetActionHistoryLoadInTag, null);

                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
            break;
        }
    }
}