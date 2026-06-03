package com.product.sfa.inventory.VanToVanTransfer.TransferOut;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.sqlite.adapter.TransferInRouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.R.drawable.batch_bg;

public class
TransferOutAdapter extends RecyclerView.Adapter<TransferOutAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<TransferOutDataModel> transfer_Out_List;
    TransferOutListener listener;
    int count;
    String transStatus;


    public TransferOutAdapter(Context cContext, ArrayList<TransferOutDataModel> frOrderList,String transStatus){
        this.cContext=cContext;
        this.transfer_Out_List=frOrderList;
        this.transStatus=transStatus;
        listener = (TransferOutListener) cContext;
        ItemsUOMTableAdapter.init(cContext);
        RouteItemsTableAdapter.init(cContext);
        TransferInRouteItemsTableAdapter.init(cContext);

    }

    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_transfer_out, parent, false);
        return new ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        try{
        final TransferOutDataModel model= transfer_Out_List.get(position);
        holder.tv_ItemName.setText(model.getItemName());
        holder.tvItemCode.setText(model.getItemCode());
        holder.tvCurrStkHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCurrStkHUom()));

        holder.tvCurrStkLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCurrStkLUom()));


        holder.tvTrnHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getTrnOutHUom()));
        holder.tvTrnLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getTrnOutLUom()));


        holder.tvBalHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getBalHUom()));
        holder.tvBalLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getBalLUom()));
        if (model.getWeighingItem().equals("Y")){
            holder.tvCurrStkHUomQty.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getCurrStkHUomQty())));
            holder.tvCurrStkLUomQty.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getCurrStkLUomQty())));
            holder.tvTrnHUomQty.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getTrnOutHUomQty())));
            holder.tvTrnLUomQty.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getTrnOutLUomQty())));
            holder.tvBalHUomQty.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getBalHUomQty())));
            holder.tvBalLUomQty.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getBalLUomQty())));
        }
        else
        {
            holder.tvCurrStkHUomQty.setText(model.getCurrStkHUomQty());
            holder.tvCurrStkLUomQty.setText(model.getCurrStkLUomQty());
            holder.tvTrnHUomQty.setText(model.getTrnOutHUomQty());
            holder.tvTrnLUomQty.setText(model.getTrnOutLUomQty());
            holder.tvBalHUomQty.setText(model.getBalHUomQty());
            holder.tvBalLUomQty.setText(model.getBalLUomQty());
        }

        count = TransferInRouteItemsTableAdapter.getItem(model.getItmId());
        if(count >0){
            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ffffff"));
            model.setIsItemAvailable("Y");

        }else {
            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ead0d0"));
            model.setIsItemAvailable("N");
        }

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

        if(model.getBalHUomQty().equals("0")){
            holder.tvBalHUom.setText("-");
        }
        if(model.getBalLUomQty().equals("0")){
            holder.tvBalLUom.setText("-");
        }

        holder.rlItemParentLayout.setOnClickListener(view -> {
                    if(model.getIsItemAvailable().equals("Y")) {
                      {
//                        listener.OpenPopup(position, Integer.parseInt(model.getIndex()));}
                        listener.OpenPopup(position, position);}
                    }
                    else{
                        Toast.makeText(cContext, "This item is not mapped to this Route", Toast.LENGTH_LONG).show();
                    }
            });

        if ((model.getSpec()).equals("Y")){
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setText(cContext.getResources().getString(R.string.batch));
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));

        }
        else if ((model.getSpec()).equals("S")){

            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setText(cContext.getResources().getString(R.string.serial));
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));

        }
        else{
            holder.tvBatch.setVisibility(View.GONE);

        }
        if (model.getWeighingItem().equals("Y")){
            if (Double.parseDouble(model.getTrnOutHUomQty()) > 0 || Double.parseDouble(model.getTrnOutLUomQty()) > 0) {
                holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ead0d0"));
            }else{
                holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ffffff"));
            }
        }
        else {

            if (Integer.parseInt(model.getTrnOutHUomQty()) > 0 || Integer.parseInt(model.getTrnOutLUomQty()) > 0) {
                holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ead0d0"));
            } else {
                holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ffffff"));
            }
        }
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
                tvTrnHUom, tvTrnLUom, tvTrnHUomQty, tvTrnLUomQty ,
                tvBalHUom, tvBalLUom , tvBalHUomQty, tvBalLUomQty,tvBatch ;
        RelativeLayout rlItemParentLayout;


        public ViewHolderCustomer(@NonNull View itemView) {

            super(itemView);
            tv_ItemName = itemView.findViewById(R.id.tv_item_name_transfer_out_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_transfer_out_adapter);
            tvCurrStkHUom = itemView.findViewById(R.id.tv_cs_transfer_out_adapter);
            tvCurrStkLUom = itemView.findViewById(R.id.tv_pc_currnt_transfer_out_adapter);
            tvCurrStkHUomQty = itemView.findViewById(R.id.tv_cs_qty_transfer_out_adapter);
            tvCurrStkLUomQty = itemView.findViewById(R.id.tv_pc_currnt_qty_transfer_out_adapter);
            tvTrnHUom = itemView.findViewById(R.id.tv_cs_trn_transfer_out_adapter);
            tvTrnLUom = itemView.findViewById(R.id.tv_pc_trn_transfer_out_adapter);
            tvTrnHUomQty = itemView.findViewById(R.id.tv_cs_trn_qty_transfer_out_adapter);
            tvTrnLUomQty = itemView.findViewById(R.id.tv_pc_trn_qty_transfer_out_adapter);
            tvBalHUom = itemView.findViewById(R.id.tv_cs_bal_transfer_out_adapter);
            tvBalLUom = itemView.findViewById(R.id.tv_pc_bal_transfer_out_adapter);
            tvBalHUomQty = itemView.findViewById(R.id.tv_cs_bal_qty_transfer_out_adapter);
            tvBalLUomQty = itemView.findViewById(R.id.tv_pc_bal_qty_transfer_out_adapter);
            rlItemParentLayout = itemView.findViewById(R.id.rl_transfer_out_adapter_parent);
            tvBatch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);


        }

    }
    public void updateList(ArrayList<TransferOutDataModel> list) {
        transfer_Out_List = list;
        notifyDataSetChanged();
    }
}


