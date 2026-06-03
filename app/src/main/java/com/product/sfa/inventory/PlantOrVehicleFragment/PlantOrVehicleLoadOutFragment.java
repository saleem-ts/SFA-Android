package com.product.sfa.inventory.PlantOrVehicleFragment;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;

import android.widget.LinearLayout;

import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;


import com.product.sfa.R;
import com.product.sfa.inventory.loadout.LoadOutActivity;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;


public class PlantOrVehicleLoadOutFragment extends DialogFragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {

    Context mContext;
    RelativeLayout rlVehNumber;
    RadioButton rBtnPlant, rBtnVehicle;
    LinearLayout llPlant, llVehicle;
    Button btnCancel, btnConfirm;
    private LogFile logFile;
    Spinner spDriverList;
    ArrayList<SpinnerDataModel> list = new ArrayList<>();
    SpinnerAdapter adapter;
    String empID;
    ProgressBar progressBar;
    View view;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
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
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_plant_or_vehicle_load_out, container, false);
        if (logFile == null)
            logFile = new LogFile(mContext);
        Bundle bundle = getArguments();
        Loggable.d("BundleData : " + bundle.getString("pageType"));
        empID = bundle.getString("empID");

        rlVehNumber = view.findViewById(R.id.rl_vehicle_number);
        spDriverList = view.findViewById(R.id.sp_employee_Code);
        rBtnPlant = view.findViewById(R.id.rbtn_plant);
        rBtnVehicle = view.findViewById(R.id.rbtn_veh);
        llPlant = view.findViewById(R.id.ll_radio_plant);
        llVehicle = view.findViewById(R.id.ll_radio_vehicle);
        btnCancel = view.findViewById(R.id.btn_cancel);
        btnConfirm = view.findViewById(R.id.btn_confirm);
        progressBar = new ProgressBar(getActivity());
        if (rBtnPlant.isChecked()) {
            initPlant();
        } else {
            initVehicle();
        }
        llPlant.setOnClickListener(view -> {
            initPlant();
        });
        llVehicle.setOnClickListener(view -> {
            initVehicle();
        });
        rBtnVehicle.setOnClickListener(view -> {
            initVehicle();
        });
        rBtnPlant.setOnClickListener(view -> {
            initPlant();
        });
        btnConfirm.setOnClickListener(view -> {
            if (rBtnVehicle.isChecked() && !isEmpSelected()) {
                customToastCall("Select Emp from list", false, 0);
            } else {
                // Proceed to next page
                Intent intent = new Intent(mContext.getApplicationContext(), LoadOutActivity.class);
                intent.putExtra("EXIT", true);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                intent.putExtra("empID", empID);
                intent.putExtra("intentFlag", "after");
                if (rBtnVehicle.isChecked()) {
                    intent.putExtra("loadOutType", "V");
                    intent.putExtra("driverID", getSelectedEmpId());
                } else {
                    intent.putExtra("loadOutType", "P");
                    intent.putExtra("driverID", "");
                }
                startActivity(intent);
                dismiss();
            }
        });
        btnCancel.setOnClickListener(view -> {
            dismiss();
        });
        return view;
    }

    private void setSpinnerDriverList() {

        //driverDummyData();
        CheckNetworkStatus status = new CheckNetworkStatus(getContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            driverListCallPhp();
        } else {
            showAlertDialog("Alert", "No internet connection",
                    "Try again", "Discard", Constants.UserListTag, null);
        }

        adapter = new SpinnerAdapter(getContext(), list);
        spDriverList.setAdapter(adapter);
    }

    private void initVehicle() {
        setSpinnerDriverList();
        rlVehNumber.setVisibility(View.VISIBLE);
        rBtnVehicle.setChecked(true);
        rBtnPlant.setChecked(false);
    }

    private void initPlant() {
        rlVehNumber.setVisibility(View.GONE);
        rBtnVehicle.setChecked(false);
        rBtnPlant.setChecked(true);
    }

    private String getSelectedEmpId() {
        Integer pos = spDriverList.getSelectedItemPosition();
        return list.get(pos).getId();
    }

    private boolean isEmpSelected() {
        Integer pos = spDriverList.getSelectedItemPosition();
        return (pos > -1);
    }

    private void driverDummyData() {
        String[] names = {"Driver1", "Driver2", "Driver3"};
        for (int i = 0; i < names.length; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(names[i]);
            model.setId("" + i);
            list.add(model);
        }
        adapter.notifyDataSetChanged();
    }

    private void driverListCallPhp() {
        Loggable.d("URL:" + Constants.DriverListPHP);
        new CustomVolleyRequest.Builder()
                .with(mContext)
                .setUrl(URL + Constants.DriverListPHP)
                .setKeys(Constants.DriverListRequestKeys)
                .setValues(new String[]{getString(R.string.datakey)})
                .setTag(Constants.DriverListTag)
                .setListener(this)
                .setLogfile(true)
                .start();
    }

    private void handleResponseDriverList(String response) {
        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.DriverListJson, Constants.JSON_ARRAY_RESULT);
        if (res.length > 0) {
            list.clear();
            for (int i = 0; i < res.length; i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                model.setName(res[i][1]);
                model.setId(res[i][0]);
                list.add(model);
            }
            adapter.notifyDataSetChanged();
        }else{
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.DriverListPHP);
                logFile.generateKeyValueLog("Response", response);

            }
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        CheckNetworkStatus status = new CheckNetworkStatus(getContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            driverListCallPhp();
        } else {
            showAlertDialog("Alert", "No internet connection",
                    "Try again", "Discard", Constants.UserListTag, null);
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.DriverListTag:
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if(logFile != null){
                        logFile.generateHeadLineLog( Constants.DriverListPHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                    Loggable.d(Constants.DriverListTag, "Response: " + (response));
                    showAlertDialog("Failed", "Sorry, we were not able to process your request. Please try again later",
                            "Try Again", "Discard", Constants.DriverListTag, null);
                } else {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    handleResponseDriverList(response);
                }
                break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.DriverListTag:
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.DriverListPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                showAlertDialog("Alert", errorMessage, "OK", "", Constants.DriverListTag, null);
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
}