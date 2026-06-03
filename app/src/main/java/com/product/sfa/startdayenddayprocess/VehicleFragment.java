package com.product.sfa.startdayenddayprocess;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.ConstantsNew.GetVehiclePHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetVehicleRequestKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetVehicleTag;


public class VehicleFragment extends DialogFragment implements
        CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    private ProgressBar progressBar;
    private Button btCancel, btConfirm;
    private Spinner serialNumberSpinner;
    private SpinnerAdapter serialNumberAdapter;
    private ArrayList<SpinnerDataModel> serialNumberList;
    private VehicleListener listener;
    private Context mContext;
    private String pos;
    private String VehicleID;
    private int sPos;
    private LogFile logFile;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        //this.listener = (VehicleListener) mContext;
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof VehicleListener) {
            listener = (VehicleListener) parentFragment;
        } else {
            listener = null;
            Log.w("VehicleFragment", "Parent fragment does not implement VehicleListener");
        }
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setGravity(Gravity.CENTER);
                window.setBackgroundDrawableResource(android.R.color.transparent);
            }
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_vehicle, container, false);

        Bundle bundle = getArguments();
        if (bundle != null) {
            pos = bundle.getString("pos");
            VehicleID = bundle.getString("VehicleID");
        }

        if (logFile == null) logFile = new LogFile(mContext);

        initViews(view);
        setupListeners();
        fetchVehicleData();

        return view;
    }
    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
        if (progressBar != null && progressBar.isShowing()) {
            progressBar.dismiss();
        }
    }


    private void initViews(View view) {
        btCancel = view.findViewById(R.id.btn_cancel_serial_number);
        btConfirm = view.findViewById(R.id.btn_confirm_serial_number);
        serialNumberSpinner = view.findViewById(R.id.sp_select_serial_number);
        serialNumberList = new ArrayList<>();

        // Use ProgressDialog instead of raw ProgressBar for easier handling
       // progressBar = new ProgressBar(mContext, null);
 //       progressBar.setIndeterminate(true);
    }

    private void setupListeners() {
        btCancel.setOnClickListener(v -> dismiss());

        btConfirm.setOnClickListener(v -> {
            int selectedPosition = serialNumberSpinner.getSelectedItemPosition();
            if (selectedPosition > 0) { // 0 = "Select"
                SpinnerDataModel selected = serialNumberList.get(selectedPosition);
                if (listener != null) {
                    listener.Confirm(selected.getId(), selected.getName());
                }
                dismiss();
            } else {
                showAlertDialog(
                        getString(R.string.alert),
                        getString(R.string.please_select_a_vehicle),
                        getString(R.string.ok),
                        null,
                        null,
                        null
                );
            }
        });
    }

    private void fetchVehicleData() {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
          //  progressBar.setVisibility(View.VISIBLE);

            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + GetVehiclePHP)
                    .setTag(GetVehicleTag)
                    .setListener(this)
                    .setKeys(GetVehicleRequestKeys)
                    .setValues(new String[]{String.valueOf(Long.parseLong(LoginSharedPref.getRouteId()))})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(mContext, getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    private void showAlertDialog(String title, String description, String positiveBtn,
                                 String negativeBtn, String tag, Object supplementaryValues) {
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
        // Handle positive button click if needed
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        // Handle negative button click if needed
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values,
                                             Object tag, Object supplementary, String url) {
        if (GetVehicleTag.equals(String.valueOf(tag))) {
          //  progressBar.setVisibility(View.GONE);

            if (response.contains(ConstantsNew.JSON_NO_DATA)) return;

            try {
                int i = 0;
                serialNumberList.clear();

                String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetVehicleJson, ConstantsNew.JSON_ARRAY_RESULT);

                // Add default "Select"
                SpinnerDataModel defaultItem = new SpinnerDataModel();
                defaultItem.setName(getString(R.string.Select));
                defaultItem.setId("0");
                serialNumberList.add(defaultItem);

                for (String[] vehicle : res) {
                    SpinnerDataModel model = new SpinnerDataModel();
                    model.setId(vehicle[0]);
                    model.setName(vehicle[1] +" - "+vehicle[2]);
                    if (VehicleID.equals(vehicle[0]))
                        sPos = i + 1;
                    serialNumberList.add(model);
                    i++;
                }

                serialNumberAdapter = new SpinnerAdapter(getContext(), serialNumberList);
                serialNumberSpinner.setAdapter(serialNumberAdapter);
                serialNumberSpinner.setSelection((sPos));

            } catch (Exception e) {
                e.printStackTrace();
                if (logFile != null) {
                    logFile.generateHeadLineLog(ConstantsNew.GetVehiclePHP);
                    logFile.generateKeyValueLog("response", response);
                    logFile.generateKeyValueLog("exception", e.toString());
                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values,
                                           Object tag, Object supplementary, String url) {
        if (GetVehicleTag.equals(tag)) {
            //progressBar.setVisibility(View.GONE);
            showAlertDialog(getString(R.string.alert), getString(R.string.Start_Day_Failed),
                    getString(R.string.ok), null, null, null);

            if (logFile != null) {
                logFile.generateHeadLineLog(ConstantsNew.GetVehiclePHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
    }
}
