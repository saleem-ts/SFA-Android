package com.product.sfa.actionhistory.outofstkah;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.outofstk.OutOfStockHomeAdapter;
import com.product.sfa.merchandisingothers.outofstk.OutOfStockHomeArrayList;
import com.product.sfa.merchandisingothers.outofstk.outofstockdetail.OutOfStockDetailActivity;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.InnerLocationsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OuOfStockItemPricingHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockCaptureImageTableAdapter;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class AHOutOfStockBrandAdapter extends RecyclerView.Adapter<AHOutOfStockBrandAdapter.MyViewHolder> {

    private ArrayList<OutOfStockHomeArrayList> outOfStockHomeArrayLists;
    private Context context;
    String fromPage,customer_id,transaction_id;


    public AHOutOfStockBrandAdapter(Context context, ArrayList<OutOfStockHomeArrayList> outOfStockHomeArrayLists, String fromPage,String customer_id,String transaction_id) {
        this.outOfStockHomeArrayLists = outOfStockHomeArrayLists;
        this.context = context;
        this.fromPage = fromPage;
        this.customer_id = customer_id;
        this.transaction_id = transaction_id;

    }

    @NonNull
    @Override
    public AHOutOfStockBrandAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.out_of_stock_home_adapter, parent, false);
        return new AHOutOfStockBrandAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AHOutOfStockBrandAdapter.MyViewHolder holder, int position) {
        OutOfStockCaptureImageTableAdapter.init(context);
        OuOfStockItemPricingHeaderTableAdapter.init(context);
        InnerLocationsTableAdapter.init(context);

        final OutOfStockHomeArrayList model = outOfStockHomeArrayLists.get(position);
//        holder.iv_imageGallery.setImageResource(model.getBrandimg());
//        if(model.getBrdImage().equals("")){
//            Picasso.get().load(R.drawable.ic_attach_image).into(holder.iv_imageGallery);
//        }
//        else {
//            Picasso.get().load(model.getBrdImage()).into(holder.iv_imageGallery);
//        }
        Picasso.get().load(model.getBrdImage()).into(holder.iv_imageGallery);
        holder.tvBrandName.setText(model.getBrdName());
        holder.iv_imageGallery.setOnClickListener(view -> {
            Intent intent = new Intent(context, AHOutOfStockDetailActivity.class);
            intent.putExtra("brandName", model.getBrdName());
            intent.putExtra("brdId", model.getBrdId());
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("brdImage", model.getBrdImage());
            intent.putExtra("flag", "P");
            intent.putExtra("access_point", "new");
            intent.putExtra("fromPage", fromPage);
            context.startActivity(intent);

        });

        float initialCount = OutOfStockCaptureImageTableAdapter.getImageCountInitialTick(model.getTransactionId(), model.getBrdName());

        float finalCount = OutOfStockCaptureImageTableAdapter.getImageCountFinalTick(model.getTransactionId(), model.getBrdName());

        float pricingCount = OuOfStockItemPricingHeaderTableAdapter.getPricingCountTick(model.getTransactionId(), model.getBrdName(), model.getCusID());
        float AccessCount = InnerLocationsTableAdapter.getLocationCount();
        if (String.valueOf(AccessCount).equals(String.valueOf(initialCount)) && String.valueOf(AccessCount).equals(String.valueOf(finalCount)) && String.valueOf(AccessCount).equals(String.valueOf(pricingCount))) {
            holder.ivTick.setVisibility(View.VISIBLE);
        } else {
            holder.ivTick.setVisibility(View.GONE);
        }
        if (fromPage.equals("ah")) {
            if (initialCount > 0 || finalCount > 0 || pricingCount > 0) {
                holder.cvParent.setBackground(context.getResources().getDrawable(R.drawable.button_home_white1, null));
                holder.cvParent.setAlpha(1f);
                holder.cvParent.setClickable(true);
                holder.cvParent.setEnabled(true);


            } else {
                holder.cvParent.setBackground(context.getResources().getDrawable(R.drawable.button_home_grey1, null));
                holder.cvParent.setAlpha(0.3f);
                holder.cvParent.setClickable(false);
                holder.cvParent.setEnabled(false);
            }
        }
        Log.d("count", String.valueOf(initialCount));
        Log.d("count", String.valueOf(finalCount));
        Log.d("count", String.valueOf(pricingCount));
        Log.d("count", String.valueOf(AccessCount));

        if (fromPage.equals("ahHome") || fromPage.equals("kpi")) {
            float initialCount1 = OutOfStockCaptureImageTableAdapter.getImageCountInitialTick(transaction_id,model.getBrdName());
            float finalCount1 = OutOfStockCaptureImageTableAdapter.getImageCountFinalTick(transaction_id,model.getBrdName());
            float pricingCount1 = OuOfStockItemPricingHeaderTableAdapter.getPricingCountTick(transaction_id,model.getBrdName(),customer_id);
            if (initialCount1 > 0 || finalCount1 > 0 || pricingCount1 > 0) {
                holder.cvParent.setBackground(context.getResources().getDrawable(R.drawable.button_home_white1, null));
                holder.cvParent.setAlpha(1f);
                holder.cvParent.setClickable(true);
                holder.cvParent.setEnabled(true);

            } else {
                holder.cvParent.setBackground(context.getResources().getDrawable(R.drawable.button_home_grey1, null));
                holder.cvParent.setAlpha(0.3f);
                holder.cvParent.setClickable(false);
                holder.cvParent.setEnabled(false);
            }
        }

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
