package com.product.sfa.lmd.customer.customeroperation.Return;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.lmd.customer.customeroperation.Return.ApprovalDetail.ReturnBatchListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.InvoiceBatchLmdTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchLMDDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialReturnTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.Calendar;
import java.util.Locale;


public class SelectExpiryDateLmdFragment extends DialogFragmentChild implements DatePickerDialog.OnDateSetListener, CustomAlertDialog.OnAlertButtonClickListeners {

    Button btnCancel, btnConfirm;
    View view;
    TextView tv_confirm, tvComments;
    EditText etSerialNo;
    //    GODetailsOpListener listener;
    String isPage,itemId,retUom,retQty,cusId,reqNumber,trans_type;
    String remark;
    LanguageManager languageManager;
    ReturnBatchListener listener;
    Context mContext;

    //  RemarkDialogFragmentListener listeners;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(context);
        listener = (ReturnBatchListener) context;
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
    public void onDestroy() {
        //  listeners = null;
        super.onDestroy();

    }

    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
//        ReturnSerialTableAdapter.init(getContext());
        ReturnBatchLMDDataTableAdapter.init(getContext());
        InvoiceBatchLmdTableAdapter.init(getContext());
        //view = inflater.inflate(R.layout.dialog_fragment_remark, container, false);
        view = inflater.inflate(R.layout.fragment_select_expiry_date, container, false);
        //  new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_confm_parent));
        Bundle bundle = getArguments();
         itemId = bundle.getString("itemId", "");
         retUom = bundle.getString("retUom", "");
         cusId = bundle.getString("cusId", "");
         reqNumber = bundle.getString("requestNumber", "");
        trans_type = bundle.getString("trans_type", "");
//        remark = bundle.getString("remark", "");
        btnCancel = view.findViewById(R.id.btn_cancel_batch);
        btnConfirm = view.findViewById(R.id.btn_confirm_batch);
        tv_confirm = view.findViewById(R.id.tv_confirm);
        etSerialNo = view.findViewById(R.id.et_serial_number);
        //etComments = view.findViewById(R.id.et_comments);
        //tvComments = view.findViewById(R.id.et_comments);
        // etComments.setText(remark);

//        tvSelectDate = view.findViewById(R.id.tv_date_picker);
//        ivCalendar = view.findViewById(R.id.iv_calender);
        btnConfirm.setOnClickListener(view -> {
            //listeners.OnClickConfirmButton(etComments.getText().toString(), isPage);
            //  listener.saveData(etComments.getText().toString(), isPage);
            if(!etSerialNo.getText().toString().equals("")) {
                saveData();

            }
            else {
                dismiss();
            }


        });
        btnCancel.setOnClickListener(view -> dismiss());
//        ivCalendar.setOnClickListener(v -> {
//            showDatePickerDialog();
//        });
//        tvSelectDate.setOnClickListener(v -> {
//            showDatePickerDialog();
//        });

        return view;
    }

    private void saveData() {
//        String batchNumber = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
//        SerialBatchDataModel list = new SerialBatchDataModel();
//        list.setBatchDate(tvSelectDate.getText().toString());
//        list.setItemId(itemId);
//        list.setBatchCode(batchNumber);
//        list.setRetUom(retUom);
//        list.setRetQty("1");
//        list.setCusId(cusId);
//        list.setReqNumber(reqNumber);
//        ReturnSerialTableAdapter.insertAllSerialData(list);
        //String batchNumber =DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
        if(ReturnBatchLMDDataTableAdapter.IsExists(itemId,etSerialNo.getText().toString(),reqNumber)){
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.This_serial_is_already_added), getResources().getString(R.string.ok), "", "");
        }else {

            com.product.sfa.inventory.loadin.batch.BatchArrayList list = new BatchArrayList();
            list.setBatch_Date("");
            list.setBatchQty("1");
            list.setBatch_Uom(retUom);
            list.setItemId(itemId);
            list.setBatch_Code(etSerialNo.getText().toString());
            list.setCusID(cusId);
            list.setRequestNumber(reqNumber);
            list.setTransType(trans_type);
            list.setDelQty("0");
            list.setSpec("S");
            list.setChecked("Y");
            ReturnBatchLMDDataTableAdapter.insertAllBatchData(list);
            InvoiceBatchLmdTableAdapter.insertAllBatchData(list);
            TempSerialReturnTableAdapter.insertAllBatchData(list);
            listener.confirmData();
            dismiss();
        }
    }

    private void showDatePickerDialog(){

        changeLanguage("en");

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                getContext(),
                 this,
                Calendar.getInstance().get(Calendar.YEAR),
                Calendar.getInstance().get(Calendar.MONTH),
                Calendar.getInstance().get(Calendar.DAY_OF_MONTH)



        );
        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());

        datePickerDialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialog) {
                if (languageManager.getLang().equals("ar")) {
                    changeLanguage("ar");
                }
            }
        });
        datePickerDialog.setCancelable(false);
        datePickerDialog.show();
    }

    private void changeLanguage(String langCode) {
        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);
        Resources resources = this.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.locale = locale;
        configuration.setLayoutDirection(locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }



    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {

        if (languageManager.getLang().equals("ar")) {
            changeLanguage("ar");
        }

        String date = + dayOfMonth + "/" + (month+1) + "/" + year;
        //tvSelectDate.setText(date);
//                DateTimeModel model3 = new DateTimeModel();
//                model3.setValue(date);
//                model3.setFromFormat(DateTimeModel.DDMMYYYY);
//                model3.setToFormat(DateTimeModel.DDMMMYYYY);
//                dateDel = DateTimeUtils.parseTwoDateFormats(model3);
//                flag=1;
//                deliveryHistoryAdapter.upDateList(filter(dateDel,spinner));
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(getContext())
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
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