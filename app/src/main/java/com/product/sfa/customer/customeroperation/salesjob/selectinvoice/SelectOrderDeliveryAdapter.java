package com.product.sfa.customer.customeroperation.salesjob.selectinvoice;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryDetailTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Set;

public class SelectOrderDeliveryAdapter extends RecyclerView.Adapter<SelectOrderDeliveryAdapter.ViewHolderItem> implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<RecentSalesHomeModel> invoiceList;
    CustomerDataModel cusData;
    OrderDeliveryListener listener;
    String deliveryNoteInvoice="",paymentType="";

    private FragmentManager fragmentManager;

    public SelectOrderDeliveryAdapter(Context cContext, ArrayList<RecentSalesHomeModel> invoiceList,FragmentManager fragmentManager) {
        this.cContext = cContext;
        this.invoiceList = invoiceList;
        this.fragmentManager = fragmentManager;
        this.listener = (OrderDeliveryListener) cContext;
        CustomerTableAdapter.init(cContext);
        RecentOrderDeliveryDetailTableAdapter.init(cContext);

    }


    @Override
    public SelectOrderDeliveryAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_order_delivery_home, parent, false);
        return new SelectOrderDeliveryAdapter.ViewHolderItem(view);


    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(SelectOrderDeliveryAdapter.@NonNull ViewHolderItem holder, int position) {
        try {

            RecentSalesHomeModel model = invoiceList.get(position);
            deliveryNoteInvoice=CustomerTableAdapter.getDeliveryNoteInvoiceType(model.getSalCusId());
            paymentType= model.getOrd_paymode();

            cusData = CustomerTableAdapter.getSingleCustomerType(model.getSalCusId());
            holder.tvOrdNumber.setText(model.getSalTxnId());
            holder.tvDate.setText(R.string.created_date + model.getSalesDate());
            holder.tvTime.setText(R.string.created_time + model.getSalesTime());
            holder.tvDate.setVisibility(View.GONE);
            holder.tvTime.setVisibility(View.GONE);
            holder.tvExpDate.setText(R.string.exp_del_date + model.getExpDelSate()+" | "+model.getOrd_paymode());
            String lpoNumber = model.getLpo_number();
            if (lpoNumber != null && !lpoNumber.isEmpty()) {
                holder.tvLpo.setText("LPO-" + lpoNumber);
                holder.tvLpo.setVisibility(View.VISIBLE);
            } else {
                holder.tvLpo.setVisibility(View.GONE);
            }
            //  model.getSalID()
            if (RecentOrderDeliveryDetailTableAdapter.IsBatchExists(model.getSalID()) > 0 && cusData.getRcs_option_for_full_delivery().equals("Y")) {
                holder.rlFullyDeliver.setVisibility(View.GONE);
            } else if (RecentOrderDeliveryDetailTableAdapter.IsBatchExists(model.getSalID()) == 0 && cusData.getRcs_option_for_full_delivery().equals("Y")) {
                if (deliveryNoteInvoice.equals("DNS") && (paymentType != null && Set.of("CS", "HC", "POS", "CH").contains(paymentType))) {
                    holder.rlFullyDeliver.setVisibility(View.GONE);
                }
                else {

                    if(RecentOrderDeliveryDetailTableAdapter.isStockAvailable(model.getSalID()))
                    {
                        holder.rlFullyDeliver.setVisibility(View.VISIBLE);

                    }
                    else
                    {
                        holder.rlFullyDeliver.setVisibility(View.GONE);
                    }

                }

            } else if (cusData.getRcs_option_for_full_delivery().equals("N")) {
                holder.rlFullyDeliver.setVisibility(View.GONE);
            }
            holder.rlHeader.setOnClickListener(v -> {

                listener.intentPage(position);
            });

            holder.rlFullyDeliver.setOnClickListener(v -> {
//            listener.Createinvoice(position,model.getSalTxnId());
                FreeDeliverApprovalFragment newDialogFragment = new FreeDeliverApprovalFragment();
                Bundle bundle1 = new Bundle();
                bundle1.putString("OrderID", model.getSalTxnId());
                bundle1.putString("Lponum", model.getLpo_number());
                bundle1.putInt("pos", position);
                newDialogFragment.setArguments(bundle1);
                // Use the FragmentManager passed from the activity/fragment
                FragmentTransaction transaction = fragmentManager.beginTransaction();
                newDialogFragment.show(transaction, "New_Dialog_Fragment");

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
        return invoiceList.size();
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvOrdNumber,tvDate,tvTime,tvLpo,tvExpDate;
        RelativeLayout rlRecent,rlFullyDeliver,rlHeader;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvOrdNumber = itemView.findViewById(R.id.tv_ord_number_recent_home);
            rlRecent = itemView.findViewById(R.id.rl_recent_home);
            tvDate = itemView.findViewById(R.id.tv_date_recent_order);
            tvTime = itemView.findViewById(R.id.tv_time_recent_order);
            tvExpDate = itemView.findViewById(R.id.tv_time_recent_order1);
            rlFullyDeliver = itemView.findViewById(R.id.rl_fully_deliver);
            rlHeader = itemView.findViewById(R.id.rl_header);
            tvLpo = itemView.findViewById(R.id.tv_ord_lpo);

        }
    }
}