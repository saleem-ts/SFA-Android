package com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingArrayList;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class KpiOutOfStkInitialmageAdapter extends RecyclerView.Adapter<KpiOutOfStkInitialmageAdapter.MyViewHolder> {

    private ArrayList<CaptureImageMerchandisingArrayList> outOfStockHomeArrayLists;
    private Context context;
    String fromPage, customer_id, transaction_id;


    public KpiOutOfStkInitialmageAdapter(Context context, ArrayList<CaptureImageMerchandisingArrayList> outOfStockHomeArrayLists) {
        this.outOfStockHomeArrayLists = outOfStockHomeArrayLists;
        this.context = context;
        this.fromPage = fromPage;
        this.customer_id = customer_id;
        this.transaction_id = transaction_id;

    }

    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.kpi_initial_out_of_stock_home_adapter, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        final CaptureImageMerchandisingArrayList model = outOfStockHomeArrayLists.get(position);
//        holder.iv_imageGallery.setImageResource(model.getBrandimg());
        if (model.getImageUrl().equals("")) {
            Picasso.get().load(R.drawable.ic_attach_image).into(holder.iv_imageGallery);
        } else {
            Picasso.get().load(model.getImageUrl()).into(holder.iv_imageGallery);
        }

    }


    @Override
    public int getItemCount() {
        return outOfStockHomeArrayLists.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView iv_imageGallery, ivTick;
        CardView cvParent;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            iv_imageGallery = itemView.findViewById(R.id.iv_image_OutOfStk_home);
            cvParent = itemView.findViewById(R.id.cv_OutOfStk_home_adapter_parent);
            ivTick = itemView.findViewById(R.id.iv_image_OutOfStk_home_tick);
        }
    }
}