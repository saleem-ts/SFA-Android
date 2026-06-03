package com.product.sfa.KPIs.loadoutkpi.gdstockkpi;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.KPIs.loadoutkpi.gdstockkpi.gdstockdetailkpi.LoadOutGdDetailKpiActivity;
import com.product.sfa.R;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;


import org.checkerframework.checker.nullness.qual.NonNull;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadOutGdHeaderKpiAdapter extends  RecyclerView.Adapter<LoadOutGdHeaderKpiAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<LoadOutHeaderDataModel> transactionList;
    String page;


    public LoadOutGdHeaderKpiAdapter(Context cContext, ArrayList<LoadOutHeaderDataModel> transactionList,String page) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        this.page = page;
    }


    @Override
    public LoadOutGdHeaderKpiAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_in_home_action_history_adapter, parent, false);
        return new LoadOutGdHeaderKpiAdapter.ViewHolderCustomer(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(LoadOutGdHeaderKpiAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final LoadOutHeaderDataModel model = transactionList.get(position);

//        holder.tvTransactionId.setText(model.getHeaderId());
        holder.tvTransactionId.setText(model.getId());
        holder.tvDate.setText(model.getDate());
        holder.tvTime.setText(model.getTime());
        holder.liEditImg.setVisibility(View.INVISIBLE);

        holder.rl_customer_detail.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, LoadOutGdDetailKpiActivity.class);
            intent.putExtra("date",String.valueOf(model.getDate()));
            intent.putExtra("time",String.valueOf(model.getTime()));
            intent.putExtra("headerId",String.valueOf(model.getHeaderId()));
            intent.putExtra("page",page);
            intent.putExtra("Id",String.valueOf(model.getId()));
            cContext.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return transactionList.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvTransactionId;
        TextView tvDate;
        TextView tvTime;
        RelativeLayout rl_customer_detail;
        RelativeLayout liEditImg;




        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvTransactionId = itemView.findViewById(R.id.tv_transaction_id_loadin_home_history_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_loadin_home_history_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_loadin_home_history_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_loadin_home_history_adapter);
            liEditImg = itemView.findViewById(R.id.li_edit_img_loadin_home_history_adapter);

        }

    }

    public void updateList(ArrayList<LoadOutHeaderDataModel> list) {
        transactionList = list;
        notifyDataSetChanged();

    }
}
