package com.product.sfa.inventory.vanstock;

import android.app.Dialog;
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

import androidx.fragment.app.DialogFragment;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetJPApprovalCancelDataKeys;
import static com.product.sfa.utils.volley.Constants.GetJPApprovalCancelPHP;
import static com.product.sfa.utils.volley.Constants.GetJPApprovalCancelTag;
import static com.product.sfa.utils.volley.Constants.GetJPApprovalStatusDataKeys;
import static com.product.sfa.utils.volley.Constants.GetJPApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetJPApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.GetVSApprovalCancelKeys;
import static com.product.sfa.utils.volley.Constants.GetVSApprovalCancelPhp;
import static com.product.sfa.utils.volley.Constants.GetVSApprovalCancelTag;
import static com.product.sfa.utils.volley.Constants.GetVSApprovalStatusKeys;
import static com.product.sfa.utils.volley.Constants.GetVSApprovalStatusPhp;
import static com.product.sfa.utils.volley.Constants.GetVSApprovalStatusTag;


public class VanstockRequestApprovalFragment extends DialogFragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    Button btCancel, btConfirm;
    View view;
    Context mContext;
    RelativeLayout rlRefresh;
    TextView tvApprovalName,tvStatus;
    String Status="P",response_id,cusId,priceChangeId,isApproved="N",hLimit="",lLimit="";
    String Type,reasonType, message, transaction_count, customer_id,transaction_id, customer_name, isSch,customer_arabic,customer_code;

    public ProgressBar progressBar;
    VanstockListenerNew listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (VanstockListenerNew) mContext;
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
        response_id=bundle.getString("response_id","");

        view = inflater.inflate(R.layout.fragment_vanstock_approval, container, false);

        cast(view);
        btConfirm.setAlpha(0.5f);
        btConfirm.setEnabled(false);
        getApprovalStatus();
        listeners();
        return view;
    }

    private void cast(View view) {
        rlRefresh = view.findViewById(R.id.rl_refresh);
        tvApprovalName = view.findViewById(R.id.tv_approval);
        tvStatus = view.findViewById(R.id.tv_Status);
        btCancel = view.findViewById(R.id.btn_cancel);
        btConfirm = view.findViewById(R.id.btn_confirm);
        progressBar = new ProgressBar(mContext);


    }


    private void listeners() {
        btCancel.setOnClickListener(v -> {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.cancel_van_stock_request),
                    getResources().getString(R.string.yes), getResources().getString(R.string.no),"cancel");
        });
        btConfirm.setOnClickListener(v -> {
            if(Status.equals("A")) {
                listener.getvanstock();
            }
            dismiss();
        });
        rlRefresh.setOnClickListener(v -> {
            getApprovalStatus();
        });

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
                    .setUrl(URLNEW + GetVSApprovalStatusPhp)
                    .setTag(GetVSApprovalStatusTag)
                    .setKeys(GetVSApprovalStatusKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),response_id})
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
                    .setUrl(URLNEW + GetVSApprovalCancelPhp)
                    .setTag(GetVSApprovalCancelTag)
                    .setKeys(GetVSApprovalCancelKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getUsrId(),response_id})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", GetVSApprovalCancelTag);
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
        if (tag == Constants.GetVSApprovalStatusTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                progressBar.dismiss();
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetVSApprovalStatusJson,
                        Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {

                    if(res[0][0].equals("P"))
                    {
                        btConfirm.setAlpha(0.5f);
                        btConfirm.setEnabled(false);
                        Status="P";
                        tvStatus.setText(mContext.getResources().getString(R.string.Pending_Approval));
                    }
                    else if(res[0][0].equals("AT")) {
                        btConfirm.setAlpha(1.0f);
                        btConfirm.setEnabled(true);
                        Status="AT";
                        tvStatus.setText(mContext.getResources().getString(R.string.Approved));
                        tvStatus.setTextColor(Color.parseColor("#58A753"));
                        rlRefresh.setVisibility(View.GONE);

                    }
                    else if(res[0][0].equals("R")) {
                        btConfirm.setAlpha(1.0f);
                        btConfirm.setEnabled(true);
                        Status="R";
                        tvStatus.setText(mContext.getResources().getString(R.string.Rejected));
                        tvStatus.setTextColor(Color.parseColor("#c90a0a"));
                        rlRefresh.setVisibility(View.GONE);
                    }
                    else if(res[0][0].equals("CN")) {
                        btConfirm.setAlpha(1.0f);
                        btConfirm.setEnabled(true);
                        Status="CN";
                        tvStatus.setText(mContext.getResources().getString(R.string.cancelled));
                    }

                } else {
                    btConfirm.setAlpha(0.5f);
                    btConfirm.setEnabled(false);
                    tvStatus.setText(mContext.getResources().getString(R.string.Pending_Approval));
                }




                progressBar.dismiss();

             }

        }

        if (tag == GetVSApprovalCancelTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                progressBar.dismiss();
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetJPApprovalCancelJson,
                        Constants.JSON_ARRAY_RESULT);
                if(res.length>0) {

                    dismiss();

                }

                progressBar.dismiss();

            }
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }


}