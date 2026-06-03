package com.product.sfa.inventory.loadRequest.loadrequestdetail.loadRequestDetailNew;

import static android.view.View.INVISIBLE;

import android.content.Context;
import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.inventoryreconfirmation.inventoryreconnew.DecimalDigitsFilterInv;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.LoadRequestDetailDataModel;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.LoadRequestListener;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.LoadRequestTempListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class NewLoadRequestDetailAdapter extends RecyclerView.Adapter<NewLoadRequestDetailAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<LoadRequestDetailDataModel> item_list;
    String isPage;
    Boolean isEditing = false;
    LanguageManager languageManager;
    LoadRequestTempListener listener;
    LoadRequestListener listener1;
    boolean higher = false, lower = false;

    public NewLoadRequestDetailAdapter(Context cContext, ArrayList<LoadRequestDetailDataModel> item_list, String isPage) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.isPage = isPage;
        languageManager = new LanguageManager(cContext);
        this.listener = (LoadRequestTempListener) cContext;
        this.listener1 = (LoadRequestListener) cContext;

    }

    public NewLoadRequestDetailAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.new_load_request_detail_adapter1, parent, false);
        return new NewLoadRequestDetailAdapter.ViewHolderItem(view, new CustomTextWatcher(), cContext);
    }




    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }


    public void onBindViewHolder(@NonNull NewLoadRequestDetailAdapter.ViewHolderItem holder, int position) {


        try{
        LoadRequestDetailDataModel model = item_list.get(position);
        int decimalCount = 2;
        try {
            decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount());
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }

        if (model.getWeighingItem().equals("Y")) {
            holder.etCaseQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            holder.etPieceQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);

            InputFilter[] filters = new InputFilter[]{new DecimalDigitsFilterInv(6, decimalCount)};

            holder.etCaseQty.setFilters(filters);
            holder.etPieceQty.setFilters(filters);

        } else {

            holder.etCaseQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            holder.etPieceQty.setInputType(InputType.TYPE_CLASS_NUMBER);

            InputFilter[] filters = new InputFilter[]{new DecimalDigitsFilterInv(6, 0)};
            holder.etCaseQty.setFilters(filters);
            holder.etPieceQty.setFilters(filters);
        }

        if (languageManager.getLang().equals("en")) {
            holder.itemName.setText(model.getItemName());
        } else if (languageManager.getLang().equals("ar")) {
            holder.itemName.setText(model.getPrd_nameArabic());
        }
        if (holder.tvHuom != null) {
            holder.tvHuom.setText(model.gethUomName());
        }
        if (holder.tvLuom != null) {
            holder.tvLuom.setText(model.getlUomName());
        }


        if (model.getHuomQty().equals("")&&model.getLuomQty().equals("")){
            holder.tv_van_stk_qty.setVisibility(View.GONE);
            holder.tv_van_stk_label.setVisibility(View.GONE);


        }else{
            holder.tv_van_stk_qty.setVisibility(View.VISIBLE);
            holder.tv_van_stk_label.setVisibility(View.VISIBLE);        }
//        holder.VanhUom.setText(model.getHuomname());
//        holder.vanLUom.setText(model.getLuomname());
//        holder.vHQty.setText(model.getHuomQty());
        holder.tv_van_stk_qty.setText(model.getStockQty() +" "+ RouteItemsSelUOMTableAdapter.getMinUomCode(model.getItemId()));


        holder.itemCode.setText(model.getItemCode());
        updateVisibility(holder, model);

        holder.etCaseQty.setText("");
        holder.etPieceQty.setText("");

        String weighingItem = model.getWeighingItem(); // "Y" or "N"

