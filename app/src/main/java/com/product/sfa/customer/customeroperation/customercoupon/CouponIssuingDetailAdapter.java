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
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialNumberListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CouponIssuingDetailAdapter extends RecyclerView.Adapter<CouponIssuingDetailAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<SerialArrayList> item_list;
    String Cpmname;
    Animation fadeInAnimation;
    SerialNumberListener listener_two;
    public CouponIssuingDetailAdapter(Context cContext, ArrayList<SerialArrayList> item_list,String Cpmname) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.Cpmname=Cpmname;
        this.listener_two = (SerialNumberListener) cContext;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @NotNull
    @Override
    public CouponIssuingDetailAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_issuing_detail_adapter, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull CouponIssuingDetailAdapter.@NonNull ViewHolder holder, int position) {
        try {
            final SerialArrayList model = item_list.get(position);
            if (model.getIsChecked().equals("Y")) {
                holder.ivCheck.setImageResource(R.drawable.checked);
            } else {
                holder.ivCheck.setImageResource(R.drawable.unchecked);
            }
            holder.tvCouponName.setText(model.getCpb_BookNumber());
            holder.tvLeafCount.setText(model.getLeafCount());
            holder.rl_checked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    //model.toggleChecked();
                    // Update the ivCheck ImageView based on the new isChecked value
                    if (model.getIsChecked().equals("Y")) {
                        holder.ivCheck.setImageResource(R.drawable.unchecked);
                        model.setIsChecked("N");
                        notifyItemChanged(position);
                        listener_two.SerialDataupdate(position, model.getCpb_ID(), "N");
                        //BookDetailsTableAdapter.updateBookCheckedStatus(model.getCpb_ID(),"N");

//                    incrementCollectedQuantity();
                    } else {
                        holder.ivCheck.setImageResource(R.drawable.checked);
                        model.setIsChecked("Y");
                        notifyItemChanged(position);

                        listener_two.SerialDataupdate(position, model.getCpb_ID(), "Y");
                        //BookDetailsTableAdapter.updateBookCheckedStatus(model.getCpb_ID(),"Y");
//                    decrementCollectedQuantity();
                    }

                }

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
//        holder.rl_customer_detail.setOnClickListener(view -> {
//            holder.rl_customer_detail.startAnimation(fadeInAnimation);
//
//            Intent intent = new Intent(cContext, CustomerLeafActivity.class);
//            intent.putExtra("couponid",model.getCpb_ID());
//            intent.putExtra("couponName",model.getCpb_BookNumber());
//            intent.putExtra("CpmName",Cpmname);
//            cContext.startActivity(intent);
//        });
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
                .isCancelable(true)
                .show();
    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCouponName,tvLeafCount;
        ImageView ivCheck;
        RelativeLayout rl_customer_detail,rl_checked;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCheck = itemView.findViewById(R.id.iv_must_sell);
            tvCouponName = itemView.findViewById(R.id.tv_item_name);
            tvLeafCount = itemView.findViewById(R.id.tv_leaf_count);
            rl_customer_detail = itemView.findViewById(R.id.rl_good_stk_parent_adapter);
            rl_checked=itemView.findViewById(R.id.rl_cs_pc_good_stk_adapter_load_out);

        }

    }
    public void updateList(ArrayList<SerialArrayList> list) {
        item_list = list;
        notifyDataSetChanged();
    }
}
