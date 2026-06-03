package com.product.sfa.customer.customeroperation.KPI.lastthirtydays.iwlastthirty;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.itemwisesales.IWLastVisitDetailActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class IWDetailnewAdapter extends RecyclerView.Adapter<IWDetailnewAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<ARCollectionHeaderDataModel> customer_list;
    String page,itemid,cusid;
    public IWDetailnewAdapter(Context cContext, ArrayList<ARCollectionHeaderDataModel> customer_list, String page,String Itemid,String cusid) {
        this.cContext = cContext;
        this.customer_list = customer_list;
        this.page = page;
        this.itemid = Itemid;
        this.cusid = cusid;
    }

    @Override
    public IWDetailnewAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.iw_detail_newadapter, parent, false);
        return new IWDetailnewAdapter.ViewHolderCustomer(view);
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }
    @Override
    public void onBindViewHolder(IWDetailnewAdapter.ViewHolderCustomer holder, int position) {
        try {
            ARCollectionHeaderDataModel model = customer_list.get(position);

            holder.tv_item_code.setText(model.getInvoiceType());
            holder.tv_item_name.setText(model.getCustomerCode() + " - " + model.getCustomerName());
            holder.tv_invoice_amount.setText(model.getGrandTotal() + " AED ");
            holder.tv_item_qty.setText(model.getTotalQty() + " Pcs ");
            holder.tv_uom.setText(model.getHUOM() + " : " + model.getHqty() + " | " + model.getLUOM() + " : " + model.getLqty());

            if (page.equals("IWLastVisit")) {
                holder.rl_iw_lv_adapter.setOnClickListener(view -> {
                    Intent intent = new Intent(cContext, IWLastVisitDetailActivity.class);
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
                    intent.putExtra("inv_ID", model.getInvID());
                    cContext.startActivity(intent);
                });
            } else {
//            holder.rl_iw_lv_adapter.setOnClickListener(view -> {
//                Intent intent = new Intent(cContext, IWLsstThirtyDetailActivity.class);
//                intent.putExtra("item_id", itemid);
//                intent.putExtra("date", model.getDate());
//                intent.putExtra("time", model.getTime());
//                intent.putExtra("item_code", model.getItemCode());
//                intent.putExtra("item_name", model.getItemName());
//                intent.putExtra("invoice_amount", model.getGrandTotal());
//                intent.putExtra("inv_count", model.getTotalInvoice());
//                intent.putExtra("inv_qty", model.getTotalQty());
//                intent.putExtra("page", page);
//                intent.putExtra("customer_id",cusid);
//                intent.putExtra("inv_ID", model.getInvID());
//                cContext.startActivity(intent);
//            });
            }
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
        return customer_list.size();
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
