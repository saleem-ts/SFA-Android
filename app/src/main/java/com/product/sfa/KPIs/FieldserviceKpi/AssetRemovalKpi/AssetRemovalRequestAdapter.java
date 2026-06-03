package com.product.sfa.KPIs.FieldserviceKpi.AssetRemovalKpi;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.KPIs.FieldserviceKpi.AssetRemovalKpi.AssetRemoveDetailKpi.AssetRemoveDetailKpiActivity;

import com.product.sfa.R;

import java.util.ArrayList;

public class AssetRemovalRequestAdapter extends RecyclerView.Adapter<AssetRemovalRequestAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<AssetRemovalRequestModel> removalList;

    public AssetRemovalRequestAdapter(Context cContext, ArrayList<AssetRemovalRequestModel> itemList) {
        this.cContext = cContext;
        this.removalList = itemList;
    }

    @Override
    public AssetRemovalRequestAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_asset_removal_request, parent, false);
        return new AssetRemovalRequestAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {

        final AssetRemovalRequestModel model = removalList.get(position);

        holder.tv_AssetHeaderDetail.setText(model.getAst_Code());
        holder.tv_AssetHeaderDesc.setText(model.getAst_Name());
        holder.cuscode.setText(model.getCus_Code() + " - " + model.getCus_Name());
        holder.AssetRefer.setText(model.getArq_Remarks());

        holder.rl_parent.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, AssetRemoveDetailKpiActivity.class);

            intent.putExtra("AssetRemoveReqID", model.getAssetRemoveReqID());
            intent.putExtra("Aah_Remarks", model.getArq_Remarks());
            intent.putExtra("Rsn_Name", model.getRsn_Name());
            intent.putExtra("ast_Name", model.getAst_Name());
            intent.putExtra("Ast_Code", model.getAst_Code());
            intent.putExtra("Arq_img", model.getArq_img());
            intent.putExtra("Atm_name", model.getAtm_Name());

            cContext.startActivity(intent);

        });

    }

    @Override
    public int getItemCount() {
        return removalList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView AssetRefer,tv_AssetHeaderDetail,cuscode,tv_AssetHeaderDesc;
        RelativeLayout rl_parent;
        ImageView ivCheck;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tv_AssetHeaderDetail = itemView.findViewById(R.id.tv_asset_header_title);
            tv_AssetHeaderDesc = itemView.findViewById(R.id.tv_asset_header_desc);
            rl_parent = itemView.findViewById(R.id.rl_parent);
            ivCheck = itemView.findViewById(R.id.iv_selectAll);
            AssetRefer = itemView.findViewById(R.id.tv_asset_reference);
            cuscode = itemView.findViewById(R.id.tv_cus_code);


        }
    }
    public void updateList(ArrayList<AssetRemovalRequestModel> list){
        removalList = list;
        notifyDataSetChanged();

    }

}