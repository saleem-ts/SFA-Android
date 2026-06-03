package com.product.sfa.inventory.loadout.loadoutbadstock;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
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

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import java.util.ArrayList;


public class BadStockFragment  extends DialogFragment {

    Context mContext;
    View view;
    BadStockListener listener;
    Handler handler = new Handler();
    long last_text_edit_time = 0;
    long delay = 1000;
    boolean isEditing = false;
    String editTextFlag = "";
    String itemId, itemCode, itemName, vanStkTotal, vanStkHUom, vanStkHQty, vanStkLUom, vanStkLQty, offloadHUom, offloadLUom, offloadHQty, offloadLQty, adjHUom, adjLUom, adjHQty, adjLQty, index, pos;
    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spOffloadHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spOffloadLUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spAdjHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spAdjLUomList = new ArrayList<>();

    Spinner  spOffloadGdH, spOffloadGdL, spAdjGdH, spAdjGdL;
    SpinnerAdapterUOM  spOffloadHAdapter, spOffloadLAdapter, spAdjHAdapter, spAdjLAdapter;
    boolean  offloadFlagL = false, offloadFlagH = false, adjFlagH = false, adjFlagL = false;
    TextView  tvOffloadTotal, tvAdjTotal, tvBalance;
    RelativeLayout  relOffloadLParent, relAdjLParent,relAdjParent;
    TextView tvItemNameGdStk, tvItemCodeGdStk, tvSysQtyGdH, tvSysQtyGdL, tvSysQtyGdTotal, tvTotalBalGd,
            tvSysUomHGdStk, tvSysUomLGdStk;
    RelativeLayout rlOffloadMinusGdH,rlOffloadMinusGdL,rlOffloadPlusGdL,rlOffloadPlusGdH,rlAdjustMinusGdH,rlAdjustPlusGdH,rlAdjustMinusGdL,rlAdjustPlusGdL;
    EditText etAdjQtyGdH, etAdjQtyGdL, etOffloadGdH, etOffloadGdL;
    Button btnConfirm;
    String excessQty;

    boolean loadOutHCalAutoFlag = false;
    boolean loadOutLCalAutoFlag = false;

