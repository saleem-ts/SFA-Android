package com.product.sfa;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;

import java.util.ArrayList;

public class PendingUploadAdapter extends RecyclerView.Adapter<PendingUploadAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<CollectionHeaderDataModel> customer_list;

    public PendingUploadAdapter(Context cContext, ArrayList<CollectionHeaderDataModel> customer_list) {
        this.cContext = cContext;
        this.customer_list = customer_list;
    }


    @NonNull
    @Override
    public PendingUploadAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.pending_upload_adapter, parent, false);
        return new PendingUploadAdapter.ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull PendingUploadAdapter.ViewHolderCustomer holder, int position) {

        final CollectionHeaderDataModel model = customer_list.get(position);

        holder.customer_name.setText(model.getCustomer_name());
        holder.tvCusCode.setText(model.getCustomer_code());
        holder.transaction_id.setText(model.getTransaction_id());
        holder.tvType.setText(model.getTransType());
        holder.customer_date.setText(model.getCollection_date() + " - " +model.getCollection_time());

    }

    @Override
    public int getItemCount() {
        return customer_list.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView customer_name,tvCusCode,tvType;
        TextView transaction_id;
        TextView customer_date;
        RelativeLayout rl_pending_detail;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            transaction_id = itemView.findViewById(R.id.tv_order_id_pending_upload_adapter);
            customer_name = itemView.findViewById(R.id.tv_cus_name_pending_upload_adapter);
            tvCusCode = itemView.findViewById(R.id.tv_cus_code_pending_upload_adapter);
            customer_date = itemView.findViewById(R.id.tv_date_pending_upload_adapter);
            rl_pending_detail = itemView.findViewById(R.id.rl_pending_upload_adapter);
            tvType = itemView.findViewById(R.id.tv_type_pending_upload_adapter);

        }
    }

    public void updateList(ArrayList<CollectionHeaderDataModel> list) {
        customer_list = list;
        notifyDataSetChanged();

    }


}