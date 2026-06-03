package com.product.sfa.inventory.vanstock.badstock;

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
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockListener;
import com.product.sfa.inventory.vanstock.serial.VanStockSerialActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.fontsettings.FontSharedPref;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class VanBadStockAdapter extends RecyclerView.Adapter<VanBadStockAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<VanBadStockArrayList> itemList;
    VanGoodStockListener listener;
    public VanBadStockAdapter(Context cContext, ArrayList<VanBadStockArrayList> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.listener = (VanGoodStockListener) cContext;
    }

    public VanBadStockAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.van_bad_stock_adapter, parent, false);
        return new VanBadStockAdapter.ViewHolderItem(view, cContext);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(VanBadStockAdapter.@NonNull ViewHolderItem holder, int position) {
        try{

        final VanBadStockArrayList model = itemList.get(position);
        holder.tvItemNameBadVanStk.setText(model.getItemName());
        holder.tvItemCodeBadVanStk.setText(model.getItemCode());
        holder.tvUomHBadVanStk.setText(model.getHuomname());
        holder.tvUomLBadVanStk.setText(model.getLuomname());
//        holder.tvUomHQtyBadVanStk.setText(model.getHuomQty());
//        holder.tvUomLQTyBadVanStk.setText(model.getLuomQty());
        if(model.getWeighingItem().equals("Y")){
            holder.tvUomHQtyBadVanStk.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getHuomQty())));
            holder.tvUomLQTyBadVanStk.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getLuomQty())));
        }
        else {
            holder.tvUomHQtyBadVanStk.setText(model.getHuomQty());
            holder.tvUomLQTyBadVanStk.setText(model.getLuomQty());
        }

//        holder.tvUomTotalBadVanStk.setText(model.getTotalpcs());
        holder.tvUomTotalBadVanStk.setText(model.getTotalpcs().replace("(", "").replace(")", ""));

        if(model.getHuomQty().equals("0")){
            holder.tvUomHBadVanStk.setText("-");
        }
        if(model.getLuomQty().equals("0")){
            holder.tvUomLBadVanStk.setText("-");
        }

//        if(model.getEnableorderhold().equals("Y")) {
//            holder.tvitemOrderHoldStatus.setText("Order Hold");
//        }
//        else
//        {
//            holder.tvitemOrderHoldStatus.setText("");
//        }
//        if(model.getEnablesaleshold().equals("Y")) {
//            holder.tvitemSalesHoldStatus.setText("Sales Hold");
//        }
//        else
//        {
//            holder.tvitemSalesHoldStatus.setText("");
//        }
//        if(model.getEnablereturnhold().equals("Y")) {
//            holder.tvitemReturnHoldStatus.setText("Return Hold");
//        }
//        else
//        {
//            holder.tvitemReturnHoldStatus.setText("");
//        }
//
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
                    Intent intent = new Intent(cContext, VanBadStockBatchActivity.class);
                    intent.putExtra("ItemId", model.getItem_id());
                    intent.putExtra("ItemCode", model.getItemCode());
                    intent.putExtra("ItemName", model.getItemName());

                    intent.putExtra("ExpVanStkUomH", model.getHuomname());
                    intent.putExtra("ExpVanStkUomL", model.getLuomname());
                    intent.putExtra("ExpVanStkHQty", model.getHuomQty());
                    intent.putExtra("ExpVanStkLQty", model.getLuomQty());
                    intent.putExtra("HUOMId", model.getHuomid());
                    intent.putExtra("LUOMId", model.getLuomid());
                    intent.putExtra("weighingItem", model.getWeighingItem());
                    intent.putExtra("totalPieces", model.getTotalpcs());
