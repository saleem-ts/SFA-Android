package com.product.sfa.lmd.customer.customeroperation.Return;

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
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.ReturnDataModel;
import com.product.sfa.lmd.customer.customeroperation.Return.ApprovalDetail.ReturnLMDVoidListner;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.InvoiceBatchLmdTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetialLmdTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderLMDTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchLMDDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnBatchSerialDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.ArrayList;

public class ReturnFragment extends Fragment implements  CustomAlertDialog.OnAlertButtonClickListeners, ReturnLMDVoidListner {

    RelativeLayout rl_Back;
    RecyclerView rvReturn;
    TextView tvActivityTittle, tvReturnNumber, tvDate, tvInvoiceNumber;
    String customerId,transactionId,payment_type;
    View inventView;
    View view;
    Context mContext;
    SwipeRefreshLayout transOutSwipeRefresh;
    private ArrayList<ReturnDataModel> return_List = new ArrayList<>();
    private ApprovalAdapter return_Adapter;
    int position;

    String[] ReturnNumber = {"B123456","B657899"};
    String[] Date = {"12-feb-2023","12-feb-2022"};
    String[] Status = {"Pending","Approved"};





    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        ScheduledReturnTableAdapter.init(mContext);
        InvoiceBatchLmdTableAdapter.init(mContext);
        ScheduledReturnBatchSerialDataTableAdapter.init(mContext);
        InvoiceHeaderLMDTableAdapter.init(mContext);
        InvoiceDetialLmdTableAdapter.init(mContext);
        ReturnBatchLMDDataTableAdapter.init(mContext);
        customerId = getArguments().getString("customerId");
        transactionId = getArguments().getString("transactionId");
        payment_type = getArguments().getString("payment_type");
        view = inflater.inflate(R.layout.activity_return_new_frag, container, false);

        //setContentView(R.layout.activity_return_new);
        cast();
        initValuesToViews();
        lisners();
        initItemsRecyclerView();
        getRequestHeaderData();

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
//                vanTransferDataModels.clear();
                getRequestHeaderData();
                if (transOutSwipeRefresh.isRefreshing()) {
                    transOutSwipeRefresh.setRefreshing(false);
                }

            }

        });
    }

    private void getRequestHeaderData() {

        return_List.clear();
//        if (LoginSharedPref.getIsHelperRoute().equals("Y")){
//            return_List.addAll(ScheduledReturnTableAdapter.getAllReturnHeaderDataHelperRoute(customerId));
//        }
//        else{
            return_List.addAll(ScheduledReturnTableAdapter.getAllReturnData(customerId));
//        }
        return_Adapter.notifyDataSetChanged();
    }


    private void initItemsRecyclerView() {
        rvReturn = view.findViewById(R.id.rv_return_header);
        setCustomerLayoutManager();
        return_Adapter = new ApprovalAdapter(mContext, return_List,customerId,transactionId,payment_type,this);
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

    @Override
    public void deleteDelivery(int pos, String delNo,String reqNumber) {
        position =pos;
        showAlertDialog("", getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
                getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", String.valueOf(pos));
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(getContext())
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("delete")) {
//            Double amt= Double.parseDouble(InvoiceDetialLmdTableAdapter.getLinetotalamount( return_List.get(position).getRequestId()));
//            InvoiceDetialLmdTableAdapter.deleteOneRecordWithDlnid( return_List.get(position).getRequestId());
//            InvoiceHeaderLMDTableAdapter.updateBadReturnAmountReduce( amt);
            InvoiceHeaderLMDTableAdapter.deleteByReqNumber(return_List.get(position).getReturnNumber());
            InvoiceDetialLmdTableAdapter.deleteByReqNumber(return_List.get(position).getReturnNumber());
            InvoiceBatchLmdTableAdapter.deleteByReqNumber(return_List.get(position).getReturnNumber());
            ReturnBatchLMDDataTableAdapter.deleteByReqNumber(return_List.get(position).getReturnNumber());
            ScheduledReturnBatchSerialDataTableAdapter.UpdateCheckedStatus(return_List.get(position).getReturnNumber(),"N");
            ScheduledReturnTableAdapter.updateRetStatus(return_List.get(position).getRequestId(),"N");
            getRequestHeaderData();
            Toast.makeText(getContext(),getResources().getString(R.string.Transaction_deleted_successfully), Toast.LENGTH_SHORT).show();

        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}