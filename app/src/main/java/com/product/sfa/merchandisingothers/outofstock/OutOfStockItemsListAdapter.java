package com.product.sfa.merchandisingothers.outofstock;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class OutOfStockItemsListAdapter extends RecyclerView.Adapter<OutOfStockItemsListAdapter.ViewHolderCustomer>{

    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }
    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }

    private Context cContext;
    private ArrayList<OutOfStockItemsListDataModel> product_list;

    public OutOfStockItemsListAdapter(Context cContext, ArrayList<OutOfStockItemsListDataModel> product_list) {
        this.cContext = cContext;
        this.product_list = product_list;
    }

    @Override
    public OutOfStockItemsListAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_out_of_stock_items_list_adapter, parent, false);
        return new OutOfStockItemsListAdapter.ViewHolderCustomer(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(OutOfStockItemsListAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final OutOfStockItemsListDataModel model = product_list.get(position);
        holder.tvPcode.setText(model.getPCode());
        holder.tvItemBrand.setText(model.getItem_Brand());
        holder.tvCompanyName.setText(model.getCompany_Name());
        holder.tvPCategory.setText(model.getPCategory());
        holder.tvPSubCategory.setText(model.getPSubCategory());
        holder.tvPrd_id.setText(model.getPrd_id());

        holder.rl.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, OutOfStockItemsActivity.class);
            intent.putExtra("PCode", model.getPCode());
            intent.putExtra("Item_Brand", model.getItem_Brand());
            intent.putExtra("Company_Name", model.getCompany_Name());
            intent.putExtra("PCategory", model.getPCategory());
            intent.putExtra("PSubCategory", model.getPSubCategory());
            intent.putExtra("Prd_id", model.getPrd_id());
            cContext.startActivity(intent);
        });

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


        TextView tvPcode;
        TextView tvItemBrand;
        TextView tvCompanyName;
        TextView tvPCategory;
        TextView tvPSubCategory;
        TextView tvPrd_id;
        RelativeLayout rl;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvPcode = itemView.findViewById(R.id.tv_PCode_OutOfStockItemsListAdapter);
            tvItemBrand = itemView.findViewById(R.id.tv_item_brand_OutOfStockItemsListAdapter);
            tvCompanyName = itemView.findViewById(R.id.tv_cmpny_name_OutOfStockItemsListAdapter);
            tvPCategory = itemView.findViewById(R.id.tv_PCategory_OutOfStockItemsListAdapter);
            tvPSubCategory = itemView.findViewById(R.id.tv_PSubCategory_OutOfStockItemsListAdapter);
            tvPrd_id = itemView.findViewById(R.id.tvPrd_id);
            rl=itemView.findViewById(R.id.OutOfStockItemsListAdapter);
        }
    }

    public void updateList(ArrayList<OutOfStockItemsListDataModel> list) {
        product_list = list;
        notifyDataSetChanged();

    }

}
