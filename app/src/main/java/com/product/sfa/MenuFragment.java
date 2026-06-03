package com.product.sfa;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.transferInHeaderTag;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
//import androidx.annotation.NonNull;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

public class MenuFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    TextView tvUser,tvTestPrint, tvRouteId, tvManualDownload, tvLogFileUpload, tvLogout, tvVersion, tvDeviceId,tvProcessComplete, tvSettings,
            tvPendingUplod,tvRouteDetails, tvImportDatabase;
    ImageView ivClose;
    View view;
    RelativeLayout rldatabaseImportDiv1;
    Context mContext;
    HomeMenuListeners listeners;
    LanguageManager languageManager;
    String pkeyVantovan = "0";
    String pKeyInVanToVan = "0";
    public ProgressBar progressBar;
    private Object Context;

    @Override
    public void onAttach( Context context) {
        super.onAttach(context);
        TransferOutHeaderTableAdapter.init(context);
        TransferInHeaderTableAdapter.init(context);
        this.mContext = context;
        this.listeners = (HomeMenuListeners) context;
        languageManager = new LanguageManager(mContext);
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                // set "origin" to top left corner, so to speak
                window.setGravity(Gravity.TOP | Gravity.START);
                window.setBackgroundDrawableResource(android.R.color.transparent);
            }
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_menu_new, container, false);

        ivClose = view.findViewById(R.id.iv_close_menu_fragment);
//        tvUser = view.findViewById(R.id.tv_about_menu_fragment);
//        tvRouteId = view.findViewById(R.id.tv_id_about_menu_fragment);
        tvManualDownload = view.findViewById(R.id.tv_manual_downloading_menu_fragment);
        tvLogFileUpload = view.findViewById(R.id.tv_log_file_upload_menu_fragment);
//        tvImportDatabase = view.findViewById(R.id.tv_import_database_menu_fragment);
        tvLogout = view.findViewById(R.id.tv_logout_menu_fragment);
        tvSettings = view.findViewById(R.id.tv_settings_menu_fragment);
        //tvTestPrint = view.findViewById(R.id.tv_test_print_menu_fragment);
        tvPendingUplod = view.findViewById(R.id.tv_pending_upload_menu_fragment);
        tvProcessComplete = view.findViewById(R.id.tv_app_process_complete_menu_fragment);
//        tvRouteDetails = view.findViewById(R.id.tv_rouedetails_downloading_menu_fragment);
//        rldatabaseImportDiv1 = view.findViewById(R.id.rel_divider_two_menu_fragment);
        progressBar=new ProgressBar(mContext);
//          tvVersion = view.findViewById(R.id.tv_version_menu_fragment);
//          tvDeviceId = view.findViewById(R.id.tv_device_id_menu_fragment);
//          tvDeviceId.setText(getDeviceUniqueID());
//          tvVersion.setText("v" + BuildConfig.VERSION_NAME);
//        tvRouteId.setText(LoginSharedPref.getRouteCode());
//        if (languageManager.getLang().equals("en")) {
//            tvUser.setText(LoginSharedPref.getUserName());
//        } else {
//            tvUser.setText(LoginSharedPref.getUsrArabicName());
//        }
        pkeyVantovan = TransferOutHeaderTableAdapter.getSingleCheckStatus();
        pKeyInVanToVan = TransferInHeaderTableAdapter.getSingleCheckStatus();
        if (StartEndDayProcessSharedPref.getIsStartDay()) {
            if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                tvManualDownload.setAlpha(0.3f);
                tvManualDownload.setEnabled(false);
                tvPendingUplod.setAlpha(0.3f);
                tvPendingUplod.setEnabled(false);
                tvProcessComplete.setAlpha(0.3f);
                tvProcessComplete.setEnabled(false);
//                tvImportDatabase.setAlpha(0.3f);
//                tvImportDatabase.setEnabled(false);
               // tvTestPrint.setAlpha(0.3f);
               // tvTestPrint.setEnabled(false);
            }else {
                tvManualDownload.setAlpha(1f);
                tvManualDownload.setEnabled(true);
                tvPendingUplod.setAlpha(1f);
                tvPendingUplod.setEnabled(true);
                tvProcessComplete.setAlpha(1f);
                tvProcessComplete.setEnabled(true);
//                tvImportDatabase.setAlpha(1f);
//                tvImportDatabase.setEnabled(true);
               // tvTestPrint.setAlpha(1f);
                //tvTestPrint.setEnabled(true);

            }
//            tvManualDownload.setAlpha(1f);
//            tvManualDownload.setEnabled(true);
//            tvPendingUplod.setAlpha(1f);
//            tvPendingUplod.setEnabled(true);
//            tvLogFileUpload.setAlpha(1f);
//            tvLogFileUpload.setEnabled(true);
            if (!StartEndDayProcessSharedPref.getAppProcessComplete()) {
                tvProcessComplete.setAlpha(1f);
                tvProcessComplete.setEnabled(true);
            }
            else
            {
                tvProcessComplete.setAlpha(0.3f);
                tvProcessComplete.setEnabled(false);
            }

        } else {
            tvManualDownload.setAlpha(0.3f);
            tvManualDownload.setEnabled(false);
            tvPendingUplod.setAlpha(0.3f);
            tvPendingUplod.setEnabled(false);
            tvLogFileUpload.setAlpha(0.3f);
            tvLogFileUpload.setEnabled(false);
            tvProcessComplete.setAlpha(0.3f);
            tvProcessComplete.setEnabled(false);
//            tvImportDatabase.setAlpha(0.3f);
//            tvImportDatabase.setEnabled(false);
         //   tvTestPrint.setAlpha(0.3f);
           // tvTestPrint.setEnabled(false);

        }

        if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
            tvManualDownload.setAlpha(0.3f);
            tvManualDownload.setEnabled(false);

        }
