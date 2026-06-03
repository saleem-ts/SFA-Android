package com.product.sfa.newHome;

import android.app.ActivityManager;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.StatFs;
import android.provider.Settings;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.text.method.SingleLineTransformationMethod;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.product.sfa.BuildConfig;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.MultipleStartDayApprovalFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.StartDayApprovalFragment;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutListener;
import com.product.sfa.inventory.loadtransfer.DecimalDigitsInputFilter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.HelperFragment1;
import com.product.sfa.startdayenddayprocess.HelperFragment2;
import com.product.sfa.startdayenddayprocess.HelperListener1;
import com.product.sfa.startdayenddayprocess.HelperListener2;
import com.product.sfa.startdayenddayprocess.StartDayArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.startdayenddayprocess.VehicleFragment;
import com.product.sfa.startdayenddayprocess.VehicleListener;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.StartDayTableAdapter;
import com.product.sfa.utils.sqlite.model.StartdayModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsDeviceIDApprovalRequestKeys;
import static com.product.sfa.utils.volley.Constants.InsDeviceIDApprovalRequestPHP;
import static com.product.sfa.utils.volley.Constants.InsDeviceIDApprovalRequestTag;
import static com.product.sfa.utils.volley.Constants.JSON_ARRAY_RESULT;
import static com.product.sfa.utils.volley.Constants.JSON_NO_DATA;
import static com.product.sfa.utils.volley.Constants.startDayBeforeJson;
import static com.product.sfa.utils.volley.Constants.startDayBeforePHP;
import static com.product.sfa.utils.volley.Constants.startDayBeforeRequestKeys;
import static com.product.sfa.utils.volley.Constants.startDayBeforeTag;
import static com.product.sfa.utils.volley.ConstantsNew.InsMultipleStartEnableApproval;
import static com.product.sfa.utils.volley.ConstantsNew.InsMultipleStartEnableApprovalJson;
import static com.product.sfa.utils.volley.ConstantsNew.InsMultipleStartEnableApprovalKeys;
import static com.product.sfa.utils.volley.ConstantsNew.InsMultipleStartEnableApprovalTag;

public class StartDayFragment extends DialogFragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,CustomAlertDialog.OnAlertButtonClickListeners,VehicleListener,HelperListener1, HelperListener2 {

    private ArrayList<StartDayArrayList> checkList = new ArrayList<>();
    String VehicleID,VehicleName,HelperID1,HelperName1,HelperID2,HelperName2,geoCodeNew="",jsonToSend;
    RelativeLayout rl_title,rlBack,rlRoutineCheck,rlOdoMeter,rlHelper,rlVehicle,btnHelper2Change,btnvehicle,btnHelper1Change,rlodo;
    ImageView btnVehicleChange,iv_pass_show;
    Button btnStart;
    Animation fadeInAnimation;
    EditText etPassword,etOdoMeterReading;
    TextView btn_back;
    Boolean isPasswordShown = false;
    TextView tvVEHICLE,tvHelper1,tvHelper2,tv_cancel;

    private LogFile logFile;
    ProgressBar progressBar;

        Context mContext;
        View view;
        LanguageManager languageManager;

        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
        ArrayList<SpinnerDataModelUOM> spTranOutHUomList = new ArrayList<>();
        ArrayList<SpinnerDataModelUOM> spTranOutLUomList = new ArrayList<>();


        SpinnerAdapterUOM spTranOutHUomAdapter;
        SpinnerAdapterUOM spTranOutLUomAdapter;


        TransferOutListener listener;
        Handler handler = new Handler();
        long last_text_edit_time = 0;
        long delay = 700;
        boolean runOneTime = false;


        boolean adjFlagH = false;
        boolean adjFlagL = false;
        boolean loadInHCalAutoFlag = false;
        boolean loadInLCalAutoFlag = false;
        boolean isEditing = false;
        String editTextFlag = "";


        public StartDayFragment() {

        }

