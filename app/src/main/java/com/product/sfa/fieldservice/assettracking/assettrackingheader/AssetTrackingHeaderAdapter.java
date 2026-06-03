package com.product.sfa.fieldservice.assettracking.assettrackingheader;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.merchandising.coolertracking.CoolerTrackingActivity;
import com.product.sfa.merchandising.coolertracking.CoolersArrayList;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.List;

public class AssetTrackingHeaderAdapter extends  RecyclerView.Adapter<AssetTrackingHeaderAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<AssetTrackingHeaderModel> itemList;
    List<CoolersArrayList> coolersArrayLists;
    String customerId;
    String transaction_id;
    String alreadyDone;
    String cus_code;
    String cus_name;
    Animation fadeInAnimation;

    int dbCount;

    public AssetTrackingHeaderAdapter(Context cContext, ArrayList<AssetTrackingHeaderModel> itemList, String customerId, String transaction_id, int dbCount, String cus_code, String cus_name) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.customerId = customerId;
        this.transaction_id = transaction_id;
        this.dbCount = dbCount;
        this.alreadyDone = alreadyDone;
        this.coolersArrayLists = coolersArrayLists;
        this.cus_code = cus_code;
        this.cus_name = cus_name;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);

    }

    @Override
    public AssetTrackingHeaderAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_asset_tracking_header, parent, false);
        return new AssetTrackingHeaderAdapter.ViewHolderCustomer(view);
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {


        final AssetTrackingHeaderModel model = itemList.get(position);

        holder.AssetHeaderDetail.setText(model.getSerAssetID());
        holder.AssetHeaderDesc.setText(model.getSerAssetCode());
        holder.AssetRefer.setText(model.getSerAssetName());
        if (model.getAlreadyDone().equals("Y")) {
            holder.ivCheck.setVisibility(View.VISIBLE);

            // holder.ivDelete.setImageDrawable(context.getResources().getDrawable(R.drawable.cancel));
        } else {
            holder.ivCheck.setVisibility(View.GONE);

        }


        holder.rl_parent.setOnClickListener(view -> {
            holder.rl_parent.startAnimation(fadeInAnimation);

            Intent intent = new Intent(cContext, CoolerTrackingActivity.class);
            intent.putExtra("customer_id", customerId);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("cooler_id", model.getAst_ID());
            intent.putExtra("currentPhotoPath", "");
            intent.putExtra("alreadyDone", model.getAlreadyDone());
            intent.putExtra("fromPage", "customerOperation");
            intent.putExtra("clt_id", model.getId());
            intent.putExtra("asc_ID", model.getSerAssetCode());
            intent.putExtra("customer_code",cus_code);
            intent.putExtra("customer_name", cus_name);
            intent.putExtra("asset_master_id", model.getAssetMasterId());
            cContext.startActivity(intent);

        });
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView AssetRefer,AssetHeaderDetail,AssetHeaderDesc;
        RelativeLayout rl_parent;
        ImageView ivCheck;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            AssetHeaderDetail = itemView.findViewById(R.id.tv_asset_header_title);
            AssetHeaderDesc = itemView.findViewById(R.id.tv_asset_header_desc);
            rl_parent = itemView.findViewById(R.id.rl_parent);
            ivCheck = itemView.findViewById(R.id.iv_order_request_checked);
            AssetRefer = itemView.findViewById(R.id.tv_asset_reference);


        }
    }
    public void updateList(ArrayList<AssetTrackingHeaderModel> list){
        itemList = list;
        notifyDataSetChanged();

    }

    }