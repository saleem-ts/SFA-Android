package com.product.sfa.inventory.loadRequest.loadrequestdetail.loadRequestDetailNew;
import static android.view.View.INVISIBLE;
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
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.DialogFragment;
import com.product.sfa.R;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.LoadRequestListener;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadRequestFragmentNew extends DialogFragment  {
        String ItemID, ItemName, ItemCode, currHQty, currLQty,
                currHUom, currLUom, trnOutHQty, trnOutLQty, trnOutHUom,
                trnOutLUom, balHQty, balLQty, balHUom, balLUom,total,weighingItem;

        String pos, index;
        View view,batch_header;

        Context mContext;

        TextView tvPrdCode, tvPrdName,tv_batch, tvCurrStkHUom, tvCurrStkLUom, tvCurrStkHQty, tvCurrStkLQty, tvCurrStkTotal;
        TextView tvBalHUom, tvBalHQty, tvBalLUom, tvBalLQty, tvBalanceTotal;
        EditText etTranoutHQty, etTranoutLQty;
        Spinner spTranOutHUom, spTranOutLUom;
        TextView tvTranOutTotal,tvCancel;
        RelativeLayout rlTranoutHPlus, rlTranOutLPlus, rlTranOutHMinus, rlTranOutLMinus,rl_header_cancel;
    TextView tvHUomQtypcs,tvLUomQtypcs,tvHUomQty,tvLuomQty,tvadjhuom,tvadjluom;

    LinearLayout llhuomval,llluomval,llhuom,llluom,ll_right_qty;
        TextView btnConfirm;
        LanguageManager languageManager;

        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
        ArrayList<SpinnerDataModelUOM> spTranOutHUomList = new ArrayList<>();
        ArrayList<SpinnerDataModelUOM> spTranOutLUomList = new ArrayList<>();


        SpinnerAdapterUOM spTranOutHUomAdapter;
        SpinnerAdapterUOM spTranOutLUomAdapter;


        LoadRequestListener listener;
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
    int totalQty = 0,totalQtyLower=0;
    double totalQtyLowerDb=0.0,totalQtyDb=0.0;


        public LoadRequestFragmentNew() {

        }

        public void onAttach(@NonNull Context context) {
            super.onAttach(context);
            ItemsUOMTableAdapter.init(context);
            RouteItemsSelUOMTableAdapter.init(mContext);
            this.mContext = context;
            listener = (LoadRequestListener) context;
            languageManager = new LanguageManager(mContext);

        }

//        public void onStart() {
//            super.onStart();
//
//            Dialog dialog = getDialog();
//            if (dialog != null) {
//                Window window = dialog.getWindow();
//                if (window != null) {
//                    window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
//                    window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
//                }
//            }
//
//        }
@Override
public void onStart() {
    super.onStart();

    Dialog dialog = getDialog();
    if (dialog != null) {
        dialog.setCanceledOnTouchOutside(false);
        setCancelable(false);
        Window window = dialog.getWindow();
        if (window != null) {

            window.setLayout(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );

            window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

            // 👇 bottom position
            window.setGravity(Gravity.BOTTOM);

            // 👇 slide animation
            window.setWindowAnimations(R.style.BottomDialogAnimation);

            // 👇 DULL EFFECT (Dimming)
            android.view.WindowManager.LayoutParams params = window.getAttributes();
            params.dimAmount = 0.7f;
            params.flags |= android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND;
            window.setAttributes(params);
        }
    }
}

        public View onCreateView(LayoutInflater inflater, ViewGroup container,
                                 Bundle savedInstanceState) {

            view = inflater.inflate(R.layout.fragment_load_request_new, container, false);
            getIntentData();
            cast(view);
            initData();
            action();
            return view;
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

//            tvPrdCode = view.findViewById(R.id.tv_item_code_transfer_out_fragment);
//            tvPrdName = view.findViewById(R.id.tv_item_name_transfer_out_fragment);
//            tvCurrStkHUom = view.findViewById(R.id.tv_case_curr_stk_transfer_out_fragment);
//            tvCurrStkLUom = view.findViewById(R.id.tv_pc_curr_stk_transfer_out_fragment);
//            tvCurrStkHQty = view.findViewById(R.id.tv_case_price_curr_stk_transfer_out_fragment);
//            tvCurrStkLQty = view.findViewById(R.id.tv_pc_price_pc_stk_transfer_out_fragment);
//            tvCurrStkTotal = view.findViewById(R.id.tv_case_transfer_out_fragment);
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
            tvCancel = view.findViewById(R.id.tv_cancel);
            rl_header_cancel = view.findViewById(R.id.rl_header_cancel);
            batch_header =  view.findViewById(R.id.layout_header_placeholder);

            tv_batch =batch_header.findViewById(R.id.tv_batch);
            tvPrdCode =batch_header.findViewById(R.id.tv_product_code);
            tvPrdName = batch_header.findViewById(R.id.tv_product_name);
            tvHUomQtypcs = batch_header.findViewById(R.id.huomqtyinpcs);
            tvLUomQtypcs = batch_header.findViewById(R.id.luomqtyinpcs);
            tvHUomQty = batch_header.findViewById(R.id.huomqty);
            tvLuomQty = batch_header.findViewById(R.id.luomqty);
            llhuomval = batch_header.findViewById(R.id.ll_huomval);
            llluomval = batch_header.findViewById(R.id.ll_luomval);
            llhuom = batch_header.findViewById(R.id.llhuom);
            llluom = batch_header.findViewById(R.id.lluom);
            ll_right_qty = batch_header.findViewById(R.id.ll_right_qty);

//            tvBalanceTotal = view.findViewById(R.id.tv_total_bal_tran_out_fragment);
//            tvBalHUom = view.findViewById(R.id.tv_bal_h_uom_tran_out_fragment);
//            tvBalHQty = view.findViewById(R.id.tv_bal_h_qty_transfr_out_fragment);
//            tvBalLUom = view.findViewById(R.id.tv_bal_L_uom_trans_out_fragment);
//            tvBalLQty = view.findViewById(R.id.tv_bal_L_qty_trans_out_fragment);
//            rel_LTranOutUomParent = view.findViewById(R.id.rl_parent_adj_lower_load_in_frag);


        }

        private void initData() {
            tvPrdCode.setText(ItemCode);
            tvPrdName.setText(ItemName);
            String uomId = RouteItemsTableAdapter.getBaseUom(ItemID);
            tv_batch.setVisibility(INVISIBLE);
            if (trnOutHUom != null && !trnOutHUom.isEmpty()) {
                tvHUomQtypcs.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(trnOutHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, trnOutHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
            }
            if (trnOutLUom != null && !trnOutLUom.isEmpty()) {
                tvLUomQtypcs.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(trnOutLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, trnOutLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId)  );
            }

            ll_right_qty.setVisibility(INVISIBLE);

//            if(weighingItem.equals("N")) {
//                String uomId = RouteItemsTableAdapter.getBaseUom(ItemID);
//                totalQty = Integer.parseInt(currHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currHUom));
//
//                if (Integer.parseInt(currHQty) > 0) {
//                    if (currHUom.equals(uomId)) {
//                        tvHUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(currHUom) + " - " + currHQty);
//                    } else {
//                        tvHUomQtypcs.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
//                        tvHUomQty.setText(currHQty + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
//                    }
//                }
//
//                totalQtyLower = Integer.parseInt(currLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currLUom));
//
//                if (Integer.parseInt(currLQty) > 0) {
//
//                    if (currHUom.equals(uomId)) {
//
//                        tvLUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom) + " - " + currLQty);
//                    } else {
//                        tvLUomQtypcs.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId)  );
//                        tvLuomQty.setText(currLQty + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
//                    }
//                }
//                else{
//                    llluomval.setVisibility(View.GONE);
//                    llluom.setVisibility(View.GONE);
//                }
//            }
//            else {
//                String uomId = RouteItemsTableAdapter.getBaseUom(ItemID);
//                totalQtyDb = Double.parseDouble(currHQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currHUom));
//                llhuomval.setVisibility(View.GONE);
//                llluomval.setVisibility(View.GONE);
//                llluom.setVisibility(View.GONE);
//
//                if (Double.parseDouble(currHQty) > 0) {
//
//                    if (currHUom.equals(uomId)) {
//
//                        tvHUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + currHQty);
//                    } else {
//
//                        tvHUomQtypcs.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
//                        tvHUomQty.setText(currHQty + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
//
//
//                    }
//                }
//
//                totalQtyLowerDb = Double.parseDouble(currLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currLUom));
//
//                if (Double.parseDouble(currLQty) > 0) {
//
//
//                    if (currHUom.equals(uomId)) {
//
//                        tvLUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom) + " - " + currLQty);
//                    } else {
//
//                        tvLUomQtypcs.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId)  );
//                        tvLuomQty.setText(currLQty + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
//
//
//                    }
//                }
//            }

            uomList.clear();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));


            spTranOutHUom.setFocusableInTouchMode(true);
            spTranOutLUom.setFocusableInTouchMode(true);

            if (weighingItem.equals("Y")) {

                etTranoutHQty.setInputType(
                        InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                etTranoutLQty.setInputType(
                        InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);

                InputFilter[] decimalFilter = new InputFilter[]{
                        new DecimalDigitsInputFilter(3)
                };

                etTranoutHQty.setFilters(decimalFilter);
                etTranoutLQty.setFilters(decimalFilter);

//                tvCurrStkTotal.setText("(" + calculateSysTotalDb() + " "
//                        + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");

            } else {

                etTranoutHQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                etTranoutLQty.setInputType(InputType.TYPE_CLASS_NUMBER);

                // Remove decimal restriction
                etTranoutHQty.setFilters(new InputFilter[]{});
                etTranoutLQty.setFilters(new InputFilter[]{});

//                tvCurrStkTotal.setText("(" + calculateSysTotal() + " "
//                        + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");
        }
        setupSpAdjUom();
    }
    private void action() {
        rl_header_cancel.setOnClickListener(v -> {
            dismiss();
        });
        rlTranOutHMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rlTranOutHMinus.startAnimation(AnimationUtils.loadAnimation(mContext, R.anim.anim_item));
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
                if ("Y".equalsIgnoreCase(weighingItem)) {
                    calculateAdjTotalDb();
                    calcuateBalanceQtyDb();
                } else {
                    calculateAdjTotal();
                    calcuateBalanceQty();
                }
            }
        });
        rlTranoutHPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rlTranoutHPlus.startAnimation(AnimationUtils.loadAnimation(mContext, R.anim.anim_item));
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
                if ("Y".equalsIgnoreCase(weighingItem)) {
                    calculateAdjTotalDb();
                    calcuateBalanceQtyDb();
                } else {
                    calculateAdjTotal();
                    calcuateBalanceQty();
                }
            }
        });
        rlTranOutLMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rlTranOutLMinus.startAnimation(AnimationUtils.loadAnimation(mContext, R.anim.anim_item));
                clearFocus();
                if (Integer.parseInt(etTranoutLQty.getText().toString().trim()) > 0) {
                    int value = Integer.parseInt(etTranoutLQty.getText().toString().trim());
                    value = value - 1;
                    trnOutLQty = String.valueOf(value);
                    etTranoutLQty.setText(trnOutLQty);
                }
                if ("Y".equalsIgnoreCase(weighingItem)) {
                    calculateAdjTotalDb();
                    calcuateBalanceQtyDb();
                } else {
                    calculateAdjTotal();
                    calcuateBalanceQty();
                }
            }
        });
        rlTranOutLPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rlTranOutLPlus.startAnimation(AnimationUtils.loadAnimation(mContext, R.anim.anim_item));
                clearFocus();
                int value = Integer.parseInt(etTranoutLQty.getText().toString().trim());
                value = value + 1;
                trnOutLQty = String.valueOf(value);
                etTranoutLQty.setText(trnOutLQty);

                if ("Y".equalsIgnoreCase(weighingItem)) {
                    calculateAdjTotalDb();
                    calcuateBalanceQtyDb();
                } else {
                    calculateAdjTotal();
                    calcuateBalanceQty();
                }
            }
        });
        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                listener.confirm(trnOutHUom, trnOutLUom, trnOutHQty, trnOutLQty, Integer.parseInt(pos), Integer.parseInt(index),total,ItemID);
                dismiss();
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
        tvCancel.setOnClickListener(view -> dismiss());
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
                if(weighingItem.equals("Y")){
                    calculateAdjTotalDb();
                    calcuateBalanceQtyDb();
                }else {
                    calculateAdjTotal();
                    calcuateBalanceQty();
                }
                //lowerUom
                int pos = getAdjLUomList();
                if (spTranOutLUomList.size() == 0) {
                    trnOutLQty = "0";
                    trnOutLUom = "0";
                    etTranoutLQty.setText(trnOutLQty);
//                        disableView(rel_LTranOutUomParent);
                } else {
//                        enableView(rel_LTranOutUomParent);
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
                if(weighingItem.equals("Y")){
                    calculateAdjTotalDb();
                    calcuateBalanceQtyDb();
                }else{
                    calculateAdjTotal();
                    calcuateBalanceQty();
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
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
        } catch (Exception e) {
        }
        return systotal;
    }
    public double calculateSysTotalDb() {
        double systotal = 0;
        try {
            systotal = (Double.parseDouble(currHQty) * Integer.parseInt(getUpc(currHUom))) +
                    (Double.parseDouble(currLQty) * Integer.parseInt(getUpc(currLUom)));
        } catch (Exception e) {
        }
        return systotal;
    }
    public int calculateAdjTotal() {
        int AdjTotal = 0;
//            try {
        if (spTranOutLUomList.size() == 0) {
            AdjTotal = Integer.parseInt(spTranOutHUomList.get(spTranOutHUom.getSelectedItemPosition()).getUpc())
                    * Integer.parseInt(etTranoutHQty.getText().toString().trim());
        } else {
            AdjTotal = Integer.parseInt(spTranOutHUomList.get(spTranOutHUom.getSelectedItemPosition()).getUpc())
                    * Integer.parseInt(etTranoutHQty.getText().toString().trim()) +
                    Integer.parseInt(spTranOutLUomList.get(spTranOutLUom.getSelectedItemPosition()).getUpc()) *
                            Integer.parseInt(etTranoutLQty.getText().toString().trim());
        }
//            } catch (Exception e) {
//            }
        tvTranOutTotal.setText(AdjTotal + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(ItemID));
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
        } catch (Exception e) {
        }
        tvTranOutTotal.setText(AdjTotal + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(ItemID));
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
//            tvBalanceTotal.setText("(" + balTotal + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemID));

            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(balTotal));
            int higheruomqty = Integer.parseInt(returnArrayH[1]);
            balHQty = String.valueOf(higheruomqty);
