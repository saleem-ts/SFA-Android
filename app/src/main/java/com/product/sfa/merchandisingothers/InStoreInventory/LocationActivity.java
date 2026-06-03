package com.product.sfa.merchandisingothers.InStoreInventory;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.InStoreInventoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.InstoreInventoryDetailTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelectLocKeys;
import static com.product.sfa.utils.volley.Constants.SelectLocPHP;
import static com.product.sfa.utils.volley.Constants.SelectLocTag;

public class LocationActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners  {

    RelativeLayout rladdnew,rlBack;
    RecyclerView rvRequest;
    View albView;
    ImageView ivBack;
    TextView tvActivityTitle,tvNoData;
    String customer_id,transaction_id,fromPage;
    TextView tvRequestCount;
    private ArrayList<InstoreInventoryDataModel> locList = new ArrayList<>();
    private LocationAdapter locationAdapter;
    ProgressBar progressBar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        InStoreInventoryTableAdapter.init(this);
        InstoreInventoryDetailTableAdapter.init(this);
        setContentView(R.layout.activity_location);
        cast();
        getIntentValues();
        initValuesToViews();
        initCustomerRecyclerView();
        //getRequestData();
        listeners();

    }

    @Override
    public void onResume() {
        super.onResume();

        InStoreInventoryTableAdapter.deleteTempTable();
        InstoreInventoryDetailTableAdapter.deleteTempTable();
        progressBar.setCancelable(false);
        progressBar.show();
        getRequestData();

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage= getIntent().getStringExtra("fromPage");

        } else {
            throw new RuntimeException("No customerId has been send via intent");
        }
    }


    private void getRequestData() {
        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + SelectLocPHP)
                .setTag(SelectLocTag)
                .setListener(this)
                .setKeys(SelectLocKeys)
                .setValues(new String[]{
                        LoginSharedPref.getRouteId(), customer_id,cseID
                })
                .setSupplementary(null)
                .setLogfile(true)
                .start();
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.Instore_Inventory));

    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });


    }

    private void initCustomerRecyclerView() {
        rvRequest = findViewById(R.id.rv_new_open_request_header);
        setCustomerLayoutManager();
        locationAdapter = new LocationAdapter(this, locList,customer_id,transaction_id,fromPage);
        rvRequest.setAdapter(locationAdapter);
    }
    private void setCustomerLayoutManager() {
        rvRequest.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void cast() {
        albView = findViewById(R.id.abl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rladdnew = findViewById(R.id.rl_add_new_request_header);
        tvRequestCount = findViewById(R.id.tv_open_request_header_count);
        progressBar= new ProgressBar(this);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.SelectLocTag) {
            locList.clear();
            if (response.contains(Constants.JSON_NO_DATA)) {
                //  showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                locList.clear();
                tvRequestCount.setText(String.valueOf(locList.size()));
                locationAdapter.notifyDataSetChanged();
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelectLocJson,
                        Constants.JSON_ARRAY_RESULT);

                for (int i=0;i<res.length;i++)
                {
                    InstoreInventoryDataModel model = new InstoreInventoryDataModel();
                    model.setLocId(res[i][0]);
                    model.setLocation(res[i][1]);
                    model.setStatus(res[i][2]);

                    locList.add(model);
                }
                tvRequestCount.setText(String.valueOf(locList.size()));
                locationAdapter.notifyDataSetChanged();
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.SelectSpecialPriceRequestTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }



    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

}