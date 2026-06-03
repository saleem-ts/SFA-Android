package com.product.sfa.inventory.V2VTRANSFER.TransferOut;

import android.content.Context;
import android.graphics.Color;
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

import java.util.ArrayList;
import java.util.Locale;

public class
VanToVanApprovalAdapter extends RecyclerView.Adapter<VanToVanApprovalAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<TransferOutDataModel> transfer_Out_List;
    com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutListener listener;
    int count;


    public VanToVanApprovalAdapter(Context cContext, ArrayList<TransferOutDataModel> frOrderList){
        this.cContext=cContext;
        this.transfer_Out_List=frOrderList;
        listener = (TransferOutListener) cContext;

    }


    @Override
    public ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_transfer_out_new, parent, false);
        return new ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(ViewHolderCustomer holder, int position) {
        try{
            final TransferOutDataModel model= transfer_Out_List.get(position);
            holder.tv_ItemName.setText(model.getItemName());
            holder.tvItemCode.setText(model.getItemCode());
            holder.tvCurrStkHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCurrStkHUom()));

            holder.tvCurrStkLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCurrStkLUom()));
            holder.tvCurrStkLUomQty.setText(model.getCurrStkLUomQty());

            holder.tvTrnHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getTrnOutHUom()));
            holder.tvTrnLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getTrnOutLUom()));

            holder.tvTrnLUomQty.setText(model.getTrnOutLUomQty());

            holder.tvTrnHUom1.setText(ItemsUOMTableAdapter.getSingleUomName(model.getTrnOutHUom()));
            holder.tvTrnLUom1.setText(ItemsUOMTableAdapter.getSingleUomName(model.getTrnOutLUom()));
            if (model.getWeighingItem().equals("Y")){
                holder.tvTrnHUomQty1.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",(Double.parseDouble(model.getTrnOutAHUomQty()))));
                holder.tvTrnLUomQty1.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",(Double.parseDouble(model.getTrnOutALUomQty()))));
                holder.tvCurrStkHUomQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",(Double.parseDouble(model.getCurrStkHUomQty()))));
                holder.tvBalHUomQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",(Double.parseDouble(model.getBalHUomQty()))));
                holder.tvTrnHUomQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",(Double.parseDouble(model.getTrnOutHUomQty()))));
            }
            else{
                holder.tvTrnHUomQty.setText(model.getTrnOutHUomQty());
                holder.tvTrnHUomQty1.setText(model.getTrnOutAHUomQty());
                holder.tvTrnLUomQty1.setText(model.getTrnOutALUomQty());
                holder.tvCurrStkHUomQty.setText(model.getCurrStkHUomQty());
                holder.tvBalHUomQty.setText(model.getBalHUomQty());
            }

            holder.tvBalHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getBalHUom()));
            holder.tvBalLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getBalLUom()));
            holder.tvBalLUomQty.setText(model.getBalLUomQty());

//        count = TransferInRouteItemsTableAdapter.getItem(model.getItmId());
//        if(count >0){
//            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#f4f4f4"));
//            model.setIsItemAvailable("Y");
//
//        }else {
//            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ead0d0"));
//            model.setIsItemAvailable("N");
//        }

            if(model.getCurrStkHUomQty().equals("0")){
                holder.tvCurrStkHUom.setText("-");
            }
            if(model.getCurrStkLUomQty().equals("0")){
                holder.tvCurrStkLUom.setText("-");
            }

            if(model.getTrnOutHUomQty().equals("0")){
                holder.tvTrnHUom.setText("-");
            }
            if(model.getTrnOutLUomQty().equals("0")){
                holder.tvTrnLUom.setText("-");
            }
            if(model.getTrnOutAHUomQty().equals("0")){
                holder.tvTrnHUom1.setText("-");
            }
            if(model.getTrnOutALUomQty().equals("0")){
                holder.tvTrnLUom1.setText("-");
            }

            if(model.getBalHUomQty().equals("0")){
                holder.tvBalHUom.setText("-");
            }
            if(model.getBalLUomQty().equals("0")){
                holder.tvBalLUom.setText("-");
            }
            if (model.getApproval_status().equals("A")) {
                holder.tv_txt.setVisibility(View.VISIBLE);
                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.item_transfer_approved));
                holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
                holder.ll_bottom_section.setBackgroundResource(R.drawable.cardborder_bottomstraight_green);

            }
            else if(model.getApproval_status().equals("R")) {
                holder.tv_txt.setVisibility(View.VISIBLE);
                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.item_transfer_rejected));
                holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
                holder.ll_bottom_section.setBackgroundResource(R.drawable.cardborder_bottomstraight_red);
            }
            else {
                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                holder.tv_txt.setVisibility(View.VISIBLE);
                holder.ll_bottom_section.setBackgroundResource(R.drawable.cardborder_bottomstraight);

            }
            if (model.getSpec().equals("Y")){
                holder.tv_Batch.setVisibility(View.VISIBLE);
                holder.tv_Serial.setVisibility(View.GONE);
            }else  if (model.getSpec().equals("S")){
                holder.tv_Serial.setVisibility(View.VISIBLE);
                holder.tv_Batch.setVisibility(View.GONE);
            }
            else{
                holder.tv_Batch.setVisibility(View.GONE);
                holder.tv_Serial.setVisibility(View.GONE);
            }

            holder.rlItemParentLayout.setOnClickListener(view -> {
                //    if(model.getIsItemAvailable().equals("Y")) {
                listener.OpenPopup(position, Integer.parseInt(model.getIndex()));
                //  }
            });


