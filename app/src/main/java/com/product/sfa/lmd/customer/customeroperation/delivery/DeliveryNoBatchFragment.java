package com.product.sfa.lmd.customer.customeroperation.delivery;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
import android.text.method.DigitsKeyListener;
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

import com.bumptech.glide.disklrucache.DiskLruCache;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.inventory.loadin.DecimalDigitsInputFilter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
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

public class DeliveryNoBatchFragment extends DialogFragmentChild implements  CustomAlertDialog.OnAlertButtonClickListeners {

    Context mContext;
    View view;
    DeliveryDetailsFragmentListener listener;
    Handler handler = new Handler();
    long last_text_edit_time = 0;
    long delay = 1000;
    boolean isEditing = false;
    String editTextFlag = "";
    String weighing_item,itemId, itemCode, itemName, sysStkTotal, sysStkHUom, sysStkHQty, sysStkLUom, sysStkLQty, s1HUom,
            s1LUom, s1HQty, s1LQty, s2HUom, s2LUom, s2HQty, s2LQty,reasonId, index, pos, page,excessQty,isExcessQty,higherPrice,lowerPrice;
    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spS1HUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spS1LUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spS2HUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spS2LUomList = new ArrayList<>();
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();
    Spinner spS1H, spS1L, spS2H, spS2L, spReason;
    SpinnerAdapterUOM spS1HAdapter, spS1LAdapter, spS2HAdapter, spS2LAdapter;
    boolean S1FlagL = false, S1FlagH = false, S2FlagH = false, S2FlagL = false;
    TextView tvS1Total, tvS2Total, tvBalance,tvReasonText;
    RelativeLayout relS2HParent,relS1LParent, relS2LParent,relS1Parent,rlAdjUom;
    ImageView ivClose;
    RelativeLayout ivS1PlusH, ivS1MinusL, ivS1PlusL, ivS1MinusH, ivS2PlusH,
            ivS2MinusL, ivS2MinusH, ivS2PlusL;
    TextView tvItemName, tvItemCode, tvSysQtyH, tvSysQtyL, tvSysQtyTotal, tvTotalBalGd,
            tvSysUomH, tvSysUomL, tvS1Title, tvS2Title;
    EditText etS2QtyH, etS2QtyL, etS1QtyH, etS1QtyL;
    Button btnConfirm;
    boolean HCalAutoFlag = false;
    boolean LCalAutoFlag = false;
    public DeliveryNoBatchFragment() {

    }
    SpinnerAdapter spReasonAdapter;

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        ItemsUOMTableAdapter.init(context);
        RouteItemsSelUOMTableAdapter.init(context);
        listener = (DeliveryDetailsFragmentListener) context;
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

        view = inflater.inflate(R.layout.fragment_delivery_no_batch, container, false);
        getIntentData();
        cast(view);
        initData();
        action();
        setSpinnerReason();
//        disableView(relS2HParent);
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
        try {
            spReasonList.clear();
            ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("OBD");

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
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }

    }

    private void getIntentData() {
        itemId = getArguments().getString("itemId");
        itemCode = getArguments().getString("itemCode");
        itemName = getArguments().getString("itemName");
        sysStkTotal = getArguments().getString("sysStkTotal");
        sysStkHUom = getArguments().getString("sysStkHUom");
        sysStkHQty = getArguments().getString("sysStkHQty");
        sysStkLUom = getArguments().getString("sysStkLUom");
        sysStkLQty = getArguments().getString("sysStkLQty");
        s1HUom = getArguments().getString("s1HUom");
        s1LUom = getArguments().getString("s1LUom");
        s1HQty = getArguments().getString("s1HQty");
        s1LQty = getArguments().getString("s1LQty");
        s2HUom = getArguments().getString("s2HUom");
        s2LUom = getArguments().getString("s2LUom");
        s2HQty = getArguments().getString("s2HQty");
        s2LQty = getArguments().getString("s2LQty");
        index = getArguments().getString("index");
        pos = getArguments().getString("pos");
        page = getArguments().getString("page");
        reasonId = getArguments().getString("reasonId");
        weighing_item= getArguments().getString("weighing_item");
        excessQty = getArguments().getString("excessQty");
        isExcessQty = getArguments().getString("isExcessQty");
        higherPrice = getArguments().getString("higherPrice");
        lowerPrice = getArguments().getString("lowerPrice");
    }



    private void cast(View view) {
        tvItemCode = view.findViewById(R.id.tv_item_code_load_out_bad_stk_fragment);
        tvItemName = view.findViewById(R.id.tv_item_name_load_out_bad_stk_fragment);
        tvSysUomH = view.findViewById(R.id.tv_higher_uom_load_out_bad_stk_fragment);
        tvSysUomL = view.findViewById(R.id.tv_lower_uom_qty_load_out_bad_stk_fragment);
        tvSysQtyH = view.findViewById(R.id.tv_higher_uom_qty_load_out_bad_stk_fragment);
        tvSysQtyL = view.findViewById(R.id.tv_lower_uom_qtys_load_out_bad_stk_fragment);
        tvSysQtyTotal = view.findViewById(R.id.tv_total_uom_qtys_load_out_bad_stk_fragment);
        // ivS1MinusH = view.findViewById(R.id.iv_minus_offload_higher_load_out_bad_fragment);
        // ivS1MinusL = view.findViewById(R.id.iv_minus_offload_stk_lower_load_out_bad_fragment);
        ivS1MinusH = view.findViewById(R.id.rl_minus_offload_higher_load_out_bad_fragment);
        ivS1MinusL = view.findViewById(R.id.rl_minus_offload_stk_lower_load_out_bad_fragment);
        // ivS1PlusL = view.findViewById(R.id.iv_plus_offload_stk_lower_load_out_bad_fragment);
        // ivS1PlusH = view.findViewById(R.id.iv_plus_offload_higher_load_out_bad_fragment);
        ivS1PlusL = view.findViewById(R.id.rl_plus_offload_stk_lower_load_out_bad_fragment);
        ivS1PlusH = view.findViewById(R.id.rl_plus_offload_higher_load_out_bad_fragment);
        //ivS2MinusH = view.findViewById(R.id.iv_minus_higher_adj_load_out_bad_fragment);
        //ivS2PlusH = view.findViewById(R.id.iv_plus_higher_adj_load_out_bad_fragment);
        ivS2MinusH = view.findViewById(R.id.rl_minus_higher_adj_load_out_bad_fragment);
        ivS2PlusH = view.findViewById(R.id.rl_plus_higher_adj_load_out_bad_fragment);
        //ivS2MinusL = view.findViewById(R.id.iv_minus_adj_lower_load_out_bad_fragment);
        //ivS2PlusL = view.findViewById(R.id.iv_plus_adj_lower_load_out_bad_fragment);
        ivS2MinusL = view.findViewById(R.id.rl_minus_adj_lower_load_out_bad_fragment);
        ivS2PlusL = view.findViewById(R.id.rl_plus_adj_lower_load_out_bad_fragment);
        etS2QtyH = view.findViewById(R.id.et_higher_adj_load_out_bad_fragment);
        etS2QtyL = view.findViewById(R.id.et_adj_lower_load_out_bad_fragment);
        etS1QtyH = view.findViewById(R.id.et_offload_stk_higher_load_out_bad_fragment);
        etS1QtyL = view.findViewById(R.id.et_offload_stk_lower_load_out_bad_fragment);
        btnConfirm = view.findViewById(R.id.btn_confirm_load_out_bad_fragment);
        tvS1Title = view.findViewById(R.id.tv_Offload_load_Transfer_fragment);
        tvS2Title = view.findViewById(R.id.tv_bal_qty_load_transfer_fragment);

        spS1H = view.findViewById(R.id.sp_offload_stk_higher_load_out_bad_fragment);
        spS1L = view.findViewById(R.id.sp_offload_stk_lower_load_out_bad_fragment);
        spS2H = view.findViewById(R.id.sp_higher_adj_load_out_bad_fragment);
        spS2L = view.findViewById(R.id.sp_adj_lower_load_out_bad_fragment);

        relS1LParent = view.findViewById(R.id.rl_parent_offload_lower_load_Transfer_fragment);
        relS2LParent = view.findViewById(R.id.rl_parent_bal_van_stk_lower_load_transfer_fragment);
        relS1Parent = view.findViewById(R.id.rl_offload_stk_load_out_bad_fragment);
        ivClose = view.findViewById(R.id.iv_close_load_out_fragment);


        relS2HParent = view.findViewById(R.id.rl_parent_offload_higher_load_Transfer_fragment);

        tvS1Total = view.findViewById(R.id.tv_offload_stk_total_qty_load_out_bad_fragment);
        tvS2Total = view.findViewById(R.id.tvAdjTotal_load_out_bad_fragment);
        tvBalance = view.findViewById(R.id.tvBalanceTotal_load_out_bad_fragment);
        spReason = view.findViewById(R.id.sp_reason_dispatch);
        tvReasonText = view.findViewById(R.id.tv_reason_text);
        rlAdjUom = view.findViewById(R.id.rl_offload_lower_load_Transfer_fragment);
    }

    private void initData() {
      //  try {
            tvItemCode.setText(itemCode);
            tvItemName.setText(itemName);
            tvSysUomH.setText(ItemsUOMTableAdapter.getSingleUomName(sysStkHUom));
            tvSysUomL.setText(ItemsUOMTableAdapter.getSingleUomName(sysStkLUom));
            tvSysQtyH.setText(sysStkHQty);
            tvSysQtyL.setText(sysStkLQty);
            spS1H.setFocusableInTouchMode(false);
         //   spS1L.setFocusableInTouchMode(false);
            spS2H.setFocusableInTouchMode(true);
           // spS2L.setFocusableInTouchMode(true);
            ivS1MinusH.setEnabled(false);
            ivS1PlusH.setEnabled(false);
            etS1QtyH.setEnabled(false);
            etS1QtyL.setEnabled(false);
            ivS1MinusL.setEnabled(false);
            ivS1PlusL.setEnabled(false);
            rlAdjUom.setEnabled(false);
            spS1H.setEnabled(false);
            spS1L.setEnabled(false);
            spS1L.setClickable(false);
//            spS1L.setOnTouchListener((v, event) -> true);
            spS2H.setEnabled(false);
            spS2H.setClickable(false);
            spS2L.setEnabled(false);
            spS2L.setClickable(false);
            spS1L.setAlpha(0.5f);
            spS2L.setAlpha(0.5f);
        if(weighing_item.equals("Y")){
//            etAdjHQty.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
//            etAdjHQty.setInputType(InputType.TYPE_NUMBER_FLAG_DECIMAL);
            etS2QtyH.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
            // Force numeric keyboard with decimal
            etS2QtyH.setRawInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            // Optional: limit integer and decimal digits (7 digits before, 3 after for example)
            etS2QtyH.setFilters(new InputFilter[]{ new DecimalDigitsInputFilter(7, 3) });
        }
        else {
            etS2QtyH.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
            // Force numeric keyboard (integer)
            etS2QtyH.setRawInputType(InputType.TYPE_CLASS_NUMBER);
            etS2QtyH.setFilters(new InputFilter[]{ new InputFilter.LengthFilter(9) });
//            etAdjHQty.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
//            etAdjHQty.setInputType(InputType.TYPE_CLASS_NUMBER);
        }
//            uomList.clear();
            //uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));

//            if(weighing_item.equals("Y")) {
//
//                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdUom(itemId,sysStkHUom));
//            }
//            else {

//                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId,sysStkHUom));
            uomList.clear();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));
