package com.product.sfa.inventory.loadout.loadoutgoodstock;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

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
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.DecimalDigitsInputFilter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;
import java.util.Locale;


public class LoadoutDetailNewFragment extends DialogFragment {

    Context mContext;
    View view;
    GoodStockListener listener;

    Handler handler = new Handler();
    long last_text_edit_time = 0;
    long delay = 1000;
    boolean runOneTime = false;
    boolean isEditing = false;
    String editTextFlag = "";
    LanguageManager languageManager;

    String itemId, itemCode, itemName, vanStkTotal, vanStkHUom, vanStkHQty, vanStkLUom, vanStkLQty, endStkHUom, endStkLUom,
            endStkHQty, endStkLQty, offloadHUom, offloadLUom, offloadHQty, offloadLQty, adjHUom, adjLUom, adjHQty,
            adjLQty, index, pos, excessQty,weighingItem;

    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spEndStkHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spEndStkLUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spOffloadHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spOffloadLUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spAdjHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spAdjLUomList = new ArrayList<>();

    TextView tvHUomQtypcs,tvLUomQtypcs,tvHUomQty,tvLuomQty;
    LinearLayout llhuomval,llluomval,llhuom,llluom;


    Spinner spEndStkGdH, spEndStkGdL, spOffloadGdH, spOffloadGdL, spAdjGdH,
            spAdjGdL;
    SpinnerAdapterUOM spEndStkHAdapter, spEndStkLAdapter, spOffloadHAdapter, spOffloadLAdapter, spAdjHAdapter, spAdjLAdapter;
    boolean endStkFlagH = false, endStkFlagL = false, offloadFlagL = false, offloadFlagH = false, adjFlagH = false, adjFlagL = false;

    TextView tvEndStkTotal, tvOffloadTotal, tvAdjTotal, tvBalance,tvadjhuom,tvadjluom;
    RelativeLayout rlloadout;
    TextView tvItemNameGdStk, tvItemCodeGdStk, tvSysQtyGdH, tvSysQtyGdL, tvSysQtyGdTotal, tvBtach,
            tvSysUomHGdStk, tvSysUomLGdStk,tv_cancel;
    RelativeLayout rlEndStkPlusGdH, rlEndStkMinusGdH, rlEndStkMinusGdL, rlEndStkPlusGdL, rlOffloadMinusGdH,
            rlOffloadMinusGdL, rlOffloadPlusGdL, rlOffloadPlusGdH,
            rlAdjustMinusGdH, rlAdjustPlusGdH, rlAdjustMinusGdL, rlAdjustPlusGdL, relEndStk, relOffload,rl_endStk;

    ImageView ivEndStkPlusGdH,ivEndStkMinusGdH,ivEndStkMinusGdL,ivEndStkPlusGdL,ivOffloadMinusGdH,ivOffloadPlusGdH,ivOffloadMinusGdL,ivOffloadPlusGdL;
    EditText etAdjQtyGdH, etAdjQtyGdL, etOffloadGdH, etOffloadGdL, etEndStkGdH, etEndStkGdL;
    Button btnConfirm;
    LinearLayout liLloadout,liAdjLowerUom,relEndStkHParent, relEndStkLParent, relOffloadLParent, relOffloadHParent, relAdjLParent, relAdjParent;
    int totalQty = 0,totalQtyLower=0;
    double totalQtyLowerDb=0.0,totalQtyDb=0.0;
    String isunload = "";
    boolean loadOutHCalAutoFlag = false;
    boolean loadOutLCalAutoFlag = false;
    private ArrayList<SpinnerDataModel> cusTypeList = new ArrayList<>();

    public LoadoutDetailNewFragment() {

    }

    public void onAttach(Context context) {
        super.onAttach(context);
        this.mContext = context;
        ItemsUOMTableAdapter.init(context);
        RouteItemsSelUOMTableAdapter.init(context);
        listener = (GoodStockListener) context;
        languageManager=new LanguageManager(context);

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

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_loadout_detail_new, container, false);
        try{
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
        itemId = getArguments().getString("itemId");
        itemCode = getArguments().getString("itemCode");
        itemName = getArguments().getString("itemName");
        vanStkTotal = getArguments().getString("vanStkTotal");
        vanStkHUom = getArguments().getString("vanStkHUom");
        vanStkHQty = getArguments().getString("vanStkHQty");
        vanStkLUom = getArguments().getString("vanStkLUom");
        vanStkLQty = getArguments().getString("vanStkLQty");
        endStkHUom = getArguments().getString("endStkHUom");
        endStkLUom = getArguments().getString("endStkLUom");
        endStkHQty = getArguments().getString("endStkHQty");
        endStkLQty = getArguments().getString("endStkLQty");
        offloadHUom = getArguments().getString("offloadHUom");
        offloadLUom = getArguments().getString("offloadLUom");
        offloadHQty = getArguments().getString("offloadHQty");
        offloadLQty = getArguments().getString("offloadLQty");
        adjHUom = getArguments().getString("adjHUom");
        adjLUom = getArguments().getString("adjLUom");
        adjHQty = getArguments().getString("adjHQty");
        adjLQty = getArguments().getString("adjLQty");
        excessQty = getArguments().getString("excessQty");
        index = getArguments().getString("index");
        weighingItem = getArguments().getString("weighing_item");
        pos = getArguments().getString("pos");
    }

    private void cast(View view) {
        tvItemCodeGdStk = view.findViewById(R.id.tv_product_code);
        tvItemNameGdStk = view.findViewById(R.id.tv_product_name);
        tvBtach = view.findViewById(R.id.tv_batch);
        tv_cancel = view.findViewById(R.id.tv_cancel);
        tvSysUomHGdStk = view.findViewById(R.id.tv_higher_uom_load_out_good_stk_fragment);
        tvSysUomLGdStk = view.findViewById(R.id.tv_lower_uom_qty_load_out_good_stk_fragment);
        tvSysQtyGdH = view.findViewById(R.id.tv_higher_uom_qty_load_out_good_stk_fragment);
        tvSysQtyGdL = view.findViewById(R.id.tv_lower_uom_qtys_load_out_good_stk_fragment);
        tvSysQtyGdTotal = view.findViewById(R.id.tv_total_uom_qtys_load_out_good_stk_fragment);
        rlEndStkMinusGdH = view.findViewById(R.id.rl_end_stk_minus_higher_load_out_good_fragment);
        ivEndStkMinusGdH = view.findViewById(R.id.iv_minus_higher_load_out_good_fragment);
        rlEndStkMinusGdL = view.findViewById(R.id.rl_end_stk_lower_minus_load_out_good_fragment);
        ivEndStkMinusGdL = view.findViewById(R.id.iv_minus_end_stk_lower_load_out_good_fragment);
        rlEndStkPlusGdH = view.findViewById(R.id.rl_end_stk_plus_higher_load_out_good_fragment);
        ivEndStkPlusGdH = view.findViewById(R.id.iv_plus_higher_load_out_good_fragment);
        rlEndStkPlusGdL = view.findViewById(R.id.rl_end_stk_plus_lower_load_out_good_fragment);
        ivEndStkPlusGdL = view.findViewById(R.id.iv_plus_end_stk_lower_load_out_good_fragment);
        rlOffloadMinusGdH = view.findViewById(R.id.rl_offload_minus_higher_load_out_good_fragment);
        ivOffloadMinusGdH = view.findViewById(R.id.iv_minus_offload_higher_load_out_good_fragment);
        rlOffloadMinusGdL = view.findViewById(R.id.rl_offload_minus_lower_load_out_good_fragment);
        ivOffloadMinusGdL = view.findViewById(R.id.iv_minus_offload_stk_lower_load_out_good_fragment);
        rlOffloadPlusGdL = view.findViewById(R.id.rl_offload_plus_lower_load_out_good_fragment);
        ivOffloadPlusGdL = view.findViewById(R.id.iv_plus_offload_stk_lower_load_out_good_fragment);
        rlOffloadPlusGdH = view.findViewById(R.id.rl_offload_qty_plus_higher_load_out_good_fragment);
        ivOffloadPlusGdH = view.findViewById(R.id.iv_plus_offload_higher_load_out_good_fragment);
        rlAdjustMinusGdH = view.findViewById(R.id.rl_adj_minus_higher_load_out_good_fragment);
        rlAdjustPlusGdH = view.findViewById(R.id.rl_adj_plus_higher_load_out_good_fragment);
        rlAdjustMinusGdL = view.findViewById(R.id.rl_adj_lower_minus_load_out_good_fragment);
        rlAdjustPlusGdL = view.findViewById(R.id.rl_adj_plus_lower_load_out_good_fragment);
        etEndStkGdH = view.findViewById(R.id.et_end_stk_higher_load_out_good_fragment);
        etEndStkGdL = view.findViewById(R.id.et_end_stk_lower_load_out_good_fragment);
        etAdjQtyGdH = view.findViewById(R.id.et_higher_adj_load_out_fragment);
        etAdjQtyGdL = view.findViewById(R.id.et_adj_lower_load_out_fragment);
        etOffloadGdH = view.findViewById(R.id.et_offload_stk_higher_load_out_good_fragment);
        etOffloadGdL = view.findViewById(R.id.et_offload_stk_lower_load_out_good_fragment);
        btnConfirm = view.findViewById(R.id.btn_confirm_load_outfragment);
//      tvTotalBalGd = view.findViewById(R.id.tvBalanceTotal_load_out_fragment);
        spEndStkGdH = view.findViewById(R.id.sp_end_stk_higher_load_out_good_fragment);
        spEndStkGdL = view.findViewById(R.id.sp_end_stk_lower_load_out_good_fragment);
        spOffloadGdH = view.findViewById(R.id.sp_offload_stk_higher_load_out_good_fragment);
        spOffloadGdL = view.findViewById(R.id.sp_offload_stk_lower_load_out_good_fragment);
        spAdjGdH = view.findViewById(R.id.sp_higher_adj_load_out_fragment);
        tvadjhuom = view.findViewById(R.id.sp_load_in_qty_fragment_text);
        spAdjGdL = view.findViewById(R.id.sp_adj_lower_load_out_fragment);
        tvadjluom = view.findViewById(R.id.sp_load_qty_right_fragment_txt);
        relEndStkLParent = view.findViewById(R.id.rl_end_stk_lower_load_out_good_fragment);
        relEndStkHParent = view.findViewById(R.id.rl_parent_end_stk_higher_load_out_good_fragment);
        relOffloadLParent = view.findViewById(R.id.rl_parent_offload_lower_load_out_good_fragment);
        relOffloadHParent = view.findViewById(R.id.rl_parent_offload_higher_load_out_good_fragment);
        relAdjLParent = view.findViewById(R.id.rl_parent_adj_lower_load_out_good_fragment);
        relAdjParent = view.findViewById(R.id.rl_adj_qty_load_out_good_fragment);
        tvEndStkTotal = view.findViewById(R.id.tv_end_stk_total_qty_load_out_good_fragment);
        tvOffloadTotal = view.findViewById(R.id.tv_offload_stk_total_qty_load_out_good_fragment);
        tvAdjTotal = view.findViewById(R.id.tvAdjTotal_load_out_fragment);
//        tvBalance = view.findViewById(R.id.tvBalanceTotal_load_out_fragment);
        rlloadout = view.findViewById(R.id.rl_end_stkk_lower_load_out_good_fragment);
        liLloadout = view.findViewById(R.id.li_end_stk_lower_uom_load_out_good_fragment);
        relEndStk = view.findViewById(R.id.rl_end_stk_load_out_good_fragment);
        relOffload = view.findViewById(R.id.rl_offload);
        liAdjLowerUom = view.findViewById(R.id.li_adj_lower_uom_load_out_good_fragment);
        tvHUomQtypcs = view.findViewById(R.id.huomqtyinpcs);
        tvLUomQtypcs = view.findViewById(R.id.luomqtyinpcs);
        tvHUomQty = view.findViewById(R.id.huomqty);
        tvLuomQty = view.findViewById(R.id.luomqty);
        llhuomval = view.findViewById(R.id.ll_huomval);
        llluomval = view.findViewById(R.id.ll_luomval);
        llhuom = view.findViewById(R.id.llhuom);
        llluom = view.findViewById(R.id.lluom);
        tvBtach.setVisibility(view.GONE);

    }

