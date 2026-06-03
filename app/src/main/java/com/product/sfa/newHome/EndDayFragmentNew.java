package com.product.sfa.newHome;

import android.Manifest;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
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
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.OnStartDayCompletionListener;
import com.product.sfa.startdayenddayprocess.StartDayActivity;
import com.product.sfa.startdayenddayprocess.StartDayArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsRouteSeqJson;
import static com.product.sfa.utils.volley.Constants.InsRouteSeqPHP;
import static com.product.sfa.utils.volley.Constants.InsRouteSeqRequestKeys;
import static com.product.sfa.utils.volley.Constants.InsRouteSeqTag;
import static com.product.sfa.utils.volley.Constants.JSON_ARRAY_RESULT;
import static com.product.sfa.utils.volley.Constants.JSON_NO_DATA;
import static com.product.sfa.utils.volley.Constants.RoutineCheckPHP;
import static com.product.sfa.utils.volley.Constants.RoutineCheckRequestKeys;
import static com.product.sfa.utils.volley.Constants.RoutineCheckTag;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogPHP;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogRequestKeys;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogTag;
import static com.product.sfa.utils.volley.Constants.endDayJson;
import static com.product.sfa.utils.volley.Constants.endDayPHP;
import static com.product.sfa.utils.volley.Constants.endDayRequestKeys;
import static com.product.sfa.utils.volley.Constants.endDayTag;


