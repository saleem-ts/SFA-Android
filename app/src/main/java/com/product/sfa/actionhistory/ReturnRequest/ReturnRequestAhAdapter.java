package com.product.sfa.actionhistory.ReturnRequest;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.ReturnRequest.RRDetail.ReturnRequestDetailAHActivity;
import com.product.sfa.actionhistory.collection.CollectionListenerAH;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ReturnRequestHeaderAdapter;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ReturnRequestHeaderDataModel;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.returnreqdeatil.ReturnRequestDetailActivity;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ReturnRequestAhAdapter extends  RecyclerView.Adapter<ReturnRequestAhAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<ReturnRequestAHDatamodel> List;
    ReturnRequestAHListener1 listener;


    public ReturnRequestAhAdapter(Context cContext, ArrayList<ReturnRequestAHDatamodel> List) {
        this.cContext = cContext;
        this.List = List;
        listener = (ReturnRequestAHListener1) cContext;
    }
    @Override
    public ReturnRequestAhAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_return_request_headeract, parent, false);

        return new ReturnRequestAhAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position) {
        final ReturnRequestAHDatamodel model = List.get(position);
        //   holder.tvRetType.setText(model.getRetType());
        holder.tvHeaderNo.setText(model.getRequestNumber());
        holder.tv_date_time.setText(model.getDate());

        if (model.getReturnType().equals("Good Return")) {
            holder.tvRetType.setVisibility(View.VISIBLE);
            holder.tvRetTypeBad.setVisibility(View.GONE);
        } else {
            holder.tvRetType.setVisibility(View.GONE);
            holder.tvRetTypeBad.setVisibility(View.VISIBLE);
        }
        if(model.getInvoiceType().equals("M")){
            holder.tvInvNo.setText(cContext.getResources().getString(R.string.multiple_invoices));
        }
        else {
            if (model.getInv_ID().equals("0") || model.getInvoiceNumber().equals(" ")) {
                holder.tvInvNo.setText(R.string.without_invoice);
                holder.tvInvNo.setVisibility(View.VISIBLE);

            } else {
                holder.tvInvNo.setText(cContext.getResources().getString(R.string.Invoice_No) +" " +model.getInvoiceNumber());
                holder.tvInvNo.setVisibility(View.VISIBLE);
            }
        }

        holder.cv_parent.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, ReturnRequestDetailAHActivity.class);
            intent.putExtra("RequestID",model.getRequest_ID());
            intent.putExtra("RequestNumber", model.getRequestNumber());
            intent.putExtra("Date", model.getDate());
            intent.putExtra("ReturnType", model.getReturnType());
            intent.putExtra("CusCode", model.getCus_Code());
            intent.putExtra("CusName", model.getCus_Name());
            intent.putExtra("SubTotal", model.getSubTotal());
            intent.putExtra("Vat", model.getVat());
            intent.putExtra("Total", model.getTotal());
            intent.putExtra("Signature", model.getSignature());
            intent.putExtra("Attachment", model.getAttachment());
            intent.putExtra("Remark", model.getRemark());
            intent.putExtra("Time", model.getTime());
            intent.putExtra("InvoiceType", model.getInvoiceType());
            intent.putExtra("InvoiceID", model.getInv_ID());
            intent.putExtra("ReturnBatchSetting", model.getReturnBatchSetting());
            cContext.startActivity(intent);
        });
        holder.llMenu.setOnClickListener(view -> {
            PopupMenu menuObject = new PopupMenu(cContext, view);
            menuObject.inflate(R.menu.my_return_request_pdf);
            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {

                @Override
                public boolean onMenuItemClick(MenuItem item) {
                    switch ((item.getItemId())) {
                        case R.id.pdf:
                            listener.viewPdf(position,model.getRequestNumber());
                            return true;
                    }
                    return true;
                }
            });
            menuObject.show();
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
        LinearLayout llMenu;
        public ViewHolderCustomer(View view) {
            super(view);
            tvRetType = itemView.findViewById(R.id.tv_return_type_return_adapter);
            tv_date_time = itemView.findViewById(R.id.tv_date_time);
            tvRetTypeBad = itemView.findViewById(R.id.tv_returnb_type_return_adapter);
            tvHeaderNo = itemView.findViewById(R.id.tv_return_header_number);
            tvInvNo = itemView.findViewById(R.id.tv_return_invoice_number);
            tv_return_invoice = itemView.findViewById(R.id.tv_return_invoice);
            cv_parent = itemView.findViewById(R.id.cv_parent);
            llMenu = itemView.findViewById(R.id.li_edit_img_collection_home_history_adapter);

        }
    }
    public void updateList(ArrayList<ReturnRequestAHDatamodel> list) {
        List = list;
        notifyDataSetChanged();

    }

}
