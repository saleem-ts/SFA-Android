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

import com.product.sfa.Asset.DeliverNewAsset.DelivernewAssetArraylist;
import com.product.sfa.Asset.Return.AssetReturnArrayList;
import com.product.sfa.R;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import java.util.ArrayList;

public class AHAssetReturnAdapter extends RecyclerView.Adapter<AHAssetReturnAdapter.ViewHolderItem> {
    private Context cContext;
    private ArrayList<AssetReturnArrayList> itemList;
    String isPage,id,cusid,Transid;
    LanguageManager languageManager;

    public AHAssetReturnAdapter(Context cContext, ArrayList<AssetReturnArrayList> itemList, String cusid, String Transid) {
        this.cContext = cContext;
        this.isPage = isPage;
        this.id = id;
        this.itemList = itemList;
        this.cusid = cusid;
        this.Transid = Transid;
        languageManager = new LanguageManager(cContext);
    }

    @Override
    public AHAssetReturnAdapter.ViewHolderItem onCreateViewHolder(ViewGroup parent, int viewType) {
        ItemsUOMTableAdapter.init(cContext);

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.seliver_new_asset_adapter, parent, false);
        return new AHAssetReturnAdapter.ViewHolderItem(view, cContext);

    }

    @Override
    public void onBindViewHolder(AHAssetReturnAdapter.ViewHolderItem holder, int position) {
        AssetReturnArrayList model = itemList.get(position);

        holder.tvasstcode.setText(model.getAst_Code());
        holder.tvAssetName.setText(model.getAst_Name());
        holder.tvreference.setText(model.getAah_Name());
        holder.tvDateVal.setText(model.getAdh_DispatchDate());
        String status=model.getStatus();

        holder.rl_customer_detail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                AHAssetReturnDetailFragment frag = new AHAssetReturnDetailFragment();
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
                bundle.putString("remarks",model.getArn_Remarks());
                bundle.putString("image",model.getArn_img());

                frag.setArguments(bundle);
                frag.show(((AppCompatActivity) cContext).getSupportFragmentManager(),
                        "delivernewasset");
            }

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
