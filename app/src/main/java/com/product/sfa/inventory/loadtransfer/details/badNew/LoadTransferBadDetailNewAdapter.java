package com.product.sfa.inventory.loadtransfer.details.badNew;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadtransfer.LoadTransferListener;

import com.product.sfa.inventory.loadtransfer.details.LoadTransferBadReturnDetailBatchActivity;
import com.product.sfa.inventory.loadtransfer.serial.LoadTransferBadSerialActivity;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadTransferBadDetailNewAdapter extends RecyclerView.Adapter<LoadTransferBadDetailNewAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<VanGoodStockArrayList> itemList;
    String isPage,id;
    LoadTransferListener listener;
    LanguageManager languageManager;

    public LoadTransferBadDetailNewAdapter(Context cContext, ArrayList<VanGoodStockArrayList> itemList, String isPage, String id) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.isPage = isPage;
        this.id = id;
        listener = (LoadTransferListener) cContext;
        languageManager=new LanguageManager(cContext);
    }

    @Override
    public LoadTransferBadDetailNewAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemsUOMTableAdapter.init(cContext);

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_load_transfer_bad_detail_new, parent, false);
        return new LoadTransferBadDetailNewAdapter.ViewHolderItem(view, cContext);


    }


    @Override
    public long getItemId(int position) {

        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(LoadTransferBadDetailNewAdapter.@NonNull ViewHolderItem holder, int position) {
        try{

        VanGoodStockArrayList model = itemList.get(position);
        String weighingItem=model.getWeighingItem();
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
        if (isPage.equals("addNew")) {

//            holder.tvApprovalStatus.setVisibility(View.GONE);
//            holder.tv_txt.setVisibility(View.GONE);
//            if (languageManager.getLang().equals("en")) {
//                holder.tvTotalQty.setText("(" + model.getTotalQty() + " " + RouteItemsSelUOMTableAdapter.getMinUom(model.getItem_id()) + ")");
//            }else{
//                holder.tvTotalQty.setText("(" + model.getTotalQty() + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(model.getItem_id()) + ")");
//
//            }
        } else if (isPage.equals("header")) {
//            holder.tvTotalQty.setVisibility(View.GONE);
//            holder.llVanStk.setVisibility(View.GONE);
//            holder.tvApprovalStatus.setVisibility(View.GONE);
//            holder.tv_txt.setVisibility(View.GONE);

        }else if (isPage.equals("Approvel")) {
            holder.tvTotalQty.setVisibility(View.GONE);
            if (model.getApproval_status().equals("A")) {
                holder.tv_txt.setVisibility(View.VISIBLE);
                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.item_transfer_approved));
                holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));

            }
            else if(model.getApproval_status().equals("R")) {
                holder.tv_txt.setVisibility(View.VISIBLE);
                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.item_transfer_rejected));
                holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
            }
            else {
                holder.tvApprovalStatus.setVisibility(View.GONE);
                holder.tv_txt.setVisibility(View.GONE);
            }

        }

        if(model.getCurntStkQtyH().equals("0")){
            holder.tvCurrStkUomH.setText("-");
        }
        if(model.getCurntStkQtyL().equals("0")){
            holder.tvCurrStkUomL.setText("-");
        }

        if(model.getOffloadHQty().equals("0")){
            holder.tvOffloadUomH.setText("-");
        }
        if(model.getOffloadLQty().equals("0")){
            holder.tvOffloadUomL.setText("-");
        }

        if(model.getBalVanHQty().equals("0")){
            holder.tvBalVanUomH.setText("-");
        }
        if(model.getBalVanLQty().equals("0")){
            holder.tvBalVanUomL.setText("-");
        }
        if ("Y".equals(model.getSpec())) {
            holder.tvbatch.setVisibility(View.VISIBLE);
        } else {
            holder.tvbatch.setVisibility(View.GONE);
        }
        if (model.getSpec().equals("S")) {
            holder.tvserial.setVisibility(View.VISIBLE);
        } else {
            holder.tvserial.setVisibility(View.GONE);
        }
        if (weighingItem.equals("Y")) {
            if (Double.parseDouble(model.getOffloadHQty()) > 0 || Double.parseDouble(model.getOffloadLQty()) > 0) {
                holder.ll_bottom_section.setBackgroundResource(R.drawable.red_inventory_loadin_detail);
            } else {
                holder.ll_bottom_section.setBackgroundResource(R.drawable.ash_inventory_loadin_detail);
            }
        }
        else{
            if (Integer.parseInt(model.getOffloadHQty()) > 0 || Integer.parseInt(model.getOffloadLQty()) > 0) {
                holder.ll_bottom_section.setBackgroundResource(R.drawable.red_inventory_loadin_detail);
            } else {
                holder.ll_bottom_section.setBackgroundResource(R.drawable.ash_inventory_loadin_detail);
            }
        }

        if (isPage.equals("addNew")) {
            holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getSpec().equals("Y")) {
                        Intent intent = new Intent(cContext, LoadTransferBRBatchNewActivity.class);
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
                        intent.putExtra("index", String.valueOf(model.getIndex()));
                        intent.putExtra("isWeighing", model.getWeighingItem());
                        intent.putExtra("pos", String.valueOf(position));

                        ((LoadTransferBadDetailNewActivity) cContext).startActivityForResult(intent, 1);
                        // cContext.startActivity(intent);
                    } else if (model.getSpec().equals("S")) {
                        Intent intent = new Intent(cContext, LoadTransferBRSeriaNewActivity.class);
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
                        intent.putExtra("index", String.valueOf(model.getIndex()));
                        intent.putExtra("pos", String.valueOf(position));

                        ((LoadTransferBadDetailNewActivity) cContext).startActivityForResult(intent, 1);
                        // cContext.startActivity(intent);
                    }else {
                        listener.OpenPopup(position, Integer.parseInt(model.getIndex()));
                    }
                }
            });
        }
        else
        {
            if (isPage.equals("header"))
            {
                holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (model.getSpec().equals("Y")) {
                            Intent intent = new Intent(cContext, LoadTransferBRCompletedBatchNewActivity.class);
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
                            intent.putExtra("WeighingItem", model.getWeighingItem());

                            ((LoadTransferBadDetailNewActivity) cContext).startActivityForResult(intent, 1);
                            // cContext.startActivity(intent);
                        }else if (model.getSpec().equals("S")) {
                            Intent intent = new Intent(cContext,LoadTransferBRCompletedSerialNewActivity.class);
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
                            intent.putExtra("spec", model.getSpec());
                            intent.putExtra("headerid", id);

                            intent.putExtra("index", String.valueOf(model.getIndex()));
                            intent.putExtra("pos", String.valueOf(position));
                            intent.putExtra("WeighingItem", model.getWeighingItem());

                            ((LoadTransferBadDetailNewActivity) cContext).startActivityForResult(intent, 1);
                            // cContext.startActivity(intent);
                        } else {
                            listener.OpenPopup(position, Integer.parseInt(model.getIndex()));
                        }
                    }
                });
            }







        }
        } catch (Exception ex) {
            ex.printStackTrace();
            }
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
        LinearLayout llVanStk,ll_bottom_section;



        public ViewHolderItem(@NonNull View itemView, Context context) {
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
            tvserial = itemView.findViewById(R.id.tv_serial_loadin_details_adapter);
            ll_bottom_section = itemView.findViewById(R.id.ll_bottom_section);
            tvItemCode.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvitemName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            tvCurrStkHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvOffloadHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvBalVanHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvCurrStkLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvOffloadLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvBalVanLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));

        }
    }
    public void updateList(ArrayList<VanGoodStockArrayList> list) {
        itemList = list;
        notifyDataSetChanged();
    }

}