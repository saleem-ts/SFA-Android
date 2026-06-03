package com.product.sfa.inventory.VanToVanTransfer.batch;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.Spinner;

import androidx.fragment.app.DialogFragment;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ReasonFragment extends DialogFragment implements CustomAlertDialog.OnAlertButtonClickListeners {

    Button btCancel,btConfirm;
    View view;
    Context mContext;
    Spinner serialNumberSpinner;
    SpinnerAdapter serialNumberAdapter;
    ArrayList<SpinnerDataModel> serialNumberList;
    ReasonListener listener;
    String pos;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        this.listener = (ReasonListener) mContext;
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
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        ReasonTableAdapter.init(mContext);
        view =inflater.inflate(R.layout.fragment_reason, container, false);
        try{
        Bundle bundle = getArguments();
        if (bundle != null) {

            pos = bundle.getString("pos");
//            reasonId = bundle.getString("reasonId");
        }
        cast(view);
        setSpinnerSerial();
        listeners();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
        return view;
    }
    private void cast(View view) {
        btCancel= view.findViewById(R.id.btn_cancel_serial_number);
        btConfirm= view.findViewById(R.id.btn_confirm_serial_number);
        serialNumberList = new ArrayList<>();
        serialNumberSpinner = view.findViewById(R.id.sp_select_serial_number);
    }

    private void setSpinnerSerial() {
        try{
        int spPos = 0;
        serialNumberList.clear();
        ArrayList<SpinnerDataModel> list = ReasonTableAdapter.getAllReasonForLoadInBatch("PP");
        SpinnerDataModel model = new SpinnerDataModel();
        model.setName(getResources().getString(R.string.select_return_reason));
        model.setId("0");
        serialNumberList.add(model);
        for (int i = 0; i < list.size(); i++) {
            SpinnerDataModel model1 = new SpinnerDataModel();
            model1.setName(list.get(i).getName());
            model1.setId(list.get(i).getId());
//            if(reasonId.equals(list.get(i).getId())){
//                spPos = i + 1;
//            }
            serialNumberList.add(model1);
        }

        serialNumberAdapter = new SpinnerAdapter(getContext(), serialNumberList);
        serialNumberSpinner.setAdapter(serialNumberAdapter);
//        serialNumberSpinner.setSelection(spPos);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }



    private void listeners() {
        try{
        btCancel.setOnClickListener(v -> {
            dismiss();
        });
        btConfirm.setOnClickListener(v -> {
            if(Integer.parseInt(serialNumberList.get(serialNumberSpinner.getSelectedItemPosition()).getId()) > 0) {
                listener.reasonconfirm(serialNumberList.get(serialNumberSpinner.getSelectedItemPosition()).getId());
                dismiss();
            }
            else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
            }
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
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
}
