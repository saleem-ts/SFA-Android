package com.product.sfa.settlement.returnreport;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.product.sfa.R;

import java.util.ArrayList;

public class ReturnReportAdapter extends RecyclerView.Adapter<ReturnReportAdapter.ViewHolderItem>{

    private Context cContext;
    private ArrayList<ReturnReportArrayList> returnList;
    public ReturnReportAdapter(Context cContext, ArrayList<ReturnReportArrayList> returnList){
        this.cContext = cContext;
        this.returnList = returnList;

    }
    public ReturnReportAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_report_adapter, parent, false);
        return new ReturnReportAdapter.ViewHolderItem(view);

    }




    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(@NonNull ReturnReportAdapter.ViewHolderItem holder, int position) {

        final ReturnReportArrayList model = returnList.get(position);

        holder.tvCustomer.setText(model.getCustomersName());
        holder.tvCsTime.setText(model.getCsTime());
        holder.tvReturnNo.setText(model.getReturnNo());
        holder.tvReturnTpe.setText(model.getReturnType());

    }


    @Override
    public int getItemCount() {
        return returnList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder{
        TextView tvCustomer,tvCsTime,tvReturnNo,tvReturnTpe;
        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvCustomer = itemView.findViewById(R.id.tv_customer_return_report_adapter);
            tvCsTime = itemView.findViewById(R.id.tv_time_return_report_adapter);
            tvReturnNo = itemView.findViewById(R.id.tv_col_no_return_report_adapter);
            tvReturnTpe = itemView.findViewById(R.id.tv_type_return_report_adapter);

        }


    }

    public void updateList(ArrayList<ReturnReportArrayList> list){
        returnList = list;
        notifyDataSetChanged();

    }
}