        public void onAttach(@NonNull Context context) {
            super.onAttach(context);


            ItemsUOMTableAdapter.init(context);
            RouteItemsSelUOMTableAdapter.init(mContext);
            this.mContext = context;
            languageManager = new LanguageManager(mContext);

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

        public View onCreateView(LayoutInflater inflater, ViewGroup container,
                                 Bundle savedInstanceState) {

            view = inflater.inflate(R.layout.fragment_start_day, container, false);
            try{
            getIntentData();
            cast(view);
            initData();
            action();
            } catch (Exception ex) {
                ex.printStackTrace();

            }
            return view;
        }

        private void getIntentData() {

            jsonToSend = getArguments().getString("jsonToSend");
        }

        @Override
        public void onDismiss(@NonNull DialogInterface dialog) {
            super.onDismiss(dialog);
        }

        private void cast(View view) {
            tvVEHICLE = view.findViewById(R.id.VEHICLE);
            tvHelper2 = view.findViewById(R.id.tvHelper2);
            tvHelper1 = view.findViewById(R.id.tvHelper1);
            etOdoMeterReading = view.findViewById(R.id.et_odo_reading);
            etPassword = view.findViewById(R.id.et_start_day_password);
            btnVehicleChange=view.findViewById(R.id.iv_vehicle_click);
            btnvehicle=view.findViewById(R.id.cv_vehicle);
            btnHelper2Change=view.findViewById(R.id.cv_helper2);
            btnHelper1Change=view.findViewById(R.id.cv_helper1);
            btnStart = view.findViewById(R.id.btn_start_your_day);
            btn_back = view.findViewById(R.id.btn_back);
            tv_cancel = view.findViewById(R.id.tv_cancel);
            rlVehicle=view.findViewById(R.id.rl_vehicle);
            rlHelper=view.findViewById(R.id.rl_helper);
            rlodo=view.findViewById(R.id.rl_odo);
            iv_pass_show = view.findViewById(R.id.iv_pass_show_start_day);
            fadeInAnimation= AnimationUtils.loadAnimation(mContext,R.anim.dim_and_restore);
            languageManager = new LanguageManager(mContext);
            if (logFile == null)
                logFile = new LogFile(mContext);
            fadeInAnimation= AnimationUtils.loadAnimation(mContext,R.anim.dim_and_restore);
            if (progressBar == null) {
                progressBar = new ProgressBar(getActivity());
            }
//            progressBar = new ProgressBar(mContext);
//            progressBar.setCancelable(false);

        }

        private void initData() {
            try{
            HelperID1 =LoginSharedPref.getHelper1id();
            HelperID2 =LoginSharedPref.getHelper2id();
            if(languageManager.getLang().equals("en")) {
                HelperName1 = LoginSharedPref.getHelper1name();
                HelperName2 = LoginSharedPref.getHelper2name();
            }
            else{
                HelperName1 = LoginSharedPref.getHelper1nameAr();
                HelperName2 = LoginSharedPref.getHelper2nameAr();
            }
            VehicleID =LoginSharedPref.getvehicleID();
            if(LoginSharedPref.getEnableHelper().equals("Y")){
                rlHelper.setVisibility(View.VISIBLE);
            }
            else {
                rlHelper.setVisibility(View.GONE);
            }
            if(LoginSharedPref.getEnableVehicle().equals("Y")){
                rlVehicle.setVisibility(View.VISIBLE);
            }
            else {
                rlVehicle.setVisibility(View.GONE);
            }
            if (VehicleID.equals("")|| VehicleID.equals("0")){
                tvVEHICLE.setText(getResources().getString(R.string.no_vehicle_is_assigned_choose_one));
            }else {
                if (languageManager.getLang().equals("en"))
                    tvVEHICLE.setText(LoginSharedPref.getvehicleNumber());
                else
                    tvVEHICLE.setText(LoginSharedPref.getVehicleNumberAr());

            }
            if (HelperID1.equals("") || HelperID1.equals("0")){
                tvHelper1.setText(getResources().getString(R.string.no_helper_is_assigned_choose_one));
            }else {
                String s= LoginSharedPref.getHelper1name();
                if(languageManager.getLang().equals("en"))
                    tvHelper1.setText(LoginSharedPref.getHelper1name());
                else
                    tvHelper1.setText(LoginSharedPref.getHelper1nameAr());

            }
            if (HelperID2.equals("") || HelperID2.equals("0")){
                tvHelper2.setText(getResources().getString(R.string.no_helper_is_assigned_choose_one));
            }else {
                String s= LoginSharedPref.getHelper2name();
                if(languageManager.getLang().equals("en"))
                    tvHelper2.setText(LoginSharedPref.getHelper2name());
                else
                    tvHelper2.setText(LoginSharedPref.getHelper2nameAr());

            }
            if(LoginSharedPref.getRouteEnableOdoMeter().equals("Y"))
            {
                rlodo.setVisibility(View.VISIBLE);
            }else
            {
                rlodo.setVisibility(View.GONE);

            }
            } catch (Exception ex) {
                ex.printStackTrace();

            }

        }

        private void action() {
            try{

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


            btnvehicle.setOnClickListener(v -> {
                btnvehicle.startAnimation(fadeInAnimation);

                VehicleFragment reasonDialogFragment = new VehicleFragment();
                Bundle bundle = new Bundle();
                    bundle.putString("VehicleID", VehicleID);
                reasonDialogFragment.setArguments(bundle);
                reasonDialogFragment.show(getChildFragmentManager(), "showImage");
            });
            btnHelper2Change.setOnClickListener(v -> {
                btnHelper2Change.startAnimation(fadeInAnimation);
                HelperFragment2 reasonDialogFragment = new HelperFragment2();
                Bundle bundle = new Bundle();
                bundle.putString("pos", HelperID2);
                bundle.putString("sel", HelperID1);
//                    bundle.putString("reasonId", reasonId);
                reasonDialogFragment.setArguments(bundle);
                reasonDialogFragment.show(getChildFragmentManager(), "showImage");
            });
            btnHelper1Change.setOnClickListener(v -> {
                btnHelper1Change.startAnimation(fadeInAnimation);
                HelperFragment1 reasonDialogFragment = new HelperFragment1();
                Bundle bundle = new Bundle();
                bundle.putString("pos", HelperID1);
                reasonDialogFragment.setArguments(bundle);
                reasonDialogFragment.show(getChildFragmentManager(), "showImage");
            });


            btn_back.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dismiss();
                }});

