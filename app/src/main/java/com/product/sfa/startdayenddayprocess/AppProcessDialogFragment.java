package com.product.sfa.startdayenddayprocess;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Environment;
import android.text.method.PasswordTransformationMethod;
import android.text.method.SingleLineTransformationMethod;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.datetime.DateTimeModel.DD_MMM_YYYY_1;
import static com.product.sfa.utils.datetime.DateTimeModel.HH_MM_A_24;
import static com.product.sfa.utils.volley.Constants.AppProcessCompleteSettlementJson;
import static com.product.sfa.utils.volley.Constants.AppProcessCompleteSettlementPHP;
import static com.product.sfa.utils.volley.Constants.AppProcessCompleteSettlementRequestKeys;
import static com.product.sfa.utils.volley.Constants.AppProcessCompleteSettlementTag;
import static com.product.sfa.utils.volley.Constants.JSON_ARRAY_RESULT;
import static com.product.sfa.utils.volley.Constants.JSON_NO_DATA;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogPHP;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogRequestKeys;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogTag;
import static com.product.sfa.utils.volley.Constants.endDayJson;
import static com.product.sfa.utils.volley.Constants.endDayPHP;
import static com.product.sfa.utils.volley.Constants.endDayRequestKeys;
import static com.product.sfa.utils.volley.Constants.endDayTag;

