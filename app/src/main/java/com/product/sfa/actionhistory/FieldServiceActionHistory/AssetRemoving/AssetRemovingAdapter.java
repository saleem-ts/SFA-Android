package com.product.sfa.actionhistory.FieldServiceActionHistory.AssetRemoving;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AssetAddingRequest.assetAddingRequestDetail.AhAssetAddingRequestDetailActivity;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AssetRemoving.AhAssetRemovingDetail.AhAssetRemovingDetailActivity;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class AssetRemovingAdapter extends  RecyclerView.Adapter<AssetRemovingAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<AssetRemovingDataModel> invList;

    public AssetRemovingAdapter(Context cContext, ArrayList<AssetRemovingDataModel> invList) {
        this.cContext = cContext;
        this.invList = invList;
    }


    @NonNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.asset_removal_page_adapter, parent, false);

        return new ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position) {
        final AssetRemovingDataModel model = invList.get(position);
        holder.tvAssetHeader.setText(model.getAst_Code());
        holder.tvAssetName.setText(model.getAst_Name());
        holder.tvAssetDesc.setText(model.getRsn_Name());
        holder.tvAssetReference.setText(model.getCus_Code() + " - " + model.getCus_Name());
        holder.rlParent.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, AhAssetRemovingDetailActivity.class);
            intent.putExtra("AssetType",model.getAst_Name());
            intent.putExtra("AssetReference",model.getAtm_Name());
            intent.putExtra("Reason",model.getRsn_Name());
            intent.putExtra("image",model.getArq_img());
            intent.putExtra("Remarks",model.getArq_Remarks());

            cContext.startActivity(intent);

        });
    }
    @Override
    public int getItemCount() {
        return invList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvAssetHeader,tvAssetName,tvAssetDesc,tvAssetReference;
        RelativeLayout rlParent;
        public ViewHolderCustomer(View view) {
            super(view);
            tvAssetHeader = itemView.findViewById(R.id.tv_asset_header_title);
            tvAssetName = itemView.findViewById(R.id.tv_asset_header_desc);
            tvAssetDesc = itemView.findViewById(R.id.tv_asset_header_desc1);
            tvAssetReference = itemView.findViewById(R.id.tv_asset_reference);
            rlParent = itemView.findViewById(R.id.rl_parent_asset_add);
        }
    }
    public void updateList(ArrayList<AssetRemovingDataModel> list) {
        invList = list;
        notifyDataSetChanged();

    }
}