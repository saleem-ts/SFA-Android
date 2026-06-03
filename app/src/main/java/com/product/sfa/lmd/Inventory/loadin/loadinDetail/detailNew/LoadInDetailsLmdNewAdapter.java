package com.product.sfa.lmd.Inventory.loadin.loadinDetail.detailNew;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsArrayList;
import com.product.sfa.lmd.Inventory.loadin.LoadInDetailsLMDListener;
import com.product.sfa.lmd.Inventory.loadin.lmdloadbatch.LoadInLmdBatchActivity;
import com.product.sfa.lmd.Inventory.loadin.lmdloadbatch.batchNew.LoadInLmdBatchNewActivity;
import com.product.sfa.lmd.Inventory.loadin.lmdloadserial.LoadInLmdSerialActivity;
import com.product.sfa.lmd.Inventory.loadin.lmdloadserial.LoadInLmdSerialNewActivity;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.LoadinDetailLmdActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class LoadInDetailsLmdNewAdapter extends RecyclerView.Adapter<LoadInDetailsLmdNewAdapter.ViewHolderItem> implements CustomAlertDialog.OnAlertButtonClickListeners {

    Boolean runOneTime = false;
    LoadInDetailsLMDListener listener;

    private Context cContext;
    private ArrayList<LoadInDetailsArrayList> itemList;
    LanguageManager languageManager;

    public LoadInDetailsLmdNewAdapter(Context cContext, ArrayList<LoadInDetailsArrayList> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
        listener = (LoadInDetailsLMDListener) cContext;
        languageManager = new LanguageManager(cContext);
    }

    public LoadInDetailsLmdNewAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        RouteItemsSelUOMTableAdapter.init(cContext);
        RouteItemsTableAdapter.init(cContext);
        TempSerialAdjustTableAdapter.init(cContext);
        ItemsUOMTableAdapter.init(cContext);
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_in_details_lmd_new_adapter, parent, false);
        return new LoadInDetailsLmdNewAdapter.ViewHolderItem(view, new LoadInDetailsLmdNewAdapter.CustomTextWatcher(),cContext);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(LoadInDetailsLmdNewAdapter.@NonNull ViewHolderItem holder, int position) {
         try{
        final LoadInDetailsArrayList model = itemList.get(position);
        if(languageManager.getLang().equals("en")) {
            holder.tvitemName.setText(model.getPrd_Name());
        }else {
            holder.tvitemName.setText(model.getPrd_Name());
        }
        holder.tvItemCode.setText(model.getPrd_Code());
//        holder.llTransType.setVisibility(View.VISIBLE);


            holder.tvHSysQtyUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getLI_H_UOM()));
            holder.tvLSysQtyUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getLI_L_UOM()));
            if(model.getWeighingItem().equals("Y")){
                holder.tvHSysQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getLI_H_Qty())));
                holder.tvLSysQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getLI_L_Qty())));
                holder.tvHAdjQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getLid_AdjHigherQty())));
                holder.tvLAdjQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getLid_AdjLowerQty())));
                holder.tvHLiQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getFinal_H_Qty())));
                holder.tvLLiQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getFinal_L_Qty())));

            }
            else {
                holder.tvHSysQty.setText(model.getLI_H_Qty());
                holder.tvLSysQty.setText(model.getLI_L_Qty());
                holder.tvHAdjQty.setText(model.getLid_AdjHigherQty());
                holder.tvLAdjQty.setText(model.getLid_AdjLowerQty());
                holder.tvHLiQty.setText(model.getFinal_H_Qty());
                holder.tvLLiQty.setText(model.getFinal_L_Qty());
            }

            if(Double.parseDouble(model.getLI_H_Qty())==0){
                holder.tvHSysQtyUom.setText("-");
            }

            if(Double.parseDouble(model.getLI_L_Qty())==0){
                holder.tvLSysQtyUom.setText("-");
            }

        holder.tvHAdjUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getAdj_H_UOM()));
        holder.tvLAdjUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getAdj_L_UOM()));




        if(Double.parseDouble(model.getLid_AdjHigherQty())==0){
            holder.tvHAdjUom.setText("-");
        }
        if(Double.parseDouble(model.getLid_AdjLowerQty())==0){
            holder.tvLAdjUom.setText("-");
        }
