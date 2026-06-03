package com.product.sfa.customer.customeroperation.salesjob;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ApprovalAdapter extends RecyclerView.Adapter<ApprovalAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners {

    private Context cContext;
    private ArrayList<ReturnDataModel> returnList;
    String customerId,transactionId,payment_type,PageName;
    CustomerDataModel status;
    ReturnVoidListner listenerVoid;
    private Fragment dialogFragment;


    public ApprovalAdapter(Context cContext, ArrayList<ReturnDataModel> returnBatchList,String customerId,String transactionId,String payment_type,String PageName, ReturnVoidListner listenerVoid){
        this.cContext=cContext;
        this.returnList=returnBatchList;
        this.customerId=customerId;
        this.transactionId=transactionId;
        this.payment_type=payment_type;
        this.PageName=PageName;
        this.dialogFragment = dialogFragment;
        this.listenerVoid = listenerVoid;

    }

    @Override
    public ApprovalAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_retturn, parent, false);
        return new ApprovalAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ApprovalAdapter.ViewHolderCustomer holder, int position) {

        final ReturnDataModel model= returnList.get(position);
        try {
            holder.tvReturnNumber.setText(model.getReturnNumber());
            holder.tvDate.setText(model.getDate());
            holder.tvStatus.setText(model.getStatus());

//        if(model.getStatus().equals("N")){
//            holder.tvStatus.setTextColor(Color.parseColor("#4D4D4D"));}
//        else{
//            holder.tvStatus.setTextColor(Color.parseColor("#C55757"));
//            holder.tvSep.setVisibility(View.GONE);
//            holder.tvInvoice.setVisibility(View.GONE);
//            holder.tvInvoiceNumber.setVisibility(View.GONE);
//        }
            if (model.getInvoiceNumber().equals("") || model.getInvoiceNumber().equals("0")) {
                //          holder.tvRes.setBackgroundDrawable(ContextCompat.getDrawable(cContext, R.drawable.batch_bg_open));
//            holder.tvRes.setText("Opn");
                holder.tvWithOutInvoice.setVisibility(View.VISIBLE);
                holder.tvWithInvoice.setVisibility(View.GONE);
                holder.tvSep.setVisibility(View.GONE);
                holder.tvInvoice.setVisibility(View.GONE);
                holder.tvInvoiceNumber.setVisibility(View.GONE);
            } else {
                // holder.tvRes.setBackgroundDrawable(ContextCompat.getDrawable(cContext, R.drawable.batch_bg_res));
                holder.tvInvoice.setVisibility(View.VISIBLE);
                //   holder.tvRes.setText("Res");
                holder.tvWithInvoice.setVisibility(View.VISIBLE);
                holder.tvWithOutInvoice.setVisibility(View.GONE);
                holder.tvSep.setVisibility(View.VISIBLE);
                holder.tvInvoiceNumber.setVisibility(View.VISIBLE);
                holder.tvInvoiceNumber.setText(model.getInvoiceNumber());
            }

            if (model.getStatus().equals("Y")) {
                holder.ivCompleted.setVisibility(View.VISIBLE);
                holder.ivMenu.setVisibility(View.VISIBLE);
            } else {
                holder.ivCompleted.setVisibility(View.GONE);
                holder.ivMenu.setVisibility(View.GONE);
            }


            holder.cv_parent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getStatus().equals("N")) {
                        Intent intent = new Intent(cContext, ReturnDetailActivity.class);
                        intent.putExtra("return_number", model.getReturnNumber());
                        intent.putExtra("customerId", customerId);
                        intent.putExtra("transactionId", transactionId);
                        intent.putExtra("invoiceId", model.getInvoiceNumber());
                        intent.putExtra("invoiceDate", model.getDate());
                        intent.putExtra("requestId", model.getRequestId());
                        intent.putExtra("retType", "SC");
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("PageName", PageName);
                        intent.putExtra("isPage", model.getStatus());
                        cContext.startActivity(intent);
                    } else {

                    }


                }
            });


            holder.ivMenu.setOnClickListener(v -> {
                PopupMenu menuObject = new PopupMenu(cContext, v);
                menuObject.inflate(R.menu.void_menu);

                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch (item.getItemId()) {
                            case R.id.delete:
                                if (model != null) {
                                    holder.ivMenu.setVisibility(View.VISIBLE);
                                    listenerVoid.deleteDelivery(position, model.getRequestId());
                                    return true;
                                }
                                break;


                        }
                        return true;
                    }
                });

                menuObject.show();

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }


    }

    @Override
    public int getItemCount() {
        return returnList.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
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

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        CardView cv_parent;
        ImageView ivCompleted, iv_tick, ivMenu;
        TextView tvRes,tvOpen;
        TextView tvReturnNumber, tvDate,tvStatus,tvInvoiceNumber,tvSep,tvInvoice, tvWithInvoice ,tvWithOutInvoice;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            cv_parent= itemView.findViewById(R.id.cv_parent);
            tvReturnNumber = itemView.findViewById(R.id.tv_return_header_number);
            tvDate = itemView.findViewById(R.id.tv_return_date);
            tvStatus = itemView.findViewById(R.id.tv_return_header_staus);
            tvInvoiceNumber = itemView.findViewById(R.id.tv_return_invoice_number);
            tvSep = itemView.findViewById(R.id.tv_return_date_sep);
            tvInvoice = itemView.findViewById(R.id.tv_return_invoice);
            ivCompleted = itemView.findViewById(R.id.iv_completed);
            iv_tick = itemView.findViewById(R.id.iv_tick);
            tvRes = itemView.findViewById(R.id.tv_res_return_adapter);
            tvWithOutInvoice = itemView.findViewById(R.id.tv_with_Out_invoice);
            tvWithInvoice = itemView.findViewById(R.id.tv_with_invoice);
            ivMenu = itemView.findViewById(R.id.iv_menu);
        }
    }
}