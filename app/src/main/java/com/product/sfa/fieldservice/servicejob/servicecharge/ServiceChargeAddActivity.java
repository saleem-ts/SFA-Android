package com.product.sfa.fieldservice.servicejob.servicecharge;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.bluetooth.BluetoothProfile;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.fieldservice.servicejob.itemparts.ApprovalListener;
import com.product.sfa.fieldservice.servicejob.itemparts.ApprovalPendingMsgFragment;
import com.product.sfa.fieldservice.servicejob.itemparts.ApprovalStatusServiceJobTableAdapter;
import com.product.sfa.fieldservice.servicejob.itemparts.SalesTransactionDetailServiceJobTableAdapter;
import com.product.sfa.fieldservice.servicejob.itemparts.ServiceJobItemPartAdapter;
import com.product.sfa.fieldservice.servicejob.requiredparts.RequiredPartsAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceChargesTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsServiceForApprovalTag;
import static com.product.sfa.utils.volley.Constants.startDayBeforeJson;

public class ServiceChargeAddActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, ApprovalListener {
    View ablCustomerSelection;
    RelativeLayout rlBack;
    TextView tvTitle,tvParticluar;
    RecyclerView rvservicecharge;
    private ArrayList<ServiceChargeArrayList> serviceList = new ArrayList<>();
    private ArrayList<ServiceChargeArrayList> serviceListEdit = new ArrayList<>();
    private ServiceChargeAddAdapter servicechargeAdapter;
    Button btnConfirm,btnAddItem;
    public ProgressBar progressBar;
    String cusId,reqId,status,approvalStatus,fromPage,jobId;
    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_charge_add);
        try {
            ServiceChargeTempTableAdapter.init(this);
            ApprovalStatusServiceJobTableAdapter.init(this);
            ServiceChargesTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            getIntentValues();
            cast();
            initValuesToViews();
            listners();
            initItemsRecyclerView();
            getServiceData();
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            cusId = getIntent().getStringExtra("customer_id");
            reqId = getIntent().getStringExtra("req_id");
            status = getIntent().getStringExtra("status");
            approvalStatus = getIntent().getStringExtra("approvalStatus");
            fromPage = getIntent().getStringExtra("fromPage");
            jobId = getIntent().getStringExtra("job_id");


        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cusId = savedInstanceState.getString("customer_id");
        reqId = savedInstanceState.getString("req_id");
        status = savedInstanceState.getString("status");
        approvalStatus = savedInstanceState.getString("approvalStatus");
        fromPage = savedInstanceState.getString("fromPage");
        jobId = savedInstanceState.getString("job_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", cusId);
        outState.putString("req_id", reqId);
        outState.putString("status", status);
        outState.putString("approvalStatus", approvalStatus);
        outState.putString("fromPage", fromPage);
        outState.putString("job_id", jobId);



    }
    private void getServiceData() {
        try{

           serviceListEdit = ServiceChargeTempTableAdapter.getAllServiceData();
           if(serviceListEdit.size()>0) {
               for (int i = 0; i < serviceListEdit.size(); i++) {
                   ServiceChargeArrayList data = new ServiceChargeArrayList();
                   data.setServiceList(ServiceChargesTableAdapter.getAllServiceData());
                   data.setPrice(serviceListEdit.get(i).getPrice());
                   data.setSelectedService(serviceListEdit.get(i).getServiceId());
                   data.setServiceName(serviceListEdit.get(i).getServiceName());
                   data.setApprovalRemark(ApprovalStatusServiceJobTableAdapter.getRemark(reqId, serviceListEdit.get(i).getServiceId()));
                   data.setApprovalStatus(ApprovalStatusServiceJobTableAdapter.getApprovalStatus(reqId, serviceListEdit.get(i).getServiceId()));
                   data.setActualPrice(serviceListEdit.get(i).getPrice());
                   serviceList.add(data);
               }
           }
           else {
               ServiceChargeArrayList data = new ServiceChargeArrayList();
               data.setServiceList(ServiceChargesTableAdapter.getAllServiceData());
               data.setPrice("0.00");
               data.setSelectedService("");
               data.setApprovalRemark("");
               data.setApprovalStatus("");
               serviceList.add(data);
           }
        servicechargeAdapter.notifyDataSetChanged();
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }


    }

    private void initValuesToViews() {
        try{
        tvTitle.setText(getResources().getString(R.string.add_service_cost));
        if(approvalStatus.equals("Approval")||approvalStatus.equals("Pending"))
            btnAddItem.setVisibility(View.GONE);
        else
            btnAddItem.setVisibility(View.VISIBLE);


//        if(approvalStatus.contains("Pending")) {
//            btnConfirm.setVisibility(View.GONE);
//        }
//        else {
//            btnConfirm.setVisibility(View.VISIBLE);
//        }
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void cast() {

        ablCustomerSelection = findViewById(R.id.abl_customer_selection);
        rlBack = ablCustomerSelection.findViewById(R.id.rl_back);
        tvTitle = ablCustomerSelection.findViewById(R.id.tv_activity_title);
        rvservicecharge = findViewById(R.id.rv_service_charge);
        tvParticluar = findViewById(R.id.tv_item);
        btnAddItem = findViewById(R.id.add_item_customer_inventory);
        btnConfirm = findViewById(R.id.btn_confirm_service_charge);
        progressBar = new ProgressBar(this);
    }
    @Override
    public void onBackPressed() {
        finish();
    }

    private void listners() {

       try{
        rlBack.setOnClickListener(view -> {
            finish();
        });
        btnAddItem.setOnClickListener(v -> {//Approval

            if(serviceList.size() < ServiceChargesTableAdapter.getAllServiceData().size()) {
                if (approvalStatus.contains("normal")) {
                    ServiceChargeArrayList data = new ServiceChargeArrayList();
                    data.setServiceList(ServiceChargesTableAdapter.getAllServiceData());
                    data.setPrice("0.00");
                    data.setSelectedService("");
                    data.setApprovalStatus("");
                    data.setApprovalRemark("");
                    serviceList.add(data);
                    servicechargeAdapter.notifyDataSetChanged();
                }
            }
            else {
                showAlertDialog(getString(R.string.no_more_services), getString(R.string.all_services_added), getString(R.string.ok), "", "", "");
            }

        });
        btnConfirm.setOnClickListener(v -> {
            if(fromPage.equals("header")){
                if(approvalStatus.contains("Pending")) {
                    finish();
                }
                else {
                    if (serviceList.size() > 0) {
                        // if(isDataChange()){
                        if(!hasDuplicateIds(serviceList)) {
                            if (!isChargeRejected()) {
                                if(isChargeApproved()){
                                    finish();
                                }
                                else {
                                    SaveData();
                                }
                            } else {
                                showAlertDialog(getString(R.string.alert), getString(R.string.Service_charge_rejected), getString(R.string.ok), "", "", "");
                            }
                        }
                        else {
                            showAlertDialog(getString(R.string.duplicate_entry), getString(R.string.duplicate_service_charge), getString(R.string.ok), "", "", "");
                        }
//                }
//                else {
//                    showAlertDialog(getString(R.string.alert), getString(R.string.Service_charges_not_added), getString(R.string.yes), getString(R.string.no), "no_service","");
//
//                }
                    } else {
                        showAlertDialog(getString(R.string.alert), getString(R.string.Service_charges_not_added), getString(R.string.yes), getString(R.string.no), "no_service", "");
                    }
                }
            }
            else {
                if (approvalStatus.contains("Pending")) {
                   // ServiceChargeTempTableAdapter.deleteServiceChargedetail();
                    Intent intent = new Intent();
                    intent.putExtra("cusId", cusId);
                    intent.putExtra("status", approvalStatus);
                    setResult(RESULT_OK, intent);
                    finish();
                } else {
                    if (serviceList.size() > 0) {
                        // if(isDataChange()){
                        if (!hasDuplicateIds(serviceList)) {
                            if (!isChargeRejected()) {

                                if(isChargeApproved()){
                                    Intent intent = new Intent();
                                    intent.putExtra("cusId", cusId);
                                    intent.putExtra("status", "finish");
                                    setResult(RESULT_OK, intent);
                                    finish();
                                }
                                else {
                                    SaveData();
                                }
                            } else {
                                showAlertDialog(getString(R.string.alert), getString(R.string.Service_charge_rejected), getString(R.string.ok), "", "", "");
                            }
                        } else {
                            showAlertDialog(getString(R.string.duplicate_entry), getString(R.string.duplicate_service_charge), getString(R.string.ok), "", "", "");
                        }
//                }
//                else {
//                    showAlertDialog(getString(R.string.alert), getString(R.string.Service_charges_not_added), getString(R.string.yes), getString(R.string.no), "no_service","");
//
//                }
                    } else {
                        showAlertDialog(getString(R.string.alert), getString(R.string.Service_charges_not_added), getString(R.string.yes), getString(R.string.no), "no_service", "");
                    }
                }
            }

        });
       }
       catch (Exception e) {
           showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
       }

    }
    public boolean hasDuplicateIds(ArrayList<ServiceChargeArrayList> list) {
        Set<String> seenIds = new HashSet<>();
        for (ServiceChargeArrayList item : list) {
            if (!seenIds.add(item.getSelectedService())) {
                // Duplicate found
                return true;
            }
        }
        return false; // No duplicates
    }

    private boolean isChargeRejected() {
            for (int i = 0; i < serviceList.size(); i++) {
                if (((serviceList.get(i).getApprovalStatus().equals("R"))) && (serviceList.get(i).getPrice().equals(serviceList.get(i).getActualPrice()))) {
                    return true;
                }
            }
            return false;

    }
    private boolean isChargeApproved() {
        String flag="N";
        for (int i = 0; i < serviceList.size(); i++) {
            if ((serviceList.get(i).getApprovalStatus().equals("A"))) {
                flag="Y";
            }
            else {
                flag="N";
                break;
            }
        }
        if(flag.equals("Y")){
            return true;
        }
        else {
            return false;
        }

    }
    private boolean isRejected() {
        for (int i = 0; i < serviceList.size(); i++) {
            if (((serviceList.get(i).getApprovalStatus().equals("R")))) {
                return true;
            }
        }
        return false;

    }
    private void SaveData() {
        try{
        String isInvoiceEnabled = CustomerTableAdapter.getInvoiceApprovalStatus(cusId);
        ArrayList<ServiceChargeArrayList> model = new ArrayList<>();
        for (int i = 0; i < serviceList.size(); i++) {
            if (!(serviceList.get(i).getSelectedService().equals("0"))) {
                double price = Double.parseDouble(serviceList.get(i).getPrice().replace(",", ""));
                if (price > 0){
//                if ((Double.parseDouble(serviceList.get(i).getPrice()) > 0)) {
                    ServiceChargeArrayList list = new ServiceChargeArrayList();
                    list.setServiceName(serviceList.get(i).getServiceName());
                    list.setServiceId(serviceList.get(i).getSelectedService());
                    list.setPrice(serviceList.get(i).getPrice());
                    list.setApprovalStatus(serviceList.get(i).getApprovalStatus());
                    list.setApprovalRemark(serviceList.get(i).getApprovalRemark());
                    list.setCusId(cusId);
                    list.setReqId(reqId);
                    if (isInvoiceEnabled.equals("Y")) {
                        list.setIsApproval("Y");
                    }
                    else {
                        list.setIsApproval("N");
                    }
                    model.add(list);
                }
            }
        }

        ServiceChargeTempTableAdapter.insertAllServiceData(model);
        if (fromPage.equals("header")) {
            if (model.size() > 0) {

                if (isInvoiceEnabled.equals("Y")) {
                    sendForApproval();
                } else {
                    finish();
                }
            } else {
                finish();
            }
        }
        else {

            Intent intent = new Intent();
            intent.putExtra("cusId", cusId);
            if (status.equals("AP")) {
                intent.putExtra("status", status);
            } else if (status.equals("N")) {

                if (approvalStatus.equals("Approval")) {
                    if (isRejected()) {
                        intent.putExtra("status", "Rejected");
                    } else {
                        intent.putExtra("status", status);
                    }
                } else {
                    if (model.size() > 0) {
                        intent.putExtra("status", "AP_service");
                    } else {
                        intent.putExtra("status", status);
                    }
                }


            }
            setResult(RESULT_OK, intent);
            finish();
        }
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }



    private void initItemsRecyclerView() {
        rvservicecharge = findViewById(R.id.rv_service_charge);
        setCustomerLayoutManager();
        servicechargeAdapter = new ServiceChargeAddAdapter( this, serviceList,approvalStatus);
        rvservicecharge.setAdapter(servicechargeAdapter);
    }

    private void setCustomerLayoutManager() {
        rvservicecharge.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

//    private void sendForApproval() {
//        try {
//            SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy hh:mm a", Locale.US);
//            Calendar toCalendar = Calendar.getInstance();
//            String date = dateFormat.format(toCalendar.getTime());
//            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//            if (status.isConnected() != null) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//                new CustomVolleyRequest.Builder()
//                        .with(this)
//                        .setUrl(URLNEW + Constants.InsServiceForApprovalPHP)
//                        .setKeys(Constants.InsServiceForApprovalKeys)
//                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(), reqId, getApprovalDetailJson(), date,cusId,jobId,total,etDiscVal.getText().toString().trim(),stvSubTotal,stvVat,stvTotalAmount,LoginSharedPref.getRotCompanyCode()})
//                        .setTag(InsServiceForApprovalTag)
//                        .setListener(this)
//                        .setLogfile(true)
//                        .start();
//            } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.ok), "", "", "");
//            }
//        }
//        catch (Exception e) {
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
//        }
//    }
//    private String getApprovalDetailJson() {
//        JSONObject obj;
//        JSONArray jsonArray1 = new JSONArray();
//        sales_details = SalesTransactionDetailServiceJobTableAdapter.getNewOrderRequestData("",cusId,0,"");
//        for (int i = 0; i < sales_details.size(); i++) {
//            if(Double.parseDouble(sales_details.get(i).getCaseQty())>0) {
//                obj = new JSONObject();
//                try {
//                    String lineTotal = "";
//                    if(sales_details.get(i).getLineTotal()==null){
//                        lineTotal="";
//                    }
//                    else {
//                        lineTotal = sales_details.get(i).getLineTotal();
//                    }
//                    obj.put("prdID", sales_details.get(i).getCld_itm_id());
//                    obj.put("UOM", sales_details.get(i).getH_uom_id());
//                    obj.put("Qty", sales_details.get(i).getCaseQty());
//                    obj.put("Price", sales_details.get(i).getCasePrice());
//                    obj.put("Discount", sales_details.get(i).getDiscAmt());
//                    obj.put("LineTotal", lineTotal);
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }
//                jsonArray1.put(obj);
//            }
//        }
//
//        return String.valueOf(jsonArray1);
//
//    }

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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("no_service")) {
//            Intent intent = new Intent();
//            intent.putExtra("cusId", cusId);
//            if(status.equals("AP")){
//                intent.putExtra("status", status);
//            }
//            else {
//                if(model.size()>0) {
//                    intent.putExtra("status", "AP_service");
//                }
//                else {
//                    intent.putExtra("status", status);
//                }
//            }
//            setResult(RESULT_OK, intent);
//            finish();
          //
            try{
            ServiceChargeTempTableAdapter.deleteServiceChargedetail();
            Intent intent = new Intent();
            intent.putExtra("cusId", cusId);
            intent.putExtra("status", status);
            setResult(RESULT_OK, intent);
            finish();
            }
            catch (Exception e) {
                showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
            }
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void sendForApproval() {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy hh:mm a", Locale.US);
            Calendar toCalendar = Calendar.getInstance();
            String date = dateFormat.format(toCalendar.getTime());
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.InsServiceForApprovalPHP)
                        .setKeys(Constants.InsServiceForApprovalKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),
                                LoginSharedPref.getRouteId(), reqId, getApprovalDetailJson(approvalStatus), date,cusId,jobId,"0",
                                "0", "0","0","0",
                                LoginSharedPref.getRotCompanyCode(),getServiceChargeJson()})
                        .setTag(InsServiceForApprovalTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "", "");
            }
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }
    private String getApprovalDetailJson(String approveStatus) {
        JSONObject obj;
        JSONArray jsonArray1 = new JSONArray();

        return String.valueOf(jsonArray1);

    }
    private String getServiceChargeJson() {
        JSONObject obj;
        JSONArray jsonArray1 = new JSONArray();
        for (int i = 0; i < serviceList.size(); i++) {
            if (approvalStatus.equals("Approval")) {
                if (serviceList.get(i).getApprovalStatus().equals("R")) {
                    obj = new JSONObject();
                    try {
                        obj.put("fscID", serviceList.get(i).getSelectedService());
                        obj.put("ServiceCharge", serviceList.get(i).getPrice());

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    jsonArray1.put(obj);
                }
            }
            else {
                obj = new JSONObject();
                try {
                    obj.put("fscID", serviceList.get(i).getSelectedService());
                    obj.put("ServiceCharge", serviceList.get(i).getPrice());

                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray1.put(obj);
            }

        }
        return String.valueOf(jsonArray1);

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try{
        if (tag == InsServiceForApprovalTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                //masterdatanotification( String.valueOf(supplementary));
                progressBar.dismiss();

            } else {
                progressBar.dismiss();
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsServiceForApprovalJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (res[0][1].contains("Success")) {
                        ApprovalPendingMsgFragment newDialogFragment = new ApprovalPendingMsgFragment();
                        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                        newDialogFragment.show(transaction, "New_Dialog_Fragment");

                    } else {
                        showAlertDialog(res[0][0], res[0][1],
                                getResources().getString(R.string.ok), "", "deliveryApproval", "");
                    }

                } else {

                }
            }


        }
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void deliveryApproval() {
        finish();
    }
}