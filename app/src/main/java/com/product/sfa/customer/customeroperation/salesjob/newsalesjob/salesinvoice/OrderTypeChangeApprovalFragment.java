package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice;

import android.app.Dialog;
import android.content.Context;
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
import com.product.sfa.customer.customeroperation.salesjob.selectinvoice.OrderDeliveryListener;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.ConstantsNew.CashOrderApprovalStatusJson;
import static com.product.sfa.utils.volley.ConstantsNew.CashOrderApprovalStatusKeys;
import static com.product.sfa.utils.volley.ConstantsNew.CashOrderApprovalStatusPHP;
import static com.product.sfa.utils.volley.ConstantsNew.CashOrderApprovalStatusTag;
import static com.product.sfa.utils.volley.ConstantsNew.DocTypeChangeApprovalStatusJson;
import static com.product.sfa.utils.volley.ConstantsNew.DocTypeChangeApprovalStatusKeys;
import static com.product.sfa.utils.volley.ConstantsNew.DocTypeChangeApprovalStatusPHP;
import static com.product.sfa.utils.volley.ConstantsNew.DocTypeChangeApprovalStatusTag;
import static com.product.sfa.utils.volley.ConstantsNew.OrderDelCancelApprovalStatusJson;
import static com.product.sfa.utils.volley.ConstantsNew.OrderDelCancelApprovalStatusKeys;
import static com.product.sfa.utils.volley.ConstantsNew.OrderDelCancelApprovalStatusPHP;
import static com.product.sfa.utils.volley.ConstantsNew.OrderDelCancelApprovalStatusTag;

