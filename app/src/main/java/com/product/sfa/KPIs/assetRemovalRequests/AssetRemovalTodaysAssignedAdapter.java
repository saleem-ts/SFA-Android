package com.product.sfa.KPIs.assetRemovalRequests;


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
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AssetRemovalTodaysAssignedAdapter extends RecyclerView.Adapter<AssetRemovalTodaysAssignedAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {




    private Context cContext;
    private ArrayList<AssetRemovalDataModel> transactionList;
    Animation fadeInAnimation;
    private AssetLONotProcessedFragment.OnAssetLoadInActionListener actionListener;


    //    AssetLoadOutListener listener;
 private FragmentManager fragmentManager;






    public AssetRemovalTodaysAssignedAdapter(Context cContext, ArrayList<AssetRemovalDataModel> transactionList, FragmentManager fragmentManager, AssetLONotProcessedFragment.OnAssetLoadInActionListener actionListener) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);
//        this.listener = (AssetLoadOutListener) cContext;
        this.fragmentManager = fragmentManager;
        this.actionListener = actionListener;




    }

    @Override
    public AssetRemovalTodaysAssignedAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.asset_removal_todays_assigned_adapter, parent, false);
        return new ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(AssetRemovalTodaysAssignedAdapter.@NonNull ViewHolderCustomer holder, int position) {

        try{
        final AssetRemovalDataModel model = transactionList.get(position);

        holder.tvAssetSerialNo.setText( model.getAssetCode());
        holder.tvTransactionId.setText( model.getAssetName());
//        holder.tvAssetName.setText( model.getAst_Name());
        holder.tvDate.setText(model.getCusCode());
        holder.tvTime.setText(model.getCusName());
//        holder.tvDateTime.setText(model.getAdh_DispatchDate());
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }
    @Override
    public int getItemCount() {
        return transactionList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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

    public void updateList(ArrayList<AssetRemovalDataModel> list) {
        transactionList = list;
        notifyDataSetChanged();

    }
}