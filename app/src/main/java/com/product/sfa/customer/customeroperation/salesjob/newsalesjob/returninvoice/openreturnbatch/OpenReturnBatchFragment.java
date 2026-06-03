package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnbatch;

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
import com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch.ReturnBatchListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.Calendar;
import java.util.Locale;


public class OpenReturnBatchFragment extends DialogFragmentChild implements DatePickerDialog.OnDateSetListener, CustomAlertDialogOld.OnAlertButtonClickListeners {

    Button btnCancel, btnConfirm;
    View view;
    TextView tv_confirm,tvComments,tvSelectDate;
    EditText etBatchNumber;
    String isPage,HUom,cusId;
    String retType,itemId,requestNumber,requestId,balPicQty,PageName,invoiceNumber,weighingItem;
    CardView cvCalendar;
    LanguageManager languageManager;
    EditText etAdjQty;
    RelativeLayout rlPlus,rlMinus;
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
        //  listeners = null;
        super.onDestroy();

    }

    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        ReturnBatchDataTableAdapter.init(getContext());
        TempOpenReturnBatchTableAdapter.init(getContext());
        SalesTransactionHeaderTableAdapter.init(getContext());
        RouteItemsTableAdapter.init(getContext());
        RouteItemsSelUOMTableAdapter.init(getContext());
        view = inflater.inflate(R.layout.fragment_open_return_batch_new, container, false);
        try {
            Bundle bundle = getArguments();
            itemId = bundle.getString("itemId", "");
            HUom = bundle.getString("HUom", "");
            cusId = bundle.getString("cusId", "");
            requestNumber = bundle.getString("requestNumber", "");
            requestId = bundle.getString("requestId", "");
            balPicQty = bundle.getString("balPicQty", "");
            PageName = bundle.getString("PageName", "");
            invoiceNumber = bundle.getString("invoiceNumber", "");
            retType = bundle.getString("retType", "");
            PageName = bundle.getString("PageName", "");
            weighingItem = bundle.getString("weighingItem", "");
            btnCancel = view.findViewById(R.id.btn_cancel_batch);
            btnConfirm = view.findViewById(R.id.btn_confirm_batch);
            tv_confirm = view.findViewById(R.id.tv_confirm);
            etBatchNumber = view.findViewById(R.id.et_Enter_Batch_Number);

            btnConfirm.setOnClickListener(view -> {

                String adjQtyText = etAdjQty.getText().toString().trim();

                if (tvSelectDate.getText().toString().equals("")) {
                    showAlertDialog(getResources().getString(R.string.alert), getString(R.string.please_select_expiry_date), getResources().getString(R.string.ok), "", "", "");
                }
//            else if(Double.parseDouble(etAdjQty.getText().toString())<=0){
//                showAlertDialog(getResources().getString(R.string.alert), getString(R.string.Returnquantity_must_be_greater_than_zero), getResources().getString(R.string.ok), "", "", "");
//            }
                double adjQtyValue = 0.0;
                boolean isValid = false;
                try {
                    if (!adjQtyText.isEmpty() && !adjQtyText.equals(".")) {
                        adjQtyValue = Double.parseDouble(adjQtyText);
                        isValid = true;
                    }
                } catch (NumberFormatException e) {
                    isValid = false;
                }
                if (!isValid || adjQtyValue == 0) {
                    showAlertDialog(
                            getResources().getString(R.string.alert),
                            getString(R.string.Returnquantity_must_be_greater_than_zero),
                            getResources().getString(R.string.ok),
                            "", "", ""
                    );
                }
//            } else {
//                // Parse the input safely
//                try {
//                    double adjQty = Double.parseDouble(adjQtyText);
//                    if (adjQty <= 0) {
//                        showAlertDialog(
//                                getResources().getString(R.string.alert),
//                                getString(R.string.Returnquantity_must_be_greater_than_zero),
//                                getResources().getString(R.string.ok),
//                                "", "", ""
//                        );
//                    }
//                } catch (NumberFormatException e) {
//                    showAlertDialog(
//                            getResources().getString(R.string.alert),
//                            getString(R.string.invalid_format), // Provide a string resource for invalid input message
//                            getResources().getString(R.string.ok),
//                            "", "", ""
//                    );
//                }
//            }
                else {
                    String batchNo;
                    batchNo = TempOpenReturnBatchTableAdapter.IsSerialNumberExits(itemId, etBatchNumber.getText().toString(), "Y");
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
            etAdjQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);

            String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, HUom);
//        rlPlus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                {
//
//                    if (etAdjQty.getText().length() > 0) {
//                        if(weighingItem.equals("Y")){
////                            if ((Double.parseDouble(balPicQty) > Double.parseDouble(etAdjQty.getText().toString()))) {
////                                double val = Double.parseDouble(etAdjQty.getText().toString());
////                                val = val + 1;
////                                etAdjQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",val)));
////                                etAdjQty.setSelection(etAdjQty.getText().length());
////                            }
////                            if ((Double.parseDouble(balPicQty) > Double.parseDouble(etAdjQty.getText().toString()))) {
//                                 double totalPickedQtyD = Double.parseDouble(etAdjQty.getText().toString());
//                                 String uomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, HUom);
//                                if (Double.parseDouble(balPicQty) >= totalPickedQtyD + Double.parseDouble(uomUpc)) {
//                                    double val = Double.parseDouble(etAdjQty.getText().toString());
//                                    val = val + Double.parseDouble(uomUpc);
//                                    etAdjQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",val)));
//                                    etAdjQty.setSelection(etAdjQty.getText().length());
//                                } else {
//                                    double balance = totalPickedQtyD - totalPickedQtyD;
//                                    double val = Double.parseDouble(etAdjQty.getText().toString());
//                                    val = val + balance;
//                                    etAdjQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",val)));
//                                    etAdjQty.setSelection(etAdjQty.getText().length());
//                                }
////                            }
//                        }else {
//                            if ((Integer.parseInt(balPicQty) > Integer.parseInt(etAdjQty.getText().toString()))) {
//                                int val = Integer.parseInt(etAdjQty.getText().toString());
//                                val = val + 1;
//                                etAdjQty.setText(String.valueOf(val));
//                                etAdjQty.setSelection(etAdjQty.getText().length());
//                            }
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

            rlPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String qtyStr = etAdjQty.getText().toString().trim();

                    if (weighingItem.equals("Y")) {
                        double currentQty = 0.0;
                        if (!qtyStr.isEmpty() && !qtyStr.equals(".")) {
                            currentQty = Double.parseDouble(qtyStr);
                        }

                        double balanceQty = Double.parseDouble(balPicQty);
                        double uomUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, HUom));
                        int decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getDecimalcount());

                        // If full UOM can be added
                        if (currentQty + uomUpc <= balanceQty) {
                            currentQty += uomUpc;
                        } else {
                            // Add only remaining part if > 0
                            double remaining = balanceQty - currentQty;
                            if (remaining > 0) {
                                currentQty += remaining;
                            } else {
                                currentQty = balanceQty; // Clamp to max
                            }
                        }

                        String formattedQty = String.format(Locale.US, "%." + decimalCount + "f", currentQty);
                        etAdjQty.setText(formattedQty);
                        etAdjQty.setSelection(formattedQty.length());

                    } else {
                        // Non-weighing item (integers only)
                        int currentQty = 0;
                        if (!qtyStr.isEmpty()) {
                            currentQty = Integer.parseInt(qtyStr);
                        }

                        int balanceQty = Integer.parseInt(balPicQty);
                        if (currentQty < balanceQty) {
                            currentQty += 1;
                            etAdjQty.setText(String.valueOf(currentQty));
                            etAdjQty.setSelection(etAdjQty.getText().length());
                        }
                    }
                }
            });
