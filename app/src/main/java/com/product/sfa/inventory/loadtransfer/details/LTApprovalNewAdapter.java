package com.product.sfa.inventory.loadtransfer.details;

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
import com.product.sfa.inventory.loadtransfer.LoadTransferListener;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class LTApprovalNewAdapter extends RecyclerView.Adapter<LTApprovalNewAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<VanGoodStockArrayList> itemList;
    String isPage;
    LoadTransferListener listener;
    LanguageManager languageManager;

    public LTApprovalNewAdapter(Context cContext, ArrayList<VanGoodStockArrayList> itemList, String isPage) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.isPage = isPage;
        listener = (LoadTransferListener) cContext;
        languageManager=new LanguageManager(cContext);
    }

    @Override
    public LTApprovalNewAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemsUOMTableAdapter.init(cContext);

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_approval_load_transfer_new, parent, false);
        return new LTApprovalNewAdapter.ViewHolderItem(view, cContext);


    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderItem holder, int position) {
//        try{
        VanGoodStockArrayList model = itemList.get(position);
        holder.tvItemCode.setText(model.getItemCode());
        holder.tvitemName.setText(model.getItemName());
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
        if (RouteItemsTableAdapter.getSpec(model.getItem_id()).equals("Y")) {
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setText(cContext.getResources().getString(R.string.batch));
            holder.tvBatch.setTextColor(Color.parseColor("#B68541"));
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.item_list_batch_pill));

        } else if(RouteItemsTableAdapter.getSpec(model.getItem_id()).equals("S")){
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setText(cContext.getResources().getString(R.string.serial));
            holder.tvBatch.setTextColor(Color.parseColor("#8141B6"));
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.item_list_serial_pill));
        }
        else
            holder.tvBatch.setVisibility(View.GONE);

        if (isPage.equals("Approvel")) {
//            holder.tvTotalQty.setVisibility(View.GONE);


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
                holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.Pending_Approval));
                holder.tv_txt.setVisibility(View.VISIBLE);
                holder.ll_bottom_section.setBackgroundResource(R.drawable.cardborder_bottomstraight);

            }
        }

        else if (isPage.equals("addNew")) {

            holder.tvApprovalStatus.setVisibility(View.GONE);
            holder.tv_txt.setVisibility(View.GONE);

//            if (languageManager.getLang().equals("en")) {
//                holder.tvTotalQty.setText("(" + model.getTotalQty() + " " + RouteItemsSelUOMTableAdapter.getMinUom(model.getItem_id()) + ")");
//            }else{
//                holder.tvTotalQty.setText("(" + model.getTotalQty() + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(model.getItem_id()) + ")");
//            }
        } else if (isPage.equals("header")) {
//            holder.tvTotalQty.setVisibility(View.GONE);
            holder.llVanStk.setVisibility(View.GONE);
            holder.tvApprovalStatus.setVisibility(View.GONE);
            holder.tv_txt.setVisibility(View.GONE);

        }
        else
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

        holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.OpenPopup(position,Integer.parseInt(model.getIndex()));
            }
        });

//        if (Integer.parseInt(model.getOffloadHQty()) > 0 || Integer.parseInt(model.getOffloadLQty()) > 0) {
//            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ead0d0"));
//        }else{
//            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#f4f4f4"));
//        }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//             }

    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvCurrStkUomH,tvCurrStkUomL, tvOffloadUomH, tvOffloadUomL, tvBalVanUomH, tvBalVanUomL,
                tvCurrStkHQty, tvCurrStkLQty, tvOffloadHQty, tvOffloadLQty, tvBalVanHQty, tvBalVanLQty,
                tvTotalQty,tv_txt,tvApprovalStatus,tvBatch;
        TextView tvitemName,tvItemCode;

        RelativeLayout rlItemParentLayout;
        LinearLayout llVanStk,ll_bottom_section;
        public ViewHolderItem(View itemView, Context context) {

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
//            tvTotalQty =itemView.findViewById(R.id.tv_total_load_transfer_good_stk_adapter);
            rlItemParentLayout = itemView.findViewById(R.id.rl_parent_Load_Transfer_good_stk_adapter);
            llVanStk = itemView.findViewById(R.id.ll_pc_load_transfer_good_stk_adapter);
            tvApprovalStatus = itemView.findViewById(R.id.tv_Rejected_load_transfer_good_stk_adapter);
            tvBatch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tv_txt = itemView.findViewById(R.id.tv_txt);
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
