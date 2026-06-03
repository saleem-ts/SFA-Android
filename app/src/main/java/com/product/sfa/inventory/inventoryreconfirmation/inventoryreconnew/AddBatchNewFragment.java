package com.product.sfa.inventory.inventoryreconfirmation.inventoryreconnew;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.cardview.widget.CardView;

import com.product.sfa.R;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmBatchTableAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmTempBatchTableAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.BatchListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.Random;

public class AddBatchNewFragment extends DialogFragmentChild implements  DatePickerDialog.OnDateSetListener, CustomAlertDialog.OnAlertButtonClickListeners{
    View view;
    Context context;
    RelativeLayout btCancel;
    TextView btConfirm;
    RelativeLayout rlMinus,rlPlus,cvExpiryDate;
    EditText etBatchQty,etBatchNumber,etExpiry;
    Spinner batchSpinner;
    SpinnerAdapter batchAdapter;
    ArrayList<SpinnerDataModel> batchList;
    CardView cvProductionDate,cvMonthSpinner,cvExpPeriod;
    LinearLayout llluom,llTotalQty,ll_right_qty,ll_left_qty;
    ImageView ivDivider;
    TextView tvProductionDate,tvExpiryDate,tvBaseName,tvPrdCode,tvPrdName,tvhuom,tvluom,tvhuomVal,tvluomVal;
    String war_id,batchCode,batchDate,elgQty,salesPerson,baseUom,itemId,prdCode,weighingItem,prdName,huomVal,huomTotalVal,luomVal,luomTotalVal;
    int datePickerFlag = 0;
    BatchListener listener;
    String expDate = "",index,NonVanStk="";
    LanguageManager languageManager;
    String strText = "";

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.context = context;
        this.listener = (BatchListener) context;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
        }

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
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        setCancelable(false);
        view = inflater.inflate(R.layout.fragment_add_new_batch, container, false);
        InvReconfirmTempBatchTableAdapter.init(context);

        Bundle bundle = getArguments();
        if (bundle != null) {
            war_id = bundle.getString("war_id");
            batchCode = bundle.getString("batchCode");
            batchDate = bundle.getString("batchDate");
            elgQty = bundle.getString("elgQty");
            salesPerson = bundle.getString("salesPerson");
            baseUom = bundle.getString("baseUom");
            itemId = bundle.getString("itemId");
            index = bundle.getString("index");
            weighingItem = bundle.getString("weighingItem");
            prdName = bundle.getString("prdName");
            huomVal = bundle.getString("huomVal");
            luomVal = bundle.getString("luomVal");
            huomTotalVal = bundle.getString("huomTotalVal");
            luomTotalVal = bundle.getString("luomTotalVal");
            prdCode = bundle.getString("prdCode");
            NonVanStk = bundle.getString("NonVanStk");

        }

        cast(view);
        listners();
        setSpinnerMonth();
        int decimalCount = 2;
        try {
            decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount());
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }

        if (weighingItem.equals("Y")) {

            etBatchQty.setInputType(
                    InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL
            );

            etBatchQty.setFilters(new InputFilter[]{
                    new DecimalDigitsFilterInv(8, decimalCount)
            });

        } else {

            etBatchQty.setInputType(
                    InputType.TYPE_CLASS_NUMBER
            );

            etBatchQty.setFilters(new InputFilter[]{
                    new DecimalDigitsFilterInv(8, 0)
            });
        }
        tvBaseName.setText(ItemsUOMTableAdapter.getSingleUomName(RouteItemsTableAdapter.getBaseUom(itemId)));
        tvPrdCode.setText(prdCode);
        tvPrdName.setText(prdName);
        tvhuom.setText(huomVal);
        tvhuomVal.setText(huomTotalVal);
        tvluomVal.setText(luomTotalVal);
        tvluom.setText(luomVal);
        if(luomVal.equals("")){
            llluom.setVisibility(GONE);
            llTotalQty.setVisibility(GONE);
        }else{
            llluom.setVisibility(VISIBLE);
            llTotalQty.setVisibility(VISIBLE);
        }
        if("yes".equals(NonVanStk)){
            ivDivider.setVisibility(GONE);
            ll_right_qty.setVisibility(GONE);
            ll_left_qty.setVisibility(GONE);
        }else{
            ivDivider.setVisibility(VISIBLE);
            ll_right_qty.setVisibility(VISIBLE);
            ll_left_qty.setVisibility(VISIBLE);
        }
        return view;
    }
    private void cast(View view) {
        etBatchQty = view.findViewById(R.id.et_qty_fragment);
        etBatchNumber = view.findViewById(R.id.et_Enter_Batch_Number);
        etExpiry = view.findViewById(R.id.et_exp_period);
        btCancel= view.findViewById(R.id.btn_cancel_batch);
        btConfirm= view.findViewById(R.id.btn_confirm_batch);
        rlMinus= view.findViewById(R.id.rl_minus);
        rlPlus= view.findViewById(R.id.rl_plus);
        batchList = new ArrayList<>();
        batchSpinner = view.findViewById(R.id.sp_select_month);
        cvProductionDate = view.findViewById(R.id.cv_select_production_date);
        tvProductionDate = view.findViewById(R.id.tv_select_production_date);
        cvExpiryDate = view.findViewById(R.id.cv_select_expiry_date);
//        cvMonthSpinner = view.findViewById(R.id.cv_Month);
//        cvExpPeriod = view.findViewById(R.id.cv_exp_period);
        tvExpiryDate = view.findViewById(R.id.tv_select_exp_date);
        tvBaseName = view.findViewById(R.id.tv_base_uom);
        tvPrdCode = view.findViewById(R.id.tv_item_code_transfer_out_fragment);
        tvPrdName = view.findViewById(R.id.tv_item_name_transfer_out_fragment);
        tvhuom = view.findViewById(R.id.tv_higher_uom_name_batch);
        tvluom = view.findViewById(R.id.tv_higher_uom_qty_name_batch);
        tvhuomVal = view.findViewById(R.id.tv_lower_uom_name_batch);
        tvluomVal = view.findViewById(R.id.tv_lower_uom_qty_name_batch);
        llTotalQty = view.findViewById(R.id.ll_qty_section);
        llluom = view.findViewById(R.id.ll_luom);
        ivDivider = view.findViewById(R.id.divider);
        ll_left_qty = view.findViewById(R.id.ll_left_qty);
        ll_right_qty = view.findViewById(R.id.ll_right_qty);
        languageManager=new LanguageManager(context);
    }

    private void showDateExpPickerDialog(){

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
        datePickerFlag = 2;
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
    @Override
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
        if (languageManager.getLang().equals("ar")) {
            changeLanguage("ar");
        }

        String date = + dayOfMonth + "/" + (month+1) + "/" + year;
        if (datePickerFlag == 1) {
            // Retrieve the selected date from the date picker
            Calendar selectedDate = Calendar.getInstance();
            selectedDate.set(year, month, dayOfMonth);

            // Retrieve the number of days from the EditText
            int numberOfDays = Integer.parseInt(etExpiry.getText().toString());

            // Retrieve the selected time unit from the spinner
            String selectedTimeUnit = batchSpinner.getSelectedItem().toString();

            // Calculate the expiry date based on the time unit
            Calendar expiryDate = Calendar.getInstance();
            expiryDate.setTime(selectedDate.getTime());

            if (batchList.get(batchSpinner.getSelectedItemPosition()).getName().equals(getResources().getString(R.string.days))) {
                expiryDate.add(Calendar.DAY_OF_MONTH, numberOfDays);
            } else if (batchList.get(batchSpinner.getSelectedItemPosition()).getName().equals(getResources().getString(R.string.months))) {
                expiryDate.add(Calendar.MONTH, numberOfDays);
            } else if (batchList.get(batchSpinner.getSelectedItemPosition()).getName().equals(getResources().getString(R.string.Years))) {
                expiryDate.add(Calendar.YEAR, numberOfDays);
            }

            // Display the calculated expiry date (e.g., in a TextView)
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            String formattedExpiryDate = dateFormat.format(expiryDate.getTime());

            expDate = formattedExpiryDate;
            tvProductionDate.setText(date);
        } else if (datePickerFlag == 2) {
            tvExpiryDate.setText(date);
            tvExpiryDate.setTextColor(getResources().getColor(R.color.black_one));
            expDate = date;
        }
    }
    private void listners() {

        btCancel.setOnClickListener(v -> {
            dismiss();
        });

        btConfirm .setOnClickListener(view ->{
            int batchNo;
            batchNo = InvReconfirmBatchTableAdapter.IsBatchNumberExits(itemId,etBatchNumber.getText().toString());
            if(batchNo == 0) {

                if (etBatchNumber.getText().toString().equals("")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.enter_batch_number), getResources().getString(R.string.ok), "", "", "");
                } else if (tvExpiryDate.getText().toString().equals(getResources().getString(R.string.Select_Date))) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_expiry_date), getResources().getString(R.string.ok), "", "", "");

                } else if (etBatchQty.getText().toString().equals("") || etBatchQty.getText().toString().equals("0")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.enter_physical_stock), getResources().getString(R.string.ok), "", "", "");
                } else {

                    BatchArrayList list = new BatchArrayList();
                    long timestamp = System.currentTimeMillis();
                    int randomNum = new Random().nextInt(1000);
                    long uniqueNumber = timestamp * 1000 + randomNum;
                    list.setBatchNumber(etBatchNumber.getText().toString());
                    if (datePickerFlag == 1) {
                        DateTimeModel model2 = new DateTimeModel();
                        model2.setValue(expDate);
                        model2.setFromFormat(DateTimeModel.DD_MM_YYY);
                        model2.setToFormat("dd MMM yy");
                        String date = DateTimeUtils.parseTwoDateFormats(model2);
                        list.setBatch_Date(date);
                    } else if (datePickerFlag == 2) {
                        DateTimeModel model2 = new DateTimeModel();
                        model2.setValue(expDate);
                        model2.setFromFormat(DateTimeModel.DD_MM_YYY);
                        model2.setToFormat("dd MMM yy");
                        String date = DateTimeUtils.parseTwoDateFormats(model2);
                        list.setBatch_Date(date);
                    }
                    String uomid= RouteItemsTableAdapter.getBaseUom(itemId);
                    list.setBatch_Uom(uomid);
                    list.setPhy_stk(etBatchQty.getText().toString());
                    list.setAdj_Qty(etBatchQty.getText().toString());
                    list.setBatchQty(etBatchQty.getText().toString());
                    list.setItemId(itemId);
                    list.setDsp_serial_id(String.valueOf(uniqueNumber));
                    String PhyStk=list.getPhy_stk();
                    String batchno=list.getBatchNumber();
                    String batch_uom=list.getBatch_Uom();

                    InvReconfirmTempBatchTableAdapter.insertStkBatchData(itemId,batchno,list.getBatch_Date(),batch_uom,PhyStk,list.getDsp_serial_id(),"Y","NEW",weighingItem);

                    listener.BatchData();
                    dismiss();
                }
            }else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.this_batch_is_already_added), getResources().getString(R.string.ok), "", "");

            }
        });


        etExpiry.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                if(etExpiry.getText().toString().length() > 0){
                    cvExpiryDate.setBackground(getResources().getDrawable(R.drawable.background_false));
                    cvExpiryDate.setEnabled(false);
                    etExpiry.setEnabled(true);
                    etExpiry.setAlpha(1.0f);
                    batchSpinner.setEnabled(true);
                    batchSpinner.setAlpha(1.0f);
                    cvProductionDate.setEnabled(true);
                    cvProductionDate.setAlpha(1.0f);

                }else {
                    cvExpiryDate.setBackground(getResources().getDrawable(R.drawable.background_true));
                    cvExpiryDate.setEnabled(true);
                }
            }
        });
        cvExpiryDate.setOnClickListener(v -> {
            showDateExpPickerDialog();
        });
