package com.product.sfa.lmd.action_history.AHDelivery;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.lmd.action_history.AHDelivery.batch.AHDeliveryBatchActivity;
import com.product.sfa.lmd.action_history.AHDelivery.serial.AHDeliverySerialActivity;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.DeliveryDetailsDataModel;

import net.cachapa.expandablelayout.ExpandableLayout;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHDeliveryDetailAdapter extends  RecyclerView.Adapter<AHDeliveryDetailAdapter.ViewHolderItem> {
    private static final String TAG = "RecyclerViewAdapter";
    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }

    View view;
    private Context cContext;
    private ArrayList<DeliveryDetailsDataModel> item_list;
    private ExpandableLayout expandableLayout;

    public AHDeliveryDetailAdapter(Context cContext, ArrayList<DeliveryDetailsDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;

    }

    public AHDeliveryDetailAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_ah_delivery_detail, parent, false);
        return new AHDeliveryDetailAdapter.ViewHolderItem(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(AHDeliveryDetailAdapter.@NonNull ViewHolderItem holder, int position) {

        final DeliveryDetailsDataModel model = item_list.get(position);

        holder.item_name.setText(model.getItm_name());
        holder.tvItemCode.setText(model.getItemCode());
        holder.tvLiHQty.setText(model.getHQty());
        holder.tvliHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getHUOM()));
        if(model.getLQty().equals("0.000") || model.getLQty().equals("0")){
            holder.tvLiLQty.setVisibility(View.INVISIBLE);
            holder.tvAdjLQty.setVisibility(View.INVISIBLE);
            holder.tvFinLQty.setVisibility(View.INVISIBLE);
        }
        else {
            holder.tvLiLQty.setVisibility(View.VISIBLE);
            holder.tvAdjLQty.setVisibility(View.VISIBLE);
            holder.tvFinLQty.setVisibility(View.VISIBLE);
        }
        holder.tvLiLQty.setText(model.getLQty());
        holder.tvliLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getLUOM()));

        if(model.getHQty().equals("0")){
            holder.tvliHUom.setText("-");
        }

        if(model.getLQty().equals("0")){
            holder.tvliLUom.setText("-");
        }


        holder.tvAdjHQty.setText(model.getAdjHQty());
        holder.tvadjHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getAdjHUOM()));
        holder.tvAdjLQty.setText(model.getAdjLQty());
        holder.tvadjLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getAdjLUOM()));

        if(model.getAdjHQty().equals("0")){
            holder.tvadjHUom.setText("-");
        }

        if(model.getAdjLQty().equals("0")){
            holder.tvadjLUom.setText("-");
        }


        holder.tvFinHQty.setText(model.getFinalHQty());
        holder.tvfinHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getFinalHUOM()));
        holder.tvFinLQty.setText(model.getFinalLQty());
        holder.tvfinLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getFinalLUOM()));

        if(model.getFinalHQty().equals("0")){
            holder.tvfinHUom.setText("-");
        }

        if(model.getFinalLQty().equals("0")){
            holder.tvfinLUom.setText("-");
        }

        holder.tvType.setText(model.getTrans_type());

        holder.tvLineTotal.setText(model.getLineTotal());
        if (model.getSpec().equals("Y")) {

            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setText(cContext.getResources().getString(R.string.batch));
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));

        }
        else if(model.getSpec().equals("S")){
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setText(cContext.getResources().getString(R.string.serial));
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
        }
        else {

            holder.tvBatch.setVisibility(View.GONE);

        }
        holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    if (model.getSpec().equals("Y")) {
                        Intent intent = new Intent(cContext, AHDeliveryBatchActivity.class);
                        intent.putExtra("ItemId", model.getItem_id());
                        intent.putExtra("ItemCode", model.getItemCode());
                        intent.putExtra("ItemName", model.getItm_name());
                        intent.putExtra("dspId",model.getDsd_dsp_ID());
                        intent.putExtra("reqUom", model.getFinalHUOM());
                        intent.putExtra("reqLowerUom", model.getFinalLUOM());
                        intent.putExtra("reqLowerQty", model.getFinalLQty());
                        intent.putExtra("reqQty", model.getFinalHQty());
                        intent.putExtra("weighing", model.getWeighingItem());
                        intent.putExtra("frompage", "ah");

                        ((AHDeliveryDetailActivity) cContext).startActivityForResult(intent, 1);
                    }
                    else if(model.getSpec().equals("S")) {
                        Intent intent = new Intent(cContext, AHDeliverySerialActivity.class);
                        intent.putExtra("ItemId", model.getItem_id());
                        intent.putExtra("ItemCode", model.getItemCode());
                        intent.putExtra("ItemName", model.getItm_name());
                        intent.putExtra("dspId",model.getDsd_dsp_ID());
                        intent.putExtra("reqUom", model.getFinalHUOM());
                        intent.putExtra("reqLowerUom", model.getFinalLUOM());
                        intent.putExtra("reqLowerQty", model.getFinalLQty());
                        intent.putExtra("reqQty", model.getFinalHQty());
                        intent.putExtra("frompage", "ah");

                        ((AHDeliveryDetailActivity) cContext).startActivityForResult(intent, 1);

                }


            }
        });


    }

    @Override
    public int getItemViewType(int position) {
        return getViewType();
    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView item_name,tvLineTotal,tvType,tvItemCode,tvBatch;
        RelativeLayout rlItemParentLayout;
        TextView tvLiHQty,tvLiLQty,tvAdjHQty,tvAdjLQty,tvFinHQty,tvFinLQty,tvliHUom,tvliLUom,tvadjHUom,tvadjLUom,tvfinHUom,tvfinLUom;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);
            item_name = itemView.findViewById(R.id.tv_item_name_load_in_details_adapter);
            tvBatch = itemView.findViewById(R.id.tv_batch_loadin_details_adapter);
            tvLineTotal = itemView.findViewById(R.id.tv_line_total_dispatch_detail);
            tvLiHQty = itemView.findViewById(R.id.tv_cs_sys_load_in_details_adapter);
            tvLiLQty = itemView.findViewById(R.id.tv_pc_qty_load_in_details_adapter);
            tvAdjHQty = itemView.findViewById(R.id.tv_higher_adj_qty_load_in_details_adapter);
            tvAdjLQty = itemView.findViewById(R.id.tv_lower_adj_qty_load_in_details_adapter);
            tvFinHQty = itemView.findViewById(R.id.tv_higher_li_qty_load_in_details_adapter);
            tvFinLQty = itemView.findViewById(R.id.tv_lower_Li_qty_load_in_details_adapter);
            tvType = itemView.findViewById(R.id.tv_trans_type_load_in_details_adapter);
            tvliHUom = itemView.findViewById(R.id.tv_cs_load_in_details_adapter);
            tvliLUom = itemView.findViewById(R.id.tv_pc_load_in_details_adapter);

            tvadjHUom = itemView.findViewById(R.id.tv_higher_adj_load_in_details_adapter);
            tvadjLUom = itemView.findViewById(R.id.tv_lower_adj_load_in_details_adapter);

            tvfinHUom = itemView.findViewById(R.id.tv_higher_li_load_in_details_adapter);
            tvfinLUom = itemView.findViewById(R.id.tv_lower_Li_load_in_details_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_loadin_details_adapter);
            rlItemParentLayout = itemView.findViewById(R.id.rl_load_in_details);
        }


    }

    public void updateList(ArrayList<DeliveryDetailsDataModel> list) {
        item_list = list;
        notifyDataSetChanged();

    }
}
