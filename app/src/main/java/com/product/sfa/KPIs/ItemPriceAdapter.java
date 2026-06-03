package com.product.sfa.KPIs;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customerprofile.specialpricing.SpecialPricingArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class ItemPriceAdapter extends RecyclerView.Adapter<ItemPriceAdapter.ViewHolderCustomer>{
    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }
    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }

    private Context cContext;
    private ArrayList<SpecialPricingArrayList> product_list;


    public ItemPriceAdapter(Context cContext, ArrayList<SpecialPricingArrayList> product_list) {
        this.cContext = cContext;
        this.product_list = product_list;


    }
    @Override
    public ItemPriceAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_item_price, parent, false);
        return new ItemPriceAdapter.ViewHolderCustomer(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(ItemPriceAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final SpecialPricingArrayList model = product_list.get(position);
        holder.tvItemName.setText(model.getProduct_Name());
//        holder.tvItemName.setText(model.getProduct_name_arabic());
        holder.tvItemCode.setText(model.getProduct_Code());
//        holder.tvCsStd.setText(model.getCs_Std());
//        holder.tvCsSpcl.setText(model.getCs_Spcl());
        holder.tvCsStd.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getCs_Std())));
        holder.tvCsSpcl.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getCs_Spcl())));
//        holder.tvCsSpcl.setText(model.getCs_Spcl());
        holder.tvUomName.setText(model.getUomName());




        //holder.tvItemCode.setText(model.getUpc());


    }
    @Override
    public int getItemViewType(int position) {
        return getViewType();
    }

    @Override
    public int getItemCount() {
        return product_list.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {


        TextView tvItemName;
        TextView tvItemCode;
        TextView tvCsStd, tvUomName,tvStartDate,tvEndDate;
        TextView tvCsSpcl, tvPcSpcl;
        RelativeLayout rlCustomerItems;
        LinearLayout liDivider;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            rlCustomerItems= itemView.findViewById(R.id.rl_customer_profile_adapter);
            tvItemName = itemView.findViewById(R.id.tv_pname_spcl_pricing);
            tvItemCode = itemView.findViewById(R.id.tv_pcode_spcl_pricing);
            tvCsStd = itemView.findViewById(R.id.tv_cs_std_val_spcl_pricing);
            tvStartDate = itemView.findViewById(R.id.tv_start_date);
            tvEndDate = itemView.findViewById(R.id.tv_end_date);
            tvCsSpcl = itemView.findViewById(R.id.tv_cs_spcl_val_spcl_pricing);
            tvUomName = itemView.findViewById(R.id.tv_uom_name);
            liDivider = itemView.findViewById(R.id.li_divider10);

        }
    }

    public void updateList(ArrayList<SpecialPricingArrayList> list) {
        product_list = list;
        notifyDataSetChanged();

    }

}







