package com.product.sfa.KPIs.previousinvoiceprint;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;


import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.InvoicesKPI.KpiInvoiceDetailsActivity;
import com.product.sfa.R;
import com.product.sfa.actionhistory.salesjob.AHSalesJobListener;
import com.product.sfa.actionhistory.salesjob.InvoiceListAdapter;
import com.product.sfa.actionhistory.salesjob.salesjobdetail.InvoiceDetailsActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PreviousInvoiceHeaderAdapter extends RecyclerView.Adapter<PreviousInvoiceHeaderAdapter.ViewHolderItem> implements
        CustomAlertDialog.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<SalesHeaderDataModel> invoiceList;
    KPIPreviousInvoiceListener listener;
    LanguageManager languageManager;



    public PreviousInvoiceHeaderAdapter(Context cContext, ArrayList<SalesHeaderDataModel> invoiceList) {
        this.cContext = cContext;
        this.invoiceList = invoiceList;
        languageManager = new LanguageManager(cContext);
        listener = (KPIPreviousInvoiceListener) cContext;

    }


    @Override
    public PreviousInvoiceHeaderAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        LoadOutHeaderTableAdapter.init(cContext);
        LoadOutBadHeaderTableAdapter.init(cContext);
        LoadHeaderTableAdapter.init(cContext);
        StockTableAdapter.init(cContext);
        BadStockTableAdapter.init(cContext);
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.previous_invoice_list_adapter, parent, false);
        return new PreviousInvoiceHeaderAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder( PreviousInvoiceHeaderAdapter.ViewHolderItem holder, int position) {

        try{

            SalesHeaderDataModel model = invoiceList.get(position);

            holder.tvTransactionNo.setText(model.getSaleNumber());
            holder.tvDate.setText(model.getTransactiobDate());
            holder.tvTime.setText(model.getTransactionTime());
            holder.tvCusCode.setText(model.getCusCode());
            if (languageManager.getLang().equals("en")){
                holder.tvCusName.setText(model.getCusName());}
            else{
                holder.tvCusName.setText(model.getCusNameArabic());
            }
            holder.tvVoidFlag.setText(cContext.getResources().getString(R.string.Active));
            holder.tvVoidFlag.setTextColor(Color.parseColor("#33C81B"));
            holder.liEditImg.setVisibility(View.VISIBLE);

            holder.liEditImg.setOnClickListener(v -> {

                listener.viewPrintInvoice(position,String.valueOf(model.getTransactionID()));

               });

            holder.rlInvoiceList.setOnClickListener(view -> {
                Intent intent = new Intent(cContext, PreviousInvoiceDetailActivity.class);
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
                intent.putExtra("cusName",model.getCusName());

                cContext.startActivity(intent);
            });
        }
        catch (Exception ex) {
            showAlertDialog("Alert", String.valueOf(ex), "OK", "", "");
        }
    }


    @Override
    public int getItemCount() {
        return invoiceList.size();
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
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
        TextView tvTransactionNo, tvDate, tvTime,tvCusName,tvCusCode,tvVoidFlag;
        RelativeLayout rlInvoiceList;
        RelativeLayout liEditImg;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvTransactionNo = itemView.findViewById(R.id.tv_invoice_number_invoice_list_adapter);
            tvCusName = itemView.findViewById(R.id.tv_customer_name_invoice_list_adapter);
            tvCusCode = itemView.findViewById(R.id.tv_cus_code_invoice_list_adapter);
            tvVoidFlag = itemView.findViewById(R.id.tv_void_invoice_list_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_invoice_list_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_invoice_list_adapter);
            rlInvoiceList = itemView.findViewById(R.id.rl_layout1);
            liEditImg = itemView.findViewById(R.id.li_edit_img_invoice_list_adapter);

        }
    }
    public void updateList(ArrayList<SalesHeaderDataModel> list) {
        invoiceList = list;
        notifyDataSetChanged();

    }
}
