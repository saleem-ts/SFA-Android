package com.product.sfa.customer.customeroperation.startexitprocess;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeApprovalStatusTableAdapter;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetProductApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.GetUnscheduledVisitApprovalStatusKeys;
import static com.product.sfa.utils.volley.Constants.GetUnscheduledVisitApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetUnscheduledVisitApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.SelDeviceIDApprovalStatusKeys;
import static com.product.sfa.utils.volley.Constants.SelDeviceIDApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.SelDeviceIDApprovalStatusTag;

public class StartDayApprovalFragment extends DialogFragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    Button btCancel, btConfirm;
    View view;
    Context mContext;
    RelativeLayout rlRefresh;
    TextView tvApprovalName,tvStatus;
    String TransID,isApproved="N",Date,Time,UdpID;
    public ProgressBar progressBar;
    StartDayListener listener;

    private LogFile logFile;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (StartDayListener) mContext;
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
        Bundle bundle = getArguments();

        TransID = bundle.getString("TransID","");
        view = inflater.inflate(R.layout.fragment_start_day_approval, container, false);

        cast(view);
        btConfirm.setAlpha(0.5f);
        btConfirm.setEnabled(false);
        listeners();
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
    public void writeLogFile(String status) {
        if (logFile != null) {
            logFile.generateLogFile();
            logFile.generateKeyValueLog("UserID", LoginSharedPref.getUsrId());
            logFile.generateKeyValueLog("RouteID", LoginSharedPref.getRouteId());
            logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
            logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
        }
    }


    private void listeners() {
        try {
            btCancel.setOnClickListener(v -> {
//                showAlertDialog(getResources().getString(R.string.alert), mContext.getResources().getString(R.string.do_you_want_to_cancel_the_startday_approval_request),
//                        getResources().getString(R.string.yes), getResources().getString(R.string.no), "cancel");
                dismiss();
            });
            btConfirm.setOnClickListener(v -> {
                if (isApproved.equals("A")) {
//                    listener.ExitSuccessful(Date, Time, UdpID);
//                    dismiss();
                    writeLogFile("Success");
//                            printResponse(response, keys, values, tag, url);
                    dismiss();
                    Intent intent = new Intent("startday");
                    LocalBroadcastManager.getInstance(mContext).sendBroadcast(intent);
                    dismiss();
                }
//                if (isApproved.equals("R")) {
//                    listener.RejectedStatus();
//                    dismiss();
//                }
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
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + SelDeviceIDApprovalStatusPHP)
                    .setTag(SelDeviceIDApprovalStatusTag)
                    .setKeys(SelDeviceIDApprovalStatusKeys)
                    .setValues(new String[]{TransID})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", SelDeviceIDApprovalStatusTag);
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
                .isCancelable(false)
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
            if (tag == Constants.SelDeviceIDApprovalStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.something_went_wrong_please_try_again), mContext.getResources().getString(R.string.ok), "", "");
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    dismiss();

                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelDeviceIDApprovalStatusJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            for (int i = 0; i < res.length; i++) {
                                if (!res[i][0].equals("P")) {
                                    btConfirm.setAlpha(1.0f);
                                    btConfirm.setEnabled(true);
                                    tvStatus.setText(mContext.getResources().getString(R.string.action_taken));
                                    if (res[i][0].equals("R")) {
                                        isApproved = "R";
                                        showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.start_day_approval_rejected),
                                                mContext.getResources().getString(R.string.ok), "", "");
                                        dismiss();
                                    } else {
                                        isApproved = "A";
                                    }


                                    break;
                                } else {
                                    btConfirm.setAlpha(0.5f);
                                    btConfirm.setEnabled(false);
                                    isApproved = "N";
                                    tvStatus.setText(R.string.Pending_Approval);
                                }
                            }

                        }
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.SelDeviceIDApprovalStatusPHP);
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

        if (tag == Constants.SelDeviceIDApprovalStatusTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),Constants.SelDeviceIDApprovalStatusTag);
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.SelDeviceIDApprovalStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }

        }
    }
}
