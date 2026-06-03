package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class InvoiceSummaryAdapter extends RecyclerView.Adapter<InvoiceSummaryAdapter.ViewHolderItem> implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<InvoiceSummaryArrayList> summaryList;
    LanguageManager languageManager;

    public InvoiceSummaryAdapter(Context cContext, ArrayList<InvoiceSummaryArrayList> summaryList) {
        this.cContext = cContext;
        this.summaryList = summaryList;
        RouteItemsSelUOMTableAdapter.init(cContext);
        ItemsUOMTableAdapter.init(cContext);
        languageManager = new LanguageManager(cContext);

    }

    public InvoiceSummaryAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.invoice_summary_adapter_new, parent, false);
        return new InvoiceSummaryAdapter.ViewHolderItem(view,cContext);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(InvoiceSummaryAdapter.@NonNull ViewHolderItem holder, int position) {

        final InvoiceSummaryArrayList model = summaryList.get(position);
        try {


            holder.tvitemName.setText(model.getItemName());
            holder.tvitemCode.setText(model.getItemCode());
            holder.tvUpcNo.setText(model.getTotpcsqty());
            Double tot = Double.parseDouble(model.getLineTotal());
            holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", tot));
            holder.tvInvoiceType.setText(model.getInvoiceType());
            holder.tvCasePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getCasePrice())));

            holder.tvpiecePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPiecePrice())));

            if (model.getWeighing_item().equals("Y")) {
//            holder.tvCaseQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getCaseQty())));
//            holder.tvPieceQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getPieceQty())));
                holder.tvCaseQty.setText(displayOnlyNumber(model.getCaseQty()));
                holder.tvPieceQty.setText(displayOnlyNumber(model.getPieceQty()));
            } else {
                holder.tvCaseQty.setText(model.getCaseQty());
                holder.tvPieceQty.setText(model.getPieceQty());
            }


            holder.tvH_uom_name.setText(ItemsUOMTableAdapter.getSingleUomName(model.getH_uom_name()));
            holder.tvL_uom_name.setText(ItemsUOMTableAdapter.getSingleUomName(model.getL_uom_name()));

            if (model.getH_uom_name().equals("0")) {
                holder.tvH_uom_name.setText("-");
            }

            if (model.getL_uom_name().equals("0")) {
                holder.tvL_uom_name.setText("-");
                holder.tvPieceQty.setText("-");
                holder.tvpiecePrice.setText("-");
            }

            if (model.getSpec().equals("Y")) {
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
                holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
                holder.tvBatch.setText(R.string.batch);
            } else if (model.getSpec().equals("S")) {
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
                holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
                holder.tvBatch.setText(R.string.serial);
            } else {
                holder.tvBatch.setVisibility(View.GONE);
            }
            if (languageManager.getLang().equals("en"))
                holder.tvLowerUomName.setText(RouteItemsSelUOMTableAdapter.getMinUom(model.getItmId()));
            else
                holder.tvLowerUomName.setText(RouteItemsSelUOMTableAdapter.getMinUomAR(model.getItmId()));

            Double vat = Double.parseDouble(model.getVat());
            holder.tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getVatperc())) + "%");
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
        new CustomAlertDialogOld.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvitemCode,tvitemName,tvUpcNo,tvLineTotal,tvVat;
        TextView tvInvoiceType,tvCasePrice,tvpiecePrice;
        TextView tvCaseQty,tvPieceQty,tvH_uom_name,tvL_uom_name,tvLowerUomName,tvBatch;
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
            tvH_uom_name = itemView.findViewById(R.id.tv_cs_invoice_summary_adapter);
            tvL_uom_name = itemView.findViewById(R.id.tv_pc_invoice_summary_adapter);
            tvLowerUomName = itemView.findViewById(R.id.tv_upc_invoice_summary_adapter);
            tvBatch = itemView.findViewById(R.id.tv_batch_loadin_details_adapter);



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
    private String displayOnlyNumber(String value) {
        if (value == null) return "";
        return value.replaceAll("[^0-9.,]", "").trim();
    }

}