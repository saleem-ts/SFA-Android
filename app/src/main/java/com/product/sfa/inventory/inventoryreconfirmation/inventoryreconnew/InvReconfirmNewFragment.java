package com.product.sfa.inventory.inventoryreconfirmation.inventoryreconnew;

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
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.DialogFragment;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutListener;
import com.product.sfa.inventory.loadin.DecimalDigitsInputFilter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationNewItemAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Locale;

public class InvReconfirmNewFragment extends DialogFragment implements CustomAlertDialog.OnAlertButtonClickListeners{
    String ItemID, ItemName, ItemCode, currHQty, currLQty,
            currHUom, currLUom, phyHQty, phyLQty, phyHUom,
            phyLUom, descHQty, descLQty, descHUom, descLUom;

    String pos, index,spec,NewlyAdded;
    String excess = "N";

    Context mContext;
    View view;
    TextView tvPrdCode, tvPrdName, tvCurrStkHUom, tvCurrStkLUom, tvCurrStkHQty, tvCurrStkLQty, tvCurrStkTotal;
    TextView tvDescHUom, tvDescHQty, tvDescLUom, tvDescLQty, tvBalanceTotal;
    EditText etPhyHQty, etPhyLQty;
    Spinner spPhyHUom, spPhyLUom;
    TextView tvPhyStkTotal;
    RelativeLayout rlPhyHPlus, rlPhyLPlus, rlPhyHMinus, rlPhyLMinus,rlBal,rlCurr,rl_header_cancel;
    LinearLayout rel_LPhysicalUomParent,ll_right_qty,ll_left_qty,ll_lower_uom,ll_qty_section;
    ImageView iv_divider;
    TextView btnConfirm;
    LanguageManager languageManager;

    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spPhysicalHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spPhysicalLUomList = new ArrayList<>();


    SpinnerAdapterUOM spPhysicalHUomAdapter;
    SpinnerAdapterUOM spPhysicalLUomAdapter;


    TransferOutListener listener;
    Handler handler = new Handler();
    long last_text_edit_time = 0;
    long delay = 700;
    boolean runOneTime = false;


    boolean adjFlagH = false;
    boolean adjFlagL = false;
    boolean loadInHCalAutoFlag = false;
    boolean loadInLCalAutoFlag = false;
    boolean isEditing = false;
    String editTextFlag = "",weighingItem="",NonVanStk="",uomId;
    int totalQty = 0,totalQtyLower=0;
    Double totalQtyDb = 0.0,totalQtyLowerDb=0.0;
    String huomVal = "",luomVal="",huomTotalVal="",luomTotalVal="";
    TextView tvHUomName,tvLowerUomName,tvHUomQty,tvLuomQty;

    ImageView imgLPlus,imgLMinus;
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        ItemsUOMTableAdapter.init(context);
        RouteItemsSelUOMTableAdapter.init(mContext);
        this.mContext = context;
        listener = (TransferOutListener) context;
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

