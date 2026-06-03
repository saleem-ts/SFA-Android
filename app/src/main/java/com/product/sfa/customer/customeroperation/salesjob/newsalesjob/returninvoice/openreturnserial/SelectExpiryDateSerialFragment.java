package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnserial;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch.ReturnBatchListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.Calendar;
import java.util.Locale;


public class SelectExpiryDateSerialFragment extends DialogFragmentChild implements DatePickerDialog.OnDateSetListener, CustomAlertDialogOld.OnAlertButtonClickListeners {

    Button btnCancel, btnConfirm;
    View view;
    TextView tv_confirm, tvComments;
    EditText etSerialNo;
    String itemId,retUom,cusId,reqNumber,requestId,PageName,retType,weighingItem;
    LanguageManager languageManager;
    ReturnBatchListener listener;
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
        super.onDestroy();

    }

    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        TempOpenReturnBatchTableAdapter.init(getContext());
        SalesTransactionHeaderTableAdapter.init(getContext());
        RouteItemsTableAdapter.init(getContext());

        view = inflater.inflate(R.layout.fragment_select_expiry_date_serial, container, false);
        try {
            Bundle bundle = getArguments();
            itemId = bundle.getString("itemId", "");
            retUom = bundle.getString("retUom", "");
            cusId = bundle.getString("cusId", "");
            requestId = bundle.getString("requestId", "");
            reqNumber = bundle.getString("requestNumber", "");
            PageName = bundle.getString("PageName", "");
            retType = bundle.getString("retType", "");
            weighingItem = bundle.getString("weighingItem", "");
            btnCancel = view.findViewById(R.id.btn_cancel_batch);
            btnConfirm = view.findViewById(R.id.btn_confirm_batch);
            tv_confirm = view.findViewById(R.id.tv_confirm);
            etSerialNo = view.findViewById(R.id.et_serial_number);

            btnConfirm.setOnClickListener(view -> {

                if (!etSerialNo.getText().toString().equals("")) {
                    String batchNo;
                    batchNo = TempOpenReturnBatchTableAdapter.IsSerialNumberExits(itemId, etSerialNo.getText().toString(), "S");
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "");
        }
//        ivCalendar.setOnClickListener(v -> {
//            showDatePickerDialog();
//        });
//        tvSelectDate.setOnClickListener(v -> {
//            showDatePickerDialog();
//        });

        return view;
    }

    private void saveData() {
        try {
            String batchNumber = "";
            String invoiceNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
            if (PageName.equals("GR")) {
                invoiceNumber = invoiceNumber.replace("INV", "GCR");
            } else {
                invoiceNumber = invoiceNumber.replace("INV", "BCR");
            }
            BatchArrayListInvoice list = new BatchArrayListInvoice();
            list.setBatch_Date("");
            list.setBatchQty("1");
            list.setItemId(itemId);
            list.setBatch_Code(etSerialNo.getText().toString());
            list.setCusID(cusId);
            list.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(itemId));
            list.setSalesNumber(invoiceNumber);
            list.setRequestNumber("");
            list.setDelQty("0");
            list.setRetType("SC");
            list.setDelQty("0");
            list.setSpec("S");
            list.setChecked("Y");
            list.setCld_clr_id("");
            list.setReqId(requestId);
            list.setPageRetType(PageName);
            list.setBatchFlag("N");
            list.setWeighingItem(weighingItem);
            TempOpenReturnBatchTableAdapter.insertOpenAllBatchData(list);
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