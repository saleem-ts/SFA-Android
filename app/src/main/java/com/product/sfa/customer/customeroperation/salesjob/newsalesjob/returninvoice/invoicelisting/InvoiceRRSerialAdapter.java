package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.invoicelisting;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.serialListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestSingleInvoiceBatchTableAdapter;

import java.util.ArrayList;

public class InvoiceRRSerialAdapter extends RecyclerView.Adapter<InvoiceRRSerialAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners {

    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem;
    String isPage,qtyAddedStatus;
    int totalQty;
    serialListener seriallistner;
    String ItemID;

    public InvoiceRRSerialAdapter(Context cContext, ArrayList<BatchArrayList> batch_list, String ItemID, String isPage, String qtyAddedStatus, int totalQty) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.ItemID = ItemID;
        this.isPage = isPage;
        this.qtyAddedStatus = qtyAddedStatus;
        this.totalQty = totalQty;
        this.seriallistner = (serialListener) cContext;
        ReturnRequestSingleInvoiceBatchTableAdapter.init(cContext);

    }



    @Override
    public InvoiceRRSerialAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_serial_batch, parent, false);
        return new InvoiceRRSerialAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(InvoiceRRSerialAdapter.ViewHolderCustomer holder, int position) {
        final BatchArrayList model= batch_list.get(position);
        try {
            holder.tvBatchCode.setText(model.getBatch_Code());

            if (model.getChecked().equals("Y")) {
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
            } else {
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
            }

            holder.rl_parent.setOnClickListener(view -> {
                Log.d("LoadOutSerialAdapter", "Checkbox clicked at position: " + position);
                if (model.getChecked().equals("N")) {
                    model.setChecked("Y");
                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));

                    batch_list.get(position).setBatchQty("1");
//                upDatePhyStock(ItemID,batch_list.get(position).getBatch_Code(),batch_list.get(position).getChecked(),batch_list.get(position).getPhy_stk());

                    seriallistner.SelectionChanged(position, 1);
                } else {
                    model.setChecked("N");
                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                    batch_list.get(position).setBatchQty("0");
//                upDatePhyStock(ItemID,batch_list.get(position).getBatch_Code(),batch_list.get(position).getChecked(),batch_list.get(position).getPhy_stk());

                    seriallistner.SelectionChanged(position, -1);
                }
                notifyItemChanged(position);
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }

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
    public int getItemCount() {
        return batch_list.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        RelativeLayout rl_parent;
        TextView tvBatchCode;
        ImageView ivChecked;

        public ViewHolderCustomer(View itemView) {
            super(itemView);
            rl_parent= itemView.findViewById(R.id.rl_parent);
            tvBatchCode = itemView.findViewById(R.id.tv_batch_code_load_in_batch);
            ivChecked = itemView.findViewById(R.id.iv_checked_loadin_batch);
        }
    }
    public void updateList(ArrayList<BatchArrayList> list) {
        batch_list = list;
        notifyDataSetChanged();
    }
    public void upDatePhyStock(String ItemID,String BatchNo,String Checked,String PhyStk){
        ReturnRequestSingleInvoiceBatchTableAdapter.update_checked_qty(ItemID,BatchNo, Checked,PhyStk);
        //N
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}
