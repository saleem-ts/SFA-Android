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

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.Asset.Return.ReturnAssetUpdateFragment;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.Asset.AssetLoadInFragment;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AssetLOReturnedAdapter extends RecyclerView.Adapter<AssetLOReturnedAdapter.ViewHolderCustomer> {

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

    private AssetLoadOutFragment.OnAssetLoadInActionListener actionListener;


    public AssetLOReturnedAdapter(Context cContext, ArrayList<AssetLoadOutArrayList> transactionList,FragmentManager fragmentManager,AssetLoadOutFragment.OnAssetLoadInActionListener actionListener) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        this.fragmentManager = fragmentManager;
        this.actionListener = actionListener;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);

    }

    @Override
    public AssetLOReturnedAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.asset_loadout_not_returned_adapter, parent, false);
        return new ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(AssetLOReturnedAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final AssetLoadOutArrayList model = transactionList.get(position);

        holder.tvAssetSerialNo.setText( model.getAtm_SerialNo()+" | ");
        holder.tvTransactionId.setText( model.getAst_Code());
        holder.tvAssetName.setText( model.getAst_Name());
        holder.tvDate.setText(model.getCus_Code());
        holder.tvTime.setText(model.getCus_Name());
        holder.tv_transaction_id.setText(model.getAdh_DispatchNo());

        if (model.getStatus().equals("C")) {
            holder.ivApprovalNeeded.setVisibility(View.GONE);
            holder.ivLoadInDone.setVisibility(View.VISIBLE);
        } else {
            holder.ivApprovalNeeded.setVisibility(View.GONE);
            holder.ivLoadInDone.setVisibility(View.GONE);
        }
//        if (model.getStatus().equals("D")) {
//            holder.ivApprovalNeeded.setVisibility(View.VISIBLE);
//            holder.ivLoadInDone.setVisibility(View.GONE);
//
//        } else if (model.getStatus().equals("LD")) {
//            holder.ivApprovalNeeded.setVisibility(View.GONE);
//            holder.ivLoadInDone.setVisibility(View.VISIBLE);
//        } else {
//            holder.ivApprovalNeeded.setVisibility(View.GONE);
//            holder.ivLoadInDone.setVisibility(View.GONE);
//        }
//       if(model.getLoadStatusManualUpdateFlag().equals("Y")){
//           //Modified by hrishi on 05April2024
//           holder.rl_customer_detail.setBackgroundColor(Color.parseColor("#fff8e3"));
//           //holder.ivApprovalNeeded.setVisibility(View.GONE);
//           //holder.ivLoadInDone.setVisibility(View.VISIBLE);
//       }
//       else {
//           holder.rl_customer_detail.setBackgroundColor(Color.parseColor("#FFFFFF"));
//       }
//        holder.rl_customer_detail.setOnClickListener(view -> {
//            holder.rl_customer_detail.startAnimation(fadeInAnimation);
//            //Intent intent = new Intent(cContext, LoadInDetailsActivity.class);
//            //cContext.startActivity(intent);
//            LoadInHomeIntentParcelable parcelable = new LoadInHomeIntentParcelable();
////            parcelable.setTransactionId(model.getTransactionId());
////            parcelable.setDate(model.getDate());
////            parcelable.setTime(model.getTime());
////            parcelable.setStatus(model.getStatus());
////            parcelable.setLih_ID(model.getLih_ID());
////            parcelable.setEmpID(model.getEmp_ID());
////            parcelable.setLoadStatusManualUpdateFlag(model.getLoadStatusManualUpdateFlag());
//
//            Intent intent = new Intent(cContext, LoadInDetailsActivity.class);
//            intent.putExtra("data", parcelable);
//            cContext.startActivity(intent);
//        });


        holder.rl_customer_detail.setOnClickListener(view -> {
            holder.rl_customer_detail.startAnimation(fadeInAnimation);
//            //Intent intent = new Intent(cContext, LoadInDetailsActivity.class);
//            //cContext.startActivity(intent);
//            LoadInHomeIntentParcelable parcelable = new LoadInHomeIntentParcelable();
////            parcelable.setTransactionId(model.getTransactionId());
////            parcelable.setDate(model.getDate());
////            parcelable.setTime(model.getTime());
////            parcelable.setStatus(model.getStatus());
////            parcelable.setLih_ID(model.getLih_ID());
////            parcelable.setEmpID(model.getEmp_ID());
////            parcelable.setLoadStatusManualUpdateFlag(model.getLoadStatusManualUpdateFlag());
//
//            Intent intent = new Intent(cContext, LoadInDetailsActivity.class);
//            intent.putExtra("data", parcelable);
//            cContext.startActivity(intent);
            if (!model.getStatus().equals("C")) {
                AssetLoadOutFragment newDialogFragment = new AssetLoadOutFragment();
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
        TextView tvDate,tvDateVal;
        TextView tvTime;
        ImageView ivApprovalNeeded, ivLoadInDone;
        RelativeLayout rl_customer_detail;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvTransactionId = itemView.findViewById(R.id.tv_transaction_id_laoadin_adapter);
            tv_transaction_id = itemView.findViewById(R.id.tv_transaction_id);
            tvAssetName = itemView.findViewById(R.id.tv_transaction_id_name_laoadin_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_loadin_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_loadin_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);
            ivApprovalNeeded = itemView.findViewById(R.id.iv_approve_loadin_adapter);
            ivLoadInDone = itemView.findViewById(R.id.iv_done_loadin_adapter);
            tvDateVal = itemView.findViewById(R.id.tv_date_Asset_loadin_adapter);
            tvReason = itemView.findViewById(R.id.tv_reason);
            tvAssetSerialNo = itemView.findViewById(R.id.tv_serialnumber_asset_loadin_adapter);

        }

    }

    public void updateList(ArrayList<AssetLoadOutArrayList> list) {
        transactionList = list;
        notifyDataSetChanged();

    }
}