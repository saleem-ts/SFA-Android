package com.product.sfa.actionhistory.outofstkah;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.outofstk.OutOfStockHomeArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GETAHOOSBRANDTag;
import static com.product.sfa.utils.volley.Constants.GetOutOfStockBrandTag;

public class OutOfStockAHBrandNewActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    private ArrayList<OutOfStockHomeArrayList> item_list = new ArrayList<>();
    RecyclerView rvItems;
    View inventView;
    RelativeLayout rl1,rlBack;
    ImageView ivBack;
    TextView tvAppBarTitle;
    String customer_id, cse_id,fromPage,headerID;
    private ArrayList<BrandDataModel> brand_list = new ArrayList<>();



    private OutOfStockAHBrandNewAdapter OutOfStockAdapter;
    LanguageManager languageManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_out_of_stock_ahbrand_new);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
            getItemData();
            listener();
            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    @Override
    public void onBackPressed() {
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        initItemsRecylerView();
        getItemData();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            headerID = getIntent().getStringExtra("headerID");
            fromPage = getIntent().getStringExtra("fromPage");

        } else {
            throw new RuntimeException("No header_id has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
//        customer_id = savedInstanceState.getString("customer_id");
        cse_id = savedInstanceState.getString("cse_id");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
//        outState.putString("customer_id", customer_id);
        outState.putString("cse_id", cse_id);

    }

    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        ivBack = inventView.findViewById(R.id.iv_back);
        rlBack = inventView.findViewById(R.id.rl_back);
        languageManager = new LanguageManager(this);
    }

    private void getItemData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.   GETAHOOSBRANDPHP)
                        .setTag(GETAHOOSBRANDTag)
                        .setListener(this)
                        .setKeys(Constants.GETAHOOSBRANDKeys)
                        .setValues(new String[]{headerID})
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void initValuesToViews() {
        tvAppBarTitle.setText(getResources().getString(R.string.AH_Out_Of_Stock));

    }

    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_items_OutOfStk_Home);
        setCustomerLayoutManager();
        rvItems.setLayoutManager(new GridLayoutManager(this, 3));
        OutOfStockAdapter = new OutOfStockAHBrandNewAdapter(this, brand_list,headerID);
        rvItems.setAdapter(OutOfStockAdapter);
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

    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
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
            case GETAHOOSBRANDTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    brand_list.clear();
//                    tvCount.setText("0");
//                    tvNodata.setVisibility(View.VISIBLE);
                    OutOfStockAdapter.notifyDataSetChanged();
                }
                else {
//                    tvCount.setVisibility(View.VISIBLE);
//                    tvNodata.setVisibility(View.GONE);
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GETAHOOSBRANDJson, Constants.JSON_ARRAY_RESULT);
                    brand_list.clear();

                    for (int i = 0; i < res.length; i++) {
                        BrandDataModel model = new BrandDataModel();
                        model.setBrd_id(res[i][2]);
                        model.setBrd_name(res[i][1]);
                        model.setBrd_code(res[i][0]);
                        model.setBrd_img(res[i][3]);
                        model.setHeaderId(res[i][4]);
                        brand_list.add(model);
                    }

//                    ArrayList<DisputeDataModel> todayData = filterDate(tvDate.getText().toString());

//                    item_Adapter.updateList(todayData);
                    OutOfStockAdapter.notifyDataSetChanged();
//                    tvCount.setText(String.valueOf(item_list.size()));

                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(true)
                .show();
    }
}