//            tvBalHQty.setText(balHQty);
//            if (returnArrayH[0].equals("0")) {
//                balHUom = "0";
//                tvBalHUom.setText("-");
//            } else {
//                balHUom = returnArrayH[0];
//                tvBalHUom.setText(returnArrayH[3]);
//            }

            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
            int hloweruomqty = Integer.parseInt(returnArrayL[1]);
            balLQty = String.valueOf(hloweruomqty);
//            tvBalLQty.setText(balLQty);
//            if (returnArrayL[0].equals("0")) {
//                balLUom = "0";
//                tvBalLUom.setText("-");
//            } else {
//                balLUom = returnArrayL[0];
//                tvBalLUom.setText(returnArrayL[3]);
//            }

            return balTotal;
        }
        public double calcuateBalanceQtyDb() {
            double balTotal = calculateSysTotalDb() - calculateAdjTotalDb();

//            tvBalanceTotal.setText("(" + balTotal + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemID));

            String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(balTotal));
            double higheruomqty = Double.parseDouble(returnArrayH[1]);
            balHQty = String.valueOf(higheruomqty);
//            tvBalHQty.setText(balHQty);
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

            return balTotal;
        }

        private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
            String[] returnArray = {"0", "0", "0", "0"};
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

            return returnArray;
        }
        private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
            String[] returnArray = {"0", "0", "0", "0"};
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

            return returnArray;
        }

        private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
            String[] returnArray = {"0", "0", "0", "0"};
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

            return returnArray;
        }
        private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
            String[] returnArray = {"0", "0", "0", "0"};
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
    public class DecimalDigitsInputFilter implements InputFilter {

        private final int decimalDigits;

        public DecimalDigitsInputFilter(int decimalDigits) {
            this.decimalDigits = decimalDigits;
        }

        @Override
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
            String result = dest.toString().substring(0, dstart)
                    + source
                    + dest.toString().substring(dend);

            if (result.contains(".")) {
                int index = result.indexOf(".");
                int digitsAfterDecimal = result.length() - index - 1;
                if (digitsAfterDecimal > decimalDigits) {
                    return "";
                }
            }
            return null;
        }
    }

}