public class AppProcessDialogFragment extends DialogFragmentChild implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    private Button btnCancel, btnEnd;
    private EditText etPassword,etOdoMeterReading;
    TextView tv_routeName, tv_routeDate, tv_routeTime, tvUserName;
    View view;
    LanguageManager languageManager;
    RelativeLayout rlOdo,rlPwd;
    AppProcessComplete listener;
    Context mContext;
    ProgressBar progressBar;
    private LogFile logFile;
    ImageView iv_pass_show;
    String geoCode;
    Boolean isPasswordShown = false;

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (AppProcessComplete) mContext;
        languageManager = new LanguageManager(mContext);

    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {

                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.fragment_app_process, container, false);
        getDialog().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE | WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        Bundle bundle = getArguments();
        geoCode = bundle.getString("geoCode",geoCode);
        if (logFile == null)
            logFile = new LogFile(mContext);
        tvUserName = view.findViewById(R.id.tv_end_day_user_text);
        tv_routeName = view.findViewById(R.id.tv_end_day_route_name_text);
        tv_routeDate = view.findViewById(R.id.tv_end_day_date_text);
        tv_routeTime = view.findViewById(R.id.tv_end_day_time_text);
        etPassword = view.findViewById(R.id.et_end_day_password);
        btnCancel = view.findViewById(R.id.btn_cancel_end_day);
        btnEnd = view.findViewById(R.id.btn_end_your_day);
        iv_pass_show = view.findViewById(R.id.iv_pass_show_end_day);
        etOdoMeterReading = view.findViewById(R.id.et_odo_meter_reading_end_day);
        rlOdo = view.findViewById(R.id.rl_odo_meter);
        rlPwd = view.findViewById(R.id.rl_password);
        progressBar = new ProgressBar(mContext);

        new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_end_day_parent));
        EndDayFunction();
        return view;

    }

    private void EndDayFunction() {
        if(languageManager.getLang().equals("en")) {
            tvUserName.setText(LoginSharedPref.getUserName());
            tv_routeName.setText(LoginSharedPref.getRouteCode());
        }
        else {
            tvUserName.setText(LoginSharedPref.getUsrArabicName());
            tv_routeName.setText(LoginSharedPref.getRotArabicName());
        }

        if(LoginSharedPref.getRouteEnableOdoMeter().equals("Y")){
            rlOdo.setVisibility(View.VISIBLE);
        }
        else {
            rlOdo.setVisibility(View.GONE);
        }

        tv_routeDate.setText(DateTimeUtils.getCurrentDateTimeFromFormat(DD_MMM_YYYY_1));
        tv_routeTime.setText(DateTimeUtils.getCurrentDateTimeFromFormat(HH_MM_A_24));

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

        btnEnd.setOnClickListener(v -> {
            if (etPassword.getText().toString().isEmpty()) {
                etPassword.setError(getResources().getString(R.string.Please_enter_password));
            }

            else {
                CheckNetworkStatus status = new CheckNetworkStatus(mContext);
                if (status.isConnected() != null) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                   // if(!StartEndDayProcessSharedPref.getIsEndDayCalled()){
                        // logFileUpload();
                    AppProcessCompleteSettlement(etPassword.getText().toString().trim());

//                    }else{
//                        //  logFileUpload();
//                    }

                } else {
                    Toast.makeText(getContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                }
            }

        });
        btnCancel.setOnClickListener(v -> {

            dismiss();
        });
    }


    private void AppProcessCompleteSettlement(String pass) {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            // if (!pbMasterDownload.isShowing()) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
                progressBar.setTitle(getResources().getString(R.string.Please_wait));
                progressBar.setDescription(getResources().getString(R.string.Updating_App_Process_Completed));
            }

            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URL + AppProcessCompleteSettlementPHP)
                    .setKeys(AppProcessCompleteSettlementRequestKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId(),
                            StartEndDayProcessSharedPref.getUdpId(), "Y",pass, getString(R.string.datakey)})
                    .setListener(this)
                    .setTag(AppProcessCompleteSettlementTag)
                    .setLogfile(true)

                    .start();

        } else {
            //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
            //        getResources().getString(R.string.ok), "", "");

            Toast.makeText(mContext, getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }
    private void EndDayPhpCall() {
        String userID = LoginSharedPref.getUsrId();
        String upiId = StartEndDayProcessSharedPref.getUdpId();
        String datakey = getString(R.string.datakey);
        Log.d("upid",upiId);

        new CustomVolleyRequest.Builder()
                .with(mContext)
                .setUrl(URL + endDayPHP)
                .setKeys(endDayRequestKeys)
                .setValues(new String[]{userID,upiId,getPassword(),geoCode,getOdoMeterReading(),datakey})
                .setListener(this)
                .setTag(endDayTag)
                .setLogfile(true)
                .start();
    }

    private String getPassword(){
        return etPassword.getText().toString();
    }
    private String getOdoMeterReading() {
        String reading = etOdoMeterReading.getText().toString();
        if(LoginSharedPref.getRouteEnableOdoMeter().equals("Y")){
            return reading;
        }else {
            reading = "";
            return reading;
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

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
//
        if (String.valueOf(tag).equals(endDayTag)) {
            progressBar.dismiss();
            if (response.contains(JSON_NO_DATA)) {

                showAlertDialog(getResources().getString(R.string.alert), response,
                        getResources().getString(R.string.ok), "", "");
                dismiss();
            } else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, endDayJson,
                            JSON_ARRAY_RESULT);
                    if (res[0][1].equals("0")) {

                        showAlertDialog(res[0][0], res[0][2],
                                getResources().getString(R.string.ok), "", "");
                        dismiss();
                    } else {
                        if (res[0][0].contains("Success")) {
                            writeLogFile(res[0][0]);
                            StartEndDayProcessSharedPref.setIsEndDay(true);
                            StartEndDayProcessSharedPref.setIsEndDayCalled(true);


                            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                            String endDayTime = format.format(new Date());
                            StartEndDayProcessSharedPref.setEndTime(endDayTime);

                            //  logFileUpload();
                            showAlertDialog(res[0][0], res[0][2],
                                    getResources().getString(R.string.ok), "", "endDay");
                            ((OnStartDayCompletionListener) mContext).onEndDayComplete();
                            dismiss();
//                      try {
//                          ((OnStartDayCompletionListener) mContext).onEndDayComplete();
//                          dismiss();
//                      } catch (ClassCastException ee) {
//                          Loggable.e("ClassCastException error : " + ee);
//                       }
                        } else if (res[0][0].contains("Already")) {
                            writeLogFile(res[0][0]);
                            StartEndDayProcessSharedPref.setIsEndDay(true);
                            StartEndDayProcessSharedPref.setIsEndDayCalled(true);

                            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                            String endDayTime = format.format(new Date());
                            StartEndDayProcessSharedPref.setEndTime(endDayTime);

//                        logFileUpload();
                            showAlertDialog(res[0][0], res[0][2],
                                    getResources().getString(R.string.ok), "", "err");
                            ((OnStartDayCompletionListener) mContext).onEndDayComplete();
                            dismiss();
//                        try {
//                           ((OnStartDayCompletionListener) mContext).onEndDayComplete();
//                           dismiss();
//                       } catch (ClassCastException ee) {
//                           Loggable.e("ClassCastException error : " + ee);
//                        }
                        } else {

                            showAlertDialog(res[0][0], res[0][2],
                                    getResources().getString(R.string.ok), "", "err");
                            dismiss();

                        }
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.endDayPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }
        } else if (String.valueOf(tag).equals(UploadDbAndLogTag)) {

            if (response.contains(JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                showAlertDialog(getResources().getString(R.string.alert), response,
                        getResources().getString(R.string.ok), "", "");
                dismiss();
            } else {
                EndDayPhpCall();
                try {

                    // ((OnStartDayCompletionListener) mContext).onEndDayComplete();
                    //  dismiss();
                } catch (ClassCastException ee) {
                    Loggable.e("ClassCastException error : " + ee);
                }
            }
        }
        if (tag == AppProcessCompleteSettlementTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
//
                listener.Status("N");
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            } else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, AppProcessCompleteSettlementJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res[0][1].contains("Success")) {

                        StartEndDayProcessSharedPref.setAppProcessComplete(true);
                        listener.Status("Y");
                        dismiss();
                    } else {
                        StartEndDayProcessSharedPref.setAppProcessComplete(false);

                        Toast.makeText(mContext, getResources().getString(R.string.Incorrect_Password), Toast.LENGTH_SHORT).show();
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.AppProcessCompleteSettlementPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }

            }


        }
    }
    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
