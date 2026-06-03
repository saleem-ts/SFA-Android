package com.product.sfa.customer.customeroperation.salesjob.offtakesalesnew;


import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.DialogFragment;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class OffTakeSalesFragment extends DialogFragment  implements  CustomAlertDialogOld.OnAlertButtonClickListeners{
        String ItemID, ItemName, ItemCode, currHQty, currLQty,
                currHUom, currLUom, trnOutHQty, trnOutLQty, trnOutHUom,
                trnOutLUom, balHQty, balLQty, balHUom, balLUom,total,weighingItem;

        String pos, index;

        Context mContext;
        View view;
        TextView tvPrdCode, tvPrdName, tvCurrStkHUom, tvCurrStkLUom, tvCurrStkHQty, tvCurrStkLQty, tvCurrStkTotal;
        TextView tvBalHUom, tvBalHQty, tvBalLUom, tvBalLQty, tvBalanceTotal;
        EditText etTranoutHQty, etTranoutLQty;
        Spinner spTranOutHUom, spTranOutLUom;
        TextView tvTranOutTotal;
        RelativeLayout rlTranoutHPlus, rlTranOutLPlus, rlTranOutHMinus, rlTranOutLMinus;
        RelativeLayout rel_LTranOutUomParent;
        Button btnConfirm;
        LanguageManager languageManager;

        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
        ArrayList<SpinnerDataModelUOM> spTranOutHUomList = new ArrayList<>();
        ArrayList<SpinnerDataModelUOM> spTranOutLUomList = new ArrayList<>();


        SpinnerAdapterUOM spTranOutHUomAdapter;
        SpinnerAdapterUOM spTranOutLUomAdapter;


        OffTakeSalesListener listener;
        Handler handler = new Handler();
        long last_text_edit_time = 0;
        long delay = 700;
        boolean runOneTime = false;


        boolean adjFlagH = false;
        boolean adjFlagL = false;
        boolean loadInHCalAutoFlag = false;
        boolean loadInLCalAutoFlag = false;
        boolean isEditing = false;
        String editTextFlag = "";


        public OffTakeSalesFragment() {

        }

        public void onAttach(@NonNull Context context) {
            super.onAttach(context);
            this.mContext = context;
            listener = (OffTakeSalesListener) context;
            languageManager = new LanguageManager(mContext);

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

        public View onCreateView(LayoutInflater inflater, ViewGroup container,
                                 Bundle savedInstanceState) {

            view = inflater.inflate(R.layout.fragment_off_take_sales, container, false);
            try {
                ItemsUOMTableAdapter.init(mContext);
                RouteItemsSelUOMTableAdapter.init(mContext);
                getIntentData();
                cast(view);
                initData();
                action();
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
            }
            return view;
        }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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

        private void getIntentData() {

            ItemID = getArguments().getString("ItemID");
            ItemName = getArguments().getString("ItemName");
            ItemCode = getArguments().getString("ItemCode");
            currHQty = getArguments().getString("currHQty");
            currLQty = getArguments().getString("currLQty");
            currHUom = getArguments().getString("currHUom");
            currLUom = getArguments().getString("currLUom");
            trnOutHQty = getArguments().getString("trnOutHQty");
            trnOutLQty = getArguments().getString("trnOutLQty");
            trnOutHUom = getArguments().getString("trnOutHUom");
            trnOutLUom = getArguments().getString("trnOutLUom");
            balHQty = getArguments().getString("balHQty");
            balLQty = getArguments().getString("balLQty");
            balHUom = getArguments().getString("balHUom");
            balLUom = getArguments().getString("balLUom");
            weighingItem = getArguments().getString("weighingItem");
            index = getArguments().getString("index");
            pos = getArguments().getString("pos");


        }

        @Override
        public void onDismiss(@NonNull DialogInterface dialog) {
            super.onDismiss(dialog);
        }

        private void cast(View view) {
            try {

                tvPrdCode = view.findViewById(R.id.tv_item_code_transfer_out_fragment);
                tvPrdName = view.findViewById(R.id.tv_item_name_transfer_out_fragment);
                tvCurrStkHUom = view.findViewById(R.id.tv_case_curr_stk_transfer_out_fragment);
                tvCurrStkLUom = view.findViewById(R.id.tv_pc_curr_stk_transfer_out_fragment);
                tvCurrStkHQty = view.findViewById(R.id.tv_case_price_curr_stk_transfer_out_fragment);
                tvCurrStkLQty = view.findViewById(R.id.tv_pc_price_pc_stk_transfer_out_fragment);
                tvCurrStkTotal = view.findViewById(R.id.tv_case_transfer_out_fragment);
                spTranOutHUom = view.findViewById(R.id.sp_H_tran_out_fragment);
                spTranOutLUom = view.findViewById(R.id.sp_L_tran_out_fragment);
                etTranoutHQty = view.findViewById(R.id.et_minus_adj_tran_out_in_fragment);
                etTranoutLQty = view.findViewById(R.id.et_adj_right_tran_out_fragment);
                tvTranOutTotal = view.findViewById(R.id.tv_Total_adj_qty_tran_out);
                rlTranoutHPlus = view.findViewById(R.id.rl_tranout_plus_higher_tran_out_fragment);
                rlTranOutLPlus = view.findViewById(R.id.rl_tranout_plus_lower_tran_out_frag);
                rlTranOutHMinus = view.findViewById(R.id.rl_tranout_minus_higher_tran_out_fragment);
                rlTranOutLMinus = view.findViewById(R.id.rl_tran_out_lower_minus_higher_tran_out_frag);
                btnConfirm = view.findViewById(R.id.btn_confirm_transfer_out_qty_fragment);
                tvBalanceTotal = view.findViewById(R.id.tv_total_bal_tran_out_fragment);
                tvBalHUom = view.findViewById(R.id.tv_bal_h_uom_tran_out_fragment);
                tvBalHQty = view.findViewById(R.id.tv_bal_h_qty_transfr_out_fragment);
                tvBalLUom = view.findViewById(R.id.tv_bal_L_uom_trans_out_fragment);
                tvBalLQty = view.findViewById(R.id.tv_bal_L_qty_trans_out_fragment);
                rel_LTranOutUomParent = view.findViewById(R.id.rl_parent_adj_lower_load_in_frag);
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
            }


        }

        private void initData() {
            try {
                tvPrdCode.setText(ItemCode);
                tvPrdName.setText(ItemName);
//            tvCurrStkHUom.setText(ItemsUOMTableAdapter.getSingleUomName(currHUom));
//            tvCurrStkLUom.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom));
//            tvCurrStkHQty.setText(currHQty);
//            tvCurrStkLQty.setText(currLQty);

//            if (currHUom.equals("0")) {
//                tvCurrStkHUom.setText("-");
//            }
//
//            if (currLUom.equals("0")) {
//                tvCurrStkLUom.setText("-");
//            }

                uomList.clear();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));


                spTranOutHUom.setFocusableInTouchMode(true);
                spTranOutLUom.setFocusableInTouchMode(true);
                if (weighingItem.equals("Y"))
                    tvCurrStkTotal.setText("(" + calculateSysTotalDb() + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");
                else
                    tvCurrStkTotal.setText("(" + calculateSysTotal() + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");
                setupSpAdjUom();
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
            }

        }

        private void action() {
            try {
//            rlTranOutHMinus.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    clearFocus();
//                    if (Integer.parseInt(etTranoutHQty.getText().toString().trim()) > 0) {
//                        int value = Integer.parseInt(etTranoutHQty.getText().toString().trim());
//                        value = value - 1;
//                        trnOutHQty = String.valueOf(value);
//                        etTranoutHQty.setText(trnOutHQty);
////                        calculateAdjTotal();
////                        calcuateBalanceQty();
//
//                    }
//                }
//            });
                rlTranOutHMinus.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        clearFocus();
                        String qtyStr = etTranoutHQty.getText().toString().trim();

                        if ("Y".equalsIgnoreCase(weighingItem)) {
                            double value = 0.0;
                            try {
                                value = Double.parseDouble(qtyStr);
                            } catch (NumberFormatException e) {
                                value = 0.0;
                            }

                            if (value > 0.0) {
                                value = value - 1.0;
                                if (value <= 0.0) {
                                    etTranoutHQty.setText("0");
                                    trnOutHQty = "0";
                                } else {
                                    trnOutHQty = String.valueOf(value);
                                    etTranoutHQty.setText(trnOutHQty);
                                }
                            }

                        } else {

                            int value = 0;
                            try {
                                value = Integer.parseInt(qtyStr);
                            } catch (NumberFormatException e) {
                                value = 0;
                            }

                            if (value > 0) {
                                value = value - 1;
                                if (value <= 0) {
                                    etTranoutHQty.setText("0");
                                    trnOutHQty = "0";
                                } else {
                                    trnOutHQty = String.valueOf(value);
                                    etTranoutHQty.setText(trnOutHQty);
                                }
                            }
                        }

                    }
                });

//            rlTranoutHPlus.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    clearFocus();
//                    int adjTotal = calculateAdjTotal();
//////                    if (adjTotal < calculateSysTotal()) {
//////                        if (adjTotal + Integer.parseInt(spTranOutHUomList.get(spTranOutHUom.getSelectedItemPosition()).getUpc())
////                                <= calculateSysTotal()) {
//
//                            int value = Integer.parseInt(etTranoutHQty.getText().toString().trim());
//                            value = value + 1;
//                            trnOutHQty = String.valueOf(value);
//                            etTranoutHQty.setText(trnOutHQty);
////                            calculateAdjTotal();
////                            calcuateBalanceQty();
//
////                        }
//
//  //                  }
//                }
//            });
                rlTranoutHPlus.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        clearFocus();
                        int adjTotal = calculateAdjTotal();

                        String qtyStr = etTranoutHQty.getText().toString().trim();

                        if ("Y".equalsIgnoreCase(weighingItem)) {
                            double value = 0.0;
                            try {
                                value = Double.parseDouble(qtyStr);
                            } catch (NumberFormatException e) {
                                value = 0.0;
                            }

                            value = value + 1.0;
                            trnOutHQty = String.valueOf(value);
                            etTranoutHQty.setText(trnOutHQty);

                        } else {
                            int value = 0;
                            try {
                                value = Integer.parseInt(qtyStr);
                            } catch (NumberFormatException e) {
                                value = 0;
                            }

                            value = value + 1;
                            trnOutHQty = String.valueOf(value);
                            etTranoutHQty.setText(trnOutHQty);
                        }

                    }
                });


                rlTranOutLMinus.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        clearFocus();
                        if (Integer.parseInt(etTranoutLQty.getText().toString().trim()) > 0) {
                            int value = Integer.parseInt(etTranoutLQty.getText().toString().trim());
                            value = value - 1;
                            trnOutLQty = String.valueOf(value);
                            etTranoutLQty.setText(trnOutLQty);
//                        calculateAdjTotal();
//                        calcuateBalanceQty();

                        }
                    }
                });

                rlTranOutLPlus.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        clearFocus();
