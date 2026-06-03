package com.product.sfa.merchandising.DisputeRequest.DisputeRequestForm.DisputeRequestFormDetail;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;

import com.product.sfa.merchandising.DisputeRequest.SelectedCount;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class DisputeRequestFormDetailAdapter extends  RecyclerView.Adapter<DisputeRequestFormDetailAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<DisputeRequestFormDetailModel> itemList;
    String transStatus;
    SelectedCount listener;

    public DisputeRequestFormDetailAdapter(Context cContext, ArrayList<DisputeRequestFormDetailModel> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.transStatus=transStatus;
        this.listener = (SelectedCount) cContext;
    }

    @Override
    public DisputeRequestFormDetailAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_dispute_request_form_detail, parent, false);
        return new DisputeRequestFormDetailAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        try {

            final DisputeRequestFormDetailModel model = itemList.get(position);
            holder.tvDrNumber.setText(model.getInvoiceNumber());
            holder.tvDrDate.setText(model.getInvoicedDate());
            holder.tvDrAmount.setText(model.getInvoiceBalance());
            holder.tvTotalAmount.setText(model.getInvoiceAmount());

            holder.rlDrdetailAdapter.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (model.getChecklist()) {
                        model.setChecklist(Boolean.FALSE);
                        holder.ivCheckBox.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                    } else {
                        model.setChecklist(Boolean.TRUE);
                        holder.ivCheckBox.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
                    }
                    notifyDataSetChanged();
                    listener.SelectionChanged();
                }
            });

            if (model.getChecklist().equals(true)) {
                holder.ivCheckBox.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
            } else {
                holder.ivCheckBox.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
            }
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
        return itemList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvDrNumber, tvDrDate, tvDrTime,tvDrAmount,tvTotalAmount;
        RelativeLayout rlDrdetailAdapter,rlCheckbox;
        ImageView ivCheckBox;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvDrNumber = itemView.findViewById(R.id.tv_open_number_request);
            tvDrAmount = itemView.findViewById(R.id.tv_amount_space);
            tvDrDate = itemView.findViewById(R.id.tv_date_ar_collection_home_adapter);
            tvDrTime = itemView.findViewById(R.id.tv_time_ar_collection_home_adapter);

            rlDrdetailAdapter = itemView.findViewById(R.id.rl_dispute_request_form_detail_adapter);
            tvTotalAmount = itemView.findViewById(R.id.tv_select_all_listing_count);
            ivCheckBox = itemView.findViewById(R.id.iv_selectAll);
            rlCheckbox = itemView.findViewById(R.id.rl_checkbox);

        }
    }
    public void updateList(ArrayList<DisputeRequestFormDetailModel> list) {
        itemList = list;
        notifyDataSetChanged();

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
}