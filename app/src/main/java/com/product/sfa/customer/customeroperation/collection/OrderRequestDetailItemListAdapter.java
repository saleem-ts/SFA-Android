package com.product.sfa.customer.customeroperation.collection;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class OrderRequestDetailItemListAdapter extends RecyclerView.Adapter<OrderRequestDetailItemListAdapter.ViewHolderItem> {

    View view;
    private Context cContext;
    private ArrayList<CollectionReqDetailsDataModel> item_list;

    public OrderRequestDetailItemListAdapter(Context cContext, ArrayList<CollectionReqDetailsDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;
        ItemsUOMTableAdapter.init(cContext);

    }

    public OrderRequestDetailItemListAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.collection_detail_adapter, parent, false);
        return new OrderRequestDetailItemListAdapter.ViewHolderItem(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(OrderRequestDetailItemListAdapter.@NonNull ViewHolderItem holder, int position) {

        final CollectionReqDetailsDataModel model = item_list.get(position);
        try {

            holder.itemName.setText(model.getItm_name());
            holder.tvItemCode.setText(model.getPrdCode());
            holder.tvCsQty.setText(model.getCaseQty());
            holder.tvPcQty.setText(model.getPieceQty());
            holder.tvCsPrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getCasePrice())));

            holder.tvPcPrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPiecePrice())));

            holder.tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getSelectedHigherUom()));
            holder.tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getSelectedLowerUom()));


            Double total = Double.parseDouble(model.getLineTotal());
            holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
            Double vat = (Double.parseDouble(model.getVatPercent()) / 100) * total;
            holder.tvVat.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat));
            if (model.getSelectedHigherUom().equals("0")) {
                holder.tvHUom.setText("-");
            }

            if (model.getSelectedLowerUom().equals("0")) {
                holder.tvLUom.setText("-");
            }
            holder.tvTransType.setText(model.getOdd_TransType());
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
        return item_list.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialogOld.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView itemName, tvItmUpc, tvLineTotal, tvCsPrice, tvPcPrice, tvCsQty, tvPcQty, tvItemCode;
        TextView tvVat, tvTransType;
        TextView tvHUom, tvLUom;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            itemName = itemView.findViewById(R.id.tv_item_name_collection_detail_adapter);
            tvLineTotal = itemView.findViewById(R.id.tv_aed_val_collection_detail_adapter);
            tvCsPrice = itemView.findViewById(R.id.tv_cs_price_collection_detail_adapter);
            tvPcPrice = itemView.findViewById(R.id.tv_pc_price_collection_detail_adapter);
            tvCsQty = itemView.findViewById(R.id.et_adj_csqty_collection_detail_adapter);
            tvPcQty = itemView.findViewById(R.id.et_pc_adj_qty_collection_detail_adapter);

            tvHUom = itemView.findViewById(R.id.tv_higher_uom_collection_adapter);
            tvLUom = itemView.findViewById(R.id.tv_lower_uom_collection_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_collection_detail_adapter);
            tvVat = itemView.findViewById(R.id.tv_val_perc);
            tvTransType = itemView.findViewById(R.id.tv_type_val_collection_detail_adapter);
        }


    }

    public void updateList(ArrayList<CollectionReqDetailsDataModel> list) {
        item_list = list;
        notifyDataSetChanged();

    }
}