//            }

            if(weighing_item.equals("Y")){
                tvSysQtyTotal.setText("(" + String.format(Locale.US, "%.3f", calculateSysTotalDb()) +" "+RouteItemsSelUOMTableAdapter.getMinUom(itemId)+ ")");
            }
            else {
                tvSysQtyTotal.setText("(" + calculateSysTotal() +" "+RouteItemsSelUOMTableAdapter.getMinUom(itemId)+ ")");
            }
            //uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId,sysStkHUom));
            //sysStkTotal = String.valueOf(calculateSysTotal());
            //tvSysQtyTotal.setText(sysStkTotal + " Pc");
            //tvSysQtyTotal.setText(sysStkTotal + RouteItemsSelUOMTableAdapter.getMinUom(itemId));

            setupSpS1Uom();
            setupSpS2Uom();
//        } catch (Exception e) {
//            showAlertDialog(getResources().getString(R.string.alert), e.getLocalizedMessage().toString(), "OK", "", "","");
//
//        }
    }

    private void action() {
        ivClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
        ivS1MinusH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if(weighing_item.equals("Y")){
                    if (Double.parseDouble(etS1QtyH.getText().toString().trim()) > 0) {
                        double value = Double.parseDouble(etS1QtyH.getText().toString().trim());
                        value = value - 1;
                        s1HQty = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", value) ;

                        //String.valueOf(value);
                        etS1QtyH.setText(s1HQty);
                        calculateS1TotalDb();
                        calculateBalanceDb();
                    }
                }
                else {
                if (Integer.parseInt(etS1QtyH.getText().toString().trim()) > 0) {
                    int value = Integer.parseInt(etS1QtyH.getText().toString().trim());
                    value = value - 1;
                    s1HQty = String.valueOf(value);
                    etS1QtyH.setText(s1HQty);
                    calculateS1Total();
                    calculateBalance();
                }
                }
            }
        });
        ivS1PlusH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if(weighing_item.equals("Y")){
                    double AdjTotal = calculateS2TotalDb();
                    double total = calculateSysTotalDb() - AdjTotal;
                    double LoadInCurrentTotal = calculateS1TotalDb();
                    if (LoadInCurrentTotal < total) {
                        if (LoadInCurrentTotal + Double.parseDouble(spS1HUomList.get(spS1H.getSelectedItemPosition()).getUpc())
                                <= total) {
                            double value = Double.parseDouble(etS1QtyH.getText().toString().trim());
                            value = value + 1;
                            s1HQty = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", value) ;
                            etS1QtyH.setText(s1HQty);
                            calculateS1TotalDb();
                            calculateBalanceDb();
                        }
                    }
                }
                else {


                int AdjTotal = calculateS2Total();
                int total = calculateSysTotal() - AdjTotal;
                int LoadInCurrentTotal = calculateS1Total();
                if (LoadInCurrentTotal < total) {
                    if (LoadInCurrentTotal + Integer.parseInt(spS1HUomList.get(spS1H.getSelectedItemPosition()).getUpc())
                            <= total) {
                        int value = Integer.parseInt(etS1QtyH.getText().toString().trim());
                        value = value + 1;
                        s1HQty = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", value) ;
                        etS1QtyH.setText(s1HQty);
                        calculateS1Total();
                        calculateBalance();
                    }
                }

                }
            }
        });
        ivS1MinusL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if(weighing_item.equals("Y")){

                    if (Double.parseDouble(etS1QtyL.getText().toString().trim()) > 0) {
                        double value = Double.parseDouble(etS1QtyL.getText().toString().trim());
                        value = value - 1;
                        s1LQty = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", value) ;
                        //String.valueOf(value);
                        etS1QtyL.setText(s1LQty);
                        calculateS1TotalDb();
                        calculateBalanceDb();
                    }
                }
                else {
                if (Integer.parseInt(etS1QtyL.getText().toString().trim()) > 0) {
                    int value = Integer.parseInt(etS1QtyL.getText().toString().trim());
                    value = value - 1;
                    s1LQty = String.valueOf(value);
                    etS1QtyL.setText(s1LQty);
                    calculateS1Total();
                    calculateBalance();
                }
                }
            }
        });
        ivS1PlusL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if (weighing_item.equals("Y")) {
                    double AdjTotal = calculateS2TotalDb();
                    double total = calculateSysTotalDb() - AdjTotal;
                    double LoadInCurrentTotal = calculateS1TotalDb();
                    if (LoadInCurrentTotal < total) {
                        if (LoadInCurrentTotal + Double.parseDouble(spS1LUomList.get(spS1L.getSelectedItemPosition()).getUpc())
                                <= total) {
                            double value = Double.parseDouble(etS1QtyL.getText().toString().trim());
                            value = value + 1;
                            s1LQty = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", value) ;
                            etS1QtyL.setText(s1LQty);
                            calculateS1Total();
                            calculateBalance();
                        }
                    }
                }
                else {
                int AdjTotal = calculateS2Total();
                int total = calculateSysTotal() - AdjTotal;
                int LoadInCurrentTotal = calculateS1Total();
                if (LoadInCurrentTotal < total) {
                    if (LoadInCurrentTotal + Integer.parseInt(spS1LUomList.get(spS1L.getSelectedItemPosition()).getUpc())
                            <= total) {
                        int value = Integer.parseInt(etS1QtyL.getText().toString().trim());
                        value = value + 1;
                        s1LQty = String.valueOf(value);
                        etS1QtyL.setText(s1LQty);
                        calculateS1Total();
                        calculateBalance();
                    }
                }
            }
            }
        });
        ivS2MinusH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if(weighing_item.equals("Y")){
                    if (Double.parseDouble(etS2QtyH.getText().toString().trim()) > 0) {
                        double value = Double.parseDouble(etS2QtyH.getText().toString().trim());
                        value = value - 1;
                        if(value <= 0)
                        {
                            value=0;
                        }
                        s2HQty = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", value) ;
                        //String.valueOf(value);
                        etS2QtyH.setText(s2HQty);
                        if(Double.parseDouble(etS2QtyH.getText().toString().trim())<0)
                        {
                            etS2QtyH.setText("0");
                            s2HQty="0";
                        }
                        calculateS2TotalDb();
                        calculateS1HData(false);
                    }
                }
                else {
                if (Integer.parseInt(etS2QtyH.getText().toString().trim()) > 0) {
                    int value = Integer.parseInt(etS2QtyH.getText().toString().trim());
                    value = value - 1;

                    s2HQty = String.valueOf(value);
                    etS2QtyH.setText(s2HQty);
                    calculateS2Total();
                    calculateS1HData(false);
                }
                }
            }
        });
        ivS2PlusH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if(weighing_item.equals("Y")){

                    if(isExcessQty.equals("Y")){
                        double value = Double.parseDouble(etS2QtyH.getText().toString().trim());
                        value = value + 1;
                        s2HQty = String.valueOf(value);
                        etS2QtyH.setText(s2HQty);
                        calculateS2TotalDb();
                        calculateS1HData(false);
                    }else {
                        double total = calculateS2TotalDb();
                        if (total < calculateSysTotalDb()) {
                            if (total + Double.parseDouble(spS2HUomList.get(spS2H.getSelectedItemPosition()).getUpc())
                                    <= calculateSysTotalDb()) {
                                double value = Double.parseDouble(etS2QtyH.getText().toString().trim());
                                value = value + 1;
                                s2HQty = String.valueOf(value);
                                etS2QtyH.setText(s2HQty);
                                calculateS2TotalDb();
                                calculateS1HData(false);
                            }

                        }
                    }

                }
                else {
                if(isExcessQty.equals("Y")){
                    int value = Integer.parseInt(etS2QtyH.getText().toString().trim());
                    value = value + 1;
                    s2HQty = String.valueOf(value);
                    etS2QtyH.setText(s2HQty);
                    calculateS2Total();
                    calculateS1HData(false);
                }else {
                    int total = calculateS2Total();
                    if (total < calculateSysTotal()) {
                        if (total + Integer.parseInt(spS2HUomList.get(spS2H.getSelectedItemPosition()).getUpc())
                                <= calculateSysTotal()) {
                            int value = Integer.parseInt(etS2QtyH.getText().toString().trim());
                            value = value + 1;
                            s2HQty = String.valueOf(value);
                            etS2QtyH.setText(s2HQty);
                            calculateS2Total();
                            calculateS1HData(false);
                        }

                    }
                }
                }

            }
        });
        ivS2MinusL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if (weighing_item.equals("Y")) {
                    if (Double.parseDouble(etS2QtyL.getText().toString().trim()) > 0) {
                        double value = Double.parseDouble(etS2QtyL.getText().toString().trim());
                        value = value - 1;
                        s2LQty = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", value) ;
                        etS2QtyL.setText(s2LQty);
                        calculateS2TotalDb();
                        calculateS1HData(false);
                    }


                }
                else {
                if (Integer.parseInt(etS2QtyL.getText().toString().trim()) > 0) {
                    int value = Integer.parseInt(etS2QtyL.getText().toString().trim());
                    value = value - 1;
                    s2LQty = String.valueOf(value);
                    etS2QtyL.setText(s2LQty);
                    calculateS2Total();
                    calculateS1HData(false);
                }
            }

            }
        });
        ivS2PlusL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if(weighing_item.equals("Y")) {
                    if (isExcessQty.equals("Y")) {
                        double value = Double.parseDouble(etS2QtyL.getText().toString().trim());
                        value = value + 1;
                        if (Double.parseDouble(String.valueOf(value)) <= Double.parseDouble(sysStkLQty)) {
                            s2LQty = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", value) ;
                            etS2QtyL.setText(s2LQty);
                            calculateS2TotalDb();
                            calculateS1HData(false);
                        }
                    } else {
                        double total = calculateS2TotalDb();
                        if (total < calculateSysTotalDb()) {
                            if (total + Double.parseDouble(spS2LUomList.get(spS2L.getSelectedItemPosition()).getUpc())
                                    <= calculateSysTotalDb()) {
                                double value = Double.parseDouble(etS2QtyL.getText().toString().trim());
                                value = value + 1;
                                if (Double.parseDouble(String.valueOf(value)) <= Double.parseDouble(sysStkLQty)) {
                                    s2LQty = String.valueOf(value);
                                    etS2QtyL.setText(s2LQty);
                                    calculateS2TotalDb();
                                    calculateS1HData(false);
                                }
                            }

                        }

                    }

                }
                else {
                if (isExcessQty.equals("Y")) {
                    int value = Integer.parseInt(etS2QtyL.getText().toString().trim());
                    value = value + 1;
                    if (Double.parseDouble(String.valueOf(value)) <= Double.parseDouble(sysStkLQty)) {
                        s2LQty = String.valueOf(value);
                        etS2QtyL.setText(s2LQty);
                        calculateS2Total();
                        calculateS1HData(false);
                    }
                } else {
                    int total = calculateS2Total();
                    if (total < calculateSysTotal()) {
                        if (total + Integer.parseInt(spS2LUomList.get(spS2L.getSelectedItemPosition()).getUpc())
                                <= calculateSysTotal()) {
                            int value = Integer.parseInt(etS2QtyL.getText().toString().trim());
                            value = value + 1;
                            if (Double.parseDouble(String.valueOf(value)) <= Double.parseDouble(sysStkLQty)) {
                                s2LQty = String.valueOf(value);
                                etS2QtyL.setText(s2LQty);
                                calculateS2Total();
                                calculateS1HData(false);
                            }
                        }

                    }

                }
            }

            }
        });

