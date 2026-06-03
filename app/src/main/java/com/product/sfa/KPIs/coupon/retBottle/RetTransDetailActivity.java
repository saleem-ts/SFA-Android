package com.product.sfa.KPIs.coupon.retBottle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customerprofile.securityDeposit.SecurityDepositAdapter;
import com.product.sfa.customer.customeroperation.customerprofile.securityDeposit.SecurityDepositArrayList;
import com.product.sfa.inventory.loadin.loadindetails.LoadInConfirmFragmentListener;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;

public class RetTransDetailActivity extends AppCompatActivity implements LoadInConfirmFragmentListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners{
    RelativeLayout rlTitle, rlBack;
    View albView;
    ImageView ivBack;
    TextView currAvailableDeposit , currentRBStock,tvActivityTitle;
    String cre_ID,isPage;
    RecyclerView rvItems;
    RetDetailAdapter securityDepositAdapter;
    ArrayList<ReturnBottleDataModel> invProductListNew = new ArrayList<>();
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        CouponSecurityHeaderTableAdapter.init(this);
        setContentView(R.layout.activity_ret_trans_detail);
        getIntentValues();

        cast();
        initValuesToViews();
        initItemsRecyclerView();
        SecurityDepositCall();


        listeners();
        } catch (Exception ex) {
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
        rlTitle = albView.findViewById(R.id.rl_title);
        rvItems = findViewById(R.id.rvItems);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        currAvailableDeposit = findViewById(R.id.Current_Available_Deposit);
        currentRBStock = findViewById(R.id.Current_RB_Stock_Value);
        progressBar = new ProgressBar(this);
    }
    private void initValuesToViews() {

            tvActivityTitle.setText(getResources().getString(R.string.Return_Details));

    }


    private void getIntentValues() {
        if (getIntent().hasExtra("cre_ID")) {
            cre_ID = getIntent().getStringExtra("cre_ID");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cre_ID = savedInstanceState.getString("cre_ID");



    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        CustomerTransactionMasterTableAdapter.init(this);
        outState.putString("customer_id", cre_ID);

    }


    private void initItemsRecyclerView() {
        //rvItems= findViewById(R.id.rv_Cus_item_list);
        try{
        setCustomerLayoutManager();
        securityDepositAdapter= new RetDetailAdapter( this, invProductListNew);
        rvItems.setAdapter(securityDepositAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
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
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + ConstantsNew.SelCouponReturnEmptyBottleDetailPHP)
                    .setTag(ConstantsNew.SelCouponReturnEmptyBottleDetailTag)
                    .setKeys(ConstantsNew.SelCouponReturnEmptyBottleDetailKeys)
                    .setValues(new String[]{cre_ID})
                    // .setValues(new String[]{"557", "", "1", getString(R.string.datakey)})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {

            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", Constants.GetCouponSecurityDetailsTag, null);
        }
        } catch (Exception ex) {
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

        try{
        switch (String.valueOf(tag)) {
            case ConstantsNew.SelCouponReturnEmptyBottleDetailTag: {

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }
                    invProductListNew.clear();
                    securityDepositAdapter.notifyDataSetChanged();


                }
                else {

                    invProductListNew.clear();
                    securityDepositAdapter.notifyDataSetChanged();
                    handleResponseLoadInDetail(response);
                }

                break;
            }}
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
            String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.SelCouponReturnEmptyBottleDetailJson, Constants.JSON_ARRAY_RESULT);
            if (res.length > 0) {
                invProductListNew.clear();
                int i = 0;
                for (String[] re : res) {
                    ReturnBottleDataModel model = new ReturnBottleDataModel();
                    //model.setPrdId(re[0]);
                    model.setPrdCode(re[0]);
                    model.setPrdName(re[1]);
                    model.setQty(re[3]);
                    invProductListNew.add(model);


                }
                securityDepositAdapter.notifyDataSetChanged();
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }

            }
        }catch (Exception e) {


        }
    }
}