            tv_cancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dismiss();
                }});

            btnStart.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    btnStart.startAnimation(fadeInAnimation);
                    if (etPassword.getText().toString().isEmpty()) {
//                        etPassword.setError(getResources().getString(R.string.Password_must_not_be_empty));

                        etPassword.setHint("Password is required");
                        etPassword.setHintTextColor(Color.RED);
                        iv_pass_show.setVisibility(View.GONE);

                    }
//            else if((!(isSelected())) && LoginSharedPref.getIsRoutineCheck().equals("Y")) {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_to_select_atleast_one_routine), getResources().getString(R.string.ok), "", "back");
//            }
                    else if(etOdoMeterReading.getText().toString().isEmpty() && LoginSharedPref.getRouteEnableOdoMeter().equals("Y")){
                        Log.d("odometer",LoginSharedPref.getRouteEnableOdoMeter());
                        {
//                            etOdoMeterReading.setError(getResources().getString(R.string.odo_reading));
                            etOdoMeterReading.setHint(getResources().getString(R.string.odo_reading));
                            etOdoMeterReading.setHintTextColor(Color.RED);
//                            iv_pass_show.setVisibility(View.GONE);
//                    showAlertDialog("Alert", "You must enter odo meter reading", "Ok", "", "back");
                        }
                    }

                    else if(LoginSharedPref.getEnableVehicle().equals("Y") && tvVEHICLE.getText().toString().equals("No Vehicle is Assigned Choose one") && LoginSharedPref.getIsVehicleNoMand().equals("Y")){
                        Log.d("vehicle",LoginSharedPref.getIsVehicleNoMand());
                        {
                            tvVEHICLE.setError(getResources().getString(R.string.alert));
//                    showAlertDialog("Alert", "You must enter odo meter reading", "Ok", "", "back");
                        }
                    }
                    else if(LoginSharedPref.getEnableHelper().equals("Y") && tvHelper1.getText().toString().equals("No Helper is Assigned Choose one")
                            && LoginSharedPref.getRotHelperMand().equals("1")){
                        Log.d("helper1",LoginSharedPref.getIsVehicleNoMand());
                        {
                            tvHelper1.setError(getResources().getString(R.string.alert));
                        }
                    }
                    else if(LoginSharedPref.getEnableHelper().equals("Y") && LoginSharedPref.getRotHelperMand().equals("2") && tvHelper1.getText().toString().equals("No Helper is Assigned Choose one")) {
                        Log.d("helper1", tvHelper1.getText().toString());
                        tvHelper1.setError(getResources().getString(R.string.alert));
                    }
                    else if(LoginSharedPref.getEnableHelper().equals("Y") && LoginSharedPref.getRotHelperMand().equals("2") && tvHelper2.getText().toString().equals("No Helper is Assigned Choose one")) {
                        Log.d("helper2", tvHelper2.getText().toString());
                        tvHelper2.setError(getResources().getString(R.string.alert));
                    }

                    else {
                        CheckNetworkStatus status = new CheckNetworkStatus(getContext());
                        if (status.isConnected() != null) {
                            progressBar.setCancelable(false);
                            if (progressBar != null && !progressBar.isShowing()) {
                                progressBar.show();
                            }
                           // progressBar.show();
                            StartDayPhpCall();
                        } else {
                            Toast.makeText(getContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                        }
                    }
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








    @Override
    public void Confirm(String selectedId,String selectdNumber) {
        VehicleID = selectedId;
        VehicleName= selectdNumber;
        tvVEHICLE.setText(VehicleName);

    }

    @Override
    public void Confirm1(String selectedId1, String selectdNumber1) {
        HelperID1 = selectedId1;
        HelperName1= selectdNumber1;
        tvHelper1.setText(HelperName1);
        tvHelper1.setError(null);
    }

    @Override
    public void Confirm2(String selectedId, String selectdNumber) {
        HelperID2 = selectedId;
        HelperName2= selectdNumber;
        tvHelper2.setText(HelperName2);
        tvHelper2.setError(null);
    }
    public String getDeviceUniqueID() {
        String device_unique_id = Settings.Secure.getString(mContext.getContentResolver(),
                Settings.Secure.ANDROID_ID);
        return device_unique_id;
    }

    private String getPassword() {
        return etPassword.getText().toString();
    }

    private void StartDayPhpCall() {
            try{

        String userID = LoginSharedPref.getUsrId();
        String routeID = LoginSharedPref.getRouteId();
        String datakey = getString(R.string.datakey);
        String routineCheck = "";
        String odoMeter = "";
        if(LoginSharedPref.getIsRoutineCheck().equals("Y")){
            routineCheck = jsonToSend;
        }
        if(LoginSharedPref.getRouteEnableOdoMeter().equals("Y")){
            odoMeter = getOdoMeterReading();
        }
        StartdayModel model = new StartdayModel();
        model.setPassword(getPassword());
        model.setVersion(LoginSharedPref.getPlatform() + "_v" + BuildConfig.VERSION_NAME);
        model.setRoutinecheck(routineCheck);
        model.setGeocode(geoCodeNew);
        model.setOdometer(odoMeter);
        model.setVehicleNumber(VehicleName);
        model.setVehicleID(VehicleID);
        model.setHelper2Name(HelperName2);
        model.setHelper1Name(HelperName1);
        model.setHelper2ID(HelperID2);
        model.setHelper1ID(HelperID1);
        StartDayTableAdapter.deletetartdayData();
        StartDayTableAdapter.insertStartday(model);

//        LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
//        CustomerVisitStatusDataModel model = new CustomerVisitStatusDataModel();
//        model.setTransactionID(transaction_Id);
//        model.setExitGeoCode(geoData.getLatLong());
//        model.setExitGeoCodeName(geoData.getAddress());
//        geoCode = geoData.getLatLong();
        new CustomVolleyRequest.Builder()
                .with(mContext)
                .setUrl(URL + startDayBeforePHP)
                .setKeys(startDayBeforeRequestKeys)
                .setValues(new String[]{userID, routeID, getPassword(),LoginSharedPref.getPlatform() + "_v" + BuildConfig.VERSION_NAME,routineCheck,geoCodeNew,odoMeter,datakey,getDeviceUniqueID()})
                .setListener(this)
                .setTag(startDayBeforeTag)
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
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        if (!isAdded() || getActivity() == null) return;  // Fragment not attached, skip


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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("approval")) {
            CheckNetworkStatus status = new CheckNetworkStatus(mContext);
            if (status.isConnected() != null) {
                if (!progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(mContext)
                        .setUrl(URLNEW + InsDeviceIDApprovalRequestPHP)
                        .setTag(InsDeviceIDApprovalRequestTag)
                        .setKeys(InsDeviceIDApprovalRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),getDeviceUniqueID(),LoginSharedPref.getUsrId(),LoginSharedPref.getRotCompanyCode(),"0"})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                // Handle no internet connection
                showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.No_internet_connection),
                        mContext.getResources().getString(R.string.ok), "", InsDeviceIDApprovalRequestTag);
            }

        }
        else if (String.valueOf(tag).equals("MultipleStartDayApproval")) {
            CheckNetworkStatus status = new CheckNetworkStatus(mContext);
            if (status.isConnected() != null) {
                if (!progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(mContext)
                        .setUrl(URLNEW + InsMultipleStartEnableApproval)
                        .setTag(InsMultipleStartEnableApprovalTag)
                        .setKeys(InsMultipleStartEnableApprovalKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId(),getDeviceDetail(),LoginSharedPref.getRotCompanyCode()})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                // Handle no internet connection
                showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.No_internet_connection),
                        mContext.getResources().getString(R.string.ok), "", InsMultipleStartEnableApprovalTag);
            }

        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
      try{
        if (tag == startDayBeforeTag) {
//            if (progressBar != null && progressBar.isShowing() && isAdded()) {
//                progressBar.dismiss();
//            }
            if (progressBar != null && progressBar.isShowing() && isAdded()) {
                progressBar.dismiss();
            }

            if (response.contains(JSON_NO_DATA)) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Start_Day_Failed),
                        getResources().getString(R.string.ok), "", "");
            }
            else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, startDayBeforeJson,
                            JSON_ARRAY_RESULT);
