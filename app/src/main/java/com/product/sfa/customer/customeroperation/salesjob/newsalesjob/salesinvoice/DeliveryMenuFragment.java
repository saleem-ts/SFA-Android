package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice;

import android.annotation.TargetApi;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.FragmentTransaction;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.selectinvoice.OrderDeliveryListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.Set;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.ConstantsNew.InsCashOrderApprovalJson;
import static com.product.sfa.utils.volley.ConstantsNew.InsCashOrderApprovalKeys;
import static com.product.sfa.utils.volley.ConstantsNew.InsCashOrderApprovalPHP;
import static com.product.sfa.utils.volley.ConstantsNew.InsCashOrderApprovalTag;
import static com.product.sfa.utils.volley.ConstantsNew.InsDocTypeChangeApprovalJson;
import static com.product.sfa.utils.volley.ConstantsNew.InsDocTypeChangeApprovalKeys;
import static com.product.sfa.utils.volley.ConstantsNew.InsDocTypeChangeApprovalPHP;
import static com.product.sfa.utils.volley.ConstantsNew.InsDocTypeChangeApprovalTag;
import static com.product.sfa.utils.volley.ConstantsNew.OrderDelCancelApprovalJson;
import static com.product.sfa.utils.volley.ConstantsNew.OrderDelCancelApprovalKeys;
import static com.product.sfa.utils.volley.ConstantsNew.OrderDelCancelApprovalPHP;
import static com.product.sfa.utils.volley.ConstantsNew.OrderDelCancelApprovalTag;

