package com.product.sfa.customer.customeroperation.salesjob.offtakesalesnew;

import android.content.Context;
import android.os.Handler;
import android.text.Editable;
import android.text.InputType;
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
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class OffTakeSalesDetailAdapter extends RecyclerView.Adapter<OffTakeSalesDetailAdapter.ViewHolderItem> implements  CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<OffTakeSalesDetailDataModel> item_list;
    String isPage;
    Boolean isEditing = false;
    LanguageManager languageManager;
    OffTakeSalesTempListener listener;
    OffTakeSalesListener listener1;
    boolean higher = false, lower = false;

    public OffTakeSalesDetailAdapter(Context cContext, ArrayList<OffTakeSalesDetailDataModel> item_list, String isPage) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.isPage = isPage;
        languageManager = new LanguageManager(cContext);
        this.listener = (OffTakeSalesTempListener) cContext;
        this.listener1 = (OffTakeSalesListener) cContext;

    }

    public OffTakeSalesDetailAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_off_take_sales_detail_adapter1, parent, false);
        return new OffTakeSalesDetailAdapter.ViewHolderItem(view, new CustomTextWatcher(), cContext);
    }




    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }


    public void onBindViewHolder(@NonNull OffTakeSalesDetailAdapter.ViewHolderItem holder, int position) {
        try {

            OffTakeSalesDetailDataModel model = item_list.get(position);
            if (model.getWeighingItem().equals("Y")) {
                holder.etCaseQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                holder.etPieceQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            } else {
                holder.etCaseQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                holder.etPieceQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            }

            if (languageManager.getLang().equals("en")) {
                holder.itemName.setText(model.getItemName());
            } else if (languageManager.getLang().equals("ar")) {
                holder.itemName.setText(model.getPrd_nameArabic());
            }
            holder.tvHuom.setText(model.gethUomName());
            holder.tvLuom.setText(model.getlUomName());


            if (model.getHuomQty().equals("") && model.getLuomQty().equals("")) {
                holder.rlBtmm.setVisibility(View.GONE);

            } else {
                holder.rlBtmm.setVisibility(View.VISIBLE);
            }
            holder.VanhUom.setText(model.getHuomname());
            holder.vanLUom.setText(model.getLuomname());
            holder.vHQty.setText(model.getHuomQty());
            holder.vLQty.setText(model.getLuomQty());


            holder.itemCode.setText(model.getItemCode());
            updateVisibility(holder, model);

            holder.etCaseQty.setText("");
            holder.etPieceQty.setText("");
//        if(Integer.parseInt(model.getCaseQty()) > 0 || Integer.parseInt(model.getPieceQty()) > 0 ){
//            holder.etCaseQty.setText(model.getCaseQty());
//            holder.etPieceQty.setText(model.getPieceQty());
//            if(model.getCaseQty().equals("0")){
//                holder.etCaseQty.setText("");
//            }
//            if(model.getPieceQty().equals("0")){
//                holder.etPieceQty.setText("");
//            }
//        }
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
            if (model.gethUomName().equals("PCS")) {
                holder.llLowerUomView.setEnabled(false);
                holder.llLowerUomView.setAlpha(0.5f);
                holder.etPieceQty.setFocusable(false);
                holder.etPieceQty.setEnabled(false);
                holder.pcMinusIV.setEnabled(false);
                holder.pcPlusIv.setEnabled(false);
            } else {
                holder.llLowerUomView.setEnabled(true);
                holder.llLowerUomView.setAlpha(1f);
                holder.etPieceQty.setEnabled(true);
                holder.pcMinusIV.setEnabled(true);
                holder.pcPlusIv.setEnabled(true);
            }
            if (model.getWeighingItem().equals("Y")) {
                holder.llLowerUomView.setVisibility(View.GONE);
            } else {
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
//                    holder.etCaseQty.getText().clear();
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
//                        holder.etPieceQty.getText().clear();
                        holder.textWatcher.updatePosition(position, "piece", model.getIndex(), holder.etPieceQty);
                        holder.etPieceQty.addTextChangedListener(holder.textWatcher);

                        isEditing = true;
                    } else {
                        holder.etPieceQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }
                }
            });

            holder.llLowerUomView.setOnClickListener(v -> {
                listener1.OpenPopup(model.getIndex(), position);
//            if(LoginSharedPref.getRotEnableMultipleUom().equals("Y")) {
//                Intent intent = new Intent(cContext, LoadRequestItemDetailActivity.class);
//                intent.putExtra("ItemId", model.getItemId());
//                intent.putExtra("ItemCode", model.getItemCode());
//                intent.putExtra("ItemName", model.getItemName());
//                intent.putExtra("ItemDesc", "");
//                intent.putExtra("Index", String.valueOf(model.getIndex()));
//                intent.putExtra("sysHuomName", model.getHuomname());
//                intent.putExtra("sysHuomId", model.getSelectedHigherUom());
//                intent.putExtra("sysHQty", model.getCaseQty());
//                intent.putExtra("sysLuom", model.getLuomname());
//                intent.putExtra("sysLuomId", model.getSelectedLowerUom());
//                intent.putExtra("sysLQty", model.getPieceQty());
//                //   intent.putExtra("totalPiece", model.getTotalpcs());
//                intent.putExtra("lowerUpc", model.getLowerUpc());
//                intent.putExtra("higherUpc", model.getHigherUpc());
//                intent.putExtra("isPage", isPage);
//                intent.putExtra("vanStockHuom", model.getHuomname());
//                intent.putExtra("vanStockLuom", model.getLuomname());
//
//                intent.putExtra("CurrentHuom",model.getCurrentHuom());
//                intent.putExtra("CurrentLuom",model.getCurrentLuom());
//                intent.putExtra("CurrentLqty",model.getCurrentLqty());
//                intent.putExtra("CurrentHqty",model.getCurrentHqty());
////                intent.putExtra("vanStockHqty", model.getCaseVanStock());
////                intent.putExtra("vanStockLqty", model.getPieceVanStock());
////                intent.putExtra("totalCount", holder.totPc.getText().toString());
////                intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
////                intent.putExtra("customerId", cusId);
////                intent.putExtra("payType", payType);
//
//                //intent.putExtra("status",model.getStatus());
//                ((LoadRequestDetailActivity) cContext).startActivityForResult(intent, 1);
//            }
            });
            holder.llhigherUomView.setOnClickListener(v -> {
                listener1.OpenPopup(model.getIndex(), position);
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }


    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
                .with(cContext)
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
    public int getItemCount() {
        return item_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView itemName,VanhUom,vanLUom,vHQty,vLQty,tvCurrentHuom,tvCurrentLUom,tvCurrentHQty,tvCurrentLQty,tvHuom,tvLuom;
        EditText etCaseQty, etPieceQty;
        ImageView csPlusIv, csMinusIv, pcPlusIv, pcMinusIV;
        TextView itemCode;
        RelativeLayout llLowerUomView,llhigherUomView;
        RelativeLayout llLowerQty,llHigherQty;
        RelativeLayout rlBtmm;


        public OffTakeSalesDetailAdapter.CustomTextWatcher textWatcher;

        public ViewHolderItem(@NonNull View itemView, OffTakeSalesDetailAdapter.CustomTextWatcher watcher, Context context) {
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
            this.textWatcher = watcher;

            //font
            itemCode.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            itemName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            etPieceQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            etCaseQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
        }


    }

    public void updateList(ArrayList<OffTakeSalesDetailDataModel> list) {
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
            try {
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
                    } else {
                        item_list.get(position).setPieceQty(strText);
                        if (item_list.get(position).getPieceQty().equals("")) {
                            item_list.get(position).setPieceQty("0");
                            listener.PlusPressed(position);
                        } else {
                            int orderedQty = 0;
                            try {
                                orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                                        + (Integer.parseInt(item_list.get(position).getLowerUpc()) + Integer.parseInt(item_list.get(position).getPieceQty())));
                            } catch (Exception ex) {

                            }
                            item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
                            listener.PlusPressed(position);
                        }

                    }
                }
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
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
    private void updateVisibility(OffTakeSalesDetailAdapter.ViewHolderItem holder, OffTakeSalesDetailDataModel model) {
        try {
            if (isPage.equals("addNew")) {
                holder.csMinusIv.setVisibility(View.VISIBLE);
                holder.csPlusIv.setVisibility(View.VISIBLE);
                holder.pcMinusIV.setVisibility(View.VISIBLE);
                holder.pcPlusIv.setVisibility(View.VISIBLE);
                holder.etCaseQty.setEnabled(true);
                holder.etPieceQty.setEnabled(true);
                holder.llHigherQty.setVisibility(View.INVISIBLE);
                holder.llLowerQty.setVisibility(View.INVISIBLE);
            } else if (isPage.equals("confirm")) {
                holder.csMinusIv.setVisibility(View.INVISIBLE);
                holder.csPlusIv.setVisibility(View.INVISIBLE);
                holder.pcMinusIV.setVisibility(View.INVISIBLE);
                holder.pcPlusIv.setVisibility(View.INVISIBLE);
                holder.etCaseQty.setFocusable(false);
                holder.etPieceQty.setFocusable(false);
                holder.etCaseQty.setEnabled(false);
                holder.etPieceQty.setEnabled(false);
                holder.llHigherQty.setVisibility(View.INVISIBLE);
                holder.llLowerQty.setVisibility(View.INVISIBLE);
            } else if (isPage.equals("draft")) {
                holder.csMinusIv.setVisibility(View.VISIBLE);
                holder.csPlusIv.setVisibility(View.VISIBLE);
                holder.pcMinusIV.setVisibility(View.VISIBLE);
                holder.pcPlusIv.setVisibility(View.VISIBLE);
                holder.etCaseQty.setEnabled(true);
                holder.etPieceQty.setEnabled(true);
                holder.llHigherQty.setVisibility(View.VISIBLE);
                holder.llLowerQty.setVisibility(View.VISIBLE);
                holder.tvCurrentHuom.setText(model.getCurrentHuom());
                holder.tvCurrentLUom.setText(model.getCurrentLuom());
                holder.tvCurrentLQty.setText(model.getCurrentLqty());
                holder.tvCurrentHQty.setText(model.getCurrentHqty());
            } else if (isPage.equals("recent")) {
                holder.csMinusIv.setVisibility(View.VISIBLE);
                holder.csPlusIv.setVisibility(View.VISIBLE);
                holder.pcMinusIV.setVisibility(View.VISIBLE);
                holder.pcPlusIv.setVisibility(View.VISIBLE);
                holder.etCaseQty.setEnabled(true);
                holder.etPieceQty.setEnabled(true);
                holder.llHigherQty.setVisibility(View.INVISIBLE);
                holder.llLowerQty.setVisibility(View.INVISIBLE);

            } else if (isPage.equals("suggested")) {
                holder.csMinusIv.setVisibility(View.VISIBLE);
                holder.csPlusIv.setVisibility(View.VISIBLE);
                holder.pcMinusIV.setVisibility(View.VISIBLE);
                holder.pcPlusIv.setVisibility(View.VISIBLE);
                holder.etCaseQty.setEnabled(true);
                holder.etPieceQty.setEnabled(true);
                holder.llHigherQty.setVisibility(View.INVISIBLE);
                holder.llLowerQty.setVisibility(View.INVISIBLE);

            }

            if (isPage.equals("newCollection")) {
                holder.csPlusIv.setVisibility(View.INVISIBLE);
                holder.csMinusIv.setVisibility(View.INVISIBLE);
                holder.pcPlusIv.setVisibility(View.INVISIBLE);
                holder.pcMinusIV.setVisibility(View.INVISIBLE);
                holder.etCaseQty.setVisibility(View.INVISIBLE);
                holder.etPieceQty.setVisibility(View.INVISIBLE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }
    private void handleCsPlusIVClick(OffTakeSalesDetailAdapter.ViewHolderItem holder, int position, OffTakeSalesDetailDataModel model) {
        try {
            holder.csPlusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
            holder.etCaseQty.clearFocus();
            if (isPage.equals("collection")) {
//            if (holder.etCaseQty.getText().length() > 0) {
//                int val = Integer.parseInt(holder.etCaseQty.getText().toString());
//                val = val + 1;
//                holder.etCaseQty.setText(String.valueOf(val));
//                isEditing = false;
//                item_list.get(position).setCaseQty(String.valueOf(val));
//                // calculation
//
//
//                int orderedQty = 0;
//                try {
//                    orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
//                }
//                catch (Exception ex)
//                {
//                }
//                model.setOdd_TotalQty(String.valueOf(orderedQty));
//                listener.PlusPressed(position);
//                notifyItemChanged(position);
////                                listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
//
//            } else {
//                if (Integer.parseInt(model.getReqQty()) == 0) {
//                    holder.etCaseQty.setText(String.valueOf(0));
//                } else {
//                    holder.etCaseQty.setText(String.valueOf(1));
//                }
//                isEditing = false;
//                item_list.get(position).setCaseQty(holder.etCaseQty.getText().toString());
//                // calculation
//
//
//                int orderedQty = 0;
//                try {
//                    orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
//                }
//                catch (Exception ex)
//                {
//                }
//                model.setOdd_TotalQty(String.valueOf(orderedQty));
//                listener.PlusPressed(position);
//                notifyItemChanged(position);
//                //    listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
//            }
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
//            if (holder.etCaseQty.getText().length() > 0) {
//                int val = Integer.parseInt(holder.etCaseQty.getText().toString());
//                val = val + 1;
//                holder.etCaseQty.setText(String.valueOf(val));
//            } else {
//
//                holder.etCaseQty.setText(String.valueOf(1));
//            }
//            isEditing = false;
//            String s = holder.etCaseQty.getText().toString();
//            item_list.get(position).setCaseQty(holder.etCaseQty.getText().toString());
//            // calculation
//
//
//            int orderedQty = 0;
//            try {
//                orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
//            }
//            catch (Exception ex)
//            {
//            }
//            model.setOdd_TotalQty(String.valueOf(orderedQty));
//            listener.PlusPressed(position);
//            notifyItemChanged(position);
//            //  listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
//        }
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }
    private void handlePcPlusIVClick(OffTakeSalesDetailAdapter.ViewHolderItem holder, int position, OffTakeSalesDetailDataModel model) {
        try {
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
                        } catch (Exception ex) {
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
                    } catch (Exception ex) {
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
                } catch (Exception ex) {
                }
                model.setOdd_TotalQty(String.valueOf(orderedQty));
                listener.PlusPressed(position);
                notifyItemChanged(position);
                //  listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }
//    private void handleCsMinusIVClick(LoadRequestDetailAdapter.ViewHolderItem holder, int position, LoadRequestDetailDataModel model) {
//        holder.etCaseQty.clearFocus();
//        if (holder.etCaseQty.getText().length() > 0) {
//
//            int val = Integer.parseInt(holder.etCaseQty.getText().toString());
//            if (val > 0) {
//                holder.csMinusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                val = val - 1;
//                if (val == 0) {
//                    holder.etCaseQty.setText("");
//                } else {
//                    holder.etCaseQty.setText(String.valueOf(val));
//                }
//                isEditing = false;
//                item_list.get(position).setCaseQty(String.valueOf(val));
//                // calculation
//
//
//                int orderedQty = 0;
//                try {
//                    orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
//                }
//                catch (Exception ex)
//                {
//                }
//                model.setOdd_TotalQty(String.valueOf(orderedQty));
//                listener.PlusPressed(position);
//                notifyItemChanged(position);
////                        listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
//            }
//        } else {
//            holder.etCaseQty.setText("");
//            isEditing = false;
//            item_list.get(position).setCaseQty("0");
//            // calculation
//
//
//            int orderedQty = 0;
//            try {
//                orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
//            }
//            catch (Exception ex)
//            {
//            }
//            model.setOdd_TotalQty(String.valueOf(orderedQty));
//            listener.PlusPressed(position);
//            notifyItemChanged(position);
//            //  listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
//        }
//    }
    private void handleCsMinusIVClick(OffTakeSalesDetailAdapter.ViewHolderItem holder, int position, OffTakeSalesDetailDataModel model) {
        try {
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }

    private void handlePcMinusIVClick(OffTakeSalesDetailAdapter.ViewHolderItem holder, int position, OffTakeSalesDetailDataModel model) {
        try {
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
                    } catch (Exception ex) {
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
                } catch (Exception ex) {
                }
                model.setOdd_TotalQty(String.valueOf(orderedQty));
                listener.PlusPressed(position);
                notifyItemChanged(position);
                //  listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }
}