    private void initData() {
        try{

            if(weighingItem.equals("N")) {
                String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
                // int qty = Integer.parseInt(reqQty);
                totalQty = Integer.parseInt(vanStkHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, vanStkHUom));


                if (Integer.parseInt(vanStkHQty) > 0) {

                    if (vanStkHUom.equals(uomId)) {

                        tvHUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " - " + vanStkHQty);
                    } else {
                        tvHUomQtypcs.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, vanStkHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                        tvHUomQty.setText(vanStkHQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                    }
                }else {
                    llhuomval.setVisibility(View.GONE);
                    llhuom.setVisibility(View.GONE);
                }

                totalQtyLower = Integer.parseInt(vanStkLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, vanStkLUom));

                if (Integer.parseInt(vanStkLQty) > 0) {

                        tvLUomQtypcs.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, vanStkLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        tvLuomQty.setText(vanStkLQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));



                }else{
                    llluomval.setVisibility(View.GONE);
                    llluom.setVisibility(View.GONE);
                }
            }
            else {
                String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
                // int qty = Integer.parseInt(reqQty);
                totalQtyDb = Double.parseDouble(vanStkHQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, vanStkHUom));
                llhuomval.setVisibility(View.GONE);
                llluomval.setVisibility(View.GONE);
                llluom.setVisibility(View.GONE);

                if (Double.parseDouble(vanStkHQty) > 0) {

//                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);

                    if (vanStkHUom.equals(uomId)) {

                        tvHUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + vanStkHQty);
                    } else {

                        tvHUomQtypcs.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, vanStkHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                        tvHUomQty.setText(vanStkHQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                    }
                }else {
                    llhuomval.setVisibility(View.GONE);
                    llhuom.setVisibility(View.GONE);
                }

                totalQtyLowerDb = Double.parseDouble(vanStkLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, vanStkLUom));

                if (Double.parseDouble(vanStkLQty) > 0) {


                        tvLUomQtypcs.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, vanStkLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId)  );
                        tvLuomQty.setText(vanStkLQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                }else {
                    llluomval.setVisibility(View.GONE);
                    llluom.setVisibility(View.GONE);
                }
            }
            if (weighingItem.equals("Y")) {
                etEndStkGdH.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                etEndStkGdH.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                etEndStkGdH.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                etEndStkGdH.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            } else {
                etEndStkGdH.setInputType(InputType.TYPE_CLASS_NUMBER);
                etEndStkGdH.setInputType(InputType.TYPE_CLASS_NUMBER);
                etEndStkGdH.setInputType(InputType.TYPE_CLASS_NUMBER);
                etEndStkGdH.setInputType(InputType.TYPE_CLASS_NUMBER);
            }
            if(weighingItem.equals("Y")){
                int decimalCount = 0;
                try {
                    decimalCount = Integer.parseInt(
                            StartEndDayProcessSharedPref.getweighing_decimalcount()
                    );
                } catch (Exception ignored) {}
                etAdjQtyGdH.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
                etAdjQtyGdH.setInputType(InputType.TYPE_NUMBER_FLAG_DECIMAL);
                etEndStkGdH.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
                // Force numeric keyboard with decimal
                etEndStkGdH.setRawInputType(InputType.TYPE_CLASS_NUMBER | decimalCount);
                // Optional: limit integer and decimal digits (7 digits before, 3 after for example)
                etEndStkGdH.setFilters(new InputFilter[]{ new DecimalDigitsInputFilter(7, decimalCount) });
//            etAdjQtyGdH.setFilters(new InputFilter[]{ new DecimalDigitsInputFilter(7, decimalCount) });
            }
            else {
                etEndStkGdH.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
                // Force numeric keyboard (integer)
                etEndStkGdH.setRawInputType(InputType.TYPE_CLASS_NUMBER);
                etEndStkGdH.setFilters(new InputFilter[]{ new InputFilter.LengthFilter(9) });
                etAdjQtyGdH.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
                etAdjQtyGdH.setInputType(InputType.TYPE_CLASS_NUMBER);
            }

            isunload = LoginSharedPref.getRotIsunload();
            if (isunload.equals("Y")) {
                enableView(relEndStk);
                disableView(relOffload);
                relEndStk.setVisibility(View.VISIBLE);
                relOffload.setVisibility(View.GONE);
            } else {
                disableView(relEndStk);
                enableView(relOffload);
                relEndStk.setVisibility(View.GONE);
                relOffload.setVisibility(View.VISIBLE);
            }


            tvItemCodeGdStk.setText(itemCode);
            tvItemNameGdStk.setText(itemName);
            tvSysUomHGdStk.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom));
            tvSysUomLGdStk.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkLUom));
            tvSysQtyGdH.setText(vanStkHQty);
            tvSysQtyGdL.setText(vanStkLQty);
            if (languageManager.getLang().equals("ar")){
                tvSysQtyGdTotal.setText(vanStkTotal + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(itemId));
            }
            else{
                tvSysQtyGdTotal.setText(vanStkTotal + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(itemId));
            }

            if (vanStkHQty.equals("0")) {
                tvSysUomHGdStk.setText("-");
            }

            if (vanStkLQty.equals("0")) {
                tvSysUomLGdStk.setText("-");
            }

            spEndStkGdH.setFocusableInTouchMode(true);
            spEndStkGdL.setFocusableInTouchMode(true);
            spOffloadGdH.setFocusableInTouchMode(true);
            spOffloadGdL.setFocusableInTouchMode(true);
            spAdjGdH.setFocusableInTouchMode(true);
            spAdjGdL.setFocusableInTouchMode(true);

            uomList.clear();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));


            if (isunload.equals("Y")) {
                setupSpEndStkUom();
            } else {
                setupSpOffloadUom();
            }
            setupSpAdjUom();
