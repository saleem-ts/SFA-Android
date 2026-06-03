package com.product.sfa.KPIs.PromotionNormal.PromotionQualification;


import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.promotion.promotiondetails.qualificationgroup.QualificationGroupDataModel;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class QualificationAdapter extends RecyclerView.Adapter<QualificationAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<QualificationGroupDataModel> productList;
    LanguageManager languageManager;


    public QualificationAdapter(Context cContext, ArrayList<QualificationGroupDataModel> productList) {
        this.cContext = cContext;
        this.productList = productList;
        languageManager = new LanguageManager(cContext);
    }

    @Override
    public QualificationAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_qualification, parent, false);
        return new QualificationAdapter.ViewHolderItem(view);


    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderItem holder, int position) {
        QualificationGroupDataModel model = productList.get(position);

        holder.tvPrdCode.setText(model.getPrdCode());
        if (languageManager.getLang().equals("en")) {
            holder.tvPrdBrand.setText(model.getPrdBrand());
            holder.tvPrdDesc.setText(model.getPrdDescription());
            holder.tvPrdCategory.setText(model.getPrdCategory());
            holder.tvPrdSubCategory.setText(model.getPrdSubCategory());
        } else {
            holder.tvPrdBrand.setText(model.getPrdBrandArabic());
            holder.tvPrdDesc.setText(model.getPrdDescriptionArabic());
            holder.tvPrdCategory.setText(model.getPrdCategoryArabic());
            holder.tvPrdSubCategory.setText(model.getPrdSubCategoryArabic());
        }

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvPrdCode, tvPrdBrand, tvPrdDesc, tvPrdCategory,tvDate,tvPrdSubCategory;
        RelativeLayout rlQualificationGroup;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvPrdCode = itemView.findViewById(R.id.tv_product_code_customer_inventory_adapter);
            tvPrdBrand = itemView.findViewById(R.id.tv_product_brand_customer_inventory_adapter);
            tvPrdDesc = itemView.findViewById(R.id.tv_prd_decsription_customer_inventory_adapter);
            tvPrdCategory = itemView.findViewById(R.id.tv_prd_category_customer_inventory_adapter);
            tvPrdSubCategory = itemView.findViewById(R.id.tv_prd_subcategory_customer_inventory_adapter);
            tvDate = itemView.findViewById(R.id.tv_prd_subcategory_date);
            rlQualificationGroup = itemView.findViewById(R.id.rl_customer_inventory_adapter);

        }
    }
}