package com.product.sfa.KPIs.PromotionNormal.PromotionDetailNormal;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.sqlite.model.PromoRangeDataModel;

import java.util.ArrayList;

public class PromotionDetailAdapter extends RecyclerView.Adapter<PromotionDetailAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<PromoRangeDataModel> rangeList;




    public PromotionDetailAdapter(Context cContext, ArrayList<PromoRangeDataModel> rangeList) {
        this.cContext = cContext;
        this.rangeList = rangeList;

    }


    @NonNull
    @Override
    public PromotionDetailAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_promotion_detail, parent, false);
        return new PromotionDetailAdapter.ViewHolderCustomer(view);


    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        final PromoRangeDataModel model = rangeList.get(position);

        holder.tvMinQty.setText( String.valueOf(model.getPrr_MinValue()));
        holder.tvMaxQty.setText(String.valueOf(model.getPrr_MaxValue()));
        holder.tvAssQty.setText(String.valueOf(model.getPrr_Value()));

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)

    @Override
    public int getItemCount() {
        return rangeList.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvMinQty,tvMaxQty,tvAssQty;
        ConstraintLayout constRangeAdapter;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvMinQty = itemView.findViewById(R.id.tv_min_qua_qty_promotion_range_adapter);
            tvMaxQty = itemView.findViewById(R.id.tv_max_qua_qty_promotion_range_adapter);
            tvAssQty = itemView.findViewById(R.id.tv_ass_qty_promotion_range_adapter);
            constRangeAdapter = itemView.findViewById(R.id.const_promotion_range_adapter);

        }

    }
}