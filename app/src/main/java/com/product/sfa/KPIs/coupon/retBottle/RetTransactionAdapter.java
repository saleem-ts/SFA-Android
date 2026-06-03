package com.product.sfa.KPIs.coupon.retBottle;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TempTrIntBatchTableAdapter;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutReconfirmActivity;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class RetTransactionAdapter extends RecyclerView.Adapter<RetTransactionAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<ReturnBottleDataModel> TransferInList;
    //private ArrayList<TransferOutDataModel> TransferInList;
    private Fragment dialogFragment;
    String isPage;

    // public TransferInHeaderAdapter(Context cContext, ArrayList<TransferOutDataModel> TransferInList, DialogFragment dialogFragment) {
    public RetTransactionAdapter(Context cContext, ArrayList<ReturnBottleDataModel> TransferInList, Fragment dialogFragment) {
        TempTrIntBatchTableAdapter.init(cContext);
        this.cContext = cContext;
        this.TransferInList = TransferInList;
        this.dialogFragment = dialogFragment;
    }

    @NonNull
    @Override
    public RetTransactionAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ret_trans_adapter, parent, false);
        return new RetTransactionAdapter.ViewHolderItem(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RetTransactionAdapter.ViewHolderItem holder, int position) {
        try{

        // final TransferOutDataModel model = TransferInList.get(position);
        final ReturnBottleDataModel model = TransferInList.get(position);
        holder.tvTransferCode.setText(model.getInvoiceID());
        holder.tvDate.setText(model.getCusCode() + " - " + model.getCusName() );

        holder.layout.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, RetTransDetailActivity.class);
            intent.putExtra("cre_ID", model.getCre_ID());

            cContext.startActivity(intent);
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            }
    }

    @Override
    public int getItemCount() {

        return TransferInList.size();
    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {

        TextView tvTransferCode, tvDate, tvTime, tvRoute;
        RelativeLayout layout;
        ImageView ivInitiated , ivConfirmed ,ivReConfirmed ,ivCompleted , ivRejected;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);
            layout = itemView.findViewById(R.id.rl_load_request_adapter);
            tvTransferCode = itemView.findViewById(R.id.tv_coupon_name);
            tvDate = itemView.findViewById(R.id.tv_coupon_desc);
            tvTime = itemView.findViewById(R.id.tv_qty);



        }
    }

    public void updateList(ArrayList<ReturnBottleDataModel> list) {
        TransferInList = list;
        notifyDataSetChanged();


    }
}