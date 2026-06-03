package com.product.sfa.inventory.loadin.loadindetails;

import android.annotation.TargetApi;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.Gravity;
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

import androidx.fragment.app.DialogFragment;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class LoadInDetailFragmentNew extends DialogFragment  {


    String lid_prd_ID, prd_Name, prd_NameArabic, prd_Code, lid_ID, EndStock_H_UOM, lod_EndStock_H_Qty,
            EndStock_L_UOM, lod_EndStock_L_Qty, Fresh_H_UOM, lid_HigherQty, Fresh_L_UOM,
            lid_LowerQty, Final_H_UOM, Final_H_Qty, Final_L_UOM, Final_L_Qty, Adj_H_UOM, Adj_L_UOM,
            lid_AdjHigherQty, lid_AdjLowerQty, LI_H_UOM, LI_H_Qty, LI_L_UOM, LI_L_Qty;
View batch_header;
    String pos, index,weighingItem="";

    Context mContext;
    View view;
    TextView tvHUomQtypcs,tvLUomQtypcs,tvHUomQty,tvLuomQty,tvadjhuom,tvadjluom;
    TextView tvPrdCode, tvPrdName, tvSysHUom, tvSysLUom, tvSysHQty, tvSysLQty, tvSysTotal, tvBalanceTotal;
    EditText etAdjHQty, etAdjLQty, etLoadInHQty, etLoadInLQty;
    Spinner spAdjHUom, spAdjLUom, spLoadInHUom, spLoadInLUom;
    TextView tv_batch,tvAdjTotal, tvLoadInTotal;
    RelativeLayout ivAdjHPlus, ivAdjLPlus, ivAdjHMinus, ivAdjLMinus;
    ImageView ivfinLMinus,ivfinLPlus;
//    RelativeLayout ivAdjHPlus, ivAdjLPlus, ivAdjHMinus, ivAdjLMinus;
    //ImageView ivLoadInHPlus, ivLoadInLPlus, ivLoadInHMinus, ivLoadInLMinus;
    RelativeLayout ivLoadInHPlus, ivLoadInLPlus, ivLoadInHMinus, ivLoadInLMinus;
    LinearLayout rel_LAdjUomParent, rel_LLoadInUomParent;
    RelativeLayout tv_cancel;
    TextView btnConfirm;

    LanguageManager languageManager;

LinearLayout llhuomval,llluomval,llhuom,llluom;
    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spAdjHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spAdjLUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spLoadInHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spLoadInLUomList = new ArrayList<>();


    SpinnerAdapterUOM spAdjHUomAdapter;
    SpinnerAdapterUOM spAdjLUomAdapter;
    SpinnerAdapterUOM spLoadInHUomAdapter;
    SpinnerAdapterUOM spLoadInLUomAdapter;

    LoadInDetailsListener listener;
    Handler handler = new Handler();
    long last_text_edit_time = 0;
    long delay = 1;
    boolean runOneTime = false;


    boolean adjFlagH = false;
    boolean adjFlagL = false;
    boolean loadInFlagH = false;
    boolean loadInFlagL = false;
    boolean loadInHCalAutoFlag = false;
    boolean loadInLCalAutoFlag = false;
    boolean isEditing = false;
    String editTextFlag = "";
    int totalQty = 0,totalQtyLower=0;
    double totalQtyLowerDb=0.0,totalQtyDb=0.0;

    public LoadInDetailFragmentNew() {

    }


    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        ItemsUOMTableAdapter.init(context);
        RouteItemsSelUOMTableAdapter.init(mContext);
        this.mContext = context;
        listener = (LoadInDetailsListener) context;
        languageManager = new LanguageManager(mContext);

    }

