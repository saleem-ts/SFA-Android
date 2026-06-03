package com.product.sfa.startdayenddayprocess;

import android.Manifest;
import android.app.Dialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.location.Location;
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

import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;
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
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;


import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.datetime.DateTimeModel.DD_MMM_YYYY_1;
import static com.product.sfa.utils.datetime.DateTimeModel.HH_MM_A_24;
import static com.product.sfa.utils.volley.Constants.InsRouteSeqJson;
import static com.product.sfa.utils.volley.Constants.InsRouteSeqPHP;
import static com.product.sfa.utils.volley.Constants.InsRouteSeqRequestKeys;
import static com.product.sfa.utils.volley.Constants.InsRouteSeqTag;
import static com.product.sfa.utils.volley.Constants.JSON_ARRAY_RESULT;
import static com.product.sfa.utils.volley.Constants.JSON_NO_DATA;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogPHP;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogRequestKeys;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogTag;
import static com.product.sfa.utils.volley.Constants.endDayJson;
import static com.product.sfa.utils.volley.Constants.endDayPHP;
import static com.product.sfa.utils.volley.Constants.endDayRequestKeys;
import static com.product.sfa.utils.volley.Constants.endDayTag;


public class EndDayDialogFragment extends DialogFragmentChild implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    private Button btnCancel, btnEnd;
    private EditText etPassword,etOdoMeterReading;
    TextView tv_routeName, tv_routeDate, tv_routeTime, tvUserName;
    View view;
    LanguageManager languageManager;
    RelativeLayout rlOdo,rlPwd;
    private Boolean mRequestingLocationUpdates;
    String currentGeocode = "", GeoCodeStart = "";
    String geoCodeNew="";
    Context mContext;
    ProgressBar progressBar;
    private LogFile logFile;
    ImageView iv_pass_show;
    String geoCode;
    Boolean isPasswordShown = false;
    private static final int REQUEST_CODE =121;
    private FusedLocationProviderClient fusedLocationClient;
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

                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.fragment_end_day_dialog, container, false);
        getDialog().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE | WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        Bundle bundle = getArguments();
        geoCode = bundle.getString("geoCode",geoCode);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(mContext);
        RouteTableAdapter.init(mContext);
        InvoiceHeaderTableAdapter.init(mContext);
        getLocation();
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

    private void getLocation() {
        if (ActivityCompat.checkSelfPermission(mContext, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(getActivity(), new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, REQUEST_CODE);
            return;
        }

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(getActivity(), new OnSuccessListener<Location>() {
                    @Override
                    public void onSuccess(Location location) {
                        if (location != null) {
                            double latitude = location.getLatitude();
                            double longitude = location.getLongitude();
                            Log.d("Location", "Latitude: " + latitude + ", Longitude: " + longitude);
                            geoCodeNew = "" + latitude + "," + longitude;
                            // Do something with the location
                        }
                    }
                });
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
            else if(etOdoMeterReading.getText().toString().isEmpty() && LoginSharedPref.getRouteEnableOdoMeter().equals("Y")){
                Log.d("odometer",LoginSharedPref.getRouteEnableOdoMeter());
                {
                    etOdoMeterReading.setError(getResources().getString(R.string.Odo_meter_reading_must_not_be_empty));
//                    showAlertDialog("Alert", "You must enter odo meter reading", "Ok", "", "back");
                }
            }
            else {
                try {
                    if (InvoiceHeaderTableAdapter.isdataexist().equals("1")) {
                        String lastseq = InvoiceHeaderTableAdapter.getlastsequencenumber();
                        String InvName = InvoiceHeaderTableAdapter.getlastInvoiceName();
                        if (!lastseq.equals("0")&& (InvName.contains("INV"))) {
                            RouteTableAdapter.UpdateInvSequencewithlatestdata(Integer.parseInt(lastseq));
                        }else if (!lastseq.equals("0")&& (InvName.contains("GCR"))) {
                            RouteTableAdapter.UpdateRetInvSequencewithlatestdata(Integer.parseInt(lastseq));
                        }else if (!lastseq.equals("0")&& (InvName.contains("BCR"))) {
                            RouteTableAdapter.UpdateRetInvSequencewithlatestdata(Integer.parseInt(lastseq));
                        }else if (!lastseq.equals("0")&& (InvName.contains("GBR"))) {
                            RouteTableAdapter.UpdateRetInvSequencewithlatestdata(Integer.parseInt(lastseq));
                        }

                    } else {
                    }
                }
                catch (Exception ex)
                {
                }
                CheckNetworkStatus status = new CheckNetworkStatus(mContext);
                if (status.isConnected() != null) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                    if(!StartEndDayProcessSharedPref.getIsEndDayCalled()){

//
                        int invSeq = RouteTableAdapter.getInvSeq1();
                        int returnSeq = RouteTableAdapter.getReturnSeq1();
                        int OrdSeq = RouteTableAdapter.getOrderSeq1();
                        int ArSeq = RouteTableAdapter.getArSeq1();
                        int AdavanceSeq = RouteTableAdapter.getAdvanceSeq1();

                        boolean shouldCallRouteSeq = !(invSeq == 0 && returnSeq == 0 && OrdSeq == 0 && ArSeq == 0 && AdavanceSeq == 0);
                        if (shouldCallRouteSeq && !RouteTableAdapter.isRouteTableEmpty()){
                            RouteSeqCall();
                        } else {
                            EndDayPhpCall();
                        }

                    }else{
                        if(LoginSharedPref.getRotEnddayLogfileUpload().equals("Y")) {
                            logFileUpload();
                        }
                    }

                } else {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    Toast.makeText(getContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                }
            }

        });
        btnCancel.setOnClickListener(v -> {
            if(LoginSharedPref.getRouteType().equals("OR"))
                 StartEndDayProcessSharedPref.setIsSettlementDone(false);

            dismiss();
        });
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
                .setValues(new String[]{userID,upiId,getPassword(),geoCodeNew,getOdoMeterReading(),datakey})
                .setListener(this)
                .setTag(endDayTag)
                .setLogfile(true)
                .start();
    }

    private void RouteSeqCall() {



        String[] routeData = RouteTableAdapter.getSingleRouteSequenceData();


        new CustomVolleyRequest.Builder()
                .with(mContext)
                .setUrl(URLNEW + InsRouteSeqPHP)
                .setKeys(InsRouteSeqRequestKeys)
                .setValues(new String[]{LoginSharedPref.getRouteId(),
                        routeData[0], // InvSeq
                        routeData[1], // OrdSeq
                        routeData[2], // ARSeq
                        routeData[3],  // RetSeq
                        routeData[4],  // AdvSeq
                        routeData[5],  // LoadTransferSeq
                        routeData[6],  // SurveySeq
                        routeData[7],  // PriceChangeSeq
                        LoginSharedPref.getRotCompanyCode()
                })
                .setListener(this)
                .setTag(InsRouteSeqTag)
                .setLogfile(true)
                .setFullResponsePrint(true)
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
        if (String.valueOf(tag).equals(InsRouteSeqTag)) {
            if (response.contains(JSON_NO_DATA)) {

                showAlertDialog(getResources().getString(R.string.alert), response,
                        getResources().getString(R.string.ok), "", "");
                dismiss();
//                EndDayPhpCall();
                if(LoginSharedPref.getRotEnddayLogfileUpload().equals("Y")) {
                    logFileUpload();
                }
            } else {
                String[][] res = CustomVolleyRequest.returnResponse(response, InsRouteSeqJson,
                        JSON_ARRAY_RESULT);
                if(res[0][0].equals("0")){

                    showAlertDialog("Alert", res[0][1],
                            getResources().getString(R.string.ok), "", "");
                    dismiss();
//                    EndDayPhpCall();
                    if(LoginSharedPref.getRotEnddayLogfileUpload().equals("Y")) {
                        logFileUpload();
                    }
                }else {
                    if (res[0][0].equals("1")) {
                        EndDayPhpCall();
                    }else {
                        showAlertDialog("Alert", res[0][1], getResources().getString(R.string.ok), "", "err");
                        dismiss();

                    }
                }
            }
        }
        else if (String.valueOf(tag).equals(endDayTag)) {
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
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
                            LoginSharedPref.setIsEndDay(true);



                        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                        String endDayTime = format.format(new Date());
                        StartEndDayProcessSharedPref.setEndTime(endDayTime);
                        if(LoginSharedPref.getRotEnddayLogfileUpload().equals("Y")) {
                              logFileUpload();
                        }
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
                            LoginSharedPref.setIsEndDay(true);

                        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                        String endDayTime = format.format(new Date());
                        StartEndDayProcessSharedPref.setEndTime(endDayTime);
                        if(LoginSharedPref.getRotEnddayLogfileUpload().equals("Y")) {

                            logFileUpload();
                        }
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
        }
        else if (String.valueOf(tag).equals(UploadDbAndLogTag)){

            if (response.contains(JSON_NO_DATA)) {
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                Toast.makeText(mContext, getResources().getString(R.string.Log_file_upload_failed), Toast.LENGTH_SHORT).show();
                showAlertDialog(getResources().getString(R.string.alert), response,
                        getResources().getString(R.string.ok), "", "");
                dismiss();
            }else{
                try{
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.UploadDbAndLogJson,
                        Constants.JSON_ARRAY_RESULT);
                if (response.contains("Success")) {
                    Toast.makeText(mContext, getResources().getString(R.string.Log_file_upload_success), Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(mContext, getResources().getString(R.string.Log_file_upload_failed), Toast.LENGTH_SHORT).show();
                }
                EndDayPhpCall();
//                    RouteSeqCall();
                    try {
                        // ((OnStartDayCompletionListener) mContext).onEndDayComplete();
                        //  dismiss();
                    } catch (ClassCastException ee) {
                        Loggable.e("ClassCastException error : " + ee);
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.UploadDbAndLogPHP);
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
        if (String.valueOf(tag).equals(InsRouteSeqTag)) {
            progressBar.dismiss();

            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok), "", "");
            if(LoginSharedPref.getRotEnddayLogfileUpload().equals("Y")) {
                logFileUpload();
            }
        } else if (String.valueOf(tag).equals(endDayTag)) {
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.endDayPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok), "", "");
        }else if (String.valueOf(tag).equals(UploadDbAndLogTag)){
            if (progressBar != null && progressBar.isShowing()) {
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


    private void logFileUpload() {
        Date c = Calendar.getInstance().getTime();
        SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);
        String formattedDate = df.format(c);
        File logFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/LogFile/" + LoginSharedPref.getRouteCode() + ".txt");   //formattedDate
        File DbFile = mContext.getDatabasePath("SFAAPPDB.DB");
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

        }else
        {
            Toast.makeText(mContext, getResources().getString(R.string.Log_file_upload_failed), Toast.LENGTH_SHORT).show();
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