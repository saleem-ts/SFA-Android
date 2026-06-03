package com.product.sfa.lmd.customer.customeroperation.delivery;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;


import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryHeaderTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.ApprovalStatusTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.PartialDeliveryApprovalDetailTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.PartialDeliveryApprovalHeaderTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.SalesTransactionDeliveryHeaderTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.DeliveryApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.DeliveryApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.DeliveryHeaderApprovalStatusKeys;
import static com.product.sfa.utils.volley.Constants.DeliveryHeaderApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.DeliveryHeaderApprovalStatusTag;


public class DeliveryApprovalFragment extends Fragment implements ApprovalRejectedListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {

    private RecyclerView rvItems;
    private ArrayList<ApprovalDataModel> approvalList = new ArrayList<>();
    private ArrayList<SalesHeaderDataModel> headerList = new ArrayList<>();
    View view;
    Spinner spApprovalType, spStatus,spLocation;
    private ArrayList<SpinnerDataModel> spinnerApproval,locationList;
    private ArrayList<SpinnerDataModel> spinnerStatus;
    SpinnerAdapter spinnerApprovalAdapter, spinnerStatusAdapter,spinnerLocationAdapter;
    String cusId, transaction_id;
    String dspid,dlnid,type, custype,deptid,ispickuporders,delnumber,delnumberloadin;
    TextView tvNoDataApprovals;
    String spinner;
    String spinner1;

    private ArrayList<ApprovalDataModel> item_list;
    private ArrayList<SalesHeaderDataModel> salesheaderpartial;
    private ArrayList<SalesDetailDataModel> deliveryDetailList;

    private ApprovalHeaderAdapter approvalHeaderAdapter;
    public ProgressBar progressBar;
    private LogFile logFile;
    SwipeRefreshLayout transOutSwipeRefresh;
    RadioButton rBtnDept1,rBtnDept2,rBtnAll;
    String dept1 = "0";
    String dept2 = "0";
    Context mContext;
    CustomerDataModel cusData;

    @Override
    public View onCreateView(LayoutInflater inflater,ViewGroup container, Bundle savedInstanceState) {
        PartialDeliveryApprovalHeaderTableAdapter.init(mContext);
        PartialDeliveryApprovalDetailTableAdapter.init(mContext);
        ApprovalStatusTableAdapter.init(mContext);
        DeliveryHeaderTableAdapter.init(mContext);
        CustomerTableAdapter.init(mContext);
        cusId = getArguments().getString("customer_id");
        transaction_id = getArguments().getString("transactionId");
        view = inflater.inflate(R.layout.fragment_delivery_approval, container, false);

        cast();
        initCustomerRecyclerView();
        listeners();

        return view;
    }

    private void cast() {
        rvItems = view.findViewById(R.id.rv_items_approval_fragment);
        tvNoDataApprovals = view.findViewById(R.id.tv_no_data_delivery_approval);
        spinnerApproval = new ArrayList<>();
        spinnerStatus = new ArrayList<>();
        locationList = new ArrayList<>();
        transOutSwipeRefresh = view.findViewById(R.id.sr_refresh_layout);
        progressBar = new ProgressBar(getContext());
        if (logFile == null)
            logFile = new LogFile(getContext());
    }

    @Override
    public void onResume() {
        super.onResume();
        getItemData();
        //  departmentData();
    }


