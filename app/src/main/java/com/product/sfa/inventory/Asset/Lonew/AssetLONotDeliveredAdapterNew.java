package com.product.sfa.inventory.Asset.Lonew;


import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLoadOutArrayList;
import com.product.sfa.inventory.Asset.AssetLoadOut.NotDeliveredLoadOutFragment;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AssetLONotDeliveredAdapterNew extends RecyclerView.Adapter<AssetLONotDeliveredAdapterNew.ViewHolderCustomer> {

    private static final String TAG = "RecyclerViewAdapter";
    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }


    private Context cContext;
    private ArrayList<AssetLoadOutArrayList> transactionList;
    Animation fadeInAnimation;
    private AssetLONotProcessedFragmentNew.OnAssetLoadInActionListener actionListener;
    private FragmentManager fragmentManager;

    public AssetLONotDeliveredAdapterNew(Context cContext, ArrayList<AssetLoadOutArrayList> transactionList, FragmentManager fragmentManager, AssetLONotProcessedFragmentNew.OnAssetLoadInActionListener actionListener) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        this.actionListener = actionListener;
        this.fragmentManager = fragmentManager;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);


    }

    @Override
    public AssetLONotDeliveredAdapterNew.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.asset_loadout_not_delivered_adapter_new, parent, false);
        return new ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(AssetLONotDeliveredAdapterNew.@NonNull ViewHolderCustomer holder, int position) {
        try {

            final AssetLoadOutArrayList model = transactionList.get(position);

            holder.tvAssetSerialNo.setText(model.getAah_SerialNumber() + " | " + model.getAst_Code());
            holder.tvAssetName.setText(model.getAst_Name());
            holder.tvTime.setText(model.getCus_Code() + " - " +model.getCus_Name());
            holder.tvDateVal.setText(model.getAdh_DispatchDate());

            if (model.getStatus().equals("CF")) {
                holder.tvcf.setVisibility(View.VISIBLE);
                holder.tvcomplete.setVisibility(View.GONE);
                holder.tvpending.setVisibility(View.GONE);

            } else if (model.getStatus().equals("C")) {
                holder.tvcf.setVisibility(View.GONE);
                holder.tvpending.setVisibility(View.GONE);
                holder.tvcomplete.setVisibility(View.VISIBLE);
            } else {
                holder.tvpending.setVisibility(View.VISIBLE);
                holder.tvcf.setVisibility(View.GONE);
                holder.tvcomplete.setVisibility(View.GONE);
            }

            holder.rl_customer_detail.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (!(model.getStatus().equals("C") || model.getStatus().equals("CF"))) {

                        AssetLONotProcessedFragmentNew frag = new AssetLONotProcessedFragmentNew();
                        Bundle bundle = new Bundle();
                        bundle.putString("Ast_Code", model.getAst_Code());
                        bundle.putString("Ast_Name", model.getAst_Name());
                        bundle.putString("Cus_Code", model.getCus_Code());
                        bundle.putString("Cus_Name", model.getCus_Name());
                        bundle.putString("adh_DispatchNo", model.getAdh_DispatchNo());
                        bundle.putString("date", model.getAdh_DispatchDate());
                        bundle.putString("adh_ast_ID", model.getAdh_ast_ID());
                        bundle.putString("adhID", model.getAdh_ID());
                        bundle.putString("aah_SerialNumber", model.getAah_SerialNumber());
                        bundle.putString("atm_ID", model.getAtm_ID());
                        bundle.putString("atm_SerialNo", model.getAtm_SerialNo());
                        bundle.putString("type", "ND");

                        frag.setArguments(bundle);
                        if (actionListener != null) {
                            frag.setOnAssetLoadInActionListener(actionListener);
                        }
//                    frag.show(((AppCompatActivity) cContext).getSupportFragmentManager(),
//                            "delivernewasset");
                        FragmentTransaction transaction = fragmentManager.beginTransaction();
                        frag.show(transaction, "New_Dialog_Fragment");
//                frag.dismiss();

                    }
                }
            });


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public int getItemCount() {
        return transactionList.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvTransactionId,tvAssetName,tvAssetSerialNo;
        TextView tvDate,tvDateVal;
        TextView tvTime;
        TextView tvpending,tvcf,tvcomplete;
        ImageView ivApprovalNeeded, ivLoadInDone;
        RelativeLayout rl_customer_detail;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvTransactionId = itemView.findViewById(R.id.tv_transaction_id_laoadin_adapter);
            tvAssetName = itemView.findViewById(R.id.tv_transaction_id_name_laoadin_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_loadin_adapter);
            tvDateVal = itemView.findViewById(R.id.tv_date_Asset_loadin_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);
            tvpending = itemView.findViewById(R.id.tv_status_pill);
            tvcomplete = itemView.findViewById(R.id.tv_status_pill_complete);
            tvcf = itemView.findViewById(R.id.tv_cf_pill);

            tvAssetSerialNo = itemView.findViewById(R.id.tv_serialnumber_asset_loadin_adapter);

        }

    }

    public void updateList(ArrayList<AssetLoadOutArrayList> list) {
        transactionList = list;
        notifyDataSetChanged();

    }
}