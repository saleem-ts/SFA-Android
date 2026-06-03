package com.product.sfa.customer.customeroperation.salesjob.scheduleretutnserial;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch.ReturnBatchListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempScheduledReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.Calendar;
import java.util.Locale;



public class SCSerialFragment extends DialogFragmentChild implements DatePickerDialog.OnDateSetListener, CustomAlertDialogOld.OnAlertButtonClickListeners {

    Button btnCancel, btnConfirm;
    View view;
    TextView tv_confirm, tvComments;
    EditText etSerialNo;
    //    GODetailsOpListener listener;
    String isPage,itemId,retUom,retQty,cusId,requestNumber,retType,requestId,PageName,TransType;
    String remark;
    LanguageManager languageManager;
    ReturnBatchListener listener;

    //  RemarkDialogFragmentListener listeners;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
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

        view = inflater.inflate(R.layout.fragment_s_c_serial, container, false);
        try {
            TempScheduledReturnBatchTableAdapter.init(getContext());
            TempSerialReturnTableAdapter.init(getContext());
            RouteItemsTableAdapter.init(getContext());
            Bundle bundle = getArguments();
            itemId = bundle.getString("itemId", "");
            retUom = bundle.getString("retUom", "");
            cusId = bundle.getString("cusId", "");
            requestNumber = bundle.getString("requestNumber", "");
            retType = bundle.getString("retType", "");
            requestId = bundle.getString("requestId", "");
            PageName = bundle.getString("PageName", "");
            TransType = bundle.getString("TransType", "");
            btnCancel = view.findViewById(R.id.btn_cancel_batch);
            btnConfirm = view.findViewById(R.id.btn_confirm_batch);
            tv_confirm = view.findViewById(R.id.tv_confirm);
            etSerialNo = view.findViewById(R.id.et_serial_number);

            btnConfirm.setOnClickListener(view -> {
                //listeners.OnClickConfirmButton(etComments.getText().toString(), isPage);
                //  listener.saveData(etComments.getText().toString(), isPage);
                if (!etSerialNo.getText().toString().equals("")) {
                    String batchNo;
                    batchNo = TempScheduledReturnBatchTableAdapter.IsSerialNumberExits(itemId, etSerialNo.getText().toString(), "S");
                    if (batchNo.equals("")) {
                        saveData();
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.This_serial_is_already_added), getResources().getString(R.string.ok), "", "");

                    }

                } else {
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "");

        }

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
        try {
            BatchArrayList list = new BatchArrayList();
            list.setBatch_Date("");
            list.setBatchQty("1");
            list.setItemId(itemId);
            list.setRequestNumber(requestNumber);
            list.setDelQty("0");
            list.setSpec("S");
            list.setChecked("Y");
            list.setItemId(itemId);
            list.setBatch_Code(etSerialNo.getText().toString());
            list.setCusID(cusId);
            list.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(itemId));
            list.setSalesNumber("");
            list.setDelQty("0");
            list.setRetType("SC");
            list.setDelQty("0");
            list.setCld_clr_id("");
            list.setReqId(requestId);
            list.setSlbSalId("0");
            list.setSalId("0");
            list.setBatchFlag("N");
            list.setPageRetType(PageName);
            list.setTransType(TransType);
            list.setAdd_status("N");
            TempScheduledReturnBatchTableAdapter.insertAllBatchData(list);
            TempSerialReturnTableAdapter.insertAllSerailDataScheduled(list);
            listener.confirmData();
            dismiss();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "");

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
        new CustomAlertDialogOld.Builder()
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