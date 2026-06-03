package com.product.sfa.customer.customerlist;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetJPApprovalCancelDataKeys;
import static com.product.sfa.utils.volley.Constants.GetJPApprovalCancelPHP;
import static com.product.sfa.utils.volley.Constants.GetJPApprovalCancelTag;
import static com.product.sfa.utils.volley.Constants.GetJPApprovalStatusDataKeys;
import static com.product.sfa.utils.volley.Constants.GetJPApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetJPApprovalStatusTag;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartListener;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;


public class SequenceChangeApprovalFragmentNew extends DialogFragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    Button btConfirm,btnRefresh;
    RelativeLayout rlCancel;
    View view;
    Context mContext;
    TextView tvApprovalName,tvStatus,tvRefresh;
    ImageView ivStatus;
    String Status="P",response_id,cusId,priceChangeId,isApproved="N",hLimit="",lLimit="";
    String Type,reasonType, message, transaction_count, customer_id,transaction_id, customer_name, isSch,customer_arabic,customer_code;

    public ProgressBar progressBar;
    CustomerStartListener listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (CustomerStartListener) mContext;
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
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        setCancelable(false);
        Bundle bundle = getArguments();
//        try {
            transaction_count = bundle.getString("transaction_count", "");
            transaction_id = bundle.getString("transaction_id", "");
            customer_id = bundle.getString("customer_id", "");
            customer_name = bundle.getString("customer_name", "");
            customer_arabic = bundle.getString("customer_arabic", "");
            customer_code = bundle.getString("customer_code", "");
            response_id = bundle.getString("response_id", "");

            view = inflater.inflate(R.layout.fragment_sequence_change_approval_new, container, false);

            cast(view);
//            btConfirm.setAlpha(0.5f);
//            btConfirm.setEnabled(false);
            btConfirm.setVisibility(View.GONE);
            listeners();
//        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
//        }
        return view;
    }

    private void cast(View view) {
//        try {
            tvRefresh = view.findViewById(R.id.tv_refresh);
            ivStatus = view.findViewById(R.id.ivStatus);
            tvApprovalName = view.findViewById(R.id.tv_approval);
            tvStatus = view.findViewById(R.id.tv_Status);
            rlCancel = view.findViewById(R.id.rl_header_cancel);
            btConfirm = view.findViewById(R.id.btn_confirm);
            btnRefresh = view.findViewById(R.id.btn_refresh);
            progressBar = new ProgressBar(mContext);
//        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
//        }
    }
    private void listeners() {
//        try {
        rlCancel.setOnClickListener(v -> {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.cancel_sequence_override_request),
                        getResources().getString(R.string.yes), getResources().getString(R.string.no), "cancel");
            });
            btConfirm.setOnClickListener(v -> {
                if (Status.equals("A")) {
                    listener.sequenceapprovalpage(customer_id, customer_code, customer_name, customer_arabic, transaction_count, transaction_id);
                }
                dismiss();
            });
            btnRefresh.setOnClickListener(v -> {
                getApprovalStatus();
            });
//        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
//        }

    }
    private void getApprovalStatus() {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + GetJPApprovalStatusPHP)
                    .setTag(GetJPApprovalStatusTag)
                    .setKeys(GetJPApprovalStatusDataKeys)
                    .setValues(new String[]{response_id})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", GetJPApprovalStatusTag);
        }
    }
    private void getApprovalCancel() {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + GetJPApprovalCancelPHP)
                    .setTag(GetJPApprovalCancelTag)
                    .setKeys(GetJPApprovalCancelDataKeys)
                    .setValues(new String[]{response_id})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", GetJPApprovalCancelTag);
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("cancel")) {
          //dismiss();
            getApprovalCancel();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == Constants.GetJPApprovalStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                    progressBar.dismiss();
                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetJPApprovalStatusJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {

                        if (res[0][0].equals("P")) {
//                            btConfirm.setAlpha(0.5f);
//                            btConfirm.setEnabled(false);
                            btConfirm.setVisibility(View.GONE);
                            Status = "P";
                            ivStatus.setImageDrawable(getResources().getDrawable(R.drawable.pending_status));
                            tvStatus.setText(mContext.getResources().getString(R.string.Pending_Approval));
                            tvStatus.setTextColor(Color.parseColor("#CE8851"));
                        } else if (res[0][0].equals("A")) {
//                            btConfirm.setAlpha(1.0f);
//                            btConfirm.setEnabled(true);
                            btConfirm.setVisibility(View.VISIBLE);
                            Status = "A";
                            tvStatus.setText(mContext.getResources().getString(R.string.Approved));
                            tvStatus.setTextColor(Color.parseColor("#4CAF50"));
                            ivStatus.setImageDrawable(getResources().getDrawable(R.drawable.approved_status));

                            btnRefresh.setVisibility(View.GONE);

                        } else if (res[0][0].equals("R")) {
//                            btConfirm.setAlpha(1.0f);
//                            btConfirm.setEnabled(true);
                            btConfirm.setVisibility(View.VISIBLE);

                            Status = "R";
                            tvStatus.setText(mContext.getResources().getString(R.string.Rejected));
                            tvStatus.setTextColor(Color.parseColor("#FF4B20"));
                            ivStatus.setImageDrawable(getResources().getDrawable(R.drawable.rejected_status));
                            btnRefresh.setVisibility(View.GONE);
                        } else if (res[0][0].equals("CN")) {
//                            btConfirm.setAlpha(1.0f);
//                            btConfirm.setEnabled(true);
                            btConfirm.setVisibility(View.VISIBLE);
                            ivStatus.setImageDrawable(getResources().getDrawable(R.drawable.rejected_status));
                            Status = "CN";
                            tvStatus.setText(mContext.getResources().getString(R.string.cancelled));
                            tvStatus.setTextColor(Color.parseColor("#FF4B20"));

                        }

                    } else {
//                        btConfirm.setAlpha(0.5f);
//                        btConfirm.setEnabled(false);
                        btConfirm.setVisibility(View.GONE);
                        ivStatus.setImageDrawable(getResources().getDrawable(R.drawable.pending_status));
                        tvStatus.setText(mContext.getResources().getString(R.string.Pending_Approval));
                        tvStatus.setTextColor(Color.parseColor("#CE8851"));

                    }


                    progressBar.dismiss();

                }

            }

            if (tag == GetJPApprovalCancelTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                    progressBar.dismiss();
                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetJPApprovalCancelJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {

                        dismiss();

                    }

                    progressBar.dismiss();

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

    }
}