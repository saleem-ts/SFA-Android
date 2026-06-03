package com.product.sfa.customer.customeroperation.customerprofile.securityDeposit;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.loadindetails.LoadInConfirmFragmentListener;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;

public class SecurityDepositDetailActivity extends AppCompact implements LoadInConfirmFragmentListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners{
    RelativeLayout rlTitle, rlBack;
    View albView;
    ImageView ivBack;
    TextView currAvailableDeposit , currentRBStock,tvActivityTitle;
    String customer_id,isPage;
    RecyclerView rvItems;
    SecurityDepositAdapter securityDepositAdapter;
    ArrayList<SecurityDepositArrayList> invProductListNew = new ArrayList<>();
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            CouponSecurityHeaderTableAdapter.init(this);
            CustomerTransactionMasterTableAdapter.init(this);
            setContentView(R.layout.activity_security_deposit_detail);
            getIntentValues();

            cast();
            initValuesToViews();
            initItemsRecyclerView();
            SecurityDepositCall();


            listeners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            rlTitle = albView.findViewById(R.id.rl_title);
            rvItems = findViewById(R.id.rvItems);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            currAvailableDeposit = findViewById(R.id.Current_Available_Deposit);
            currentRBStock = findViewById(R.id.Current_RB_Stock_Value);
            progressBar = new ProgressBar(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void initValuesToViews() {
        try {
            if (isPage.equals("isPage"))
                tvActivityTitle.setText(getResources().getString(R.string.Current_RB_Stocks));
            else
                tvActivityTitle.setText(getResources().getString(R.string.Security_Deposit_Details));
            currAvailableDeposit.setText(CouponSecurityHeaderTableAdapter.getCurrAvailableDeposit(customer_id));
            currentRBStock.setText(CouponSecurityHeaderTableAdapter.getRBStockValue(customer_id));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            isPage = getIntent().getStringExtra("isPage");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");



    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);

    }


    private void initItemsRecyclerView() {
        try {
            setCustomerLayoutManager();
            securityDepositAdapter = new SecurityDepositAdapter(this, invProductListNew);
            rvItems.setAdapter(securityDepositAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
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

    @Override
    public void onBackPressed() {
        finish();
    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }


    private void SecurityDepositCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetCouponSecurityDetailsPHP)
                    .setTag(Constants.GetCouponSecurityDetailsTag)
                    .setKeys(Constants.GetCouponSecurityDetailsKeys)
                    .setValues(new String[]{customer_id})
                    // .setValues(new String[]{"557", "", "1", getString(R.string.datakey)})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {

            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", Constants.GetCouponSecurityDetailsTag, null);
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


    @Override
    public void LoadInConfirm(String comment, Bitmap img) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {

            switch (String.valueOf(tag)) {
                case Constants.GetCouponSecurityDetailsTag: {

                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        invProductListNew.clear();
                        securityDepositAdapter.notifyDataSetChanged();


                    } else {

                        invProductListNew.clear();
                        handleResponseLoadInDetail(response);
                        securityDepositAdapter.notifyDataSetChanged();

                    }

                    break;
                }
            }
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        switch (String.valueOf(tag)) {
            case Constants.GetCouponSecurityDetailsTag: {


                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }

                break;
            }}


    }

    private void handleResponseLoadInDetail(String response) {
        try {
            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetCouponSecurityDetailsJson, Constants.JSON_ARRAY_RESULT);
            if (res.length > 0) {
                invProductListNew.clear();
                int i = 0;
                for (String[] re : res) {
                    SecurityDepositArrayList model = new SecurityDepositArrayList();
                    //model.setPrdId(re[0]);
                    model.setPrdCode(re[2]);
                    model.setPrdName(re[3]);
                    model.setDepositValue(re[4]);
                    model.setQuantity(re[5]);
                    model.setLineTotal(re[6]);
                    invProductListNew.add(model);


                }
                securityDepositAdapter.notifyDataSetChanged();
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }

            }
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
}