    public BadStockFragment() {

    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        ItemsUOMTableAdapter.init(context);
        RouteItemsSelUOMTableAdapter.init(context);
        listener = (BadStockListener) context;
    }



    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                // set "origin" to top left corner, so to speak
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }


    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.fragment_bad_stock, container, false);
        getIntentData();
        cast(view);
        initData();
        action();
        return view;

    }

    private void getIntentData() {
        itemId = getArguments().getString("itemId");
        itemCode = getArguments().getString("itemCode");
        itemName = getArguments().getString("itemName");
        vanStkTotal = getArguments().getString("vanStkTotal");
        vanStkHUom = getArguments().getString("vanStkHUom");
        vanStkHQty = getArguments().getString("vanStkHQty");
        vanStkLUom = getArguments().getString("vanStkLUom");
        vanStkLQty = getArguments().getString("vanStkLQty");
        offloadHUom = getArguments().getString("offloadHUom");
        offloadLUom = getArguments().getString("offloadLUom");
        offloadHQty = getArguments().getString("offloadHQty");
        offloadLQty = getArguments().getString("offloadLQty");
        adjHUom = getArguments().getString("adjHUom");
        adjLUom = getArguments().getString("adjLUom");
        adjHQty = getArguments().getString("adjHQty");
        adjLQty = getArguments().getString("adjLQty");
        index = getArguments().getString("index");
        pos = getArguments().getString("pos");
        excessQty = getArguments().getString("excessQty");
    }

    private void cast(View view) {
        tvItemCodeGdStk = view.findViewById(R.id.tv_item_code_load_out_bad_stk_fragment);
        tvItemNameGdStk = view.findViewById(R.id.tv_item_name_load_out_bad_stk_fragment);
        tvSysUomHGdStk = view.findViewById(R.id.tv_higher_uom_load_out_bad_stk_fragment);
        tvSysUomLGdStk = view.findViewById(R.id.tv_lower_uom_qty_load_out_bad_stk_fragment);
        tvSysQtyGdH = view.findViewById(R.id.tv_higher_uom_qty_load_out_bad_stk_fragment);
        tvSysQtyGdL = view.findViewById(R.id.tv_lower_uom_qtys_load_out_bad_stk_fragment);
        tvSysQtyGdTotal = view.findViewById(R.id.tv_total_uom_qtys_load_out_bad_stk_fragment);
        rlOffloadMinusGdH = view.findViewById(R.id.rl_offload_minus_higher_load_out_bad_fragment);
        rlOffloadMinusGdL = view.findViewById(R.id.rl_offload_minus_lower_load_out_bad_fragment);
        rlOffloadPlusGdL = view.findViewById(R.id.rl_offload_plus_lower_load_out_bad_fragment);
        rlOffloadPlusGdH = view.findViewById(R.id.rl_offload_qty_plus_higher_load_out_bad_fragment);
        rlAdjustMinusGdH = view.findViewById(R.id.rl_adj_minus_higher_load_out_bad_fragment);
        rlAdjustPlusGdH = view.findViewById(R.id.rl_adj_plus_higher_load_out_bad_fragment);
        rlAdjustMinusGdL = view.findViewById(R.id.rl_adj_lower_minus_load_out_bad_fragment);
        rlAdjustPlusGdL = view.findViewById(R.id.rl_adj_plus_lower_load_out_bad_fragment);
        etAdjQtyGdH = view.findViewById(R.id.et_higher_adj_load_out_bad_fragment);
        etAdjQtyGdL = view.findViewById(R.id.et_adj_lower_load_out_bad_fragment);
        etOffloadGdH = view.findViewById(R.id.et_offload_stk_higher_load_out_bad_fragment);
        etOffloadGdL = view.findViewById(R.id.et_offload_stk_lower_load_out_bad_fragment);
        btnConfirm = view.findViewById(R.id.btn_confirm_load_out_bad_fragment);


        spOffloadGdH = view.findViewById(R.id.sp_offload_stk_higher_load_out_bad_fragment);
        spOffloadGdL = view.findViewById(R.id.sp_offload_stk_lower_load_out_bad_fragment);
        spAdjGdH = view.findViewById(R.id.sp_higher_adj_load_out_bad_fragment);
        spAdjGdL = view.findViewById(R.id.sp_adj_lower_load_out_bad_fragment);

        relOffloadLParent = view.findViewById(R.id.rl_parent_offload_lower_load_out_bad_fragment);
        relAdjLParent = view.findViewById(R.id.rl_parent_adj_lower_load_out_bad_fragment);
        relAdjParent = view.findViewById(R.id.rl_adj_qty_load_out_bad_fragment);

        tvOffloadTotal = view.findViewById(R.id.tv_offload_stk_total_qty_load_out_bad_fragment);
        tvAdjTotal = view.findViewById(R.id.tvAdjTotal_load_out_bad_fragment);
        tvBalance = view.findViewById(R.id.tvBalanceTotal_load_out_bad_fragment);

    }

    private void initData() {
        tvItemCodeGdStk.setText(itemCode);
        tvItemNameGdStk.setText(itemName);
        tvSysUomHGdStk.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom));
        tvSysUomLGdStk.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkLUom));
        tvSysQtyGdH.setText(vanStkHQty);
        tvSysQtyGdL.setText(vanStkLQty);
        tvSysQtyGdTotal.setText(vanStkTotal +" "+RouteItemsSelUOMTableAdapter.getMinUom(itemId)+ ")");

        if(vanStkHQty.equals("0")){
            tvSysUomHGdStk.setText("-");
        }

        if(vanStkLQty.equals("0")){
            tvSysUomLGdStk.setText("-");
        }

        spOffloadGdH.setFocusableInTouchMode(true);
        spOffloadGdL.setFocusableInTouchMode(true);
        spAdjGdH.setFocusableInTouchMode(true);
        spAdjGdL.setFocusableInTouchMode(true);

        uomList.clear();
        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));

        setupSpOffloadUom();
        setupSpAdjUom();
    }

    private void action() {

        rlOffloadMinusGdH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if (Integer.parseInt(etOffloadGdH.getText().toString().trim()) > 0) {
                    int value = Integer.parseInt(etOffloadGdH.getText().toString().trim());
                    value = value - 1;
                    offloadHQty = String.valueOf(value);
                    etOffloadGdH.setText(offloadHQty);
                    calculateOffloadTotal();
                    calculateAdjHData(false);

                }
            }
        });
        rlOffloadPlusGdH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                    int value = Integer.parseInt(etOffloadGdH.getText().toString().trim());
                    value = value + 1;
                    offloadHQty = String.valueOf(value);
                    etOffloadGdH.setText(offloadHQty);
                    calculateOffloadTotal();
                    calculateAdjHData(false);
                } else {
                    int total = calculateOffloadTotal();
                    if (total < Integer.parseInt(vanStkTotal)) {
                        if (total + Integer.parseInt(spOffloadHUomList.get(spOffloadGdH.getSelectedItemPosition()).getUpc())
                                <= Integer.parseInt(vanStkTotal)) {
                            int value = Integer.parseInt(etOffloadGdH.getText().toString().trim());
                            value = value + 1;
                            offloadHQty = String.valueOf(value);
                            etOffloadGdH.setText(offloadHQty);
                            calculateOffloadTotal();
                            calculateAdjHData(false);
                        }

                    }
                }

            }
        });
        rlOffloadMinusGdL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if (Integer.parseInt(etOffloadGdL.getText().toString().trim()) > 0) {
                    int value = Integer.parseInt(etOffloadGdL.getText().toString().trim());
                    value = value - 1;
                    offloadLQty = String.valueOf(value);
                    etOffloadGdL.setText(offloadLQty);
                    calculateOffloadTotal();
                    calculateAdjHData(false);

                }
            }
        });
        rlOffloadPlusGdL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                    int value = Integer.parseInt(etOffloadGdL.getText().toString().trim());
                    value = value + 1;
                    offloadLQty = String.valueOf(value);
                    etOffloadGdL.setText(offloadLQty);
                    calculateOffloadTotal();
                    calculateAdjHData(false);

                } else {
                    int total = calculateOffloadTotal();
                    if (total < Integer.parseInt(vanStkTotal)) {
                        if (total + Integer.parseInt(spOffloadLUomList.get(spOffloadGdL.getSelectedItemPosition()).getUpc())
                                <= Integer.parseInt(vanStkTotal)) {
                            int value = Integer.parseInt(etOffloadGdL.getText().toString().trim());
                            value = value + 1;
                            offloadLQty = String.valueOf(value);
                            etOffloadGdL.setText(offloadLQty);
                            calculateOffloadTotal();
                            calculateAdjHData(false);

                        }
                    }
                }

            }
        });
        rlAdjustMinusGdH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if (Integer.parseInt(etAdjQtyGdH.getText().toString().trim()) > 0) {
                    int value = Integer.parseInt(etAdjQtyGdH.getText().toString().trim());
                    value = value - 1;
                    adjHQty = String.valueOf(value);
                    etAdjQtyGdH.setText(adjHQty);
                    calculateAdjTotal();
                    calculateBalance();
                }
            }
        });
        rlAdjustPlusGdH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                int total = 0;

                    total =  calculateOffloadTotal() + calculateAdjTotal();


                if (total < Integer.parseInt(vanStkTotal)) {
                    if (total + Integer.parseInt(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc())
                            <= Integer.parseInt(vanStkTotal)) {
                        int value = Integer.parseInt(etAdjQtyGdH.getText().toString().trim());
                        value = value + 1;
                        adjHQty = String.valueOf(value);
                        etAdjQtyGdH.setText(adjHQty);
                        calculateAdjTotal();
                        calculateBalance();
                    }

                }
            }
        });
        rlAdjustMinusGdL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if (Integer.parseInt(etAdjQtyGdL.getText().toString().trim()) > 0) {
                    int value = Integer.parseInt(etAdjQtyGdL.getText().toString().trim());
                    value = value - 1;
                    adjLQty = String.valueOf(value);
                    etAdjQtyGdL.setText(adjLQty);
                    calculateAdjTotal();
                    calculateBalance();
                }
            }
        });
        rlAdjustPlusGdL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                int total = 0;

                    total =  calculateOffloadTotal() + calculateAdjTotal();

                if (total < Integer.parseInt(vanStkTotal)) {
                    if (total + Integer.parseInt(spAdjLUomList.get(spAdjGdL.getSelectedItemPosition()).getUpc())
                            <= Integer.parseInt(vanStkTotal)) {
                        int value = Integer.parseInt(etAdjQtyGdL.getText().toString().trim());
                        value = value + 1;
                        adjLQty = String.valueOf(value);
                        etAdjQtyGdL.setText(adjLQty);
                        calculateAdjTotal();
                        calculateBalance();
                    }

                }
            }
        });

        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(LoginSharedPref.getIsLoadoutExcessallow().equals("Y")){
                    if (calculateBalance() <= 0) {
                        //listener.Confirm(offloadHUom, offloadLUom, offloadHQty, offloadLQty, adjHUom,
                        //        adjLUom, adjHQty, adjLQty,excessQty, Integer.parseInt(pos), Integer.parseInt(index));
                        dismiss();
                    } else {
                        Toast.makeText(mContext, "Balance quantity must be 0", Toast.LENGTH_SHORT).show();
                    }
                }else{
                    if (calculateBalance() == 0) {
                        //listener.Confirm(offloadHUom, offloadLUom, offloadHQty, offloadLQty, adjHUom,
                        //        adjLUom, adjHQty, adjLQty, excessQty, Integer.parseInt(pos), Integer.parseInt(index));
                        dismiss();
                    } else {
                        Toast.makeText(mContext, "Balance quantity must be 0", Toast.LENGTH_SHORT).show();
                    }
                }



            }
        });


        etOffloadGdH.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etOffloadGdH.getText().clear();
                    isEditing = true;
                    editTextFlag = "etOffloadH";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if (etOffloadGdH.getText().length() == 0) {
                        offloadHQty = "0";
                        etOffloadGdH.setText(offloadHQty);
                    }
                    calculateOffloadTotal();
                    calculateAdjHData(true);

                }
            }
        });
        etOffloadGdH.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                if (isEditing) {
                    ConfirmBtnToggle(false);
                }
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                handler.removeCallbacks(input_finish_checker);
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (isEditing && s.length() > 0) {
                    handler.postDelayed(input_finish_checker, delay);

                }
            }
        });

        etOffloadGdL.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etOffloadGdL.getText().clear();
                    isEditing = true;
                    editTextFlag = "etOffloadL";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if (etOffloadGdL.getText().length() == 0) {
                        offloadLQty = "0";
                        etOffloadGdL.setText(offloadLQty);
                    }
                    calculateOffloadTotal();
                    calculateAdjHData(true);

                }
            }
        });
        etOffloadGdL.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                if (isEditing) {
                    ConfirmBtnToggle(false);
                }
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                handler.removeCallbacks(input_finish_checker);
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (isEditing && s.length() > 0) {
                    handler.postDelayed(input_finish_checker, delay);

                }
            }
        });

        etAdjQtyGdH.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etAdjQtyGdH.getText().clear();
                    isEditing = true;
                    editTextFlag = "etAdjH";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if (etAdjQtyGdH.getText().length() == 0) {
                        adjHQty = "0";
                        etAdjQtyGdH.setText(adjHQty);
                    }
