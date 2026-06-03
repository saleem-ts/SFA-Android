package com.product.sfa.customer.newCustomerList;


import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsActivity;
import com.product.sfa.inventory.loadin.loadindetails.LoadInHomeIntentParcelable;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class UpsellAdapter extends RecyclerView.Adapter<UpsellAdapter.ViewHolderCustomer> {

    private static final String TAG = "RecyclerViewAdapter";
    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }


    private Context cContext;
    private ArrayList<UpsellModel> transactionList;
    Animation fadeInAnimation;




    public UpsellAdapter(Context cContext, ArrayList<UpsellModel> transactionList) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);

    }

    @Override
    public UpsellAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.upsell_adapter, parent, false);
        return new ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(UpsellAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final UpsellModel model = transactionList.get(position);

        holder.tvItem.setText( model.getItemName());
        holder.type.setText( model.getType());
//

    }

    @Override
    public int getItemCount() {
        return transactionList.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvItem;
        TextView tvSubTitle1;
        TextView tvSubTitle2,type;
        RelativeLayout rl_customer_detail;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvItem = itemView.findViewById(R.id.tvTitle);
            tvSubTitle1 = itemView.findViewById(R.id.tvUsuallyWeekly);
            tvSubTitle2 = itemView.findViewById(R.id.tvLastVisits);
            type = itemView.findViewById(R.id.tvWinBack);

        }

    }

    public void updateList(ArrayList<UpsellModel> list) {
        transactionList = list;
        notifyDataSetChanged();

    }
}