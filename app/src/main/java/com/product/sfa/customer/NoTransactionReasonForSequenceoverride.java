package com.product.sfa.customer;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customerlist.SequenceChangeApprovalFragment;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PDApprovalStatusTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeSalesApprovalFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.NoTransactionExitFragment;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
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
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsJourneyPlanSeqRequestDataKeys;
import static com.product.sfa.utils.volley.Constants.InsJourneyPlanSeqRequestPHP;
import static com.product.sfa.utils.volley.Constants.InsJourneyPlanSeqRequestTag;
import static com.product.sfa.utils.volley.Constants.PostPriceUpdateDataKeys;
import static com.product.sfa.utils.volley.Constants.PostPriceUpdatePHP;
import static com.product.sfa.utils.volley.Constants.PostPriceUpdateTag;

public class NoTransactionReasonForSequenceoverride extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    Button btnCancel, btnConfirm;
    View view;
    Spinner NoTranReasonSpinner;
    SpinnerAdapter spinnerAdapterNoTranReason;
    ArrayList<SpinnerDataModel> NoTranReasonList;
    Context mContext;
    public ProgressBar progressBar;
    TextView tv_label_no_transaction_reason;
   // CustomerStartListener listener;
    String prevseq,currseq,Type,reasonType, message, transaction_count, customer_id,transaction_id, customer_name, isSch,customer_arabic,customer_code;
    int selectedReasonPos = -1;
    LanguageManager languageManager;
    CustomerDataModel cusData;
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(mContext);
    }

    public void onStart() {
        super.onStart();
      //  listener = (CustomerStartListener) mContext;
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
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
            transaction_id = bundle.getString("transaction_id");
            customer_id = bundle.getString("customer_id");
            customer_name = bundle.getString("customer_name");
            customer_arabic = bundle.getString("customer_arabic");
            customer_code = bundle.getString("customer_code");
            prevseq = bundle.getString("prevseq");
            currseq = bundle.getString("currseq");
        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("customer_name", customer_name);
        outState.putString("transaction_count", transaction_count);
        outState.putString("transaction_id", transaction_id);
        outState.putString("reasonType", reasonType);
        outState.putString("message", message);
        outState.putString("customer_arabic", customer_arabic);
        outState.putString("customer_code", customer_code);
        outState.putString("prevseq", prevseq);
        outState.putString("currseq", currseq);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        view = inflater.inflate(R.layout.fragment_no_transaction_reason_for_seq_override, container, false);
        ReasonTableAdapter.init(mContext);
        NewCollectionHeaderTableAdapter.init(mContext);
        CustomerTableAdapter.init(mContext);
        CustomerVisitStatusTableAdapter.init(mContext);
        NoTranReasonList = new ArrayList<>();
        NoTranReasonSpinner = view.findViewById(R.id.sp_no_transaction_reason_fragment);
        btnCancel = view.findViewById(R.id.btn_cancel_no_transaction_reason_fragment);
        btnConfirm = view.findViewById(R.id.btn_confirm_no_transaction_reason_fragment);
        tv_label_no_transaction_reason = view.findViewById(R.id.tv_label_no_transaction_reason);
        progressBar = new ProgressBar(mContext);
        tv_label_no_transaction_reason.setText(message);

            btnConfirm.setText(R.string.send_for_approval);

        btnCancel.setOnClickListener(view -> dismiss());

        btnConfirm.setOnClickListener(v -> {

                sendforapproval();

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

        setSpinnerCategory();

        return view;
    }


    private void setSpinnerCategory() {
        ArrayList<ReasonModel> sections = ReasonTableAdapter.getAllReason(Type);
        SpinnerDataModel model1 = new SpinnerDataModel();
        model1.setName(getResources().getString(R.string.select_reason));
        model1.setId("0");
        NoTranReasonList.add(model1);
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

    public void sendforapproval() {
        ArrayList<ReasonModel> reasonData = new ArrayList<>();
        ReasonModel data = new ReasonModel();
        if(languageManager.getLang().equals("en")) {
            data.setReason(NoTranReasonList.get(selectedReasonPos).getName());
        }
        else if(languageManager.getLang().equals("ar")){
            data.setArabicReason(NoTranReasonList.get(selectedReasonPos).getName());
        }
        data.setId(NoTranReasonList.get(selectedReasonPos).getId());
        String rsnid=NoTranReasonList.get(selectedReasonPos).getId();
        reasonData.add(data);
        if (selectedReasonPos == 0) {
            customToastCall(getResources().getString(R.string.please_select_reason), false, 3);
        } else {

            sendSequenceoverridePhp(rsnid);

        }
    }

    private void sendSequenceoverridePhp(String rsnid) {


        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if ( !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + InsJourneyPlanSeqRequestPHP)
                    .setTag(InsJourneyPlanSeqRequestTag)
                    .setKeys(InsJourneyPlanSeqRequestDataKeys)
                    .setValues(new String[]{ LoginSharedPref.getUsrId(),LoginSharedPref.getRouteId(),customer_id,StartEndDayProcessSharedPref.getUdpId(),prevseq,currseq,rsnid, LoginSharedPref.getRotCompanyCode()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", InsJourneyPlanSeqRequestTag);
        }
    }



    private void customToastCall(String msg, Boolean isError, int time) {
        new CustomToast.Builder()
                .with(getActivity())
                .isError(isError)
                .setDescription(msg)
                .setGravity(Gravity.BOTTOM)
                .setDuration(time)
                .show();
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
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.InsJourneyPlanSeqRequestTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                progressBar.dismiss();
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsJourneyPlanSeqRequestJson,
                        Constants.JSON_ARRAY_RESULT);
                if(res.length>0) {
                   String id= res[0][0].toString();
                   Bundle bundle = new Bundle();
                    bundle.putString("customer_id", customer_id);
                    bundle.putString("customer_name", customer_name);
                    bundle.putString("customer_code", customer_code);
                    bundle.putString("customer_arabic", customer_arabic);
                    bundle.putString("transaction_count", transaction_count);
                    bundle.putString("transaction_id", transaction_id);
                    bundle.putString("response_id", id);
                    SequenceChangeApprovalFragment notransactionreasonDialog = new SequenceChangeApprovalFragment();
                    notransactionreasonDialog.setArguments(bundle);
                    notransactionreasonDialog.show(getActivity().getSupportFragmentManager(), "New_Dialog_Fragment");
                    dismiss();

                }

                progressBar.dismiss();

            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}