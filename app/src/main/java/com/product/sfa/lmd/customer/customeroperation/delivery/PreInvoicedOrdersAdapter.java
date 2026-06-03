package com.product.sfa.lmd.customer.customeroperation.delivery;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.ApprovalStatusTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.DeliveryDetailActivity;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.PriceChangeDeliveryTempTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.SalesTransactionDeliveryDetailTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.SalesTransactionDeliveryHeaderTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PreInvoicedOrdersAdapter extends  RecyclerView.Adapter<PreInvoicedOrdersAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<DeliveryHeaderArrayList> itemList;
    String customerId;
    String transaction_id;

    public PreInvoicedOrdersAdapter(Context cContext, ArrayList<DeliveryHeaderArrayList> itemList,String customerId,String transaction_id) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.customerId = customerId;
        this.transaction_id = transaction_id;
        SalesTransactionDeliveryHeaderTableAdapter.init(cContext);
        SalesTransactionDeliveryDetailTableAdapter.init(cContext);
        AssignmentQtyTableAdapter.init(cContext);
        LineItemDiscTableAdapter.init(cContext);
        QualificationQtyTableAdapter.init(cContext);
        PriceChangeDeliveryTempTableAdapter.init(cContext);
        ApprovalStatusTableAdapter.init(cContext);


    }

    @Override
    public PreInvoicedOrdersAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_preinvoiced_orders, parent, false);
        return new PreInvoicedOrdersAdapter.ViewHolderCustomer(view);
    }
    @Override
    public void onBindViewHolder(@NonNull PreInvoicedOrdersAdapter.ViewHolderCustomer holder, int position) {
        try{

        final DeliveryHeaderArrayList model = itemList.get(position);
        holder.tvOrderNo.setText(model.getOrderNo());
        holder.tvInvoiceNo.setText(model.getInvNo());
        holder.tvDate.setText(model.getDate());
        if (model.getNd_status().equals("Y")) {
            holder.tvStatus.setText("ND");
        } else {
            if (model.getDelivery_status().equals("ND")) {
                holder.tvStatus.setText("ND");
            } else
            {
                holder.tvStatus.setText("");
            }
        }

        holder.rlParent.setOnClickListener(view -> {
            deleteSalesTable(model.getDspId());
            LoginSharedPref.setDeliveryTab("0");
            Intent intent = new Intent(cContext, DeliveryDetailActivity.class);
            intent.putExtra("customer_id", customerId);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("isPage", "dispatch");
            //intent.putExtra("oty_id", model.getOty_id());
            intent.putExtra("dsp_id", model.getDspId());
            intent.putExtra("deliveryNumber", model.getOrderNo());
            intent.putExtra("deliveryNumberLoadIn", "");
            intent.putExtra("dlnId", model.getDispatch_id());
            intent.putExtra("comments", "");
            intent.putExtra("deliveryType", "");
            intent.putExtra("deliveryTypeName", "");
            intent.putExtra("payment_type", model.getPaymentType());
            intent.putExtra("dsp_ord_id", model.getDspOrdId());
            //    intent.putExtra("departmentId", model.getDepartmentId());
            //   intent.putExtra("lpoNumber", model.getLpoNumber());
            //  intent.putExtra("isPickUpOrder", model.getIsPickUpOrder());
            intent.putExtra("type","");
            intent.putExtra("invoice_status",model.getInvoiceStatus());
            intent.putExtra("sal_id",model.getSalId());
            intent.putExtra("invoice_no",model.getInvNo());
            //intent.putExtra("qtychangedvalue", model.getQtychanged());
            cContext.startActivity(intent);
        });
        } catch (Exception ex) {
            ex.printStackTrace();
           }


    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvOrderNo,tvInvoiceNo,tvDate,tvStatus;
        RelativeLayout rlParent;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            try{
            tvOrderNo = itemView.findViewById(R.id.tv_order_number);
            tvInvoiceNo = itemView.findViewById(R.id.tv_inv_number);
            tvDate = itemView.findViewById(R.id.tv_date);
            rlParent = itemView.findViewById(R.id.rl_pre_invoiced_order);
            tvStatus = itemView.findViewById(R.id.tv_status);
            } catch (Exception ex) {
                ex.printStackTrace();
                 }




        }
    }
    private void deleteSalesTable(String dspId) {
        try{
        SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
        SalesTransactionDeliveryHeaderTableAdapter.deletetrxnhdr();
        SalesTransactionDeliveryDetailTableAdapter.deletetrxndetail();
        AssignmentQtyTableAdapter.deletetempAssignmentData();
        LineItemDiscTableAdapter.deletePromoRangeData();
        QualificationQtyTableAdapter.deletetempAssignmentData();
        PriceChangeDeliveryTempTableAdapter.deletePriceChangeTable(dspId);
        ApprovalStatusTableAdapter.deleteApprovalTableDspIdBased(dspId);
        SalesHeaderEntry();
        } catch (Exception ex) {
            ex.printStackTrace();
             }

    }
    private void SalesHeaderEntry() {
        try{
        long pKey = 0;
        SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
        chmodel.setTransactionID(transaction_id);
        chmodel.setCusId(customerId);
        chmodel.setUsrId(LoginSharedPref.getUsrId());
        pKey = SalesTransactionDeliveryHeaderTableAdapter.insertNewSalesHeader(chmodel);
        } catch (Exception ex) {
            ex.printStackTrace();
             }

//        PartialDeliveryApprovalHeaderTableAdapter.insertNewSalesHeader(chmodel);
    }
    public void updateList(ArrayList<DeliveryHeaderArrayList> list){
        itemList = list;
        notifyDataSetChanged();

    }

}