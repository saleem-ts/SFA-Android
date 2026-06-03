package com.product.sfa.lmd.kpi.loadIn;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsArrayList;
import com.product.sfa.lmd.action_history.AHLoadIn.batch.AHLoadInBatchActivity;
import com.product.sfa.lmd.action_history.AHLoadIn.serial.AHLoadInSerialActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class KpiLoadInDetailAdapter extends RecyclerView.Adapter<KpiLoadInDetailAdapter.ViewHolderItem> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private Context cContext;
    private ArrayList<LoadInDetailsArrayList> itemList;
    LanguageManager languageManager;


    public KpiLoadInDetailAdapter(Context cContext, ArrayList<LoadInDetailsArrayList> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
        languageManager = new LanguageManager(cContext);

    }
    @Override
    public KpiLoadInDetailAdapter.ViewHolderItem onCreateViewHolder(ViewGroup parent, int viewType) {
        ItemsUOMTableAdapter.init(cContext);
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_kpi_load_in_detail, parent, false);
        return new KpiLoadInDetailAdapter.ViewHolderItem(view, cContext);
    }

    @Override
    public void onBindViewHolder(KpiLoadInDetailAdapter.ViewHolderItem holder, int position) {
        try{
        final LoadInDetailsArrayList model = itemList.get(position);
        holder.tvBatch.setVisibility(View.VISIBLE);
        holder.Serial.setVisibility(View.GONE);
        if(languageManager.getLang().equals("en"))
            holder.item_name.setText(model.getPrd_Name());
        else
            holder.item_name.setText(model.getPrd_NameArabic());
        holder.tvItemCode.setText(model.getPrd_Code());
        holder.tvTransType.setText(model.getTransType());
        if (model.getSpec().equals("Y")) {
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setText(cContext.getResources().getString(R.string.batch));
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));

        }
        else if(model.getSpec().equals("S")){
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setText(cContext.getResources().getString(R.string.serial));
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
        }
        else {
            holder.tvBatch.setVisibility(View.GONE);
        }

        holder.tvSysHUomQty.setText(model.getLI_H_Qty());
        holder.tvSysHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getLI_H_UOM()));
        if(model.getLI_L_Qty().equals("0.000") || model.getLI_L_Qty().equals("0")){
            holder.tvSysLUomQty.setVisibility(View.INVISIBLE);
            holder.tvAdLUomQty.setVisibility(View.INVISIBLE);
            holder.tvLiLUomQty.setVisibility(View.INVISIBLE);
        }
        else {
            holder.tvSysLUomQty.setVisibility(View.VISIBLE);
            holder.tvAdLUomQty.setVisibility(View.VISIBLE);
            holder.tvLiLUomQty.setVisibility(View.VISIBLE);
        }
        holder.tvSysLUomQty.setText(model.getLI_L_Qty());
        holder.tvSysLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getLI_L_UOM()));

        if(model.getLI_H_Qty().equals("0")){
            holder.tvSysHUom.setText("-");
        }

        if(model.getLI_L_Qty().equals("0")){
            holder.tvSysLUom.setText("-");
        }


        holder.tvAdjHUomQty.setText(model.getCsAdjQty());
        holder.tvAdjHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getAdj_H_UOM()));
        holder.tvAdLUomQty.setText(model.getPcAdjQty());
        holder.tvAdjLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getAdj_L_UOM()));

        if(model.getCsAdjQty().equals("0")){
            holder.tvAdjHUom.setText("-");
        }

        if(model.getPcAdjQty().equals("0")){
            holder.tvAdjLUom.setText("-");
        }


        holder.tvLiHUomQty.setText(model.getFinal_H_Qty());
        holder.tvLiHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getFinal_H_UOM()));
        holder.tvLiLUomQty.setText(model.getFinal_L_Qty());
        holder.tvLiLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getFinal_L_UOM()));

        if(model.getFinal_H_Qty().equals("0")){
            holder.tvLiHUom.setText("-");
        }

        if(model.getFinal_L_Qty().equals("0")){
            holder.tvLiLUom.setText("-");
        }

        holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(LoginSharedPref.getIsloadinedit().equals("Y")){
                    if (model.getSpec().equals("Y")) {
                        Intent intent = new Intent(cContext, AHLoadInBatchActivity.class);
                        intent.putExtra("ItemId", model.getLid_prd_ID());
                        intent.putExtra("ItemCode", model.getPrd_Code());
                        intent.putExtra("ItemName", model.getPrd_Name());
                        intent.putExtra("ItemNameArabic", model.getPrd_NameArabic());
                        intent.putExtra("ItemDesc", model.getPrd_Name());
                        intent.putExtra("Type", "SL");
                        intent.putExtra("Location", "");
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId",model.getDsd_dsp_ID());
                        intent.putExtra("weighingItem","");
                        intent.putExtra("status", model.getStatus());
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reqUom", model.getFinal_H_UOM());
                        intent.putExtra("reqLowerUom", model.getFinal_L_UOM());
                        intent.putExtra("reqLowerQty", model.getFinal_L_Qty());
                        intent.putExtra("reqQty", model.getFinal_H_Qty());
                        intent.putExtra("transType", model.getTransType());
                        intent.putExtra("weighing", model.getWeighingItem());
                        intent.putExtra("frompage", "kpi");

                        ((KpiLoadInDetailActivity) cContext).startActivityForResult(intent, 1);
                    }
                    else if(model.getSpec().equals("S")) {
                        Intent intent = new Intent(cContext, AHLoadInSerialActivity.class);
                        intent.putExtra("ItemCode", model.getPrd_Code());
                        intent.putExtra("ItemName", model.getPrd_Name());
                        intent.putExtra("ItemDesc", model.getPrd_Name());
                        intent.putExtra("ItemNameArabic", model.getPrd_NameArabic());
                        intent.putExtra("location", "");
                        intent.putExtra("type", "");
                        intent.putExtra("itemId", model.getLid_prd_ID());
                        intent.putExtra("sysHigherQty", model.getFinal_H_Qty());
                        intent.putExtra("sysLowerQty", model.getFinal_L_Qty());
                        intent.putExtra("sysLowerUom", model.getFinal_L_UOM());
                        intent.putExtra("sysHigherUom", model.getFinal_H_UOM());
                        intent.putExtra("status", model.getStatus());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId", model.getDsd_dsp_ID());
                        intent.putExtra("transType", model.getTransType());
                        intent.putExtra("weighing", model.getWeighingItem());
                        intent.putExtra("frompage", "kpi");

                        ((KpiLoadInDetailActivity) cContext).startActivityForResult(intent, 1);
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
    public long getItemId(int position)
    {
        return super.getItemId(position);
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
        TextView item_name, tvItemCode, tvSysHUom, tvSysHUomQty, tvSysLUom, tvSysLUomQty, tvAdjHUom, tvAdjHUomQty,
                tvAdjLUom, tvAdLUomQty, tvLiHUom, tvLiHUomQty, tvLiLUom, tvLiLUomQty,tvTransType,Serial,tvBatch,tvLocation,tvItemDesc;
        RelativeLayout rlItemParentLayout,rlNoStock;
        LinearLayout liPromotionType;
        ImageView ivNoStock;

        public ViewHolderItem(@NonNull View itemView, Context cContext) {
            super(itemView);

            item_name = itemView.findViewById(R.id.tv_item_name_load_in_details_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_loadin_details_adapter);

            Serial= itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvBatch= itemView.findViewById(R.id.tv_batch_loadin_details_adapter);
            tvSysHUom = itemView.findViewById(R.id.tv_cs_load_in_details_adapter);
            tvSysHUomQty = itemView.findViewById(R.id.tv_cs_sys_load_in_details_adapter);
            tvSysLUom = itemView.findViewById(R.id.tv_pc_load_in_details_adapter);
            tvSysLUomQty = itemView.findViewById(R.id.tv_pc_qty_load_in_details_adapter);
            tvAdjHUom = itemView.findViewById(R.id.tv_higher_adj_load_in_details_adapter);
            tvAdjHUomQty = itemView.findViewById(R.id.tv_higher_adj_qty_load_in_details_adapter);
            tvAdjLUom = itemView.findViewById(R.id.tv_lower_adj_load_in_details_adapter);
            tvAdLUomQty = itemView.findViewById(R.id.tv_lower_adj_qty_load_in_details_adapter);
            tvLiHUom = itemView.findViewById(R.id.tv_higher_li_load_in_details_adapter);
            tvLiHUomQty = itemView.findViewById(R.id.tv_higher_li_qty_load_in_details_adapter);
            tvLiLUom = itemView.findViewById(R.id.tv_lower_Li_load_in_details_adapter);
            tvLiLUomQty = itemView.findViewById(R.id.tv_lower_Li_qty_load_in_details_adapter);
            rlItemParentLayout = itemView.findViewById(R.id.rl_load_in_details);
            tvTransType = itemView.findViewById(R.id.tv_trans_type_load_in_details_adapter);
            tvLocation = itemView.findViewById(R.id.tv_item_type);
            tvItemDesc = itemView.findViewById(R.id.tv_item_desc_load_in_details_adapter);
            liPromotionType = itemView.findViewById(R.id.ll_trans_type);
            rlNoStock = itemView.findViewById(R.id.rl_no_stock_status);
            ivNoStock = itemView.findViewById(R.id.iv_no_stock_batch);

        }
    }
    public void updateList(ArrayList<LoadInDetailsArrayList> list) {
        itemList = list;
        notifyDataSetChanged();
    }
}
