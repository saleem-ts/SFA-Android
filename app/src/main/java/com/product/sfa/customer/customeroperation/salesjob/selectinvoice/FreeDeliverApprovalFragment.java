package com.product.sfa.customer.customeroperation.salesjob.selectinvoice;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeApprovalStatusTableAdapter;

import com.product.sfa.utils.ProgressBar;

import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;


public class FreeDeliverApprovalFragment extends DialogFragment implements  CustomAlertDialogOld.OnAlertButtonClickListeners{
    Button btCancel, btConfirm;
    View view;
    Context mContext;
    TextView tvOrderID,tvLpoNum;
    String OrderID,LPO_Num;
    int position;
    public ProgressBar progressBar;
    OrderDeliveryListener listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (OrderDeliveryListener) mContext;
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                // set "origin" to top left corner, so to speak
                window.setGravity(Gravity.CENTER | Gravity.CENTER);
                window.setBackgroundDrawableResource(android.R.color.transparent);
            }
        }
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        setCancelable(false);
        try {
            Bundle bundle = getArguments();
            PriceChangeTempTableAdapter.init(mContext);
            PriceChangeApprovalStatusTableAdapter.init(mContext);
            RouteItemsTableAdapter.init(mContext);
            OrderID = bundle.getString("OrderID", "");
            LPO_Num = bundle.getString("Lponum", "");
            position = getArguments().getInt("pos");


            view = inflater.inflate(R.layout.fragment_free_deliver, container, false);

            cast(view);
            listeners();
            tvOrderID.setText(OrderID);
            tvLpoNum.setText("LPO-" + LPO_Num);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "");

        }
        return view;
    }

    private void cast(View view) {
        try {
            tvOrderID = view.findViewById(R.id.tv_orderid);
            tvLpoNum = view.findViewById(R.id.tv_lpo_num);
            btCancel = view.findViewById(R.id.btn_cancel);
            btConfirm = view.findViewById(R.id.btn_confirm);
            progressBar = new ProgressBar(mContext);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "");

        }


    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(getContext())
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }


    private void listeners() {
        try {
            btCancel.setOnClickListener(v -> {
                dismiss();
            });

            btConfirm.setOnClickListener(v -> {
                listener.Createinvoice(position, OrderID);
                dismiss();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "");

        }

    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}
