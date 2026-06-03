package com.product.sfa.lmd.customer.customeroperation.Return;

import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.PendingReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnApprovalStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.DeliveryApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.GetReturnApprovalHeaderStatusTag;
import static com.product.sfa.utils.volley.Constants.SelReturnApprovalHeaderPHP;
import static com.product.sfa.utils.volley.Constants.SelReturnApprovalHeaderTag;

public class ReturnApprovalFragment extends DialogFragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,CustomAlertDialog.OnAlertButtonClickListeners {

    RelativeLayout rl_Back;
    RecyclerView rvReturn;
    TextView tvActivityTittle, tvReturnNumber, tvDate, tvInvoiceNumber;
    String customerId,transactionId,rah_id,payment_type;
    View inventView;
    View view;
    Context mContext;
    private ArrayList<ReturnDataModel> return_List = new ArrayList<>();
    private ArrayList<com.product.sfa.customer.customeroperation.salesjob.ReturnDataModel> item_List = new ArrayList<>();

    private ReturnApprovalHeaderAdapter return_Adapter;
    public ProgressBar progressBar;
    SwipeRefreshLayout transOutSwipeRefresh;
    private LogFile logFile;
    String rah_ID;

    String[] ReturnNumber = {"B123456","B657899"};
    String[] Date = {"12-feb-2023","12-feb-2022"};
    String[] Status = {"Pending","Approved"};





    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        ScheduledReturnTableAdapter.init(mContext);
        customerId = getArguments().getString("customerId");
        transactionId = getArguments().getString("transactionId");
        payment_type = getArguments().getString("payment_type");
        rah_id = getArguments().getString("rah_id");
        PendingReturnTableAdapter.init(getContext());
        view = inflater.inflate(R.layout.activity_return_new_frag, container, false);

        //setContentView(R.layout.activity_return_new);
        cast();
        initValuesToViews();
        lisners();
        initItemsRecyclerView();