//        holder.tvTransType.setText(model.getTransType());

//
            holder.tvHLiUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getFinal_H_UOM()));

            holder.tvLLiUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getFinal_L_UOM()));


            if(Double.parseDouble(model.getFinal_H_Qty())==0){
                holder.tvHLiUom.setText("-");
            }

            if(Double.parseDouble(model.getFinal_L_Qty())==0){
                holder.tvLLiUom.setText("-");
            }
//

             if (model.getSpec().equals("Y")){
                 holder.tvBatch.setVisibility(View.VISIBLE);
                 holder.tvSerial.setVisibility(View.GONE);
             }else  if (model.getSpec().equals("S")){
                 holder.tvSerial.setVisibility(View.VISIBLE);
                 holder.tvBatch.setVisibility(View.GONE);
             }
             else{
                 holder.tvSerial.setVisibility(View.GONE);
                 holder.tvBatch.setVisibility(View.GONE);
             }
        if (String.valueOf(RouteItemsTableAdapter.IsItemExistsInDb(model.getLid_prd_ID())).equals("0")) {
//            holder.ll_bottom_section.setBackgroundColor(Color.parseColor("#F4F5DB"));
            holder.ll_bottom_section.setBackground(cContext.getDrawable(R.drawable.cardborder_yellow));

        }
        else if((!(model.getLI_H_UOM().equals("0"))) && String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(model.getLI_H_UOM(),model.getLid_prd_ID())).equals("0") || ((!(model.getLI_L_UOM().equals("0"))) && String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(model.getLI_L_UOM(),model.getLid_prd_ID())).equals("0"))){
//            holder.ll_bottom_section.setBackgroundColor(Color.parseColor("#F4F5DB"));
            holder.ll_bottom_section.setBackground(cContext.getDrawable(R.drawable.cardborder_yellow));

        }
        else if ((Double.parseDouble(model.getLid_AdjHigherQty())) > 0 || (Double.parseDouble(model.getLid_AdjLowerQty())) > 0) {
//            holder.ll_bottom_section.setBackgroundColor(Color.parseColor("#ead0d0"));
            holder.ll_bottom_section.setBackground(cContext.getDrawable(R.drawable.cardborder_red));

        }
        else if ((Double.parseDouble(model.getLI_H_Qty())) == 0 && (Double.parseDouble(model.getLI_L_Qty())) == 0) {
//            holder.ll_bottom_section.setBackgroundColor(Color.parseColor("#ead0d0"));
            holder.ll_bottom_section.setBackground(cContext.getDrawable(R.drawable.cardborder_red));

        }

        else {
//            holder.ll_bottom_section.setBackgroundColor(Color.parseColor("#ffffff"));
            holder.ll_bottom_section.setBackground(cContext.getDrawable(R.drawable.cardborder));

        }

        holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(LoginSharedPref.getIsloadinedit().equals("Y")){
                    if (model.getSpec().equals("Y")) {
                        Intent intent = new Intent(cContext, LoadInLmdBatchNewActivity.class);
                        intent.putExtra("ItemId", model.getLid_prd_ID());
                        intent.putExtra("ItemCode", model.getPrd_Code());
                        intent.putExtra("ItemName", model.getPrd_Name());
                        intent.putExtra("ItemNameArabic", model.getPrd_NameArabic());
                        intent.putExtra("ItemDesc", model.getPrd_Name());
                        intent.putExtra("Type", "SL");
                        intent.putExtra("Location", "");
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId",model.getLih_id());
                        intent.putExtra("weighingItem",model.getWeighingItem());
                        intent.putExtra("status", model.getStatus());
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reqUom", model.getLI_H_UOM());
                        intent.putExtra("reqLowerUom", model.getLI_L_UOM());
                        intent.putExtra("reqLowerQty", model.getLI_L_Qty());
                        intent.putExtra("reqQty", model.getLI_H_Qty());
                        intent.putExtra("SysActualHqty", model.getLI_H_Qty());
                        intent.putExtra("SysActualLqty", model.getLI_L_Qty());
                        intent.putExtra("SysActualHuom", model.getLI_H_UOM());
                        intent.putExtra("SysActualLuom", model.getLI_L_UOM());
                        intent.putExtra("VanToVanFlag", "");
                        intent.putExtra("reasonId", model.getReasonId());
                        intent.putExtra("transType",model.getTransType());
                        intent.putExtra("higher_price",model.getHigherPrice());
                        intent.putExtra("lower_price",model.getLowerPrice());
                        ((LoadinDetailLmdNewActivity) cContext).startActivityForResult(intent, 1);
                    }
                    else if(model.getSpec().equals("S")) {
                        TempSerialAdjustTableAdapter.deleteDetail();
                        Intent intent = new Intent(cContext, LoadInLmdSerialNewActivity.class);
                        intent.putExtra("ItemCode", model.getPrd_Code());
                        intent.putExtra("ItemName", model.getPrd_Name());
                        intent.putExtra("ItemDesc", model.getPrd_Name());
                        intent.putExtra("location", "");
                        intent.putExtra("type", "");
                        intent.putExtra("itemId", model.getLid_prd_ID());
                        intent.putExtra("sysHigherQty", model.getLI_H_Qty());
                        intent.putExtra("sysLowerQty", model.getLI_L_Qty());
                        intent.putExtra("sysLowerUom", model.getLI_L_UOM());
                        intent.putExtra("sysHigherUom", model.getLI_H_UOM());
                        intent.putExtra("SysActualHqty", model.getLI_H_Qty());
                        intent.putExtra("SysActualLqty", model.getLI_L_Qty());
                        intent.putExtra("SysActualHuom", model.getLI_H_UOM());
                        intent.putExtra("SysActualLuom", model.getLI_L_UOM());
                        intent.putExtra("reasonId", model.getReasonId());
                        intent.putExtra("status", model.getStatus());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId", model.getLih_id());
                        intent.putExtra("VanToVanFlag", "");
                        intent.putExtra("lineNumber","");
                        intent.putExtra("transType",model.getTransType());
                        intent.putExtra("higher_price",model.getHigherPrice());
                        intent.putExtra("lower_price",model.getLowerPrice());
                        ((LoadinDetailLmdNewActivity) cContext).startActivityForResult(intent, 1);
                    }
                    else {
                        listener.OpenPopup(position, Integer.parseInt(model.getIndex()));
                    }
                }


            }
        });

         } catch (Exception ex) {
             ex.printStackTrace();
             StackTraceElement element = ex.getStackTrace()[0];
             String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
             String fullMessage = String.valueOf(ex) + "\n" + location;
             showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
         }


    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvItemCode, tvitemName,
                tvHOpnUom, tvLOpnUom, tvHOpnQty, tvLOpnQty,
                tvHFreshUom, tvLFreshUom, tvHFreshQty, tvLFreshQty,
                tvHSysQtyUom, tvLSysQtyUom, tvHSysQty, tvLSysQty,
                tvHAdjUom, tvLAdjUom, tvHAdjQty, tvLAdjQty,
                tvHLiUom, tvLLiUom, tvHLiQty, tvLLiQty,tvBatch,tvTransType,tvSerial;

        RelativeLayout rlItemParentLayout;
        LinearLayout llTransType,ll_bottom_section;

        public LoadInDetailsLmdNewAdapter.CustomTextWatcher textWatcher;

        public ViewHolderItem(@NonNull View itemView, LoadInDetailsLmdNewAdapter.CustomTextWatcher watcher, Context context) {
            super(itemView);
            try{
            tvItemCode = itemView.findViewById(R.id.tv_item_code_loadin_details_adapter);
            tvitemName = itemView.findViewById(R.id.tv_item_name_loadin_details_adapter);
            tvHOpnUom = itemView.findViewById(R.id.tv_cs_load_in_details_adapter);
            tvLOpnUom = itemView.findViewById(R.id.tv_pc_load_in_details_adapter);
            tvHOpnQty = itemView.findViewById(R.id.tv_cs_end_stk_good_stock_adapter);
            tvLOpnQty = itemView.findViewById(R.id.tv_pc_end_stk_price_good_stock_adapter);
            tvHFreshUom = itemView.findViewById(R.id.tv_cs_offload_good_stock_adapter);
            tvLFreshUom = itemView.findViewById(R.id.tv_pc_offload_good_stock_adapter);
            tvHFreshQty = itemView.findViewById(R.id.iv_cs_offload_price_good_stock_adapter);
            tvLFreshQty = itemView.findViewById(R.id.tv_pc_offload_price_good_stock_adapter);
            tvHSysQtyUom = itemView.findViewById(R.id.tv_cs_adj_good_stock_adapter);
            tvLSysQtyUom = itemView.findViewById(R.id.tv_pc_adj_good_stock_adapter);
            tvHSysQty = itemView.findViewById(R.id.tv_cs_adj_price_good_stock_adapter);
            tvLSysQty = itemView.findViewById(R.id.tv_pc_adj_price_gooda_stock_adapter);
            tvHAdjUom = itemView.findViewById(R.id.tv_cs_bal_good_stock_adapter);
            tvLAdjUom = itemView.findViewById(R.id.tv_pc_bal_good_stock_adapter);
            tvHAdjQty = itemView.findViewById(R.id.tv_cs_bal_price_good_stock_adapter);
            tvLAdjQty = itemView.findViewById(R.id.tv_pc_Li_price_good_stock_adapter);
            tvHLiUom = itemView.findViewById(R.id.tv_cs_Li_good_stock_adapter);
            tvLLiUom = itemView.findViewById(R.id.tv_pc_Li_good_stock_adapter);
            tvHLiQty = itemView.findViewById(R.id.tv_cs_Li_price_good_stock_adapter);
            tvLLiQty = itemView.findViewById(R.id.tv_pc_bal_price_good_stock_adapter);
            rlItemParentLayout = itemView.findViewById(R.id.rl_item_list_loadin_details_adapter);
            tvBatch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
                tvSerial = itemView.findViewById(R.id.tv_serial_loadin_details_adapter);
            tvTransType = itemView.findViewById(R.id.tv_trans_type_load_in_details_adapter);
            llTransType = itemView.findViewById(R.id.ll_trans_type);
                ll_bottom_section = itemView.findViewById(R.id.ll_bottom_section);
            this.textWatcher = watcher;


//            tvitemName.setTextSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]);
//            tvItemCode.setTextSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]);
            tvItemCode.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvitemName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            tvHOpnQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvHFreshQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvHSysQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvHAdjQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvHLiQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLOpnQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLFreshQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLSysQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLAdjQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLLiQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            } catch (Exception ex) {
                ex.printStackTrace();
                  }

        }
    }

    public void updateList(ArrayList<LoadInDetailsArrayList> list) {
        itemList = list;
        notifyDataSetChanged();
    }

    public class CustomTextWatcher implements TextWatcher {

        private int position;
        private int listPosition;
        long delay = 1000;
        EditText etQty;
        TextView finalCaseQty, finalPieceQty, tvTotal;
        RelativeLayout rlItemParentLayout;
        private String tvFlag;
        long last_text_edit_time = 0;
        String strText = "";
        Handler handler = new Handler();


        public void updatePosition(int position, String tvFlag, int listPosition, TextView finalCaseQty, TextView finalPieceQty, EditText etQty, RelativeLayout rlItemParentLayout) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.finalCaseQty = finalCaseQty;
            this.finalPieceQty = finalPieceQty;
            this.tvTotal = tvTotal;
            this.etQty = etQty;
            this.rlItemParentLayout = rlItemParentLayout;

        }

        @Override
        public void afterTextChanged(Editable s) {
            try{
            if (runOneTime) {
                strText = s.toString().trim();
                int totUnit = (Integer.parseInt(itemList.get(position).getCsSysQty()) * Integer.parseInt(itemList.get(position).getUpc())) +
                        Integer.parseInt(itemList.get(position).getPcSysQty());
                if (!strText.equals("")) {

                    if (tvFlag.equals("case")) {
                        itemList.get(position).setCsAdjQty(strText);
                        if (itemList.get(position).getCsAdjQty().equals("")) {
                            itemList.get(position).setCsAdjQty("0");
                        } else if (Integer.parseInt(itemList.get(position).getPcAdjQty()) > 0) {
                            int PieceValNew = totUnit - Integer.parseInt(itemList.get(position).getPcAdjQty());

                            if ((Integer.parseInt(itemList.get(position).getCsAdjQty()) * Integer.parseInt(itemList.get(position).getUpc()))
                                    <= PieceValNew) {

                            } else {
                                etQty.setText("");
                                itemList.get(position).setCsAdjQty("0");
                                etQty.setSelection(etQty.getText().length());
                            }
                        } else if ((Integer.parseInt(itemList.get(position).getCsAdjQty())
                                * Integer.parseInt(itemList.get(position).getUpc())) <= totUnit) {
                        } else if ((Integer.parseInt(itemList.get(position).getCsAdjQty())
                                * Integer.parseInt(itemList.get(position).getUpc())) > totUnit) {
                            itemList.get(position).setCsAdjQty("0");
                            etQty.setText("");
                            etQty.setSelection(etQty.getText().length());
                        } else {
                        }
                        int csFinalQty = totUnit - (Integer.parseInt(itemList.get(position).getPcAdjQty()) + (Integer.parseInt(itemList.get(position).getCsAdjQty()) * Integer.parseInt(itemList.get(position).getUpc())));
                        int finalCase = csFinalQty / Integer.parseInt(itemList.get(position).getUpc());
                        int finalPiece = csFinalQty % Integer.parseInt(itemList.get(position).getUpc());
                        itemList.get(position).setCsLiQty(String.valueOf(finalCase));
                        itemList.get(position).setPcLiQty(String.valueOf(finalPiece));
                        finalCaseQty.setText(String.valueOf(finalCase));
                        finalPieceQty.setText(String.valueOf(finalPiece));
                    } else {
                        itemList.get(position).setPcAdjQty(strText);

                        if (itemList.get(position).getPcAdjQty().equals("")) {
                            itemList.get(position).setPcAdjQty("0");
                        } else if (Integer.parseInt(itemList.get(position).getCsAdjQty()) > 0) {
                            int caseValNew = totUnit - (Integer.parseInt(itemList.get(position).getCsAdjQty()) * Integer.parseInt(itemList.get(position).getUpc()));
                            if ((Integer.parseInt(itemList.get(position).getPcAdjQty()) <= caseValNew) &&
                                    (Integer.parseInt(itemList.get(position).getPcAdjQty()) < Integer.parseInt(itemList.get(position).getUpc()))) {
                            } else {
                                etQty.setText("");
                                itemList.get(position).setPcAdjQty("0");
                                etQty.setSelection(etQty.getText().length());
                            }
                        } else if ((Integer.parseInt(itemList.get(position).getPcAdjQty()) <= totUnit) &&
                                (Integer.parseInt(itemList.get(position).getPcAdjQty()) < Integer.parseInt(itemList.get(position).getUpc()))) {
                        } else if ((Integer.parseInt(itemList.get(position).getPcAdjQty()) > totUnit) ||
                                (Integer.parseInt(itemList.get(position).getPcAdjQty()) >= Integer.parseInt(itemList.get(position).getUpc()))) {
                            itemList.get(position).setPcAdjQty("0");
                            etQty.setText("");
                            etQty.setSelection(etQty.getText().length());
                        }

                        int csFinalQty = totUnit - (Integer.parseInt(itemList.get(position).getPcAdjQty()) + (Integer.parseInt(itemList.get(position).getCsAdjQty()) * Integer.parseInt(itemList.get(position).getUpc())));
                        int finalCase = csFinalQty / Integer.parseInt(itemList.get(position).getUpc());
                        int finalPiece = csFinalQty % Integer.parseInt(itemList.get(position).getUpc());
                        itemList.get(position).setCsLiQty(String.valueOf(finalCase));
                        itemList.get(position).setPcLiQty(String.valueOf(finalPiece));
                        finalCaseQty.setText(String.valueOf(finalCase));
                        finalPieceQty.setText(String.valueOf(finalPiece));

                    }
                } else {
                    if (tvFlag.equals("case")) {
                        itemList.get(position).setCsAdjQty("0");
                        itemList.get(position).setCsLiQty(itemList.get(position).getCsSysQty());
                        finalCaseQty.setText(itemList.get(position).getCsSysQty());
                    } else {
                        itemList.get(position).setPcAdjQty("0");
                        itemList.get(position).setPcLiQty(itemList.get(position).getPcSysQty());
                        finalPieceQty.setText(itemList.get(position).getPcSysQty());
                    }
                    if (itemList.get(position).getPcAdjQty().equals("0") && itemList.get(position).getCsAdjQty().equals("0")) {
                        finalCaseQty.setText(itemList.get(position).getCsSysQty());
                        finalPieceQty.setText(itemList.get(position).getPcSysQty());
                    } else {
                        int csFinalQty = totUnit - (Integer.parseInt(itemList.get(position).getPcAdjQty()) + (Integer.parseInt(itemList.get(position).getCsAdjQty()) * Integer.parseInt(itemList.get(position).getUpc())));
                        int finalCase = csFinalQty / Integer.parseInt(itemList.get(position).getUpc());
                        int finalPiece = csFinalQty % Integer.parseInt(itemList.get(position).getUpc());
                        itemList.get(position).setCsLiQty(String.valueOf(finalCase));
                        itemList.get(position).setPcLiQty(String.valueOf(finalPiece));
                        finalCaseQty.setText(String.valueOf(finalCase));
                        finalPieceQty.setText(String.valueOf(finalPiece));
                    }
                }
            }
//            Double total = (Double.parseDouble(itemList.get(position).getCsLiQty()) * Double.parseDouble(itemList.get(position).getCasePrice())) +
//                    (Double.parseDouble(itemList.get(position).getPcLiQty()) * Double.parseDouble(itemList.get(position).getPiecePrice()));
//            tvTotal.setText(String.format("%.2f",total));
            if ((Integer.parseInt(itemList.get(position).getPcAdjQty())) > 0 || (Integer.parseInt(itemList.get(position).getCsAdjQty())) > 0) {
                rlItemParentLayout.setBackgroundColor(Color.parseColor("#ead0d0"));
            } else {
                rlItemParentLayout.setBackgroundColor(Color.parseColor("#ffffff"));
            }

            } catch (Exception ex) {
                ex.printStackTrace();
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
            }

        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            handler.removeCallbacks(input_finish_checker);
        }

        private Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 500)) {
                    runOneTime = false;
                }
            }
        };

    }
}
