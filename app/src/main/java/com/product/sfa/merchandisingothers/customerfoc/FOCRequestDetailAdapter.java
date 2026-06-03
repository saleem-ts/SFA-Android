package com.product.sfa.merchandisingothers.customerfoc;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;


import com.product.sfa.R;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class FOCRequestDetailAdapter extends RecyclerView.Adapter<FOCRequestDetailAdapter.ViewHolder> {
    private Context cContext;
    private ArrayList<CustomerFocDatamodel> List;
    Boolean isEditing = false;


    public FOCRequestDetailAdapter(Context cContext, ArrayList<CustomerFocDatamodel> List) {
        this.cContext = cContext;
        this.List = List;

    }


    @Override
    public FOCRequestDetailAdapter.ViewHolder onCreateViewHolder( @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_focdetails_adapter, parent, false);
        return new FOCRequestDetailAdapter.ViewHolder(view);

    }

    @Override
    public void onBindViewHolder( @NotNull FOCRequestDetailAdapter.ViewHolder holder, int position) {
        final CustomerFocDatamodel model = List.get(position);
        holder.tvItemCode.setText(model.getPrdCode());
        holder.tvItemName.setText(model.getItm_name());
        holder.tvHuom.setText(model.getSelectedHigherUom());
        holder.tvHqty.setText(model.getCaseQty());
        holder.tvLUOM.setText(model.getSelectedLowerUom());
        holder.tvLqty.setText(model.getPieceQty());


    }

    @Override
    public int getItemCount() {
        return List.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemCode,tvItemName,tvHuom,tvLUOM,tvHqty,tvLqty;
        RelativeLayout rlParent;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemCode = itemView.findViewById(R.id.tv_item_code);
            tvItemName = itemView.findViewById(R.id.tv_item_name);
            tvHuom= itemView.findViewById(R.id.tv_cs);
            tvLUOM= itemView.findViewById(R.id.tv_pc);
            tvHqty = itemView.findViewById(R.id.tv_cs_val);
            tvLqty = itemView.findViewById(R.id.tv_pc_val);
            rlParent = itemView.findViewById(R.id.rl_sales_job_home_adapter);


        }
    }
    public void updateList(ArrayList<CustomerFocDatamodel> list) {
        List = list;
        notifyDataSetChanged();

    }
}
