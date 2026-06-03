package com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;


import androidx.cardview.widget.CardView;
import androidx.fragment.app.DialogFragment;

import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempScheduledReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.Calendar;
import java.util.Locale;


public class SelectExpDateFragmentReturnQty extends DialogFragmentChild implements DatePickerDialog.OnDateSetListener, CustomAlertDialogOld.OnAlertButtonClickListeners {

    Button btnCancel, btnConfirm;
    View view;
    TextView tv_confirm,tvComments,tvSelectDate;
    EditText etBatchNumber;
    //    GODetailsOpListener listener;
    String isPage,HUom,cusId,isWeighing="";
    String PageName,itemId,requestNumber,requestId,TransType;
    CardView cvCalendar;
    LanguageManager languageManager;
    EditText etAdjQty;
    RelativeLayout rlPlus,rlMinus;
    ReturnBatchListener listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);

        languageManager = new LanguageManager(context);
        //     listener = (GODetailsOpListener) context;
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

        //view = inflater.inflate(R.layout.dialog_fragment_remark, container, false);
        try {
            ReturnBatchDataTableAdapter.init(getContext());
            SalesTransactionHeaderTableAdapter.init(getContext());
            TempScheduledReturnBatchTableAdapter.init(getContext());
            RouteItemsSelUOMTableAdapter.init(getContext());
            view = inflater.inflate(R.layout.fragment_select_exp_date_return_qty, container, false);
            Bundle bundle = getArguments();
            itemId = bundle.getString("itemId", "");
            HUom = bundle.getString("HUom", "");
            cusId = bundle.getString("cusId", "");
            isWeighing = bundle.getString("isWeighing", "");
            requestNumber = bundle.getString("requestNumber", "");
            requestId = bundle.getString("requestId", "");
            PageName = bundle.getString("PageName", "");
            TransType = bundle.getString("TransType", "");
            btnCancel = view.findViewById(R.id.btn_cancel_batch);
            btnConfirm = view.findViewById(R.id.btn_confirm_batch);
            tv_confirm = view.findViewById(R.id.tv_confirm);
            etBatchNumber = view.findViewById(R.id.et_Enter_Batch_Number);

            btnConfirm.setOnClickListener(view -> {

                if (tvSelectDate.getText().toString().equals("")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_expiry_date), getResources().getString(R.string.ok), "", "", "");
                } else if (safeParseDouble(etAdjQty.getText().toString()) <= 0) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Returnquantity_must_be_greater_than_zero), getResources().getString(R.string.ok), "", "", "");
                } else {
                    String batchNo;
                    batchNo = TempScheduledReturnBatchTableAdapter.IsSerialNumberExits(itemId, etBatchNumber.getText().toString(), "Y");
                    if (batchNo.equals("")) {
                        saveData();
                        dismiss();
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.This_batch_is_already_added), getResources().getString(R.string.ok), "", "", "");

                    }
                }
            });
            setCancelable(false);
            btnCancel.setOnClickListener(view -> dismiss());

            tvSelectDate = view.findViewById(R.id.tv_date_picker);
            cvCalendar = view.findViewById(R.id.cv_start_date);
            cvCalendar.setOnClickListener(v -> {
                showDatePickerDialog();
            });
            tvSelectDate.setOnClickListener(v -> {
                showDatePickerDialog();
            });
            rlPlus = view.findViewById(R.id.rl_adj_plus_fragment);
            rlMinus = view.findViewById(R.id.rl_adj_minus);
            etAdjQty = view.findViewById(R.id.et_minus_adj_fragment);
            if (isWeighing.equals("Y")) {
                etAdjQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                etAdjQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);

            } else {
                etAdjQty.setInputType(InputType.TYPE_CLASS_NUMBER);
//            etAdjQty.setInputType(InputType.TYPE_CLASS_NUMBER);
//            etAdjQty.setInputType(InputType.TYPE_CLASS_NUMBER);
//            etAdjQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            }
            String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, HUom);
            rlPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        if (etAdjQty.getText().length() > 0) {
                            if (isWeighing.equals("Y")) {
                                double val = safeParseDouble(etAdjQty.getText().toString());
                                val = val + 1;
                                etAdjQty.setText(String.valueOf(val));
                                etAdjQty.setSelection(etAdjQty.getText().length());
                            } else {
                                int val = Integer.parseInt(etAdjQty.getText().toString());
                                val = val + 1;
                                etAdjQty.setText(String.valueOf(val));
                                etAdjQty.setSelection(etAdjQty.getText().length());
                            }

                        } else {
                            etAdjQty.setText("0");

                        }

                    }
                }
            });
            rlMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        if (etAdjQty.getText().length() > 0) {
                            if (isWeighing.equals("Y")) {

                                if (safeParseDouble(etAdjQty.getText().toString().trim()) != 0) {
                                    double val = safeParseDouble(etAdjQty.getText().toString());
                                    val = val - 1;
                                    etAdjQty.setText(String.valueOf(val));
                                    etAdjQty.setSelection(etAdjQty.getText().length());
                                }
                            } else {
                                if (Integer.parseInt(etAdjQty.getText().toString().trim()) != 0) {
                                    int val = Integer.parseInt(etAdjQty.getText().toString());
                                    val = val - 1;
                                    etAdjQty.setText(String.valueOf(val));
                                    etAdjQty.setSelection(etAdjQty.getText().length());
                                }
                            }
                        } else {
                            etAdjQty.setText("0");
                        }
                    }
                }
            });

            etAdjQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                }

                @Override
                public void afterTextChanged(Editable s) {
                    String input = s.toString();

                    // Remove leading zeroes if there are additional digits
                    if (input.startsWith("0") && input.length() > 1) {
                        etAdjQty.setText(input.replaceFirst("^0+", ""));
                        etAdjQty.setSelection(etAdjQty.getText().length()); // Move cursor to end
                    }
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

        }

        return view;
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
                .with(getContext())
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

    private void saveData() {
        try {
            String batchNumber = "BT" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
            if (etBatchNumber.getText().toString().equals("")) {
                batchNumber = "BT" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
            } else {
                batchNumber = etBatchNumber.getText().toString();
            }
            String invoiceNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
            if (PageName.equals("GR")) {
                invoiceNumber = invoiceNumber.replace("INV", "GCR");
            } else {
                invoiceNumber = invoiceNumber.replace("INV", "BCR");
            }
            BatchArrayList list = new BatchArrayList();
//        list.setBatch_Date(tvSelectDate.getText().toString());
            DateTimeModel model2 = new DateTimeModel();
            model2.setValue(tvSelectDate.getText().toString());
            model2.setFromFormat(DateTimeModel.DD_M_YYYY);
            model2.setToFormat(DateTimeModel.DDMMMYYYY);
            String date = DateTimeUtils.parseTwoDateFormats(model2);
            list.setBatch_Date(date);
            list.setSalesNumber(invoiceNumber);
            list.setBatchQty(etAdjQty.getText().toString());
            list.setBatch_Uom(HUom);
            list.setItemId(itemId);
            list.setBatch_Code(batchNumber);
            list.setCusID(cusId);
            list.setRequestNumber(requestNumber);
            list.setRetType("SC");
            list.setDelQty("0");
            list.setSpec("Y");
            list.setChecked("N");
            list.setCld_clr_id("");
            list.setReqId(requestId);
            list.setPageRetType(PageName);
            list.setTransType(TransType);
            list.setSlbSalId("0");
            list.setSalId("0");
            TempScheduledReturnBatchTableAdapter.insertAllBatchData(list);
            listener.confirmData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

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
//        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());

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

        String date = + dayOfMonth + "-" + (month+1) + "-" + year;
        tvSelectDate.setText(date);
//                DateTimeModel model3 = new DateTimeModel();
//                model3.setValue(date);
//                model3.setFromFormat(DateTimeModel.DDMMYYYY);
//                model3.setToFormat(DateTimeModel.DDMMMYYYY);
//                dateDel = DateTimeUtils.parseTwoDateFormats(model3);
//                flag=1;
//                deliveryHistoryAdapter.upDateList(filter(dateDel,spinner));
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public interface RemarkDialogFragmentListener{
        void OnClickConfirmButton(String remark,String flag);
    }
    private double safeParseDouble(String value) {
        if (value == null) return 0.0;
        value = value.trim();

        if (value.isEmpty() || value.equals(".") || value.equals("-")) {
            return 0.0;
        }

        try {
            return Double.parseDouble(value);
        } catch (Exception e) {
            return 0.0;
        }
    }
}