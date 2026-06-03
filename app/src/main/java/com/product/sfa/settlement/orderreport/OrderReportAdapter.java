package com.product.sfa.settlement.orderreport;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;

import java.util.ArrayList;
import java.util.Locale;

public class OrderReportAdapter extends RecyclerView.Adapter<OrderReportAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<OrderReportArrayList> orderList;
    public OrderReportAdapter(Context cContext, ArrayList<OrderReportArrayList> orderList){
        this.cContext = cContext;
        this.orderList = orderList;

    }
    public OrderReportAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.order_report_adapter, parent, false);
        return new OrderReportAdapter.ViewHolderItem(view);

    }




    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(@NonNull OrderReportAdapter.ViewHolderItem holder, int position) {

        final OrderReportArrayList model = orderList.get(position);

        holder.tvCustomer.setText(model.getCustomerName());
        holder.tvDateTime.setText(model.getCsTime());
        holder.tvMode.setText(model.getMode());
        holder.tvAmount.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getOrderAmount())));

    }


    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder{
        TextView tvCustomer,tvDateTime,tvAmount,tvMode;
        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvCustomer = itemView.findViewById(R.id.tv_customer_order_report_adapter);
            tvDateTime = itemView.findViewById(R.id.tv_date_time_order_report_adapter);
            tvAmount = itemView.findViewById(R.id.tv_amount_order_report_adapter);
            tvMode = itemView.findViewById(R.id.tv_mode_order_report_adapter);

        }


    }

    public void updateList(ArrayList<OrderReportArrayList> list){
        orderList = list;
        notifyDataSetChanged();

    }
}