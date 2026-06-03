package com.product.sfa.actionhistory.ahloadout.ahbadstock.ahbadstkdetails;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.ahloadout.ahgoodstock.ahgdstkdetails.AHLoadOutBatchActivity;
import com.product.sfa.actionhistory.ahloadout.ahgoodstock.ahgdstkdetails.AHLoadoutSerialActivity;
import com.product.sfa.actionhistory.ahloadout.ahgoodstock.ahgdstkdetails.AhGoodStockActivity;
import com.product.sfa.inventory.vanstock.badstock.VanBadStockArrayList;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;

public class AhBadStockAdapter extends RecyclerView.Adapter<AhBadStockAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<VanBadStockArrayList> itemList;
   LanguageManager languageManager;
   String headerid;

    public AhBadStockAdapter(Context cContext, ArrayList<VanBadStockArrayList> itemList,String headerid) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.headerid = headerid;
        languageManager=new LanguageManager(cContext);
    }

    public AhBadStockAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.bad_stock_ah_adapter_new, parent, false);
        return new AhBadStockAdapter.ViewHolderItem(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(@NonNull AhBadStockAdapter.ViewHolderItem holder, int position) {

        final VanBadStockArrayList model = itemList.get(position);


        holder.tvItemCode.setText(model.getItemCode());
        holder.tvItemName.setText(model.getItemName());

        holder.tvOffloadHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCsOffloadUom()));
        holder.tvAdjHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCsAdjUom()));
        holder.tvOffloadHQty.setText(model.getCsOffloadQty());
        holder.tvAdjHQty.setText(model.getCsAdjQty());

        if(model.getCsOffloadQty().equals("0")){
            holder.tvOffloadHUom.setText("-");
        }

        if(model.getCsAdjQty().equals("0")){
            holder.tvAdjHUom.setText("-");
        }

        holder.tvOffloadLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getPcOffloadUom()));
        holder.tvAdjLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getPcAdjUom()));

        holder.tvOffloadLQty.setText(model.getPcOffloadQty());
        holder.tvAdjLQty.setText(model.getPcAdjQty());

        if(model.getPcOffloadQty().equals("0")){
            holder.tvOffloadLUom.setText("-");
        }

        if(model.getPcAdjQty().equals("0")){
            holder.tvAdjLUom.setText("-");
        }

        holder.tvEndStockHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCase_uom()));
        holder.tvEndStockHQty.setText(model.getCase_qty());
        holder.tvEndStockLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getPiece_uom()));
        holder.tvEndStockLQty.setText(model.getPiece_qty());
        if (languageManager.getLang().equals("en")) {

            holder.tvVanStkTotal.setText(model.getQuantity() + " " + RouteItemsSelUOMTableAdapter.getMinUom(model.getItem_id()) + ")");
        }else{
            holder.tvVanStkTotal.setText(model.getQuantity() + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(model.getItem_id()) + ")");

        }
        if(model.getCase_qty().equals("0")){
            holder.tvVanStkHUom.setText("-");
        }

        if(model.getPiece_qty().equals("0")){
            holder.tvVanStkLUom.setText("-");
        }

        holder.tvVanStkTotal.setVisibility(View.INVISIBLE);
