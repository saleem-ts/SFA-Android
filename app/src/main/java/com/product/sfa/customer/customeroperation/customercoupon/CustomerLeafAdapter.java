package com.product.sfa.customer.customeroperation.customercoupon;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.SerialNumberListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CustomerLeafAdapter extends RecyclerView.Adapter<CustomerLeafAdapter.ViewHolder>implements  CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<CustomerCouponDatamodel> item_list;
    Animation fadeInAnimation;
    SerialNumberListener listener_two;
    public CustomerLeafAdapter(Context cContext, ArrayList<CustomerCouponDatamodel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.listener_two = (SerialNumberListener) cContext;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @NotNull
    @Override
    public CustomerLeafAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_leaf_adapter, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull CustomerLeafAdapter.@NonNull ViewHolder holder, int position) {
        final CustomerCouponDatamodel model = item_list.get(position);
//        if(model.getSalesID().equals("4") || model.getSalesID().equals("6")){
//            holder.ivCheck.setImageResource(R.drawable.unchecked);
//        }
        try {
            holder.tvCouponName.setText(model.getBookname());
            if (model.getIs_checked().equals("Y")) {
                holder.ivCheck.setImageResource(R.drawable.checked);
            } else {
                holder.ivCheck.setImageResource(R.drawable.unchecked);
            }


//        holder.rl_checked.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                //model.toggleChecked();
//                // Update the ivCheck ImageView based on the new isChecked value
//                if (model.getIs_checked().equals("Y")) {
//                    holder.ivCheck.setImageResource(R.drawable.unchecked);
//                    model.setIs_checked("N");
//                    notifyItemChanged(position);
//                    listener_two.SerialDataupdate(position,model.getBookid(),"N");
//                    //BookDetailsTableAdapter.updateBookCheckedStatus(model.getCpb_ID(),"N");
//
////                    incrementCollectedQuantity();
//                } else {
//                    holder.ivCheck.setImageResource(R.drawable.checked);
//                    model.setIs_checked("Y");
//                    notifyItemChanged(position);
//
//                    listener_two.SerialDataupdate(position,model.getBookid(),"Y");
//                    //BookDetailsTableAdapter.updateBookCheckedStatus(model.getCpb_ID(),"Y");
////                    decrementCollectedQuantity();
//                }
//
//            }
//
//        });
            holder.rl_checked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int redeemQty = 0;
                    try {
                        redeemQty = Integer.parseInt(model.getRedeemQty());
                    } catch (Exception e) {
                        redeemQty = 0;
                    }
                    int currentChecked = 0;
                    for (CustomerCouponDatamodel m : item_list) {
                        if ("Y".equals(m.getIs_checked())) {
                            currentChecked++;
                        }
                    }
                    if (model.getIs_checked().equals("Y")) {
                        holder.ivCheck.setImageResource(R.drawable.unchecked);
                        model.setIs_checked("N");
                        notifyItemChanged(position);

                        listener_two.SerialDataupdate(position, model.getBookid(), "N");
                    } else {
                        if (currentChecked >= redeemQty) {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.selected_redeem_qty),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                            return;
                        }

                        holder.ivCheck.setImageResource(R.drawable.checked);
                        model.setIs_checked("Y");
                        notifyItemChanged(position);

                        listener_two.SerialDataupdate(position, model.getBookid(), "Y");
                    }
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }


    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCouponName;
        ImageView ivCheck;
        RelativeLayout rl_checked,rl_customer_detail;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCheck = itemView.findViewById(R.id.iv_must_sell);
            tvCouponName = itemView.findViewById(R.id.tv_item_name);
            rl_customer_detail = itemView.findViewById(R.id.rl_good_stk_parent_adapter);
            rl_checked=itemView.findViewById(R.id.rl_cs_pc_good_stk_adapter_load_out);
        }

    }
    public void updateList(ArrayList<CustomerCouponDatamodel> list) {
        item_list = list;
        notifyDataSetChanged();
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }
}
