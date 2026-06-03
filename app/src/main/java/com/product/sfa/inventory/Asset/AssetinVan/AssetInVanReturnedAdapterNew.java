package com.product.sfa.inventory.Asset.AssetinVan;


import android.content.Context;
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

public class AssetInVanReturnedAdapterNew extends RecyclerView.Adapter<AssetInVanReturnedAdapterNew.ViewHolderCustomer> {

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




    public AssetInVanReturnedAdapterNew(Context cContext, ArrayList<AssetInvanstockDataModel> transactionList) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);

    }

    @Override
    public AssetInVanReturnedAdapterNew.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.asset_invan_return_adapter_new, parent, false);
        return new ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(AssetInVanReturnedAdapterNew.@NonNull ViewHolderCustomer holder, int position) {

        final AssetInvanstockDataModel model = transactionList.get(position);

//        holder.tvTransactionId.setText( );
        holder.tvAssetName.setText( model.getAst_Name());
        holder.tvTime.setText(model.getCus_Code() + " - " + model.getCusname());
        holder.tvDateVal.setText(model.getCreatedDate());
        holder.tvSerial.setText(model.getAah_SerialNumber() + " | " + model.getAst_Code());
        holder.tvdispatch.setText(model.getAdh_DispatchNo());




    }

    @Override
    public int getItemCount() {
        return transactionList.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvTransactionId,tvAssetName;
        TextView tvDate,tvDateVal;
        TextView tvTime,tvSerial,tvdispatch;
        ImageView ivApprovalNeeded, ivLoadInDone;
        RelativeLayout rl_customer_detail;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvTransactionId = itemView.findViewById(R.id.tv_transaction_id_laoadin_adapter);
            tvAssetName = itemView.findViewById(R.id.tv_transaction_id_name_laoadin_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_loadin_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);
            tvDateVal = itemView.findViewById(R.id.tv_date_Asset_loadin_adapter);
            tvSerial = itemView.findViewById(R.id.tv_serialnumber_asset_loadin_adapter);
            tvdispatch = itemView.findViewById(R.id.tv_load_id_laoadin_adapter);

        }

    }

    public void updateList(ArrayList<AssetInvanstockDataModel> list) {
        transactionList = list;
        notifyDataSetChanged();

    }
}