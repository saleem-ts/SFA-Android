package com.product.sfa.inventory;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.Dynamic.DynamicArrayList;
import com.product.sfa.customer.newCustomerList.UpsellAdapter;
import com.product.sfa.customer.newCustomerList.UpsellModel;

import java.util.ArrayList;

public class RecentActivityAdapter extends RecyclerView.Adapter<RecentActivityAdapter.ViewHolderCustomer>{

    private Context cContext;
    private ArrayList<DynamicArrayList> recentActivityLists;
    Animation fadeInAnimation;
    public RecentActivityAdapter(Context cContext, ArrayList<DynamicArrayList> recentActivityLists) {
        this.cContext = cContext;
        this.recentActivityLists = recentActivityLists;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);

    }

    @NonNull
    @Override
    public RecentActivityAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.recent_activity_adapter, parent, false);
        return new RecentActivityAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull RecentActivityAdapter.ViewHolderCustomer holder, int position) {
        DynamicArrayList list = recentActivityLists.get(position);

        holder.tvItem.setText( list.getId());
        holder.tvSubTitle1.setText( list.getDesc());
    }

    @Override
    public int getItemCount() {
        return recentActivityLists.size();
    }
    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvItem;
        TextView tvSubTitle1;
        TextView tvSubTitle2,type;
        RelativeLayout rl_customer_detail;


        public ViewHolderCustomer(@org.checkerframework.checker.nullness.qual.NonNull View itemView) {
            super(itemView);

            tvItem = itemView.findViewById(R.id.tvTitle);
            tvSubTitle1 = itemView.findViewById(R.id.tvUsuallyWeekly);
            tvSubTitle2 = itemView.findViewById(R.id.tvLastVisits);
            type = itemView.findViewById(R.id.tvWinBack);

        }

    }

    public void updateList(ArrayList<DynamicArrayList> list) {
        recentActivityLists = list;
        notifyDataSetChanged();

    }
}
