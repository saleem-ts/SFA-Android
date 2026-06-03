package com.product.sfa.inventory.Asset.AssetinVan;


import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ReadyTodeliveryAssetAdapter extends RecyclerView.Adapter<ReadyTodeliveryAssetAdapter.ViewHolderCustomer> {

    private static final String TAG = "RecyclerViewAdapter";
    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }


    private Context cContext;
    private ArrayList<AssetInvanstockDataModel> transactionList;
    Animation fadeInAnimation;




    public ReadyTodeliveryAssetAdapter(Context cContext, ArrayList<AssetInvanstockDataModel> transactionList) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);

    }

    @Override
    public ReadyTodeliveryAssetAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.asset_readyto_deliver_adapter, parent, false);
        return new ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(ReadyTodeliveryAssetAdapter.@NonNull ViewHolderCustomer holder, int position) {
try {
    final AssetInvanstockDataModel model = transactionList.get(position);

    holder.tvTransactionId.setText(model.getAst_Code());
    holder.tvAssetName.setText(model.getAst_Name());
    holder.tvDate.setText(model.getCus_Code());
    holder.tvTime.setText(model.getCusname());
    holder.tvDateVal.setText(model.getCreatedDate());
    holder.tvSerial.setText(model.getAah_SerialNumber());
    if (model.getIs_cf_asset().equals("Y")) {
        holder.ivLoadInDone.setVisibility(View.VISIBLE);
    } else {
        holder.ivLoadInDone.setVisibility(View.GONE);

    }

}catch (Exception e){
    e.printStackTrace();
    }



    }

    @Override
    public int getItemCount() {
        return transactionList.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvTransactionId,tvAssetName;
        TextView tvDate,tvDateVal,tvSerial;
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
            tvSerial = itemView.findViewById(R.id.tvSerial);

        }

    }

    public void updateList(ArrayList<AssetInvanstockDataModel> list) {
        transactionList = list;
        notifyDataSetChanged();

    }
}