//
//        if (String.valueOf(tag).equals(endDayTag)) {
//            progressBar.dismiss();
//            if(logFile != null){
//                logFile.generateHeadLineLog(endDayPHP);
//                logFile.generateKeyValueLog("Response",errorMessage);
//            }
//            showAlertDialog("Alert", "End Day Failed",
//                    "Ok", "", "");
//        }else if (String.valueOf(tag).equals(UploadDbAndLogTag)){
//            progressBar.dismiss();
//            if(logFile != null){
//                logFile.generateHeadLineLog(UploadDbAndLogPHP);
//                logFile.generateKeyValueLog("Response",errorMessage);
//            }
//            showAlertDialog("Alert", "End Day Failed",
//                    "Ok", "", "");
//        }
        if (String.valueOf(tag).equals(endDayTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.endDayPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok), "", "");
        }else if (String.valueOf(tag).equals(UploadDbAndLogTag)){
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.UploadDbAndLogPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok), "", "");
        }
    }

    //    public void writeLogFile(String status){
//        if(logFile != null) {
//            logFile.generateHeadLineLog("End Day");
//            logFile.generateKeyValueLog("UserID", LoginSharedPref.getUsrId());
//            logFile.generateKeyValueLog("RouteID", LoginSharedPref.getRouteId());
//            logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
//            logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
//            logFile.generateKeyValueLog("End day status", status);
//        }
//    }
//
//    private  void logFileUpload(){
//        Date c = Calendar.getInstance().getTime();
//        SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);
//        String formattedDate = df.format(c);
//        File logFile = new File(Environment.getExternalStorageDirectory().getPath()+
//                "/Sfa/LogFile/" + formattedDate + ".txt" );
//        File DbFile = mContext.getDatabasePath("SFADB.DB");
//
//
//        if (logFile.exists() && logFile.length() > 0 && DbFile.exists() && DbFile.length() > 0) {
//            new CustomVolleyRequest.Builder()
//                    .with(mContext)
//                    .setUrl(URL + UploadDbAndLogPHP)
//                    .setKeys(UploadDbAndLogRequestKeys)
//                    .setValues(new String[]{getBase64FromPath(logFile),getBase64FromPath(DbFile),StartEndDayProcessSharedPref.getUdpId(),
//                            getString(R.string.datakey)})
//                    .setListener(this)
//                    .setTag(UploadDbAndLogTag)
//                    .start();
//
//        }
//
//    }
//
//    public static String getBase64FromPath(File file) {
//        String base64 = "";
//        try {
////            File file = new File(path);
//            byte[] buffer = new byte[(int) file.length() + 100];
//            @SuppressWarnings("resource")
//            int length = new FileInputStream(file).read(buffer);
//            base64 = Base64.encodeToString(buffer, 0, length,
//                    Base64.DEFAULT);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//        return base64;
//    }
    public void writeLogFile(String status){
        if(logFile != null) {
            logFile.generateHeadLineLog("End Day");
            logFile.generateKeyValueLog("UserID", LoginSharedPref.getUsrId());
            logFile.generateKeyValueLog("RouteID", LoginSharedPref.getRouteId());
            logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
            logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
            logFile.generateKeyValueLog("End day status", status);
        }
    }

    //    private  void logFileUpload(){
