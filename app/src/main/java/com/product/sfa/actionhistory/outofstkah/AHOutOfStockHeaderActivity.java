package com.product.sfa.actionhistory.outofstkah;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.OutOfStkAhHeaderActivity;
import com.product.sfa.OutOfStockAhHomeAdapter;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.outofstk.outofstockdetail.OutOfStockDetailArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockHeaderTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AHCustomerFOCListKeys;
import static com.product.sfa.utils.volley.Constants.AHCustomerFOCListPHP;
import static com.product.sfa.utils.volley.Constants.AHCustomerFOCListTag;
import static com.product.sfa.utils.volley.Constants.GETAHOOSHEADERKeys;
import static com.product.sfa.utils.volley.Constants.GETAHOOSHEADERPHP;
import static com.product.sfa.utils.volley.Constants.GETAHOOSHEADERTag;
import static com.product.sfa.utils.volley.Constants.GetOutOfStockCustomerTag;

public class AHOutOfStockHeaderActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{


    private ImageView ivBack;
    private TextView tvActivityTitle, tvCount, tvNodata;
    RecyclerView rv_Inventory;
    AHOutOfStockHeaderAdapter item_Adapter;
    private ArrayList<OutOfStockDetailArrayList> item_list = new ArrayList<>();
    String fromPage, customerID,transaction_id ;
    RelativeLayout rl_Back;
    LanguageManager languageManager;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahout_of_stock_header);
            getIntentValues();
            cast();
            initView();
            action();
            initRecyclerView();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    @Override
    protected void onResume() {

        getItemData();
        super.onResume();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("fromPage")) {
            customerID = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException("No intentFlag and customerID has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customerID = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customerID);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);
    }
    private void action() {
        rl_Back.setOnClickListener(view -> {
            finish();
        });
    }

    private void initView() {
            tvActivityTitle.setText(getString(R.string.AH_Out_Of_Stock));
    }

    private void cast() {
        View ablView = findViewById(R.id.abl_item_avilability_ah_header);
        ivBack = ablView.findViewById(R.id.iv_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        tvCount = findViewById(R.id.tv_item_header_count);
        rv_Inventory = findViewById(R.id.rv_item_avilability_ah_header);
        tvNodata = findViewById(R.id.tv_survey_header_nodata);
        rl_Back = ablView.findViewById(R.id.rl_back);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
    }

    private void initRecyclerView() {
        LinearLayoutManager linearLayoutManager;
        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                false);
        rv_Inventory.setLayoutManager(linearLayoutManager);
        item_Adapter = new AHOutOfStockHeaderAdapter(AHOutOfStockHeaderActivity.this, item_list, fromPage);
        rv_Inventory.setAdapter(item_Adapter);
    }

    private void getItemData() {
        try{
            String customerId,cseID;
            if(fromPage.equals("ah")){
                customerId = customerID;
                cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            }   else {
                customerId = "";
                cseID = "";
            }
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GETAHOOSHEADERPHP)
                        .setListener(this)
                        .setKeys(GETAHOOSHEADERKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),customerId,cseID})
                        .setTag(GETAHOOSHEADERTag)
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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
            case GETAHOOSHEADERTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    item_list.clear();
                    tvCount.setText("0");
                    tvNodata.setVisibility(View.VISIBLE);
                    item_Adapter.notifyDataSetChanged();
                }
                else {
                    tvCount.setVisibility(View.VISIBLE);
                    tvNodata.setVisibility(View.GONE);
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GETAHOOSHEADERJson, Constants.JSON_ARRAY_RESULT);
                    item_list.clear();

                    for (int i = 0; i < res.length; i++) {
                        OutOfStockDetailArrayList model = new OutOfStockDetailArrayList();
                        model.setCusId(res[i][1]);
                        model.setCusCode(res[i][0]);
                        model.setCusName(res[i][2]);
                        model.setDate(res[i][3]);
                        model.setTime(res[i][4]);
                        model.setTransactionId(res[i][5]);

                        item_list.add(model);
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    item_Adapter.notifyDataSetChanged();
                    tvCount.setText(String.valueOf(item_list.size()));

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