public class OrderTypeChangeApprovalFragment extends DialogFragmentChild implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialogOld.OnAlertButtonClickListeners{
    Button btCancel, btConfirm;
    View view;
    Context mContext;
    RelativeLayout rlRefresh;
    TextView tvApprovalName,tvStatus;
    String TransID,TransID2,isApproved="N",Status="P",type,isApproved2="N",Status2="P",payment_type;
    String documentTypeChangeApprovalID="",paymentTermsChangeApprovalID="";
    public ProgressBar progressBar;
    private LogFile logFile;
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
        try {
            setCancelable(false);
            Bundle bundle = getArguments();
            TransID = bundle.getString("TransID", "");
            TransID2 = bundle.getString("TransID2", "");
            type = bundle.getString("type", "");
            payment_type = bundle.getString("payment_type", "");

            view = inflater.inflate(R.layout.fragment_order_type_change_approval, container, false);

            cast(view);
            btConfirm.setAlpha(0.5f);
            btConfirm.setEnabled(false);
            listeners();

            if(type.equals("deliverynote"))
                tvApprovalName.setText(getResources().getString(R.string.delnote_to_invoice_approval));
            else if(type.equals("ordertype")){
                if(payment_type.equals("CR"))
                    tvApprovalName.setText(getResources().getString(R.string.credit_to_cash_approval));

                else
                    tvApprovalName.setText(getResources().getString(R.string.cash_to_credit_approval));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
        return view;
    }

    private void cast(View view) {
        try {
            rlRefresh = view.findViewById(R.id.rl_refresh);
            tvApprovalName = view.findViewById(R.id.tv_approval);
            tvStatus = view.findViewById(R.id.tv_Status);
            btCancel = view.findViewById(R.id.btn_cancel);
            btConfirm = view.findViewById(R.id.btn_confirm);
            progressBar = new ProgressBar(mContext);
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
//                showAlertDialog(getResources().getString(R.string.alert), "Do you want to cancel the approval request",
//                        getResources().getString(R.string.yes), getResources().getString(R.string.no), "cancel");
                dismiss();
            });

            rlRefresh.setOnClickListener(v -> {
                if(type.equals("deliverynote"))
                    getApprovalStatusDeliveryNote();
                else if(type.equals("ordertype"))
                    getApprovalStatusOrderType();

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }

    }
    private void getApprovalStatusOrderType() {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + CashOrderApprovalStatusPHP)
                    .setTag(CashOrderApprovalStatusTag)
                    .setKeys(CashOrderApprovalStatusKeys)
                    .setValues(new String[]{TransID})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getContext().getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", CashOrderApprovalStatusTag);
        }
    }
    private void getApprovalStatusDeliveryNote() {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + DocTypeChangeApprovalStatusPHP)
                    .setTag(DocTypeChangeApprovalStatusTag)
                    .setKeys(DocTypeChangeApprovalStatusKeys)
                    .setValues(new String[]{TransID2})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getContext().getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", DocTypeChangeApprovalStatusTag);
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
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("cancel")) {
            dismiss();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == CashOrderApprovalStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, CashOrderApprovalStatusJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (progressBar != null && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        if (res.length > 0) {
                                Status = res[0][0];
                                paymentTermsChangeApprovalID= res[0][1];
                                if (!res[0][0].equals("P")) {
                                    btConfirm.setAlpha(1.0f);
                                    btConfirm.setEnabled(true);
                                    if (res[0][0].equals("R")) {
                                        isApproved = "R";
                                        tvStatus.setText(R.string.Rejected);
                                        rlRefresh.setVisibility(View.VISIBLE);
                                        btConfirm.setOnClickListener(v -> {
                                            showAlertDialog(getContext().getResources().getString(R.string.alert), mContext.getResources().getString(R.string.the_approval_request_has_been_rejected),
                                                    getResources().getString(R.string.ok), "", "cancel");
                                        });

                                    } else {
                                        isApproved = "A";
                                        tvStatus.setText(R.string.approved);
                                        btConfirm.setEnabled(true);
                                        rlRefresh.setVisibility(View.GONE);
                                        btConfirm.setOnClickListener(v -> {
                                            if(payment_type.equals("CR"))
                                                listener.selectcashType(paymentTermsChangeApprovalID);
                                            else
                                                listener.convertOrderType("CR",paymentTermsChangeApprovalID);
                                            dismiss();
                                        });
                                    }
                                } else {
                                    btConfirm.setAlpha(0.5f);
                                    btConfirm.setEnabled(false);
                                    isApproved = "N";
                                    tvStatus.setText(R.string.Pending_Approval);
                                }
                        }
                        progressBar.dismiss();
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(CashOrderApprovalStatusPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            }
            else if (tag == DocTypeChangeApprovalStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, DocTypeChangeApprovalStatusJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (progressBar != null && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        if (res.length > 0) {
                                Status2 = res[0][0];
                                documentTypeChangeApprovalID = res[0][1];
                                if (!res[0][0].equals("P")) {
                                    btConfirm.setAlpha(1.0f);
                                    btConfirm.setEnabled(true);
                                    if (res[0][0].equals("R")) {
                                        isApproved2 = "R";
                                        tvStatus.setText(R.string.Rejected);
                                        rlRefresh.setVisibility(View.VISIBLE);
                                        btConfirm.setOnClickListener(v -> {
                                            showAlertDialog(getContext().getResources().getString(R.string.alert), mContext.getResources().getString(R.string.the_approval_request_has_been_rejected),
                                                    mContext.getResources().getString(R.string.ok), "", "cancel");
                                        });

                                    } else {
                                        isApproved2 = "A";
                                        tvStatus.setText(R.string.approved);
                                        btConfirm.setEnabled(true);
                                        rlRefresh.setVisibility(View.GONE);
                                        btConfirm.setOnClickListener(v -> {
                                            listener.convertDelNote(documentTypeChangeApprovalID);
                                            dismiss();
                                        });
                                    }
                                } else {
                                    btConfirm.setAlpha(0.5f);
                                    btConfirm.setEnabled(false);
                                    isApproved2 = "N";
                                    tvStatus.setText(R.string.Pending_Approval);
                                }
                        }
                        progressBar.dismiss();
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(CashOrderApprovalStatusPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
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
        if (tag == CashOrderApprovalStatusTag) {

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog(CashOrderApprovalStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getContext().getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), CashOrderApprovalStatusTag);
        }
    }
}
