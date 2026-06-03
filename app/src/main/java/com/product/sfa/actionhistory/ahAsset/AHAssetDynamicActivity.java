package com.product.sfa.actionhistory.ahAsset;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AHServiceRequest.ServiceRequestActivity;
import com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.AllServiceJobActivity;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AssetAddingRequest.AssetAddingRequestActivity;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AssetRemoving.AssetRemovingActivity;
import com.product.sfa.actionhistory.FieldServiceActionHistory.FSDynamicArrayList;
import com.product.sfa.actionhistory.FieldServiceActionHistory.FSDynamicListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.coolertracking.CoolersActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AssetTrackingHeaderAHPHP;
import static com.product.sfa.utils.volley.Constants.AssetTrackingHeaderAHTag;

public class AHAssetDynamicActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack, FSDynamicListener {
    TextView tvTitle;
    ImageView iv_back;
    View albView;
    RelativeLayout rl_title, rlBack;
    String customer_id, transaction_id, fromPage, taskId, pageName,cusData;
    RecyclerView rv_dynamic;
    RecyclerView.LayoutManager layoutManager;
    AHAssetDynamicAdapter dynamicAdapter;
    String cseID;
    private ArrayList<FSDynamicArrayList> dynamicArrayLists = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            CustomerVisitStatusTableAdapter.init(this);
            setContentView(R.layout.activity_a_h_asset_dynamic);
            getIntentValues();
            cast();
            initValuesToViews();
            listeners();
            setDynamicRv();
            setInitforAssetTransactionData();
            getAssetData();

            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void initValuesToViews() {
        tvTitle.setText("AH "+getResources().getString(R.string.Assets));
    }

    public void setDynamicRv() {
        rv_dynamic = findViewById(R.id.rv_dynamic);
        layoutManager = new LinearLayoutManager(this,
                LinearLayoutManager.VERTICAL,
                false) {

        };
        rv_dynamic.setHasFixedSize(true);
        rv_dynamic.setLayoutManager(layoutManager);
        dynamicAdapter = new AHAssetDynamicAdapter(this, dynamicArrayLists);
        rv_dynamic.setAdapter(dynamicAdapter);
    }

    private void setInitforAssetTransactionData() {
        dynamicArrayLists.clear();
//        String[] name = {getResources().getString(R.string.asset_adding_requests), getResources().getString(R.string.Asset_Removal_Request),
//                getResources().getString(R.string.Service_Requests),getResources().getString(R.string.servicejobs),getResources().getString(R.string.asset_tracking)};
        String[] name = {getResources().getString(R.string.Asset_Delivered),getResources().getString(R.string.Asset_returned),getResources().getString(R.string.asset_adding_requests), getResources().getString(R.string.Asset_Removal_Request),getResources().getString(R.string.asset_tracking)};
        String[] id = {"1", "2", "3", "4","5"};
        int[] img = {R.drawable.asset_deliver, R.drawable.asset_returned,R.drawable.adding, R.drawable.remove1,R.drawable.asset};
//        int[] img = {R.drawable.adding, R.drawable.remove1, R.drawable.sr, R.drawable.sj, R.drawable.asset};


        for (int i = 0; i < id.length; i++) {
            FSDynamicArrayList list = new FSDynamicArrayList();
            list.setDone(false);
            list.setEnable(false);
            list.setVisible(false);
            list.setFnName(name[i]);
            list.setId(id[i]);
            list.setImg(img[i]);
            dynamicArrayLists.add(list);
        }
        dynamicAdapter.updateList(filterByAssetTransaction());

    }

    private ArrayList<FSDynamicArrayList> filterByAssetTransaction() {
        ArrayList<FSDynamicArrayList> Alist = new ArrayList<>();
        for (int i = 0; i < dynamicArrayLists.size(); i++) {
            if (dynamicArrayLists.get(i).isVisible()) {
                Alist.add(dynamicArrayLists.get(i));
            }
        }
        return Alist;
    }


    @Override
    public void onBackPressed() {
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
            pageName = getIntent().getStringExtra("pageName");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
    protected void onResume() {
        super.onResume();
        setInitforAssetTransactionData();
//        getAssetAddingData();
//        getAssetRemovingData();
//        getItemData();
        getAssetData();

    }
    private void getAssetData() {
        try{
            if(fromPage.equals("CusOp")) {
                cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            }
            else {
                cseID = "";
                customer_id = "";
            }
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.SelAssetActionHistoryCountPHP)
                        .setTag(Constants.SelAssetActionHistoryCountTag)
                        .setListener(this)
                        .setKeys(Constants.SelAssetActionHistoryCountKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode(),customer_id,cseID})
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);


    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        rl_title = albView.findViewById(R.id.rl_title);
        tvTitle = albView.findViewById(R.id.tv_activity_title);
        iv_back = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
    }

    @Override
    public void OnClick(String id) {
        switch (id) {
            case "1": {
                Intent intent = new Intent(AHAssetDynamicActivity.this, AHDeliverNewAssetActivity.class);
                intent.putExtra("fromPage", fromPage);
                intent.putExtra("custID", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);
            }
            break;
            case "2": {
                Intent intent = new Intent(AHAssetDynamicActivity.this, AHAssetReturnActivity.class);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("custID", customer_id);
                intent.putExtra("fromPage", fromPage);
                startActivity(intent);
            }
            break;
            case "3": {
                Intent intent = new Intent(AHAssetDynamicActivity.this, AssetAddingRequestActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", fromPage);
                startActivity(intent);
            }
            break;
            case "4": {
                Intent intent = new Intent(AHAssetDynamicActivity.this, AssetRemovingActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", fromPage);
                startActivity(intent);
            }
            break;
            case "5": {
                Intent intent = new Intent(AHAssetDynamicActivity.this, CoolersActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", "ahHome");
                startActivity(intent);
            }
            break;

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
        if (String.valueOf(tag).equals(Constants.GetAssetAddRequestAHTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetAssetAddRequestAHJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {

                }

            }
        }
        else if (String.valueOf(tag).equals(Constants.GetAssetRemoveRequestAHTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetAssetRemoveRequestAHJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                }

            }
        }
        else if (String.valueOf(tag).equals(Constants.SelAssetActionHistoryCountTag)) {

            if (response.contains(Constants.JSON_NO_DATA)) {
            }
            else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SelAssetActionHistoryCountJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (!res[0][3].equals("0")) {
                        dynamicArrayLists.get(0).setVisible(true);
                        dynamicArrayLists.get(0).setEnable(true);
                    }
                    if (!res[0][4].equals("0")) {
                        dynamicArrayLists.get(1).setVisible(true);
                        dynamicArrayLists.get(1).setEnable(true);
                    }
                    if (!res[0][0].equals("0")) {
                        dynamicArrayLists.get(2).setVisible(true);
                        dynamicArrayLists.get(2).setEnable(true);
                    }
                    if (!res[0][1].equals("0")) {
                        dynamicArrayLists.get(3).setVisible(true);
                        dynamicArrayLists.get(3).setEnable(true);
                    }
                    if (!res[0][2].equals("0")) {
                        dynamicArrayLists.get(4).setVisible(true);
                        dynamicArrayLists.get(4).setEnable(true);
                    }

                }
                dynamicAdapter.updateList(filterByAssetTransaction());
            }
        }



    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
}