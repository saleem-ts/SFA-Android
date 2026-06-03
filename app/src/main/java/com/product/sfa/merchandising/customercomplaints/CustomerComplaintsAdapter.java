package com.product.sfa.merchandising.customercomplaints;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;


import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerGeneralComplaintDBModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerComplaintsAdapter extends RecyclerView.Adapter<CustomerComplaintsAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{

    private static final String TAG = "CustomerComplaintsAdapter";

    private Context cContext;
    private ArrayList<CustomerGeneralComplaintDBModel> customer_list;
    private ComplaintListener listener;
    String fromPage;

    public CustomerComplaintsAdapter(Context cContext, ArrayList<CustomerGeneralComplaintDBModel> customer_list,String fromPage) {
        this.cContext = cContext;
        this.customer_list = customer_list;
        listener = (ComplaintListener) cContext;
        this.fromPage = fromPage;
    }


    @NonNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_customer_complaints_cell, parent, false);
        return new ViewHolderCustomer(view);

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView customer_name;
        TextView customer_phone;
        LinearLayout llParent;
        TextView tvDateTime;
        Button btnLetterIcon;
        ImageView ivCancel;
        TextView  tvDate,tvTime, tvCusName, tvDivider ;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            customer_name = itemView.findViewById(R.id.tv_customer_complaints_name);
            customer_phone = itemView.findViewById(R.id.tv_customer_complaints_phone);
            llParent = itemView.findViewById(R.id.ll_customer_complaint_click);
            btnLetterIcon = itemView.findViewById(R.id.btn_customer_icon);
            ivCancel = itemView.findViewById(R.id.iv_delete_complaints);
            ivCancel = itemView.findViewById(R.id.iv_delete_complaints);
            tvCusName = itemView.findViewById(R.id.tv_customer_name);
            tvDivider = itemView.findViewById(R.id.tv_divider_sh2);
            tvDate = itemView.findViewById(R.id.tv_sh_date_adapter);
            tvTime = itemView.findViewById(R.id.tv_sh_time_adapter);


        }
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        try {

            final CustomerGeneralComplaintDBModel model = customer_list.get(position);
            holder.customer_name.setText(model.getGenComp_Cus_Name());
            holder.customer_phone.setText(model.getGenComp_Cus_Mob());
            holder.btnLetterIcon.setText(String.valueOf(model.getGenComp_Cus_Name().charAt(0)));
            if (fromPage.equals("ahHome")) {
                holder.ivCancel.setVisibility(View.GONE);
                DateTimeModel dateTimeModel = new DateTimeModel();
                dateTimeModel.setValue(model.getDate());
                dateTimeModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                dateTimeModel.setToFormat("dd MMM yyyy");

                DateTimeModel dateTimeModel2 = new DateTimeModel();
                dateTimeModel2.setValue(model.getDate());
                dateTimeModel2.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                dateTimeModel2.setToFormat("HH:mm");
                holder.tvDate.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel));
                holder.tvTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel2));
                holder.tvCusName.setText(model.getCusCode() + " - " + model.getCusName());

            } else if (fromPage.equals("customerOperation")) {
                holder.ivCancel.setVisibility(View.VISIBLE);
                holder.tvDate.setVisibility(View.GONE);
                holder.tvTime.setVisibility(View.GONE);
                holder.tvCusName.setVisibility(View.GONE);
                holder.tvDivider.setVisibility(View.GONE);
            } else {
                holder.ivCancel.setVisibility(View.GONE);
                holder.tvDate.setVisibility(View.GONE);
                holder.tvTime.setVisibility(View.GONE);
                holder.tvCusName.setVisibility(View.GONE);
                holder.tvDivider.setVisibility(View.GONE);
            }

            holder.llParent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(cContext, CustomerComplaintsActivity.class);
                    intent.putExtra("BlankRowID", Long.valueOf(model.getID()));
                    intent.putExtra("customer_id", model.getGenComp_Cus_ID());
                    intent.putExtra("transaction_id", model.getTransactionID());
                    intent.putExtra("isEdit", true);
                    intent.putExtra("fromPage", fromPage);
                    cContext.startActivity(intent);
                }
            });
            holder.ivCancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.delete(position);
//                CustomerGenComplaintsTableAdapter.deleteOneRecord(model.getID(),model.getTransactionID());
//                CustomerProdComplaintsTableAdapter.deleteOneRecord(model.getID(),model.getTransactionID());
//                customer_list.remove(position);
//                notifyDataSetChanged();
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
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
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
    public int getItemCount() {
        return customer_list.size();
    }


}
