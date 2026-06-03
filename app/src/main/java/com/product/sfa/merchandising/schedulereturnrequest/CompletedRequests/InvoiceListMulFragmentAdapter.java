package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;


public class InvoiceListMulFragmentAdapter extends RecyclerView.Adapter<InvoiceListMulFragmentAdapter.ViewHolderItem> implements  CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<InvoiceListDataModel> item_list;
    private DialogFragment dialogFragment;
    private String isPage;
    InvoiceListMulListener listener;
    public InvoiceListMulFragmentAdapter(Context cContext, ArrayList<InvoiceListDataModel> item_list, DialogFragment dialogFragment,
                                      String isPage){
        this.cContext = cContext;
        this.item_list = item_list;
        this.dialogFragment = dialogFragment;
        this.isPage = isPage;
        this.listener = (InvoiceListMulListener) cContext;



    }

    @NotNull
    @Override
    public InvoiceListMulFragmentAdapter.ViewHolderItem onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.invoice_list_fragment_adapter, parent, false);
        return new InvoiceListMulFragmentAdapter.ViewHolderItem(view);
    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }
    public void onBindViewHolder(@NotNull InvoiceListMulFragmentAdapter.@NonNull ViewHolderItem holder, int position) {
        final InvoiceListDataModel model = item_list.get(position);
        try {
            holder.tvInvNo.setText(model.getInvNo());

            holder.rlSelectItem.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent("selectedInvoice");
                    intent.putExtra("inv_id", model.getInvId());
                    intent.putExtra("inv_no", model.getInvNo());
                    cContext.sendBroadcast(intent);
                    dialogFragment.dismiss();

                }
            });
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
        return item_list.size();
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

    public static class ViewHolderItem extends RecyclerView.ViewHolder{
        TextView tvInvNo;
        RelativeLayout rlSelectItem;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);
            tvInvNo = itemView.findViewById(R.id.tv_invoice_no);
            rlSelectItem = itemView.findViewById(R.id.rl_select_item_adapter);

        }


    }

    public void updateList(ArrayList<InvoiceListDataModel> list){
        item_list = list;
        notifyDataSetChanged();

    }
}
