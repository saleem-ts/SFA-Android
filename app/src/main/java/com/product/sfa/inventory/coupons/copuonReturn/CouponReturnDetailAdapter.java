package com.product.sfa.inventory.coupons.copuonReturn;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;

import com.product.sfa.login.LoginSharedPref;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CouponReturnDetailAdapter extends RecyclerView.Adapter<CouponReturnDetailAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<CouponCollectionDataModel> item_list;
    Animation fadeInAnimation;
    SerialListener listener_two;
    public CouponReturnDetailAdapter(Context cContext, ArrayList<CouponCollectionDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.listener_two = (SerialListener) cContext;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @NonNull
    @NotNull
    @Override
    public CouponReturnDetailAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_collection_book_detail_adapter, parent, false);
        return new CouponReturnDetailAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull CouponReturnDetailAdapter.ViewHolder holder, int position) {
        try{
        final CouponCollectionDataModel model = item_list.get(position);
        if(model.getIs_checked().equals("Y")){
            holder.ivCheck.setImageResource(R.drawable.checked);
        }else{
            holder.ivCheck.setImageResource(R.drawable.unchecked);
        }
        holder.tvItemName.setText( model.getCpb_BookNumber());
        holder.rl_checked.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                if (model.getIs_checked().equals("Y")) {
                    holder.ivCheck.setImageResource(R.drawable.unchecked);
                    model.setIs_checked("N");
                    notifyItemChanged(position);
                    listener_two.SerialDataupdate(position,model.getCpb_ID(),"N");

                } else {
                    holder.ivCheck.setImageResource(R.drawable.checked);
                    model.setIs_checked("Y");
                    notifyItemChanged(position);

                    listener_two.SerialDataupdate(position,model.getCpb_ID(),"Y");

                }

            }

        });
        holder.rl_customer_detail.setOnClickListener(view -> {
            holder.rl_customer_detail.startAnimation(fadeInAnimation);
            if (LoginSharedPref.getrot_EnableCouponLeaf().equals("Y")) {
                Intent intent = new Intent(cContext, CouponReturnBookLeafActivity.class);
                intent.putExtra("CpbID", model.getCpb_ID());
                intent.putExtra("booknumber", model.getCpb_BookNumber());
                cContext.startActivity(intent);
            }
            else {
                Toast.makeText(cContext, "You are not permitted to view Book leaf details.", Toast.LENGTH_SHORT).show();
            }

        });
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemName;
        ImageView ivCheck;
        RelativeLayout rl_customer_detail,rl_checked;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCheck = itemView.findViewById(R.id.iv_must_sell);
            tvItemName = itemView.findViewById(R.id.tv_item_name);
            rl_customer_detail = itemView.findViewById(R.id.rl_good_stk_parent_adapter);
            rl_checked=itemView.findViewById(R.id.rl_cs_pc_good_stk_adapter_load_out);

        }

    }
    public void updateList(ArrayList<CouponCollectionDataModel> list) {
        item_list = list;
        notifyDataSetChanged();
    }
}