//                    calculateAdjTotal();
//                    calculateBalance();

                }
            }
        });
        etAdjQtyGdH.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                if (isEditing) {
                    ConfirmBtnToggle(false);
                }
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                handler.removeCallbacks(input_finish_checker);
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (isEditing && s.length() > 0) {
                    handler.postDelayed(input_finish_checker, delay);

                }
            }
        });

        etAdjQtyGdL.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etAdjQtyGdL.getText().clear();
                    isEditing = true;

                    editTextFlag = "etAdjL";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if (etAdjQtyGdL.getText().length() == 0) {
                        adjLQty = "0";
                        etAdjQtyGdL.setText(adjLQty);
                    }
//                    calculateAdjTotal();
//                    calculateBalance();

                }
            }
        });
        etAdjQtyGdL.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                if (isEditing) {
                    ConfirmBtnToggle(false);
                }

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                handler.removeCallbacks(input_finish_checker);
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (isEditing && s.length() > 0) {
                    handler.postDelayed(input_finish_checker, delay);

                }
            }
        });
    }


    private void setupSpOffloadUom() {
        spOffloadHUomList.clear();
        spOffloadHUomList.addAll(uomList);
        int Hpos = -1;
        for (int i = 0; i < spOffloadHUomList.size(); i++) {
            if (offloadHUom.equals(spOffloadHUomList.get(i).getUomID())) {
                Hpos = i;
                break;
            }
        }
        spOffloadHAdapter = new SpinnerAdapterUOM(mContext, spOffloadHUomList);
        spOffloadGdH.setAdapter(spOffloadHAdapter);
        if (Hpos != -1) {
            spOffloadGdH.setSelection(Hpos);
        }

        spOffloadGdH.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    offloadFlagH = true;
                    loadOutHCalAutoFlag = false;
                    loadOutLCalAutoFlag = false;
                    spOffloadGdH.performClick();
                } else {
                    offloadFlagH = false;
                }
            }
        });
        spOffloadGdH.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (!offloadFlagH) {
                    etOffloadGdH.setText(offloadHQty);
                } else {
                    if (loadOutHCalAutoFlag) {
                        etOffloadGdH.setText(offloadHQty);
                        loadOutHCalAutoFlag = false;
                    } else {
                        offloadHQty = "0";
                        offloadHUom = "0";
                        etOffloadGdH.setText(offloadHQty);
                        offloadLQty = "0";
                        offloadLUom = "0";
                        etOffloadGdL.setText(offloadLQty);
                    }

                }
                offloadHUom = spOffloadHUomList.get(position).getUomID();
