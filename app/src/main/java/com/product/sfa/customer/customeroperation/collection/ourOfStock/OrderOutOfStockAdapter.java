package com.product.sfa.customer.customeroperation.collection.ourOfStock;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.outofstk.outofstockdetail.OutOfStockListener;
import com.product.sfa.merchandisingothers.outofstock.OutOfStockProductDetailArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class OrderOutOfStockAdapter extends RecyclerView.Adapter<OrderOutOfStockAdapter.ViewHolderItem> {

    View view;
    private Context cContext;
    private ArrayList<OutOfStockProductDetailArrayList> item_list;
    OutOfStockListener listener;
    public OrderOutOfStockAdapter(Context cContext, ArrayList<OutOfStockProductDetailArrayList> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.listener = (OutOfStockListener) cContext;
        ItemsUOMTableAdapter.init(cContext);


    }

    public OrderOutOfStockAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.order_out_of_stock_adapter, parent, false);
        return new OrderOutOfStockAdapter.ViewHolderItem(view);

    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }


    public void onBindViewHolder(OrderOutOfStockAdapter.@NonNull ViewHolderItem holder, int position) {

        final OutOfStockProductDetailArrayList model = item_list.get(position);
        try {

            holder.tvItemCode.setText(model.getP_code());
            holder.itemName.setText(model.getProduct_Name());
            holder.tvCat.setText(model.getCatName());
            holder.tvSubCat.setText(model.getSubName());
            holder.tvBrand.setText(model.getBrand_name());

            if (model.getStockType().equals("In")) {
                holder.rdInStock.setChecked(true);
                holder.rdOutOfStock.setChecked(false);
            } else if (model.getStockType().equals("Out")) {
                holder.rdOutOfStock.setChecked(true);
                holder.rdInStock.setChecked(false);
            } else {
                holder.rdInStock.setChecked(false);
                holder.rdOutOfStock.setChecked(false);
            }
            holder.rdInStock.setOnClickListener(v -> {
                if (holder.rdInStock.isChecked()) {
                    holder.rdOutOfStock.setChecked(false);
                    model.setStockType("In");
                    listener.SelectionChanged(position);
//                rlChequeDetails.setVisibility(View.VISIBLE);
                }
            });

            holder.rdOutOfStock.setOnClickListener(v -> {
                if (holder.rdOutOfStock.isChecked()) {
                    holder.rdInStock.setChecked(false);
                    model.setStockType("Out");
                    listener.SelectionChanged(position);
//                rlChequeDetails.setVisibility(View.GONE);
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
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
        TextView itemName,tvItemCode,tvCat,tvSubCat,tvBrand;
        ImageView iv_yes, iv_no;
        LinearLayout llAvailButtonLayout;
        RadioButton rdInStock,rdOutOfStock;



        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            itemName = itemView.findViewById(R.id.tv_item_name);
            tvItemCode = itemView.findViewById(R.id.tv_item_code);
            iv_yes = itemView.findViewById(R.id.iv_radio_yes);
            iv_no = itemView.findViewById(R.id.iv_radio_no);
            rdInStock = itemView.findViewById(R.id.in_stock);
            rdOutOfStock = itemView.findViewById(R.id.out_of_stock);
            tvCat = itemView.findViewById(R.id.tv_item_category);
            tvSubCat = itemView.findViewById(R.id.tv_item_subcategory);
            tvBrand = itemView.findViewById(R.id.tv_item_brand);
            llAvailButtonLayout = itemView.findViewById(R.id.ll_availablity_button_layout);
            rdInStock = itemView.findViewById(R.id.in_stock);
            rdOutOfStock = itemView.findViewById(R.id.out_of_stock);
        }
    }

    public void updateList(ArrayList<OutOfStockProductDetailArrayList> list) {
        item_list = list;
        notifyDataSetChanged();

    }
}
