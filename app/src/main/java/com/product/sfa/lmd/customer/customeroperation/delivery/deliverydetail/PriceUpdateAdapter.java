package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.fontsettings.FontSharedPref;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PriceUpdateAdapter extends RecyclerView.Adapter<PriceUpdateAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<PriceUpdateDataModel> promoList;

    FragmentListner listener;

    public PriceUpdateAdapter(Context cContext, ArrayList<PriceUpdateDataModel> promoList){
        this.cContext=cContext;
        this.promoList=promoList;
        this.listener = (FragmentListner) cContext;
    }

    @NonNull
    @Override
    public PriceUpdateAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.price_update_adapter, parent, false);
        return new PriceUpdateAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull PriceUpdateAdapter.ViewHolderCustomer holder, int position) {
        final PriceUpdateDataModel model= promoList.get(position);
        holder.Itm_code.setText(model.getItm_code());
        holder.Itm_name.setText(model.getItm_name());
        holder.tvCurrentPrice.setText(model.getCurrentUomPrice());
        holder.tvUpdatedPrice.setText(model.getUpdatedUomPrice());
        holder.uomName.setText(model.getUomName());
        holder.tvItemDesc.setText(model.getItemDesc());
//      holder.etUpdatedPrice.clearFocus();
//        holder.tvUpdatedPrice.setEnabled(false);

///        holder.etUpdatedPrice.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//
//            }
//
//            @Override
//            public void onTextChanged(CharSequence s, int start, int before, int count) {
//
//            }
//
//            @Override
//            public void afterTextChanged(Editable s) {
//                if(s.toString().equals("")){
//                    holder.etUpdatedPrice.setText("0.00");
//                }else{
//                    holder.etUpdatedPrice.setText(s.toString());
//                }
//
//            }
//        });
        //holder.rl_main.setOnClickListener( {});
        holder.rl_main.setOnClickListener(v -> {
            listener.popUp(position);
        });
        holder.cvUpdatePrice.setOnClickListener(v -> {
            listener.popUp(position);
        });
//        holder.tvUpdatedPrice.setOnClickListener(v -> {
//            listener.popUp(position);
//        });
//        holder.CsAssQty.setText(model.getCsAssQty());
//        holder.PcAssQty.setText(model.getPcAssQty());
//        holder.CsSqty.setText(model.getCs_SQty());
//        holder.PcSqty.setText(model.getPc_SQty());
//        holder.TotPc.setText(model.getTotPc());

//        if (model.getChecked().equals("Y")) {
//            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
//        } else {
//            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
//        }
//        holder.ivChecked.setOnClickListener(view -> {
//            if (model.getChecked().equals("N")) {
//                model.setChecked("Y");
//                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
//            } else {
//                model.setChecked("N");
//                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
//            }
//            notifyItemChanged(position);
//        });

    }

    @Override
    public int getItemCount() {
        return promoList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        RelativeLayout rl_main;
        TextView Itm_code, Itm_name, CsSqty, PcSqty, TotPc,tvCurrentPrice,uomName,tvItemDesc;
        TextView CsAssQty, PcAssQty, tvUpdatedPrice;
        ImageView ivChecked;
        CardView cvUpdatePrice;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            Itm_code = itemView.findViewById(R.id.tv_item_code_promotion_review_adapter);
            Itm_name = itemView.findViewById(R.id.tv_item_name_promotion_review_adapter);
            tvItemDesc = itemView.findViewById(R.id.tv_item_desc_promotion_review_adapter);
            ivChecked = itemView.findViewById(R.id.iv_check_box_del_note_adapter);
            tvUpdatedPrice = itemView.findViewById(R.id.tv_update_price);
            tvCurrentPrice = itemView.findViewById(R.id.tv_current_price);
            rl_main = itemView.findViewById(R.id.cl_layout_promotion_review_adapter);
            cvUpdatePrice = itemView.findViewById(R.id.cv_update_price);
            uomName = itemView.findViewById(R.id.tv_Uom_name_price_update_adapter);

            Itm_name.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            tvItemDesc.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
        }
    }

    public void updateList(ArrayList<PriceUpdateDataModel> list) {
        promoList = list;
        notifyDataSetChanged();

    }

}
