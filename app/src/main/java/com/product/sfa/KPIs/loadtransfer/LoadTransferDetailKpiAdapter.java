package com.product.sfa.KPIs.loadtransfer;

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
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadTransferDetailKpiAdapter extends RecyclerView.Adapter<LoadTransferDetailKpiAdapter.ViewHolderItem>{
    private Context cContext;
    private ArrayList<VanGoodStockArrayList> itemList;
    LanguageManager languageManager;
String ltd_lth_ID;

    public LoadTransferDetailKpiAdapter(Context cContext, ArrayList<VanGoodStockArrayList> itemList,String ltd_lth_ID) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.ltd_lth_ID = ltd_lth_ID;
        languageManager = new LanguageManager(cContext);

    }

    public LoadTransferDetailKpiAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ah_load_transfer_detail_gd_adapter1, parent, false);
        return new LoadTransferDetailKpiAdapter.ViewHolderItem(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(LoadTransferDetailKpiAdapter.@NonNull ViewHolderItem holder, int position) {

        final VanGoodStockArrayList model = itemList.get(position);
        holder.tvitemName.setText(model.getItemName());
        holder.tvItemCode.setText(model.getItemCode());
//        holder.tvCurrStkUomH.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCurntStkUomH()));
//        holder.tvCurrStkUomL.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCurntStkUomL()));
//        holder.tvCurrStkHQty.setText(model.getCurntStkQtyH());
//        holder.tvCurrStkLQty.setText(model.getCurntStkQtyL());
//        holder.tvBalVanUomH.setText(ItemsUOMTableAdapter.getSingleUomName(model.getBalVanUomH()));
//        holder.tvBalVanUomL.setText(ItemsUOMTableAdapter.getSingleUomName(model.getBalVanUomL()));
//        holder.tvBalVanHQty.setText(model.getBalVanHQty());
//        holder.tvBalVanLQty.setText(model.getBalVanLQty());
        holder.tvOffloadUomH.setText(model.getOffloadUomH());
        holder.tvOffloadUomL.setText(model.getOffloadUomL());
        holder.tvOffloadHQty.setText(model.getOffloadHQty());
        holder.tvOffloadLQty.setText(model.getOffloadLQty());
        String spec=model.getSpec();
        if(spec.equals("Y")){
            holder.tvbatch.setVisibility(View.VISIBLE);
            holder.tvserial.setVisibility(View.GONE);

        }else if(spec.equals("S")){
            holder.tvbatch.setVisibility(View.GONE);
            holder.tvserial.setVisibility(View.VISIBLE);

        }else{
            holder.tvserial.setVisibility(View.GONE);
            holder.tvbatch.setVisibility(View.GONE);
        }
        holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getSpec().equals("Y")) {
                    Intent intent = new Intent(cContext, LoadTransferKPIBatchActivity.class);
                    intent.putExtra("ltd_lth_ID", ltd_lth_ID);
                    intent.putExtra("ItemId", model.getItem_id());
                    intent.putExtra("ItemCode", model.getItemCode());
                    intent.putExtra("ItemName", model.getItemName());
                    cContext.startActivity(intent);
                } else if (model.getSpec().equals("S")) {
                    Intent intent = new Intent(cContext, LoadTransferKPISerialActivity.class);
                    intent.putExtra("ltd_lth_ID", ltd_lth_ID);
                    intent.putExtra("ItemId", model.getItem_id());
                    intent.putExtra("ItemCode", model.getItemCode());
                    intent.putExtra("ItemName", model.getItemName());
                    cContext.startActivity(intent);
                }
            }
        });
    }
    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvCurrStkUomH,tvCurrStkUomL, tvOffloadUomH, tvOffloadUomL, tvBalVanUomH, tvBalVanUomL,
                tvCurrStkHQty, tvCurrStkLQty, tvOffloadHQty, tvOffloadLQty, tvBalVanHQty, tvBalVanLQty,
                tvTotalQty,tv_txt,tvApprovalStatus;
        TextView tvitemName,tvItemCode,tvbatch,tvserial;

        RelativeLayout rlItemParentLayout;
        LinearLayout llVanStk;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvItemCode = itemView.findViewById(R.id.tv_item_code_Load_Transfer_good_stk_adapter);
            tvitemName = itemView.findViewById(R.id.tv_item_name_Load_Transfer_good_stk_adapter);
            tvCurrStkUomH=itemView.findViewById(R.id.tv_higher_uom_Curr_stk_Load_Transfer_good_stk_adapter);
            tvCurrStkUomL=itemView.findViewById(R.id.tv_lower_uom_Curr_stk_Load_Transfer_good_stk_adapter);
            tvCurrStkLQty =itemView.findViewById(R.id.tv_lower_uom_Curr_stk_price_Load_Transfer_good_stk_adapter);
            tvCurrStkHQty =itemView.findViewById(R.id.tv_higher_uom_Curr_stk_price_Load_Transfer_good_stk_adapter);
            tvOffloadUomH=itemView.findViewById(R.id.tv_higher_uom_Offload_Load_Transfer_good_stk_adapter);
            tvOffloadUomL=itemView.findViewById(R.id.tv_lower_uom_Offload_Load_Transfer_good_stk_adapter);
            tvOffloadLQty =itemView.findViewById(R.id.tv_lower_uom_Offload_price_Load_Transfer_good_stk_adapter);
            tvOffloadHQty =itemView.findViewById(R.id.tv_higher_uom_Offload_Load_price_Transfer_good_stk_adapter);
            tvBalVanUomH=itemView.findViewById(R.id.tv_higher_uom_bal_van_stk_Transfer_good_stk_adapter);
            tvBalVanUomL=itemView.findViewById(R.id.tv_lower_uom_bal_van_stk_Transfer_good_stk_adapter);
            tvBalVanLQty =itemView.findViewById(R.id.tv_lower_uom_bal_van_stk_price_Transfer_good_stk_adapter);
            tvBalVanHQty =itemView.findViewById(R.id.tv_higher_uom_bal_van_stk_price_Transfer_good_stk_adapter);
            tvTotalQty =itemView.findViewById(R.id.tv_total_load_transfer_good_stk_adapter);
            rlItemParentLayout = itemView.findViewById(R.id.rl_parent_Load_Transfer_good_stk_adapter);
            llVanStk = itemView.findViewById(R.id.ll_pc_load_transfer_good_stk_adapter);
            tvApprovalStatus = itemView.findViewById(R.id.tv_Rejected_load_transfer_good_stk_adapter);
            tv_txt = itemView.findViewById(R.id.tv_txt);
            tvbatch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvserial = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter1);

//            tvItemCode.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
//            tvitemName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
//            tvCurrStkHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
//            tvOffloadHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
//            tvBalVanHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
//            tvCurrStkLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
//            tvOffloadLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
//            tvBalVanLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));


        }
    }
    public void updateList(ArrayList<VanGoodStockArrayList> list) {
        itemList = list;
        notifyDataSetChanged();
    }
}
