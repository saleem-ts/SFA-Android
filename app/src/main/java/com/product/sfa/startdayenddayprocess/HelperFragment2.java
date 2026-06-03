package com.product.sfa.startdayenddayprocess;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Iterator;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.ConstantsNew.GetHelperPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetHelperRequestKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetHelperTag;



public class HelperFragment2 extends DialogFragment implements CustomAlertDialog.OnAlertButtonClickListeners  , CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    ProgressBar progressBar;
    Button btCancel,btConfirm;
    View view;
    Context mContext;
    Spinner serialNumberSpinner;
    SpinnerAdapter serialNumberAdapter;
    ArrayList<SpinnerDataModel> serialNumberList;
    HelperListener2 listener;
    String pos,sel;
    private LogFile logFile;
    LanguageManager languageManager;

    String reasonId;
    int spPos;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
       // this.listener = (HelperListener2) mContext;
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof HelperListener2) {
            listener = (HelperListener2) parentFragment;
        } else {
            listener = null;
            Log.w("VehicleFragment", "Parent fragment does not implement VehicleListener");
        }
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                // set "origin" to top left corner, so to speak
                window.setGravity(Gravity.CENTER | Gravity.CENTER);
                window.setBackgroundDrawableResource(android.R.color.transparent);
            }
        }
    }
    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
        if (progressBar != null && progressBar.isShowing()) {
            progressBar.dismiss();
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
       // ReasonTableAdapter.init(mContext);
        view =inflater.inflate(R.layout.fragment_helper, container, false);
        Bundle bundle = getArguments();
        if (bundle != null) {

            pos = bundle.getString("pos");
            sel = bundle.getString("sel");
//            reasonId = bundle.getString("reasonId");
        }
        if (logFile == null)
            logFile = new LogFile(mContext);
        cast(view);
        setSpinnerSerial();
        listeners();
        return view;
    }
    private void cast(View view) {
        btCancel= view.findViewById(R.id.btn_cancel_serial_number);
        btConfirm= view.findViewById(R.id.btn_confirm_serial_number);
        serialNumberList = new ArrayList<>();
        serialNumberSpinner = view.findViewById(R.id.sp_select_serial_number);
        progressBar = new ProgressBar(mContext);
        languageManager= new LanguageManager(mContext);
    }

    private void setSpinnerSerial() {

        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + GetHelperPHP)
                    .setTag(GetHelperTag)
                    .setListener(this)
                    .setKeys(GetHelperRequestKeys)
                    .setValues(new String[]{String.valueOf(Long.parseLong(LoginSharedPref.getRouteId()))})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(mContext.getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }


//        String[] sections = {"Select Reason","BE123645","BE258788","BE258789"};
//        for (int i = 0; i < 4; i++) {
//            SpinnerDataModel model = new SpinnerDataModel();
//            model.setName(sections[i]);
//            model.setId(String.valueOf(i));
//            serialNumberList.add(model);
//        }
//        serialNumberAdapter = new SpinnerAdapter(getContext(), serialNumberList);
//        serialNumberSpinner.setAdapter(serialNumberAdapter);
        int spPos = 0;
//        serialNumberSpinner.setSelection(spPos);
    }



    private void listeners() {
        btCancel.setOnClickListener(v -> {
            dismiss();
        });
        btConfirm.setOnClickListener(v -> {
            if(Integer.parseInt(serialNumberList.get(serialNumberSpinner.getSelectedItemPosition()).getId()) > 0) {
                listener.Confirm2(serialNumberList.get(serialNumberSpinner.getSelectedItemPosition()).getId(),serialNumberList.get(serialNumberSpinner.getSelectedItemPosition()).getName());
                dismiss();
            }
            else {
                showAlertDialog(getResources().getString(R.string.alert),  mContext.getResources().getString(R.string.please_select_a_helper), getResources().getString(R.string.ok), "", "", "");
            }
        });
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(mContext)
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

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetHelperTag: {
                if (response.contains(ConstantsNew.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
//                    pickingList.clear();
//                    pickingAdapter.notifyDataSetChanged();

                } else {
                    try {
                        serialNumberList.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetHelperJson,
                                ConstantsNew.JSON_ARRAY_RESULT);


                        SpinnerDataModel model = new SpinnerDataModel();
                        model.setName(mContext.getResources().getString(R.string.Select));
                        model.setId("0");
                        serialNumberList.add(model);

                        for (int i = 0; i < res.length; i++) {
                            SpinnerDataModel model1 = new SpinnerDataModel();
                            if(languageManager.getLang().equals("en"))
                                model1.setName(res[i][2]);
                            else
                                model1.setName(res[i][3]);
                            model1.setId(res[i][0]);
                            if (pos.equals(res[i][0])) {
                                spPos = i ;
                            }
//                            if (!sel.equals(res[i][0]))
                            serialNumberList.add(model1);
                        }
                        Iterator<SpinnerDataModel> iterator = serialNumberList.iterator();
                        while (iterator.hasNext()) {
                            SpinnerDataModel model2 = iterator.next();
                            if (model2.getId().equals(sel)) {
                                iterator.remove(); // Remove the item with the specified id
                            }
                        }
                        serialNumberAdapter = new SpinnerAdapter(getContext(), serialNumberList);
                        serialNumberSpinner.setAdapter(serialNumberAdapter);
                        serialNumberSpinner.setSelection((spPos));
                        progressBar.dismiss();
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(ConstantsNew.GetHelperPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(GetHelperTag)) {
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( ConstantsNew.GetHelperPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok), "", "");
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
}