//        btnConfirm.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                try {
//                    if(isExcessQty.equals("Y")){
//                        if(weighing_item.equals("Y")) {
//                            //if (calculateBalanceDb() <= 0) {
//                            String text = etS1QtyH.getText().toString();
//                            int value = Integer.parseInt(text);
//                            if (value > 0 ) {
//                                if (spReasonList.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
//                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
//                                }
//                                else{
//                                    listener.Confirm(s1HUom, s1LUom, String.format(Locale.US, "%.3f", Double.parseDouble(s1HQty)), s1LQty, s2HUom,
//                                            s2LUom, String.format(Locale.US, "%.3f", Double.parseDouble(s2HQty)), s2LQty, excessQty, Integer.parseInt(pos), Integer.parseInt(index), spReasonList.get(spReason.getSelectedItemPosition()).getId());
//                                    dismiss();
//                                }
////
//                            }
//
//                            //} else {
//                            //    Toast.makeText(mContext, "Balance quantity must be 0", Toast.LENGTH_SHORT).show();
//                            //}
//                        }
//                        else
//                        {
//                            //if (calculateBalance() <= 0) {
//                            String text = etS1QtyH.getText().toString();
//                            int value = Integer.parseInt(text);
//                            if (value > 0 ) {
//                                if (spReasonList.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
//                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
//                                }
//                                else{
//                                    listener.Confirm(s1HUom, s1LUom, s1HQty, s1LQty, s2HUom,
//                                            s2LUom, s2HQty, s2LQty, excessQty, Integer.parseInt(pos), Integer.parseInt(index), spReasonList.get(spReason.getSelectedItemPosition()).getId());
//                                    dismiss();
//                                }
////
//                            }
//                            //} else {
//                            //    Toast.makeText(mContext, "Balance quantity must be 0", Toast.LENGTH_SHORT).show();
//                            //}
//                        }
//                    }else{
//
//                        if(weighing_item.equals("Y")) {
//                            //if (calculateBalanceDb() == 0) {
//                            String text = etS1QtyH.getText().toString();
//                            double value = Double.parseDouble(text);
//                            if (value > 0 ) {
//                                if (spReasonList.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
//                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
//                                }
//                                else{
//                                    listener.Confirm(s1HUom, s1LUom, String.format(Locale.US, "%.3f", Double.parseDouble(s1HQty)), s1LQty, s2HUom,
//                                            s2LUom, String.format(Locale.US, "%.3f", Double.parseDouble(s2HQty)), s2LQty, excessQty, Integer.parseInt(pos), Integer.parseInt(index), spReasonList.get(spReason.getSelectedItemPosition()).getId());
//                                    dismiss();
//                                }
////
//                            }
//                            else{
//                                listener.Confirm(s1HUom, s1LUom, String.format(Locale.US, "%.3f", Double.parseDouble(s1HQty)), s1LQty, s2HUom,
//                                        s2LUom, String.format(Locale.US, "%.3f", Double.parseDouble(s2HQty)), s2LQty, excessQty, Integer.parseInt(pos), Integer.parseInt(index), spReasonList.get(spReason.getSelectedItemPosition()).getId());
//                                dismiss();
//                            }
//                            //} else {
//                            //    Toast.makeText(mContext, "Balance quantity must be 0", Toast.LENGTH_SHORT).show();
//                            //}
//                        }
//                        else {
//                            //if (calculateBalance() == 0) {
//                            String text = etS1QtyH.getText().toString();
//                            int value = Integer.parseInt(text);
//                            if (value > 0 ) {
//                                if (spReasonList.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
//                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
//                                }
//                                else{
//                                    listener.Confirm(s1HUom, s1LUom, s1HQty, s1LQty, s2HUom,
//                                            s2LUom, s2HQty, s2LQty, excessQty, Integer.parseInt(pos), Integer.parseInt(index), spReasonList.get(spReason.getSelectedItemPosition()).getId());
//                                    dismiss();
//                                }
////
//                            }
//                            else {
//                                listener.Confirm(s1HUom, s1LUom, s1HQty, s1LQty, s2HUom,
//                                        s2LUom, s2HQty, s2LQty, excessQty, Integer.parseInt(pos), Integer.parseInt(index), spReasonList.get(spReason.getSelectedItemPosition()).getId());
//                                dismiss();
//                            }
//                            //} else {
//                            //    Toast.makeText(mContext, "Balance quantity must be 0", Toast.LENGTH_SHORT).show();
//                            //}
//                        }
//                    }
//
//                } catch (Exception e) {
//                    showAlertDialog(getResources().getString(R.string.alert), e.getLocalizedMessage().toString(), "OK", "", "","");
//
//                }
//
//            }
//        });

        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(isDataChangeInAddNew()) {
                    if (spReasonList.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "","");
                    }
                    else {
                        String hPrice="0",lPrice="0";
                        // if (qtyValidation()) {

                        clearFocus();
                        String FinHUomName,FinLUomName;
                        FinHUomName = ItemsUOMTableAdapter.getSingleUomName(s2HUom);
                        FinLUomName = ItemsUOMTableAdapter.getSingleUomName(s2LUom);
                        if(sysStkLUom.equals(s2HUom)){
                            hPrice=lowerPrice;
                            lPrice="0.00";
                        }
                        else {
                            hPrice=higherPrice;
                            lPrice=lowerPrice;
                        }
                        if(s2LUom.equals(s1HUom)){

                            listener.confirm(itemId,s2HUom, s1HUom , "0", s1HQty, s2HUom, s2LUom, FinHUomName, FinLUomName, s2HQty, s2LQty, Integer.parseInt(pos), Integer.parseInt(index), spReasonList.get(spReason.getSelectedItemPosition()).getId(),hPrice,lPrice);

                        }
                        else{

                            listener.confirm(itemId,s1HUom, s1LUom , s1HQty, s1LQty, s2HUom, s2LUom, FinHUomName, FinLUomName, s2HQty, s2LQty, Integer.parseInt(pos), Integer.parseInt(index), spReasonList.get(spReason.getSelectedItemPosition()).getId(),hPrice,lPrice);

                        }

//                        listener.confirm(itemId,s1HUom, s1LUom , s1HQty, s1LQty, s2HUom, s2LUom, FinHUomName, FinLUomName, s2HQty, s2LQty, Integer.parseInt(pos), Integer.parseInt(index), spReasonList.get(spReason.getSelectedItemPosition()).getId(),hPrice,lPrice);

                        dismiss();
                        // }
                    }
                }
                else {
                    String hPrice="0",lPrice="0";
                    //if (qtyValidation()) {
                    if(sysStkLUom.equals(s2HUom)){
                        hPrice=lowerPrice;
                        lPrice="0.00";
                    }
                    else {
                        hPrice=higherPrice;
                        lPrice=lowerPrice;
                    }
                    clearFocus();
                    String FinHUomName,FinLUomName;
                    FinHUomName = ItemsUOMTableAdapter.getSingleUomName(s2HUom);
                    FinLUomName = ItemsUOMTableAdapter.getSingleUomName(s2LUom);

                    //listener.confirm(prd_ID, AdjHUom, AdjLUom, AdjHQty, AdjLQty, FinHUom, FinLUom, FinHUomName, FinLUomName, FinHQty, FinLQty, Integer.parseInt(pos), Integer.parseInt(index), spReasonList.get(spReason.getSelectedItemPosition()).getId());
                    listener.confirm(itemId,s1HUom, s1LUom , s1HQty, s1LQty, s2HUom, s2LUom, FinHUomName, FinLUomName, s2HQty, s2LQty, Integer.parseInt(pos), Integer.parseInt(index), spReasonList.get(spReason.getSelectedItemPosition()).getId(),hPrice,lPrice);
                    dismiss();
                    // }
                }
            }
        });


        etS1QtyH.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etS1QtyH.getText().clear();
                    isEditing = true;
                    editTextFlag = "etS1H";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if (etS1QtyH.getText().length() == 0) {
                        s1HQty = "0";
                        etS1QtyH.setText(s1HQty);
                    }
