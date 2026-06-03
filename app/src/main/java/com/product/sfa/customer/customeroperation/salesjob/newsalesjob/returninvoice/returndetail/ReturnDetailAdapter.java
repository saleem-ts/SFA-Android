package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.returndetail;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.model.PreviousReturnDetailsDataModel;

import net.cachapa.expandablelayout.ExpandableLayout;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ReturnDetailAdapter extends RecyclerView.Adapter<ReturnDetailAdapter.ViewHolderItem>implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<PreviousReturnDetailsDataModel> itemList;
    LanguageManager languageManager;


    public ReturnDetailAdapter(Context cContext, ArrayList<PreviousReturnDetailsDataModel> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
        languageManager = new LanguageManager(cContext);
        ReasonTableAdapter.init(cContext);

    }
    @Override
    public ReturnDetailAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_adapter, parent, false);

        return new ReturnDetailAdapter.ViewHolderItem(view);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(ReturnDetailAdapter.@NonNull ViewHolderItem holder, int position) {
        final PreviousReturnDetailsDataModel model = itemList.get(position);
        try {

            holder.tvItemName.setText(model.getItem_name());
            holder.tvInvoiceNo.setText(model.getDln_number());
            if (languageManager.getLang().equals("en")) {
                holder.tvReason.setText(ReasonTableAdapter.getSingleReasonName(model.getRsn_id()));
            } else if (languageManager.getLang().equals("ar")) {
                holder.tvReason.setText(ReasonTableAdapter.getSingleArabicReasonName(model.getRsn_id()));
            }
            holder.tvCaseQty.setText(model.getRcaseqty());
            holder.tvPieceQty.setText(model.getRpieceqty());
            holder.tvAmount.setText(model.getAmount());
            holder.tvCsPrice.setText(model.getCaseprice());
            holder.tvPcPrice.setText(model.getPieceprice());
            holder.tvVat.setText(model.getVat());

            holder.rlReturnAdapter.setOnClickListener(view -> {
                holder.expandableLayout.toggle();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }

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
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public int getItemCount() {  return itemList.size(); }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {

        TextView tvItemName,tvInvoiceNo,tvReason,tvCaseQty,tvPieceQty,tvAmount,tvCsPrice,tvPcPrice,tvVat;
        ImageView ivCancel;
        RelativeLayout rlReturnAdapter;
        ExpandableLayout expandableLayout;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);


            tvItemName = itemView.findViewById(R.id.tv_item_return_adapter);
            tvInvoiceNo = itemView.findViewById(R.id.tv_invoice_qty_return_adapter);
            tvReason = itemView.findViewById(R.id.tv_reason_qty_return_adapter);
            tvCaseQty = itemView.findViewById(R.id.tv_cs_qty_return_adapter);
            tvPieceQty = itemView.findViewById(R.id.tv_pc_qty_return_adapter);
            tvAmount = itemView.findViewById(R.id.tv_amount_return_adapter);
            ivCancel = itemView.findViewById(R.id.iv_cancel_return_adapter);
            rlReturnAdapter = itemView.findViewById(R.id.rl_return_adapter);
            expandableLayout = itemView.findViewById(R.id.expandable_layout_return_adapter);
            tvCsPrice = itemView.findViewById(R.id.tv_cs_price_value_return_adapter);
            tvPcPrice = itemView.findViewById(R.id.tv_pc_price_value_return_adapter);
            tvVat = itemView.findViewById(R.id.tv_vat_return_adapter);

        }
    }
}
