package com.product.sfa.lmd.Inventory.loadin.loadinDetail.detailNew;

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
import android.text.method.DigitsKeyListener;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.DialogFragment;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.inventory.loadin.DecimalDigitsInputFilter;
import com.product.sfa.lmd.Inventory.loadin.LoadInDetailsLMDListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;


public class LoadInDetailLMDNewFragment extends DialogFragment implements  CustomAlertDialog.OnAlertButtonClickListeners{


    String lid_prd_ID, prd_Name, prd_NameArabic, prd_Code, lid_ID, EndStock_H_UOM, lod_EndStock_H_Qty,
            EndStock_L_UOM, lod_EndStock_L_Qty, Fresh_H_UOM, lid_HigherQty, Fresh_L_UOM,
            lid_LowerQty, Final_H_UOM, Final_H_Qty, Final_L_UOM, Final_L_Qty, Adj_H_UOM, Adj_L_UOM,
            lid_AdjHigherQty, lid_AdjLowerQty, LI_H_UOM, LI_H_Qty, LI_L_UOM, LI_L_Qty,reasonId;

    String pos, index,weighingItem;
    RelativeLayout rl_reason;

    Context mContext;
    View view,batch_header;
    TextView tvPrdCode, tvPrdName, tvSysHUom, tvSysLUom, tvSysHQty, tvSysLQty, tvSysTotal, tvBalanceTotal,tv_batch;
    TextView tvHUomQtypcs,tvLUomQtypcs,tvHUomQty,tvLuomQty,tvadjhuom,tvadjluom;

    LinearLayout llhuomval,llluomval,llhuom,llluom;
    EditText etAdjHQty, etAdjLQty, etLoadInHQty, etLoadInLQty;
    Spinner spAdjHUom, spAdjLUom, spLoadInHUom, spLoadInLUom;
    TextView tvAdjTotal, tvLoadInTotal,tv_cancel;
    RelativeLayout ivLoadinHPlus, ivLoadinLPlus, ivLoadinHMinus, ivLoadinLMinus;
    RelativeLayout ivHPlusAdj, ivLPlusAdj, ivHMinusAdj, ivLMinusAdj;
    ImageView ivLPlus, ivLMinus;
    TextView btnConfirm;
    LinearLayout rel_LAdjUomParent,rel_LLoadInUomParent;
    LanguageManager languageManager;
    int totalQty = 0,totalQtyLower=0;
    double totalQtyLowerDb=0.0,totalQtyDb=0.0;

    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spAdjHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spAdjLUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spLoadInHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spLoadInLUomList = new ArrayList<>();


    SpinnerAdapterUOM spAdjHUomAdapter;
    SpinnerAdapterUOM spAdjLUomAdapter;
    SpinnerAdapterUOM spLoadInHUomAdapter;
    SpinnerAdapterUOM spLoadInLUomAdapter;

    LoadInDetailsLMDListener listener;
    Handler handler = new Handler();
    long last_text_edit_time = 0;
    long delay = 800;
    boolean runOneTime = false;


    boolean adjFlagH = false;
    boolean adjFlagL = false;
    boolean loadInFlagH = false;
    boolean loadInFlagL = false;
    boolean loadInHCalAutoFlag = false;
    boolean loadInLCalAutoFlag = false;
    boolean isEditing = false;
    String editTextFlag = "";
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();
    Spinner  spReason;
    SpinnerAdapter spReasonAdapter;


    public LoadInDetailLMDNewFragment() {

    }


    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        ItemsUOMTableAdapter.init(context);
        RouteItemsSelUOMTableAdapter.init(mContext);
        ReasonTableAdapter.init(mContext);
        this.mContext = context;
        listener = (LoadInDetailsLMDListener) context;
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

        view = inflater.inflate(R.layout.fragment_load_in_detail_l_m_d_new, container, false);
        try {
        getIntentData();
        cast(view);
        initData();
        action();
        setSpinnerReason();


        spReason.setSelection(getIndex(spReason, reasonId));

    } catch (Exception ex) {
        ex.printStackTrace();
        StackTraceElement element = ex.getStackTrace()[0];
        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
        String fullMessage = String.valueOf(ex) + "\n" + location;
        showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
    }

