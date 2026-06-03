package com.product.sfa.customer.customeroperation.KPI.lastthirtydays.iworderlastthirty;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class OrderIWDetailNewAdapter extends RecyclerView.Adapter<OrderIWDetailNewAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<ARCollectionHeaderDataModel> customer_list;
    String page;
    public OrderIWDetailNewAdapter(Context cContext, ArrayList<ARCollectionHeaderDataModel> customer_list, String page) {
        this.cContext = cContext;
        this.customer_list = customer_list;
        this.page = page;
    }

    @Override
    public ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.order_iw_detail_n_adapter, parent, false);
        return new ViewHolderCustomer(view);
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }
    @Override
    public void onBindViewHolder(ViewHolderCustomer holder, int position) {
        try {
            ARCollectionHeaderDataModel model = customer_list.get(position);

            holder.tv_item_code.setText(model.getOrderNo());
            holder.tv_item_name.setText(model.getCustomerCode() + " - " + model.getCustomerName() + " - " + model.getArea_Name());
            holder.tv_invoice_amount.setText(model.getGrandTotal() + " AED ");
            holder.tv_item_qty.setText(model.getTotalQty() + " Pcs ");
            holder.tv_uom.setText(model.getHUOM() + " : " + model.getHqty() + " | " + model.getLUOM() + " : " + model.getLqty());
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
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
    }

    @Override
    public int getItemCount() {
        return customer_list.size();
    }
    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tv_invoice_count,tv_item_name,tv_item_code;
        TextView tv_item_qty,tv_invoice_amount,tv_uom;
        RelativeLayout rl_iw_lv_adapter;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tv_item_code = itemView.findViewById(R.id.tv_item_code);
            tv_item_name = itemView.findViewById(R.id.tv_item_name);
            tv_invoice_count = itemView.findViewById(R.id.tv_invoice_count);
            tv_invoice_amount = itemView.findViewById(R.id.tv_invoice_amount);
            tv_item_qty = itemView.findViewById(R.id.tv_item_qty);
            tv_uom = itemView.findViewById(R.id.tv_uom);
            rl_iw_lv_adapter = itemView.findViewById(R.id.rl_iw_lv_adapter);
        }

    }

    public void updateList(ArrayList<ARCollectionHeaderDataModel> list) {
        customer_list = list;
        notifyDataSetChanged();

    }
}
