package com.product.sfa.inventory.Asset.AssetLoadOut;


import android.content.Context;
import android.content.Intent;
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

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AssetLONotProcessedAdapter extends RecyclerView.Adapter<AssetLONotProcessedAdapter.ViewHolderCustomer> {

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
    private AssetLONotProcessedFragment.OnAssetLoadInActionListener actionListener;


    //    AssetLoadOutListener listener;
 private FragmentManager fragmentManager;






    public AssetLONotProcessedAdapter(Context cContext, ArrayList<AssetLoadOutArrayList> transactionList,FragmentManager fragmentManager,AssetLONotProcessedFragment.OnAssetLoadInActionListener actionListener) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);
//        this.listener = (AssetLoadOutListener) cContext;
        this.fragmentManager = fragmentManager;
        this.actionListener = actionListener;




    }

    @Override
    public AssetLONotProcessedAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.asset_loadout_not_processed_adapter, parent, false);
        return new ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(AssetLONotProcessedAdapter.@NonNull ViewHolderCustomer holder, int position) {
        try{

        final AssetLoadOutArrayList model = transactionList.get(position);

        holder.tvAssetSerialNo.setText( model.getAah_SerialNumber());
        holder.tvTransactionId.setText( model.getAst_Code());
        holder.tvAssetName.setText( model.getAst_Name());
        holder.tvDate.setText(model.getCus_Code());
        holder.tvTime.setText(model.getCus_Name());
        holder.tvDateTime.setText(model.getAdh_DispatchDate());
        holder.rl_customer_detail.setOnClickListener(view -> {
                if(!(model.getStatus().equals("C")||model.getStatus().equals("CF"))) {
                AssetLONotProcessedFragment assetLoadoutFragment = new AssetLONotProcessedFragment();
                Bundle bundle1 = new Bundle();
                bundle1.putString("Ast_Code", model.getAst_Code());
                bundle1.putString("Ast_Name", model.getAst_Name());
                bundle1.putString("Cus_Code", model.getCus_Code());
                bundle1.putString("Cus_Name", model.getCus_Name());

                bundle1.putString("adh_DispatchNo", model.getAdh_DispatchNo());
                bundle1.putString("adh_ast_ID", model.getAdh_ast_ID());
                bundle1.putString("adhID", model.getAdh_ID());
                bundle1.putString("date", model.getAdh_DispatchDate());
                bundle1.putString("aah_SerialNumber", model.getAah_SerialNumber());
                bundle1.putString("atm_ID", model.getAtm_ID());
                bundle1.putString("atm_SerialNo", model.getAtm_SerialNo());
                assetLoadoutFragment.setArguments(bundle1);
                if (actionListener != null) {
                    assetLoadoutFragment.setOnAssetLoadInActionListener(actionListener);
                }

                FragmentTransaction transaction = fragmentManager.beginTransaction();
                assetLoadoutFragment.show(transaction, "New_Dialog_Fragment");
            }

        });

        if (model.getStatus().equals("CF")) {
            holder.ivApprovalNeeded.setVisibility(View.VISIBLE);
            holder.ivLoadInDone.setVisibility(View.GONE);

        } else if (model.getStatus().equals("C")) {
            holder.ivApprovalNeeded.setVisibility(View.GONE);
            holder.ivLoadInDone.setVisibility(View.VISIBLE);
        } else {
            holder.ivApprovalNeeded.setVisibility(View.GONE);
            holder.ivLoadInDone.setVisibility(View.GONE);
        }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public int getItemCount() {
        return transactionList.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvTransactionId,tvAssetName,tvReason,tvAssetSerialNo;
        TextView tvDate,tvDateVal,tvDateTime;
        TextView tvTime;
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
            tvDateVal = itemView.findViewById(R.id.tv_date_Asset_loadin_adapter);
            tvReason = itemView.findViewById(R.id.tv_reason);
            tvDateTime = itemView.findViewById(R.id.tv_date_time);

        }

    }

    public void updateList(ArrayList<AssetLoadOutArrayList> list) {
        transactionList = list;
        notifyDataSetChanged();

    }
}