//        cvExpiryDate.setOnClickListener(v -> {
//
//            if(etExpiry.getText().toString().length() > 0){
//                cvExpiryDate.setEnabled(false);
//                cvExpiryDate.setBackground(getResources().getDrawable(R.drawable.background_false));
//
//            }else  if(!tvProductionDate.getText().toString().equals(getResources().getString(R.string.Select_Date))) {
//
//                cvExpiryDate.setEnabled(false);
//                cvExpiryDate.setBackground(getResources().getDrawable(R.drawable.background_false));
//            }
//            else {
//                etExpiry.setEnabled(false);
//                cvExpPeriod.setBackground(getResources().getDrawable(R.drawable.background_false));
//                cvMonthSpinner.setBackground(getResources().getDrawable(R.drawable.background_false));
//                etExpiry.clearFocus();
//                batchSpinner.setEnabled(false);
//                cvProductionDate.setEnabled(false);
//                cvProductionDate.setBackground(getResources().getDrawable(R.drawable.background_false));
//
//                cvExpiryDate.setAlpha(1.0f);
//                cvExpiryDate.setEnabled(true);
//                showDateExpPickerDialog();
//            }
//        });

        rlPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {

                    if (etBatchQty.getText().length() > 0) {
                        if(weighingItem.equals("Y")) {
                            double val = Double.parseDouble(etBatchQty.getText().toString());
                            val = val + 1;
                            etBatchQty.setText(String.valueOf(val));
                            etBatchQty.setSelection(etBatchQty.getText().length());
                        }
                        else{
                            int val = Integer.parseInt(etBatchQty.getText().toString());
                            val = val + 1;
                            etBatchQty.setText(String.valueOf(val));
                            etBatchQty.setSelection(etBatchQty.getText().length());
                        }

                    } else {
                        etBatchQty.setText("0");
                    }
                }
            }
        });
        rlMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {
                    if(weighingItem.equals("Y")) {
                        if (Double.parseDouble(etBatchQty.getText().toString().trim()) > 0) {
                            double val = Double.parseDouble(etBatchQty.getText().toString());
                            val = val - 1;
                            etBatchQty.setText(String.valueOf(val));
                            etBatchQty.setSelection(etBatchQty.getText().length());

                        } else {
                            etBatchQty.setText("0");
                        }
                    }
                    else{
                        if (Integer.parseInt(etBatchQty.getText().toString().trim()) > 0) {
                            int val = Integer.parseInt(etBatchQty.getText().toString());
                            val = val - 1;
                            etBatchQty.setText(String.valueOf(val));
                            etBatchQty.setSelection(etBatchQty.getText().length());

                        } else {
                            etBatchQty.setText("0");
                        }
                    }
                }

            }
        });
        etBatchQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etBatchQty.setText(""); // Clear the value when focused
                } else {
                    if (etBatchQty.getText().toString().isEmpty()) {
                        etBatchQty.setText("0"); // Reset to 0 if left empty
                    }
                }
            }
        });

        etBatchQty.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                strText = s.toString().trim();
                // Remove leading zeros
                if (strText.startsWith("0") && strText.length() > 1) {
                    strText = strText.replaceFirst("^0+(?!$)", "");
                    etBatchQty.setText(strText);
                    etBatchQty.setSelection(strText.length());  // Move cursor to the end
                }
                if (etBatchQty.getText().toString().length() > 0) {
                    if (!isNumberValid(etBatchQty.getText().toString())) {
                        etBatchQty.setText("0");
                    } else {
                        int pos = etBatchQty.getText().length();
                        etBatchQty.setSelection(pos);
                    }
                }
            }
        });
    }
    public boolean isNumberValid(String number){
        if(weighingItem.equals("Y")) {
            return number.matches("^(?:-?\\d+(?:\\.\\d*)?)$");
        }
        else{
            return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");

        }

    }

    private void setSpinnerMonth() {
        String[] sections = {getResources().getString(R.string.days),getResources().getString(R.string.months),getResources().getString(R.string.Years)};
        for (int i = 0; i < 3; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            batchList.add(model);
        }
        batchAdapter = new SpinnerAdapter(getContext(), batchList);
        batchSpinner.setAdapter(batchAdapter);
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(context)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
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


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}
