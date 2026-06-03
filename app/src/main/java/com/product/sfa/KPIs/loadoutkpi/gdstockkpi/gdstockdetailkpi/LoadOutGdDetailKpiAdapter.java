package com.product.sfa.KPIs.loadoutkpi.gdstockkpi.gdstockdetailkpi;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.loadoutkpi.gdstockkpi.batch.LoadoutVanStockBatchDetailActivity;
import com.product.sfa.KPIs.loadoutkpi.gdstockkpi.serial.LoadoutVanStockSerialDetailActivity;
import com.product.sfa.R;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadOutGdDetailKpiAdapter extends RecyclerView.Adapter<LoadOutGdDetailKpiAdapter.ViewHolderItem>{
    private Context cContext;
    private ArrayList<VanGoodStockArrayList> itemList;
    String page;
    LanguageManager languageManager;

    public LoadOutGdDetailKpiAdapter(Context cContext, ArrayList<VanGoodStockArrayList> item_list,String page) {
        ItemsUOMTableAdapter.init(cContext);
        this.cContext = cContext;
        this.itemList = item_list;
        this.page = page;
        languageManager = new LanguageManager(cContext);
    }

    public LoadOutGdDetailKpiAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_out_detail_kpi_adpter, parent, false);
        return new LoadOutGdDetailKpiAdapter.ViewHolderItem(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(LoadOutGdDetailKpiAdapter.@NonNull ViewHolderItem holder, int position) {

        VanGoodStockArrayList model = itemList.get(position);
        if (languageManager.getLang().equals("en")){
        holder.tvItemName.setText(model.getItemName());}
        else{
            holder.tvItemName.setText(model.getArabicItemName());
        }
        holder.tvItemCode.setText(model.getItemCode());
        holder.tvOffloadHUom.setText(model.getCsOffloadUom());
        holder.tvAdjHUom.setText(model.getCsAdjQtyUom());
        holder.tvOffloadHQty.setText(model.getCsOffload());
        holder.tvAdjHQty.setText(model.getCsAdjQty());

        if(model.getCsAdjQty().equals("0")){
            holder.tvAdjHUom.setText("-");
        }

        if(model.getCsOffload().equals("0")){
            holder.tvOffloadHUom.setText("-");
        }

        holder.tvOffloadLUom.setText(model.getPcOffloadUom());
        holder.tvAdjLUom.setText(model.getPcAdjQtyUom());
        holder.tvOffloadLQty.setText(model.getPcOffload());
        holder.tvAdjLQty.setText(model.getPcAdjQty());

        if(model.getPcAdjQty().equals("0")){
            holder.tvAdjLUom.setText("-");
        }

        if(model.getPcOffload().equals("0")){
            holder.tvOffloadLUom.setText("-");
        }

        if(page.equals("loadOutGd")||page.equals("loadOutBd")){
            holder.tvEndStockHUom.setText(model.getCsEndStockUom());
            holder.tvEndStockHQty.setText(model.getCsEndStock());
            holder.tvEndStockLUom.setText(model.getPcEndStockUom());
            holder.tvEndStockLQty.setText(model.getPcEndStock());
            if(model.getCsEndStock().equals("0")){
                holder.tvEndStockHUom.setText("-");
            }
            if(model.getPcEndStock().equals("0")){
                holder.tvEndStockLUom.setText("-");
            }
        }
//        else if(page.equals("loadOutBd")){
//            holder.tvEndStockHUom.setVisibility(View.INVISIBLE);
//            holder.tvEndStockHQty.setVisibility(View.INVISIBLE);
//            holder.tvEndStockLUom.setVisibility(View.INVISIBLE);
//            holder.tvEndStockLQty.setVisibility(View.INVISIBLE);
//        }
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
        holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getSpec().equals("Y")) {
                    Intent intent = new Intent(cContext, LoadoutVanStockBatchDetailActivity.class);
                    intent.putExtra("ItemId", model.getItem_id());
                    intent.putExtra("ItemCode", model.getItemCode());
                    if (languageManager.getLang().equals("en")){
                        intent.putExtra("ItemName", model.getItemName());}
                    else{
                        intent.putExtra("ItemName", model.getArabicItemName());
                    }
                    intent.putExtra("LodId", model.getLod_ID());
                    intent.putExtra("page",page);
                    intent.putExtra("EndStckHuomId",model.getCsEndStockUomId());
                    intent.putExtra("EndStckHuom",model.getCsEndStockUom());
                    intent.putExtra("EndStckQty",model.getCsEndStock());
                    intent.putExtra("EndStckLuomId",model.getPcEndStockUomId());
                    intent.putExtra("EndStckLuom",model.getPcEndStockUom());
                    intent.putExtra("EndStckLqty",model.getPcEndStock());


                    cContext.startActivity(intent);
                }
                else  if (model.getSpec().equals("S")) {
                    Intent intent = new Intent(cContext, LoadoutVanStockSerialDetailActivity.class);
                    intent.putExtra("ItemId", model.getItem_id());
                    intent.putExtra("ItemCode", model.getItemCode());
                    if (languageManager.getLang().equals("en")){
                        intent.putExtra("ItemName", model.getItemName());}
                    else{
                        intent.putExtra("ItemName", model.getArabicItemName());
                    }
                    intent.putExtra("LodId", model.getLod_ID());
                    intent.putExtra("page",page);
                    intent.putExtra("EndStckHuomId",model.getCsEndStockUomId());
                    intent.putExtra("EndStckHuom",model.getCsEndStockUom());
                    intent.putExtra("EndStckQty",model.getCsEndStock());
                    intent.putExtra("EndStckLuomId",model.getPcEndStockUomId());
                    intent.putExtra("EndStckLuom",model.getPcEndStockUom());
                    intent.putExtra("EndStckLqty",model.getPcEndStock());


                    cContext.startActivity(intent);
                }
            }
        });


    }
    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvItemName,tvItemCode,tvEndStockHUom,tvEndStockHQty,tvOffloadHUom,tvOffloadHQty,tvAdjHUom,tvAdjHQty,
                tvEndStockLUom,tvEndStockLQty,tvOffloadLUom,tvOffloadLQty,tvAdjLUom,tvAdjLQty,tvBatch;
        RelativeLayout rlItemParentLayout;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvItemName = itemView.findViewById(R.id.tv_item_name_good_stock_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_good_stock_adapter);
            tvEndStockHUom = itemView.findViewById(R.id.tv_cs_end_good_stk_adapter_load_out);
            tvEndStockHQty = itemView.findViewById(R.id.tv_cs_end_stk_good_stock_adapter);
            tvOffloadHUom = itemView.findViewById(R.id.tv_cs_offload_good_stock_adapter);
            tvOffloadHQty = itemView.findViewById(R.id.iv_cs_offload_price_good_stock_adapter);
            tvAdjHUom = itemView.findViewById(R.id.tv_cs_adj_good_stock_adapter);
            tvAdjHQty = itemView.findViewById(R.id.tv_cs_adj_price_good_stock_adapter);

            tvEndStockLUom = itemView.findViewById(R.id.tv_pc_end_stk_good_stock_adapter);
            tvEndStockLQty = itemView.findViewById(R.id.tv_pc_end_stk_price_good_stock_adapter);
            tvOffloadLUom = itemView.findViewById(R.id.tv_pc_offload_good_stock_adapter);
            tvOffloadLQty = itemView.findViewById(R.id.tv_pc_offload_price_good_stock_adapter);
            tvAdjLUom = itemView.findViewById(R.id.tv_pc_adj_good_stock_adapter);
            tvAdjLQty = itemView.findViewById(R.id.tv_pc_adj_price_gooda_stock_adapter);
            tvBatch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);


            rlItemParentLayout = itemView.findViewById(R.id.rl_item_list_good_stock_adapter);

        }
    }
    public void updateList(ArrayList<VanGoodStockArrayList> list) {
        itemList = list;
        notifyDataSetChanged();
    }
}
