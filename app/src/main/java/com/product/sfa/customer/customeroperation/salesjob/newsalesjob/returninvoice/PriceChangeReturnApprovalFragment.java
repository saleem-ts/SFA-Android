package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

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
import com.product.sfa.customer.customeroperation.collection.collectiondetail.PriceChangeApprovalOrderStatusTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeApprovalStatusTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempOrderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnPriceChangeApprovalStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnPriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetPriceChangeReturnUpdateApprovalHeaderStatusKeys;
import static com.product.sfa.utils.volley.Constants.GetPriceChangeReturnUpdateApprovalHeaderStatusPhp;
import static com.product.sfa.utils.volley.Constants.GetPriceChangeReturnUpdateApprovalHeaderStatusTag;
import static com.product.sfa.utils.volley.Constants.GetProductApprovalStatusDataKeys;
import static com.product.sfa.utils.volley.Constants.GetProductApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetProductApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.GetpricechangeReturnDetailApprovalStatusKeys;
import static com.product.sfa.utils.volley.Constants.GetpricechangeReturnDetailApprovalStatusPhp;
import static com.product.sfa.utils.volley.Constants.GetpricechangeReturnDetailApprovalStatusTag;

public class PriceChangeReturnApprovalFragment extends DialogFragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialogOld.OnAlertButtonClickListeners{

    Button btCancel, btConfirm;
    View view;
    Context mContext;
    RelativeLayout rlRefresh;
    TextView tvApprovalName,tvStatus;
    String cusId,priceChangeId,isApproved="N",hLimit="",lLimit="";
    public ProgressBar progressBar;
    PriceChangeReturnListener listener;
    LogFile logFile;
    String Return_pricechange_approvaID;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (PriceChangeReturnListener) mContext;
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
            PriceChangeApprovalOrderStatusTableAdapter.init(mContext);
            ReturnPriceChangeApprovalStatusTableAdapter.init(mContext);
            RouteItemsTableAdapter.init(mContext);
            ReturnPriceChangeTempTableAdapter.init(mContext);
            TempReturnListTableAdapter.init(mContext);
            RouteTableAdapter.init(mContext);

            cusId = bundle.getString("cusId", "");
            priceChangeId = bundle.getString("priceChangeId", "");

