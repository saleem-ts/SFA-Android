package com.product.sfa.inventory.loadtransfer.details.goodNew;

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
import com.product.sfa.inventory.loadtransfer.LoadTransferListener;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchActivityNew;
import com.product.sfa.inventory.loadtransfer.serial.LoadTransferSerialActivityNew;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class LoadTransferAdapterNew extends RecyclerView.Adapter<LoadTransferAdapterNew.ViewHolderItem> {

    private Context cContext;
    private ArrayList<VanGoodStockArrayList> itemList;
    String isPage,id;
    LoadTransferListener listener;
    LanguageManager languageManager;

    public LoadTransferAdapterNew(Context cContext, ArrayList<VanGoodStockArrayList> itemList, String isPage, String id) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.isPage = isPage;
        this.id = id;
        listener = (LoadTransferListener) cContext;
        languageManager = new LanguageManager(cContext);
    }

    @Override
    public LoadTransferAdapterNew.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemsUOMTableAdapter.init(cContext);

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_transfer_adapter_new, parent, false);
        return new LoadTransferAdapterNew.ViewHolderItem(view, cContext);


    }


    @Override
    public long getItemId(int position) {

        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(LoadTransferAdapterNew.@NonNull ViewHolderItem holder, int position) {

//        try{
        VanGoodStockArrayList model = itemList.get(position);

        holder.tvItemCode.setText(model.getItemCode());
        holder.tvitemName.setText(model.getItemName());

        if (model.getWeighingItem().equals("Y")) {
            holder.tvCurrStkHQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getCurntStkQtyH())));
            holder.tvCurrStkLQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getCurntStkQtyL())));
            holder.tvBalVanHQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getBalVanHQty())));
            holder.tvBalVanLQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getBalVanLQty())));
            holder.tvOffloadHQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getOffloadHQty())));
            holder.tvOffloadLQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getOffloadLQty())));
        }
        else
        {
        holder.tvCurrStkHQty.setText(model.getCurntStkQtyH());
        holder.tvCurrStkLQty.setText(model.getCurntStkQtyL());
        holder.tvBalVanHQty.setText(model.getBalVanHQty());
        holder.tvBalVanLQty.setText(model.getBalVanLQty());
        holder.tvOffloadHQty.setText(model.getOffloadHQty());
        holder.tvOffloadLQty.setText(model.getOffloadLQty());
        }
        if (isPage.equals("addNew")) {

//            holder.tvApprovalStatus.setVisibility(View.GONE);
//            holder.tv_txt.setVisibility(View.GONE);
//            if(languageManager.getLang().equals("en")) {
//                holder.tvTotalQty.setText("(" + model.getTotalQty() + " " + RouteItemsSelUOMTableAdapter.getMinUom(model.getItem_id()) + ")");
//            }
//            else{
//                holder.tvTotalQty.setText("(" + model.getTotalQty() + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(model.getItem_id()) + ")");
//
//            }
        }
        else if (isPage.equals("header")) {
//            holder.tvTotalQty.setVisibility(View.INVISIBLE);
//            holder.llVanStk.setVisibility(View.INVISIBLE);
//            holder.tvApprovalStatus.setVisibility(View.INVISIBLE);
//            holder.tv_txt.setVisibility(View.INVISIBLE);

        }
        else if (isPage.equals("Approvel")) {
//            holder.tvTotalQty.setVisibility(View.GONE);
            if (model.getSpec().equals("Y")) {
                holder.tvbatch.setVisibility(View.VISIBLE);
            } else {
                holder.tvbatch.setVisibility(View.GONE);
            }
            if (model.getSpec().equals("S")) {
                holder.tvserial.setVisibility(View.VISIBLE);
            } else {
                holder.tvserial.setVisibility(View.GONE);
            }
//            if (model.getApproval_status().equals("A")) {
//                holder.tv_txt.setVisibility(View.VISIBLE);
//                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
//                holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.item_transfer_approved));
//                holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
//
//            }
//            else if(model.getApproval_status().equals("R")) {
//                holder.tv_txt.setVisibility(View.VISIBLE);
//                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
//                holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.item_transfer_rejected));
//                holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
//            }
//            else {
//                holder.tvApprovalStatus.setVisibility(View.GONE);
//                holder.tv_txt.setVisibility(View.GONE);
//
//            }

        }

        if ("Y".equals(model.getSpec())) {
            holder.tvbatch.setVisibility(View.VISIBLE);
        } else {
            holder.tvbatch.setVisibility(View.GONE);
        }
        if ("S".equals(model.getSpec())) {
            holder.tvserial.setVisibility(View.VISIBLE);
        } else {
            holder.tvserial.setVisibility(View.GONE);
        }

        boolean isWeighing = "Y".equalsIgnoreCase(model.getWeighingItem());

