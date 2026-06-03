package com.product.sfa.inventory.loadtransfer;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextUtils;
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
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;


public class LoadTransferGdFragment extends DialogFragment {

    Context mContext;
    View view;
    TextView tvOffloadTotal, tvVanStkTotal, tvCurrStkTotal, tvCurrStkHQty, tvCurrStkLQty, tvPrdName, tvPrdCode,
            tvCurrStkHUom, tvCurrStkLUom, tvBalStkTotal;
    EditText etOffloadHQty, etOffloadLQty, etVanStkHQty, etVanStkLQty;

    RelativeLayout ivOffloadHPlus, ivOffloadHMinus, ivOffloadLPlus, ivOffloadLMinus, ivVanStkHPlus, ivVanStkHMinus,
            ivVanStkLPlus, ivVanStkLMinus;
    Button btnConfirm;
    Spinner pcSpinner, spOffloadL, spOffloadH, spVanStkH, spVanStkL;
    RelativeLayout relLOffload, relLVanStk;

    LoadOutHeaderDataModel list = new LoadOutHeaderDataModel();

    Handler handler = new Handler();
    long last_text_edit_time = 0;
    long delay = 1000;

    boolean isEditing = false;
    String editTextFlag = "";

    SpinnerAdapterUOM spOffloadHAdapter;
    SpinnerAdapterUOM spOffloadLAdapter;
    SpinnerAdapterUOM spVanStkHAdapter;
    SpinnerAdapterUOM spVanStkLAdapter;


    String itemId, itemCode, itemName, curntUomH, curntUomL, curntUomHQty, curntUomLQty, currentTotal, offloadUomH, offloadUomL, offloadHQty,
            offloadLQty, ExpVanStkUomH, ExpVanStkUomL, ExpVanStkHQty, ExpVanStkLQty, index, pos,isWeighing;

    boolean offloadFlagH = false;
    boolean offloadFlagL = false;
    boolean vanStkFlagH = false;
    boolean vanStkFlagL = false;
    boolean vanStkHCalAutoFlag = false;
    boolean vanStkLCalAutoFlag = false;

    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spOffloadHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spOffloadLUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spVanStkHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spVanStkLUomList = new ArrayList<>();

    LoadTransferListener listener;
    LanguageManager languageManager;
    public LoadTransferGdFragment() {

    }

