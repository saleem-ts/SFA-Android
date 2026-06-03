package com.product.sfa.customer;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetUnshceduledCusVisitApprovalKeys;
import static com.product.sfa.utils.volley.Constants.GetUnshceduledCusVisitApprovalTag;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.ArrayList;


public class NoTransactionReasonForUnscheduledNewFragment extends DialogFragmentChild implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    Button btnCancel, btnConfirm;
    View view;
    Spinner NoTranReasonSpinner;
    SpinnerAdapter spinnerAdapterNoTranReason;
    ArrayList<SpinnerDataModel> NoTranReasonList;
    Context mContext;
    ProgressBar progressBar;
    private LogFile logFile;
    LinearLayout llCancel;

    TextView tv_label_no_transaction_reason;
    CustomerStartListener listener;
    String Type,reasonType, message, transaction_count, customer_id, customer_name, isSch,customer_arabic,customer_code;
    int selectedReasonPos = -1;
    LanguageManager languageManager;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(mContext);
    }

    public void onStart() {
        super.onStart();
        listener = (CustomerStartListener) mContext;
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
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        ARCollectionHeaderTableAdapter.init(mContext);
//        NewPreviousReturnHeaderTableAdapter.init(mContext);
        Bundle bundle = getArguments();
        if (bundle != null) {
            reasonType = bundle.getString("reasonType");
            Type = bundle.getString("Type");
            message = bundle.getString("message");
            transaction_count = bundle.getString("transaction_count");
            customer_id = bundle.getString("customer_id");
            customer_name = bundle.getString("customer_name");
            isSch = bundle.getString("isSch");
            customer_arabic = bundle.getString("customer_arabic");
            customer_code = bundle.getString("customer_code");
        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("customer_name", customer_name);
        outState.putString("transaction_count", transaction_count);
        outState.putString("reasonType", reasonType);
        outState.putString("message", message);
        outState.putString("customer_arabic", customer_arabic);
        outState.putString("customer_code", customer_code);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        view = inflater.inflate(R.layout.fragment_no_transaction_reason_for_unscheduled_new, container, false);
        NewCollectionHeaderTableAdapter.init(mContext);
        ReasonTableAdapter.init(mContext);
        CustomerVisitStatusTableAdapter.init(mContext);
        NoTranReasonList = new ArrayList<>();
        NoTranReasonSpinner = view.findViewById(R.id.sp_no_transaction_reason_fragment);
        btnCancel = view.findViewById(R.id.btn_cancel_no_transaction_reason_fragment);
        btnConfirm = view.findViewById(R.id.btn_confirm_no_transaction_reason_fragment);
        llCancel = view.findViewById(R.id.ll_cancel);
        tv_label_no_transaction_reason = view.findViewById(R.id.tv_label_no_transaction_reason);
        progressBar = new ProgressBar(getActivity());
        tv_label_no_transaction_reason.setText(message);
        setSpinnerCategory();
        if(LoginSharedPref.getEnforceScheduleVisit().equals("Y")){
            btnConfirm.setText(R.string.approve);
        }
        else {
            btnConfirm.setText(R.string.confirm);
        }

        btnCancel.setOnClickListener(view -> dismiss());

        btnConfirm.setOnClickListener(v -> {
            if(LoginSharedPref.getEnforceScheduleVisit().equals("Y")){
//                callOverrride();
                sendUnscheduledVisitApprovalPhp();
            }
            else if (reasonType.equals("UVA")) {
                notScheduleStarting();
            } else if (reasonType.equals("M") || reasonType.equals("B") || reasonType.equals("G")) {
                manualStarting();
            }
            else if(reasonType.equals("LR")){
                LoadinRejection();
            }
        });

        NoTranReasonSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedReasonPos = position;
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        llCancel.setOnClickListener(v -> {
            dismiss();
        });


        setSpinnerCategory();

        return view;
    }

    private void callOverrride() {
        ArrayList<ReasonModel> reasonData = new ArrayList<>();
        ReasonModel data = new ReasonModel();
        if(languageManager.getLang().equals("en")) {
            data.setReason(NoTranReasonList.get(selectedReasonPos).getName());
        }
        else if(languageManager.getLang().equals("ar")){
            data.setArabicReason(NoTranReasonList.get(selectedReasonPos).getName());
        }
        data.setId(NoTranReasonList.get(selectedReasonPos).getId());
        reasonData.add(data);
        if (selectedReasonPos < 0) {
            customToastCall(getResources().getString(R.string.please_select_reason), false, 3);
        } else {
            int Tcount = Integer.parseInt(transaction_count) + 1;
            String transactionId = customer_id +
                    DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMYYYY) + Tcount;
            //listener.StartSuccessful(customer_id, transactionId, "M", reasonData,"","");
            listener.unScheduleData(customer_id, transactionId, "UP", reasonData);
            dismiss();
        }
////        FragmentManager fragmentManager = requireActivity().getSupportFragmentManager();
////        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
////        OverRideFragment override = new OverRideFragment();
////        Bundle bundle = new Bundle();
////        bundle.putString("customer_id", customer_id);
////        bundle.putString("customer_code", customer_code);
////        bundle.putString("customer_name", customer_name);
////        bundle.putString("transaction_count", transaction_count);
////        bundle.putString("start_type", "US");
////        override.setArguments(bundle);
////        fragmentTransaction.replace(R.id.rel_no_transaction_reason_fragment, override); // R.id.fragment_container is the ID of the layout container where fragments will be placed
////        fragmentTransaction.commit();
//        FragmentManager fragmentManager = requireActivity().getSupportFragmentManager();
//        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
//        OverRideFragment override = new OverRideFragment();
//        Bundle bundle = new Bundle();
//        bundle.putString("customer_id", customer_id);
//        bundle.putString("customer_code", customer_code);
//        bundle.putString("customer_name", customer_name);
//        bundle.putString("transaction_count", transaction_count);
//        bundle.putString("start_type", "US");
//        override.setArguments(bundle);
//        fragmentTransaction.replace(R.id.rel_no_transaction_reason_fragment, override);
//        fragmentTransaction.addToBackStack(null);
//        fragmentTransaction.commit();

    }

    private void LoadinRejection() {
        ArrayList<ReasonModel> reasonData = new ArrayList<>();
        ReasonModel data = new ReasonModel();
        if(languageManager.getLang().equals("en")) {
            data.setReason(NoTranReasonList.get(selectedReasonPos).getName());
        }
        else if(languageManager.getLang().equals("ar")){
            data.setArabicReason(NoTranReasonList.get(selectedReasonPos).getName());
        }
        data.setId(NoTranReasonList.get(selectedReasonPos).getId());
        reasonData.add(data);
        if (selectedReasonPos < 0) {
            customToastCall(getResources().getString(R.string.please_select_reason), false, 3);
        } else {
            listener.RejectSuccessful(reasonData);
            dismiss();
        }
    }

    private void setSpinnerCategory() {
        ArrayList<ReasonModel> sections = ReasonTableAdapter.getAllReason(Type);
        for (int i = 0; i < sections.size(); i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            if(languageManager.getLang().equals("en")) {
                model.setName(sections.get(i).getReason());
            }else if(languageManager.getLang().equals("ar")){
                model.setName(sections.get(i).getArabicReason());
            }
            model.setId(sections.get(i).getId());
            NoTranReasonList.add(model);
        }
        spinnerAdapterNoTranReason = new SpinnerAdapter(getContext(), NoTranReasonList);
        NoTranReasonSpinner.setAdapter(spinnerAdapterNoTranReason);
    }

    public void notScheduleStarting() {
        ArrayList<ReasonModel> reasonData = new ArrayList<>();
        ReasonModel data = new ReasonModel();
        if(languageManager.getLang().equals("en")) {
            data.setReason(NoTranReasonList.get(selectedReasonPos).getName());
        }
        else if(languageManager.getLang().equals("ar")){
            data.setArabicReason(NoTranReasonList.get(selectedReasonPos).getName());
        }
        data.setId(NoTranReasonList.get(selectedReasonPos).getId());
        reasonData.add(data);

        ArrayList<ReasonModel> model2 = new ArrayList<>();
        ReasonModel data2 = new ReasonModel();
        data2.setId("");
        data2.setReason("");
        model2.add(data2);

        if (selectedReasonPos < 0) {
            customToastCall(getResources().getString(R.string.please_select_reason), false, 3);
        } else {
            int Tcount = Integer.parseInt(transaction_count) + 1;
            String transactionId = customer_id +
                    DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMYYYY) + Tcount;
            //listener.StartSuccessful(customer_id, transactionId, "M", reasonData,"","");
            listener.StartSuccessful(customer_id, transactionId, "UP", reasonData,"","",model2);
            dismiss();
        }
    }

    public void manualStarting() {
        ArrayList<ReasonModel> reasonData = new ArrayList<>();
        ReasonModel data = new ReasonModel();
        if(languageManager.getLang().equals("en")) {
            data.setReason(NoTranReasonList.get(selectedReasonPos).getName());
        }else if(languageManager.getLang().equals("ar")){
            data.setArabicReason(NoTranReasonList.get(selectedReasonPos).getName());
        }
        data.setId(NoTranReasonList.get(selectedReasonPos).getId());
        reasonData.add(data);
        if (selectedReasonPos < 0) {
            customToastCall(getResources().getString(R.string.please_select_reason), false, 3);
        } else {
            int Tcount = Integer.parseInt(transaction_count) + 1;
            String transactionId = customer_id +
                    DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMYYYY) + Tcount;

            String unScheduledReasonId = CustomerVisitStatusTableAdapter.getCusUnschStartReasonId(transactionId);

            ArrayList<ReasonModel> model2 = new ArrayList<>();
            ReasonModel data2 = new ReasonModel();
            data2.setId(unScheduledReasonId);
            data2.setReason(ReasonTableAdapter.getSingleReasonName(unScheduledReasonId));
            model2.add(data2);

            listener.StartSuccessful(customer_id, transactionId, "M", model2,"","",reasonData);
            dismiss();
        }
    }


    private void customToastCall(String msg, Boolean isError, int time) {
        new CustomToast.Builder()
                .with(getActivity())
                .isError(isError)
                .setDescription(msg)
                .setGravity(Gravity.CENTER)
                .setDuration(time)
                .show();
    }
    private void sendUnscheduledVisitApprovalPhp() {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + Constants.GetUnshceduledCusVisitApprovalPHP)
                    .setTag(GetUnshceduledCusVisitApprovalTag)
                    .setKeys(GetUnshceduledCusVisitApprovalKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id,LoginSharedPref.getUsrId(),LoginSharedPref.getRotCompanyCode(),NoTranReasonList.get(selectedReasonPos).getId()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", GetUnshceduledCusVisitApprovalTag,"");
        }
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetUnshceduledCusVisitApprovalTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
//                progressBar.dismiss();
            } else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetUnshceduledCusVisitApprovalJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][0].contains("Successfully Inserted")) {
                            int Tcount = Integer.parseInt(transaction_count) + 1;
                            String transactionId = customer_id +
                                    DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMYYYY) + Tcount;
                            listener.unScheduleDataApproval(customer_id, transactionId, "UP");
                            dismiss();
                        }
                    }

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.GetUnshceduledCusVisitApprovalPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }
                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetUnshceduledCusVisitApprovalTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetUnshceduledCusVisitApprovalPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetUnshceduledCusVisitApprovalTag);
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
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