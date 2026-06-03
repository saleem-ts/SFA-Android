package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;


import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
import android.text.method.DigitsKeyListener;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;


import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.inventory.loadin.DecimalDigitsInputFilter;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class DeliveryDetailFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners {

    Context mContext;
    View view;

    TextView tvPrdCode,tvPrdName,tvLiHUom, tvLiLUom, tvLiHQty, tvLiLQty, tvBalanceTotal;
    EditText etAdjHQty, etAdjLQty, etFinHQty, etFinLQty;
    Spinner spAdjHUom, spAdjLUom, spFinHUom, spFinLUom,spReason;
    TextView tvLiTotal,tvAdjTotal,tvFinalTotal;
    RelativeLayout relAdjHigherUomParent, relAdjLowerUomParent,relFinHUomParent,relFinLUomParent;
    RelativeLayout rlAdjHMinus,rlAdjHPlus,rlAdjLPlus,rlAdjLMinus,rlFinHPlus,rlFinHMinus,rlFinLPlus,rlFinLMinus;
    Button btnConfirm;
    ImageView ivAdjHPlus, ivAdjLPlus, ivAdjHMinus, ivAdjLMinus;
    ImageView ivLoadInHPlus, ivLoadInLPlus, ivLoadInHMinus, ivLoadInLMinus;
    ImageView ivCancel;

    DeliveryDetailsFragmentListener listener;
    String reasonId,prd_ID, prd_Name, prd_NameArabic, prd_Code, lid_ID, LiHQty, LiLQty,LiHUomName,LiLUomName,
            LiHUomUpc, LiLUomUpc, LiHUom, LiLUom, Fresh_L_UOM,
            lid_LowerQty, Final_H_UOM, Final_H_Qty, Final_L_UOM, Final_L_Qty, Adj_H_UOM, Adj_L_UOM,
            lid_AdjHigherQty, lid_AdjLowerQty, LI_H_UOM, LI_H_Qty, LI_L_UOM, LI_L_Qty;

    String AdjHQty,AdjLQty ,AdjHUomName,AdjLUomName ,AdjHUomUpc, AdjLUomUpc,AdjHUom ,AdjLUom,weighingItem;

    String FinHQty, FinLQty, FinHUomName, FinLUomName, FinHUomUpc, FinLUomUpc, FinHUom, FinLUom;
    String pos, index;


    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spAdjHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spAdjLUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spFinHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spFinLUomList = new ArrayList<>();
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();

    Handler handler = new Handler();
    long last_text_edit_time = 0;
    long delay = 1000;
    boolean runOneTime = false;

    SpinnerAdapterUOM spAdjHUomAdapter;
    SpinnerAdapterUOM spAdjLUomAdapter;
    SpinnerAdapterUOM spFinHUomAdapter;
    SpinnerAdapterUOM spFinLUomAdapter;
    SpinnerAdapter spReasonAdapter;

    boolean adjFlagH = false;
    boolean adjFlagL = false;
    boolean loadInFlagH = false;
    boolean loadInFlagL = false;
    boolean loadInHCalAutoFlag = false;
    boolean loadInLCalAutoFlag = false;
    boolean isEditing = false;
    String editTextFlag = "";

    public DeliveryDetailFragment() {

    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (DeliveryDetailsFragmentListener) context;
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
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        ReasonTableAdapter.init(mContext);
        view = inflater.inflate(R.layout.fragment_delivery_detail, container, false);
        ItemsUOMTableAdapter.init(mContext);
        RouteItemsSelUOMTableAdapter.init(mContext);
        getIntentData();
        cast(view);
        initData();
        action();
        setSpinnerReason();
        disableView(relAdjHigherUomParent);
        try {

            spReason.setSelection(getIndex(spReason, reasonId));
        }
        catch (Exception ex)
        {

        }

        return view;
    }

    //private method of your class
    private int getIndex(Spinner spinner, String myString){
        for (int i=0;i<spinner.getCount();i++){
            //if (spinner.getItemAtPosition(i).toString().equalsIgnoreCase(myString)){
            if(   spReasonList.get(i).getId().equals(myString)){
                return i;
            }
        }

        return 0;
    }

    private void setSpinnerReason() {
        spReasonList.clear();
        ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("OCN");
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.select_reasons));
        spReasonList.add(dataModel);
        for (int i = 0; i < location.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(location.get(i).getId());
            data.setName(location.get(i).getReason());
            spReasonList.add(data);
        }
        spReasonAdapter = new SpinnerAdapter(getContext(), spReasonList);
        spReason.setAdapter(spReasonAdapter);

    }

    private void action() {
        ivCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
        ivAdjHMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                //   spReason.setSelection(0);
//                if(weighingItem.equals("Y")){
//                    if (Double.parseDouble(etAdjHQty.getText().toString().trim()) > 0) {
//                        double value = Double.parseDouble(etAdjHQty.getText().toString().trim());
//                        value = value - 1;
//                        AdjHQty = String.format(Locale.US, "%.3f", value) ;
//                        //String.valueOf(value);
//                        etAdjHQty.setText(AdjHQty);
//                        calculateAdjTotalDB();
//                        calculateLoadInHDataDB();
//                    }
//                }
//                else {
                    if (Integer.parseInt(etAdjHQty.getText().toString().trim()) > 0) {
                        int value = Integer.parseInt(etAdjHQty.getText().toString().trim());
                        value = value - 1;
                        AdjHQty = String.valueOf(value);
                        etAdjHQty.setText(AdjHQty);
                        calculateAdjTotal();
                        calculateLoadInHData();
                    }
//                }
            }
        });

        ivAdjHPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                //     spReason.setSelection(0);
//                if(weighingItem.equals("Y")){
//                    double adjTotal = calculateAdjTotalDB();
//                    if (adjTotal < calculateSysTotalDB()) {
//                        if (adjTotal + Double.parseDouble(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc())
//                                <= calculateSysTotalDB()) {
//                            double value = Double.parseDouble(etAdjHQty.getText().toString().trim());
//                            value = value + 1;
//                            AdjHQty =String.format(Locale.US, "%.3f", value) ;
//                            //  String.valueOf(value);
//                            etAdjHQty.setText(AdjHQty);
//                            calculateAdjTotalDB();
//                            calculateLoadInHDataDB();
//                        }
//                    }
//
//                }
//                else{

                    int adjTotal = calculateAdjTotal();
                    if (adjTotal < calculateSysTotal()) {
                        if (adjTotal + Integer.parseInt(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc())
                                <= calculateSysTotal()) {
                            int value = Integer.parseInt(etAdjHQty.getText().toString().trim());
                            value = value + 1;
                            AdjHQty = String.valueOf(value);
                            etAdjHQty.setText(AdjHQty);
                            calculateAdjTotal();
                            calculateLoadInHData();
                        }
                    }

//                }
            }
        });

        ivAdjLMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                //   spReason.setSelection(0);
//                if(weighingItem.equals("Y")){
//                    if (Double.parseDouble(etAdjLQty.getText().toString().trim()) > 0) {
//                        double value = Double.parseDouble(etAdjLQty.getText().toString().trim());
//                        value = value - 1;
//                        AdjLQty = String.format(Locale.US, "%.3f", value) ;
//                        //String.valueOf(value);
//                        etAdjLQty.setText(AdjLQty);
//                        calculateAdjTotalDB();
//                        calculateLoadInHDataDB();
//                    }
//                }
//                else {
                    if (Integer.parseInt(etAdjLQty.getText().toString().trim()) > 0) {
                        int value = Integer.parseInt(etAdjLQty.getText().toString().trim());
                        value = value - 1;
                        AdjLQty = String.valueOf(value);
                        etAdjLQty.setText(AdjLQty);
                        calculateAdjTotal();
                        calculateLoadInHData();
                    }