//    public void onStart() {
//        super.onStart();
//
//        Dialog dialog = getDialog();
//        if (dialog != null) {
//            Window window = dialog.getWindow();
//            if (window != null) {
//                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
//                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
//            }
//        }
//
//    }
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

        view = inflater.inflate(R.layout.fragment_load_in_new, container, false);
        getIntentData();
        cast(view);
        initData();
        action();
        return view;
    }

    private void getIntentData() {

        lid_prd_ID = getArguments().getString("lid_prd_ID");
        prd_Name = getArguments().getString("prd_Name");
        prd_NameArabic = getArguments().getString("prd_NameArabic");
        prd_Code = getArguments().getString("prd_Code");
        lid_ID = getArguments().getString("lid_ID");
        EndStock_H_UOM = getArguments().getString("EndStock_H_UOM");
        lod_EndStock_H_Qty = getArguments().getString("lod_EndStock_H_Qty");
        EndStock_L_UOM = getArguments().getString("EndStock_L_UOM");
        lod_EndStock_L_Qty = getArguments().getString("lod_EndStock_L_Qty");
        Fresh_H_UOM = getArguments().getString("Fresh_H_UOM");
        lid_HigherQty = getArguments().getString("lid_HigherQty");
        Fresh_L_UOM = getArguments().getString("Fresh_L_UOM");
        lid_LowerQty = getArguments().getString("lid_LowerQty");
        Final_H_UOM = getArguments().getString("Final_H_UOM");
        Final_H_Qty = getArguments().getString("Final_H_Qty");
        Final_L_UOM = getArguments().getString("Final_L_UOM");
        Final_L_Qty = getArguments().getString("Final_L_Qty");
        Adj_H_UOM = getArguments().getString("Adj_H_UOM");
        Adj_L_UOM = getArguments().getString("Adj_L_UOM");
        lid_AdjHigherQty = getArguments().getString("lid_AdjHigherQty");
        lid_AdjLowerQty = getArguments().getString("lid_AdjLowerQty");
        LI_H_UOM = getArguments().getString("LI_H_UOM");
        LI_H_Qty = getArguments().getString("LI_H_Qty");
        LI_L_UOM = getArguments().getString("LI_L_UOM");
        LI_L_Qty = getArguments().getString("LI_L_Qty");
        index = getArguments().getString("index");
        pos = getArguments().getString("pos");
        weighingItem = getArguments().getString("weighing_item");

    }


    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
    }


    private void cast(View view) {

//        tvPrdCode = view.findViewById(R.id.iv_image_load_in);
//        tvPrdName = view.findViewById(R.id.tv_item_name_load_in);
        tvSysHUom = view.findViewById(R.id.tv_case_load_in_fragment);
        tvSysLUom = view.findViewById(R.id.tv_pc_Load_in_fragment);
        tvSysHQty = view.findViewById(R.id.tv_case_price_load_in_fragment);
        tvSysLQty = view.findViewById(R.id.tv_pc_price_load_in_fragment);
        tvSysTotal = view.findViewById(R.id.tv_case_);
        spAdjHUom = view.findViewById(R.id.sp_adj_load_in_fragment);
        spAdjLUom = view.findViewById(R.id.sp_adj_right_load_in_fragment);
        etAdjHQty = view.findViewById(R.id.et_minus_adj_load_in_fragment);
        etAdjLQty = view.findViewById(R.id.et_adj_right_load_in_fragment);

        spLoadInHUom = view.findViewById(R.id.sp_load_in_qty_fragment);
        tvadjhuom = view.findViewById(R.id.sp_load_in_qty_fragment_text);
        spLoadInLUom = view.findViewById(R.id.sp_load_qty_right_fragment);
        tvadjluom = view.findViewById(R.id.sp_load_qty_right_fragment_txt);
        etLoadInHQty = view.findViewById(R.id.et_load_qty_fragment);
        etLoadInLQty = view.findViewById(R.id.et_load_qty_right_fragment);
        tvAdjTotal = view.findViewById(R.id.tvAdjTotal);
        tvLoadInTotal = view.findViewById(R.id.tvLoadInTotal);
//         ivAdjHPlus = view.findViewById(R.id.iv_plus_load_in_fragment);
//        ivAdjLPlus = view.findViewById(R.id.iv_plus_adj_right_load_in_fragment);
//        ivAdjHMinus = view.findViewById(R.id.iv_minus_adj_load_in_fragment);
//        ivAdjLMinus = view.findViewById(R.id.iv_minus_adj_right_load_in_frag);
        batch_header =  view.findViewById(R.id.layout_header_placeholder);
        tvPrdCode =batch_header.findViewById(R.id.tv_product_code);
        tv_batch =batch_header.findViewById(R.id.tv_batch);
        tvPrdName = batch_header.findViewById(R.id.tv_product_name);
        tvHUomQtypcs = batch_header.findViewById(R.id.huomqtyinpcs);
        tvLUomQtypcs = batch_header.findViewById(R.id.luomqtyinpcs);
        tvHUomQty = batch_header.findViewById(R.id.huomqty);
        tvLuomQty = batch_header.findViewById(R.id.luomqty);
        llhuomval = batch_header.findViewById(R.id.ll_huomval);
        llluomval = batch_header.findViewById(R.id.ll_luomval);
        llhuom = batch_header.findViewById(R.id.llhuom);
        llluom = batch_header.findViewById(R.id.lluom);
        ivAdjHPlus = view.findViewById(R.id.rl_adj_plus_higher_delivery_detail_fragment);
        ivAdjLPlus = view.findViewById(R.id.rl_adj_plus_lower_load_in_frag);
        ivAdjHMinus = view.findViewById(R.id.rl_adj_minus_higher_delivery_detail_fragment);

        ivAdjLMinus = view.findViewById(R.id.rl_adj_lower_minus_higher_load_in_frag);
        ivfinLMinus = view.findViewById(R.id.btn_final_pcs_minus);
        ivfinLPlus = view.findViewById(R.id.btn_final_pcs_plus);
//        ivLoadInHPlus = view.findViewById(R.id.iv_plus_load_qty_fragment);
//        ivLoadInLPlus = view.findViewById(R.id.iv_plus_load_qty_right_fragment);
//        ivLoadInHMinus = view.findViewById(R.id.iv_minus_load_qty_fragment);
//        ivLoadInLMinus = view.findViewById(R.id.iv_minus_right_load_qty_fragment);
        ivLoadInHPlus = view.findViewById(R.id.rl_li_qty_plus_higher_load_in_frag);
        ivLoadInLPlus = view.findViewById(R.id.rl_li_plus_lower_load_in_frag);
        ivLoadInHMinus = view.findViewById(R.id.rl_li_minus_higher_load_in_frag);
        ivLoadInLMinus = view.findViewById(R.id.rl_li_minus_lower_load_in_frag);
        rel_LAdjUomParent = view.findViewById(R.id.rl_parent_adj_lower_load_in_frag);
        rel_LLoadInUomParent = view.findViewById(R.id.rl_parent_li_lower_load_in_frag);
        btnConfirm = view.findViewById(R.id.btn_confirm_load_in_fragment);
        tv_cancel = view.findViewById(R.id.rl_header_cancel);
//        tvBalanceTotal = view.findViewById(R.id.tv_balance_total);


    }
    private InputFilter getDecimalLimitFilter(int decimalDigits) {
        return new InputFilter() {
            @TargetApi(Build.VERSION_CODES.N)
            @Override
            public CharSequence filter(CharSequence source, int start, int end,
                                       Spanned dest, int dstart, int dend) {

                // Build new text
                String before = dest.subSequence(0, dstart).toString();
                String after  = dest.subSequence(dend, dest.length()).toString();
                String newText = before + source.subSequence(start, end) + after;

                // ✅ ALLOW empty
                if (newText.isEmpty()) return null;

                // ✅ ALLOW "." as first input
                if (newText.equals(".")) return null;

                // ✅ ALLOW "0."
                if (newText.equals("0.")) return null;

                // ❌ Prevent multiple dots
                if (newText.chars().filter(ch -> ch == '.').count() > 1) {
                    return "";
                }

                // ✅ Limit decimal places
                if (newText.contains(".")) {
                    int index = newText.indexOf('.');
                    int decimals = newText.length() - index - 1;
                    if (decimals > decimalDigits) {
                        return "";
                    }
                }

                return null; // accept change
            }
        };
    }

    private double toDouble(String val) {
        if (val == null || val.isEmpty() || val.trim().equals(".") || val.trim().equals("-") || val.trim().equals("-.")) {
            return 0.0;
        }
        try {
            return Double.parseDouble(val.trim().replace(",", ""));
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private void initData() {
        tvPrdCode.setText(prd_Code);
        tv_batch.setVisibility(View.GONE);
        if(weighingItem.equals("N")) {
            String uomId = RouteItemsTableAdapter.getBaseUom(lid_prd_ID);
            // int qty = Integer.parseInt(reqQty);
            totalQty = Integer.parseInt(Final_H_Qty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(lid_prd_ID, Final_H_UOM));


            if (Integer.parseInt(Final_H_Qty) > 0) {

//                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);

                if (Final_H_UOM.equals(uomId)) {

                    tvHUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(Final_H_UOM) + " - " + Final_H_Qty);
                } else {

//                        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
                    tvHUomQtypcs.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(Final_H_UOM) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(lid_prd_ID, Final_H_UOM) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                    tvHUomQty.setText(Final_H_Qty + " " + ItemsUOMTableAdapter.getSingleUomName(Final_H_UOM) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                }
            }

            totalQtyLower = Integer.parseInt(Final_L_Qty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(lid_prd_ID, Final_L_UOM));

            if (Integer.parseInt(Final_L_Qty) > 0) {

//                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);

                if (Final_H_UOM.equals(uomId)) {

                    tvLUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(Final_L_UOM) + " - " + Final_L_Qty);
                } else {

//                        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);
                    tvLUomQtypcs.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(Final_L_UOM) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(lid_prd_ID, Final_L_UOM) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId)  );
                    tvLuomQty.setText(Final_L_Qty + " " + ItemsUOMTableAdapter.getSingleUomName(Final_L_UOM) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                }
            }else{
                llluomval.setVisibility(View.GONE);
                llluom.setVisibility(View.GONE);
            }
        }
        else {
            String uomId = RouteItemsTableAdapter.getBaseUom(lid_prd_ID);
            // int qty = Integer.parseInt(reqQty);
            totalQtyDb = Double.parseDouble(Final_H_Qty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(lid_prd_ID, Final_H_UOM));
            llhuomval.setVisibility(View.GONE);
            llluomval.setVisibility(View.GONE);
            llluom.setVisibility(View.GONE);

            if (Double.parseDouble(Final_H_Qty) > 0) {

//                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);

                if (Final_H_UOM.equals(uomId)) {

                    tvHUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(Final_H_UOM) + " = " + Final_H_Qty);
                } else {

                    tvHUomQtypcs.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(Final_H_UOM) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(lid_prd_ID, Final_H_UOM) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                    tvHUomQty.setText(Final_H_Qty + " " + ItemsUOMTableAdapter.getSingleUomName(Final_H_UOM) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                }
            }

            totalQtyLowerDb = Double.parseDouble(Final_L_Qty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(lid_prd_ID, Final_L_UOM));

            if (Double.parseDouble(Final_L_Qty) > 0) {

//                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);

                if (Final_H_UOM.equals(uomId)) {

                    tvLUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(Final_L_UOM) + " - " + Final_L_Qty);
                } else {

                    tvLUomQtypcs.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(Final_L_UOM) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(lid_prd_ID, Final_L_UOM) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId)  );
                    tvLuomQty.setText(Final_L_Qty + " " + ItemsUOMTableAdapter.getSingleUomName(Final_L_UOM) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                }
            }
        }
        if (weighingItem.equals("Y")){ // Allow decimals
//            etAdjHQty.setInputType(
//                    InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL
//            );
//            etAdjHQty.setFilters(new InputFilter[]{
//                    new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
//            });
//            etAdjHQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
//            etAdjHQty.setFilters(new InputFilter[]{
//                    getDecimalLimitFilter(Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
//            });
           } else {
            // Only integers

            etAdjHQty.setInputType(
                    InputType.TYPE_CLASS_NUMBER
            );
            etAdjHQty.setFilters(new InputFilter[]{
                    new InputFilter.LengthFilter(10),
                    new DecimalDigitsInputFilter(false,0)
            });
            etAdjLQty.setInputType(
                    InputType.TYPE_CLASS_NUMBER
            );
            etAdjLQty.setFilters(new InputFilter[]{
                    new InputFilter.LengthFilter(10),
                    new DecimalDigitsInputFilter(false,0)
            });
            etLoadInHQty.setInputType(
                    InputType.TYPE_CLASS_NUMBER
            );
            etLoadInHQty.setFilters(new InputFilter[]{
                    new DecimalDigitsInputFilter(false,0)
            });
            etLoadInLQty.setInputType(
                    InputType.TYPE_CLASS_NUMBER
            );
            etLoadInLQty.setFilters(new InputFilter[]{
                    new DecimalDigitsInputFilter(false,0)
            });

        }

        if(languageManager.getLang().equals("en")){
            tvPrdName.setText(prd_Name);
        }else {
            tvPrdName.setText(prd_NameArabic);
        }
        tvSysHUom.setText(ItemsUOMTableAdapter.getSingleUomName(Final_H_UOM));
        tvSysLUom.setText(ItemsUOMTableAdapter.getSingleUomName(Final_L_UOM));
        if(weighingItem.equals("Y")) {
            String decimalCount = StartEndDayProcessSharedPref.getweighing_decimalcount();

            double csQty = toDouble(Final_H_Qty);
            double pcQty = toDouble(Final_L_Qty);
            tvSysHQty.setText((String.format(Locale.US, "%." + decimalCount + "f", csQty)));
            tvSysLQty.setText((String.format(Locale.US, "%." + decimalCount + "f", pcQty)));
        }else {
            tvSysHQty.setText(Final_H_Qty);
            tvSysLQty.setText(Final_L_Qty);
        }

        if(Final_H_Qty.equals("0")){
            tvSysHUom.setText("-");
        }

        if(Final_L_Qty.equals("0")){
            tvSysLUom.setText("-");
        }


        uomList.clear();
        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(lid_prd_ID));
        String decimalCount = StartEndDayProcessSharedPref.getweighing_decimalcount();

        if(languageManager.getLang().equals("en")) {
            if(weighingItem.equals("Y")){

                double csQty = toDouble(String.valueOf(calculateSysTotalDb()));
                tvSysTotal.setText( (String.format(Locale.US, "%." + decimalCount + "f", csQty)) + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(lid_prd_ID));
            }
            else {
                tvSysTotal.setText( calculateSysTotal() + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(lid_prd_ID) );
            }
        }else{
            if(weighingItem.equals("Y")){
                double csQty = toDouble(String.valueOf(calculateSysTotalDb()));
                tvSysTotal.setText( (String.format(Locale.US, "%." + decimalCount + "f", csQty)) + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(lid_prd_ID) );
//                tvSysTotal.setText("(" + calculateSysTotalDb() + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(lid_prd_ID) + ")");

            }
            else {

                tvSysTotal.setText( calculateSysTotal() + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(lid_prd_ID) );
            }

        }
        String editStatus= LoginSharedPref.getIsloadinedit();
        if(editStatus.equals("N"))
        {
            spLoadInHUom.setFocusableInTouchMode(false);
            spLoadInLUom.setFocusableInTouchMode(false);
            spAdjHUom.setFocusableInTouchMode(false);
            spAdjLUom.setFocusableInTouchMode(false);

            spAdjHUom.setEnabled(false);
            spAdjLUom.setEnabled(false);
            spLoadInHUom.setEnabled(false);
            spLoadInLUom.setEnabled(false);
            etAdjHQty.setEnabled(false);
            etAdjLQty.setEnabled(false);
            etLoadInHQty.setEnabled(false);
            etLoadInLQty.setEnabled(false);
            ivAdjHPlus.setEnabled(false);
            ivAdjLPlus.setEnabled(false);
            ivAdjHMinus.setEnabled(false);
            ivAdjLMinus.setEnabled(false);
            ivLoadInHPlus.setEnabled(false);
            ivLoadInLPlus.setEnabled(false);
            ivLoadInHMinus.setEnabled(false);
            ivLoadInLMinus.setEnabled(false);

            ivAdjHPlus.setAlpha(0.5f);
            ivAdjLPlus.setAlpha(0.5f);
            ivAdjHMinus.setAlpha(0.5f);
            ivAdjLMinus.setAlpha(0.5f);
            ivLoadInHPlus.setAlpha(0.5f);
            ivLoadInLPlus.setAlpha(0.5f);
            ivLoadInHMinus.setAlpha(0.5f);
            ivLoadInLMinus.setAlpha(0.5f);
            btnConfirm.setText(mContext.getResources().getString(R.string.Done));
        }
        else{
            spLoadInHUom.setFocusableInTouchMode(true);
            spLoadInLUom.setFocusableInTouchMode(true);
            spAdjHUom.setFocusableInTouchMode(true);
            spAdjLUom.setFocusableInTouchMode(true);

            spAdjHUom.setEnabled(true);
            spAdjLUom.setEnabled(true);
            spLoadInHUom.setEnabled(true);
            spLoadInLUom.setEnabled(true);
            etAdjHQty.setEnabled(true);
            etAdjLQty.setEnabled(true);
            etLoadInHQty.setEnabled(true);
            etLoadInLQty.setEnabled(true);
            ivAdjHPlus.setEnabled(true);
            ivAdjLPlus.setEnabled(true);
            ivAdjHMinus.setEnabled(true);
            ivAdjLMinus.setEnabled(true);
            ivLoadInHPlus.setEnabled(true);
            ivLoadInLPlus.setEnabled(true);
            ivLoadInHMinus.setEnabled(true);
            ivLoadInLMinus.setEnabled(true);


            ivAdjHPlus.setAlpha(1.0f);
            ivAdjLPlus.setAlpha(1.0f);
            ivAdjHMinus.setAlpha(1.0f);
            ivAdjLMinus.setAlpha(1.0f);
            ivLoadInHPlus.setAlpha(1.0f);
            ivLoadInLPlus.setAlpha(1.0f);
            ivLoadInHMinus.setAlpha(1.0f);
            ivLoadInLMinus.setAlpha(1.0f);


        }
        setupSpAdjUom();
        setupSpLoadInUom();


    }

    private void action() {
        tv_cancel.setOnClickListener(v -> dismiss());

        ivAdjHMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if(weighingItem.equals("Y")){
                    String currentText = etAdjHQty.getText().toString();

                    if (currentText.equals(".")) currentText = "0";
                    if (Double.parseDouble(currentText) > 0) {
                        double value = Double.parseDouble(etAdjHQty.getText().toString().trim());
                        value = value - 1;
                        if(value <= 0) {
                        value=0;
                            lid_AdjHigherQty = (String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",value));
                            etAdjHQty.setText(lid_AdjHigherQty);
                        }else {
                            // lid_AdjHigherQty = String.valueOf(value);
                            lid_AdjHigherQty = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", value));
                            etAdjHQty.setText(lid_AdjHigherQty);
                            // etAdjHQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",lid_AdjHigherQty));
                        }
                        calculateAdjTotalDb();
                        calculateLoadInHDataDb();
                    }else {
                        lid_AdjHigherQty = "0";
                    }
                }
                else {
                    if (Integer.parseInt(etAdjHQty.getText().toString().trim()) > 0) {
                        int value = Integer.parseInt(etAdjHQty.getText().toString().trim());
                        value = value - 1;
                        lid_AdjHigherQty = String.valueOf(value);
                        etAdjHQty.setText(lid_AdjHigherQty);

                        calculateAdjTotal();
                        calculateLoadInHData();
                    }
                }
            }
        });

        ivAdjHPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if (weighingItem.equals("Y")) {
                    String currentText = etAdjHQty.getText().toString();

                    if (currentText.equals(".")) currentText = "0";
                    double adjTotal = calculateAdjTotalDb();
                    if (adjTotal < calculateSysTotalDb()) {
                        if (adjTotal + Double.parseDouble(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc())
                                <= calculateSysTotalDb()) {
                            double value = Double.parseDouble(currentText);
                            value = value + 1;
//                            lid_AdjHigherQty = String.valueOf(value);

                            lid_AdjHigherQty = (String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",value));
                            etAdjHQty.setText(lid_AdjHigherQty);
                            //   etAdjHQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",lid_AdjHigherQty));
                            calculateAdjTotalDb();
                            calculateLoadInHDataDb();
                        }

                    }
                }
                else {
                int adjTotal = calculateAdjTotal();
                if (adjTotal < calculateSysTotal()) {
                    if (adjTotal + Integer.parseInt(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc())
                            <= calculateSysTotal()) {
                        int value = Integer.parseInt(etAdjHQty.getText().toString().trim());
                        value = value + 1;
                        lid_AdjHigherQty = String.valueOf(value);
                        etAdjHQty.setText(lid_AdjHigherQty);
                        calculateAdjTotal();
                        calculateLoadInHData();
                    }

                }
            }
            }
        });

        ivAdjLMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if (weighingItem.equals("Y")) {
                    if (Double.parseDouble(etAdjLQty.getText().toString().trim()) > 0) {
                        double value = Double.parseDouble(etAdjLQty.getText().toString().trim());
                        value = value - 1;
//                        lid_AdjLowerQty = String.valueOf(value);
//
                        lid_AdjLowerQty = (String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",value));
                          etAdjLQty.setText(lid_AdjLowerQty);
//                        etAdjHQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",lid_AdjLowerQty));
                        calculateAdjTotalDb();
                        calculateLoadInHDataDb();
                    }
                }
                else {
                if (Integer.parseInt(etAdjLQty.getText().toString().trim()) > 0) {
                    int value = Integer.parseInt(etAdjLQty.getText().toString().trim());
                    value = value - 1;
                    lid_AdjLowerQty = String.valueOf(value);
                    etAdjLQty.setText(lid_AdjLowerQty);
                    calculateAdjTotal();
                    calculateLoadInHData();
                }
            }
            }
        });
        ivfinLMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if (weighingItem.equals("Y")) {
                    if (Double.parseDouble(etAdjLQty.getText().toString().trim()) > 0) {
                        double value = Double.parseDouble(etAdjLQty.getText().toString().trim());
                        value = value - 1;
//                        lid_AdjLowerQty = String.valueOf(value);
//
                        lid_AdjLowerQty = (String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",value));
                          etAdjLQty.setText(lid_AdjLowerQty);
//                        etAdjHQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",lid_AdjLowerQty));
                        calculateAdjTotalDb();
                        calculateLoadInHDataDb();
                    }
                }
                else {
                if (Integer.parseInt(etAdjLQty.getText().toString().trim()) > 0) {
                    int value = Integer.parseInt(etAdjLQty.getText().toString().trim());
                    value = value - 1;
                    lid_AdjLowerQty = String.valueOf(value);
                    etAdjLQty.setText(lid_AdjLowerQty);
                    calculateAdjTotal();
                    calculateLoadInHData();
                }
            }
            }
        });

        ivAdjLPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if (weighingItem.equals("Y")) {
                    double adjTotal = calculateAdjTotalDb();
                    if (adjTotal < calculateSysTotalDb()) {
                        if (adjTotal + Double.parseDouble(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc())
                                <= calculateSysTotalDb()) {
                            double value = Double.parseDouble(etAdjLQty.getText().toString().trim());
                            value = value + 1;
                            lid_AdjLowerQty = (String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",value));
                            etAdjLQty.setText(lid_AdjLowerQty);
                            calculateAdjTotalDb();
                            calculateLoadInHDataDb();
                        }
                    }
                }
                else {
                int adjTotal = calculateAdjTotal();
                if (adjTotal < calculateSysTotal()) {
                    if (adjTotal + Integer.parseInt(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc())
                            <= calculateSysTotal()) {
                        int value = Integer.parseInt(etAdjLQty.getText().toString().trim());
                        value = value + 1;
                        lid_AdjLowerQty = String.valueOf(value);
                        etAdjLQty.setText(lid_AdjLowerQty);
                        calculateAdjTotal();
                        calculateLoadInHData();
                    }
                }
            }
            }
        });
 ivfinLPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFocus();
                if (weighingItem.equals("Y")) {
                    double adjTotal = calculateAdjTotalDb();
                    if (adjTotal < calculateSysTotalDb()) {
                        if (adjTotal + Double.parseDouble(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc())
                                <= calculateSysTotalDb()) {
                            double value = Double.parseDouble(etAdjLQty.getText().toString().trim());
                            value = value + 1;
                            lid_AdjLowerQty = (String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",value));
                            etAdjLQty.setText(lid_AdjLowerQty);
                            calculateAdjTotalDb();
                            calculateLoadInHDataDb();
                        }
                    }
                }
                else {
                int adjTotal = calculateAdjTotal();
                if (adjTotal < calculateSysTotal()) {
                    if (adjTotal + Integer.parseInt(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc())
                            <= calculateSysTotal()) {
                        int value = Integer.parseInt(etAdjLQty.getText().toString().trim());
                        value = value + 1;
                        lid_AdjLowerQty = String.valueOf(value);
                        etAdjLQty.setText(lid_AdjLowerQty);
                        calculateAdjTotal();
                        calculateLoadInHData();
                    }
                }
            }
            }
        });

