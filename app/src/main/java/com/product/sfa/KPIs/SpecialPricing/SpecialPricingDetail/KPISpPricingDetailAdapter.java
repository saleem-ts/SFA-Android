package com.product.sfa.KPIs.SpecialPricing.SpecialPricingDetail;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class KPISpPricingDetailAdapter extends RecyclerView.Adapter<KPISpPricingDetailAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<KPISpPricingDetailDataModel> spList;

    public KPISpPricingDetailAdapter(Context cContext, ArrayList<KPISpPricingDetailDataModel> spList) {
        this.cContext = cContext;
        this.spList = spList;
    }
    @Override
    public KPISpPricingDetailAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.k_p_i_sp_pricing_detail_adapter, parent, false);

        return new KPISpPricingDetailAdapter.ViewHolderCustomer(view);

    }
    @Override
    public void onBindViewHolder(KPISpPricingDetailAdapter.@NonNull ViewHolderCustomer holder, int position) {
        final KPISpPricingDetailDataModel model= spList.get(position);
        holder.tvItemCode.setText(model.getItemCode());
        holder.tvItemName.setText(model.getItemName());
        holder.tvHUOM.setText(model.getHUOM());
        holder.tvHstdPrice.setText(model.getHstdPrice());
        holder.tvHSpclPrice.setText(model.getHSpclPrice());
        holder.tvHRetPrice.setText(model.getHRetPrice());
//        holder.tvLUOM.setText(model.getLUOM());
//        holder.tvLstdPrice.setText(model.getLstdPrice());
//        holder.tvLSpclPrice.setText(model.getLSpclPrice());
//        holder.tvLRetPrice.setText(model.getLRetPrice());

//        holder.rlDetails.setOnClickListener(view -> {
//            Intent intent = new Intent(cContext, KPISpPricingDetailActivity.class);
//            intent.putExtra("specialpricing",model.getSpName());
//            intent.putExtra("pricingcode",model.getSpCode());
//
////            intent.putExtra("fromDate",model.getFromDate());
////            intent.putExtra("toDate",model.getToDate());
////            intent.putExtra("prh_id",model.getPrh_ID());
//
//            cContext.startActivity(intent);
//        });
    }
    public int getItemCount()
    {
        return spList.size();
    }
    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvItemCode,tvItemName,tvHUOM,tvLUOM,tvHstdPrice,tvLstdPrice,tvHSpclPrice,tvLSpclPrice,tvHRetPrice,tvLRetPrice;
        RelativeLayout rl_parent,rlDetails;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvItemCode = itemView.findViewById(R.id.tv_itemCode);
            tvItemName = itemView.findViewById(R.id.tv_itemName);
            tvHUOM = itemView.findViewById(R.id.tv_high_uom);
            tvHstdPrice = itemView.findViewById(R.id.tv_high_sys_qty);
            tvHSpclPrice = itemView.findViewById(R.id.tv_h_uom_qty);
            tvHRetPrice = itemView.findViewById(R.id.tv_return_price);

//            tvLUOM = itemView.findViewById(R.id.tv_lower_uom);
//            tvLstdPrice = itemView.findViewById(R.id.tv_l_sys_qty);
//            tvLSpclPrice = itemView.findViewById(R.id.tv_l_uom_qty);
//            tvLRetPrice = itemView.findViewById(R.id.tv_luom_return_price);

//            rl_parent = itemView.findViewById(R.id.rl_parent);
//            rlDetails = itemView.findViewById(R.id.rlDetails);

        }
    }
    public void updateList(ArrayList<KPISpPricingDetailDataModel> list) {
        spList = list;
        notifyDataSetChanged();

    }
}