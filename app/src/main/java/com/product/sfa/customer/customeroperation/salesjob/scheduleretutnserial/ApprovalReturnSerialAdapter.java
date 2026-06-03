package com.product.sfa.customer.customeroperation.salesjob.scheduleretutnserial;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnserial.ReturnSerialListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempScheduledReturnBatchTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ApprovalReturnSerialAdapter extends RecyclerView.Adapter<ApprovalReturnSerialAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<BatchArrayList> serialBatchList;

    ReturnSerialListener listener;
    String invoiceId;
    String isPage,PageName,transType;

    public ApprovalReturnSerialAdapter(Context cContext, ArrayList<BatchArrayList> serialBatchList,String invoiceId,String isPage,String PageName,String transType){
        this.cContext=cContext;
        this.serialBatchList=serialBatchList;
        this.invoiceId=invoiceId;
        this.isPage=isPage;
        this.PageName=PageName;
        this.transType=transType;
        this.listener = (ReturnSerialListener) cContext;
        TempScheduledReturnBatchTableAdapter.init(cContext);
    }


    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_approvalreturnserial_batch, parent, false);
        return new ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        try {
            final BatchArrayList model = serialBatchList.get(position);
            holder.tvBatchDate.setText(model.getBatch_Code());
            //holder.tvBatchDate.setText(model.getBatch_Date());
            if (invoiceId != null && invoiceId.length() > 0 && !invoiceId.equals("0")) {
                holder.ivChecked.setVisibility(View.VISIBLE);
                holder.ivCancel.setVisibility(View.GONE);
            } else {
                holder.ivChecked.setVisibility(View.GONE);
                holder.ivCancel.setVisibility(View.VISIBLE);
            }

            if (model.getChecked().equals("Y")) {
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
            } else {
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
            }
            holder.rl_parent.setOnClickListener(view -> {
                if (model.getChecked().equals("N")) {
                    model.setChecked("Y");
                    model.setBatchQty("1");
                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
                    serialBatchList.get(position).setBatchQty("1");
                    listener.SelectionChanged(position, 1);
                } else {
                    model.setChecked("N");
                    model.setBatchQty("0");
                    serialBatchList.get(position).setBatchQty("0");
                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                    listener.SelectionChanged(position, -1);
                }
                notifyItemChanged(position);
            });
//            holder.ivCancel.setOnClickListener(v -> {
//                if (!(isPage.equals("pending"))) {
//                    TempScheduledReturnBatchTableAdapter.deleteSerialRecord(model.getBatch_Code(),model.getItemId(),PageName,"S");
//                    serialBatchList.remove(position);
//                    notifyItemRemoved(position);
//                    notifyItemRangeChanged(position, serialBatchList.size());
//                    listener.delete(position);
//                }
//
//                //listener.cancel(position,holder.tvprntrnid.getText().toString(),1);
//            });
            holder.ivCancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (!(isPage.equals("pending"))) {
                        new AlertDialog.Builder(view.getContext())
                                .setTitle(cContext.getResources().getString(R.string.alert))
                                .setMessage(cContext.getResources().getString(R.string.Are_you_sure_you_want_to_delete_this_serial))
                                .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        TempScheduledReturnBatchTableAdapter.deleteSerialRecord(model.getBatch_Code(), model.getItemId(), PageName, "S", transType);
                                        serialBatchList.remove(position);
                                        notifyItemRemoved(position);
                                        notifyItemRangeChanged(position, serialBatchList.size());
                                        listener.delete(position);
                                    }
                                })
                                .setNegativeButton(android.R.string.no, null) // Do nothing on "No" button click
//                        .setIcon(android.R.drawable.ic_dialog_alert)
                                .show();
                    }
                }
            });
        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public int getItemCount() {
        return serialBatchList.size();
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        RelativeLayout rl_parent;
        TextView tvBatchCode, tvBatchDate;
        ImageView ivChecked,ivCancel;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            try {
                rl_parent = itemView.findViewById(R.id.rl_parent);
                tvBatchDate = itemView.findViewById(R.id.tv_batch_code_load_in_batch);
                ivChecked = itemView.findViewById(R.id.iv_checked_loadin_batch);
                ivCancel = itemView.findViewById(R.id.iv_cancel);
            }catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
            }
        }
    }
}
