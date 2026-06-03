package com.product.sfa.customer.customeroperation.salesjob;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetReturnApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetReturnApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.PostReturnRequestApprovalTag;

import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;

import com.product.sfa.utils.sqlite.adapter.PendingReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

//scheduled return approval fragment
public class ApprovalFragment extends Fragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,CustomAlertDialogOld.OnAlertButtonClickListeners {


    RelativeLayout rl_Back;
    RecyclerView rvReturn;
    TextView tvActivityTittle, tvReturnNumber, tvDate, tvInvoiceNumber;
    String customerId,transactionId;
    View inventView;
    View view;
    Context mContext;
    SwipeRefreshLayout transOutSwipeRefresh;
    private ArrayList<ReturnDataModel> return_List = new ArrayList<>();
    private ArrayList<ReturnDataModel> item_List = new ArrayList<>();
    private ReturnHeaderAdapter return_Adapter;
    public ProgressBar progressBar;
    private LogFile logFile;

    String[] ReturnNumber = {"B123456"};
    String[] Date = {"12-feb-2023"};
    String[] Status = {"Pending"};
    String retType,payment_type,PageName,returnTypes;
    public  String SceduleReturn_ApprovalId;




    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            view = inflater.inflate(R.layout.fragment_return_header, container, false);
            PendingReturnTableAdapter.init(mContext);
            ScheduledReturnTableAdapter.init(mContext);

            customerId = getArguments().getString("customer_id");
            transactionId = getArguments().getString("transaction_id");
            retType = getArguments().getString("retType");
            payment_type = getArguments().getString("payment_type");
            PageName = getArguments().getString("PageName");
            ReturnDataModel model = ScheduledReturnTableAdapter.getSingleType(customerId);
            returnTypes = model.getType();


            //setContentView(R.layout.activity_return_new);
            cast();
            initValuesToViews();
            lisners();
            initItemsRecyclerView();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "");

        }
        return view;
    }

    private void cast() {
        try {
            transOutSwipeRefresh = view.findViewById(R.id.sr_refresh_layout);
            progressBar = new ProgressBar(getContext());
            logFile = new LogFile(getContext());
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "");

        }


    }

    @Override
    public void onResume() {
        super.onResume();
        try {
            getRequestHeaderData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "");

        }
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
        try {
            transOutSwipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                @Override
                public void onRefresh() {
//                vanTransferDataModels.clear();
                    getRequestHeaderData();
                    if (transOutSwipeRefresh.isRefreshing()) {
                        transOutSwipeRefresh.setRefreshing(false);
                    }

                }

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "");

        }
    }

    private void getRequestHeaderData() {
        try {
            return_List.clear();
            item_List = PendingReturnTableAdapter.getAllReturnHeaderData(PageName);
            for (int i = 0; i < item_List.size(); i++) {
                ReturnDataModel model = new ReturnDataModel();
                model.setReturnNumber(item_List.get(i).getReturnNumber());
                model.setDate(item_List.get(i).getDate());
                model.setInvoiceNumber(item_List.get(i).getInvoiceNumber());
                model.setReturnId(item_List.get(i).getReturnId());
                model.setCus_ID(item_List.get(i).getCus_ID());
                model.setApprovalTransId(item_List.get(i).getApprovalTransId());
                return_List.add(model); //saving data into arraylist
                getApprovalStatus(item_List.get(i).getApprovalTransId(), i);
            }

            return_Adapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "");

        }
    }
    private void getApprovalStatus(String approvalTransId, int i) {
        CheckNetworkStatus status = new CheckNetworkStatus(getContext());
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(getContext())
                    .setUrl(URLNEW + GetReturnApprovalStatusPHP)
                    .setTag(GetReturnApprovalStatusTag)
                    .setKeys(Constants.GetReturnApprovalStatusKeys)
                    .setValues(new String[]{approvalTransId, LoginSharedPref.getUsrId()})
                    .setListener(this)
                    .setLogfile(true)
                    .setSupplementary(i)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", Constants.UserListTag);
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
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

    private void initItemsRecyclerView() {
        try {
            rvReturn = view.findViewById(R.id.rv_return_header);
            setCustomerLayoutManager();
            return_Adapter = new ReturnHeaderAdapter(mContext, return_List, customerId, transactionId, payment_type, PageName);
            rvReturn.setAdapter(return_Adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "");

        }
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

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == GetReturnApprovalStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    //masterdatanotification( String.valueOf(supplementary));
                    if (transOutSwipeRefresh.isRefreshing()) {
                        transOutSwipeRefresh.setRefreshing(false);
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {

                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetReturnApprovalStatusJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][0].equals("P")) {
                                return_List.get(Integer.parseInt(String.valueOf(supplementary))).setApprovalStatus(mContext.getResources().getString(R.string.Pending));
                            } else {
                                if (res[0][0].equals("AT")) {

                                    return_List.get(Integer.parseInt(String.valueOf(supplementary))).setApprovalStatus(mContext.getResources().getString(R.string.action_taken));
                                    return_List.get(Integer.parseInt(String.valueOf(supplementary))).setScheduleReturnApprovalHeaderId(res[0][1]);
                                } else {
                                    return_List.get(Integer.parseInt(String.valueOf(supplementary))).setApprovalStatus(mContext.getResources().getString(R.string.rejected));

                                }
                            }
                           SceduleReturn_ApprovalId=res[0][1];
                            return_Adapter.notifyDataSetChanged();
                            progressBar.dismiss();
                            if (transOutSwipeRefresh.isRefreshing()) {
                                transOutSwipeRefresh.setRefreshing(false);
                            }

                        } else {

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
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetReturnApprovalStatusPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                    //  getApprovalStatusForItem(String.valueOf(supplementary));

                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "");

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetReturnApprovalStatusTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetReturnApprovalStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetReturnApprovalStatusTag);
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
                .with(mContext)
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}