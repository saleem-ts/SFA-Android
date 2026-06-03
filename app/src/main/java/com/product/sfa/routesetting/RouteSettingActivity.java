package com.product.sfa.routesetting;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AHCustomerFOCListPHP;
import static com.product.sfa.utils.volley.Constants.GetRouteSettingHeaderDetailJson;
import static com.product.sfa.utils.volley.Constants.RouteSettingHeaderKeys;
import static com.product.sfa.utils.volley.Constants.RouteSettingHeaderPHP;
import static com.product.sfa.utils.volley.Constants.RouteSettingHeaderTag;

public class RouteSettingActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{


    private RecyclerView rvRouteSettingsList;
    EditText etSearch;
    ImageView ivBack, ivSearch, ivClear;

    TextView tvActivityTitle;
    RelativeLayout rl_title,rlBack;
    View albView;
    LanguageManager languageManager;
    ProgressBar progressBar;
    private ArrayList<RouteSettingListDataModel> routesettingList = new ArrayList<>();
    private RouteSettingAdpter routesettingAdapter;
    Animation fadeInAnimation;
    private LogFile logFile;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_route_setting_list);
        cast();
        initValuesToViews();
        initRequestRecyclerView();
        listeners();
        GetRouteSettingList();

    }

    @Override
    public void onBackPressed() {
        finish();
    }
    private void cast() {
        albView = findViewById(R.id.abl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);
        rvRouteSettingsList = findViewById(R.id.rv_routesetting_home);
        ivSearch = albView.findViewById(R.id.iv_search);
        etSearch = findViewById(R.id.tv_search);
        ivClear = findViewById(R.id.iv_clear);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        if (logFile == null)
            logFile = new LogFile(this);

    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getString(R.string.route_setting));

    }
    private void listeners() {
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
                    routesettingAdapter.updateList(filter(editable.toString().toLowerCase()));
                    ivClear.setVisibility(View.VISIBLE);
                } else {
                    routesettingAdapter.updateList(routesettingList);
                    ivClear.setVisibility(View.INVISIBLE);
                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
    }
    private void initRequestRecyclerView() {
        setCustomerLayoutManager();

        routesettingAdapter  = new RouteSettingAdpter(this,routesettingList);
        rvRouteSettingsList.setAdapter(routesettingAdapter);
    }

    private void setCustomerLayoutManager() {
        rvRouteSettingsList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    public ArrayList<RouteSettingListDataModel> filter(String searchKey) {
        ArrayList<RouteSettingListDataModel> list = new ArrayList<>();
        for (int i = 0; i < routesettingList.size(); i++) {
            RouteSettingListDataModel model = routesettingList.get(i);
            if (model.getHeaderName().toLowerCase().contains(searchKey) || model.getHeaderName().toLowerCase().contains(searchKey) || model.getHeaderName().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private  void GetRouteSettingList(){

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.RouteSettingHeaderPHP)
                    .setListener(this)
                    .setKeys(RouteSettingHeaderKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getRouteType()})
                    .setTag(RouteSettingHeaderTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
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
            case RouteSettingHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }

                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.RouteSettingHeaderJson,
                                Constants.JSON_ARRAY_RESULT);

                        routesettingList.clear();
                        for (int i = 0; i < res.length; i++) {
                            RouteSettingListDataModel model = new RouteSettingListDataModel();
                            model.setHeaderCode(res[i][0]);
                            model.setHeaderName(res[i][1]);
                            routesettingList.add(model);

                        }

                        routesettingAdapter.notifyDataSetChanged();
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(RouteSettingHeaderPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}