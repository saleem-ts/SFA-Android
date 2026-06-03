package com.product.sfa.customer.customeroperation.KPI.lastvisit.salesheaderlv.salesdetails;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class SalesInvoiceLVDetailAdapter extends RecyclerView.Adapter<SalesInvoiceLVDetailAdapter.ViewHolderItem>{

    private Context cContext;
    private ArrayList<SalesDetailDataModel> summaryList;

    public SalesInvoiceLVDetailAdapter(Context cContext, ArrayList<SalesDetailDataModel> summaryList) {
        this.cContext = cContext;
        this.summaryList = summaryList;


    }

    public SalesInvoiceLVDetailAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.invoice_details_adapter, parent, false);
        return new SalesInvoiceLVDetailAdapter.ViewHolderItem(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(SalesInvoiceLVDetailAdapter.@NonNull ViewHolderItem holder, int position) {
        try {
            final SalesDetailDataModel model = summaryList.get(position);


            holder.tvitemName.setText(model.getItm_name());
            holder.tvItemCode.setText(model.getItm_code());
            holder.tvUpcNo.setText(model.getUpc());
            holder.tvInvoiceType.setText(model.getTransactionType());
            holder.tvCasePrice.setText(model.getCasePrice());
            holder.tvpiecePrice.setText(model.getPiecePrice());
            holder.tvCaseQty.setText(model.getCaseQty());
            holder.tvPieceQty.setText(model.getPieceQty());
            holder.tvHUOM.setText(model.getH_uom_name());
            holder.tvLUOM.setText(model.getL_uom_name());
            Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                    (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
            summaryList.get(position).setLineTotal(String.valueOf(total));
            holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
//        Double vat = (Double.parseDouble(model.getVatPercent()) / 100) * total;
//        holder.tvVat.setText(String.format("%.2f", vat));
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
        return summaryList.size();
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

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvitemName,tvUpcNo,tvLineTotal,tvVat,tvItemCode;
        TextView tvInvoiceType,tvCasePrice,tvpiecePrice;
        TextView tvCaseQty,tvPieceQty,tvHUOM,tvLUOM;
        RelativeLayout rlInvoiceSummary;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvitemName = itemView.findViewById(R.id.tv_item_name_invoice_details_adapter);
            tvUpcNo = itemView.findViewById(R.id.tv_upc_count_invoice_details_adapter);
            tvLineTotal = itemView.findViewById(R.id.tv_line_total_invoice_details_adapter);
            tvVat = itemView.findViewById(R.id.tv_vat_val_invoice_details_adapter);
            tvInvoiceType = itemView.findViewById(R.id.tv_invoice_type_invoice_details_adapter);
            tvCasePrice = itemView.findViewById(R.id.tv_cs_price_invoice_details_adapter);
            tvpiecePrice = itemView.findViewById(R.id.tv_pc_price_invoice_details_adapter);
            tvCaseQty = itemView.findViewById(R.id.tv_case_qty_invoice_details_adapter);
            tvPieceQty = itemView.findViewById(R.id.tv_piece_qty_invoice_details_adapter);
            rlInvoiceSummary = itemView.findViewById(R.id.rl_invoice_details_adapter);
            tvHUOM = itemView.findViewById(R.id.tv_cs_invoice_details_adapter);
            tvLUOM = itemView.findViewById(R.id.tv_pc_invoice_details_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_Item_code_Load_request_adapter);
        }
    }
    public void updateList(ArrayList<SalesDetailDataModel> list) {
        summaryList = list;
        notifyDataSetChanged();
    }
}
