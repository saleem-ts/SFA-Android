package com.product.sfa.actionhistory.ahreturnemptybottle;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.ahreturnemptybottle.ahreturnemptybottledetail.AHReturnBottleConfirmDataDetailActivity;
import com.product.sfa.actionhistory.salesjob.AHSalesJobListener;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.customer.customeroperation.customercoupon.ReturnEmptyBottleListAdapter;
import com.product.sfa.customer.customeroperation.customercoupon.returnbottleconfirm.ReturnBottleConfirmDataDetailActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderCouponTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class AHReturnEmptyBottleHeaderAdapter extends RecyclerView.Adapter<AHReturnEmptyBottleHeaderAdapter.ViewHolder>implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<CustomerCouponDatamodel> coupon_collection_list;
    AHSalesJobListener listener;
    String frompage;


    public AHReturnEmptyBottleHeaderAdapter(Context cContext, ArrayList<CustomerCouponDatamodel> coupon_collection_list,String frompage) {
        this.cContext = cContext;
        this.frompage = frompage;
        this.coupon_collection_list = coupon_collection_list;
        listener = (AHSalesJobListener) cContext;

    }

    @NotNull
    @Override
    public AHReturnEmptyBottleHeaderAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_bottlelist_adapter, parent, false);
        return new AHReturnEmptyBottleHeaderAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull AHReturnEmptyBottleHeaderAdapter.ViewHolder holder, int position) {
        try {
        final CustomerCouponDatamodel model = coupon_collection_list.get(position);

        holder.tvHeader.setText(model.getRetTransNumber());
        holder.tvDate.setText(model.getDate());

        if (model.getVoidFlag().equals("N")){
            holder.tvVoidFlag.setText(cContext.getResources().getString(R.string.Active));
            holder.tvVoidFlag.setTextColor(Color.parseColor("#33C81B"));
            holder.liEditImg.setVisibility(View.VISIBLE);
        }
        else{
            holder.tvVoidFlag.setText(cContext.getResources().getString(R.string.Void));
            holder.tvVoidFlag.setTextColor(Color.parseColor("#F7350A"));
            holder.liEditImg.setVisibility(View.INVISIBLE);

        }
//        if(frompage.equals("CusOp")) {
//            boolean isVoid= ReturnEmptyBottleHeaderTableAdapter.isSalesNumberExists(model.getRetTransNumber());
//            if(isVoid) {
//                if (model.getVoidFlag().equals("N")) {
//                    holder.liEditImg.setVisibility(View.VISIBLE);
//                } else {
//                    holder.liEditImg.setVisibility(View.INVISIBLE);
//                }
//            }
//        }

        holder.rlParent.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, AHReturnBottleConfirmDataDetailActivity.class);
            intent.putExtra("id",String.valueOf(model.getHeaderId()));
            intent.putExtra("retTransNumber",String.valueOf(model.getRetTransNumber()));
            cContext.startActivity(intent);
        });
        holder.liEditImg.setOnClickListener(v -> {
            if (!isLatestActive(model.getRetTransNumber())) {
                showAlertDialog(cContext.getResources().getString(R.string.Alert), cContext.getResources().getString(R.string.You_can_void_latest_transaction), cContext.getResources().getString(R.string.ok), "", "");
                return;
            }

            PopupMenu menuObject = new PopupMenu(cContext, v);
            String  cusData = CustomerTableAdapter.getCusVoidEnable(model.getCusId());

            if (cusData.equals("Y")) {
                if (model.getVoidFlag().equals("N")) {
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
        catch (Exception e){
            showAlertDialog(cContext.getResources().getString(R.string.Alert), String.valueOf(e), cContext.getResources().getString(R.string.ok),  "","");
        }
    }

    private boolean isLatestActive(String transNumber) {
        if (coupon_collection_list == null) return false;
        for (CustomerCouponDatamodel item : coupon_collection_list) {
            // Assuming the list is sorted by date descending (newest first)
            // The first item we encounter with VoidFlag == "N" is the latest active one.
            if ("N".equals(item.getVoidFlag())) {
                return item.getRetTransNumber().equals(transNumber);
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
        TextView tvHeader, tvDate,tvVoidFlag;
        LinearLayout liEditImg;
        RelativeLayout rlParent;



        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvHeader = itemView.findViewById(R.id.tv_Coupon_no_job_home_adapter);
            tvDate = itemView.findViewById(R.id.tv_coupon_date_job_home_adapter);
            rlParent = itemView.findViewById(R.id.rl_sales_job_home_adapter);
            tvVoidFlag = itemView.findViewById(R.id.tv_void_invoice_list_adapter);
            liEditImg = itemView.findViewById(R.id.li_edit_img_invoice_list_adapter);



        }

    }

    public void updateList(ArrayList<CustomerCouponDatamodel> list) {
        coupon_collection_list = list;
        notifyDataSetChanged();

    }
}
