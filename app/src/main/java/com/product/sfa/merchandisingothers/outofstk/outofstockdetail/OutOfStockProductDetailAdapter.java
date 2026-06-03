package com.product.sfa.merchandisingothers.outofstk.outofstockdetail;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.outofstock.OutOfStockProductDetailArrayList;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class OutOfStockProductDetailAdapter extends RecyclerView.Adapter<OutOfStockProductDetailAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<OutOfStockProductDetailArrayList> item_list;
    String isPage;
    Boolean isEditing = false;
    String fromPage;
    OutOfStockListener listener;

    public OutOfStockProductDetailAdapter(Context cContext, ArrayList<OutOfStockProductDetailArrayList> item_list,String fromPage) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.fromPage = fromPage;
        this.listener = (OutOfStockListener) cContext;

    }

    public OutOfStockProductDetailAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_out_of_stock_product_detail_adapter, parent, false);
        return new OutOfStockProductDetailAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OutOfStockProductDetailAdapter.ViewHolderCustomer holder, int position) {
        OutOfStockProductDetailArrayList model = item_list.get(position);
        holder.tvItemName.setText(model.getProduct_Name());
        holder.tvItemCode.setText(model.getP_code());
        holder.tvplace.setText(model.getPlace());
        if(fromPage.equals("ah") ||fromPage.equals("ahHome") || fromPage.equals("kpi") ){
            if(model.getStockType().equals("In")){
                holder.rdAhInStock.setVisibility(View.VISIBLE);
                holder.rdInStock.setVisibility(View.INVISIBLE);
                holder.rdOutOfStock.setVisibility(View.INVISIBLE);
                holder.rdAhOutStock.setVisibility(View.INVISIBLE);
            }
            else if (model.getStockType().equals("Out")){
            holder.rdAhOutStock.setVisibility(View.VISIBLE);
            holder.rdInStock.setVisibility(View.INVISIBLE);
            holder.rdAhInStock.setVisibility(View.INVISIBLE);
            holder.rdOutOfStock.setVisibility(View.INVISIBLE);
        }
        }

        if(model.getStockType().equals("In")){
            holder.rdInStock.setChecked(true);
            holder.rdOutOfStock.setChecked(false);
        }
        else if (model.getStockType().equals("Out")){
            holder.rdOutOfStock.setChecked(true);
            holder.rdInStock.setChecked(false);
        }
        else {
            holder.rdInStock.setChecked(false);
            holder.rdOutOfStock.setChecked(false);
        }
        holder.rdInStock.setOnClickListener(v -> {
            if (holder.rdInStock.isChecked()) {
                holder.rdOutOfStock.setChecked(false);
                model.setStockType("In");
                listener.SelectionChanged(position);
//                rlChequeDetails.setVisibility(View.VISIBLE);
            }
        });

        holder.rdOutOfStock.setOnClickListener(v -> {
            if (holder.rdOutOfStock.isChecked()) {
                holder.rdInStock.setChecked(false);
                model.setStockType("Out");
                listener.SelectionChanged(position);
//                rlChequeDetails.setVisibility(View.GONE);
            }
        });
    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }
    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public  class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvItemName;
        TextView tvItemCode,rdAhInStock,rdAhOutStock;
        TextView tvplace;
        RadioButton rdInStock,rdOutOfStock;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvItemName = itemView.findViewById(R.id.tv_PName);
            tvItemCode = itemView.findViewById(R.id.tv_PCode);
            tvplace = itemView.findViewById(R.id.tv_place);
            rdInStock = itemView.findViewById(R.id.in_stock);
            rdOutOfStock = itemView.findViewById(R.id.out_of_stock);
            rdAhInStock = itemView.findViewById(R.id.out_of_stock_AH_IN);
            rdAhOutStock = itemView.findViewById(R.id.out_of_stock_AH_out);


        }


    }

    public void updateList(ArrayList<OutOfStockProductDetailArrayList> list) {
        item_list = list;
        notifyDataSetChanged();

    }
}






