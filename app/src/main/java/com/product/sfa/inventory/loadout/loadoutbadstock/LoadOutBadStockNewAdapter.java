package com.product.sfa.inventory.loadout.loadoutbadstock;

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
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class LoadOutBadStockNewAdapter extends RecyclerView.Adapter<LoadOutBadStockNewAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<VanGoodStockArrayList> itemList;
    String isPage;
    BadStockListenerNew listener;
    Boolean isEditing = false;
    LanguageManager languageManager;

    public LoadOutBadStockNewAdapter(Context cContext, ArrayList<VanGoodStockArrayList> item_list) {
        ItemsUOMTableAdapter.init(cContext);
        RouteItemsSelUOMTableAdapter.init(cContext);
        this.cContext = cContext;
        this.itemList = item_list;
        this.isPage = isPage;
        this.listener = (BadStockListenerNew) cContext;
        languageManager=new LanguageManager(cContext);
    }

    public LoadOutBadStockNewAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.bad_load_out_stock_adapter_new, parent, false);
        return new LoadOutBadStockNewAdapter.ViewHolderItem(view, cContext);
    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }


    public void onBindViewHolder(@NonNull LoadOutBadStockNewAdapter.ViewHolderItem holder, int position) {
        try{

            VanGoodStockArrayList model = itemList.get(position);
            holder.tvItemName.setText(model.getItemName());
            holder.tvItemCode.setText(model.getItemCode());
            String formattedQty = formatExcessQty(model);

//        if (languageManager.getLang().equals("en")) {
//            holder.tvExcessQty.setText("(" + model.getExcessQty() + ") " + RouteItemsSelUOMTableAdapter.getMinUom(model.getItem_id()));
//        }else {
//            holder.tvExcessQty.setText("(" + model.getExcessQty() + ") " + RouteItemsSelUOMTableAdapter.getMinUomAR(model.getItem_id()));
//        }
            if (languageManager.getLang().equals("en")) {
                holder.tvExcessQty.setText(formattedQty);
            } else {
                holder.tvExcessQty.setText(formattedQty);
            }
            double excessQty = 0;

            try {
                excessQty = Double.parseDouble(model.getExcessQty());
            } catch (Exception e) {
                excessQty = 0;
            }

            if (excessQty > 0) {
                holder.rlExcess.setVisibility(View.VISIBLE);
                holder.view.setVisibility(View.GONE);
            } else {
                holder.rlExcess.setVisibility(View.GONE);
                holder.view.setVisibility(View.VISIBLE);
            }
            holder.tvEndStockHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCsEndStockUom()));
            holder.tvOffloadHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCsOffloadUom()));
            holder.tvAdjHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCsAdjQtyUom()));
            if(model.getWeighingItem().equals("N")) {

                holder.tvEndStockHQty.setText(model.getCsEndStock());
                holder.tvOffloadHQty.setText(model.getCsOffload());
                holder.tvAdjHQty.setText(model.getCsAdjQty());
            }else{
                holder.tvEndStockHQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getCsEndStock())));
                holder.tvOffloadHQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getCsOffload())));
                holder.tvAdjHQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getCsAdjQty())));
            }
            if (model.getCsAdjQty().equals("0")) {
                holder.tvAdjHUom.setText("-");
            }

            if (model.getCsEndStock().equals("0")) {
                holder.tvEndStockHUom.setText("-");
            }

            if (model.getCsOffload().equals("0")) {
                holder.tvOffloadHUom.setText("-");
            }

            holder.tvEndStockLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getPcEndStockUom()));
            holder.tvOffloadLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getPcOffloadUom()));
            holder.tvAdjLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getPcAdjQtyUom()));
            if(model.getWeighingItem().equals("N")) {

                holder.tvEndStockLQty.setText(model.getPcEndStock());
                holder.tvOffloadLQty.setText(model.getPcOffload());
                holder.tvAdjLQty.setText(model.getPcAdjQty());
            }else
            {
                holder.tvEndStockLQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getPcEndStock())));
                holder.tvOffloadLQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getPcOffload())));
                holder.tvAdjLQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getPcAdjQty())));
            }
            if (model.getPcAdjQty().equals("0")) {
                holder.tvAdjLUom.setText("-");
            }

            if (model.getPcEndStock().equals("0")) {
                holder.tvEndStockLUom.setText("-");
            }

            if (model.getPcOffload().equals("0")) {
                holder.tvOffloadLUom.setText("-");
            }


            holder.tvVanStkHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCase_uom()));
            holder.tvVanStkHQty.setText(model.getCase_qty());
            holder.tvVanStkLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getPiece_uom()));
            holder.tvVanStkLQty.setText(model.getPiece_qty());
