package com.product.sfa.actionhistory.loadtransfer.gdheader.gddetails;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.loadtransfer.badheader.bddetails.AHBadSerialLoadtransferActivty;
import com.product.sfa.actionhistory.loadtransfer.badheader.bddetails.AHLoadTransferBadReturnDetailBatchActivity;
import com.product.sfa.actionhistory.loadtransfer.badheader.bddetails.AhLoadTransferBadDetailsActivity;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchActivity;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferActivity;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AhLoadTransferDetailGdAdapter extends RecyclerView.Adapter<AhLoadTransferDetailGdAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<VanGoodStockArrayList> itemList;
    String id,page;


    public AhLoadTransferDetailGdAdapter(Context cContext, ArrayList<VanGoodStockArrayList> itemList,String id,String page) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.page = page;
        this.id = id;
        ItemsUOMTableAdapter.init(cContext);

    }

    public AhLoadTransferDetailGdAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ah_load_transfer_detail_gd_adapter, parent, false);
        return new AhLoadTransferDetailGdAdapter.ViewHolderItem(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(AhLoadTransferDetailGdAdapter.@NonNull ViewHolderItem holder, int position) {

        VanGoodStockArrayList model = itemList.get(position);

        holder.tvitemName.setText(model.getItemName());
        holder.tvItemCode.setText(model.getItemCode());
        holder.tvCurrStkUomH.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCurntStkUomH()));
        holder.tvCurrStkUomL.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCurntStkUomL()));
        holder.tvCurrStkHQty.setText(model.getCurntStkQtyH());
        holder.tvCurrStkLQty.setText(model.getCurntStkQtyL());
        holder.tvBalVanUomH.setText(ItemsUOMTableAdapter.getSingleUomName(model.getBalVanUomH()));
        holder.tvBalVanUomL.setText(ItemsUOMTableAdapter.getSingleUomName(model.getBalVanUomL()));
        holder.tvBalVanHQty.setText(model.getBalVanHQty());
        holder.tvBalVanLQty.setText(model.getBalVanLQty());
        holder.tvOffloadUomH.setText(ItemsUOMTableAdapter.getSingleUomName(model.getOffloadUomH()));
        holder.tvOffloadUomL.setText(ItemsUOMTableAdapter.getSingleUomName(model.getOffloadUomL()));
        holder.tvOffloadHQty.setText(model.getOffloadHQty());
        holder.tvOffloadLQty.setText(model.getOffloadLQty());

        holder.tvTotalQty.setVisibility(View.GONE);
        holder.llVanStk.setVisibility(View.GONE);
        holder.tvApprovalStatus.setVisibility(View.GONE);
        holder.tv_txt.setVisibility(View.GONE);
        if (model.getSpec().equals("Y")) {
            holder.tvbatch.setVisibility(View.VISIBLE);
        }else if (model.getSpec().equals("S")) {
            holder.tvbatch.setVisibility(View.VISIBLE);
            holder.tvbatch.setText(cContext.getResources().getString(R.string.serial));
            holder.tvbatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
        }
        else {
            holder.tvbatch.setVisibility(View.GONE);
//                    holder.tvItemCode.setText(model.getItemCode());
        }
        if (Double.parseDouble(model.getOffloadHQty()) > 0 || Double.parseDouble(model.getOffloadLQty()) > 0) {
            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ead0d0"));
        }else{
            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ffffff"));
        }
        holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    if (model.getSpec().equals("Y")) {
                        if(page.equals("GD"))
                        {
                            Intent intent = new Intent(cContext, AHLoadTransferDetailBatchActivity.class);
                        intent.putExtra("ItemId", model.getItem_id());
                        intent.putExtra("ItemCode", model.getItemCode());
                        intent.putExtra("ItemName", model.getItemName());
                        intent.putExtra("curntUomH", model.getCurntStkUomH());
                        intent.putExtra("curntUomL", model.getCurntStkUomL());
                        intent.putExtra("curntUomHQty", model.getCurntStkQtyH());
                        intent.putExtra("curntUomLQty", model.getCurntStkQtyL());
                        intent.putExtra("currentTotal", model.getTotalQty());
                        intent.putExtra("offloadUomH", model.getOffloadUomH());
                        intent.putExtra("offloadUomL", model.getOffloadUomL());
                        intent.putExtra("offloadHQty", model.getOffloadHQty());
                        intent.putExtra("offloadLQty", model.getOffloadLQty());
                        intent.putExtra("ExpVanStkUomH", model.getBalVanUomH());
                        intent.putExtra("ExpVanStkUomL", model.getBalVanUomL());
                        intent.putExtra("ExpVanStkHQty", model.getBalVanHQty());
                        intent.putExtra("ExpVanStkLQty", model.getBalVanLQty());
                        intent.putExtra("offloadLQty", model.getOffloadLQty());
                        intent.putExtra("headerid", id);
                        intent.putExtra("index", String.valueOf(model.getIndex()));
                        intent.putExtra("pos", String.valueOf(position));
                            intent.putExtra("spec", model.getSpec());

                        ((AhLoadTransferGdDetailActivity) cContext).startActivityForResult(intent, 1);
                        // cContext.startActivity(intent);
                    } else
                        {
                            Intent intent = new Intent(cContext, AHLoadTransferBadReturnDetailBatchActivity.class);
                            intent.putExtra("ItemId", model.getItem_id());
                            intent.putExtra("ItemCode", model.getItemCode());
                            intent.putExtra("ItemName", model.getItemName());
                            intent.putExtra("curntUomH", model.getCurntStkUomH());
                            intent.putExtra("curntUomL", model.getCurntStkUomL());
                            intent.putExtra("curntUomHQty", model.getCurntStkQtyH());
                            intent.putExtra("curntUomLQty", model.getCurntStkQtyL());
                            intent.putExtra("currentTotal", model.getTotalQty());
                            intent.putExtra("offloadUomH", model.getOffloadUomH());
                            intent.putExtra("offloadUomL", model.getOffloadUomL());
                            intent.putExtra("offloadHQty", model.getOffloadHQty());
                            intent.putExtra("offloadLQty", model.getOffloadLQty());
                            intent.putExtra("ExpVanStkUomH", model.getBalVanUomH());
                            intent.putExtra("ExpVanStkUomL", model.getBalVanUomL());
                            intent.putExtra("ExpVanStkHQty", model.getBalVanHQty());
                            intent.putExtra("ExpVanStkLQty", model.getBalVanLQty());
                            intent.putExtra("offloadLQty", model.getOffloadLQty());
                            intent.putExtra("headerid", id);
                            intent.putExtra("index", String.valueOf(model.getIndex()));
                            intent.putExtra("pos", String.valueOf(position));
                            intent.putExtra("spec", model.getSpec());

                            ((AhLoadTransferBadDetailsActivity) cContext).startActivityForResult(intent, 1);
                        }}
                        else  if (model.getSpec().equals("S")) {
                            if(page.equals("GD"))
                            {
                                Intent intent = new Intent(cContext, AhLoadtransferSerialActivity.class);
                                intent.putExtra("ItemId", model.getItem_id());
                                intent.putExtra("ItemCode", model.getItemCode());
                                intent.putExtra("ItemName", model.getItemName());
                                intent.putExtra("curntUomH", model.getCurntStkUomH());
                                intent.putExtra("curntUomL", model.getCurntStkUomL());
                                intent.putExtra("curntUomHQty", model.getCurntStkQtyH());
                                intent.putExtra("curntUomLQty", model.getCurntStkQtyL());
                                intent.putExtra("currentTotal", model.getTotalQty());
                                intent.putExtra("offloadUomH", model.getOffloadUomH());
                                intent.putExtra("offloadUomL", model.getOffloadUomL());
                                intent.putExtra("offloadHQty", model.getOffloadHQty());
                                intent.putExtra("offloadLQty", model.getOffloadLQty());
                                intent.putExtra("ExpVanStkUomH", model.getBalVanUomH());
                                intent.putExtra("ExpVanStkUomL", model.getBalVanUomL());
                                intent.putExtra("ExpVanStkHQty", model.getBalVanHQty());
                                intent.putExtra("ExpVanStkLQty", model.getBalVanLQty());
                                intent.putExtra("offloadLQty", model.getOffloadLQty());
                                intent.putExtra("headerid", id);
                                intent.putExtra("index", String.valueOf(model.getIndex()));
                                intent.putExtra("pos", String.valueOf(position));
                                intent.putExtra("spec", model.getSpec());

                                ((AhLoadTransferGdDetailActivity) cContext).startActivityForResult(intent, 1);
                                // cContext.startActivity(intent);
                            }
                        else
                        {
                            Intent intent = new Intent(cContext, AHBadSerialLoadtransferActivty.class);
                            intent.putExtra("ItemId", model.getItem_id());
                            intent.putExtra("ItemCode", model.getItemCode());
                            intent.putExtra("ItemName", model.getItemName());
                            intent.putExtra("curntUomH", model.getCurntStkUomH());
                            intent.putExtra("curntUomL", model.getCurntStkUomL());
                            intent.putExtra("curntUomHQty", model.getCurntStkQtyH());
                            intent.putExtra("curntUomLQty", model.getCurntStkQtyL());
                            intent.putExtra("currentTotal", model.getTotalQty());
                            intent.putExtra("offloadUomH", model.getOffloadUomH());
                            intent.putExtra("offloadUomL", model.getOffloadUomL());
                            intent.putExtra("offloadHQty", model.getOffloadHQty());
                            intent.putExtra("offloadLQty", model.getOffloadLQty());
                            intent.putExtra("ExpVanStkUomH", model.getBalVanUomH());
                            intent.putExtra("ExpVanStkUomL", model.getBalVanUomL());
                            intent.putExtra("ExpVanStkHQty", model.getBalVanHQty());
                            intent.putExtra("ExpVanStkLQty", model.getBalVanLQty());
                            intent.putExtra("offloadLQty", model.getOffloadLQty());
                            intent.putExtra("headerid", id);
                            intent.putExtra("index", String.valueOf(model.getIndex()));
                            intent.putExtra("pos", String.valueOf(position));
                            intent.putExtra("spec", model.getSpec());

                            ((AhLoadTransferBadDetailsActivity) cContext).startActivityForResult(intent, 1);
                        }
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
        TextView tvitemName,tvItemCode,tvbatch;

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

//            tvItemCode.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
//            tvitemName.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
//            tvCurrStkHQty.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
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