//                    calculateS1Total();
//                    calculateBalance();

                }
            }
        });
        etS1QtyH.addTextChangedListener(new TextWatcher() {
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

        etS1QtyL.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etS1QtyL.getText().clear();
                    isEditing = true;

                    editTextFlag = "etS1L";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if (etS1QtyL.getText().length() == 0) {
                        s1LQty = "0";
                        etS1QtyL.setText(s1LQty);
                    }
//                    calculateS1Total();
//                    calculateBalance();

                }
            }
        });
        etS1QtyL.addTextChangedListener(new TextWatcher() {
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

        etS2QtyH.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etS2QtyH.getText().clear();
                    isEditing = true;
                    editTextFlag = "etS2H";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if (etS2QtyH.getText().length() == 0) {
                        s2HQty = "0";
                        etS2QtyH.setText(s2HQty);
                    }
                    if(weighing_item.equals("Y")){
                        calculateS2TotalDb();

                    }
                    else {
                        calculateS2Total();
                    }
                    calculateS1HData(true);

                }
            }
        });
        etS2QtyH.addTextChangedListener(new TextWatcher() {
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

//                    if (!isNumberValid(s.toString())) {
//                        if(!weighing_item.equals("Y")) {
//                            etS2QtyH.setText("0");
//                            s2HQty = "0";
//                        }
//                    }
                    handler.postDelayed(input_finish_checker, delay);

                }
            }
        });

        etS2QtyL.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etS2QtyL.getText().clear();
                    isEditing = true;

                    editTextFlag = "etS2L";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if (etS2QtyL.getText().length() == 0) {
                        s2LQty = "0";
                        etS2QtyL.setText(s2LQty);
                    }
                    if(weighing_item.equals("Y")){
                        calculateS2TotalDb();

                    }
                    else {
                        calculateS2Total();
                    }
                    calculateS1HData(true);

                }
            }
        });
        etS2QtyL.addTextChangedListener(new TextWatcher() {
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
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {

        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) mContext)
                .isCancelable(false)
                .show();
    }

    private void setupSpS1Uom() {
        spS1HUomList.clear();

//        spAdjHUomList.addAll(uomList);
        for (int i = 0; i < uomList.size(); i++) {
            if (s2HUom.equals(uomList.get(i).getUomID()) || s2LUom.equals(uomList.get(i).getUomID())){
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(uomList.get(i).getUomID());
                data.setUomName(uomList.get(i).getUomName());
                data.setIsDefault(uomList.get(i).getIsDefault());
                data.setPrice(uomList.get(i).getPrice());
                data.setUpc(uomList.get(i).getUpc());
                spS1HUomList.add(data);
            }
        }
//        spS1HUomList.addAll(uomList);
        int Hpos = -1;
        for (int i = 0; i < spS1HUomList.size(); i++) {
            if (s1HUom.equals(spS1HUomList.get(i).getUomID())) {
                Hpos = i;
                break;
            }
        }
        spS1HAdapter = new SpinnerAdapterUOM(mContext, spS1HUomList);
        spS1H.setAdapter(spS1HAdapter);
        if (Hpos != -1) {
            spS1H.setSelection(Hpos);
        }
        spS1H.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                HCalAutoFlag = false;
                return false;
            }
        });
        spS1H.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    S1FlagH = true;
                    spS1H.performClick();
                } else {
                    S1FlagH = false;
                }
            }
        });
        spS1H.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (!S1FlagH) {
                    etS1QtyH.setText(s1HQty);
                } else {

                    if (HCalAutoFlag) {
                        HCalAutoFlag = false;
                    } else {
                        s1HQty = "0";
                        s1HUom = "0";
                        etS1QtyH.setText(s1HQty);
                        s1LQty = "0";
                        s1LUom = "0";
                    }


                }
                s1HUom = spS1HUomList.get(position).getUomID();
                if(weighing_item.equals("Y")){
                    calculateS1TotalDb();
                    calculateBalanceDb();
                }
                else {
                    calculateS1Total();
                    calculateBalance();
                }
                //lower
                int spLPos = getOffloadLUomList();
                if (spS1LUomList.size() == 0) {
                    s1LQty = "0";
                    s1LUom = "0";
                    etS1QtyL.setText(s1LQty);
                    disableView(relS1LParent);
                } else {
                    enableViewLower(relS1LParent);
                    calculateS1LData();
//
                }
                spS1LAdapter = new SpinnerAdapterUOM(mContext, spS1LUomList);
                spS1L.setAdapter(spS1LAdapter);


