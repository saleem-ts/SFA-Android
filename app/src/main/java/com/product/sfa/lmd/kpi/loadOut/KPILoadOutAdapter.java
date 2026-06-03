package com.product.sfa.lmd.kpi.loadOut;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.lmd.customer.customeroperation.Return.ReturnDataModel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class KPILoadOutAdapter extends RecyclerView.Adapter<KPILoadOutAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private static int VIEW_TYPE;
    private ArrayList<ReturnDataModel> customerList;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }
    private Context cContext;

    public KPILoadOutAdapter(Context cContext, ArrayList<ReturnDataModel> customerBatchList){
        this.cContext=cContext;
        this.customerList=customerBatchList;

    }
    @Override
    public KPILoadOutAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_ah_loadout, parent, false);
        return new KPILoadOutAdapter.ViewHolderCustomer(view);
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(KPILoadOutAdapter.ViewHolderCustomer holder, int position) {
        try{
        final ReturnDataModel model = customerList.get(position);

        holder.customer_name.setText(model.getRrh_RequestNumber());
//        holder.customer_phone.setText(model.getRrh_RequestNumber());
        holder.customer_date.setText(model.getDate());
        holder.customer_time.setText(model.getTime());
        holder.tvCategory.setText(model.getStatus());
        holder.rl_customer_detail.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, KPILoadOutDetailActivity.class);
            intent.putExtra("return_number", model.getRrh_RequestNumber());
            intent.putExtra("dspId", String.valueOf(model.getDspID()));
            intent.putExtra("invoiceDate", model.getDate());
            intent.putExtra("requestId", String.valueOf(model.getRrh_ID()));
            intent.putExtra("status", String.valueOf(model.getStatus()));
            cContext.startActivity(intent);
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage,cContext.getResources().getString(R.string.ok), "", "", "");
        }

    }
    @Override
    public int getItemViewType(int position) {
        return getViewType();
    }

    @Override
    public int getItemCount() {
        return customerList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }


    public static class ViewHolderCustomer extends RecyclerView.ViewHolder{

        Button customer_alphabet;
        TextView customer_name;
        TextView customer_id;
        TextView customer_phone;
        TextView customer_date;
        TextView customer_time;
        TextView tvCategory;
        RelativeLayout rl_customer_detail;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            customer_alphabet = itemView.findViewById(R.id.btn_customer_icon);
            customer_id = itemView.findViewById(R.id.tv_customer_id);
            customer_name = itemView.findViewById(R.id.tv_customer_name);
            customer_date = itemView.findViewById(R.id.tv_customer_date);
            customer_phone = itemView.findViewById(R.id.tv_customer_phone);
            customer_time = itemView.findViewById(R.id.tv_customer_time);
            tvCategory = itemView.findViewById(R.id.tv_category);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);

        }
    }

    public void updateList(ArrayList<ReturnDataModel> list){
        customerList = list;
        notifyDataSetChanged();

    }
}
