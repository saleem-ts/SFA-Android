package com.product.sfa.KPIs.VantoVan;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.VanToVanTransfer.batch.TransferOutAHBatchActivity;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class TransferOutReconfirmAdapter extends RecyclerView.Adapter<TransferOutReconfirmAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<TransferOutDataModel> transferOutDataModels;
    Animation fadeInAnimation;
    String transferID,transStatus;
    public TransferOutReconfirmAdapter(Context cContext, ArrayList<TransferOutDataModel> transferOutDataModels,String transferID,String transStatus){
        this.cContext=cContext;
        this.transferOutDataModels = transferOutDataModels;
        ItemsUOMTableAdapter.init(cContext);
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
        this.transferID = transferID;
        this.transStatus = transStatus;
    }


    @NonNull
    @NotNull
    @Override
    public TransferOutReconfirmAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_transfer_out_reconfirm, parent, false);
        return new TransferOutReconfirmAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull TransferOutReconfirmAdapter.ViewHolderCustomer holder, int position) {

        final TransferOutDataModel model = transferOutDataModels.get(position);
        holder.tv_ItemName.setText(model.getItemName());
        holder.tv_ItemCode.setText(model.getItemCode());
//        holder.tvTrnOutHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getTrnOutHUom()));
        holder.tvTrnOutHUom.setText(model.getTrnOutHUom());
        holder.tvTrnOutHUomQty.setText(model.getTrnOutHUomQty());
        holder.tvTrnOutLUom.setText(model.getTrnOutLUom());
        holder.tvTrnOutLUomQty.setText(model.getTrnOutLUomQty());
        holder.tvConfirmHQty.setText(model.getConfirmHQty());
        holder.tvConfirmLQty.setText(model.getConfirmLQty());
        holder.tvHAdjQty.setText(model.getAdjHQty());
        holder.tvLAdjQty.setText(model.getAdjLQty());
        if (model.getTrnOutHUomQty().equals("0")) {
            holder.tvTrnOutHUom.setText("-");
        }
        if (model.getTrnOutLUomQty().equals("0")) {
            holder.tvTrnOutLUom.setText("-");
        }
        if (model.getSpec().equals("Y")) {
            holder.tvBatch.setVisibility(View.VISIBLE);
        }else {
            holder.tvBatch.setVisibility(View.GONE);
        }
        if (model.getSpec().equals("S")) {
            holder.tvSerial.setVisibility(View.VISIBLE);
        } else {
            holder.tvSerial.setVisibility(View.GONE);
        }


        holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.rlItemParentLayout.startAnimation(fadeInAnimation);
                if (model.getSpec().equals("Y") || model.getSpec().equals("S")) {

                    Intent intent = new Intent(cContext, VantoVanBatchKPIActivity.class);
                    intent.putExtra("ItemCode", model.getItemCode());
                    intent.putExtra("ItemID", model.getItmId());
                    intent.putExtra("ItemName", model.getItemName());
                    intent.putExtra("currHQty", model.getCurrStkHUomQty());
                    intent.putExtra("currLQty", model.getCurrStkLUomQty());
                    intent.putExtra("currHUom", model.getCurrStkHUom());
                    intent.putExtra("currLUom", model.getCurrStkLUom());
                    intent.putExtra("currHQty", model.getConfirmHQty());
                    intent.putExtra("currLQty", model.getConfirmLQty());
                    intent.putExtra("currHUom", model.getTrnOutHUom());
                    intent.putExtra("currLUom", model.getTrnOutLUom());
                    intent.putExtra("balHQty", model.getBalHUomQty());
                    intent.putExtra("balLQty", model.getBalLUomQty());
                    intent.putExtra("balHUom", model.getBalHUom());
                    intent.putExtra("balLUom", model.getBalLUom());
                    intent.putExtra("index", model.getIndex());
                    intent.putExtra("spec", model.getSpec());
                    intent.putExtra("transferID", transferID);
//                    intent.putExtra("transDate", "");
                    intent.putExtra("transStatus", transStatus);
//                    intent.putExtra("routeName","");

                    cContext.startActivity(intent);


                }

            }
        });
    }

    @Override
    public int getItemCount() {
        return transferOutDataModels.size();
    }
    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tv_ItemName, tv_ItemCode, tvTrnOutHUom, tvTrnOutLUom, tvTrnOutHUomQty, tvTrnOutLUomQty,
                tvConfirmHQty, tvConfirmLQty, tvHAdjQty,tvLAdjQty,tvBatch,tvSerial;
        RelativeLayout rlItemParentLayout;


        public ViewHolderCustomer(@NonNull View itemView) {

            super(itemView);

            tv_ItemName = itemView.findViewById(R.id.tv_item_name_transfer_out_adapter);
            tv_ItemCode = itemView.findViewById(R.id.tv_item_code_transfer_out_adapter);
            tvTrnOutHUom = itemView.findViewById(R.id.tv_cs_transfer_out_adapter);
            tvTrnOutLUom = itemView.findViewById(R.id.tv_pc_transfer_out_adapter);
            tvTrnOutHUomQty = itemView.findViewById(R.id.tv_cs_qty_transfer_out_adapter);
            tvTrnOutLUomQty = itemView.findViewById(R.id.tv_pc_qty_transfer_out_adapter);
            tvConfirmHQty = itemView.findViewById(R.id.tv_confirm_qty_transfer_out_adapter);
            tvConfirmLQty = itemView.findViewById(R.id.tv_confirmL_qty_transfer_out_adapter);
            tvHAdjQty = itemView.findViewById(R.id.tv_adj_qty_transfer_out_adapter);
            tvLAdjQty = itemView.findViewById(R.id.tv_adjL_qty_transfer_out_adapter);
            rlItemParentLayout = itemView.findViewById(R.id.rl_transfer_out_reconfirm_adapter_parent);
            tvBatch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvSerial = itemView.findViewById(R.id.tv_serial_loadin_details_adapter);

        }

    }
    public void updateList(ArrayList<TransferOutDataModel> list) {
        transferOutDataModels = list;
        notifyDataSetChanged();
    }
}
