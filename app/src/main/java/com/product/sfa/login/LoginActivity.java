package com.product.sfa.login;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.provider.Settings;
import android.text.method.PasswordTransformationMethod;
import android.text.method.SingleLineTransformationMethod;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.BuildConfig;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.firebase.messaging.FirebaseMessaging;
import com.product.sfa.NewHomeActivity;
import com.product.sfa.R;
import com.product.sfa.newHome.LoginFragment;
import com.product.sfa.newHome.StartDayFragment;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.PermissionHelper;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogRoundNew;
import com.product.sfa.utils.sqlite.adapter.master.GetWebserviceTableAdapter;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.NukeSSLCerts;
import com.squareup.picasso.Picasso;
//import com.product.sfa.BuildConfig;
import com.product.sfa.HomeActivity;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.DexterError;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.PermissionRequestErrorListener;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static android.os.Build.VERSION.SDK_INT;
import static com.product.sfa.utils.GetMacId.getMacAddress;
import static com.product.sfa.utils.GetMacId.returnCompleteMacId;
import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetWebservicesPHP;

public class LoginActivity extends AppCompatActivity implements
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {


    public static final int PERMISSION_REQUEST_CODE = 2296;
    public ProgressBar progressBar;
    private LogFile logFile;

    TextView  tvLoginHeading, tvLoginLabel;
    Button tv_login;
    EditText et_username, et_password;
    ImageView iv_password_show, ivLogo;
    Boolean isPasswordShown = false;
    TextView tvVersionNumber;
    Animation fadeInAnimation;
    String autoUpdateCalled = "N";
    private BroadcastReceiver onComplete;
    String release ="20 Oct 2025";

    public ProgressBar pbMasterDownload;
    private long downloadId;
    private static String tokenNew="";


    private Boolean autoUpdateFlag = false;
    private String autoUpdateMsg = "", autoUpdateUrl = "";
    LinearLayout ll_bottom;
    @Override
    protected void onStart() {
        super.onStart();

        /*Auto login feature*/
        if (!LoginSharedPref.getUsrId().isEmpty()) {
            Intent intent = new Intent(LoginActivity.this, NewHomeActivity.class);
            startActivity(intent);
            finish();
        }

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            GetWebserviceTableAdapter.init(this);
            setContentView(R.layout.activity_login_new);

            NukeSSLCerts.nuke();
            cast();
            listeners();
            FooterLogoPhpCall();
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                checkWriteReadPermission();

            }
            else {
                checkWriteReadPermissionBelowSdk33();
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (logFile != null) {
                logFile.generateHeadLineLog("onCreate");
                logFile.generateKeyValueLog("exception", e.toString());
            }
        }

    }
    private void testVolleyRequest() {
        String url = "https://sfa-muom.dev-ts.online/SFA_PHP_UAT_V2/p_user_login.php";

        StringRequest postRequest = new StringRequest(Request.Method.POST, url,
                response -> {
                    Log.d("VOLLEY", "Response: " + response);
                },
                error -> {
                    Log.e("VOLLEY", "Volley error: " + error.toString());

                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("Code", "tfdb01"); // replace with actual key/values
                params.put("Pass", "1234567"); // same here
                params.put("MAC", "400e2a4241298c0a"); // same here
                params.put("Token", ""); // same here
                params.put("datakey", "R9WM1wN2ZDM5zZw+NQ=="); // same here
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(postRequest);

    }

    private void cast() {
        et_username = findViewById(R.id.et_username);
        et_password = findViewById(R.id.et_password);
        tv_login = findViewById(R.id.tv_sign_in_button);
        ll_bottom = findViewById(R.id.ll_bottom);
        //   tvLoginLabel = findViewById(R.id.tv_sign_in_label);
        iv_password_show = findViewById(R.id.iv_password_show_login);
        //   tvVersionNumber = findViewById(R.id.tv_version_number_login);
        // ivLogo = findViewById(R.id.iv_logo);
        progressBar = new ProgressBar(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        pbMasterDownload = new ProgressBar(this);
        logFile = new LogFile(this);



    }

    private void listeners() {
        iv_password_show.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isPasswordShown) {
                    isPasswordShown = false;
                    iv_password_show.setVisibility(View.VISIBLE);
                    iv_password_show.setImageDrawable(getResources().getDrawable(R.drawable.password_eye));
                    et_password.setTransformationMethod(new SingleLineTransformationMethod());
                } else {
                    isPasswordShown = true;
                    iv_password_show.setVisibility(View.VISIBLE);
                    iv_password_show.setImageDrawable(getResources().getDrawable(R.drawable.eye_strike));
                    et_password.setTransformationMethod(new PasswordTransformationMethod());
                }
                et_password.setSelection(et_password.getText().length());
            }
        });


        tv_login.setOnClickListener(view -> {
            tv_login.startAnimation(fadeInAnimation);
//            gettoken(this);
//            if(autoUpdateCalled.equals("N")) {
//                AutoUpdatePhpCall();
//            } else {

//                if (autoUpdateFlag) {
//                    new CustomAlertDialog.Builder()
//                            .with(this)
//                            .setTitle("Update")
//                            .setDescription(autoUpdateMsg)
//                            .setPositiveButtonText("Update")
//                            .setTag("update")
//                            .setListener(this)
//                            .isCancelable(false)
//                            .setSupplementValues(autoUpdateUrl)
//                            .show();
//                } else {
            if (et_username.getText().toString().isEmpty()) {
//                        et_username.setError("Please enter username");
                et_username.setHint("Please enter username");
                et_username.setHintTextColor(Color.RED);
            } else if (et_password.getText().toString().isEmpty()) {
//                        et_password.setError("Please enter password");
                et_password.setHint("Please enter password");
                et_password.setHintTextColor(Color.RED);
            } else {
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    if (!(isFinishing()) && !progressBar.isShowing()) {
                        progressBar.setCancelable(false);
                        progressBar.show();
                    }
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        LoginPhpCall();
                    }
                    else{
                        Toast.makeText(getApplicationContext(), "You are using old Android version", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                }
            }
            // }

            //}

        });
        ll_bottom.setOnClickListener(view -> {
            ll_bottom.startAnimation(fadeInAnimation);
//
            LoginFragment dialog = new LoginFragment();
            Bundle bundle = new Bundle();
            bundle.putString("release", release);
            //bundle.putString("ItemCode", item_list.get(index).getItemCode());
            dialog.setArguments(bundle);
            dialog.show(getSupportFragmentManager(), "AddItemDetail");
        });

    }

    private void AutoUpdatePhpCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.autoUpdatePHP)
                    .setKeys(Constants.autoUpdateRequestKeys)
                    .setValues(new String[]{"S",getString(R.string.datakey),LoginSharedPref.getRouteId()})
                    .setTag(Constants.autoUpdateTag)
                    .setListener(this)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }

    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (progressBar != null && progressBar.isShowing()) {
            progressBar.dismiss();
        }
    }

    private void FooterLogoPhpCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing() && !LoginActivity.this.isDestroyed()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.footerLogoPHP)
                    .setKeys(Constants.footerLogoRequestKeys)
                    .setValues(new String[]{getString(R.string.datakey)})
                    .setTag(Constants.footerLogoTag)
                    .setListener(this)
                    .setExcludePrinting("footerImage")
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }

    }
    private void StartDayPhps() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetWebservicesPHP)
                    .setKeys(Constants.GetWebservicesKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteType()})
                    .setTag(Constants.GetWebservicesTag)
                    .setListener(this)
                    .setExcludePrinting("")
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }

    }

    private void LoginPhpCall() {
        proceedWithLogin(); // Step 2: Proceed with the login once the token is available

        // Step 1: Retrieve the token asynchronou1sly
//        gettoken(this, new OnTokenReceivedListener() {
//            @Override
//            public void onTokenReceived(String token) {
//                if (token != null) {
//                    tokenNew = token; // Assign the token
//                    proceedWithLogin(); // Step 2: Proceed with the login once the token is available
//                } else {
//                    Log.e("Login Token", "Token retrieval failed.");
//                }
//            }
//        });
    }
    private void proceedWithLogin() {
        String macid = "";

        if (SDK_INT >= 23) {
            macid = returnCompleteMacId(getMacAddress());
        } else {
            @SuppressLint("WifiManagerLeak") WifiManager wifiManager =
                    (WifiManager) getSystemService(Context.WIFI_SERVICE);
            if (wifiManager != null) {
                macid = returnCompleteMacId(wifiManager.getConnectionInfo().getMacAddress());
            }
        }

        String usrname = et_username.getText().toString();
        String pswd = et_password.getText().toString();
        String datakey = getString(R.string.datakey);
        String macId = macid;

        Log.e("Login Token", "Token: " + tokenNew);

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + ConstantsNew.loginPHP)
                .setKeys(ConstantsNew.loginRequestKeys)
                .setValues(new String[]{usrname, pswd, getDeviceUniqueID(), tokenNew, datakey})
                .setTag(ConstantsNew.loginTag)
                .setListener(this)
                .start();
    }
    public static void gettoken(Context context, OnTokenReceivedListener listener) {
        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && task.getResult() != null) {
                        String token = task.getResult();
                        Log.e("token", token);
                        listener.onTokenReceived(token); // Call the callback with the token
                    } else {
                        Log.e("token", "getToken() failed", task.getException());
                        listener.onTokenReceived(null); // Pass null to the callback if token retrieval failed
                    }
                });
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        try {
            new CustomAlertDialogRoundNew.Builder()
                    .with(this)
                    .setTitle(title)
                    .setDescription(description)
                    .setPositiveButtonText(postiveBtn)
                    .setTag(tag)
                    .setListenersnew((dialogTag, sup) -> {
                        // OK clicked
                    })
                    .isCancelable(true)
                    .show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == ConstantsNew.loginTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.incorrect_username_or_password), getResources().getString(R.string.Retry), "", "login");
                progressBar.dismiss();
            } else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.loginJson,
                            ConstantsNew.JSON_ARRAY_RESULT);

                    if (res[0][0].equals("0")) {

                        showAlertDialog(res[0][6], res[0][17],
                                getResources().getString(R.string.Retry), "", "login");
                    } else {

                        if (res[0][6].contains("Success")) {
                            Log.d("rot", res[0][1]);
                            LoginSharedPref.setUserName(res[0][0]);
                            LoginSharedPref.setUsrId(res[0][1]);
                            LoginSharedPref.setRouteId(res[0][2]);
                            LoginSharedPref.setRouteName(res[0][3]);
                            LoginSharedPref.setRouteCode(res[0][4]);
                            LoginSharedPref.setUserCode(res[0][5]);
                            LoginSharedPref.setRotIsunload(res[0][7]);
                            LoginSharedPref.setIsTracking(res[0][8]);
                            LoginSharedPref.setTrackDuration(res[0][9]);
                            LoginSharedPref.setRouteAllowSettlementDiscrepency(res[0][10]);
                            LoginSharedPref.setRouteEnableOdoMeter(res[0][12]);
                            LoginSharedPref.setRouteOnCallColumns(res[0][13]);
                            LoginSharedPref.setUsrArabicName(res[0][14]);
                            LoginSharedPref.setRotArabicName(res[0][15]);
                            LoginSharedPref.setIsRoutineCheck(res[0][16]);
                            LoginSharedPref.setEnableLoadinSign(res[0][18]);
                            LoginSharedPref.setEnableLoadtransferSign(res[0][19]);
                            LoginSharedPref.setEnableLoadoutSign(res[0][20]);
                            LoginSharedPref.setEnableSuggestedLODReq(res[0][21]);
                            LoginSharedPref.setRouteType(res[0][22]);
                            LoginSharedPref.setRotProdmodes(res[0][23]);
                            LoginSharedPref.setIsLoadTransafer(res[0][24]);
                            LoginSharedPref.setIsLoadReq(res[0][25]);
                              LoginSharedPref.setIsloadinedit(res[0][26]);
//                            LoginSharedPref.setIsloadinedit("Y");
                            LoginSharedPref.setRotSettlement(res[0][29]);
                            LoginSharedPref.setRotIsloadoutedit(res[0][27]);
                            LoginSharedPref.setIsLoadoutExcessallow(res[0][28]);
                            LoginSharedPref.setReturnType(res[0][30]);
                            LoginSharedPref.setEnableVehicle(res[0][31]);
                            LoginSharedPref.setEnableHelper(res[0][32]);
                            LoginSharedPref.setHelper1id(res[0][33]);
                            LoginSharedPref.setHelper2id(res[0][34]);
                            LoginSharedPref.setHelper1name(res[0][35]);
                            LoginSharedPref.setHelper2name(res[0][36]);
                            LoginSharedPref.setvehicleID(res[0][37]);
                            LoginSharedPref.setvehicleNumber(res[0][38]);
                            LoginSharedPref.setIsVehicleNoMand(res[0][39]);
                            LoginSharedPref.setRotHelperMand(res[0][40]);
                            LoginSharedPref.setRotCompanyCode(res[0][41]);
                            LoginSharedPref.setRotHelperMand(res[0][42]);
                            LoginSharedPref.setHelper1nameAr(res[0][43]);
                            LoginSharedPref.setHelper2nameAr(res[0][44]);
                            LoginSharedPref.setVehicleNumberAr(res[0][45]);
                            LoginSharedPref.setRotEnabletoollist(res[0][48]);
                            LoginSharedPref.setRotEnableDeviceIdApproval(res[0][49]);
                            LoginSharedPref.setBaseCurrency(res[0][42]);
                            LoginSharedPref.setDeliveryTab("0");
                            LoginSharedPref.setUsrImage(res[0][50]);

                            StartDayPhps();

                        } else {
                            showAlertDialog(res[0][6], res[0][17],
                                    getResources().getString(R.string.Retry), "", "login");
                        }

                    }
                    progressBar.dismiss();
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(ConstantsNew.loginPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }

            }
        }
        else if (tag == Constants.autoUpdateTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                progressBar.dismiss();
                checkWriteReadPermission();
                if (autoUpdateFlag) {
                    new CustomAlertDialog.Builder()
                            .with(this)
                            .setTitle("Update")
                            .setDescription(autoUpdateMsg)
                            .setPositiveButtonText("Update")
                            .setTag("update")
                            .setListener(this)
                            .isCancelable(false)
                            .setSupplementValues(autoUpdateUrl)
                            .show();
                } else {
                    if (et_username.getText().toString().isEmpty()) {
                        et_username.setError("Please enter username");
                    } else if (et_password.getText().toString().isEmpty()) {
                        et_password.setError("Please enter password");
                    } else {

                        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                        if (status.isConnected() != null) {
                            if (!(isFinishing()) && !progressBar.isShowing()) {
                                progressBar.setCancelable(false);
                                progressBar.show();
                            }
                            LoginPhpCall();
                        } else {
                            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                        }
                    }
                }
            }
            else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.autoUpdateJson,
                            Constants.JSON_ARRAY_RESULT);
                    autoUpdateCalled = "Y";
                    if (Integer.parseInt(res[0][0]) <= BuildConfig.VERSION_CODE) {
                        progressBar.dismiss();
                        checkWriteReadPermission();
                        if (autoUpdateFlag) {
                            new CustomAlertDialog.Builder()
                                    .with(this)
                                    .setTitle("Update")
                                    .setDescription(autoUpdateMsg)
                                    .setPositiveButtonText("Update")
                                    .setTag("update")
                                    .setListener(this)
                                    .isCancelable(false)
                                    .setSupplementValues(autoUpdateUrl)
                                    .show();
                        } else {
                            if (et_username.getText().toString().isEmpty()) {
                                et_username.setError("Please enter username");
                            } else if (et_password.getText().toString().isEmpty()) {
                                et_password.setError("Please enter password");
                            } else {

                                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                                if (status.isConnected() != null) {
                                    if (!(isFinishing()) && !progressBar.isShowing()) {
                                        progressBar.setCancelable(false);
                                        progressBar.show();
                                    }
                                    LoginPhpCall();

                                } else {
                                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                                }
                            }
                        }
                    } else {
                        autoUpdateFlag = true;
                        // autoUpdateMsg = res[0][3];
                        autoUpdateUrl = res[0][2];
                        autoUpdateMsg = "New update available, Please update to " + res[0][1].toString() + ". It seems  that you are " +
                                " using an older version " + BuildConfig.VERSION_NAME + " . Ignore this message if already update.";
                        new CustomAlertDialog.Builder()
                                .with(this)
                                .setTitle("Update")
                                .setDescription(autoUpdateMsg)
                                .setPositiveButtonText("Update")
                                .setTag("update")
                                .setListener(this)
                                .isCancelable(false)
                                .setSupplementValues(autoUpdateUrl)
                                .show();
                    }
