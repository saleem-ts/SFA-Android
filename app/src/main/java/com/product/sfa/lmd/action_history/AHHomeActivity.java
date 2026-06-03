package com.product.sfa.lmd.action_history;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.lmd.action_history.AHLoadOut.AHLoadOutActivity;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryHeaderTableAdapter;
import com.product.sfa.lmd.action_history.AHDelivery.AHDeliveryHeaderActivity;
import com.product.sfa.lmd.action_history.AHLoadIn.LoadInHomeAHActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.lmd.action_history.AHReturn.AHReturnActivity;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetLoadOutAHPHP;
import static com.product.sfa.utils.volley.Constants.GetLoadOutAHRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetLoadOutAHTag;
import static com.product.sfa.utils.volley.Constants.GetReturnRequestHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetReturnRequestHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetReturnRequestHeaderTag;
import static com.product.sfa.utils.volley.Constants.SelAHDeliveryHeaderTag;
import static com.product.sfa.utils.volley.Constants.SelLoadInHeaderAHTag;

public class AHHomeActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    CardView cvLoadIn, cvLoadOut, cvDelivery,
            cvArCollection, cvGoodReturn;
    TextView tvActivityTitle,tvCusVisitsCount,tvOpportunityCount;
    RelativeLayout rlTitle;
    View albView;
    RecyclerView rvCustomerList;
    EditText etSearch;
    ImageView ivClear,ivMenu;
    public ProgressBar progressBar;
    CardView cvCusOpportunity;

    private AHHomeAdapter customer_adapter;
    private ArrayList<com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
    private ArrayList<CustomerVisitStatusDataModel> customer_list = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ahhome);
        CustomerVisitStatusTableAdapter.init(this);
        DeliveryHeaderTableAdapter.init(this);
        cast();
        initValuesToViews();
        listeners();
        getLoadInData();
        getDeliveryData();
        getReturnWithAndWithoutInvoiceData();
        getLoadOutData();
        getCustomerData();
        initCustomerRecyclerView();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getLoadOutData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetLoadOutAHPHP)
                    .setTag(GetLoadOutAHTag)
                    .setListener(this)
                    .setKeys(GetLoadOutAHRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),""})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }

    private void getDeliveryData() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.SelAHDeliveryHeaderPHP)
                    .setTag(SelAHDeliveryHeaderTag)
                    .setListener(this)
                    .setKeys(Constants.SelAHDeliveryHeaderRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),"0"})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getLoadInData() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.SelLoadInHeaderAHPHP)
                    .setTag(SelLoadInHeaderAHTag)
                    .setKeys(Constants.SelLoadInHeaderAHRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),"0"})
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setExcludePrinting("")
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getReturnWithAndWithoutInvoiceData() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetReturnRequestHeaderPHP)
                    .setTag(GetReturnRequestHeaderTag)
                    .setListener(this)
                    .setKeys(GetReturnRequestHeaderKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),""})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void getCustomerData() {
        try{
        customerVisitStatusActivityList.clear();
        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getCustomerSelectionActionHistory("Y"));
        tvCusVisitsCount.setText(String.valueOf(customerVisitStatusActivityList.size()));
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void listeners() {
        try{
        rlTitle.setOnClickListener(view -> {
            finish();
        });

        cvLoadIn.setOnClickListener(view -> {
            Intent intent = new Intent(AHHomeActivity.this, LoadInHomeAHActivity.class);
            startActivity(intent);

        });
        cvGoodReturn.setOnClickListener(view -> {
            Intent intent = new Intent(AHHomeActivity.this, AHReturnActivity.class);
            intent.putExtra("fromPage", "ahHome");
            startActivity(intent);
        });
        cvLoadOut.setOnClickListener(view -> {
            Intent intent = new Intent(AHHomeActivity.this, AHLoadOutActivity.class);
            startActivity(intent);
        });
        cvDelivery.setOnClickListener(view -> {
            Intent intent = new Intent(AHHomeActivity.this, AHDeliveryHeaderActivity.class);
            intent.putExtra("fromPage", "ahHome");
            startActivity(intent);
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_customer_selection);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlTitle = albView.findViewById(R.id.rl_back);
        cvLoadIn = findViewById(R.id.cv_loadin_action_history);
        cvLoadOut = findViewById(R.id.cv_loadout_action_history);
        tvCusVisitsCount = findViewById(R.id.tv_customer_visit_count);
        etSearch = findViewById(R.id.et_search);
        ivClear = findViewById(R.id.iv_clear);
        tvCusVisitsCount = findViewById(R.id.tv_customer_visit_count);
        rvCustomerList = findViewById(R.id.rv_customers_ah);
        cvCusOpportunity = findViewById(R.id.cv_customer_opportunity);
        tvOpportunityCount = findViewById(R.id.tv_opportunity_count);
        cvDelivery = findViewById(R.id.cv_delivery);
        cvArCollection = findViewById(R.id.cv_ar);
        cvGoodReturn = findViewById(R.id.cvGoodReturn);
        ivMenu = findViewById(R.id.iv_menu);
        progressBar = new ProgressBar(this);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void initValuesToViews() {
        try{
        tvActivityTitle.setText(getResources().getString(R.string.action_history));
        ivMenu.setVisibility(View.INVISIBLE);

        cvArCollection.setEnabled(false);
        cvArCollection.setAlpha(0.5f);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    @Override
    public void onBackPressed() {
        finish();
    }
    private void initCustomerRecyclerView() {
        try{
        setCustomerLayoutManager();
        customer_adapter = new AHHomeAdapter(this, customerVisitStatusActivityList);
        rvCustomerList.setAdapter(customer_adapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void setCustomerLayoutManager() {
        rvCustomerList.setLayoutManager(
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
        if (String.valueOf(tag).equals(Constants.GetReturnRequestHeaderTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (response.contains(Constants.JSON_NO_DATA)) {

                cvGoodReturn.setEnabled(false);
                cvGoodReturn.setAlpha(0.5f);
            } else {
                try {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetReturnRequestHeaderJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        cvGoodReturn.setEnabled(true);
                        cvGoodReturn.setAlpha(1f);
                    } else {
                        cvGoodReturn.setEnabled(false);
                        cvGoodReturn.setAlpha(0.5f);
                    }
                }catch (Exception e){
                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
                }
            }
        }
        else if (String.valueOf(tag).equals(Constants.SelLoadInHeaderAHTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (response.contains(Constants.JSON_NO_DATA)) {

                cvLoadIn.setEnabled(false);
                cvLoadIn.setAlpha(0.5f);
            } else {
                try {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SelLoadInHeaderAHJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        cvLoadIn.setEnabled(true);
                        cvLoadIn.setAlpha(1f);
                    } else {
                        cvLoadIn.setEnabled(false);
                        cvLoadIn.setAlpha(0.5f);
                    }
                }catch (Exception e){
                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
                }
            }
        }
        else if (String.valueOf(tag).equals(Constants.SelAHDeliveryHeaderTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (response.contains(Constants.JSON_NO_DATA)) {

                cvDelivery.setEnabled(false);
                cvDelivery.setAlpha(0.5f);
            } else {
                try {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SelAHDeliveryHeaderJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        cvDelivery.setEnabled(true);
                        cvDelivery.setAlpha(1f);
//
                    } else {
                        cvDelivery.setEnabled(false);
                        cvDelivery.setAlpha(0.5f);
                    }
                }catch (Exception e){
                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
                }
            }
        }
        else if (String.valueOf(tag).equals(Constants.GetLoadOutAHTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (response.contains(Constants.JSON_NO_DATA)) {

                cvLoadOut.setEnabled(false);
                cvLoadOut.setAlpha(0.5f);
            } else {
                try {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetLoadOutHeaderAHJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        cvLoadOut.setEnabled(true);
                        cvLoadOut.setAlpha(1f);
                    } else {
                        cvLoadOut.setEnabled(false);
                        cvLoadOut.setAlpha(0.5f);
                    }
                }catch (Exception e){
                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
                }
            }
        }

       } catch (Exception ex) {
           ex.printStackTrace();
           StackTraceElement element = ex.getStackTrace()[0];
           String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
           String fullMessage = String.valueOf(ex) + "\n" + location;
           showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
       }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.GetReturnRequestHeaderTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            cvGoodReturn.setEnabled(false);
            cvGoodReturn.setAlpha(0.5f);
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetReturnRequestHeaderTag);

        }
        else if (String.valueOf(tag).equals(Constants.SelLoadInHeaderAHTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            cvLoadIn.setEnabled(false);
            cvLoadIn.setAlpha(0.5f);
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SelLoadInHeaderAHTag);

        }
        else if (String.valueOf(tag).equals(Constants.SelAHDeliveryHeaderTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            cvDelivery.setEnabled(false);
            cvDelivery.setAlpha(0.5f);
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SelAHDeliveryHeaderTag);

        }
        else if (String.valueOf(tag).equals(Constants.GetLoadOutAHTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            cvLoadOut.setEnabled(false);
            cvLoadOut.setAlpha(0.5f);
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetLoadOutAHTag);

        }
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
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }
}