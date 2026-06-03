package com.product.sfa.inventory.Asset.AssetLoadOut;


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

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.Asset.DeliverNewAsset.DeliverNewAssetUpdateFragment;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AssetLONotDeliveredAdapter extends RecyclerView.Adapter<AssetLONotDeliveredAdapter.ViewHolderCustomer> {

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
    private NotDeliveredLoadOutFragment.OnAssetLoadInActionListener actionListener;
    private FragmentManager fragmentManager;

    public AssetLONotDeliveredAdapter(Context cContext, ArrayList<AssetLoadOutArrayList> transactionList,FragmentManager fragmentManager,NotDeliveredLoadOutFragment.OnAssetLoadInActionListener actionListener) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        this.actionListener = actionListener;
        this.fragmentManager = fragmentManager;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);


    }

    @Override
    public AssetLONotDeliveredAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.asset_loadout_not_delivered_adapter, parent, false);
        return new ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(AssetLONotDeliveredAdapter.@NonNull ViewHolderCustomer holder, int position) {
        try {

            final AssetLoadOutArrayList model = transactionList.get(position);

            holder.tvAssetSerialNo.setText(model.getAah_SerialNumber() + " | ");
            holder.tvTransactionId.setText(model.getAst_Code());
            holder.tvAssetName.setText(model.getAst_Name());
            holder.tvDate.setText(model.getCus_Code());
            holder.tvTime.setText(model.getCus_Name());


            holder.rl_customer_detail.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (!(model.getStatus().equals("C") || model.getStatus().equals("CF"))) {

                        NotDeliveredLoadOutFragment frag = new NotDeliveredLoadOutFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("asset_code", model.getAst_Code());
                        bundle.putString("asst_name", model.getAst_Name());
                        bundle.putString("cuscode", model.getCus_Code());
                        bundle.putString("cus_name", model.getCus_Name());
                        bundle.putString("dispatchno", model.getAdh_DispatchNo());
                        bundle.putString("asst_id", model.getAdh_ast_ID());
                        bundle.putString("adh_id", model.getAdh_ID());
                        bundle.putString("aah_SerialNumber", model.getAah_SerialNumber());
                        bundle.putString("atm_ID", model.getAtm_ID());
                        bundle.putString("atm_SerialNo", model.getAtm_SerialNo());

                        frag.setArguments(bundle);
                        if (actionListener != null) {
                            frag.setOnAssetLoadInActionListener(actionListener);
                        }
//                    frag.show(((AppCompatActivity) cContext).getSupportFragmentManager(),
//                            "delivernewasset");
                        FragmentTransaction transaction = fragmentManager.beginTransaction();
                        frag.show(transaction, "New_Dialog_Fragment");
//                frag.dismiss();

                    }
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

        TextView tvTransactionId,tvAssetName,tvAssetSerialNo;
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
            tvAssetSerialNo = itemView.findViewById(R.id.tv_serialnumber_asset_loadin_adapter);

        }

    }

    public void updateList(ArrayList<AssetLoadOutArrayList> list) {
        transactionList = list;
        notifyDataSetChanged();

    }
}