// ---- CASE QTY ----
        String caseQtyStr = model.getCaseQty();
        String pieceQtyStr = model.getPieceQty();

        if ("Y".equalsIgnoreCase(weighingItem)) {
            // 🔹 Weighing item → allow decimal
            double caseQty = 0.0;
            double pieceQty = 0.0;
            try {
                caseQty = Double.parseDouble(caseQtyStr);
            } catch (NumberFormatException e) {
                caseQty = 0.0;
            }
            try {
                pieceQty = Double.parseDouble(pieceQtyStr);
            } catch (NumberFormatException e) {
                pieceQty = 0.0;
            }

            if (caseQty > 0 || pieceQty > 0) {
                holder.etCaseQty.setText(caseQtyStr);
                holder.etPieceQty.setText(pieceQtyStr);

                if (caseQty == 0.0) {
                    holder.etCaseQty.setText("");
                }
                if (pieceQty == 0.0) {
                    holder.etPieceQty.setText("");
                }
            }

        } else {
            // 🔹 Non-weighing item → integers only
            int caseQty = 0;
            int pieceQty = 0;
            try {
                caseQty = Integer.parseInt(caseQtyStr);
            } catch (NumberFormatException e) {
                caseQty = 0;
            }
            try {
                pieceQty = Integer.parseInt(pieceQtyStr);
            } catch (NumberFormatException e) {
                pieceQty = 0;
            }

            if (caseQty > 0 || pieceQty > 0) {
                holder.etCaseQty.setText(caseQtyStr);
                holder.etPieceQty.setText(pieceQtyStr);

                if (caseQty == 0) {
                    holder.etCaseQty.setText("");
                }
                if (pieceQty == 0) {
                    holder.etPieceQty.setText("");
                }
            }
        }
        holder.etCaseQty.setText(model.getCaseQty());
        holder.etPieceQty.setText(model.getPieceQty());
        // Enablement logic moved below after checking spTranOutLUomList.size()
        if(model.getWeighingItem().equals("Y")){
            holder.llLowerUomView.setVisibility(View.GONE);
        }else{
            holder.llLowerUomView.setVisibility(View.VISIBLE);
        }
        holder.csPlusIv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {
                    handleCsPlusIVClick(holder, position, model);
                }
            }
        });
        holder.pcPlusIv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {
                    handlePcPlusIVClick(holder, position, model);
                }
            }
        });
        holder.csMinusIv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                handleCsMinusIVClick(holder, position, model);
            }
        });
        holder.pcMinusIV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                handlePcMinusIVClick(holder, position, model);
            }
        });
        holder.etCaseQty.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.etCaseQty.getText().clear();
            }
        });
        holder.etPieceQty.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.etPieceQty.getText().clear();
            }
        });
        holder.etCaseQty.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                holder.etCaseQty.requestFocus();
                return false;
            }
        });
        holder.etPieceQty.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                holder.etPieceQty.requestFocus();
                return false;
            }
        });
        holder.etCaseQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (b) {
                    holder.textWatcher.updatePosition(position, "case", model.getIndex(), holder.etCaseQty);
                    holder.etCaseQty.addTextChangedListener(holder.textWatcher);
                    isEditing = true;
                } else {
                    holder.etCaseQty.removeTextChangedListener(holder.textWatcher);
                    isEditing = false;
                }

            }
        });
        holder.etPieceQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (b) {
                    holder.textWatcher.updatePosition(position, "piece", model.getIndex(), holder.etPieceQty);
                    holder.etPieceQty.addTextChangedListener(holder.textWatcher);

                    isEditing = true;
                } else {
                    holder.etPieceQty.removeTextChangedListener(holder.textWatcher);
                    isEditing = false;
                }
            }
        });

