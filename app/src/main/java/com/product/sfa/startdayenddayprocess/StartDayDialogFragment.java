package com.product.sfa.startdayenddayprocess;

import android.app.ActivityManager;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;

import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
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

import android.widget.TextView;
import android.widget.Toast;

import androidx.core.content.ContextCompat;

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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.datetime.DateTimeModel.DD_MMM_YYYY_1;
import static com.product.sfa.utils.datetime.DateTimeModel.HH_MM_A_1;
import static com.product.sfa.utils.volley.Constants.JSON_ARRAY_RESULT;
import static com.product.sfa.utils.volley.Constants.JSON_NO_DATA;
import static com.product.sfa.utils.volley.Constants.startDayJson;
import static com.product.sfa.utils.volley.Constants.startDayPHP;
import static com.product.sfa.utils.volley.Constants.startDayRequestKeys;
import static com.product.sfa.utils.volley.Constants.startDayTag;


public class StartDayDialogFragment extends DialogFragmentChild implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners{

    private Button btnStart, btnCancel;
    private EditText etPassword;
    TextView tv_routeName, tv_routeDate, tv_routeTime, tvUserName;
    View view;

    Context mContext;
    ProgressBar progressBar;
    ImageView iv_pass_show;
    private LogFile logFile;
    String versionNumber = "";
    Boolean isPasswordShown = false;
    LanguageManager languageManager;

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager=new LanguageManager(context);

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

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        getDialog().setCanceledOnTouchOutside(true);
    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.fragment_start_day_dialog, container, false);
        Bundle bundle = getArguments();
        if (logFile == null)
            logFile = new LogFile(mContext);
        versionNumber = bundle.getString("version");
        tvUserName = view.findViewById(R.id.tv_start_day_user_text);
        tv_routeName = view.findViewById(R.id.tv_start_day_route_name_text);
        tv_routeDate = view.findViewById(R.id.tv_start_day_date_text);
        tv_routeTime = view.findViewById(R.id.tv_start_day_time_text);
        etPassword = view.findViewById(R.id.et_start_day_password);
        btnStart = view.findViewById(R.id.btn_start_your_day);
        btnCancel = view.findViewById(R.id.btn_cancel_start_day);
        iv_pass_show = view.findViewById(R.id.iv_pass_show_start_day);
        progressBar = new ProgressBar(mContext);

        StartDayFunction();
        new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_start_day_parent));
        return view;

    }

    private void StartDayFunction() {

        tvUserName.setText(LoginSharedPref.getUserName());
        tv_routeName.setText(LoginSharedPref.getRouteCode());
        tv_routeDate.setText(DateTimeUtils.getCurrentDateTimeFromFormat(DD_MMM_YYYY_1));
        tv_routeTime.setText(DateTimeUtils.getCurrentDateTimeFromFormat(HH_MM_A_1));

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
        btnStart.setOnClickListener(v -> {
            if (etPassword.getText().toString().isEmpty()) {
                etPassword.setError(getResources().getString(R.string.Password_must_not_be_empty));
            } else {
                CheckNetworkStatus status = new CheckNetworkStatus(mContext);
                if (status.isConnected() != null) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                    StartDayPhpCall();
                } else {
                    Toast.makeText(getContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                }
            }
        });
        btnCancel.setOnClickListener(v -> {
            dismiss();
        });
    }

    private String getPassword() {
        return etPassword.getText().toString();
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(getActivity())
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

    private void StartDayPhpCall() {
        String userID = LoginSharedPref.getUsrId();
        String routeID = LoginSharedPref.getRouteId();
        String datakey = getString(R.string.datakey);
        new CustomVolleyRequest.Builder()
                .with(mContext)
                .setUrl(URL + startDayPHP)
                .setKeys(startDayRequestKeys)
                .setValues(new String[]{userID, routeID, getPassword(), datakey,getDeviceUniqueID(mContext),LoginSharedPref.getRotCompanyCode(),getDeviceDetail()})
                .setListener(this)
                .setTag(startDayTag)
                .setLogfile(true)
                .start();
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        if (tag == startDayTag) {
            progressBar.dismiss();
            if (response.contains(JSON_NO_DATA)) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Start_Day_Failed),
                        getResources().getString(R.string.ok), "", "");
                writeLogFile(response);
            } else {
                String[][] res = CustomVolleyRequest.returnResponse(response, startDayJson,
                        JSON_ARRAY_RESULT);
                if (res[0][0].equals("0")) {
                    if(languageManager.getLang().equals("en")) {
                        showAlertDialog(res[0][1], res[0][2],
                                getResources().getString(R.string.ok), "", "");
                    }else{
                        showAlertDialog(res[0][1], res[0][5],
                                getResources().getString(R.string.ok), "", "");
                    }
                } else {
                    try {
                        if (res[0][1].contains("Success")) {
                            StartEndDayProcessSharedPref.setIsStartDay(true);
                            StartEndDayProcessSharedPref.setUdpId(res[0][0]);
                            StartEndDayProcessSharedPref.setIsSettlementDone(false);

                            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                            String startDayTime = format.format(new Date());
                            StartEndDayProcessSharedPref.setStartTime(startDayTime);

                            writeLogFile("Success");
                            try {
                                ((OnStartDayCompletionListener) mContext).onStartDayComplete();
                                dismiss();
                            } catch (ClassCastException ee) {
                                Loggable.e("ClassCastException error : " + ee);
                            }
                        } else if (res[0][1].contains("Already")) {
                            StartEndDayProcessSharedPref.setIsStartDay(true);
                            StartEndDayProcessSharedPref.setUdpId(res[0][0]);
                            StartEndDayProcessSharedPref.setIsSettlementDone(false);

                            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                            String startDayTime = format.format(new Date());
                            StartEndDayProcessSharedPref.setStartTime(startDayTime);

                            writeLogFile("Success");
                            try {
                                ((OnStartDayCompletionListener) mContext).onStartDayComplete();
                                dismiss();
                            } catch (ClassCastException ee) {
                                Loggable.e("ClassCastException error : " + ee);
                            }
                        } else {

                            showAlertDialog(res[0][1], res[0][2],
                                    getResources().getString(R.string.ok), "", "");
                            writeLogFile(res[0][2]);
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.startDayPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        if (tag == startDayTag) {
            progressBar.dismiss();
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Start_Day_Failed),
                    getResources().getString(R.string.ok), "", "");
            writeLogFile(errorMessage);
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.startDayPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }

    }

    public void writeLogFile(String status) {
        if (logFile != null) {
        //    logFile.generateLogFile();
            logFile.generateKeyValueLog("UserID", LoginSharedPref.getUsrId());
            logFile.generateKeyValueLog("RouteID", LoginSharedPref.getRouteId());
            logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
            logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
            logFile.generateKeyValueLog("Version", versionNumber);
            logFile.generateKeyValueLog("Start day status", status);
        }
    }
    public String getDeviceUniqueID(Context context) {
        String device_unique_id = Settings.Secure.getString(context.getContentResolver(),
                Settings.Secure.ANDROID_ID);
        return device_unique_id;
    }

    private String getDeviceDetail() {


        String manufacturer = Build.MANUFACTURER;
        String model = Build.MODEL;
        String modelNumber = Build.DEVICE;

// internal memory
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSize = statFs.getBlockSizeLong();
        long totalBlocks = statFs.getBlockCountLong();
        long availableBlocks = statFs.getAvailableBlocksLong();

        long totalMemory = totalBlocks * blockSize;
        long remainingMemory = availableBlocks * blockSize;

        // External Memory (SD Card)
        long extTotalMemory = 0;
        long extRemainingMemory = 0;

        File[] externalDirs = ContextCompat.getExternalFilesDirs(mContext, null);
        for (File file : externalDirs) {
            if (file != null && Environment.isExternalStorageRemovable(file)) {
                StatFs extStat = new StatFs(file.getPath());
                long extBlockSize = extStat.getBlockSizeLong();
                long extTotalBlocks = extStat.getBlockCountLong();
                long extAvailableBlocks = extStat.getAvailableBlocksLong();

                extTotalMemory = extTotalBlocks * extBlockSize;
                extRemainingMemory = extAvailableBlocks * extBlockSize;
                break;
            }
        }
        // ---------------- RAM INFO ----------------
        ActivityManager activityManager = (ActivityManager) mContext.getSystemService(Context.ACTIVITY_SERVICE);
        ActivityManager.MemoryInfo memInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memInfo);
        long totalRam = memInfo.totalMem;
        long availableRam = memInfo.availMem;

// ---------------- OS INFO ----------------
        String androidVersion = Build.VERSION.RELEASE;      // e.g., 14
        int apiLevel = Build.VERSION.SDK_INT;               // e.g., 34
        String securityPatch = Build.VERSION.SECURITY_PATCH;
        String buildId = Build.ID; //OS Model / Build ID
        Log.d("DEVICE_INFO",
                " Name: " + manufacturer + " " + model +
                        "\nModel Number: " + modelNumber +
                        "\nOS Version: Android " + androidVersion + " (API " + apiLevel + ")" +
                        "\nBuild ID: " + buildId +
                        "\nTotal Memory: " + formatSize(totalMemory) +
                        "\nRemaining Memory: " + formatSize(remainingMemory)+
                        (extTotalMemory == 0 ?
                                "\nExternal Memory: No SD Card Found"
                                :
                                "\nExternal Total Memory: " + formatSize(extTotalMemory) +
                                        "\nExternal Remaining Memory: " + formatSize(extRemainingMemory))
                        +
                        "\nTotal RAM: " + formatSize(totalRam) +
                        "\nAvailable RAM: " + formatSize(availableRam)
        );





        JSONObject obj;
        JSONArray jsonArray = new JSONArray();

        obj = new JSONObject();
        try {
            obj.put("Model", manufacturer + " " + model);
            obj.put("ModelNumber", modelNumber);
            obj.put("InternalMemory", formatSize(totalMemory));
            obj.put("RemainingInternalMemory", formatSize(remainingMemory));
//                obj.put("ExternalMemory",formatSize(extTotalMemory));
//                obj.put("RemainingExternalMemory", formatSize(extRemainingMemory));
            obj.put("OS_Version", " Android " + androidVersion + " (API " + apiLevel + ")");
            obj.put("OS_Model", buildId );
            obj.put("TotalRAM", formatSize(totalRam));
            obj.put("AvailableRAM", formatSize(availableRam));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        jsonArray.put(obj);

        Loggable.d("deviceInfo: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

    private String formatSize(long size) {
        double kb = size / 1024.0;
        double mb = kb / 1024.0;
        double gb = mb / 1024.0;
        return String.format(Locale.US, "%.2f GB", gb);
    }

}