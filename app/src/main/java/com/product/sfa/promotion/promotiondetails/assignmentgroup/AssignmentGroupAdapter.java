package com.product.sfa.promotion.promotiondetails.assignmentgroup;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.promotion.promotiondetails.qualificationgroup.QualificationGroupDataModel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AssignmentGroupAdapter extends RecyclerView.Adapter<AssignmentGroupAdapter.ViewHolderItem> implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<QualificationGroupDataModel> productList;
    LanguageManager languageManager;


    public AssignmentGroupAdapter(Context cContext, ArrayList<QualificationGroupDataModel> productList) {
        this.cContext = cContext;
        this.productList = productList;
        languageManager = new LanguageManager(cContext);
    }
    @Override
    public AssignmentGroupAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.qualification_group_adapter, parent, false);
        return new AssignmentGroupAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(AssignmentGroupAdapter.@NonNull ViewHolderItem holder, int position) {

        QualificationGroupDataModel model = productList.get(position);
        try {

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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }


    @Override
    public int getItemCount() {
        return productList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvPrdCode,tvPrdBrand,tvPrdDesc,tvPrdCategory,tvPrdSubCategory;
        RelativeLayout rlQualificationGroup;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvPrdCode = itemView.findViewById(R.id.tv_product_code_customer_inventory_adapter);
            tvPrdBrand = itemView.findViewById(R.id.tv_product_brand_customer_inventory_adapter);
            tvPrdDesc = itemView.findViewById(R.id.tv_prd_decsription_customer_inventory_adapter);
            tvPrdCategory = itemView.findViewById(R.id.tv_prd_category_customer_inventory_adapter);
            tvPrdSubCategory = itemView.findViewById(R.id.tv_prd_subcategory_customer_inventory_adapter);
            rlQualificationGroup = itemView.findViewById(R.id.rl_customer_inventory_adapter);

        }
    }
}