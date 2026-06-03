package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.coupon;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class SecurityDepositInvoiceAdapter extends RecyclerView.Adapter<SecurityDepositInvoiceAdapter.ViewHolder>implements CustomAlertDialogOld.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<SerialArrayList> security_deposit_list;
    Animation fadeInAnimation;

    public SecurityDepositInvoiceAdapter(Context cContext, ArrayList<SerialArrayList> security_deposit_list) {
        this.cContext = cContext;
        this.security_deposit_list = security_deposit_list;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @Override
    public SecurityDepositInvoiceAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.security_deposit_item_invoice_adapter, parent, false);
        return new SecurityDepositInvoiceAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(SecurityDepositInvoiceAdapter.ViewHolder holder, int position) {
        final SerialArrayList model = security_deposit_list.get(position);
        try {

            holder.tvItemCode.setText(model.getItemCode());
            holder.tvItemName.setText(model.getItemName());
            // holder.tvDepositValue.setText(model.getItemPrice());
            holder.tvDepositValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getItemPrice())));

            holder.tvQty.setText(model.getItemQty());

            holder.tvLineTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getItemLineTotal())));
            //holder.tvLineTotal.setText(model.getItemLineTotal());
            holder.tvEmptyBottle.setText(model.getItemQty());
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
    @Override
    public int getItemCount() {
        return security_deposit_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvItemCode,tvItemName;
        TextView tvEmptyBottle,tvDepositValue,tvQty,tvLineTotal;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvItemCode = itemView.findViewById(R.id.tv_coupon_name);
            tvItemName = itemView.findViewById(R.id.tv_coupon_desc);
            tvEmptyBottle = itemView.findViewById(R.id.tv_empty_bottle_stock_value);
            tvDepositValue = itemView.findViewById(R.id.tv_deposit_value);
            tvQty= itemView.findViewById(R.id.tv_qty);
            tvLineTotal= itemView.findViewById(R.id.tv_line_total);

        }

    }

    public void updateList(ArrayList<SerialArrayList> list) {
        this.security_deposit_list = list;
        notifyDataSetChanged();
    }

}