//                }
            }
        });

        ivAdjLPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                //  spReason.setSelection(0);
//                if(weighingItem.equals("Y")){
//                    double adjTotal = calculateAdjTotalDB();
//                    if (adjTotal < calculateSysTotalDB()) {
//                        if (adjTotal + Double.parseDouble(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc())
//                                <= calculateSysTotalDB()) {
//                            double value = Double.parseDouble(etAdjLQty.getText().toString().trim());
//                            value = value + 1;
//                            AdjLQty = String.format(Locale.US, "%.3f", value) ;
//                            //String.valueOf(value);
//                            etAdjLQty.setText(AdjLQty);
//                            calculateAdjTotalDB();
//                            calculateLoadInHDataDB();
//                        }
//                    }
//                }
//                else {
                    int adjTotal = calculateAdjTotal();
                    if (adjTotal < calculateSysTotal()) {
                        if (adjTotal + Integer.parseInt(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc())
                                <= calculateSysTotal()) {
                            int value = Integer.parseInt(etAdjLQty.getText().toString().trim());
                            value = value + 1;
                            AdjLQty = String.valueOf(value);
                            etAdjLQty.setText(AdjLQty);
                            calculateAdjTotal();
                            calculateLoadInHData();
                        }
                    }
//                }
            }
        });

        ivLoadInHMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                //  spReason.setSelection(0);
//                if(weighingItem.equals("Y")){
//                    if (Double.parseDouble(etAdjHQty.getText().toString().trim()) > 0) {
//                        double value = Double.parseDouble(etAdjHQty.getText().toString().trim());
//                        value = value - 1;
//                        AdjHQty = String.format(Locale.US, "%.3f", value) ;//
//                        // String.valueOf(value);
//                        etAdjHQty.setText(AdjHQty);
//                        if(Double.parseDouble(etAdjHQty.getText().toString().trim())<0)
//                        {
//                            etAdjHQty.setText("0");
//                            AdjHQty="0";
//                        }
//                        calculateAdjTotalDB();
//                        calculateLoadInHDataDB();
//                    }
//                }
//                else {
                    if (Integer.parseInt(etAdjHQty.getText().toString().trim()) > 0) {
                        int value = Integer.parseInt(etAdjHQty.getText().toString().trim());
                        value = value - 1;
                        AdjHQty = String.valueOf(value);
                        etAdjHQty.setText(AdjHQty);
                        calculateAdjTotal();
                        calculateLoadInHData();
                    }
//                }


//
            }
        });

        ivLoadInHPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                //  spReason.setSelection(0);
//                if(weighingItem.equals("Y")){
//                    double adjTotal = calculateAdjTotalDB();
//                    if (adjTotal < calculateSysTotalDB()) {
//                        if (adjTotal + Double.parseDouble(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc())
//                                <= calculateSysTotalDB()) {
//                            double value = Double.parseDouble(etAdjHQty.getText().toString().trim());
//                            value = value + 1;
//                            AdjHQty = String.format(Locale.US, "%.3f", value) ;
//                            //String.valueOf(value);
//                            etAdjHQty.setText(AdjHQty);
//                            calculateAdjTotalDB();
//                            calculateLoadInHDataDB();
//                        }
//                    }
//
//                }
//                else{

                    int adjTotal = calculateAdjTotal();
                    if (adjTotal < calculateSysTotal()) {
                        if (adjTotal + Integer.parseInt(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc())
                                <= calculateSysTotal()) {
                            int value = Integer.parseInt(etAdjHQty.getText().toString().trim());
                            value = value + 1;
                            AdjHQty = String.valueOf(value);
                            etAdjHQty.setText(AdjHQty);
                            calculateAdjTotal();
                            calculateLoadInHData();
                        }
                    }

//                }

//
            }
        });

        ivLoadInLMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                //  spReason.setSelection(0);
//                if(weighingItem.equals("Y")){
//                    if (Double.parseDouble(etFinLQty.getText().toString().trim()) > 0) {
//                        double value = Double.parseDouble(etFinLQty.getText().toString().trim());
//                        value = value - 1;
//                        FinLQty = String.format(Locale.US, "%.3f", value) ;//
//                        // String.valueOf(value);
//                        etFinLQty.setText(FinLQty);
//                        calculateLoadInInputTotalDB();
//                        calcuateBalanceQtyDB();
//                    }
//                }
//                else {
                    if (Integer.parseInt(etFinLQty.getText().toString().trim()) > 0) {
                        int value = Integer.parseInt(etFinLQty.getText().toString().trim());
                        value = value - 1;
                        FinLQty = String.valueOf(value);
                        etFinLQty.setText(FinLQty);
                        calculateLoadInInputTotal();
                        calcuateBalanceQty();
                    }
//                }
            }
        });

        ivLoadInLPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                //   spReason.setSelection(0);
//                if(weighingItem.equals("Y")){
//                    double AdjTotal = calculateAdjTotalDB();
//                    double total = calculateSysTotalDB() - AdjTotal;
//                    double LoadInCurrentTotal = calculateLoadInInputTotalDB();
//                    if (LoadInCurrentTotal < total) {
//                        if (LoadInCurrentTotal + Double.parseDouble(spFinLUomList.get(spFinLUom.getSelectedItemPosition()).getUpc())
//                                <= total) {
//                            double value = Double.parseDouble(etFinLQty.getText().toString().trim());
//                            value = value + 1;
//                            FinLQty = String.format(Locale.US, "%.3f", value) ;//
//                            // String.valueOf(value);
//                            etFinLQty.setText(FinLQty);
//                            calculateLoadInInputTotalDB();
//                            calcuateBalanceQtyDB();
//                        }
//                    }
//                }
//                else {
                    int AdjTotal = calculateAdjTotal();
                    int total = calculateSysTotal() - AdjTotal;
                    int LoadInCurrentTotal = calculateLoadInInputTotal();
                    if (LoadInCurrentTotal < total) {
                        if (LoadInCurrentTotal + Integer.parseInt(spFinLUomList.get(spFinLUom.getSelectedItemPosition()).getUpc())
                                <= total) {
                            int value = Integer.parseInt(etFinLQty.getText().toString().trim());
                            value = value + 1;
                            FinLQty = String.valueOf(value);
                            etFinLQty.setText(FinLQty);
                            calculateLoadInInputTotal();
                            calcuateBalanceQty();
                        }
                    }
