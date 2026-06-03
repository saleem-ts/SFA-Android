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

import androidx.fragment.app.DialogFragment;

import com.product.sfa.R;

import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;


import org.checkerframework.checker.nullness.qual.NonNull;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetMustSellApprovalStatusKeys;
import static com.product.sfa.utils.volley.Constants.GetMustSellApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetMustSellApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.PostReturnRequestApprovalTag;


public class MustSellApprovalFragment extends DialogFragmentChild implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialogOld.OnAlertButtonClickListeners{

    Button btCancel, btConfirm;
    View view;
    Context mContext;
    RelativeLayout rlRefresh;
    TextView tvApprovalName,tvStatus;
    String msa_ID="",cusId,priceChangeId,isApproved="N",hLimit="",lLimit="",Status="P";
    public ProgressBar progressBar;
    private LogFile logFile;

    MustSellListener listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (MustSellListener) mContext;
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
        try {
            Bundle bundle = getArguments();
            PriceChangeTempTableAdapter.init(mContext);
            PriceChangeApprovalStatusTableAdapter.init(mContext);
            RouteItemsTableAdapter.init(mContext);
            SalesTransactionHeaderTableAdapter.init(mContext);
            cusId = bundle.getString("cusId", "");
            priceChangeId = bundle.getString("priceChangeId", "");

            view = inflater.inflate(R.layout.fragment_mustsell_sales_approval, container, false);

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
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.cancel_must_sell_request),
                        getResources().getString(R.string.yes), getResources().getString(R.string.no), "cancel");
            });
            btConfirm.setOnClickListener(v -> {
                listener.mustSellApproval(Status, priceChangeId,msa_ID);
                dismiss();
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
            if (progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + GetMustSellApprovalStatusPHP)
                    .setTag(GetMustSellApprovalStatusTag)
                    .setKeys(GetMustSellApprovalStatusKeys)
                    .setValues(new String[]{priceChangeId})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", GetMustSellApprovalStatusTag);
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
//            SalesTransactionHeaderTableAdapter.updateMSA_ID("");
          dismiss();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == Constants.GetMustSellApprovalStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                    progressBar.dismiss();
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetMustSellApprovalStatusJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            for (int i = 0; i < res.length; i++) {
                                Status = res[i][0];
                                msa_ID = res[i][1];
                                if (!res[i][0].equals("P")) {
                                    btConfirm.setAlpha(1.0f);
                                    btConfirm.setEnabled(true);
                                    // tvStatus.setText("Action Taken");
                                    if (res[i][0].equals("R")) {
                                        isApproved = "R";
                                        tvStatus.setText(R.string.Rejected);

                                    } else {
                                        isApproved = "A";
                                        tvStatus.setText(R.string.approved);

                                    }
//                            isApproved="Y";
                                    //   RouteTableAdapter.UpdatePriceChangeSequence();
                                    break;
                                } else {
                                    btConfirm.setAlpha(0.5f);
                                    btConfirm.setEnabled(false);
                                    isApproved = "N";
                                    tvStatus.setText(R.string.Pending_Approval);
                                }
                            }
//                    ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
//                    for (int i = 0; i < res.length; i++) {
//                        ApprovalStatusList model = new ApprovalStatusList();
//                        model.setStatus(res[i][1]);
//                        model.setItemId(res[i][0]);
//                        model.setReqId(priceChangeId);
//                        hLimit = RouteItemsTableAdapter.getPrdHigherPercent(res[i][0]);
//                        lLimit = RouteItemsTableAdapter.getPrdLowerPercent(res[i][0]);
//                        if(!(res[i][1].equals("R"))) {
//                            if (!(res[i][2].equals(""))) {
//                                String sellingPrice = PriceChangeTempTableAdapter.getSellingPrice(res[i][0],res[i][5]);
//                                Double csHigherPercent = Double.parseDouble(sellingPrice) + ((Double.parseDouble(sellingPrice) * Double.parseDouble(hLimit)) / 100.00);
//                                Double csLowerPercent = Double.parseDouble(sellingPrice) - ((Double.parseDouble(sellingPrice) * Double.parseDouble(lLimit)) / 100.00);
//                                if ((Double.parseDouble(res[i][2]) >=csLowerPercent) &&
//                                        (Double.parseDouble(res[i][2]) <= csHigherPercent)) {
//                                    PriceChangeTempTableAdapter.UpdateUomPrice(res[i][5], res[i][0], res[i][2]);
//                                }
//                            }
//                            if (!(res[i][3].equals(""))) {
//                                String sellingPrice = PriceChangeTempTableAdapter.getSellingPrice(res[i][0],res[i][4]);
//                                Double csHigherPercent = Double.parseDouble(sellingPrice) + ((Double.parseDouble(sellingPrice) * Double.parseDouble(hLimit)) / 100.00);
//                                Double csLowerPercent = Double.parseDouble(sellingPrice) - ((Double.parseDouble(sellingPrice) * Double.parseDouble(lLimit)) / 100.00);
//                                if ((Double.parseDouble(res[i][3]) >=csLowerPercent) &&
//                                        (Double.parseDouble(res[i][3]) <= csHigherPercent)) {
//                                    PriceChangeTempTableAdapter.UpdateUomPrice(res[i][4], res[i][0], res[i][3]);
//                                }
//                            }
//                        }
//                        approvalList.add(model);
//                    }
//                    PriceChangeApprovalStatusTableAdapter.insertAllApprovalData(approvalList);

                        }
                        progressBar.dismiss();
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetMustSellApprovalStatusPHP);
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
        if (tag == GetMustSellApprovalStatusTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetMustSellApprovalStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMustSellApprovalStatusTag);
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }

}