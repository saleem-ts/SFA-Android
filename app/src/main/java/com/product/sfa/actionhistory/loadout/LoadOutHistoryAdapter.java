package com.product.sfa.actionhistory.loadout;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.actionhistory.loadout.loadoutdetails.LoadOutDetailsHistoryActivity;
import com.product.sfa.R;

import java.util.ArrayList;

public class LoadOutHistoryAdapter extends RecyclerView.Adapter<LoadOutHistoryAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<LoadOutHistoryArrayList> customerList;



    public LoadOutHistoryAdapter(Context cContext, ArrayList<LoadOutHistoryArrayList> customerList){
        this.cContext = cContext;
        this.customerList = customerList;

    }


    @NonNull
    @Override
    public LoadOutHistoryAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_out_history_adapter, parent, false);
        return new LoadOutHistoryAdapter.ViewHolderCustomer(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull LoadOutHistoryAdapter.ViewHolderCustomer holder, int position) {

        final LoadOutHistoryArrayList model = customerList.get(position);

        holder.customerName.setText(model.getCustomerName());
        holder.customerId.setText(model.getDespRefId());
        holder.customerDate.setText(model.getCustomerDate());
        holder.customerTime.setText(model.getCustomerTime());
        holder.tvCategory.setText(model.getCategory());

        holder.rlCustomerDetail.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, LoadOutDetailsHistoryActivity.class);
            cContext.startActivity(intent);
        });


    }

    @Override
    public int getItemCount() {
        return customerList.size();
    }




    public static class ViewHolderCustomer extends RecyclerView.ViewHolder{

        Button btnCustomerAlphabet;
        TextView customerName;
        TextView customerId;
        TextView customerDate;
        TextView customerTime;
        TextView tvCategory;
        RelativeLayout rlCustomerDetail;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            customerName = itemView.findViewById(R.id.tv_customer_name_ah_load_out_adapter);
            customerId = itemView.findViewById(R.id.tv_customer_id_ah_load_out_adapter);
            customerDate = itemView.findViewById(R.id.tv_customer_date_ah_load_out_adapter);
            customerTime = itemView.findViewById(R.id.tv_customer_time_ah_load_out_adapter);
            tvCategory = itemView.findViewById(R.id.tv_category_ah_load_out_adapter);
            rlCustomerDetail = itemView.findViewById(R.id.rl_ah_load_out_adapter);

        }
    }
    public void updateList(ArrayList<LoadOutHistoryArrayList> list){
        customerList = list;
        notifyDataSetChanged();
    }

    public void upDateSpinner(ArrayList<LoadOutHistoryArrayList> spinnerList) {
        customerList = spinnerList;
        notifyDataSetChanged();
    }

}