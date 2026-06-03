package com.product.sfa.actionhistory.ahloadout.ahgoodstock.ahgdstkdetails;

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
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchActivity;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferActivity;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;

public class AhGoodStockAdapter extends RecyclerView.Adapter<AhGoodStockAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<VanGoodStockArrayList> itemList;
    LanguageManager languageManager;
    String headerid;

    public AhGoodStockAdapter(Context cContext, ArrayList<VanGoodStockArrayList> item_list,String headerid) {
        ItemsUOMTableAdapter.init(cContext);
        this.cContext = cContext;
        this.itemList = item_list;
        this.headerid = headerid;
        languageManager=new LanguageManager(cContext);


    }

    public AhGoodStockAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ahgood_stock_adapter, parent, false);
        return new AhGoodStockAdapter.ViewHolderItem(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(@NonNull AhGoodStockAdapter.ViewHolderItem holder, int position) {

        VanGoodStockArrayList model = itemList.get(position);
        holder.tvItemName.setText(model.getItemName());
        holder.tvItemCode.setText(model.getItemCode());
        holder.tvEndStockHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCsEndStockUom()));
        holder.tvOffloadHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCsOffloadUom()));
        holder.tvAdjHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCsAdjQtyUom()));
        holder.tvEndStockHQty.setText(model.getCsEndStock());
        holder.tvOffloadHQty.setText(model.getCsOffload());
        holder.tvAdjHQty.setText(model.getCsAdjQty());

        if(model.getCsAdjQty().equals("0")){
            holder.tvAdjHUom.setText("-");
        }

        if(model.getCsEndStock().equals("0")){
            holder.tvEndStockHUom.setText("-");
        }

        if(model.getCsOffload().equals("0")){
            holder.tvOffloadHUom.setText("-");
        }

        holder.tvEndStockLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getPcEndStockUom()));
        holder.tvOffloadLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getPcOffloadUom()));
        holder.tvAdjLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getPcAdjQtyUom()));
        holder.tvEndStockLQty.setText(model.getPcEndStock());
        holder.tvOffloadLQty.setText(model.getPcOffload());
        holder.tvAdjLQty.setText(model.getPcAdjQty());

        if(model.getPcAdjQty().equals("0")){
            holder.tvAdjLUom.setText("-");
        }

        if(model.getPcEndStock().equals("0")){
            holder.tvEndStockLUom.setText("-");
        }

        if(model.getPcOffload().equals("0")){
            holder.tvOffloadLUom.setText("-");
        }


        holder.tvVanStkHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCase_uom()));
        holder.tvVanStkHQty.setText(model.getCase_qty());
        holder.tvVanStkLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getPiece_uom()));
        holder.tvVanStkLQty.setText(model.getPiece_qty());
