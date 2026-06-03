package com.product.sfa.KPIs.FieldserviceKpi.AssetAddingRequestKpi;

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

import com.product.sfa.KPIs.FieldserviceKpi.AssetTrackingHeaderDetail.AssetTrackingDeatailKpiActivity;

import com.product.sfa.R;

import java.util.ArrayList;

public class AssetAddingRequestKpiAdapter extends RecyclerView.Adapter<AssetAddingRequestKpiAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<AssetAddingRequestKpiModel> itemlist;

    public AssetAddingRequestKpiAdapter(Context cContext, ArrayList<AssetAddingRequestKpiModel> itemList) {
        this.cContext = cContext;
        this.itemlist = itemList;
    }

    @Override
    public AssetAddingRequestKpiAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_asset_adding_request_kpi, parent, false);
        return new AssetAddingRequestKpiAdapter.ViewHolderCustomer(view);
    }@Override
    public void onBindViewHolder(@NonNull AssetAddingRequestKpiAdapter.ViewHolderCustomer holder, int position) {

        final AssetAddingRequestKpiModel model = itemlist.get(position);

        holder.tv_AssetHeaderDetail.setText(model.getAst_Code());
        holder.tv_AssetHeaderDesc.setText(model.getAst_Name());
        holder.Cuscode.setText(model.getCus_Code() + " - " + model.getCus_Name());
        holder.AssetRefer.setText(model.getAah_Name());


        holder.rl_parent.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, AssetTrackingDeatailKpiActivity.class);

            intent.putExtra("AssetAddReqID", model.getAssetAddReqID());
            intent.putExtra("Aah_Remarks", model.getAah_Remarks());
            intent.putExtra("Rsn_Name", model.getRsn_Name());
            intent.putExtra("Aah_Name", model.getAah_Name());
            intent.putExtra("Ast_Name", model.getAst_Name());
            intent.putExtra("Aah_img", model.getAah_img());

            cContext.startActivity(intent);

        });

    }

    @Override
    public int getItemCount() {
        return itemlist.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView AssetRefer,tv_AssetHeaderDetail,Cuscode,tv_AssetHeaderDesc;
        RelativeLayout rl_parent;
        ImageView ivCheck;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tv_AssetHeaderDetail = itemView.findViewById(R.id.tv_asset_header_title);
            tv_AssetHeaderDesc = itemView.findViewById(R.id.tv_asset_header_desc);
            rl_parent = itemView.findViewById(R.id.rl_parent);
            ivCheck = itemView.findViewById(R.id.iv_selectAll);
            AssetRefer = itemView.findViewById(R.id.tv_asset_reference);
            Cuscode = itemView.findViewById(R.id.tv_cus_code);


        }
    }
    public void updateList(ArrayList<AssetAddingRequestKpiModel> list){
        itemlist = list;
        notifyDataSetChanged();

    }

}