//                }
            }
        });


        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(isDataChangeInAddNew()) {
                    if (spReasonList.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "");
                    }
                    else {
                        // if (qtyValidation()) {

                        clearFocus();
                        FinHUomName = ItemsUOMTableAdapter.getSingleUomName(FinHUom);
                        FinLUomName = ItemsUOMTableAdapter.getSingleUomName(FinLUom);
                        //listener.confirm(prd_ID, AdjHUom, AdjLUom, AdjHQty, AdjLQty, FinHUom, FinLUom, FinHUomName, FinLUomName, FinHQty, FinLQty, Integer.parseInt(pos), Integer.parseInt(index), spReasonList.get(spReason.getSelectedItemPosition()).getId());
                        listener.confirm(prd_ID,FinHUom, FinLUom , FinHQty, FinLQty, AdjHUom, AdjLUom, FinHUomName, FinLUomName, AdjHQty, AdjLQty, Integer.parseInt(pos), Integer.parseInt(index), spReasonList.get(spReason.getSelectedItemPosition()).getId());
                        dismiss();
                        // }
                    }
                }
                else {
                    //if (qtyValidation()) {

                    clearFocus();
                    FinHUomName = ItemsUOMTableAdapter.getSingleUomName(FinHUom);
                    FinLUomName = ItemsUOMTableAdapter.getSingleUomName(FinLUom);
                    //listener.confirm(prd_ID, AdjHUom, AdjLUom, AdjHQty, AdjLQty, FinHUom, FinLUom, FinHUomName, FinLUomName, FinHQty, FinLQty, Integer.parseInt(pos), Integer.parseInt(index), spReasonList.get(spReason.getSelectedItemPosition()).getId());
                    listener.confirm(prd_ID,FinHUom, FinLUom , FinHQty, FinLQty, AdjHUom, AdjLUom, FinHUomName, FinLUomName, AdjHQty, AdjLQty, Integer.parseInt(pos), Integer.parseInt(index), spReasonList.get(spReason.getSelectedItemPosition()).getId());

                    dismiss();
                    // }
                }
            }
        });

        etAdjHQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etAdjHQty.getText().clear();
                    isEditing = true;
                    runOneTime = true;
                    editTextFlag = "etAdjHQty";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if (etAdjHQty.getText().length() == 0) {
                        lid_AdjHigherQty = "0";
                        etAdjHQty.setText(lid_AdjHigherQty);
                    }
//                    if(weighingItem.equals("Y")){
//                        calculateAdjTotalDB();
//                        calculateLoadInHDataDB();
//                    }
//                    else {
                        calculateAdjTotal();
                        calculateLoadInHData();
//                    }

                }
            }
        });
        etAdjHQty.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                ConfirmBtnToggle(false);
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                handler.removeCallbacks(input_finish_checker);
            }

            @Override
            public void afterTextChanged(Editable s) {
                // if(runOneTime){
                if (isEditing) {
                    //  spReason.setSelection(0);
                    String strText = s.toString().trim();
                    // if(strText.length() > 0){
                    handler.postDelayed(input_finish_checker, delay);
                    //   }
                }
            }
            // }
        });

        etAdjLQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etAdjLQty.getText().clear();
                    isEditing = true;
                    runOneTime = true;
                    editTextFlag = "etAdjLQty";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if (etAdjLQty.getText().length() == 0) {
                        lid_AdjLowerQty = "0";
                        etAdjLQty.setText(lid_AdjLowerQty);
                    }
//                    if(weighingItem.equals("Y")){
//                        calculateAdjTotalDB();
//                        calculateLoadInHDataDB();
//                    }
//                    else {
                        calculateAdjTotal();
                        calculateLoadInHData();
//                    }
                }
            }
        });
        etAdjLQty.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                ConfirmBtnToggle(false);
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                handler.removeCallbacks(input_finish_checker);
            }

            @Override
            public void afterTextChanged(Editable s) {
                // if(runOneTime){
                if (isEditing) {
                    //   spReason.setSelection(0);
                    String strText = s.toString().trim();
                    // if(strText.length() > 0){
                    handler.postDelayed(input_finish_checker, delay);
                    //   }
                }
            }
            // }
        });

        etFinHQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etFinHQty.getText().clear();
                    isEditing = true;
                    runOneTime = true;
                    editTextFlag = "etLoadInHQty";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if (etFinHQty.getText().length() == 0) {
                        LI_H_Qty = "0";
                        etFinHQty.setText(LI_H_Qty);
                    }
                }
            }
        });
        etFinHQty.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                ConfirmBtnToggle(false);
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                handler.removeCallbacks(input_finish_checker);
            }

            @Override
            public void afterTextChanged(Editable s) {
                // if(runOneTime){
                if (isEditing) {
                    //   spReason.setSelection(0);
                    String strText = s.toString().trim();
                    // if(strText.length() > 0){
                    handler.postDelayed(input_finish_checker, delay);
                    //   }
                }
            }
            // }
        });

        etFinLQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etFinLQty.getText().clear();
                    isEditing = true;
                    runOneTime = true;
                    editTextFlag = "etLoadInLQty";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if (etFinLQty.getText().length() == 0) {
                        FinLQty = "0";
                        etFinLQty.setText(FinLQty);
                    }
                }
            }
        });
        etFinLQty.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                ConfirmBtnToggle(false);
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                handler.removeCallbacks(input_finish_checker);
            }

            @Override
            public void afterTextChanged(Editable s) {
                // if(runOneTime){
                if (isEditing) {
                    //   spReason.setSelection(0);
                    String strText = s.toString().trim();
                    // if(strText.length() > 0){
                    handler.postDelayed(input_finish_checker, delay);
                    //   }
                }
            }
            // }
        });


    }

    private void initData() {
        tvPrdCode.setText(prd_Code);
        tvPrdName.setText(prd_Name);
        tvLiHQty.setText(LiHQty);
        tvLiLQty.setText(LiLQty);
        tvLiHUom.setText(LiHUomName);
        tvLiLUom.setText(LiLUomName);
        if(weighingItem.equals("Y")){
//            etAdjHQty.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
//            etAdjHQty.setInputType(InputType.TYPE_NUMBER_FLAG_DECIMAL);
            etAdjHQty.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
            // Force numeric keyboard with decimal
            etAdjHQty.setRawInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            // Optional: limit integer and decimal digits (7 digits before, 3 after for example)
            etAdjHQty.setFilters(new InputFilter[]{ new DecimalDigitsInputFilter(7, 3) });
        }
        else {
            etAdjHQty.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
            // Force numeric keyboard (integer)
            etAdjHQty.setRawInputType(InputType.TYPE_CLASS_NUMBER);
            etAdjHQty.setFilters(new InputFilter[]{ new InputFilter.LengthFilter(9) });
//            etAdjHQty.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
//            etAdjHQty.setInputType(InputType.TYPE_CLASS_NUMBER);
        }

//
//
        uomList.clear();
//        if(weighingItem.equals("Y")) {
//            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdUom(prd_ID,LiHUom));
//        }
//        else {
            //uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(prd_ID));
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(prd_ID,LiHUom));
//        }

//        if(weighingItem.equals("Y")){
//            tvLiTotal.setText("(" + String.format(Locale.US, "%.3f", calculateSysTotalDB()) +" "+RouteItemsSelUOMTableAdapter.getMinUom(prd_ID)+ ")");
//        }
//        else {
            tvLiTotal.setText("(" + calculateSysTotal() +" "+RouteItemsSelUOMTableAdapter.getMinUom(prd_ID)+ ")");
//        }


        setupSpAdjUom();
        setupSpLoadInUom();
    }

    private void setupSpAdjUom() {
        spAdjHUomList.clear();
        spAdjHUomList.addAll(uomList);
        int pos = -1;
        for (int i = 0; i < uomList.size(); i++) {
            if (AdjHUom.equals(uomList.get(i).getUomID())) {
                pos = i;
            }


        }
        spAdjHUomAdapter = new SpinnerAdapterUOM(mContext, spAdjHUomList);
        spAdjHUom.setAdapter(spAdjHUomAdapter);
        if (pos != -1) {
            spAdjHUom.setSelection(pos);
        }

        spAdjHUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    adjFlagH = true;
                    spAdjHUom.performClick();
                } else {
                    adjFlagH = false;
                }
            }
        });

        spAdjHUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (!adjFlagH) {
                    etAdjHQty.setText(AdjHQty);
                } else {
                    if (loadInHCalAutoFlag) {
                        etAdjHQty.setText(AdjHQty);
                        loadInHCalAutoFlag = false;
                    } else {
                        AdjHQty = "0";
                        AdjHUom = "0";
                        etAdjHQty.setText(AdjHQty);
                        AdjLQty = "0";
                        AdjLUom = "0";
                    }
                }
                AdjHUom = spAdjHUomList.get(position).getUomID();
