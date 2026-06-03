package com.product.sfa.lmd.customer.customeroperation.delivery.serial;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class SerialDeliveryAdapter extends  RecyclerView.Adapter<SerialDeliveryAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<SerialArrayList> itemList;

    public SerialDeliveryAdapter(Context cContext, ArrayList<SerialArrayList> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
    }

    @Override
    public SerialDeliveryAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_serial_delivery, parent, false);
        return new SerialDeliveryAdapter.ViewHolderCustomer(view);
    }
    @Override
    public void onBindViewHolder(@NonNull SerialDeliveryAdapter.ViewHolderCustomer holder, int position) {
try{
        final SerialArrayList model = itemList.get(position);

        holder.tvSerialNo.setText(model.getSerialNo());
        holder.tvDate.setText(model.getExpDate());
} catch (Exception ex) {
    ex.printStackTrace();
 }



    }
    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvSerialNo,tvDate;
        RelativeLayout rlParent;
        ImageView ivChecked;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            try{
            tvSerialNo = itemView.findViewById(R.id.tv_serial_no_delivery);
            tvDate = itemView.findViewById(R.id.tv_exp_date_delivery);
            ivChecked = itemView.findViewById(R.id.iv_checked_loadin_batch);
            rlParent = itemView.findViewById(R.id.rl_item_list_sales_adapter);
            } catch (Exception ex) {
                ex.printStackTrace();
                }


        }
    }
    public void updateList(ArrayList<SerialArrayList> list){
        itemList = list;
        notifyDataSetChanged();
    }

}