//                    if (res[0][0].equals("0")) {
//                        Log.d("title",res[0][3]);
//                        Log.d("desc",res[0][4]);
//                        if(languageManager.getLang().equals("en"))
//                            showAlertDialog(res[0][1], res[0][2],
//                                    getResources().getString(R.string.ok), "", "");
//                        else
//                            showAlertDialog(res[0][3], res[0][4],
//                                    getResources().getString(R.string.ok), "", "");
//                    }
//                    else {
                        closeParentAndDismiss();

                        if (res[0][1].contains("Success")) {

                            Intent intent = new Intent("startday");
                            writeLogFile("Success");
                            printResponse(response, keys, values, tag, url);
                            dismiss();
                            LocalBroadcastManager.getInstance(mContext).sendBroadcast(intent);

                        }
                        else if (res[0][1].contains("Failed")&& res[0][6].contains("D")){   //Device ID approval
                            Log.d("EnableDeviceIdApproval",LoginSharedPref.getRotEnableDeviceIdApproval());
                            Log.d("getDeviceUniqueID",getDeviceUniqueID());
                            dismiss();

                            if(LoginSharedPref.getRotEnableDeviceIdApproval().equals("Y")) { // device id approval checking
                                showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.your_device_id_does_not_match_with_the_already_started_device_id),
                                        mContext.getResources().getString(R.string.send_for_approval), mContext.getResources().getString(R.string.cancel), "approval");
                            }
                            else {
                                if(languageManager.getLang().equals("en"))
                                    showAlertDialog(res[0][1], res[0][2],
                                            getResources().getString(R.string.ok), "", "");
                                else
                                    showAlertDialog(res[0][3], res[0][4],
                                            getResources().getString(R.string.ok), "", "");
//                                writeLogFile("Success");
//                                printResponse(response, keys, values, tag, url);
//                                dismiss();
//                                Intent intent = new Intent("startday");
//                                LocalBroadcastManager.getInstance(mContext).sendBroadcast(intent);
                            }

                        }
                        else if (res[0][1].contains("Failed")&& res[0][6].contains("S")) {  // multiple Startday device
                            showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.start_day_has_already_been_completed_today),
                                    mContext.getResources().getString(R.string.send_for_approval), mContext.getResources().getString(R.string.no), "MultipleStartDayApproval");


                        }
                        else if (res[0][1].contains("Already")&& res[0][6].contains("N")) {  // normal

                            writeLogFile("Success");
                            printResponse(response, keys, values, tag, url);
                            dismiss();
                            Intent intent = new Intent("startday");
                            LocalBroadcastManager.getInstance(mContext).sendBroadcast(intent);

                        }

                        else {

                            if(languageManager.getLang().equals("en"))
                                showAlertDialog(res[0][1], res[0][2],
                                        getResources().getString(R.string.ok), "", "");
                            else
                                showAlertDialog(res[0][3], res[0][4],
                                        getResources().getString(R.string.ok), "", "");
                        }
