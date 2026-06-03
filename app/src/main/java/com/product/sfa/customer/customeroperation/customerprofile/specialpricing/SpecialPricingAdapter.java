package com.product.sfa.customer.customeroperation.customerprofile.specialpricing;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class SpecialPricingAdapter extends RecyclerView.Adapter<SpecialPricingAdapter.ViewHolderCustomer>{
    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }
    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }

    private Context cContext;
    private ArrayList<SpecialPricingArrayList> product_list;
    SpecialPricingListener listener;


    public SpecialPricingAdapter(Context cContext, ArrayList<SpecialPricingArrayList> product_list) {
        this.cContext = cContext;
        this.product_list = product_list;
        this.listener = (SpecialPricingListener) cContext;

    }

    @Override
    public SpecialPricingAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_special_pricing, parent, false);
        return new SpecialPricingAdapter.ViewHolderCustomer(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(SpecialPricingAdapter.@NonNull ViewHolderCustomer holder, int position) {
        try {
            final SpecialPricingArrayList model = product_list.get(position);
            holder.tvItemName.setText(model.getProduct_Name());
            holder.tvItemName.setText(model.getProduct_name_arabic());
            holder.tvItemCode.setText(model.getProduct_Code());
//        holder.tvCsStd.setText(model.getCs_Std());
//        holder.tvCsSpcl.setText(model.getCs_Spcl());
            holder.tvCsStd.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getCs_Std())));
//        holder.tvCsSpcl.setText(model.getCs_Spcl());
            holder.tvCsSpcl.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getCs_Spcl())));
            holder.tvUomName.setText(model.getUomName());


            holder.tvStartDate.setText(model.getStartDate());
            holder.tvEndDate.setText(model.getEndDate());

            if (model.getStkData().equals("0")) {
                holder.rlCustomerItems.setBackgroundColor(Color.parseColor("#ead0d0"));
                holder.liDivider.setVisibility(View.VISIBLE);
            } else {
                holder.rlCustomerItems.setBackgroundColor(Color.parseColor("#f4f4f4"));
                holder.liDivider.setVisibility(View.VISIBLE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }




        //holder.tvItemCode.setText(model.getUpc());


    }
    @Override
    public int getItemViewType(int position) {
        return getViewType();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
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
        listener.filtered(list.size());
        notifyDataSetChanged();

    }

}







