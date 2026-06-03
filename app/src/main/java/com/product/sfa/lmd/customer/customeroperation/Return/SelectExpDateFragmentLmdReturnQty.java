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

import androidx.fragment.app.DialogFragment;

import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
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
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch.ReturnBatchListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.InvoiceBatchLmdTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchLMDDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.Calendar;
import java.util.Locale;


public class SelectExpDateFragmentLmdReturnQty extends DialogFragment implements DatePickerDialog.OnDateSetListener,CustomAlertDialog.OnAlertButtonClickListeners {

    Button btnCancel, btnConfirm;
    View view;
    TextView tv_confirm,tvComments,tvSelectDate;
    EditText etComments;
    //    GODetailsOpListener listener;
    String isPage,HUom,cusId,isWeighing="";
    String remark,itemId,requestNumber,trans_type;
    ImageView ivCalendar;
    LanguageManager languageManager;
    EditText etAdjQty,batchNum;
    RelativeLayout rlPlus,rlMinus;
    ReturnBatchListener listener;
    private boolean isEditingAdjQty = false;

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
        try{
        //view = inflater.inflate(R.layout.dialog_fragment_remark, container, false);
        ReturnBatchLMDDataTableAdapter.init(getContext());
        InvoiceBatchLmdTableAdapter.init(getContext());
        view = inflater.inflate(R.layout.fragment_select_exp_date_return_qty, container, false);
       //  new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_confm_parent));
        Bundle bundle = getArguments();
       itemId = bundle.getString("itemId", "");
       HUom = bundle.getString("HUom", "");
       cusId = bundle.getString("cusId", "");
       isWeighing= bundle.getString("isWeighing", "");
       requestNumber = bundle.getString("requestNumber", "");
       trans_type = bundle.getString("trans_type", "");
//        remark = bundle.getString("remark", "");
        btnCancel = view.findViewById(R.id.btn_cancel_batch);
        btnConfirm = view.findViewById(R.id.btn_confirm_batch);
        tv_confirm = view.findViewById(R.id.tv_confirm);
        //etComments = view.findViewById(R.id.et_comments);
        //tvComments = view.findViewById(R.id.et_comments);
        // etComments.setText(remark);
        btnConfirm.setOnClickListener(view -> {
            //listeners.OnClickConfirmButton(etComments.getText().toString(), isPage);
            //  listener.saveData(etComments.getText().toString(), isPage);
            String s= etAdjQty.getText().toString();
           if(tvSelectDate.getText().toString().equals("")){
               showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_expiry_date), getResources().getString(R.string.ok), "", "", "");
           }
           else if(batchNum.getText().toString().equals("")){
               showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.enter_batch_number), getResources().getString(R.string.ok), "", "", "");
           }
           else if(s.equals("") || s.equals("0")){
               showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Returnquantity_must_be_greater_than_zero), getResources().getString(R.string.ok), "", "", "");
           }
           else {

               String batchNo;
               batchNo = ReturnBatchLMDDataTableAdapter.IsBatchNumberExits(itemId,batchNum.getText().toString(),requestNumber,"Y");
               if(batchNo.equals("")) {
                   saveData();
                   dismiss();
               }else {
                   showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.This_batch_is_already_added), getResources().getString(R.string.ok), "", "","");

               }
           }
        });
        setCancelable(false);
        btnCancel.setOnClickListener(view -> dismiss());

        tvSelectDate = view.findViewById(R.id.tv_date_picker);
        ivCalendar = view.findViewById(R.id.iv_calender);
        ivCalendar.setOnClickListener(v -> {
            showDatePickerDialog();
        });
        tvSelectDate.setOnClickListener(v -> {
            showDatePickerDialog();
        });
        rlPlus= view.findViewById(R.id.rl_adj_plus_fragment);
        rlMinus= view.findViewById(R.id.rl_adj_minus);
        etAdjQty= view.findViewById(R.id.et_minus_adj_fragment);
        batchNum= view.findViewById(R.id.et_Enter_Batch_Number);
        String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, HUom);
