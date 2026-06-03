package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice.salesbatch;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;


import androidx.recyclerview.widget.RecyclerView;


import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice.salesbatch.serialListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialSalesTableAdapter;

import java.util.ArrayList;

public class FreeGoodSerialAdapter extends RecyclerView.Adapter<FreeGoodSerialAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<BatchArrayList> serialBatchList;
    serialListener seriallistner;
    String status,isPage,qtyAddedStatus;
    int totalQty;


    public FreeGoodSerialAdapter(Context cContext, ArrayList<BatchArrayList> serialBatchList,String status,String isPage,String qtyAddedStatus,int totalQty){
        this.cContext=cContext;
        this.serialBatchList=serialBatchList;
        this.seriallistner = (serialListener) cContext;
        this.status = status;
        this.isPage = isPage;
        this.qtyAddedStatus = qtyAddedStatus;
        this.totalQty = totalQty;
        TempSerialSalesTableAdapter.init(cContext);

    }

    @Override
    public FreeGoodSerialAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_serial_batch_sales, parent, false);
        return new FreeGoodSerialAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder( FreeGoodSerialAdapter.ViewHolderCustomer holder, int position) {

        final BatchArrayList model= serialBatchList.get(position);
        try {
            holder.tvBatchCode.setText(model.getBatch_Code());
            holder.tvBatchDate.setText(model.getBatch_Date());
            if (qtyAddedStatus.equals("N")) {
                holder.ivChecked.setEnabled(false);
                holder.ivChecked.setAlpha(0.5f);
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                model.setChecked("N");
                TempSerialSalesTableAdapter.deleteDetaildataserial(model.getItemId(), model.getBatch_Code(), model.getDsp_serial_id());

                model.setChecked("N");
                //SalesBatchTableAdapter.updateSerialChecked(model.getItemId(),model.getBatch_Code(),"0",model.getDspSerialId(),"N","S");

            } else {
                holder.ivChecked.setEnabled(true);
                holder.ivChecked.setAlpha(1.0f);
                if (model.getChecked().equals("Y")) {
                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
                } else {
                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                }
            }
//        if (model.getChecked().equals("Y")){
//            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
//        }else {
//            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
//        }
//        if(isPage.equals("Approval")){
//            holder.ivChecked.setEnabled(true);
//            holder.ivChecked.setAlpha(1.0f);
//
//
//        } else {
//            holder.ivChecked.setEnabled(false);
//            holder.ivChecked.setAlpha(0.5f);
//        }


            holder.ivChecked.setOnClickListener(view -> {
                if (model.getChecked().equals("N")) {
                    model.setChecked("Y");
                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
                    serialBatchList.get(position).setLiQty("1");
                    seriallistner.SelectionChanged(position, 1);
                } else {
                    model.setChecked("N");
                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                    serialBatchList.get(position).setLiQty("0");
                    seriallistner.SelectionChanged(position, -1);
                }
                notifyItemChanged(position);
            });
            holder.rl_parent.setOnClickListener(view -> {
                if (model.getChecked().equals("N")) {
                    model.setChecked("Y");
                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
                    serialBatchList.get(position).setLiQty("0");
                    seriallistner.SelectionChanged(position, 1);
                } else {
                    model.setChecked("N");
                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                    serialBatchList.get(position).setLiQty("1");
                    seriallistner.SelectionChanged(position, -1);
                }
                notifyItemChanged(position);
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
            rl_parent= itemView.findViewById(R.id.rl_parent);
            tvBatchCode = itemView.findViewById(R.id.tv_batch_code_load_in_batch);
            tvBatchDate = itemView.findViewById(R.id.tv_batch_date_load_in_batch);
            ivChecked = itemView.findViewById(R.id.iv_checked_loadin_batch);
            rlCheck = itemView.findViewById(R.id.rl_parent_end_batch);
        }
    }
    public void updateList(ArrayList<BatchArrayList> list) {
        serialBatchList = list;
        notifyDataSetChanged();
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
}