//            if (languageManager.getLang().equals("en")) {
//                holder.tvVanStkTotal.setText(model.getQuantity() + " " + RouteItemsSelUOMTableAdapter.getMinUom(model.getItem_id()));
//            }else {
//                holder.tvVanStkTotal.setText(model.getQuantity() + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(model.getItem_id()));
//            }
            if (model.getCase_qty().equals("0")) {
                holder.tvVanStkHUom.setText("-");
            }

            if (model.getPiece_qty().equals("0")) {
                holder.tvVanStkLUom.setText("-");
            }
            if (RouteItemsTableAdapter.getSpec(model.getItem_id()).equals("Y")){
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvSerial.setVisibility(View.GONE);

            }else  if (RouteItemsTableAdapter.getSpec(model.getItem_id()).equals("S")){
                holder.tvSerial.setVisibility(View.VISIBLE);
                holder.tvBatch.setVisibility(View.GONE);

            }
            else {
                holder.tvBatch.setVisibility(View.GONE);
                holder.tvSerial.setVisibility(View.GONE);
            }

            String  isunload = LoginSharedPref.getRotIsunload();
            if (isunload.equals("Y")) {
                holder.rlEndStock.setVisibility(View.VISIBLE);
                holder.rlOffLoad.setVisibility(View.GONE);
            }else {
                holder.rlEndStock.setVisibility(View.GONE);
                holder.rlOffLoad.setVisibility(View.VISIBLE);
            }

            holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (LoginSharedPref.getRotIsloadoutedit().equals("Y")) {
                        listener.OpenPopup(position, Integer.parseInt(model.getIndex()));
                    }
                }
            });

            if (Double.parseDouble(model.getCsAdjQty()) > 0 || Double.parseDouble(model.getPcAdjQty()) > 0) {
                holder.liParent.setBackgroundResource(R.drawable.red_inventory_loadout_detail);
            }else if(Double.parseDouble(model.getExcessQty()) != 0){
                holder.liParent.setBackgroundResource(R.drawable.blue_inventory_loadout_detail);
            }else{
                holder.liParent.setBackgroundResource(R.drawable.ash_inventory_loadout_detail);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }
    private String formatExcessQty(VanGoodStockArrayList model) {
        String excessQty = model.getExcessQty();
        String isWeighingItem = model.getWeighingItem();

        if ("Y".equals(isWeighingItem)) {
            String decimalCountStr = StartEndDayProcessSharedPref.getweighing_decimalcount();
            int decimalCount = 0;

            try {
                decimalCount = Integer.parseInt(decimalCountStr);
            } catch (Exception e) {
                decimalCount = 0; // fallback if pref value is invalid
            }

            try {
                double qty = Double.parseDouble(excessQty);
                return String.format(Locale.US, "%." + decimalCount + "f", qty);
            } catch (Exception e) {
                return excessQty; // fallback if qty parsing fails
            }
        } else {
            return excessQty;
        }
    }


    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvItemName, tvItemCode, tvEndStockHUom, tvEndStockHQty, tvOffloadHUom, tvOffloadHQty, tvAdjHUom, tvAdjHQty,
                tvEndStockLUom, tvEndStockLQty, tvOffloadLUom, tvOffloadLQty, tvAdjLUom, tvAdjLQty, tvVanStkHUom, tvVanStkHQty,
                tvVanStkLUom, tvVanStkLQty, tvVanStkTotal,tvExcessQty,tvBatch,tvSerial;
        RelativeLayout rlItemParentLayout,rlEndStock,rlOffLoad,rlExcess;
        LinearLayout liParent;
        View view;


        public ViewHolderItem(@NonNull View itemView, Context context) {
            super(itemView);

            tvItemName = itemView.findViewById(R.id.tv_item_name_good_stock_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_good_stock_adapter);
            tvExcessQty = itemView.findViewById(R.id.tvExcessQty);
            tvEndStockHUom = itemView.findViewById(R.id.tv_cs_end_good_stk_adapter_load_out);
            tvEndStockHQty = itemView.findViewById(R.id.tv_cs_end_stk_good_stock_adapter);
            tvOffloadHUom = itemView.findViewById(R.id.tv_cs_offload_good_stock_adapter);
            tvOffloadHQty = itemView.findViewById(R.id.iv_cs_offload_price_good_stock_adapter);
            tvAdjHUom = itemView.findViewById(R.id.tv_cs_adj_good_stock_adapter);
            tvAdjHQty = itemView.findViewById(R.id.tv_cs_adj_price_good_stock_adapter);
            tvBatch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvSerial = itemView.findViewById(R.id.tv_serial_loadin_details_adapter);

            tvEndStockLUom = itemView.findViewById(R.id.tv_pc_end_stk_good_stock_adapter);
            tvEndStockLQty = itemView.findViewById(R.id.tv_pc_end_stk_price_good_stock_adapter);
            tvOffloadLUom = itemView.findViewById(R.id.tv_pc_offload_good_stock_adapter);
            tvOffloadLQty = itemView.findViewById(R.id.tv_pc_offload_price_good_stock_adapter);
            tvAdjLUom = itemView.findViewById(R.id.tv_pc_adj_good_stock_adapter);
            tvAdjLQty = itemView.findViewById(R.id.tv_pc_adj_price_gooda_stock_adapter);


            tvVanStkHUom = itemView.findViewById(R.id.tv_sys_stk_good_adapter);
            tvVanStkHQty = itemView.findViewById(R.id.tv_sys_stk_val);
            tvVanStkLUom = itemView.findViewById(R.id.tv_pc_good_stk_adapter);
            tvVanStkLQty = itemView.findViewById(R.id.tv_pc_val_good_stk_adapter);
//            tvVanStkTotal = itemView.findViewById(R.id.tv_tot_good_stk_adapter);
            rlItemParentLayout = itemView.findViewById(R.id.rl_item_list_good_stock_adapter);
            rlEndStock = itemView.findViewById(R.id.rl_endstock);
            rlOffLoad = itemView.findViewById(R.id.rl_offload);
            liParent = itemView.findViewById(R.id.ll_bottom_section);
            rlExcess = itemView.findViewById(R.id.ll_excess_qty);
            view = itemView.findViewById(R.id.line_good_stk_adapter);



            tvItemCode.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvItemName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            tvEndStockHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvOffloadHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvAdjHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvEndStockLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvOffloadLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvAdjLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));


        }


    }

    public void updateList(ArrayList<VanGoodStockArrayList> list) {
        itemList = list;
        notifyDataSetChanged();
    }
}
