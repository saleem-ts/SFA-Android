package com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock;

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

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.outofstk.outofstockdetail.OutOfStockDetailArrayList;
import com.product.sfa.utils.sqlite.adapter.mechandising.OuOfStockItemPricingHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockCaptureImageTableAdapter;

import java.util.ArrayList;

public class KpiOutOfStkAccesLocationAdapter extends RecyclerView.Adapter<KpiOutOfStkAccesLocationAdapter.MyViewHolder> {

    private ArrayList<OutOfStockDetailArrayList> outOfStockDetailArrayLists;
    private Context context;
    String flag;
    String accessPoint;
    String fromPage;
    Boolean isLocationExist = false;
    String brdId, headerId,brdImg,brandName;

    public KpiOutOfStkAccesLocationAdapter(Context context, ArrayList<OutOfStockDetailArrayList> outOfStockDetailArrayLists, String fromPage,String brdImg,String headerId,String brandName) {
        this.outOfStockDetailArrayLists = outOfStockDetailArrayLists;
        this.context = context;
        this.fromPage = fromPage;
        this.brdImg = brdImg;
        this.headerId = headerId;
        this.brandName = brandName;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.out_of_stock_detail_adapter, parent, false);
        return new MyViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        OutOfStockCaptureImageTableAdapter.init(context);
        OuOfStockItemPricingHeaderTableAdapter.init(context);
        final OutOfStockDetailArrayList model = outOfStockDetailArrayLists.get(position);

        holder.tvAccessPoint.setText(model.getAccessPoint());

        holder.rlOutOfDetail.setOnClickListener(view -> {
            Intent intent = new Intent(context, KpiOutOfStkDetailActivity.class);

            intent.putExtra("brandName", brandName);
            intent.putExtra("accessPoints", model.getAccessPoint());
            intent.putExtra("accessLocationId", model.getAccessLocationId());
            intent.putExtra("headerId", headerId);
            intent.putExtra("brdImg", brdImg);
            intent.putExtra("fromPage", fromPage);
            context.startActivity(intent);

        });

    }


    @Override
    public int getItemCount() {
        return outOfStockDetailArrayLists.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {


        TextView tvAccessPoint;
        TextView tvLocation;
        TextView tvBrandName;
        ImageView ivBrandImage;
        ImageView ivTick;
        ImageView ivEdit;
        CardView rlOutOfDetail;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAccessPoint = itemView.findViewById(R.id.tv_AccessPoint);
//            tvLocation= itemView.findViewById(R.id.tv_OutOfStk_Location);
//            tvBrandName= itemView.findViewById(R.id.tv_brand_name);
//            ivBrandImage= itemView.findViewById(R.id.iv_Brand);
            ivTick = itemView.findViewById(R.id.iv_Done);
            ivEdit = itemView.findViewById(R.id.iv_Edit);
            rlOutOfDetail = itemView.findViewById(R.id.rl_OutOfStock_Detail_Adapter);

        }
    }

    public void updateList(ArrayList<OutOfStockDetailArrayList> list) {
        outOfStockDetailArrayLists = list;
        notifyDataSetChanged();

    }
}