//        rlPlus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                {
//
//                    if (etAdjQty.getText().length() > 0) {
//                        if(isWeighing.equals("Y")){
//                            double val = Double.parseDouble(etAdjQty.getText().toString());
//                            val = val + Double.parseDouble(batchUomUpc);
//                            etAdjQty.setText(String.format("%.3f", val));
//                            etAdjQty.setSelection(etAdjQty.getText().length());
//                        }
//                        else {
//                            int val = Integer.parseInt(etAdjQty.getText().toString());
//                            val = val + Integer.parseInt(batchUomUpc);
//                            etAdjQty.setText(String.valueOf(val));
//                            etAdjQty.setSelection(etAdjQty.getText().length());
//                        }
//
//                    } else {
//                        etAdjQty.setText("0");
//
//                    }
//
//                }
//            }
//        });
//        rlMinus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                {
//
//                    if (etAdjQty.getText().length() > 0) {
//                        if(isWeighing.equals("Y")){
//                            if (Double.parseDouble(etAdjQty.getText().toString().trim()) != 0) {
//                                double val = Double.parseDouble(etAdjQty.getText().toString());
//                                val = val - Double.parseDouble(batchUomUpc);
//                                etAdjQty.setText(String.format("%.3f", val));
//                                etAdjQty.setSelection(etAdjQty.getText().length());
//
//                            }
//                        }
//                        else {
//                            if (Integer.parseInt(etAdjQty.getText().toString().trim()) != 0) {
//                                int val = Integer.parseInt(etAdjQty.getText().toString());
//                                val = val - Integer.parseInt(batchUomUpc);
//                                etAdjQty.setText(String.valueOf(val));
//                                etAdjQty.setSelection(etAdjQty.getText().length());
//
//                            }
//                        }
//                    } else {
//                        etAdjQty.setText("0");
//                    }
//                }
//            }
//        });
//

            rlPlus.setOnClickListener(view -> {

                String txt = etAdjQty.getText().toString().trim();
                if (txt.isEmpty() || txt.equals(".")) {
                    etAdjQty.setText("1");
                    etAdjQty.setSelection(etAdjQty.getText().length());
                    return;
                }
                if (txt.endsWith(".")) {
                    txt = txt + "0";
                }
                try {
                    if (isWeighing.equals("Y")) {
                        double val = Double.parseDouble(txt);
                        val += 1;
                        etAdjQty.setText(String.valueOf(val));
                    } else {
                        int val = Integer.parseInt(txt);
                        val += 1;
                        etAdjQty.setText(String.valueOf(val));
                    }
                    etAdjQty.setSelection(etAdjQty.getText().length());
                } catch (Exception e) {
                    e.printStackTrace();
                    etAdjQty.setText("0");
                }
            });


            rlMinus.setOnClickListener(view -> {
                String txt = etAdjQty.getText().toString().trim();
                if (txt.isEmpty() || txt.equals(".")) {
                    etAdjQty.setText("0");
                    return;
                }
                if (txt.endsWith(".")) {
                    txt = txt + "0";
                }
                try {
                    if (isWeighing.equals("Y")) {
                        double val = Double.parseDouble(txt);
                        if (val > 0) {
                            val -= 1;
                            if (val < 0) val = 0;
                            etAdjQty.setText(String.valueOf(val));
                        }
                    } else {
                        int val = Integer.parseInt(txt);
                        if (val > 0) {
                            val -= 1;
                            etAdjQty.setText(String.valueOf(val));
                        }
                    }
                    etAdjQty.setSelection(etAdjQty.getText().length());
                } catch (Exception e) {
                    e.printStackTrace();
                    etAdjQty.setText("0");
                }
            });


            etAdjQty.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (isEditingAdjQty) return;
                isEditingAdjQty = true;
                String input = s.toString();
                if (isWeighing.equals("N") && input.contains(".")) {
                    s.replace(0, s.length(), input.replace(".", ""));
                    Toast.makeText(
                            etAdjQty.getContext(),
                            "Decimal not allowed for this item",
                            Toast.LENGTH_SHORT
                    ).show();
                    isEditingAdjQty = false;
                    return;
                }
                if (input.startsWith(".")) {
                    s.replace(0, s.length(), "0" + input);
                }
                int firstDot = input.indexOf(".");
                if (firstDot != -1 && input.indexOf(".", firstDot + 1) != -1) {
                    s.replace(0, s.length(), input.substring(0, input.length() - 1));
                }
                isEditingAdjQty = false;
            }
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
        if(isWeighing.equals("Y")){
            etAdjQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            etAdjQty.setFilters(new InputFilter[]{(InputFilter) new DecimalDigitsInputFilter(true,Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))});
        } else {
            etAdjQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            etAdjQty.setFilters(new InputFilter[]{(InputFilter) new DecimalDigitsInputFilter(false,0)});
        }
        return view;
    }

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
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
        if(ReturnBatchLMDDataTableAdapter.IsExists(itemId,batchNum.getText().toString(),requestNumber)){
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.This_serial_is_already_added), getResources().getString(R.string.ok), "", "","");
        }else {
            String batchNumber = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
            com.product.sfa.inventory.loadin.batch.BatchArrayList list = new BatchArrayList();
            list.setBatch_Date(tvSelectDate.getText().toString());
            list.setBatchQty(etAdjQty.getText().toString());
            list.setBatch_Uom(HUom);
            list.setItemId(itemId);
            list.setBatch_Code(batchNum.getText().toString());
            list.setCusID(cusId);
            list.setRequestNumber(requestNumber);
            list.setTransType(trans_type);
            list.setDelQty("0");
            list.setSpec("Y");
            list.setChecked("N");
            ReturnBatchLMDDataTableAdapter.insertAllBatchData(list);
            InvoiceBatchLmdTableAdapter.insertAllBatchData(list);
            listener.confirmData();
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
       // datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());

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
}

