package com.product.sfa.lmd.action_history.AHReturn;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.lmd.customer.customeroperation.Return.ReturnDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHReturnDetailAdapter extends RecyclerView.Adapter<AHReturnDetailAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<ReturnDataModel> returnList;
    String isType,cusId,isPage,status,requestId;
    public AHReturnDetailAdapter(Context cContext, ArrayList<ReturnDataModel> returnBatchList,String isType,String cusId,String isPage,String status,String requestId){
        this.cContext=cContext;
        this.returnList=returnBatchList;
        this.isType=isType;
        this.cusId=cusId;
        this.isPage=isPage;
        this.status=status;
        this.requestId=requestId;
    }
    @Override
    public AHReturnDetailAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_return_detail_ah, parent, false);
        return new AHReturnDetailAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(AHReturnDetailAdapter.ViewHolderCustomer holder, int position) {
        final ReturnDataModel model= returnList.get(position);
        holder.tvItemCode.setText(model.getItemCode());
        holder.tvItemName.setText(model.getItemName());
//        holder.tvItemDesc.setText(model.getItemDesc());
        holder.tvReqHigherQty.setText(model.getReq_h_qty());
        holder.tvReqHUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getReq_h_uom_name()));
        holder.tvReqLowerQty.setText(model.getReq_l_qty());
        holder.tvReqLUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getReq_l_uom_name()));
        holder.tvRetHigherQty.setText(model.getRet_h_qty());
        holder.tvRetHUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getReq_h_uom_name()));
//        holder.tvRetHUom.setText(model.getRet_h_uom_name());
        holder.tvRetLowerQty.setText(model.getRet_l_qty());
        holder.tvRetLUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getReq_l_uom_name()));
//        holder.tvRetLUom.setText(model.getRet_l_uom_name());
//        holder.tvAdjLowerQty.setText(model.getAdj_l_qty());
//        holder.tvAdjLUom.setText(model.getAdj_l_uom_name());
//        if(model.getReq_l_qty().equals("0") || model.getReq_l_qty().contains("0.000") || model.getReq_l_qty().equals("") || model.getReq_l_qty().contains("0.00")){
//            holder.llLowerUom.setVisibility(View.GONE);
//        }
//        else {
            holder.llLowerUom.setVisibility(View.VISIBLE);
