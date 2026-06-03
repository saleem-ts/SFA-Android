package com.product.sfa.customer.customeroperation.salesjob;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.TempScheduledReturnBatchTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ReturnHeaderAdapter extends RecyclerView.Adapter<ReturnHeaderAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners{

        private Context cContext;
        private ArrayList<ReturnDataModel> returnList;
        String customerId,transactionId,payment_type,PageName;


    public ReturnHeaderAdapter(Context cContext, ArrayList<ReturnDataModel> returnBatchList,String customerId,String transactionId,String payment_type,String PageName){
            this.cContext=cContext;
            this.returnList=returnBatchList;
            this.customerId=customerId;
            this.transactionId=transactionId;
        this.payment_type=payment_type;
        this.PageName=PageName;
        TempScheduledReturnBatchTableAdapter.init(cContext);

        }

        @Override
        public ReturnHeaderAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

            View view;
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_header_adapter, parent, false);
            return new ReturnHeaderAdapter.ViewHolderCustomer(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ReturnHeaderAdapter.ViewHolderCustomer holder, int position) {

            final ReturnDataModel model= returnList.get(position);
            try {
                holder.tvReturnNumber.setText(model.getReturnNumber());
                holder.tvDate.setText(model.getDate());
                holder.tvInvoiceNumber.setText(model.getInvoiceNumber());
                holder.tvStatus.setText(model.getApprovalStatus());
                holder.cv_parent.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        //if(!model.getApprovalStatus().equals("P")) {
                        Intent intent = new Intent(cContext, ReturnDetailActivity.class);
                        intent.putExtra("return_number", model.getReturnNumber());
                        intent.putExtra("isType", "noInvoice");
                        intent.putExtra("customerId", customerId);
                        intent.putExtra("transactionId", transactionId);
                        intent.putExtra("invoiceId", model.getInvoiceNumber());
                        intent.putExtra("invoiceDate", model.getDate());
                        intent.putExtra("requestId", model.getReturnId());
                        intent.putExtra("approvalTransId", model.getApprovalTransId());
                        intent.putExtra("payment_type", payment_type);
                        if (model.getApprovalStatus().equals("Pending")) {
                            intent.putExtra("isPage", "pending");
                        } else if (model.getApprovalStatus().equals("Action Taken")) {
                            intent.putExtra("isPage", "approved");
                            intent.putExtra("scheduleret_approvalheader_id", model.getScheduleReturnApprovalHeaderId());
                        } else {
                            intent.putExtra("isPage", "rejected");
                        }
                        intent.putExtra("PageName", PageName);
                        TempScheduledReturnBatchTableAdapter.deleteTempTableBatch();
                        cContext.startActivity(intent);
                        //}
                    }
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
            ImageView ivCompleted;
            TextView tvRes,tvOpen;
            TextView tvReturnNumber, tvDate,tvStatus,tvInvoiceNumber,tvSep,tvInvoice, tvWithInvoice ,tvWithOutInvoice;

            public ViewHolderCustomer(@NonNull View itemView) {
                super(itemView);
                cv_parent = itemView.findViewById(R.id.cv_parent);
                tvReturnNumber = itemView.findViewById(R.id.tv_return_header_number);
                tvDate = itemView.findViewById(R.id.tv_return_date);
                tvStatus = itemView.findViewById(R.id.tv_return_header_staus);
                tvInvoiceNumber = itemView.findViewById(R.id.tv_return_invoice_number);
                tvSep = itemView.findViewById(R.id.tv_return_date_sep);
                tvInvoice = itemView.findViewById(R.id.tv_return_invoice);
                ivCompleted = itemView.findViewById(R.id.iv_completed);
                tvRes = itemView.findViewById(R.id.tv_res_return_adapter);
                tvStatus = itemView.findViewById(R.id.tv_status_approval_adapter);
            }
        }
    }