        view = inflater.inflate(R.layout.fragment_inv_reconfirm_new, container, false);
//        try{
        InvReconfirmationNewItemAdapter.init(mContext);
        ItemsUOMTableAdapter.init(mContext);
        RouteItemsSelUOMTableAdapter.init(mContext);
        RouteItemsTableAdapter.init(mContext);
        getIntentData();
        cast(view);
        initData();
        action();
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
        return view;
    }

    private void
    getIntentData() {

        ItemID = getArguments().getString("ItemID");
        ItemName = getArguments().getString("ItemName");
        ItemCode = getArguments().getString("ItemCode");
        currHQty = getArguments().getString("currHQty");
        currLQty = getArguments().getString("currLQty");
        currHUom = getArguments().getString("currHUom");
        currLUom = getArguments().getString("currLUom");
        phyHQty = getArguments().getString("phyHQty");
        phyLQty = getArguments().getString("phyLQty");
        phyHUom = getArguments().getString("phyHUom");
        phyLUom = getArguments().getString("phyLUom");
        descHQty = getArguments().getString("descHQty");
        descLQty = getArguments().getString("descLQty");
        descHUom = getArguments().getString("descHUom");
        descLUom = getArguments().getString("descLUom");
        index = getArguments().getString("index");
        pos = getArguments().getString("pos");
        spec = getArguments().getString("spec");
        NewlyAdded = getArguments().getString("NewlyAdded");
        weighingItem = getArguments().getString("weighingItem");
        NonVanStk = getArguments().getString("NonVanStk");

    }

    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
    }

    private void cast(View view) {

        tvPrdCode = view.findViewById(R.id.tv_item_code_transfer_out_fragment);
        tvPrdName = view.findViewById(R.id.tv_item_name_transfer_out_fragment);
        tvCurrStkHUom = view.findViewById(R.id.tv_case_curr_stk_transfer_out_fragment);
        tvCurrStkLUom = view.findViewById(R.id.tv_pc_curr_stk_transfer_out_fragment);
        tvCurrStkHQty = view.findViewById(R.id.tv_case_price_curr_stk_transfer_out_fragment);
        tvCurrStkLQty = view.findViewById(R.id.tv_pc_price_pc_stk_transfer_out_fragment);
        tvCurrStkTotal = view.findViewById(R.id.tv_case_transfer_out_fragment);
        spPhyHUom = view.findViewById(R.id.sp_H_tran_out_fragment);
        spPhyLUom = view.findViewById(R.id.sp_L_tran_out_fragment);
        etPhyHQty = view.findViewById(R.id.et_minus_adj_tran_out_in_fragment);
        etPhyLQty = view.findViewById(R.id.et_adj_right_tran_out_fragment);
        tvPhyStkTotal = view.findViewById(R.id.tv_Total_adj_qty_tran_out);
        rlPhyHPlus = view.findViewById(R.id.rl_tranout_plus_higher_tran_out_fragment);
        rlPhyLPlus = view.findViewById(R.id.rl_tranout_plus_lower_tran_out_frag);
        imgLPlus = view.findViewById(R.id.iv_plus_adj_right_load_in_fragment);
        rlPhyHMinus = view.findViewById(R.id.rl_tranout_minus_higher_tran_out_fragment);
        imgLMinus = view.findViewById(R.id.iv_minus_adj_right_load_in_frag);
        rlPhyLMinus = view.findViewById(R.id.rl_tran_out_lower_minus_higher_tran_out_frag);
        rlCurr = view.findViewById(R.id.rl_curr_stk_transfer_out_fragment);
        rlBal = view.findViewById(R.id.rl_bal_Qty_load_trasnfer_fragment);
        btnConfirm = view.findViewById(R.id.btn_confirm_transfer_out_qty_fragment);
        tvBalanceTotal = view.findViewById(R.id.tv_total_bal_tran_out_fragment);
        tvDescHUom = view.findViewById(R.id.tv_bal_h_uom_tran_out_fragment);
        tvDescHQty = view.findViewById(R.id.tv_bal_h_qty_transfr_out_fragment);
        tvDescLUom = view.findViewById(R.id.tv_bal_L_uom_trans_out_fragment);
        tvDescLQty = view.findViewById(R.id.tv_bal_L_qty_trans_out_fragment);
        rel_LPhysicalUomParent = view.findViewById(R.id.rl_parent_adj_lower_load_in_frag);
        iv_divider = view.findViewById(R.id.divider);
        ll_left_qty = view.findViewById(R.id.ll_left_qty);
        ll_right_qty = view.findViewById(R.id.ll_right_qty);
        rl_header_cancel = view.findViewById(R.id.rl_header_cancel);
        ll_lower_uom = view.findViewById(R.id.ll_lower_uom);
        ll_qty_section = view.findViewById(R.id.ll_qty_section);
        tvHUomName = view.findViewById(R.id.tv_higher_uom_name_batch);
        tvLowerUomName = view.findViewById(R.id.tv_higher_uom_qty_name_batch);
        tvHUomQty = view.findViewById(R.id.tv_lower_uom_name_batch);
        tvLuomQty = view.findViewById(R.id.tv_lower_uom_qty_name_batch);


    }

    private void initData() {
        tvPrdCode.setText(ItemCode);
        tvPrdName.setText(ItemName);
        if("yes".equals(NonVanStk)){
            iv_divider.setVisibility(View.GONE);
            ll_left_qty.setVisibility(View.GONE);
            ll_right_qty.setVisibility(View.GONE);
            rlBal.setVisibility(View.GONE);
            rlCurr.setVisibility(View.GONE);
        }else{
            iv_divider.setVisibility(View.VISIBLE);
            ll_left_qty.setVisibility(View.VISIBLE);
            ll_right_qty.setVisibility(View.VISIBLE);
            rlBal.setVisibility(View.VISIBLE);
            rlCurr.setVisibility(View.VISIBLE);
        }
        tvCurrStkHUom.setText(ItemsUOMTableAdapter.getSingleUomName(currHUom));
        tvCurrStkLUom.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom));
        tvCurrStkHQty.setText(currHQty);
        tvCurrStkLQty.setText(currLQty);
        if (LoginSharedPref.getIsSystemStkEnable().equals("N"))
        {
            iv_divider.setVisibility(View.GONE);
            ll_right_qty.setVisibility(View.GONE);
            ll_left_qty.setVisibility(View.GONE);
            rlBal.setVisibility(View.GONE);
            rlCurr.setVisibility(View.GONE);
        }else{
            iv_divider.setVisibility(View.VISIBLE);
            ll_right_qty.setVisibility(View.VISIBLE);
            ll_left_qty.setVisibility(View.VISIBLE);
            
        }
        if (currHUom.equals("0")) {
            tvCurrStkHUom.setText("-");
        }

        if (currLUom.equals("0")) {
            tvCurrStkLUom.setText("-");
        }
        uomId = RouteItemsTableAdapter.getBaseUom(ItemID);
        if(weighingItem.equals("N")) {
            totalQty = Integer.parseInt(currHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currHUom));

            if (Integer.parseInt(currHQty) > 0) {
                huomVal =" 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId);
                huomTotalVal=currHQty + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId);
                tvHUomName.setText(huomVal);

                if (currHUom.equals(uomId)) {

                    tvHUomName.setText(huomVal);
                } else {

                    tvHUomName.setText(huomVal);
                    tvHUomQty.setText(huomTotalVal);

                }
            }

            totalQtyLower = Integer.parseInt(currLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currLUom));
            if (currLQty.equals("0")) {
                ll_lower_uom.setVisibility(View.GONE);
                ll_qty_section.setVisibility(View.GONE);
                tvLowerUomName.setVisibility(View.GONE);
                tvLuomQty.setVisibility(View.GONE);
            }
            if (Integer.parseInt(currLQty) > 0) {
                luomVal= " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId);
                luomTotalVal=currLQty + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId);
                tvLowerUomName.setText(luomVal);

                if (currHUom.equals(uomId)) {

                    tvLowerUomName.setText(luomVal);
                } else {

                    tvLowerUomName.setText(luomVal);
                    tvLuomQty.setText(luomTotalVal);

                }
            }
        }
        else{
            ll_lower_uom.setVisibility(View.GONE);
            ll_qty_section.setVisibility(View.GONE);
            totalQtyDb = Double.parseDouble(currHQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currHUom));

            if (Double.parseDouble(currHQty) > 0) {
                huomVal =" 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId);
                huomTotalVal=currHQty + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + String.valueOf(totalQtyDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId);
                tvHUomName.setText(huomVal);

                if (currHUom.equals(uomId)) {

                    tvHUomName.setText(huomVal);
                    tvHUomQty.setText(huomTotalVal);
                } else {

                    tvHUomName.setText(huomVal);
                    tvHUomQty.setText(huomTotalVal);

                }
            }
            totalQtyLowerDb = Double.parseDouble(currLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currLUom));
            if (currLQty.equals("0")) {
                tvLowerUomName.setVisibility(View.GONE);
                tvLuomQty.setVisibility(View.GONE);
            }
            if (Double.parseDouble(currLQty) > 0) {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom) + " - " + currLQty);

                if (currHUom.equals(uomId)) {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom) + " - " + currLQty);
                } else {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom) + " - " + currLQty);
                    tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + currLQty + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");

                }
            }
        }
        // update price  -decimal restriction
        
        int decimalCount = 2;
        try {
            decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount());
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        if (weighingItem.equals("Y")) {
            ll_lower_uom.setVisibility(View.GONE);
            ll_qty_section.setVisibility(View.GONE);
            etPhyHQty.setInputType(
                    InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL
            );
            etPhyLQty.setInputType(
                    InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL
            );

            etPhyHQty.setFilters(new InputFilter[]{
                    new DecimalDigitsFilterInv(8, decimalCount)
            });
            etPhyLQty.setFilters(new InputFilter[]{
                    new DecimalDigitsFilterInv(8, decimalCount)
            });

        } else {

            etPhyHQty.setInputType(
                    InputType.TYPE_CLASS_NUMBER
            );

            etPhyHQty.setFilters(new InputFilter[]{
                    new DecimalDigitsFilterInv(8, 0)
            });
            etPhyLQty.setInputType(
                    InputType.TYPE_CLASS_NUMBER
            );

            etPhyLQty.setFilters(new InputFilter[]{
                    new DecimalDigitsFilterInv(8, 0)
            });
        }

        uomList.clear();
        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));


        spPhyHUom.setFocusableInTouchMode(true);
        spPhyLUom.setFocusableInTouchMode(true);
        if(weighingItem.equals("Y"))
            tvCurrStkTotal.setText(calculateSysTotalDb() + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(ItemID));
        else
            tvCurrStkTotal.setText(calculateSysTotal() + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(ItemID));

        setupSpAdjUom();
        if (weighingItem.equals("Y")) {
            etPhyHQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            etPhyLQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        } else {
            etPhyHQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            etPhyLQty.setInputType(InputType.TYPE_CLASS_NUMBER);
        }

    }
    private double safeDouble(String s) {
        if (s == null) return 0.0;        // fixes NullPointerException
        s = s.trim();
        if (s.isEmpty() || s.equals(".")) return 0.0;  // fixes NumberFormatException
        try {
            return Double.parseDouble(s);
        } catch (Exception e) {
            return 0.0;
        }
    }

    private void action() {
//        try{

        rl_header_cancel.setOnClickListener(v -> {
            dismiss();
        });

        rlPhyHMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if(weighingItem.equals("Y")){
                    if (safeDouble(etPhyHQty.getText().toString().trim()) > 0) {
                        Double value = safeDouble(etPhyHQty.getText().toString().trim());
                        if (value <= 1) {
                            value = 0.0;
                        } else {
                            value = value - 1;
                        }
                        phyHQty = String.valueOf(value);
                        etPhyHQty.setText(phyHQty);
                        calculateAdjTotalDb();
                        calcuateBalanceQtyDb();
                    }
                }
                else{
                    if (Integer.parseInt(etPhyHQty.getText().toString().trim()) > 0) {
                        int value = Integer.parseInt(etPhyHQty.getText().toString().trim());
                        value = value - 1;
                        phyHQty = String.valueOf(value);
                        etPhyHQty.setText(phyHQty);
                        calculateAdjTotal();
                        calcuateBalanceQty();
                    }
                }
            }
        });

        rlPhyHPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if(weighingItem.equals("Y")) {
                    if (LoginSharedPref.getVanStockExcessAllow().equals("Y")) {
                        double value = safeDouble(etPhyHQty.getText().toString().trim());
                        value = value + 1;
                        phyHQty = String.valueOf(value);
                        etPhyHQty.setText(phyHQty);
                        calculateAdjTotalDb();
                        calcuateBalanceQtyDb();
                    } else {
                        double adjTotal = calculateAdjTotalDb();
                        if (adjTotal < calculateSysTotalDb()) {
                            if (adjTotal + Double.parseDouble(spPhysicalHUomList.get(spPhyHUom.getSelectedItemPosition()).getUpc())
                                    <= calculateSysTotalDb()) {
                                double value = Double.parseDouble(etPhyHQty.getText().toString().trim());
                                value = value + 1;
                                phyHQty = String.valueOf(value);
                                etPhyHQty.setText(phyHQty);
                                calculateAdjTotalDb();
                                calcuateBalanceQtyDb();

                            }

                        }
                    }
                }
                else
                if (LoginSharedPref.getVanStockExcessAllow().equals("Y")) {
                    int value = Integer.parseInt(etPhyHQty.getText().toString().trim());
                    value = value + 1;
                    phyHQty = String.valueOf(value);
                    etPhyHQty.setText(phyHQty);
                    calculateAdjTotal();
                    calcuateBalanceQty();
                } else {
                    int adjTotal = calculateAdjTotal();
                    if (adjTotal < calculateSysTotal()) {
                        if (adjTotal + Integer.parseInt(spPhysicalHUomList.get(spPhyHUom.getSelectedItemPosition()).getUpc())
                                <= calculateSysTotal()) {
                            int value = Integer.parseInt(etPhyHQty.getText().toString().trim());
                            value = value + 1;
                            phyHQty = String.valueOf(value);
                            etPhyHQty.setText(phyHQty);
                            calculateAdjTotal();
                            calcuateBalanceQty();

                        }

                    }
                }

            }
        });

        imgLMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if(weighingItem.equals("Y")) {
                    if (safeDouble(etPhyLQty.getText().toString().trim()) > 0) {
                        Double value = safeDouble(etPhyLQty.getText().toString().trim());
                        if (value <= 1) {
                            value = 0.0;
                        } else {
                            value = value - 1;
                        }
                        phyLQty = String.valueOf(value);
                        etPhyLQty.setText(phyLQty);
                        calculateAdjTotalDb();
                        calcuateBalanceQtyDb();
                    }
                }
                else{
                    if (Integer.parseInt(etPhyLQty.getText().toString().trim()) > 0) {
                        int value = Integer.parseInt(etPhyLQty.getText().toString().trim());
                        value = value - 1;
                        phyLQty = String.valueOf(value);
                        etPhyLQty.setText(phyLQty);
                        calculateAdjTotal();
                        calcuateBalanceQty();

                    }

                }
            }
        });

        imgLPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if(weighingItem.equals("Y")) {
                    if (LoginSharedPref.getVanStockExcessAllow().equals("Y")) {
                        Double value = safeDouble(etPhyLQty.getText().toString().trim());
                        value = value + 1;
                        phyLQty = String.valueOf(value);
                        etPhyLQty.setText(phyLQty);
                        calculateAdjTotalDb();
                        calcuateBalanceQtyDb();
                    } else {
                        Double adjTotal = calculateAdjTotalDb();
                        if (adjTotal < calculateSysTotalDb()) {
                            if (adjTotal + Double.parseDouble(spPhysicalLUomList.get(spPhyLUom.getSelectedItemPosition()).getUpc())
                                    <= calculateSysTotalDb()) {
                                Double value = Double.parseDouble(etPhyLQty.getText().toString().trim());
                                value = value + 1;
                                phyLQty = String.valueOf(value);
                                etPhyLQty.setText(phyLQty);
                                calculateAdjTotalDb();
                                calcuateBalanceQtyDb();

                            }
                        }
                    }
                }
                else{
                    if (LoginSharedPref.getVanStockExcessAllow().equals("Y")) {
                        int value = Integer.parseInt(etPhyLQty.getText().toString().trim());
                        value = value + 1;
                        phyLQty = String.valueOf(value);
                        etPhyLQty.setText(phyLQty);
                        calculateAdjTotal();
                        calcuateBalanceQty();
                    } else {
                        int adjTotal = calculateAdjTotal();
                        if (adjTotal < calculateSysTotal()) {
                            if (adjTotal + Integer.parseInt(spPhysicalLUomList.get(spPhyLUom.getSelectedItemPosition()).getUpc())
                                    <= calculateSysTotal()) {
                                int value = Integer.parseInt(etPhyLQty.getText().toString().trim());
                                value = value + 1;
                                phyLQty = String.valueOf(value);
                                etPhyLQty.setText(phyLQty);
                                calculateAdjTotal();
                                calcuateBalanceQty();

                            }
                        }
                    }

                }
            }
        });

        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    if (weighingItem.equals("Y")){
                        calculateAdjTotalDb();
                        calcuateBalanceQtyDb();
                        ConfirmBtnToggle(true);
                        if (etPhyHQty.getText().toString().equals(""))
                            etPhyHQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0));
                        if (etPhyLQty.getText().toString().equals(""))
                            etPhyLQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0));
                        String phyH = etPhyHQty.getText().toString();
                        if (Double.parseDouble(phyH) > 0) {
                            double lowerTotalQty = 0.0;
                            if (spPhysicalLUomList.size() != 0) {
                                lowerTotalQty = Double.parseDouble(etPhyLQty.getText().toString().trim()) *
                                        Double.parseDouble(spPhysicalLUomList.get(spPhyLUom.getSelectedItemPosition()).getUpc());
                            }

                            double balanceTotal = calculateSysTotalDb() - lowerTotalQty;
                            double balanceHTotal = balanceTotal / Double.parseDouble(spPhysicalHUomList.get(spPhyHUom.getSelectedItemPosition()).getUpc());
                            if (LoginSharedPref.getVanStockExcessAllow().equals("Y")) {
                                phyHQty = etPhyHQty.getText().toString().trim();
                            } else {
                                if (Double.parseDouble(etPhyHQty.getText().toString().trim()) > balanceHTotal) {
                                    phyHQty = String.valueOf(balanceHTotal);
                                } else {
                                    phyHQty = etPhyHQty.getText().toString().trim();
                                }
                            }
                        } else {
                            phyHQty = "0";
                        }

                        String phyL = etPhyLQty.getText().toString();
                        if (Double.parseDouble(phyL) > 0) {
                            double higherTotalQty = Double.parseDouble(etPhyHQty.getText().toString().trim()) *
                                    Double.parseDouble(spPhysicalHUomList.get(spPhyHUom.getSelectedItemPosition()).getUpc());
                            double balanceTotal = calculateSysTotalDb() - higherTotalQty;
                            double balanceLTotal = balanceTotal / Double.parseDouble(spPhysicalLUomList.get(spPhyLUom.getSelectedItemPosition()).getUpc());
                            if (LoginSharedPref.getVanStockExcessAllow().equals("Y")) {
                                phyLQty = etPhyLQty.getText().toString().trim();
                            } else {
                                if (Double.parseDouble(etPhyLQty.getText().toString().trim()) > balanceLTotal) {
                                    phyLQty = String.valueOf(balanceLTotal);
                                } else {
                                    phyLQty = etPhyLQty.getText().toString().trim();
                                }
                            }
                        } else {
                            phyLQty = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0);
                        }

                        if (Double.parseDouble(phyHQty) == 0 && Double.parseDouble(phyLQty) == 0) {
                            if (!NewlyAdded.equals("Y")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.for_non_van_stock_items), getResources().getString(R.string.cancel), getResources().getString(R.string.ok), "cancel", null);

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.there_is_no_physical_stock_added_for_the_item_do_you_want_to_continue), getResources().getString(R.string.Confirm), getResources().getString(R.string.no), "confirm", null);
                            }
                        } else {
                            clearFocus();
                            double x = 0, y = 0;

                            x = Double.parseDouble(descHQty);
                            y = Double.parseDouble(descLQty);
                            descHQty = String.valueOf(x);
                            descLQty = String.valueOf(y);
                            if (x < 0 || y < 0) {
                                excess = "S";
                            } else if (x == 0 && y == 0) {
                                excess = "";
                            } else {
                                excess = "E";
                            }
                            String catId = RouteItemsTableAdapter.getCatIdByPrdId(ItemID);
                            String SubCatId = RouteItemsTableAdapter.getSubCatIdByPrdId(ItemID);
                            InvReconfirmationNewItemAdapter.updateQtyByReconfirmatnDb(ItemID, phyHUom, phyLUom, phyHQty, phyLQty, descHUom, descLUom, descHQty, descLQty, catId, SubCatId, spec, excess,weighingItem);
                            listener.confirm(phyHUom, phyLUom, phyHQty, phyLQty, descHUom, descLUom, descHQty, descLQty, Integer.parseInt(pos), Integer.parseInt(index), excess);
                            dismiss();
                        }
                    }
                    else{
                        calculateAdjTotal();
                        calcuateBalanceQty();
                        ConfirmBtnToggle(true);
                        if (etPhyHQty.getText().toString().equals(""))
                            etPhyHQty.setText("0");
                        if (etPhyLQty.getText().toString().equals(""))
                            etPhyLQty.setText("0");
                        String phyH = etPhyHQty.getText().toString();
                        if (Integer.parseInt(phyH) > 0) {
                            int lowerTotalQty = 0;
                            if (spPhysicalLUomList.size() != 0) {
                                lowerTotalQty = Integer.parseInt(etPhyLQty.getText().toString().trim()) *
                                        Integer.parseInt(spPhysicalLUomList.get(spPhyLUom.getSelectedItemPosition()).getUpc());
                            }

                            int balanceTotal = calculateSysTotal() - lowerTotalQty;
                            int balanceHTotal = balanceTotal / Integer.parseInt(spPhysicalHUomList.get(spPhyHUom.getSelectedItemPosition()).getUpc());
                            if (LoginSharedPref.getVanStockExcessAllow().equals("Y")) {
                                phyHQty = etPhyHQty.getText().toString().trim();
                            } else {
                                if (Integer.parseInt(etPhyHQty.getText().toString().trim()) > balanceHTotal) {
                                    phyHQty = String.valueOf(balanceHTotal);
                                } else {
                                    phyHQty = etPhyHQty.getText().toString().trim();
                                }
                            }
                        } else {
                            phyHQty = "0";
                        }

                        String phyL = etPhyLQty.getText().toString();
                        if (Integer.parseInt(phyL) > 0) {
                            int higherTotalQty = Integer.parseInt(etPhyHQty.getText().toString().trim()) *
                                    Integer.parseInt(spPhysicalHUomList.get(spPhyHUom.getSelectedItemPosition()).getUpc());
                            int balanceTotal = calculateSysTotal() - higherTotalQty;
                            int balanceLTotal = balanceTotal / Integer.parseInt(spPhysicalLUomList.get(spPhyLUom.getSelectedItemPosition()).getUpc());
                            if (LoginSharedPref.getVanStockExcessAllow().equals("Y")) {
                                phyLQty = etPhyLQty.getText().toString().trim();
                            } else {
                                if (Integer.parseInt(etPhyLQty.getText().toString().trim()) > balanceLTotal) {
                                    phyLQty = String.valueOf(balanceLTotal);
                                } else {
                                    phyLQty = etPhyLQty.getText().toString().trim();
                                }
                            }
                        } else {
                            phyLQty = "0";
                        }

                        if (Integer.parseInt(phyHQty) == 0 && Integer.parseInt(phyLQty) == 0) {
                            if (!NewlyAdded.equals("Y")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.for_non_van_stock_items), getResources().getString(R.string.cancel), getResources().getString(R.string.ok), "cancel", null);

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.there_is_no_physical_stock_added_for_the_item_do_you_want_to_continue), getResources().getString(R.string.Confirm), getResources().getString(R.string.no), "confirm", null);
                            }
                        } else {
                            clearFocus();
                            int x = 0, y = 0;

                            x = Integer.parseInt(descHQty);
                            y = Integer.parseInt(descLQty);
                            descHQty = String.valueOf(x);
                            descLQty = String.valueOf(y);
                            if (x < 0 || y < 0) {
                                excess = "S";
                            } else if (x == 0 && y == 0) {
                                excess = "";
                            } else {
                                excess = "E";
                            }
                            String catId = RouteItemsTableAdapter.getCatIdByPrdId(ItemID);
                            String SubCatId = RouteItemsTableAdapter.getSubCatIdByPrdId(ItemID);
                            InvReconfirmationNewItemAdapter.updateQtyByReconfirmatnDb(ItemID, phyHUom, phyLUom, phyHQty, phyLQty, descHUom, descLUom, descHQty, descLQty, catId, SubCatId, spec, excess,weighingItem);
                            listener.confirm(phyHUom, phyLUom, phyHQty, phyLQty, descHUom, descLUom, descHQty, descLQty, Integer.parseInt(pos), Integer.parseInt(index), excess);
                            dismiss();
                        }
                    }
                }catch (Exception e){
//                    showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
                    showAlertDialog(getString(R.string.Alert), getString(R.string.valid_number_format), getString(R.string.ok), "", "","");
                }
            }
        });

        etPhyHQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etPhyHQty.getText().clear();
                    isEditing = true;
                    runOneTime = true;
                    editTextFlag = "etAdjHQty";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if (etPhyHQty.getText().length() == 0) {
                        phyHQty = "0";
                        etPhyHQty.setText(phyHQty);
                    }
                    if(weighingItem.equals("Y")) {
                        calculateAdjTotalDb();
                        calcuateBalanceQtyDb();
                    }
                    else{
                        calculateAdjTotal();
                        calcuateBalanceQty();
                    }
                }
            }
        });
        etPhyHQty.addTextChangedListener(new TextWatcher() {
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

        });

        etPhyLQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etPhyLQty.getText().clear();
                    isEditing = true;
                    runOneTime = true;
                    editTextFlag = "etAdjLQty";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if (etPhyLQty.getText().length() == 0) {
                        phyLQty = "0";
                        etPhyLQty.setText(phyLQty);
                    }
                    if(weighingItem.equals("Y")) {
                        calculateAdjTotalDb();
                        calcuateBalanceQtyDb();
                    }
                    else{
                        calculateAdjTotal();
                        calcuateBalanceQty();
                    }

                }
            }
        });
        etPhyLQty.addTextChangedListener(new TextWatcher() {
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

        });
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
    }

    private Runnable input_finish_checker = new Runnable() {
        public void run() {
            if (System.currentTimeMillis() > (last_text_edit_time + delay - 500)) {
                switch (editTextFlag) {
                    case "etAdjHQty": {
                        if(weighingItem.equals("Y")) {
                            if (etPhyHQty.getText().length() > 0) {
                                double lowerTotalQty = 0.0;
                                if (spPhysicalLUomList.size() != 0) {
                                    lowerTotalQty = Double.parseDouble(etPhyLQty.getText().toString().trim()) *
                                            Double.parseDouble(spPhysicalLUomList.get(spPhyLUom.getSelectedItemPosition()).getUpc());
                                }

                                double balanceTotal = calculateSysTotalDb() - lowerTotalQty;
                                double balanceHTotal = balanceTotal / Double.parseDouble(spPhysicalHUomList.get(spPhyHUom.getSelectedItemPosition()).getUpc());
                                if (LoginSharedPref.getVanStockExcessAllow().equals("Y")) {
                                    phyHQty = etPhyHQty.getText().toString().trim();
                                    etPhyHQty.setText(phyHQty);
                                } else {
                                    if (Double.parseDouble(etPhyHQty.getText().toString().trim()) > balanceHTotal) {
                                        phyHQty = String.valueOf(balanceHTotal);
                                        etPhyHQty.setText(phyHQty);
                                    } else {
                                        phyHQty = etPhyHQty.getText().toString().trim();
                                        etPhyHQty.setText(phyHQty);
                                    }
                                }
                            } else {
                                phyHQty = "0";
                                etPhyHQty.setText(phyHQty);
                            }
                            etPhyHQty.setSelection(etPhyHQty.getText().length());
                            calculateAdjTotalDb();
                            calcuateBalanceQtyDb();
                        }
                        else{
                            if (etPhyHQty.getText().length() > 0) {
                                int lowerTotalQty = 0;
                                if (spPhysicalLUomList.size() != 0) {
                                    lowerTotalQty = Integer.parseInt(etPhyLQty.getText().toString().trim()) *
                                            Integer.parseInt(spPhysicalLUomList.get(spPhyLUom.getSelectedItemPosition()).getUpc());
                                }

                                int balanceTotal = calculateSysTotal() - lowerTotalQty;
                                int balanceHTotal = balanceTotal / Integer.parseInt(spPhysicalHUomList.get(spPhyHUom.getSelectedItemPosition()).getUpc());
                                if (LoginSharedPref.getVanStockExcessAllow().equals("Y")) {
                                    phyHQty = etPhyHQty.getText().toString().trim();
                                    etPhyHQty.setText(phyHQty);
                                } else {
                                    if (Integer.parseInt(etPhyHQty.getText().toString().trim()) > balanceHTotal) {
                                        phyHQty = String.valueOf(balanceHTotal);
                                        etPhyHQty.setText(phyHQty);
                                    } else {
                                        phyHQty = etPhyHQty.getText().toString().trim();
                                        etPhyHQty.setText(phyHQty);
                                    }
                                }
                            }
                            else {
                                phyHQty = "0";
                                etPhyHQty.setText(phyHQty);
                            }
                            etPhyHQty.setSelection(etPhyHQty.getText().length());
                            calculateAdjTotal();
                            calcuateBalanceQty();
                        }
                        ConfirmBtnToggle(true);
                        break;
                    }
                    case "etAdjLQty": {
                        if(weighingItem.equals("Y")) {
                            if (etPhyLQty.getText().length() > 0) {
                                double higherTotalQty = Double.parseDouble(etPhyHQty.getText().toString().trim()) *
                                        Double.parseDouble(spPhysicalHUomList.get(spPhyHUom.getSelectedItemPosition()).getUpc());
                                double balanceTotal = calculateSysTotalDb() - higherTotalQty;
                                double balanceLTotal = balanceTotal / Double.parseDouble(spPhysicalLUomList.get(spPhyLUom.getSelectedItemPosition()).getUpc());
                                if (LoginSharedPref.getVanStockExcessAllow().equals("Y")) {
                                    phyLQty = etPhyLQty.getText().toString().trim();
                                    etPhyLQty.setText(phyLQty);
                                } else {
                                    if (Double.parseDouble(etPhyLQty.getText().toString().trim()) > balanceLTotal) {
                                        phyLQty = String.valueOf(balanceLTotal);
                                        etPhyLQty.setText(phyLQty);
                                    } else {
                                        phyLQty = etPhyLQty.getText().toString().trim();
                                        etPhyLQty.setText(phyLQty);
                                    }
                                }
                            } else {
                                phyLQty = "0";
                                etPhyLQty.setText(phyLQty);
                            }
                            etPhyLQty.setSelection(etPhyLQty.getText().length());
                            calculateAdjTotalDb();
                            calcuateBalanceQtyDb();
                        }

                        else{
                            if (etPhyLQty.getText().length() > 0) {
                                int higherTotalQty = Integer.parseInt(etPhyHQty.getText().toString().trim()) *
                                        Integer.parseInt(spPhysicalHUomList.get(spPhyHUom.getSelectedItemPosition()).getUpc());
                                int balanceTotal = calculateSysTotal() - higherTotalQty;
                                int balanceLTotal = balanceTotal / Integer.parseInt(spPhysicalLUomList.get(spPhyLUom.getSelectedItemPosition()).getUpc());
                                if (LoginSharedPref.getVanStockExcessAllow().equals("Y")) {
                                    phyLQty = etPhyLQty.getText().toString().trim();
                                    etPhyLQty.setText(phyLQty);
                                } else {
                                    if (Integer.parseInt(etPhyLQty.getText().toString().trim()) > balanceLTotal) {
                                        phyLQty = String.valueOf(balanceLTotal);
                                        etPhyLQty.setText(phyLQty);
                                    } else {
                                        phyLQty = etPhyLQty.getText().toString().trim();
                                        etPhyLQty.setText(phyLQty);
                                    }
                                }
                            } else {
                                phyLQty = "0";
                                etPhyLQty.setText(phyLQty);
                            }
                            etPhyLQty.setSelection(etPhyLQty.getText().length());
                            calculateAdjTotal();
                            calcuateBalanceQty();
                        }
                        ConfirmBtnToggle(true);

                        break;
                    }

                }

            }
        }
    };

    private void setupSpAdjUom() {
        spPhysicalHUomList.clear();
        spPhysicalHUomList.addAll(uomList);
        int pos = -1;
        for (int i = 0; i < uomList.size(); i++) {
            if (phyHUom.equals(uomList.get(i).getUomID())) {
                pos = i;
            }


        }
        spPhysicalHUomAdapter = new SpinnerAdapterUOM(mContext, spPhysicalHUomList);
        spPhyHUom.setAdapter(spPhysicalHUomAdapter);
        if (pos != -1) {
            spPhyHUom.setSelection(pos);
        }

        spPhyHUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    adjFlagH = true;
                    spPhyHUom.performClick();
                } else {
                    adjFlagH = false;
                }
            }
        });

        spPhyHUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (!adjFlagH) {
                    etPhyHQty.setText(phyHQty);
                } else {
                    if (loadInHCalAutoFlag) {
                        etPhyHQty.setText(phyHQty);
                        loadInHCalAutoFlag = false;
                    } else {
                        phyHQty = "0";
                        phyHUom = "0";
                        etPhyHQty.setText(phyHQty);
                        phyLQty = "0";
                        phyLUom = "0";
                    }
                }
                phyHUom = spPhysicalHUomList.get(position).getUomID();
                if(weighingItem.equals("Y")) {
                    calculateAdjTotalDb();
                    calcuateBalanceQtyDb();
                }
                else{
                    calculateAdjTotal();
                    calcuateBalanceQty();
                }

                //lowerUom
                int pos = getAdjLUomList();
                if (spPhysicalLUomList.size() == 0) {
                    phyLQty = "0";
                    phyLUom = "0";
                    etPhyLQty.setText(phyLQty);
                    disableView(rel_LPhysicalUomParent);
                } else {
                    enableView(rel_LPhysicalUomParent);
                }
                spPhysicalLUomAdapter = new SpinnerAdapterUOM(mContext, spPhysicalLUomList);
                spPhyLUom.setAdapter(spPhysicalLUomAdapter);
                if (pos != -1) {
                    spPhyLUom.setSelection(pos);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        spPhyLUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    adjFlagL = true;
                    spPhyLUom.performClick();
                } else {
                    adjFlagL = false;
                }
            }
        });

        spPhyLUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (adjFlagL) {
                    phyLQty = "0";
                    etPhyLQty.setText(phyLQty);

                } else {
                    if (loadInLCalAutoFlag) {
                        etPhyLQty.setText(phyLQty);
                        loadInLCalAutoFlag = false;
                    } else {
                        etPhyLQty.setText(phyLQty);
                    }
                }

                phyLUom = spPhysicalLUomList.get(position).getUomID();
                if(weighingItem.equals("Y")) {
                    calculateAdjTotalDb();
                    calcuateBalanceQtyDb();
                }
                else{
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
        spPhysicalLUomList.clear();
        if(weighingItem.equals("Y")) {
            double HUpc = Double.valueOf(spPhysicalHUomList.get(spPhyHUom.getSelectedItemPosition()).getUpc());
            for (int i = 0; i < uomList.size(); i++) {
                if (Double.parseDouble(uomList.get(i).getUpc()) < HUpc) {
                    spPhysicalLUomList.add(uomList.get(i));
                }
            }
        }
        else{
            double HUpc = Double.valueOf(spPhysicalHUomList.get(spPhyHUom.getSelectedItemPosition()).getUpc());

            for (int i = 0; i < uomList.size(); i++) {
                if (Double.parseDouble(uomList.get(i).getUpc()) < HUpc) {
                    spPhysicalLUomList.add(uomList.get(i));
                }
            }
        }
        for (int i = 0; i < spPhysicalLUomList.size(); i++) {
            if (spPhysicalLUomList.get(i).getUomID().equals(phyLUom)) {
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
    public Double calculateSysTotalDb() {

        Double systotal = 0.0;
        try {

            systotal = (Double.parseDouble(currHQty) * Double.parseDouble(getUpc(currHUom))) +
                    (Double.parseDouble(currLQty) * Double.parseDouble(getUpc(currLUom)));

        } catch (Exception e) {

        }
        return systotal;
    }
    public int calculateAdjTotal() {
        int AdjTotal = 0;
//        try {
        if (spPhysicalLUomList.size() == 0) {
            AdjTotal = Integer.parseInt(spPhysicalHUomList.get(spPhyHUom.getSelectedItemPosition()).getUpc())
                    * Integer.parseInt(etPhyHQty.getText().toString().trim());

        } else {
            AdjTotal = Integer.parseInt(spPhysicalHUomList.get(spPhyHUom.getSelectedItemPosition()).getUpc())
                    * Integer.parseInt(etPhyHQty.getText().toString().trim()) +
                    Integer.parseInt(spPhysicalLUomList.get(spPhyLUom.getSelectedItemPosition()).getUpc()) *
                            Integer.parseInt(etPhyLQty.getText().toString().trim());

        }

//        } catch (Exception e) {
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
//
//        }
        tvPhyStkTotal.setText(String.valueOf(AdjTotal) + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(ItemID));
        return AdjTotal;
    }
    public Double calculateAdjTotalDb() {
        Double AdjTotal = 0.0;
//        try {
        String qtyStr = etPhyHQty.getText().toString().trim();

        if (qtyStr.equals(".")) {
            qtyStr = "0.";
        }
        if (spPhysicalLUomList.size() == 0) {
            AdjTotal = Double.parseDouble(spPhysicalHUomList.get(spPhyHUom.getSelectedItemPosition()).getUpc())
                    * Double.parseDouble(qtyStr);

        } else {
            AdjTotal = Double.parseDouble(spPhysicalHUomList.get(spPhyHUom.getSelectedItemPosition()).getUpc())
                    * Double.parseDouble(qtyStr) +
                    Double.parseDouble(spPhysicalLUomList.get(spPhyLUom.getSelectedItemPosition()).getUpc()) *
                            Double.parseDouble(qtyStr);

        }

//        } catch (Exception e) {
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
//
//        }
        DecimalFormat df = new DecimalFormat("0");
        tvPhyStkTotal.setText(
                df.format(AdjTotal) + " " +
                        RouteItemsSelUOMTableAdapter.getMinUomCode(ItemID)
        );
//        tvPhyStkTotal.setText(String.valueOf(AdjTotal)+ " " + RouteItemsSelUOMTableAdapter.getMinUomCode(ItemID));
        return AdjTotal;
    }
    public int calcuateBalanceQty() {
        int balTotal = calculateAdjTotal() - calculateSysTotal();
        tvBalanceTotal.setText(String.valueOf(balTotal) + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(ItemID));

        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemID));

        String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(balTotal));
        int higheruomqty = Integer.parseInt(returnArrayH[1]);
        descHQty = String.valueOf(higheruomqty);
        tvDescHQty.setText(descHQty);
        if (returnArrayH[0].equals("0")) {
            descHUom = "0";
            tvDescHUom.setText("-");
        } else {
            descHUom = returnArrayH[0];
            tvDescHUom.setText(returnArrayH[3]);
        }

        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
        int hloweruomqty = Integer.parseInt(returnArrayL[1]);
        descLQty = String.valueOf(hloweruomqty);
        tvDescLQty.setText(descLQty);
        if (returnArrayL[0].equals("0")) {
            descLUom = "0";
            tvDescLUom.setText("-");
        } else {
            descLUom = returnArrayL[0];
            tvDescLUom.setText(returnArrayL[3]);
        }
        return balTotal;
    }
    public Double calcuateBalanceQtyDb() {
        Double balTotal = calculateAdjTotalDb() - calculateSysTotalDb();
        DecimalFormat df = new DecimalFormat("0");
        tvBalanceTotal.setText(
                df.format(balTotal) + " " +
                        RouteItemsSelUOMTableAdapter.getMinUomCode(ItemID)
        );
//        tvBalanceTotal.setText(String.valueOf(balTotal) + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(ItemID));

        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemID));

        String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(balTotal));
        Double higheruomqty = Double.parseDouble(returnArrayH[1]);
        descHQty = df.format(higheruomqty);
        tvDescHQty.setText(descHQty);
