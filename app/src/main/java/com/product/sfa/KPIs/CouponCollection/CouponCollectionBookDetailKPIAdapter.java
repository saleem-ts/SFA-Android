package com.product.sfa.KPIs.CouponCollection;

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

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionBookLeafActivity;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialNumberListener;
import com.product.sfa.login.LoginSharedPref;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CouponCollectionBookDetailKPIAdapter extends RecyclerView.Adapter<CouponCollectionBookDetailKPIAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<CouponCollectionDataModel> item_list;
    String Cpmname;
    String CpmImage;
    Animation fadeInAnimation;
    SerialNumberListener listener_two;
    public CouponCollectionBookDetailKPIAdapter(Context cContext, ArrayList<CouponCollectionDataModel> item_list, String Cpmname, String CpmImage) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.Cpmname=Cpmname;
        this.CpmImage=CpmImage;
//        this.listener_two = (SerialNumberListener) cContext;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }


    @NotNull
    @Override
    public CouponCollectionBookDetailKPIAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_collection_kpi_book_detail_adapter, parent, false);
        return new CouponCollectionBookDetailKPIAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull CouponCollectionBookDetailKPIAdapter.@NonNull ViewHolder holder, int position) {
      try{
        final CouponCollectionDataModel model = item_list.get(position);
        if(model.getIs_checked().equals("Y")){
            holder.ivCheck.setImageResource(R.drawable.checked);
        }else{
            holder.ivCheck.setImageResource(R.drawable.unchecked);
        }
        holder.tvItemName.setText( model.getCpb_BookNumber());
        holder.tvLeafCount.setText( model.getLeaf_count());
//        if(model.getHeaderstatus().equals("P") || model.getHeaderstatus().equals("AR"))
//        {
//            holder.rl_checked.setEnabled(true);
//        }
//        else
//        {
//            holder.rl_checked.setEnabled(false);
//        }
//        holder.rl_checked.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                //model.toggleChecked();
//                // Update the ivCheck ImageView based on the new isChecked value
//                if (model.getIsChecked().equals("Y")) {
//                    holder.ivCheck.setImageResource(R.drawable.unchecked);
//                    model.setIsChecked("N");
//                    notifyItemChanged(position);
//                    listener_two.SerialDataupdate(position,model.getCpb_ID(),"N");
//                    //BookDetailsTableAdapter.updateBookCheckedStatus(model.getCpb_ID(),"N");
//
////                    incrementCollectedQuantity();
//                } else {
//                    holder.ivCheck.setImageResource(R.drawable.checked);
//                    model.setIsChecked("Y");
//                    notifyItemChanged(position);
//
//                    listener_two.SerialDataupdate(position,model.getCpb_ID(),"Y");
//                    //BookDetailsTableAdapter.updateBookCheckedStatus(model.getCpb_ID(),"Y");
////                    decrementCollectedQuantity();
//                }
//
//            }
//
//            });
//        holder.rl_customer_detail.setOnClickListener(view -> {
//            holder.rl_customer_detail.startAnimation(fadeInAnimation);
//            if (LoginSharedPref.getrot_EnableCouponLeaf().equals("Y")) {
//                Intent intent = new Intent(cContext, CouponCollectionBookLeafActivity.class);
//                intent.putExtra("CpbID",model.getCpb_ID());
//                intent.putExtra("booknumber",model.getCpb_BookNumber());
//                intent.putExtra("CpmName",Cpmname);
//                intent.putExtra("CpmImage",CpmImage);
//                cContext.startActivity(intent);
//            }
//            else {
//                Toast.makeText(cContext, "You are not permitted to view Book leaf details.", Toast.LENGTH_SHORT).show();
//            }
//
//
//        });
      } catch (Exception ex) {
          ex.printStackTrace();
          }
    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemName,tvLeafCount;
        ImageView ivCheck;
        RelativeLayout rl_customer_detail,rl_checked;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCheck = itemView.findViewById(R.id.iv_must_sell);
            tvItemName = itemView.findViewById(R.id.tv_item_name);
            rl_customer_detail = itemView.findViewById(R.id.rl_good_stk_parent_adapter);
            rl_checked=itemView.findViewById(R.id.rl_cs_pc_good_stk_adapter_load_out);
            tvLeafCount=itemView.findViewById(R.id.tv_qty);

        }

    }
    public void updateList(ArrayList<CouponCollectionDataModel> list) {
        item_list = list;
        notifyDataSetChanged();
    }
}
