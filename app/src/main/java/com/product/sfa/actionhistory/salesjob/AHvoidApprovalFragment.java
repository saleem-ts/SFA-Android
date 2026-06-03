package com.product.sfa.actionhistory.salesjob;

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


public class AHvoidApprovalFragment extends DialogFragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    Button btCancel, btConfirm;
    View view;
    Context mContext;
    RelativeLayout rlRefresh;
    TextView tvApprovalName,tvStatus;
    String cusId,index,TrnNumber,isApproved="N",hLimit="",lLimit="";
    public ProgressBar progressBar;
    VoidListener listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (VoidListener) mContext;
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
        //PriceChangeTempTableAdapter.init(mContext);
        //PriceChangeApprovalStatusTableAdapter.init(mContext);
        RouteItemsTableAdapter.init(mContext);
        cusId = bundle.getString("cusId","");
        TrnNumber = bundle.getString("TrnNumber","");
        index = bundle.getString("index","");

        view = inflater.inflate(R.layout.fragment_ah_void_approval, container, false);

        cast(view);
        btConfirm.setAlpha(0.5f);
        btConfirm.setEnabled(false);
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
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.cancel_void_request),
                    getResources().getString(R.string.yes), getResources().getString(R.string.no),"cancel");
        });
        btConfirm.setOnClickListener(v -> {
            if(isApproved.equals("A")) {
                listener.callback(TrnNumber, index);
                dismiss();
            }
            if(isApproved.equals("R")){
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.VoidApproval_reject),
                        getResources().getString(R.string.ok), "", "cancel");
            }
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
                    .setUrl(URLNEW + GetVoidStatusPHP)
                    .setTag(GetVoidStatusTag)
                    .setKeys(GetVoidStatusDataKeys)
                    .setValues(new String[]{TrnNumber})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", GetVoidStatusTag);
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
          dismiss();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
       if (tag == Constants.GetVoidStatusTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                progressBar.dismiss();
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetVoidStatusJson,
                        Constants.JSON_ARRAY_RESULT);
                if(res.length>0) {
                    for(int i=0;i<res.length;i++) {
                        if (!res[i][0].equals("P")) {


                            if (res[i][0].equals("R")) {
                                isApproved = "R";
                                tvStatus.setText(getResources().getString(R.string.Rejected)
                                );
                                btConfirm.setAlpha(1.0f);
                                btConfirm.setEnabled(true);
                            } else {
                                isApproved = "A";
                                tvStatus.setText(getResources().getString(R.string.approved)
                                );
                                btConfirm.setAlpha(1.0f);
                                btConfirm.setEnabled(true);
                            }
//                            isApproved="Y";
                            //RouteTableAdapter.UpdatePriceChangeSequence();
                            break;
                        } else {
                            btConfirm.setAlpha(0.5f);
                            btConfirm.setEnabled(false);
                            isApproved = "N";
                            tvStatus.setText(getResources().getString(R.string.Pending_Approval)
                            );
                        }
                    }

                }


                progressBar.dismiss();

            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}