package com.product.sfa.customer.customeroperation.filter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class FilterBySubCategoryAdapter extends RecyclerView.Adapter<FilterBySubCategoryAdapter.MyViewHolder> {


    private Context oContext;
    private ArrayList<FilterBySubCategoryArrayList> filterBySubCategoryArrayLists;
    private String fltPage;


    public FilterBySubCategoryAdapter(Context oContext, ArrayList<FilterBySubCategoryArrayList> filterBySubCategoryArrayLists, String fltPage) {
        this.oContext = oContext;
        this.filterBySubCategoryArrayLists = filterBySubCategoryArrayLists;
        this.fltPage = fltPage;
        FilterTableAdapter.init(oContext);
        CategoryTableAdapter.init(oContext);
    }

    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_filter_by_status, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        try {
            final FilterBySubCategoryArrayList model = filterBySubCategoryArrayLists.get(position);

            holder.tvItem.setText(model.getName());
            if (model.getSelect()) {
                holder.ivCheckBox.setImageResource(R.drawable.selected);
            } else {
                holder.ivCheckBox.setImageResource(R.drawable.unselected);
            }
            holder.rel_parent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getSelect()) {
                        model.setSelect(false);
                        FilterTableAdapter.deleteAFilterWithType(fltPage, oContext.getString(R.string.flt_type_subcat), model.getId());

                    } else {
                        model.setSelect(true);
                        FilterTableAdapter.insertFilter(model.getId(), model.getName(), fltPage, oContext.getString(R.string.flt_type_subcat));
                        FilterTableAdapter.insertFilter(model.getCatID(),
                                CategoryTableAdapter.getCatNameFromID(model.getCatID()), fltPage, oContext.getString(R.string.flt_type_cat));
                    }
                    notifyItemChanged(position);
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(oContext.getResources().getString(R.string.alert), fullMessage, oContext.getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public int getItemCount() {
        return filterBySubCategoryArrayLists.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(oContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView ivCheckBox;
        TextView tvItem;
        RelativeLayout rel_parent;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCheckBox = itemView.findViewById(R.id.iv_checkbox_filter_by_status);
            tvItem = itemView.findViewById(R.id.tv_item_name_filter_by_status);
            rel_parent = itemView.findViewById(R.id.rel_filter_by_status);
        }
    }
}
