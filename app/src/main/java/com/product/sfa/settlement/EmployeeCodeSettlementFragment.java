package com.product.sfa.settlement;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;


import android.text.method.PasswordTransformationMethod;
import android.text.method.SingleLineTransformationMethod;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;



import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.R;
import com.product.sfa.settlement.payment.PaymentActivity;
import com.product.sfa.settlement.payment.SettlementInitiationActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;


public class EmployeeCodeSettlementFragment extends DialogFragmentChild implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {

    Button btnCancel, btnConfirm;
    View view;
    TextView tvEmployeeCode, tvPassword;
    EditText etPassword;
    Spinner employeeSpinner;
    SpinnerAdapter spinnerAdapterEmployee;
    ArrayList<SpinnerDataModel> employeeCodeList;
    Context mContext;
    ProgressBar progressBar;
    ImageView ivPassShow;
    Boolean isPasswordShown = false;
    private LogFile logFile;
    LanguageManager languageManager;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }

    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.fragment_employee_code, container, false);

        if (logFile == null)
            logFile = new LogFile(mContext);

        btnCancel = view.findViewById(R.id.btn_cancel_employee);
        btnConfirm = view.findViewById(R.id.btn_confirm_employee);
        tvEmployeeCode = view.findViewById(R.id.tv_employee_code);
        tvPassword = view.findViewById(R.id.tv_password_employee);
        etPassword = view.findViewById(R.id.et_password_employee);
        employeeCodeList = new ArrayList<>();
        employeeSpinner = view.findViewById(R.id.sp_employee_Code);
        ivPassShow = view.findViewById(R.id.iv_pass_show_setlmnt);
        progressBar = new ProgressBar(getActivity());
        languageManager = new LanguageManager(mContext);

        ivPassShow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isPasswordShown) {
                    isPasswordShown = false;
                    ivPassShow.setImageDrawable(getResources().getDrawable(R.drawable.hide));
                    etPassword.setTransformationMethod(new PasswordTransformationMethod());
                } else {
                    isPasswordShown = true;
                    ivPassShow.setImageDrawable(getResources().getDrawable(R.drawable.unhide));
                    etPassword.setTransformationMethod(new SingleLineTransformationMethod());
                }
                etPassword.setSelection(etPassword.getText().length());
            }
        });
        btnConfirm.setOnClickListener(view -> {
            if (employeeCodeList.size() > 0) {
                if (isPasswordEmpty()) {
//                showAlertDialog("Alert", "Enter password",
//                        "Ok", "", "password", null);
                    etPassword.setError(getResources().getString(R.string.Enter_Password));
                } else {

                    CheckNetworkStatus status = new CheckNetworkStatus(getContext());
                    if (status.isConnected() != null) {
                        progressBar.show();
                        verifyEmpCodePassPhp();
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                                getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.VerifyUserTag, null);
                    }
                }
            }
            else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.employee_code_is_not_selected),
                        getResources().getString(R.string.ok), "", "noInternet", null);
            }

        });
        btnCancel.setOnClickListener(view -> dismiss());
        setSpinnerEmployee();
        return view;
    }

    private void setSpinnerEmployee() {
        CheckNetworkStatus status = new CheckNetworkStatus(getContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            sectionHeadEmpListCallPhp();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.UserListTag, null);
        }

        spinnerAdapterEmployee = new SpinnerAdapter(getContext(), employeeCodeList);
        employeeSpinner.setAdapter(spinnerAdapterEmployee);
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
        if (String.valueOf(tag).equals(Constants.UserListTag)) {
            sectionHeadEmpListCallPhp();
        } else if (String.valueOf(tag).equals(Constants.VerifyUserTag)) {
            verifyEmpCodePassPhp();
        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    private void sectionHeadEmpListCallPhp() {
        Log.d("rot",LoginSharedPref.getRouteId());
        new CustomVolleyRequest.Builder()
                .with(mContext)
                .setUrl(URL + Constants.UserListPHP)
                .setKeys(Constants.UserListRequestKeys)
                .setValues(new String[]{LoginSharedPref.getRouteId(),"LOS", getString(R.string.datakey)})
                .setTag(Constants.UserListTag)
                .setListener(this)
                .setLogfile(true)
                .start();
    }
    private void verifyEmpCodePassPhp() {
        new CustomVolleyRequest.Builder()
                .with(mContext)
                .setUrl(URL + Constants.VerifyUserPHP)
                .setKeys(Constants.VerifyUserRequestKeys)
                .setValues(new String[]{getSelectedEmpId(),"LOS", LoginSharedPref.getRouteId(),
                        StartEndDayProcessSharedPref.getUdpId(), getPassword(), getString(R.string.datakey),LoginSharedPref.getUsrId(),LoginSharedPref.getRotCompanyCode()})
                .setTag(Constants.VerifyUserTag)
                .setListener(this)
                .setLogfile(true)
                .start();

    }
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.UserListTag:
                try {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.UserListPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                        showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                                getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.UserListTag, null);
                    } else {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        handleResponseUserConfirm(response);
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.UserListPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
                break;
            case Constants.VerifyUserTag:
                try {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.VerifyUserPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        Loggable.d(Constants.UserListTag, "Response: " + (response));
                        showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                                getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.VerifyUserTag, null);

                    } else {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        handleResponseUserVerify(response);
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.VerifyUserPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.UserListTag:
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.UserListPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "noInternetUserList", null);
            case Constants.VerifyUserTag:
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.VerifyUserPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "NoInternetVerify", null);
        }
    }
    private void handleResponseUserVerify(String response) {
        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.VerifyUserJson, Constants.JSON_ARRAY_RESULT);
        if (res.length > 0) {
            if (res[0][1].contains("Success")) {
//                Intent intent = new Intent(mContext.getApplicationContext(), OrderReportActivity.class);
//                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//                intent.putExtra("empID", getSelectedEmpId());
//                intent.putExtra("intentFlag", "after");
//                intent.putExtra("EXIT", true);
//                startActivity(intent);
                if (StartEndDayProcessSharedPref.getSettFrom().equals("A")) {
                    Intent intent = new Intent(mContext.getApplicationContext(), PaymentActivity.class);
                    startActivity(intent);
                    dismiss();
                }else {
                    Intent intent = new Intent(mContext.getApplicationContext(), SettlementInitiationActivity.class);
                    startActivity(intent);
                    dismiss();
                }
            } else {
                if(languageManager.getLang().equals("en"))
                    showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                else
                    showAlertDialog(res[0][3], res[0][4], getResources().getString(R.string.ok), "", "", null);

            }
        }else{
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.VerifyUserPHP);
                logFile.generateKeyValueLog("Response", response);

            }
        }
    }

    private void handleResponseUserConfirm(String response) {
        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.UserListJson, Constants.JSON_ARRAY_RESULT);
        if (res.length > 0) {
            employeeCodeList.clear();
            for (int i = 0; i < res.length; i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                model.setName(res[i][1]);
                model.setId(res[i][0]);
                employeeCodeList.add(model);
            }
            spinnerAdapterEmployee.notifyDataSetChanged();
        }
    }

    private String getSelectedEmpId() {
        Integer pos = employeeSpinner.getSelectedItemPosition();
        return employeeCodeList.get(pos).getId();
    }
    private String getPassword() {
        return etPassword.getText().toString();
    }
    private boolean isPasswordEmpty() {
        return etPassword.getText().toString().length() == 0;
    }

}