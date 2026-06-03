package com.product.sfa.inventory.V2VTRANSFER.TransferOut;

import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutDataModel;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class TranOutReconfirmAdapter extends RecyclerView.Adapter<TranOutReconfirmAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<TransferOutDataModel> transferOutDataModels;
    com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutListener onClicklistener;


    public TranOutReconfirmAdapter(Context cContext, ArrayList<TransferOutDataModel> transferOutDataModels){
        this.cContext=cContext;
        this.transferOutDataModels = transferOutDataModels;
        this.onClicklistener = (TransferOutListener) cContext;
        ItemsUOMTableAdapter.init(cContext);

    }

    @NonNull
    @Override
    public TranOutReconfirmAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_transfer_out_reconfirm_new, parent, false);
        return new ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull TranOutReconfirmAdapter.ViewHolderCustomer holder, int position) {
//        try
        {
        final TransferOutDataModel model= transferOutDataModels.get(position);
            Log.e("ADAPTER", "Binding item: " + model.getItemName());
        holder.tv_ItemName.setText(model.getItemName());
        holder.tv_ItemCode.setText(model.getItemCode());
        holder.tvTrnOutHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getTrnOutHUom()));
        holder.tvTrnOutLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getTrnOutLUom()));

        holder.tvConfirmHUOM.setText(ItemsUOMTableAdapter.getSingleUomName(model.getConfirmHUOM()));
        holder.tvConfirmLUOM.setText(ItemsUOMTableAdapter.getSingleUomName(model.getConfirmLUOM()));

        holder.tvHAdjUOM.setText(ItemsUOMTableAdapter.getSingleUomName(model.getAdjHUOM()));
        holder.tvLAdjUOM.setText(ItemsUOMTableAdapter.getSingleUomName(model.getAdjLUOM()));
        if(model.getTrnOutHUomQty().equals("0")){
            holder.tvTrnOutHUom.setText("-");
        }
        if(model.getTrnOutLUomQty().equals("0")){
            holder.tvTrnOutLUom.setText("-");
        }
if (model.getWeighingItem().equals("Y")){
    holder.tvTrnOutHUomQty.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getTrnOutHUomQty())));
    holder.tvTrnOutLUomQty.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getTrnOutLUomQty())));
    holder.tvConfirmHQty.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getConfirmHQty())));
    holder.tvConfirmLQty.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getConfirmLQty())));
    holder.tvHAdjQty.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getAdjHQty())));
    holder.tvLAdjQty.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getAdjLQty())));

}
else{
    holder.tvTrnOutHUomQty.setText(String.valueOf(Integer.parseInt(model.getTrnOutHUomQty())));
    holder.tvTrnOutLUomQty.setText(String.valueOf(Integer.parseInt(model.getTrnOutLUomQty())));
    holder.tvConfirmHQty.setText(String.valueOf(Integer.parseInt(model.getConfirmHQty())));
    holder.tvConfirmLQty.setText(String.valueOf(Integer.parseInt(model.getConfirmLQty())));
    holder.tvHAdjQty.setText(String.valueOf(Integer.parseInt(model.getAdjHQty())));
    holder.tvLAdjQty.setText(String.valueOf(Integer.parseInt(model.getAdjLQty())));

}

            holder.rlItemParentLayout.setBackgroundResource(R.drawable.bg_card_border);
            holder.ll_bottom_section.setBackgroundResource(R.drawable.ash_inventory_loadin_detail);

        holder.rlItemParentLayout.setOnClickListener(view -> {
//                    if(model.getIsItemAvailable().equals("Y")) {
            {
                onClicklistener.OpenPopup(position,Integer.parseInt(model.getIndex()));}
            //  }
        });
        if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("Y")){
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvSerial.setVisibility(View.GONE);


        }
        else if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("S")){
            holder.tvBatch.setVisibility(View.GONE);

            holder.tvSerial.setVisibility(View.VISIBLE);
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));

        }
        else{
            holder.tvBatch.setVisibility(View.GONE);
            holder.tvSerial.setVisibility(View.GONE);

        }
        }
//        catch (Exception ex) {
//            ex.printStackTrace();
//
//        }
    }

    @Override
    public int getItemCount() {
        return transferOutDataModels.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {


        TextView tv_ItemName, tv_ItemCode, tvTrnOutHUom, tvTrnOutLUom, tvTrnOutHUomQty, tvTrnOutLUomQty,
                tvConfirmHQty, tvConfirmLQty,tvConfirmHUOM, tvConfirmLUOM, tvHAdjQty,tvLAdjQty, tvHAdjUOM,tvLAdjUOM,tvSerial,tvBatch;
        RelativeLayout rlItemParentLayout;
LinearLayout ll_bottom_section;

        public ViewHolderCustomer(@NonNull View itemView) {

            super(itemView);

            tv_ItemName = itemView.findViewById(R.id.tv_item_name_loadin_details_adapter);
            tv_ItemCode = itemView.findViewById(R.id.tv_item_code_loadin_details_adapter);
            tvTrnOutHUom = itemView.findViewById(R.id.tv_cs_transfer_out_adapter);
            tvTrnOutLUom = itemView.findViewById(R.id.tv_pc_transfer_out_adapter);
            tvTrnOutHUomQty = itemView.findViewById(R.id.tv_cs_qty_transfer_out_adapter);
            tvTrnOutLUomQty = itemView.findViewById(R.id.tv_pc_qty_transfer_out_adapter);
            tvConfirmHQty = itemView.findViewById(R.id.tv_confirm_qty_transfer_out_adapter);
            tvConfirmLQty = itemView.findViewById(R.id.tv_confirmL_qty_transfer_out_adapter);
            tvConfirmHUOM = itemView.findViewById(R.id.tv_cs_trn_transfer_out_adapter);
            tvConfirmLUOM = itemView.findViewById(R.id.tv_pc_trn_transfer_out_adapter);
            tvHAdjQty = itemView.findViewById(R.id.tv_adj_qty_transfer_out_adapter);
            tvLAdjQty = itemView.findViewById(R.id.tv_adjL_qty_transfer_out_adapter);
            tvHAdjUOM = itemView.findViewById(R.id.tv_cs_bal_transfer_out_adapter);
            tvLAdjUOM = itemView.findViewById(R.id.tv_pc_bal_transfer_out_adapter);
            rlItemParentLayout = itemView.findViewById(R.id.rl_parent_transfer_in_adapter);
            ll_bottom_section = itemView.findViewById(R.id.ll_bottom_section);

            tvBatch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvSerial = itemView.findViewById(R.id.tv_serial_loadin_details_adapter);

        }

    }
    public void updateList(ArrayList<TransferOutDataModel> list) {
        transferOutDataModels = list;
        notifyDataSetChanged();
    }
}