        return view;
    }

    private void cast() {
//        inventView =  view.findViewById(R.id.rl_return_header);
//        rl_Back = inventView.findViewById(R.id.rl_back);
//        tvActivityTittle = inventView.findViewById(R.id.tv_activity_title);
        tvReturnNumber = view.findViewById(R.id.tv_item_code_loadin_details_batch);
        tvInvoiceNumber = view.findViewById(R.id.tv_item_name_load_in_details_adapter);
        tvDate = view.findViewById(R.id.tv_trans_type_load_in_details_adapter);
        transOutSwipeRefresh = view.findViewById(R.id.sr_refresh_layout);
        if (logFile == null)
            logFile = new LogFile(getContext());
        progressBar = new ProgressBar(getContext());


    }

    @Override
    public void onResume() {
        super.onResume();
        getRequestHeaderData();
    }


    @Override
    public void onAttach(@NonNull Context mContext) {

        super.onAttach(mContext);

        this.mContext = mContext;
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }

    }


    private void initValuesToViews() {
//        tvActivityTittle.setText("Previous Return");
    }

    private void lisners() {
        transOutSwipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                getRequestHeaderData();
                if (transOutSwipeRefresh.isRefreshing()) {
                    transOutSwipeRefresh.setRefreshing(false);
                }

            }

        });
    }

    private void getRequestHeaderData() {
//        for(int i = 0; i< ReturnNumber.length; i++)
//        {
//            ReturnDataModel model = new ReturnDataModel();
//            model.setReturnNumber(ReturnNumber[i]);
//            model.setDate(Date[i]);
//            model.setStatus(Status[i]);
//            return_List.add(model);
//        }
//        return_Adapter.notifyDataSetChanged();
//        return_List.clear();
//        return_List.addAll(ScheduledReturnTableAdapter.getAllReturnHeaderData());
//        return_Adapter.notifyDataSetChanged();
        return_List.clear();
        item_List = PendingReturnTableAdapter.getAllReturnHeaderDataLMD();
        for (int i = 0; i < item_List.size(); i++) {
            ReturnDataModel model = new ReturnDataModel();
            model.setRequestNumber(item_List.get(i).getRequestNumber());
            model.setReturnNumber(item_List.get(i).getReturnNumber());
            model.setDate(item_List.get(i).getDate());
            model.setInvoiceNumber(item_List.get(i).getInvoiceNumber());
            model.setReturnId(item_List.get(i).getReturnId());
            model.setApprovalTransId(item_List.get(i).getApprovalTransId());
            model.setReturnType(item_List.get(i).getReturnType());
            return_List.add(model); //saving data into arraylist
//            getApprovalStatus(item_List.get(i).getReturnId(), i);
            getApprovalStatus(item_List.get(i).getApprovalTransId(), i);
        }

        return_Adapter.notifyDataSetChanged();

    }

    private void initItemsRecyclerView() {
        rvReturn = view.findViewById(R.id.rv_return_header);
        setCustomerLayoutManager();
        return_Adapter = new ReturnApprovalHeaderAdapter(mContext, return_List,customerId,transactionId,payment_type);
        rvReturn.setAdapter(return_Adapter);
    }
    private void setCustomerLayoutManager() {
        rvReturn.setLayoutManager(
                new LinearLayoutManager(
                        mContext,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void getApprovalStatus(String rtnId, int i) {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + Constants.GetReturnApprovalHeaderStatusPHP)
                    .setTag(GetReturnApprovalHeaderStatusTag)
                    .setKeys(Constants.GetReturnApprovalHeaderStatusKeys)
                    .setValues(new String[]{rtnId})
                    .setListener(this)
                    .setLogfile(true)
                    .setSupplementary(i)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", Constants.UserListTag);
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if(tag == GetReturnApprovalHeaderStatusTag){
            if (response.contains(Constants.JSON_NO_DATA)) {
                //masterdatanotification( String.valueOf(supplementary));
                if (transOutSwipeRefresh.isRefreshing()) {
                    transOutSwipeRefresh.setRefreshing(false);
                }

                progressBar.dismiss();
            } else {


                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetReturnApprovalHeaderStatusJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if(res[0][0].equals("Pe")){
                        return_List.get(Integer.parseInt(String.valueOf(supplementary))).setApprovalStatus(getResources().getString(R.string.pending));
                    }
                    else {
                        return_List.get(Integer.parseInt(String.valueOf(supplementary))).setApprovalStatus(getResources().getString(R.string.action_taken));
                    }

                    return_Adapter.notifyDataSetChanged();
                    progressBar.dismiss();
                    if (transOutSwipeRefresh.isRefreshing()) {
                        transOutSwipeRefresh.setRefreshing(false);
                    }

                }
                else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.DeliveryApprovalStatusTag);
                        logFile.generateKeyValueLog("Response", response);

                    }
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
                if (transOutSwipeRefresh.isRefreshing()) {
                    transOutSwipeRefresh.setRefreshing(false);
                }
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                //  getApprovalStatusForItem(String.valueOf(supplementary));

            }
        }
