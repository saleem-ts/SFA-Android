package com.product.sfa.actionhistory.salesjob;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import androidx.fragment.app.DialogFragment;


import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeApprovalStatusTableAdapter;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetProductApprovalStatusDataKeys;
import static com.product.sfa.utils.volley.Constants.GetProductApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetProductApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.GetVoidStatusDataKeys;
import static com.product.sfa.utils.volley.Constants.GetVoidStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetVoidStatusTag;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;



public class AHvoidApprovalFragmentNew extends DialogFragment
        implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {

    private Button btnConfirm, btnRefresh;
    private ImageView ivStatus;
    private RelativeLayout rlCancel;
    private TextView tvStatus, tvApproval;

    private Context mContext;
    private ProgressBar progressBar;
    private VoidListener listener;

    private String cusId = "", TrnNumber = "", index = "";
    private String isApproved = "N";

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mContext = context;
        listener = (VoidListener) context;
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
            setCancelable(false);
            Window window = dialog.getWindow();
            if (window != null) {

                window.setLayout(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

                // 👇 bottom position
                window.setGravity(Gravity.BOTTOM);

                // 👇 slide animation
                window.setWindowAnimations(R.style.BottomDialogAnimation);

                // 👇 DULL EFFECT (Dimming)
                android.view.WindowManager.LayoutParams params = window.getAttributes();
                params.dimAmount = 0.7f;
                params.flags |= android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND;
                window.setAttributes(params);
            }
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_ah_void_approval_new, container, false);

        initBundle();
        initViews(view);
        setListeners();

        RouteItemsTableAdapter.init(mContext);
        getApprovalStatus(); // 🔥 important

        return view;
    }

    private void initBundle() {
        Bundle bundle = getArguments();
        if (bundle != null) {
            cusId = bundle.getString("cusId", "");
            TrnNumber = bundle.getString("TrnNumber", "");
            index = bundle.getString("index", "");
        }
    }

    private void initViews(View view) {
        btnConfirm = view.findViewById(R.id.btn_confirm);
        btnRefresh = view.findViewById(R.id.btn_refresh);
        ivStatus = view.findViewById(R.id.ivStatus);
        rlCancel = view.findViewById(R.id.rl_header_cancel);
        tvStatus = view.findViewById(R.id.tv_Status);
        tvApproval = view.findViewById(R.id.tv_approval);

        progressBar = new ProgressBar(mContext);

        tvApproval.setText(getString(R.string.Void_Approval));
    }

    private void setListeners() {

        rlCancel.setOnClickListener(v ->
                showAlertDialog("", getString(R.string.cancel_void_request),
                        getString(R.string.yes), getString(R.string.no), "cancel"));

        btnConfirm.setOnClickListener(v -> {

            if ("A".equals(isApproved)) {
                listener.callback(TrnNumber, index);
                dismiss();
            } else if ("R".equals(isApproved)) {
                showAlertDialog(getString(R.string.alert),
                        getString(R.string.VoidApproval_reject),
                        getString(R.string.ok), "", "");
                dismiss();
            }
        });

        btnRefresh.setOnClickListener(v -> getApprovalStatus());
    }

    private void getApprovalStatus() {

        if (new CheckNetworkStatus(mContext).isConnected() != null) {

            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + GetVoidStatusPHP)
                    .setTag(GetVoidStatusTag)
                    .setKeys(GetVoidStatusDataKeys)
                    .setValues(new String[]{TrnNumber})
                    .setListener(this)
                    .setLogfile(true)
                    .start();

        } else {
            showAlertDialog(getString(R.string.alert),
                    getString(R.string.No_internet_connection),
                    getString(R.string.ok), "", "");
        }
    }

    private void updateUI(String status) {

        if ("A".equals(status)) {
            isApproved = "A";
            btnConfirm.setVisibility(View.VISIBLE);
            btnRefresh.setVisibility(View.GONE);

            tvStatus.setText(R.string.approved);
            tvStatus.setTextColor(Color.parseColor("#4CAF50"));
            ivStatus.setImageDrawable(ContextCompat.getDrawable(mContext, R.drawable.approved_status));

        } else if ("R".equals(status)) {
            isApproved = "R";
            btnConfirm.setVisibility(View.VISIBLE);
            btnRefresh.setVisibility(View.GONE);

            tvStatus.setText(R.string.Rejected);
            tvStatus.setTextColor(Color.parseColor("#FF4B20"));
            ivStatus.setImageDrawable(ContextCompat.getDrawable(mContext, R.drawable.rejected_status));

        } else {
            isApproved = "N";
            btnConfirm.setVisibility(View.GONE);
            btnRefresh.setVisibility(View.VISIBLE);

            tvStatus.setText(R.string.Pending_Approval);
            tvStatus.setTextColor(Color.parseColor("#CE8851"));
            ivStatus.setImageDrawable(ContextCompat.getDrawable(mContext, R.drawable.pending_status));
        }
    }

    private void showAlertDialog(String title, String desc, String pos, String neg, String tag) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(desc)
                .setPositiveButtonText(pos)
                .setNegativeButtonText(neg)
                .setTag(tag)
                .setListener(this)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if ("cancel".equals(String.valueOf(tag))) {
            dismiss();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {}

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values,
                                             Object tag, Object supplementary, String url) {

        if (tag == Constants.GetVoidStatusTag) {

            if (!response.contains(Constants.JSON_NO_DATA)) {

                String[][] res = CustomVolleyRequest.returnResponse(
                        response,
                        Constants.GetVoidStatusJson,
                        Constants.JSON_ARRAY_RESULT
                );

                if (res.length > 0) {
                    updateUI(res[0][0]);
                }
            }

            if (progressBar.isShowing()) progressBar.dismiss();
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values,
                                           Object tag, Object supplementary, String url) {

        showAlertDialog(getString(R.string.alert), errorMessage,
                getString(R.string.ok), "", "");

        if (progressBar.isShowing()) progressBar.dismiss();
    }
}
