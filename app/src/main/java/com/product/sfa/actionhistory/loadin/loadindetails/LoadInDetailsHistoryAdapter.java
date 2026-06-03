package com.product.sfa.actionhistory.loadin.loadindetails;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
//import com.product.sfa.actionhistory.invreconfirmation.batch.InvReconfirmBatchAHActivity;
import com.product.sfa.actionhistory.loadin.batch.LoadinBatchAHActivity;
import com.product.sfa.actionhistory.loadin.serial.LoadinSerialAHActivity;
import com.product.sfa.inventory.loadin.batch.LoadinBatchActivity;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsArrayList;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadInDetailsHistoryAdapter extends RecyclerView.Adapter<LoadInDetailsHistoryAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<LoadInDetailsArrayList> itemList;
    LanguageManager languageManager;
    Animation fadeInAnimation;
    String batchId;

    public LoadInDetailsHistoryAdapter(Context cContext, ArrayList<LoadInDetailsArrayList> itemList,String batchId) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.batchId = batchId;
        languageManager = new LanguageManager(cContext);
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);


    }

    public LoadInDetailsHistoryAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemsUOMTableAdapter.init(cContext);
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_in_details_adapter, parent, false);
        return new LoadInDetailsHistoryAdapter.ViewHolderItem(view);

    }

    @Override
    public void onBindViewHolder(LoadInDetailsHistoryAdapter.@NonNull ViewHolderItem holder, int position) {
        final LoadInDetailsArrayList model = itemList.get(position);

        if(languageManager.getLang().equals("en")) {
            holder.tvitemName.setText(model.getPrd_Name());
        }else {
            holder.tvitemName.setText(model.getPrd_NameArabic());
        }
        holder.tvItemCode.setText(model.getPrd_Code());
        holder.tvHOpnUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getEndStock_H_UOM()));
        holder.tvLOpnUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getEndStock_L_UOM()));
        holder.tvHOpnQty.setText(model.getLod_EndStock_H_Qty());
        holder.tvLOpnQty.setText(model.getLod_EndStock_L_Qty());
        if(model.getSpec().equals("Y")){
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
            holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
            holder.tvBatch.setText(R.string.batch);
        }else if(model.getSpec().equals("S")){
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
            holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
            holder.tvBatch.setText(R.string.serial);
        }else {
            holder.tvBatch.setVisibility(View.GONE);
        }
        if(model.getLod_EndStock_L_Qty().equals("0")){
            holder.tvLOpnUom.setText("-");
        }

        if(model.getLod_EndStock_H_Qty().equals("0")){
            holder.tvHOpnUom.setText("-");
        }


        holder.tvHFreshUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getFresh_H_UOM()));
        holder.tvLFreshUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getFresh_L_UOM()));
        holder.tvHFreshQty.setText(model.getFresh_HigherQty());
        holder.tvLFreshQty.setText(model.getFresh_LowerQty());

        if(model.getFresh_HigherQty().equals("0")){
            holder.tvHFreshUom.setText("-");
        }

        if(model.getFresh_LowerQty().equals("0")){
            holder.tvLFreshUom.setText("-");
        }

        holder.tvHFinalUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getFinal_H_UOM()));
        holder.tvLFinalUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getFinal_L_UOM()));
        holder.tvHFinalQty.setText(model.getFinal_H_Qty());
        holder.tvLFinalQty.setText(model.getFinal_L_Qty());

        if(model.getFinal_H_Qty().equals("0")){
            holder.tvHFinalUom.setText("-");
        }

        if(model.getFinal_L_Qty().equals("0")){
            holder.tvLFinalUom.setText("-");
        }

        holder.tvHAdjUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getAdj_H_UOM()));
        holder.tvLAdjUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getAdj_L_UOM()));
        holder.tvHAdjQty.setText(model.getLid_AdjHigherQty());
        holder.tvLAdjQty.setText(model.getLid_AdjLowerQty());

        if(model.getLid_AdjHigherQty().equals("0")){
            holder.tvHAdjUom.setText("-");
        }
        if(model.getLid_AdjLowerQty().equals("0")){
            holder.tvLAdjUom.setText("-");
        }


        holder.tvHLiUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getLI_H_UOM()));
        holder.tvLLiUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getLI_L_UOM()));
        holder.tvHLiQty.setText(model.getLI_H_Qty());
        holder.tvLLiQty.setText(model.getLI_L_Qty());

        if(model.getLI_H_Qty().equals("0")){
            holder.tvHLiUom.setText("-");
        }

        if(model.getLI_L_Qty().equals("0")){
            holder.tvLLiUom.setText("-");
        }
        if ((Double.parseDouble(model.getLid_AdjHigherQty())) > 0 || (Double.parseDouble(model.getLid_AdjLowerQty())) > 0) {
            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ead0d0"));
        } else {
            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ffffff"));
        }

        holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.rlItemParentLayout.startAnimation(fadeInAnimation);
                if (model.getSpec().equals("Y")) {
                    Intent intent = new Intent(cContext, LoadinBatchAHActivity.class);
                    intent.putExtra("ItemId", model.getLid_prd_ID());
                    intent.putExtra("ItemCode", model.getPrd_Code());
                    if(languageManager.getLang().equals("en"))
                        intent.putExtra("ItemName", model.getPrd_Name());
                    else
                        intent.putExtra("ItemName", model.getPrd_NameArabic());
                    intent.putExtra("ItemDesc", model.getPrd_Name());
                    intent.putExtra("Type", "SL");
                    intent.putExtra("Location", "");
                    intent.putExtra("Index", String.valueOf(model.getIndex()));
//                    intent.putExtra("dspId",model.getLih_id());
                    intent.putExtra("dspId",model.getLid_header_ID());
                    intent.putExtra("batchId",batchId);
                    intent.putExtra("weighingItem", RouteItemsTableAdapter.getWeighingItem(model.getLid_prd_ID()));
                    intent.putExtra("status", model.getStatus());
                    intent.putExtra("lineNumber", "");
                    intent.putExtra("reqUom", model.getFinal_H_UOM());
                    intent.putExtra("reqLowerUom", model.getFinal_L_UOM());
                    intent.putExtra("reqLowerQty", model.getFinal_L_Qty());
                    intent.putExtra("reqQty", model.getFinal_H_Qty());
                    intent.putExtra("VanToVanFlag", "");
                    intent.putExtra("reasonId", "0");
                    intent.putExtra("spec", model.getSpec());
                    intent.putExtra("lih_id", model.getLih_id());

                    cContext.startActivity(intent);
                }
                else if(model.getSpec().equals("S")){
                    Intent intent = new Intent(cContext, LoadinSerialAHActivity.class);
                    intent.putExtra("ItemId", model.getLid_prd_ID());
                    intent.putExtra("ItemCode", model.getPrd_Code());
                    if(languageManager.getLang().equals("en"))
                        intent.putExtra("ItemName", model.getPrd_Name());
                    else
                        intent.putExtra("ItemName", model.getPrd_NameArabic());
                    intent.putExtra("ItemDesc", model.getPrd_Name());
                    intent.putExtra("Type", "SL");
                    intent.putExtra("Location", "");
                    intent.putExtra("Index", String.valueOf(model.getIndex()));
//                    intent.putExtra("dspId",model.getLih_id());
                    intent.putExtra("dspId",model.getLid_header_ID());
                    intent.putExtra("batchId",batchId);
                    intent.putExtra("weighingItem","");
                    intent.putExtra("status", model.getStatus());
                    intent.putExtra("lineNumber", "");
                    intent.putExtra("reqUom", model.getFinal_H_UOM());
                    intent.putExtra("reqLowerUom", model.getFinal_L_UOM());
                    intent.putExtra("reqLowerQty", model.getFinal_L_Qty());
                    intent.putExtra("reqQty", model.getFinal_H_Qty());
                    intent.putExtra("VanToVanFlag", "");
                    intent.putExtra("reasonId", "0");
                    intent.putExtra("spec", model.getSpec());
                    intent.putExtra("lih_id", model.getLih_id());

                    cContext.startActivity(intent);
                }
            }
        });
    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }
    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvItemCode, tvitemName,
                tvHOpnUom, tvLOpnUom, tvHOpnQty, tvLOpnQty,
                tvHFreshUom, tvLFreshUom, tvHFreshQty, tvLFreshQty,
                tvHFinalUom, tvLFinalUom, tvHFinalQty, tvLFinalQty,
                tvHAdjUom, tvLAdjUom, tvHAdjQty, tvLAdjQty,
                tvHLiUom, tvLLiUom, tvHLiQty, tvLLiQty,tvBatch;

        RelativeLayout rlItemParentLayout;
        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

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
            tvHFinalUom = itemView.findViewById(R.id.tv_cs_adj_good_stock_adapter);
            tvLFinalUom = itemView.findViewById(R.id.tv_pc_adj_good_stock_adapter);
            tvHFinalQty = itemView.findViewById(R.id.tv_cs_adj_price_good_stock_adapter);
            tvLFinalQty = itemView.findViewById(R.id.tv_pc_adj_price_gooda_stock_adapter);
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

        }
    }
    public void updateList(ArrayList<LoadInDetailsArrayList> list) {
        itemList = list;
        notifyDataSetChanged();
    }
}