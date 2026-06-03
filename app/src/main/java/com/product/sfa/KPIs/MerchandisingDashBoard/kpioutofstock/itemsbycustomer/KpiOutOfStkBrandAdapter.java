package com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock.itemsbycustomer;


import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock.KpiOutOfStkAccesLocationActivity;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.outofstk.OutOfStockHomeArrayList;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class KpiOutOfStkBrandAdapter extends RecyclerView.Adapter<KpiOutOfStkBrandAdapter.MyViewHolder> {

    private ArrayList<OutOfStockHomeArrayList> outOfStockHomeArrayLists;
    private Context context;
    String fromPage, customer_id, transaction_id;


    public KpiOutOfStkBrandAdapter(Context context, ArrayList<OutOfStockHomeArrayList> outOfStockHomeArrayLists) {
        this.outOfStockHomeArrayLists = outOfStockHomeArrayLists;
        this.context = context;
        this.fromPage = fromPage;
        this.customer_id = customer_id;
        this.transaction_id = transaction_id;

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.out_of_stock_home_adapter, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        final OutOfStockHomeArrayList model = outOfStockHomeArrayLists.get(position);
//        holder.iv_imageGallery.setImageResource(model.getBrandimg());
        if(model.getBrandImage().equals("")){
            Picasso.get().load(R.drawable.image).into(holder.iv_imageGallery);
        }
        else {
            Picasso.get().load(model.getBrandImage()).into(holder.iv_imageGallery);
        }
//        Picasso.get().load(model.getBrdImage()).into(holder.iv_imageGallery);
        holder.tvBrandName.setText(model.getBrdName());
        holder.iv_imageGallery.setOnClickListener(view -> {
            Intent intent = new Intent(context, KpiOutOfStkAccesLocationActivity.class);
            intent.putExtra("brandName", model.getBrdName());
            intent.putExtra("headerId", model.getHeaderId());
            intent.putExtra("brdImage", model.getBrandImage());
            intent.putExtra("fromPage", "ItemHeader");
            context.startActivity(intent);

        });

    }


    @Override
    public int getItemCount() {
        return outOfStockHomeArrayLists.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView iv_imageGallery, ivTick;
        CardView cvParent;
        TextView tvBrandName;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            iv_imageGallery = itemView.findViewById(R.id.iv_image_OutOfStk_home);
            cvParent = itemView.findViewById(R.id.cv_OutOfStk_home_adapter_parent);
            tvBrandName = itemView.findViewById(R.id.tv_BrandName_iv_image_OutOfStk_home);
            ivTick = itemView.findViewById(R.id.iv_image_OutOfStk_home_tick);
        }
    }
}