//                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("start day php called : " + startDayBeforePHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }

        }
          if (tag ==InsDeviceIDApprovalRequestTag){
              if (response.contains(Constants.JSON_NO_DATA)) {
                  showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.Approval_Not_Send_Successfully), mContext.getResources().getString(R.string.ok), "", "");
                  if (progressBar != null && progressBar.isShowing()) {
                      progressBar.dismiss();
                  }
              }
              else {
                  try {
                      String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsDeviceIDApprovalRequestJson,
                              Constants.JSON_ARRAY_RESULT);
                      if (res.length > 0) {
                          if (res[0][1].contains("Success")) {
                              if (progressBar != null && progressBar.isShowing()) {
                                  progressBar.dismiss();
                              }
//                              if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
//                                  pbMasterDownload.dismiss();
//
//                              }

                              StartDayApprovalFragment startDayApprovalDialog = new StartDayApprovalFragment();
                              Bundle bundle = new Bundle();
                              bundle.putString("TransID", res[0][2]);
                              startDayApprovalDialog.setArguments(bundle);
                              startDayApprovalDialog.show(((AppCompatActivity) mContext).getSupportFragmentManager(), "startDayApproval");

                              return;


                          } else {
                              showAlertDialog(res[0][1], res[0][2],
                                      mContext.getResources().getString(R.string.ok), "", "");
                          }

                      } else {
                          showAlertDialog(mContext.getResources().getString(R.string.error), mContext.getResources().getString(R.string.an_error_occured_while_sending_data_to_backend), mContext.getResources().getString(R.string.ok), "", "");
                      }
                  }catch (Exception e) {
                      e.printStackTrace();
                      if (logFile != null) {
                          logFile.generateHeadLineLog(Constants.InsDeviceIDApprovalRequestPHP);
                          logFile.generateKeyValueLog("response", response);
                          logFile.generateKeyValueLog("exception", e.toString());
                      }

                  }

              }
              if (progressBar != null && progressBar.isShowing()) {
                  progressBar.dismiss();
              }
          }
          if (tag ==InsMultipleStartEnableApprovalTag){
              if (response.contains(Constants.JSON_NO_DATA)) {
                  showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.Approval_Not_Send_Successfully), mContext.getResources().getString(R.string.ok), "", "");
                  if (progressBar != null && progressBar.isShowing()) {
                      progressBar.dismiss();
                  }
              }
              else {
                  try {
                      String[][] res = CustomVolleyRequest.returnResponse(response, InsMultipleStartEnableApprovalJson,
                              Constants.JSON_ARRAY_RESULT);
                      if (res.length > 0) {
                          if (res[0][1].contains("Success")) {
                              if (progressBar != null && progressBar.isShowing()) {
                                  progressBar.dismiss();
                              }


                              MultipleStartDayApprovalFragment startDayApprovalDialog = new MultipleStartDayApprovalFragment();
                              Bundle bundle = new Bundle();
                              bundle.putString("TransID", res[0][2]);
                              startDayApprovalDialog.setArguments(bundle);
                              startDayApprovalDialog.show(((AppCompatActivity) mContext).getSupportFragmentManager(), "startDayApproval");

                              return;


                          } else {
                              showAlertDialog(res[0][1], res[0][2],
                                      mContext.getResources().getString(R.string.ok), "", "");
                          }

                      } else {
                          showAlertDialog(mContext.getResources().getString(R.string.error), mContext.getResources().getString(R.string.an_error_occured_while_sending_data_to_backend), mContext.getResources().getString(R.string.ok), "", "");
                      }
                  }catch (Exception e) {
                      e.printStackTrace();
                      if (logFile != null) {
                          logFile.generateHeadLineLog(InsMultipleStartEnableApproval);
                          logFile.generateKeyValueLog("response", response);
                          logFile.generateKeyValueLog("exception", e.toString());
                      }

                  }

              }
              if (progressBar != null && progressBar.isShowing()) {
                  progressBar.dismiss();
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
         if (tag == InsDeviceIDApprovalRequestTag) {
                    if(logFile != null){
                        logFile.generateHeadLineLog( Constants.InsDeviceIDApprovalRequestPHP);
                        logFile.generateKeyValueLog("Response", errorMessage);
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(mContext.getString(R.string.alert), errorMessage, mContext.getString(R.string.ok), "", "");

                }
         if (tag == InsMultipleStartEnableApprovalTag) {
                    if(logFile != null){
                        logFile.generateHeadLineLog( InsMultipleStartEnableApproval);
                        logFile.generateKeyValueLog("Response", errorMessage);
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(mContext.getString(R.string.alert), errorMessage, mContext.getString(R.string.ok), "", "");

                }
    }
    public void writeLogFile(String status) {
        if (logFile != null) {
            logFile.generateLogFile();
            logFile.generateKeyValueLog("UserID", LoginSharedPref.getUsrId());
            logFile.generateKeyValueLog("RouteID", LoginSharedPref.getRouteId());
            logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
            logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
          //Arya  logFile.generateKeyValueLog("version", versionNumber);
        }
    }

    private void printResponse(String response, String[] keys, String[] values,
                               Object tag, String url){

        if (logFile != null) {
            logFile.generateHeadLineLog(String.valueOf(tag));
            logFile.generateKeyValueLog("PHP", url);
            logFile.generateValueLog("Input Parameter :-");
            for(int i = 0; i< keys.length;i++){
                logFile.generateKeyValueLog(keys[i], values[i]);
            }
            logFile.generateValueLog("Response :-");
            logFile.generateValueLog(response);
        }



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
    private void closeParentAndDismiss() {
        Fragment parentFragment = getParentFragment();

        // If it's nested under RoutineCheckupFragment
        if (parentFragment instanceof RoutineCheckupFragment) {
            ((RoutineCheckupFragment) parentFragment).closeSelf();
        } else {
            // If attached directly to activity, find it and close manually
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager().popBackStack();
            }
        }

        dismiss();
    }

}

