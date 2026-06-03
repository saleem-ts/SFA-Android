package com.product.sfa.inventory.vanstock.Vanstocknew.goodstock;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.vanstock.VanStockActivity;
import com.product.sfa.inventory.vanstock.Vanstocknew.VanStockDetailNewActivity;
import com.product.sfa.inventory.vanstock.Vanstocknew.batch.NewVanStockBatchActivity;
import com.product.sfa.inventory.vanstock.batch.VanStockBatchActivity;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockAdapter;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockListener;
import com.product.sfa.inventory.vanstock.serial.VanStockSerialActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;

import java.util.ArrayList;
import java.util.Locale;

public class NewVanGoodStockAdapter extends RecyclerView.Adapter<NewVanGoodStockAdapter.ViewHolderItem> {
    private Context cContext;
    private ArrayList<VanGoodStockArrayList> itemList;
    LanguageManager languageManager;
    VanGoodStockListener listener;

    public NewVanGoodStockAdapter(Context cContext, ArrayList<VanGoodStockArrayList> itemList, VanGoodStockListener listener) {
        this.cContext = cContext;
        this.itemList = itemList;
        languageManager = new LanguageManager(cContext);
        this.listener = listener;

    }
    @NonNull
    @Override
    public NewVanGoodStockAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.new_van_good_stock_adapter_design, parent, false);
        return new NewVanGoodStockAdapter.ViewHolderItem(view, cContext);
    }

    @Override
    public void onBindViewHolder(@NonNull NewVanGoodStockAdapter.ViewHolderItem holder, int position) {
        try{
            final VanGoodStockArrayList model = itemList.get(position);

            holder.tvitemNameGdVanStk.setText(model.getItemName());
            holder.tvItemCodeGdVanStk.setText(model.getItemCode());

            holder.tvUomTotalGdVanStk.setText(model.getTotalpcs().replace("(", "").replace(")", ""));

            if(model.getSpec().equals("Y")){
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvSerial.setVisibility(View.GONE);
            }else if(model.getSpec().equals("S")){
                holder.tvSerial.setVisibility(View.VISIBLE);
                holder.tvBatch.setVisibility(View.GONE);
            }
            else {
                holder.tvBatch.setVisibility(View.GONE);
                holder.tvSerial.setVisibility(View.GONE);
            }

            holder.rl_itemsection.setOnClickListener(v -> {
                // Left portion click (Batch Details)
                handleItemClick(model, 0);
            });

            holder.rl_qtysection.setOnClickListener(v -> {
                // Qty portion click (Stock History)
                handleItemClick(model, 1);
            });



        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    private void handleItemClick(VanGoodStockArrayList model, int tabIndex) {
        if (model.getSpec().equals("Y")||model.getSpec().equals("S")) {
            Intent intent = new Intent(cContext, NewVanStockBatchActivity.class);
            intent.putExtra("ItemId", model.getItem_id());
            intent.putExtra("ItemCode", model.getItemCode());
            intent.putExtra("ItemName", model.getItemName());
            intent.putExtra("ExpVanStkUomH", model.getHuomname());
            intent.putExtra("ExpVanStkUomL", model.getLuomname());
            intent.putExtra("ExpVanStkHQty", model.getHuomQty());
            intent.putExtra("ExpVanStkLQty", model.getLuomQty());
            intent.putExtra("HUOMid", model.getHuomid());
            intent.putExtra("LUOMid", model.getLuomid());
            intent.putExtra("weighingItem", model.getWeighingItem());
            intent.putExtra("totalPieces", model.getTotalpcs());
            intent.putExtra("tabIndex", String.valueOf(tabIndex));
            intent.putExtra("spec", model.getSpec());
            intent.putExtra("type", "GoodStock");
            ((VanStockDetailNewActivity) cContext).startActivityForResult(intent, 1);
        }
        else {
            listener.Popup(model);
        }
    }
    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvitemNameGdVanStk, tvItemCodeGdVanStk,  tvUomTotalGdVanStk;
        TextView tvitemSalesHoldStatus,tvBatch,tvSerial;
        RelativeLayout rlItemParentLayout,rl_itemsection;
        LinearLayout rl_qtysection;


        public ViewHolderItem(@org.checkerframework.checker.nullness.qual.NonNull View itemView, Context context) {
            super(itemView);

            tvitemNameGdVanStk = itemView.findViewById(R.id.tv_name_description);
            tvItemCodeGdVanStk = itemView.findViewById(R.id.tv_product_code);
            tvBatch = itemView.findViewById(R.id.tv_batch);
            tvSerial = itemView.findViewById(R.id.tv_serial);

            tvUomTotalGdVanStk = itemView.findViewById(R.id.tv_qty);
            rlItemParentLayout=itemView.findViewById(R.id.rl_parent_van_good_stk_adapter);

            rl_itemsection=itemView.findViewById(R.id.rl_left_section);
            rl_qtysection=itemView.findViewById(R.id.rl_qty_section);


            // Font
            tvItemCodeGdVanStk.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvitemNameGdVanStk.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));

        }
    }
    public void updateList(ArrayList<VanGoodStockArrayList> list) {
        itemList = list;
        notifyDataSetChanged();
    }

}
