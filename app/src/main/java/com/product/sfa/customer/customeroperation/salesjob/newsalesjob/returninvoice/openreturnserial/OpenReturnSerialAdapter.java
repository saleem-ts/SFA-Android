package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnserial;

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
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class OpenReturnSerialAdapter extends RecyclerView.Adapter<OpenReturnSerialAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<BatchArrayListInvoice> serialBatchList;
    ReturnSerialListener listener;
    String invoiceId;
    String isPage,PageName,page;

    public OpenReturnSerialAdapter(Context cContext, ArrayList<BatchArrayListInvoice> serialBatchList,String invoiceId,String isPage,String PageName,String Page){
        this.cContext=cContext;
        this.serialBatchList=serialBatchList;
        this.invoiceId=invoiceId;
        this.isPage=isPage;
        this.page=Page;
        this.PageName=PageName;
        this.listener = (ReturnSerialListener) cContext;
        TempOpenReturnBatchTableAdapter.init(cContext);
    }


    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_open_return_serial, parent, false);
        return new ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        try {
            final BatchArrayListInvoice model = serialBatchList.get(position);
            holder.tvBatchDate.setText(model.getBatch_Code());
            holder.ivChecked.setVisibility(View.GONE);
            holder.ivCancel.setVisibility(View.VISIBLE);
            if (page.equals("returnAdapter")) {
                holder.ivCancel.setVisibility(View.INVISIBLE);
            } else {
                holder.ivCancel.setVisibility(View.VISIBLE);
            }

            if (model.getChecked().equals("Y")) {
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
            } else {
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
            }
            holder.ivChecked.setOnClickListener(view -> {
                if (model.getChecked().equals("N")) {
                    model.setChecked("Y");
                    model.setBatchQty("1");
                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
                    listener.SelectionChanged(position, 1);
                } else {
                    model.setChecked("N");
                    model.setBatchQty("0");
                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                    listener.SelectionChanged(position, -1);
                }
                notifyItemChanged(position);
            });
            holder.ivCancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    new AlertDialog.Builder(view.getContext())
                            .setTitle(cContext.getResources().getString(R.string.alert))
                            .setMessage(cContext.getResources().getString(R.string.Are_you_sure_you_want_to_delete_this_serial))
                            .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int which) {
                                    TempOpenReturnBatchTableAdapter.deleteSerialRecord(model.getBatch_Code(), model.getItemId(), PageName, "S");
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
            });


//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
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
                //tvBatchCode = itemView.findViewById(R.id.tv_batch_code_load_in_batch);
                tvBatchDate = itemView.findViewById(R.id.tv_batch_code_load_in_batch);
                ivChecked = itemView.findViewById(R.id.iv_checked_loadin_batch);
                ivCancel = itemView.findViewById(R.id.iv_cancel);
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
            }
        }
    }
}