//        Date c = Calendar.getInstance().getTime();
//        SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);
//        String formattedDate = df.format(c);
////        File logFile = new File(Environment.getExternalStorageDirectory().getPath()+
////                "/DigitsDL/LogFile/" + formattedDate + ".txt" );
////        File DbFile = mContext.getDatabasePath("SFADB.DB");
//        File logFile = new File(mContext.getExternalFilesDir(null) + "/SFA/LogFile/" + formattedDate + ".txt");
//        File DbFile = mContext.getDatabasePath("SFADB.DB");
//
//
//        if (logFile.exists() && logFile.length() > 0 && DbFile.exists() && DbFile.length() > 0) {
//            new CustomVolleyRequest.Builder()
//                    .with(mContext)
//                    .setUrl(URL + UploadDbAndLogPHP)
//                    .setKeys(UploadDbAndLogRequestKeys)
//                    .setValues(new String[]{getBase64FromPath(logFile),getBase64FromPath(DbFile),
//                            StartEndDayProcessSharedPref.getUdpId(), getString(R.string.datakey)})
//                    .setListener(this)
//                    .setTag(UploadDbAndLogTag)
//                    .start();
//
//        }
//
//    }
//
//    public static String getBase64FromPath(File file) {
//        String base64 = "";
//        try {
////            File file = new File(path);
//            byte[] buffer = new byte[(int) file.length() + 100];
//            @SuppressWarnings("resource")
//            int length = new FileInputStream(file).read(buffer);
//            base64 = Base64.encodeToString(buffer, 0, length,
//                    Base64.DEFAULT);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//        return base64;
//    }
    private void logFileUpload() {
        Date c = Calendar.getInstance().getTime();
        SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);
        String formattedDate = df.format(c);
        File logFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/LogFile/" + formattedDate + ".txt");
        File DbFile = mContext.getDatabasePath("SFAAPPDB.DB");
//        if (logFile.exists() && logFile.length() > 0 && DbFile.exists() && DbFile.length() > 0) {
        if (logFile.exists() && logFile.length() > 0 && DbFile.exists() && DbFile.length() > 0) {
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URL + UploadDbAndLogPHP)
                    .setKeys(UploadDbAndLogRequestKeys)
                    .setValues(new String[]{getBase64FromPath(logFile), getBase64FromPath(DbFile),
                            StartEndDayProcessSharedPref.getUdpId(), getString(R.string.datakey)})
                    .setListener(this)
                    .setTag(UploadDbAndLogTag)
                    .setLogfile(true)
                    .setExcludePrinting("logfile,database")
                    .start();

        }
    }

    public static String getBase64FromPath(File file) {
        String base64 = "";
        try {
            byte[] buffer = new byte[(int) file.length() + 100];
            @SuppressWarnings("resource")
            int length = new FileInputStream(file).read(buffer);
            base64 = Base64.encodeToString(buffer, 0, length,
                    Base64.DEFAULT);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return base64;
    }

}
