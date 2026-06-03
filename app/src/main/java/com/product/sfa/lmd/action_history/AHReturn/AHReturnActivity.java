package com.product.sfa.lmd.action_history.AHReturn;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.lmd.customer.customeroperation.Return.ReturnDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetReturnRequestHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetReturnRequestHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetReturnRequestHeaderTag;

public class AHReturnActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    View inventView;
    RelativeLayout rl1;
    ImageView ivBack, ivSearch, ivClear, ivFilter;
    EditText etSearch;
    TextView tvTitle, tvNodata;
    String fully_delivered, partially_delivered, not_delivered, not_processed, lo_not_processed, lo_not_delivered;
    TextView tvWithoutInvoiceCount,tvWithInvoiceCount;
    RecyclerView rvReturns;
    private ArrayList<ReturnDataModel> return_List = new ArrayList<>();
    private ArrayList<ReturnDataModel> withInvoiceList, withoutInvoiceList;
    private AHReturnAdapter delAdapter;
    Boolean withInv = true, withoutInv = true;
    CardView cvWithInvoice, cvWithoutInvoice;
    ProgressBar progressBar;
    String cus_id,fromPage;
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ahreturn);
        intentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        listner();
    }
    @Override
    protected void onResume() {
        super.onResume();
        if(fromPage.equals("ahHome")) {
            getReturnWithAndWithoutInvoiceData();
        }else {
            getCusReturnWithAndWithoutInvoiceData();
        }
    }

    private void intentValues() {
        if (getIntent().hasExtra("fromPage")) {
            cus_id = getIntent().getStringExtra("cus_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }
    private void getReturnWithAndWithoutInvoiceData() {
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


    }
    private void getCusReturnWithAndWithoutInvoiceData() {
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
                    .setValues(new String[]{LoginSharedPref.getRouteId(),cus_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }


    }
    private void cast() {
        inventView = findViewById(R.id.abl_Cus_item_list_);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        tvNodata = findViewById(R.id.tv_nodata);
        tvWithoutInvoiceCount = findViewById(R.id.tv_without_invoice_count_kpi);
        tvWithInvoiceCount = findViewById(R.id.tv_with_invoice_count);
        inventView = findViewById(R.id.abl_Cus_item_list_);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        cvWithInvoice = findViewById(R.id.rl_with_invoice);
        cvWithoutInvoice = findViewById(R.id.rl_without_invoice);
        withInvoiceList = new ArrayList<>();
        withoutInvoiceList = new ArrayList<>();
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);

    }
    private void initValuesToViews() {
        tvTitle.setText(R.string.Scheduled_Return);
        cvWithInvoice.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvWithoutInvoice.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));

    }
    private void listner() {
        rl1.setOnClickListener(view -> {
            finish();
        });
//        cvWithInvoice.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                if (withInv) {
//                    withInv = false;
//                    cvWithInvoice.setBackground(getResources().getDrawable(R.drawable.background_ar));
//                    delAdapter.updateList(filter());
//
//                } else {
//                    withInv = true;
//                    cvWithInvoice.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
//                    delAdapter.updateList(filter());
//
//                }
//            }
//
//        });
//        cvWithoutInvoice.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                if (withoutInv) {
//                    withoutInv = false;
//                    cvWithoutInvoice.setBackground(getResources().getDrawable(R.drawable.background_ar));
//                    delAdapter.updateList(filter());
//
//                } else {
//                    withoutInv = true;
//                    cvWithoutInvoice.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
//                    delAdapter.updateList(filter());
//
//                }
//            }
//
//        });
    }
    private ArrayList<ReturnDataModel> filter() {
        ArrayList<ReturnDataModel> filerList = new ArrayList<>();
        for (int i = 0; i < return_List.size(); i++) {
            if (withInv) {
                if (!(return_List.get(i).getInv_InvoiceID().equals(""))) {
                    filerList.add(return_List.get(i));
                }
            }

            if (withoutInv) {
                if (return_List.get(i).getInv_InvoiceID().equals("")) {
                    filerList.add(return_List.get(i));
                }
            }

        }

        return filerList;
    }

    private void clearData() {
        return_List.clear();
        delAdapter.notifyDataSetChanged();
    }
    private void initItemsRecylerView() {
        rvReturns = findViewById(R.id.rv_delivery_in_kpi);
        setCustomerLayoutManager();
        delAdapter = new AHReturnAdapter(this, return_List);
        rvReturns.setAdapter(delAdapter);

    }

    private void setCustomerLayoutManager() {
        rvReturns.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );

    }

    private void setWithInvoiceCount(int count) {

        tvWithInvoiceCount.setText(String.valueOf(count));
    }

    private void setWithoutInvoiceCount(int count) {
        tvWithoutInvoiceCount.setText(String.valueOf(count));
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
            case GetReturnRequestHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNodata.setVisibility(View.VISIBLE);

                } else {
                    try {
                        tvNodata.setVisibility(View.GONE);
                        withInvoiceList.clear();
                        withoutInvoiceList.clear();
                        return_List.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetReturnRequestHeaderJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            ReturnDataModel model = new ReturnDataModel();

                            model.setInvoiceNumber(res[i][0]);
                            model.setRrh_RequestNumber(res[i][1]);
                            model.setDate(res[i][2]);
                            model.setCus_ID(res[i][3]);
                            model.setRrh_ID(res[i][4]);
                            model.setInv_InvoiceID(res[i][5]);
                            model.setType(res[i][6]);
                            model.setSalID(res[i][7]);
                            model.setCus_Code(res[i][8]);
                            if(languageManager.getLang().equals("en")){
                                model.setCus_Name(res[i][9]);
                                model.setType(res[i][6]);
                            }else {
                                model.setCus_Name(res[i][11]);
                                model.setType(res[i][10]);

                            }

                            if (res[i][5] != null && !res[i][5].trim().isEmpty()) {
                                try {
                                    int invoiceId = Integer.parseInt(res[i][5].trim());
                                    if (invoiceId > 0) {
                                        withInvoiceList.add(model);
                                    } else {
                                        withoutInvoiceList.add(model);
                                    }
                                } catch (NumberFormatException e) {
                                    withoutInvoiceList.add(model);
                                }
                            } else {
                                withoutInvoiceList.add(model);
                            }
                            return_List.add(model);
                        }
                        setWithInvoiceCount(withInvoiceList.size());
                        setWithoutInvoiceCount(withoutInvoiceList.size());
                        delAdapter.notifyDataSetChanged();
                        progressBar.dismiss();
                    }catch (Exception e){
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");

                    }
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetReturnRequestHeaderTag) {
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
        }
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