    public void onDismiss(@NonNull DialogInterface dialog) {

        FragmentManager fragmentManager = getChildFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        if (fragmentManager.getBackStackEntryCount() > 0)
            fragmentManager.popBackStack();
        fragmentTransaction.commit();
        super.onDismiss(dialog);
    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (LoadTransferListener) context;
        ItemsUOMTableAdapter.init(context);
        RouteItemsSelUOMTableAdapter.init(context);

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
//        setCancelable(false);
        try{
        view = inflater.inflate(R.layout.fragment_load_transfer_gd, container, false);
        getIntentData();

        cast(view);
        initData();
        action();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return view;

    }

    private void getIntentData() {
        try{
        itemId = getArguments().getString("itemId");
        itemCode = getArguments().getString("itemCode");
        itemName = getArguments().getString("itemName");
        curntUomH = getArguments().getString("curntUomH");
        curntUomL = getArguments().getString("curntUomL");
        curntUomHQty = getArguments().getString("curntUomHQty");
        curntUomLQty = getArguments().getString("curntUomLQty");
        currentTotal = getArguments().getString("currentTotal");
        offloadUomH = getArguments().getString("offloadUomH");
        offloadUomL = getArguments().getString("offloadUomL");
        offloadHQty = getArguments().getString("offloadHQty");
        offloadLQty = getArguments().getString("offloadLQty");
        ExpVanStkUomH = getArguments().getString("ExpVanStkUomH");
        ExpVanStkUomL = getArguments().getString("ExpVanStkUomL");
        ExpVanStkHQty = getArguments().getString("ExpVanStkHQty");
        ExpVanStkLQty = getArguments().getString("ExpVanStkLQty");
        index = getArguments().getString("index");
        pos = getArguments().getString("pos");
        isWeighing = getArguments().getString("isWeighing");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void cast(View view) {
        try{

        tvPrdName = view.findViewById(R.id.tv_item_name_Load_Transfer_good_stk_fragment);
        tvPrdCode = view.findViewById(R.id.tv_item_code_Load_Transfer_good_stk_fragment);
        tvCurrStkHUom = view.findViewById(R.id.tv_higher_sys_qty_load_transfer_fragment);
        tvCurrStkLUom = view.findViewById(R.id.tv_lower_sys_load_transfer_fragment);
        tvCurrStkHQty = view.findViewById(R.id.tv_higher_sys_qtys_load_transfer_fragment);
        tvCurrStkLQty = view.findViewById(R.id.tv_lower_sys_qty_load_transfer_fragment);
        tvCurrStkTotal = view.findViewById(R.id.tv_total_sys_qty_load_transfer_fragment);
        etOffloadHQty = view.findViewById(R.id.et_Offload_load_Transfer_fragment);
        etOffloadLQty = view.findViewById(R.id.et_offload_lower_load_Transfer_fragment);

        relLOffload = view.findViewById(R.id.rl_parent_offload_lower_load_Transfer_fragment);
        spOffloadH = view.findViewById(R.id.sp_Offload_load_Transfer_fragment);
        spOffloadL = view.findViewById(R.id.sp_offload_lower_load_Transfer_fragment);
        tvOffloadTotal = view.findViewById(R.id.tvOffloadTotal_load_transfer_fragment);
        tvVanStkTotal = view.findViewById(R.id.tv_bal_total_qty_load_transfer_fragment);
        tvBalStkTotal = view.findViewById(R.id.tvBalanceTotal_load_transfer_fragment);
        spVanStkH = view.findViewById(R.id.sp_higher_bal_load_transfer_qty_fragment);
        spVanStkL = view.findViewById(R.id.sp_lower_bal_qty_load_transfer_fragment);
        etVanStkHQty = view.findViewById(R.id.et_higher_bal_load_transfer_fragment);
        etVanStkLQty = view.findViewById(R.id.et_lower_bal_qty_load_transfer_fragment);
        relLVanStk = view.findViewById(R.id.rl_parent_bal_van_stk_lower_load_transfer_fragment);


//        ivOffloadHPlus = view.findViewById(R.id.iv_Offload_plus_load_Transfer_fragment);
//        ivOffloadHMinus = view.findViewById(R.id.iv_minus_Offload_load_Transfer_fragment);
//        ivOffloadLMinus = view.findViewById(R.id.iv_minus_offload_lower_load_Transfer_frag);
//        ivOffloadLPlus = view.findViewById(R.id.iv_plus_offload_lower_load_Transfer_fragment);
        ivOffloadHPlus = view.findViewById(R.id.rl_plus_offload_higher_load_transfer_gd_fragment);
        ivOffloadHMinus = view.findViewById(R.id.rl_offload_minus_higher_load_Transfer_fragment);
        ivOffloadLMinus = view.findViewById(R.id.rl_offload_lower_minus_load_Transfer_fragment);
        ivOffloadLPlus = view.findViewById(R.id.rl_offload_plus_lower_load_Transfer_fragment);

//        ivVanStkHPlus = view.findViewById(R.id.iv_higher_bal_plus_load_transfer_fragment);
//        ivVanStkHMinus = view.findViewById(R.id.iv_higher_bal_minus_load_transfer_fragment);
//        ivVanStkLMinus = view.findViewById(R.id.iv_lower_minus_bal_qty_load_transfer_fragment);
//        ivVanStkLPlus = view.findViewById(R.id.iv_lower_plus_bal_qty_load_transfer_fragment);

        ivVanStkHPlus = view.findViewById(R.id.rl_bal_van_stk_plus_higher_load_transfer_fragment);
        ivVanStkHMinus = view.findViewById(R.id.rl_bal_van_stk_minus_higher_load_transfer_fragment);
        ivVanStkLMinus = view.findViewById(R.id.rl_bal_van_stk_minus_lower_load_transfer_fragment);
        ivVanStkLPlus = view.findViewById(R.id.rl_bal_van_stk_plus_lower_load_transfer_fragment);

        btnConfirm = view.findViewById(R.id.btn_confirm_load_transfer_fragment);
        languageManager=new LanguageManager(mContext);
        } catch (Exception ex) {
            ex.printStackTrace();
           }

    }

    private void initData() {
        try{
        tvPrdCode.setText(itemCode);
        tvPrdName.setText(itemName);
        tvCurrStkHUom.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomH));
        tvCurrStkLUom.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomL));
        tvCurrStkHQty.setText(curntUomHQty);
        tvCurrStkLQty.setText(curntUomLQty);

        if(languageManager.getLang().equals("en")) {
            tvCurrStkTotal.setText("(" + currentTotal + " " + RouteItemsSelUOMTableAdapter.getMinUom(itemId) + ")");
        }else{
            tvCurrStkTotal.setText("(" + currentTotal + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(itemId) + ")");

        }
        if(curntUomHQty.equals("0")){
            tvCurrStkHUom.setText("-");
        }

        if(curntUomLQty.equals("0")){
            tvCurrStkLUom.setText("-");
        }

        uomList.clear();
        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));

        spOffloadH.setFocusableInTouchMode(true);
        spOffloadL.setFocusableInTouchMode(true);
        spVanStkH.setFocusableInTouchMode(true);
        spVanStkL.setFocusableInTouchMode(true);

        setupSpOffloadUom();
        setupSpVanStkUom();
        if (isWeighing.equals("Y")) {
            // Allow decimals
            etOffloadHQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            etOffloadHQty.setFilters(new InputFilter[]{(InputFilter) new DecimalDigitsInputFilter(true)});

            etOffloadLQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            etOffloadLQty.setFilters(new InputFilter[]{(InputFilter) new DecimalDigitsInputFilter(true)});

            etVanStkHQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            etVanStkHQty.setFilters(new InputFilter[]{(InputFilter) new DecimalDigitsInputFilter(true)});

            etVanStkLQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            etVanStkLQty.setFilters(new InputFilter[]{(InputFilter) new DecimalDigitsInputFilter(true)});
        } else {
            // Only integers
            etOffloadHQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            etOffloadHQty.setFilters(new InputFilter[]{(InputFilter) new DecimalDigitsInputFilter(false)});

            etOffloadLQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            etOffloadLQty.setFilters(new InputFilter[]{(InputFilter) new DecimalDigitsInputFilter(false)});

            etVanStkHQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            etVanStkHQty.setFilters(new InputFilter[]{(InputFilter) new DecimalDigitsInputFilter(false)});

            etVanStkLQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            etVanStkLQty.setFilters(new InputFilter[]{(InputFilter) new DecimalDigitsInputFilter(false)});
        }
        } catch (Exception ex) {
            ex.printStackTrace();
           }
    }

    private void action() {
        try{
        ivOffloadHMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();

                if (!TextUtils.isEmpty(etOffloadHQty.getText().toString().trim())) {

                    String qtyStr = etOffloadHQty.getText().toString().trim();

                    if ("Y".equalsIgnoreCase(isWeighing)) {
                        // Handle decimal values
                        double value = Double.parseDouble(qtyStr);
                        if (value > 0) {
                            value = value - 1; // subtract 1 (can also be fractional if needed)
                            offloadHQty = String.valueOf(value);
                            etOffloadHQty.setText(offloadHQty);
                            calculateOffloadTotalDecimal();
                            calculateVanStkHDataDecimal();
                        }
                    } else {
                        // Handle integer values
                        int value = Integer.parseInt(qtyStr);
                        if (value > 0) {
                            value = value - 1;
                            offloadHQty = String.valueOf(value);
                            etOffloadHQty.setText(offloadHQty);
                            calculateOffloadTotal();
                            calculateVanStkHData();
                        }
                    }
                }


            }
        });
        ivOffloadHPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();

                if ("Y".equalsIgnoreCase(isWeighing)) {
                    double adjTotal = calculateOffloadTotalDecimal();
                    if (adjTotal < Double.parseDouble(currentTotal)) {
                        if (adjTotal + Double.parseDouble(spOffloadHUomList.get(spOffloadH.getSelectedItemPosition()).getUpc())
                                <= Double.parseDouble(currentTotal)) {
                            double value = Double.parseDouble(etOffloadHQty.getText().toString().trim());
                            value = value + 1;
                            offloadHQty = String.valueOf(value);
                            etOffloadHQty.setText(offloadHQty);
                            calculateOffloadTotalDecimal();
                            calculateVanStkHDataDecimal();
                        }

                    }
                }
                else {
                    int adjTotal = calculateOffloadTotal();
                    if (adjTotal < Integer.parseInt(currentTotal)) {
                        if (adjTotal + Integer.parseInt(spOffloadHUomList.get(spOffloadH.getSelectedItemPosition()).getUpc())
                                <= Integer.parseInt(currentTotal)) {
                            int value = Integer.parseInt(etOffloadHQty.getText().toString().trim());
                            value = value + 1;
                            offloadHQty = String.valueOf(value);
                            etOffloadHQty.setText(offloadHQty);
                            calculateOffloadTotal();
                            calculateVanStkHData();
                        }

                    }
                }
            }
        });
        ivOffloadLMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if ("Y".equalsIgnoreCase(isWeighing)) {
                    if (Double.parseDouble(etOffloadLQty.getText().toString().trim()) > 0) {
                        double value = Double.parseDouble(etOffloadLQty.getText().toString().trim());
                        value = value - 1;
                        offloadLQty = String.valueOf(value);
                        etOffloadLQty.setText(offloadLQty);
                        calculateOffloadTotalDecimal();
                        calculateVanStkHDataDecimal();
                    }
                }
                else
                {
                    if (Integer.parseInt(etOffloadLQty.getText().toString().trim()) > 0) {
                        int value = Integer.parseInt(etOffloadLQty.getText().toString().trim());
                        value = value - 1;
                        offloadLQty = String.valueOf(value);
                        etOffloadLQty.setText(offloadLQty);
                        calculateOffloadTotal();
                        calculateVanStkHData();
                    }
                }
            }
        });
        ivOffloadLPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if ("Y".equalsIgnoreCase(isWeighing)) {
                    double adjTotal = calculateOffloadTotalDecimal();
                    if (adjTotal < Double.parseDouble(currentTotal)) {
                        if (adjTotal + Double.parseDouble(spOffloadLUomList.get(spOffloadL.getSelectedItemPosition()).getUpc())
                                <= Double.parseDouble(currentTotal)) {
                            double value = Double.parseDouble(etOffloadLQty.getText().toString().trim());
                            value = value + 1;
                            offloadLQty = String.valueOf(value);
                            etOffloadLQty.setText(offloadLQty);
                            calculateOffloadTotalDecimal();
                            calculateVanStkHDataDecimal();
                        }
                    }
                }
                else{
                    int adjTotal = calculateOffloadTotal();
                    if (adjTotal < Integer.parseInt(currentTotal)) {
                        if (adjTotal + Integer.parseInt(spOffloadLUomList.get(spOffloadL.getSelectedItemPosition()).getUpc())
                                <= Integer.parseInt(currentTotal)) {
                            int value = Integer.parseInt(etOffloadLQty.getText().toString().trim());
                            value = value + 1;
                            offloadLQty = String.valueOf(value);
                            etOffloadLQty.setText(offloadLQty);
                            calculateOffloadTotal();
                            calculateVanStkHData();
                        }
                    }
                }
            }
        });
        ivVanStkHMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if ("Y".equalsIgnoreCase(isWeighing)) {
                    if (Double.parseDouble(etVanStkHQty.getText().toString().trim()) > 0) {
                        double value = Double.parseDouble(etVanStkHQty.getText().toString().trim());
                        value = value - 1;
                        if(value<0)
                            value=0;
                        ExpVanStkHQty = String.valueOf(value);
//                        etVanStkHQty.setText(ExpVanStkHQty);
                        etVanStkHQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(ExpVanStkHQty)));
                        calculateVanStkInputTotalDecimal();
                        calculateBalanceDecimal();
                    }
                }
                else {
                    if (Integer.parseInt(etVanStkHQty.getText().toString().trim()) > 0) {
                        int value = Integer.parseInt(etVanStkHQty.getText().toString().trim());
                        value = value - 1;
                        if(value<0)
                            value=0;
                        ExpVanStkHQty = String.valueOf(value);
                        etVanStkHQty.setText(ExpVanStkHQty);
                        calculateVanStkInputTotal();
                        calculateBalance();
                    }
                }
            }
        });
        ivVanStkHPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if ("Y".equalsIgnoreCase(isWeighing)) {
                    double offloadTotal = calculateOffloadTotalDecimal();
                    double currentVanStkTotalQty = Double.parseDouble(currentTotal) - offloadTotal;
                    double vanStkCurrentInputTotal = calculateVanStkInputTotalDecimal();

                    if (vanStkCurrentInputTotal < currentVanStkTotalQty) {
                        double hUpc = Double.parseDouble(spVanStkHUomList.get(spVanStkH.getSelectedItemPosition()).getUpc());
                        if (vanStkCurrentInputTotal + hUpc
                                <= currentVanStkTotalQty) {
                            double value = Double.parseDouble(etVanStkHQty.getText().toString().trim());
                            value = value + 1;
                            ExpVanStkHQty = String.valueOf(value);
//                            etVanStkHQty.setText(ExpVanStkHQty);
                            etVanStkHQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(ExpVanStkHQty)));

                            calculateVanStkInputTotalDecimal();
                            calculateBalanceDecimal();
                        }
                    }
                }
                else {
                    int offloadTotal = calculateOffloadTotal();
                    int currentVanStkTotalQty = Integer.parseInt(currentTotal) - offloadTotal;
                    int vanStkCurrentInputTotal = calculateVanStkInputTotal();

                    if (vanStkCurrentInputTotal < currentVanStkTotalQty) {
                        int hUpc = Integer.parseInt(spVanStkHUomList.get(spVanStkH.getSelectedItemPosition()).getUpc());
                        if (vanStkCurrentInputTotal + hUpc
                                <= currentVanStkTotalQty) {
                            int value = Integer.parseInt(etVanStkHQty.getText().toString().trim());
                            value = value + 1;
                            ExpVanStkHQty = String.valueOf(value);
                            etVanStkHQty.setText(ExpVanStkHQty);
                            calculateVanStkInputTotal();
                            calculateBalance();
                        }
                    }
                }
            }
        });
        ivVanStkLMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if ("Y".equalsIgnoreCase(isWeighing)) {
                    if (Double.parseDouble(etVanStkLQty.getText().toString().trim()) > 0) {
                        double value = Double.parseDouble(etVanStkLQty.getText().toString().trim());
                        value = value - 1;
                        if(value<0)
                            value=0;
                        ExpVanStkLQty = String.valueOf(value);
//                        etVanStkLQty.setText(ExpVanStkLQty);
                        etVanStkHQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(ExpVanStkHQty)));

                        calculateVanStkInputTotalDecimal();
                        calculateBalanceDecimal();
                    }
                }
                else{
                 if (Integer.parseInt(etVanStkLQty.getText().toString().trim()) > 0) {
                    int value = Integer.parseInt(etVanStkLQty.getText().toString().trim());
                    value = value - 1;
                     if(value<0)
                         value=0;
                    ExpVanStkLQty = String.valueOf(value);
                    etVanStkLQty.setText(ExpVanStkLQty);
                    calculateVanStkInputTotal();
                    calculateBalance();
                }
             }
            }
        });
        ivVanStkLPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if ("Y".equalsIgnoreCase(isWeighing)) {
                    double AdjTotal = calculateOffloadTotalDecimal();
                    double total = Double.parseDouble(currentTotal) - AdjTotal;
                    double vanStkCurrentTotal = calculateVanStkInputTotalDecimal();
                    if (vanStkCurrentTotal < total) {
                        if (vanStkCurrentTotal + Double.parseDouble(spVanStkLUomList.get(spVanStkL.getSelectedItemPosition()).getUpc())
                                <= total) {
                            double value = Double.parseDouble(etVanStkLQty.getText().toString().trim());
                            value = value + 1;
                            ExpVanStkLQty = String.valueOf(value);
//                            etVanStkLQty.setText(ExpVanStkLQty);
                            etVanStkHQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(ExpVanStkHQty)));

                            calculateVanStkInputTotalDecimal();
                            calculateBalanceDecimal();
                        }
                    }
                }
                else{
                    int AdjTotal = calculateOffloadTotal();
                    int total = Integer.parseInt(currentTotal) - AdjTotal;
                    int vanStkCurrentTotal = calculateVanStkInputTotal();
                    if (vanStkCurrentTotal < total) {
                        if (vanStkCurrentTotal + Integer.parseInt(spVanStkLUomList.get(spVanStkL.getSelectedItemPosition()).getUpc())
                                <= total) {
                            int value = Integer.parseInt(etVanStkLQty.getText().toString().trim());
                            value = value + 1;
                            ExpVanStkLQty = String.valueOf(value);
                            etVanStkLQty.setText(ExpVanStkLQty);
                            calculateVanStkInputTotal();
                            calculateBalance();
                        }
                    }
                }
            }
        });

        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if ("Y".equalsIgnoreCase(isWeighing)) {
                    if (calculateBalanceDecimal() == 0) {

                        int total = 0;
                        try {
                            if (spVanStkLUomList.size() == 0) {
                                total = Integer.parseInt(spVanStkHUomList.get(spVanStkH.getSelectedItemPosition()).getUpc())
                                        * Integer.parseInt(etVanStkHQty.getText().toString().trim());

                            } else {
                                total = Integer.parseInt(spVanStkHUomList.get(spVanStkH.getSelectedItemPosition()).getUpc())
                                        * Integer.parseInt(etVanStkHQty.getText().toString().trim()) +
                                        Integer.parseInt(spVanStkLUomList.get(spVanStkL.getSelectedItemPosition()).getUpc()) *
                                                Integer.parseInt(etVanStkLQty.getText().toString().trim());

                            }

                        } catch (Exception e) {
                        }

                        if (total >= 0) {
                            listener.Confirm(offloadUomH, offloadUomL, offloadHQty, offloadLQty, ExpVanStkUomH,
                                    ExpVanStkUomL, ExpVanStkHQty, ExpVanStkLQty, Integer.parseInt(pos), Integer.parseInt(index));
                            dismiss();
                        } else {
                            Toast.makeText(mContext, getResources().getString(R.string.Entered_qty_wrong), Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(mContext, getResources().getString(R.string.Balance_Pc_quantity_must_be_zero), Toast.LENGTH_SHORT).show();
                    }
                }else
                {
                    if (calculateBalance() == 0) {

                        int total = 0;
                        try {
                            if (spVanStkLUomList.size() == 0) {
                                total = Integer.parseInt(spVanStkHUomList.get(spVanStkH.getSelectedItemPosition()).getUpc())
                                        * Integer.parseInt(etVanStkHQty.getText().toString().trim());

                            } else {
                                total = Integer.parseInt(spVanStkHUomList.get(spVanStkH.getSelectedItemPosition()).getUpc())
                                        * Integer.parseInt(etVanStkHQty.getText().toString().trim()) +
                                        Integer.parseInt(spVanStkLUomList.get(spVanStkL.getSelectedItemPosition()).getUpc()) *
                                                Integer.parseInt(etVanStkLQty.getText().toString().trim());

                            }

                        } catch (Exception e) {
                        }

                        if (total >= 0) {
                            listener.Confirm(offloadUomH, offloadUomL, offloadHQty, offloadLQty, ExpVanStkUomH,
                                    ExpVanStkUomL, ExpVanStkHQty, ExpVanStkLQty, Integer.parseInt(pos), Integer.parseInt(index));
                            dismiss();
                        } else {
                            Toast.makeText(mContext, getResources().getString(R.string.Entered_qty_wrong), Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(mContext, getResources().getString(R.string.Balance_Pc_quantity_must_be_zero), Toast.LENGTH_SHORT).show();
                    }
                }

            }
        });

        etOffloadHQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etOffloadHQty.getText().clear();
                    isEditing = true;
                    editTextFlag = "etOffloadHQty";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if(etOffloadHQty.getText().length() == 0){
                        offloadHQty = "0";
                        etOffloadHQty.setText(offloadHQty);
                    }
                    if ("Y".equalsIgnoreCase(isWeighing)) {
                        calculateOffloadTotalDecimal();
                        calculateVanStkHDataDecimal();
                    }
                    else
                    {
                        calculateOffloadTotal();
                        calculateVanStkHData();
                    }
                }
            }
        });
        etOffloadHQty.addTextChangedListener(new TextWatcher() {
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
        etOffloadLQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etOffloadLQty.getText().clear();
                    isEditing = true;
                    editTextFlag = "etOffloadLQty";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if(etOffloadLQty.getText().length() == 0){
                        offloadLQty = "0";
                        etOffloadLQty.setText(offloadLQty);
                    }
                    if ("Y".equalsIgnoreCase(isWeighing)) {
                        calculateOffloadTotalDecimal();
                        calculateVanStkHDataDecimal();
                    }else
                    {
                        calculateOffloadTotal();
                        calculateVanStkHData();
                    }
                }
            }
        });
        etOffloadLQty.addTextChangedListener(new TextWatcher() {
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
        etVanStkHQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etVanStkHQty.getText().clear();
                    isEditing = true;
                    editTextFlag = "etVanStkHQty";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if(etVanStkHQty.getText().length() == 0){
                        ExpVanStkHQty = "0";
                        etVanStkHQty.setText(ExpVanStkHQty);
                    }
                }
            }
        });
        etVanStkHQty.addTextChangedListener(new TextWatcher() {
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
        etVanStkLQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etVanStkLQty.getText().clear();
                    isEditing = true;
                    editTextFlag = "etVanStkLQty";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if(etVanStkLQty.getText().length() == 0){
                        ExpVanStkLQty = "0";
                        etVanStkLQty.setText(ExpVanStkLQty);
                    }
                }
            }
        });
        etVanStkLQty.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                if (isEditing ) {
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
        } catch (Exception ex) {
            ex.printStackTrace();
            }
    }

    private Runnable input_finish_checker = new Runnable() {
        public void run() {
            if (System.currentTimeMillis() > (last_text_edit_time + delay - 500)) {
                switch (editTextFlag) {
                    case "etOffloadHQty": {
                        if ("Y".equalsIgnoreCase(isWeighing)){
                            if (etOffloadHQty.getText().length() > 0) {
                                double lowerTotalQty = 0;
                                if(spOffloadLUomList.size() != 0){
                                    lowerTotalQty = Double.parseDouble(etOffloadLQty.getText().toString().trim()) *
                                            Double.parseDouble(spOffloadLUomList.get(spOffloadL.getSelectedItemPosition()).getUpc());
                                }

                                double balanceTotal = Double.parseDouble(currentTotal) - lowerTotalQty;
                                double balanceHTotal = balanceTotal / Double.parseDouble(spOffloadHUomList.get(spOffloadH.getSelectedItemPosition()).getUpc());
                                if (Double.parseDouble(etOffloadHQty.getText().toString().trim()) > balanceHTotal) {
                                    offloadHQty = String.valueOf(balanceHTotal);
                                    etOffloadHQty.setText(offloadHQty);
                                }else{
                                    offloadHQty = etOffloadHQty.getText().toString().trim();
                                }
                            } else {
                                offloadHQty = "0";
                                etOffloadHQty.setText(offloadHQty);
                            }

                            calculateOffloadTotalDecimal();
                            calculateVanStkHDataDecimal();
                            etOffloadHQty.setSelection(etOffloadHQty.getText().length());
                        }
                        else {
                            if (etOffloadHQty.getText().length() > 0) {
                                int lowerTotalQty = 0;
                                if (spOffloadLUomList.size() != 0) {
                                    lowerTotalQty = Integer.parseInt(etOffloadLQty.getText().toString().trim()) *
                                            Integer.parseInt(spOffloadLUomList.get(spOffloadL.getSelectedItemPosition()).getUpc());
                                }

                                int balanceTotal = Integer.parseInt(currentTotal) - lowerTotalQty;
                                int balanceHTotal = balanceTotal / Integer.parseInt(spOffloadHUomList.get(spOffloadH.getSelectedItemPosition()).getUpc());
                                if (Integer.parseInt(etOffloadHQty.getText().toString().trim()) > balanceHTotal) {
                                    offloadHQty = String.valueOf(balanceHTotal);
                                    etOffloadHQty.setText(offloadHQty);
                                } else {
                                    offloadHQty = etOffloadHQty.getText().toString().trim();
                                }
                            } else {
                                offloadHQty = "0";
                                etOffloadHQty.setText(offloadHQty);
                            }

                            calculateOffloadTotal();
                            calculateVanStkHData();
                            etOffloadHQty.setSelection(etOffloadHQty.getText().length());
                        }
                        break;
                    }
                    case "etOffloadLQty": {
                        if ("Y".equalsIgnoreCase(isWeighing)){
                            if (etOffloadLQty.getText().length() > 0) {
                                double higherTotalQty = Double.parseDouble(etOffloadHQty.getText().toString().trim()) *
                                        Double.parseDouble(spOffloadHUomList.get(spOffloadH.getSelectedItemPosition()).getUpc());
                                double balanceTotal = Double.parseDouble(currentTotal) - higherTotalQty;
                                double balanceLTotal = balanceTotal / Double.parseDouble(spOffloadLUomList.get(spOffloadL.getSelectedItemPosition()).getUpc());
                                if (Double.parseDouble(etOffloadLQty.getText().toString().trim()) > balanceLTotal) {
                                    offloadLQty = String.valueOf(balanceLTotal);
                                    etOffloadLQty.setText(offloadLQty);
                                }else{
                                    offloadLQty = etOffloadLQty.getText().toString().trim();
                                }
                            } else {
                                offloadLQty = "0";
                                etOffloadLQty.setText(offloadLQty);
                            }

                            calculateOffloadTotalDecimal();
                            calculateVanStkHDataDecimal();
                            etOffloadLQty.setSelection(etOffloadLQty.getText().length());
                        }
                        else {
                            if (etOffloadLQty.getText().length() > 0) {
                                int higherTotalQty = Integer.parseInt(etOffloadHQty.getText().toString().trim()) *
                                        Integer.parseInt(spOffloadHUomList.get(spOffloadH.getSelectedItemPosition()).getUpc());
                                int balanceTotal = Integer.parseInt(currentTotal) - higherTotalQty;
                                int balanceLTotal = balanceTotal / Integer.parseInt(spOffloadLUomList.get(spOffloadL.getSelectedItemPosition()).getUpc());
                                if (Integer.parseInt(etOffloadLQty.getText().toString().trim()) > balanceLTotal) {
                                    offloadLQty = String.valueOf(balanceLTotal);
                                    etOffloadLQty.setText(offloadLQty);
                                } else {
                                    offloadLQty = etOffloadLQty.getText().toString().trim();
                                }
                            } else {
                                offloadLQty = "0";
                                etOffloadLQty.setText(offloadLQty);
                            }

                            calculateOffloadTotal();
                            calculateVanStkHData();
                            etOffloadLQty.setSelection(etOffloadLQty.getText().length());
                        }
                        break;
                    }
                    case "etVanStkHQty": {
                        if ("Y".equalsIgnoreCase(isWeighing)) {
                            if (etVanStkHQty.getText().length() > 0) {
                                double lowerTotalQty = 0;
                                if (spVanStkLUomList.size() != 0) {
                                    lowerTotalQty = Double.parseDouble(etVanStkLQty.getText().toString().trim()) *
                                            Double.parseDouble(spVanStkLUomList.get(spVanStkL.getSelectedItemPosition()).getUpc());
                                }

                                double loadInCurrentTotal = Double.parseDouble(currentTotal) - calculateOffloadTotalDecimal();
                                double balanceTotal = loadInCurrentTotal - lowerTotalQty;
                                double balanceHTotal = balanceTotal / Double.parseDouble(spVanStkHUomList.get(spVanStkH.getSelectedItemPosition()).getUpc());
                                if (Double.parseDouble(etVanStkHQty.getText().toString().trim()) > balanceHTotal) {
                                    ExpVanStkHQty = String.valueOf(balanceHTotal);
                                    etVanStkHQty.setText(ExpVanStkHQty);
                                } else {
                                    ExpVanStkHQty = etVanStkHQty.getText().toString().trim();
                                }
                            } else {
                                ExpVanStkHQty = "0";
                                etVanStkHQty.setText(ExpVanStkHQty);
                            }
                            etVanStkHQty.setSelection(etVanStkHQty.getText().length());
                            calculateVanStkInputTotalDecimal();
                            calculateBalanceDecimal();
                        }
                        else {
                            if (etVanStkHQty.getText().length() > 0) {
                                int lowerTotalQty = 0;
                                if(spVanStkLUomList.size() != 0){
                                    lowerTotalQty = Integer.parseInt(etVanStkLQty.getText().toString().trim()) *
                                            Integer.parseInt(spVanStkLUomList.get(spVanStkL.getSelectedItemPosition()).getUpc());
                                }

                                int loadInCurrentTotal = Integer.parseInt(currentTotal) - calculateOffloadTotal();
                                int balanceTotal =  loadInCurrentTotal - lowerTotalQty;
                                int balanceHTotal = balanceTotal / Integer.parseInt(spVanStkHUomList.get(spVanStkH.getSelectedItemPosition()).getUpc());
                                if (Integer.parseInt(etVanStkHQty.getText().toString().trim()) > balanceHTotal) {
                                    ExpVanStkHQty = String.valueOf(balanceHTotal);
                                    etVanStkHQty.setText(ExpVanStkHQty);
                                }else{
                                    ExpVanStkHQty = etVanStkHQty.getText().toString().trim();
                                }
                            } else {
                                ExpVanStkHQty = "0";
                                etVanStkHQty.setText(ExpVanStkHQty);
                            }
                            etVanStkHQty.setSelection(etVanStkHQty.getText().length());
                            calculateVanStkInputTotal();
                            calculateBalance();
                        }
                        break;
                    }
                    case "etVanStkLQty": {
                        if ("Y".equalsIgnoreCase(isWeighing)) {
                            if (etVanStkLQty.getText().length() > 0) {
                                double higherTotalQty = Double.parseDouble(etVanStkHQty.getText().toString().trim()) *
                                        Double.parseDouble(spVanStkHUomList.get(spVanStkH.getSelectedItemPosition()).getUpc());
                                double loadInCurrentTotal = Double.parseDouble(currentTotal) - calculateOffloadTotalDecimal();
                                double balanceTotal = loadInCurrentTotal - higherTotalQty;
                                double balanceHTotal = balanceTotal / Double.parseDouble(spVanStkLUomList.get(spVanStkL.getSelectedItemPosition()).getUpc());
                                if (Double.parseDouble(etVanStkLQty.getText().toString().trim()) > balanceHTotal) {
                                    ExpVanStkLQty = String.valueOf(balanceHTotal);
                                    etVanStkLQty.setText(ExpVanStkLQty);
                                } else {
                                    ExpVanStkLQty = etVanStkLQty.getText().toString().trim();
                                }
                            } else {
                                ExpVanStkLQty = "0";
                                etVanStkLQty.setText(ExpVanStkLQty);
                            }
                            etVanStkLQty.setSelection(etVanStkLQty.getText().length());
                            calculateVanStkInputTotalDecimal();
                            calculateBalanceDecimal();
                        }
                        else{

                            if (etVanStkLQty.getText().length() > 0) {
                                int higherTotalQty = Integer.parseInt(etVanStkHQty.getText().toString().trim()) *
                                        Integer.parseInt(spVanStkHUomList.get(spVanStkH.getSelectedItemPosition()).getUpc());
                                int loadInCurrentTotal = Integer.parseInt(currentTotal) - calculateOffloadTotal();
                                int balanceTotal =  loadInCurrentTotal - higherTotalQty;
                                int balanceHTotal = balanceTotal / Integer.parseInt(spVanStkLUomList.get(spVanStkL.getSelectedItemPosition()).getUpc());
                                if (Integer.parseInt(etVanStkLQty.getText().toString().trim()) > balanceHTotal) {
                                    ExpVanStkLQty = String.valueOf(balanceHTotal);
                                    etVanStkLQty.setText(ExpVanStkLQty);
                                }else{
                                    ExpVanStkLQty = etVanStkLQty.getText().toString().trim();
                                }
                            } else {
                                ExpVanStkLQty = "0";
                                etVanStkLQty.setText(ExpVanStkLQty);
                            }
                            etVanStkLQty.setSelection(etVanStkLQty.getText().length());
                            calculateVanStkInputTotal();
                            calculateBalance();
                        }
                        break;
                    }

                }

            }
        }
    };


    private void setupSpOffloadUom() {
        spOffloadHUomList.clear();
        spOffloadHUomList.addAll(uomList);
        int pos = -1;
        for (int i = 0; i < spOffloadHUomList.size(); i++) {
            if (offloadUomH.equals(spOffloadHUomList.get(i).getUomID())) {
                pos = i;
            }
        }
        spOffloadHAdapter = new SpinnerAdapterUOM(mContext, spOffloadHUomList);
        spOffloadH.setAdapter(spOffloadHAdapter);
        if (pos != -1) {
            spOffloadH.setSelection(pos);
        }

        spOffloadH.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    offloadFlagH = true;
                    spOffloadH.performClick();
                } else {
                    offloadFlagH = false;
                }
            }
        });

        spOffloadH.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (!offloadFlagH) {
                    etOffloadHQty.setText(offloadHQty);
                } else {
                    if (vanStkHCalAutoFlag) {
                        etOffloadHQty.setText(offloadHQty);
                        vanStkHCalAutoFlag = false;
                    } else {
                        offloadHQty = "0";
                        offloadUomH = "0";
                        etOffloadHQty.setText(offloadHQty);
                        offloadLQty = "0";
                        offloadUomL = "0";
                    }
                }
                offloadUomH = spOffloadHUomList.get(position).getUomID();
                if ("Y".equalsIgnoreCase(isWeighing)){
                    calculateOffloadTotalDecimal();
                    calculateBalanceDecimal();
                }
                else{
                    calculateOffloadTotal();
                    calculateBalance();
                }
                //lowerUom
                int spLPos = getOffloadLUomList();

                if (spOffloadLUomList.size() == 0) {
                    offloadLQty = "0";
                    offloadUomL = "0";
                    etOffloadLQty.setText(offloadLQty);
                    disableView(relLOffload);
                } else {
                    enableView(relLOffload);
                }

                spOffloadLAdapter = new SpinnerAdapterUOM(mContext, spOffloadLUomList);
                spOffloadL.setAdapter(spOffloadLAdapter);
                if (spLPos != -1) {
                    spOffloadL.setSelection(spLPos);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        spOffloadL.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    offloadFlagL = true;
                    spOffloadL.performClick();
                } else {
                    offloadFlagL = false;
                }
            }
        });

        spOffloadL.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (offloadFlagL) {
                    offloadLQty = "0";
                    etOffloadLQty.setText(offloadLQty);
                }else{
                    if (vanStkLCalAutoFlag) {
                        etOffloadLQty.setText(offloadLQty);
                        vanStkLCalAutoFlag = false;
                    } else {

                        etOffloadLQty.setText(offloadLQty);
                    }
                }
                offloadUomL = spOffloadLUomList.get(position).getUomID();
                if ("Y".equals(isWeighing)) {
                    calculateOffloadTotalDecimal();
                    calculateBalanceDecimal();
                }
                else {
                    calculateOffloadTotal();
                    calculateBalance();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    private void setupSpVanStkUom() {
        spVanStkHUomList.clear();
        spVanStkHUomList.addAll(uomList);
        int pos = -1;
        for (int i = 0; i < spVanStkHUomList.size(); i++) {
            if (ExpVanStkUomH.equals(spVanStkHUomList.get(i).getUomID())) {
                pos = i;
            }
        }
        spVanStkHAdapter = new SpinnerAdapterUOM(mContext, spVanStkHUomList);
        spVanStkH.setAdapter(spVanStkHAdapter);
        if (pos != -1) {
            spVanStkH.setSelection(pos);
        }
        spVanStkH.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                vanStkHCalAutoFlag = false;
                return false;
            }
        });

        spVanStkH.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    vanStkFlagH = true;
                    spVanStkH.performClick();
                } else {
                    vanStkFlagH = false;
                }
            }
        });
        spVanStkH.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (!vanStkFlagH) {
                    etVanStkHQty.setText(ExpVanStkHQty);
                } else {
                   if(vanStkHCalAutoFlag) {
                       vanStkHCalAutoFlag = false;
                   }else{
                       ExpVanStkHQty = "0";
                       ExpVanStkUomH = "0";
                       etVanStkHQty.setText(ExpVanStkHQty);
                       ExpVanStkLQty = "0";
                       ExpVanStkUomL = "0";
                   }

                }
                ExpVanStkUomH = spVanStkHUomList.get(position).getUomID();
                if ("Y".equals(isWeighing)) {
                    calculateVanStkInputTotalDecimal();
                    calculateBalanceDecimal();
                }
                else {
                    calculateVanStkInputTotal();
                    calculateBalance();
                }
                //lowerUom
                int pos = getVanSdkLUomList();
                if (spVanStkLUomList.size() == 0) {
                    ExpVanStkLQty = "0";
                    ExpVanStkUomL = "0";
                    etVanStkLQty.setText(ExpVanStkLQty);
                    disableView(relLVanStk);
                } else {
                    enableView(relLVanStk);

                }
                spVanStkLAdapter = new SpinnerAdapterUOM(mContext, spVanStkLUomList);
                spVanStkL.setAdapter(spVanStkLAdapter);
                if(vanStkLCalAutoFlag){
                    if ("Y".equals(isWeighing)) {
                        calculateVanStkLDataDecimal();
                    }
                    else{
                    calculateVanStkLData();}
                    vanStkLCalAutoFlag = false;
                }else{
                    if (pos != -1) {
                        spVanStkL.setSelection(pos);
                    }
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        spVanStkL.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    vanStkFlagL = true;
                    spVanStkL.performClick();
                } else {
                    vanStkFlagL = false;
                }
            }
        });
        spVanStkL.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (vanStkFlagL) {
                    ExpVanStkLQty = "0";
                }
                etVanStkLQty.setText(ExpVanStkLQty);
                ExpVanStkUomL = spVanStkLUomList.get(position).getUomID();
                if ("Y".equals(isWeighing)) {
                    calculateVanStkInputTotalDecimal();
                    calculateBalanceDecimal();
                }
                else {
                    calculateVanStkInputTotal();
                    calculateBalance();
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    public int getOffloadLUomList() {
        int pos = -1;
        spOffloadLUomList.clear();
        int HUpc = Integer.valueOf(spOffloadHUomList.get(spOffloadH.getSelectedItemPosition()).getUpc());
        for (int i = 0; i < uomList.size(); i++) {
            if (Integer.parseInt(uomList.get(i).getUpc()) < HUpc) {
                spOffloadLUomList.add(uomList.get(i));
            }
        }
        for (int i = 0; i < spOffloadLUomList.size(); i++) {
            if (spOffloadLUomList.get(i).getUomID().equals(offloadUomL)) {
                pos = i;
            }
        }
        return pos;
    }

    public int getVanSdkLUomList() {
        int pos = -1;
        spVanStkLUomList.clear();
        int HUpc = Integer.valueOf(spVanStkHUomList.get(spVanStkH.getSelectedItemPosition()).getUpc());
        for (int i = 0; i < uomList.size(); i++) {
            if (Integer.parseInt(uomList.get(i).getUpc()) < HUpc) {
                spVanStkLUomList.add(uomList.get(i));
            }
        }
        for (int i = 0; i < spVanStkLUomList.size(); i++) {
            if (spVanStkLUomList.get(i).getUomID().equals(ExpVanStkUomL)) {
                pos = i;
            }
        }
        return pos;
    }

    public int calculateOffloadTotal() {
        int Total = 0;
        try {
            if (spOffloadLUomList.size() == 0) {
                Total = Integer.parseInt(spOffloadHUomList.get(spOffloadH.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etOffloadHQty.getText().toString().trim());

            } else {
                Total = Integer.parseInt(spOffloadHUomList.get(spOffloadH.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etOffloadHQty.getText().toString().trim()) +
                        Integer.parseInt(spOffloadLUomList.get(spOffloadL.getSelectedItemPosition()).getUpc()) *
                                Integer.parseInt(etOffloadLQty.getText().toString().trim());

            }

        } catch (Exception e) {
        }
        if(languageManager.getLang().equals("en")){
        tvOffloadTotal.setText("(" + Total + " "+RouteItemsSelUOMTableAdapter.getMinUom(itemId)+ ")");
        }else{
            tvOffloadTotal.setText("(" + Total + " "+RouteItemsSelUOMTableAdapter.getMinUomAR(itemId)+ ")");

        }
        return Total;
    }

    public double calculateOffloadTotalDecimal() {
        double Total = 0;
        try {
            if (spOffloadLUomList.size() == 0) {
                Total = Double.parseDouble(spOffloadHUomList.get(spOffloadH.getSelectedItemPosition()).getUpc())
                        * Double.parseDouble(etOffloadHQty.getText().toString().trim());

            } else {
                Total = Double.parseDouble(spOffloadHUomList.get(spOffloadH.getSelectedItemPosition()).getUpc())
                        * Double.parseDouble(etOffloadHQty.getText().toString().trim()) +
                        Double.parseDouble(spOffloadLUomList.get(spOffloadL.getSelectedItemPosition()).getUpc()) *
                                Double.parseDouble(etOffloadLQty.getText().toString().trim());

            }

        } catch (Exception e) {
        }
        if(languageManager.getLang().equals("en")){
        tvOffloadTotal.setText("(" + Total + " "+RouteItemsSelUOMTableAdapter.getMinUom(itemId)+ ")");
        }else{
            tvOffloadTotal.setText("(" + Total + " "+RouteItemsSelUOMTableAdapter.getMinUomAR(itemId)+ ")");

        }
        return Total;
    }

    public int calculateVanStkInputTotal() {
        int total = 0;
        try {
            if (spVanStkLUomList.size() == 0) {
                total = Integer.parseInt(spVanStkHUomList.get(spVanStkH.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etVanStkHQty.getText().toString().trim());

            } else {
                total = Integer.parseInt(spVanStkHUomList.get(spVanStkH.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etVanStkHQty.getText().toString().trim()) +
                        Integer.parseInt(spVanStkLUomList.get(spVanStkL.getSelectedItemPosition()).getUpc()) *
                                Integer.parseInt(etVanStkLQty.getText().toString().trim());

            }

        } catch (Exception e) {
        }
if(languageManager.getLang().equals("en")) {
    tvVanStkTotal.setText("(" + total + " " + RouteItemsSelUOMTableAdapter.getMinUom(itemId) + ")");
}else{
    tvVanStkTotal.setText("(" + total + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(itemId) + ")");

}
//        int balTotal = 0;
//        balTotal = Integer.parseInt(currentTotal) - (offloadTotal + total);
//        tvBalStkTotal.setText("(" + balTotal + " Pc)");
        return total;
    }

    public double calculateVanStkInputTotalDecimal() {
        double total = 0;
        try {
            if (spVanStkLUomList.size() == 0) {
                total = Double.parseDouble(spVanStkHUomList.get(spVanStkH.getSelectedItemPosition()).getUpc())
                        * Double.parseDouble(etVanStkHQty.getText().toString().trim());

            } else {
                total = Double.parseDouble(spVanStkHUomList.get(spVanStkH.getSelectedItemPosition()).getUpc())
                        * Double.parseDouble(etVanStkHQty.getText().toString().trim()) +
                        Double.parseDouble(spVanStkLUomList.get(spVanStkL.getSelectedItemPosition()).getUpc()) *
                                Double.parseDouble(etVanStkLQty.getText().toString().trim());

            }

        } catch (Exception e) {
        }
        if(languageManager.getLang().equals("en")) {
            tvVanStkTotal.setText("(" + total + " " + RouteItemsSelUOMTableAdapter.getMinUom(itemId) + ")");
        }else{
            tvVanStkTotal.setText("(" + total + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(itemId) + ")");
        }
        return total;
    }

    public int calculateBalance(){
        int balTotal =  Integer.parseInt(currentTotal) - (calculateOffloadTotal() + calculateVanStkInputTotal());
        if(languageManager.getLang().equals("en")) {
            tvBalStkTotal.setText("(" + balTotal + " " + RouteItemsSelUOMTableAdapter.getMinUom(itemId) + ")");
        }else
        {             tvBalStkTotal.setText("(" + balTotal + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(itemId) + ")");

        }
        if(balTotal == 0){
            ConfirmBtnToggle(true);
        }else{
            ConfirmBtnToggle(false);
        }
        return balTotal;
    }

    public double calculateBalanceDecimal(){
        etVanStkHQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(ExpVanStkHQty)));

        double balTotal =  Double.parseDouble(currentTotal) - (calculateOffloadTotalDecimal() + calculateVanStkInputTotalDecimal());
        String strBalTotal=String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(ExpVanStkHQty));
        if(languageManager.getLang().equals("en")) {
            tvBalStkTotal.setText("(" + strBalTotal + " " + RouteItemsSelUOMTableAdapter.getMinUom(itemId) + ")");
        }else
        {             tvBalStkTotal.setText("(" + strBalTotal + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(itemId) + ")");

        }
        if(balTotal == 0){
            ConfirmBtnToggle(true);
        }else{
            ConfirmBtnToggle(false);
        }
        return balTotal;
    }



    public void calculateVanStkHData() {
        int vanStkCurrentTotal = Integer.parseInt(currentTotal) - calculateOffloadTotal();
        for (int i = 0; i < spVanStkHUomList.size(); i++) {
            if (vanStkCurrentTotal / Integer.parseInt(spVanStkHUomList.get(i).getUpc()) != 0) {
                ExpVanStkHQty = String.valueOf(vanStkCurrentTotal / Integer.parseInt(spVanStkHUomList.get(i).getUpc()));
                ExpVanStkUomH = spVanStkHUomList.get(i).getUomID();
                vanStkHCalAutoFlag = true;
                vanStkLCalAutoFlag = true;
                etVanStkHQty.setText(ExpVanStkHQty);
                spVanStkH.setSelection(i);
                break;
            } else {
                if (vanStkCurrentTotal == 0) {
                    ExpVanStkHQty = String.valueOf(vanStkCurrentTotal / Integer.parseInt(spVanStkHUomList.get(i).getUpc()));
                    ExpVanStkUomH = "0";
                    etVanStkHQty.setText(ExpVanStkHQty);
                    spVanStkH.setSelection(0);
                }
            }
        }

        calculateVanStkLData();
    }

    public void calculateVanStkHDataDecimal() {
        double vanStkCurrentTotal = Double.parseDouble(currentTotal) - calculateOffloadTotalDecimal();
        for (int i = 0; i < spVanStkHUomList.size(); i++) {
            if (vanStkCurrentTotal / Double.parseDouble(spVanStkHUomList.get(i).getUpc()) != 0) {
                ExpVanStkHQty = String.valueOf(vanStkCurrentTotal / Double.parseDouble(spVanStkHUomList.get(i).getUpc()));
                ExpVanStkUomH = spVanStkHUomList.get(i).getUomID();
                vanStkHCalAutoFlag = true;
                vanStkLCalAutoFlag = true;
                etVanStkHQty.setText(ExpVanStkHQty);
                spVanStkH.setSelection(i);
                break;
            } else {
                if (vanStkCurrentTotal == 0) {
                    ExpVanStkHQty = String.valueOf(vanStkCurrentTotal / Double.parseDouble(spVanStkHUomList.get(i).getUpc()));
                    ExpVanStkUomH = "0";
                    etVanStkHQty.setText(ExpVanStkHQty);
                    spVanStkH.setSelection(0);
                }
            }
        }

        calculateVanStkLDataDecimal();
    }

    public void calculateVanStkLData() {


        int vanStkCurrentTotal = Integer.parseInt(currentTotal) - calculateOffloadTotal();
        for (int i = 0; i < spVanStkLUomList.size(); i++) {

            int vanStkCurrentBal = vanStkCurrentTotal - ((Integer.parseInt(spVanStkHUomList.get(spVanStkH.getSelectedItemPosition()).getUpc()) *
                    Integer.parseInt(etVanStkHQty.getText().toString().trim())));
            if (vanStkCurrentBal % Integer.parseInt(spVanStkLUomList.get(i).getUpc()) == 0) {
                ExpVanStkLQty = String.valueOf(vanStkCurrentBal / Integer.parseInt(spVanStkLUomList.get(i).getUpc()));
                etVanStkLQty.setText(ExpVanStkLQty);
                ExpVanStkUomL = spVanStkLUomList.get(i).getUomID();
                spVanStkL.setSelection(i);
                break;
            }

        }
        calculateVanStkInputTotal();
        calculateBalance();
    }


    public void calculateVanStkLDataDecimal() {
        try{


        double vanStkCurrentTotal = Double.parseDouble(currentTotal) - calculateOffloadTotalDecimal();
        for (int i = 0; i < spVanStkLUomList.size(); i++) {

            double vanStkCurrentBal = vanStkCurrentTotal - ((Double.parseDouble(spVanStkHUomList.get(spVanStkH.getSelectedItemPosition()).getUpc()) *
                    Double.parseDouble(etVanStkHQty.getText().toString().trim())));
            if (vanStkCurrentBal % Double.parseDouble(spVanStkLUomList.get(i).getUpc()) == 0) {
                ExpVanStkLQty = String.valueOf(vanStkCurrentBal / Double.parseDouble(spVanStkLUomList.get(i).getUpc()));
                etVanStkLQty.setText(ExpVanStkLQty);
                ExpVanStkUomL = spVanStkLUomList.get(i).getUomID();
                spVanStkL.setSelection(i);
                break;
            }

        }
        calculateVanStkInputTotalDecimal();
        calculateBalanceDecimal();
        } catch (Exception ex) {
            ex.printStackTrace();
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
        etOffloadHQty.clearFocus();
        etOffloadLQty.clearFocus();
        etVanStkHQty.clearFocus();
        etVanStkLQty.clearFocus();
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
}