//                    intent.putExtra("huomid", model.getHuomid());
//                    intent.putExtra("luomid", model.getLuomid());

                    ((VanStockActivity) cContext).startActivityForResult(intent, 1);

                }
                else  if (model.getSpec().equals("S")) {
                    Intent intent = new Intent(cContext, VanBadStockSerialActivity.class);
                    intent.putExtra("ItemId", model.getItem_id());
                    intent.putExtra("ItemCode", model.getItemCode());
                    intent.putExtra("ItemName", model.getItemName());

                    intent.putExtra("ExpVanStkUomH", model.getHuomname());
                    intent.putExtra("ExpVanStkUomL", model.getLuomname());
                    intent.putExtra("ExpVanStkHQty", model.getHuomQty());
                    intent.putExtra("ExpVanStkLQty", model.getLuomQty());
                    intent.putExtra("HUOMId", model.getHuomid());
                    intent.putExtra("LUOMId", model.getLuomid());
                    intent.putExtra("totalPieces", model.getTotalpcs());

//                    intent.putExtra("huomid", model.getHuomid());
//                    intent.putExtra("luomid", model.getLuomid());

                    ((VanStockActivity) cContext).startActivityForResult(intent, 1);

                }
                else {
                    listener.PopupBadStk(model);
                }
            }
        });
        holder.rldetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.PopupBadStk(model);


            } });
        } catch (Exception ex) {
            ex.printStackTrace();
             }
    }
    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvItemNameBadVanStk,tvUpcNo, tvItemCodeBadVanStk, tvUomHBadVanStk, tvUomLBadVanStk,tvBatch, tvUomHQtyBadVanStk, tvUomLQTyBadVanStk, tvUomTotalBadVanStk;
        TextView tvSerial;
        TextView tvCsOffload,tvPcOffload,tvCsAdjQty,tvPcAdjQty;
        TextView tvCsBalance,tvPcBalance;//,tvitemOrderHoldStatus,tvitemSalesHoldStatus,tvitemReturnHoldStatus;
        RelativeLayout rlItemParentLayout,rldetails;


        public ViewHolderItem(@NonNull View itemView, Context context) {
            super(itemView);
            tvItemNameBadVanStk = itemView.findViewById(R.id.tv_item_name_van_bad_stk_adapter);
            tvItemCodeBadVanStk = itemView.findViewById(R.id.tv_item_code_van_bad_stk_adapter);
            tvUomHBadVanStk = itemView.findViewById(R.id.tv_higher_uom_Van_bad_stk_adapter);
            tvUomLBadVanStk = itemView.findViewById(R.id.tv_lower_uom_van_bad_stk_adapter);
            tvBatch=itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvSerial=itemView.findViewById(R.id.tv_serial_loadin_details_adapter);

            tvUomHQtyBadVanStk = itemView.findViewById(R.id.tv_higher_uom_qty_van_stk_bad_stk_adapter);
            tvUomLQTyBadVanStk = itemView.findViewById(R.id.tv_lower_uom_qty_van_bad_stk_adapter);
            tvUomTotalBadVanStk = itemView.findViewById(R.id.tv_uom_total_van_bad_stk_adapter);
//            rlItemParentLayout=itemView.findViewById(R.id.rl_parent_van_bad_stk_adapter);
            rlItemParentLayout=itemView.findViewById(R.id.rl_uom_parent_van_bad_stk_adapter);
            rldetails=itemView.findViewById(R.id.rl_itm_name_van_bad_stk_adapter);
            // tvitemOrderHoldStatus=itemView.findViewById(R.id.tv_item_Order_Hold_Status);
            // tvitemSalesHoldStatus=itemView.findViewById(R.id.tv_item_Sales_Hold_Status);
            // tvitemReturnHoldStatus=itemView.findViewById(R.id.tv_item_Return_Hold_Status);

            tvItemCodeBadVanStk.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvItemNameBadVanStk.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            tvUomHQtyBadVanStk.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvUomLQTyBadVanStk.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));

        }
    }
    public void updateList(ArrayList<VanBadStockArrayList> list) {
        itemList = list;
        notifyDataSetChanged();
    }
}