//                try {
//                    PackageInfo pInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
//                    int verCode = pInfo.versionCode;
//                    if (Integer.parseInt(res[0][0]) <= verCode) {
//
//                    } else {
                        /* commented by hrishi on 21Dec2023
//                        autoUpdateFlag = true;
//                        autoUpdateMsg = res[0][3];
//                        autoUpdateUrl = res[0][2];
//                        new CustomAlertDialog.Builder()
//                                .with(this)
//                                .setTitle("Update")
//                                .setDescription(autoUpdateMsg)
//                                .setPositiveButtonText("Update")
//                                .setTag("update")
//                                .setListener(this)
//                                .isCancelable(false)
//                                .setSupplementValues(autoUpdateUrl)
//                                .show();

                         */
//                    }
//                } catch (PackageManager.NameNotFoundException e) {
//                    e.printStackTrace();
//                }
//                if (Integer.parseInt(res[0][0]) == BuildConfig.VERSION_CODE && res[0][1].contains(BuildConfig.VERSION_NAME)) {
//                if (Integer.parseInt(res[0][0]) <= BuildConfig.VERSION_CODE) {
//
//                } else {
//                    autoUpdateFlag = true;
//                    autoUpdateMsg = res[0][3];
//                    autoUpdateUrl = res[0][2];
//                    new CustomAlertDialog.Builder()
//                            .with(this)
//                            .setTitle("Update")
//                            .setDescription(autoUpdateMsg)
//                            .setPositiveButtonText("Update")
//                            .setTag("update")
//                            .setListener(this)
//                            .isCancelable(false)
//                            .setSupplementValues(autoUpdateUrl)
//                            .show();
//                }
                    progressBar.dismiss();
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.autoUpdatePHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }

            }
        }
        else if (tag == Constants.footerLogoTag) {
            try {


                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.footerLogoJson, Constants.JSON_ARRAY_RESULT);
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (res.length > 0) {
                        LoginSharedPref.setPlatform(res[0][1]);
                        release=(res[0][2]);
//                        Picasso.get().load(res[0][0]).into(ivLogo);
//                        tvVersionNumber.setText(LoginSharedPref.getPlatform() + "_v" + BuildConfig.VERSION_NAME + " | " + getDeviceUniqueID() + "");
                    } else {

                    }
                }
            }
            catch (Exception e)
            {
                e.printStackTrace();
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.footerLogoPHP);
                    logFile.generateKeyValueLog("response", response);
                    logFile.generateKeyValueLog("exception", e.toString());
                }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }
        else if (tag == Constants.GetWebservicesTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                progressBar.dismiss();
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetWebservicesJson, Constants.JSON_ARRAY_RESULT);
                int k=0;
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    JSONArray resultArray = jsonObject.getJSONArray("result");
                    k= GetWebserviceTableAdapter.insertData(String.valueOf(resultArray));
                    if (res.length==k)
                    {
                        String list ="" ;
                        for (int x =0;x<res.length;x++){



                            if (x==res.length -1)
                                list = list + res[x][5];
                            else
                                list = list + res[x][5] +",";

                        }
                        LoginSharedPref.setWebServiceList(list);

                        Intent intent = new Intent(LoginActivity.this, NewHomeActivity.class);
                        startActivity(intent);
                        finish();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.GetWebservicesPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }
                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == ConstantsNew.loginTag) {
//            showAlertDialog("Alert", errorMessage, "OK", "", "login");
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                if(logFile != null){
                    logFile.generateHeadLineLog( ConstantsNew.loginPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            if (tag == Constants.autoUpdateTag) {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.autoUpdatePHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }

            if (tag == Constants.footerLogoTag) {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.footerLogoPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            if (tag == Constants.GetWebservicesTag) {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.GetWebservicesPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("update")) {
            if (Build.VERSION.SDK_INT > Build.VERSION_CODES.Q) {
                if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
//                    checkWriteReadPermission();
                } else {
                    checkWriteReadPermission();
                    String url = (String) supplementaryValues;
                    File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath(), "/SFA/APP_RELEASE/SFA_PRODUCT_APP.apk");
                    if (file.exists()) {
                        //instalApp();
                        pbMasterDownload.setDescription(getResources().getString(R.string.download_in_progress));
                        pbMasterDownload.setCancelable(false);
                        this.pbMasterDownload.show();

                        deleteApkFileAfterInstall(url);
                    }
//                    if (url.length() != 0) {
//                        Intent viewIntent =
//                                new Intent("android.intent.action.VIEW",
//                                        Uri.parse(url));
//                        startActivity(viewIntent);
//                    }
                    else {
//                        finish();
//                        System.exit(0);
                        downloadFile(url);

                    }

                }
            }
        }
    }

    private void deleteApkFileAfterInstall(String url) {
        try {
            final File apkFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath(), "/SFA/APP_RELEASE/SFA_PRODUCT_APP.apk");

            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (apkFile.exists()) {
                        boolean isDeleted = apkFile.delete();
                        if (isDeleted) {
                            downloadFile(url);
                            // File deleted successfully
                        } else {
                            // File deletion failed
                        }
                    } else {
                        downloadFile(url);
                        // File doesn't exist
                    }
                }
            }, 5000);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void downloadFile(String url) {
        try{
            if(!pbMasterDownload.isShowing()) {
                pbMasterDownload.setDescription(getResources().getString(R.string.download_in_progress));
                pbMasterDownload.setCancelable(false);
                this.pbMasterDownload.show();
            }

            DownloadManager downloadManager = (DownloadManager) getSystemService(DOWNLOAD_SERVICE);

            //Uri uri = Uri.parse("http://prod_portal.freshexpressint.com:90/UploadFiles/AppRelease/120.apk"); // Replace with your APK URL
            Uri uri = Uri.parse(url); // Replace with your APK URL

            DownloadManager.Request request = new DownloadManager.Request(uri);

            // Set destination path to External Public Downloads directory
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOCUMENTS, "/SFA/APP_RELEASE/SFA_PRODUCT_APP.apk");
            // Enqueue the download
            downloadId = downloadManager.enqueue(request);

            // BroadcastReceiver to handle download completion
            onComplete = new BroadcastReceiver() {
                @Override

                public void onReceive(Context context, Intent intent) {
                    try {
                        long id = intent.getLongExtra(DownloadManager.EXTRA_DOWNLOAD_ID, -1);
                        if (id == downloadId) {
                            if (pbMasterDownload != null && pbMasterDownload.isShowing())
                                pbMasterDownload.dismiss();
                            // The download with this ID is complete
                            // Perform any post-download operations here
                            instalApp();
                        } else {
                            showAlertDialog("Alert", "download failed", "OK", "", "");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (pbMasterDownload != null && pbMasterDownload.isShowing()) {
                            pbMasterDownload.dismiss();
                        }
                    }
                }
            };

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                registerReceiver(onComplete, new IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE),Context.RECEIVER_EXPORTED);

            } else {
                registerReceiver(onComplete, new IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE));

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void instalApp() {
        try {
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath(), "/SFA/APP_RELEASE/SFA_PRODUCT_APP.apk");
            Uri apkUri;
            if(file.exists()) {

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    apkUri = FileProvider.getUriForFile(this, getApplicationContext().getPackageName() + ".fileprovider", file);
                } else {
                    apkUri = Uri.fromFile(file);
                }

                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setDataAndType(apkUri, "application/vnd.android.package-archive");
                intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
//            startActivityForResult(intent, 101);
                //deleteApkFileAfterInstall();


            }
            else {
                showAlertDialog("Alert", "file not found", "OK", "", "");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public void checkWriteReadPermission() {
        if (SDK_INT >= Build.VERSION_CODES.R) {
////            try {
////                Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
////                intent.addCategory("android.intent.category.DEFAULT");
////                intent.setData(Uri.parse(String.format("package:%s",getApplicationContext().getPackageName())));
////                startActivityForResult(intent, PERMISSION_REQUEST_CODE);
////            } catch (Exception e) {
////                Intent intent = new Intent();
////                intent.setAction(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
////                startActivityForResult(intent, PERMISSION_REQUEST_CODE);
////            }
//
//        }else{
//        Dexter.withContext(this)
//                .withPermissions(Manifest.permission.READ_MEDIA_IMAGES,
//                        Manifest.permission.READ_MEDIA_VIDEO, Manifest.permission.ACCESS_FINE_LOCATION).withListener(new MultiplePermissionsListener() {
//            @Override
//            public void onPermissionsChecked(MultiplePermissionsReport multiplePermissionsReport) {
//
//                if (multiplePermissionsReport.areAllPermissionsGranted()) {
//
//                }
//                if (multiplePermissionsReport.isAnyPermissionPermanentlyDenied()) {
//                    showSettingsDialog();
//                }
//            }
//
//            @Override
//            public void onPermissionRationaleShouldBeShown(List<PermissionRequest> list, PermissionToken permissionToken) {
//                permissionToken.continuePermissionRequest();
//            }
//        }).withErrorListener(new PermissionRequestErrorListener() {
//            @Override
//            public void onError(DexterError dexterError) {
//                Toast.makeText(getApplicationContext(), "Error occurred in Permission requesting! ", Toast.LENGTH_SHORT).show();
//            }
//        }).onSameThread().check();
//        }
            PermissionHelper.requestCommonPermissions(this,
                    new MultiplePermissionsListener() {
                        @Override
                        public void onPermissionsChecked(MultiplePermissionsReport report) {

                            if (report.areAllPermissionsGranted()) {

                            }
                            if (report.isAnyPermissionPermanentlyDenied()) {
                                showSettingsDialog();
                            }
                        }

                        @Override
                        public void onPermissionRationaleShouldBeShown(
                                List<PermissionRequest> requests, PermissionToken token) {
                            token.continuePermissionRequest();
                        }
                    },
                    new PermissionRequestErrorListener() {
                        @Override
                        public void onError(DexterError error) {
                            Toast.makeText(getApplicationContext(), getResources().getString(R.string.Error_occurred_in_Permission_requesting), Toast.LENGTH_SHORT).show();

                        }
                    });


        }
    }

    private void showSettingsDialog() {
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Need Permissions");
            builder.setMessage("This app needs permission to use this feature. You can grant them in app settings.");
            builder.setPositiveButton("GOTO SETTINGS", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.cancel();
                    openSettings();
                }
            });
            builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.cancel();
                }
            });
            builder.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void openSettings() {
        try {
            Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            Uri uri = Uri.fromParts("package", getPackageName(), null);
            intent.setData(uri);
            startActivityForResult(intent, 1001);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        switch (requestCode) {
            case PERMISSION_REQUEST_CODE:
                if (grantResults.length > 0) {

                    boolean READ_EXTERNAL_STORAGE = grantResults[0] == PackageManager.PERMISSION_GRANTED;
                    boolean WRITE_EXTERNAL_STORAGE = grantResults[1] == PackageManager.PERMISSION_GRANTED;

                    if (READ_EXTERNAL_STORAGE && WRITE_EXTERNAL_STORAGE) {
                        // perform action when allow permission success
                    } else {
                        AlertDialog.Builder builder = new AlertDialog.Builder(this);
                        builder.setTitle("Need Permissions");
                        builder.setMessage("This app needs permission to use this feature. You can grant them in app settings.");
                        builder.setPositiveButton("Ask permission Again", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                                checkWriteReadPermission();
                            }
                        });
                        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        });
                        builder.show();
                        Toast.makeText(this, "Allow permission for storage access!", Toast.LENGTH_SHORT).show();
                    }
                }
                break;
        }
    }

    public String getDeviceUniqueID() {
        try {
            String device_unique_id = Settings.Secure.getString(getContentResolver(),
                    Settings.Secure.ANDROID_ID);
            return device_unique_id;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
    public void checkWriteReadPermissionBelowSdk33() {
//        if (SDK_INT >= Build.VERSION_CODES.R) {
////            try {
////                Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
////                intent.addCategory("android.intent.category.DEFAULT");
////                intent.setData(Uri.parse(String.format("package:%s",getApplicationContext().getPackageName())));
////                startActivityForResult(intent, PERMISSION_REQUEST_CODE);
////            } catch (Exception e) {
////                Intent intent = new Intent();
////                intent.setAction(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
////                startActivityForResult(intent, PERMISSION_REQUEST_CODE);
////            }
//
//        }else{
        Dexter.withContext(this).withPermissions(Manifest.permission.READ_MEDIA_IMAGES, Manifest.permission.READ_PHONE_STATE).withListener(new MultiplePermissionsListener() {
            @Override
            public void onPermissionsChecked(MultiplePermissionsReport multiplePermissionsReport) {

                if (multiplePermissionsReport.areAllPermissionsGranted()) {

                }
                if (multiplePermissionsReport.isAnyPermissionPermanentlyDenied()) {
                    showSettingsDialog();
                }
            }

            @Override
            public void onPermissionRationaleShouldBeShown(List<PermissionRequest> list, PermissionToken permissionToken) {
                permissionToken.continuePermissionRequest();
            }
        }).withErrorListener(new PermissionRequestErrorListener() {
            @Override
            public void onError(DexterError dexterError) {
                Toast.makeText(getApplicationContext(), "Error occurred in Permission requesting! ", Toast.LENGTH_SHORT).show();
            }
        }).onSameThread().check();
//        }

    }

}