    @Override
    public void onAttach(Context mContext) {

        super.onAttach(mContext);

        this.mContext = mContext;
        setRetainInstance(true);
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }

    }


    private void getItemData() {
        approvalList.clear();
        locationList.clear();
        headerList = PartialDeliveryApprovalHeaderTableAdapter.getAllSalesHeaderData(cusId);
        for (int i = 0; i < headerList.size(); i++) {
            ApprovalDataModel model = new ApprovalDataModel();
            model.setDelNumber(headerList.get(i).getDelverynumber());
            model.setDelNumberLoadIn(headerList.get(i).getDeliveryNumberLoadIn());
            model.setDlnId(headerList.get(i).getDlnId());
            model.setDelDate(headerList.get(i).getTransactiobDate());
            model.setDelStatus("");
            model.setDelTime(headerList.get(i).getTransactionTime());
            model.setDelType(headerList.get(i).getDeliveryStatus());
            model.setApprovalType(headerList.get(i).getDeliveryStatus() + " Approval");
            model.setCusId(cusId);
            model.setTransactionId(headerList.get(i).getTransactionID());
            model.setDspId(headerList.get(i).getDspId());
            model.setType(headerList.get(i).getType());
            model.setSalId(headerList.get(i).getSalId());
            model.setDspOrdId(headerList.get(i).getDsp_ord_id());
            model.setPayment_type(headerList.get(i).getPayment_type());
            model.setInvoice_status("post_invoice");
            approvalList.add(model); //saving data into arraylist
            getApprovalStatus(headerList.get(i).getDspId(), i);

        }
        if(approvalList.size()==0){
            tvNoDataApprovals.setVisibility(View.VISIBLE);
        }


        approvalHeaderAdapter.notifyDataSetChanged();


    }



    private void getApprovalStatus(String dspId, int i) {
        CheckNetworkStatus status = new CheckNetworkStatus(getContext());
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(getContext())
                    .setUrl(URLNEW + DeliveryHeaderApprovalStatusPHP)
                    .setTag(DeliveryHeaderApprovalStatusTag)
                    .setKeys(DeliveryHeaderApprovalStatusKeys)
                    .setValues(new String[]{dspId})
                    .setListener(this)
                    .setLogfile(true)
                    .setSupplementary(i)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", DeliveryHeaderApprovalStatusTag);
        }
    }

    private void listeners() {
        transOutSwipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
//                vanTransferDataModels.clear();


                approvalList.clear();
                approvalList.clone();
                locationList.clear();
                locationList.clone();
                approvalHeaderAdapter.notifyDataSetChanged();

                setCustomerLayoutManager();
                approvalHeaderAdapter = new ApprovalHeaderAdapter(mContext, approvalList, getParentFragment());
                rvItems.setAdapter(approvalHeaderAdapter);
                getItemData();
                if (transOutSwipeRefresh.isRefreshing()) {
                    transOutSwipeRefresh.setRefreshing(false);
                }

            }

        });

    }

    private void getApprovalStatusForItem(String dspId) {
        CheckNetworkStatus status = new CheckNetworkStatus(getContext());
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + DeliveryApprovalStatusPHP)
                    .setTag(DeliveryApprovalStatusTag)
                    .setKeys(Constants.DeliveryApprovalStatusKeys)
                    .setValues(new String[]{dspId})
                    .setListener(this)
                    .setLogfile(true)
                    .setSupplementary(dspId)
                    .start();
        } else {

//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                    getResources().getString(R.string.ok), "", Constants.UserListTag);
        }
    }






    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(getContext())
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
    private void initCustomerRecyclerView() {

        setCustomerLayoutManager();
        approvalHeaderAdapter = new ApprovalHeaderAdapter(mContext, approvalList, this);
        rvItems.setAdapter(approvalHeaderAdapter);
    }

    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        getContext(),
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }



    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if(tag == DeliveryHeaderApprovalStatusTag){
            if (response.contains(Constants.JSON_NO_DATA)) {
                //masterdatanotification( String.valueOf(supplementary));
                if (transOutSwipeRefresh.isRefreshing()) {
                    transOutSwipeRefresh.setRefreshing(false);
                }

                progressBar.dismiss();
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.DeliveryHeaderApprovalStatusJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if(res[0][0].equals("Pe")){
                        approvalList.get(Integer.parseInt(String.valueOf(supplementary))).setDelStatus("Pending");
                    }
                    else {
                        if(res[0][0].equals("R")) {
                            approvalList.get(Integer.parseInt(String.valueOf(supplementary))).setDelStatus("Rejected");
                        }
                        else {
                            approvalList.get(Integer.parseInt(String.valueOf(supplementary))).setDelStatus("Action Taken");
                        }
                    }

                    approvalHeaderAdapter.notifyDataSetChanged();
                    progressBar.dismiss();
                    if (transOutSwipeRefresh.isRefreshing()) {
                        transOutSwipeRefresh.setRefreshing(false);
                    }

                }
                else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(DeliveryApprovalStatusTag);
                        logFile.generateKeyValueLog("Response", response);

                    }
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
                if (transOutSwipeRefresh.isRefreshing()) {
                    transOutSwipeRefresh.setRefreshing(false);
                }
                getApprovalStatusForItem(headerList.get(Integer.parseInt(String.valueOf(supplementary))).getDspId());

            }
        }
        else if(tag == DeliveryApprovalStatusTag){
            if (response.contains(Constants.JSON_NO_DATA)) {
                progressBar.dismiss();
            }
            else {

                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.DeliveryApprovalStatusJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
                    for (int i = 0; i < res.length; i++) {
                        ApprovalStatusList model = new ApprovalStatusList();
                        model.setStatus(res[i][0]);
                        model.setRemark(res[i][2]);
                        model.setItemId(res[i][5]);
                        model.setReasonCode(res[i][1]);
                        model.setDspId(String.valueOf(supplementary));
                        approvalList.add(model);
                    }
                    ApprovalStatusTableAdapter.insertAllApprovalData(approvalList);
                    progressBar.dismiss();



                }
                else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(DeliveryApprovalStatusTag);
                        logFile.generateKeyValueLog("Response", response);

                    }
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }

            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if(tag == DeliveryHeaderApprovalStatusTag){
            if (logFile != null) {
                logFile.generateHeadLineLog(Constants.DeliveryHeaderApprovalStatusTag);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getString(R.string.alert), errorMessage, getString(R.string.try_again), getString(R.string.Discard), Constants.DeliveryHeaderApprovalStatusTag);
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        else if(tag == DeliveryApprovalStatusTag){
            if (logFile != null) {
                logFile.generateHeadLineLog(DeliveryApprovalStatusTag);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getString(R.string.alert), errorMessage, getString(R.string.try_again), getString(R.string.Discard), DeliveryApprovalStatusTag);
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

        if (String.valueOf(tag).equals("Rejected")) {

        }
    }

    private void SalesHeaderEntry(String transId,String cusId) {
        long pKey = 0;
        SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
        chmodel.setTransactionID(transId);
        chmodel.setCusId(cusId);
        chmodel.setUsrId(LoginSharedPref.getUsrId());
        pKey = SalesTransactionDeliveryHeaderTableAdapter.insertNewSalesHeader(chmodel);
//        PartialDeliveryApprovalHeaderTableAdapter.insertNewSalesHeader(chmodel);
    }
    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Rejected")) {

            String cld_clr_id=PartialDeliveryApprovalHeaderTableAdapter.getcld_clr_id(dspid);
            PartialDeliveryApprovalHeaderTableAdapter.deletePartialDelivery(dspid);
            PartialDeliveryApprovalDetailTableAdapter.deleteCollection(Integer.parseInt(cld_clr_id));
            String delStatus = DeliveryHeaderTableAdapter.getDeliveryStatus(dspid);
            if(delStatus.equals("PD")){
                DeliveryHeaderTableAdapter.updateIsUpdate(dspid, "N","ND","Y");
            }
            else {
                DeliveryHeaderTableAdapter.updateIsUpdate(dspid, "N","NP","N");
            }

            approvalList.clear();
            approvalList.clone();
            locationList.clear();
            locationList.clone();
            approvalHeaderAdapter.notifyDataSetChanged();

            setCustomerLayoutManager();
            approvalHeaderAdapter = new ApprovalHeaderAdapter(mContext, approvalList, getParentFragment());
            rvItems.setAdapter(approvalHeaderAdapter);
            getItemData();
            if (transOutSwipeRefresh.isRefreshing()) {
                transOutSwipeRefresh.setRefreshing(false);
            }

            showAlertDialog(getString(R.string.alert), "This order has been rejected successfully", getString(R.string.ok), "", "Cancel");
        }
    }

    @Override
    public void RejectApproval(int pos, String dlnid1,String transaction_id1,String cusId1,String dspid1,String custype1
            ,String deptid1,String ispickuporders1,String delnumber1,String delnumberloadin1,String type1) {
        cusId = cusId1 ;
        transaction_id = transaction_id1;
        dlnid=dlnid1;
        dspid=dspid1;
        custype=custype1;
        deptid=deptid1;
        ispickuporders=ispickuporders1;
        delnumber=delnumber1;
        delnumberloadin=delnumberloadin1;
        type=type1;

        showAlertDialog(getResources().getString(R.string.alert),"This order has been rejected by the Fresh Express, Please Cancel " +
                        "this delivery",
                getResources().getString(R.string.cancel), getResources().getString(R.string.ok), "Rejected");
    }
}