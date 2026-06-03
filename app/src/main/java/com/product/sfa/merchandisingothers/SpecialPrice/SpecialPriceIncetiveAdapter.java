package com.product.sfa.merchandisingothers.SpecialPrice;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import java.util.ArrayList;

public class SpecialPriceIncetiveAdapter extends RecyclerView.Adapter<SpecialPriceIncetiveAdapter.ViewHolderItem> {
    private Context cContext;
    private ArrayList<IncentiveArrayList> item_list;
    String allocate;
    SpecialPriceListner listner;

    private boolean isEditing = false;
    public SpecialPriceIncetiveAdapter(Context cContext, ArrayList<IncentiveArrayList> item_list, String allocate) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.allocate = allocate;
        this.listner = (SpecialPriceListner) cContext;


    }

    @NonNull
    @Override
    public SpecialPriceIncetiveAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.incentive_adapter, parent, false);
        return new ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(@NonNull SpecialPriceIncetiveAdapter.ViewHolderItem holder, int position) {

        IncentiveArrayList model = item_list.get(position);
        holder.tvLevel.setText(model.getLevel());
        holder.tvMinPercent.setText(model.getMinPercent() +"%");
        holder.tvMaxPercent.setText(model.getMaxPercent()+"%");
        holder.tvIncentive.setText(model.getIncentive()+"%");
        holder.Percent_diffeval.setText(model.getPricePercentDiff());
   }


    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvLevel, tvMinPercent, tvMaxPercent, tvIncentive,Percent_diffeval;
        EditText etUpdatePrice;
        CardView cvEditPrice;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvLevel = itemView.findViewById(R.id.tv_Level);
            tvMinPercent = itemView.findViewById(R.id.tv_MinVal);
            tvMaxPercent = itemView.findViewById(R.id.tv_MaxVal);
         //   tvPriceRange = itemView.findViewById(R.id.tv_cs_price_range);
            tvIncentive = itemView.findViewById(R.id.tv_calculatedIncentive);
            Percent_diffeval = itemView.findViewById(R.id.Percent_diffeval);


        }
    }

    public void updateAllocateValue(String newAllocate) {
        this.allocate = newAllocate;  // Update the allocate value inside adapter
        notifyDataSetChanged();       // Refresh UI
    }


}