package com.product.sfa.inventory.Asset.Lonew;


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

public class AssetLONotProcessedAdapterNew extends RecyclerView.Adapter<AssetLONotProcessedAdapterNew.ViewHolderCustomer> {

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
    private AssetLONotProcessedFragmentNew.OnAssetLoadInActionListener actionListener;


    //    AssetLoadOutListener listener;
 private FragmentManager fragmentManager;






    public AssetLONotProcessedAdapterNew(Context cContext, ArrayList<AssetLoadOutArrayList> transactionList, FragmentManager fragmentManager, AssetLONotProcessedFragmentNew.OnAssetLoadInActionListener actionListener) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);
//        this.listener = (AssetLoadOutListener) cContext;
        this.fragmentManager = fragmentManager;
        this.actionListener = actionListener;




    }

    @Override
    public AssetLONotProcessedAdapterNew.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.asset_lo_not_processed_adapter, parent, false);
        return new ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(AssetLONotProcessedAdapterNew.@NonNull ViewHolderCustomer holder, int position) {
        try{

        final AssetLoadOutArrayList model = transactionList.get(position);

        holder.tvAssetSerialNo.setText( model.getAah_SerialNumber() + " | " + model.getAst_Code());
//        holder.tvTransactionId.setText(" " );
        holder.tvAssetName.setText( model.getAst_Name());
        holder.tvTime.setText(model.getCus_Code() + " - " + model.getCus_Name());
        holder.tvDateVal.setText(model.getAdh_DispatchDate());
        holder.rl_customer_detail.setOnClickListener(view -> {
                if(!(model.getStatus().equals("C")||model.getStatus().equals("CF"))) {
                    AssetLONotProcessedFragmentNew assetLoadoutFragment = new AssetLONotProcessedFragmentNew();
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
                    bundle1.putString("type", "NP");

                    assetLoadoutFragment.setArguments(bundle1);
                if (actionListener != null) {
                    assetLoadoutFragment.setOnAssetLoadInActionListener(actionListener);
                }

                FragmentTransaction transaction = fragmentManager.beginTransaction();
                assetLoadoutFragment.show(transaction, "New_Dialog_Fragment");
            }

        });

        if (model.getStatus().equals("CF")) {
            holder.tv_pending.setVisibility(View.GONE);
            holder.tv_complete.setVisibility(View.GONE);
            holder.tv_cf_pill.setVisibility(View.VISIBLE);

        } else if (model.getStatus().equals("C")) {
            holder.tv_complete.setVisibility(View.VISIBLE);
            holder.tv_pending.setVisibility(View.GONE);
            holder.tv_cf_pill.setVisibility(View.GONE);
        } else {
            holder.tv_complete.setVisibility(View.GONE);
            holder.tv_pending.setVisibility(View.VISIBLE);
            holder.tv_cf_pill.setVisibility(View.GONE);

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
        TextView tv_cf_pill,tv_pending,tvDateVal,tv_complete;
        TextView tvTime;
        ImageView ivApprovalNeeded, ivLoadInDone;
        RelativeLayout rl_customer_detail;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvAssetSerialNo = itemView.findViewById(R.id.tv_serialnumber_asset_loadin_adapter);
            tvTransactionId = itemView.findViewById(R.id.tv_transaction_id_laoadin_adapter);
            tvAssetName = itemView.findViewById(R.id.tv_transaction_id_name_laoadin_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_loadin_adapter);
            tv_cf_pill = itemView.findViewById(R.id.tv_cf_pill);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);
            tv_complete = itemView.findViewById(R.id.tv_status_pill_complete);
            tv_pending = itemView.findViewById(R.id.tv_status_pill);
//            ivApprovalNeeded = itemView.findViewById(R.id.iv_approve_loadin_adapter);
//            ivLoadInDone = itemView.findViewById(R.id.iv_done_loadin_adapter);
            tvDateVal = itemView.findViewById(R.id.tv_date_Asset_loadin_adapter);
//            tvReason = itemView.findViewById(R.id.tv_reason);
//            tvDateTime = itemView.findViewById(R.id.tv_date_time);

        }

    }

    public void updateList(ArrayList<AssetLoadOutArrayList> list) {
        transactionList = list;
        notifyDataSetChanged();

    }
}