//        if(tag == GetReturnApprovalHeaderStatusTag){
//            if (response.contains(Constants.JSON_NO_DATA)) {
////                masterdatanotification( String.valueOf(supplementary));
//                if (transOutSwipeRefresh.isRefreshing()) {
//                    transOutSwipeRefresh.setRefreshing(false);
//                }
//
//                progressBar.dismiss();
//            } else {
//
//
//                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetReturnApprovalHeaderStatusJson, Constants.JSON_ARRAY_RESULT);
//                if (res.length > 0) {
////                    if(res[0][0].equals("Pe")){
////                        return_List.get(Integer.parseInt(String.valueOf(supplementary))).setApprovalStatus("Pending");
////
////                    }
////                    else {
////                        return_List.get(Integer.parseInt(String.valueOf(supplementary))).setApprovalStatus("Action Taken");
////                    }
//
//                    if (res[0][0].equals("Pe")) {
//                        return_List.get(Integer.parseInt(String.valueOf(supplementary))).setApprovalStatus("Pending");
//                    } else {
//                        if (res[0][0].equals("AT")) {
//                            getApproval();
////                            return_List.get(Integer.parseInt(String.valueOf(supplementary))).setApprovalStatus("Action Taken");
//                        } else {
//                            return_List.get(Integer.parseInt(String.valueOf(supplementary))).setApprovalStatus("Rejected");
//
//                        }
//                    }
//
//                    return_Adapter.notifyDataSetChanged();
//                    progressBar.dismiss();
//                    if (transOutSwipeRefresh.isRefreshing()) {
//                        transOutSwipeRefresh.setRefreshing(false);
//                    }
//
//                }
//                else {
//                    if (logFile != null) {
//                        logFile.generateKeyValueLog("Response", response);
//
//                    }
//                    if (progressBar != null && progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
//                }
//                if (transOutSwipeRefresh.isRefreshing()) {
//                    transOutSwipeRefresh.setRefreshing(false);
//                }
//                if (progressBar != null && progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
////                getApprovalStatusForItem(String.valueOf(supplementary));
//
//            }
//        }
//        else if(tag == SelReturnApprovalHeaderTag){
//            if (response.contains(Constants.JSON_NO_DATA)) {
//                progressBar.dismiss();
//            }
//            else {
//
//                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SelReturnApprovalHeaderJson, Constants.JSON_ARRAY_RESULT);
//                if (res.length > 0) {
//                    ArrayList<ApprovalStatusList> return_List = new ArrayList<>();
//
//                    for (int i = 0; i < res.length; i++) {
//                        if (res[i][0].equals("AT")) {
//                            ApprovalStatusList model = new ApprovalStatusList();
//                            model.setStatus(res[i][0]); // "AT"
//                            model.setReasonCode(res[i][1]);
//                            model.setReasonName(res[i][2]);
//                            model.setItemCode(res[i][3]);
//                            model.setItemName(res[i][4]);
//                            model.setItemId(res[i][5]);
//                            model.setApprovalStatus("Action Taken");
//
//                            return_List.add(model);
//                        }else{
//                            ApprovalStatusList model = new ApprovalStatusList();
//                            model.setStatus(res[i][0]);
//                            model.setReasonCode(res[i][1]);
//                            model.setReasonName(res[i][2]);
//                            model.setItemCode(res[i][3]);
//                            model.setItemName(res[i][4]);
//                            model.setItemId(res[i][5]);
//                            model.setApprovalStatus("Rejected");
//
//                            return_List.add(model);
//                        }
//
//                    }
//
//                    ReturnApprovalStatusTableAdapter.insertAllApprovalData(return_List);
//                    return_Adapter.notifyDataSetChanged();
//                    progressBar.dismiss();
//                }
//
//                else {
//                    if (logFile != null) {
//                        logFile.generateHeadLineLog(DeliveryApprovalStatusTag);
//                        logFile.generateKeyValueLog("Response", response);
//
//                    }
//                    if (progressBar != null && progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
//                }
//
//            }
//        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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
    private void getApproval() {

        return_List.clear();
        item_List = PendingReturnTableAdapter.getAllReturnHeaderDataLMD();
        for (int i = 0; i < item_List.size(); i++) {
            ReturnDataModel model = new ReturnDataModel();
            model.setRequestNumber(item_List.get(i).getRequestNumber());
            model.setReturnNumber(item_List.get(i).getReturnNumber());
            model.setDate(item_List.get(i).getDate());
            model.setInvoiceNumber(item_List.get(i).getInvoiceNumber());
            model.setReturnId(item_List.get(i).getReturnId());
            model.setApprovalTransId(item_List.get(i).getApprovalTransId());
            model.setReturnType(item_List.get(i).getReturnType());
            return_List.add(model); //saving data into arraylist
//            getApprovalStatus(item_List.get(i).getReturnId(), i);
            getApprovalStatusForItem(item_List.get(i).getApprovalTransId(), i);
        }

        return_Adapter.notifyDataSetChanged();

    }
    private void getApprovalStatusForItem(String rtnId, int i) {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + Constants.SelReturnApprovalHeaderPHP)
                    .setTag(SelReturnApprovalHeaderTag)
                    .setKeys(Constants.SelReturnApprovalHeaderKeys)
                    .setValues(new String[]{rtnId})
                    .setListener(this)
                    .setLogfile(true)
                    .setSupplementary(i)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", Constants.UserListTag);
        }
    }

}