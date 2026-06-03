package com.product.sfa.KPIs;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.utils.multilanguage.LanguageManager;

import java.util.ArrayList;

public class RouteDeliverysDetailsAdapter extends RecyclerView.Adapter<RouteDeliverysDetailsAdapter.MyViewHolder> {

    private ArrayList<SalesDetailDataModel> itemListArrayLists;
    private Context context;
    LanguageManager languageManager;


    public RouteDeliverysDetailsAdapter(Context context, ArrayList<SalesDetailDataModel> itemListArrayLists) {
        this.itemListArrayLists = itemListArrayLists;
        this.context = context;
        languageManager= new LanguageManager(context);

    }

    @NonNull
    @Override
    public RouteDeliverysDetailsAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_route_deliverys, parent, false);
        return new RouteDeliverysDetailsAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RouteDeliverysDetailsAdapter.MyViewHolder holder, int position) {
        final SalesDetailDataModel model = itemListArrayLists.get(position);
        holder.tvItemName.setText(model.getItm_name());
        holder.tvItemCode.setText(model.getItm_code());
        holder.tvOrdHUomQty.setText(model.getCaseQty());
        holder.tvOrdLUomQty.setText(model.getPieceQty());
        holder.tvType.setText(model.getTrans_type());

        holder.sold_h_qty.setText(model.getSoldHuomqty());
        holder.sold_l_qty.setText(model.getSoldLuomqty());
        if(model.getSoldHuomname().equals("0")) {
            holder.sold_h_uom.setText("-");
        }
        else {
            holder.sold_h_uom.setText(model.getSoldHuomname());
        }
        if(model.getSoldLuomname().equals("0")) {
            holder.sold_l_uom.setText("-");
        }
        else
        {
            holder.sold_l_uom.setText(model.getSoldLuomname());
        }





        holder.sale_h_qty.setText(model.getSaleHuomqty());
        holder.sale_l_qty.setText(model.getSaleLuomqty());
        if(model.getSaleHuomname().equals("0")) {
            holder.sale_h_uom.setText("-");
        }
        else {
            holder.sale_h_uom.setText(model.getSaleHuomname());
        }
        if(model.getSaleLuomname().equals("0")) {
            holder.sale_l_uom.setText("-");
        }
        else
        {
            holder.sale_l_uom.setText(model.getSaleLuomname());
        }


        if(model.getHuomname().equals("0")) {
            holder.tvOrdHUom.setText("-");
        }
        else
        {
            holder.tvOrdHUom.setText(model.getHuomname());
        }
        if(model.getLuomname().equals("0")) {
            holder.tvOrdLUom.setText("-");
        }
        else {
            holder.tvOrdLUom.setText(model.getLuomname());
        }
        if(model.getOrddelstatus().equals("OP") || model.getOrddelstatus().equals("ND"))
        {
//            holder.tvDelHUomQty.setText("");
//            holder.tvDelLUomQty.setText("");
//            holder.tvDelHUom.setText("");
//            holder.tvDelLUom.setText("");
            holder.tvDelHUomQty.setVisibility(View.GONE);
            holder.tvDelLUomQty.setVisibility(View.GONE);
            holder.tvDelHUom.setVisibility(View.GONE);
            holder.tvDelLUom.setVisibility(View.GONE);
        }
        else
        {
            holder.tvDelHUomQty.setVisibility(View.VISIBLE);
            holder.tvDelLUomQty.setVisibility(View.VISIBLE);
            holder.tvDelHUom.setVisibility(View.VISIBLE);
            holder.tvDelLUom.setVisibility(View.VISIBLE);
            holder.tvDelHUomQty.setText(model.getDelcaseQty());
            holder.tvDelLUomQty.setText(model.getDelpieceQty());
            if(model.getDelHuomname().equals("0")) {
                holder.tvDelHUom.setText("-");
            }
            else {
                holder.tvDelHUom.setText(model.getDelHuomname());
            }
            if(model.getDelLuomname().equals("0")) {
                holder.tvDelLUom.setText("-");
            }
            else {
                holder.tvDelLUom.setText(model.getDelLuomname());
            }
        }
        //holder.tvTransType.setText(model.getTrans_type());

    }
    @Override
    public int getItemCount() {
        return itemListArrayLists.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvItemName,tvItemCode, tvUpc, tvVat, tvAedamount, tvOrdHUom, tvOrdLUom,
                tvOrdHUomQty,tvOrdLUomQty, tvDelHUom,tvDelLUom, tvDelHUomQty,tvDelLUomQty,tvTransType,tvType;
        TextView sold_h_uom,sold_h_qty,sold_l_uom,sold_l_qty,sale_h_uom,sale_h_qty,sale_l_uom,sale_l_qty;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tv_item_name_route_delivery_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_route_delivery_adapter);
            tvOrdHUom = itemView.findViewById(R.id.tv_cs_route_deliverys_adapter);
            tvOrdLUom = itemView.findViewById(R.id.tv_pc_route_deliverys_adapter);
            tvOrdHUomQty = itemView.findViewById(R.id.tv_cs_qty_route_deliverys_adapter);
            tvOrdLUomQty = itemView.findViewById(R.id.tv_pc_Li_price_route_deliverys_adapter);
            tvDelHUom = itemView.findViewById(R.id.tv_cs_L_route_deliverys_adapter);
            tvDelLUom = itemView.findViewById(R.id.tv_pc_Li_route_deliverys_adapter);
            tvDelHUomQty = itemView.findViewById(R.id.tv_cs_Li_price_route_deliverys_adapter);
            tvDelLUomQty = itemView.findViewById(R.id.tv_pc_bal_price_route_deliverys_adapter);
            sold_h_uom = itemView.findViewById(R.id.tv_sold_h_uom_route_deliverys_adapter);
            sold_h_qty = itemView.findViewById(R.id.tv_sold_h_qty_route_deliverys_adapter);
            sold_l_uom = itemView.findViewById(R.id.tv_sold_L_uom_route_deliverys_adapter);
            sold_l_qty = itemView.findViewById(R.id.tv_sold_L_qty_route_deliverys_adapter);
            sale_h_uom = itemView.findViewById(R.id.tv_sale_h_uom_route_deliverys_adapter);
            sale_h_qty = itemView.findViewById(R.id.tv_sale_h_qty_route_deliverys_adapter);
            sale_l_uom = itemView.findViewById(R.id.tv_sale_L_uom_route_deliverys_adapter);
            sale_l_qty = itemView.findViewById(R.id.tv_sale_L_qty_route_deliverys_adapter);
            tvType = itemView.findViewById(R.id.tv_type);
            //tvTransType = itemView.findViewById(R.id.tv_pc_bal_price_route_deliverys_adapter);

        }
    }


    public void updateList(ArrayList<SalesDetailDataModel> list) {
        itemListArrayLists = list;
        notifyDataSetChanged();

    }


}
