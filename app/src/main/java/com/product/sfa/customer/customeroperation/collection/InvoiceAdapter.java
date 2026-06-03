package com.product.sfa.customer.customeroperation.collection;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.fontsettings.FontSharedPref;

import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class InvoiceAdapter extends RecyclerView.Adapter<InvoiceAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<InvoiceSummaryArrayList> summaryList;

    public InvoiceAdapter(Context cContext, ArrayList<InvoiceSummaryArrayList> summaryList) {
        this.cContext = cContext;
        this.summaryList = summaryList;
        RouteItemsSelUOMTableAdapter.init(cContext);
        ItemsUOMTableAdapter.init(cContext);

    }

    public InvoiceAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.invoice_summary_adapter, parent, false);
        return new InvoiceAdapter.ViewHolderItem(view,cContext);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(InvoiceAdapter.@NonNull ViewHolderItem holder, int position) {

        final InvoiceSummaryArrayList model = summaryList.get(position);
        try {

            holder.tvitemName.setText(model.getItemName());
            holder.tvitemCode.setText(model.getItemCode());
            holder.tvUpcNo.setText(model.getTotpcsqty());
            Double tot = Double.parseDouble(model.getLineTotal());
            holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", tot));
            holder.tvInvoiceType.setText(model.getInvoiceType());
            // holder.tvCasePrice.setText(model.getCasePrice());
            holder.tvCasePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getCasePrice())));

            // holder.tvpiecePrice.setText(model.getPiecePrice());
            holder.tvpiecePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPiecePrice())));

            holder.tvCaseQty.setText(model.getCaseQty());
            holder.tvPieceQty.setText(model.getPieceQty());
            holder.tvH_uom_name.setText(ItemsUOMTableAdapter.getSingleUomName(model.getH_uom_name()));
            holder.tvL_uom_name.setText(ItemsUOMTableAdapter.getSingleUomName(model.getL_uom_name()));

            if (model.getH_uom_name().equals("0")) {
                holder.tvH_uom_name.setText("-");
            }

            if (model.getL_uom_name().equals("0")) {
                holder.tvL_uom_name.setText("-");
            }
            holder.tvLowerUomName.setText(RouteItemsSelUOMTableAdapter.getMinUom(model.getItmId()));
            Double vat = Double.parseDouble(model.getVat());
            holder.tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat));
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
        return summaryList.size();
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

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvitemCode,tvitemName,tvUpcNo,tvLineTotal,tvVat;
        TextView tvInvoiceType,tvCasePrice,tvpiecePrice;
        TextView tvCaseQty,tvPieceQty,tvH_uom_name,tvL_uom_name,tvLowerUomName;
        RelativeLayout rlInvoiceSummary;


        public ViewHolderItem(@NonNull View itemView, Context context) {
            super(itemView);

            tvitemName = itemView.findViewById(R.id.tv_item_name_invoice_summary_adapter);
            tvitemCode = itemView.findViewById(R.id.tv_item_code_invoice_summary_adapter);

            tvUpcNo = itemView.findViewById(R.id.tv_upc_count_invoice_summary_adapter);
            tvLineTotal = itemView.findViewById(R.id.tv_line_total_invoice_summary_adapter);
            tvVat = itemView.findViewById(R.id.tv_vat_val_invoice_summary_adapter);
            tvInvoiceType = itemView.findViewById(R.id.tv_invoice_type_invoice_summary_adapter);
            tvCasePrice = itemView.findViewById(R.id.tv_cs_price_invoice_summary_adapter);
            tvpiecePrice = itemView.findViewById(R.id.tv_pc_price_invoice_summary_adapter);
            tvCaseQty = itemView.findViewById(R.id.tv_case_qty_invoice_summary_adapter);
            tvPieceQty = itemView.findViewById(R.id.tv_piece_qty_invoice_summary_adapter);
            rlInvoiceSummary = itemView.findViewById(R.id.rl_invoice_summary_adapter);
            tvH_uom_name = itemView.findViewById(R.id.tv_cs_invoice_summary_adapter);
            tvL_uom_name = itemView.findViewById(R.id.tv_pc_invoice_summary_adapter);
            tvLowerUomName = itemView.findViewById(R.id.tv_upc_invoice_summary_adapter);


            //font
            tvitemCode.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvitemName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            tvCasePrice.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvpiecePrice.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvCaseQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvPieceQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLowerUomName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
            tvUpcNo.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
            tvLineTotal.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));

        }
    }
    public void updateList(ArrayList<InvoiceSummaryArrayList> list) {
        summaryList = list;
        notifyDataSetChanged();
    }
}