package com.product.sfa;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.DialogFragment;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.CreditapprovalListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeApprovalStatusTableAdapter;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerCreditListener;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;


import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;

import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalSTATUSKeys;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalSTATUSPHP;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalSTATUSTag;

public class RestrictedPromotionCheckFragment extends DialogFragmentChild implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    Button btCancel, btConfirm;
    View view;
    Context mContext;
    RelativeLayout rlRefresh;
    TextView tvApprovalName,tvStatus;
    String cusId,headerId,isApproved="N",transaction_id,Type,OverrideType,transaction_count;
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
        progressDialog = new ProgressDialog(mContext);
        progressDialog.setMessage(getResources().getString(R.string.loading));
        progressDialog.setCancelable(false);
        languageManager = new LanguageManager(mContext);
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


        headerId = bundle.getString("headerId");
        view = inflater.inflate(R.layout.fragment_restricted_promotion_check, container, false);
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
       outState.putString("headerId", headerId);

    }

    private void cast(View view) {
        rlRefresh = view.findViewById(R.id.rl_refresh);
        tvApprovalName = view.findViewById(R.id.tv_approval);
        tvStatus = view.findViewById(R.id.tv_Status);
        btCancel = view.findViewById(R.id.btn_cancel);
        btConfirm = view.findViewById(R.id.btn_confirm);
//        progressBar = new ProgressBar(mContext);




    }


    private void listeners() {
        btCancel.setOnClickListener(v -> {
            progressDialog.dismiss();
            dismissProgressDialog();
            dismiss();  // Dismiss the fragment
        });
        btConfirm.setOnClickListener(v -> {
            dismissProgressDialog();

            //else if(isApproved.equals("R")){
            //    dismiss();
            //}
        });
        rlRefresh.setOnClickListener(v -> {
            //getApprovalStatus();
        });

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
        if (tag == Constants.OverrideOnlineApprovalSTATUSTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.failed_to_process_your_request), mContext.getResources().getString(R.string.ok), "", "login");
                progressDialog.dismiss();
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.OverrideOnlineApprovalSTATUSJson,
                        Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    Type=res[0][1];
                    if (res[0][0].equals("A")) {
                        btConfirm.setAlpha(1.0f);
                        btConfirm.setEnabled(true);
                        tvStatus.setText(getResources().getString(R.string.action_taken));
                            isApproved = "A";
                        }
                    else if (res[0][0].equals("R")) {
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

        if (tag == Constants.OverrideOnlineApprovalSTATUSTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),Constants.OverrideOnlineApprovalSTATUSTag);
            progressDialog.dismiss();

        }
        dismissProgressDialog();

    }

}
