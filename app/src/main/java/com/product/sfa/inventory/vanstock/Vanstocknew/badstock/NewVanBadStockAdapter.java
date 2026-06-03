package com.product.sfa.inventory.vanstock.Vanstocknew.badstock;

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
import com.product.sfa.inventory.vanstock.badstock.VanBadStockAdapter;
import com.product.sfa.inventory.vanstock.badstock.VanBadStockArrayList;
import com.product.sfa.inventory.vanstock.badstock.VanBadStockBatchActivity;
import com.product.sfa.inventory.vanstock.badstock.VanBadStockSerialActivity;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockListener;
import com.product.sfa.inventory.vanstock.serial.VanStockSerialActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.fontsettings.FontSharedPref;

import java.util.ArrayList;
import java.util.Locale;

public class NewVanBadStockAdapter extends RecyclerView.Adapter<NewVanBadStockAdapter.ViewHolderItem> {
    private Context cContext;
    private ArrayList<VanBadStockArrayList> itemList;
    VanGoodStockListener listener;
    public NewVanBadStockAdapter(Context cContext, ArrayList<VanBadStockArrayList> itemList, VanGoodStockListener listener) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public NewVanBadStockAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.new_van_bad_stock_adapter_design, parent, false);
        return new NewVanBadStockAdapter.ViewHolderItem(view, cContext);

    }

    @Override
    public void onBindViewHolder(@NonNull NewVanBadStockAdapter.ViewHolderItem holder, int position) {
        try {
            final VanBadStockArrayList model = itemList.get(position);

            holder.tvitemNameGdVanStk.setText(model.getItemName());
            holder.tvItemCodeGdVanStk.setText(model.getItemCode());

            holder.tvUomTotalGdVanStk.setText(model.getTotalpcs().replace("(", "").replace(")", ""));

            if (model.getSpec().equals("Y")) {
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvSerial.setVisibility(View.GONE);
            } else if (model.getSpec().equals("S")) {
                holder.tvSerial.setVisibility(View.VISIBLE);
                holder.tvBatch.setVisibility(View.GONE);
            } else {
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
        }



        catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }
    private void handleItemClick(VanBadStockArrayList model, int tabIndex) {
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
            intent.putExtra("type", "BadStock");
            ((VanStockDetailNewActivity) cContext).startActivityForResult(intent, 1);
        }
        else {
            listener.PopupBadStk(model);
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
    public void updateList(ArrayList<VanBadStockArrayList> list) {
        itemList = list;
        notifyDataSetChanged();
    }
}
