package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch;

import android.content.Context;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.model.ReturnItemsDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class RestrictedReturnInvoiceListingAdapter extends RecyclerView.Adapter<RestrictedReturnInvoiceListingAdapter.ViewHolderCustomer> implements
        CustomAlertDialogOld.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<ReturnItemsDataModel> product_list;
    ResReturnAddInvoiceListener listener;

    public RestrictedReturnInvoiceListingAdapter(Context cContext, ArrayList<ReturnItemsDataModel> product_list) {
        this.cContext = cContext;
        this.product_list = product_list;
        this.listener =  (ResReturnAddInvoiceListener) cContext;

    }

    @NotNull
    @Override
    public RestrictedReturnInvoiceListingAdapter.ViewHolderCustomer onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.invoice_selection_return_adapter, parent, false);

        return new RestrictedReturnInvoiceListingAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NotNull RestrictedReturnInvoiceListingAdapter.ViewHolderCustomer holder, int position) {
        final ReturnItemsDataModel model = product_list.get(position);
        try {
            holder.tvInvNumber.setText(model.getInvoiceNumber());
            holder.tvInvDate.setText(model.getInv_date());


            holder.rlParent.setOnClickListener(v -> {

                listener.SelectItem(position, model.getInvoiceNumber(), model.getDld_itm_ID());
            });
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
        return product_list.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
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

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvInvNumber;
        TextView tvInvDate;


        RelativeLayout rlParent;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvInvNumber = itemView.findViewById(R.id.tv_batch_code_adapter);
            tvInvDate = itemView.findViewById(R.id.tv_batch_date_adapter);

            rlParent = itemView.findViewById(R.id.rl_batch);

        }
    }

    public void updateList(ArrayList<ReturnItemsDataModel> list) {
        product_list = list;
        notifyDataSetChanged();

    }

}
