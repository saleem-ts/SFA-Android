package com.product.sfa.actionhistory.FieldServiceActionHistory.AssetAddingRequest;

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
import com.product.sfa.actionhistory.FieldServiceActionHistory.AssetAddingRequest.AssetAddingRequestDataModel;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AssetAddingRequest.assetAddingRequestDetail.AhAssetAddingRequestDetailActivity;
import com.product.sfa.completedCreditnote.CompleteCreditnoteDetail.CompleteCreditNoteDetailedActivity;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class AssetAddingRequestAdapter extends  RecyclerView.Adapter<AssetAddingRequestAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<AssetAddingRequestDataModel> credList;

    public AssetAddingRequestAdapter(Context cContext, ArrayList<AssetAddingRequestDataModel> credList) {
        this.cContext = cContext;
        this.credList = credList;
    }


    @NonNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.assetaddingrequestadapter, parent, false);

        return new ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position) {
        final AssetAddingRequestDataModel model = credList.get(position);
        holder.tvAssetHeader.setText(model.getAst_Code());
        holder.tvAssetName.setText(model.getAst_Name());
        holder.tvAssetDesc.setText(model.getRsn_Name());
        holder.tvAssetReference.setText(model.getCus_Code() + " - " + model.getCus_Name());

        holder.rlParent.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, AhAssetAddingRequestDetailActivity.class);
            intent.putExtra("AssetType",model.getAst_Name());
            intent.putExtra("AssetReference",model.getAah_Name());
            intent.putExtra("Reason",model.getRsn_Name());
            intent.putExtra("image",model.getAah_img());
            intent.putExtra("Remarks",model.getAah_Remarks());





            cContext.startActivity(intent);

        });

    }

    @Override
    public int getItemCount() {

        return credList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvAssetHeader,tvAssetName,tvAssetDesc,tvAssetReference;
        RelativeLayout rlParent;
        public ViewHolderCustomer(View itemView) {
            super(itemView);
            tvAssetHeader = itemView.findViewById(R.id.tv_asset_header_title);
            tvAssetName = itemView.findViewById(R.id.tv_asset_header_desc);
            tvAssetDesc = itemView.findViewById(R.id.tv_asset_header_desc1);
            tvAssetReference = itemView.findViewById(R.id.tv_asset_reference);
            rlParent = itemView.findViewById(R.id.rl_parent_asset_add);
        }
    }
    public void updateList(ArrayList<AssetAddingRequestDataModel> list) {
        credList = list;
        notifyDataSetChanged();

    }
}

