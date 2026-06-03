package com.product.sfa.inventory.VanToVanTransfer.TransferIn;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TRINBatch.BatchListner;
import com.product.sfa.inventory.VanToVanTransfer.VanToVanListener;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class TransferInCompleteAHAdapter extends RecyclerView.Adapter<TransferInCompleteAHAdapter.ViewHolderCustomer>{


    private Context cContext;
    VanToVanListener listener;
    Boolean isEditing = false;
    String Status;
    private ArrayList<VanTransferDataModel> TrInDetailCmpltList;
    BatchListner listenerBatch;

    public TransferInCompleteAHAdapter(Context cContext, ArrayList<VanTransferDataModel> TrInDetailCmpltList,String Status){
        // public TransferInCompleteAdapter(Context cContext, ArrayList<VanTransferDataModel> TrInDetailCmpltList){
        this.cContext=cContext;
        this.TrInDetailCmpltList=TrInDetailCmpltList;
        this.listenerBatch = (BatchListner) cContext;
        this.Status =Status;

    }

    @NonNull
    @Override
    public TransferInCompleteAHAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_transfer_in_complete, parent, false);
        return new TransferInCompleteAHAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull TransferInCompleteAHAdapter.ViewHolderCustomer holder, int position) {
        final VanTransferDataModel model = TrInDetailCmpltList.get(position);
        holder.tv_ItemName.setText(model.getItemName());
        holder.tvItemCode.setText(model.getItemCode());

        holder.tvTrnHUom.setText(model.getHUOMName());
        holder.tvTrnLUom.setText(model.getLUOMName());

        holder.tvTrnHUomQty.setText(model.getHQty());
        holder.tvTrnLUomQty.setText(model.getLQty());

        holder.tvTrnCnfrmHUom.setText(model.getConfirmHUOM());
        holder.tvTrnCnfrmLUom.setText(model.getConfirmLUOM());
        holder.tvTrnCnfrmHUomQty.setText(model.getCsQty());
        holder.tvTrnCnfrmLUomQty.setText(model.getPcQty());

        holder.tvAdjHUom.setText(model.getAdjHUOM());
        holder.tvAdjLUom.setText(model.getAdjLUOM());

        holder.tvAdjHUomQty.setText(model.getAdjQty());
        holder.tvAdjLUomQty.setText(model.getLAdjQty());
        if(model.getHQty().equals("0")){
            holder.tvTrnHUom.setText("-");
        }
        if(model.getLQty().equals("0")){
            holder.tvTrnLUom.setText("-");
        }
        if(model.getCsQty().equals("0")){
            holder.tvTrnCnfrmHUom.setText("-");
        }
        if(model.getPcQty().equals("0")){
            holder.tvTrnCnfrmLUom.setText("-");
        }
        if(model.getAdjQty().equals("0")){
            holder.tvAdjHUom.setText("-");
        }
        if(model.getLAdjQty().equals("0")){
            holder.tvAdjLUom.setText("-");
        }
        holder.rlItemParentLayout.setOnClickListener(view -> {
//                    if(model.getIsItemAvailable().equals("Y")) {
            {
                listenerBatch.onBatchClick(model.getIndex());}
            //  }
        });
        if (RouteItemsTableAdapter.getSpec(model.getItemID()).equals("Y")  ) {
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setText("Batch");
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));

        }
        else if (RouteItemsTableAdapter.getSpec(model.getItemID()).equals("S")){
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setText("Serial");
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));

        }
        else{
            holder.tvBatch.setVisibility(View.GONE);

        }

    }

    @Override
    public int getItemCount() {


        return TrInDetailCmpltList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tv_ItemName, tvItemCode,  tvTrnHUomQty, tvTrnLUomQty,
                tvTrnHUom, tvTrnLUom, tvTrnCnfrmHUomQty, tvTrnCnfrmLUomQty ,tvTrnCnfrmHUom, tvTrnCnfrmLUom ,
                tvAdjHUomQty, tvAdjLUomQty,tvAdjHUom, tvAdjLUom,tvBatch ;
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
            tvTrnCnfrmHUom = itemView.findViewById(R.id.tv_cs_trn_transfer_out_adapter);
            tvTrnCnfrmLUom = itemView.findViewById(R.id.tv_pc_trn_transfer_out_adapter);

            tvAdjHUom = itemView.findViewById(R.id.tv_cs_bal_transfer_out_adapter);
            tvAdjLUom = itemView.findViewById(R.id.tv_pc_bal_transfer_out_adapter);


        }
    }
    public void updateList(ArrayList<VanTransferDataModel> list) {
        TrInDetailCmpltList = list;
        notifyDataSetChanged();
    }
}