//        if(weighingItem.equals("Y")){
////            etAdjHQty.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
////            etAdjHQty.setInputType(InputType.TYPE_NUMBER_FLAG_DECIMAL);
//            etEndStkGdH.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
//            // Force numeric keyboard with decimal
//            etEndStkGdH.setRawInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
//            // Optional: limit integer and decimal digits (7 digits before, 3 after for example)
//            etEndStkGdH.setFilters(new InputFilter[]{ new DecimalDigitsInputFilter(7, 3) });
//        }
//        else {
//            etEndStkGdH.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
//            // Force numeric keyboard (integer)
//            etEndStkGdH.setRawInputType(InputType.TYPE_CLASS_NUMBER);
//            etEndStkGdH.setFilters(new InputFilter[]{ new InputFilter.LengthFilter(9) });
////            etAdjHQty.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
////            etAdjHQty.setInputType(InputType.TYPE_CLASS_NUMBER);
//        }
//        int decimalCount = 0;
//        try {
//            decimalCount = Integer.parseInt(
//                    StartEndDayProcessSharedPref.getweighing_decimalcount()
//            );
//        } catch (Exception ignored) {}
//
//        etEndStkGdH.setFilters(new InputFilter[]{
//                new DecimalDigitsInputFilter(5, decimalCount)
//        });
            updateAdjLowerEditableStatus();
            disableAdjHighOnly(); // Added
            disableAdjLowOnly();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void disableAdjHighOnly() {
        try {
            etAdjQtyGdH.setEnabled(false);
            etAdjQtyGdH.setFocusable(false);
            etAdjQtyGdH.setClickable(false);
            spAdjGdH.setEnabled(false);
            spAdjGdH.setClickable(false); // Added
            rlAdjustMinusGdH.setEnabled(false);
            rlAdjustPlusGdH.setEnabled(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void disableAdjLowOnly() {
        try {
            etAdjQtyGdL.setEnabled(false);
            etAdjQtyGdL.setFocusable(false);
            etAdjQtyGdL.setClickable(false); // Added
            spAdjGdL.setEnabled(false);
            spAdjGdL.setClickable(false); // Added
            rlAdjustMinusGdL.setEnabled(false);
            rlAdjustPlusGdL.setEnabled(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateAdjLowerEditableStatus() {
        try {
            double lowerQty = 0;
            if (isunload.equals("Y")) {
                lowerQty = Double.parseDouble(etEndStkGdL.getText().toString().trim());
            } else {
                lowerQty = Double.parseDouble(etOffloadGdL.getText().toString().trim());
            }
            if (lowerQty == 0) {
                adjLQty = "0";
                etAdjQtyGdL.setText(adjLQty);
                disableView(liAdjLowerUom);
            } else {
                enableView(liAdjLowerUom);
                disableAdjLowOnly();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private double getParseDouble(String value) {
        try {
            if (value == null || value.trim().isEmpty() || value.trim().equals(".")) {
                return 0.0;
            }
            return Double.parseDouble(value.trim());
        } catch (Exception e) {
            return 0.0;
        }
    }

    private void action() {
        try{
            tv_cancel.setOnClickListener(v -> dismiss());

            rlEndStkMinusGdH.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if (weighingItem.equals("N"))
                    {
                        if (Integer.parseInt(etEndStkGdH.getText().toString().trim()) > 0) {
                            int value = Integer.parseInt(etEndStkGdH.getText().toString().trim());
                            value = value - 1;
                            endStkHQty = String.valueOf(value);
                            etEndStkGdH.setText(endStkHQty);
                            calculateEndStockTotal();
                            calculateAdjHData(false);
                        }
                    }else{
                        if (getParseDouble(etEndStkGdH.getText().toString().trim()) > 0) {
                            double value = getParseDouble(etEndStkGdH.getText().toString().trim());
                            value = value - 1;
                            if(value <= 0.00)
                            {
                                value = 0;
                                endStkHQty = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", value);
                                etEndStkGdH.setText(endStkHQty);

                            }else {
//                        endStkHQty = String.valueOf(value);
                                endStkHQty = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", value);
                                etEndStkGdH.setText(endStkHQty);
                            }
                            calculateEndStockTotaldb();
                            calculateAdjHDatadb(false);
                        }
                    }
                }
            });
            ivEndStkMinusGdH.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if (weighingItem.equals("N"))
                    {
                        if (Integer.parseInt(etEndStkGdH.getText().toString().trim()) > 0) {
                            int value = Integer.parseInt(etEndStkGdH.getText().toString().trim());
                            value = value - 1;
                            endStkHQty = String.valueOf(value);
                            etEndStkGdH.setText(endStkHQty);
                            calculateEndStockTotal();
                            calculateAdjHData(false);
                        }
                    }else{
                        if (getParseDouble(etEndStkGdH.getText().toString().trim()) > 0) {
                            double value = getParseDouble(etEndStkGdH.getText().toString().trim());
                            value = value - 1;
                            if(value <= 0.00)
                            {
                                value = 0;
                                endStkHQty = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", value);
                                etEndStkGdH.setText(endStkHQty);

                            }else {
//                        endStkHQty = String.valueOf(value);
                                endStkHQty = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", value);
                                etEndStkGdH.setText(endStkHQty);
                            }
                            calculateEndStockTotaldb();
                            calculateAdjHDatadb(false);
                        }
                    }
                }
            });
            rlEndStkPlusGdH.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if(weighingItem.equals("N")){
                        if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                            int value = Integer.parseInt(etEndStkGdH.getText().toString().trim());
                            value = value + 1;
                            endStkHQty = String.valueOf(value);
                            etEndStkGdH.setText(endStkHQty);
                            calculateEndStockTotal();
                            calculateAdjHData(false);
                        } else {
                            int total = calculateEndStockTotal();
                            if (total < Integer.parseInt(vanStkTotal)) {
                                if (total + Integer.parseInt(spEndStkHUomList.get(spEndStkGdH.getSelectedItemPosition()).getUpc())
                                        <= Integer.parseInt(vanStkTotal)) {
                                    int value = Integer.parseInt(etEndStkGdH.getText().toString().trim());
                                    value = value + 1;
                                    endStkHQty = String.valueOf(value);
                                    etEndStkGdH.setText(endStkHQty);
                                    calculateEndStockTotal();
                                    calculateAdjHData(false);
                                }

                            }
                        }
                    }else{
                        if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                            double value = Double.parseDouble(etEndStkGdH.getText().toString().trim());
                            value = value + 1;
                            endStkHQty=  String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",value);

//                        endStkHQty = String.valueOf(value);
                            etEndStkGdH.setText(endStkHQty);
                            calculateEndStockTotaldb();
                            calculateAdjHDatadb(false);
                        } else {
                            double total = calculateEndStockTotaldb();
                            if (total < Double.parseDouble(vanStkTotal)) {
                                if (total + Double.parseDouble(spEndStkHUomList.get(spEndStkGdH.getSelectedItemPosition()).getUpc())
                                        <= Double.parseDouble(vanStkTotal)) {
                                    double value = Double.parseDouble(etEndStkGdH.getText().toString().trim());
                                    value = value + 1;
                                    endStkHQty=  String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",value);

//                                endStkHQty = String.valueOf(value);
                                    etEndStkGdH.setText(endStkHQty);
                                    calculateEndStockTotaldb();
                                    calculateAdjHDatadb(false);
                                }

                            }
                        }
                    }

                }
            });
            ivEndStkPlusGdH.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if(weighingItem.equals("N")){
                        if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                            int value = Integer.parseInt(etEndStkGdH.getText().toString().trim());
                            value = value + 1;
                            endStkHQty = String.valueOf(value);
                            etEndStkGdH.setText(endStkHQty);
                            calculateEndStockTotal();
                            calculateAdjHData(false);
                        } else {
                            int total = calculateEndStockTotal();
                            if (total < Integer.parseInt(vanStkTotal)) {
                                if (total + Integer.parseInt(spEndStkHUomList.get(spEndStkGdH.getSelectedItemPosition()).getUpc())
                                        <= Integer.parseInt(vanStkTotal)) {
                                    int value = Integer.parseInt(etEndStkGdH.getText().toString().trim());
                                    value = value + 1;
                                    endStkHQty = String.valueOf(value);
                                    etEndStkGdH.setText(endStkHQty);
                                    calculateEndStockTotal();
                                    calculateAdjHData(false);
                                }

                            }
                        }
                    }else{
                        if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                            double value = Double.parseDouble(etEndStkGdH.getText().toString().trim());
                            value = value + 1;
                            endStkHQty=  String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",value);

//                        endStkHQty = String.valueOf(value);
                            etEndStkGdH.setText(endStkHQty);
                            calculateEndStockTotaldb();
                            calculateAdjHDatadb(false);
                        } else {
                            double total = calculateEndStockTotaldb();
                            if (total < Double.parseDouble(vanStkTotal)) {
                                if (total + Double.parseDouble(spEndStkHUomList.get(spEndStkGdH.getSelectedItemPosition()).getUpc())
                                        <= Double.parseDouble(vanStkTotal)) {
                                    double value = Double.parseDouble(etEndStkGdH.getText().toString().trim());
                                    value = value + 1;
                                    endStkHQty=  String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",value);

//                                endStkHQty = String.valueOf(value);
                                    etEndStkGdH.setText(endStkHQty);
                                    calculateEndStockTotaldb();
                                    calculateAdjHDatadb(false);
                                }

                            }
                        }
                    }

                }
            });
            rlEndStkMinusGdL.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if (weighingItem.equals("N"))
                    {
                        if (Integer.parseInt(etEndStkGdL.getText().toString().trim()) > 0) {
                            int value = Integer.parseInt(etEndStkGdL.getText().toString().trim());
                            value = value - 1;
                            endStkLQty = String.valueOf(value);
                            etEndStkGdL.setText(endStkLQty);
                            calculateEndStockTotal();
                            calculateAdjHData(false);
                        }
                    }
                    else{
                        if (Double.parseDouble(etEndStkGdL.getText().toString().trim()) > 0) {
                            double value =Double.parseDouble(etEndStkGdL.getText().toString().trim());
                            value = value - 1;
                            endStkLQty = String.valueOf(value);
                            etEndStkGdL.setText(endStkLQty);
                            calculateEndStockTotaldb();
                            calculateAdjHDatadb(false);
                        }

                    }
                }
            });
            ivEndStkMinusGdL.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if (weighingItem.equals("N"))
                    {
                        if (Integer.parseInt(etEndStkGdL.getText().toString().trim()) > 0) {
                            int value = Integer.parseInt(etEndStkGdL.getText().toString().trim());
                            value = value - 1;
                            endStkLQty = String.valueOf(value);
                            etEndStkGdL.setText(endStkLQty);
                            calculateEndStockTotal();
                            calculateAdjHData(false);
                        }
                    }
                    else{
                        if (Double.parseDouble(etEndStkGdL.getText().toString().trim()) > 0) {
                            double value =Double.parseDouble(etEndStkGdL.getText().toString().trim());
                            value = value - 1;
                            endStkLQty = String.valueOf(value);
                            etEndStkGdL.setText(endStkLQty);
                            calculateEndStockTotaldb();
                            calculateAdjHDatadb(false);
                        }

                    }
                }
            });
            rlEndStkPlusGdL.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if (weighingItem.equals("N"))
                    {
                        if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                            int value = Integer.parseInt(etEndStkGdL.getText().toString().trim());
                            value = value + 1;
                            endStkLQty = String.valueOf(value);
                            etEndStkGdL.setText(endStkLQty);
                            calculateEndStockTotal();
                            calculateAdjHData(false);
                        } else {
                            int total = calculateEndStockTotal();
                            if (total < Integer.parseInt(vanStkTotal)) {
                                if (total + Integer.parseInt(spEndStkLUomList.get(spEndStkGdL.getSelectedItemPosition()).getUpc())
                                        <= Integer.parseInt(vanStkTotal)) {
                                    int value = Integer.parseInt(etEndStkGdL.getText().toString().trim());
                                    value = value + 1;
                                    endStkLQty = String.valueOf(value);
                                    etEndStkGdL.setText(endStkLQty);
                                    calculateEndStockTotal();
                                    calculateAdjHData(false);
                                }

                            }
                        }
                    }else
                    {
                        if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                            double value = Double.parseDouble(etEndStkGdL.getText().toString().trim());
                            value = value + 1;
                            endStkLQty = String.valueOf(value);
                            etEndStkGdL.setText(endStkLQty);
                            calculateEndStockTotaldb();
                            calculateAdjHDatadb(false);
                        } else {
                            double total = calculateEndStockTotaldb();
                            if (total < Double.parseDouble(vanStkTotal)) {
                                if (total + Double.parseDouble(spEndStkLUomList.get(spEndStkGdL.getSelectedItemPosition()).getUpc())
                                        <= Double.parseDouble(vanStkTotal)) {
                                    Double value = Double.parseDouble(etEndStkGdL.getText().toString().trim());
                                    value = value + 1;
                                    endStkLQty = String.valueOf(value);
                                    etEndStkGdL.setText(endStkLQty);
                                    calculateEndStockTotaldb();
                                    calculateAdjHDatadb(false);
                                }

                            }
                        }
                    }
                }
            });
            ivEndStkPlusGdL.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if (weighingItem.equals("N"))
                    {
                        if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                            int value = Integer.parseInt(etEndStkGdL.getText().toString().trim());
                            value = value + 1;
                            endStkLQty = String.valueOf(value);
                            etEndStkGdL.setText(endStkLQty);
                            calculateEndStockTotal();
                            calculateAdjHData(false);
                        } else {
                            int total = calculateEndStockTotal();
                            if (total < Integer.parseInt(vanStkTotal)) {
                                if (total + Integer.parseInt(spEndStkLUomList.get(spEndStkGdL.getSelectedItemPosition()).getUpc())
                                        <= Integer.parseInt(vanStkTotal)) {
                                    int value = Integer.parseInt(etEndStkGdL.getText().toString().trim());
                                    value = value + 1;
                                    endStkLQty = String.valueOf(value);
                                    etEndStkGdL.setText(endStkLQty);
                                    calculateEndStockTotal();
                                    calculateAdjHData(false);
                                }

                            }
                        }
                    }else
                    {
                        if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                            double value = Double.parseDouble(etEndStkGdL.getText().toString().trim());
                            value = value + 1;
                            endStkLQty = String.valueOf(value);
                            etEndStkGdL.setText(endStkLQty);
                            calculateEndStockTotaldb();
                            calculateAdjHDatadb(false);
                        } else {
                            double total = calculateEndStockTotaldb();
                            if (total < Double.parseDouble(vanStkTotal)) {
                                if (total + Double.parseDouble(spEndStkLUomList.get(spEndStkGdL.getSelectedItemPosition()).getUpc())
                                        <= Double.parseDouble(vanStkTotal)) {
                                    Double value = Double.parseDouble(etEndStkGdL.getText().toString().trim());
                                    value = value + 1;
                                    endStkLQty = String.valueOf(value);
                                    etEndStkGdL.setText(endStkLQty);
                                    calculateEndStockTotaldb();
                                    calculateAdjHDatadb(false);
                                }

                            }
                        }
                    }
                }
            });
            rlOffloadMinusGdH.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if(weighingItem.equals("N")){
                        if (Integer.parseInt(etOffloadGdH.getText().toString().trim()) > 0) {
                            int value = Integer.parseInt(etOffloadGdH.getText().toString().trim());
                            value = value - 1;
                            offloadHQty = String.valueOf(value);
                            etOffloadGdH.setText(offloadHQty);
                            calculateOffloadTotal();
                            calculateAdjHData(false);

                        }} else
                    {if (Double.parseDouble(etOffloadGdH.getText().toString().trim()) > 0) {
                        double value = Double.parseDouble(etOffloadGdH.getText().toString().trim());
                        value = value - 1;
                        offloadHQty = String.valueOf(value);
                        etOffloadGdH.setText(offloadHQty);
                        calculateOffloadTotalDb();
                        calculateAdjHDatadb(false);

                    }}
                }
            });
            ivOffloadMinusGdH.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if(weighingItem.equals("N")){
                        if (Integer.parseInt(etOffloadGdH.getText().toString().trim()) > 0) {
                            int value = Integer.parseInt(etOffloadGdH.getText().toString().trim());
                            value = value - 1;
                            offloadHQty = String.valueOf(value);
                            etOffloadGdH.setText(offloadHQty);
                            calculateOffloadTotal();
                            calculateAdjHData(false);

                        }} else
                    {if (Double.parseDouble(etOffloadGdH.getText().toString().trim()) > 0) {
                        double value = Double.parseDouble(etOffloadGdH.getText().toString().trim());
                        value = value - 1;
                        offloadHQty = String.valueOf(value);
                        etOffloadGdH.setText(offloadHQty);
                        calculateOffloadTotalDb();
                        calculateAdjHDatadb(false);

                    }}
                }
            });
            rlOffloadPlusGdH.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if(weighingItem.equals("N")) {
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
                    }else{
                        if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                            double value = Double.parseDouble(etOffloadGdH.getText().toString().trim());
                            value = value + 1;
                            offloadHQty = String.valueOf(value);
                            etOffloadGdH.setText(offloadHQty);
                            calculateOffloadTotalDb();
                            calculateAdjHDatadb(false);
                        } else {
                            double total = calculateOffloadTotalDb();
                            if (total < Double.parseDouble(vanStkTotal)) {
                                if (total + Double.parseDouble(spOffloadHUomList.get(spOffloadGdH.getSelectedItemPosition()).getUpc())
                                        <= Double.parseDouble(vanStkTotal)) {
                                    double value = Double.parseDouble(etOffloadGdH.getText().toString().trim());
                                    value = value + 1;
                                    offloadHQty = String.valueOf(value);
                                    etOffloadGdH.setText(offloadHQty);
                                    calculateOffloadTotalDb();
                                    calculateAdjHDatadb(false);
                                }

                            }
                        }
                    }


                }
            });
            ivOffloadPlusGdH.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if(weighingItem.equals("N")) {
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
                    }else{
                        if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                            double value = Double.parseDouble(etOffloadGdH.getText().toString().trim());
                            value = value + 1;
                            offloadHQty = String.valueOf(value);
                            etOffloadGdH.setText(offloadHQty);
                            calculateOffloadTotalDb();
                            calculateAdjHDatadb(false);
                        } else {
                            double total = calculateOffloadTotalDb();
                            if (total < Double.parseDouble(vanStkTotal)) {
                                if (total + Double.parseDouble(spOffloadHUomList.get(spOffloadGdH.getSelectedItemPosition()).getUpc())
                                        <= Double.parseDouble(vanStkTotal)) {
                                    double value = Double.parseDouble(etOffloadGdH.getText().toString().trim());
                                    value = value + 1;
                                    offloadHQty = String.valueOf(value);
                                    etOffloadGdH.setText(offloadHQty);
                                    calculateOffloadTotalDb();
                                    calculateAdjHDatadb(false);
                                }

                            }
                        }
                    }


                }
            });
            rlOffloadMinusGdL.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if(weighingItem.equals("N")){
                        if (Integer.parseInt(etOffloadGdL.getText().toString().trim()) > 0) {
                            int value = Integer.parseInt(etOffloadGdL.getText().toString().trim());
                            value = value - 1;
                            offloadLQty = String.valueOf(value);
                            etOffloadGdL.setText(offloadLQty);
                            calculateOffloadTotal();
                            calculateAdjHData(false);

                        }
                    }else{
                        if (Double.parseDouble(etOffloadGdL.getText().toString().trim()) > 0) {
                            double value = Double.parseDouble(etOffloadGdL.getText().toString().trim());
                            value = value - 1;
                            offloadLQty = String.valueOf(value);
                            etOffloadGdL.setText(offloadLQty);
                            calculateOffloadTotalDb();
                            calculateAdjHDatadb(false);

                        }
                    }
                }

            });
            ivOffloadMinusGdL.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if(weighingItem.equals("N")){
                        if (Integer.parseInt(etOffloadGdL.getText().toString().trim()) > 0) {
                            int value = Integer.parseInt(etOffloadGdL.getText().toString().trim());
                            value = value - 1;
                            offloadLQty = String.valueOf(value);
                            etOffloadGdL.setText(offloadLQty);
                            calculateOffloadTotal();
                            calculateAdjHData(false);

                        }
                    }else{
                        if (Double.parseDouble(etOffloadGdL.getText().toString().trim()) > 0) {
                            double value = Double.parseDouble(etOffloadGdL.getText().toString().trim());
                            value = value - 1;
                            offloadLQty = String.valueOf(value);
                            etOffloadGdL.setText(offloadLQty);
                            calculateOffloadTotalDb();
                            calculateAdjHDatadb(false);

                        }
                    }
                }

            });
            rlOffloadPlusGdL.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if(weighingItem.equals("N")){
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
                        }}
                    else{
                        if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                            double value = Double.parseDouble(etOffloadGdL.getText().toString().trim());
                            value = value + 1;
                            offloadLQty = String.valueOf(value);
                            etOffloadGdL.setText(offloadLQty);
                            calculateOffloadTotalDb();
                            calculateAdjHDatadb(false);

                        } else {
                            double total = calculateOffloadTotalDb();
                            if (total < Double.parseDouble(vanStkTotal)) {
                                if (total + Double.parseDouble(spOffloadLUomList.get(spOffloadGdL.getSelectedItemPosition()).getUpc())
                                        <= Double.parseDouble(vanStkTotal)) {
                                    double value = Double.parseDouble(etOffloadGdL.getText().toString().trim());
                                    value = value + 1;
                                    offloadLQty = String.valueOf(value);
                                    etOffloadGdL.setText(offloadLQty);
                                    calculateOffloadTotalDb();
                                    calculateAdjHDatadb(false);

                                }
                            }
                        }
                    }

                }
            });
            ivOffloadPlusGdL.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if(weighingItem.equals("N")){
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
                        }}
                    else{
                        if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                            double value = Double.parseDouble(etOffloadGdL.getText().toString().trim());
                            value = value + 1;
                            offloadLQty = String.valueOf(value);
                            etOffloadGdL.setText(offloadLQty);
                            calculateOffloadTotalDb();
                            calculateAdjHDatadb(false);

                        } else {
                            double total = calculateOffloadTotalDb();
                            if (total < Double.parseDouble(vanStkTotal)) {
                                if (total + Double.parseDouble(spOffloadLUomList.get(spOffloadGdL.getSelectedItemPosition()).getUpc())
                                        <= Double.parseDouble(vanStkTotal)) {
                                    double value = Double.parseDouble(etOffloadGdL.getText().toString().trim());
                                    value = value + 1;
                                    offloadLQty = String.valueOf(value);
                                    etOffloadGdL.setText(offloadLQty);
                                    calculateOffloadTotalDb();
                                    calculateAdjHDatadb(false);

                                }
                            }
                        }
                    }

                }
            });
            rlAdjustMinusGdH.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if(weighingItem.equals("N")){
                        if (Integer.parseInt(etAdjQtyGdH.getText().toString().trim()) > 0) {
                            int value = Integer.parseInt(etAdjQtyGdH.getText().toString().trim());
                            value = value - 1;
                            adjHQty = String.valueOf(value);
                            etAdjQtyGdH.setText(adjHQty);
                            calculateAdjTotal();
                            calculateBalance();
                        }
                    }else{
                        if (Double.parseDouble(etAdjQtyGdH.getText().toString().trim()) > 0) {
                            double value = Double.parseDouble(etAdjQtyGdH.getText().toString().trim());
                            value = value - 1;
                            adjHQty=String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",value);
//                    adjHQty = String.valueOf(value);
                            etAdjQtyGdH.setText(adjHQty);
                            calculateAdjTotalDb();
                            calculateBalancedb();
                        }

                    }}
            });
            rlAdjustPlusGdH.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if(weighingItem.equals("N")){
                        int total = 0;
                        if (isunload.equals("Y")) {
                            total = calculateEndStockTotal()  + calculateAdjTotal();
                        } else {
                            total =  calculateOffloadTotal() + calculateAdjTotal();
                        }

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
                    }else{
                        double total = 0.0;
                        if (isunload.equals("Y")) {
                            total = calculateEndStockTotaldb()  + calculateAdjTotalDb();
                        } else {
                            total =  calculateOffloadTotalDb() + calculateAdjTotalDb();
                        }

                        if (total < Double.parseDouble(vanStkTotal)) {
                            if (total + Double.parseDouble(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc())
                                    <= Double.parseDouble(vanStkTotal)) {
                                double value = Double.parseDouble(etAdjQtyGdH.getText().toString().trim());
                                value = value + 1;
                                adjHQty=String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",value);

//                            adjHQty = String.valueOf(value);
                                etAdjQtyGdH.setText(adjHQty);
                                calculateAdjTotalDb();
                                calculateBalancedb();
                            }

                        }
                    }
                }
            });
            rlAdjustMinusGdL.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if(weighingItem.equals("N")){
                        if (Integer.parseInt(etAdjQtyGdL.getText().toString().trim()) > 0) {
                            int value = Integer.parseInt(etAdjQtyGdL.getText().toString().trim());
                            value = value - 1;
                            adjLQty = String.valueOf(value);
                            etAdjQtyGdL.setText(adjLQty);
                            calculateAdjTotal();
                            calculateBalance();
                        }}else{
                        if (Double.parseDouble(etAdjQtyGdL.getText().toString().trim()) > 0) {
                            double value = Double.parseDouble(etAdjQtyGdL.getText().toString().trim());
                            value = value - 1;
                            adjLQty = String.valueOf(value);
                            etAdjQtyGdL.setText(adjLQty);
                            calculateAdjTotalDb();
                            calculateBalancedb();
                        }
                    }
                }
            });
            rlAdjustPlusGdL.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearFocus();
                    if(weighingItem.equals("N")){
                        int total = 0;
                        if (isunload.equals("Y")) {
                            total = calculateEndStockTotal()  + calculateAdjTotal();
                        } else {
                            total =  calculateOffloadTotal() + calculateAdjTotal();
                        }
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
                    }else
                    {
                        double total = 0.0;
                        if (isunload.equals("Y")) {
                            total = calculateEndStockTotaldb()  + calculateAdjTotalDb();
                        } else {
                            total =  calculateOffloadTotalDb() + calculateAdjTotalDb();
                        }
                        if (total < Double.parseDouble(vanStkTotal)) {
                            if (total + Double.parseDouble(spAdjLUomList.get(spAdjGdL.getSelectedItemPosition()).getUpc())
                                    <= Double.parseDouble(vanStkTotal)) {
                                double value = Double.parseDouble(etAdjQtyGdL.getText().toString().trim());
                                value = value + 1;
                                adjLQty = String.valueOf(value);
                                etAdjQtyGdL.setText(adjLQty);
                                calculateAdjTotalDb();
                                calculateBalancedb();
                            }

                        }
                    }
                }
            });

            btnConfirm.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(weighingItem.equals("N")){
                        if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                            if (calculateBalance() <= 0) {
                                int total = 0;
                                try {
                                    if (spAdjLUomList.size() == 0) {
                                        total = Integer.parseInt(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc())
                                                * Integer.parseInt(etAdjQtyGdH.getText().toString().trim());

                                    } else {
                                        total = Integer.parseInt(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc())
                                                * Integer.parseInt(etAdjQtyGdH.getText().toString().trim()) +
                                                Integer.parseInt(spAdjLUomList.get(spAdjGdL.getSelectedItemPosition()).getUpc()) *
                                                        Integer.parseInt(etAdjQtyGdL.getText().toString().trim());

                                    }

                                } catch (Exception e) {
                                }
                                if(total>=0) {

                                    listener.Confirm(endStkHUom, endStkLUom, endStkHQty, endStkLQty, offloadHUom, offloadLUom, offloadHQty, offloadLQty, adjHUom,
                                            adjLUom, adjHQty, adjLQty, excessQty, Integer.parseInt(pos), Integer.parseInt(index));
                                    dismiss();
                                }
                                else
                                {
                                    Toast.makeText(mContext, getResources().getString(R.string.Entered_qty_wrong), Toast.LENGTH_SHORT).show();
                                }
                            } else {
                                Toast.makeText(mContext, "Balance quantity must be less than or equal to 0", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            if (calculateBalance() == 0) {

                                int total = 0;
                                try {
                                    if (spAdjLUomList.size() == 0) {
                                        total = Integer.parseInt(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc())
                                                * Integer.parseInt(etAdjQtyGdH.getText().toString().trim());

                                    } else {
                                        total = Integer.parseInt(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc())
                                                * Integer.parseInt(etAdjQtyGdH.getText().toString().trim()) +
                                                Integer.parseInt(spAdjLUomList.get(spAdjGdL.getSelectedItemPosition()).getUpc()) *
                                                        Integer.parseInt(etAdjQtyGdL.getText().toString().trim());

                                    }

                                } catch (Exception e) {
                                }
                                if(total>=0) {
                                    listener.Confirm(endStkHUom, endStkLUom, endStkHQty, endStkLQty, offloadHUom, offloadLUom, offloadHQty, offloadLQty, adjHUom,
                                            adjLUom, adjHQty, adjLQty, excessQty, Integer.parseInt(pos), Integer.parseInt(index));
                                    dismiss();
                                }
                                else
                                {
                                    Toast.makeText(mContext, getResources().getString(R.string.Entered_qty_wrong), Toast.LENGTH_SHORT).show();
                                }
                            } else {
                                Toast.makeText(mContext, "Balance quantity must be 0", Toast.LENGTH_SHORT).show();
                            }
                        }}
                    else {
                        if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                            if (calculateBalancedb() <= 0) {
                                double total = 0.0;
                                try {
                                    if (spAdjLUomList.size() == 0) {
                                        total = Double.parseDouble(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc())
                                                * Double.parseDouble(etAdjQtyGdH.getText().toString().trim());

                                    } else {
                                        total = Double.parseDouble(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc())
                                                * Double.parseDouble(etAdjQtyGdH.getText().toString().trim()) +
                                                Double.parseDouble(spAdjLUomList.get(spAdjGdL.getSelectedItemPosition()).getUpc()) *
                                                        Double.parseDouble(etAdjQtyGdL.getText().toString().trim());

                                    }

                                } catch (Exception e) {
                                }
                                if(total>=0) {

                                    listener.Confirm(endStkHUom, endStkLUom, endStkHQty, endStkLQty, offloadHUom, offloadLUom, offloadHQty, offloadLQty, adjHUom,
                                            adjLUom, adjHQty, adjLQty, excessQty, Integer.parseInt(pos), Integer.parseInt(index));
                                    dismiss();
                                }
                                else
                                {
                                    Toast.makeText(mContext, getResources().getString(R.string.Entered_qty_wrong), Toast.LENGTH_SHORT).show();
                                }
                            } else {
                                Toast.makeText(mContext, "Balance quantity must be less than or equal to 0", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            if (calculateBalancedb() == 0) {

                                double total = 0.0;
                                try {
                                    if (spAdjLUomList.size() == 0) {
                                        total = Double.parseDouble(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc())
                                                * Double.parseDouble(etAdjQtyGdH.getText().toString().trim());

                                    } else {
                                        total = Double.parseDouble(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc())
                                                * Double.parseDouble(etAdjQtyGdH.getText().toString().trim()) +
                                                Double.parseDouble(spAdjLUomList.get(spAdjGdL.getSelectedItemPosition()).getUpc()) *
                                                        Double.parseDouble(etAdjQtyGdL.getText().toString().trim());

                                    }

                                } catch (Exception e) {
                                }
                                if(total>=0) {
                                    listener.Confirm(endStkHUom, endStkLUom, endStkHQty, endStkLQty, offloadHUom, offloadLUom, offloadHQty, offloadLQty, adjHUom,
                                            adjLUom, adjHQty, adjLQty, excessQty, Integer.parseInt(pos), Integer.parseInt(index));
                                    dismiss();
                                }
                                else
                                {
                                    Toast.makeText(mContext, getResources().getString(R.string.Entered_qty_wrong), Toast.LENGTH_SHORT).show();
                                }
                            } else {
                                Toast.makeText(mContext, "Balance quantity must be 0", Toast.LENGTH_SHORT).show();
                            }
                        }
                    }

                }
            });

            etEndStkGdH.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View v, boolean hasFocus) {
                    if (hasFocus) {
                        isEditing = true;
                        editTextFlag = "etEndStkH";
                        etEndStkGdH.selectAll();

                    } else {
                        isEditing = false;
                        editTextFlag = "";

                        if (etEndStkGdH.getText().length() == 0) {
                            endStkHQty = "0";
                            etEndStkGdH.setText(endStkHQty);
                        }

                        if (weighingItem.equals("N")) {
                            calculateEndStockTotal();
                            calculateAdjHData(true);
                            calculateBalance();
                        } else {
                            calculateEndStockTotaldb();
                            calculateAdjHDatadb(true);
                            calculateBalancedb();
                        }
                    }
                }
            });
            etEndStkGdH.addTextChangedListener(new TextWatcher() {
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
//                if (isEditing && s.length() > 0) {
//                    handler.postDelayed(input_finish_checker, delay);
//
//                }
                    if (!isEditing) return;
                    handler.postDelayed(input_finish_checker, delay);
                }
            });

            etEndStkGdL.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View v, boolean hasFocus) {
                    if (hasFocus) {
//                    etEndStkGdL.getText().clear();
                        isEditing = true;

                        editTextFlag = "etEndStkL";
                    } else {
                        isEditing = false;
                        editTextFlag = "";
                        if (etEndStkGdL.getText().length() == 0) {
                            endStkLQty = "0";
                            etEndStkGdL.setText(endStkLQty);
                        }
                        if(weighingItem.equals("N")) {
                            calculateEndStockTotal();
                            calculateAdjHData(true);
                        }else{
                            calculateEndStockTotaldb();
                            calculateAdjHDatadb(true);
                        }
                    }
                }
            });
            etEndStkGdL.addTextChangedListener(new TextWatcher() {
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
//                if (isEditing && s.length() > 0) {
//                    handler.postDelayed(input_finish_checker, delay);
//
//                }
                    if (!isEditing) return;
                    handler.postDelayed(input_finish_checker, delay);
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
                        if(weighingItem.equals("N")) {
                            calculateOffloadTotal();
                            calculateAdjHData(true);
                        }else{
                            calculateOffloadTotalDb();
                            calculateAdjHDatadb(true);
                        }

                    }
                }
            });
            etOffloadGdH.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    if (isEditing) {
//                    ConfirmBtnToggle(false);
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
                        if(weighingItem.equals("N")) {
                            calculateOffloadTotal();
                            calculateAdjHData(true);
                        }else {
                            calculateOffloadTotalDb();
                            calculateAdjHDatadb(true);

                        }
                    }
                }
            });
            etOffloadGdL.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    if (isEditing) {
//                    ConfirmBtnToggle(false);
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
                        runOneTime = true;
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
//                    ConfirmBtnToggle(false);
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
                        runOneTime = true;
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
//                    ConfirmBtnToggle(false);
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

    private void setupSpEndStkUom() {
        spEndStkHUomList.clear();
        spEndStkHUomList.addAll(uomList);
        int Hpos = -1;
        for (int i = 0; i < spEndStkHUomList.size(); i++) {
            if (endStkHUom.equals(spEndStkHUomList.get(i).getUomID())) {
                Hpos = i;
                break;
            }
        }
        spEndStkHAdapter = new SpinnerAdapterUOM(mContext, spEndStkHUomList);
        spEndStkGdH.setAdapter(spEndStkHAdapter);
        if (Hpos != -1) {
            spEndStkGdH.setSelection(Hpos);

        }

        spEndStkGdH.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    endStkFlagH = true;
                    loadOutHCalAutoFlag = false;
                    loadOutLCalAutoFlag = false;
                    spEndStkGdH.performClick();
                } else {
                    endStkFlagH = false;
                }
            }
        });
        spEndStkGdH.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (!endStkFlagH) {
                    etEndStkGdH.setText(endStkHQty);
                } else {

                    if (loadOutHCalAutoFlag) {
                        etEndStkGdH.setText(endStkHQty);
                        loadOutHCalAutoFlag = false;
                    } else {
                        endStkHQty = "0";
                        endStkHUom = "0";
                        etEndStkGdH.setText(endStkHQty);
                        endStkLQty = "0";
                        endStkLUom = "0";
                        etEndStkGdL.setText(endStkLQty);
                    }

                }
                endStkHUom = spEndStkHUomList.get(position).getUomID();

                //lower
                int spLPos = getEndStkLUomList();
                if (spEndStkLUomList.size() == 0) {
                    endStkLQty = "0";
                    endStkLUom = "0";
                    etEndStkGdL.setText(endStkLQty);
                    disableView(relEndStkLParent);
                } else {
                    enableView(relEndStkLParent);
                }
                spEndStkLAdapter = new SpinnerAdapterUOM(mContext, spEndStkLUomList);
                spEndStkGdL.setAdapter(spEndStkLAdapter);
                if (spLPos != -1) {
                    spEndStkGdL.setSelection(spLPos);
                }
                if (spEndStkLUomList.size() == 0) {
                    if(weighingItem.equals("N")){

                        calculateEndStockTotal();
                        calculateAdjHData(false);
                        calculateBalance();
                    }
                    else{
                        calculateEndStockTotaldb();
                        calculateAdjHDatadb(false);
                        calculateBalancedb();
                    }}



            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        spEndStkGdL.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    endStkFlagL = true;
                    loadOutLCalAutoFlag = false;
                    loadOutLCalAutoFlag = false;
                    spEndStkGdL.performClick();
                } else {
                    endStkFlagL = false;
                }
            }
        });
        spEndStkGdL.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (endStkFlagL) {
                    endStkLQty = "0";
                    etEndStkGdL.setText(endStkLQty);
                } else {
                    if (loadOutLCalAutoFlag) {
                        etEndStkGdL.setText(endStkLQty);
                        loadOutLCalAutoFlag = false;
                    } else {
                        etEndStkGdL.setText(endStkLQty);
                    }
                }

                endStkLUom = spEndStkLUomList.get(position).getUomID();
                if(weighingItem.equals("N")) {
                    calculateEndStockTotal();
                    calculateAdjHData(false);
                    calculateBalance();
                }else{
                    calculateEndStockTotaldb();
                    calculateAdjHDatadb(false);
                    calculateBalancedb();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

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
                    if(weighingItem.equals("N")) {
                        calculateOffloadTotal();
                        calculateAdjHData(false);
                        calculateBalance();
                    }else{
                        calculateOffloadTotalDb();
                        calculateAdjHDatadb(false);
                        calculateBalancedb();
                    }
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
                if(weighingItem.equals("N")) {
                    calculateOffloadTotal();
                    calculateAdjHData(false);
                    calculateBalance();
                }else{
                    calculateOffloadTotalDb();
                    calculateAdjHDatadb(false);
                    calculateBalancedb();
                }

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
            tvadjhuom.setText(ItemsUOMTableAdapter.getSingleUomName(spAdjHUomList.get(Hpos).getUomID()));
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
                        tvadjhuom.setText("-");
                        tvadjluom.setText("-");
                        etAdjQtyGdH.setText(adjHQty);
                    }
                }
                adjHUom = spAdjHUomList.get(position).getUomID();
                tvadjhuom.setText(ItemsUOMTableAdapter.getSingleUomName(spAdjHUomList.get(position).getUomID()));
                if(weighingItem.equals("N")) {
                    calculateAdjTotal();
                    calculateBalance();
                }else
                {
                    calculateAdjTotalDb();
                    calculateBalancedb();
                }
                //lower
                int spLPos = getAdjLUomList();
                if (spAdjLUomList.size() <= 0) {
                    adjLQty = "0";
                    adjLUom = "0";
                    tvadjluom.setText("-");
                    etAdjQtyGdL.setText(adjLQty);
                    disableView(relAdjLParent);
                } else {
                    enableView(relAdjLParent);
                    disableAdjLowOnly();
                }
                spAdjLAdapter = new SpinnerAdapterUOM(mContext, spAdjLUomList);

                spAdjGdL.setAdapter(spAdjLAdapter);

                if (loadOutLCalAutoFlag) {
                    if(weighingItem.equals("N")) {
                        calculateAdjLData();
                    }else{
                        calculateAdjLDatadb();

                    }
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
                tvadjluom.setText(ItemsUOMTableAdapter.getSingleUomName(spAdjLUomList.get(position).getUomID()));
                if(weighingItem.equals("N")) {
                    calculateAdjTotal();
                    calculateBalance();
                }else{
                    calculateAdjTotalDb();
                    calculateBalancedb();

                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    public int getEndStkLUomList() {
        int pos = -1;
        spEndStkLUomList.clear();
        int HUpc = Integer.valueOf(spEndStkHUomList.get(spEndStkGdH.getSelectedItemPosition()).getUpc());
        for (int i = 0; i < uomList.size(); i++) {
            if (Integer.parseInt(uomList.get(i).getUpc()) < HUpc) {
                spEndStkLUomList.add(uomList.get(i));
            }
        }
        for (int i = 0; i < spEndStkLUomList.size(); i++) {
            if (spEndStkLUomList.get(i).getUomID().equals(endStkLUom)) {
                pos = i;
            }
        }
        return pos;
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

    public void toggleAdjSection(boolean isEnable) {

        if (isEnable) {
            enableView(relAdjParent);
            disableAdjHighOnly();
            disableAdjLowOnly();
        } else {
            adjHQty = "0";
            etAdjQtyGdH.setText(adjHQty);
            adjLQty = "0";
            etAdjQtyGdL.setText(adjLQty);
//            spAdjLUomList.clear();
            if(weighingItem.equals("N"))
                calculateAdjTotal();
            else
                calculateAdjTotalDb();

            disableView(relAdjParent);
        }


    }

    private void clearFocus() {
        etEndStkGdH.clearFocus();
        etEndStkGdL.clearFocus();
        etOffloadGdH.clearFocus();
        etOffloadGdL.clearFocus();
        etAdjQtyGdH.clearFocus();
        etAdjQtyGdL.clearFocus();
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

    private void ConfirmBtnToggle(boolean flag) {
        if (flag) {
            btnConfirm.setEnabled(true);
            btnConfirm.setAlpha(1f);
        } else {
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
    private int calculateEndStockTotal() {
        int Total = 0;
        try {
            if (spEndStkLUomList.size() == 0) {
                Total = Integer.parseInt(spEndStkHUomList.get(spEndStkGdH.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etEndStkGdH.getText().toString().trim());

            } else {
                Total = Integer.parseInt(spEndStkHUomList.get(spEndStkGdH.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etEndStkGdH.getText().toString().trim()) +
                        Integer.parseInt(spEndStkLUomList.get(spEndStkGdL.getSelectedItemPosition()).getUpc()) *
                                Integer.parseInt(etEndStkGdL.getText().toString().trim());

            }

        } catch (Exception e) {
        }
        if (languageManager.getLang().equals("ar")){
            tvEndStkTotal.setText(Total + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(itemId));
        }
        else{
            tvEndStkTotal.setText(Total + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(itemId));
        }

        return Total;
    }
    //calculation
//    private double calculateEndStockTotaldb() {
//        double Total = 0;
//        try {
//            if (spEndStkLUomList.size() == 0) {
//                Total = Double.parseDouble(spEndStkHUomList.get(spEndStkGdH.getSelectedItemPosition()).getUpc())
//                        * Double.parseDouble(etEndStkGdH.getText().toString().trim());
//
//            } else {
//                Total = Double.parseDouble(spEndStkHUomList.get(spEndStkGdH.getSelectedItemPosition()).getUpc())
//                        * Double.parseDouble(etEndStkGdH.getText().toString().trim()) +
//                        Double.parseDouble(spEndStkLUomList.get(spEndStkGdL.getSelectedItemPosition()).getUpc()) *
//                                Double.parseDouble(etEndStkGdL.getText().toString().trim());
//
//            }
//
//        } catch (Exception e) {
//
//        }
//        if (languageManager.getLang().equals("ar")){
//            tvEndStkTotal.setText(Total + " (" + RouteItemsSelUOMTableAdapter.getMinUomAR(itemId) + ")");
//        }
//        else{
//            tvEndStkTotal.setText(Total + " (" + RouteItemsSelUOMTableAdapter.getMinUom(itemId) + ")");
//        }
//
//        return Total;
//    }
    private double calculateEndStockTotaldb() {
        double Total = 0;

        try {
            double hUpc = Double.parseDouble(
                    spEndStkHUomList.get(spEndStkGdH.getSelectedItemPosition()).getUpc()
            );
            double hQty = Double.parseDouble(
                    etEndStkGdH.getText().toString().trim()
            );

            if (spEndStkLUomList.size() == 0) {
                Total = hUpc * hQty;
            } else {
                double lUpc = Double.parseDouble(
                        spEndStkLUomList.get(spEndStkGdL.getSelectedItemPosition()).getUpc()
                );
                double lQty = Double.parseDouble(
                        etEndStkGdL.getText().toString().trim()
                );

                Total = (hUpc * hQty) + (lUpc * lQty);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        String formattedTotal = String.format(
                Locale.US,
                "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f",
                Total
        );

        if (languageManager.getLang().equals("ar")) {
            tvEndStkTotal.setText(
                    formattedTotal + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(itemId));
        } else {
            tvEndStkTotal.setText(
                    formattedTotal + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(itemId));
        }

        return Total;
    }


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
        if (languageManager.getLang().equals("ar")){
            tvOffloadTotal.setText(Total + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(itemId));
        }
        else{
            tvOffloadTotal.setText(Total + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(itemId));
        }

        return Total;
    }
    private double calculateOffloadTotalDb() {
        double Total = 0.0;
        try {
            if (spOffloadLUomList.size() == 0) {
                Total = Double.parseDouble(spOffloadHUomList.get(spOffloadGdH.getSelectedItemPosition()).getUpc())
                        * Double.parseDouble(etOffloadGdH.getText().toString().trim());

            } else {
                Total = Double.parseDouble(spOffloadHUomList.get(spOffloadGdH.getSelectedItemPosition()).getUpc())
                        * Double.parseDouble(etOffloadGdH.getText().toString().trim()) +
                        Double.parseDouble(spOffloadLUomList.get(spOffloadGdL.getSelectedItemPosition()).getUpc()) *
                                Double.parseDouble(etOffloadGdL.getText().toString().trim());

            }

        } catch (Exception e) {
        }
        if (languageManager.getLang().equals("ar")){
            tvOffloadTotal.setText(Total + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(itemId));
        }
        else{
            tvOffloadTotal.setText(Total + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(itemId));
        }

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
        if (languageManager.getLang().equals("ar")){
            tvAdjTotal.setText(Total + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(itemId));
        }
        else{
            tvAdjTotal.setText(Total + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(itemId));
        }
        return Total;
    }
    private double calculateAdjTotalDb() {
        double Total = 0.0;
        try {
            if (spAdjLUomList.size() == 0) {
                Total = Double.parseDouble(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc())
                        * Double.parseDouble(etAdjQtyGdH.getText().toString().trim());

            } else {
                Total = Double.parseDouble(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc())
                        * Double.parseDouble(etAdjQtyGdH.getText().toString().trim()) +
                        Double.parseDouble(spAdjLUomList.get(spAdjGdL.getSelectedItemPosition()).getUpc()) *
                                Double.parseDouble(etAdjQtyGdL.getText().toString().trim());

            }

        } catch (Exception e) {
        }
        if (languageManager.getLang().equals("ar")){
            tvAdjTotal.setText(Total + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(itemId));
        }
        else{
            tvAdjTotal.setText(Total + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(itemId));
        }
        return Total;
    }

    private int calculateBalance() {
        int total1 = 0;
        if(isunload.equals("Y")){
            total1 = calculateEndStockTotal() ;
        }else{
            total1 = calculateOffloadTotal();
        }

        if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
            if (total1 >= Integer.parseInt(vanStkTotal)) {
                toggleAdjSection(false);
            } else {
                toggleAdjSection(true);
            }
        }


        int total2 = total1 + calculateAdjTotal();
        int bal = Integer.parseInt(vanStkTotal) - total2;
//        if (bal < 0) {
//            if (languageManager.getLang().equals("ar")){
//                tvBalance.setText("0 (" + RouteItemsSelUOMTableAdapter.getMinUomAR(itemId) + ")");
//            }
//            else{
//                tvBalance.setText("0 (" + RouteItemsSelUOMTableAdapter.getMinUom(itemId) + ")");
//            }
//        } else {
//            if (languageManager.getLang().equals("ar")){
//                tvBalance.setText(bal + " (" + RouteItemsSelUOMTableAdapter.getMinUomAR(itemId) + ")");
//            }
//            else{
//                tvBalance.setText(bal + " (" + RouteItemsSelUOMTableAdapter.getMinUom(itemId) + ")");
//            }
//        }
        if (bal <= 0) {
            ConfirmBtnToggle(true);
        } else {
//            ConfirmBtnToggle(false);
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
        updateAdjLowerEditableStatus();


        return bal;
    }
    private double calculateBalancedb() {
        double total1 = 0.0;
        if(isunload.equals("Y")){
            total1 = calculateEndStockTotaldb() ;
        }else{
            total1 = calculateOffloadTotalDb();
        }

        if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
            if (total1 >= Double.parseDouble(vanStkTotal)) {
                toggleAdjSection(false);
            } else {
                toggleAdjSection(true);
            }
        }


        double total2 = total1 + calculateAdjTotalDb();
        double bal = Double.parseDouble(vanStkTotal) - total2;
//        if (bal < 0) {
//            if (languageManager.getLang().equals("ar")){
//                tvBalance.setText("0 (" + RouteItemsSelUOMTableAdapter.getMinUomAR(itemId) + ")");
//            }
//            else{
//                tvBalance.setText("0 (" + RouteItemsSelUOMTableAdapter.getMinUom(itemId) + ")");
//            }
//        } else {
//            if (languageManager.getLang().equals("ar")){
//                tvBalance.setText(bal + " (" + RouteItemsSelUOMTableAdapter.getMinUomAR(itemId) + ")");
//            }
//            else{
//                tvBalance.setText(bal + " (" + RouteItemsSelUOMTableAdapter.getMinUom(itemId) + ")");
//            }
//        }
        if (bal <= 0) {
            ConfirmBtnToggle(true);
        } else {
//            ConfirmBtnToggle(false);
        }

        if (bal < 0) {
            double b = bal;
            b = -b;
            String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", b);
//            excessQty = String.valueOf(b);
        } else if (bal == 0) {
            String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", bal);

//            excessQty = String.valueOf(bal);
        } else {
            excessQty = "0";
        }
        updateAdjLowerEditableStatus();


        return bal;
    }


    private Runnable input_finish_checker = new Runnable() {
        public void run() {
            if (System.currentTimeMillis() > (last_text_edit_time + delay - 500)) {
                switch (editTextFlag) {
                    case "etEndStkH": {
                        if(weighingItem.equals("N")) {
                            if (etEndStkGdH.getText().length() > 0) {
                                if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                                    endStkHQty = etEndStkGdH.getText().toString().trim();
                                } else {
                                    int lowerTotalQty = 0;
                                    if (spEndStkLUomList.size() != 0) {
                                        lowerTotalQty = Integer.parseInt(etEndStkGdL.getText().toString().trim()) *
                                                Integer.parseInt(spEndStkLUomList.get(spEndStkGdL.getSelectedItemPosition()).getUpc());
                                    }
                                    int balanceTotal = Integer.parseInt(vanStkTotal) - lowerTotalQty;
                                    int balanceHTotal = balanceTotal / Integer.parseInt(spEndStkHUomList.get(spEndStkGdH.getSelectedItemPosition()).getUpc());
                                    if (Integer.parseInt(etEndStkGdH.getText().toString().trim()) >= balanceHTotal) {
                                        endStkHQty = String.valueOf(balanceHTotal);
                                        etEndStkGdH.setText(endStkHQty);
                                    } else {
                                        endStkHQty = etEndStkGdH.getText().toString().trim();
                                    }
                                }
                            } else {
                                endStkHQty = "0";
                                etEndStkGdH.setText(endStkHQty);
                            }

                            calculateEndStockTotal();
                            calculateAdjHData(true);
                            calculateBalance();
                        }else{
                            if (etEndStkGdH.getText().length() > 0) {
                                if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                                    endStkHQty = etEndStkGdH.getText().toString().trim();
                                } else {
                                    double lowerTotalQty = 0;
                                    if (spEndStkLUomList.size() != 0) {
                                        lowerTotalQty = Double.parseDouble(etEndStkGdL.getText().toString().trim()) *
                                                Double.parseDouble(spEndStkLUomList.get(spEndStkGdL.getSelectedItemPosition()).getUpc());
                                    }
                                    double balanceTotal = Double.parseDouble(vanStkTotal) - lowerTotalQty;
                                    double balanceHTotal = balanceTotal / Double.parseDouble(spEndStkHUomList.get(spEndStkGdH.getSelectedItemPosition()).getUpc());
                                    if (Double.parseDouble(etEndStkGdH.getText().toString().trim()) >= balanceHTotal) {
//                                        endStkHQty = String.valueOf(balanceHTotal);
                                        endStkHQty=  String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",balanceHTotal);

                                        etEndStkGdH.setText(endStkHQty);
                                    } else {
                                        endStkHQty = etEndStkGdH.getText().toString().trim();
                                    }
                                }
                            } else {
                                endStkHQty = "0";
                                etEndStkGdH.setText(endStkHQty);
                            }

                            calculateEndStockTotaldb();
                            calculateAdjHDatadb(true);
                            calculateBalancedb();
                        }
                        etEndStkGdH.setSelection(etEndStkGdH.getText().length());
                        break;
                    }

                    case "etEndStkL": {
                        if (weighingItem.equals("N")) {
                            if (etEndStkGdL.getText().length() > 0) {
                                if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                                    endStkLQty = etEndStkGdL.getText().toString().trim();
                                } else {
                                    int higherTotalQty = Integer.parseInt(etEndStkGdH.getText().toString().trim()) *
                                            Integer.parseInt(spEndStkHUomList.get(spEndStkGdH.getSelectedItemPosition()).getUpc());
                                    int balanceTotal = Integer.parseInt(vanStkTotal) - higherTotalQty;
                                    int balanceLTotal = balanceTotal / Integer.parseInt(spEndStkLUomList.get(spEndStkGdL.getSelectedItemPosition()).getUpc());
                                    if (Integer.parseInt(etEndStkGdL.getText().toString().trim()) >= balanceLTotal) {
                                        endStkLQty = String.valueOf(balanceLTotal);
                                        etEndStkGdL.setText(endStkLQty);
                                    } else {
                                        endStkLQty = etEndStkGdL.getText().toString().trim();
                                    }
                                }

                            } else {
                                endStkLQty = "0";
                                etEndStkGdL.setText(endStkLQty);
                            }

                            calculateEndStockTotal();
                            calculateAdjHData(true);
                            calculateBalance();
                        }else{

                            if (etEndStkGdL.getText().length() > 0) {
                                if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                                    endStkLQty = etEndStkGdL.getText().toString().trim();
                                } else {
                                    double higherTotalQty = Double.parseDouble(etEndStkGdH.getText().toString().trim()) *
                                            Double.parseDouble(spEndStkHUomList.get(spEndStkGdH.getSelectedItemPosition()).getUpc());
                                    double balanceTotal = Double.parseDouble(vanStkTotal) - higherTotalQty;
                                    double balanceLTotal = balanceTotal / Double.parseDouble(spEndStkLUomList.get(spEndStkGdL.getSelectedItemPosition()).getUpc());
                                    if (Double.parseDouble(etEndStkGdL.getText().toString().trim()) >= balanceLTotal) {
                                        endStkLQty = String.valueOf(balanceLTotal);
                                        etEndStkGdL.setText(endStkLQty);
                                    } else {
                                        endStkLQty = etEndStkGdL.getText().toString().trim();
                                    }
                                }

                            } else {
                                endStkLQty = "0";
                                etEndStkGdL.setText(endStkLQty);
                            }

                            calculateEndStockTotaldb();
                            calculateAdjHDatadb(true);
                            calculateBalancedb();
                        }
                        etEndStkGdL.setSelection(etEndStkGdL.getText().length());
                        break;
                    }

                    case "etOffloadH": {
                        if(weighingItem.equals("N")) {
                            if (etOffloadGdH.getText().length() > 0) {
                                if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                                    offloadHQty = etOffloadGdH.getText().toString().trim();
                                } else {
                                    int lowerTotalQty = 0;
                                    if (spOffloadLUomList.size() != 0) {
                                        lowerTotalQty = Integer.parseInt(etOffloadGdL.getText().toString().trim()) *
                                                Integer.parseInt(spOffloadLUomList.get(spOffloadGdL.getSelectedItemPosition()).getUpc());
                                    }
                                    int balanceTotal = Integer.parseInt(vanStkTotal) - lowerTotalQty;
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
                            calculateBalance();
                        }else{
                            if (etOffloadGdH.getText().length() > 0) {
                                if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                                    offloadHQty = etOffloadGdH.getText().toString().trim();
                                } else {
                                    double lowerTotalQty = 0.0;
                                    if (spOffloadLUomList.size() != 0) {
                                        lowerTotalQty = Double.parseDouble(etOffloadGdL.getText().toString().trim()) *
                                                Double.parseDouble(spOffloadLUomList.get(spOffloadGdL.getSelectedItemPosition()).getUpc());
                                    }
                                    double balanceTotal = Double.parseDouble(vanStkTotal) - lowerTotalQty;
                                    double balanceHTotal = balanceTotal / Double.parseDouble(spOffloadHUomList.get(spOffloadGdH.getSelectedItemPosition()).getUpc());
                                    if (Double.parseDouble(etOffloadGdH.getText().toString().trim()) >= balanceHTotal) {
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

                            calculateOffloadTotalDb();
                            calculateAdjHDatadb(true);
                            calculateBalancedb();
                        }
                        etOffloadGdH.setSelection(etOffloadGdH.getText().length());
                        break;
                    }

                    case "etOffloadL": {
                        if(weighingItem.equals("N")) {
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
                            calculateBalance();
                        }else{
                            if (etOffloadGdL.getText().length() > 0) {
                                if (LoginSharedPref.getIsLoadoutExcessallow().equals("Y")) {
                                    offloadLQty = etOffloadGdL.getText().toString().trim();
                                } else {
                                    double higherTotalQty = Double.parseDouble(etOffloadGdH.getText().toString().trim()) *
                                            Double.parseDouble(spOffloadHUomList.get(spOffloadGdH.getSelectedItemPosition()).getUpc());

                                    double balanceTotal = Double.parseDouble(vanStkTotal) - higherTotalQty;
                                    double balanceHTotal = balanceTotal / Double.parseDouble(spOffloadLUomList.get(spOffloadGdL.getSelectedItemPosition()).getUpc());
                                    if (Double.parseDouble(etOffloadGdL.getText().toString().trim()) >= balanceHTotal) {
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
                            calculateOffloadTotalDb();
                            calculateAdjHDatadb(true);
                            calculateBalancedb();
                        }
                        etOffloadGdL.setSelection(etOffloadGdL.getText().length());
                        break;
                    }

                    case "etAdjH": {
                        if(weighingItem.equals("N")) {

                            if (etAdjQtyGdH.getText().length() > 0) {
                                int lowerTotalQty = 0;
                                if (spAdjLUomList.size() != 0) {
                                    lowerTotalQty = Integer.parseInt(etAdjQtyGdL.getText().toString().trim()) *
                                            Integer.parseInt(spAdjLUomList.get(spAdjGdL.getSelectedItemPosition()).getUpc());
                                }
                                int balanceTotal = Integer.parseInt(vanStkTotal) - (lowerTotalQty + calculateOffloadTotal() + calculateEndStockTotal());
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
                        }else{
                            if (etAdjQtyGdH.getText().length() > 0) {
                                double lowerTotalQty = 0.0;
                                if (spAdjLUomList.size() != 0) {
                                    lowerTotalQty = Double.parseDouble(etAdjQtyGdL.getText().toString().trim()) *
                                            Double.parseDouble(spAdjLUomList.get(spAdjGdL.getSelectedItemPosition()).getUpc());
                                }
                                double balanceTotal = Double.parseDouble(vanStkTotal) - (lowerTotalQty + calculateOffloadTotal() + calculateEndStockTotal());
                                double balanceHTotal = balanceTotal / Double.parseDouble(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc());
                                if (Double.parseDouble(etAdjQtyGdH.getText().toString().trim()) >= balanceHTotal) {
//                                    adjHQty = String.valueOf(balanceHTotal);
                                    adjHQty=String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",balanceHTotal);

                                    etAdjQtyGdH.setText(adjHQty);
                                } else {
                                    adjHQty = etAdjQtyGdH.getText().toString().trim();
                                }
                            } else {
                                adjHQty = "0";
                                etAdjQtyGdH.setText(adjHQty);
                            }

                            calculateAdjTotalDb();
                            calculateBalancedb();
                        }
                        etAdjQtyGdH.setSelection(etAdjQtyGdH.getText().length());
                        break;
                    }

                    case "etAdjL": {
                        if (weighingItem.equals("N")) {
                            if (etAdjQtyGdL.getText().length() > 0) {

                                int higherTotalQty = Integer.parseInt(etAdjQtyGdH.getText().toString().trim()) *
                                        Integer.parseInt(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc());

                                int balanceTotal = Integer.parseInt(vanStkTotal) - (higherTotalQty + calculateOffloadTotal() + calculateEndStockTotal());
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
                        }else
                        {
                            if (etAdjQtyGdL.getText().length() > 0) {

                                double higherTotalQty = Double.parseDouble(etAdjQtyGdH.getText().toString().trim()) *
                                        Double.parseDouble(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc());

                                double balanceTotal = Double.parseDouble(vanStkTotal) - (higherTotalQty + calculateOffloadTotal() + calculateEndStockTotal());
                                double balanceHTotal = balanceTotal / Double.parseDouble(spAdjLUomList.get(spAdjGdL.getSelectedItemPosition()).getUpc());
                                if (Double.parseDouble(etAdjQtyGdL.getText().toString().trim()) >= balanceHTotal) {
                                    adjLQty = String.valueOf(balanceHTotal);
                                    etAdjQtyGdL.setText(adjLQty);
                                } else {
                                    adjLQty = etAdjQtyGdL.getText().toString().trim();
                                }
                            } else {
                                adjLQty = "0";
                                etAdjQtyGdL.setText(adjLQty);
                            }

                            calculateAdjTotalDb();
                            calculateBalancedb();
                        }
                        etAdjQtyGdL.setSelection(etAdjQtyGdL.getText().length());
                        break;
                    }


                }

            }
        }
    };


    public void calculateAdjHData(boolean autoFlag) {
        int currentTotal = 0;
        if (isunload.equals("Y")) {
            currentTotal = calculateSysTotal() - calculateEndStockTotal();
        } else {

            currentTotal = calculateSysTotal() - calculateOffloadTotal();
        }

        for (int i = 0; i < spAdjHUomList.size(); i++) {
            if (currentTotal / Integer.parseInt(spAdjHUomList.get(i).getUpc()) != 0) {
                adjHQty = String.valueOf(currentTotal / Integer.parseInt(spAdjHUomList.get(i).getUpc()));
                adjHUom = spAdjHUomList.get(i).getUomID();
                tvadjhuom.setText(ItemsUOMTableAdapter.getSingleUomName(spAdjHUomList.get(i).getUomID()));
                loadOutHCalAutoFlag = autoFlag;
                loadOutLCalAutoFlag = autoFlag;
                etAdjQtyGdH.setText(adjHQty);
                spAdjGdH.setSelection(i);
                break;
            } else {
                if (currentTotal == 0) {
                    adjHQty = String.valueOf(currentTotal / Integer.parseInt(spAdjHUomList.get(i).getUpc()));
                    adjHUom = "0";
                    tvadjhuom.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom));
                    etAdjQtyGdH.setText(adjHQty);
                    spAdjGdH.setSelection(0);
                }
            }
        }
        calculateAdjLData();

    }
    //    public void calculateAdjHDatadb(boolean autoFlag) {
//        double currentTotal = 0.0;
//        if (isunload.equals("Y")) {
//            currentTotal = calculateSysTotaldb() - calculateEndStockTotaldb();
//        } else {
//
//            currentTotal = calculateSysTotaldb() - calculateOffloadTotalDb();
//        }
//
//        for (int i = 0; i < spAdjHUomList.size(); i++) {
//            if (currentTotal / Double.parseDouble(spAdjHUomList.get(i).getUpc()) != 0) {
//                adjHQty = String.valueOf(currentTotal / Double.parseDouble(spAdjHUomList.get(i).getUpc()));
//                adjHUom = spAdjHUomList.get(i).getUomID();
//                loadOutHCalAutoFlag = autoFlag;
//                loadOutLCalAutoFlag = autoFlag;
//                etAdjQtyGdH.setText(adjHQty);
//                spAdjGdH.setSelection(i);
//                break;
//            } else {
//                if (currentTotal == 0) {
//                    adjHQty = String.valueOf(currentTotal / Double.parseDouble(spAdjHUomList.get(i).getUpc()));
//                    adjHUom = "0";
//                    etAdjQtyGdH.setText(adjHQty);
//                    spAdjGdH.setSelection(0);
//                }
//            }
//        }
//        calculateAdjLDatadb();
//
//    }
    public void calculateAdjHDatadb(boolean autoFlag) {

        double currentTotal = 0.0;
        if (isunload.equals("Y")) {
            currentTotal = calculateSysTotaldb() - calculateEndStockTotaldb();
        } else {
            currentTotal = calculateSysTotaldb() - calculateOffloadTotalDb();
        }

        // 🔹 get decimal count once
        int decimalCount = 0;
        try {
            decimalCount = Integer.parseInt(
                    StartEndDayProcessSharedPref.getweighing_decimalcount()
            );
        } catch (Exception ignored) {}

        for (int i = 0; i < spAdjHUomList.size(); i++) {

            if (currentTotal / Double.parseDouble(spAdjHUomList.get(i).getUpc()) != 0) {

                adjHQty = String.format(
                        Locale.US,
                        "%." + decimalCount + "f",
                        currentTotal / Double.parseDouble(spAdjHUomList.get(i).getUpc())
                );

                adjHUom = spAdjHUomList.get(i).getUomID();
                tvadjhuom.setText(ItemsUOMTableAdapter.getSingleUomName(spAdjHUomList.get(i).getUomID()));
                loadOutHCalAutoFlag = autoFlag;
                loadOutLCalAutoFlag = autoFlag;
                etAdjQtyGdH.setText(adjHQty);
                spAdjGdH.setSelection(i);
                break;

            } else {
                if (currentTotal == 0) {

                    adjHQty = String.format(
                            Locale.US,
                            "%." + decimalCount + "f",
                            currentTotal / Double.parseDouble(spAdjHUomList.get(i).getUpc())
                    );

                    adjHUom = "0";
                    tvadjhuom.setText("-");
                    etAdjQtyGdH.setText(adjHQty);
                    spAdjGdH.setSelection(0);
                }
            }
        }

        calculateAdjLDatadb();
    }


    public void calculateAdjLData() {
        int currentTotal = 0;
        if (isunload.equals("Y")) {
            currentTotal = calculateSysTotal() - calculateEndStockTotal();

        } else {
            currentTotal = calculateSysTotal() - calculateOffloadTotal();
        }

        int loadInBalance = currentTotal - ((Integer.parseInt(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc()) *
                Integer.parseInt(etAdjQtyGdH.getText().toString().trim())));

        for (int i = 0; i < spAdjLUomList.size(); i++) {

            if (loadInBalance % Integer.parseInt(spAdjLUomList.get(i).getUpc()) == 0) {
                adjLQty = String.valueOf(loadInBalance / Integer.parseInt(spAdjLUomList.get(i).getUpc()));
                etAdjQtyGdL.setText(adjLQty);
                adjLUom = spAdjLUomList.get(i).getUomID();
                tvadjluom.setText(ItemsUOMTableAdapter.getSingleUomName(spAdjLUomList.get(i).getUomID()));
                spAdjGdL.setSelection(i);
                break;
            }

        }

        calculateAdjTotal();
        calculateBalance();
    }
    public void calculateAdjLDatadb() {
        double currentTotal = 0.0;
        if (isunload.equals("Y")) {
            currentTotal = calculateSysTotaldb() - calculateEndStockTotaldb();

        } else {
            currentTotal = calculateSysTotaldb() - calculateOffloadTotalDb();
        }

        double loadInBalance = currentTotal - ((Double.parseDouble(spAdjHUomList.get(spAdjGdH.getSelectedItemPosition()).getUpc()) *
                Double.parseDouble(etAdjQtyGdH.getText().toString().trim())));

        for (int i = 0; i < spAdjLUomList.size(); i++) {

            if (loadInBalance % Double.parseDouble(spAdjLUomList.get(i).getUpc()) == 0) {
                adjLQty = String.valueOf(loadInBalance / Double.parseDouble(spAdjLUomList.get(i).getUpc()));
                etAdjQtyGdL.setText(adjLQty);
                adjLUom = spAdjLUomList.get(i).getUomID();
                tvadjluom.setText(ItemsUOMTableAdapter.getSingleUomName(spAdjLUomList.get(i).getUomID()));
                spAdjGdL.setSelection(i);
                break;
            }

        }

        calculateAdjTotalDb();
        calculateBalancedb();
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
    public double calculateSysTotaldb() {

        double systotal = 0.0;
        try {

            systotal = (Double.parseDouble(vanStkHQty) * Double.parseDouble(getUpc(vanStkHUom))) +
                    (Double.parseDouble(vanStkLQty) * Double.parseDouble(getUpc(vanStkLUom)));

        } catch (Exception e) {

        }
        return systotal;
    }
}