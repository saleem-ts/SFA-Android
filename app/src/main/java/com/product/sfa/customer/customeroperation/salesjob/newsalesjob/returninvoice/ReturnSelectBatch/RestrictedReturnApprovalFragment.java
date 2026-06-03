package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;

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
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetReturnBatchApprovalHeaderStatusKeys;
import static com.product.sfa.utils.volley.Constants.GetReturnBatchApprovalHeaderStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetReturnBatchApprovalHeaderStatusTag;


public class RestrictedReturnApprovalFragment extends DialogFragmentChild implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialogOld.OnAlertButtonClickListeners{

    Button btCancel, btConfirm;
    View view;
    Context mContext;
    RelativeLayout rlRefresh;
    TextView tvApprovalName,tvStatus;
    String isApproved="N";
    String headerId= "0";
    String cusId,transactionId,payment_type,isPage,PageName,Subtotal,Vat,Total,transId,retType;
    public ProgressDialog progressDialog;
    ResReturnApprovalListener listener;
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (ResReturnApprovalListener) mContext;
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

        SalesTransactionHeaderTableAdapter.init(mContext);

        setCancelable(false);
        Bundle bundle = getArguments();
        try {

            cusId = bundle.getString("customer_id");
            transactionId = bundle.getString("transaction_id");
            payment_type = bundle.getString("payment_type");
            isPage = bundle.getString("isPage");
            PageName = bundle.getString("PageName");
            Subtotal = bundle.getString("Subtotal");
            Vat = bundle.getString("Vat");
            Total = bundle.getString("Total");
            retType = bundle.getString("retType");
            transId = bundle.getString("transId");


            view = inflater.inflate(R.layout.fragment_restricted_return_approval, container, false);
            new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_parent));
            cast(view);
            btConfirm.setAlpha(0.5f);
            btConfirm.setEnabled(false);
            listeners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
        return view;
    }
    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", cusId);
        outState.putString("transaction_id", transactionId);
        outState.putString("payment_type", payment_type);
        outState.putString("isPage", isPage);
        outState.putString("PageName", PageName);
        outState.putString("Subtotal", Subtotal);
        outState.putString("Vat", Vat);
        outState.putString("Total", Total);
        outState.putString("retType", retType);

    }

    private void cast(View view) {
        try {
            rlRefresh = view.findViewById(R.id.rl_refresh);
            tvApprovalName = view.findViewById(R.id.tv_approval);
            tvStatus = view.findViewById(R.id.tv_Status);
            btCancel = view.findViewById(R.id.btn_cancel);
            btConfirm = view.findViewById(R.id.btn_confirm);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }


    private void listeners() {
        try {
            btCancel.setOnClickListener(v -> {
                progressDialog.dismiss();
                dismissProgressDialog();
                dismiss();  // Dismiss the fragment
            });
            btConfirm.setOnClickListener(v -> {
                dismissProgressDialog();
                if ("A".equals(isApproved)) {
                    if(PageName.equals("GR")){
                        SalesTransactionHeaderTableAdapter.updateResGrReturnApprovalId(headerId);
                    }else {
                        SalesTransactionHeaderTableAdapter.updateResReturnBrApprovalId(headerId);
                    }
                    listener.resReturnApproval(transId);
                    dismiss();
                } else {
                    dismiss();
                }
            });
            rlRefresh.setOnClickListener(v -> {
                getApprovalStatus();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }

    }
    private void getApprovalStatus() {

        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            showProgressDialog();

            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + GetReturnBatchApprovalHeaderStatusPHP)
                    .setTag(GetReturnBatchApprovalHeaderStatusTag)
                    .setKeys(GetReturnBatchApprovalHeaderStatusKeys)
                    .setValues(new String[]{transId, LoginSharedPref.getUsrId()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "","");
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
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
        try {
            if (String.valueOf(tag).equals("cancel")) {

                dismissProgressDialog();
                dismiss();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("cancel")) {
                dismissProgressDialog();
                dismiss();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
       try {
           if (tag == Constants.GetReturnBatchApprovalHeaderStatusTag) {
               if (response.contains(Constants.JSON_NO_DATA)) {
                   showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.failed_to_process_your_request), mContext.getResources().getString(R.string.ok), "", "login");
                   progressDialog.dismiss();
               } else {

                   String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetReturnBatchApprovalHeaderStatusJson,
                           Constants.JSON_ARRAY_RESULT);
                   if (res.length > 0) {
                       if (res[0][1].equals("AT")) {
                           btConfirm.setAlpha(1.0f);
                           btConfirm.setEnabled(true);
                           tvStatus.setText(getResources().getString(R.string.action_taken));
                           isApproved = "A";
                           headerId = res[0][2];
                       } else if (res[0][1].equals("R")) {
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
       catch (Exception ex) {
           StackTraceElement element = ex.getStackTrace()[0];
           String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
           String fullMessage = String.valueOf(ex) + "\n" + location;
           showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
       }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        if (tag == Constants.GetReturnBatchApprovalHeaderStatusTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),"");
            progressDialog.dismiss();

        }
        dismissProgressDialog();

    }
}