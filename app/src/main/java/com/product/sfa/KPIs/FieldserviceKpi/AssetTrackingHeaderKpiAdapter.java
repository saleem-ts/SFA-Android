package com.product.sfa.KPIs.FieldserviceKpi;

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

import com.product.sfa.R;


import java.util.ArrayList;

public class AssetTrackingHeaderKpiAdapter extends RecyclerView.Adapter<AssetTrackingHeaderKpiAdapter.ViewHolderCustomer> {

private Context cContext;
private ArrayList<AssetTrackingHeaderKpiModel> assetList;

public AssetTrackingHeaderKpiAdapter(Context cContext, ArrayList<AssetTrackingHeaderKpiModel> itemList) {
        this.cContext = cContext;
        this.assetList = itemList;
        }

@Override
public AssetTrackingHeaderKpiAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_asset_tracking_header_kpi, parent, false);
    return new AssetTrackingHeaderKpiAdapter.ViewHolderCustomer(view);
}

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {

        final AssetTrackingHeaderKpiModel model = assetList.get(position);
        holder.tv_asset_code.setText(model.getAtm_Code());
        holder.tv_asset_name.setText(model.getAst_Name());
        holder.tv_customer_detail.setText(model.getCus_Code()+"-"+model.getCus_Name());
        holder.tv_type.setText(model.getType());
        holder.rl_parent.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, AssetDetailActivity.class);
            intent.putExtra("AssetID",model.getAst_ID());
            intent.putExtra("SerialNo",model.getAtm_Code());
            intent.putExtra("AssetType",model.getAst_Name());
            intent.putExtra("AssetReference",model.getAah_Name());
            intent.putExtra("image",model.getAah_img());
            intent.putExtra("Planogram",model.getPlanogram());
            cContext.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return assetList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tv_asset_code,tv_asset_name,tv_customer_detail,tv_type;
        RelativeLayout rl_parent;
        ImageView ivCheck;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tv_asset_code = itemView.findViewById(R.id.tv_asset_code);
            tv_asset_name = itemView.findViewById(R.id.tv_asset_name);
            rl_parent = itemView.findViewById(R.id.rl_parent);
            ivCheck = itemView.findViewById(R.id.iv_selectAll);
            tv_customer_detail = itemView.findViewById(R.id.tv_customer_detail);
            tv_type = itemView.findViewById(R.id.tv_type);
            rl_parent = itemView.findViewById(R.id.rl_parent);

        }
    }
    public void updateList(ArrayList<AssetTrackingHeaderKpiModel> list){
        assetList = list;
        notifyDataSetChanged();

    }

}