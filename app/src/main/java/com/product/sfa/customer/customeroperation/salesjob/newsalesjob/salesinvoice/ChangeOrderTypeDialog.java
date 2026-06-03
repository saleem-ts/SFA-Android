package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.FragmentTransaction;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.Models.AddItemDetailDataModel;
import com.product.sfa.R;
import com.product.sfa.adapters.AddItemDetailAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.ItemPricing.ItemPricingListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.ProductUomTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemPricingTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemPricingModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.ConstantsNew.InsCashOrderApprovalJson;
import static com.product.sfa.utils.volley.ConstantsNew.InsCashOrderApprovalKeys;
import static com.product.sfa.utils.volley.ConstantsNew.InsCashOrderApprovalPHP;
import static com.product.sfa.utils.volley.ConstantsNew.InsCashOrderApprovalTag;
import static com.product.sfa.utils.volley.ConstantsNew.InsDocTypeChangeApprovalJson;
import static com.product.sfa.utils.volley.ConstantsNew.InsDocTypeChangeApprovalKeys;
import static com.product.sfa.utils.volley.ConstantsNew.InsDocTypeChangeApprovalPHP;
import static com.product.sfa.utils.volley.ConstantsNew.InsDocTypeChangeApprovalTag;
import static com.product.sfa.utils.volley.ConstantsNew.OrderDelCancelApprovalPHP;

public class ChangeOrderTypeDialog extends DialogFragmentChild implements CustomAlertDialogOld.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    RelativeLayout rl_add_item_dialog_parent;
    TextView tvItemName, tvItemCode,tvSaleDocument,tvPaymentType,tvCancel;

    LinearLayout linAddNewLayout;
    public ProgressBar progressBar;
    private LogFile logFile;
    View view;
    String OrderID,LPO_Num,cusID,transaction_id,exp_del_date,salID,payment_type,deliveryNoteInvoice,dataentered,AlertString;
    AddItemDetailAdapter adapter;
    Context mContext;
    String TransID,TransID2;

    LanguageManager languageManager;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(mContext);
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }


    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.dialog_change_order_type, container, false);
        Bundle bundle = getArguments();


        cusID = bundle.getString("cusID", "");
        transaction_id = bundle.getString("transaction_id", "");
        exp_del_date = bundle.getString("exp_del_date", "");
        salID = bundle.getString("salID", "");
        payment_type = bundle.getString("payment_type", "");
        deliveryNoteInvoice = bundle.getString("deliveryNoteInvoice", "");
        dataentered = bundle.getString("dataentered", "");
        AlertString = bundle.getString("AlertString", "");

        CustomerItemsTableAdapter.init(mContext.getApplicationContext());
        ProductUomTableAdapter.init(mContext.getApplicationContext());
        ItemPricingTableAdapter.init(mContext.getApplicationContext());
        CategoryTableAdapter.init(mContext.getApplicationContext());
        SubCategoryTableAdapter.init(mContext.getApplicationContext());
        BrandTableAdapter.init(mContext.getApplicationContext());
        ItemsUOMTableAdapter.init(mContext.getApplicationContext());
        RouteItemsSelUOMTableAdapter.init(mContext.getApplicationContext());

        initView(view);
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
    }


    @Override
    public void onDestroy() {
        super.onDestroy();
    }

    private void initView(View view) {
        cast(view);
        listener();
        loadDataToViews();
    }

    private void cast(View view) {

        rl_add_item_dialog_parent = view.findViewById(R.id.rl_add_item_dialog_parent_fragment);
        tvItemCode = view.findViewById(R.id.tv_item_code_value_item_pricing_adapter_fragment);
        tvItemName = view.findViewById(R.id.tv_item_name_item_pricing_adapter_fragment);

        linAddNewLayout = view.findViewById(R.id.ll_add_new_detail_layout_fragment);
        tvSaleDocument = view.findViewById(R.id.tv_sale_document);
        tvPaymentType = view.findViewById(R.id.tv_payment_type);
        tvCancel = view.findViewById(R.id.tv_cancel);
        progressBar=new ProgressBar(mContext);

    }

    private void listener() {
        tvCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
        tvPaymentType.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                if(dataentered.equals("true"))
                    changeOrderTypeApprovalPhpCall();
//                else
//                    showAlertDialog(getResources().getString(R.string.alert), AlertString, getResources().getString(R.string.ok), "", "dismiss");


            }
        });
        tvSaleDocument.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                if(dataentered.equals("true"))
                    deliveryNoteApprovalPhpCall();
//                else
//                    showAlertDialog(getResources().getString(R.string.alert), AlertString, getResources().getString(R.string.ok), "", "dismiss");


            }
        });
    }
    private void changeOrderTypeApprovalPhpCall() {
        try {
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            if (cseID.length() == 0) {
                cseID = "0";
            }
            CheckNetworkStatus status = new CheckNetworkStatus(mContext);
            if (status.isConnected() != null) {
                if (!progressBar.isShowing()) {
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
                if (!progressBar.isShowing()) {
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

    private void loadDataToViews() {

    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(getContext())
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
        if (String.valueOf(tag).equals("dismiss")) {
            dismiss();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == InsCashOrderApprovalTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                progressBar.dismiss();
            } else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, InsCashOrderApprovalJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            TransID = res[0][2];
                            OrderTypeChangeApprovalFragment newDialogFragment = new OrderTypeChangeApprovalFragment();
                            Bundle bundle1 = new Bundle();
                            bundle1.putString("TransID", TransID);
                            bundle1.putString("type", "ordertype");
                            bundle1.putString("payment_type", payment_type);
                            newDialogFragment.setArguments(bundle1);
                            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                            newDialogFragment.show(transaction, "New_Dialog_Fragment");
                            dismiss();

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
                            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                            newDialogFragment.show(transaction, "New_Dialog_Fragment");
                            dismiss();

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

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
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

