package com.product.sfa.actionhistory.VanToVanTransfer.TransferOutAH;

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
import com.product.sfa.actionhistory.VanToVanTransfer.serial.TransferOutAHSerialActivity;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class TranOutReconfirmAHAdapter extends RecyclerView.Adapter<TranOutReconfirmAHAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<TransferOutDataModel> transferOutDataModels;
    Animation fadeInAnimation;
    String transStatus,transferID;

    public TranOutReconfirmAHAdapter(Context cContext, ArrayList<TransferOutDataModel> transferOutDataModels,String transStatus,String transferID){
        this.cContext=cContext;
        this.transferOutDataModels = transferOutDataModels;
        ItemsUOMTableAdapter.init(cContext);
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
        this.transStatus = transStatus;
        this.transferID = transferID;
    }

    @NonNull
    @Override
    public TranOutReconfirmAHAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_transfer_out_reconfirm, parent, false);
        return new TranOutReconfirmAHAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull TranOutReconfirmAHAdapter.ViewHolderCustomer holder, int position) {

        final TransferOutDataModel model= transferOutDataModels.get(position);
        holder.tv_ItemName.setText(model.getItemName());
        holder.tv_ItemCode.setText(model.getItemCode());
        holder.tvTrnOutHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getTrnOutHUom()));
        holder.tvTrnOutHUomQty.setText(model.getTrnOutHUomQty());
        holder.tvTrnOutLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getTrnOutLUom()));
        holder.tvTrnOutLUomQty.setText(model.getTrnOutLUomQty());
        holder.tvConfirmHUOM.setText(ItemsUOMTableAdapter.getSingleUomName(model.getConfirmHUOM()));
        holder.tvConfirmLUOM.setText(ItemsUOMTableAdapter.getSingleUomName(model.getConfirmLUOM()));
        holder.tvConfirmHQty.setText(model.getConfirmHQty());
        holder.tvConfirmLQty.setText(model.getConfirmLQty());
        holder.tvHAdjUOM.setText(ItemsUOMTableAdapter.getSingleUomName(model.getAdjHUOM()));
        holder.tvLAdjUOM.setText(ItemsUOMTableAdapter.getSingleUomName(model.getAdjLUOM()));
        holder.tvHAdjQty.setText(model.getAdjHQty());
        holder.tvLAdjQty.setText(model.getAdjLQty());
        if(model.getTrnOutHUomQty().equals("0")){
            holder.tvTrnOutHUom.setText("-");
        }
        if(model.getTrnOutLUomQty().equals("0")){
            holder.tvTrnOutLUom.setText("-");
        }
         if(model.getConfirmHQty().equals("0")){
            holder.tvConfirmHUOM.setText("-");
        }
        if(model.getConfirmLQty().equals("0")){
            holder.tvConfirmLUOM.setText("-");
        }
         if(model.getAdjHQty().equals("0")){
            holder.tvHAdjUOM.setText("-");
        }
        if(model.getAdjLQty().equals("0")){
            holder.tvLAdjUOM.setText("-");
        }
        if (model.getSpec().equals("Y"))
        {
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
            holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
            holder.tvBatch.setText(R.string.batch);
        }
        else if(model.getSpec().equals("S")){
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
            holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
            holder.tvBatch.setText(R.string.serial);
        }
        else{

            holder.tvBatch.setVisibility(View.GONE);
        }
        holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.rlItemParentLayout.startAnimation(fadeInAnimation);
                if (model.getSpec().equals("Y")) {

                    Intent intent = new Intent(cContext, TransferOutAHBatchActivity.class);
                    intent.putExtra("ItemCode", model.getItemCode());
                    intent.putExtra("ItemID", model.getItmId());
                    intent.putExtra("ItemName", model.getItemName());
                    intent.putExtra("currHQty", model.getConfirmHQty());
                    intent.putExtra("currLQty", model.getConfirmLQty());
                    intent.putExtra("currHUom", model.getConfirmHUOM());
                    intent.putExtra("currLUom", model.getConfirmLUOM());
                    intent.putExtra("balHQty", model.getBalHUomQty());
                    intent.putExtra("balLQty", model.getBalLUomQty());
                    intent.putExtra("balHUom", model.getBalHUom());
                    intent.putExtra("balLUom", model.getBalLUom());
                    intent.putExtra("index", model.getIndex());
                    intent.putExtra("transferID",transferID);
//                    intent.putExtra("transDate", "");
                    intent.putExtra("transStatus",transStatus);
//                    intent.putExtra("routeName","");

                    cContext.startActivity(intent);



                }
else    if (model.getSpec().equals("S")) {

                    Intent intent = new Intent(cContext, TransferOutAHSerialActivity.class);
                    intent.putExtra("ItemCode", model.getItemCode());
                    intent.putExtra("ItemID", model.getItmId());
                    intent.putExtra("ItemName", model.getItemName());

                    intent.putExtra("currHQty", model.getConfirmHQty());
                    intent.putExtra("currLQty", model.getConfirmLQty());
                    intent.putExtra("currHUom", model.getConfirmHUOM());
                    intent.putExtra("currLUom", model.getConfirmLUOM());
                    intent.putExtra("balHQty", model.getBalHUomQty());
                    intent.putExtra("balLQty", model.getBalLUomQty());
                    intent.putExtra("balHUom", model.getBalHUom());
                    intent.putExtra("balLUom", model.getBalLUom());
                    intent.putExtra("index", model.getIndex());
                    intent.putExtra("transferID",transferID);
//                    intent.putExtra("transDate", "");
                    intent.putExtra("transStatus",transStatus);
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
                tvConfirmHQty, tvConfirmLQty, tvHAdjQty,tvLAdjQty,tvBatch,tvConfirmHUOM,tvConfirmLUOM,tvHAdjUOM,tvLAdjUOM;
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
            tvConfirmHUOM = itemView.findViewById(R.id.tv_cs_trn_transfer_out_adapter);
            tvConfirmLUOM = itemView.findViewById(R.id.tv_pc_trn_transfer_out_adapter);
            tvHAdjUOM = itemView.findViewById(R.id.tv_cs_bal_transfer_out_adapter);
            tvLAdjUOM = itemView.findViewById(R.id.tv_pc_bal_transfer_out_adapter);

        }

    }
    public void updateList(ArrayList<TransferOutDataModel> list) {
        transferOutDataModels = list;
        notifyDataSetChanged();
    }
}
