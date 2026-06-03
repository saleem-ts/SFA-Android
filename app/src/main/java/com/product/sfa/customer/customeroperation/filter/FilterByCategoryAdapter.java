package com.product.sfa.customer.customeroperation.filter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;

import net.cachapa.expandablelayout.ExpandableLayout;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
public class FilterByCategoryAdapter extends RecyclerView.Adapter<FilterByCategoryAdapter.MyViewHolder> {

    private Context cContext;
    private ArrayList<FilterByCategoryArrayList> filterByCategoryArrayLists;
    private ArrayList<FilterBySubCategoryArrayList> filterBySubCategoryArrayLists;
    private String fltPage;

    public FilterByCategoryAdapter(Context cContext, ArrayList<FilterByCategoryArrayList> filterByCategoryArrayLists,
                                   ArrayList<FilterBySubCategoryArrayList> filterBySubCategoryArrayLists) {
        this.cContext = cContext;
        this.filterByCategoryArrayLists = filterByCategoryArrayLists;
        this.filterBySubCategoryArrayLists = filterBySubCategoryArrayLists;
        FilterTableAdapter.init(cContext);
        SubCategoryTableAdapter.init(cContext);

    }

    public FilterByCategoryAdapter(Context cContext, ArrayList<FilterByCategoryArrayList>
            filterByCategoryArrayLists, ArrayList<FilterBySubCategoryArrayList>
                                           filterBySubCategoryArrayLists, String fltPage) {
        this.cContext = cContext;
        this.filterByCategoryArrayLists = filterByCategoryArrayLists;
        this.filterBySubCategoryArrayLists = filterBySubCategoryArrayLists;
        this.fltPage = fltPage;
    }

    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_filter_by_category, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        try {
            FilterByCategoryArrayList model = filterByCategoryArrayLists.get(position);
            holder.tvItem.setText(model.getName());
            if (model.getSelect()) {
                FilterTableAdapter.insertFilter(model.getId(), model.getName(), fltPage, cContext.getString(R.string.flt_type_cat));
                holder.ivCheckBox.setImageResource(R.drawable.selected);
            } else {
                FilterTableAdapter.deleteAFilterWithType(fltPage, cContext.getString(R.string.flt_type_cat), model.getId());
                holder.ivCheckBox.setImageResource(R.drawable.unselected);
            }

            if (model.getExpand()) {
                holder.expandableLayout.expand();
                holder.ivArrow.animate().rotation(90).start();
            } else {
                holder.expandableLayout.collapse();
                holder.ivArrow.animate().rotation(0).start();
            }
            holder.tvItem.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (isSubCatExists(model.getId())) {
                        if (model.getExpand()) {
                            model.setExpand(false);
                        } else {
                            model.setExpand(true);
                        }
                        notifyItemChanged(position);
                    } else {
                        ArrayList<FilterBySubCategoryArrayList> tempList = SubCategoryTableAdapter.getAllSubCatWithCatID4Filter(model.getId());
                        if (tempList.size() == 0) {
                            if (model.getExpand()) {
                                model.setExpand(false);
                            } else {
                                model.setExpand(true);
                            }
                        } else {
                            filterBySubCategoryArrayLists.addAll(SubCategoryTableAdapter.getAllSubCatWithCatID4Filter(model.getId()));
                            model.setExpand(true);
                        }
                        notifyItemChanged(position);

                    }
                }
            });
            holder.ivCheckBox.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getSelect()) {
                        FilterTableAdapter.deleteAFilterWithType(fltPage, cContext.getString(R.string.flt_type_cat), model.getId());
                        model.setSelect(false);
                        unCheckAll(model.getId());

                    } else {
                        model.setSelect(true);
                        FilterTableAdapter.insertFilter(model.getId(), model.getName(), fltPage, cContext.getString(R.string.flt_type_cat));
                        checkAll(model.getId());
                    }
                    notifyItemChanged(position);
                }
            });

            //subCatRV
            LinearLayoutManager layoutManager = new LinearLayoutManager(cContext, LinearLayoutManager.VERTICAL, false);
            holder.rvSubCat.setLayoutManager(layoutManager);
            FilterBySubCategoryAdapter filterBySubCategoryAdapter = new FilterBySubCategoryAdapter(cContext, getSubCatByID(model.getId()), fltPage);
            holder.rvSubCat.setAdapter(filterBySubCategoryAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
    }

    @Override
    public int getItemCount() {
        return filterByCategoryArrayLists.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView ivCheckBox, ivArrow;
        TextView tvItem;
        ExpandableLayout expandableLayout;
        RecyclerView rvSubCat;
        RelativeLayout relParent;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            ivCheckBox = itemView.findViewById(R.id.iv_checkbox_filter_by_category);
            ivArrow = itemView.findViewById(R.id.iv_expand_arrow);
            tvItem = itemView.findViewById(R.id.tv_item_name_filter_by_category);
            expandableLayout = itemView.findViewById(R.id.exp_filter_by_cat);
            rvSubCat = itemView.findViewById(R.id.rv_sub_cat);
            relParent = itemView.findViewById(R.id.rel_parent_cat);
        }


    }

    private ArrayList<FilterBySubCategoryArrayList> getSubCatByID(String headID) {
        ArrayList<FilterBySubCategoryArrayList> model = new ArrayList<>();
        for (int i = 0; i < filterBySubCategoryArrayLists.size(); i++) {
            FilterBySubCategoryArrayList list = filterBySubCategoryArrayLists.get(i);
            if (list.getCatID().equals(headID)) {
                model.add(list);
            }
        }
        return model;
    }

    private void checkAll(String HeadID) {
        for (int i = 0; i < filterBySubCategoryArrayLists.size(); i++) {
            FilterBySubCategoryArrayList list = filterBySubCategoryArrayLists.get(i);
            if (list.getCatID().equals(HeadID)) {
                list.setSelect(true);
                FilterTableAdapter.insertFilter(list.getId(),list.getName(),fltPage,cContext.getString(R.string.flt_type_subcat));
            }
        }

    }

    private void unCheckAll(String HeadID) {
        for (int i = 0; i < filterBySubCategoryArrayLists.size(); i++) {
            FilterBySubCategoryArrayList list = filterBySubCategoryArrayLists.get(i);
            if (list.getCatID().equals(HeadID)) {
                list.setSelect(false);
                FilterTableAdapter.deleteAllFilterWithType(fltPage,cContext.getString(R.string.flt_type_subcat));
            }
        }

    }

    private  Boolean isSubCatExists(String catId){
        for (int i = 0; i < filterBySubCategoryArrayLists.size(); i++) {
            FilterBySubCategoryArrayList list = filterBySubCategoryArrayLists.get(i);
            if (list.getCatID().equals(catId)) {
                return true;
            }
        }
        return false;
    }

}