//        holder.llLowerUomView.setOnClickListener(v -> {
//            listener1.OpenPopup(model.getIndex(),position);
//        });
//        holder.llhigherUomView.setOnClickListener(v -> {
//            listener1.OpenPopup(model.getIndex(),position);
//        });

        holder.spTranOutHUom.setOnItemSelectedListener(null);
        holder.spTranOutLUom.setOnItemSelectedListener(null);

        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(model.getItemId()));

        holder.spTranOutHUomList.clear();
        holder.spTranOutHUomList.addAll(uomList);

        int posH = -1;
        for (int i = 0; i < uomList.size(); i++) {
            if (model.getSelectedHigherUom() != null && model.getSelectedHigherUom().equals(uomList.get(i).getUomID())) {
                posH = i;
            }
        }
        holder.spTranOutHUomAdapter = new SpinnerAdapterUOM(cContext, holder.spTranOutHUomList);
        holder.spTranOutHUom.setAdapter(holder.spTranOutHUomAdapter);
        if (posH != -1) {
            holder.spTranOutHUom.setSelection(posH);
        }

        holder.spTranOutLUomList.clear();
        int HUpc = 0;
        try {
            HUpc = Integer.valueOf(model.getHigherUpc());
        } catch (Exception e){
            if (holder.spTranOutHUomList.size() > 0 && posH != -1) {
                HUpc = Integer.valueOf(holder.spTranOutHUomList.get(posH).getUpc());
            }
        }

        for (int i = 0; i < uomList.size(); i++) {
            if (Integer.parseInt(uomList.get(i).getUpc()) < HUpc) {
                holder.spTranOutLUomList.add(uomList.get(i));
            }
        }

        int posL = -1;
        for (int i = 0; i < holder.spTranOutLUomList.size(); i++) {
            if (model.getSelectedLowerUom() != null && model.getSelectedLowerUom().equals(holder.spTranOutLUomList.get(i).getUomID())) {
                posL = i;
            }
        }

        holder.spTranOutLUomAdapter = new SpinnerAdapterUOM(cContext, holder.spTranOutLUomList);
        holder.spTranOutLUom.setAdapter(holder.spTranOutLUomAdapter);
        if (posL != -1) {
            holder.spTranOutLUom.setSelection(posL);
        }

        if (holder.spTranOutLUomList.size() == 0) {
            holder.llLowerUomView.setEnabled(false);
            holder.llLowerUomView.setAlpha(0.5f);
            holder.etPieceQty.setFocusable(false);
            holder.etPieceQty.setEnabled(false);
            holder.pcMinusIV.setEnabled(false);
            holder.pcPlusIv.setEnabled(false);
            holder.spTranOutLUom.setEnabled(false);
        } else {
            holder.llLowerUomView.setEnabled(true);
            holder.llLowerUomView.setAlpha(1f);
            if (!isPage.equals("confirm")) {
                holder.etPieceQty.setFocusableInTouchMode(true);
                holder.etPieceQty.setFocusable(true);
                holder.etPieceQty.setEnabled(true);
                holder.pcMinusIV.setEnabled(true);
                holder.pcPlusIv.setEnabled(true);
                holder.spTranOutLUom.setEnabled(true);
            }
        }

        holder.spTranOutHUom.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int sposition, long id) {
                String selectedUomId = holder.spTranOutHUomList.get(sposition).getUomID();
                if (model.getSelectedHigherUom() == null || !selectedUomId.equals(model.getSelectedHigherUom())) {
                    model.setSelectedHigherUom(selectedUomId);
                    model.setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(model.getItemId(), selectedUomId));
                    model.sethUomName(holder.spTranOutHUomList.get(sposition).getUomName());

                    // Update lower UOM list based on new higher UOM
                    holder.spTranOutLUomList.clear();
                    int newHUpc = Integer.valueOf(model.getHigherUpc());
                    for (int i = 0; i < uomList.size(); i++) {
                        if (Integer.parseInt(uomList.get(i).getUpc()) < newHUpc) {
                            holder.spTranOutLUomList.add(uomList.get(i));
                        }
                    }

                    if (holder.spTranOutLUomList.size() == 0) {
                        model.setPieceQty("0");
                        model.setSelectedLowerUom("0");
                        model.setLowerUpc("0");
                        model.setlUomName("");
                    } else {
                        boolean found = false;
                        for (int i = 0; i < holder.spTranOutLUomList.size(); i++) {
                            if (holder.spTranOutLUomList.get(i).getUomID().equals(model.getSelectedLowerUom())) {
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            model.setSelectedLowerUom(holder.spTranOutLUomList.get(0).getUomID());
                            model.setLowerUpc(holder.spTranOutLUomList.get(0).getUpc());
                            model.setlUomName(holder.spTranOutLUomList.get(0).getUomName());
                        }
                    }

                    double orderedQty = 0;
                    try {
                        String cQty = model.getCaseQty();
                        if (cQty == null || cQty.isEmpty()) cQty = "0";
                        String pQty = model.getPieceQty();
                        if (pQty == null || pQty.isEmpty()) pQty = "0";
                        orderedQty = (Double.parseDouble(model.getHigherUpc()) * Double.parseDouble(cQty)) +
                                (Double.parseDouble(model.getLowerUpc()) * Double.parseDouble(pQty));
                    } catch (Exception ex) { }
                    model.setOdd_TotalQty(String.valueOf(orderedQty));

                    listener.PlusPressed(position);

                    holder.spTranOutHUom.post(new Runnable() {
                        public void run() {
                            notifyItemChanged(position);
                        }
                    });
                }
            }
            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        holder.spTranOutLUom.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int sposition, long id) {
                String selectedUomId = holder.spTranOutLUomList.get(sposition).getUomID();
                if (model.getSelectedLowerUom() == null || !selectedUomId.equals(model.getSelectedLowerUom())) {
                    model.setSelectedLowerUom(selectedUomId);
                    model.setLowerUpc(RouteItemsSelUOMTableAdapter.getUPC(model.getItemId(), selectedUomId));
                    model.setlUomName(holder.spTranOutLUomList.get(sposition).getUomName());

                    double orderedQty = 0;
                    try {
                        String cQty = model.getCaseQty();
                        if (cQty == null || cQty.isEmpty()) cQty = "0";
                        String pQty = model.getPieceQty();
                        if (pQty == null || pQty.isEmpty()) pQty = "0";
                        orderedQty = (Double.parseDouble(model.getHigherUpc()) * Double.parseDouble(cQty)) +
                                (Double.parseDouble(model.getLowerUpc()) * Double.parseDouble(pQty));
                    } catch (Exception ex) { }
                    model.setOdd_TotalQty(String.valueOf(orderedQty));

                    listener.PlusPressed(position);

                    holder.spTranOutLUom.post(new Runnable() {
                        public void run() {
                            notifyItemChanged(position);
                        }
                    });
                }
            }
            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });
    }
    catch (Exception ex) {
        ex.printStackTrace();
    }

    }


    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView itemName,VanhUom,vanLUom,vHQty,vLQty,tvCurrentHuom,tvCurrentLUom,tvCurrentHQty,tvCurrentLQty,tvHuom,tvLuom,
                tv_van_stk_qty,tv_van_stk_label;
        EditText etCaseQty, etPieceQty;
        ImageView csPlusIv, csMinusIv, pcPlusIv, pcMinusIV;
        TextView itemCode;
        RelativeLayout llLowerUomView,llhigherUomView;
        RelativeLayout llLowerQty,llHigherQty;
        RelativeLayout rlBtmm;
        ArrayList<SpinnerDataModelUOM> spTranOutHUomList = new ArrayList<>();
        ArrayList<SpinnerDataModelUOM> spTranOutLUomList = new ArrayList<>();


        SpinnerAdapterUOM spTranOutHUomAdapter;
        SpinnerAdapterUOM spTranOutLUomAdapter;
        Spinner spTranOutHUom, spTranOutLUom;



        public NewLoadRequestDetailAdapter.CustomTextWatcher textWatcher;

        public ViewHolderItem(@NonNull View itemView, NewLoadRequestDetailAdapter.CustomTextWatcher watcher, Context context) {
            super(itemView);

            itemName = itemView.findViewById(R.id.tv_item_name_Load_request_adapter);

            llLowerUomView = itemView.findViewById(R.id.ll_Lower_Uom_Load_Request_adapter);
            llhigherUomView = itemView.findViewById(R.id.ll_Higher_Uom_Load_Request_adapter);
            etCaseQty = itemView.findViewById(R.id.et_Higher_Load_Request_adapter);
            etPieceQty = itemView.findViewById(R.id.et_Lower_Load_Request_adapter);
            csPlusIv = itemView.findViewById(R.id.iv_plus_Higher_Load_Request_adapter);
            csMinusIv = itemView.findViewById(R.id.iv_minus_Higher_Load_Request_adapter);
            pcPlusIv = itemView.findViewById(R.id.iv_plus_Lower_Load_Request_adapter);
            pcMinusIV = itemView.findViewById(R.id.iv_minus_Lower_Load_Request_adapter);
            itemCode = itemView.findViewById(R.id.tv_Item_code_Load_request_adapter);
            llHigherQty = itemView.findViewById(R.id.ll_current_qty_higher_Load_Request_adapter);
            tvCurrentHuom = itemView.findViewById(R.id.tv_current_higher_uom_Load_Request_adapter);
            tvCurrentLUom = itemView.findViewById(R.id.tv_current_lower_Load_Request_adapter);
            tvCurrentHQty = itemView.findViewById(R.id.tv_current_higher_qty_Load_Request_adapter);
            tvCurrentLQty = itemView.findViewById(R.id.tv_current_lower_qty_Load_Request_adapter);
            tvHuom = itemView.findViewById(R.id.tv_higher_uom_collection_adapter);
            tvLuom = itemView.findViewById(R.id.tv_lower_uom_collection_adapter);
            VanhUom = itemView.findViewById(R.id.tv_van_stk);
            vHQty = itemView.findViewById(R.id.tv_van_stk_val_sales_adapter);
            vanLUom = itemView.findViewById(R.id.tv_pc);
            rlBtmm = itemView.findViewById(R.id.cl_upc_dcd);
            vLQty = itemView.findViewById(R.id.tv_pc_val_sales_adapter);
            llLowerQty = itemView.findViewById(R.id.ll_current_qty_lower_Load_Request_adapter);
            tv_van_stk_label = itemView.findViewById(R.id.tv_van_stk_label);
            tv_van_stk_qty = itemView.findViewById(R.id.tv_van_stk_qty);

            spTranOutHUom = itemView.findViewById(R.id.sp_H_tran_out_fragment);
            spTranOutLUom = itemView.findViewById(R.id.sp_L_tran_out_fragment);


            this.textWatcher = watcher;
            spTranOutHUom.setFocusableInTouchMode(true);
            spTranOutLUom.setFocusableInTouchMode(true);

            //font
            itemCode.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            itemName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            etPieceQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            etCaseQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
        }


    }

    public void updateList(ArrayList<LoadRequestDetailDataModel> list) {
        item_list = list;
        notifyDataSetChanged();

    }


    public class CustomTextWatcher implements TextWatcher {

        private int position;
        private int listPosition;
        long delay = 1000;
        private String tvFlag;
        long last_text_edit_time = 0;
        String strText = "";
        Handler handler = new Handler();
        private TextView tvTotal;
        private EditText etPieceQty;


        public void updatePosition(int position, String tvFlag, int listPosition, EditText etPieceQty) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.etPieceQty = etPieceQty;

        }

        @Override
        public void afterTextChanged(Editable s) {
            try{
                if (isEditing) {
                    strText = s.toString().trim();
                    if (tvFlag.equals("case")) {
                        item_list.get(position).setCaseQty(strText);

                        if (item_list.get(position).getCaseQty().equals("")) {
                            item_list.get(position).setCaseQty("0");
                            listener.PlusPressed(position);
                        } else {
                            String weighingItem = item_list.get(position).getWeighingItem(); // "Y" or "N"

                            try {
                                if ("Y".equalsIgnoreCase(weighingItem)) {
                                    // 🔹 Weighing item → double
                                    double orderedQty =
                                            (Double.parseDouble(item_list.get(position).getHigherUpc()) *
                                                    Double.parseDouble(item_list.get(position).getCaseQty())) +
                                                    (Double.parseDouble(item_list.get(position).getLowerUpc()) *
                                                            Double.parseDouble(item_list.get(position).getPieceQty()));

                                    item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
                                } else {
                                    // 🔹 Non-weighing → integer
                                    int orderedQty =
                                            (Integer.parseInt(item_list.get(position).getHigherUpc()) *
                                                    Integer.parseInt(item_list.get(position).getCaseQty())) +
                                                    (Integer.parseInt(item_list.get(position).getLowerUpc()) *
                                                            Integer.parseInt(item_list.get(position).getPieceQty()));

                                    item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
                                }
                            } catch (Exception ex) {
                                ex.printStackTrace();
                            }

                            listener.PlusPressed(position);
                        }
                    }
                    else {
                        item_list.get(position).setPieceQty(strText);
                        if (item_list.get(position).getPieceQty().equals("")) {
                            item_list.get(position).setPieceQty("0");
                            listener.PlusPressed(position);
                        }
                        else {
                            int orderedQty=0;
                            try {
                                orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                                        + (Integer.parseInt(item_list.get(position).getLowerUpc()) + Integer.parseInt(item_list.get(position).getPieceQty())));
                            }
                            catch (Exception ex)
                            {

                            }
                            item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
                            listener.PlusPressed(position);
                        }

                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            Log.d("piece", etPieceQty.toString());
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
//            handler.removeCallbacks(input_finish_checker);
//            handler.removeCallbacks(null);
            Log.d("piece", etPieceQty.toString());
        }

        private Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
                    isEditing = false;
                }
            }
        };

    }
    private void updateVisibility(NewLoadRequestDetailAdapter.ViewHolderItem holder, LoadRequestDetailDataModel model) {
        try{
            if(isPage.equals("addNew")){
                holder.csMinusIv.setVisibility(View.VISIBLE);
                holder.csPlusIv.setVisibility(View.VISIBLE);
                holder.pcMinusIV.setVisibility(View.VISIBLE);
                holder.pcPlusIv.setVisibility(View.VISIBLE);
                holder.etCaseQty.setEnabled(true);
                holder.etPieceQty.setEnabled(true);
//            holder.llHigherQty.setVisibility(INVISIBLE);
//            holder.llLowerQty.setVisibility(INVISIBLE);
            }
            else if (isPage.equals("confirm")){
                holder.csMinusIv.setVisibility(INVISIBLE);
                holder.csPlusIv.setVisibility(INVISIBLE);
                holder.pcMinusIV.setVisibility(INVISIBLE);
                holder.pcPlusIv.setVisibility(INVISIBLE);
                holder.etCaseQty.setFocusable(false);
                holder.etPieceQty.setFocusable(false);
                holder.etCaseQty.setEnabled(false);
                holder.etPieceQty.setEnabled(false);
                holder.spTranOutHUom.setEnabled(false);
                holder.spTranOutLUom.setEnabled(false);
//            holder.llHigherQty.setVisibility(INVISIBLE);
//            holder.llLowerQty.setVisibility(INVISIBLE);
                holder.tv_van_stk_label.setVisibility(INVISIBLE);
                holder.tv_van_stk_qty.setVisibility(INVISIBLE);
            }
            else if (isPage.equals("draft")){
                holder.csMinusIv.setVisibility(View.VISIBLE);
                holder.csPlusIv.setVisibility(View.VISIBLE);
                holder.pcMinusIV.setVisibility(View.VISIBLE);
                holder.pcPlusIv.setVisibility(View.VISIBLE);
                holder.etCaseQty.setEnabled(true);
                holder.etPieceQty.setEnabled(true);
//            holder.llHigherQty.setVisibility(View.VISIBLE);
//            holder.llLowerQty.setVisibility(View.VISIBLE);
                holder.tvCurrentHuom.setText(model.getCurrentHuom());
                holder.tvCurrentLUom.setText(model.getCurrentLuom());
                holder.tvCurrentLQty.setText(model.getCurrentLqty());
                holder.tvCurrentHQty.setText(model.getCurrentHqty());
            }
            else if (isPage.equals("recent")){
                holder.csMinusIv.setVisibility(View.VISIBLE);
                holder.csPlusIv.setVisibility(View.VISIBLE);
                holder.pcMinusIV.setVisibility(View.VISIBLE);
                holder.pcPlusIv.setVisibility(View.VISIBLE);
                holder.etCaseQty.setEnabled(true);
                holder.etPieceQty.setEnabled(true);
//            holder.llHigherQty.setVisibility(INVISIBLE);
//            holder.llLowerQty.setVisibility(INVISIBLE);

            }
            else if (isPage.equals("suggested")){
                holder.csMinusIv.setVisibility(View.VISIBLE);
                holder.csPlusIv.setVisibility(View.VISIBLE);
                holder.pcMinusIV.setVisibility(View.VISIBLE);
                holder.pcPlusIv.setVisibility(View.VISIBLE);
                holder.etCaseQty.setEnabled(true);
                holder.etPieceQty.setEnabled(true);
//            holder.llHigherQty.setVisibility(INVISIBLE);
//            holder.llLowerQty.setVisibility(INVISIBLE);

            }

            if (isPage.equals("newCollection")) {
                holder.csPlusIv.setVisibility(INVISIBLE);
                holder.csMinusIv.setVisibility(INVISIBLE);
                holder.pcPlusIv.setVisibility(INVISIBLE);
                holder.pcMinusIV.setVisibility(INVISIBLE);
                holder.etCaseQty.setVisibility(INVISIBLE);
                holder.etPieceQty.setVisibility(INVISIBLE);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    private void handleCsPlusIVClick(NewLoadRequestDetailAdapter.ViewHolderItem holder, int position, LoadRequestDetailDataModel model) {
        holder.csPlusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
        holder.etCaseQty.clearFocus();
        if (isPage.equals("collection")) {

            String weighingItem = model.getWeighingItem(); // assuming "Y" or "N"

            if (holder.etCaseQty.getText().length() > 0) {
                String qtyStr = holder.etCaseQty.getText().toString().trim();

                if ("Y".equalsIgnoreCase(weighingItem)) {
                    // Weighing item → allow decimal
                    double val = 0.0;
                    try {
                        val = Double.parseDouble(qtyStr);
                    } catch (NumberFormatException e) {
                        val = 0.0; // fallback if "." or invalid
                    }
                    val = val + 1.0; // increment by 1 (or 0.5 if needed)
                    holder.etCaseQty.setText(String.valueOf(val));
                    item_list.get(position).setCaseQty(String.valueOf(val));
                    double orderedQty = 0;
                    try {
                        orderedQty = (Double.parseDouble(model.getHigherUpc()) *
                                Double.parseDouble(model.getCaseQty())) +
                                (Double.parseDouble(model.getLowerUpc()) *
                                        Double.parseDouble(model.getPieceQty()));
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                    model.setOdd_TotalQty(String.valueOf(orderedQty));

                    listener.PlusPressed(position);
                } else {
                    // Non-weighing item → integer only
                    int val = 0;
                    try {
                        val = Integer.parseInt(qtyStr);
                    } catch (NumberFormatException e) {
                        val = 0;
                    }
                    val = val + 1;
                    holder.etCaseQty.setText(String.valueOf(val));
                    item_list.get(position).setCaseQty(String.valueOf(val));
                    int orderedQty = 0;
                    try {
                        orderedQty = (Integer.parseInt(model.getHigherUpc()) *
                                Integer.parseInt(model.getCaseQty())) +
                                (Integer.parseInt(model.getLowerUpc()) *
                                        Integer.parseInt(model.getPieceQty()));
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                    model.setOdd_TotalQty(String.valueOf(orderedQty));

                    listener.PlusPressed(position);
                }

                isEditing = false;
                notifyItemChanged(position);

            } else {
                // If empty, set initial value
                if ("Y".equalsIgnoreCase(weighingItem)) {
                    // Weighing item → default to 1.0
                    holder.etCaseQty.setText("1.0");
                } else {
                    // Non-weighing → integer logic
                    if (Integer.parseInt(model.getReqQty()) == 0) {
                        holder.etCaseQty.setText("0");
                    } else {
                        holder.etCaseQty.setText("1");
                    }
                }

                isEditing = false;
                item_list.get(position).setCaseQty(holder.etCaseQty.getText().toString());

                int orderedQty = 0;
                try {
                    orderedQty = (Integer.parseInt(model.getHigherUpc()) *
                            Integer.parseInt(model.getCaseQty())) +
                            (Integer.parseInt(model.getLowerUpc()) *
                                    Integer.parseInt(model.getPieceQty()));
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                model.setOdd_TotalQty(String.valueOf(orderedQty));

                listener.PlusPressed(position);
                notifyItemChanged(position);
            }
        } else {

            String weighingItem = model.getWeighingItem(); // "Y" for weighing, "N" otherwise

            if (holder.etCaseQty.getText().length() > 0) {
                String qtyStr = holder.etCaseQty.getText().toString().trim();

                if ("Y".equalsIgnoreCase(weighingItem)) {
                    // 🔹 Weighing item → use double
                    double val = 0.0;
                    try {
                        val = Double.parseDouble(qtyStr);
                    } catch (NumberFormatException e) {
                        val = 0.0; // fallback if input is "." or invalid
                    }
                    val = val + 1.0; // increment (change to 0.5 if you want half steps)
                    holder.etCaseQty.setText(String.valueOf(val));
                    double orderedQty = 0;
                    try {
                        orderedQty =
                                (Double.parseDouble(model.getHigherUpc()) * Double.parseDouble(model.getCaseQty())) +
                                        (Double.parseDouble(model.getLowerUpc()) * Double.parseDouble(model.getPieceQty()));
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                    model.setOdd_TotalQty(String.valueOf(orderedQty));

                } else {
                    // 🔹 Non-weighing item → use int
                    int val = 0;
                    try {
                        val = Integer.parseInt(qtyStr);
                    } catch (NumberFormatException e) {
                        val = 0;
                    }
                    val = val + 1;
                    holder.etCaseQty.setText(String.valueOf(val));
                    int orderedQty = 0;
                    try {
                        orderedQty =
                                (Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) +
                                        (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty()));
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                    model.setOdd_TotalQty(String.valueOf(orderedQty));

                }
            } else {
                // 🔹 First time value
                if ("Y".equalsIgnoreCase(weighingItem)) {
                    holder.etCaseQty.setText("1.0");  // default for weighing
                } else {
                    holder.etCaseQty.setText("1");    // default for non-weighing
                }
            }

            isEditing = false;

// Save back to model
            item_list.get(position).setCaseQty(holder.etCaseQty.getText().toString());

// 🔹 Recalculate orderedQty

            listener.PlusPressed(position);
            notifyItemChanged(position);
        }
    }
    private void handlePcPlusIVClick(NewLoadRequestDetailAdapter.ViewHolderItem holder, int position, LoadRequestDetailDataModel model) {
        holder.pcPlusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
        holder.etPieceQty.clearFocus();
        if (isPage.equals("collection")) {
            if (holder.etPieceQty.getText().length() > 0) {

                int val = Integer.parseInt(holder.etPieceQty.getText().toString());
                if (val < (Integer.parseInt(model.getUpc()) - 1) && val < (Integer.parseInt(model.getUpc()) - 1)) {
                    val = val + 1;
                    holder.etPieceQty.setText(String.valueOf(val));
                    isEditing = false;
                    item_list.get(position).setPieceQty(String.valueOf(val));
// calculation


                    int orderedQty = 0;
                    try {
                        orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                    }
                    catch (Exception ex)
                    {
                    }
                    model.setOdd_TotalQty(String.valueOf(orderedQty));
                    listener.PlusPressed(position);
                    notifyItemChanged(position);
                    //     listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                }

            } else {
                if (Integer.parseInt(model.getReqQty()) == 0) {
                    holder.etPieceQty.setText(String.valueOf(0));
                } else {
                    holder.etPieceQty.setText(String.valueOf(1));
                }
                isEditing = false;
                item_list.get(position).setPieceQty(holder.etPieceQty.getText().toString());
                // calculation


                int orderedQty = 0;
                try {
                    orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                }
                catch (Exception ex)
                {
                }
                model.setOdd_TotalQty(String.valueOf(orderedQty));
                listener.PlusPressed(position);
                notifyItemChanged(position);
                //    listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
            }
        } else {
            if (holder.etPieceQty.getText().length() > 0) {
                int val = Integer.parseInt(holder.etPieceQty.getText().toString());
//                            if (val < (Integer.parseInt(model.getUpc()) - 1)) {
                val = val + 1;
                holder.etPieceQty.setText(String.valueOf(val));
                //  }
            } else {

                holder.etPieceQty.setText(String.valueOf(1));
            }
            isEditing = false;
            item_list.get(position).setPieceQty(holder.etPieceQty.getText().toString());
            // calculation


            int orderedQty = 0;
            try {
                orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
            }
            catch (Exception ex)
            {
            }
            model.setOdd_TotalQty(String.valueOf(orderedQty));
            listener.PlusPressed(position);
            notifyItemChanged(position);
            //  listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());

        }
    }

    private void handleCsMinusIVClick(NewLoadRequestDetailAdapter.ViewHolderItem holder, int position, LoadRequestDetailDataModel model) {
        holder.etCaseQty.clearFocus();
        String weighingItem = model.getWeighingItem(); // "Y" or "N"

        if (holder.etCaseQty.getText().length() > 0) {
            String qtyStr = holder.etCaseQty.getText().toString().trim();

            if ("Y".equalsIgnoreCase(weighingItem)) {
                // 🔹 Weighing item → double
                double val = 0.0;
                try {
                    val = Double.parseDouble(qtyStr);
                } catch (NumberFormatException e) {
                    val = 0.0;
                }

                if (val > 0.0) {
                    holder.csMinusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    val = val - 1.0; // decrement (change to 0.5 if needed)

                    if (val <= 0.0) {
                        holder.etCaseQty.setText("");
                        item_list.get(position).setCaseQty("0");
                    } else {
                        holder.etCaseQty.setText(String.valueOf(val));
                        item_list.get(position).setCaseQty(String.valueOf(val));
                    }

                    isEditing = false;

                    // 🔹 Recalculate orderedQty
                    double orderedQty = 0;
                    try {
                        orderedQty =
                                (Double.parseDouble(model.getHigherUpc()) * Double.parseDouble(model.getCaseQty())) +
                                        (Double.parseDouble(model.getLowerUpc()) * Double.parseDouble(model.getPieceQty()));
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                    model.setOdd_TotalQty(String.valueOf(orderedQty));

                    listener.PlusPressed(position); // or MinusPressed if you have
                    notifyItemChanged(position);
                }
            } else {
                // 🔹 Non-weighing item → integer
                int val = 0;
                try {
                    val = Integer.parseInt(qtyStr);
                } catch (NumberFormatException e) {
                    val = 0;
                }

                if (val > 0) {
                    holder.csMinusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    val = val - 1;

                    if (val == 0) {
                        holder.etCaseQty.setText("");
                    } else {
                        holder.etCaseQty.setText(String.valueOf(val));
                    }

                    isEditing = false;
                    item_list.get(position).setCaseQty(String.valueOf(val));

                    int orderedQty = 0;
                    try {
                        orderedQty =
                                (Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) +
                                        (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty()));
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                    model.setOdd_TotalQty(String.valueOf(orderedQty));

                    listener.PlusPressed(position); // or MinusPressed if available
                    notifyItemChanged(position);
                }
            }

        } else {
            // 🔹 Empty field
            holder.etCaseQty.setText("");
            isEditing = false;
            item_list.get(position).setCaseQty("0");

            int orderedQty = 0;
            try {
                orderedQty =
                        (Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) +
                                (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty()));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            model.setOdd_TotalQty(String.valueOf(orderedQty));
            listener.PlusPressed(position); // or MinusPressed if you have
            notifyItemChanged(position);
        }
    }

    private void handlePcMinusIVClick(NewLoadRequestDetailAdapter.ViewHolderItem holder, int position, LoadRequestDetailDataModel model) {
        holder.etPieceQty.clearFocus();
        if (holder.etPieceQty.getText().length() > 0) {
            int val = Integer.parseInt(holder.etPieceQty.getText().toString());
            if (val > 0) {
                holder.pcMinusIV.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                val = val - 1;
                if (val == 0) {
                    holder.etPieceQty.setText("");
                } else {
                    holder.etPieceQty.setText(String.valueOf(val));
                }
                isEditing = false;
                item_list.get(position).setPieceQty(String.valueOf(val));
                // calculation


                int orderedQty = 0;
                try {
                    orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                }
                catch (Exception ex)
                {
                }
                model.setOdd_TotalQty(String.valueOf(orderedQty));
                listener.PlusPressed(position);
                notifyItemChanged(position);
                // listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
            }
        } else {
            holder.etPieceQty.setText("");
            isEditing = false;
            item_list.get(position).setPieceQty("0");
            // calculation


            int orderedQty = 0;
            try {
                orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
            }
            catch (Exception ex)
            {
            }
            model.setOdd_TotalQty(String.valueOf(orderedQty));
            listener.PlusPressed(position);
            notifyItemChanged(position);
            //  listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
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