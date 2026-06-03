package com.product.sfa.actionhistory.outofstkah;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock.KpiOutOfStkAccesLocationActivity;
import com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock.KpiOutOfStockBrandAdapter;
import com.product.sfa.R;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class OutOfStockAHBrandNewAdapter extends RecyclerView.Adapter<OutOfStockAHBrandNewAdapter.MyViewHolder> {
    private ArrayList<BrandDataModel> outOfStockHomeArrayLists;
    private Context context;
    String header_id;


    public OutOfStockAHBrandNewAdapter(Context context, ArrayList<BrandDataModel> outOfStockHomeArrayLists,String headerId) {
        this.outOfStockHomeArrayLists = outOfStockHomeArrayLists;
        this.context = context;
        this.header_id = headerId;

    }

    @Override
    public OutOfStockAHBrandNewAdapter.MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.out_of_stock_ahhome_adapter, parent, false);
        return new OutOfStockAHBrandNewAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(OutOfStockAHBrandNewAdapter.MyViewHolder holder, int position) {
        final BrandDataModel model = outOfStockHomeArrayLists.get(position);
//        holder.iv_imageGallery.setImageResource(model.getBrandimg());
        if(model.getBrd_img().equals("")){
            Picasso.get().load(R.drawable.image).into(holder.iv_imageGallery);
        }
        else {
            Picasso.get().load(model.getBrd_img()).into(holder.iv_imageGallery);
        }
//        Picasso.get().load(model.getBrd_img()).into(holder.iv_imageGallery);
        holder.tvBrandName.setText(model.getBrd_name());
        holder.iv_imageGallery.setOnClickListener(view -> {
            Intent intent = new Intent(context, AHOutOfStockAccesLocationActivity.class);
            intent.putExtra("brandName", model.getBrd_name());
            intent.putExtra("brdId", model.getBrd_id());
//            intent.putExtra("customer_id", customer_id);
//            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("brdImage", model.getBrd_img());
            intent.putExtra("headerId", model.getHeaderId());
            intent.putExtra("flag", "P");
            intent.putExtra("fromPage", "totalHeader");
            intent.putExtra("access_point", "new");
//            intent.putExtra("fromPage", fromPage);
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
