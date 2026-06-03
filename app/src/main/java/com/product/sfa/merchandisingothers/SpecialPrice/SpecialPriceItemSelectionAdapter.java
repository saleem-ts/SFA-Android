package com.product.sfa.merchandisingothers.SpecialPrice;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.multilanguage.LanguageManager;

import java.util.ArrayList;

public class SpecialPriceItemSelectionAdapter extends RecyclerView.Adapter<SpecialPriceItemSelectionAdapter.ViewHolderItem>{

    private Context cContext;
    private ArrayList<SpecialPriceDataModel> item_list;
String customer_id,payment_mode,transaction_id;
LanguageManager languageManager;
    public SpecialPriceItemSelectionAdapter(Context cContext, ArrayList<SpecialPriceDataModel> item_list,String customer_id,String payment_mode,String transaction_id) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.customer_id = customer_id;
        this.payment_mode = payment_mode;
        this.transaction_id = transaction_id;
        this.languageManager = new LanguageManager(cContext);

    }


    @Override
    public ViewHolderItem onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.special_price_item_selection_adapter, parent, false);
        return new ViewHolderItem(view);


    }

    @Override
    public void onBindViewHolder(ViewHolderItem holder, int position) {
        SpecialPriceDataModel model = item_list.get(position);
        holder.tvItemcode.setText(model.getPrd_code());
        if(languageManager.getLang().equals("en")) {
            holder.tvItemname.setText(model.getItm_name());
            holder.tvItemcat.setText(model.getCatName());
            holder.tvitemsubcat.setText(model.getSubCatName());
        }
        else
        {
            holder.tvItemname.setText(model.getItm_name_arabic());
            holder.tvItemcat.setText(model.getCatNameArabic());
            holder.tvitemsubcat.setText(model.getSubCatNameArabic());
        }

        if(model.getIs_available().equals("Y")){
            holder.ivTick.setVisibility(View.VISIBLE);
        }
        else
        {
            holder.ivTick.setVisibility(View.GONE);
        }
//        holder.rlHeader.setOnClickListener(view -> {
//
//        });
        holder.rlHeader.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, SpecialPriceItemActivity.class);
            intent.putExtra("customer_id",customer_id);
            intent.putExtra("Prd_id",(model.getPrd_id()));
            intent.putExtra("Prd_Code",(model.getPrd_code()));
            if(languageManager.getLang().equals("en")) {
                intent.putExtra("Itm_name", (model.getItm_name()));
                intent.putExtra("CatName", (model.getCatName()));
                intent.putExtra("SubCatName", (model.getSubCatName()));
            }else
            {
                intent.putExtra("Itm_name", (model.getItm_name_arabic()));
                intent.putExtra("CatName", (model.getCatNameArabic()));
                intent.putExtra("SubCatName", (model.getSubCatNameArabic()));
            }
            intent.putExtra("payment_mode",payment_mode);
            intent.putExtra("transaction_id",transaction_id);
//            intent.putExtra("HeadID",String.valueOf(model.getHeaderID()));
//            intent.putExtra("Status",(model.getStatus()));

            cContext.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvItemcode, tvItemname, tvItemtype,tvItemcat,tvitemsubcat,tvitembrand;
        RelativeLayout rlHeader;
        ImageView ivTick;
        public ViewHolderItem(View view) {
            super(view);
            tvItemcode = itemView.findViewById(R.id.tv_item_code);
            tvItemname = itemView.findViewById(R.id.tv_item_name);
           // tvItemtype = itemView.findViewById(R.id.tv_item_type);
            tvItemcat = itemView.findViewById(R.id.tv_item_category);
            tvitemsubcat = itemView.findViewById(R.id.tv_item_sub_category);
            rlHeader = itemView.findViewById(R.id.rl_collection_details);
            ivTick = itemView.findViewById(R.id.iv_tick);
        }
    }

    public void setPaymentMode(String paymentMode) {
        this.payment_mode = paymentMode; // Update the payment mode
        notifyDataSetChanged(); // Refresh the RecyclerView with new data
    }

}
