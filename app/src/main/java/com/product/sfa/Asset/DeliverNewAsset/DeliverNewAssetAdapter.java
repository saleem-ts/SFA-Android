package com.product.sfa.Asset.DeliverNewAsset;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.Asset.Return.ReturnAssetUpdateFragment;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.DocumentUpload.StampedDocumentImgCaptureActivity;
import com.product.sfa.customer.customeroperation.salesjob.SalesJobHomeListener;
import com.product.sfa.inventory.loadtransfer.LoadTransferListener;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferAdapter;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.home.ItemAvailability.AddItemAvailabilityFragment;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class DeliverNewAssetAdapter extends RecyclerView.Adapter<DeliverNewAssetAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<DelivernewAssetArraylist> itemList;
    String isPage,id,cusid,Transid;
//    LoadTransferListener listener;
    LanguageManager languageManager;
    AssetListner listener;
    private DeliverNewAssetUpdateFragment.OnAssetLoadInActionListener actionListener;
    public DeliverNewAssetAdapter(Context cContext, ArrayList<DelivernewAssetArraylist> itemList,String cusid,String Transid,DeliverNewAssetUpdateFragment.OnAssetLoadInActionListener actionListener) {
        this.cContext = cContext;
        this.isPage = isPage;
        this.id = id;
        this.itemList = itemList;
        this.cusid = cusid;
        this.Transid = Transid;
        this.actionListener = actionListener;
        listener = (AssetListner) cContext;
//        listener = (LoadTransferListener) cContext;
        languageManager = new LanguageManager(cContext);
    }

    @Override
    public DeliverNewAssetAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemsUOMTableAdapter.init(cContext);

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.seliver_new_asset_adapter, parent, false);
        return new DeliverNewAssetAdapter.ViewHolderItem(view, cContext);


    }

    @Override
    public void onBindViewHolder(ViewHolderItem holder, int position) {

        DelivernewAssetArraylist model = itemList.get(position);

        holder.tvasstcode.setText(model.getAah_SerialNumber()+" | "+model.getAst_Code());
        holder.tvAssetName.setText(model.getAst_Name());
        holder.tvreference.setText(model.getAah_Name());
        holder.tvDateVal.setText(model.getAdh_DispatchDate());
        String status=model.getAdh_DeliveryStatus();
        if(status.equals("DR"))
        {
            holder.ivApprovalNeeded.setVisibility(View.VISIBLE);
            holder.iv_menu.setVisibility(View.GONE);
            holder.tv_status.setVisibility(View.GONE);

        }
//        else{
//            holder.ivApprovalNeeded.setVisibility(View.GONE);
//            holder.iv_menu.setVisibility(View.VISIBLE);
//        }
       else if(model.getStatus().equals("ND")){
            holder.ivApprovalNeeded.setVisibility(View.GONE);
            holder.iv_menu.setVisibility(View.GONE);
            holder.tv_status.setText(model.getStatus());

        }
        else{
            holder.ivApprovalNeeded.setVisibility(View.GONE);
            holder.iv_menu.setVisibility(View.VISIBLE);
            holder.tv_status.setVisibility(View.GONE);
        }

        holder.rl_customer_detail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(status.equals("DR"))
                {

                }
                else
                    {
                    DeliverNewAssetUpdateFragment frag = new DeliverNewAssetUpdateFragment();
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
                bundle.putString("aah_SerialNumber",model.getAah_SerialNumber());

                frag.setArguments(bundle);
                        if (actionListener != null) {
                            frag.setOnAssetLoadInActionListener(actionListener);
                        }
                frag.show(((AppCompatActivity) cContext).getSupportFragmentManager(),
                        "delivernewasset");
            }
        }
        });


        holder.iv_menu.setOnClickListener(v -> {
         //   holder.iv_menu.startAnimation(fadeInAnimation);

            PopupMenu menuObject = new PopupMenu(cContext, v);
//            CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(model.getCusId());

           {

                    menuObject.inflate(R.menu.menu_price_update);
               menuObject.getMenu().findItem(R.id.print).setVisible(false);

           }



            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                @Override
                public boolean onMenuItemClick(MenuItem item) {
                    switch ((item.getItemId())) {
                        case R.id.markasnd:
                            listener.markAsND( model.getAdh_DispatchNo());
                            return true;

                    }
                    return true;
                }
            });
            menuObject.show();

        });

    }

    @Override
    public int getItemCount() {
        return itemList.size();    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvasstcode,tvAssetName,tv_status;
        TextView tvDate,tvDateVal;
        TextView tvreference;
        ImageView ivApprovalNeeded, ivLoadInDone,iv_menu;
        RelativeLayout rl_customer_detail;
        public ViewHolderItem(View view, Context cContext) {
            super(view);
            tvasstcode = itemView.findViewById(R.id.tv_transaction_id_laoadin_adapter);
            tvAssetName = itemView.findViewById(R.id.tv_transaction_id_name_laoadin_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_loadin_adapter);
            tvreference = itemView.findViewById(R.id.tv_time_loadin_adapter);
            tv_status = itemView.findViewById(R.id.tv_status);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);
            ivApprovalNeeded = itemView.findViewById(R.id.iv_approve_loadin_adapter);
            iv_menu = itemView.findViewById(R.id.iv_menu);
            ivLoadInDone = itemView.findViewById(R.id.iv_done_loadin_adapter);
            tvDateVal = itemView.findViewById(R.id.tv_req_Date);
        }
    }
}
