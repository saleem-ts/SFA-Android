package com.product.sfa.Asset.Return;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.Asset.DeliverNewAsset.DeliverNewAssetUpdateFragment;
import com.product.sfa.R;
import com.product.sfa.inventory.Asset.AssetLoadInFragment;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AssetReturnAdapter extends RecyclerView.Adapter<AssetReturnAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<AssetReturnArrayList> itemList;
    String isPage,id,cusid,Transid;
//    LoadTransferListener listener;
    LanguageManager languageManager;
    private ReturnAssetUpdateFragment.OnAssetLoadInActionListener actionListener;

    public AssetReturnAdapter(Context cContext, ArrayList<AssetReturnArrayList> itemList, String cusid, String Transid,ReturnAssetUpdateFragment.OnAssetLoadInActionListener actionListener) {
        this.cContext = cContext;
        this.isPage = isPage;
        this.id = id;
        this.itemList = itemList;
        this.cusid = cusid;
        this.Transid = Transid;
        this.actionListener = actionListener;
//        listener = (LoadTransferListener) cContext;
        languageManager = new LanguageManager(cContext);
    }

    @Override
    public AssetReturnAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemsUOMTableAdapter.init(cContext);

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.asset_return_adapter, parent, false);
        return new AssetReturnAdapter.ViewHolderItem(view, cContext);


    }

    @Override
    public void onBindViewHolder(ViewHolderItem holder, int position) {

        AssetReturnArrayList model = itemList.get(position);

        holder.tvasstcode.setText(model.getAst_Code());
        holder.tvAssetName.setText(model.getAst_Name());
        holder.tvreference.setText(model.getAah_Name());
        holder.tvDateVal.setText(model.getAdh_DispatchDate());
        holder.tv_transaction_id.setText(model.getAdh_DispatchNo());
        String status=model.getStatus();
        if(status.equals("DR"))
        {
            holder.ivApprovalNeeded.setVisibility(View.VISIBLE);
        }else{
            holder.ivApprovalNeeded.setVisibility(View.GONE);

        }
        holder.rl_customer_detail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(status.equals("DR"))
                {

                }else{
                    ReturnAssetUpdateFragment frag = new ReturnAssetUpdateFragment();
                Bundle bundle = new Bundle();
                bundle.putString("asset_code", model.getAst_Code());
                bundle.putString("asst_name", model.getAst_Name());
                bundle.putString("refere_name", model.getAah_Name());
                bundle.putString("req_date", model.getAdh_DispatchDate());
                bundle.putString("dispatchno", model.getAdh_DispatchNo());
                bundle.putString("ast_id", model.getArn_ast_ID());
                bundle.putString("cusid", cusid);
                bundle.putString("transid", Transid);
                bundle.putString("adhID",model.getArn_ID());
                    frag.setArguments(bundle);
                    if (actionListener != null) {
                        frag.setOnAssetLoadInActionListener(actionListener);
                    }

                frag.show(((AppCompatActivity) cContext).getSupportFragmentManager(),
                        "delivernewasset");
            }}
        });
    }

    @Override
    public int getItemCount() {
        return itemList.size();    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvasstcode,tvAssetName,tv_transaction_id;
        TextView tvDate,tvDateVal;
        TextView tvreference;
        ImageView ivApprovalNeeded, ivLoadInDone;
        RelativeLayout rl_customer_detail;
        public ViewHolderItem(View view, Context cContext) {
            super(view);
            tvasstcode = itemView.findViewById(R.id.tv_transaction_id_laoadin_adapter);
            tv_transaction_id = itemView.findViewById(R.id.tv_transaction_id);
            tvAssetName = itemView.findViewById(R.id.tv_transaction_id_name_laoadin_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_loadin_adapter);
            tvreference = itemView.findViewById(R.id.tv_time_loadin_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);
            ivApprovalNeeded = itemView.findViewById(R.id.iv_approve_loadin_adapter);
            ivLoadInDone = itemView.findViewById(R.id.iv_done_loadin_adapter);
            tvDateVal = itemView.findViewById(R.id.tv_req_Date);
        }
    }
}
