package com.product.sfa.KPIs.PromotionNormal.PromotionCustomer;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.utils.ColorUtil;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerAdapter extends  RecyclerView.Adapter<CustomerAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<PromotionListDataModel> customerList;
    LanguageManager languageManager;


    public CustomerAdapter(Context cContext, ArrayList<PromotionListDataModel> productList) {
        this.cContext = cContext;
        this.customerList = productList;
        languageManager = new LanguageManager(cContext);
    }
    @Override
    public CustomerAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_customer, parent, false);
        return new CustomerAdapter.ViewHolderItem(view);
    }

    @Override
    public void onBindViewHolder(CustomerAdapter.@NonNull ViewHolderItem holder, int position) {

        final PromotionListDataModel model = customerList.get(position);
        holder.customer_alphabet.setBackgroundTintList(ColorStateList.valueOf(ColorUtil.getColorFromHEXCOLORS(position)));

        holder.tvPrdCode.setText( String.valueOf(model.getCust_code()));
        holder.tvPrdDesc.setText( String.valueOf(model.getCust_name()));
        holder.tvPrdCategory.setText( String.valueOf(model.getPrmStartDate()));
        holder.tvPrdSubCategory.setText( String.valueOf(model.getPrmEndDate()));

        if (model.getCust_name().length() > 0) {
            holder.customer_alphabet.setText(String.valueOf(model.getCust_name().charAt(0)).toUpperCase());
        }


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public int getItemCount() {
        return customerList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvPrdCode, tvPrdBrand, tvPrdDesc, tvPrdCategory,tvDate,tvPrdSubCategory,customer_alphabet;
        RelativeLayout rlQualificationGroup;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvPrdCode = itemView.findViewById(R.id.tv_product_code_customer_inventory_adapter);
            tvPrdDesc = itemView.findViewById(R.id.tv_prd_decsription_customer_inventory_adapter);
            tvPrdCategory = itemView.findViewById(R.id.tv_prd_category_customer_inventory_adapter);
            tvPrdSubCategory = itemView.findViewById(R.id.tv_prd_subcategory_customer_inventory_adapter);
            tvDate = itemView.findViewById(R.id.tv_prd_subcategory_date);
            rlQualificationGroup = itemView.findViewById(R.id.rl_customer_inventory_adapter);
            customer_alphabet = itemView.findViewById(R.id.tv_inner_relative_adapter);

        }
    }
    public void updateList(ArrayList<PromotionListDataModel> list) {
        customerList = list;
        notifyDataSetChanged();

    }
}