package com.product.sfa.lmd.customer.customeroperation.delivery;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.Orders.SalesOrderAndQuotationDetailActivity;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.DeliveryMenuListener;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class DeliveredOrdersAdapter extends  RecyclerView.Adapter<DeliveredOrdersAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<DeliveryHeaderArrayList> itemList;
    String customerId;
    String transaction_id;
    DeliveryMenuListener listener;

    public DeliveredOrdersAdapter(Context cContext, ArrayList<DeliveryHeaderArrayList> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
        listener = (DeliveryMenuListener) cContext;

    }

    @Override
    public DeliveredOrdersAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_delivered_orders, parent, false);
        return new DeliveredOrdersAdapter.ViewHolderCustomer(view);
    }
    @Override
    public void onBindViewHolder(@NonNull DeliveredOrdersAdapter.ViewHolderCustomer holder, int position) {
try{

        final DeliveryHeaderArrayList model = itemList.get(position);

        holder.tvOrderNo.setText(model.getOrderNo());
//        holder.tvLabel.setText(model.getSerAssetName());
        holder.tvLabelNo.setText(model.getInvoiceId()+" | "+model.getPaymentType());
        holder.tvOrderType.setText(model.getOrderType());
        holder.tvDate.setText(model.getDate());
        holder.tvStatus.setText(model.getStatus());

        if(model.getDelNoteInvoiceType().equals("INV")){
            holder.tvInvoice.setVisibility(View.VISIBLE);
            holder.tvDelNote.setVisibility(View.INVISIBLE);
        }else if(model.getDelNoteInvoiceType().equals("DNS")){
            holder.tvDelNote.setVisibility(View.VISIBLE);
            holder.tvInvoice.setVisibility(View.INVISIBLE);
        }

        holder.rlParent.setOnClickListener(view -> {
//            Intent intent = new Intent(cContext, DeliveryDetailActivity.class);
////            intent.putExtra("customer_id", customerId);
////            intent.putExtra("customerId", customerId );
////            intent.putExtra("transaction_id", transaction_id );
////            intent.putExtra("id", "" );
////            intent.putExtra("assetUniqueId", model.getAst_unique_id());
////            intent.putExtra("page", "addedRequest" );
//            cContext.startActivity(intent);
        });
        holder.liMenu.setOnClickListener(v -> {
            PopupMenu menuObject = new PopupMenu(cContext, v);
                menuObject.inflate(R.menu.void_menu);
            if ("INS".equalsIgnoreCase(model.getDelNoteInvoiceType())) {
                MenuItem pdfItem = menuObject.getMenu().findItem(R.id.view_as_pdf);
                if (pdfItem != null) {
                    pdfItem.setVisible(false);
                }
            }
                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch (item.getItemId()) {
                            case R.id.delete:
                                if (model != null) {
                                    listener.deleteDelivery(position, model.getDispatch_id());
                                    return true;
                                }
                                break;
                                case R.id.view_as_pdf:
                                if (model != null) {
                                    Intent intent = new Intent(cContext, PdfCreatorActivity.class);
                                    intent.putExtra("pkey", ( model.getDispatch_id()));
                                    intent.putExtra("custid", model.getCusId());
                                    intent.putExtra("pageFlag", "delNoteLmd");
                                    cContext.startActivity(intent);
                                }
                                    break;
//                            case R.id.document_upload:
//                                //Intent intent = new Intent(cContext, VerifyDocumentsActivity.class);
//                                //cContext.startActivity(intent);
//
//                                Intent intent = new Intent(cContext, CaptureImageMerchandisingActivity.class);
//                                intent.putExtra("customer_id", model.getCus_id());
//                                intent.putExtra("transaction_id", model.getTransaction_id());
//                                intent.putExtra("dln_id", model.getDlnID());
//                                intent.putExtra("fromPage", "customerOperation");
//                                intent.putExtra("intentFlag", "DL");
//                                cContext.startActivity(intent);
//                                break;

                        }
                        return true;
                    }
                });
            menuObject.show();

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

        TextView tvOrderNo,tvLabel,tvLabelNo,tvOrderType,tvDate,tvStatus,tvDelNote,tvInvoice;
        RelativeLayout rlParent;
        LinearLayout liMenu;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            try{
            tvOrderNo = itemView.findViewById(R.id.tv_order_number_delivered);
            tvLabel = itemView.findViewById(R.id.tv_disp_no_label);
            tvLabelNo = itemView.findViewById(R.id.tv_disp_number_delivered);
            tvOrderType = itemView.findViewById(R.id.tv_order_type);
            tvDate = itemView.findViewById(R.id.tv_date_delivered);
            tvStatus = itemView.findViewById(R.id.tv_status);
            rlParent = itemView.findViewById(R.id.rl_delivered_order);
            liMenu = itemView.findViewById(R.id.li_edit_img_sales_adapter);
            tvDelNote = itemView.findViewById(R.id.tv_delnote);
            tvInvoice = itemView.findViewById(R.id.tv_invoice);
            } catch (Exception ex) {
                ex.printStackTrace();
                  }
        }
    }
    public void updateList(ArrayList<DeliveryHeaderArrayList> list){
        itemList = list;
        notifyDataSetChanged();

    }

}