//        if(LoginSharedPref.getRotImportDatabase().equals("Y")) {
//            rldatabaseImportDiv1.setVisibility(View.VISIBLE);
//            tvImportDatabase.setVisibility(View.VISIBLE);
//        }
//        else{
//            rldatabaseImportDiv1.setVisibility(View.GONE);
//            tvImportDatabase.setVisibility(View.GONE);
//        }

        listeners();
      //  callTransferInHeaderPhp();
        return view;
    }

    private void listeners() {
        ivClose.setOnClickListener(v -> dismiss());
        tvManualDownload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
                CheckNetworkStatus status = new CheckNetworkStatus(getContext());
                if (status.isConnected() != null) {
                    callTransferInHeaderPhp("manualDownLoading");
                }
                else{
                    dismiss();
                    listeners.manualDownload();
                }

            }
        });
        tvLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
                listeners.logoutMethod();
            }
        });
        tvLogFileUpload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
                listeners.logDbFileUpload();
            }
        });
//        tvImportDatabase.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                dismiss();
//                listeners.ImportDatabase();
//            }
//        });

        tvSettings.setOnClickListener(v -> {
//            Intent intent = new Intent(mContext.getApplicationContext(), SettingsActivity.class);
//            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//            intent.putExtra("Exit",true);
//            startActivity(intent);
            dismiss();
            listeners.opnSettings();
        });
//        tvTestPrint.setOnClickListener(v -> {
//            dismiss();
//            listeners.testPrint();
//        });
        tvPendingUplod.setOnClickListener(v -> {
            dismiss();
                CheckNetworkStatus status = new CheckNetworkStatus(getContext());
                if (status.isConnected() != null) {
                    callTransferInHeaderPhp("PendingUpload");
                }
                else {
                    dismiss();
                    listeners.pendinUpload();
                }
        });
        tvProcessComplete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
                CheckNetworkStatus status = new CheckNetworkStatus(getContext());
                if (status.isConnected() != null) {
                    callTransferInHeaderPhp("ProcessComplete");
                }
                else{
                    dismiss();
                    listeners.processComplete();
                }

            }
        });
//        tvRouteDetails.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                dismiss();
//                listeners.routeDetails();
//            }
//        });

    }


    private void callTransferInHeaderPhp(String Type) {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing() && progressBar!=null) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URL + Constants.transferInHeaderPHP)
                    .setTag(transferInHeaderTag)
                    .setListener(this)
                    .setKeys(Constants.transferInHeaderKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),getString(R.string.datakey)})
                    .setLogfile(true)
                    .setSupplementary(Type)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", "",null);
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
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
        if(tag == transferInHeaderTag){
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if(supplementary.equals("manualDownLoading")){
                    dismiss();
                    listeners.manualDownload();
                }
                else if(supplementary.equals("PendingUpload")){
                    dismiss();
                    listeners.pendinUpload();
                }
                else if(supplementary.equals("ProcessComplete")){
                    dismiss();
                    listeners.processComplete();
                }
                tvManualDownload.setAlpha(1f);
                tvManualDownload.setEnabled(true);
                tvPendingUplod.setAlpha(1f);
                tvPendingUplod.setEnabled(true);
                tvProcessComplete.setAlpha(1f);
                tvProcessComplete.setEnabled(true);
              //  tvTestPrint.setAlpha(1f);
               // tvTestPrint.setEnabled(true);
            } else {

                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.transferInHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {

                    for (int i = 0; i < res.length; i++) {
                        if (res[i][2].equals("IN") || res[i][2].equals("RC") || res[i][2].equals("SR"))
                        {
                            pKeyInVanToVan = "1";
                        }
                    }
                    if(pKeyInVanToVan.equals("0")){
                        tvManualDownload.setAlpha(1f);
                        tvManualDownload.setEnabled(true);
                        tvPendingUplod.setAlpha(1f);
                        tvPendingUplod.setEnabled(true);
                        tvProcessComplete.setAlpha(1f);
                        tvProcessComplete.setEnabled(true);
                       // tvTestPrint.setAlpha(1f);
                        //tvTestPrint.setEnabled(true);
                        if(supplementary.equals("manualDownLoading")){
                            listeners.manualDownload();
                        }
                        else if(supplementary.equals("PendingUpload")){
                            listeners.pendinUpload();
                        }
                        else if(supplementary.equals("ProcessComplete")){
                            listeners.processComplete();
                        }


                    }else{
                        if (progressBar != null && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_an_transfer_in_request),
                                getResources().getString(R.string.ok),"", "",null);
                    }

                }else {
                    if(supplementary.equals("manualDownLoading")){
                        listeners.manualDownload();
                    }
                    else if(supplementary.equals("PendingUpload")){
                        listeners.pendinUpload();
                    }
                    else if(supplementary.equals("ProcessComplete")){
                        listeners.processComplete();
                    }
                    tvManualDownload.setAlpha(1f);
                    tvManualDownload.setEnabled(true);
                    tvPendingUplod.setAlpha(1f);
                    tvPendingUplod.setEnabled(true);
                    tvProcessComplete.setAlpha(1f);
                    tvProcessComplete.setEnabled(true);
                  //  tvTestPrint.setAlpha(1f);
                   // tvTestPrint.setEnabled(true);

                }
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }


        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.transferInHeaderTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.transferInHeaderTag, null);
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.setCancelable(true);
                    progressBar.dismiss();
                }
            }
            break;

        }
    }
}