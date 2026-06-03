package com.product.sfa.lmd.customer.customeroperation.delivery.summary;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.DeliveryDetailArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class DeliverySummaryAdapter extends  RecyclerView.Adapter<DeliverySummaryAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<DeliveryDetailArrayList> itemList;

    public DeliverySummaryAdapter(Context cContext, ArrayList<DeliveryDetailArrayList> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
    }

    @Override
    public DeliverySummaryAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_delivery_summary, parent, false);
        return new DeliverySummaryAdapter.ViewHolderCustomer(view);
    }
    @Override
    public void onBindViewHolder(@NonNull DeliverySummaryAdapter.ViewHolderCustomer holder, int position) {
        try{

        final DeliveryDetailArrayList model = itemList.get(position);
        holder.tvItemCode.setText(model.getItemCode());
        holder.tvItemName.setText(model.getItemName());
        holder.tvTotalAmt.setText(model.getAmount());
        holder.tvType.setText(model.getType());
        holder.tvHuom.setText(model.getHuom());
        holder.tvLuom.setText(model.getLuom());
        holder.tvHprice.setText(model.getHprice());
        holder.tvLprice.setText(model.getLprice());
        holder.tvHqty.setText(model.getHqty());


        holder.tvLqty.setText(model.getLqty());

        if(model.getSpec().equals("Batch")) {
            holder.tvSpec.setVisibility(View.VISIBLE);
            holder.tvSpec.setText(R.string.batch);
            holder.tvSpec.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
        }
        else if(model.getSpec().equals("Serial")) {
            holder.tvSpec.setVisibility(View.VISIBLE);
            holder.tvSpec.setText(R.string.Serial);
            holder.tvSpec.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
        }
        else {
            holder.tvSpec.setVisibility(View.GONE);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
             }
    }
    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvSpec,tvItemCode,tvItemName,tvTotalAmt,tvType,tvHuom,tvLuom,tvHprice,tvLprice,tvHqty,tvLqty;
        RelativeLayout rlParent;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            try{
            tvSpec = itemView.findViewById(R.id.tv_batch_loadin_details_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_delivery_summary_adapter);
            tvItemName = itemView.findViewById(R.id.tv_item_name_delivery_summary_adapter);
            tvTotalAmt = itemView.findViewById(R.id.tv_totAmt_summary_adapter);
            tvType = itemView.findViewById(R.id.tv_invoice_type_invoice_summary_adapter);
            tvHuom = itemView.findViewById(R.id.tv_cs_delivery_summary_adapter);
            tvLuom = itemView.findViewById(R.id.tv_pc_delivery_summary_adapter);
            tvHprice = itemView.findViewById(R.id.tv_cs_price_delivery_summary_adapter);
            tvLprice = itemView.findViewById(R.id.tv_pc_price_delivery_summary_adapter);
            tvHqty = itemView.findViewById(R.id.tv_case_qty_delivery_summary_adapter);
            tvLqty = itemView.findViewById(R.id.tv_piece_qty_delivery_summary_adapter);
            rlParent = itemView.findViewById(R.id.relMaster);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
    public void updateList(ArrayList<DeliveryDetailArrayList> list){
        itemList = list;
        notifyDataSetChanged();
    }

}