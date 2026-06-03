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
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLoadOutArrayList;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLoadOutFragment;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AssetLOReturnedAdapterNew extends RecyclerView.Adapter<AssetLOReturnedAdapterNew.ViewHolderCustomer> {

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

    private FragmentManager fragmentManager;

    private AssetLoadOutFragmentNew.OnAssetLoadInActionListener actionListener;


    public AssetLOReturnedAdapterNew(Context cContext, ArrayList<AssetLoadOutArrayList> transactionList, FragmentManager fragmentManager, AssetLoadOutFragmentNew.OnAssetLoadInActionListener actionListener) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        this.fragmentManager = fragmentManager;
        this.actionListener = actionListener;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);

    }

    @Override
    public AssetLOReturnedAdapterNew.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.asset_loadout_not_returned_adapter_new, parent, false);
        return new ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(AssetLOReturnedAdapterNew.@NonNull ViewHolderCustomer holder, int position) {

        final AssetLoadOutArrayList model = transactionList.get(position);

        holder.tvAssetSerialNo.setText( model.getAtm_SerialNo() + " | " +model.getAst_Code());
        holder.tvAssetName.setText( model.getAst_Name());
        holder.tvTime.setText(model.getCus_Code() + " - " + model.getCus_Name());
//        holder.tv_transaction_id.setText(model.getAdh_DispatchNo());
        holder.tvDateVal.setText(model.getAdh_DispatchDate());

        if (model.getStatus().equals("C")) {
            holder.tv_pending.setVisibility(View.GONE);
            holder.tv_completel.setVisibility(View.VISIBLE);
        } else {
            holder.tv_pending.setVisibility(View.VISIBLE);
            holder.tv_completel.setVisibility(View.GONE);
        }



        holder.rl_customer_detail.setOnClickListener(view -> {
            holder.rl_customer_detail.startAnimation(fadeInAnimation);

            if (!model.getStatus().equals("C")) {
                AssetLoadOutFragmentNew newDialogFragment = new AssetLoadOutFragmentNew();
                Bundle bundle1 = new Bundle();


                bundle1.putString("Ast_Code", model.getAst_Code());
                bundle1.putString("Ast_Name", model.getAst_Name());
                bundle1.putString("Cus_Code", model.getCus_Code());
                bundle1.putString("Cus_Name", model.getCus_Name());

                bundle1.putString("asst_id", model.getAdh_ast_ID());
                bundle1.putString("adh_DispatchNo", model.getAdh_DispatchNo());
                bundle1.putString("aah_SerialNumber", model.getAah_SerialNumber());
                bundle1.putString("atm_ID", model.getAtm_ID());
                bundle1.putString("atm_SerialNo", model.getAtm_SerialNo());
                bundle1.putString("adh_id", model.getAdh_ID());
                newDialogFragment.setArguments(bundle1);
                if (actionListener != null) {
                    newDialogFragment.setOnAssetLoadInActionListener(actionListener);
                }
                FragmentTransaction transaction = fragmentManager.beginTransaction();
                newDialogFragment.show(transaction, "New_Dialog_Fragment");

            }

        });


    }

    @Override
    public int getItemCount() {
        return transactionList.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvTransactionId,tvAssetName,tvReason,tv_transaction_id,tvAssetSerialNo;
        TextView tvDate,tvDateVal,tv_pending,tv_completel;
        TextView tvTime;
        ImageView ivApprovalNeeded, ivLoadInDone;
        RelativeLayout rl_customer_detail;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvTransactionId = itemView.findViewById(R.id.tv_transaction_id_laoadin_adapter);
//            tv_transaction_id = itemView.findViewById(R.id.tv_transaction_id);
            tvAssetName = itemView.findViewById(R.id.tv_transaction_id_name_laoadin_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_loadin_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);
            tvDateVal = itemView.findViewById(R.id.tv_date_Asset_loadin_adapter);
            tvAssetSerialNo = itemView.findViewById(R.id.tv_serialnumber_asset_loadin_adapter);
            tv_completel = itemView.findViewById(R.id.tv_status_pill_complete);
            tv_pending = itemView.findViewById(R.id.tv_status_pill);

        }

    }

    public void updateList(ArrayList<AssetLoadOutArrayList> list) {
        transactionList = list;
        notifyDataSetChanged();

    }
}