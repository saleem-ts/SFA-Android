package com.product.sfa.merchandisingothers.outofstock;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.utils.ColorUtil;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class OutOfStockItemsAdapter extends RecyclerView.Adapter<OutOfStockItemsAdapter.ViewHolderCustomer>{

    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }
    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }

    private Context cContext;
    private ArrayList<OutOfStockItemsCustomerListDataModel> product_list;

    public OutOfStockItemsAdapter(Context cContext, ArrayList<OutOfStockItemsCustomerListDataModel> product_list) {
        this.cContext = cContext;
        this.product_list = product_list;
    }

    @Override
    public OutOfStockItemsAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_out_of_stock_items_adapter, parent, false);
        return new OutOfStockItemsAdapter.ViewHolderCustomer(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(OutOfStockItemsAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final OutOfStockItemsCustomerListDataModel model = product_list.get(position);
        holder.tvItemName.setText(model.getCustomerName());
        holder.tvItemCode.setText(model.getCustomerCode());
        holder.tvDate.setText(model.getDate());
        //holder.btnFirst.setText(model.getFirst_letter());
        if (model.getCustomerName().length() > 0) {
            holder.btnFirst.setText(String.valueOf(model.getCustomerName().charAt(0)).toUpperCase());

        }
        holder.btnFirst.setBackgroundTintList(ColorStateList.valueOf(ColorUtil.getColorFromHEXCOLORS(position)));
        holder.tvTime.setText(model.getTime());
        //holder.tvItemCode.setText(model.getUpc());
    }
    @Override
    public int getItemViewType(int position) {
        return getViewType();
    }

    @Override
    public int getItemCount() {
        return product_list.size();
    }


    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {


        TextView tvItemName;
        TextView tvItemCode;
        TextView tvDate;
        TextView btnFirst;
        TextView tvTime;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tv_PName);
            tvItemCode = itemView.findViewById(R.id.tv_PCode);
            tvDate = itemView.findViewById(R.id.tv_Date);
            tvTime = itemView.findViewById(R.id.tv_Time);
            btnFirst = itemView.findViewById(R.id.btn_customer_icon);
        }
    }

    public void updateList(ArrayList<OutOfStockItemsCustomerListDataModel> list) {
        product_list = list;
        notifyDataSetChanged();

    }

}