        return view;
    }

    private void getIntentData() {
        try{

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
        reasonId = getArguments().getString("reasonId");
        weighingItem = getArguments().getString("weighingItem");
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }


    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
    }


    private void cast(View view) {
       try{
        tvPrdCode = view.findViewById(R.id.iv_image_load_in);
        tvPrdName = view.findViewById(R.id.tv_item_name_load_in);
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
        spLoadInLUom = view.findViewById(R.id.sp_load_qty_right_fragment);
        etLoadInHQty = view.findViewById(R.id.et_load_qty_fragment);
        etLoadInLQty = view.findViewById(R.id.et_load_qty_right_fragment);
        tvAdjTotal = view.findViewById(R.id.tvAdjTotal);
        tvLoadInTotal = view.findViewById(R.id.tvLoadInTotal);
        ivLoadinHPlus = view.findViewById(R.id.rl_adj_plus_higher_delivery_detail_fragment);
        ivLoadinLPlus = view.findViewById(R.id.rl_adj_plus_lower_load_in_frag);
        ivLoadinHMinus = view.findViewById(R.id.rl_adj_minus_higher_delivery_detail_fragment);
        ivLoadinLMinus = view.findViewById(R.id.rl_adj_lower_minus_higher_load_in_frag);

        ivHPlusAdj = view.findViewById(R.id.rl_li_qty_plus_higher_load_in_frag);
        ivLPlusAdj = view.findViewById(R.id.rl_li_plus_lower_load_in_frag);
        ivHMinusAdj = view.findViewById(R.id.rl_li_minus_higher_load_in_frag);
        ivLMinusAdj = view.findViewById(R.id.rl_li_minus_lower_load_in_frag);
        rel_LAdjUomParent = view.findViewById(R.id.rl_parent_adj_lower_load_in_frag);
        rel_LLoadInUomParent = view.findViewById(R.id.rl_parent_li_lower_load_in_frag);
        btnConfirm = view.findViewById(R.id.btn_confirm_load_in_fragment);
        tvBalanceTotal = view.findViewById(R.id.tv_balance_total);
        spReason = view.findViewById(R.id.sp_reason);
        rl_reason = view.findViewById(R.id.rl_reason);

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
        tv_cancel = view.findViewById(R.id.tv_cancel);
        tvadjhuom = view.findViewById(R.id.sp_load_in_qty_fragment_text);
        tvadjluom = view.findViewById(R.id.sp_load_qty_right_fragment_txt);
           ivLPlus=view.findViewById(R.id.btn_final_pcs_plus);
           ivLMinus=view.findViewById(R.id.btn_final_pcs_minus);

       } catch (Exception ex) {
           ex.printStackTrace();
           StackTraceElement element = ex.getStackTrace()[0];
           String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
           String fullMessage = String.valueOf(ex) + "\n" + location;
           showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
       }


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
            dataModel.setName(getResources().getString(R.string.select_reason_for_partial_load_in));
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
        catch (Exception ex)
        {
            showAlertDialog(getResources().getString(R.string.alert), ex.getLocalizedMessage().toString(), "OK", "", "","");

        }
    }

    private void initData() {
        try{
            tv_batch.setVisibility(View.GONE);
            tvPrdCode.setText(prd_Code);
            String dCount = StartEndDayProcessSharedPref.getweighing_decimalcount();

            if(weighingItem.equals("N")) {
                String uomId = RouteItemsTableAdapter.getBaseUom(lid_prd_ID);
                totalQty = Integer.parseInt(Final_H_Qty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(lid_prd_ID, Final_H_UOM));


                if (Integer.parseInt(Final_H_Qty) > 0) {

                    if (Final_H_UOM.equals(uomId)) {

                        tvHUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(Final_H_UOM) + " - " + Final_H_Qty);
                    } else {
                        tvHUomQtypcs.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(Final_H_UOM) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(lid_prd_ID, Final_H_UOM) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                        tvHUomQty.setText(Final_H_Qty + " " + ItemsUOMTableAdapter.getSingleUomName(Final_H_UOM) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                    }
                }

                totalQtyLower = Integer.parseInt(Final_L_Qty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(lid_prd_ID, Final_L_UOM));

                if (Integer.parseInt(Final_L_Qty) > 0) {

                    if (Final_H_UOM.equals(uomId)) {

                        tvLUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(Final_L_UOM) + " - " + Final_L_Qty);
                    } else {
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
                totalQtyDb = Double.parseDouble(Final_H_Qty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(lid_prd_ID, Final_H_UOM));
                llhuomval.setVisibility(View.GONE);
                llluomval.setVisibility(View.GONE);
                llluom.setVisibility(View.GONE);

                if (Double.parseDouble(Final_H_Qty) > 0) {

                    if (Final_H_UOM.equals(uomId)) {

                        tvHUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(Final_H_UOM) + " = " + Final_H_Qty);
                    } else {

                        tvHUomQtypcs.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(Final_H_UOM) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(lid_prd_ID, Final_H_UOM) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                        tvHUomQty.setText(Final_H_Qty + " " + ItemsUOMTableAdapter.getSingleUomName(Final_H_UOM) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                    }
                }

                totalQtyLowerDb = Double.parseDouble(Final_L_Qty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(lid_prd_ID, Final_L_UOM));

                if (Double.parseDouble(Final_L_Qty) > 0) {

                    if (Final_H_UOM.equals(uomId)) {

                        tvLUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(Final_L_UOM) + " - " + Final_L_Qty);
                    } else {

                        tvLUomQtypcs.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(Final_L_UOM) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(lid_prd_ID, Final_L_UOM) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId)  );
                        tvLuomQty.setText(Final_L_Qty + " " + ItemsUOMTableAdapter.getSingleUomName(Final_L_UOM) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                    }
                }
            }

            if(weighingItem.equals("Y")){

            }
        else {
            etAdjHQty.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
            etAdjLQty.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
            etAdjHQty.setRawInputType(InputType.TYPE_CLASS_NUMBER);
            etAdjLQty.setRawInputType(InputType.TYPE_CLASS_NUMBER);
            etAdjHQty.setFilters(new InputFilter[]{ new InputFilter.LengthFilter(9) });
            etAdjLQty.setFilters(new InputFilter[]{ new InputFilter.LengthFilter(9) });
        }
            if (weighingItem.equals("Y")) {

                int decimalCount = 0;
                if (dCount != null && !dCount.isEmpty()) {
                    decimalCount = Integer.parseInt(dCount);
                }
                if (decimalCount > 0) {
                    InputFilter[] filters = new InputFilter[]{new DecimalDigitsInputFilter(10, decimalCount)};
                    etAdjHQty.setFilters(filters);
                    etAdjLQty.setFilters(filters);
                    etLoadInHQty.setFilters(filters);
                    etLoadInLQty.setFilters(filters);
                }
            } else {
                etAdjHQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                etAdjLQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                etLoadInHQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                etLoadInLQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            }
        if(languageManager.getLang().equals("en")){
            tvPrdName.setText(prd_Name);
        }else {
            tvPrdName.setText(prd_NameArabic);
        }
        tvSysHUom.setText(ItemsUOMTableAdapter.getSingleUomName(Final_H_UOM));
        tvSysLUom.setText(ItemsUOMTableAdapter.getSingleUomName(Final_L_UOM));
        tvSysHQty.setText(Final_H_Qty);
        tvSysLQty.setText(Final_L_Qty);

        if(Final_H_Qty.equals("0")){
            tvSysHUom.setText("-");
        }

        if(Final_L_Qty.equals("0")){
            tvSysLUom.setText("-");
        }
//Disable adjust uom section
        ivHPlusAdj.setEnabled(false);
        ivLPlusAdj.setEnabled(false);
        ivHMinusAdj.setEnabled(false);
        ivLMinusAdj.setEnabled(false);
        etLoadInHQty.setEnabled(false);
        etLoadInLQty.setEnabled(false);
        etLoadInLQty.setFocusable(false);
        etLoadInLQty.setFocusableInTouchMode(false);
        etLoadInLQty.setClickable(false);

        uomList.clear();
        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(lid_prd_ID));

        spLoadInHUom.setFocusableInTouchMode(true);
        spLoadInLUom.setFocusableInTouchMode(true);
        spAdjHUom.setFocusableInTouchMode(true);
        spAdjLUom.setFocusableInTouchMode(true);

        etAdjHQty.setText(lid_AdjHigherQty);
        etAdjLQty.setText(lid_AdjLowerQty);

        if(weighingItem.equals("Y")){
            tvSysTotal.setText( (String.format(Locale.US, "%." + dCount + "f", calculateSysTotalDb())) + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(lid_prd_ID));

        }
        else {
            tvSysTotal.setText( calculateSysTotal() + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(lid_prd_ID));
        }

        setupSpAdjUom();
        setupSpLoadInUom();

        if(isExcess()){
            rl_reason.setEnabled(true);
            spReason.setEnabled(true);
            rl_reason.setAlpha(1f);
            }
        else {
            rl_reason.setEnabled(false);
            spReason.setEnabled(false);
            rl_reason.setAlpha(0.5f);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    public Boolean isExcess() {

        double loadHqty = Double.parseDouble(LI_H_Qty);
        double loadLqty = Double.parseDouble(LI_L_Qty);

        if (loadHqty > 0 ||  loadLqty > 0) {
            return true;
        } else {
            return false;
        }

    }

    private void action() {
        try{
            tv_cancel.setOnClickListener(v -> dismiss());

            ivLoadinHMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ivLoadinHMinus.startAnimation(AnimationUtils.loadAnimation(mContext, R.anim.anim_item));

                clearFocus();
                if(weighingItem.equals("Y")) {
                    if (Double.parseDouble(etAdjHQty.getText().toString().trim()) > 0) {
                        double value = safeDouble(etAdjHQty.getText().toString().trim());

                        // subtract 1
                        value = value - 1;

                        // 🔒 HARD CLAMP
                        if (value < 0) {
                            value = 0;
                        }

                        lid_AdjHigherQty = String.valueOf(value);

                        etAdjHQty.setText(
                                String.format(
                                        Locale.US,
                                        "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f",
                                        value
                                )
                        );
                        calculateAdjTotalDb();
                        calculateLoadInHDataDb();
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
                if(isExcess()){
                    rl_reason.setEnabled(true);
                    spReason.setEnabled(true);
                    rl_reason.setAlpha(1f);
//                    cvReason.setAlpha(1f);
                }
                else {
                    rl_reason.setEnabled(false);
                    spReason.setEnabled(false);
                    rl_reason.setAlpha(0.5f);
//                    cvReason.setAlpha(0.5f);
                }
            }
        });

        ivLoadinHPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ivLoadinHPlus.startAnimation(AnimationUtils.loadAnimation(mContext, R.anim.anim_item));

                clearFocus();
                if (weighingItem.equals("Y")) {
                    double adjTotal = calculateAdjTotalDb();
                    double sysTotal = calculateSysTotalDb();
                    if (adjTotal < sysTotal) {
                        double upc = Double.parseDouble(
                                spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc()
                        );
                        if (adjTotal + upc <= sysTotal) {
                            String txt = etAdjHQty.getText().toString().trim();
                            if (txt.isEmpty() || txt.equals(".")) txt = "0";

                            double value = Double.parseDouble(txt);
                            value++;

                            lid_AdjHigherQty = String.valueOf(value);

                            etAdjHQty.setText(String.format(
                                    Locale.US,
                                    "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount()+ "f",
                                    value
                            ));
                            //etAdjHQty.setText(lid_AdjHigherQty);
                            etAdjHQty.setText(String.format(
                                    Locale.US,
                                    "%,." + Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()) + "f",
                                    (lid_AdjHigherQty == null || lid_AdjHigherQty.isEmpty()) ? 0.0 : Double.parseDouble(lid_AdjHigherQty)
                            ));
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
                if(isExcess()){
                    rl_reason.setEnabled(true);
                    spReason.setEnabled(true);
                    rl_reason.setAlpha(1f);
//                    cvReason.setAlpha(1f);
                }
                else {
                    rl_reason.setEnabled(false);
                    spReason.setEnabled(false);
                    rl_reason.setAlpha(0.5f);
//                    cvReason.setAlpha(0.5f);
                }
            }
        });

        ivLoadinLMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ivLoadinLMinus.startAnimation(AnimationUtils.loadAnimation(mContext, R.anim.anim_item));

                clearFocus();
                if(weighingItem.equals("Y")){
                    if (Double.parseDouble(etAdjLQty.getText().toString().trim()) > 0) {
                        double value = Double.parseDouble(etAdjLQty.getText().toString().trim());
                        value = value - 1;
                        lid_AdjLowerQty = String.valueOf(value);
                        //etAdjLQty.setText(lid_AdjLowerQty);
                        etAdjLQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", lid_AdjLowerQty));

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
                if(isExcess()){
                    rl_reason.setEnabled(true);
                    spReason.setEnabled(true);
                    rl_reason.setAlpha(1f);
//                    cvReason.setAlpha(1f);
                }
                else {
                    rl_reason.setEnabled(false);
                    spReason.setEnabled(false);
                    rl_reason.setAlpha(0.5f);
//                    cvReason.setAlpha(0.5f);
                }

            }
        });
            ivLMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ivLMinus.startAnimation(AnimationUtils.loadAnimation(mContext, R.anim.anim_item));

                clearFocus();
                if(weighingItem.equals("Y")){
                    if (Double.parseDouble(etAdjLQty.getText().toString().trim()) > 0) {
                        double value = Double.parseDouble(etAdjLQty.getText().toString().trim());
                        value = value - 1;
                        lid_AdjLowerQty = String.valueOf(value);
                        //etAdjLQty.setText(lid_AdjLowerQty);
                        etAdjLQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", lid_AdjLowerQty));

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
                if(isExcess()){
                    rl_reason.setEnabled(true);
                    spReason.setEnabled(true);
                    rl_reason.setAlpha(1f);
//                    cvReason.setAlpha(1f);
                }
                else {
                    rl_reason.setEnabled(false);
                    spReason.setEnabled(false);
                    rl_reason.setAlpha(0.5f);
//                    cvReason.setAlpha(0.5f);
                }

            }
        });

        ivLoadinLPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ivLoadinLPlus.startAnimation(AnimationUtils.loadAnimation(mContext, R.anim.anim_item));

                clearFocus();
                if(weighingItem.equals("Y")){
                    double adjTotal = calculateAdjTotalDb();
                    if (adjTotal < calculateSysTotalDb()) {
                        if (adjTotal + Double.parseDouble(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc())
                                <= calculateSysTotal()) {
                            double value = Double.parseDouble(etAdjLQty.getText().toString().trim());
                            value = value + 1;
                            if (Double.parseDouble(String.valueOf(value)) <= Double.parseDouble(Final_L_Qty)) {
                                lid_AdjLowerQty = String.valueOf(value);
                              //  etAdjLQty.setText(lid_AdjLowerQty);
                                etAdjLQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", lid_AdjLowerQty));

                                calculateAdjTotalDb();
                                calculateLoadInHDataDb();
                            }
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
                            if (Double.parseDouble(String.valueOf(value)) <= Double.parseDouble(Final_L_Qty)) {
                                lid_AdjLowerQty = String.valueOf(value);
                                etAdjLQty.setText(lid_AdjLowerQty);
                                calculateAdjTotal();
                                calculateLoadInHData();
                            }
                        }
                    }
                }

                if(isExcess()){
                    rl_reason.setEnabled(true);
                    spReason.setEnabled(true);
                    rl_reason.setAlpha(1f);
//                    cvReason.setAlpha(1f);
                }
                else {
                    rl_reason.setEnabled(false);
                    spReason.setEnabled(false);
                    rl_reason.setAlpha(0.5f);
//                    cvReason.setAlpha(0.5f);
                }
            }
        });
            ivLPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ivLPlus.startAnimation(AnimationUtils.loadAnimation(mContext, R.anim.anim_item));

                clearFocus();
                if(weighingItem.equals("Y")){
                    double adjTotal = calculateAdjTotalDb();
                    if (adjTotal < calculateSysTotalDb()) {
                        if (adjTotal + Double.parseDouble(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc())
                                <= calculateSysTotal()) {
                            double value = Double.parseDouble(etAdjLQty.getText().toString().trim());
                            value = value + 1;
                            if (Double.parseDouble(String.valueOf(value)) <= Double.parseDouble(Final_L_Qty)) {
                                lid_AdjLowerQty = String.valueOf(value);
                              //  etAdjLQty.setText(lid_AdjLowerQty);
                                etAdjLQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", lid_AdjLowerQty));

                                calculateAdjTotalDb();
                                calculateLoadInHDataDb();
                            }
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
                            if (Double.parseDouble(String.valueOf(value)) <= Double.parseDouble(Final_L_Qty)) {
                                lid_AdjLowerQty = String.valueOf(value);
                                etAdjLQty.setText(lid_AdjLowerQty);
                                calculateAdjTotal();
                                calculateLoadInHData();
                            }
                        }
                    }
                }

                if(isExcess()){
                    rl_reason.setEnabled(true);
                    spReason.setEnabled(true);
                    rl_reason.setAlpha(1f);
//                    cvReason.setAlpha(1f);
                }
                else {
                    rl_reason.setEnabled(false);
                    spReason.setEnabled(false);
                    rl_reason.setAlpha(0.5f);
//                    cvReason.setAlpha(0.5f);
                }
            }
        });

        ivHMinusAdj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ivHMinusAdj.startAnimation(AnimationUtils.loadAnimation(mContext, R.anim.anim_item));

                clearFocus();
                if(weighingItem.equals("Y")){
                    if (Double.parseDouble(etLoadInHQty.getText().toString().trim()) > 0) {
                        double value = Double.parseDouble(etLoadInHQty.getText().toString().trim());
                        value = value - 1;
                        LI_H_Qty = String.valueOf(value);
                       // etLoadInHQty.setText(LI_H_Qty);
                        etLoadInHQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", LI_H_Qty));

                        calculateLoadInInputTotalDb();
                        calcuateBalanceQtyDb();
                    }

                }
                else {
                    if (Integer.parseInt(etLoadInHQty.getText().toString().trim()) > 0) {
                        int value = Integer.parseInt(etLoadInHQty.getText().toString().trim());
                        value = value - 1;
                        LI_H_Qty = String.valueOf(value);
                        etLoadInHQty.setText(LI_H_Qty);
                        calculateLoadInInputTotal();
                        calcuateBalanceQty();
                    }
                }
                if(isExcess()){
                    rl_reason.setEnabled(true);
                    spReason.setEnabled(true);
                    rl_reason.setAlpha(1f);
//                    cvReason.setAlpha(1f);
                }
                else {
                    rl_reason.setEnabled(false);
                    spReason.setEnabled(false);
                    rl_reason.setAlpha(0.5f);
//                    cvReason.setAlpha(0.5f);
                }
            }
        });

        ivHPlusAdj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ivHPlusAdj.startAnimation(AnimationUtils.loadAnimation(mContext, R.anim.anim_item));

                clearFocus();
                if(weighingItem.equals("Y")){
                    double AdjTotal = calculateAdjTotalDb();
                    double total = calculateSysTotalDb() - AdjTotal;
                    double LoadInCurrentTotal = calculateLoadInInputTotalDb();
                    if (LoadInCurrentTotal < total) {
                        if (LoadInCurrentTotal + Double.parseDouble(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc())
                                <= total) {
                            double value = Double.parseDouble(etLoadInHQty.getText().toString().trim());
                            value = value + 1;
                            LI_H_Qty = String.valueOf(value);
                          //  etLoadInHQty.setText(LI_H_Qty);
                            etLoadInHQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", LI_H_Qty));

                            calculateLoadInInputTotalDb();
                            calcuateBalanceQtyDb();
                        }
                    }

                }
                else {
                    int AdjTotal = calculateAdjTotal();
                    int total = calculateSysTotal() - AdjTotal;
                    int LoadInCurrentTotal = calculateLoadInInputTotal();
                    if (LoadInCurrentTotal < total) {
                        if (LoadInCurrentTotal + Integer.parseInt(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc())
                                <= total) {
                            int value = Integer.parseInt(etLoadInHQty.getText().toString().trim());
                            value = value + 1;
                            LI_H_Qty = String.valueOf(value);
                            etLoadInHQty.setText(LI_H_Qty);
                            calculateLoadInInputTotal();
                            calcuateBalanceQty();
                        }
                    }
                }
                if(isExcess()){
                    rl_reason.setEnabled(true);
                    spReason.setEnabled(true);
                    rl_reason.setAlpha(1f);
//                    cvReason.setAlpha(1f);
                }
                else {
                    rl_reason.setEnabled(false);
                    spReason.setEnabled(false);
                    rl_reason.setAlpha(0.5f);
//                    cvReason.setAlpha(0.5f);
                }
            }
        });

        ivLMinusAdj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ivLMinusAdj.startAnimation(AnimationUtils.loadAnimation(mContext, R.anim.anim_item));

                clearFocus();
                if(weighingItem.equals("Y")){
                    if (Integer.parseInt(etLoadInLQty.getText().toString().trim()) > 0) {
                        int value = Integer.parseInt(etLoadInLQty.getText().toString().trim());
                        value = value - 1;
                        LI_L_Qty = String.valueOf(value);
                        etLoadInLQty.setText(LI_L_Qty);
                        calculateLoadInInputTotal();
                        calcuateBalanceQty();
                    }
                    etLoadInHQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", LI_H_Qty));

                }
                else {
                    if (Integer.parseInt(etLoadInLQty.getText().toString().trim()) > 0) {
                        int value = Integer.parseInt(etLoadInLQty.getText().toString().trim());
                        value = value - 1;
                        LI_L_Qty = String.valueOf(value);
                        etLoadInLQty.setText(LI_L_Qty);
                        calculateLoadInInputTotal();
                        calcuateBalanceQty();
                    }
                }
                if(isExcess()){
                    rl_reason.setEnabled(true);
                    spReason.setEnabled(true);
                    rl_reason.setAlpha(1f);
//                    cvReason.setAlpha(1f);
                }
                else {
                    rl_reason.setEnabled(false);
                    spReason.setEnabled(false);
                    rl_reason.setAlpha(0.5f);
//                    cvReason.setAlpha(0.5f);
                }
            }
        });

        ivLPlusAdj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ivLPlusAdj.startAnimation(AnimationUtils.loadAnimation(mContext, R.anim.anim_item));

                clearFocus();
                if(weighingItem.equals("Y")) {
                    double AdjTotal = calculateAdjTotalDb();
                    double total = calculateSysTotalDb() - AdjTotal;
                    double LoadInCurrentTotal = calculateLoadInInputTotalDb();
                    if (LoadInCurrentTotal < total) {
                        if (LoadInCurrentTotal + Double.parseDouble(spLoadInLUomList.get(spLoadInLUom.getSelectedItemPosition()).getUpc())
                                <= total) {
                            double value = Double.parseDouble(etLoadInLQty.getText().toString().trim());
                            value = value + 1;

                            LI_L_Qty = String.valueOf(value);
                            etLoadInLQty.setText(LI_L_Qty);
                            calculateLoadInInputTotal();
                            calcuateBalanceQty();

                        }
                    }
                }
                else {
                    int AdjTotal = calculateAdjTotal();
                    int total = calculateSysTotal() - AdjTotal;
                    int LoadInCurrentTotal = calculateLoadInInputTotal();
                    if (LoadInCurrentTotal < total) {
                        if (LoadInCurrentTotal + Integer.parseInt(spLoadInLUomList.get(spLoadInLUom.getSelectedItemPosition()).getUpc())
                                <= total) {
                            int value = Integer.parseInt(etLoadInLQty.getText().toString().trim());
                            value = value + 1;

                            LI_L_Qty = String.valueOf(value);
                            etLoadInLQty.setText(LI_L_Qty);
                            calculateLoadInInputTotal();
                            calcuateBalanceQty();

                        }
                    }
                }
                if(isExcess()){
                    rl_reason.setEnabled(true);
                    spReason.setEnabled(true);
                    rl_reason.setAlpha(1f);
//                    cvReason.setAlpha(1f);
                }
                else {
                    rl_reason.setEnabled(false);
                    spReason.setEnabled(false);
                    rl_reason.setAlpha(0.5f);
//                    cvReason.setAlpha(0.5f);
                }
            }
        });


        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (qtyValidation()) {
                    clearFocus();
                    if(isExcess()){
                        if (spReasonList.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                        } else {
                            if (!Final_H_UOM.equals(LI_H_UOM)){
                                LI_L_UOM=LI_H_UOM;
                                LI_L_Qty=LI_H_Qty;
                                LI_H_UOM="0";
                                LI_H_Qty="0";

                            }
                            listener.confirm(Adj_H_UOM, Adj_L_UOM, lid_AdjHigherQty, lid_AdjLowerQty, LI_H_UOM, LI_L_UOM, LI_H_Qty, LI_L_Qty,spReasonList.get(spReason.getSelectedItemPosition()).getId(), Integer.parseInt(pos), Integer.parseInt(index));
                            dismiss();
                        }
                    }else {
                        listener.confirm(Adj_H_UOM, Adj_L_UOM, lid_AdjHigherQty, lid_AdjLowerQty, LI_H_UOM, LI_L_UOM, LI_H_Qty, LI_L_Qty,spReasonList.get(spReason.getSelectedItemPosition()).getId(), Integer.parseInt(pos), Integer.parseInt(index));
                        dismiss();
                    }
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
                    if (weighingItem.equals("Y")) {
                        etAdjHQty.setFilters(new InputFilter[]{
                                getDecimalLimitFilter(
                                        Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
                        });
                    } else {
                        etAdjHQty.setFilters(new InputFilter[]{}); // remove filter
                    }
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    private Runnable input_finish_checker = new Runnable() {
        public void run() {
            if (System.currentTimeMillis() > (last_text_edit_time + delay - 500)) {
                switch (editTextFlag) {
                    case "etAdjHQty": {
                        if (weighingItem.equals("Y")) {
                            if (etAdjHQty.getText().length() > 0) {
                                double lowerTotalQty = 0;
                                if (spAdjLUomList.size() != 0) {
                                    lowerTotalQty = Double.parseDouble(etAdjLQty.getText().toString().trim()) *
                                            Integer.parseInt(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc());
                                }

                                double balanceTotal = calculateSysTotalDb() - lowerTotalQty;
                                double balanceHTotal = balanceTotal / Integer.parseInt(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());
                                if(!etAdjHQty.getText().toString().trim().equals(".")){
                                if (Double.parseDouble(etAdjHQty.getText().toString().trim()) > balanceHTotal) {
                                    lid_AdjHigherQty = String.valueOf(balanceHTotal);
                                    etAdjHQty.setText(lid_AdjHigherQty);
                                } else {
                                    lid_AdjHigherQty = etAdjHQty.getText().toString().trim();
                                }
                                }
                            } else {
                                lid_AdjHigherQty = "0";
                                etAdjHQty.setText(lid_AdjHigherQty);
                            }

                            if (isExcess()) {
                                rl_reason.setEnabled(true);
                                spReason.setEnabled(true);
                                rl_reason.setAlpha(1f);
                            } else {
                                rl_reason.setEnabled(false);
                                spReason.setEnabled(false);
                                rl_reason.setAlpha(0.5f);
                            }
                            calculateAdjTotalDb();
                            calculateLoadInHDataDb();
                        }else {
                            if (etAdjHQty.getText().length() > 0) {
                                int lowerTotalQty = 0;
                                if (spAdjLUomList.size() != 0) {
                                    lowerTotalQty = Integer.parseInt(etAdjLQty.getText().toString().trim()) *
                                            Integer.parseInt(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc());
                                }

                                int balanceTotal = calculateSysTotal() - lowerTotalQty;
                                int balanceHTotal = balanceTotal / Integer.parseInt(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());
                                if (Integer.parseInt(etAdjHQty.getText().toString().trim()) > balanceHTotal) {
                                    lid_AdjHigherQty = String.valueOf(balanceHTotal);
                                    etAdjHQty.setText(lid_AdjHigherQty);
                                } else {
                                    lid_AdjHigherQty = etAdjHQty.getText().toString().trim();
                                }
                            } else {
                                lid_AdjHigherQty = "0";
                                etAdjHQty.setText(lid_AdjHigherQty);
                            }

                            if (isExcess()) {
                                rl_reason.setEnabled(true);
                                spReason.setEnabled(true);
                                rl_reason.setAlpha(1f);
                            } else {
                                rl_reason.setEnabled(false);
                                spReason.setEnabled(false);
                                rl_reason.setAlpha(0.5f);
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
                                double higherTotalQty = Double.parseDouble(etAdjHQty.getText().toString().trim()) *
                                        Integer.parseInt(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());
                                double balanceTotal = calculateSysTotalDb() - higherTotalQty;
                                double balanceLTotal = balanceTotal / Integer.parseInt(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc());
                                if (Double.parseDouble(etAdjLQty.getText().toString().trim()) > balanceLTotal) {
                                    lid_AdjLowerQty = String.valueOf(balanceLTotal);
                                    etAdjLQty.setText(lid_AdjLowerQty);
                                } else {
                                    lid_AdjLowerQty = etAdjLQty.getText().toString().trim();
                                }
                            } else {
                                lid_AdjLowerQty = "0";
                                etAdjLQty.setText(lid_AdjLowerQty);
                            }

                            if (isExcess()) {
                                rl_reason.setEnabled(true);
                                spReason.setEnabled(true);
                                rl_reason.setAlpha(1f);
                            } else {
                                rl_reason.setEnabled(false);
                                spReason.setEnabled(false);
                                rl_reason.setAlpha(0.5f);
                            }
                            calculateAdjTotalDb();
                            calculateLoadInHDataDb();
                        }else {
                            if (etAdjLQty.getText().length() > 0) {
                                int higherTotalQty = Integer.parseInt(etAdjHQty.getText().toString().trim()) *
                                        Integer.parseInt(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());
                                int balanceTotal = calculateSysTotal() - higherTotalQty;
                                int balanceLTotal = balanceTotal / Integer.parseInt(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc());
                                if (Integer.parseInt(etAdjLQty.getText().toString().trim()) > balanceLTotal) {
                                    lid_AdjLowerQty = String.valueOf(balanceLTotal);
                                    etAdjLQty.setText(lid_AdjLowerQty);
                                } else {
                                    lid_AdjLowerQty = etAdjLQty.getText().toString().trim();
                                }
                            } else {
                                lid_AdjLowerQty = "0";
                                etAdjLQty.setText(lid_AdjLowerQty);
                            }

                            if (isExcess()) {
                                rl_reason.setEnabled(true);
                                spReason.setEnabled(true);
                                rl_reason.setAlpha(1f);
                            } else {
                                rl_reason.setEnabled(false);
                                spReason.setEnabled(false);
                                rl_reason.setAlpha(0.5f);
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
                                if(spLoadInLUomList.size() != 0){
                                    lowerTotalQty = Double.parseDouble(etLoadInLQty.getText().toString().trim()) *
                                            Integer.parseInt(spLoadInLUomList.get(spLoadInLUom.getSelectedItemPosition()).getUpc());
                                }

                                double loadInCurrentTotal = calculateSysTotalDb() - calculateAdjTotalDb();
                                double balanceTotal = loadInCurrentTotal - lowerTotalQty;
                                double balanceHTotal = balanceTotal / Integer.parseInt(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc());
                                if (Double.parseDouble(etLoadInHQty.getText().toString().trim()) > balanceHTotal) {
                                    LI_H_Qty = String.valueOf(balanceHTotal);
                                    etLoadInHQty.setText(LI_H_Qty);
                                } else {
                                    LI_H_Qty = etLoadInHQty.getText().toString().trim();
                                }
                            } else {
                                LI_H_Qty = "0";
                                etLoadInHQty.setText(LI_H_Qty);
                            }
                            if(isExcess()){
                                rl_reason.setEnabled(true);
                                spReason.setEnabled(true);
                                rl_reason.setAlpha(1f);
                            }
                            else {
                                rl_reason.setEnabled(false);
                                spReason.setEnabled(false);
                                rl_reason.setAlpha(0.5f);
                            }
                            calculateLoadInInputTotalDb();
                            calcuateBalanceQtyDb();
                        }else{
                            if (etLoadInHQty.getText().length() > 0) {
                                int lowerTotalQty = 0;
                                if(spLoadInLUomList.size() != 0){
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
                            } else {
                                LI_H_Qty = "0";
                                etLoadInHQty.setText(LI_H_Qty);
                            }
                            if(isExcess()){
                                rl_reason.setEnabled(true);
                                spReason.setEnabled(true);
                                rl_reason.setAlpha(1f);
                            }
                            else {
                                rl_reason.setEnabled(false);
                                spReason.setEnabled(false);
                                rl_reason.setAlpha(0.5f);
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
                                        Integer.parseInt(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc());
                                double loadInCurrentTotal = calculateSysTotalDb() - calculateAdjTotalDb();
                                double balanceTotal = loadInCurrentTotal - higherTotalQty;
                                double balanceHTotal = balanceTotal / Integer.parseInt(spLoadInLUomList.get(spLoadInLUom.getSelectedItemPosition()).getUpc());
                                if (Double.parseDouble(etLoadInLQty.getText().toString().trim()) > balanceHTotal) {
                                    LI_L_Qty = String.valueOf(balanceHTotal);
                                    etLoadInLQty.setText(LI_L_Qty);
                                } else {
                                    LI_L_Qty = etLoadInLQty.getText().toString().trim();
                                }
                            } else {
                                LI_L_Qty = "0";
                                etLoadInLQty.setText(LI_L_Qty);
                            }
                            if (isExcess()) {
                                rl_reason.setEnabled(true);
                                spReason.setEnabled(true);
                                rl_reason.setAlpha(1f);
                            } else {
                                rl_reason.setEnabled(false);
                                spReason.setEnabled(false);
                                rl_reason.setAlpha(0.5f);
                            }
                            calculateLoadInInputTotalDb();
                            calcuateBalanceQtyDb();
                        }else {
                            if (etLoadInLQty.getText().length() > 0) {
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
                            } else {
                                LI_L_Qty = "0";
                                etLoadInLQty.setText(LI_L_Qty);
                            }
                            if (isExcess()) {
                                rl_reason.setEnabled(true);
                                spReason.setEnabled(true);
                                rl_reason.setAlpha(1f);
                            } else {
                                rl_reason.setEnabled(false);
                                spReason.setEnabled(false);
                                rl_reason.setAlpha(0.5f);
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
        try{
        spAdjHUomList.clear();
        for (int i = 0; i < uomList.size(); i++) {
            if (Final_H_UOM.equals(uomList.get(i).getUomID()) || Final_L_UOM.equals(uomList.get(i).getUomID())){
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(uomList.get(i).getUomID());
                data.setUomName(uomList.get(i).getUomName());
                data.setIsDefault(uomList.get(i).getIsDefault());
                data.setPrice(uomList.get(i).getPrice());
                data.setUpc(uomList.get(i).getUpc());
                spAdjHUomList.add(data);
            }
        }
        int pos = -1;
        for (int i = 0; i < spAdjHUomList.size(); i++) {
            if (Adj_H_UOM.equals(spAdjHUomList.get(i).getUomID())) {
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
                    etAdjHQty.setText(lid_AdjHigherQty);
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
                if(weighingItem.equals("Y")){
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
                    enableViewLower(rel_LAdjUomParent);
                    if(weighingItem.equals("Y")){
                        calculateLoadInLDataDb();
                    }
                    else {
                        calculateLoadInLData();
                    }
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    public int getAdjLUomList() {
        int pos = -1;
        spAdjLUomList.clear();
        int HUpc = Integer.valueOf(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());

        for (int i = 0; i < uomList.size(); i++) {
            if(Final_H_UOM.equals(uomList.get(i).getUomID()) || Final_L_UOM.equals(uomList.get(i).getUomID())) {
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
        try{
        spLoadInHUomList.clear();
        for (int i = 0; i < uomList.size(); i++) {
            if (Final_H_UOM.equals(uomList.get(i).getUomID()) || Final_L_UOM.equals(uomList.get(i).getUomID())){
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(uomList.get(i).getUomID());
                data.setUomName(uomList.get(i).getUomName());
                data.setIsDefault(uomList.get(i).getIsDefault());
                data.setPrice(uomList.get(i).getPrice());
                data.setUpc(uomList.get(i).getUpc());
                spLoadInHUomList.add(data);
            }
        }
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
                    etLoadInHQty.setText(LI_H_Qty);
                    tvadjhuom.setText(LI_H_UOM);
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
                if(weighingItem.equals("Y")){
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
                    tvadjluom.setText("");
                    disableView(rel_LLoadInUomParent);
                } else {
                    enableViewLower(rel_LLoadInUomParent);
                }

                spLoadInLUomAdapter = new SpinnerAdapterUOM(mContext, spLoadInLUomList);
                spLoadInLUom.setAdapter(spLoadInLUomAdapter);
                if (loadInLCalAutoFlag) {
                    if(weighingItem.equals("Y")){
                        calculateLoadInLDataDb();
                    }
                    else {
                        calculateLoadInLData();
                    }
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    public int getLoadInLUomList() {
        int pos = -1;
        spLoadInLUomList.clear();
        int HUpc = Integer.valueOf(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc());
        for (int i = 0; i < uomList.size(); i++) {
            if(Final_H_UOM.equals(uomList.get(i).getUomID()) || Final_L_UOM.equals(uomList.get(i).getUomID())) {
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

        tvAdjTotal.setText( AdjTotal +" "+RouteItemsSelUOMTableAdapter.getMinUomCode(lid_prd_ID));
        return AdjTotal;


    }
    public double calculateAdjTotalDb() {
        double AdjTotal = 0;
        double hQty = safeDouble(etAdjHQty.getText().toString().trim());
        double lQty = safeDouble(etAdjLQty.getText().toString().trim());
        if (hQty < 0) hQty = 0;
        if (lQty < 0) lQty = 0;
        try {
            if (spAdjLUomList.size() == 0) {
                AdjTotal = Double.parseDouble(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc())
                        * hQty;

            } else {
                AdjTotal = Double.parseDouble(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc())
                        * hQty +
                        Double.parseDouble(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc()) *
                                lQty;

            }

        } catch (Exception e) {
        }
        tvAdjTotal.setText( (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", AdjTotal)) + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(lid_prd_ID));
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
                Total =Double.parseDouble(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc())
                        * Double.parseDouble(etLoadInHQty.getText().toString().trim()) +
                        Double.parseDouble(spLoadInLUomList.get(spLoadInLUom.getSelectedItemPosition()).getUpc()) *
                                Double.parseDouble(etLoadInLQty.getText().toString().trim());

            }

        } catch (Exception e) {
        }
        int decimalCount = Integer.parseInt(
                StartEndDayProcessSharedPref.getweighing_decimalcount()
        );

        double totalValue = Double.parseDouble(String.valueOf(Total));

        String formattedTotal = String.format(
                Locale.US, "%." + decimalCount + "f", totalValue
        );

        tvLoadInTotal.setText( formattedTotal + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(lid_prd_ID));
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
        int decimalCount = Integer.parseInt(
                StartEndDayProcessSharedPref.getweighing_decimalcount()
        );

        double totalValue = Double.parseDouble(String.valueOf(total));

        String formattedTotal = String.format(
                Locale.US, "%." + decimalCount + "f", totalValue
        );

        tvLoadInTotal.setText( formattedTotal + " " + RouteItemsSelUOMTableAdapter.getMinUomCode(lid_prd_ID));
        calcuateBalanceQty();

        return total;
    }

    public int calcuateBalanceQty() {

        int balTotal = calculateSysTotal() - (calculateLoadInInputTotal() + calculateAdjTotal());

//        tvBalanceTotal.setText("(" + balTotal +" "+RouteItemsSelUOMTableAdapter.getMinUom(lid_prd_ID)+ ")");
        if(balTotal == 0){
            ConfirmBtnToggle(true);
        }else{
            ConfirmBtnToggle(false);
        }


        return balTotal;
    }
    public double calcuateBalanceQtyDb() {
        double epsilon = 0.005;

        double balTotal = calculateSysTotalDb() - (calculateLoadInInputTotalDb() + calculateAdjTotalDb());


        if(Math.abs(balTotal) < epsilon){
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
        try{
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    public void calculateLoadInHDataDb() {
        try{
        double loadInCurrentTotal = calculateSysTotalDb() - calculateAdjTotalDb();
        for (int i = 0; i < spLoadInHUomList.size(); i++) {
            if (loadInCurrentTotal / Double.parseDouble(spLoadInHUomList.get(i).getUpc()) != 0) {
                LI_H_Qty = String.valueOf(loadInCurrentTotal / Double.parseDouble(spLoadInHUomList.get(i).getUpc()));
                LI_H_UOM = spLoadInHUomList.get(i).getUomID();
                loadInHCalAutoFlag = true;
                loadInLCalAutoFlag = true;
//                etLoadInHQty.setText(LI_H_Qty);
                etLoadInHQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(LI_H_Qty)));
                spLoadInHUom.setSelection(i);
                break;
            } else {
                if (loadInCurrentTotal == 0) {
                    LI_H_Qty = String.valueOf(loadInCurrentTotal / Double.parseDouble(spLoadInHUomList.get(i).getUpc()));
                    LI_H_UOM = "0";
                    etLoadInHQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(LI_H_Qty)));
//                    etLoadInHQty.setText(LI_H_Qty);
                    spLoadInHUom.setSelection(0);
                }
            }
        }
        calculateLoadInLDataDb();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }



    public void calculateLoadInLData() {
        try{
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    public void calculateLoadInLDataDb() {
        try{
        double loadInCurrentTotal = calculateSysTotalDb() - calculateAdjTotalDb();
        for (int i = 0; i < spLoadInLUomList.size(); i++) {
            double loadInBalance = loadInCurrentTotal - ((Double.parseDouble(spLoadInHUomList.get(spLoadInHUom.getSelectedItemPosition()).getUpc()) *
                    Double.parseDouble(etLoadInHQty.getText().toString().trim())));
            if (loadInBalance % Double.parseDouble(spLoadInLUomList.get(i).getUpc()) == 0) {
                LI_L_Qty = String.valueOf(loadInBalance / Double.parseDouble(spLoadInLUomList.get(i).getUpc()));
                etLoadInLQty.setText(LI_L_Qty);
                LI_L_UOM = spLoadInLUomList.get(i).getUomID();
                spLoadInLUom.setSelection(i);
                break;
            }

        }
        calculateLoadInInputTotalDb();
        calcuateBalanceQtyDb();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void disableView(ViewGroup layout) {
        try{
        layout.setAlpha(0.7f);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(false);
            child.setClickable(false);
            if (child instanceof ViewGroup)
                disableView((ViewGroup) child);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void enableView(ViewGroup layout) {
        try{
        layout.setAlpha(1f);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(true);
            child.setClickable(true);
            if (child instanceof ViewGroup)
                enableView((ViewGroup) child);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void enableViewLower(ViewGroup layout) {
        try{
        layout.setAlpha(1f);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(true);
            child.setClickable(true);
            if (child instanceof ViewGroup)
                enableViewLower((ViewGroup) child);
        }

        spLoadInHUom.setEnabled(false);
        spLoadInHUom.setClickable(false);
        spLoadInLUom.setEnabled(false);
        spLoadInLUom.setClickable(false);
        spAdjHUom.setEnabled(false);
        spAdjHUom.setClickable(false);
        spAdjLUom.setEnabled(false);
        spAdjLUom.setClickable(false);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    private InputFilter getDecimalLimitFilter(int decimalCount) {
        return new InputFilter() {
            @Override
            public CharSequence filter(CharSequence source, int start, int end,
                                       Spanned dest, int dstart, int dend) {

                String newText =
                        dest.subSequence(0, dstart).toString()
                                + source.subSequence(start, end).toString()
                                + dest.subSequence(dend, dest.length()).toString();

                // block only "."
                if (newText.equals(".")) {
                    return "";
                }

                if (newText.contains(".")) {
                    int index = newText.indexOf(".");
                    int digitsAfterDecimal = newText.length() - index - 1;

                    if (digitsAfterDecimal > Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount())) {
                        return ""; // ❌ block extra decimals
                    }
                }
                return null; // ✅ allow
            }
        };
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
}