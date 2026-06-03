package com.product.sfa.actionhistory.outofstkah;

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
import com.product.sfa.merchandisingothers.outofstk.outofstockdetail.OutOfStockDetailAdapter;
import com.product.sfa.merchandisingothers.outofstk.outofstockdetail.OutOfStockDetailArrayList;
import com.product.sfa.merchandisingothers.outofstk.outofstockdetail.OutOfStockDetailList;
import com.product.sfa.utils.sqlite.adapter.mechandising.OuOfStockItemPricingHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockCaptureImageTableAdapter;

import java.util.ArrayList;

public class AHOutOfStockDetailAdapter extends RecyclerView.Adapter<AHOutOfStockDetailAdapter.MyViewHolder> {

    private ArrayList<OutOfStockDetailArrayList> outOfStockDetailArrayLists;
    private Context context;
    String flag;
    String accessPoint;
    String fromPage;
    Boolean isLocationExist = false;
    String brdId,customer_id,transaction_id;

    public AHOutOfStockDetailAdapter(Context context, ArrayList<OutOfStockDetailArrayList> outOfStockDetailArrayLists, String fromPage, String brdId,String customer_id,String transaction_id) {
        this.outOfStockDetailArrayLists = outOfStockDetailArrayLists;
        this.context = context;
        this.fromPage = fromPage;
        this.brdId = brdId;
        this.customer_id = customer_id;
        this.transaction_id = transaction_id;
    }

    @NonNull
    @Override
    public AHOutOfStockDetailAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.out_of_stock_detail_adapter, parent, false);
        return new AHOutOfStockDetailAdapter.MyViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull AHOutOfStockDetailAdapter.MyViewHolder holder, int position) {
        OutOfStockCaptureImageTableAdapter.init(context);
        OuOfStockItemPricingHeaderTableAdapter.init(context);
        final OutOfStockDetailArrayList model = outOfStockDetailArrayLists.get(position);

        holder.tvAccessPoint.setText(model.getAccessPoint());
        int initialCount = OutOfStockCaptureImageTableAdapter.getImageAHCountInitial(transaction_id, model.getBrandName(), customer_id, model.getAccessPoint());
        int finalCount = OutOfStockCaptureImageTableAdapter.getImageAhCountFinal(transaction_id, model.getBrandName(),customer_id, model.getAccessPoint());
        int pricingCount = OuOfStockItemPricingHeaderTableAdapter.getAHPricingCount(transaction_id, model.getBrandName(), customer_id, model.getAccessPoint());
        if (fromPage.equals("ahHome") || fromPage.equals("kpi")) {
            if (initialCount > 0 || finalCount > 0 || pricingCount > 0) {
                holder.rlOutOfDetail.setBackground(context.getResources().getDrawable(R.drawable.button_home_white, null));
                holder.rlOutOfDetail.setAlpha(1f);
                holder.rlOutOfDetail.setClickable(true);
                holder.rlOutOfDetail.setEnabled(true);

//                isLocationExist = true;

            } else {
                holder.rlOutOfDetail.setBackground(context.getResources().getDrawable(R.drawable.button_home_grey, null));
                holder.rlOutOfDetail.setAlpha(0.3f);
                holder.rlOutOfDetail.setClickable(false);
                holder.rlOutOfDetail.setEnabled(false);
//                isLocationExist = false;
            }
        }
//        else if(fromPage.equals("ahHome")){
//            float initialCount1 = OutOfStockCaptureImageTableAdapter.getImageCountInitialForAhHome(model.getBrandName(),model.getAccessPoint());
//            float finalCount1 = OutOfStockCaptureImageTableAdapter.getImageCountFinalForAhHome(model.getBrandName(),model.getAccessPoint());
//            float pricingCount1 = OuOfStockItemPricingHeaderTableAdapter.getPricingCountForAhHome(model.getBrandName(),model.getAccessPoint());
//
//            if(initialCount1 > 0 || finalCount1 > 0 || pricingCount1 > 0){
//                holder.rlOutOfDetail.setBackground(context.getResources().getDrawable(R.drawable.button_home_white, null));
//                holder.rlOutOfDetail.setAlpha(1f);
//                holder.rlOutOfDetail.setClickable(true);
//                holder.rlOutOfDetail.setEnabled(true);
//
////                isLocationExist = true;
//
//            }
//            else {
//                holder.rlOutOfDetail.setBackground(context.getResources().getDrawable(R.drawable.button_home_grey, null));
//                holder.rlOutOfDetail.setAlpha(0.3f);
//                holder.rlOutOfDetail.setClickable(false);
//                holder.rlOutOfDetail.setEnabled(false);
////                isLocationExist = false;
//            }
//        }
//        if(fromPage.equals("ah")){
//            holder.rlOutOfDetail.setOnClickListener(view -> {
//                if(isLocationExist) {
//                    Intent intent = new Intent(context, OutOfStockDetailList.class);
//
//                    intent.putExtra("brandName", model.getBrandName());
//                    intent.putExtra("accessPoints", model.getAccessPoint());
//                    intent.putExtra("customer_id", model.getCusId());
//                    intent.putExtra("transaction_id", model.getTransactionId());
//                    intent.putExtra("brdImage", model.getBrdImage());
//                    intent.putExtra("pKey", model.getHeaderKey());
//                    intent.putExtra("fromPage", fromPage);
//                    context.startActivity(intent);
//                }
//
//            });
//        }
//        else {
        holder.rlOutOfDetail.setOnClickListener(view -> {
            Intent intent = new Intent(context, AHOutOfStockDetailList.class);

            intent.putExtra("brandName", model.getBrandName());
            intent.putExtra("accessPoints", model.getAccessPoint());
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("brdImage", model.getBrdImage());
            intent.putExtra("pKey", model.getHeaderKey());
            intent.putExtra("fromPage", fromPage);
            intent.putExtra("brdId", brdId);
            context.startActivity(intent);

        });
//        }
//

        if (fromPage.equals("customerOperation")) {
            if (initialCount > 0 & finalCount > 0 & pricingCount > 0) {
                holder.ivTick.setVisibility(View.VISIBLE);
                holder.ivEdit.setVisibility(View.GONE);
            } else if ((initialCount <= 0 & finalCount <= 0 & pricingCount <= 0)) {
                holder.ivTick.setVisibility(View.GONE);
                holder.ivEdit.setVisibility(View.GONE);

            }
//        else if((initialCount > 0 & finalCount > 0 & pricingCount > 0)) {
            else {
                holder.ivTick.setVisibility(View.GONE);
                holder.ivEdit.setVisibility(View.VISIBLE);

            }
        }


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