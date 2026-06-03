package com.product.sfa.actionhistory.FieldServiceActionHistory;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.FieldserviceKpi.AssetAddingRequestKpi.AssetAddingRequestKpiActivity;
import com.product.sfa.KPIs.FieldserviceKpi.AssetAddingRequestKpi.AssetAddingRequestKpiModel;
import com.product.sfa.KPIs.FieldserviceKpi.AssetTrackingHeaderKpiActivity;
import com.product.sfa.R;
import com.product.sfa.actionhistory.AssetTrack.AssetTrackingHeaderAHActivity;
import com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.AllServiceJobActivity;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AssetAddingRequest.AssetAddingRequestActivity;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AssetRemoving.AssetRemovingActivity;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AHServiceRequest.ServiceRequestActivity;
import com.product.sfa.merchandising.coolertracking.CoolersActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AssetTrackingHeaderAHPHP;
import static com.product.sfa.utils.volley.Constants.AssetTrackingHeaderAHTag;

public class AHFieldServiceDynamicActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack,FSDynamicListener{
    TextView tvTitle;
    ImageView iv_back;
    View albView;
    RelativeLayout rl_title, rlBack;
    CardView cvInitial, cvFinal, cvComplaints, cvCompetitor, cvAssettracking, cvMessage, cvStart, cvExit,
            cvSurvey, cvOutOfStock, cvBrochure, cvItemPricing, cvBrochure2, cvSurvey2, cvInventory, cv_item_availablity;
    String customer_id, transaction_id, fromPage, taskId, pageName,cusData;
    RecyclerView rv_dynamic;
    RecyclerView.LayoutManager layoutManager;
    FieldServiceDynamicAdapter fieldServiceDynamicAdapter;
    private ArrayList<FSDynamicArrayList> dynamicArrayLists = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            CustomerVisitStatusTableAdapter.init(this);
            setContentView(R.layout.activity_a_h_field_service_dynamic);
            getIntentValues();
            cast();
            initValuesToViews();
            listeners();
            setDynamicRv();
            setInitforFieldServiceTransactionData();
    //        getAssetAddingData();
    //        getAssetRemovingData();
            getServiceRequestData();
            getServiceJobData();
    //        getItemData();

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
        tvTitle.setText(R.string.field_service);
    }

    public void setDynamicRv() {
        rv_dynamic = findViewById(R.id.rv_dynamic);
        layoutManager = new LinearLayoutManager(this,
                LinearLayoutManager.VERTICAL,
                false) {

        };
        rv_dynamic.setHasFixedSize(true);
        rv_dynamic.setLayoutManager(layoutManager);
        fieldServiceDynamicAdapter = new FieldServiceDynamicAdapter(this, dynamicArrayLists);
        rv_dynamic.setAdapter(fieldServiceDynamicAdapter);
    }

    private void setInitforFieldServiceTransactionData() {
        dynamicArrayLists.clear();
        String[] name = {
                getResources().getString(R.string.Service_Requests),getResources().getString(R.string.servicejobs)};
        String[] id = { "1", "2"};
        int[] img = { R.drawable.sr, R.drawable.sj};

        for (int i = 0; i < id.length; i++) {
            FSDynamicArrayList list = new FSDynamicArrayList();
            list.setDone(false);
            list.setEnable(false);
            list.setVisible(true);
            list.setFnName(name[i]);
            list.setId(id[i]);
            list.setImg(img[i]);
            dynamicArrayLists.add(list);
        }

        fieldServiceDynamicAdapter.updateList(filterByFieldServiceTransaction());

        // initValuesToViews();
    }

    private ArrayList<FSDynamicArrayList> filterByFieldServiceTransaction() {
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
        setInitforFieldServiceTransactionData();
//        getAssetAddingData();
//        getAssetRemovingData();
        getServiceRequestData();
        getServiceJobData();
//        getItemData();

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
                Intent intent = new Intent(AHFieldServiceDynamicActivity.this, ServiceRequestActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", fromPage);
                startActivity(intent);
            }
            break;
            case "2": {
                Intent intent = new Intent(AHFieldServiceDynamicActivity.this, AllServiceJobActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", fromPage);
                startActivity(intent);
            }
            break;


        }
    }
    private void getAssetAddingData() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetAssetAddRequestAHPHP)
                    .setTag(Constants.GetAssetAddRequestAHTag)
                    .setListener(this)
                    .setKeys(Constants.GetAssetAddRequestAHKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),customer_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            dynamicArrayLists.get(0).setVisible(false);
            dynamicArrayLists.get(0).setEnable(false);
            fieldServiceDynamicAdapter.updateList(filterByFieldServiceTransaction());

        }

    }
    private void getAssetRemovingData() {

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetAssetRemoveRequestAHPHP)
                    .setTag(Constants.GetAssetRemoveRequestAHTag)
                    .setListener(this)
                    .setKeys(Constants.GetAssetRemoveRequestAHKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),customer_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            dynamicArrayLists.get(1).setVisible(false);
            dynamicArrayLists.get(1).setEnable(false);
            fieldServiceDynamicAdapter.updateList(filterByFieldServiceTransaction());

        }

    }
    private void getServiceRequestData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetServiceRequestHeaderAHPHP)
                        .setTag(Constants.GetServiceRequestHeaderAHTag)
                        .setListener(this)
                        .setKeys(Constants.GetServiceRequestHeaderAHKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),customer_id})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                dynamicArrayLists.get(1).setVisible(false);
                dynamicArrayLists.get(1).setEnable(false);
                fieldServiceDynamicAdapter.updateList(filterByFieldServiceTransaction());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void getServiceJobData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetServiceJobHeaderAHPHP)
                        .setTag(Constants.GetServiceJobHeaderAHTag)
                        .setListener(this)
                        .setKeys(Constants.GetServiceJobHeaderAHKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),customer_id})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                dynamicArrayLists.get(3).setVisible(false);
                dynamicArrayLists.get(3).setEnable(false);
                fieldServiceDynamicAdapter.updateList(filterByFieldServiceTransaction());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private void getItemData() {

//        for (int i = 0; i < AccessPoint.length; i++) {
//            AssetTrackingHeaderKpiModel model = new AssetTrackingHeaderKpiModel();
//
//            model.setAssetheader(AccessPoint[i]);
//            model.setAssetdesc(Location[i]);
//
//            assetList.add(model); //saving data into arraylist
//
//        }
//        assetTrackingHeaderKpiAdapter.notifyDataSetChanged(); //notify to the adapater

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + AssetTrackingHeaderAHPHP)
                    .setKeys(Constants.AssetTrackingHeaderAHKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),customer_id, CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id)})
                    .setTag(AssetTrackingHeaderAHTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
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
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicArrayLists.get(0).setVisible(false);
                dynamicArrayLists.get(0).setEnable(false);
                fieldServiceDynamicAdapter.updateList(filterByFieldServiceTransaction());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetAssetAddRequestAHJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    dynamicArrayLists.get(0).setVisible(true);
                    dynamicArrayLists.get(0).setEnable(true);

                }
                fieldServiceDynamicAdapter.updateList(filterByFieldServiceTransaction());
