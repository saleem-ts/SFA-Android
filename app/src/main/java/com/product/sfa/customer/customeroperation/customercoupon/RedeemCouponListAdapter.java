package com.product.sfa.customer.customeroperation.customercoupon;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.ahCouponRedeem.CouponRedeemDataModel;
import com.product.sfa.actionhistory.salesjob.AHSalesJobListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class RedeemCouponListAdapter extends RecyclerView.Adapter<RedeemCouponListAdapter.ViewHolder>implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<SalesHeaderDataModel> coupon_collection_list;
    AHSalesJobListener listener;


    public RedeemCouponListAdapter(Context cContext, ArrayList<SalesHeaderDataModel> coupon_collection_list) {
        this.cContext = cContext;
        this.coupon_collection_list = coupon_collection_list;
        listener = (AHSalesJobListener) cContext;
        CustomerTableAdapter.init(cContext);


    }

    @NotNull
    @Override
    public RedeemCouponListAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_redeemlist_adapter, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull RedeemCouponListAdapter.ViewHolder holder, int position) {
        try {
        final SalesHeaderDataModel model = coupon_collection_list.get(position);

        holder.tvInvoice.setText(model.getSaleNumber());
        holder.tvDate.setText(model.getTransactiobDate());
        holder.tvTime.setText(model.getTransactionTime());

        if (model.getVoidFlag().equals("0")){
            holder.tvVoidFlag.setText(cContext.getResources().getString(R.string.Active));
            holder.tvVoidFlag.setTextColor(Color.parseColor("#33C81B"));
            holder.liEditImg.setVisibility(View.VISIBLE);
        }
        else{
            holder.tvVoidFlag.setText(cContext.getResources().getString(R.string.Void));
            holder.tvVoidFlag.setTextColor(Color.parseColor("#F7350A"));
            holder.liEditImg.setVisibility(View.INVISIBLE);
        }

        holder.liEditImg.setOnClickListener(v -> {
            if (!isLatestActive(model.getSaleNumber())) {
                showAlertDialog(cContext.getResources().getString(R.string.Alert), cContext.getResources().getString(R.string.You_can_void_latest_transaction), cContext.getResources().getString(R.string.ok), "", "");
                return;
            }

            PopupMenu menuObject = new PopupMenu(cContext, v);
            CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(model.getCusId());

                if (cusData.getRcs_VoidEnable().equals("Y"))
                {
                    if (model.getVoidFlag().equals("0")) {
                            menuObject.inflate(R.menu.coupoun_options_void);
                            MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                            SpannableString spanString = new SpannableString(menuItem.getTitle());
                            spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                            menuItem.setTitle(spanString);
                    }
                }

            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                @Override
                public boolean onMenuItemClick(MenuItem item) {
                    switch ((item.getItemId())) {
                        case R.id.delete:
                            listener.delete(position);
                            return true;
                    }
                    return true;
                }
            });
            menuObject.show();

        });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
    }
    private boolean isLatestActive(String transNumber) {
        if (coupon_collection_list == null) return false;
        for (SalesHeaderDataModel item : coupon_collection_list) {
            // Assuming the list is sorted by date descending (newest first)
            // The first item we encounter with VoidFlag == "N" is the latest active one.
            if ("0".equals(item.getVoidFlag())) {
                return item.getSaleNumber().equals(transNumber);
            }
        }
        return false;
    }

    @Override
    public int getItemCount() {
        return coupon_collection_list.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvInvoice, tvDate,tvTime,tvVoidFlag;
        LinearLayout liEditImg;



        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvInvoice = itemView.findViewById(R.id.tv_Coupon_no_job_home_adapter);
            tvDate = itemView.findViewById(R.id.tv_coupon_date_job_home_adapter);
            tvTime = itemView.findViewById(R.id.tv_coupon_time_job_home_adapter);
            tvVoidFlag = itemView.findViewById(R.id.tv_void_invoice_list_adapter);
            liEditImg = itemView.findViewById(R.id.li_edit_img_invoice_list_adapter);




        }

    }

    public void updateList(ArrayList<SalesHeaderDataModel> list) {
        coupon_collection_list = list;
        notifyDataSetChanged();

    }
}
