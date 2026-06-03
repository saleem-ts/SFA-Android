package com.product.sfa.lmd.Inventory.lmdloadout;

import static com.product.sfa.utils.MyApplication.URL;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

import android.text.method.PasswordTransformationMethod;
import android.text.method.SingleLineTransformationMethod;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDetailActivity;
import com.product.sfa.inventory.inventoryreconfirmation.InventoryReconfirmationHeaderActivity;
import com.product.sfa.inventory.loadin.loadindetails.LoadInChangesConfirmFragment;
import com.product.sfa.inventory.loadin.loadindetails.LoadInChangesConfirmNewFragment;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsActivity;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsNewActivity;
import com.product.sfa.inventory.loadout.LoadOutActivity;
import com.product.sfa.lmd.Inventory.loadin.LoadInHeaderActivity;
import com.product.sfa.lmd.Inventory.loadin.lmdHeaderNew.LoadInHeaderNewActivity;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.detailNew.LoadInChangesConfirmLmdNewFragment;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.ArrayList;


public class EmployeeCodeLmdNewFragment extends DialogFragmentChild implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {
    Button btnConfirm;
    View view;
    TextView tvEmployeeCode, tvPassword,btnCancel;
    EditText etPassword;
    Spinner employeeSpinner;
    LinearLayout llCancel;
    SpinnerAdapter spinnerAdapterEmployee;
    ArrayList<SpinnerDataModel> employeeCodeList;
    Context mContext;
    ProgressBar progressBar;
    String pageType;
    private FragmentActivity myContext;
    private LogFile logFile;
    ImageView iv_pass_show;
    Boolean isPasswordShown = false;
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

    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try{
            view = inflater.inflate(R.layout.fragment_employee_code_lmd_new, container, false);
            //  new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_emp_code_parent_layout));

            Bundle bundle = getArguments();
            pageType = bundle.getString("pageType");

            btnCancel = view.findViewById(R.id.btn_back);
            btnConfirm = view.findViewById(R.id.btn_confirm_employee);
            tvEmployeeCode = view.findViewById(R.id.tv_employee_code);
            etPassword = view.findViewById(R.id.et_password_employee);
            employeeCodeList = new ArrayList<>();
            employeeSpinner = view.findViewById(R.id.sp_employee_Code);
            iv_pass_show = view.findViewById(R.id.iv_pass_show_emp);
            llCancel = view.findViewById(R.id.ll_cancel);

            progressBar = new ProgressBar(getActivity());
            String lI = (String) getText(R.string.load_in);
            languageManager = new LanguageManager(mContext);
            if (logFile == null)
                logFile = new LogFile(mContext);
            if (pageType.equals("LI")){
                tvEmployeeCode.setText(getString(R.string.Emp_code_loadin) );
            }
            else if (pageType.equals("LO")){
                tvEmployeeCode.setText(getString(R.string.Emp_code_loadout) );
            }
            else if (pageType.equals("L_TRANSFER")){
                tvEmployeeCode.setText(getString(R.string.Emp_code_l_transfer) );
            }else if (pageType.equals("IVR")){
                tvEmployeeCode.setText(getString(R.string.Emp_code_Reconfirmation) );
            }else if (pageType.equals("CP")){
                tvEmployeeCode.setText(getString(R.string.Employee_Code_Coupon_Collection) );
            }
            llCancel.setOnClickListener(v -> dismiss());
            iv_pass_show.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(isPasswordShown){
                        isPasswordShown = false;
                        iv_pass_show.setImageDrawable(getResources().getDrawable(R.drawable.hide));
                        etPassword.setTransformationMethod(new PasswordTransformationMethod());
                    }else{
                        isPasswordShown = true;
                        iv_pass_show.setImageDrawable(getResources().getDrawable(R.drawable.unhide));
                        etPassword.setTransformationMethod(new SingleLineTransformationMethod());
                    }
                    etPassword.setSelection(etPassword.getText().length());
                }
            });
            btnConfirm.setOnClickListener(view -> {
                if (employeeCodeList.size() > 0) {
                    if (!isPasswordEmpty()) {
                        CheckNetworkStatus status = new CheckNetworkStatus(getContext());
                        if (status.isConnected() != null) {
                            progressBar.setCancelable(false);
                            progressBar.show();
                            verifyEmpCodePassPhp();

                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.VerifyUserTag, null);
                            progressBar.dismiss();
                        }
                    } else {
                        etPassword.setError(getResources().getString(R.string.Enter_Password));
                    }
                }
                else {
                    showAlertDialog(getString(R.string.alert), getString(R.string.employee_code_is_not_selected),
                            getString(R.string.ok), "", "noInternet", null);
                }
            });
            btnCancel.setOnClickListener(view -> dismiss());