//        rlMinus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                {
//
//                    if (etAdjQty.getText().length() > 0) {
//
//                        if(weighingItem.equals("Y")){
//                            if (Double.parseDouble(etAdjQty.getText().toString().trim()) != 0) {
//                                double val = Double.parseDouble(etAdjQty.getText().toString());
//                                val = val - 1;
//                                etAdjQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",val)));
//                                etAdjQty.setSelection(etAdjQty.getText().length());
//                            }
//                        }else {
//                            if (Integer.parseInt(etAdjQty.getText().toString().trim()) != 0) {
//                                int val = Integer.parseInt(etAdjQty.getText().toString());
//                                val = val - 1;
//                                etAdjQty.setText(String.valueOf(val));
//                                etAdjQty.setSelection(etAdjQty.getText().length());
//                            }
//                        }
//                    } else {
//                        etAdjQty.setText("0");
//                    }
//                }
//            }
//        });

            rlMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (etAdjQty.getText().length() > 0) {
                        if (weighingItem.equals("Y")) {
                            String currentQtyStr = etAdjQty.getText().toString().trim();
                            double currentQty = 0.0;
                            if (currentQtyStr.length() > 0 && !currentQtyStr.equals(".")) {
                                currentQty = Double.parseDouble(currentQtyStr);
                            }
                            double uomUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, HUom));
                            int decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getDecimalcount());
                            if (currentQtyStr.length() > 0 && !currentQtyStr.equals(".")) {
                                currentQty = Double.parseDouble(currentQtyStr);
                            }
                            if (currentQty > 0) {
                                if (currentQty - uomUpc >= 0) {
                                    currentQty -= uomUpc;
                                } else {
                                    // If subtracting uomUpc goes below 0, just set to 0
                                    currentQty = 0;
                                }

                                String formattedQty = String.format(Locale.US, "%." + decimalCount + "f", currentQty);
                                etAdjQty.setText(formattedQty);
                                etAdjQty.setSelection(formattedQty.length());
                            }

                        } else {
                            // Non-weighing item logic (integers)
                            int currentQty = Integer.parseInt(etAdjQty.getText().toString().trim());
                            if (currentQty > 0) {
                                currentQty -= 1;
                                etAdjQty.setText(String.valueOf(currentQty));
                                etAdjQty.setSelection(etAdjQty.getText().length());
                            }
                        }
                    } else {
                        etAdjQty.setText("0");
                    }
                }
            });