            view = inflater.inflate(R.layout.fragment_price_change_sales_approval, container, false);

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
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.cancel_price_change_request),
                        getResources().getString(R.string.yes), getResources().getString(R.string.no), "cancel");
            });
            btConfirm.setOnClickListener(v -> {
                listener.returnsave(Return_pricechange_approvaID);
                dismiss();
            });
            rlRefresh.setOnClickListener(v -> {
                getHeaderApprovalStatus();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }

    }
    private void getHeaderApprovalStatus() {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + GetPriceChangeReturnUpdateApprovalHeaderStatusPhp)
                    .setTag(GetPriceChangeReturnUpdateApprovalHeaderStatusTag)
                    .setKeys(GetPriceChangeReturnUpdateApprovalHeaderStatusKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),cusId,priceChangeId})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", GetpricechangeReturnDetailApprovalStatusTag);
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
                    .setUrl(URLNEW + GetpricechangeReturnDetailApprovalStatusPhp)
                    .setTag(GetpricechangeReturnDetailApprovalStatusTag)
                    .setKeys(GetpricechangeReturnDetailApprovalStatusKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),cusId,priceChangeId})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", GetpricechangeReturnDetailApprovalStatusTag);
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
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {

            if (tag == GetPriceChangeReturnUpdateApprovalHeaderStatusTag) {

                if (response.contains(Constants.JSON_NO_DATA)) {
                    // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetPriceChangeReturnUpdateApprovalHeaderStatusJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        for (int i = 0; i < res.length; i++) {
                            if (res[i][0].equals("AT")) {
                                getApprovalStatus();
                            }
                            String approvalId = "";

                            if (res != null && i < res.length && res[i] != null && res[i].length > 1) {
                                approvalId = res[i][1] != null ? res[i][1] : "";
                            }

                            Return_pricechange_approvaID = approvalId;
                        }
                        if (progressBar != null && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    }

                }

            }

            if (tag == GetpricechangeReturnDetailApprovalStatusTag) {

                if (response.contains(Constants.JSON_NO_DATA)) {
                    // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetpricechangeReturnDetailApprovalStatusJson,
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

                                hLimit = RouteItemsTableAdapter.getPrdHigherPercent(res[i][0]);
                                lLimit = RouteItemsTableAdapter.getPrdLowerPercent(res[i][0]);

//                            if (!(res[i][1].equals("R"))) {
                                // ---- Handle first price check ----
                                if (res[i][2] != null && !res[i][2].trim().isEmpty()) {
                                    String sellingPrice = ReturnPriceChangeTempTableAdapter.getSellingPriceNew(res[i][0], res[i][4]);

                                    if (sellingPrice != null && !sellingPrice.trim().isEmpty() &&
                                            hLimit != null && !hLimit.trim().isEmpty() &&
                                            lLimit != null && !lLimit.trim().isEmpty()) {

                                        try {
                                            double sp = Double.parseDouble(sellingPrice.trim());
                                            double hl = Double.parseDouble(hLimit.trim());
                                            double ll = Double.parseDouble(lLimit.trim());
                                            double enteredPrice = Double.parseDouble(res[i][2].trim());

                                            double csHigherPercent = sp + ((sp * hl) / 100.00);
                                            double csLowerPercent = sp - ((sp * ll) / 100.00);

                                            if (enteredPrice >= csLowerPercent && enteredPrice <= csHigherPercent) {
                                                ReturnPriceChangeTempTableAdapter.UpdateUomPrice(res[i][4], res[i][0], res[i][2]);
                                                TempReturnListTableAdapter.UpdateHUomPrice(res[i][0], res[i][2], res[i][1]);
                                            }
                                        } catch (NumberFormatException e) {
                                            Log.e("PriceChange", "Invalid number in res[i][2] or sellingPrice or limits", e);
                                        }
                                    }
                                }

                                // ---- Handle second price check ----
                                if (res[i][3] != null && !res[i][3].trim().isEmpty()) {
                                    String sellingPrice = ReturnPriceChangeTempTableAdapter.getSellingPriceNew(res[i][0], res[i][5]);

                                    if (sellingPrice != null && !sellingPrice.trim().isEmpty() &&
                                            hLimit != null && !hLimit.trim().isEmpty() &&
                                            lLimit != null && !lLimit.trim().isEmpty()) {

                                        try {
                                            double sp = Double.parseDouble(sellingPrice.trim());
                                            double hl = Double.parseDouble(hLimit.trim());
                                            double ll = Double.parseDouble(lLimit.trim());
                                            double enteredPrice = Double.parseDouble(res[i][3].trim());

                                            double csHigherPercent = sp + ((sp * hl) / 100.00);
                                            double csLowerPercent = sp - ((sp * ll) / 100.00);

                                            if (enteredPrice >= csLowerPercent && enteredPrice <= csHigherPercent) {
                                                ReturnPriceChangeTempTableAdapter.UpdateUomPrice(res[i][5], res[i][0], res[i][3]);
                                                TempReturnListTableAdapter.UpdateLUomPrice(res[i][0], res[i][3], res[i][1]);
                                            }
                                        } catch (NumberFormatException e) {
                                            Log.e("PriceChange", "Invalid number in res[i][3] or sellingPrice or limits", e);
                                        }
                                    }
                                }
//                            }

                                approvalList.add(model);
                            }


//                        ReturnPriceChangeApprovalStatusTableAdapter.insertAllApprovalData(approvalList);

                        }
                        if (progressBar != null && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetProductApprovalStatusPHP);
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

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if(String.valueOf(tag).equals("cancel")) {
            dismiss();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}