//                if(weighingItem.equals("Y")) {
//                    calculateAdjTotalDB();
//                    calcuateBalanceQtyDB();
//                }
//                else {
                    calculateAdjTotal();
                    calcuateBalanceQty();
//                }


                //lowerUom
                int pos = getAdjLUomList();
                if (spAdjLUomList.size() == 0) {
                    AdjLQty = "0";
                    AdjLUom = "0";
                    etAdjLQty.setText(AdjLQty);
                    disableView(relAdjLowerUomParent);
                } else {
                    enableView(relAdjLowerUomParent);
                }
                spAdjLUomAdapter = new SpinnerAdapterUOM(mContext, spAdjLUomList);
                spAdjLUom.setAdapter(spAdjLUomAdapter);
                if (pos != -1) {
                    spAdjLUom.setSelection(pos);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        spAdjLUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    adjFlagL = true;
                    spAdjLUom.performClick();
                } else {
                    adjFlagL = false;
                }
            }
        });

        spAdjLUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (adjFlagL) {
                    AdjLQty = "0";
                    etAdjLQty.setText(AdjLQty);

                } else {
                    if (loadInLCalAutoFlag) {
                        etAdjLQty.setText(AdjLQty);
                        loadInLCalAutoFlag = false;
                    } else {
                        etAdjLQty.setText(AdjLQty);
                    }
                }

                AdjLUom = spAdjLUomList.get(position).getUomID();
//                if(weighingItem.equals("Y")){
//                    calculateAdjTotalDB();
//                    calcuateBalanceQtyDB();
//                }
//                else {
                    calculateAdjTotal();
                    calcuateBalanceQty();
//                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

    }
    private void setupSpLoadInUom() {
        spFinHUomList.clear();
        spFinHUomList.addAll(uomList);
        int pos = -1;
        for (int i = 0; i < uomList.size(); i++) {
            if (FinHUom.equals(uomList.get(i).getUomID())) {
                pos = i;
            }
        }
        spFinHUomAdapter = new SpinnerAdapterUOM(mContext, spFinHUomList);
        spFinHUom.setAdapter(spFinHUomAdapter);
        if (pos != -1) {
            spFinHUom.setSelection(pos);
        }

        spFinHUom.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                loadInHCalAutoFlag = false;
                return false;
            }
        });

        spFinHUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    loadInFlagH = true;
                    spFinHUom.performClick();
                } else {
                    loadInFlagH = false;
                }
            }
        });
        spFinHUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (!loadInFlagH) {
                    etFinHQty.setText(FinHQty);
                } else {
                    if (loadInHCalAutoFlag) {
                        loadInHCalAutoFlag = false;
                    } else {
                        FinHQty = "0";
                        FinHUom = "0";
                        FinLQty = "0";
                        FinLUom = "0";
                        etFinHQty.setText(FinHQty);

                    }

                }

                FinHUom = spFinHUomList.get(position).getUomID();
//                if(weighingItem.equals("Y")){
//                    calculateLoadInInputTotalDB();
//                    calcuateBalanceQtyDB();
//                }
//                else {
                    calculateLoadInInputTotal();
                    calcuateBalanceQty();
//                }


                //lowerUom
                int pos = getLoadInLUomList();
                if (spFinLUomList.size() == 0) {
                    FinLQty = "0";
                    FinLUom = "0";
                    etFinLQty.setText(FinLQty);
                    disableView(relFinLUomParent);
                } else {
                    enableView(relFinLUomParent);
                }

                spFinLUomAdapter = new SpinnerAdapterUOM(mContext, spFinLUomList);
                spFinLUom.setAdapter(spFinLUomAdapter);
                if (loadInLCalAutoFlag) {
//                    if(weighingItem.equals("Y")){
//                        calculateLoadInLDataDB();
//                    }
//                    else {
                        calculateLoadInLData();
//                    }
                    loadInLCalAutoFlag = false;

                } else {
                    if (pos != -1) {
                        spFinLUom.setSelection(pos);
                    }
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        spFinLUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    loadInFlagL = true;
                    spFinLUom.performClick();
                } else {
                    loadInFlagL = false;
                }
            }
        });
        spFinLUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (loadInFlagL) {
                    FinLQty = "0";
                }
                etFinLQty.setText(FinLQty);
                FinLUom = spFinLUomList.get(position).getUomID();
//                if(weighingItem.equals("Y")){
//                    calculateLoadInInputTotalDB();
//                    calcuateBalanceQtyDB();
//                }
//                else {
                    calculateLoadInInputTotal();
                    calcuateBalanceQty();