//                if (LCalAutoFlag) {
//                    calculateS1LData();
//                    LCalAutoFlag = false;
//
//                } else {
                if (spLPos != -1) {
                    spS1L.setSelection(spLPos);
                }
                //}


            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

//        spS1L.setOnFocusChangeListener(new View.OnFocusChangeListener() {
//            @Override
//            public void onFocusChange(View v, boolean hasFocus) {
//                if (hasFocus) {
//                    S1FlagL = true;
//                //    spS1L.performClick();
//                } else {
//                    S1FlagL = false;
//                }
//            }
//        });

//        spS1L.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                if (S1FlagL) {
//                    s1LQty = "0";
//                }
//                etS1QtyL.setText(s1LQty);
//                s1LUom = spS1LUomList.get(position).getUomID();
//                if(weighing_item.equals("Y")) {
//                    calculateS1TotalDb();
//                    calculateBalanceDb();
//                }
//                else {
//                    calculateS1Total();
//                    calculateBalance();
//                }
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//
//            }
//        });
    }

    public interface DeliveryDetailsFragmentListener {
        void confirm(String prd_ID,String adjHUom,String adjLUom,String adjHQty,String adjLQty,String LoadInHUom,String LoadInLUom,
                     String LoadInHUomName, String LoadInLUomName,String LoadInHQty,String LoadInLQty,int pos,int index,
                     String reasonId,String higherPrice,String lowerPrice);
    }

    private void setupSpS2Uom() {
        spS2HUomList.clear();

//        spLoadInHUomList.addAll(uomList);
        int pos = -1;

        for (int i = 0; i < uomList.size(); i++) {
            if (s2HUom.equals(uomList.get(i).getUomID()) || s2LUom.equals(uomList.get(i).getUomID())){
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(uomList.get(i).getUomID());
                data.setUomName(uomList.get(i).getUomName());
                data.setIsDefault(uomList.get(i).getIsDefault());
                data.setPrice(uomList.get(i).getPrice());
                data.setUpc(uomList.get(i).getUpc());
                spS2HUomList.add(data);
            }
        }
//        spS2HUomList.addAll(uomList);
        int Hpos = -1;
        for (int i = 0; i < spS2HUomList.size(); i++) {
            if (s2HUom.equals(spS2HUomList.get(i).getUomID())) {
                Hpos = i;
            }
        }
        spS2HAdapter = new SpinnerAdapterUOM(mContext, spS2HUomList);
        spS2H.setAdapter(spS2HAdapter);
        if (Hpos != -1) {
            spS2H.setSelection(Hpos);
        }

        spS2H.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    S2FlagH = true;
                    HCalAutoFlag = false;
                    LCalAutoFlag = false;
                 //   spS2H.performClick();
                } else {
                    S2FlagH = false;
                }
            }
        });
        spS2H.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (!S2FlagH) {
                    etS2QtyH.setText(s2HQty);
                } else {

                    if (HCalAutoFlag) {
                        etS2QtyH.setText(s2HQty);
                        HCalAutoFlag = false;
                    } else {
                        s2HQty = "0";
                        s2HUom = "0";
                        etS2QtyH.setText(s2HQty);
                        s2LQty = "0";
                        s2LUom = "0";
                        etS2QtyL.setText(s2LQty);
                    }


                }
                s2HUom = spS2HUomList.get(position).getUomID();

                //lower
                int spLPos = getAdjLUomList();
                if (spS2LUomList.size() == 0) {
                    s2LQty = "0";
                    s2LUom = "0";
                    etS2QtyL.setText(s2LQty);
                    disableView(relS2LParent);
                } else {
                    enableViewLower(relS2LParent);
                }
                spS2LAdapter = new SpinnerAdapterUOM(mContext, spS2LUomList);

                spS2L.setAdapter(spS2LAdapter);
                if (spLPos != -1) {
                    spS2L.setSelection(spLPos);
                }
                if (spS2LUomList.size() == 0) {
                    if(weighing_item.equals("Y")) {
                        calculateS2TotalDb();
                        calculateS1HData(false);
                        calculateBalanceDb();
                    }
                    else
                    {
                        calculateS2Total();
                        calculateS1HData(false);
                        calculateBalance();
                    }
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        spS2L.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    S2FlagL = true;
                    HCalAutoFlag = false;
                    LCalAutoFlag = false;
                   // spS2L.performClick();
                } else {
                    S2FlagL = false;
                }
            }
        });

        spS2L.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (S2FlagL) {
                    s2LQty = "0";
                    etS2QtyL.setText(s2LQty);
                } else {
                    if (LCalAutoFlag) {
                        etS2QtyL.setText(s2LQty);
                        LCalAutoFlag = false;
                    } else {
                        etS2QtyL.setText(s2LQty);
                    }
                }
                s2LUom = spS2LUomList.get(position).getUomID();
                if(weighing_item.equals("Y")) {
                    calculateS2TotalDb();
                    calculateS1HData(false);
                    calculateBalanceDb();
                }
                else
                {
                    calculateS2Total();
                    calculateS1HData(false);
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
        spS1LUomList.clear();
        if(weighing_item.equals("Y")){
            double HUpc = Double.parseDouble(spS1HUomList.get(spS1H.getSelectedItemPosition()).getUpc());
            for (int i = 0; i < uomList.size(); i++) {
                if (s2HUom.equals(uomList.get(i).getUomID()) || s2LUom.equals(uomList.get(i).getUomID())) {
                    if (Double.parseDouble(uomList.get(i).getUpc()) < HUpc) {
                        spS1LUomList.add(uomList.get(i));
                    }
                }
            }
        }
        else {
            int HUpc = Integer.valueOf(spS1HUomList.get(spS1H.getSelectedItemPosition()).getUpc());
            for (int i = 0; i < uomList.size(); i++) {
                if (s2HUom.equals(uomList.get(i).getUomID()) || s2LUom.equals(uomList.get(i).getUomID())) {
                    if (Integer.parseInt(uomList.get(i).getUpc()) < HUpc) {
                        spS1LUomList.add(uomList.get(i));
                    }
                }
            }
        }
        for (int i = 0; i < spS1LUomList.size(); i++) {
            if (spS1LUomList.get(i).getUomID().equals(s1LUom)) {
                pos = i;
            }
        }
        return pos;
    }

    public int getAdjLUomList() {
        int pos = -1;
        spS2LUomList.clear();
        if(weighing_item.equals("Y")) {
            double HUpc = Double.parseDouble(spS2HUomList.get(spS2H.getSelectedItemPosition()).getUpc());
            for (int i = 0; i < uomList.size(); i++) {
                if (s2HUom.equals(uomList.get(i).getUomID()) || s2LUom.equals(uomList.get(i).getUomID())) {
                    if (Double.parseDouble(uomList.get(i).getUpc()) < HUpc) {
                        spS2LUomList.add(uomList.get(i));
                    }
                }
            }
        }
        else {
            int HUpc = Integer.valueOf(spS2HUomList.get(spS2H.getSelectedItemPosition()).getUpc());
            for (int i = 0; i < uomList.size(); i++) {
                if (s2HUom.equals(uomList.get(i).getUomID()) || s2LUom.equals(uomList.get(i).getUomID())) {
                    if (Integer.parseInt(uomList.get(i).getUpc()) < HUpc) {
                        spS2LUomList.add(uomList.get(i));
                    }
                }
            }
        }
        for (int i = 0; i < spS2LUomList.size(); i++) {
            if (spS2LUomList.get(i).getUomID().equals(s2LUom)) {
                pos = i;
            }
        }
        return pos;
    }

    private void clearFocus() {
        etS1QtyH.clearFocus();
        etS1QtyL.clearFocus();
        etS2QtyH.clearFocus();
        etS2QtyL.clearFocus();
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
    private void enableViewLower(ViewGroup layout) {
        layout.setAlpha(1f);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(true);
            child.setClickable(true);
            if (child instanceof ViewGroup)
                enableViewLower((ViewGroup) child);
        }
        spS2L.setEnabled(false);
        spS2L.setClickable(false);
        spS2H.setEnabled(false);
        spS2H.setClickable(false);
        spS1L.setEnabled(false);
        spS1L.setClickable(false);
        spS1H.setEnabled(false);
        spS1H.setClickable(false);
    }

    //calculation

    public int calculateSysTotal() {

        int systotal = 0;
        try {
            systotal = (Integer.parseInt(sysStkHQty) * Integer.parseInt(getUpc(sysStkHUom))) +
                    (Integer.parseInt(sysStkLQty) * Integer.parseInt(getUpc(sysStkLUom)));

        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), e.getLocalizedMessage().toString(), "OK", "", "","");
        }
        return systotal;
    }
    public double calculateSysTotalDb() {

        double systotal = 0;
        try {
            systotal = (Double.parseDouble(sysStkHQty) * Double.parseDouble(getUpc(sysStkHUom))) +
                    (Double.parseDouble(sysStkLQty) * Double.parseDouble(getUpc(sysStkLUom)));

        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), e.getLocalizedMessage().toString(), "OK", "", "","");
        }
        return systotal;
    }

    private int calculateS1Total() {
        int Total = 0;
        try {
            if (spS1LUomList.size() == 0) {
                Total = Integer.parseInt(spS1HUomList.get(spS1H.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etS1QtyH.getText().toString().trim());

            } else {
                Total = Integer.parseInt(spS1HUomList.get(spS1H.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etS1QtyH.getText().toString().trim()) +
                        Integer.parseInt(spS1LUomList.get(spS1L.getSelectedItemPosition()).getUpc()) *
                                Integer.parseInt(etS1QtyL.getText().toString().trim());

            }

        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), e.getLocalizedMessage().toString(), "OK", "", "","");
        }
        //tvS1Total.setText(Total + " Pc");
        tvS1Total.setText( Total + RouteItemsSelUOMTableAdapter.getMinUom(itemId));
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

    private double calculateS1TotalDb() {
        double Total = 0;
        try {
            if (spS1LUomList.size() == 0) {
                Total = Double.parseDouble(spS1HUomList.get(spS1H.getSelectedItemPosition()).getUpc())
                        * Double.parseDouble(etS1QtyH.getText().toString().trim());

            } else {
                Total = Double.parseDouble(spS1HUomList.get(spS1H.getSelectedItemPosition()).getUpc())
                        * Double.parseDouble(etS1QtyH.getText().toString().trim()) +
                        Double.parseDouble(spS1LUomList.get(spS1L.getSelectedItemPosition()).getUpc()) *
                                Double.parseDouble(etS1QtyL.getText().toString().trim());

            }

        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), e.getLocalizedMessage().toString(), "OK", "", "","");
        }
        //tvS1Total.setText(Total + " Pc");
        tvS1Total.setText(String.format(Locale.US, "%.3f", Total) + RouteItemsSelUOMTableAdapter.getMinUom(itemId));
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

    private int calculateS2Total() {
        int Total = 0;
        try {
            if (spS2LUomList.size() == 0) {
                Total = Integer.parseInt(spS2HUomList.get(spS2H.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etS2QtyH.getText().toString().trim());

            } else {
                Total = Integer.parseInt(spS2HUomList.get(spS2H.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etS2QtyH.getText().toString().trim()) +
                        Integer.parseInt(spS2LUomList.get(spS2L.getSelectedItemPosition()).getUpc()) *
                                Integer.parseInt(etS2QtyL.getText().toString().trim());

            }

        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), e.getLocalizedMessage().toString(), "OK", "", "","");
        }
        // tvS2Total.setText(Total + " Pc");
        tvS2Total.setText(Total + RouteItemsSelUOMTableAdapter.getMinUom(itemId) );

        return Total;
    }
    private double calculateS2TotalDb() {
        double Total = 0;
        try {
            if (spS2LUomList.size() == 0) {
                Total = Double.parseDouble(spS2HUomList.get(spS2H.getSelectedItemPosition()).getUpc())
                        *  Double.parseDouble(etS2QtyH.getText().toString().trim());

            } else {
                Total =  Double.parseDouble(spS2HUomList.get(spS2H.getSelectedItemPosition()).getUpc())
                        *  Double.parseDouble(etS2QtyH.getText().toString().trim()) +
                        Double.parseDouble(spS2LUomList.get(spS2L.getSelectedItemPosition()).getUpc()) *
                                Double.parseDouble(etS2QtyL.getText().toString().trim());

            }

        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), e.getLocalizedMessage().toString(), "OK", "", "","");
        }
        // tvS2Total.setText(Total + " Pc");
        tvS2Total.setText(String.format(Locale.US, "%.3f", Total) + RouteItemsSelUOMTableAdapter.getMinUom(itemId) );

        return Total;
    }

    private int calculateBalance() {

        int total1 = calculateS2Total();
        if(isExcessQty.equals("Y")){
            if (total1 >= calculateSysTotal()) {
                toggleS1Section(false);
            } else {
                toggleS1Section(true);
            }
        }
        int total2 = total1 + calculateS1Total();
        int bal = calculateSysTotal() - total2;

        if (bal < 0) {
            tvBalance.setText("0 ("+RouteItemsSelUOMTableAdapter.getMinUom(itemId)+ ")");
        } else {
            //tvBalance.setText(bal + " Pc");
            tvBalance.setText(bal +" "+RouteItemsSelUOMTableAdapter.getMinUom(itemId) );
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
            excessQty = "0";
        } else {
            excessQty = "0";
        }

        return bal;
    }
    private double calculateBalanceDb() {

        double total1 = calculateS2TotalDb();
        if(isExcessQty.equals("Y")){
            if (total1 >= calculateSysTotalDb()) {
                toggleS1Section(false);
            } else {
                toggleS1Section(true);
            }
        }
        double total2 = total1 + calculateS1TotalDb();
        double bal = calculateSysTotalDb() - total2;

        if (bal < 0) {
            tvBalance.setText("0 ("+RouteItemsSelUOMTableAdapter.getMinUom(itemId)+ ")");
        } else {
            //tvBalance.setText(bal + " Pc");
            tvBalance.setText(bal +" "+RouteItemsSelUOMTableAdapter.getMinUom(itemId) );
        }

        if (bal <= 0) {
            ConfirmBtnToggle(true);
        } else {
            ConfirmBtnToggle(false);
        }

        if (bal < 0) {
            double b = bal;
            b = -b;
            excessQty = String.valueOf(b);
        } else if (bal == 0) {
            excessQty = "0";
        } else {
            excessQty = "0";
        }

        return bal;
    }
    public void toggleS1Section(boolean isEnable) {

        if (isEnable) {
            enableViewLower(relS1Parent);

        } else {
            s1HQty = "0";
            etS1QtyH.setText(s1HQty);
            s1LQty = "0";
            etS1QtyL.setText(s1LQty);
            calculateS1Total();
            disableView(relS1Parent);
        }


    }
    private Runnable input_finish_checker = new Runnable() {
        public void run() {
            if (System.currentTimeMillis() > (last_text_edit_time + delay - 500)) {
                switch (editTextFlag) {
                    case "etS1H": {
                        if(weighing_item.equals("Y")) {
                            if (etS1QtyH.getText().length() > 0) {
                                double lowerTotalQty = 0;
                                if (spS1LUomList.size() != 0) {
                                    lowerTotalQty = Double.parseDouble(etS1QtyL.getText().toString().trim()) *
                                            Double.parseDouble(spS1LUomList.get(spS1L.getSelectedItemPosition()).getUpc());
                                }
                                double balanceTotal = calculateSysTotalDb() - (lowerTotalQty + calculateS2TotalDb());
                                double balanceHTotal = balanceTotal / Double.parseDouble(spS1HUomList.get(spS1H.getSelectedItemPosition()).getUpc());
                                if (Double.parseDouble(etS1QtyH.getText().toString().trim()) >= balanceHTotal) {
                                    s1HQty = String.valueOf(balanceHTotal);
                                    etS1QtyH.setText(s1HQty);
                                } else {
                                    s1HQty = etS1QtyH.getText().toString().trim();
                                }
                            } else {
                                s1HQty = "0";
                                etS1QtyH.setText(s1HQty);
                            }

                            calculateS1TotalDb();
                            calculateBalanceDb();
                            etS1QtyH.setSelection(etS1QtyH.getText().length());
                        }
                        else
                        {
                            if (etS1QtyH.getText().length() > 0) {
                                int lowerTotalQty = 0;
                                if (spS1LUomList.size() != 0) {
                                    lowerTotalQty = Integer.parseInt(etS1QtyL.getText().toString().trim()) *
                                            Integer.parseInt(spS1LUomList.get(spS1L.getSelectedItemPosition()).getUpc());
                                }
                                int balanceTotal = calculateSysTotal() - (lowerTotalQty + calculateS2Total());
                                int balanceHTotal = balanceTotal / Integer.parseInt(spS1HUomList.get(spS1H.getSelectedItemPosition()).getUpc());
                                if (Integer.parseInt(etS1QtyH.getText().toString().trim()) >= balanceHTotal) {
                                    s1HQty = String.valueOf(balanceHTotal);
                                    etS1QtyH.setText(s1HQty);
                                } else {
                                    s1HQty = etS1QtyH.getText().toString().trim();
                                }
                            } else {
                                s1HQty = "0";
                                etS1QtyH.setText(s1HQty);
                            }

                            calculateS1Total();
                            calculateBalance();
                            etS1QtyH.setSelection(etS1QtyH.getText().length());
                        }
                        break;
                    }

                    case "etS1L": {

                        if(weighing_item.equals("Y")) {
                            if (etS1QtyL.getText().length() > 0) {

                                double higherTotalQty = Double.parseDouble(etS1QtyH.getText().toString().trim()) *
                                        Double.parseDouble(spS1HUomList.get(spS1H.getSelectedItemPosition()).getUpc());

                                double balanceTotal = calculateSysTotalDb() - (higherTotalQty + calculateS2TotalDb());
                                double balanceHTotal = balanceTotal / Double.parseDouble(spS1LUomList.get(spS1L.getSelectedItemPosition()).getUpc());
                                if (Double.parseDouble(etS1QtyL.getText().toString().trim()) >= balanceHTotal) {
                                    s1LQty = String.valueOf(balanceHTotal);
                                    etS1QtyL.setText(s1LQty);
                                } else {
                                    s1LQty = etS1QtyL.getText().toString().trim();
                                }
                            } else {
                                s1LQty = "0";
                                etS1QtyL.setText(s1LQty);
                            }

                            calculateS1TotalDb();
                            calculateBalanceDb();
                            etS1QtyL.setSelection(etS1QtyL.getText().length());
                        }
                        else
                        {
                            if (etS1QtyL.getText().length() > 0) {

                                int higherTotalQty = Integer.parseInt(etS1QtyH.getText().toString().trim()) *
                                        Integer.parseInt(spS1HUomList.get(spS1H.getSelectedItemPosition()).getUpc());

                                int balanceTotal = calculateSysTotal() - (higherTotalQty + calculateS2Total());
                                int balanceHTotal = balanceTotal / Integer.parseInt(spS1LUomList.get(spS1L.getSelectedItemPosition()).getUpc());
                                if (Integer.parseInt(etS1QtyL.getText().toString().trim()) >= balanceHTotal) {
                                    s1LQty = String.valueOf(balanceHTotal);
                                    etS1QtyL.setText(s1LQty);
                                } else {
                                    s1LQty = etS1QtyL.getText().toString().trim();
                                }
                            } else {
                                s1LQty = "0";
                                etS1QtyL.setText(s1LQty);
                            }

                            calculateS1Total();
                            calculateBalance();
                            etS1QtyL.setSelection(etS1QtyL.getText().length());
                        }
                        break;
                    }

                    case "etS2H": {
                        if(weighing_item.equals("Y")) {
                                if (etS2QtyH.getText().length() > 0) {
                                    if (isExcessQty.equals("Y")) {
                                        s2HQty = etS2QtyH.getText().toString().trim();
                                    } else {

                                        double lowerTotalQty = 0;
                                        if (spS2LUomList.size() != 0) {
                                            lowerTotalQty = Double.parseDouble(etS2QtyL.getText().toString().trim()) *
                                                    Double.parseDouble(spS2LUomList.get(spS2L.getSelectedItemPosition()).getUpc());
                                        }
//                                    int balanceTotal = calculateSysTotal() - (lowerTotalQty + calculateS1Total());
                                        double balanceTotal = calculateSysTotalDb() - lowerTotalQty ;
                                        double balanceHTotal = balanceTotal / Double.parseDouble(spS2HUomList.get(spS2H.getSelectedItemPosition()).getUpc());
                                        if (Double.parseDouble(etS2QtyH.getText().toString().trim()) >= balanceHTotal) {
                                            s2HQty = String.valueOf(balanceHTotal);
                                            etS2QtyH.setText(s2HQty);
                                        } else {
                                            s2HQty = etS2QtyH.getText().toString().trim();
                                        }
                                    }

                                } else {
                                    s2HQty = "0";
                                    etS2QtyH.setText(s2HQty);
                                }
                                //}
                            calculateS2TotalDb();
                            calculateS1HData(true);
                            etS2QtyH.setSelection(etS2QtyH.getText().length());
                        }
                        else
                        {
                            if (etS2QtyH.getText().toString().contains(".")) {
                                etS2QtyH.setText("0");
                                etS2QtyH.setSelection(etS2QtyH.getText().length());
                            } else {

//                            if (!isNumberValid(etS2QtyH.getText().toString())) {
//                                s2HQty = "0";
//                                etS2QtyH.setText(s2HQty);
//                            }
//                            else {
                                if (etS2QtyH.getText().length() > 0) {
                                    if (isExcessQty.equals("Y")) {
                                        s2HQty = etS2QtyH.getText().toString().trim();
                                    } else {

                                        int lowerTotalQty = 0;
                                        if (spS2LUomList.size() != 0) {
                                            lowerTotalQty = Integer.parseInt(etS2QtyL.getText().toString().trim()) *
                                                    Integer.parseInt(spS2LUomList.get(spS2L.getSelectedItemPosition()).getUpc());
                                        }
//                                    int balanceTotal = calculateSysTotal() - (lowerTotalQty + calculateS1Total());
                                        int balanceTotal = calculateSysTotal() - lowerTotalQty ;
                                        int balanceHTotal = balanceTotal / Integer.parseInt(spS2HUomList.get(spS2H.getSelectedItemPosition()).getUpc());
                                        if (Integer.parseInt(etS2QtyH.getText().toString().trim()) >= balanceHTotal) {
                                            s2HQty = String.valueOf(balanceHTotal);
                                            etS2QtyH.setText(s2HQty);
                                        } else {
                                            s2HQty = etS2QtyH.getText().toString().trim();
                                        }
                                    }

                                } else {
                                    s2HQty = "0";
                                    etS2QtyH.setText(s2HQty);
                                }
                                //}
                            }
                            calculateS2Total();
                            calculateS1HData(true);
                            etS2QtyH.setSelection(etS2QtyH.getText().length());
                        }
                        break;
                    }

                    case "etS2L": {
                        if(weighing_item.equals("Y")) {

                            if (etS2QtyL.getText().length() > 0) {
                                if (isExcessQty.equals("Y")) {
                                    s2LQty = etS2QtyL.getText().toString().trim();
                                } else {
                                    double higherTotalQty = Double.parseDouble(etS2QtyH.getText().toString().trim()) *
                                            Double.parseDouble(spS2HUomList.get(spS2H.getSelectedItemPosition()).getUpc());

                                    double balanceTotal = calculateSysTotalDb()- (higherTotalQty + calculateS1TotalDb());
                                    double balanceHTotal = balanceTotal / Double.parseDouble(spS2LUomList.get(spS2L.getSelectedItemPosition()).getUpc());
                                    if (Double.parseDouble(etS2QtyL.getText().toString().trim()) >= balanceHTotal) {
                                        s2LQty = String.valueOf(balanceHTotal);
                                        etS2QtyL.setText(s2LQty);
                                    } else {
                                        s2LQty = etS2QtyL.getText().toString().trim();
                                    }
                                }

                            } else {
                                s2LQty = "0";
                                etS2QtyL.setText(s2LQty);
                            }

                            calculateS2TotalDb();
                            calculateS1HData(true);
                            etS2QtyL.setSelection(etS2QtyL.getText().length());
                        }
                        else
                        {

                            if (etS2QtyL.getText().length() > 0) {
                                if (isExcessQty.equals("Y")) {
                                    s2LQty = etS2QtyL.getText().toString().trim();
                                } else {
                                    int higherTotalQty = Integer.parseInt(etS2QtyH.getText().toString().trim()) *
                                            Integer.parseInt(spS2HUomList.get(spS2H.getSelectedItemPosition()).getUpc());

                                    int balanceTotal = calculateSysTotal()- (higherTotalQty + calculateS1Total());
                                    int balanceHTotal = balanceTotal / Integer.parseInt(spS2LUomList.get(spS2L.getSelectedItemPosition()).getUpc());
                                    if (Integer.parseInt(etS2QtyL.getText().toString().trim()) >= balanceHTotal) {
                                        s2LQty = String.valueOf(balanceHTotal);
                                        etS2QtyL.setText(s2LQty);
                                    } else {
                                        s2LQty = etS2QtyL.getText().toString().trim();
                                    }
                                }

                            } else {
                                s2LQty = "0";
                                etS2QtyL.setText(s2LQty);
                            }

                            calculateS2Total();
                            calculateS1HData(true);
                            etS2QtyL.setSelection(etS2QtyL.getText().length());
                        }
                        break;
                    }


                }

            }
        }
    };

    public String getUpc(String UomID) {
        String upc = "0";
        for (int i = 0; i < uomList.size(); i++) {
            if (UomID.equals(uomList.get(i).getUomID())) {
                upc = uomList.get(i).getUpc();
            }
        }
        return upc;
    }

    private void ConfirmBtnToggle(boolean flag){
        // if(flag){
        btnConfirm.setEnabled(true);
        btnConfirm.setAlpha(1f);
//        }else{
//            btnConfirm.setEnabled(false);
//            btnConfirm.setAlpha(0.5f);
//        }

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }


    public interface LoadOutFragmentListener {

        void Confirm (String s1HUom, String s1LUom,String s1HQty,String s1LQty, String s2HUom,
                      String s2LUom,String s2HQty,String s2LQty,String excessQty, int pos,int index,String reasonId);

    }

    public Boolean isDataChangeInAddNew() {
        //if (Double.parseDouble(etAdjHQty.getText().toString()) > 0) {
        if (Double.parseDouble(etS1QtyH.getText().toString()) > 0 || Double.parseDouble(etS1QtyL.getText().toString()) > 0) {
            return true;
        }
        else {
            return false;
        }
    }






    public void calculateS1HData(boolean autoFlag) {
        if(weighing_item.equals("Y"))
        {

            double currentTotal = calculateSysTotalDb() - calculateS2TotalDb();


            for (int i = 0; i < spS1HUomList.size(); i++) {
                if (currentTotal / Double.parseDouble(spS1HUomList.get(i).getUpc()) != 0) {
                    s1HQty =String.format(Locale.US, "%.3f", currentTotal / Double.parseDouble(spS1HUomList.get(i).getUpc())) ;

                    // String.valueOf(currentTotal / Double.parseDouble(spS1HUomList.get(i).getUpc()));
                    s1HUom = spS1HUomList.get(i).getUomID();
                    HCalAutoFlag = autoFlag;
                    LCalAutoFlag = autoFlag;
                    etS1QtyH.setText(s1HQty);
                    spS1H.setSelection(i);
                    break;
                } else {
                    if (currentTotal == 0) {
                        s1HQty = String.format(Locale.US, "%.3f", currentTotal / Double.parseDouble(spS1HUomList.get(i).getUpc())) ;
//                        String.valueOf(currentTotal / Double.parseDouble(spS1HUomList.get(i).getUpc()));
                        s1HUom = "0";
                        etS1QtyH.setText(s1HQty);
                        spS1H.setSelection(0);
                    }
                }
            }
            calculateS1LData();

        }
        else {
            int currentTotal = calculateSysTotal() - calculateS2Total();


            for (int i = 0; i < spS1HUomList.size(); i++) {
                if (currentTotal / Integer.parseInt(spS1HUomList.get(i).getUpc()) != 0) {
                    s1HQty = String.valueOf(currentTotal / Integer.parseInt(spS1HUomList.get(i).getUpc()));
                        s1HUom = spS1HUomList.get(i).getUomID();
                        HCalAutoFlag = autoFlag;
                        LCalAutoFlag = autoFlag;
                        etS1QtyH.setText(s1HQty);
                        spS1H.setSelection(i);
                        break;


                } else {
                    if (currentTotal == 0) {
                        s1HQty = String.valueOf(currentTotal / Integer.parseInt(spS1HUomList.get(i).getUpc()));
                        s1HUom = "0";
                        etS1QtyH.setText(s1HQty);
                        spS1H.setSelection(0);
                    }
                }
            }
            calculateS1LData();
        }
    }

    public void calculateS1LData() {
        if(weighing_item.equals("Y")){
            double currentTotal = calculateSysTotalDb() - calculateS2TotalDb();


            double loadInBalance = currentTotal - ((Double.parseDouble(spS1HUomList.get(spS1H.getSelectedItemPosition()).getUpc()) *
                    Double.parseDouble(etS1QtyH.getText().toString().trim())));

            for (int i = 0; i < spS1LUomList.size(); i++) {

                if (loadInBalance % Double.parseDouble(spS1LUomList.get(i).getUpc()) == 0) {
                    s1LQty =String.format(Locale.US, "%.3f", loadInBalance / Double.parseDouble(spS1LUomList.get(i).getUpc())) ;

                    // String.valueOf(loadInBalance / Double.parseDouble(spS1LUomList.get(i).getUpc()));

                        etS1QtyL.setText(s1LQty);
                        s1LUom = spS1LUomList.get(i).getUomID();
                        spS1L.setSelection(i);
                        break;
                }

            }

            calculateS1TotalDb();
            calculateBalanceDb();
        }
        else {
            int currentTotal = calculateSysTotal() - calculateS2Total();
            for (int j = 0; j < spS1LUomList.size(); j++) {
                int loadInBalance = currentTotal - ((Integer.parseInt(spS1HUomList.get(spS1H.getSelectedItemPosition()).getUpc()) *
                        Integer.parseInt(etS1QtyH.getText().toString().trim())));
                if (loadInBalance % Integer.parseInt(spS1LUomList.get(j).getUpc()) == 0) {
                    s1LQty = String.valueOf(loadInBalance / Integer.parseInt(spS1LUomList.get(j).getUpc()));
                    etS1QtyL.setText(s1LQty);
                    s1LUom = spS1LUomList.get(j).getUomID();
                    spS1L.setSelection(j);
//                    break;
                }

            }
//            if(Double.parseDouble(etS2QtyL.getText().toString())==1){
//              double adjQty = 0.0;
//              if(Double.parseDouble(etS1QtyL.getText().toString()) == 0 && Double.parseDouble(etS2QtyL.getText().toString()) == 1){
//                  adjQty = Double.parseDouble(etS2QtyL.getText().toString());
//              }
//
//            }

            calculateS1Total();
            calculateBalance();
        }
    }

    public boolean isNumberValid(String number) {

        return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");
    }
}