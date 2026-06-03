package com.product.sfa.inventory.vanstock.Vanstocknew.batch;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockListener;
import com.product.sfa.utils.multilanguage.LanguageManager;

import java.util.ArrayList;

public class NewSerialDetailsFragmentlistAdapter extends RecyclerView.Adapter<NewSerialDetailsFragmentlistAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<BatchArrayList> itemList;
    LanguageManager languageManager;
    String weighingitem;
    VanGoodStockListener listener;

    public NewSerialDetailsFragmentlistAdapter(Context cContext, ArrayList<BatchArrayList> itemList,String weighingItem) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.weighingitem=weighingItem;
        languageManager = new LanguageManager(cContext);
//        this.listener = (VanGoodStockListener) cContext;

    }
    @NonNull
    @Override
    public NewSerialDetailsFragmentlistAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.new_van_serialstock_adapter_design, parent, false);
        return new NewSerialDetailsFragmentlistAdapter.ViewHolderItem(view, cContext);

    }

    @Override
    public void onBindViewHolder(@NonNull NewSerialDetailsFragmentlistAdapter.ViewHolderItem holder, int position) {
        final BatchArrayList model = itemList.get(position);
//        holder.tvBatchDate.setText(model.getBatch_Date());
        holder.tvBatchCode.setText(model.getBatchNumber());
//        holder.ivChecked.setVisibility(View.INVISIBLE);

//        holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));

    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }
    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvBatchCode, tvBatchDate, tvUom, tvUomQty;


        public ViewHolderItem(@org.checkerframework.checker.nullness.qual.NonNull View itemView, Context context) {
            super(itemView);

            tvBatchCode= itemView.findViewById(R.id.tv_serial_code_vanstock);
//            tvUomQty = itemView.findViewById(R.id.tv_curr_stock_value);
        }
    }
    public void updateList(ArrayList<BatchArrayList> list) {
        itemList = list;
        notifyDataSetChanged();
    }
}
