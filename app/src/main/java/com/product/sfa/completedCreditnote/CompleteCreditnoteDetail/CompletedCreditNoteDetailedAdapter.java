package com.product.sfa.completedCreditnote.CompleteCreditnoteDetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import com.product.sfa.merchandising.schedulereturnrequest.ReturnRequestImageListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;


import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CompletedCreditNoteDetailedAdapter extends  RecyclerView.Adapter<CompletedCreditNoteDetailedAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<CompletedCreditNoteDetailedDataModel> invList;

    ReturnRequestImageListener ivListener;

    public CompletedCreditNoteDetailedAdapter(Context cContext, ArrayList<CompletedCreditNoteDetailedDataModel> invList) {
        this.cContext = cContext;
        this.invList = invList;
        this.ivListener = (ReturnRequestImageListener) cContext;
        ItemsUOMTableAdapter.init(cContext);
    }


    @NonNull
    @Override
    public CompletedCreditNoteDetailedAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.completedcreditnotedetailedadapter, parent, false);

        return new CompletedCreditNoteDetailedAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull CompletedCreditNoteDetailedAdapter.ViewHolderCustomer holder, int position) {
        final CompletedCreditNoteDetailedDataModel model = invList.get(position);
        try {
            holder.tvItemNumber.setText(model.getPrdcode());
            holder.tvItemName.setText(model.getPrdname());
            holder.tvinvoice.setText(model.getInvno());
            holder.tvCsval.setText(model.getHqty());
            holder.tvPcval.setText(model.getLqty());
            holder.tvAmount.setText(model.getAmount());
            if (model.getRsnid().equals("0"))
                holder.tvReason.setText("");
            else
                holder.tvReason.setText(cContext.getResources().getString(R.string.reason_added));
            if (model.getCnrimage().equals(""))
                holder.tvImage.setText("");
            else
                holder.tvImage.setText(cContext.getResources().getString(R.string.image_added));

            if (model.getHqty().equals("") || model.getHqty().equals("0"))
                holder.tvHuom.setText("-");
            else
                holder.tvHuom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getHuom()));

            if (model.getLqty().equals("") || model.getLqty().equals("0"))
                holder.tvLuom.setText("-");
            else
                holder.tvLuom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getLuom()));

            holder.rl_layout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getRsnid().equals("0") && model.getCnrimage().equals("")) {
                    } else {
                        ivListener.callPopup(position);
                    }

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

    @Override
    public int getItemCount() {
        return invList.size();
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

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        RelativeLayout rl_layout;
        TextView tvItemNumber, tvItemName, tvinvoice,tvHuom, tvCsval,tvLuom, tvPcval,tvAmount,tvReason,tvImage;
        public ViewHolderCustomer(View itemView) {
            super(itemView);
            tvItemNumber = itemView.findViewById(R.id.tv_item_number);
            tvItemName = itemView.findViewById(R.id.tv_item_name);
            tvinvoice = itemView.findViewById(R.id.tv_invoice);
            tvCsval = itemView.findViewById(R.id.tv_cs_value);
            tvPcval = itemView.findViewById(R.id.tv_pc_value);
            tvAmount = itemView.findViewById(R.id.tv_amount);
            tvHuom=itemView.findViewById(R.id.tv_cs);
            tvLuom=itemView.findViewById(R.id.tv_pc);
            tvReason=itemView.findViewById(R.id.tv_reason);
            tvImage=itemView.findViewById(R.id.tv_image);
            rl_layout=itemView.findViewById(R.id.rlparent);
        }
    }
}
