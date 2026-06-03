package com.product.sfa.inventory.Asset.AssetinVan;


import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ReadyTodeliveryAssetAdapterNew extends RecyclerView.Adapter<ReadyTodeliveryAssetAdapterNew.ViewHolderCustomer> {

    private static final String TAG = "RecyclerViewAdapter";
    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }


    private Context cContext;
    private ArrayList<AssetInvanstockDataModel> transactionList;
    Animation fadeInAnimation;




    public ReadyTodeliveryAssetAdapterNew(Context cContext, ArrayList<AssetInvanstockDataModel> transactionList) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);

    }

    @Override
    public ReadyTodeliveryAssetAdapterNew.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.asset_invan_readyto_delivere_adapter_new, parent, false);
        return new ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(ReadyTodeliveryAssetAdapterNew.@NonNull ViewHolderCustomer holder, int position) {
try {
    final AssetInvanstockDataModel model = transactionList.get(position);

    holder.tvTransactionId.setText(" | " + model.getAst_Code());
    holder.tvAssetName.setText(model.getAst_Name());
    holder.tvTime.setText(model.getCus_Code() + " - " +model.getCusname());
    holder.tvDateVal.setText(model.getCreatedDate());
    holder.tvSerial.setText(model.getAah_SerialNumber());
    if (model.getIs_cf_asset().equals("Y")) {
        holder.cfdate.setText(cContext.getResources().getString(R.string.cfto) +" "+ model.getCftodate());

        holder.tv_cf_pill.setVisibility(View.VISIBLE);
    } else {
        holder.tv_cf_pill.setVisibility(View.GONE);
        holder.cfdate.setVisibility(View.GONE);


    }

}catch (Exception e){
    e.printStackTrace();
    }



    }

    @Override
    public int getItemCount() {
        return transactionList.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvTransactionId,tvAssetName;
        TextView tvDate,tvDateVal,tvSerial;
        TextView tvTime,tv_cf_pill,cfdate;
        ImageView ivApprovalNeeded, ivLoadInDone;
        RelativeLayout rl_customer_detail;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvTransactionId = itemView.findViewById(R.id.tv_transaction_id_laoadin_adapter);
            tvAssetName = itemView.findViewById(R.id.tv_transaction_id_name_laoadin_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_loadin_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);

            tvDateVal = itemView.findViewById(R.id.tv_date_Asset_loadin_adapter);
            tvSerial = itemView.findViewById(R.id.tv_serialnumber_asset_loadin_adapter);
            cfdate = itemView.findViewById(R.id.tv_load_id_laoadin_adapter);
            tv_cf_pill = itemView.findViewById(R.id.tv_cf_pill);

        }

    }

    public void updateList(ArrayList<AssetInvanstockDataModel> list) {
        transactionList = list;
        notifyDataSetChanged();

    }
}