//                    int adjTotal = calculateAdjTotal();
//                    if (adjTotal < calculateSysTotal()) {
//                        if (adjTotal + Integer.parseInt(spTranOutLUomList.get(spTranOutLUom.getSelectedItemPosition()).getUpc())
//                                <= calculateSysTotal()) {
                        int value = Integer.parseInt(etTranoutLQty.getText().toString().trim());
                        value = value + 1;
                        trnOutLQty = String.valueOf(value);
                        etTranoutLQty.setText(trnOutLQty);
//                            calculateAdjTotal();
//                            calcuateBalanceQty();

//                        }
//                    }
                    }
                });


                btnConfirm.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

//                if (qtyValidation()) {
                        clearFocus();
                        listener.confirm(trnOutHUom, trnOutLUom, trnOutHQty, trnOutLQty, Integer.parseInt(pos), Integer.parseInt(index), total, ItemID);
                        dismiss();
//                }
                    }
                });

                etTranoutHQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                    @Override
                    public void onFocusChange(View v, boolean hasFocus) {
                        if (hasFocus) {
                            etTranoutHQty.getText().clear();
                            isEditing = true;
                            runOneTime = true;
                            editTextFlag = "etAdjHQty";
                        } else {
                            isEditing = false;
                            editTextFlag = "";
                            if (etTranoutHQty.getText().length() == 0) {
                                trnOutHQty = "0";
                                etTranoutHQty.setText(trnOutHQty);
                            }
//                        calculateAdjTotal();
//                        calcuateBalanceQty();
                        }
                    }
                });
                etTranoutHQty.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                    }

                    @Override
                    public void onTextChanged(CharSequence s, int start, int before, int count) {
                        handler.removeCallbacks(input_finish_checker);
                    }

                    @Override
                    public void afterTextChanged(Editable s) {
                        // if(runOneTime){
                        if (isEditing) {
                            ConfirmBtnToggle(false);
                            String strText = s.toString().trim();
                            // if(strText.length() > 0){
                            handler.postDelayed(input_finish_checker, delay);
                            //   }
                        }
                    }
                    // }
                });

                etTranoutLQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                    @Override
                    public void onFocusChange(View v, boolean hasFocus) {
                        if (hasFocus) {
                            etTranoutLQty.getText().clear();
                            isEditing = true;
                            runOneTime = true;
                            editTextFlag = "etAdjLQty";
                        } else {
                            isEditing = false;
                            editTextFlag = "";
                            if (etTranoutLQty.getText().length() == 0) {
                                trnOutLQty = "0";
                                etTranoutLQty.setText(trnOutLQty);
                            }
//                        calculateAdjTotal();
//                        calcuateBalanceQty();

                        }
                    }
                });
                etTranoutLQty.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                    }

                    @Override
                    public void onTextChanged(CharSequence s, int start, int before, int count) {
                        handler.removeCallbacks(input_finish_checker);
                    }

                    @Override
                    public void afterTextChanged(Editable s) {
                        // if(runOneTime){
                        if (isEditing) {
                            ConfirmBtnToggle(false);
                            String strText = s.toString().trim();
                            // if(strText.length() > 0){
                            handler.postDelayed(input_finish_checker, delay);
                            //   }
                        }
                    }
                    // }
                });
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
            }

        }

        private Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 500)) {
                    switch (editTextFlag) {
                        case "etAdjHQty": {
                            if (etTranoutHQty.getText().length() > 0) {
                                if(weighingItem.equals("Y")){
                                    double lowerTotalQty = 0;
                                    if (spTranOutLUomList.size() != 0) {
                                        lowerTotalQty = Double.parseDouble(etTranoutLQty.getText().toString().trim()) *
                                                Integer.parseInt(spTranOutLUomList.get(spTranOutLUom.getSelectedItemPosition()).getUpc());
                                    }

                                    double balanceTotal = calculateSysTotalDb() - lowerTotalQty;
                                    double balanceHTotal = balanceTotal / Integer.parseInt(spTranOutHUomList.get(spTranOutHUom.getSelectedItemPosition()).getUpc());
//                                if (Integer.parseInt(etTranoutHQty.getText().toString().trim()) > balanceHTotal) {
//                                    trnOutHQty = String.valueOf(balanceHTotal);
//                                    etTranoutHQty.setText(trnOutHQty);
//                                } else
                                    {
                                        trnOutHQty = etTranoutHQty.getText().toString().trim();
                                        etTranoutHQty.setText(trnOutHQty);
                                    }
                                    calculateAdjTotalDb();
                                    calcuateBalanceQtyDb();
                                }else{
                                    int lowerTotalQty = 0;
                                    if (spTranOutLUomList.size() != 0) {
                                        lowerTotalQty = Integer.parseInt(etTranoutLQty.getText().toString().trim()) *
                                                Integer.parseInt(spTranOutLUomList.get(spTranOutLUom.getSelectedItemPosition()).getUpc());
                                    }

                                    int balanceTotal = calculateSysTotal() - lowerTotalQty;
                                    int balanceHTotal = balanceTotal / Integer.parseInt(spTranOutHUomList.get(spTranOutHUom.getSelectedItemPosition()).getUpc());
//                                if (Integer.parseInt(etTranoutHQty.getText().toString().trim()) > balanceHTotal) {
//                                    trnOutHQty = String.valueOf(balanceHTotal);
//                                    etTranoutHQty.setText(trnOutHQty);
//                                } else
                                    {
                                        trnOutHQty = etTranoutHQty.getText().toString().trim();
                                        etTranoutHQty.setText(trnOutHQty);
                                    }
                                    calculateAdjTotal();
                                    calcuateBalanceQty();
                                }

                            } else {
                                trnOutHQty = "0";
                                etTranoutHQty.setText(trnOutHQty);
                            }
                            etTranoutHQty.setSelection(etTranoutHQty.getText().length());
                            ConfirmBtnToggle(true);
                            break;
                        }
                        case "etAdjLQty": {
                            if (etTranoutLQty.getText().length() > 0) {
                                int higherTotalQty = Integer.parseInt(etTranoutHQty.getText().toString().trim()) *
                                        Integer.parseInt(spTranOutHUomList.get(spTranOutHUom.getSelectedItemPosition()).getUpc());
                                int balanceTotal = calculateSysTotal() - higherTotalQty;
                                int balanceLTotal = balanceTotal / Integer.parseInt(spTranOutLUomList.get(spTranOutLUom.getSelectedItemPosition()).getUpc());
//                                if (Integer.parseInt(etTranoutLQty.getText().toString().trim()) > balanceLTotal) {
//                                    trnOutLQty = String.valueOf(balanceLTotal);
//                                    etTranoutLQty.setText(trnOutLQty);
//                                } else
                                    {
                                    trnOutLQty = etTranoutLQty.getText().toString().trim();
                                    etTranoutLQty.setText(trnOutLQty);
                                }
                            } else {
                                trnOutLQty = "0";
                                etTranoutLQty.setText(trnOutLQty);
                            }
                            etTranoutLQty.setSelection(etTranoutLQty.getText().length());
                            calculateAdjTotal();
                            calcuateBalanceQty();
                            ConfirmBtnToggle(true);

                            break;
                        }

                    }

                }
            }
        };

        private void setupSpAdjUom() {
            try {
                spTranOutHUomList.clear();
                spTranOutHUomList.addAll(uomList);
                int pos = -1;
                for (int i = 0; i < uomList.size(); i++) {
                    if (trnOutHUom.equals(uomList.get(i).getUomID())) {
                        pos = i;
                    }


                }
                spTranOutHUomAdapter = new SpinnerAdapterUOM(mContext, spTranOutHUomList);
                spTranOutHUom.setAdapter(spTranOutHUomAdapter);
                if (pos != -1) {
                    spTranOutHUom.setSelection(pos);
                }

                spTranOutHUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                    @Override
                    public void onFocusChange(View v, boolean hasFocus) {
                        if (hasFocus) {
                            adjFlagH = true;
                            spTranOutHUom.performClick();
                        } else {
                            adjFlagH = false;
                        }
                    }
                });

                spTranOutHUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                        if (!adjFlagH) {
                            etTranoutHQty.setText(trnOutHQty);
                        } else {
                            if (loadInHCalAutoFlag) {
                                etTranoutHQty.setText(trnOutHQty);
                                loadInHCalAutoFlag = false;
                            } else {
                                trnOutHQty = "0";
                                trnOutHUom = "0";
                                etTranoutHQty.setText(trnOutHQty);
                                trnOutLQty = "0";
                                trnOutLUom = "0";
                            }
                        }
                        trnOutHUom = spTranOutHUomList.get(position).getUomID();
                        if (weighingItem.equals("Y")) {
                            calculateAdjTotalDb();
                            calcuateBalanceQtyDb();
                        } else {
                            calculateAdjTotal();
                            calcuateBalanceQty();
                        }

                        //lowerUom
                        int pos = getAdjLUomList();
                        if (spTranOutLUomList.size() == 0) {
                            trnOutLQty = "0";
                            trnOutLUom = "0";
                            etTranoutLQty.setText(trnOutLQty);
                            disableView(rel_LTranOutUomParent);
                        } else {
                            enableView(rel_LTranOutUomParent);
                        }
                        spTranOutLUomAdapter = new SpinnerAdapterUOM(mContext, spTranOutLUomList);
                        spTranOutLUom.setAdapter(spTranOutLUomAdapter);
                        if (pos != -1) {
                            spTranOutLUom.setSelection(pos);
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {

                    }
                });

                spTranOutLUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                    @Override
                    public void onFocusChange(View v, boolean hasFocus) {
                        if (hasFocus) {
                            adjFlagL = true;
                            spTranOutLUom.performClick();
                        } else {
                            adjFlagL = false;
                        }
                    }
                });

                spTranOutLUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                        if (adjFlagL) {
                            trnOutLQty = "0";
                            etTranoutLQty.setText(trnOutLQty);

                        } else {
                            if (loadInLCalAutoFlag) {
                                etTranoutLQty.setText(trnOutLQty);
                                loadInLCalAutoFlag = false;
                            } else {
                                etTranoutLQty.setText(trnOutLQty);
                            }
                        }

                        trnOutLUom = spTranOutLUomList.get(position).getUomID();
                        if (weighingItem.equals("Y")) {
                            calculateAdjTotalDb();
                            calcuateBalanceQtyDb();
                        } else {
                            calculateAdjTotal();
                            calcuateBalanceQty();
                        }

                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {

                    }
                });
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
            }

        }

        public int getAdjLUomList() {
            int pos = -1;
            spTranOutLUomList.clear();
            int HUpc = Integer.valueOf(spTranOutHUomList.get(spTranOutHUom.getSelectedItemPosition()).getUpc());

            for (int i = 0; i < uomList.size(); i++) {
                if (Integer.parseInt(uomList.get(i).getUpc()) < HUpc) {
                    spTranOutLUomList.add(uomList.get(i));
                }
            }
            for (int i = 0; i < spTranOutLUomList.size(); i++) {
                if (spTranOutLUomList.get(i).getUomID().equals(trnOutLUom)) {
                    pos = i;
                }
            }
            return pos;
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

                systotal = (Integer.parseInt(currHQty) * Integer.parseInt(getUpc(currHUom))) +
                        (Integer.parseInt(currLQty) * Integer.parseInt(getUpc(currLUom)));

            } catch (Exception ex) {
               // StackTraceElement element = ex.getStackTrace()[0];
               // String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
               // String fullMessage = String.valueOf(ex) + "\n" + location;
               // showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
            }
            return systotal;
        }
        public double calculateSysTotalDb() {

            double systotal = 0;
            try {

                systotal = (Double.parseDouble(currHQty) * Integer.parseInt(getUpc(currHUom))) +
                        (Double.parseDouble(currLQty) * Integer.parseInt(getUpc(currLUom)));

            } catch (Exception ex) {
                //StackTraceElement element = ex.getStackTrace()[0];
                //String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                //String fullMessage = String.valueOf(ex) + "\n" + location;
                //showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
            }
            return systotal;
        }

        public int calculateAdjTotal() {
            int AdjTotal = 0;
            try {
                if (spTranOutLUomList.size() == 0) {
                    AdjTotal = Integer.parseInt(spTranOutHUomList.get(spTranOutHUom.getSelectedItemPosition()).getUpc())
                            * Integer.parseInt(etTranoutHQty.getText().toString().trim());

                } else {
                    AdjTotal = Integer.parseInt(spTranOutHUomList.get(spTranOutHUom.getSelectedItemPosition()).getUpc())
                            * Integer.parseInt(etTranoutHQty.getText().toString().trim()) +
                            Integer.parseInt(spTranOutLUomList.get(spTranOutLUom.getSelectedItemPosition()).getUpc()) *
                                    Integer.parseInt(etTranoutLQty.getText().toString().trim());

                }

            } catch (Exception ex) {
//                StackTraceElement element = ex.getStackTrace()[0];
//                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//                String fullMessage = String.valueOf(ex) + "\n" + location;
//                showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
            }

            tvTranOutTotal.setText("(" + AdjTotal + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");
            total=String.valueOf(AdjTotal);
            return AdjTotal;


        }
        public double calculateAdjTotalDb() {
            double AdjTotal = 0;
            try {
                if (spTranOutLUomList.size() == 0) {
                    AdjTotal = Integer.parseInt(spTranOutHUomList.get(spTranOutHUom.getSelectedItemPosition()).getUpc())
                            * Double.parseDouble(etTranoutHQty.getText().toString().trim());

                } else {
                    AdjTotal = Integer.parseInt(spTranOutHUomList.get(spTranOutHUom.getSelectedItemPosition()).getUpc())
                            * Double.parseDouble(etTranoutHQty.getText().toString().trim()) +
                            Integer.parseInt(spTranOutLUomList.get(spTranOutLUom.getSelectedItemPosition()).getUpc()) *
                                    Double.parseDouble(etTranoutLQty.getText().toString().trim());

                }

            } catch (Exception ex) {
//                StackTraceElement element = ex.getStackTrace()[0];
//                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//                String fullMessage = String.valueOf(ex) + "\n" + location;
//                showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
            }

            tvTranOutTotal.setText("(" + AdjTotal + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");
            total=String.valueOf(AdjTotal);
            return AdjTotal;


        }


        public int calcuateBalanceQty() {
            int balTotal = calculateSysTotal() - calculateAdjTotal();

//        int balHQty = 0;
//        balHQty = (Integer.parseInt(currHQty) - Integer.parseInt(etTranoutHQty.getText().toString().trim()));
//        tvBalHQty.setText(String.valueOf(balHQty));
//
//        int balLQty = 0;
//        balLQty = (Integer.parseInt(currLQty) - Integer.parseInt(etTranoutLQty.getText().toString().trim()));
//        tvBalLQty.setText(String.valueOf(balLQty));
            tvBalanceTotal.setText("(" + balTotal + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemID));

            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(balTotal));
            int higheruomqty = Integer.parseInt(returnArrayH[1]);
            balHQty = String.valueOf(higheruomqty);
            tvBalHQty.setText(balHQty);
            if (returnArrayH[0].equals("0")) {
                balHUom = "0";
                tvBalHUom.setText("-");
            } else {
                balHUom = returnArrayH[0];
                tvBalHUom.setText(returnArrayH[3]);
            }

            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
            int hloweruomqty = Integer.parseInt(returnArrayL[1]);
            balLQty = String.valueOf(hloweruomqty);
            tvBalLQty.setText(balLQty);
            if (returnArrayL[0].equals("0")) {
                balLUom = "0";
                tvBalLUom.setText("-");
            } else {
                balLUom = returnArrayL[0];
                tvBalLUom.setText(returnArrayL[3]);
            }

//        if (balTotal == 0) {
//            ConfirmBtnToggle(true);
//        } else {
//            ConfirmBtnToggle(false);
//        }
            return balTotal;
        }
        public double calcuateBalanceQtyDb() {
            double balTotal = calculateSysTotalDb() - calculateAdjTotalDb();

//        int balHQty = 0;
//        balHQty = (Integer.parseInt(currHQty) - Integer.parseInt(etTranoutHQty.getText().toString().trim()));
//        tvBalHQty.setText(String.valueOf(balHQty));
//
//        int balLQty = 0;
//        balLQty = (Integer.parseInt(currLQty) - Integer.parseInt(etTranoutLQty.getText().toString().trim()));
//        tvBalLQty.setText(String.valueOf(balLQty));
            tvBalanceTotal.setText("(" + balTotal + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemID));

            String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(balTotal));
            double higheruomqty = Double.parseDouble(returnArrayH[1]);
            balHQty = String.valueOf(higheruomqty);
            tvBalHQty.setText(balHQty);
            if (returnArrayH[0].equals("0")) {
                balHUom = "0";
                tvBalHUom.setText("-");
            } else {
                balHUom = returnArrayH[0];
                tvBalHUom.setText(returnArrayH[3]);
            }

            String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
            double hloweruomqty = Double.parseDouble(returnArrayL[1]);
            balLQty = String.valueOf(hloweruomqty);
            tvBalLQty.setText(balLQty);
            if (returnArrayL[0].equals("0")) {
                balLUom = "0";
                tvBalLUom.setText("-");
            } else {
                balLUom = returnArrayL[0];
                tvBalLUom.setText(returnArrayL[3]);
            }

