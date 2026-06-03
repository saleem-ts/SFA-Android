package com.product.sfa;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalSTATUSKeys;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalSTATUSPHP;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalSTATUSTag;
import static com.product.sfa.utils.volley.ConstantsNew.CancelOverrideOnlineKeys;
import static com.product.sfa.utils.volley.ConstantsNew.CancelOverrideOnlineTag;

import android.app.Dialog;
import android.app.ProgressDialog;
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

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.CreditapprovalListener;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerCreditLimitApprovalFragmentNew extends DialogFragmentChild implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    Button  btConfirm,btnRefresh;
    View view;
    ImageView ivStatus;
    Context mContext;
    RelativeLayout rlCancel;
    TextView tvApprovalName,tvStatus;
    String cusId,headerId,isApproved="N",transaction_id,Type,ooa_ID="",OverrideType,transaction_count;
    public ProgressDialog progressDialog;
    CreditapprovalListener listener;
    CustomerStartListener listener1;
    String[] features;
    LanguageManager languageManager;
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (CreditapprovalListener) mContext;
        listener1 = (CustomerStartListener) mContext;
        // Initialize ProgressDialog here to ensure single instance
//        progressDialog = new ProgressDialog(mContext);
//        progressDialog.setMessage(getResources().getString(R.string.loading));
//        progressDialog.setCancelable(false);
        languageManager = new LanguageManager(mContext);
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
    public void onResume() {
        dismissProgressDialog();
        super.onResume();

    }
    @Override
    public void onPause() {
        dismissProgressDialog();
        super.onPause();
    }

    @Override
    public void onStop() {
        dismissProgressDialog();
        super.onStop();
    }

    @Override
    public void onDestroyView() {
        dismissProgressDialog();
        super.onDestroyView();
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        Bundle bundle = getArguments();
//        try {
            SalesTransactionHeaderTableAdapter.init(mContext);
            cusId = bundle.getString("customer_id");
            headerId = bundle.getString("headerId");
            OverrideType = bundle.getString("OverrideType");
            transaction_count = bundle.getString("transaction_count");
            transaction_id = bundle.getString("transaction_id", "");
            features = OverrideType.split(",");

            view = inflater.inflate(R.layout.fragment_creditcustomer_approval_new, container, false);
            new DismissKeyboard(getActivity(), view.findViewById(R.id.ll_Parent));
            cast(view);
//            btConfirm.setAlpha(0.5f);
//            btConfirm.setEnabled(false);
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
    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", cusId);
        outState.putString("headerId", headerId);

    }

    private void cast(View view) {
//        try {
            btnRefresh = view.findViewById(R.id.btn_refresh);

            tvApprovalName = view.findViewById(R.id.tv_approval);
            tvStatus = view.findViewById(R.id.tv_Status);
            btConfirm = view.findViewById(R.id.btn_confirm);
            ivStatus = view.findViewById(R.id.ivStatus);
            rlCancel = view.findViewById(R.id.rl_header_cancel);

            progressDialog = new ProgressDialog(mContext);


            if (OverrideType.equals("Credit Limit Amount")) {
                tvApprovalName.setText(getResources().getString(R.string.Credit_Limit_Approval));
            } else if (OverrideType.equals("Credit Days")) {
                tvApprovalName.setText(getResources().getString(R.string.CreditApproval));
            } else if (OverrideType.equals("B")) {
                tvApprovalName.setText(getResources().getString(R.string.barcode_approval));
            } else if (OverrideType.equals("M")) {
                tvApprovalName.setText(getResources().getString(R.string.Manual_Selection_Approval));
            } else if (OverrideType.equals("G")) {
                tvApprovalName.setText(getResources().getString(R.string.Geo_Approval));
            } else if (OverrideType.equals("Invoice Count")) {
                tvApprovalName.setText(getResources().getString(R.string.invoice_count));
            } else if (OverrideType.equals("Credit Limit Amount & Credit Days")) {
                tvApprovalName.setText(getResources().getString(R.string.CreditDays_Credit_Limit_Amount) + " Approval");
                //Credit Days, CreditLimit
            } else if (OverrideType.equals("Credit Limit Amount,Credit Days & Invoice Count")) {
                tvApprovalName.setText(getResources().getString(R.string.InvCountCreditDays_Credit_Limit_Amount) + " Approval");
                //Credit Limit Amount,Credit Days & Invoice Count
            } else if (OverrideType.equals("Credit Days & Invoice Count")) {

                tvApprovalName.setText(getResources().getString(R.string.InvCountCreditDays_) + " Approval");
                //Credit Days & Invoice Count
            }
            if (OverrideType.equals("Credit Limit Amount & Invoice Count")) {
                tvApprovalName.setText(getResources().getString(R.string.InvCount_Credit_Limit_Amount) + " Approval");
                //Credit Limit Amount & Invoice Count
            }
//        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
//        }

    }


    private void listeners() {
        try {
            rlCancel.setOnClickListener(v -> {
                SalesTransactionHeaderTableAdapter.updateOOA_ID("");
//                Cancel();
//                progressDialog.dismiss();
//                dismissProgressDialog();
                dismiss();  // Dismiss the fragment
            });
            btConfirm.setOnClickListener(v -> {
                dismissProgressDialog();
                if (isApproved.equals("A")) {
                    if (OverrideType.equals("Credit Limit Amount")) {
                        listener.CollectionContinue(cusId, "", "", Type,ooa_ID);
                        dismiss();
                    } else if (OverrideType.equals("Credit Days")) {
                        listener.CollectionContinue(cusId, "", "", Type,ooa_ID);
                        dismiss();
                    } else if (OverrideType.equals("Invoice Count")) {
                        listener.CollectionContinue(cusId, "", "", Type,ooa_ID);
                        dismiss();
                    } else if (OverrideType.equals("Credit Limit Amount & Credit Days")) {
                        listener.CollectionContinue(cusId, "", "", Type,ooa_ID);
                        dismiss();
                    } else if (OverrideType.equals("Credit Limit Amount,Credit Days & Invoice Count")) {
                        listener.CollectionContinue(cusId, "", "", Type,ooa_ID);
                        dismiss();
                    } else if (OverrideType.equals("Credit Days & Invoice Count")) {

                        listener.CollectionContinue(cusId, "", "", Type,ooa_ID);
                        dismiss();
                    }
                    if (OverrideType.equals("Credit Limit Amount & Invoice Count")) {
                        listener.CollectionContinue(cusId, "", "", Type,ooa_ID);
                        dismiss();
                    } else if (OverrideType.equals("M") || OverrideType.equals("B") || OverrideType.equals("G")) {
                        manualStarting("", "");
                    }
                } else if (isApproved.equals("R")) {
                    dismiss();
                }
            });
            btnRefresh.setOnClickListener(v -> {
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

    public void manualStarting(String key,String pass) {
        try {
            ArrayList<ReasonModel> reasonData = new ArrayList<>();
            int Tcount = Integer.parseInt(transaction_count) + 1;
            String transactionId = cusId +
                    DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMYYYY) + Tcount;

            String unScheduledReasonId = CustomerVisitStatusTableAdapter.getCusUnschStartReasonId(transactionId);

            ArrayList<ReasonModel> model2 = new ArrayList<>();
            ReasonModel data2 = new ReasonModel();
            data2.setId(unScheduledReasonId);
//        data2.setReason(ReasonTableAdapter.getSingleReasonName(unScheduledReasonId));
            if (languageManager.getLang().equals("en"))
                data2.setReason(ReasonTableAdapter.getSingleReasonName(unScheduledReasonId));
            else
                data2.setReason(ReasonTableAdapter.getSingleArabicReasonName(unScheduledReasonId));

            model2.add(data2);

            if (LoginSharedPref.getEnforceScheduleVisit().equals("Y")) {
                listener1.StartSuccessful(cusId, transactionId, "UP", model2, key, pass, reasonData);
            } else {
                listener1.StartSuccessful(cusId, transactionId, "M", model2, key, pass, reasonData);
            }
            dismiss();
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
//            if (!progressBar.isShowing()) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//            }
//            showProgressDialog();
//            if (!progressDialog.isShowing()) {
//                progressDialog.show();
//            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + OverrideOnlineApprovalSTATUSPHP)
                    .setTag(OverrideOnlineApprovalSTATUSTag)
                    .setKeys(OverrideOnlineApprovalSTATUSKeys)
                    .setValues(new String[]{headerId,LoginSharedPref.getRouteId()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", OverrideOnlineApprovalSTATUSTag);
        }
    }
    private void Cancel() {

        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
//            if (!progressBar.isShowing()) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//            }
            showProgressDialog();
//            if (!progressDialog.isShowing()) {
//                progressDialog.show();
//            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + ConstantsNew.CancelOverrideOnlinePHP)
                    .setTag(CancelOverrideOnlineTag)
                    .setKeys(CancelOverrideOnlineKeys)
                    .setValues(new String[]{headerId,LoginSharedPref.getUsrId()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", OverrideOnlineApprovalSTATUSTag);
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

        dismissProgressDialog(); // kill any old one

        progressDialog = new ProgressDialog(requireContext());
        progressDialog.setMessage(getString(R.string.loading));
        progressDialog.setCancelable(false);
        progressDialog.show();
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
            if (tag == Constants.OverrideOnlineApprovalSTATUSTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.failed_to_process_your_request), mContext.getResources().getString(R.string.ok), "", "login");
                    dismissProgressDialog();
                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.OverrideOnlineApprovalSTATUSJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        Type = res[0][1];
                        ooa_ID=res[0][2];
                        if (res[0][0].equals("A")) {
//                            btConfirm.setAlpha(1.0f);
//                            btConfirm.setEnabled(true);
                            btConfirm.setVisibility(View.VISIBLE);
                            btnRefresh.setVisibility(View.GONE);
                            tvStatus.setText(getResources().getString(R.string.action_taken));
                            isApproved = "A";
                            tvStatus.setTextColor(Color.parseColor("#4CAF50"));
                            ivStatus.setImageDrawable(getResources().getDrawable(R.drawable.approved_status));

                        } else if (res[0][0].equals("R")) {
//                            btConfirm.setAlpha(1.0f);
//                            btConfirm.setText(getResources().getString(R.string.Rejected));
//                            btConfirm.setEnabled(true);
                            tvStatus.setText(getResources().getString(R.string.Rejected));
//                            tvStatus.setTextColor(Color.RED);
                            isApproved = "R";
                            btConfirm.setVisibility(View.VISIBLE);
                            btnRefresh.setVisibility(View.GONE);
                            tvStatus.setTextColor(Color.parseColor("#FF4B20"));
                            ivStatus.setImageDrawable(getResources().getDrawable(R.drawable.rejected_status));
                        } else {
//                            btConfirm.setAlpha(0.5f);
//                            btConfirm.setEnabled(false);
                            btConfirm.setVisibility(View.GONE);
                            btnRefresh.setVisibility(View.VISIBLE);
                            isApproved = "N";
                            ivStatus.setImageDrawable(getResources().getDrawable(R.drawable.pending_status));
                            tvStatus.setText(mContext.getResources().getString(R.string.Pending_Approval));
                            tvStatus.setTextColor(Color.parseColor("#CE8851"));                        }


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

        if (tag == Constants.OverrideOnlineApprovalSTATUSTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),Constants.OverrideOnlineApprovalSTATUSTag);
            dismissProgressDialog();

        }

    }

}
