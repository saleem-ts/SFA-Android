package com.product.sfa.KPIs.PromotionNormal;


import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.KPIs.PromotionNormal.PromotionDetailNormal.PromotionDetailActivity;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PromotionAdapter extends RecyclerView.Adapter<PromotionAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<PromotionListDataModel> promotionList;
    LanguageManager languageManager;




    public PromotionAdapter(Context cContext, ArrayList<PromotionListDataModel> promotionList) {
        this.cContext = cContext;
        this.promotionList = promotionList;
        languageManager = new LanguageManager(cContext);

    }

    @Override
    public PromotionAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_promotion, parent, false);
        return new PromotionAdapter.ViewHolderCustomer(view);


    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        final PromotionListDataModel model = promotionList.get(position);

        if(languageManager.getLang().equals("en")) {
            holder.tvPromotionDesc.setText(model.getPrmDescription());
        }
        else {
            holder.tvPromotionDesc.setText(model.getPrm_arabic_name());
        }
        holder.tvPromtionId.setText(model.getPrmNumber());
        //holder.customer_promotion.setText(String.valueOf(model.getType().charAt(0)).toUpperCase());
        if (model.getPrm_prt_id().toString().trim().equals("1")) {
            //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
            holder.customer_promotion.setBackgroundResource(R.drawable.fg);
        }
        if (model.getPrm_prt_id().toString().trim().equals("2")) {
            //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
            holder.customer_promotion.setBackgroundResource(R.drawable.pl);
        }
        if (model.getPrm_prt_id().toString().trim().equals("3")) {
            //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
            holder.customer_promotion.setBackgroundResource(R.drawable.al);
        }
        if (model.getPrm_prt_id().toString().trim().equals("4")) {
            //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
            holder.customer_promotion.setBackgroundResource(R.drawable.pl1);
        }
        if (model.getPrm_prt_id().toString().trim().equals("5")) {
            //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
            holder.customer_promotion.setBackgroundResource(R.drawable.al1);
        }

        if (model.getPrm_prt_id().toString().trim().equals("6")) {
            //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
            holder.customer_promotion.setBackgroundResource(R.drawable.plq);
        }
        if (model.getPrm_prt_id().toString().trim().equals("7")) {
            //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
            holder.customer_promotion.setBackgroundResource(R.drawable.alq);
        }
        holder.tvPromotionDate.setText(model.getPrmStartDate()+" "+ cContext.getResources().getString(R.string.to)+" "+model.getPrmEndDate());

        holder.rlDetails.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, PromotionDetailActivity.class);
            intent.putExtra("prm_id", model.getPrmId());
//            intent.putExtra("prm_start_date", model.getPrmStartDate());
//            intent.putExtra("prm_end_date", model.getPrmEndDate());
            intent.putExtra("prm_desc", model.getPrmDescription());
            intent.putExtra("prm_arabic_name", model.getPrm_arabic_name());
            intent.putExtra("prm_Number", model.getPrmNumber());
            intent.putExtra("prm_prt_id", model.getPrm_prt_id());
            intent.putExtra("PromoQualID", model.getPromoQualID());
            cContext.startActivity(intent);
        });
    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)

    @Override
    public int getItemCount() {
        return promotionList.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvPromtionId,tvPromotionDesc,tvPromotionDate;
        CardView PromotionList;
        RelativeLayout rlDetails;
        Button customer_promotion;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            customer_promotion = itemView.findViewById(R.id.btn_customer_icon_profile);
            tvPromtionId = itemView.findViewById(R.id.tv_prm_id_promotion_list_adapter);
            tvPromotionDesc = itemView.findViewById(R.id.tv_prm_description_promotion_list_adapter);
            tvPromotionDate = itemView.findViewById(R.id.tv_prm_date_promotion_list_adapter);
            PromotionList = itemView.findViewById(R.id.cv_promotion_list_adapter);
            rlDetails = itemView.findViewById(R.id.rl_details_promotion_list);

        }

    }

}