//        if (balTotal == 0) {
//            ConfirmBtnToggle(true);
//        } else {
//            ConfirmBtnToggle(false);
//        }
            return balTotal;
        }

        private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
            String[] returnArray = {"0", "0", "0", "0"};
            try {
                if (Integer.parseInt(totalQty) != 0) {
                    int total = Integer.parseInt(totalQty);
                    for (int i = 0; i < uomList.size(); i++) {
                        if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                            returnArray[0] = uomList.get(i).getUomID();
                            returnArray[3] = uomList.get(i).getUomName();
                            returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                            returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                            break;
                        } else {
                            if (total == 0) {

                            }
                        }
                    }
                }
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
            }

            return returnArray;
        }
        private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
            String[] returnArray = {"0", "0", "0", "0"};
            try {
                if (Double.parseDouble(totalQty) != 0) {
                    double total = Double.parseDouble(totalQty);
                    for (int i = 0; i < uomList.size(); i++) {
                        if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                            returnArray[0] = uomList.get(i).getUomID();
                            returnArray[3] = uomList.get(i).getUomName();
                            returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                            returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                            break;
                        } else {
                            if (total == 0) {

                            }
                        }
                    }
                }
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
            }

            return returnArray;
        }

        private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
            String[] returnArray = {"0", "0", "0", "0"};
            try {
                if (Integer.parseInt(totalQty) != 0) {
                    int total = Integer.parseInt(totalQty);
                    for (int i = 0; i < uomList.size(); i++) {
                        if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
                            returnArray[0] = uomList.get(i).getUomID();
                            returnArray[3] = uomList.get(i).getUomName();
                            returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                            returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                            break;
                        } else {
                            if (total == 0) {

                            }
                        }
                    }
                }
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
            }

            return returnArray;
        }
        private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
            String[] returnArray = {"0", "0", "0", "0"};
            try {
                if (Double.parseDouble(totalQty) != 0) {
                    double total = Double.parseDouble(totalQty);
                    for (int i = 0; i < uomList.size(); i++) {
                        if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
                            returnArray[0] = uomList.get(i).getUomID();
                            returnArray[3] = uomList.get(i).getUomName();
                            returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                            returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                            break;
                        } else {
                            if (total == 0) {

                            }
                        }
                    }
                }
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
            }

            return returnArray;
        }

        private void ConfirmBtnToggle(boolean flag) {
            if (flag) {
                btnConfirm.setEnabled(true);
                btnConfirm.setAlpha(1f);
            } else {
                btnConfirm.setEnabled(false);
                btnConfirm.setAlpha(0.5f);
            }

        }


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

            etTranoutLQty.clearFocus();
            etTranoutHQty.clearFocus();
        }

        private boolean qtyValidation() {

            int cal = calculateSysTotal() - calculateAdjTotal();

            if (cal == 0) {
                return true;
            } else {

                Toast.makeText(mContext, getResources().getString(R.string.Balance_Pc_quantity_must_be_zero), Toast.LENGTH_SHORT).show();

                return false;
            }


        }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}

