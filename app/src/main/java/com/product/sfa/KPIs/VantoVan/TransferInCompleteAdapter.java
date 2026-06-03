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

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.inventory.VanToVanTransfer.VanToVanListener;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class TransferInCompleteAdapter extends RecyclerView.Adapter<TransferInCompleteAdapter.ViewHolderCustomer>{
    private Context cContext;
    VanToVanListener listener;
    Boolean isEditing = false;
    String Status;
    Animation fadeInAnimation;
    private ArrayList<VanTransferDataModel> TrInDetailCmpltList;

    public TransferInCompleteAdapter(Context cContext, ArrayList<VanTransferDataModel> TrInDetailCmpltList,String Status){
        this.cContext=cContext;
        this.TrInDetailCmpltList=TrInDetailCmpltList;
        //this.listener = (VanToVanListener) cContext;
        this.Status =Status;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);

    }

    @NonNull
    @NotNull
    @Override
    public TransferInCompleteAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_transfer_in_complete, parent, false);
        return new TransferInCompleteAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull TransferInCompleteAdapter.ViewHolderCustomer holder, int position) {
        final VanTransferDataModel model = TrInDetailCmpltList.get(position);
        if (model.getSpec().equals("Y")) {
            holder.tvBatch.setVisibility(View.VISIBLE);
        } else{
            holder.tvBatch.setVisibility(View.GONE);

        }
        if (model.getSpec().equals("S")) {
            holder.tvSerial.setVisibility(View.VISIBLE);
        }else {
            holder.tvSerial.setVisibility(View.GONE);
        }
        holder.tv_ItemName.setText(model.getItemName());
        holder.tvItemCode.setText(model.getItemCode());

        holder.tvTrnHUom.setText(model.getHUOMName());
        holder.tvTrnLUom.setText(model.getLUOMName());

        holder.tvTrnHUomQty.setText(model.getHQty());
        holder.tvTrnLUomQty.setText(model.getLQty());

//        int hval =(Integer.parseInt(model.getHQty())-Integer.parseInt(model.getAdjQty()));
        holder.tvAdjHUomQty.setText(model.getConfirmHQty());
//        int lval =(Integer.parseInt(model.getLQty())-Integer.parseInt(model.getLAdjQty()));
        holder.tvAdjLUomQty.setText(model.getConfirmLQty());

        holder.tvTrnCnfrmHUomQty.setText(model.getAdjQty());
        holder.tvTrnCnfrmLUomQty.setText(model.getLAdjQty());
        holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.rlItemParentLayout.startAnimation(fadeInAnimation);
                if (model.getSpec().equals("Y") || model.getSpec().equals("S")) {

                    Intent intent = new Intent(cContext, VantoVanBatchKPIActivity.class);
                    intent.putExtra("ItemCode", model.getItemCode());
                    intent.putExtra("ItemID", model.getItemID());
                    intent.putExtra("ItemName", model.getItemName());
                    intent.putExtra("index", model.getIndex());
                    intent.putExtra("spec", model.getSpec());
                    intent.putExtra("transferID", model.getTransferCode());

                    cContext.startActivity(intent);


                }

            }
        });
    }

    @Override
    public int getItemCount() {
        return TrInDetailCmpltList.size();
    }
    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tv_ItemName, tvItemCode,  tvTrnHUomQty, tvTrnLUomQty,
                tvTrnHUom, tvTrnLUom, tvTrnCnfrmHUomQty, tvTrnCnfrmLUomQty ,
                tvAdjHUomQty, tvAdjLUomQty,tvBatch,tvSerial ;
        RelativeLayout rlItemParentLayout;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);


            tv_ItemName = itemView.findViewById(R.id.tv_item_name_transfer_out_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_transfer_out_adapter);
            tvTrnHUom = itemView.findViewById(R.id.tv_cs_transfer_out_adapter);
            tvTrnLUom = itemView.findViewById(R.id.tv_pc_currnt_transfer_out_adapter);
            tvTrnHUomQty = itemView.findViewById(R.id.tv_cs_qty_transfer_out_adapter);
            tvTrnLUomQty = itemView.findViewById(R.id.tv_pc_currnt_qty_transfer_out_adapter);
            tvTrnCnfrmHUomQty = itemView.findViewById(R.id.tv_cs_trn_qty_transfer_out_adapter);
            tvTrnCnfrmLUomQty = itemView.findViewById(R.id.tv_pc_trn_qty_transfer_out_adapter);
            tvAdjHUomQty = itemView.findViewById(R.id.tv_cs_bal_qty_transfer_out_adapter);
            tvAdjLUomQty = itemView.findViewById(R.id.tv_pc_bal_qty_transfer_out_adapter);
            rlItemParentLayout = itemView.findViewById(R.id.rl_transfer_out_adapter_parent);
            tvBatch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvSerial = itemView.findViewById(R.id.tv_serial_loadin_details_adapter);


        }
    }
    public void updateList(ArrayList<VanTransferDataModel> list) {
        TrInDetailCmpltList = list;
        notifyDataSetChanged();
    }


}
