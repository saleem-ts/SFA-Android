package com.product.sfa.customer.customeroperation.salesjob;

import android.content.Context;
import android.content.Intent;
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

import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;
//Scheduled return fragment

public class ReturnHeaderFragment extends Fragment implements  CustomAlertDialogOld.OnAlertButtonClickListeners, ReturnVoidListner {

    RecyclerView rvReturn;
    String customerId, transactionId, retType,payment_type,PageName;
    View view;
    Context mContext;
    SwipeRefreshLayout transOutSwipeRefresh;
    private ArrayList<ReturnDataModel> return_List = new ArrayList<>();
    ReturnDataModel returnType;
    private ApprovalAdapter return_Adapter;

    String[] ReturnNumber = {"B123456", "B657899"};
    String[] Date = {"12-feb-2023", "12-feb-2022"};
    String[] Status = {"Pending", "Approved"};
    String[] InvNo = {"Inv3434", "Inv3436"};

    String returnTypes;
    int position;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            ScheduledReturnTableAdapter.init(mContext);
            SalesTransactionDetailTableAdapter.init(mContext);
            SalesTransactionHeaderTableAdapter.init(mContext);
            view = inflater.inflate(R.layout.fragment_return_header, container, false);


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
            getRequestHeaderData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

        }
        return view;
    }

    private void cast() {

        transOutSwipeRefresh = view.findViewById(R.id.sr_refresh_layout);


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
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

        }
    }


    @Override
    public void onAttach(@NonNull Context mContext) {

        super.onAttach(mContext);

        this.mContext = mContext;
      //  listner = (ReturnDeleteListner) mContext;

    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }

    }


    private void initValuesToViews() {
//        tvActivityTittle.setText(" Return");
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
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

        }
    }

    private void getRequestHeaderData() {
        try {
            return_List.clear();
            return_List.addAll(ScheduledReturnTableAdapter.getAllReturnHeaderData(customerId, PageName));
            return_Adapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

        }
}

private void getRequestData() {
        return_List.clear();
        return_List.addAll(ScheduledReturnTableAdapter.getAllReturnHeaderData(customerId, "BR"));
        return_Adapter.notifyDataSetChanged();
}

    private void initItemsRecyclerView() {
        try {
            rvReturn = view.findViewById(R.id.rv_return_header);
            setCustomerLayoutManager();
            return_Adapter = new ApprovalAdapter(mContext, return_List, customerId, transactionId, payment_type, PageName, this);
            rvReturn.setAdapter(return_Adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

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
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
                .with(getContext())
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void deleteDelivery(int pos, String delNo) {
        position =pos;
        showAlertDialog("", getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
             getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", String.valueOf(pos));

    }

    public interface ReturnDetailsFragmentListener {

    }



//    @Override
//    public void deleteDelivery(int pos, String delNo) {
//        showAlertDialog("", getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
//                getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", String.valueOf(pos));
//    }




    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("delete")) {
                Double amt = Double.parseDouble(SalesTransactionDetailTableAdapter.getLinetotalamount(return_List.get(position).getRequestId()));
                SalesTransactionDetailTableAdapter.deleteOneRecordWithDlnid(return_List.get(position).getRequestId());

                if (PageName.equals("GR")) {

                    SalesTransactionHeaderTableAdapter.updateGoodReturnAmountReduce(amt);
                } else {
                    SalesTransactionHeaderTableAdapter.updateBadReturnAmountReduce(amt);
                }
                ScheduledReturnTableAdapter.updateRetStatus(return_List.get(position).getRequestId(), "N");
                getRequestHeaderData();
                Toast.makeText(getContext(), getResources().getString(R.string.Transaction_deleted_successfully), Toast.LENGTH_SHORT).show();

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

        }
 }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}