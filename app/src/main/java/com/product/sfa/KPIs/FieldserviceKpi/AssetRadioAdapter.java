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
import com.product.sfa.merchandising.coolertracking.RadioButtonArrayList;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class AssetRadioAdapter extends RecyclerView.Adapter<AssetRadioAdapter.MyViewHolder> {
    private Context oContext;
    private ArrayList<RadioButtonArrayList> radioButtonArrayLists;
            String fromPage;

    public AssetRadioAdapter(Context oContext, ArrayList<RadioButtonArrayList> radioButtonArrayLists,String fromPage) {
        this.oContext = oContext;
        this.radioButtonArrayLists = radioButtonArrayLists;
        this.fromPage = fromPage;
    }

    @NonNull
    @NotNull
    @Override
    public AssetRadioAdapter.MyViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_filter_by_status, parent, false);
        return new AssetRadioAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull AssetRadioAdapter.MyViewHolder holder, int position) {
        final RadioButtonArrayList model = radioButtonArrayLists.get(position);

        holder.tvItem.setText(model.getName());
        if (model.getSelect()) {
            holder.ivRadioButton.setImageResource(R.drawable.selected_radio);
        } else {
            holder.ivRadioButton.setImageResource(R.drawable.unselected_radio);
        }

    }

    @Override
    public int getItemCount()  {
        return radioButtonArrayLists.size();
    }
    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView ivRadioButton;
        TextView tvItem;
        RelativeLayout rel_parent;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            ivRadioButton = itemView.findViewById(R.id.iv_checkbox_filter_by_status);
            tvItem = itemView.findViewById(R.id.tv_item_name_filter_by_status);
            rel_parent = itemView.findViewById(R.id.rel_filter_by_status);
        }
    }
}