public class EndDayFragmentNew extends DialogFragment implements  CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    Context mContext;
    View view;
    TextView tvcancel,tvgps,tv_current_location;
    Button btnproceed,btn_back;
    EditText etodoreading,etpasswd;
    LanguageManager languageManager;
    ImageView iv_pass_show;
    RelativeLayout rlOdo;
    RecyclerView.LayoutManager layoutManager;
    private RoutineCheckupAdapter startDayAdapter;
    ProgressBar progressBar;
    private ArrayList<StartDayArrayList> checkList = new ArrayList<>();
    private LogFile logFile;
    String geoCodeNew="";
    String[] name = {"Change arrangement", "Improve service","Extend timing","Introduce new brands", "Introduce useful offers"};
    String[] id = {"1", "2","3","4", "5"};
    String geoCode;
    Boolean isPasswordShown = false;
    private static final int REQUEST_CODE =121;
    private FusedLocationProviderClient fusedLocationClient;
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Bundle bundle = getArguments();
        if (bundle != null) {


        }
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {


        view = inflater.inflate(R.layout.fragment_end_day_new, container, false);
        try{
        getDialog().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE | WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        Bundle bundle = getArguments();
        geoCode = bundle.getString("geoCode",geoCode);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(mContext);
        RouteTableAdapter.init(mContext);
        InvoiceHeaderTableAdapter.init(mContext);
        getLocation();
        if (logFile == null)
            logFile = new LogFile(mContext);



        cast(view);
        new DismissKeyboard(getActivity(), view.findViewById(R.id.rl_item_parent_endday_fragment));

        action();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");

        }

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


    @Override
    public void onStart() {
        try{
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && dialog.getWindow() != null) {
            // transparent background (so only CardView is visible)
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

            // set dialog width to 85% of screen width
            int width = (int) (requireContext().getResources().getDisplayMetrics().widthPixels * 0.95);
            dialog.getWindow().setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");

        }
    }

    private void loaddata() {

        progressBar.show();
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URL + RoutineCheckPHP)
                    .setListener(this)
                    .setKeys(RoutineCheckRequestKeys)
                    .setValues(new String[]{getString(R.string.datakey)})
                    .setTag(RoutineCheckTag)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(mContext.getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }

    }



    private void action() {
        try{
        if(LoginSharedPref.getRouteEnableOdoMeter().equals("Y")){
            rlOdo.setVisibility(View.VISIBLE);
        }
        else {
            rlOdo.setVisibility(View.GONE);
        }

        tvcancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dismiss();
            }
        });



        btnproceed.setOnClickListener(v -> {
            if (etpasswd.getText().toString().isEmpty()) {
//                etpasswd.setError(getResources().getString(R.string.Please_enter_password));
                etpasswd.setHint("Password is required");
                etpasswd.setHintTextColor(Color.RED);
                iv_pass_show.setVisibility(View.GONE);
            }
            else if(etodoreading.getText().toString().isEmpty() && LoginSharedPref.getRouteEnableOdoMeter().equals("Y")){
                Log.d("odometer",LoginSharedPref.getRouteEnableOdoMeter());
                {
//                    etodoreading.setError(getResources().getString(R.string.Odo_meter_reading_must_not_be_empty));
                    etodoreading.setHint(getResources().getString(R.string.odo_reading));
                    etodoreading.setHintTextColor(Color.RED);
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
                    ex.printStackTrace();
                    Toast.makeText(mContext, ex.getMessage(), Toast.LENGTH_SHORT).show();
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
        btn_back.setOnClickListener(v -> {
            if(LoginSharedPref.getRouteType().equals("OR"))
                StartEndDayProcessSharedPref.setIsSettlementDone(false);

            dismiss();
        });
        iv_pass_show.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(isPasswordShown){
                    isPasswordShown = false;
                    iv_pass_show.setImageDrawable(getResources().getDrawable(R.drawable.hide));
                    etpasswd.setTransformationMethod(new PasswordTransformationMethod());
                }else{
                    isPasswordShown = true;
                    iv_pass_show.setImageDrawable(getResources().getDrawable(R.drawable.unhide));
                    etpasswd.setTransformationMethod(new SingleLineTransformationMethod());
                }
                etpasswd.setSelection(etpasswd.getText().length());
            }
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");

        }
    }
    private void customAlert(String desc) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(getString(R.string.alert))
                .setDescription(desc)
                .setPositiveButtonText(getString(R.string.ok))
                .isCancelable(true)
                .setListener(EndDayFragmentNew.this)
                .setTag("Mandatory")
                .show();
    }

    private String getStartDayJson() {
        JSONArray jsonArray = new JSONArray();
        JSONObject obj;
        for(int i = 0; i < checkList.size(); i++){
            if(checkList.get(i).getSelect()){
                obj = new JSONObject();
                try {
                    obj.put("rtcID",checkList.get(i).getRtc_id());
                }catch (Exception e){
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }
        return String.valueOf(jsonArray);

    }

    private void cast(View view) {


        btnproceed = view.findViewById(R.id.btn_confirm);
        tvcancel = view.findViewById(R.id.tv_cancel);
        etodoreading = view.findViewById(R.id.et_odo_reading);
        etpasswd = view.findViewById(R.id.et_start_day_password);
        btn_back = view.findViewById(R.id.btn_cancel);
        tvgps = view.findViewById(R.id.tv_gps_last_synced);
        tv_current_location = view.findViewById(R.id.tv_current_location);
        iv_pass_show =view.findViewById(R.id.iv_pass_show_start_day);
        rlOdo = view.findViewById(R.id.rl_odo);
        progressBar= new ProgressBar(mContext);
        languageManager= new LanguageManager(mContext);

    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;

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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void RouteSeqCall() {

         try{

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
         } catch (Exception ex) {
             ex.printStackTrace();
             StackTraceElement element = ex.getStackTrace()[0];
             String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
             String fullMessage = String.valueOf(ex) + "\n" + location;
             showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");

         }
    }
    private void EndDayPhpCall() {
        try{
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");

        }
    }

    private String getPassword(){
        return etpasswd.getText().toString();
    }
    private String getOdoMeterReading() {
        String reading = etodoreading.getText().toString();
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
    private void logFileUpload() {
        try{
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");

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
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
       try{
        if(tag == RoutineCheckTag){
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.RoutineCheckPHP);
                    logFile.generateKeyValueLog("Response", response);
                }
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.RoutineCheckJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                  checkList.clear();
                  for (int i = 0; i < res.length; i++) {
                        StartDayArrayList model = new StartDayArrayList();
                        model.setRtc_id(res[i][0]);
                        if(languageManager.getLang().equals("en")) {
                            model.setRoutineCheckList(res[i][1]);
                        }else if(languageManager.getLang().equals("ar")){
                            model.setRoutineCheckList(res[i][2]);
                        }
                        model.setSelect(false);
                        checkList.add(model);
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    startDayAdapter.notifyDataSetChanged();
//                    startDayAdapter.notifyDataSetChanged();
                } else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.RoutineCheckPHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                }
            }
        }
        else  if (String.valueOf(tag).equals(InsRouteSeqTag)) {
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
       } catch (Exception ex) {
           ex.printStackTrace();
           StackTraceElement element = ex.getStackTrace()[0];
           String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
           String fullMessage = String.valueOf(ex) + "\n" + location;
           showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");

       }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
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




}