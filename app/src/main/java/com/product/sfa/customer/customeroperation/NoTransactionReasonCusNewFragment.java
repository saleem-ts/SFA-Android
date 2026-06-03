package com.product.sfa.customer.customeroperation;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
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

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;


public class NoTransactionReasonCusNewFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners{

    Button btnCancel, btnConfirm;
    View view;
    Spinner NoTranReasonSpinner;
    SpinnerAdapter spinnerAdapterNoTranReason;
    ArrayList<SpinnerDataModel> NoTranReasonList;
    Context mContext;
    ProgressBar progressBar;
    TextView tv_label_no_transaction_reason;
    CustomerStartListener listener;
    String Type,reasonType, message, transaction_count, customer_id, customer_name, isSch,customer_arabic,customer_code;
    int selectedReasonPos = -1;
    LanguageManager languageManager;
    LinearLayout llCancel;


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
        try {
            NewCollectionHeaderTableAdapter.init(mContext);
            ReasonTableAdapter.init(mContext);
            CustomerVisitStatusTableAdapter.init(mContext);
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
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
        try {
            view = inflater.inflate(R.layout.fragment_no_transaction_reason_new, container, false);
            ReasonTableAdapter.init(mContext);
            CustomerVisitStatusTableAdapter.init(mContext);
            NoTranReasonList = new ArrayList<>();
            NoTranReasonSpinner = view.findViewById(R.id.sp_no_transaction_reason_fragment);
            btnCancel = view.findViewById(R.id.btn_cancel_no_transaction_reason_fragment);
            btnConfirm = view.findViewById(R.id.btn_confirm_no_transaction_reason_fragment);
            tv_label_no_transaction_reason = view.findViewById(R.id.tv_label_no_transaction_reason);
            llCancel = view.findViewById(R.id.ll_cancel);
            progressBar = new ProgressBar(getActivity());
            tv_label_no_transaction_reason.setText(message);

            btnCancel.setOnClickListener(view -> dismiss());

            llCancel.setOnClickListener(v -> {
                dismiss();
            });

            btnConfirm.setOnClickListener(v -> {
                if (reasonType.equals("S")) {
                    notScheduleStarting();
                } else if (reasonType.equals("M") || reasonType.equals("B") || reasonType.equals("G")) {
                    manualStarting();
                } else if (reasonType.equals("LR")) {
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

            setSpinnerCategory();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }

        return view;
    }

    private void LoadinRejection() {
        try {
            ArrayList<ReasonModel> reasonData = new ArrayList<>();
            ReasonModel data = new ReasonModel();
            if (languageManager.getLang().equals("en")) {
                data.setReason(NoTranReasonList.get(selectedReasonPos).getName());
            } else if (languageManager.getLang().equals("ar")) {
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setSpinnerCategory() {
        try {
            ArrayList<ReasonModel> sections = ReasonTableAdapter.getAllReason(Type);
            for (int i = 0; i < sections.size(); i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setName(sections.get(i).getReason());
                } else if (languageManager.getLang().equals("ar")) {
                    model.setName(sections.get(i).getArabicReason());
                }
                model.setId(sections.get(i).getId());
                NoTranReasonList.add(model);
            }
            spinnerAdapterNoTranReason = new SpinnerAdapter(getContext(), NoTranReasonList);
            NoTranReasonSpinner.setAdapter(spinnerAdapterNoTranReason);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }
    }

    public void notScheduleStarting() {
        try {


            ArrayList<ReasonModel> model2 = new ArrayList<>();
            ReasonModel data2 = new ReasonModel();
            data2.setId("");
            data2.setReason("");
            model2.add(data2);

            ArrayList<ReasonModel> reasonData = new ArrayList<>();
            ReasonModel data = new ReasonModel();
            if (languageManager.getLang().equals("en")) {
                data.setReason(NoTranReasonList.get(selectedReasonPos).getName());
            } else if (languageManager.getLang().equals("ar")) {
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
                listener.StartSuccessful(customer_id, transactionId, "UP", reasonData, "", "", model2);
                dismiss();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }
    }

    public void manualStarting() {
        try {
            ArrayList<ReasonModel> reasonData = new ArrayList<>();
            ReasonModel data = new ReasonModel();
            if (languageManager.getLang().equals("en")) {
                data.setReason(NoTranReasonList.get(selectedReasonPos).getName());
            } else if (languageManager.getLang().equals("ar")) {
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

                listener.StartSuccessful(customer_id, transactionId, "M", model2, "", "", reasonData);
                dismiss();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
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
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(getActivity())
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}