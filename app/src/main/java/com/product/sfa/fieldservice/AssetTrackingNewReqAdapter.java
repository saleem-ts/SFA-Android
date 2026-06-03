package com.product.sfa.fieldservice;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.fieldservice.assettracking.assettrackingdetail.AssetTrackingDetailActivity;
import com.product.sfa.fieldservice.assettracking.assettrackingheader.AssetTrackingHeaderModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AssetTrackingNewReqAdapter extends  RecyclerView.Adapter<AssetTrackingNewReqAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<AssetTrackingHeaderModel> itemList;
    String customerId;
    String transaction_id;

    public AssetTrackingNewReqAdapter(Context cContext, ArrayList<AssetTrackingHeaderModel> itemList,String customerId, String transaction_id) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.customerId = customerId;
        this.transaction_id = transaction_id;
    }

    @Override
    public AssetTrackingNewReqAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_asset_tracking_header, parent, false);
        return new AssetTrackingNewReqAdapter.ViewHolderCustomer(view);
    }
    @Override
    public void onBindViewHolder(@NonNull AssetTrackingNewReqAdapter.ViewHolderCustomer holder, int position) {


        final AssetTrackingHeaderModel model = itemList.get(position);

        holder.AssetHeaderDetail.setText(model.getSerAssetCode());
        holder.AssetHeaderDesc.setText(model.getSerAssetName());
        holder.AssetRefer.setText(model.getSerAssetRefer());

        holder.rlParent.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, AssetTrackingDetailActivity.class);
            intent.putExtra("customer_id", customerId);
            intent.putExtra("customerId", customerId );
            intent.putExtra("transaction_id", transaction_id );
            intent.putExtra("id", "" );
            intent.putExtra("assetUniqueId", model.getAst_unique_id());
            intent.putExtra("page", "addedRequest" );
            cContext.startActivity(intent);

        });

    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView AssetRefer,AssetHeaderDetail,AssetHeaderDesc;
        RelativeLayout rlParent;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            AssetHeaderDetail = itemView.findViewById(R.id.tv_asset_header_title);
            AssetHeaderDesc = itemView.findViewById(R.id.tv_asset_header_desc);
            AssetRefer = itemView.findViewById(R.id.tv_asset_reference);
            rlParent = itemView.findViewById(R.id.rl_parent);



        }
    }
    public void updateList(ArrayList<AssetTrackingHeaderModel> list){
        itemList = list;
        notifyDataSetChanged();

    }

}