//        fontSizeAssign(screenTextSize);
            setSpinnerEmployee();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

        return view;
    }

//    private void fontSizeAssign(float i) {
//        btnCancel.setTextSize(i + 1);
//        tvEmployeeCode.setTextSize(i + 1);
//        tvPassword.setTextSize(i + 1);
//        etPassword.setTextSize(i + 1);
//        btnConfirm.setTextSize(i + 1);
//    }

    private void setSpinnerEmployee() {
        try{

            CheckNetworkStatus status = new CheckNetworkStatus(getContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                sectionHeadEmpListCallPhp();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.UserListTag, null);
                progressBar.dismiss();
            }

            spinnerAdapterEmployee = new SpinnerAdapter(getContext(), employeeCodeList);
            employeeSpinner.setAdapter(spinnerAdapterEmployee);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private String getSelectedEmpId() {
        Integer pos = employeeSpinner.getSelectedItemPosition();
        return employeeCodeList.get(pos).getId();
    }

    private boolean isEmpSelected() {
        Integer pos = employeeSpinner.getSelectedItemPosition();
        return (pos > -1);
    }

    private String getPassword() {
        return etPassword.getText().toString();
    }

    private boolean isPasswordEmpty() {
        return etPassword.getText().toString().length() == 0;
    }
//    private String CheckEnteredData(){
//        if (!isEmpSelected()){
//            return "Please select a Employee";
//        }else if (!isPasswordEmpty()){
//            etPassword.setError("Password must not be empty");
//            return  "Please enter password";
//        }else{
//            return Variables.ALL_OK;
//        }
//    }

    private void sectionHeadEmpListCallPhp() {
        try{
            if(logFile != null){
                logFile.generateHeadLineLog(Constants.UserListTag);
                logFile.generateKeyValueLog("RouteID", LoginSharedPref.getRouteId() );
                logFile.generateKeyValueLog("pageType",pageType );
            }
            Loggable.d("page" + pageType);
            Loggable.d("rot" + LoginSharedPref.getRouteId());
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URL + Constants.UserListPHP)
                    .setKeys(Constants.UserListRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), pageType, getString(R.string.datakey)})
                    .setTag(Constants.UserListTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void handleResponseUserConfirm(String response) {
        try{
            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.UserListJson, Constants.JSON_ARRAY_RESULT);
            if (res.length > 0) {
                employeeCodeList.clear();
//            String empID = res[0][0];
//            String empCode = res[0][1];
//            String empName = res[0][2];
                for (int i = 0; i < res.length; i++) {
                    SpinnerDataModel model = new SpinnerDataModel();
                    model.setName(res[i][1]);
                    model.setId(res[i][0]);
                    employeeCodeList.add(model);
                }
                spinnerAdapterEmployee.notifyDataSetChanged();
            }else{
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.UserListTag);
                    logFile.generateKeyValueLog("Response", response);

                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void verifyEmpCodePassPhp() {
        try{

            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URL + Constants.VerifyUserPHP)
                    .setKeys(Constants.VerifyUserRequestKeys)
                    .setValues(new String[]{getSelectedEmpId(), pageType, LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(), getPassword(), getString(R.string.datakey),LoginSharedPref.getUsrId(),LoginSharedPref.getRotCompanyCode()})
                    .setTag(Constants.VerifyUserTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    private void handleResponseUserVerify(String response) {
        try{
            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.VerifyUserJson, Constants.JSON_ARRAY_RESULT);
            if (res.length > 0) {
                if (res[0][1].contains("Success")) {
//                masterDataDownloadCheck();

                    if (pageType.equals(Variables.LOAD_IN)) {
//                        Intent intent = new Intent(mContext.getApplicationContext(), LoadInHeaderActivity.class);
                        Intent intent = new Intent(mContext.getApplicationContext(), LoadInHeaderNewActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        intent.putExtra("empID", getSelectedEmpId());
                        intent.putExtra("intentFlag", "after");
                        intent.putExtra("EXIT", true);
                        startActivity(intent);
                        dismiss();
                    } else if (pageType.equals(Variables.LOAD_IN_DISCREPANCY)) {
//                    customToastCall("LoadIn has been done successfully", false, 2);
                        if(LoginSharedPref.getEnableLoadinSign().equals("Y") && pageType.equals(Variables.LOAD_IN_DISCREPANCY) )
                        {
                            LoadInChangesConfirmLmdNewFragment confirmDialog = new LoadInChangesConfirmLmdNewFragment();
                            confirmDialog.show(getParentFragmentManager(), "StartDayFailAlert");
                            //confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                            dismiss();
                        }
                        else {
                            if ( !progressBar.isShowing()) {
                                progressBar.setCancelable(false);
                                progressBar.show();
                            }

                            ((LoadInDetailsNewActivity) mContext).insertLoadInCall("",null);
                            // getActivity().finish();
                            dismiss();
                        }

                    } else if (pageType.equals(Variables.COUPON)) {
//                    if(LoginSharedPref.getEnableLoadinSign().equals("Y") && pageType.equals(Variables.LOAD_IN_DISCREPANCY) )
//                    {
//                        LoadInChangesConfirmFragment confirmDialog = new LoadInChangesConfirmFragment();
//                        confirmDialog.show(getParentFragmentManager(), "StartDayFailAlert");
//                        //confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
//                        dismiss();
//                    }
//                    else {
                        if ( !progressBar.isShowing()) {
                            progressBar.setCancelable(false);
                            progressBar.show();
                        }

                        ((CouponCollectionDetailActivity) mContext).insertCouponCall();
                        // getActivity().finish();
                        dismiss();
//                    }

                    }
                    else if (pageType.equals(Variables.LOAD_OUT)){
                        Intent intent = new Intent(mContext.getApplicationContext(), LmdLoadOutNewActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        intent.putExtra("empID", getSelectedEmpId());
                        intent.putExtra("isPage", "inventoryLoadOut");
                        intent.putExtra("intentFlag", "after");
                        intent.putExtra("loadOutType", "P");
                        intent.putExtra("driverID", "");
                        intent.putExtra("EXIT", true);
                        startActivity(intent);
                        dismiss();

                    }
                    else if (pageType.equals(Variables.LOAD_TRANSFER)){
                        Intent intent = new Intent(mContext.getApplicationContext(), LoadOutActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        intent.putExtra("empID", getSelectedEmpId());
                        intent.putExtra("isPage", "inventoryLoadTransfer");
                        intent.putExtra("EXIT", true);
                        startActivity(intent);
                        dismiss();
                    }
                    else if (pageType.equals(Variables.INVENTORY_RECONFIRMATION)){
                        Intent intent = new Intent(mContext.getApplicationContext(), InventoryReconfirmationHeaderActivity.class);
                        startActivity(intent);
                        dismiss();
                    }
                } else {
                    if(languageManager.getLang().equals("en"))
                        showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                    else
                        showAlertDialog(res[0][3], res[0][4], getResources().getString(R.string.ok), "", "", null);

                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void masterDataDownloadCheck() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(mContext)
                        .setUrl(URL + Constants.masterDataNotificationPHP)
                        .setKeys(Constants.masterDataNotificationRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), getString(R.string.datakey)})
                        .setTag(Constants.masterDataNotificationTag)
                        .setListener(this)
                        .start();

            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.UserListTag, null);
                progressBar.dismiss();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try{
            switch (String.valueOf(tag)) {
                case Constants.UserListTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }

                        showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                                getResources().getString(R.string.Try_Again), getResources().getString(R.string.Discard), Constants.UserListTag, null);
                    } else {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        handleResponseUserConfirm(response);
                    }
                }
                break;
                case Constants.VerifyUserTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }

                        showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                                getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.VerifyUserTag, null);

                    } else {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        handleResponseUserVerify(response);
                    }
                }
                break;
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.UserListTag:

                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "userListNoInternet", null);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                break;
            case Constants.VerifyUserTag:
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "verifyUserNoInternet", null);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                break;
        }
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

    private void customToastCall(String msg, Boolean isError, int time) {
        new CustomToast.Builder()
                .with(getActivity())
                .isError(isError)
                .setDescription(msg)
                .setGravity(Gravity.CENTER)
                .setDuration(time)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try{
            if (String.valueOf(tag).equals(Constants.UserListTag)) {
                sectionHeadEmpListCallPhp();
            } else if (String.valueOf(tag).equals(Constants.VerifyUserTag)) {
                verifyEmpCodePassPhp();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

}