package com.product.sfa.KPIs.MerchandisingDashBoard;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.returnreqdeatil.ReturnRequestDetailActivity;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class MerchandisigReturnRequestAdapter extends  RecyclerView.Adapter<MerchandisigReturnRequestAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<ReturnRequestDataModel> List;

    public MerchandisigReturnRequestAdapter(Context cContext, ArrayList<ReturnRequestDataModel> List) {
        this.cContext = cContext;
        this.List = List;
    }
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_merchandising_return_request, parent, false);

        return new ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position) {
        final ReturnRequestDataModel model = List.get(position);
        //   holder.tvRetType.setText(model.getRetType());
        holder.tvHeaderNo.setText(model.getRequestNumber());
        holder.tv_date_time.setText(model.getDate());

        if (model.getReturnType().equals("GR")){
            holder.tvRetType.setVisibility(View.VISIBLE);
            // holder.tvRetType.setTextColor(Color.rgb(200,0,0));
            holder.tvRetTypeBad.setVisibility(View.GONE);
        }
        else{
            holder.tvRetType.setVisibility(View.GONE);
            holder.tvRetTypeBad.setVisibility(View.VISIBLE);
        }
        if (model.getInvID().equals("0") || model.getInvoiceNumber().equals(" ") ){
            holder.tvInvNo.setText(cContext.getResources().getString(R.string.Without_invoice));
        }
        else{
            holder.tvInvNo.setText(cContext.getResources().getString(R.string.invoice_no_colon) +model.getInvoiceNumber());
            holder.tvInvNo.setVisibility(View.VISIBLE);
        }

        holder.cv_parent.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, ReturnRequestDetailActivity.class);
            intent.putExtra("RequestID",model.getRequest_ID());
            intent.putExtra("RequestNumber",model.getRequestNumber());
            intent.putExtra("Date", model.getDate());
            intent.putExtra("ReturnType", model.getReturnType());
            intent.putExtra("cusId", model.getCusID());
            intent.putExtra("invId", model.getInvID());
            intent.putExtra("CusCode", model.getCus_Code());
            intent.putExtra("CusName", model.getCus_Name());
            intent.putExtra("SubTotal", model.getSubTotal());
            intent.putExtra("Vat",model.getVat());
            intent.putExtra("Total",model.getTotal());
            intent.putExtra("Signature", model.getSignature());
            intent.putExtra("Attachment", model.getAttachment());
            intent.putExtra("Remark", model.getRemark());
            intent.putExtra("Time", model.getTime());
            cContext.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return List.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvRetType, tvRetTypeBad,tvHeaderNo,tvInvNo, tv_return_invoice,tv_date_time;
        RelativeLayout rl_layout;
        CardView cv_parent;
        public ViewHolderCustomer(View view) {
            super(view);
            tvRetType = itemView.findViewById(R.id.tv_return_type_return_adapter);
            tv_date_time = itemView.findViewById(R.id.tv_date_time);
            tvRetTypeBad = itemView.findViewById(R.id.tv_returnb_type_return_adapter);
            tvHeaderNo = itemView.findViewById(R.id.tv_return_header_number);
            tvInvNo = itemView.findViewById(R.id.tv_return_invoice_number);
            tv_return_invoice = itemView.findViewById(R.id.tv_return_invoice);
            cv_parent = itemView.findViewById(R.id.cv_parent);
        }
    }
    public void updateList(ArrayList<ReturnRequestDataModel> list) {
        List = list;
        notifyDataSetChanged();

    }

}
