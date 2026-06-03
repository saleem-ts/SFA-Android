package com.product.sfa.actionhistory.assetLoadOut.assetLoadOutNP;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.Asset.AssetLoadInArrayList;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AssetLOAHNotProcessedAdapter extends RecyclerView.Adapter<AssetLOAHNotProcessedAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<AssetLoadInArrayList> transactionList;

    public AssetLOAHNotProcessedAdapter(Context cContext, ArrayList<AssetLoadInArrayList> transactionList) {
        this.cContext = cContext;
        this.transactionList = transactionList;

    }
    @Override
    public AssetLOAHNotProcessedAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.asset_loadin_ah_adapter, parent, false);
        return new AssetLOAHNotProcessedAdapter.ViewHolderCustomer(view);
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }


    @Override
    public void onBindViewHolder(AssetLOAHNotProcessedAdapter.ViewHolderCustomer holder, int position) {
        final AssetLoadInArrayList model = transactionList.get(position);
        holder.tvTransactionId.setText( model.getAst_Code());
        holder.tvAssetName.setText( model.getAst_Name());
        holder.tvDate.setText(model.getCus_Code());
        holder.tvTime.setText(model.getCus_Name());
        holder.tvDateVal.setText(model.getCreatedDate());

//        if (model.getStatus().equals("D")) {
//            holder.ivApprovalNeeded.setVisibility(View.VISIBLE);
//            holder.ivLoadInDone.setVisibility(View.GONE);
//
//        } else if (model.getStatus().equals("C")) {
//            holder.ivApprovalNeeded.setVisibility(View.GONE);
//            holder.ivLoadInDone.setVisibility(View.VISIBLE);
//        } else {
            holder.ivApprovalNeeded.setVisibility(View.GONE);
            holder.ivLoadInDone.setVisibility(View.GONE);
//        }
    }

    @Override
    public int getItemCount() {
        return transactionList.size();
    }
    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvTransactionId,tvAssetName;
        TextView tvDate,tvDateVal;
        TextView tvTime;
        ImageView ivApprovalNeeded, ivLoadInDone;
        RelativeLayout rl_customer_detail;
        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvTransactionId = itemView.findViewById(R.id.tv_transaction_id_laoadin_adapter);
            tvAssetName = itemView.findViewById(R.id.tv_transaction_id_name_laoadin_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_loadin_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_loadin_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);
            ivApprovalNeeded = itemView.findViewById(R.id.iv_approve_loadin_adapter);
            ivLoadInDone = itemView.findViewById(R.id.iv_done_loadin_adapter);
            tvDateVal = itemView.findViewById(R.id.tv_date_Asset_loadin_adapter);
        }
    }
    public void updateList(ArrayList<AssetLoadInArrayList> list) {
        transactionList = list;
        notifyDataSetChanged();
    }
}