//
//        etAdjQty.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
//
//            @Override
//            public void onTextChanged(CharSequence s, int start, int before, int count) {}
//
//            @Override
//            public void afterTextChanged(Editable s) {
//                String input = s.toString();
//
//                // Check if there is a leading zero and remove it if necessary
//
//                // Ensure the value does not exceed balPicQty
//                if(weighingItem.equals("Y")){
////                    if (!input.isEmpty() && Double.parseDouble(input) > Double.parseDouble(balPicQty)) {
////                        etAdjQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(balPicQty))));
////                        etAdjQty.setSelection(etAdjQty.getText().length());
////                    }
//                    if (Double.parseDouble(etAdjQty.getText().toString().trim()) >= 0) {
//                        double totalPickedQtyD = Double.parseDouble(etAdjQty.getText().toString().trim());
//                        double uomUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, HUom));
//                        if (Double.parseDouble(balPicQty) >= totalPickedQtyD + uomUpc) {
//                            etAdjQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(balPicQty))));
//                            batchDataModels.get(position).setPickingAdjQty(String.format("%.3f", Double.parseDouble(etAdjQty.getText().toString().trim())));
//                            int pos = etOrderQty.getText().length();
//                            etOrderQty.setSelection(pos);
//                            listener.updateTotal(position, String.format("%.3f", Double.parseDouble(strText)));
//                            batchDataModels.get(position).setPickingAdjQty(String.format("%.3f", Double.parseDouble(strText)));
//                        } else {
//                            Double balance = Double.parseDouble(String.format("%.3f", totalOrdQtyExcessD)) - Double.parseDouble(String.format("%.3f", totalPickedQtyD));
//                            batchDataModels.get(position).setPickingAdjQty(String.format("%.3f", balance));
//                            listener.updateTotal(position, String.format("%.3f", balance));
//                            etOrderQty.setText(String.format("%.3f", balance));
//                            int pos = etOrderQty.getText().length();
//                            etOrderQty.setSelection(pos);
//                        }
//                    } else {
//                        etOrderQty.setText("0.000");
//                        int pos = etOrderQty.getText().length();
//                        etOrderQty.setSelection(pos);
//                        listener.updateTotal(position, "0.000");
//                    }
//                }else {
//                    if (input.startsWith("0") && input.length() > 1) {
//                        etAdjQty.setText(input.replaceFirst("^0+", ""));
//                        etAdjQty.setSelection(etAdjQty.getText().length()); // Move cursor to end
//                    }
//                    if (!input.isEmpty() && Integer.parseInt(input) > Integer.parseInt(balPicQty)) {
//                        etAdjQty.setText(balPicQty);
//                        etAdjQty.setSelection(etAdjQty.getText().length());
//                    }
//                }
//            }
//        });

            etAdjQty.addTextChangedListener(new TextWatcher() {

                private boolean isUpdating = false;

                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                }

                @Override
                public void afterTextChanged(Editable s) {
                    if (isUpdating) return;

                    String input = s.toString();
                    if (input.isEmpty()) return;

                    isUpdating = true;

                    try {
                        if (weighingItem.equals("Y")) {

                            double balQty = Double.parseDouble(balPicQty);
                            int decimalCount = Integer.parseInt(
                                    StartEndDayProcessSharedPref.getDecimalcount()
                            );

                            // ✅ Allow partial decimal typing
                            if (input.equals(".") || input.equals("0.") || input.matches("0*\\.?")) {
                                isUpdating = false;
                                return;
                            }

                            // ✅ Enforce decimal limit
                            if (input.contains(".")) {
                                int dot = input.indexOf(".");
                                if (input.length() - dot - 1 > decimalCount) {
                                    input = input.substring(0, dot + decimalCount + 1);
                                    etAdjQty.setText(input);
                                    etAdjQty.setSelection(input.length());
                                    isUpdating = false;
                                    return;
                                }
                            }

                            double inputVal = Double.parseDouble(input);

                            // ✅ CLAMP to balance qty
                            if (inputVal > balQty) {
                                etAdjQty.setText(String.valueOf(balQty));
                                etAdjQty.setSelection(etAdjQty.getText().length());
                            }

                        } else {

                            // ✅ NON-WEIGHING (INTEGER)
                            int balQty = Integer.parseInt(balPicQty);

                            String cleanInput = input.replaceFirst("^0+(?!$)", "");

                            if (cleanInput.isEmpty()) {
                                etAdjQty.setText("0");
                                etAdjQty.setSelection(1);
                                isUpdating = false;
                                return;
                            }

                            int inputVal = Integer.parseInt(cleanInput);

                            // ✅ CLAMP to balance qty
                            if (inputVal > balQty) {
                                etAdjQty.setText(String.valueOf(balQty));
                                etAdjQty.setSelection(etAdjQty.getText().length());
                            } else if (!cleanInput.equals(input)) {
                                etAdjQty.setText(cleanInput);
                                etAdjQty.setSelection(cleanInput.length());
                            }
                        }

                    } catch (NumberFormatException e) {
                        etAdjQty.setText("0");
                        etAdjQty.setSelection(1);
                    }

                    isUpdating = false;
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
            String batchNumber = "";
            String invoiceNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
            if (PageName.equals("GR")) {
                invoiceNumber = invoiceNumber.replace("INV", "GCR");
            } else {
                invoiceNumber = invoiceNumber.replace("INV", "BCR");
            }

            if (etBatchNumber.getText().toString().equals("")) {
                batchNumber = "BT" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
            } else {
                batchNumber = etBatchNumber.getText().toString();
            }
            BatchArrayListInvoice list = new BatchArrayListInvoice();
            DateTimeModel model2 = new DateTimeModel();
            model2.setValue(tvSelectDate.getText().toString());
            model2.setFromFormat(DateTimeModel.DD_M_YYYY);
            model2.setToFormat(DateTimeModel.DDMMMYYYY);
            String date = DateTimeUtils.parseTwoDateFormats(model2);
            list.setBatch_Date(date);
            list.setBatchQty(etAdjQty.getText().toString());
            list.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(itemId));
            list.setItemId(itemId);
            list.setBatch_Code(batchNumber);
            list.setCusID(cusId);
            list.setRequestNumber("");
            list.setSalesNumber(invoiceNumber);
            list.setRetType(retType);
            list.setDelQty("0");
            list.setSpec("Y");
            list.setChecked("N");
            list.setCld_clr_id("");
            list.setReqId(requestId);
            list.setPageRetType(PageName);
            list.setWeighingItem(weighingItem);
            list.setBatchFlag("N");
            TempOpenReturnBatchTableAdapter.insertOpenAllBatchData(list);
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
        try {

            if (languageManager.getLang().equals("ar")) {
                changeLanguage("ar");
            }

            String date = +dayOfMonth + "-" + (month + 1) + "-" + year;
            tvSelectDate.setText(date);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }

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