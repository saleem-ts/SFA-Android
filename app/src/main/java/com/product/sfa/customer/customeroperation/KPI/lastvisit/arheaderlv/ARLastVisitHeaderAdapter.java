package com.product.sfa.customer.customeroperation.KPI.lastvisit.arheaderlv;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.arheaderlv.ardetaillv.ARLastVisitDetailActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ARLastVisitHeaderAdapter extends RecyclerView.Adapter<ARLastVisitHeaderAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<ARCollectionHeaderDataModel> customer_list;
    String page;

    public ARLastVisitHeaderAdapter(Context cContext, ArrayList<ARCollectionHeaderDataModel> customer_list,String page) {
        this.cContext = cContext;
        this.customer_list = customer_list;
        this.page = page;
    }
    @Override
    public ARLastVisitHeaderAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.a_r_last_visit_header_adapter, parent, false);
        return new ARLastVisitHeaderAdapter.ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(ARLastVisitHeaderAdapter.@NonNull ViewHolderCustomer holder, int position) {
        try {
            ARCollectionHeaderDataModel model = customer_list.get(position);

            holder.transaction_id.setText(model.getArCollectionID());
            holder.tvMode.setText(model.getPaymentMode());
            holder.date.setText(model.getCreatedDate() + " | " + model.getTime());

            holder.rl_ar_header.setOnClickListener(view -> {
                Intent intent = new Intent(cContext, ARLastVisitDetailActivity.class);
                intent.putExtra("transaction_id", model.getArCollectionID());
                intent.putExtra("date", model.getCreatedDate());
                intent.putExtra("time", model.getTime());
                intent.putExtra("bankname", model.getBankName());
                intent.putExtra("chequeno", model.getChequeNo());
                intent.putExtra("chequedate", model.getChequeDate());
                intent.putExtra("collectedamount", model.getTotalCollectedAmount());
                intent.putExtra("mode", model.getPaymentMode());
                intent.putExtra("image", model.getImage1());
                intent.putExtra("arhId", model.getArh_ID());
                intent.putExtra("page", page);
                cContext.startActivity(intent);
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
        return customer_list.size();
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
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView transaction_id;
        TextView date,tvMode;
        RelativeLayout rl_ar_header;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            transaction_id = itemView.findViewById(R.id.tv_transaction_id_ar_lv_adapter);
            date = itemView.findViewById(R.id.tv_date_ar_lv_adapter);
            tvMode = itemView.findViewById(R.id.tv_mode_ar_lv_adapter);
            rl_ar_header = itemView.findViewById(R.id.rl_ar_lv_adapter);
        }

    }

    public void updateList(ArrayList<ARCollectionHeaderDataModel> list) {
        customer_list = list;
        notifyDataSetChanged();

    }

}