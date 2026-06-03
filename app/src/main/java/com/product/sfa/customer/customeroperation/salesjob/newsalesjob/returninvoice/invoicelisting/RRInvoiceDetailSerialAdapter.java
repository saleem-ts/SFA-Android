package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.invoicelisting;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.serialListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.TempSerialSalesTableAdapter;

import java.util.ArrayList;

public class RRInvoiceDetailSerialAdapter extends RecyclerView.Adapter<RRInvoiceDetailSerialAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<BatchArrayList> serialBatchList;
    serialListener seriallistner;
    String status,isPage,qtyAddedStatus;
    int totalQty,totalCount1;



    public RRInvoiceDetailSerialAdapter(Context cContext, ArrayList<BatchArrayList> serialBatchList, String invoicenumber, String ispage){
        this.cContext=cContext;
        this.serialBatchList=serialBatchList;
        this.seriallistner = (serialListener) cContext;
        this.status = status;
        this.isPage = isPage;
        this.qtyAddedStatus = qtyAddedStatus;
        this.totalQty = totalQty;
        this.totalCount1 = totalCount1;

        TempSerialSalesTableAdapter.init(cContext);

    }

    @Override
    public RRInvoiceDetailSerialAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_serial_rr_invoice, parent, false);
        return new RRInvoiceDetailSerialAdapter.ViewHolderCustomer(view);
    }




    @Override
    public void onBindViewHolder(RRInvoiceDetailSerialAdapter.ViewHolderCustomer holder, int position) {

        try {
            final BatchArrayList model = serialBatchList.get(position);
            holder.tvBatchCode.setText(model.getBatch_Code());
            holder.ivChecked.setVisibility(View.VISIBLE);

            holder.ivChecked.setEnabled(true);
            if (model.getIsChecked().equals("Y")) {
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
            } else {
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
            }

            holder.rl_parent.setOnClickListener(view -> {
                if (model.getIsChecked().equals("N")) {
                    model.setIsChecked("Y");
                    model.setBatchQty("1");
                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));

                    serialBatchList.get(position).setBatchQty("1");
//                upDatePhyStock(serialBatchList.get(position).getItemId(),serialBatchList.get(position).getBatch_Code(),serialBatchList.get(position).getChecked(),serialBatchList.get(position).getPhy_stk());
                    seriallistner.SelectionChanged(position, 1);
                } else {
                    model.setIsChecked("N");
                    model.setBatchQty("0");
                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                    serialBatchList.get(position).setBatchQty("0");
//                upDatePhyStock(serialBatchList.get(position).getItemId(),serialBatchList.get(position).getBatch_Code(),serialBatchList.get(position).getChecked(),serialBatchList.get(position).getPhy_stk());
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

    @Override
    public int getItemCount() {
        return serialBatchList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        RelativeLayout rl_parent,rlCheck;
        TextView tvBatchCode, tvBatchDate;
        ImageView ivChecked;

        public ViewHolderCustomer(View itemView) {
            super(itemView);
            try {
                rl_parent = itemView.findViewById(R.id.rl_parent);
                tvBatchCode = itemView.findViewById(R.id.tv_batch_code_load_in_batch);
                tvBatchDate = itemView.findViewById(R.id.tv_batch_date_load_in_batch);
                ivChecked = itemView.findViewById(R.id.iv_checked_loadin_batch);
                rlCheck = itemView.findViewById(R.id.rl_parent_end_batch);
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
            }

        }
    }
    public void updateList(ArrayList<BatchArrayList> list) {
        serialBatchList = list;
        notifyDataSetChanged();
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

}