public class DeliveryMenuFragment extends DialogFragmentChild implements CustomAlertDialogOld.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    TextView tvOrderId,tvLpoNum,tvCancelOrder,tvPromotions,tvChangeOrderType,tvDelivery_note;
    ImageView ivClose;
    View view;
    Context mContext;
    String OrderID,LPO_Num,cusID,transaction_id,exp_del_date,salID,payment_type,deliveryNoteInvoice,dataentered,AlertString;
    OrderDeliveryListener listener;
    LanguageManager languageManager;
    public ProgressBar progressBar;
    RelativeLayout CancelOrder,rlLPODivider,rlCashtoCreditDiv,rlDelivery_note;
    private Object Context;
    String approval,TransID,TransID2;
    private LogFile logFile;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        TransferOutHeaderTableAdapter.init(context);
        TransferInHeaderTableAdapter.init(context);
        CustomerTableAdapter.init(context);
        CustomerVisitStatusTableAdapter.init(context);
        this.mContext = context;
        listener = (OrderDeliveryListener) mContext;
        languageManager = new LanguageManager(mContext);
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                // set "origin" to top left corner, so to speak
                window.setGravity(Gravity.TOP | Gravity.START);
                window.setBackgroundDrawableResource(android.R.color.transparent);
            }
        }
    }

    @TargetApi(Build.VERSION_CODES.R)
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.deliver_fragment_menu, container, false);
        TransferOutHeaderTableAdapter.init(mContext);
        TransferInHeaderTableAdapter.init(mContext);
        setCancelable(true);
        Bundle bundle = getArguments();
        try {
            OrderID = bundle.getString("OrderID", "");
            LPO_Num = bundle.getString("Lponum", "");
            cusID = bundle.getString("cusID", "");
            transaction_id = bundle.getString("transaction_id", "");
            exp_del_date = bundle.getString("exp_del_date", "");
            salID = bundle.getString("salID", "");
            payment_type = bundle.getString("payment_type", "");
            deliveryNoteInvoice = bundle.getString("deliveryNoteInvoice", "");
            dataentered = bundle.getString("dataentered", "");
            AlertString = bundle.getString("AlertString", "");
            ivClose = view.findViewById(R.id.iv_close_menu_fragment);
            tvOrderId = view.findViewById(R.id.tv_orderid);
            tvLpoNum = view.findViewById(R.id.tv_lpo_num);
            tvCancelOrder = view.findViewById(R.id.tv_Cancel_Order);
            tvPromotions = view.findViewById(R.id.tv_Eligiblepromotion);
            rlLPODivider = view.findViewById(R.id.rel_divider_Two_menu_fragment2);
            rlCashtoCreditDiv = view.findViewById(R.id.rel_divider_convert_cash_credit);
            tvChangeOrderType = view.findViewById(R.id.tv_convert_cash_to_credit);
            tvDelivery_note = view.findViewById(R.id.tv_convert_delivery_note);
            rlDelivery_note = view.findViewById(R.id.rel_divider_convert_delivery_note);
            progressBar = new ProgressBar(mContext);
            listeners();


            tvOrderId.setText(OrderID);
            approval = CustomerTableAdapter.getCancelApproval(cusID);
            if (approval.equals("Y"))
                tvCancelOrder.setText(R.string.cancel_delivery);
            else
                tvCancelOrder.setText(R.string.cancel_delivery);
            if (LPO_Num.equals("")) {
                tvLpoNum.setVisibility(view.GONE);
                rlLPODivider.setVisibility(view.GONE);
            } else {
                tvLpoNum.setText("LPO-" + LPO_Num);
                tvLpoNum.setVisibility(view.VISIBLE);
                rlLPODivider.setVisibility(view.VISIBLE);

            }
            if(payment_type.equals("CR"))
                tvChangeOrderType.setText(getResources().getString(R.string.proceed_as_cash_order));
            else
                tvChangeOrderType.setText(getResources().getString(R.string.proceed_as_credit_order));

            if(deliveryNoteInvoice.equals("DNS"))
                tvDelivery_note.setText(getResources().getString(R.string.proceed_as_invoice));
            else
                tvDelivery_note.setText(getResources().getString(R.string.proceed_as_delivery_note));
            if(deliveryNoteInvoice.equals("DNS") && payment_type.equals("CR")){ //restricts to proceed as cash when DNS is enable
                tvChangeOrderType.setVisibility(View.GONE);
            }
            else{
                tvChangeOrderType.setVisibility(View.VISIBLE);
            }
            if(deliveryNoteInvoice.equals("INV") && Set.of("CS", "HC", "POS", "CH").contains(payment_type)){ //restricts to proceed as DNS when payment type is cash
                tvDelivery_note.setVisibility(View.GONE);
            }
            else{
                tvDelivery_note.setVisibility(View.VISIBLE);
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
    @Override
    public void onCancel(@NonNull DialogInterface dialog) {
        super.onCancel(dialog);
        dismiss();  // Ensures the fragment is dismissed
    }

    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
        // You can add additional logic if needed
    }


    private void listeners() {
        try {
            ivClose.setOnClickListener(v -> {
                dismiss();
            });
            tvCancelOrder.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (approval.equals("Y")) {
                        insertDeliveryNoteCancelApprovalPhpCall();
                    } else {
                        showAlertDialog(getResources().getString(R.string.Do_you_want_to_cancel_this_delivery_note), getResources().getString(R.string.once_it_cancel_you_cannot_revert), getResources().getString(R.string.proceed), getResources().getString(R.string.cancel), "delivery");

                    }
                }
            });
            tvChangeOrderType.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(dataentered.equals("true"))
                        changeOrderTypeApprovalPhpCall();
                    else
                        showAlertDialog(getResources().getString(R.string.alert), AlertString, getResources().getString(R.string.ok), "", "dismiss");


                }
            });
            tvDelivery_note.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(dataentered.equals("true"))
                        deliveryNoteApprovalPhpCall();
                    else
                        showAlertDialog(getResources().getString(R.string.alert), AlertString, getResources().getString(R.string.ok), "", "dismiss");


                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }

    }
    private void insertDeliveryNoteCancelApprovalPhpCall() {
        try {
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            if (cseID.length() == 0) {
                cseID = "0";
            }
            CheckNetworkStatus status = new CheckNetworkStatus(mContext);
            if (status.isConnected() != null) {
                if (progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(mContext)
                        .setUrl(URLNEW + OrderDelCancelApprovalPHP)
                        .setTag(OrderDelCancelApprovalTag)
                        .setKeys(OrderDelCancelApprovalKeys)
                        .setValues(new String[]{salID, cusID, LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId(),
                                StartEndDayProcessSharedPref.getUdpId(), cseID, exp_del_date, LoginSharedPref.getRotCompanyCode()})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", OrderDelCancelApprovalTag);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }
    private void changeOrderTypeApprovalPhpCall() {
        try {
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            if (cseID.length() == 0) {
                cseID = "0";
            }
            CheckNetworkStatus status = new CheckNetworkStatus(mContext);
            if (status.isConnected() != null) {
                if (progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(mContext)
                        .setUrl(URLNEW + InsCashOrderApprovalPHP)
                        .setTag(InsCashOrderApprovalTag)
                        .setKeys(InsCashOrderApprovalKeys)
                        .setValues(new String[]{salID, cusID, LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId(),
                                StartEndDayProcessSharedPref.getUdpId(), cseID, LoginSharedPref.getRotCompanyCode()})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", InsCashOrderApprovalTag);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }
    private void deliveryNoteApprovalPhpCall() {
        try {
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            if (cseID.length() == 0) {
                cseID = "0";
            }
            CheckNetworkStatus status = new CheckNetworkStatus(mContext);
            if (status.isConnected() != null) {
                if (progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(mContext)
                        .setUrl(URLNEW + InsDocTypeChangeApprovalPHP)
                        .setTag(InsDocTypeChangeApprovalTag)
                        .setKeys(InsDocTypeChangeApprovalKeys)
                        .setValues(new String[]{salID, cusID, LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId(),
                                StartEndDayProcessSharedPref.getUdpId(), cseID, LoginSharedPref.getRotCompanyCode()})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", InsDocTypeChangeApprovalTag);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(this.mContext)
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
        try {
            if (String.valueOf(tag).equals("delivery")) {
                listener.cancelorder();
                dismiss();
            }
            if (String.valueOf(tag).equals("dismiss")) {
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

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == OrderDelCancelApprovalTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    progressBar.dismiss();
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, OrderDelCancelApprovalJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
                                TransID = res[0][2];
                                DeliveryCancelApprovalFragment newDialogFragment = new DeliveryCancelApprovalFragment();
                                Bundle bundle1 = new Bundle();
                                bundle1.putString("TransID", TransID);
                                newDialogFragment.setArguments(bundle1);
                                FragmentTransaction transaction = this.getChildFragmentManager().beginTransaction();
                                newDialogFragment.show(transaction, "New_Dialog_Fragment");

                            } else {
                                showAlertDialog(res[0][0], res[0][1],
                                        "OK", "", "Approval");
                            }

                        }
                        progressBar.dismiss();
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(OrderDelCancelApprovalPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            }
            else if (tag == InsCashOrderApprovalTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    progressBar.dismiss();
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, InsCashOrderApprovalJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
                                TransID2 = res[0][2];
                                OrderTypeChangeApprovalFragment newDialogFragment = new OrderTypeChangeApprovalFragment();
                                Bundle bundle1 = new Bundle();
                                bundle1.putString("TransID", TransID2);
                                bundle1.putString("type", "ordertype");
                                bundle1.putString("payment_type", payment_type);
                                newDialogFragment.setArguments(bundle1);
                                FragmentTransaction transaction = this.getChildFragmentManager().beginTransaction();
                                newDialogFragment.show(transaction, "New_Dialog_Fragment");

                            } else {
                                showAlertDialog(res[0][0], res[0][1],
                                        "OK", "", "");
                            }

                        }
                        progressBar.dismiss();
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(OrderDelCancelApprovalPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            }
            else if (tag == InsDocTypeChangeApprovalTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    progressBar.dismiss();
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, InsDocTypeChangeApprovalJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
                                TransID2 = res[0][2];
                                OrderTypeChangeApprovalFragment newDialogFragment = new OrderTypeChangeApprovalFragment();
                                Bundle bundle1 = new Bundle();
                                bundle1.putString("TransID2", TransID2);
                                bundle1.putString("type", "deliverynote");
                                newDialogFragment.setArguments(bundle1);
                                FragmentTransaction transaction = this.getChildFragmentManager().beginTransaction();
                                newDialogFragment.show(transaction, "New_Dialog_Fragment");

                            } else {
                                showAlertDialog(res[0][0], res[0][1],
                                        "OK", "", "");
                            }

                        }
                        progressBar.dismiss();
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(OrderDelCancelApprovalPHP);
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
        if (tag == OrderDelCancelApprovalTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( OrderDelCancelApprovalPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok), "", OrderDelCancelApprovalTag);
        }
        if (tag == InsCashOrderApprovalTag) {

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( InsCashOrderApprovalPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok), "", InsCashOrderApprovalTag);
        }
        if (tag == InsDocTypeChangeApprovalTag) {

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( InsDocTypeChangeApprovalPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok), "", InsDocTypeChangeApprovalTag);
        }
    }
}
