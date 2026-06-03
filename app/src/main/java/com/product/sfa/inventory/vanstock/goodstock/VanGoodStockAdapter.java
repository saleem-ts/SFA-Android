package com.product.sfa.inventory.vanstock.goodstock;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.vanstock.VanStockActivity;
import com.product.sfa.inventory.vanstock.batch.VanStockBatchActivity;
import com.product.sfa.inventory.vanstock.serial.VanStockSerialActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class VanGoodStockAdapter extends RecyclerView.Adapter<VanGoodStockAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<VanGoodStockArrayList> itemList;
    LanguageManager languageManager;
    VanGoodStockListener listener;

    public VanGoodStockAdapter(Context cContext, ArrayList<VanGoodStockArrayList> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
        languageManager = new LanguageManager(cContext);
        this.listener = (VanGoodStockListener) cContext;

    }

    public VanGoodStockAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.van_good_stock_adapter, parent, false);
        return new VanGoodStockAdapter.ViewHolderItem(view, cContext);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(VanGoodStockAdapter.@NonNull ViewHolderItem holder, int position) {
  try{
        final VanGoodStockArrayList model = itemList.get(position);

        holder.tvitemNameGdVanStk.setText(model.getItemName());
        holder.tvItemCodeGdVanStk.setText(model.getItemCode());
        holder.tvUomHGdVanStk.setText(model.getHuomname());
        holder.tvUomLGdVanStk.setText(model.getLuomname());
        if(model.getWeighingItem().equals("Y")){
            holder.tvUomHQtyGdVanStk.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getHuomQty())));
            holder.tvUomLQTyGdVanStk.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getLuomQty())));
        }
        else {
            holder.tvUomHQtyGdVanStk.setText(model.getHuomQty());
            holder.tvUomLQTyGdVanStk.setText(model.getLuomQty());
        }



//        holder.tvUomTotalGdVanStk.setText(model.getTotalpcs());
        holder.tvUomTotalGdVanStk.setText(model.getTotalpcs().replace("(", "").replace(")", ""));
//        if(model.getEnableorderhold().equals("Y")) {
//            holder.tvitemOrderHoldStatus.setText("Order Hold");
//        }
//        else
//        {
//            holder.tvitemOrderHoldStatus.setText("");
//        }
        if(model.getEnablesaleshold().equals("Y")) {
            holder.tvitemSalesHoldStatus.setText(cContext.getResources().getString(R.string.Sales_Hold));
        }
        else
        {
            holder.tvitemSalesHoldStatus.setText("");
        }
//        if(model.getEnablereturnhold().equals("Y")) {
//            holder.tvitemReturnHoldStatus.setText("Return Hold");
//        }
//        else
//        {
//            holder.tvitemReturnHoldStatus.setText("");
//        }

        if(model.getHuomQty().equals("0")){
            holder.tvUomHGdVanStk.setText("-");
        }
        if(model.getLuomQty().equals("0")){
            holder.tvUomLGdVanStk.setText("-");
        }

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
        }
        else {
            holder.tvBatch.setVisibility(View.GONE);
        }
        holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getSpec().equals("Y")) {
                    Intent intent = new Intent(cContext, VanStockBatchActivity.class);
                    intent.putExtra("ItemId", model.getItem_id());
                    intent.putExtra("ItemCode", model.getItemCode());
                    intent.putExtra("ItemName", model.getItemName());
                    intent.putExtra("ExpVanStkUomH", model.getHuomname());
                    intent.putExtra("ExpVanStkUomL", model.getLuomname());
                    intent.putExtra("ExpVanStkHQty", model.getHuomQty());
                    intent.putExtra("ExpVanStkLQty", model.getLuomQty());
                    intent.putExtra("HUOMid", model.getHuomid());
                    intent.putExtra("LUOMid", model.getLuomid());
                    intent.putExtra("weighingItem", model.getWeighingItem());
                    intent.putExtra("totalPieces", model.getTotalpcs());
                    ((VanStockActivity) cContext).startActivityForResult(intent, 1);

                }
                else  if(model.getSpec().equals("S")) {
                    Intent intent = new Intent(cContext, VanStockSerialActivity.class);
                    intent.putExtra("ItemId", model.getItem_id());
                    intent.putExtra("ItemCode", model.getItemCode());
                    intent.putExtra("ItemName", model.getItemName());

                    intent.putExtra("ExpVanStkUomH", model.getHuomname());
                    intent.putExtra("ExpVanStkUomL", model.getLuomname());
                    intent.putExtra("ExpVanStkHQty", model.getHuomQty());
                    intent.putExtra("ExpVanStkLQty", model.getLuomQty());
                    intent.putExtra("HUOMid", model.getHuomid());
                    intent.putExtra("LUOMid", model.getLuomid());
                    intent.putExtra("totalPieces", model.getTotalpcs());

//                    intent.putExtra("huomid", model.getHuomid());
//                    intent.putExtra("luomid", model.getLuomid());

                    ((VanStockActivity) cContext).startActivityForResult(intent, 1);

                }
                else {
                    listener.Popup(model);
                }
            }
        });
        holder.rldetail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.Popup(model);
            }
        });



