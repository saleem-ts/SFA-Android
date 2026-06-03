package com.product.sfa.KPIs.SpecialPricing.SpecialPricingCustomerList;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.AreaListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.TypeListTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class SpclPricingCustomerListAdapter extends RecyclerView.Adapter<SpclPricingCustomerListAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<SpclPricingCustomerListDataModel> spList;
    LanguageManager languageManager;


    public SpclPricingCustomerListAdapter(Context cContext, ArrayList<SpclPricingCustomerListDataModel> spList) {
        this.cContext = cContext;
        this.spList = spList;
        languageManager = new LanguageManager(cContext);
        AreaListTableAdapter.init(cContext);
        TypeListTableAdapter.init(cContext);
    }
    @Override
    public SpclPricingCustomerListAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.spcl_pricing_customer_list_adapter, parent, false);

        return new SpclPricingCustomerListAdapter.ViewHolderCustomer(view);

    }
    @Override
    public void onBindViewHolder(SpclPricingCustomerListAdapter.@NonNull ViewHolderCustomer holder, int position) {
        final SpclPricingCustomerListDataModel model= spList.get(position);
        holder.tvCusCode.setText(model.getCusCode());
//        holder.tvCusName.setText(model.getCusName());
//        holder.tvClassName.setText(model.getClassName());
//        holder.tvRoute.setText(model.getRoute());
        holder.tvFromDate.setText(model.getFromDate());
        holder.tvToDate.setText(model.getToDate());
        if(languageManager.getLang().equals("en")) {
            holder.tvRoute.setText(AreaListTableAdapter.getCusArea(model.getRoute()));
            holder.tvClassName.setText(TypeListTableAdapter.getCusType(model.getClassName()));
            holder.tvCusName.setText(model.getCusName());
            if (model.getCusName().length() > 0) {
                holder.tvAlphabet.setText(String.valueOf(model.getCusName().charAt(0)).toUpperCase());
            }
        }else if (languageManager.getLang().equals("ar")){
            holder.tvRoute.setText(AreaListTableAdapter.getCusAreaArabic(model.getRoute()));
            holder.tvClassName.setText(TypeListTableAdapter.getCusTypeArabic(model.getClassName()));
            holder.tvCusName.setText(model.getCusName());
            if (model.getCusName().length() > 0) {
                holder.tvAlphabet.setText(String.valueOf(model.getCusName().charAt(0)).toUpperCase());
            }
        }

//        holder.rl_parent.setOnClickListener(view -> {
//            Intent intent = new Intent(cContext, SpecialPricingCustomerListActivity.class);
//            intent.putExtra("specialpricing",model.getSpecialPricing());
//            intent.putExtra("fromDate",model.getFromDate());
//            intent.putExtra("toDate",model.getToDate());
//            intent.putExtra("pricingcode",model.getPricingCode());
//            intent.putExtra("prh_id",model.getPrh_ID());
//              cContext.startActivity(intent);
//        });
//        holder.rlDetails.setOnClickListener(view -> {
//            Intent intent = new Intent(cContext, KPISpPricingDetailActivity.class);
//            intent.putExtra("specialpricing",model.getSpName());
//            intent.putExtra("pricingcode",model.getSpCode());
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

        TextView tvCusCode,tvCusName,tvName,tvClassName,tvRoute,tvFromDate,tvToDate,tvAlphabet;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvCusCode = itemView.findViewById(R.id.tv_customer_id_profile);
            tvCusName = itemView.findViewById(R.id.tv_customer_loc_code_profile);
            tvClassName = itemView.findViewById(R.id.tv_super);
            tvRoute = itemView.findViewById(R.id.tv_location);
            tvFromDate = itemView.findViewById(R.id.tv_from_date);
            tvToDate = itemView.findViewById(R.id.tv_to_date);
            tvAlphabet = itemView.findViewById(R.id.tv_customer_alaphabet);
        }
    }
    public void updateList(ArrayList<SpclPricingCustomerListDataModel> list) {
        spList = list;
        notifyDataSetChanged();

    }
}