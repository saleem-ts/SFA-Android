package com.product.sfa.inventory.inventoryreconfirmation;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmationDetailActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class InvReconfirmationAdapter extends RecyclerView.Adapter<InvReconfirmationAdapter.ViewHolderItem> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<InvReconfirmDataModel> item_list;
    Animation fadeInAnimation;


    public InvReconfirmationAdapter(Context cContext, ArrayList<InvReconfirmDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);


    }
    @Override
    public InvReconfirmationAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.inv_reconfirmation_header, parent, false);
        return new InvReconfirmationAdapter.ViewHolderItem(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(InvReconfirmationAdapter.@NonNull ViewHolderItem holder, int position) {

        InvReconfirmDataModel model = item_list.get(position);
        try {
            holder.tvHeader.setText(model.getTransferCode());
            holder.tvDate.setText(model.getDate());
            holder.tvTime.setText(model.getTime());

            holder.rlInvReconfirm.setOnClickListener(view -> {
                holder.rlInvReconfirm.startAnimation(fadeInAnimation);

                Intent intent = new Intent(cContext, InvReconfirmationDetailActivity.class);
                intent.putExtra("page", "header");
                intent.putExtra("headerId", model.getHeaderId());
                cContext.startActivity(intent);
            });
        }catch (Exception e){
            showAlertDialog(cContext.getResources().getString(R.string.alert), String.valueOf(e), cContext.getResources().getString(R.string.ok), "", "");

        }
    }


    @Override
    public int getItemCount() {
        return item_list.size();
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

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvHeader, tvDate, tvTime;
        RelativeLayout rlInvReconfirm;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvHeader = itemView.findViewById(R.id.tv_header_id_load_request_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_load_request_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_load_request_adapter);
            rlInvReconfirm = itemView.findViewById(R.id.rl_load_request_adapter);


        }
    }
}
