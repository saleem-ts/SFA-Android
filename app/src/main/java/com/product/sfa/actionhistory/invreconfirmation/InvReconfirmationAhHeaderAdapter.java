package com.product.sfa.actionhistory.invreconfirmation;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.invreconfirmation.invrecondetail.InvReconfirmationDetailAhActivity;
import com.product.sfa.actionhistory.loadtransfer.gdheader.gddetails.AhLoadTransferGdDetailActivity;
import com.product.sfa.inventory.inventoryreconfirmation.InvReconfirmationAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;

import java.util.ArrayList;

public class InvReconfirmationAhHeaderAdapter extends RecyclerView.Adapter<InvReconfirmationAhHeaderAdapter.ViewHolderItem> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<InvReconfirmDataModel> item_list;

    public InvReconfirmationAhHeaderAdapter(Context cContext, ArrayList<InvReconfirmDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;

    }

    @NonNull
    @Override
    public InvReconfirmationAhHeaderAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.inv_reconfirmation_header, parent, false);
        return new InvReconfirmationAhHeaderAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(@NonNull InvReconfirmationAhHeaderAdapter.ViewHolderItem holder, int position) {

        InvReconfirmDataModel model = item_list.get(position);
        try {
            holder.tvHeader.setText(model.getTransferCode());
            holder.tvDate.setText(model.getDate());
            holder.tvTime.setText(model.getTime());

            holder.rlInvReconfirm.setOnClickListener(view -> {
                Intent intent = new Intent(cContext, InvReconfirmationDetailAhActivity.class);
                intent.putExtra("id",String.valueOf(model.getHeaderId()));
                intent.putExtra("date",String.valueOf(model.getDate()));
                intent.putExtra("time",String.valueOf(model.getTime()));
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
    public void updateList(ArrayList<InvReconfirmDataModel> list) {
        item_list = list;
        notifyDataSetChanged();

    }
}
