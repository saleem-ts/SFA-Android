package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests;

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
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ReturnRequestHeaderAdapter extends  RecyclerView.Adapter<ReturnRequestHeaderAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<ReturnRequestHeaderDataModel> List;
    String cusId,IsWithoutInv="";

    public ReturnRequestHeaderAdapter(Context cContext, ArrayList<ReturnRequestHeaderDataModel> List,String cusId) {
        this.cContext = cContext;
        this.List = List;
        this.cusId = cusId;
    }
    @NonNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_request_header_adapter, parent, false);

        return new ViewHolderCustomer(view);

    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        final ReturnRequestHeaderDataModel model = List.get(position);
     //   holder.tvRetType.setText(model.getRetType());
        try {
            holder.tvHeaderNo.setText(model.getHeaderId());
            holder.tv_date_time.setText(model.getDate());

            if (model.getRetType().equals("GR")) {
                holder.tvRetType.setVisibility(View.VISIBLE);
                // holder.tvRetType.setTextColor(Color.rgb(200,0,0));
                holder.tvRetTypeBad.setVisibility(View.GONE);
            } else {
                holder.tvRetType.setVisibility(View.GONE);
                holder.tvRetTypeBad.setVisibility(View.VISIBLE);
            }
            if (model.getInvoiceType().equals("M")) {
                IsWithoutInv = "withInv";
                holder.tvInvNo.setText(cContext.getResources().getString(R.string.multiple_invoices));

            } else {
                if (model.getInvoiceId().equals("0") || model.getInvoiceId().equals(" ")) {
                    holder.tvInvNo.setText(cContext.getResources().getString(R.string.without_invoice));
                    IsWithoutInv = "withoutInv";
                } else {
                    holder.tvInvNo.setText(cContext.getResources().getString(R.string.invoice_no_colon) + " " + model.getInvoiceNumber());
                    holder.tvInvNo.setVisibility(View.VISIBLE);
                    IsWithoutInv = "withInv";
                }
            }

            holder.cv_parent.setOnClickListener(view -> {
                Intent intent = new Intent(cContext, ReturnRequestDetailActivity.class);
                intent.putExtra("RequestID", model.getReq_id());
                intent.putExtra("RequestNumber", model.getHeaderId());
                intent.putExtra("Date", model.getDate());
                intent.putExtra("ReturnType", model.getRetType());
                intent.putExtra("cusId", cusId);
                intent.putExtra("CusCode", model.getCus_Code());
                intent.putExtra("CusName", model.getCus_Name());
                intent.putExtra("SubTotal", model.getSubtotal());
                intent.putExtra("Vat", model.getVat());
                intent.putExtra("Total", model.getTotal());
                intent.putExtra("Signature", model.getSignature());
                intent.putExtra("Attachment", model.getAttachment());
                intent.putExtra("Remark", model.getRemark());
                intent.putExtra("Time", model.getTime());
                intent.putExtra("invoicetype", model.getInvoiceType());
                intent.putExtra("rettype", model.getInvoiceId());
                intent.putExtra("ReturnBatchSetting", model.getReturnBatchSetting());
                if (model.getInvoiceId().equals("0") || model.getInvoiceId().equals(" "))
                    intent.putExtra("invId", "0");
                else {
                    intent.putExtra("invId", model.getInvoiceId());
                }
                cContext.startActivity(intent);
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }

    }
    @Override
    public int getItemCount()
    {
        return List.size();
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvRetType, tvRetTypeBad,tvHeaderNo,tvInvNo, tv_return_invoice,tv_date_time;
        RelativeLayout rl_layout;
        CardView cv_parent;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvRetType = itemView.findViewById(R.id.tv_return_type_return_adapter);
            tv_date_time = itemView.findViewById(R.id.tv_date_time);
            tvRetTypeBad = itemView.findViewById(R.id.tv_returnb_type_return_adapter);
            tvHeaderNo = itemView.findViewById(R.id.tv_return_header_number);
            tvInvNo = itemView.findViewById(R.id.tv_return_invoice_number);
            tv_return_invoice = itemView.findViewById(R.id.tv_return_invoice);
            cv_parent = itemView.findViewById(R.id.cv_parent);


        }
    }
    public void updateList(ArrayList<ReturnRequestHeaderDataModel> list) {
        List = list;
        notifyDataSetChanged();

    }

}