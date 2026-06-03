package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ReturnReqPriceChange;

import android.app.Dialog;
import android.content.Context;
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

import androidx.fragment.app.DialogFragment;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeApprovalStatusTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.RetRequestPriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnPriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetpricechangeRetRequestApprovalDetailStatusKeys;
import static com.product.sfa.utils.volley.Constants.GetpricechangeRetRequestApprovalDetailStatusPhp;
import static com.product.sfa.utils.volley.Constants.GetpricechangeRetRequestApprovalDetailStatusTag;


public class PriceChangeRetRequestApprovalFragment extends DialogFragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    Button btCancel, btConfirm;
    View view;
    Context mContext;
    RelativeLayout rlRefresh;
    TextView tvApprovalName,tvStatus;
    String cusId,isApproved="N",hLimit="",lLimit="";
    public ProgressBar progressBar;
    PriceChangeListener listener;
    private LogFile logFile;
    String priceChangeId = "";

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (PriceChangeListener) mContext;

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
        try {
            PriceChangeTempTableAdapter.init(mContext);
            PriceChangeApprovalStatusTableAdapter.init(mContext);
            RouteItemsTableAdapter.init(mContext);
            cusId = bundle.getString("cusId", "");
            priceChangeId = bundle.getString("priceChangeId", "");

            view = inflater.inflate(R.layout.fragment_price_change_sales_approval, container, false);

            cast(view);
            btConfirm.setAlpha(0.5f);
            btConfirm.setEnabled(false);
            listeners();
            if (logFile == null)
                logFile = new LogFile(mContext);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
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
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }


    private void listeners() {
        try {
            btCancel.setOnClickListener(v -> {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.cancel_price_change_request),
                        getResources().getString(R.string.yes), getResources().getString(R.string.no), "cancel");
            });
            btConfirm.setOnClickListener(v -> {
                listener.finishPriceChange("");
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
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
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
                    .setUrl(URLNEW + GetpricechangeRetRequestApprovalDetailStatusPhp)
                    .setTag(GetpricechangeRetRequestApprovalDetailStatusTag)
                    .setKeys(GetpricechangeRetRequestApprovalDetailStatusKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),cusId,priceChangeId})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", GetpricechangeRetRequestApprovalDetailStatusTag);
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
        try {
            if (tag == Constants.GetpricechangeRetRequestApprovalDetailStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                    progressBar.dismiss();
                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetpricechangeRetRequestApprovalDetailStatusJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        for (int i = 0; i < res.length; i++) {
                            if (!res[i][1].equals("")) {
                                btConfirm.setAlpha(1.0f);
                                btConfirm.setEnabled(true);
                                tvStatus.setText(mContext.getResources().getString(R.string.action_taken));
                                if (res[i][1].equals("R")) {
                                    isApproved = "R";
                                } else {
                                    isApproved = "A";
                                }
//                            isApproved="Y";
                                RouteTableAdapter.UpdatePriceChangeSequence();
                                break;
                            } else {
                                btConfirm.setAlpha(0.5f);
                                btConfirm.setEnabled(false);
                                isApproved = "N";
                                tvStatus.setText(R.string.Pending_Approval);
                            }
                        }
                        ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
                        for (int i = 0; i < res.length; i++) {
                            ApprovalStatusList model = new ApprovalStatusList();
                            model.setStatus(res[i][1]);
                            model.setItemId(res[i][0]);
                            model.setReqId(priceChangeId);
                            String headerId = "";

                            if (res != null && i < res.length && res[i] != null && res[i].length > 6) {
                                headerId = res[i][6] != null ? res[i][6] : "";
                            }
                            model.setHeaderId(headerId);
                            hLimit = RouteItemsTableAdapter.getPrdHigherPercent(res[i][0]);
                            lLimit = RouteItemsTableAdapter.getPrdLowerPercent(res[i][0]);
                            if (!(res[i][1].equals("R"))) {
                                if (!(res[i][2].equals(""))) {
                                    String returnPrice = RetRequestPriceChangeTempTableAdapter.getReturnPriceNew(res[i][0], res[i][4]);
                                    Double csHigherPercent = Double.parseDouble(returnPrice) + ((Double.parseDouble(returnPrice) * Double.parseDouble(hLimit)) / 100.00);
                                    Double csLowerPercent = Double.parseDouble(returnPrice) - ((Double.parseDouble(returnPrice) * Double.parseDouble(lLimit)) / 100.00);
//                                if ((Double.parseDouble(res[i][2]) >=csLowerPercent) &&
//                                        (Double.parseDouble(res[i][2]) <= csHigherPercent)) {
                                    RetRequestPriceChangeTempTableAdapter.UpdateUomPrice(res[i][4], res[i][0], returnPrice);
//                                }
                                }
                                if (!(res[i][3].equals(""))) {
                                    String returnPrice = RetRequestPriceChangeTempTableAdapter.getReturnPriceNew(res[i][0], res[i][5]);
                                    Double csHigherPercent = Double.parseDouble(returnPrice) + ((Double.parseDouble(returnPrice) * Double.parseDouble(hLimit)) / 100.00);
                                    Double csLowerPercent = Double.parseDouble(returnPrice) - ((Double.parseDouble(returnPrice) * Double.parseDouble(lLimit)) / 100.00);
//                                if ((Double.parseDouble(res[i][3]) >=csLowerPercent) &&
//                                        (Double.parseDouble(res[i][3]) <= csHigherPercent)) {
                                    RetRequestPriceChangeTempTableAdapter.UpdateUomPrice(res[i][5], res[i][0], res[i][3]);
//                                }
                                }
                            }
                            approvalList.add(model);
                        }

//                            if (!(res[i][1].equals("R"))) {
                        // ---- Handle first price check ----
//                        if (res[i][2] != null && !res[i][2].trim().isEmpty()) {
//                            String returnPrice = RetRequestPriceChangeTempTableAdapter.getReturnPriceNew(res[i][0], res[i][4]);
//
//                            if (returnPrice != null && !returnPrice.trim().isEmpty() &&
//                                    hLimit != null && !hLimit.trim().isEmpty() &&
//                                    lLimit != null && !lLimit.trim().isEmpty()) {
//
//                                try {
//                                    double sp = Double.parseDouble(returnPrice.trim());
//                                    double hl = Double.parseDouble(hLimit.trim());
//                                    double ll = Double.parseDouble(lLimit.trim());
//                                    double enteredPrice = Double.parseDouble(res[i][2].trim());
//
//                                    double csHigherPercent = sp + ((sp * hl) / 100.00);
//                                    double csLowerPercent = sp - ((sp * ll) / 100.00);
//
//                                    if (enteredPrice >= csLowerPercent && enteredPrice <= csHigherPercent) {
//                                        RetRequestPriceChangeTempTableAdapter.UpdateUomPrice(res[i][4], res[i][0], res[i][2]);
//                                        TempReturnRequestTableAdapter.UpdateHUomPrice(res[i][0],res[i][2],res[i][1]);
//                                    }
//                                } catch (NumberFormatException e) {
//                                    Log.e("PriceChange", "Invalid number in res[i][2] or sellingPrice or limits", e);
//                                }
//                            }
//                        }
//
//                        // ---- Handle second price check ----
//                        if (res[i][3] != null && !res[i][3].trim().isEmpty()) {
//                            String returnPrice = RetRequestPriceChangeTempTableAdapter.getReturnPriceNew(res[i][0], res[i][5]);
//
//                            if (returnPrice != null && !returnPrice.trim().isEmpty() &&
//                                    hLimit != null && !hLimit.trim().isEmpty() &&
//                                    lLimit != null && !lLimit.trim().isEmpty()) {
//
//                                try {
//                                    double sp = Double.parseDouble(returnPrice.trim());
//                                    double hl = Double.parseDouble(hLimit.trim());
//                                    double ll = Double.parseDouble(lLimit.trim());
//                                    double enteredPrice = Double.parseDouble(res[i][3].trim());
//
//                                    double csHigherPercent = sp + ((sp * hl) / 100.00);
//                                    double csLowerPercent = sp - ((sp * ll) / 100.00);
//
//                                    if (enteredPrice >= csLowerPercent && enteredPrice <= csHigherPercent) {
//                                        RetRequestPriceChangeTempTableAdapter.UpdateUomPrice(res[i][5], res[i][0], res[i][3]);
//                                        TempReturnRequestTableAdapter.UpdateLUomPrice(res[i][0],res[i][3],res[i][1]);
//                                    }
//                                } catch (NumberFormatException e) {
//                                    Log.e("PriceChange", "Invalid number in res[i][3] or sellingPrice or limits", e);
//                                }
//                            }
//                        }
////                            }
//
//                        approvalList.add(model);
//                    }

                        RetRequestPriceChangeApprovalStatusTableAdapter.insertAllApprovalData(approvalList);

                    }

                    progressBar.dismiss();

                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetpricechangeRetRequestApprovalDetailStatusTag) {
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetpricechangeRetRequestApprovalDetailStatusPhp);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetpricechangeRetRequestApprovalDetailStatusTag);
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }
}