package com.product.sfa.customer.customeroperation.KPI.lastvisit.itemwiseOrder;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.iwlastthirty.IWLsstThirtyDetailActivity;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.iworderlastthirty.OrderIWLsstThirtyDetailActivity;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.iworderlastthirty.OrderIWLsstThirtyDetailNewActivity;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.itemwisesales.IWLastVisitDetailActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class OrderIWLastVistHeaderAdapter extends RecyclerView.Adapter<OrderIWLastVistHeaderAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<ARCollectionHeaderDataModel> customer_list;
    String page;

    public OrderIWLastVistHeaderAdapter(Context cContext, ArrayList<ARCollectionHeaderDataModel> customer_list, String page) {
        this.cContext = cContext;
        this.customer_list = customer_list;
        this.page = page;
    }

    @Override
    public OrderIWLastVistHeaderAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.order_iw_last_visit_header_adapter, parent, false);
        return new OrderIWLastVistHeaderAdapter.ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(OrderIWLastVistHeaderAdapter.ViewHolderCustomer holder, int position) {
        ARCollectionHeaderDataModel model = customer_list.get(position);
        try {
            holder.tv_item_code.setText(model.getItemCode());
            holder.tv_item_name.setText(model.getItemName());
            holder.tv_invoice_count.setText(model.getTotalInvoice() + " Orders ");
            holder.tv_invoice_amount.setText(model.getGrandTotal() + " AED ");
            holder.tv_item_qty.setText(model.getTotalQty() + " Pcs ");


            if (page.equals("IWLastVisit")) {
                holder.rl_iw_lv_adapter.setOnClickListener(view -> {
                    Intent intent = new Intent(cContext, OrderIWLastVisitDetailActivity.class);
                    intent.putExtra("item_id", model.getItemID());
                    intent.putExtra("date", model.getDate());
                    intent.putExtra("time", model.getTime());
                    intent.putExtra("item_code", model.getItemCode());
                    intent.putExtra("item_name", model.getItemName());
                    intent.putExtra("invoice_amount", model.getGrandTotal());
                    intent.putExtra("inv_count", model.getTotalInvoice());
                    intent.putExtra("inv_qty", model.getTotalQty());
                    intent.putExtra("page", page);
                    intent.putExtra("customer_id", model.getCusID());
                    cContext.startActivity(intent);
                });
            } else {
                holder.rl_iw_lv_adapter.setOnClickListener(view -> {
                    Intent intent = new Intent(cContext, OrderIWLsstThirtyDetailNewActivity.class);
                    intent.putExtra("item_id", model.getItemID());
                    intent.putExtra("date", model.getDate());
                    intent.putExtra("time", model.getTime());
                    intent.putExtra("item_code", model.getItemCode());
                    intent.putExtra("item_name", model.getItemName());
                    intent.putExtra("invoice_amount", model.getGrandTotal());
                    intent.putExtra("inv_count", model.getTotalInvoice());
                    intent.putExtra("inv_qty", model.getTotalQty());
                    intent.putExtra("page", page);
                    intent.putExtra("customer_id", model.getCusID());
                    intent.putExtra("ord_ID", model.getOrderId());
                    intent.putExtra("ord_Number", model.getOrderNo());
                    cContext.startActivity(intent);
                });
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

        TextView tv_invoice_count,tv_item_name,tv_item_code;
        TextView tv_item_qty,tv_invoice_amount;
        RelativeLayout rl_iw_lv_adapter;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tv_item_code = itemView.findViewById(R.id.tv_item_code);
            tv_item_name = itemView.findViewById(R.id.tv_item_name);
            tv_invoice_count = itemView.findViewById(R.id.tv_invoice_count);
            tv_invoice_amount = itemView.findViewById(R.id.tv_invoice_amount);
            tv_item_qty = itemView.findViewById(R.id.tv_item_qty);
            rl_iw_lv_adapter = itemView.findViewById(R.id.rl_iw_lv_adapter);
        }

    }

    public void updateList(ArrayList<ARCollectionHeaderDataModel> list) {
        customer_list = list;
        notifyDataSetChanged();

    }
}