//        holder.tvBracket1.setVisibility(View.INVISIBLE);
//        holder.tvBracket2.setVisibility(View.INVISIBLE);
        if (languageManager.getLang().equals("en")) {
            holder.tvExcessQty.setText("(" + model.getExcessQty() + ")" + RouteItemsSelUOMTableAdapter.getMinUom(model.getItem_id()));
        }else {
            holder.tvExcessQty.setText("(" + model.getExcessQty() + ")" + RouteItemsSelUOMTableAdapter.getMinUomAR(model.getItem_id()));
        }
        if (Integer.parseInt(model.getCsAdjQty()) > 0 || Integer.parseInt(model.getPcAdjQty()) > 0) {
            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ead0d0"));
        }else if(Integer.parseInt(model.getExcessQty()) != 0){
            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#CCE2E8"));
        }else{
            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ffffff"));
        }
        if ("Y".equals(model.getSpec())) {
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvserial.setVisibility(View.GONE);
        }else if("S".equals(model.getSpec())) {
            holder.tvBatch.setVisibility(View.GONE);
            holder.tvserial.setVisibility(View.VISIBLE);

        }else
        {
            holder.tvBatch.setVisibility(View.GONE);
            holder.tvserial.setVisibility(View.GONE);
        }
        holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (RouteItemsTableAdapter.getSpec(model.getItem_id()).equals("Y")) {
                    Intent intent = new Intent(cContext, AHLoadOutBatchActivity.class);
                    intent.putExtra("itemId", model.getItem_id());
                    intent.putExtra("frompage", "BR");
                    intent.putExtra("headerid", headerid);
                    intent.putExtra("itemCode", model.getItemCode());
                    intent.putExtra("itemName", model.getItemName());
                    intent.putExtra("vanStkTotal", model.getQuantity());
                    intent.putExtra("vanStkHUom", model.getCase_uom());
                    intent.putExtra("vanStkHQty", model.getCase_qty());
                    intent.putExtra("vanStkLUom", model.getPiece_uom());
                    intent.putExtra("vanStkLQty", model.getPiece_qty());

                    intent.putExtra("endStkHUom", model.getCsEndStockUom());
                    intent.putExtra("endStkLUom", model.getPcEndStockUom());
                    intent.putExtra("endStkHQty", model.getCsEndStock());
                    intent.putExtra("endStkLQty", model.getPcEndStock());

                    intent.putExtra("offloadHUom", model.getCsOffloadUom());
                    intent.putExtra("offloadLUom", model.getPcOffloadUom());
                    intent.putExtra("offloadHQty", model.getCsOffloadQty());
                    intent.putExtra("offloadLQty", model.getPcOffloadQty());

                    intent.putExtra("adjHUom", model.getCsAdjUom());
                    intent.putExtra("adjLUom", model.getPcAdjUom());
                    intent.putExtra("adjHQty", model.getCsAdjQty());
                    intent.putExtra("adjLQty", model.getPcAdjQty());

                    intent.putExtra("excessQty", model.getExcessQty());
                    intent.putExtra("weighing", RouteItemsTableAdapter.getWeighingItem(model.getItem_id()));
//                    intent.putExtra("index", String.valueOf(index));
//                    intent.putExtra("pos", String.valueOf(pos));

                    intent.putExtra("transferID","");
                    intent.putExtra("transDate", "");
                    intent.putExtra("transStatus","");
                    intent.putExtra("routeName","");

                    ((AhBadStockActivity) cContext).startActivityForResult(intent, 1);
                    // cContext.startActivity(intent);
                } else if (RouteItemsTableAdapter.getSpec(model.getItem_id()).equals("S")) {
                    Intent intent = new Intent(cContext, AHLoadoutSerialActivity.class);
                    intent.putExtra("itemId", model.getItem_id());
                    intent.putExtra("itemCode", model.getItemCode());
                    intent.putExtra("itemName", model.getItemName());
                    intent.putExtra("vanStkTotal", model.getQuantity());
                    intent.putExtra("vanStkHUom", model.getCase_uom());
                    intent.putExtra("vanStkHQty", model.getCase_qty());
                    intent.putExtra("vanStkLUom", model.getPiece_uom());
                    intent.putExtra("vanStkLQty", model.getPiece_qty());

                    intent.putExtra("endStkHUom", model.getCsEndStockUom());
                    intent.putExtra("endStkLUom", model.getPcEndStockUom());
                    intent.putExtra("endStkHQty", model.getCsEndStock());
                    intent.putExtra("endStkLQty", model.getPcEndStock());

                    intent.putExtra("offloadHUom", model.getCsOffloadUom());
                    intent.putExtra("offloadLUom", model.getPcOffloadUom());
                    intent.putExtra("offloadHQty", model.getCsOffloadQty());
                    intent.putExtra("offloadLQty", model.getPcOffloadQty());

                    intent.putExtra("adjHUom", model.getCsAdjUom());
                    intent.putExtra("adjLUom", model.getPcAdjUom());
                    intent.putExtra("adjHQty", model.getCsAdjQty());
                    intent.putExtra("adjLQty", model.getPcAdjQty());

                    intent.putExtra("excessQty", model.getExcessQty());
//                    intent.putExtra("index", String.valueOf(index));
//                    intent.putExtra("pos", String.valueOf(pos));

                    intent.putExtra("transferID","");
                    intent.putExtra("transDate", "");
                    intent.putExtra("transStatus","");
                    intent.putExtra("routeName","");
                    intent.putExtra("frompage", "BR");
                    intent.putExtra("headerid", headerid);

                    ((AhBadStockActivity) cContext).startActivityForResult(intent, 1);
                    // cContext.startActivity(intent);
                }
            }
        });

    }
    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvItemName, tvItemCode, tvEndStockHUom, tvEndStockHQty, tvOffloadHUom, tvOffloadHQty, tvAdjHUom, tvAdjHQty,
                tvEndStockLUom, tvEndStockLQty, tvOffloadLUom, tvOffloadLQty, tvAdjLUom, tvAdjLQty, tvVanStkHUom, tvVanStkHQty,
                tvVanStkLUom, tvVanStkLQty, tvVanStkTotal,tvExcessQty,tvBatch,tvserial;
        RelativeLayout rlItemParentLayout;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvItemName = itemView.findViewById(R.id.tv_item_name_good_stock_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_good_stock_adapter);
            tvExcessQty = itemView.findViewById(R.id.tvExcessQty);
            tvEndStockHUom = itemView.findViewById(R.id.tv_cs_end_good_stk_adapter_load_out);
            tvEndStockHQty = itemView.findViewById(R.id.tv_cs_end_stk_good_stock_adapter);
            tvOffloadHUom = itemView.findViewById(R.id.tv_cs_offload_good_stock_adapter);
            tvOffloadHQty = itemView.findViewById(R.id.iv_cs_offload_price_good_stock_adapter);
            tvAdjHUom = itemView.findViewById(R.id.tv_cs_adj_good_stock_adapter);
            tvAdjHQty = itemView.findViewById(R.id.tv_cs_adj_price_good_stock_adapter);
            tvBatch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvserial = itemView.findViewById(R.id.tv_serial_loadin_details_adapter);

            tvEndStockLUom = itemView.findViewById(R.id.tv_pc_end_stk_good_stock_adapter);
            tvEndStockLQty = itemView.findViewById(R.id.tv_pc_end_stk_price_good_stock_adapter);
            tvOffloadLUom = itemView.findViewById(R.id.tv_pc_offload_good_stock_adapter);
            tvOffloadLQty = itemView.findViewById(R.id.tv_pc_offload_price_good_stock_adapter);
            tvAdjLUom = itemView.findViewById(R.id.tv_pc_adj_good_stock_adapter);
            tvAdjLQty = itemView.findViewById(R.id.tv_pc_adj_price_gooda_stock_adapter);


            tvVanStkHUom = itemView.findViewById(R.id.tv_sys_stk_good_adapter);
            tvVanStkHQty = itemView.findViewById(R.id.tv_sys_stk_val);
            tvVanStkLUom = itemView.findViewById(R.id.tv_pc_good_stk_adapter);
            tvVanStkLQty = itemView.findViewById(R.id.tv_pc_val_good_stk_adapter);
            tvVanStkTotal = itemView.findViewById(R.id.tv_tot_good_stk_adapter);
            rlItemParentLayout = itemView.findViewById(R.id.rl_item_list_good_stock_adapter);

        }
    }
    public void updateList(ArrayList<VanBadStockArrayList> list) {
        itemList = list;
        notifyDataSetChanged();
    }
}