//        if (Integer.parseInt(model.getTrnOutHUomQty()) > 0 || Integer.parseInt(model.getTrnOutLUomQty()) > 0) {
//            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ead0d0"));
//        }else{
//            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#f4f4f4"));
//        }

        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }

    @Override
    public int getItemCount() {
        return transfer_Out_List.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tv_ItemName, tvItemCode, tvCurrStkHUom, tvCurrStkLUom, tvCurrStkHUomQty, tvCurrStkLUomQty,
                tvTrnHUom, tvTrnLUom, tvTrnHUomQty, tvTrnLUomQty ,tvTrnHUom1, tvTrnLUom1, tvTrnHUomQty1, tvTrnLUomQty1 ,
                tvBalHUom, tvBalLUom , tvBalHUomQty, tvBalLUomQty ,tvApprovalStatus,tv_txt,tv_Batch,tv_Serial;
        RelativeLayout rlItemParentLayout;
        LinearLayout ll_bottom_section;


        public ViewHolderCustomer( View itemView) {

            super(itemView);
            tv_ItemName = itemView.findViewById(R.id.tv_item_name_Load_Transfer_good_stk_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_Load_Transfer_good_stk_adapter);
            tvCurrStkHUom = itemView.findViewById(R.id.tv_cs_transfer_out_adapter);
            tvCurrStkLUom = itemView.findViewById(R.id.tv_pc_currnt_transfer_out_adapter);
            tvCurrStkHUomQty = itemView.findViewById(R.id.tv_cs_qty_transfer_out_adapter);
            tvCurrStkLUomQty = itemView.findViewById(R.id.tv_pc_currnt_qty_transfer_out_adapter);
            tvTrnHUom = itemView.findViewById(R.id.tv_cs_trn_transfer_out_adapter);
            tvTrnLUom = itemView.findViewById(R.id.tv_pc_trn_transfer_out_adapter);
            tvTrnHUomQty = itemView.findViewById(R.id.tv_cs_trn_qty_transfer_out_adapter);
            tvTrnLUomQty = itemView.findViewById(R.id.tv_pc_trn_qty_transfer_out_adapter);
            tvTrnHUom1 = itemView.findViewById(R.id.tv_cs_trn_transfer_out_adapter1);
            tvTrnLUom1 = itemView.findViewById(R.id.tv_pc_trn_transfer_out_adapter1);
            tvTrnHUomQty1 = itemView.findViewById(R.id.tv_cs_trn_qty_transfer_out_adapter1);
            tvTrnLUomQty1 = itemView.findViewById(R.id.tv_pc_trn_qty_transfer_out_adapter1);
            tvBalHUom = itemView.findViewById(R.id.tv_cs_bal_transfer_out_adapter);
            tvBalLUom = itemView.findViewById(R.id.tv_pc_bal_transfer_out_adapter);
            tvBalHUomQty = itemView.findViewById(R.id.tv_cs_bal_qty_transfer_out_adapter);
            tvBalLUomQty = itemView.findViewById(R.id.tv_pc_bal_qty_transfer_out_adapter);
            rlItemParentLayout = itemView.findViewById(R.id.rl_transfer_out_adapter_parent);
            tvApprovalStatus = itemView.findViewById(R.id.tv_status_stk_adapter);
            tv_txt = itemView.findViewById(R.id.tv_txt);
            tv_Batch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tv_Serial = itemView.findViewById(R.id.tv_serial_loadin_details_adapter);
            ll_bottom_section = itemView.findViewById(R.id.ll_bottom_section);


        }

    }
    public void updateList(ArrayList<TransferOutDataModel> list) {
        transfer_Out_List = list;
        notifyDataSetChanged();
    }
}


