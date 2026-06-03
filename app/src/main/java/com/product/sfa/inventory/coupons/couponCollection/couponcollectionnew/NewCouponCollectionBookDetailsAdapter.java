package com.product.sfa.inventory.coupons.couponCollection.couponcollectionnew;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionBookDetailAdapter;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionBookLeafActivity;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialNumberListener;
import com.product.sfa.login.LoginSharedPref;

import java.util.ArrayList;


public class NewCouponCollectionBookDetailsAdapter extends RecyclerView.Adapter<NewCouponCollectionBookDetailsAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<SerialArrayList> item_list;
    String Cpmname,CpmCode;
    String CpmImage;
    Animation fadeInAnimation;
    SerialNumberListener listener_two;
    public NewCouponCollectionBookDetailsAdapter(Context cContext, ArrayList<SerialArrayList> item_list,String Cpmname,String CpmImage,String CpmCode) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.Cpmname=Cpmname;
        this.CpmImage=CpmImage;
        this.CpmCode=CpmCode;
        this.listener_two = (SerialNumberListener) cContext;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }

    @NonNull
    @Override
    public NewCouponCollectionBookDetailsAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.newcoupon_collection_book_detail_adapter, parent, false);
        return new NewCouponCollectionBookDetailsAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NewCouponCollectionBookDetailsAdapter.ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        try{
            final SerialArrayList model = item_list.get(position);
            if ("Y".equals(model.getIsChecked())) {
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.loadin_seleceted_sl));
                holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_green));
            } else {
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.loadin_unseleceted_sl));
                holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_pink));
            }

            holder.tvItemName.setText(model.getCpb_BookNumber());
            if (holder.tvLeafCount != null) {
                holder.tvLeafCount.setText(model.getLeafCount());
            }

            String status = model.getHeaderstatus();
            boolean isEditable = "P".equals(status) || "AR".equals(status);

            holder.ll_item_section.setEnabled(isEditable);
            holder.ll_item_section.setAlpha(isEditable ? 1.0f : 0.5f);
            
            // The right section (leaflets) should be always visible regardless of setting or status
            holder.ll_leaflet_section.setVisibility(View.VISIBLE);
            holder.ll_leaflet_section.setEnabled(true);

            holder.ll_item_section.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if ("Y".equals(model.getIsChecked())) {
                        model.setIsChecked("N");
                        holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.loadin_unseleceted_sl));
                        holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_pink));
                        notifyItemChanged(position);
                        listener_two.SerialDataupdate(position, model.getCpb_ID(), "N");
                    } else {
                        model.setIsChecked("Y");
                        holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.loadin_seleceted_sl));
                        holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_green));
                        notifyItemChanged(position);
                        listener_two.SerialDataupdate(position, model.getCpb_ID(), "Y");
                    }
                }
            });

            holder.ll_leaflet_section.setOnClickListener(view -> {
                holder.rl_parent.startAnimation(fadeInAnimation);
                if ("Y".equals(LoginSharedPref.getrot_EnableCouponLeaf())) {
                    Intent intent = new Intent(cContext, NewCouponCollectionBookLeafListActivity.class);
                    intent.putExtra("CpbID", model.getCpb_ID());
                    intent.putExtra("booknumber", model.getCpb_BookNumber());
                    intent.putExtra("CpmName", Cpmname);
                    intent.putExtra("CpmImage", CpmImage);
                    intent.putExtra("CpmCode", CpmCode);
                    cContext.startActivity(intent);
                } else {
                    Toast.makeText(cContext, cContext.getResources().getString(R.string.you_are_not_permittestoviewdetails), Toast.LENGTH_SHORT).show();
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
        TextView tvItemName,tvLeafCount;
        ImageView ivChecked;
        RelativeLayout rl_parent;
        LinearLayout ll_item_section,ll_leaflet_section;

        public ViewHolder(@org.checkerframework.checker.nullness.qual.NonNull View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tv_item_name);
            ivChecked = itemView.findViewById(R.id.ivStatus);
            rl_parent = itemView.findViewById(R.id.rl_book);
            tvLeafCount=itemView.findViewById(R.id.tv_leaflets_count);
            ll_item_section=itemView.findViewById(R.id.ll_item_section);
            ll_leaflet_section=itemView.findViewById(R.id.ll_leaflet_section);

        }

    }
    public void updateList(ArrayList<SerialArrayList> list) {
        item_list = list;
        notifyDataSetChanged();
    }
}