//        holder.tvVanStkTotal.setText(model.getQuantity() + " Pc");

        if(model.getCase_qty().equals("0")){
            holder.tvVanStkHUom.setText("-");
        }

        if(model.getPiece_qty().equals("0")){
            holder.tvVanStkLUom.setText("-");
        }

        holder.tvVanStkTotal.setVisibility(View.INVISIBLE);
        holder.tvBracket1.setVisibility(View.INVISIBLE);
        holder.tvBracket2.setVisibility(View.INVISIBLE);
        if (languageManager.getLang().equals("en")) {

            holder.tvExcessQty.setText("(" + model.getExcessQty() + ")" + RouteItemsSelUOMTableAdapter.getMinUom(model.getItem_id()));
        }else{
            holder.tvExcessQty.setText("(" + model.getExcessQty() + ")" + RouteItemsSelUOMTableAdapter.getMinUom(model.getItem_id()));

        }
        if (Double.parseDouble(model.getCsAdjQty()) > 0 || Double.parseDouble(model.getPcAdjQty()) > 0) {
            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ead0d0"));
        }else if(Double.parseDouble(model.getExcessQty()) != 0){
            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#CCE2E8"));
        }else{
            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ffffff"));
        }
        if ("Y".equals(model.getSpec())) {
            holder.tvbatch.setVisibility(View.VISIBLE);
            holder.tvserial.setVisibility(View.GONE);
        }else if("S".equals(model.getSpec())) {
            holder.tvbatch.setVisibility(View.GONE);
            holder.tvserial.setVisibility(View.VISIBLE);

        }else
        {
            holder.tvbatch.setVisibility(View.GONE);
            holder.tvserial.setVisibility(View.GONE);
        }
        holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getSpec().equals("Y")) {
                    Intent intent = new Intent(cContext, AHLoadOutBatchActivity.class);
                    intent.putExtra("itemId", model.getItem_id());
                    intent.putExtra("frompage", "GR");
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
                    intent.putExtra("offloadHQty", model.getCsOffload());
                    intent.putExtra("offloadLQty", model.getPcOffload());

                    intent.putExtra("adjHUom", model.getCsAdjQtyUom());
                    intent.putExtra("adjLUom", model.getPcAdjQtyUom());
                    intent.putExtra("adjHQty", model.getCsAdjQty());
                    intent.putExtra("adjLQty", model.getPcAdjQty());

                    intent.putExtra("excessQty", model.getExcessQty());
//                    intent.putExtra("index", String.valueOf(index));
//                    intent.putExtra("pos", String.valueOf(pos));

                    intent.putExtra("transferID","");
                    intent.putExtra("transDate", "");
                    intent.putExtra("transStatus","");
                    intent.putExtra("routeName","");
                    intent.putExtra("weighing", RouteItemsTableAdapter.getWeighingItem(model.getItem_id()));

                    ((AhGoodStockActivity) cContext).startActivityForResult(intent, 1);
                    // cContext.startActivity(intent);
                }
               else if (model.getSpec().equals("S")) {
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
                    intent.putExtra("offloadHQty", model.getCsOffload());
                    intent.putExtra("offloadLQty", model.getPcOffload());

                    intent.putExtra("adjHUom", model.getCsAdjQtyUom());
                    intent.putExtra("adjLUom", model.getPcAdjQtyUom());
                    intent.putExtra("adjHQty", model.getCsAdjQty());
                    intent.putExtra("adjLQty", model.getPcAdjQty());

                    intent.putExtra("excessQty", model.getExcessQty());
//                    intent.putExtra("index", String.valueOf(index));
//                    intent.putExtra("pos", String.valueOf(pos));

                    intent.putExtra("transferID","");
                    intent.putExtra("transDate", "");
                    intent.putExtra("transStatus","");
                    intent.putExtra("routeName","");
                    intent.putExtra("frompage", "GR");
                    intent.putExtra("headerid", headerid);

                    ((AhGoodStockActivity) cContext).startActivityForResult(intent, 1);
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
        TextView tvItemName,tvItemCode,tvEndStockHUom,tvEndStockHQty,tvOffloadHUom,tvOffloadHQty,tvAdjHUom,tvAdjHQty,
                tvEndStockLUom,tvEndStockLQty,tvOffloadLUom,tvOffloadLQty,tvAdjLUom,tvAdjLQty,tvVanStkHUom,tvVanStkHQty,tvExcessQty,
                tvVanStkLUom,tvVanStkLQty,tvVanStkTotal,tvBracket1,tvBracket2,tvbatch,tvserial;
        RelativeLayout rlItemParentLayout;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvItemName = itemView.findViewById(R.id.tv_item_name_good_stock_adapter);
            tvbatch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvserial = itemView.findViewById(R.id.tv_serial_loadin_details_adapter);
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


            tvVanStkHUom = itemView.findViewById(R.id.tv_sys_stk_good_adapter);
            tvVanStkHQty = itemView.findViewById(R.id.tv_sys_stk_val);
            tvVanStkLUom = itemView.findViewById(R.id.tv_pc_good_stk_adapter);
            tvVanStkLQty = itemView.findViewById(R.id.tv_pc_val_good_stk_adapter);
            tvVanStkTotal = itemView.findViewById(R.id.tv_tot_good_stk_adapter);
            rlItemParentLayout = itemView.findViewById(R.id.rl_item_list_good_stock_adapter);
            tvBracket1 = itemView.findViewById(R.id.tv_tot_open_good_stk_adapter);
            tvBracket2 = itemView.findViewById(R.id.tv_tot_close_good_stk_adapter);
            tvExcessQty = itemView.findViewById(R.id.tvExcessQty);

        }
    }
    public void updateList(ArrayList<VanGoodStockArrayList> list) {
        itemList = list;
        notifyDataSetChanged();
    }
}