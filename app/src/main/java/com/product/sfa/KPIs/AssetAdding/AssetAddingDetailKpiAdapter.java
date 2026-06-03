package com.product.sfa.KPIs.AssetAdding;


import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLONotProcessedFragment;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLoadOutArrayList;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AssetAddingDetailKpiAdapter extends RecyclerView.Adapter<AssetAddingDetailKpiAdapter.ViewHolderCustomer> {

    private static final String TAG = "RecyclerViewAdapter";
    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }


    private Context cContext;
    private ArrayList<AssetLoadOutArrayList> transactionList;
    Animation fadeInAnimation;

    //    AssetLoadOutListener listener;
 private FragmentManager fragmentManager;






    public AssetAddingDetailKpiAdapter(Context cContext, ArrayList<AssetLoadOutArrayList> transactionList, FragmentManager fragmentManager) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);
        this.fragmentManager = fragmentManager;




    }

    @Override
    public AssetAddingDetailKpiAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.kpi_asset_adding_request_detail_adapter, parent, false);
        return new ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(AssetAddingDetailKpiAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final AssetLoadOutArrayList model = transactionList.get(position);

        holder.tvAssetSerialNo.setText( model.getAah_SerialNumber());
        holder.tvTransactionId.setText( model.getAst_Code());
        holder.tvAssetName.setText( model.getAst_Name());
        holder.tvDate.setText(model.getCus_Code());
        holder.tvTime.setText(model.getCus_Name());

    }

    @Override
    public int getItemCount() {
        return transactionList.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvTransactionId,tvAssetName,tvReason,tvAssetSerialNo,tvDate,tvTime;

        ImageView ivApprovalNeeded, ivLoadInDone;
        RelativeLayout rl_customer_detail;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvAssetSerialNo = itemView.findViewById(R.id.tv_serialnumber_asset_loadin_adapter);
            tvTransactionId = itemView.findViewById(R.id.tv_transaction_id_laoadin_adapter);
            tvAssetName = itemView.findViewById(R.id.tv_transaction_id_name_laoadin_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_loadin_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_loadin_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);
            ivApprovalNeeded = itemView.findViewById(R.id.iv_approve_loadin_adapter);
            ivLoadInDone = itemView.findViewById(R.id.iv_done_loadin_adapter);
            tvReason = itemView.findViewById(R.id.tv_reason);

        }

    }

    public void updateList(ArrayList<AssetLoadOutArrayList> list) {
        transactionList = list;
        notifyDataSetChanged();

    }
}