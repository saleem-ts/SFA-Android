package com.product.sfa.revertrequests;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.CreditapprovalListener;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.RevertStatusApprovalSTATUSKeys;
import static com.product.sfa.utils.volley.Constants.RevertStatusApprovalSTATUSPHP;
import static com.product.sfa.utils.volley.Constants.RevertStatusApprovalSTATUSTag;


public class RevertRequestApprovalFragment extends DialogFragmentChild implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    Button btCancel, btConfirm;
    View view;
    Context mContext;
    RelativeLayout rlRefresh;
    TextView tvApprovalName,tvStatus;
    String cusId,headerId,isApproved="N", revertType;
    public ProgressDialog progressDialog;
    RevertRequestListener listener;
    String[] features;
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (RevertRequestListener) mContext;
        // Initialize ProgressDialog here to ensure single instance
        progressDialog = new ProgressDialog(mContext);
        progressDialog.setMessage(getResources().getString(R.string.loading));
        progressDialog.setCancelable(false);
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
        Bundle bundle = getArguments();

//        cusId = bundle.getString("customer_id");
        headerId = bundle.getString("headerId");
        revertType = bundle.getString("revertType");
//        transaction_count = bundle.getString("transaction_count");
//        transaction_id = bundle.getString("transaction_id","");
//        features = revertType.split(",");

        view = inflater.inflate(R.layout.fragment_revert_request_approval, container, false);
        new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_parent));
        cast(view);
        btConfirm.setAlpha(0.5f);
        btConfirm.setEnabled(false);
        listeners();
        return view;
    }
    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", cusId);
        outState.putString("headerId", headerId);

    }

    private void cast(View view) {
        rlRefresh = view.findViewById(R.id.rl_refresh);
        tvApprovalName = view.findViewById(R.id.tv_approval);
        tvStatus = view.findViewById(R.id.tv_Status);
        btCancel = view.findViewById(R.id.btn_cancel);
        btConfirm = view.findViewById(R.id.btn_confirm);
//        progressBar = new ProgressBar(mContext);


        if(revertType.equals("LD")){
            tvApprovalName.setText("Revert Loadout Approval");
        }else if(revertType.equals("AP")){
            tvApprovalName.setText("Revert App process Approval");
        }else {
            tvApprovalName.setText("Revert Settlement Approval");
        }

    }


    private void listeners() {
        btCancel.setOnClickListener(v -> {
            progressDialog.dismiss();
            dismissProgressDialog();
            dismiss();  // Dismiss the fragment
        });
        btConfirm.setOnClickListener(v -> {
            dismissProgressDialog();
            if(isApproved.equals("A")){
                if(revertType.equals("LD")){
                    listener.loadoutApproval();
                    dismiss();
                }else if(revertType.equals("AP")) {
                    listener.appProcessApproval();
                    dismiss();
                }else {
                    listener.settlementApproval();
                    dismiss();
                }
            }
            else if(isApproved.equals("R")){
                dismiss();
            }
        });
        rlRefresh.setOnClickListener(v -> {
            getApprovalStatus();
        });

    }
    private void getApprovalStatus() {

        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            showProgressDialog();

            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + RevertStatusApprovalSTATUSPHP)
                    .setTag(RevertStatusApprovalSTATUSTag)
                    .setKeys(RevertStatusApprovalSTATUSKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),headerId})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "","");
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
    private void showProgressDialog() {
        if (progressDialog != null && !progressDialog.isShowing()) {
            progressDialog.show();
        }
    }

    private void dismissProgressDialog() {
        if (progressDialog != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if(String.valueOf(tag).equals("cancel")) {

            dismissProgressDialog();
            dismiss();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("cancel")) {
            dismissProgressDialog();
            dismiss();
        }

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.RevertStatusApprovalSTATUSTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.failed_to_process_your_request), mContext.getResources().getString(R.string.ok), "", "login");
                progressDialog.dismiss();
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.RevertStatusApprovalSTATUSJson,
                        Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (res[0][0].equals("Approved")) {
                        btConfirm.setAlpha(1.0f);
                        btConfirm.setEnabled(true);
                        tvStatus.setText(getResources().getString(R.string.action_taken));
                        isApproved = "A";
                    }
                    else if (res[0][0].equals("Rejected")) {
                        btConfirm.setAlpha(1.0f);
                        btConfirm.setText(getResources().getString(R.string.Rejected));
                        btConfirm.setEnabled(true);
                        tvStatus.setText(getResources().getString(R.string.Rejected));
                        tvStatus.setTextColor(Color.RED);
                        isApproved = "R";
                    } else {
                        btConfirm.setAlpha(0.5f);
                        btConfirm.setEnabled(false);
                        isApproved = "N";
                        tvStatus.setText(R.string.Pending_Approval);
                    }


                }
            }
            dismissProgressDialog();
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        if (tag == Constants.RevertStatusApprovalSTATUSTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),"");
            progressDialog.dismiss();

        }
        dismissProgressDialog();

    }

}