//                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

    }
    public String getUpc(String UomID) {
        String upc = "0";
        for (int i = 0; i < uomList.size(); i++) {
            if (UomID.equals(uomList.get(i).getUomID())) {
                upc = uomList.get(i).getUpc();
            }
        }
        return upc;
    }

    public int calculateSysTotal() {

        int systotal = 0;
        try {
            systotal = (Integer.parseInt(LiHQty) * Integer.parseInt(getUpc(LiHUom))) +
                    (Integer.parseInt(LiLQty) * Integer.parseInt(getUpc(LiLUom)));

        } catch (Exception e) {

        }
        return systotal;
    }
    public double calculateSysTotalDB() {

        double systotal = 0;
        try {
            systotal = (Double.parseDouble(LiHQty) * Double.parseDouble(getUpc(LiHUom))) +
                    (Double.parseDouble(LiLQty) * Double.parseDouble(getUpc(LiLUom)));

        } catch (Exception e) {

        }
        return systotal;
    }


    public int calcuateBalanceQty() {
        int balTotal = calculateSysTotal() - (calculateLoadInInputTotal() + calculateAdjTotal());

        //   tvBalanceTotal.setText("(" + balTotal + " Pc)");
        tvBalanceTotal.setText("(" + balTotal +  " "+RouteItemsSelUOMTableAdapter.getMinUom(prd_ID)+ ")");

        if(balTotal == 0){
            ConfirmBtnToggle(true);
        }else{
            ConfirmBtnToggle(false);
        }
        return balTotal;
    }
    public double calcuateBalanceQtyDB() {
        double balTotal = calculateSysTotalDB() - (calculateLoadInInputTotalDB() + calculateAdjTotalDB());

        //   tvBalanceTotal.setText("(" + balTotal + " Pc)");
        tvBalanceTotal.setText("(" + String.format(Locale.US, "%.3f", balTotal)  +  " "+RouteItemsSelUOMTableAdapter.getMinUom(prd_ID)+ ")");

        if(balTotal == 0){
            ConfirmBtnToggle(true);
        }else{
            ConfirmBtnToggle(false);
        }
        return balTotal;
    }

    private void ConfirmBtnToggle(boolean flag){
        //if(flag){
        btnConfirm.setEnabled(true);
        btnConfirm.setAlpha(1f);
        //}else{
        //    btnConfirm.setEnabled(false);
        //    btnConfirm.setAlpha(0.5f);
        //}

    }
    public void calculateLoadInHData() {

        int loadInCurrentTotal = calculateSysTotal() - calculateAdjTotal();
        for (int i = 0; i < spFinHUomList.size(); i++) {
            if (loadInCurrentTotal / Integer.parseInt(spFinHUomList.get(i).getUpc()) != 0) {
                FinHQty = String.valueOf(loadInCurrentTotal / Integer.parseInt(spFinHUomList.get(i).getUpc()));
                FinHUom = spFinHUomList.get(i).getUomID();
                loadInHCalAutoFlag = true;
                loadInLCalAutoFlag = true;
                etFinHQty.setText(FinHQty);
                spFinHUom.setSelection(i);
                break;
            } else {
                if (loadInCurrentTotal == 0) {
                    FinHQty = String.valueOf(loadInCurrentTotal / Integer.parseInt(spFinHUomList.get(i).getUpc()));
                    FinHUom = "0";
                    etFinHQty.setText(FinHQty);
                    spFinHUom.setSelection(0);
                }
            }
        }
        calculateLoadInLData();
    }
    public void calculateLoadInHDataDB() {
        double loadInCurrentTotal = calculateSysTotalDB() - calculateAdjTotalDB();
        for (int i = 0; i < spFinHUomList.size(); i++) {
            if (loadInCurrentTotal / Double.parseDouble(spFinHUomList.get(i).getUpc()) != 0) {
                FinHQty = String.format(Locale.US, "%.3f", loadInCurrentTotal / Double.parseDouble(spFinHUomList.get(i).getUpc())) ;
                // String.valueOf(loadInCurrentTotal / Double.parseDouble(spFinHUomList.get(i).getUpc()));
                FinHUom = spFinHUomList.get(i).getUomID();
                loadInHCalAutoFlag = true;
                loadInLCalAutoFlag = true;
                etFinHQty.setText(FinHQty);
                spFinHUom.setSelection(i);
                break;
            } else {
                if (loadInCurrentTotal == 0) {
                    FinHQty = String.valueOf(loadInCurrentTotal / Double.parseDouble(spFinHUomList.get(i).getUpc()));
                    FinHUom = "0";
                    etFinHQty.setText(FinHQty);
                    spFinHUom.setSelection(0);
                }
            }
        }
        calculateLoadInLDataDB();
    }


    public int calculateAdjTotal() {
        int AdjTotal = 0;
        try {
            if (spAdjLUomList.size() == 0) {
                AdjTotal = Integer.parseInt(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etAdjHQty.getText().toString().trim());

            } else {
                AdjTotal = Integer.parseInt(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etAdjHQty.getText().toString().trim()) +
                        Integer.parseInt(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc()) *
                                Integer.parseInt(etAdjLQty.getText().toString().trim());

            }

        } catch (Exception e) {
        }

        // tvAdjTotal.setText("(" + AdjTotal + " Pc)");
        tvAdjTotal.setText("(" + AdjTotal +  " "+RouteItemsSelUOMTableAdapter.getMinUom(prd_ID)+ ")");
        return AdjTotal;


    }
    public double calculateAdjTotalDB() {
        double AdjTotal = 0;
        try {
            if (spAdjLUomList.size() == 0) {
                Log.d("adjqty",etAdjHQty.getText().toString());
                AdjTotal = Double.parseDouble(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc())
                        * Double.parseDouble(etAdjHQty.getText().toString().trim());

            } else {
                AdjTotal = Double.parseDouble(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc())
                        * Double.parseDouble(etAdjHQty.getText().toString().trim()) +
                        Double.parseDouble(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc()) *
                                Double.parseDouble(etAdjLQty.getText().toString().trim());

            }

        } catch (Exception e) {
        }

        // tvAdjTotal.setText("(" + AdjTotal + " Pc)");


        tvAdjTotal.setText("(" + String.format(Locale.US, "%.3f", AdjTotal) +  " "+RouteItemsSelUOMTableAdapter.getMinUom(prd_ID)+ ")");
        return AdjTotal;


    }


    public void calculateLoadInLData() {
        try {

            int loadInCurrentTotal = calculateSysTotal() - calculateAdjTotal();
            for (int i = 0; i < spFinLUomList.size(); i++) {

                int loadInBalance = loadInCurrentTotal - ((Integer.parseInt(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc()) *
                        Integer.parseInt(etFinHQty.getText().toString().trim())));
                if (loadInBalance % Integer.parseInt(spFinLUomList.get(i).getUpc()) == 0) {
                    FinLQty = String.valueOf(loadInBalance / Integer.parseInt(spFinLUomList.get(i).getUpc()));
                    etFinLQty.setText(FinLQty);
                    FinLUom = spFinLUomList.get(i).getUomID();
                    spFinLUom.setSelection(i);
                    break;
                }

            }

            calculateLoadInInputTotal();
            calcuateBalanceQty();
        }
        catch (Exception ex)
        {

        }
    }
    public void calculateLoadInLDataDB() {

        try {
            double loadInCurrentTotal = calculateSysTotal() - calculateAdjTotal();
            for (int i = 0; i < spFinLUomList.size(); i++) {

                double loadInBalance = loadInCurrentTotal - ((Double.parseDouble(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc()) *
                        Double.parseDouble(etFinHQty.getText().toString().trim())));
                if (loadInBalance % Double.parseDouble(spFinLUomList.get(i).getUpc()) == 0) {
                    FinLQty = String.valueOf(loadInBalance / Double.parseDouble(spFinLUomList.get(i).getUpc()));
                    etFinLQty.setText(String.format(Locale.US, "%.3f", FinLQty));
                    FinLUom = spFinLUomList.get(i).getUomID();
                    spFinLUom.setSelection(i);
                    break;
                }

            }

            calculateLoadInInputTotalDB();
            calcuateBalanceQtyDB();
        }
        catch (Exception ex)
        {

        }
    }


    public int calculateLoadInInputTotal() {
        int Total = 0;
        try {
            if (spFinLUomList.size() == 0) {
                Total = Integer.parseInt(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etFinHQty.getText().toString().trim());

            } else {
                Total = Integer.parseInt(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etFinHQty.getText().toString().trim()) +
                        Integer.parseInt(spFinLUomList.get(spFinLUom.getSelectedItemPosition()).getUpc()) *
                                Integer.parseInt(etFinLQty.getText().toString().trim());

            }

        } catch (Exception e) {
        }
        //tvFinalTotal.setText("(" + Total + " Pc)");
        tvFinalTotal.setText("(" + Total + " "+RouteItemsSelUOMTableAdapter.getMinUom(prd_ID)+")");
        if(Total>0) {

            spReason.setEnabled(true);
            spReason.setAlpha(1.0f);
        }
        else {
            spReason.setEnabled(false);
            spReason.setAlpha(0.5f);
        }
        return Total;
    }
    public double calculateLoadInInputTotalDB() {
        double Total = 0;
        try {
            if (spFinLUomList.size() == 0) {
                Total = Double.parseDouble(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc())
                        *  Double.parseDouble(etFinHQty.getText().toString().trim());

            } else {
                Total =  Double.parseDouble(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc())
                        *  Double.parseDouble(etFinHQty.getText().toString().trim()) +
                        Double.parseDouble(spFinLUomList.get(spFinLUom.getSelectedItemPosition()).getUpc()) *
                                Double.parseDouble(etFinLQty.getText().toString().trim());

            }

        } catch (Exception e) {
        }
        //tvFinalTotal.setText("(" + Total + " Pc)");
        tvFinalTotal.setText("(" + String.format(Locale.US, "%.3f", Total) + " "+RouteItemsSelUOMTableAdapter.getMinUom(prd_ID)+")");
        if(Total>0) {

            spReason.setEnabled(true);
            spReason.setAlpha(1.0f);
        }
        else {
            spReason.setEnabled(false);
            spReason.setAlpha(0.5f);
        }
        return Total;
    }
    /*


     */

    private void disableView(ViewGroup layout) {
        layout.setAlpha(0.7f);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(false);
            child.setClickable(false);
            if (child instanceof ViewGroup)
                disableView((ViewGroup) child);
        }
    }

    private void enableView(ViewGroup layout) {
        layout.setAlpha(1f);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(true);
            child.setClickable(true);
            if (child instanceof ViewGroup)
                enableView((ViewGroup) child);
        }
    }

    private void clearFocus() {
        etFinHQty.clearFocus();
        etFinLQty.clearFocus();
        etAdjLQty.clearFocus();
        etAdjHQty.clearFocus();
    }


    private void getIntentData() {

        prd_ID = getArguments().getString("prd_ID");
        prd_Name = getArguments().getString("prd_Name");
//        prd_NameArabic = getArguments().getString("prd_NameArabic");
        prd_Code = getArguments().getString("prd_Code");
        LiHQty = getArguments().getString("LiHQty");
        LiLQty = getArguments().getString("LiLQty");
        LiHUomName = getArguments().getString("LiHUomName");
        LiLUomName = getArguments().getString("LiLUomName");
        LiHUomUpc = getArguments().getString("LiHUomUpc");
        LiLUomUpc = getArguments().getString("LiLUomUpc");
        LiHUom = getArguments().getString("LiHUom");
        LiLUom = getArguments().getString("LiLUom");

        AdjHQty = getArguments().getString("AdjHQty");
        AdjLQty = getArguments().getString("AdjLQty");
        AdjHUomName = getArguments().getString("AdjHUomName");
        AdjLUomName = getArguments().getString("AdjLUomName");
        AdjHUomUpc = getArguments().getString("AdjHUomUpc");
        AdjLUomUpc = getArguments().getString("AdjLUomUpc");
        AdjHUom = getArguments().getString("AdjHUom");
        AdjLUom = getArguments().getString("AdjLUom");

        FinHQty = getArguments().getString("FinHQty");
        FinLQty = getArguments().getString("FinLQty");
        FinHUomName = getArguments().getString("FinHUomName");
        FinLUomName = getArguments().getString("FinLUomName");
        FinHUomUpc = getArguments().getString("FinHUomUpc");
        FinLUomUpc = getArguments().getString("FinLUomUpc");
        FinHUom = getArguments().getString("FinHUom");
        FinLUom = getArguments().getString("FinLUom");

        reasonId = getArguments().getString("reasonId");
        index = getArguments().getString("index");
        pos = getArguments().getString("pos");
        weighingItem = getArguments().getString("WeighingItem");

    }


    private void cast(View view) {

        tvPrdCode = view.findViewById(R.id.tv_itmCode_delivery_detail_fragment);
        tvPrdName = view.findViewById(R.id.tv_item_name_delivery_detail_fragment);
        tvLiHUom = view.findViewById(R.id.tv_li_higher_uom_delivery_detail_fragment);
        tvLiLUom = view.findViewById(R.id.tv_li_lower_uom_delivery_detail_fragment);
        tvLiHQty = view.findViewById(R.id.tv_li_higher_qty_delivery_detail_fragment);
        tvLiLQty = view.findViewById(R.id.tv_li_lower_qty_delivery_detail_fragment);

        tvLiTotal= view.findViewById(R.id.tv_total_li_delivery_detail_fragment);
        tvFinalTotal = view.findViewById(R.id.tv_AdjTotal_delivery_detail_fragment);
        tvAdjTotal= view.findViewById(R.id.tv_final_qty_delivery_detail_fragment);

        spAdjHUom = view.findViewById(R.id.sp_higher_uom_adj_delivery_detail_fragment);
        spAdjLUom = view.findViewById(R.id.sp_adj_lower_delivery_detail_fragment);


        etFinHQty = view.findViewById(R.id.et_adj_qty_delivery_detail_fragment);
        etAdjHQty = view.findViewById(R.id.et_fin_higher_qty_delivery_detail_fragment);


        etAdjLQty = view.findViewById(R.id.et_adj_lower_qty_delivery_detail_fragment);
        spFinHUom = view.findViewById(R.id.sp_fin_higher_delivery_detail_fragment);
        spFinLUom = view.findViewById(R.id.sp_fin_lower_delivery_detail_fragment);

        etFinLQty = view.findViewById(R.id.et_fin_lower_delivery_detail_fragment);

        ivAdjHPlus = view.findViewById(R.id.iv_plus_delivery_detail_fragment);
        ivAdjLPlus = view.findViewById(R.id.iv_plus_adj_right_delivery_detail_fragment);
        ivAdjHMinus = view.findViewById(R.id.iv_minus_adj_delivery_detail_fragment);
        ivAdjLMinus = view.findViewById(R.id.iv_minus_lower_adj_delivery_detail_fragment);
        ivLoadInHPlus = view.findViewById(R.id.iv_plus_fin_delivery_detail_fragment);
        ivLoadInLPlus = view.findViewById(R.id.iv_final_plus_lower_delivery_detail_fragment);
        ivLoadInHMinus = view.findViewById(R.id.iv_minus_fin_delivery_detail_fragment);
        ivLoadInLMinus = view.findViewById(R.id.iv_minus_fin_lower_delivery_detail_fragment);



        rlAdjHPlus = view.findViewById(R.id.rl_adj_plus_higher_delivery_detail_fragment);
        rlAdjLPlus = view.findViewById(R.id.rl_adj_plus_lower_delivery_detail_fragment);
        rlAdjHMinus = view.findViewById(R.id.rl_adj_minus_higher_delivery_detail_fragment);
        rlAdjLMinus = view.findViewById(R.id.rl_adj_lower_minus_higher_delivery_detail_fragment);
        rlFinHPlus = view.findViewById(R.id.rl_fin_qty_plus_higher_delivery_detail_fragment);
        rlFinHMinus = view.findViewById(R.id.rl_fin_minus_higher_delivery_detail_fragment);
        rlFinLPlus = view.findViewById(R.id.rl_final_plus_lower_delivery_detail_fragment);
        rlFinLMinus = view.findViewById(R.id.rl_final_minus_lower_delivery_detail_fragment);
        relAdjHigherUomParent = view.findViewById(R.id.rl_parent_adj_higher_delivery_detail_fragment);
        relAdjLowerUomParent = view.findViewById(R.id.rl_parent_adj_lower_delivery_detail_fragment);
        relFinHUomParent = view.findViewById(R.id.rl_parent_final_higher_delivery_detail_fragment);
        relFinLUomParent = view.findViewById(R.id.rl_parent_final_lower_delivery_detail_fragment);




        tvBalanceTotal = view.findViewById(R.id.tv_balance_total_delivery_detail_fragment);
        btnConfirm = view.findViewById(R.id.btn_confirm_delivery_detail_fragment);
        ivCancel = view.findViewById(R.id.iv_close_load_out_fragment);
        spReason = view.findViewById(R.id.sp_reason_dispatch);
    }

    private void setSpinnerAdjHigherUom() {
        String[] sections = {"Case(96)","Outer(48)","Dozen(12)","Piece(1)"};
        for (int i = 0; i <4; i++) {
            SpinnerDataModelUOM model = new SpinnerDataModelUOM();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spAdjHUomList.add(model);
        }
        spAdjHUomAdapter = new SpinnerAdapterUOM(getContext(), spAdjHUomList);
        spAdjHUom.setAdapter(spAdjHUomAdapter);
    }

    private void setSpinnerAdjLowerUom() {
        String[] sections = {"Case(96)","Outer(48)","Dozen(12)","Piece(1)"};
        for (int i = 0; i <4; i++) {
            SpinnerDataModelUOM model = new SpinnerDataModelUOM();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spAdjLUomList.add(model);
        }
        spAdjLUomAdapter = new SpinnerAdapterUOM(getContext(), spAdjLUomList);
        spAdjLUom.setAdapter(spAdjLUomAdapter);
    }

    private void setSpinnerFinalHigherUom() {
        String[] sections = {"Case(96)","Outer(48)","Dozen(12)","Piece(1)"};
        for (int i = 0; i <4; i++) {
            SpinnerDataModelUOM model = new SpinnerDataModelUOM();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spFinHUomList.add(model);
        }
        spFinHUomAdapter = new SpinnerAdapterUOM(getContext(), spFinHUomList);
        spFinHUom.setAdapter(spFinHUomAdapter);
    }


    public int getAdjLUomList() {
        int pos = -1;
        spAdjLUomList.clear();
//        if(weighingItem.equals("Y")) {
//            double HUpc = Double.parseDouble(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());
//
//            for (int i = 0; i < uomList.size(); i++) {
//                if (Double.parseDouble(uomList.get(i).getUpc()) < HUpc) {
//                    spAdjLUomList.add(uomList.get(i));
//                }
//            }
//        }
//        else
//        {
            int HUpc = Integer.valueOf(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());

            for (int i = 0; i < uomList.size(); i++) {
                if (Integer.parseInt(uomList.get(i).getUpc()) < HUpc) {
                    spAdjLUomList.add(uomList.get(i));
                }
            }
//        }
        for (int i = 0; i < spAdjLUomList.size(); i++) {
            if (spAdjLUomList.get(i).getUomID().equals(AdjLUom)) {
                pos = i;
            }
        }
        return pos;
    }

    private boolean qtyValidation() {
//        if(weighingItem.equals("Y")){
//            double cal = calculateSysTotalDB() - (calculateAdjTotalDB() + calculateLoadInInputTotalDB());
//            if (cal == 0) {
//                return true;
//            } else {
//                Toast.makeText(mContext, getString(R.string.Balance_Pc_quantity_must_be_zero), Toast.LENGTH_SHORT).show();
//
//                return false;
//            }
//        }
//        else {
            int cal = calculateSysTotal() - (calculateAdjTotal() + calculateLoadInInputTotal());
            if (cal == 0) {
                return true;
            } else {
                Toast.makeText(mContext, getString(R.string.Balance_Pc_quantity_must_be_zero), Toast.LENGTH_SHORT).show();

                return false;
            }
//        }






    }

    public int getLoadInLUomList() {
        int pos = -1;
        spFinLUomList.clear();
//        if(weighingItem.equals("Y")){
//            double HUpc = Double.parseDouble(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc());
//            for (int i = 0; i < uomList.size(); i++) {
//                if (Double.parseDouble(uomList.get(i).getUpc()) < HUpc) {
//                    spFinLUomList.add(uomList.get(i));
//                }
//            }
//        }
//        else {
            int HUpc = Integer.valueOf(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc());
            for (int i = 0; i < uomList.size(); i++) {
                if (Integer.parseInt(uomList.get(i).getUpc()) < HUpc) {
                    spFinLUomList.add(uomList.get(i));
                }
            }
//        }
        for (int i = 0; i < spFinLUomList.size(); i++) {
            if (spFinLUomList.get(i).getUomID().equals(FinLUom)) {
                pos = i;
            }
        }
        return pos;
    }
    private Runnable input_finish_checker = new Runnable() {
        public void run() {
            if (System.currentTimeMillis() > (last_text_edit_time + delay - 500)) {
                switch (editTextFlag) {
                    case "etAdjHQty": {
//                        if(weighingItem.equals("Y")){
//                            if (etAdjHQty.getText().length() > 0) {
//                                double lowerTotalQty = 0;
//                                if (spAdjLUomList.size() != 0) {
//                                    lowerTotalQty = Double.parseDouble(etAdjLQty.getText().toString().trim()) *
//                                            Double.parseDouble(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc());
//                                }
//
//                                double balanceTotal = calculateSysTotalDB() - lowerTotalQty;
//                                double balanceHTotal = balanceTotal / Double.parseDouble(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());
//                                if (Double.parseDouble(etAdjHQty.getText().toString().trim()) > balanceHTotal) {
//                                    AdjHQty = String.format(Locale.US, "%.3f", balanceHTotal);
//                                    //String.valueOf(balanceHTotal);
//                                    etAdjHQty.setText(AdjHQty);
//                                } else {
//                                    AdjHQty = etAdjHQty.getText().toString().trim();
//                                }
//                            } else {
//                                AdjHQty = "0";
//                                etAdjHQty.setText(AdjHQty);
//                            }
//
//                            calculateAdjTotalDB();
//                            calculateLoadInHDataDB();
//                            etAdjHQty.setSelection(etAdjHQty.getText().length());
//                        }
//                        else {
                            if (etAdjHQty.getText().toString().contains(".")) {
                                etAdjHQty.setText("0");
                                etAdjHQty.setSelection(etAdjHQty.getText().length());
                            } else {
                                if (etAdjHQty.getText().length() > 0) {
                                    int lowerTotalQty = 0;
                                    if (spAdjLUomList.size() != 0) {
                                        lowerTotalQty = Integer.parseInt(etAdjLQty.getText().toString().trim()) *
                                                Integer.parseInt(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc());
                                    }

                                    int balanceTotal = calculateSysTotal() - lowerTotalQty;
                                    int balanceHTotal = balanceTotal / Integer.parseInt(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());
                                    if (Integer.parseInt(etAdjHQty.getText().toString().trim()) > balanceHTotal) {
                                        AdjHQty = String.valueOf(balanceHTotal);
                                        etAdjHQty.setText(AdjHQty);
                                    } else {
                                        AdjHQty = etAdjHQty.getText().toString().trim();
                                    }
                                } else {
                                    AdjHQty = "0";
                                    etAdjHQty.setText(AdjHQty);
                                }

                                calculateAdjTotal();
                                calculateLoadInHData();
                                etAdjHQty.setSelection(etAdjHQty.getText().length());
                            }
//                        }
                        break;
                    }
                    case "etLoadInHQty": {


//                        if(weighingItem.equals("Y")){
//                            if (etFinHQty.getText().length() > 0) {
//                                double lowerTotalQty = 0;
//                                if(spFinLUomList.size() != 0){
//                                    lowerTotalQty = Double.parseDouble(etFinLQty.getText().toString().trim()) *
//                                            Double.parseDouble(spFinLUomList.get(spFinLUom.getSelectedItemPosition()).getUpc());
//                                }
//
//                                double loadInCurrentTotal = calculateSysTotalDB() - calculateAdjTotalDB();
//                                double balanceTotal = loadInCurrentTotal - lowerTotalQty;
//                                double balanceHTotal = balanceTotal / Double.parseDouble(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc());
//                                if (Double.parseDouble(etFinHQty.getText().toString().trim()) > balanceHTotal) {
//                                    FinHQty =String.format(Locale.US, "%.3f", balanceHTotal) ;
//                                    //String.valueOf(balanceHTotal);
//                                    etFinHQty.setText(FinHQty);
//                                } else {
//                                    FinHQty = etFinHQty.getText().toString().trim();
//                                }
//                            } else {
//                                FinHQty = "0";
//                                etFinHQty.setText(FinHQty);
//                            }
//                            calculateLoadInInputTotalDB();
//                            calcuateBalanceQtyDB();
//                            etFinHQty.setSelection(etFinHQty.getText().length());
//                        }
//                        else {
                            if (etFinHQty.getText().toString().contains(".")) {
                                etFinHQty.setText("0");
                                etFinHQty.setSelection(etFinHQty.getText().length());
                            } else {
                                if (etFinHQty.getText().length() > 0) {
                                    int lowerTotalQty = 0;
                                    if (spFinLUomList.size() != 0) {
                                        lowerTotalQty = Integer.parseInt(etFinLQty.getText().toString().trim()) *
                                                Integer.parseInt(spFinLUomList.get(spFinLUom.getSelectedItemPosition()).getUpc());
                                    }

                                    int loadInCurrentTotal = calculateSysTotal() - calculateAdjTotal();
                                    int balanceTotal = loadInCurrentTotal - lowerTotalQty;
                                    int balanceHTotal = balanceTotal / Integer.parseInt(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc());
                                    if (Integer.parseInt(etFinHQty.getText().toString().trim()) > balanceHTotal) {
                                        FinHQty = String.valueOf(balanceHTotal);
                                        etFinHQty.setText(FinHQty);
                                    } else {
                                        FinHQty = etFinHQty.getText().toString().trim();
                                    }
                                } else {
                                    FinHQty = "0";
                                    etFinHQty.setText(FinHQty);
                                }
                                calculateLoadInInputTotal();
                                calcuateBalanceQty();
                                etFinHQty.setSelection(etFinHQty.getText().length());
                            }
//                        }

                        break;
                    }





                    case "etAdjLQty": {
//                        if(weighingItem.equals("Y")){
//                            if (etAdjLQty.getText().length() > 0) {
//                                double higherTotalQty = Double.parseDouble(etAdjHQty.getText().toString().trim()) *
//                                        Double.parseDouble(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());
//                                double balanceTotal = calculateSysTotalDB() - higherTotalQty;
//                                double balanceLTotal = balanceTotal / Double.parseDouble(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc());
//                                if (Double.parseDouble(etAdjLQty.getText().toString().trim()) > balanceLTotal) {
//                                    AdjLQty = String.format(Locale.US, "%.3f", balanceLTotal) ;
//                                    //String.valueOf(balanceLTotal);
//                                    etAdjLQty.setText(AdjLQty);
//                                } else {
//                                    AdjLQty = etAdjLQty.getText().toString().trim();
//                                }
//                            } else {
//                                AdjLQty = "0";
//                                etAdjLQty.setText(AdjLQty);
//                            }
//
//                            calculateAdjTotalDB();
//                            calculateLoadInHDataDB();
//                            etAdjLQty.setSelection(etAdjLQty.getText().length());
//                        }
//                        else {
                            if (etAdjLQty.getText().toString().contains(".")) {
                                etAdjLQty.setText("0");
                                etAdjLQty.setSelection(etAdjLQty.getText().length());
                            } else {
                                if (etAdjLQty.getText().length() > 0) {
                                    int higherTotalQty = Integer.parseInt(etAdjHQty.getText().toString().trim()) *
                                            Integer.parseInt(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());
                                    int balanceTotal = calculateSysTotal() - higherTotalQty;
                                    int balanceLTotal = balanceTotal / Integer.parseInt(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc());
                                    if (Integer.parseInt(etAdjLQty.getText().toString().trim()) > balanceLTotal) {
                                        AdjLQty = String.valueOf(balanceLTotal);
                                        etAdjLQty.setText(AdjLQty);
                                    } else {
                                        AdjLQty = etAdjLQty.getText().toString().trim();
                                    }
                                } else {
                                    AdjLQty = "0";
                                    etAdjLQty.setText(AdjLQty);
                                }

                                calculateAdjTotal();
                                calculateLoadInHData();
                                etAdjLQty.setSelection(etAdjLQty.getText().length());
                            }
//                        }
                        break;
                    }
                    case "etLoadInLQty": {

//                        if(weighingItem.equals("Y")){
//                            if (etFinLQty.getText().length() > 0) {
//                                double higherTotalQty = Double.parseDouble(etFinHQty.getText().toString().trim()) *
//                                        Double.parseDouble(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc());
//                                double loadInCurrentTotal = calculateSysTotalDB() - calculateAdjTotalDB();
//                                double balanceTotal = loadInCurrentTotal - higherTotalQty;
//                                double balanceHTotal = balanceTotal / Double.parseDouble(spFinLUomList.get(spFinLUom.getSelectedItemPosition()).getUpc());
//                                if (Double.parseDouble(etFinLQty.getText().toString().trim()) > balanceHTotal) {
//                                    FinLQty = String.format(Locale.US, "%.3f", balanceHTotal) ;
//                                    //String.valueOf(balanceHTotal);
//                                    etFinLQty.setText(FinLQty);
//                                } else {
//                                    FinLQty = etFinLQty.getText().toString().trim();
//                                }
//                            } else {
//                                FinLQty = "0";
//                                etFinLQty.setText(FinLQty);
//                            }
//                            calculateLoadInInputTotalDB();
//                            calcuateBalanceQtyDB();
//                            etFinLQty.setSelection(etFinLQty.getText().length());
//                        }
//                        else {
                            if (etFinLQty.getText().toString().contains(".")) {
                                etFinLQty.setText("0");
                                etFinLQty.setSelection(etFinLQty.getText().length());
                            } else {
                                if (etFinLQty.getText().length() > 0) {
                                    int higherTotalQty = Integer.parseInt(etFinHQty.getText().toString().trim()) *
                                            Integer.parseInt(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc());
                                    int loadInCurrentTotal = calculateSysTotal() - calculateAdjTotal();
                                    int balanceTotal = loadInCurrentTotal - higherTotalQty;
                                    int balanceHTotal = balanceTotal / Integer.parseInt(spFinLUomList.get(spFinLUom.getSelectedItemPosition()).getUpc());
                                    if (Integer.parseInt(etFinLQty.getText().toString().trim()) > balanceHTotal) {
                                        FinLQty = String.valueOf(balanceHTotal);
                                        etFinLQty.setText(FinLQty);
                                    } else {
                                        FinLQty = etFinLQty.getText().toString().trim();
                                    }
                                } else {
                                    FinLQty = "0";
                                    etFinLQty.setText(FinLQty);
                                }
                                calculateLoadInInputTotal();
                                calcuateBalanceQty();
                                etFinLQty.setSelection(etFinLQty.getText().length());
                            }
//                        }
                        break;
                    }

                }

            }
        }
    };


    private void setSpinnerFinalLowerUom() {
        String[] sections = {"Case(96)","Outer(48)","Dozen(12)","Piece(1)"};
        for (int i = 0; i <4; i++) {
            SpinnerDataModelUOM model = new SpinnerDataModelUOM();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spFinLUomList.add(model);
        }
        spFinLUomAdapter = new SpinnerAdapterUOM(getContext(), spFinLUomList);
        spFinLUom.setAdapter(spFinLUomAdapter);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public interface DeliveryDetailsFragmentListener {
        void confirm(String prd_ID,String adjHUom,String adjLUom,String adjHQty,String adjLQty,String LoadInHUom,String LoadInLUom,String LoadInHUomName, String LoadInLUomName,String LoadInHQty,String LoadInLQty,int pos,int index,String reasonId);
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
    public Boolean isDataChangeInAddNew() {
        //if (Double.parseDouble(etAdjHQty.getText().toString()) > 0) {
        if (Double.parseDouble(etFinHQty.getText().toString()) > 0) {
            return true;
        }
        else {
            return false;
        }
    }



}