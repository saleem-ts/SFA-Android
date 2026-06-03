package com.product.sfa.customer.customeroperation.KPI.lastvisit.orderheaderlv;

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
import com.product.sfa.customer.customeroperation.KPI.lastvisit.orderheaderlv.orderrequestlvdetails.OrderRequestLVDetailActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class OrderRequestLVHeaderAdapter extends RecyclerView.Adapter< OrderRequestLVHeaderAdapter.ViewHolderCustomer> {


    private Context cContext;
    private ArrayList<CollectionHeaderDataModel> customer_list;
    String isPage;

    public OrderRequestLVHeaderAdapter(Context cContext, ArrayList<CollectionHeaderDataModel> customer_list,String isPage) {
        this.cContext = cContext;
        this.customer_list = customer_list;
        this.isPage = isPage;
    }
    @Override
    public OrderRequestLVHeaderAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.order_request_l_v_header_adapter, parent, false);
        return new OrderRequestLVHeaderAdapter.ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(OrderRequestLVHeaderAdapter.@NonNull ViewHolderCustomer holder, int position) {
        try {
            final CollectionHeaderDataModel model = customer_list.get(position);

            holder.transaction_id.setText(model.getOrderNumber());
//        holder.amount.setText(model.getGrandTotal());
            //holder.amount.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getGrandTotal())));
            holder.date.setText(model.getCreate_date() + " | " + model.getCreate_date_time());
            holder.amount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(model.getGrandTotal()))));


            holder.rl_order_request_lv.setOnClickListener(view -> {
                Intent intent = new Intent(cContext, OrderRequestLVDetailActivity.class);
                intent.putExtra("orderId", model.getOrder_id());
                intent.putExtra("isPage", isPage);
                intent.putExtra("invoicenumber", model.getOrderNumber());
                intent.putExtra("time", model.getCreate_date_time());
                intent.putExtra("date", model.getCreate_date());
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

    @Override
    public int getItemCount() {
        return customer_list.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView transaction_id;
        TextView date,amount;
        RelativeLayout rl_order_request_lv;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            transaction_id = itemView.findViewById(R.id.tv_order_number_order_request_lv_adapter);
            date = itemView.findViewById(R.id.tv_date_order_request_lv_adapter);
            amount = itemView.findViewById(R.id.tv_amount_order_request_lv_adapter);
            rl_order_request_lv = itemView.findViewById(R.id.rl_order_request_lv_adapter);

        }
    }

    public void updateList(ArrayList<CollectionHeaderDataModel> list) {
        customer_list = list;
        notifyDataSetChanged();

    }
}