//        descHQty = String.valueOf(higheruomqty);
//        tvDescHQty.setText(descHQty);
        if (returnArrayH[0].equals("0")) {
            descHUom = "0";
            tvDescHUom.setText("-");
        } else {
            descHUom = returnArrayH[0];
            tvDescHUom.setText(returnArrayH[3]);
        }

        String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
        Double hloweruomqty = Double.parseDouble(returnArrayL[1]);
        descLQty = df.format(hloweruomqty);
        tvDescLQty.setText(descLQty);
//        descLQty = String.valueOf(hloweruomqty);
//        tvDescLQty.setText(descLQty);
        if (returnArrayL[0].equals("0")) {
            descLUom = "0";
            tvDescLUom.setText("-");
        } else {
            descLUom = returnArrayL[0];
            tvDescLUom.setText(returnArrayL[3]);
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
            Double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Double.parseDouble(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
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
            Double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Double.parseDouble(uomList.get(i).getUpc()) == 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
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

        etPhyLQty.clearFocus();
        etPhyHQty.clearFocus();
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
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("confirm")) {
            clearFocus();
            if (weighingItem.equals("Y")){
                double x = 0.0, y = 0.0;
                x = Double.parseDouble(descHQty);
                y = Double.parseDouble(descLQty);
                descHQty= String.valueOf(x);
                descLQty= String.valueOf(y);
                if (x < 0 || y < 0){
                    excess = "S";
                }else if (x == 0  && y == 0) {
                    excess = "";
                }else {
                    excess = "E";
                }
            }
            else{
                int x = 0, y = 0;
                x = Integer.parseInt(descHQty);
                y = Integer.parseInt(descLQty);
                descHQty= String.valueOf(x);
                descLQty= String.valueOf(y);
                if (x < 0 || y < 0){
                    excess = "S";
                }else if (x == 0  && y == 0) {
                    excess = "";
                }else {
                    excess = "E";
                }
            }

            String catId = RouteItemsTableAdapter.getCatIdByPrdId(ItemID);
            String SubCatId = RouteItemsTableAdapter.getSubCatIdByPrdId(ItemID);

            InvReconfirmationNewItemAdapter.updateQtyByReconfirmatnDb(ItemID,phyHUom, phyLUom, phyHQty, phyLQty, descHUom, descLUom, descHQty, descLQty,catId,SubCatId,spec,excess,weighingItem);
            listener.confirm(phyHUom, phyLUom, phyHQty, phyLQty, descHUom, descLUom, descHQty, descLQty, Integer.parseInt(pos), Integer.parseInt(index),excess );
            dismiss();
        }
        if (String.valueOf(tag).equals("cancel")) {
            dismiss();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}