//        ivLoadInHMinus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                clearFocus();
//                if (weighingItem.equals("Y")) {
//                    if (Double.parseDouble(etLoadInHQty.getText().toString().trim()) > 0) {
//                        double value = Double.parseDouble(etLoadInHQty.getText().toString().trim());
//                        value = value - 1;
//                        LI_H_Qty = String.valueOf(value);
//                        LI_H_Qty = (String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",value));
//                        etLoadInHQty.setText(LI_H_Qty);
//                        calculateLoadInInputTotalDb();
//                        calcuateBalanceQtyDb();
//                    }
//                }
//                else {
//                    if (Integer.parseInt(etLoadInHQty.getText().toString().trim()) > 0) {
//                        int value = Integer.parseInt(etLoadInHQty.getText().toString().trim());
//                        value = value - 1;
//                        LI_H_Qty = String.valueOf(value);
//                        etLoadInHQty.setText(LI_H_Qty);
//                        calculateLoadInInputTotal();
//                        calcuateBalanceQty();
//                    }
//                }
//            }
//        });
//
//        ivLoadInHPlus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                clearFocus();
//                if (weighingItem.equals("Y")) {
//                    double AdjTotal = calculateAdjTotal();
//                    double total = calculateSysTotalDb() - AdjTotal;
//                    double LoadInCurrentTotal = calculateLoadInInputTotalDb();
//                    if (LoadInCurrentTotal < total) {
//                        if (LoadInCurrentTotal + Double.parseDouble(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc())
//                                <= total) {
//                            double value = Double.parseDouble(etLoadInHQty.getText().toString().trim());
//                            value = value + 1;
//                            LI_H_Qty = (String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",value));
//                            etLoadInHQty.setText(LI_H_Qty);
//                            calculateLoadInInputTotalDb();
//                            calcuateBalanceQtyDb();
//                        }
//                    }
//                }
//                else {
//                int AdjTotal = calculateAdjTotal();
//                int total = calculateSysTotal() - AdjTotal;
//                int LoadInCurrentTotal = calculateLoadInInputTotal();
//                if (LoadInCurrentTotal < total) {
//                    if (LoadInCurrentTotal + Integer.parseInt(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc())
//                            <= total) {
//                        int value = Integer.parseInt(etLoadInHQty.getText().toString().trim());
//                        value = value + 1;
//                        LI_H_Qty = String.valueOf(value);
//                        etLoadInHQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",Double.parseDouble(LI_H_Qty)));
//                        calculateLoadInInputTotal();
//                        calcuateBalanceQty();
//                    }
//                }
//            }
//            }
//        });
//
//
//        ivLoadInLMinus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                clearFocus();
//                if (weighingItem.equals("Y")) {
//                    if (Double.parseDouble(etLoadInLQty.getText().toString().trim()) > 0) {
//                        double value = Double.parseDouble(etLoadInLQty.getText().toString().trim());
//                        value = value - 1;
////                        LI_L_Qty = String.valueOf(value);
////                        etLoadInLQty.setText(LI_L_Qty);
//                        LI_L_Qty = (String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",value));
//                        etLoadInLQty.setText(LI_L_Qty);
//
//                        calculateLoadInInputTotalDb();
//                        calcuateBalanceQtyDb();
//                    }
//                }
//                else {
//                    if (Integer.parseInt(etLoadInLQty.getText().toString().trim()) > 0) {
//                        int value = Integer.parseInt(etLoadInLQty.getText().toString().trim());
//                        value = value - 1;
//                        LI_L_Qty = String.valueOf(value);
//                        etLoadInLQty.setText(LI_L_Qty);
//                        calculateLoadInInputTotal();
//                        calcuateBalanceQty();
//                    }
//                }
//            }
//        });
//
//        ivLoadInLPlus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                clearFocus();
//                if (weighingItem.equals("Y")) {
//                    double AdjTotal = calculateAdjTotalDb();
//                    double total = calculateSysTotalDb() - AdjTotal;
//                    double LoadInCurrentTotal = calculateLoadInInputTotalDb();
//                    if (LoadInCurrentTotal < total) {
//                        if (LoadInCurrentTotal + Double.parseDouble(spLoadInLUomList.get(spLoadInLUom.getSelectedItemPosition()).getUpc())
//                                <= total) {
//                            double value = Double.parseDouble(etLoadInLQty.getText().toString().trim());
//                            value = value + 1;
//                            LI_L_Qty = (String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",value));
//                            etLoadInLQty.setText(LI_L_Qty);
//                            calculateLoadInInputTotalDb();
//                            calcuateBalanceQtyDb();
//                        }
//                    }
//                }
//                else {
//                    int AdjTotal = calculateAdjTotal();
//                    int total = calculateSysTotal() - AdjTotal;
//                    int LoadInCurrentTotal = calculateLoadInInputTotal();
//                    if (LoadInCurrentTotal < total) {
//                        if (LoadInCurrentTotal + Integer.parseInt(spLoadInLUomList.get(spLoadInLUom.getSelectedItemPosition()).getUpc())
//                                <= total) {
//                            int value = Integer.parseInt(etLoadInLQty.getText().toString().trim());
//                            value = value + 1;
//                            LI_L_Qty = String.valueOf(value);
//                            etLoadInLQty.setText(LI_L_Qty);
//                            calculateLoadInInputTotal();
//                            calcuateBalanceQty();
//                        }
//                    }
//                }
//            }
//        });


        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(weighingItem.equals("Y")){
                    if (qtyValidationDb()) {
                        clearFocus();
                        listener.confirm(Adj_H_UOM, Adj_L_UOM, lid_AdjHigherQty, lid_AdjLowerQty, LI_H_UOM, LI_L_UOM, LI_H_Qty, LI_L_Qty, Integer.parseInt(pos), Integer.parseInt(index));
                        dismiss();
                    }
                }
                else {

                    if (qtyValidation()) {
                        clearFocus();
                        listener.confirm(Adj_H_UOM, Adj_L_UOM, lid_AdjHigherQty, lid_AdjLowerQty, LI_H_UOM, LI_L_UOM, LI_H_Qty, LI_L_Qty, Integer.parseInt(pos), Integer.parseInt(index));
                        dismiss();
                    }
                }
            }
        });

        etAdjHQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    if (hasFocus && weighingItem.equals("Y")) {
                        etAdjHQty.setFilters(new InputFilter[]{
                                getDecimalLimitFilter(
                                        Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
                        });
                    } else {
                        etAdjHQty.setFilters(new InputFilter[]{}); // remove filter
                    }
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
                    if(weighingItem.equals("Y")){
                        calculateAdjTotalDb();
                        calculateLoadInHDataDb();
                    }
                    else {
                        calculateAdjTotal();
                        calculateLoadInHData();
                    }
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
                    if(weighingItem.equals("Y")){
                        calculateAdjTotalDb();
                        calculateLoadInHDataDb();
                    }
                    else {
                        calculateAdjTotal();
                        calculateLoadInHData();
                    }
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
                    String strText = s.toString().trim();
                    // if(strText.length() > 0){
                    handler.postDelayed(input_finish_checker, delay);
                    //   }
                }
            }
            // }
        });

        etLoadInHQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etLoadInHQty.getText().clear();
                    isEditing = true;
                    runOneTime = true;
                    editTextFlag = "etLoadInHQty";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if (etLoadInHQty.getText().length() == 0) {
                        LI_H_Qty = "0";
                        etLoadInHQty.setText(LI_H_Qty);
                    }
                }
            }
        });
        etLoadInHQty.addTextChangedListener(new TextWatcher() {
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
                    String strText = s.toString().trim();
                    // if(strText.length() > 0){
                    handler.postDelayed(input_finish_checker, delay);
                    //   }
                }
            }
            // }
        });

        etLoadInLQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    etLoadInLQty.getText().clear();
                    isEditing = true;
                    runOneTime = true;
                    editTextFlag = "etLoadInLQty";
                } else {
                    isEditing = false;
                    editTextFlag = "";
                    if (etLoadInLQty.getText().length() == 0) {
                        LI_L_Qty = "0";
                        etLoadInLQty.setText(LI_L_Qty);
                    }
                }
            }
        });
        etLoadInLQty.addTextChangedListener(new TextWatcher() {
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
                    String strText = s.toString().trim();
                    // if(strText.length() > 0){
                    handler.postDelayed(input_finish_checker, delay);
                    //   }
                }
            }
            // }
        });


    }

    private Runnable input_finish_checker = new Runnable() {
        public void run() {
            if (System.currentTimeMillis() > (last_text_edit_time + delay - 500)) {
                switch (editTextFlag) {
                    case "etAdjHQty": {
                        if (weighingItem.equals("Y")) {
                            String currentText = etAdjHQty.getText().toString();
                            if (currentText.equals(".")){
                                lid_AdjHigherQty = "0";
                            }
                            if (etAdjHQty.getText().length() > 0) {
                                if (!etAdjHQty.getText().toString().equals(".")){
                                    double lowerTotalQty = 0;
                                    if (spAdjLUomList.size() != 0) {
                                        lowerTotalQty = Double.parseDouble(etAdjLQty.getText().toString().trim()) *
                                                Double.parseDouble(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc());
                                    }
                                    double balanceTotal = calculateSysTotalDb() - lowerTotalQty;
                                    double balanceHTotal = balanceTotal / Double.parseDouble(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());
                                    try {
                                        double inputVal = Double.parseDouble(etAdjHQty.getText().toString().trim());
                                        if (inputVal > balanceHTotal) {
                                            lid_AdjHigherQty = (String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",balanceHTotal));
                                            etAdjHQty.setText(lid_AdjHigherQty);
                                        } else {
                                            lid_AdjHigherQty = etAdjHQty.getText().toString().trim();
                                        }
                                    } catch (NumberFormatException e) {
                                        lid_AdjHigherQty = (String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",balanceHTotal));
                                        etAdjHQty.setText(lid_AdjHigherQty);
                                    }
                                }
                            }
                            else {
                                lid_AdjHigherQty = "0";
                            }
                            calculateAdjTotalDb();
                            calculateLoadInHDataDb();
                        }
                        else {
                            if (etAdjHQty.getText().length() > 0) {
                                if (!isNumberValid(etAdjHQty.getText().toString().trim())) {
//                                lid_AdjHigherQty = "0";
//                                etAdjHQty.setText(lid_AdjHigherQty);
                                    etAdjHQty.setText(etAdjHQty.getText().toString().trim().replace(".", ""));
                                }
                                else {
                                    int lowerTotalQty = 0;
                                    if (spAdjLUomList.size() != 0) {
                                        lowerTotalQty = Integer.parseInt(etAdjLQty.getText().toString().trim()) *
                                                Integer.parseInt(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc());
                                    }
                                    int balanceTotal = calculateSysTotal() - lowerTotalQty;
                                    int balanceHTotal = balanceTotal / Integer.parseInt(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());
                                    try {
                                        String input = etAdjHQty.getText().toString().trim();
                                        if (!input.isEmpty()) {
                                            if (Long.parseLong(input) > balanceHTotal) {
                                                lid_AdjHigherQty = String.valueOf(balanceHTotal);
                                                etAdjHQty.setText(lid_AdjHigherQty);
                                            } else {
                                                lid_AdjHigherQty = input;
                                            }
                                        }
                                    } catch (NumberFormatException e) {
                                        lid_AdjHigherQty = String.valueOf(balanceHTotal);
                                        etAdjHQty.setText(lid_AdjHigherQty);
                                        e.printStackTrace();
                                    }
                                }
                            } else {
                                lid_AdjHigherQty = "0";
                            }
                            calculateAdjTotal();
                            calculateLoadInHData();
                        }
                        etAdjHQty.setSelection(etAdjHQty.getText().length());
                        break;
                    }
                    case "etAdjLQty": {
                        if (weighingItem.equals("Y")) {
                            if (etAdjLQty.getText().length() > 0) {
                                double higherTotalQty = 0;
                                try {
                                    higherTotalQty = Double.parseDouble(etAdjHQty.getText().toString().trim()) *
                                            Double.parseDouble(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());
                                } catch (NumberFormatException e) {}
                                double balanceTotal = calculateSysTotalDb() - higherTotalQty;
                                double balanceLTotal = balanceTotal / Double.parseDouble(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc());
                                try {
                                    if (Double.parseDouble(etAdjLQty.getText().toString().trim()) > balanceLTotal) {
                                        lid_AdjLowerQty = (String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",balanceLTotal));
                                        etAdjLQty.setText(lid_AdjLowerQty);
                                    } else {
                                        lid_AdjLowerQty = etAdjLQty.getText().toString().trim();
                                    }
                                } catch (NumberFormatException e) {
                                    lid_AdjLowerQty = (String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",balanceLTotal));
                                    etAdjLQty.setText(lid_AdjLowerQty);
                                }
                            } else {
                                lid_AdjLowerQty = "0";
                            }
                            calculateAdjTotalDb();
                            calculateLoadInHDataDb();
                        }
                        else {
                            if (etAdjLQty.getText().length() > 0) {
                                if (!isNumberValid(etAdjLQty.getText().toString().trim())) {
                                    etAdjLQty.setText(etAdjLQty.getText().toString().trim().replace(".", ""));
                                }
                                else {
                                    int higherTotalQty = 0;
                                    try {
                                        higherTotalQty = Integer.parseInt(etAdjHQty.getText().toString().trim()) *
                                                Integer.parseInt(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());
                                    } catch(NumberFormatException e) {}
                                    int balanceTotal = calculateSysTotal() - higherTotalQty;
                                    int balanceLTotal = balanceTotal / Integer.parseInt(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc());
                                    try {
                                        String input = etAdjLQty.getText().toString().trim();
                                        if (!input.isEmpty()) {
                                            if (Long.parseLong(input) > balanceLTotal) {
                                                lid_AdjLowerQty = String.valueOf(balanceLTotal);
                                                etAdjLQty.setText(lid_AdjLowerQty);
                                            } else {
                                                lid_AdjLowerQty = input;
                                            }
                                        }
                                    } catch (NumberFormatException e) {
                                        lid_AdjLowerQty = String.valueOf(balanceLTotal);
                                        etAdjLQty.setText(lid_AdjLowerQty);
                                    }
                                }
                            } else {
                                lid_AdjLowerQty = "0";
                            }
                            calculateAdjTotal();
                            calculateLoadInHData();
                        }
                        etAdjLQty.setSelection(etAdjLQty.getText().length());
                        break;
                    }
                    case "etLoadInHQty": {
                        if (weighingItem.equals("Y")) {
                            if (etLoadInHQty.getText().length() > 0) {
                                double lowerTotalQty = 0;
                                if (spLoadInLUomList.size() != 0) {
                                    lowerTotalQty = Double.parseDouble(etLoadInLQty.getText().toString().trim()) *
                                            Double.parseDouble(spLoadInLUomList.get(spLoadInLUom.getSelectedItemPosition()).getUpc());
                                }

                                double loadInCurrentTotal = calculateSysTotalDb() - calculateAdjTotalDb();
                                double balanceTotal = loadInCurrentTotal - lowerTotalQty;
                                double balanceHTotal = balanceTotal / Double.parseDouble(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc());
                                if (Double.parseDouble(etLoadInHQty.getText().toString().trim()) > balanceHTotal) {
//                                    LI_H_Qty = String.valueOf(balanceHTotal);
//                                    etLoadInHQty.setText(LI_H_Qty);
                                    LI_H_Qty = (String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",balanceHTotal));
                                    etLoadInHQty.setText(LI_H_Qty);
                                } else {
                                    LI_H_Qty = etLoadInHQty.getText().toString().trim();
                                }
                            } else {
                                LI_H_Qty = "0";
                                etLoadInHQty.setText(LI_H_Qty);
                            }
                            calculateLoadInInputTotalDb();
                            calcuateBalanceQtyDb();
                        }
                        else {
                            if (etLoadInHQty.getText().length() > 0) {
                                if (!isNumberValid(etLoadInHQty.getText().toString().trim())) {
                                    etLoadInHQty.setText(etLoadInHQty.getText().toString().trim().replace(".", ""));

                                }
                                else {
                                int lowerTotalQty = 0;
                                if (spLoadInLUomList.size() != 0) {
                                    lowerTotalQty = Integer.parseInt(etLoadInLQty.getText().toString().trim()) *
                                            Integer.parseInt(spLoadInLUomList.get(spLoadInLUom.getSelectedItemPosition()).getUpc());
                                }

                                int loadInCurrentTotal = calculateSysTotal() - calculateAdjTotal();
                                int balanceTotal = loadInCurrentTotal - lowerTotalQty;
                                int balanceHTotal = balanceTotal / Integer.parseInt(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc());
                                if (Integer.parseInt(etLoadInHQty.getText().toString().trim()) > balanceHTotal) {
                                    LI_H_Qty = String.valueOf(balanceHTotal);
                                    etLoadInHQty.setText(LI_H_Qty);
                                } else {
                                    LI_H_Qty = etLoadInHQty.getText().toString().trim();
                                }
                            }
                            } else {
                                LI_H_Qty = "0";
                                etLoadInHQty.setText(LI_H_Qty);
                            }
                            calculateLoadInInputTotal();
                            calcuateBalanceQty();
                        }
                        etLoadInHQty.setSelection(etLoadInHQty.getText().length());
                        break;
                    }
                    case "etLoadInLQty": {
                        if (weighingItem.equals("Y")) {
                            if (etLoadInLQty.getText().length() > 0) {
                                double higherTotalQty = Double.parseDouble(etLoadInHQty.getText().toString().trim()) *
                                        Double.parseDouble(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc());
                                double loadInCurrentTotal = calculateSysTotalDb() - calculateAdjTotalDb();
                                double balanceTotal = loadInCurrentTotal - higherTotalQty;
                                double balanceHTotal = balanceTotal / Double.parseDouble(spLoadInLUomList.get(spLoadInLUom.getSelectedItemPosition()).getUpc());
                                if (Double.parseDouble(etLoadInLQty.getText().toString().trim()) > balanceHTotal) {
//                                    LI_L_Qty = String.valueOf(balanceHTotal);
//                                    etLoadInLQty.setText(LI_L_Qty);
                                    LI_L_Qty = (String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",balanceHTotal));
                                    etLoadInLQty.setText(LI_L_Qty);
                                } else {
                                    LI_L_Qty = etLoadInLQty.getText().toString().trim();
                                }
                            } else {
                                LI_L_Qty = "0";
                                etLoadInLQty.setText(LI_L_Qty);
                            }
                            calculateLoadInInputTotalDb();
                            calcuateBalanceQtyDb();
                        }
                        else {

                        if (etLoadInLQty.getText().length() > 0) {
                            if (!isNumberValid(etLoadInLQty.getText().toString().trim())) {
                                etLoadInLQty.setText(etLoadInLQty.getText().toString().trim().replace(".", ""));

                            }
                            else {
                            int higherTotalQty = Integer.parseInt(etLoadInHQty.getText().toString().trim()) *
                                    Integer.parseInt(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc());
                            int loadInCurrentTotal = calculateSysTotal() - calculateAdjTotal();
                            int balanceTotal = loadInCurrentTotal - higherTotalQty;
                            int balanceHTotal = balanceTotal / Integer.parseInt(spLoadInLUomList.get(spLoadInLUom.getSelectedItemPosition()).getUpc());
                            if (Integer.parseInt(etLoadInLQty.getText().toString().trim()) > balanceHTotal) {
                                LI_L_Qty = String.valueOf(balanceHTotal);
                                etLoadInLQty.setText(LI_L_Qty);
                            } else {
                                LI_L_Qty = etLoadInLQty.getText().toString().trim();
                            }
                        }
                        } else {
                            LI_L_Qty = "0";
                            etLoadInLQty.setText(LI_L_Qty);
                        }
                        calculateLoadInInputTotal();
                        calcuateBalanceQty();
                    }
                        etLoadInLQty.setSelection(etLoadInLQty.getText().length());
                        break;
                    }

                }

            }
        }
    };

    private void setupSpAdjUom() {
        spAdjHUomList.clear();
        spAdjHUomList.addAll(uomList);
        int pos = -1;
        for (int i = 0; i < uomList.size(); i++) {
            if (Adj_H_UOM.equals(uomList.get(i).getUomID())) {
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
                    String decimalCount = StartEndDayProcessSharedPref.getweighing_decimalcount();
                    if(weighingItem.equals("Y")) {
                        double csQty = toDouble(lid_AdjHigherQty);
                        etAdjHQty.setText((String.format(Locale.US, "%." + decimalCount + "f", csQty)));
                    }else {
                        etAdjHQty.setText(lid_AdjHigherQty);
                    }
                } else {
                    if (loadInHCalAutoFlag) {
                        etAdjHQty.setText(lid_AdjHigherQty);
                        loadInHCalAutoFlag = false;
                    } else {
                        lid_AdjHigherQty = "0";
                        Adj_H_UOM = "0";
                        etAdjHQty.setText(lid_AdjHigherQty);
                        lid_AdjLowerQty = "0";
                        Adj_L_UOM = "0";
                    }
                }
                Adj_H_UOM = spAdjHUomList.get(position).getUomID();
                if(weighingItem.equals("Y")) {
                    calculateAdjTotalDb();
                    calcuateBalanceQtyDb();
                }
                else {
                    calculateAdjTotal();
                    calcuateBalanceQty();
                }

                //lowerUom
                int pos = getAdjLUomList();
                if (spAdjLUomList.size() == 0) {
                    lid_AdjLowerQty = "0";
                    Adj_L_UOM = "0";
                    etAdjLQty.setText(lid_AdjLowerQty);
                    disableView(rel_LAdjUomParent);
                } else {
                    enableView(rel_LAdjUomParent);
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
                    lid_AdjLowerQty = "0";
                    etAdjLQty.setText(lid_AdjLowerQty);

                } else {
                    if (loadInLCalAutoFlag) {
                        etAdjLQty.setText(lid_AdjLowerQty);
                        loadInLCalAutoFlag = false;
                    } else {
                        etAdjLQty.setText(lid_AdjLowerQty);
                    }
                }

                Adj_L_UOM = spAdjLUomList.get(position).getUomID();
                if(weighingItem.equals("Y")){
                    calculateAdjTotalDb();
                    calcuateBalanceQtyDb();
                }
                else {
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
        spAdjLUomList.clear();
        if(weighingItem.equals("Y")){
            double HUpc = Double.parseDouble(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());
            for (int i = 0; i < uomList.size(); i++) {
                if (Double.parseDouble(uomList.get(i).getUpc()) < HUpc) {
                    spAdjLUomList.add(uomList.get(i));
                }
            }
        }
        else {
            int HUpc = Integer.valueOf(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());

            for (int i = 0; i < uomList.size(); i++) {
                if (Integer.parseInt(uomList.get(i).getUpc()) < HUpc) {
                    spAdjLUomList.add(uomList.get(i));
                }
            }
        }
        for (int i = 0; i < spAdjLUomList.size(); i++) {
            if (spAdjLUomList.get(i).getUomID().equals(Adj_L_UOM)) {
                pos = i;
            }
        }
        return pos;
    }

    private void setupSpLoadInUom() {
        etLoadInHQty.setEnabled(false);
        etLoadInLQty.setEnabled(false);
        ivLoadInHPlus.setEnabled(false);
        ivLoadInHMinus.setEnabled(false);
        ivLoadInLPlus.setEnabled(false);
        ivLoadInLMinus.setEnabled(false);
        spLoadInHUomList.clear();
        spLoadInHUomList.addAll(uomList);
        int pos = -1;
        for (int i = 0; i < uomList.size(); i++) {
            if (LI_H_UOM.equals(uomList.get(i).getUomID())) {
                pos = i;
            }
        }
        spLoadInHUomAdapter = new SpinnerAdapterUOM(mContext, spLoadInHUomList);
        spLoadInHUom.setAdapter(spLoadInHUomAdapter);
        if (pos != -1) {
            spLoadInHUom.setSelection(pos);
            String uomName = spLoadInHUomList.get(pos).getUomName();
            tvadjhuom.setText(uomName);
        }

        spLoadInHUom.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                loadInHCalAutoFlag = false;
                return false;
            }
        });

        spLoadInHUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    loadInFlagH = true;
                    spLoadInHUom.performClick();
                } else {
                    loadInFlagH = false;
                }
            }
        });
        spLoadInHUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (!loadInFlagH) {
                    if(weighingItem.equals("Y")){
                        etLoadInHQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",Double.parseDouble(LI_H_Qty)));
//                        String uomName = spLoadInHUomList.get(pos).getUomName();
                        tvadjhuom.setText(LI_H_UOM);

                    }else {
                        etLoadInHQty.setText(LI_H_Qty);
                        tvadjhuom.setText(LI_H_UOM);

                    }
                } else {
                    if (loadInHCalAutoFlag) {
                        loadInHCalAutoFlag = false;
                    } else {
                        LI_H_Qty = "0";
                        LI_H_UOM = "0";
                        LI_L_Qty = "0";
                        LI_L_UOM = "0";
                        etLoadInHQty.setText(LI_H_Qty);

                    }

                }

                LI_H_UOM = spLoadInHUomList.get(position).getUomID();
                String uomName = spLoadInHUomList.get(position).getUomName();
                tvadjhuom.setText(uomName);
                if(weighingItem.equals("Y")) {
                    calculateLoadInInputTotalDb();
                    calcuateBalanceQtyDb();
                }
                else {
                    calculateLoadInInputTotal();
                    calcuateBalanceQty();
                }

                //lowerUom
                int pos = getLoadInLUomList();
                if (spLoadInLUomList.size() == 0) {
                    LI_L_Qty = "0";
                    LI_L_UOM = "0";
                    etLoadInLQty.setText(LI_L_Qty);
//                    String uomNameL = spLoadInLUomList.get(0).getUomName();
                    tvadjluom.setText("");
                    disableView(rel_LLoadInUomParent);
                } else {
                    enableView(rel_LLoadInUomParent);
                }

                spLoadInLUomAdapter = new SpinnerAdapterUOM(mContext, spLoadInLUomList);
                spLoadInLUom.setAdapter(spLoadInLUomAdapter);
                if (loadInLCalAutoFlag) {
                    calculateLoadInLData();
                    loadInLCalAutoFlag = false;

                } else {
                    if (pos != -1) {
                        spLoadInLUom.setSelection(pos);
                        String uomNameL = spLoadInLUomList.get(position).getUomName();
                        tvadjluom.setText(uomNameL);
                    }
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        spLoadInLUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    loadInFlagL = true;
                    spLoadInLUom.performClick();
                } else {
                    loadInFlagL = false;
                }
            }
        });
        spLoadInLUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (loadInFlagL) {
                    LI_L_Qty = "0";
                }
                etLoadInLQty.setText(LI_L_Qty);
                LI_L_UOM = spLoadInLUomList.get(position).getUomID();
                String uomNameL = spLoadInLUomList.get(position).getUomName();
                tvadjluom.setText(uomNameL);
                if(weighingItem.equals("Y")){
                    calculateLoadInInputTotalDb();
                    calcuateBalanceQtyDb();
                }
                else {
                    calculateLoadInInputTotal();
                    calcuateBalanceQty();
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

    }

    public int getLoadInLUomList() {
        int pos = -1;
        spLoadInLUomList.clear();
        if(weighingItem.equals("Y")){
            double HUpc = Integer.valueOf(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc());
            for (int i = 0; i < uomList.size(); i++) {
                if (Double.parseDouble(uomList.get(i).getUpc()) < HUpc) {
                    spLoadInLUomList.add(uomList.get(i));
                }
            }
        }
        else {
            int HUpc = Integer.valueOf(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc());
            for (int i = 0; i < uomList.size(); i++) {
                if (Integer.parseInt(uomList.get(i).getUpc()) < HUpc) {
                    spLoadInLUomList.add(uomList.get(i));
                }
            }
        }

        for (int i = 0; i < spLoadInLUomList.size(); i++) {
            if (spLoadInLUomList.get(i).getUomID().equals(LI_L_UOM)) {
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

            systotal = (Integer.parseInt(Final_H_Qty) * Integer.parseInt(getUpc(Final_H_UOM))) +
                    (Integer.parseInt(Final_L_Qty) * Integer.parseInt(getUpc(Final_L_UOM)));

        } catch (Exception e) {

        }
        return systotal;
    }
    public double calculateSysTotalDb() {

        double systotal = 0;
        try {

            systotal = (Double.parseDouble(Final_H_Qty) * Double.parseDouble(getUpc(Final_H_UOM))) +
                    (Double.parseDouble(Final_L_Qty) * Double.parseDouble(getUpc(Final_L_UOM)));

        } catch (Exception e) {

        }
        return systotal;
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
         if(languageManager.getLang().equals("en")){
        tvAdjTotal.setText( AdjTotal +" "+RouteItemsSelUOMTableAdapter.getMinUomCode(lid_prd_ID));
         }else{
             tvAdjTotal.setText( AdjTotal +" "+RouteItemsSelUOMTableAdapter.getMinUomCode(lid_prd_ID));

         }
        return AdjTotal;


    }
    public double calculateAdjTotalDb() {
        double AdjTotal = 0;
        try {
            if (spAdjLUomList.size() == 0) {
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

//        tvAdjTotal.setText("(" + AdjTotal +" "+RouteItemsSelUOMTableAdapter.getMinUom(lid_prd_ID)+ ")");
        tvAdjTotal.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",AdjTotal)+" "+RouteItemsSelUOMTableAdapter.getMinUomCode(lid_prd_ID));

        return AdjTotal;


    }

    public int calculateLoadInInputTotal() {
        int Total = 0;
        try {
            if (spLoadInLUomList.size() == 0) {
                Total = Integer.parseInt(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etLoadInHQty.getText().toString().trim());

            } else {
                Total = Integer.parseInt(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etLoadInHQty.getText().toString().trim()) +
                        Integer.parseInt(spLoadInLUomList.get(spLoadInLUom.getSelectedItemPosition()).getUpc()) *
                                Integer.parseInt(etLoadInLQty.getText().toString().trim());

            }

        } catch (Exception e) {
        }
        tvLoadInTotal.setText( Total +" "+RouteItemsSelUOMTableAdapter.getMinUomCode(lid_prd_ID));

        return Total;
    }
    public double calculateLoadInInputTotalDb() {
        double Total = 0;
        try {
            if (spLoadInLUomList.size() == 0) {
                Total = Double.parseDouble(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc())
                        * Double.parseDouble(etLoadInHQty.getText().toString().trim());

            } else {
                Total = Double.parseDouble(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc())
                        * Double.parseDouble(etLoadInHQty.getText().toString().trim()) +
                        Double.parseDouble(spLoadInLUomList.get(spLoadInLUom.getSelectedItemPosition()).getUpc()) *
                                Double.parseDouble(etLoadInLQty.getText().toString().trim());

            }

        } catch (Exception e) {
        }
        if(languageManager.getLang().equals("en")) {
//            tvLoadInTotal.setText("(" + Total + " " + RouteItemsSelUOMTableAdapter.getMinUom(lid_prd_ID) + ")");
            tvLoadInTotal.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",Total)+" "+RouteItemsSelUOMTableAdapter.getMinUomCode(lid_prd_ID));

        }else {
            //tvLoadInTotal.setText("(" + Total + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(lid_prd_ID) + ")");
            tvLoadInTotal.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",Total)+" "+RouteItemsSelUOMTableAdapter.getMinUomCode(lid_prd_ID));

        }
        return Total;
    }

    public int calculateLoadInTotal(int adjTotal) {
        int total = 0;

        try {
            int systotal = (Integer.parseInt(lid_HigherQty) * Integer.parseInt(getUpc(Fresh_H_UOM))) +
                    (Integer.parseInt(lid_LowerQty) * Integer.parseInt(getUpc(Fresh_L_UOM)));
            total = systotal - adjTotal;

        } catch (Exception e) {
        }
        tvLoadInTotal.setText( total +" "+RouteItemsSelUOMTableAdapter.getMinUomCode(lid_prd_ID));
        calcuateBalanceQty();

        return total;
    }
    public double calculateLoadInTotalDb(double adjTotal) {
        double total = 0;

        try {
            double systotal = (Double.parseDouble(lid_HigherQty) * Double.parseDouble(getUpc(Fresh_H_UOM))) +
                    (Double.parseDouble(lid_LowerQty) * Double.parseDouble(getUpc(Fresh_L_UOM)));
            total = systotal - adjTotal;

        } catch (Exception e) {
        }
//        tvLoadInTotal.setText("(" + total +" "+RouteItemsSelUOMTableAdapter.getMinUom(lid_prd_ID)+ ")");
        tvLoadInTotal.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",total)+" "+RouteItemsSelUOMTableAdapter.getMinUomCode(lid_prd_ID));

        calcuateBalanceQtyDb();

        return total;
    }

    public int calcuateBalanceQty() {
        int balTotal = calculateSysTotal() - (calculateLoadInInputTotal() + calculateAdjTotal());

        if(languageManager.getLang().equals("en")) {
//            tvBalanceTotal.setText("(" + balTotal + " " + RouteItemsSelUOMTableAdapter.getMinUom(lid_prd_ID) + ")");
        } else
        {
//            tvBalanceTotal.setText("(" + balTotal + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(lid_prd_ID) + ")");

        }
        if(balTotal == 0){
            ConfirmBtnToggle(true);
        }else{
            ConfirmBtnToggle(false);
        }
        return balTotal;
    }
    public double calcuateBalanceQtyDb() {
        double balTotal = calculateSysTotalDb() - (calculateLoadInInputTotalDb() + calculateAdjTotalDb());

//        tvBalanceTotal.setText("(" + balTotal +" "+RouteItemsSelUOMTableAdapter.getMinUom(lid_prd_ID)+ ")");
//        tvBalanceTotal.setText("("+String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",balTotal)+" "+RouteItemsSelUOMTableAdapter.getMinUom(lid_prd_ID)+ ")");

        if(balTotal == 0){
            ConfirmBtnToggle(true);
        }else{
            ConfirmBtnToggle(false);
        }
        return balTotal;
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

    public void calculateLoadInHData() {
        int loadInCurrentTotal = calculateSysTotal() - calculateAdjTotal();
        for (int i = 0; i < spLoadInHUomList.size(); i++) {
            if (loadInCurrentTotal / Integer.parseInt(spLoadInHUomList.get(i).getUpc()) != 0) {
                LI_H_Qty = String.valueOf(loadInCurrentTotal / Integer.parseInt(spLoadInHUomList.get(i).getUpc()));
                LI_H_UOM = spLoadInHUomList.get(i).getUomID();
                String uomName = spLoadInHUomList.get(i).getUomName();
                loadInHCalAutoFlag = true;
                loadInLCalAutoFlag = true;
                etLoadInHQty.setText(LI_H_Qty);
                tvadjhuom.setText(uomName);
                spLoadInHUom.setSelection(i);
                break;
            } else {
                if (loadInCurrentTotal == 0) {
                    LI_H_Qty = String.valueOf(loadInCurrentTotal / Integer.parseInt(spLoadInHUomList.get(i).getUpc()));
                    LI_H_UOM = "0";
                    etLoadInHQty.setText(LI_H_Qty);
                    spLoadInHUom.setSelection(0);
                    tvadjhuom.setText("");
                }
            }
        }
        calculateLoadInLData();
    }
    public void calculateLoadInHDataDb() {
        double loadInCurrentTotal = calculateSysTotalDb() - calculateAdjTotalDb();
        for (int i = 0; i < spLoadInHUomList.size(); i++) {
            if (loadInCurrentTotal / Double.parseDouble(spLoadInHUomList.get(i).getUpc()) != 0) {
                LI_H_Qty = String.valueOf(loadInCurrentTotal / Double.parseDouble(spLoadInHUomList.get(i).getUpc()));
                LI_H_UOM = spLoadInHUomList.get(i).getUomID();
                loadInHCalAutoFlag = true;
                loadInLCalAutoFlag = true;
//                etLoadInHQty.setText(LI_H_Qty);
                etLoadInHQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",Double.parseDouble(LI_H_Qty)));

                spLoadInHUom.setSelection(i);
                break;
            } else {
                if (loadInCurrentTotal == 0) {
                    LI_H_Qty = String.valueOf(loadInCurrentTotal / Double.parseDouble(spLoadInHUomList.get(i).getUpc()));
                    LI_H_UOM = "0";
                    etLoadInHQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",Double.parseDouble(LI_H_Qty)));
                    spLoadInHUom.setSelection(0);
                }
            }
        }
        calculateLoadInLDataDb();
    }


    public void calculateLoadInLData() {
        int loadInCurrentTotal = calculateSysTotal() - calculateAdjTotal();
        for (int i = 0; i < spLoadInLUomList.size(); i++) {

            int loadInBalance = loadInCurrentTotal - ((Integer.parseInt(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc()) *
                    Integer.parseInt(etLoadInHQty.getText().toString().trim())));
            if (loadInBalance % Integer.parseInt(spLoadInLUomList.get(i).getUpc()) == 0) {
                LI_L_Qty = String.valueOf(loadInBalance / Integer.parseInt(spLoadInLUomList.get(i).getUpc()));
                etLoadInLQty.setText(LI_L_Qty);
                LI_L_UOM = spLoadInLUomList.get(i).getUomID();
                String uomName = spLoadInLUomList.get(i).getUomName();
                spLoadInLUom.setSelection(i);
                tvadjluom.setText(uomName);
                break;
            }

        }

        calculateLoadInInputTotal();
        calcuateBalanceQty();
    }
    public void calculateLoadInLDataDb() {
        double loadInCurrentTotal = calculateSysTotalDb() - calculateAdjTotalDb();
        for (int i = 0; i < spLoadInLUomList.size(); i++) {

            double loadInBalance = loadInCurrentTotal - ((Double.parseDouble(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc()) *
                    Double.parseDouble(etLoadInHQty.getText().toString().trim())));
            if (loadInBalance % Double.parseDouble(spLoadInLUomList.get(i).getUpc()) == 0) {
                LI_L_Qty = String.valueOf(loadInBalance / Double.parseDouble(spLoadInLUomList.get(i).getUpc()));
//                etLoadInLQty.setText(LI_L_Qty);
                etLoadInLQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",Double.parseDouble(LI_L_Qty)));
                LI_L_UOM = spLoadInLUomList.get(i).getUomID();
                spLoadInLUom.setSelection(i);
                break;
            }

        }

        calculateLoadInInputTotalDb();
        calcuateBalanceQtyDb();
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
        String editStatus= LoginSharedPref.getIsloadinedit();
        if(!editStatus.equals("N")) {
            layout.setAlpha(1f);
            for (int i = 0; i < layout.getChildCount(); i++) {
                View child = layout.getChildAt(i);
                child.setEnabled(true);
                child.setClickable(true);
                if (child instanceof ViewGroup)
                    enableView((ViewGroup) child);
            }
        }
    }

    private void clearFocus() {
        etLoadInHQty.clearFocus();
        etLoadInLQty.clearFocus();
        etAdjLQty.clearFocus();
        etAdjHQty.clearFocus();
    }

    private boolean uomValidation() {

        return true;
    }

    private boolean qtyValidation() {

        int cal = calculateSysTotal() - (calculateAdjTotal() + calculateLoadInInputTotal());

        if (cal == 0) {
            return true;
        } else {

//            Toast toast =  Toast.makeText(mContext, "Balance Pc quantity must be 0", Toast.LENGTH_SHORT);
//            View toastView = toast.getView();
//            toastView.setBackgroundColor(Color.WHITE);
////                    TextView text = (TextView) view.findViewById(android.R.id.message);
////                    text.setTextColor(Color.parseColor("#000000"));
//            toast.show();
            Toast.makeText(mContext, getResources().getString(R.string.Balance_Pc_quantity_must_be_zero), Toast.LENGTH_SHORT).show();

            return false;
        }


    }
    private boolean qtyValidationDb() {

        double cal = calculateSysTotalDb() - (calculateAdjTotalDb() + calculateLoadInInputTotalDb());

        if (cal == 0) {
            return true;
        } else {

//            Toast toast =  Toast.makeText(mContext, "Balance Pc quantity must be 0", Toast.LENGTH_SHORT);
//            View toastView = toast.getView();
//            toastView.setBackgroundColor(Color.WHITE);
////                    TextView text = (TextView) view.findViewById(android.R.id.message);
////                    text.setTextColor(Color.parseColor("#000000"));
//            toast.show();
            Toast.makeText(mContext, getResources().getString(R.string.Balance_Pc_quantity_must_be_zero), Toast.LENGTH_SHORT).show();

            return false;
        }


    }
    public boolean isNumberValid(String number) {

        return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");
    }

}