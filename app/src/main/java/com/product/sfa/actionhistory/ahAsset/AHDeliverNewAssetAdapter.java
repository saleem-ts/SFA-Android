package com.product.sfa.actionhistory.ahAsset;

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
import com.product.sfa.Asset.DeliverNewAsset.DelivernewAssetArraylist;
import com.product.sfa.R;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHDeliverNewAssetAdapter extends RecyclerView.Adapter<AHDeliverNewAssetAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<DelivernewAssetArraylist> itemList;
    String isPage,id,cusid,Transid;
//    LoadTransferListener listener;
    LanguageManager languageManager;

    public AHDeliverNewAssetAdapter(Context cContext, ArrayList<DelivernewAssetArraylist> itemList, String cusid, String Transid) {
        this.cContext = cContext;
        this.isPage = isPage;
        this.id = id;
        this.itemList = itemList;
        this.cusid = cusid;
        this.Transid = Transid;
//        listener = (LoadTransferListener) cContext;
        languageManager = new LanguageManager(cContext);
    }

    @Override
    public AHDeliverNewAssetAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemsUOMTableAdapter.init(cContext);

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.seliver_new_asset_adapter, parent, false);
        return new AHDeliverNewAssetAdapter.ViewHolderItem(view, cContext);


    }

    @Override
    public void onBindViewHolder(ViewHolderItem holder, int position) {

        DelivernewAssetArraylist model = itemList.get(position);

        holder.tvasstcode.setText(model.getAst_Code());
        holder.tvAssetName.setText(model.getAst_Name());
        holder.tvreference.setText(model.getAah_Name());
        holder.tvDateVal.setText(model.getAdh_DispatchDate());
        String status=model.getAdh_DeliveryStatus();
        if(status.equals("DR"))
        {
            holder.ivApprovalNeeded.setVisibility(View.VISIBLE);
        }else{
            holder.ivApprovalNeeded.setVisibility(View.GONE);

        }
        holder.rl_customer_detail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    AHDeliverNewAssetUpdateFragment frag = new AHDeliverNewAssetUpdateFragment();
                Bundle bundle = new Bundle();
                bundle.putString("asset_code", model.getAst_Code());
                bundle.putString("asst_name", model.getAst_Name());
                bundle.putString("refere_name", model.getAah_Name());
                bundle.putString("req_date", model.getAdh_DispatchDate());
                bundle.putString("dispatchno", model.getAdh_DispatchNo());
                bundle.putString("ast_id", model.getAst_id());
                bundle.putString("cusid", cusid);
                bundle.putString("transid", Transid);
                bundle.putString("adhID",model.getAdh_ID());
                bundle.putString("remarks",model.getRemarks());
                bundle.putString("image",model.getAssetimage());

                frag.setArguments(bundle);
                frag.show(((AppCompatActivity) cContext).getSupportFragmentManager(),
                        "delivernewasset");
            }
//        }
        });
    }

    @Override
    public int getItemCount() {
        return itemList.size();    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvasstcode,tvAssetName;
        TextView tvDate,tvDateVal;
        TextView tvreference;
        ImageView ivApprovalNeeded, ivLoadInDone;
        RelativeLayout rl_customer_detail;
        public ViewHolderItem(View view, Context cContext) {
            super(view);
            tvasstcode = itemView.findViewById(R.id.tv_transaction_id_laoadin_adapter);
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
