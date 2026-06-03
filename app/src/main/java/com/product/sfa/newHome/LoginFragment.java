package com.product.sfa.newHome;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.text.method.PasswordTransformationMethod;
import android.text.method.SingleLineTransformationMethod;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.product.sfa.BuildConfig;
import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutListener;
import com.product.sfa.login.LoginActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.HelperFragment1;
import com.product.sfa.startdayenddayprocess.HelperFragment2;
import com.product.sfa.startdayenddayprocess.HelperListener1;
import com.product.sfa.startdayenddayprocess.HelperListener2;
import com.product.sfa.startdayenddayprocess.StartDayArrayList;
import com.product.sfa.startdayenddayprocess.VehicleFragment;
import com.product.sfa.startdayenddayprocess.VehicleListener;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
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

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.JSON_ARRAY_RESULT;
import static com.product.sfa.utils.volley.Constants.JSON_NO_DATA;
import static com.product.sfa.utils.volley.Constants.startDayBeforeJson;
import static com.product.sfa.utils.volley.Constants.startDayBeforePHP;
import static com.product.sfa.utils.volley.Constants.startDayBeforeRequestKeys;
import static com.product.sfa.utils.volley.Constants.startDayBeforeTag;

public class LoginFragment extends DialogFragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<StartDayArrayList> checkList = new ArrayList<>();
    String device_id,version_info,release;
    RelativeLayout rlHelper,rlVehicle;
    ImageView iv_pass_show;
    Button btnStart;
    Animation fadeInAnimation;

    TextView tvVEHICLE,tvHelper1,tv_odo_meter_text,tv_cancel;

    private LogFile logFile;
    ProgressBar progressBar;

        Context mContext;
        View view;
        LanguageManager languageManager;





        public LoginFragment() {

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

            view = inflater.inflate(R.layout.fragment_login, container, false);
            getIntentData();
            cast(view);
            initData();
            action();
            return view;
        }

        private void getIntentData() {


            release = getArguments().getString("release");
        }

        @Override
        public void onDismiss(@NonNull DialogInterface dialog) {
            super.onDismiss(dialog);
        }

        private void cast(View view) {
            tvVEHICLE = view.findViewById(R.id.VEHICLE);
            tvHelper1 = view.findViewById(R.id.tvHelper1);
            tv_odo_meter_text = view.findViewById(R.id.tvRelease);

            btnStart = view.findViewById(R.id.btn_start_your_day);
            tv_cancel = view.findViewById(R.id.tv_cancel);
            rlVehicle=view.findViewById(R.id.rl_vehicle);
            rlHelper=view.findViewById(R.id.rl_helper);
            iv_pass_show = view.findViewById(R.id.iv_pass_show_start_day);
            fadeInAnimation= AnimationUtils.loadAnimation(mContext,R.anim.dim_and_restore);
            languageManager = new LanguageManager(mContext);
            if (logFile == null)
                logFile = new LogFile(mContext);
            fadeInAnimation= AnimationUtils.loadAnimation(mContext,R.anim.dim_and_restore);
            progressBar = new ProgressBar(mContext);

        }


        private void initData() {

            tvVEHICLE.setText(getDeviceUniqueID());
            tvHelper1.setText("V_"+BuildConfig.VERSION_NAME );
            tv_odo_meter_text.setText(release);
        }

        private void action() {


            btnStart.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dismiss();
                }});
            tv_cancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dismiss();
                }});


        }








    public String getDeviceUniqueID() {
        String device_unique_id = Settings.Secure.getString(mContext.getContentResolver(),
                Settings.Secure.ANDROID_ID);
        return device_unique_id;
    }



    private void FooterLogoPhpCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if ( !progressBar.isShowing() ) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URL + Constants.footerLogoPHP)
                    .setKeys(Constants.footerLogoRequestKeys)
                    .setValues(new String[]{getString(R.string.datakey)})
                    .setTag(Constants.footerLogoTag)
                    .setListener(this)
                    .setExcludePrinting("footerImage")
                    .start();
        } else {
            Toast.makeText(mContext, getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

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
    }
    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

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




    }