// Current Stock
        holder.tvCurrStkUomH.setText(isZero(model.getCurntStkQtyH(), isWeighing) ? "-" : ItemsUOMTableAdapter.getSingleUomName(model.getCurntStkUomH()));
        holder.tvCurrStkUomL.setText(isZero(model.getCurntStkQtyL(), isWeighing) ? "-" : ItemsUOMTableAdapter.getSingleUomName(model.getCurntStkUomL()));

// Offload
        holder.tvOffloadUomH.setText(isZero(model.getOffloadHQty(), isWeighing) ? "-" : ItemsUOMTableAdapter.getSingleUomName(model.getOffloadUomH()));
        holder.tvOffloadUomL.setText(isZero(model.getOffloadLQty(), isWeighing) ? "-" : ItemsUOMTableAdapter.getSingleUomName(model.getOffloadUomL()));

// Balance Van
        holder.tvBalVanUomH.setText(isZero(model.getBalVanHQty(), isWeighing) ? "-" : ItemsUOMTableAdapter.getSingleUomName(model.getBalVanUomH()));
        holder.tvBalVanUomL.setText(isZero(model.getBalVanLQty(), isWeighing) ? "-" : ItemsUOMTableAdapter.getSingleUomName(model.getBalVanUomL()));



        if ("Y".equalsIgnoreCase(model.getWeighingItem())) {
            // Weighing item → decimal values
            double offloadHQty = Double.parseDouble(model.getOffloadHQty());
            double offloadLQty = Double.parseDouble(model.getOffloadLQty());

            if (offloadHQty > 0 || offloadLQty > 0) {
//                holder.ll_bottom_section.setBackgroundColor(Color.parseColor("#ead0d0"));
                holder.ll_bottom_section.setBackgroundResource(R.drawable.red_inventory_loadin_detail);

            } else {
//                holder.ll_bottom_section.setBackgroundColor(Color.parseColor("#ffffff"));
                holder.ll_bottom_section.setBackgroundResource(R.drawable.ash_inventory_loadin_detail);

            }

        }
        else {
            // Non-weighing item → integer values
            int offloadHQty = Integer.parseInt(model.getOffloadHQty());
            int offloadLQty = Integer.parseInt(model.getOffloadLQty());

            if (offloadHQty > 0 || offloadLQty > 0 || offloadHQty > 0.000 || offloadLQty > 0.000) {
//                holder.ll_bottom_section.setBackgroundColor(Color.parseColor("#ead0d0"));
                holder.ll_bottom_section.setBackgroundResource(R.drawable.red_inventory_loadin_detail);

            } else {
//                holder.ll_bottom_section.setBackgroundColor(Color.parseColor("#ffffff"));
                holder.ll_bottom_section.setBackgroundResource(R.drawable.ash_inventory_loadin_detail);

            }
        }


        if (isPage.equals("addNew")) {
            holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if ("Y".equalsIgnoreCase(model.getSpec())) {
//                        Intent intent = new Intent(cContext, LoadTransferBatchActivity.class);
                        Intent intent = new Intent(cContext, LoadTransferBatchActivityNew.class);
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
                        intent.putExtra("isWeighing", model.getWeighingItem());
                        intent.putExtra("index", String.valueOf(model.getIndex()));
                        intent.putExtra("pos", String.valueOf(position));

                        ((LoadTransferActivityNew) cContext).startActivityForResult(intent, 1);
                        // cContext.startActivity(intent);
                    }
                    else if ("S".equalsIgnoreCase(model.getSpec())) {
//                        Intent intent = new Intent(cContext, LoadTransferSerialActivity.class);
                        Intent intent = new Intent(cContext, LoadTransferSerialActivityNew.class);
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

                        ((LoadTransferActivityNew) cContext).startActivityForResult(intent, 1);
                        // cContext.startActivity(intent);
                    } else {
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
                        if ("Y".equalsIgnoreCase(model.getSpec())) {
                            Intent intent = new Intent(cContext, LoadTransferCompletedBatchNewActivity.class);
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
                            intent.putExtra("WeighingItem", model.getWeighingItem());
                            intent.putExtra("index", String.valueOf(model.getIndex()));
                            intent.putExtra("pos", String.valueOf(position));

                            ((LoadTransferActivityNew) cContext).startActivityForResult(intent, 1);
                            // cContext.startActivity(intent);
                        }
                        else if ("S".equalsIgnoreCase(model.getSpec())) {
                            Intent intent = new Intent(cContext, LoadTransferCompletedSerialNewActivity.class);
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
                            intent.putExtra("WeighingItem", model.getWeighingItem());
                            intent.putExtra("pos", String.valueOf(position));

                            ((LoadTransferActivityNew) cContext).startActivityForResult(intent, 1);
                            // cContext.startActivity(intent);
                        }
                        else {
                            listener.OpenPopup(position, Integer.parseInt(model.getIndex()));
                        }
                    }
                });
            }







        }
//        }
//        catch (Exception ex) {
//            ex.printStackTrace();
//            }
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

    private boolean isZero(String value, boolean isDecimal) {
        if (isDecimal) {
            return Double.parseDouble(value) == 0.0;
        } else {
            return Integer.parseInt(value) == 0;
        }
    }

}