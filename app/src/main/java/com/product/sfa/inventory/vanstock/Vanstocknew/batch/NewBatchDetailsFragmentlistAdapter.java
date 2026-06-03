package com.product.sfa.inventory.vanstock.Vanstocknew.batch;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.vanstock.Vanstocknew.goodstock.NewVanGoodStockAdapter;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import java.util.ArrayList;
import java.util.Locale;

public class NewBatchDetailsFragmentlistAdapter extends RecyclerView.Adapter<NewBatchDetailsFragmentlistAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<BatchArrayList> itemList;
    LanguageManager languageManager;
    String weighingitem;
    VanGoodStockListener listener;

    public NewBatchDetailsFragmentlistAdapter(Context cContext, ArrayList<BatchArrayList> itemList,String weighingItem) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.weighingitem=weighingItem;
        languageManager = new LanguageManager(cContext);
//        this.listener = (VanGoodStockListener) cContext;

    }
    @NonNull
    @Override
    public NewBatchDetailsFragmentlistAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.new_van_batchstock_adapter_design, parent, false);
        return new NewBatchDetailsFragmentlistAdapter.ViewHolderItem(view, cContext);
    }

    @Override
    public void onBindViewHolder(@NonNull NewBatchDetailsFragmentlistAdapter.ViewHolderItem holder, int position) {
        final BatchArrayList model = itemList.get(position);
        holder.tvBatchDate.setText(model.getBatch_Date());
        holder.tvBatchCode.setText(model.getBatchNumber());
        if (weighingitem.equals("Y")) {

            String qty = String.format(
                    Locale.US,
                    "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                    Double.parseDouble(model.getBatchQty())
            );

            holder.tvUomQty.setText(qty + " " + model.getBatchuomname());

        } else {

            int intBatchQty = (int) Double.parseDouble(model.getBatchQty());

            holder.tvUomQty.setText(intBatchQty + " " + model.getBatchuomname());
        }


    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }
    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvBatchCode, tvBatchDate, tvUom, tvUomQty;


        public ViewHolderItem(@org.checkerframework.checker.nullness.qual.NonNull View itemView, Context context) {
            super(itemView);

            tvBatchDate  = itemView.findViewById(R.id.tv_expiry_value);
            tvBatchCode= itemView.findViewById(R.id.tv_batch_value);
            tvUomQty = itemView.findViewById(R.id.tv_curr_stock_value);
        }
    }
    public void updateList(ArrayList<BatchArrayList> list) {
        itemList = list;
        notifyDataSetChanged();
    }
}