//                for (int i=0;i<dynamicFieldServiceTransactionArraylists.size();i++){
//                    if (dynamicFieldServiceTransactionArraylists.get(i).isVisible){
//                        tvFieldServiceTransaction.setVisibility(View.VISIBLE);
//                        break;
//                    }
//                }

            }
        }else if (String.valueOf(tag).equals(Constants.GetAssetRemoveRequestAHTag)) {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicArrayLists.get(1).setVisible(false);
                dynamicArrayLists.get(1).setEnable(false);
                fieldServiceDynamicAdapter.updateList(filterByFieldServiceTransaction());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetAssetRemoveRequestAHJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    dynamicArrayLists.get(1).setVisible(true);
                    dynamicArrayLists.get(1).setEnable(true);
                }
                fieldServiceDynamicAdapter.updateList(filterByFieldServiceTransaction());
//                for (int i=0;i<dynamicFieldServiceTransactionArraylists.size();i++){
//                    if (dynamicFieldServiceTransactionArraylists.get(i).isVisible){
//                        tvFieldServiceTransaction.setVisibility(View.VISIBLE);
//                        break;
//                    }
//                }

            }
        }else if (String.valueOf(tag).equals(Constants.GetServiceRequestHeaderAHTag)) {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicArrayLists.get(0).setVisible(false);
                dynamicArrayLists.get(0).setEnable(false);
                fieldServiceDynamicAdapter.updateList(filterByFieldServiceTransaction());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetServiceRequestHeaderAHJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    dynamicArrayLists.get(0).setVisible(true);
                    dynamicArrayLists.get(0).setEnable(true);
                }
                fieldServiceDynamicAdapter.updateList(filterByFieldServiceTransaction());
//                for (int i=0;i<dynamicFieldServiceTransactionArraylists.size();i++){
//                    if (dynamicFieldServiceTransactionArraylists.get(i).isVisible){
//                        tvFieldServiceTransaction.setVisibility(View.VISIBLE);
//                        break;
//                    }
//                }

            }
        }else if (String.valueOf(tag).equals(Constants.GetServiceJobHeaderAHTag)) {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicArrayLists.get(1).setVisible(false);
                dynamicArrayLists.get(1).setEnable(false);
                fieldServiceDynamicAdapter.updateList(filterByFieldServiceTransaction());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetServiceJobHeaderAHJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    dynamicArrayLists.get(1).setVisible(true);
                    dynamicArrayLists.get(1).setEnable(true);
                }
                fieldServiceDynamicAdapter.updateList(filterByFieldServiceTransaction());
//                for (int i=0;i<dynamicFieldServiceTransactionArraylists.size();i++){
//                    if (dynamicFieldServiceTransactionArraylists.get(i).isVisible){
//                        tvFieldServiceTransaction.setVisibility(View.VISIBLE);
//                        break;
//                    }
//                }

            }
        }
        switch (String.valueOf(tag)) {
            case AssetTrackingHeaderAHTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    dynamicArrayLists.get(4).setVisible(false);
                    dynamicArrayLists.get(4).setEnable(false);
                    fieldServiceDynamicAdapter.updateList(filterByFieldServiceTransaction());
                } else {


                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.AssetTrackingHeaderAHJson, Constants.JSON_ARRAY_RESULT);

                    if (res.length > 0) {
                        dynamicArrayLists.get(4).setVisible(true);
                        dynamicArrayLists.get(4).setEnable(true);
                    }
                    fieldServiceDynamicAdapter.updateList(filterByFieldServiceTransaction());
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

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