//        holder.tvUpcNo.setText(model.getUpc());
//        holder.tvCsLiQty.setText(model.getCsLiQty());
//        holder.tvPcLiQty.setText(model.getPcLiQty());
//        holder.tvCsGrQty.setText(model.getCsGrQty());
//        holder.tvPcGrQty.setText(model.getPcGrQty());
//        holder.tvCsSaleQty.setText(model.getCsSaleQty());
//        holder.tvPcSaleQty.setText(model.getPcSaleQty());
//        holder.tvCsOffload.setText(model.getCsOffload());
//        holder.tvPcOffload.setText(model.getPcOffload());
//        holder.tvCsAdjQty.setText(model.getCsAdjQty());
//        holder.tvPcAdjQty.setText(model.getPcAdjQty());
//        holder.tvCsBalance.setText(model.getCsBalance());
//        holder.tvPcBalance.setText(model.getPcBalance());
//        holder.tvCsEndStk.setText(model.getCsEndStock());
//        holder.tvPcEndStk.setText(model.getPcEndStock());
  } catch (Exception ex) {
      ex.printStackTrace();

  }
    }
    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvitemNameGdVanStk,tvUpcNo, tvItemCodeGdVanStk, tvUomHGdVanStk, tvUomLGdVanStk, tvUomHQtyGdVanStk, tvUomLQTyGdVanStk, tvUomTotalGdVanStk;
        TextView tvCsLiQty,tvPcLiQty,tvCsGrQty,tvPcGrQty,tvCsEndStk,tvPcEndStk,tvBatch,tvSerial;
        TextView tvCsSaleQty,tvPcSaleQty,tvCsOffload,tvPcOffload,tvCsAdjQty,tvPcAdjQty;
        TextView tvCsBalance,tvPcBalance,tvitemOrderHoldStatus,tvitemSalesHoldStatus,tvitemReturnHoldStatus;
        RelativeLayout rlItemParentLayout,rldetail;


        public ViewHolderItem(@NonNull View itemView, Context context) {
            super(itemView);

            tvitemNameGdVanStk = itemView.findViewById(R.id.tv_item_name_van_good_stk_adapter);
            tvItemCodeGdVanStk = itemView.findViewById(R.id.tv_item_code_van_good_stk_adapter);
            tvUomHGdVanStk = itemView.findViewById(R.id.tv_higher_uom_Van_good_stk_adapter);
            tvUomLGdVanStk = itemView.findViewById(R.id.tv_lower_uom_van_good_stk_adapter);
            tvUomHQtyGdVanStk = itemView.findViewById(R.id.tv_higher_uom_qty_van_stk_good_stk_adapter);
            tvUomLQTyGdVanStk = itemView.findViewById(R.id.tv_lower_uom_qty_van_good_stk_adapter);
            tvUomTotalGdVanStk = itemView.findViewById(R.id.tv_uom_total_van_good_stk_adapter);
//            rlItemParentLayout=itemView.findViewById(R.id.rl_parent_van_good_stk_adapter);
            //tvitemOrderHoldStatus=itemView.findViewById(R.id.tv_item_Order_Hold_Status);
            tvitemSalesHoldStatus=itemView.findViewById(R.id.tv_item_Sales_Hold_Status);
            tvBatch=itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvSerial=itemView.findViewById(R.id.tv_serial_loadin_details_adapter);
            rlItemParentLayout=itemView.findViewById(R.id.rl_itm_name_van_good_stk_adapter_new);
            rldetail=itemView.findViewById(R.id.rl_itm_name_van_good_stk_adapter);
            //tvitemReturnHoldStatus=itemView.findViewById(R.id.tv_item_Return_Hold_Status);
//            tvUpcNo = itemView.findViewById(R.id.tv_upc_no_van_good_stock_adapter);
//            tvCsEndStk = itemView.findViewById(R.id.tv_cs_endstk_van_good_stock_adapter);
//            tvPcEndStk = itemView.findViewById(R.id.tv_pc_endstk_van_good_stock_adapter);
//            tvCsLiQty = itemView.findViewById(R.id.tv_cs_li_qty_van_good_stock_adapter);
//            tvPcLiQty = itemView.findViewById(R.id.tv_pc_li_qty_van_good_stock_adapter);
//            tvCsGrQty = itemView.findViewById(R.id.tv_cs_gr_qty_van_good_stock_adapter);
//            tvPcGrQty = itemView.findViewById(R.id.tv_pc_gr_qty_van_good_stock_adapter);
//            tvCsSaleQty = itemView.findViewById(R.id.tv_cs_sale_qty_van_good_stock_adapter);
//            tvPcSaleQty = itemView.findViewById(R.id.tv_pc_sale_qty_van_good_stock_adapter);
//            tvCsOffload = itemView.findViewById(R.id.tv_cs_offload_van_good_stock_adapter);
//            tvPcOffload = itemView.findViewById(R.id.tv_pc_offload_van_good_stock_adapter);
//            tvCsAdjQty = itemView.findViewById(R.id.tv_cs_adj_qty_van_good_stock_adapter);
//            tvPcAdjQty = itemView.findViewById(R.id.tv_pc_adj_qty_van_good_stock_adapter);
//            tvCsBalance = itemView.findViewById(R.id.tv_cs_bal_van_good_stock_adapter);
//            tvPcBalance = itemView.findViewById(R.id.tv_pc_bal_van_good_stock_adapter);
//            rlItemParentLayout = itemView.findViewById(R.id.rl_van_good_stock_adapter);
//
            // Font
            tvItemCodeGdVanStk.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvitemNameGdVanStk.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            tvUomHQtyGdVanStk.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvUomLQTyGdVanStk.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));

        }
    }
    public void updateList(ArrayList<VanGoodStockArrayList> list) {
        itemList = list;
        notifyDataSetChanged();
    }
}