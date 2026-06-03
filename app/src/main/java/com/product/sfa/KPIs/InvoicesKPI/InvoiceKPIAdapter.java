package com.product.sfa.KPIs.InvoicesKPI;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.DocumentUpload.StampedDocumentImgCaptureActivity;
import com.product.sfa.customer.customeroperation.salesjob.SalesJobHomeListener;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class InvoiceKPIAdapter extends RecyclerView.Adapter<InvoiceKPIAdapter.MyViewHolder>  {

    private ArrayList<SalesHeaderDataModel> salesHeaderDataModels;
    private Context context;
    LanguageManager languageManager;
    SalesJobHomeListener listener;
    Animation fadeInAnimation;

    public InvoiceKPIAdapter(Context context, java.util.ArrayList<SalesHeaderDataModel> salesHeaderDataModels) {
        this.salesHeaderDataModels = salesHeaderDataModels;
        this.context = context;
        languageManager = new LanguageManager(context);
        listener = (SalesJobHomeListener) context;
        fadeInAnimation= AnimationUtils.loadAnimation(context,R.anim.dim_and_restore);

    }
    @Override
    public InvoiceKPIAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_invoice_kpi, parent, false);
        return new InvoiceKPIAdapter.MyViewHolder(view);
    }
    @Override
    public void onBindViewHolder(InvoiceKPIAdapter.@NonNull MyViewHolder holder, int position) {
        final SalesHeaderDataModel model = salesHeaderDataModels.get(position);
        holder.tvTransactionNo.setText(model.getSaleNumber());
        holder.tvDate.setText(model.getTransactiobDate());
        holder.tvTime.setText(model.getTransactionTime());
        holder.tvCusCode.setText(model.getCusCode());
        if (languageManager.getLang().equals("en")){
            holder.tvCusName.setText(model.getCusName());
        }
        else{
            holder.tvCusName.setText(model.getCusNameArabic());
        }
        if (model.getVoidFlag().equals("Active")){
            holder.tvVoid.setText(R.string.Active);
            holder.tvVoid.setTextColor(Color.parseColor("#33C81B"));

        }
        else{
            holder.tvVoid.setText(R.string.Void);
            holder.tvVoid.setTextColor(Color.parseColor("#F7350A"));
        }
        if("INV".equals(model.getDelNoteInvoiceType())){
            holder.tvInvoiceTag.setVisibility(View.VISIBLE);
            holder.tvDelnoteTag.setVisibility(View.GONE);
        }else if("DNS".equals(model.getDelNoteInvoiceType())){
            holder.tvDelnoteTag.setVisibility(View.VISIBLE);
            holder.tvInvoiceTag.setVisibility(View.GONE);
        }

        holder.cvInvoiceList.setOnClickListener(view -> {
            holder.cvInvoiceList.startAnimation(fadeInAnimation);
            Intent intent = new Intent(context, KpiInvoiceDetailsActivity.class);
            intent.putExtra("customer_id",String.valueOf(model.getCusId()));
            intent.putExtra("transaction_id",String.valueOf(model.getTransactionID()));
            intent.putExtra("totalInvAmt",String.valueOf(model.getInv_Amount()));
            intent.putExtra("paymentType",String.valueOf(model.getPayment_type()));
            intent.putExtra("amountPaid",String.valueOf(model.getPaid_Amount()));
            intent.putExtra("voidFlag",String.valueOf(model.getVoidFlag()));
            intent.putExtra("salesNumber",String.valueOf(model.getSaleNumber()));
            intent.putExtra("transactionDate",String.valueOf(model.getTransactiobDate()));
            intent.putExtra("transactionTime",String.valueOf(model.getTransactionTime()));
            intent.putExtra("signature",model.getSignature());
            intent.putExtra("attachment",model.getAttachment());
            intent.putExtra("page","invoiceKpi");
            intent.putExtra("cusCode",model.getCusCode());
            intent.putExtra("delNoteInvType",model.getDelNoteInvoiceType());
            if (languageManager.getLang().equals("en")){
                intent.putExtra("cusName",model.getCusName());
            }else{
                intent.putExtra("cusName",model.getCusNameArabic());
            }

            context.startActivity(intent);
        });




        holder.liDeleteMenu.setOnClickListener(v -> {
            PopupMenu menuObject = new PopupMenu(context, v);
                    menuObject.inflate(R.menu.document_upload);

                    menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                @Override
                public boolean onMenuItemClick(MenuItem item) {
                    switch ((item.getItemId())) {
                        case R.id.delete:
                            listener.deleteInvoice(position, model.getSaleNumber());
                            return true;
                        case R.id.pdf:
                            listener.viewPDFInvoice(position, model.getSaleNumber(),model.getDelNoteInvoiceType());
                            return true;
                        case R.id.document_upload:
                            //Intent intent = new Intent(cContext, VerifyDocumentsActivity.class);
                            //cContext.startActivity(intent);

                            Intent intent = new Intent(context, StampedDocumentImgCaptureActivity.class);
                            intent.putExtra("customer_id", model.getCusId());
                            intent.putExtra("transaction_id", model.getTransactionID());
                            intent.putExtra("dln_id", "");
                            intent.putExtra("fromPage", "customerOperation");
                            intent.putExtra("intentFlag", "DL");
                            context.startActivity(intent);
                            break;
                    }
                    return true;
                }
            });
            menuObject.show();

        });
    }

    @Override
    public int getItemCount() {
        return salesHeaderDataModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvCusCode, tvCusName, tvTime, tvDate, tvTransactionNo, tvVoid, tvDelnoteTag, tvInvoiceTag;
        CardView cvInvoiceList;
        LinearLayout liDeleteMenu;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCusCode = itemView.findViewById(R.id.tv_cus_code_Order_kpi);
            tvCusName= itemView.findViewById(R.id.tv_cus_name_Order_kpi);
            tvDate= itemView.findViewById(R.id.tv_date_Order_kpi);
            tvTime= itemView.findViewById(R.id.tv_time_Order_kpi);
            tvTransactionNo= itemView.findViewById(R.id.tv_transaction_number);
            tvVoid= itemView.findViewById(R.id.tv_void_Order_kpi);
            cvInvoiceList= itemView.findViewById(R.id.cv_collection);
            liDeleteMenu = itemView.findViewById(R.id.li_edit_img_sales_adapter);
            liDeleteMenu.setVisibility(View.GONE);
            tvDelnoteTag= itemView.findViewById(R.id.tv_delnote);
            tvInvoiceTag = itemView.findViewById(R.id.tv_invoice_tag);
        }
    }
    public void updateList(ArrayList<SalesHeaderDataModel> list) {
        salesHeaderDataModels = list;
        notifyDataSetChanged();

    }
}