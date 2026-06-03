package com.product.sfa.KPIs.FieldserviceKpi;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandising.coolertracking.CheckBoxArrayList;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;


public class AssetCheckBoxAdapter extends RecyclerView.Adapter<AssetCheckBoxAdapter.MyViewHolder>{
    private Context oContext;
    private ArrayList<CheckBoxArrayList> checkBoxArrayLists;
    String fromPage;

    public AssetCheckBoxAdapter(Context oContext, ArrayList<CheckBoxArrayList> checkBoxArrayLists,String fromPage) {
        this.oContext = oContext;
        this.checkBoxArrayLists = checkBoxArrayLists;
        this.fromPage = fromPage;
    }
    @NonNull
    @NotNull
    @Override
    public AssetCheckBoxAdapter.MyViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_filter_by_status, parent, false);
        return new AssetCheckBoxAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull AssetCheckBoxAdapter.MyViewHolder holder, int position) {
        final CheckBoxArrayList model = checkBoxArrayLists.get(position);
        holder.tvItem.setText(model.getName());
        if (model.getSelect()) {
            holder.ivCheckBox.setImageResource(R.drawable.checked);
        } else {
            holder.ivCheckBox.setImageResource(R.drawable.unselected);
        }

    }

    @Override
    public int getItemCount() {
        return checkBoxArrayLists.size();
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