//                calculateOffloadTotal();
//                calculateBalance();
                //lower
                int spLPos = getOffloadLUomList();
                if (spOffloadLUomList.size() == 0) {
                    offloadLQty = "0";
                    offloadLUom = "0";
                    etOffloadGdL.setText(offloadLQty);
                    disableView(relOffloadLParent);
                } else {
                    enableView(relOffloadLParent);
                }
                spOffloadLAdapter = new SpinnerAdapterUOM(mContext, spOffloadLUomList);
                spOffloadGdL.setAdapter(spOffloadLAdapter);
                if (spLPos != -1) {
                    spOffloadGdL.setSelection(spLPos);
                }
                if (spOffloadLUomList.size() == 0) {
                    calculateOffloadTotal();
                    calculateAdjHData(false);
                    calculateBalance();
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        spOffloadGdL.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    offloadFlagL = true;
                    loadOutHCalAutoFlag = false;
                    loadOutLCalAutoFlag = false;
                    spOffloadGdL.performClick();
                } else {
                    offloadFlagL = false;
                }
            }
        });

        spOffloadGdL.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (offloadFlagL) {
                    offloadLQty = "0";
                    etOffloadGdL.setText(offloadLQty);
                } else {
                    if (loadOutLCalAutoFlag) {
                        etOffloadGdL.setText(offloadLQty);
                        loadOutLCalAutoFlag = false;
                    } else {
                        etOffloadGdL.setText(offloadLQty);
                    }
                }

                offloadLUom = spOffloadLUomList.get(position).getUomID();

                calculateOffloadTotal();
                calculateAdjHData(false);
                calculateBalance();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    private void setupSpAdjUom() {
        spAdjHUomList.clear();
        spAdjHUomList.addAll(uomList);
        int Hpos = -1;
        for (int i = 0; i < spAdjHUomList.size(); i++) {
            if (adjHUom.equals(spAdjHUomList.get(i).getUomID())) {
                Hpos = i;
            }
        }
        spAdjHAdapter = new SpinnerAdapterUOM(mContext, spAdjHUomList);
        spAdjGdH.setAdapter(spAdjHAdapter);
        if (Hpos != -1) {
            spAdjGdH.setSelection(Hpos);
        }
        spAdjGdH.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                loadOutHCalAutoFlag = false;
                return false;
            }
        });
        spAdjGdH.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    adjFlagH = true;
                    spAdjGdH.performClick();
                } else {
                    adjFlagH = false;
                }
            }
        });
        spAdjGdH.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (!adjFlagH) {
                    etAdjQtyGdH.setText(adjHQty);
                } else {
                    if (loadOutHCalAutoFlag) {
                        loadOutHCalAutoFlag = false;
                    } else {
                        adjHQty = "0";
                        adjHUom = "0";
                        adjLQty = "0";
                        adjLUom = "0";
                        etAdjQtyGdH.setText(adjHQty);
                    }

                }
                adjHUom = spAdjHUomList.get(position).getUomID();
                calculateAdjTotal();
                calculateBalance();
                //lower
                int spLPos = getAdjLUomList();
                if (spAdjLUomList.size() == 0) {
                    adjLQty = "0";
                    adjLUom = "0";
                    etAdjQtyGdL.setText(adjLQty);
                    disableView(relAdjLParent);
                } else {
                    enableView(relAdjLParent);
                }
                spAdjLAdapter = new SpinnerAdapterUOM(mContext, spAdjLUomList);

                spAdjGdL.setAdapter(spAdjLAdapter);
                if (loadOutLCalAutoFlag) {
                    calculateAdjLData();
                    loadOutLCalAutoFlag = false;

                } else {
                    if (spLPos != -1) {
                        spAdjGdL.setSelection(spLPos);
                    }
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        spAdjGdL.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    adjFlagL = true;
                    spAdjGdL.performClick();
                } else {
                    adjFlagL = false;
                }
            }
        });

        spAdjGdL.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (adjFlagL) {
                    adjLQty = "0";
                }
                etAdjQtyGdL.setText(adjLQty);
                adjLUom = spAdjLUomList.get(position).getUomID();
                calculateAdjTotal();
                calculateBalance();

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    public int getOffloadLUomList() {
        int pos = -1;
        spOffloadLUomList.clear();
        int HUpc = Integer.valueOf(spOffloadHUomList.get(spOffloadGdH.getSelectedItemPosition()).getUpc());
        for (int i = 0; i < uomList.size(); i++) {
            if (Integer.parseInt(uomList.get(i).getUpc()) < HUpc) {
                spOffloadLUomList.add(uomList.get(i));
            }
        }
        for (int i = 0; i < spOffloadLUomList.size(); i++) {
            if (spOffloadLUomList.get(i).getUomID().equals(offloadLUom)) {
                pos = i;
            }
        }
        return pos;
    }

    public int getAdjLUomList() {
        int pos = -1;
        spAdjLUomList.clear();
        int HUpc = Integer.valueOf(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc());
        for (int i = 0; i < uomList.size(); i++) {
            if (Integer.parseInt(uomList.get(i).getUpc()) < HUpc) {
                spAdjLUomList.add(uomList.get(i));
            }
        }
        for (int i = 0; i < spAdjLUomList.size(); i++) {
            if (spAdjLUomList.get(i).getUomID().equals(adjLUom)) {
                pos = i;
            }
        }
        return pos;
    }

    private void clearFocus() {
        etOffloadGdH.clearFocus();
        etOffloadGdL.clearFocus();
        etAdjQtyGdH.clearFocus();
        etAdjQtyGdL.clearFocus();
    }

    public void toggleAdjSection(boolean isEnable){

        if(isEnable){
            enableView(relAdjParent);
        }else{
            adjHQty = "0";
            etAdjQtyGdH.setText(adjHQty);
            adjLQty = "0";
            etAdjQtyGdL.setText(adjLQty);
            calculateAdjTotal();
            disableView(relAdjParent);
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
    private void ConfirmBtnToggle(boolean flag){
        if(flag){
            btnConfirm.setEnabled(true);
            btnConfirm.setAlpha(1f);
        }else{
            btnConfirm.setEnabled(false);
            btnConfirm.setAlpha(0.5f);
        }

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
    //calculation

    private int calculateOffloadTotal() {
        int Total = 0;
        try {
            if (spOffloadLUomList.size() == 0) {
                Total = Integer.parseInt(spOffloadHUomList.get(spOffloadGdH.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etOffloadGdH.getText().toString().trim());

            } else {
                Total = Integer.parseInt(spOffloadHUomList.get(spOffloadGdH.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etOffloadGdH.getText().toString().trim()) +
                        Integer.parseInt(spOffloadLUomList.get(spOffloadGdL.getSelectedItemPosition()).getUpc()) *
                                Integer.parseInt(etOffloadGdL.getText().toString().trim());

            }

        } catch (Exception e) {
        }
        tvOffloadTotal.setText(Total + " (" + RouteItemsSelUOMTableAdapter.getMinUom(itemId) + ")");
        return Total;
    }

    private int calculateAdjTotal() {
        int Total = 0;
        try {
            if (spAdjLUomList.size() == 0) {
                Total = Integer.parseInt(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etAdjQtyGdH.getText().toString().trim());

            } else {
                Total = Integer.parseInt(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etAdjQtyGdH.getText().toString().trim()) +
                        Integer.parseInt(spAdjLUomList.get(spAdjGdL.getSelectedItemPosition()).getUpc()) *
                                Integer.parseInt(etAdjQtyGdL.getText().toString().trim());

            }

        } catch (Exception e) {
        }
        tvAdjTotal.setText(Total + " (" + RouteItemsSelUOMTableAdapter.getMinUom(itemId) + ")");
        return Total;
    }

    private int calculateBalance() {
        int total1 = 0;

            total1 = calculateOffloadTotal();


        if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
            if (total1 >= Integer.parseInt(vanStkTotal)) {
                toggleAdjSection(false);
            } else {
                toggleAdjSection(true);
            }
        }


        int total2 = total1 + calculateAdjTotal();
        int bal = Integer.parseInt(vanStkTotal) - total2;
        if (bal < 0) {
            tvBalance.setText("0 (" + RouteItemsSelUOMTableAdapter.getMinUom(itemId) + ")");
        } else {
            tvBalance.setText(bal + " (" + RouteItemsSelUOMTableAdapter.getMinUom(itemId) + ")");
        }
        if (bal <= 0) {
            ConfirmBtnToggle(true);
        } else {
            ConfirmBtnToggle(false);
        }

        if (bal < 0) {
            int b = bal;
            b = -b;
            excessQty = String.valueOf(b);
        } else if (bal == 0) {
            excessQty = String.valueOf(bal);
        } else {
            excessQty = "0";
        }

        return bal;
    }

    private Runnable input_finish_checker = new Runnable() {
        public void run() {
            if (System.currentTimeMillis() > (last_text_edit_time + delay - 500)) {
                switch (editTextFlag) {


                    case "etOffloadH": {
                        if (etOffloadGdH.getText().length() > 0) {
                            if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                                offloadHQty = etOffloadGdH.getText().toString().trim();
                            } else {
                                int lowerTotalQty = 0;
                                if (spOffloadLUomList.size() != 0) {
                                    lowerTotalQty = Integer.parseInt(etOffloadGdL.getText().toString().trim()) *
                                            Integer.parseInt(spOffloadLUomList.get(spOffloadGdL.getSelectedItemPosition()).getUpc());
                                }
                                int balanceTotal = Integer.parseInt(vanStkTotal) - lowerTotalQty ;
                                int balanceHTotal = balanceTotal / Integer.parseInt(spOffloadHUomList.get(spOffloadGdH.getSelectedItemPosition()).getUpc());
                                if (Integer.parseInt(etOffloadGdH.getText().toString().trim()) >= balanceHTotal) {
                                    offloadHQty = String.valueOf(balanceHTotal);
                                    etOffloadGdH.setText(offloadHQty);
                                } else {
                                    offloadHQty = etOffloadGdH.getText().toString().trim();
                                }
                            }
                        } else {
                            offloadHQty = "0";
                            etOffloadGdH.setText(offloadHQty);
                        }

                        calculateOffloadTotal();
                        calculateAdjHData(true);
                        etOffloadGdH.setSelection(etOffloadGdH.getText().length());
                        break;
                    }

                    case "etOffloadL": {
                        if (etOffloadGdL.getText().length() > 0) {
                            if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                                offloadLQty = etOffloadGdL.getText().toString().trim();
                            } else {
                                int higherTotalQty = Integer.parseInt(etOffloadGdH.getText().toString().trim()) *
                                        Integer.parseInt(spOffloadHUomList.get(spOffloadGdH.getSelectedItemPosition()).getUpc());

                                int balanceTotal = Integer.parseInt(vanStkTotal) - higherTotalQty;
                                int balanceHTotal = balanceTotal / Integer.parseInt(spOffloadLUomList.get(spOffloadGdL.getSelectedItemPosition()).getUpc());
                                if (Integer.parseInt(etOffloadGdL.getText().toString().trim()) >= balanceHTotal) {
                                    offloadLQty = String.valueOf(balanceHTotal);
                                    etOffloadGdL.setText(offloadLQty);
                                } else {
                                    offloadLQty = etOffloadGdL.getText().toString().trim();
                                }
                            }
                        } else {
                            offloadLQty = "0";
                            etOffloadGdL.setText(offloadLQty);
                        }
                        calculateOffloadTotal();
                        calculateAdjHData(true);
                        etOffloadGdL.setSelection(etOffloadGdL.getText().length());
                        break;
                    }

                    case "etAdjH": {
                        if (etAdjQtyGdH.getText().length() > 0) {
                            int lowerTotalQty = 0;
                            if (spAdjLUomList.size() != 0) {
                                lowerTotalQty = Integer.parseInt(etAdjQtyGdL.getText().toString().trim()) *
                                        Integer.parseInt(spAdjLUomList.get(spAdjGdL.getSelectedItemPosition()).getUpc());
                            }
                            int balanceTotal = Integer.parseInt(vanStkTotal) - (lowerTotalQty + calculateOffloadTotal());
                            int balanceHTotal = balanceTotal / Integer.parseInt(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc());
                            if (Integer.parseInt(etAdjQtyGdH.getText().toString().trim()) >= balanceHTotal) {
                                adjHQty = String.valueOf(balanceHTotal);
                                etAdjQtyGdH.setText(adjHQty);
                            } else {
                                adjHQty = etAdjQtyGdH.getText().toString().trim();
                            }
                        } else {
                            adjHQty = "0";
                            etAdjQtyGdH.setText(adjHQty);
                        }

                        calculateAdjTotal();
                        calculateBalance();
                        etAdjQtyGdH.setSelection(etAdjQtyGdH.getText().length());
                        break;
                    }

                    case "etAdjL": {
                        if (etAdjQtyGdL.getText().length() > 0) {

                            int higherTotalQty = Integer.parseInt(etAdjQtyGdH.getText().toString().trim()) *
                                    Integer.parseInt(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc());

                            int balanceTotal = Integer.parseInt(vanStkTotal) - (higherTotalQty + calculateOffloadTotal());
                            int balanceHTotal = balanceTotal / Integer.parseInt(spAdjLUomList.get(spAdjGdL.getSelectedItemPosition()).getUpc());
                            if (Integer.parseInt(etAdjQtyGdL.getText().toString().trim()) >= balanceHTotal) {
                                adjLQty = String.valueOf(balanceHTotal);
                                etAdjQtyGdL.setText(adjLQty);
                            } else {
                                adjLQty = etAdjQtyGdL.getText().toString().trim();
                            }
                        } else {
                            adjLQty = "0";
                            etAdjQtyGdL.setText(adjLQty);
                        }

                        calculateAdjTotal();
                        calculateBalance();
                        etAdjQtyGdL.setSelection(etAdjQtyGdL.getText().length());
                        break;
                    }


                }

            }
        }
    };

    public void calculateAdjHData(boolean autoFlag) {
        int currentTotal = 0;
            currentTotal = calculateSysTotal() - calculateOffloadTotal();
        for (int i = 0; i < spAdjHUomList.size(); i++) {
            if (currentTotal / Integer.parseInt(spAdjHUomList.get(i).getUpc()) != 0) {
                adjHQty = String.valueOf(currentTotal / Integer.parseInt(spAdjHUomList.get(i).getUpc()));
                adjHUom = spAdjHUomList.get(i).getUomID();
                loadOutHCalAutoFlag = autoFlag;
                loadOutLCalAutoFlag = autoFlag;
                etAdjQtyGdH.setText(adjHQty);
                spAdjGdH.setSelection(i);
                break;
            } else {
                if (currentTotal == 0) {
                    adjHQty = String.valueOf(currentTotal / Integer.parseInt(spAdjHUomList.get(i).getUpc()));
                    adjHUom = "0";
                    etAdjQtyGdH.setText(adjHQty);
                    spAdjGdH.setSelection(0);
                }
            }
        }
        calculateAdjLData();

    }

    public void calculateAdjLData() {
        int currentTotal = 0;

            currentTotal = calculateSysTotal() - calculateOffloadTotal();


        int loadInBalance = currentTotal - ((Integer.parseInt(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc()) *
                Integer.parseInt(etAdjQtyGdH.getText().toString().trim())));

        for (int i = 0; i < spAdjLUomList.size(); i++) {

            if (loadInBalance % Integer.parseInt(spAdjLUomList.get(i).getUpc()) == 0) {
                adjLQty = String.valueOf(loadInBalance / Integer.parseInt(spAdjLUomList.get(i).getUpc()));
                etAdjQtyGdL.setText(adjLQty);
                adjLUom = spAdjLUomList.get(i).getUomID();
                spAdjGdL.setSelection(i);
                break;
            }

        }

        calculateAdjTotal();
        calculateBalance();
    }

    public int calculateSysTotal() {

        int systotal = 0;
        try {

            systotal = (Integer.parseInt(vanStkHQty) * Integer.parseInt(getUpc(vanStkHUom))) +
                    (Integer.parseInt(vanStkLQty) * Integer.parseInt(getUpc(vanStkLUom)));

        } catch (Exception e) {

        }
        return systotal;
    }

}