//        }

        holder.rl_parent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getIsBatch().equals("Y")){
                    if (LoginSharedPref.getRotLoadOutEdit().equals("Y")) {
                        Intent intent = new Intent(cContext, AHReturnBatchActivity.class);
                        intent.putExtra("ItemId", model.getItemId());
                        intent.putExtra("ItemCode", model.getItemCode());
                        intent.putExtra("ItemName", model.getItemName());
                        intent.putExtra("ItemDesc", model.getItemDesc());
                        intent.putExtra("reqUom", model.getReq_h_uom_name());
                        intent.putExtra("reqQty", model.getRet_h_qty());
                        intent.putExtra("reqLUom", model.getReq_l_uom_name());
                        intent.putExtra("reqLQty", model.getRet_l_qty());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId", requestId);
                        intent.putExtra("page", "R");
                        cContext.startActivity(intent);
                    }
                }else if (model.getIsBatch().equals("S")){
                    if (LoginSharedPref.getRotLoadOutEdit().equals("Y")) {
                        Intent intent = new Intent(cContext, AHReturnSerialActivity.class);
                        intent.putExtra("itemId", model.getItemId());
                        intent.putExtra("ItemCode", model.getItemCode());
                        intent.putExtra("ItemName", model.getItemName());
                        intent.putExtra("ItemDesc", model.getItemDesc());
                        intent.putExtra("reqUom", model.getReq_h_uom_name());
                        intent.putExtra("reqQty", model.getRet_h_qty());
                        intent.putExtra("reqLUom", model.getReq_l_uom_name());
                        intent.putExtra("reqLQty", model.getRet_l_qty());
                        intent.putExtra("Index", String.valueOf(position));
                        intent.putExtra("dspId", requestId);
                        intent.putExtra("status", model.getStatus());
                        intent.putExtra("lineNumber", model.getLineNumber());
                        cContext.startActivity(intent);
                    }
                }
                else if (model.getIsBatch().equals("N")){

                }
            }
        });

        if (model.getIsBatch().equals("Y")){
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
            holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
            holder.tvBatch.setText(R.string.batch);

        }
        else if (model.getIsBatch().equals("S")){
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
            holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
            holder.tvBatch.setText(R.string.serial);
        }
        else{
            holder.tvBatch.setVisibility(View.GONE);

        }

        holder.tvApprovalStatus.setVisibility(View.GONE);
        holder.tvRemark.setVisibility(View.GONE);
        holder.tvAdjHUom.setVisibility(View.GONE);
        holder.tvAdjHigherQty.setVisibility(View.GONE);
        holder.tvAdjLUom.setVisibility(View.GONE);
        holder.tvAdjLowerQty.setVisibility(View.GONE);

    }

    @Override
    public int getItemCount() {
        return returnList.size();
    }
    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        RelativeLayout rl_parent;
        LinearLayout llLowerUom;
        TextView tvItemCode,tvItemDesc, tvItemName, tvBatch, tvSerial,tvReqHigherQty,tvReqLowerQty,tvReqHUom,tvReqLUom,tvAdjHigherQty,tvAdjLowerQty,tvAdjHUom,tvAdjLUom,
                tvRetHigherQty,tvRetLowerQty,tvRetHUom,tvRetLUom,tvExcessQty,tvApprovalStatus,tvRemark;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            rl_parent= itemView.findViewById(R.id.rl_return_details);
            tvItemName = itemView.findViewById(R.id.tv_item_code_loadin_details_adapter);
            tvItemDesc = itemView.findViewById(R.id.tv_item_name_load_in_details_adapter);
            tvBatch = itemView.findViewById(R.id.tv_batch_loadin_details_adapter);
            tvSerial = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvReqHUom = itemView.findViewById(R.id.tv_cs_load_in_details_adapter);
            tvReqHigherQty = itemView.findViewById(R.id.tv_cs_sys_load_in_details_adapter);
            tvReqLUom = itemView.findViewById(R.id.tv_pc_load_in_details_adapter);
            tvReqLowerQty = itemView.findViewById(R.id.tv_pc_qty_load_in_details_adapter);
            tvAdjHUom = itemView.findViewById(R.id.tv_higher_adj_load_in_details_adapter);
            tvAdjHigherQty = itemView.findViewById(R.id.tv_higher_adj_qty_load_in_details_adapter);
            tvAdjLUom = itemView.findViewById(R.id.tv_lower_adj_load_in_details_adapter);
            tvAdjLowerQty = itemView.findViewById(R.id.tv_lower_adj_qty_load_in_details_adapter);
            tvRetHUom = itemView.findViewById(R.id.tv_higher_li_load_in_details_adapter);
            tvRetHigherQty = itemView.findViewById(R.id.tv_higher_li_qty_load_in_details_adapter);
            tvRetLUom = itemView.findViewById(R.id.tv_lower_Li_load_in_details_adapter);
            tvRetLowerQty = itemView.findViewById(R.id.tv_lower_Li_qty_load_in_details_adapter);
            llLowerUom = itemView.findViewById(R.id.ll_lower_load_out_good_stk_adapter);
            tvExcessQty = itemView.findViewById(R.id.tv_line_total_dispatch_detail);
            tvApprovalStatus = itemView.findViewById(R.id.tv_approval_status);
            tvRemark = itemView.findViewById(R.id.tv_approval_remark);
            tvItemCode = itemView.findViewById(R.id.tv_item_code);
        }
    }
    public void updateList(ArrayList<ReturnDataModel> list) {
        returnList = list;
        notifyDataSetChanged();

    }
}
