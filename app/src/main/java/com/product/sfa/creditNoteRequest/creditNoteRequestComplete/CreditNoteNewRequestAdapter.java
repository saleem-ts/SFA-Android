package com.product.sfa.creditNoteRequest.creditNoteRequestComplete;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Locale;

public class CreditNoteNewRequestAdapter extends  RecyclerView.Adapter<CreditNoteNewRequestAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<CreditNoteNewRequestDataModel> invList;
    CreditNoteRequestListener listener;

    public CreditNoteNewRequestAdapter(Context cContext, ArrayList<CreditNoteNewRequestDataModel> invList) {
        this.cContext = cContext;
        this.invList = invList;
        listener = (CreditNoteRequestListener) cContext;
        RouteItemsTableAdapter.init(cContext);


    }
    @Override
    public CreditNoteNewRequestAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.creditnotenewrequestadapter, parent, false);

        return new CreditNoteNewRequestAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NotNull CreditNoteNewRequestAdapter.@NonNull ViewHolderCustomer holder, int position) {
        final CreditNoteNewRequestDataModel model = invList.get(position);
        try {
            holder.tvItemNumber.setText(RouteItemsTableAdapter.getSingleItemCode(model.getItemId()));
            holder.tvItemName.setText(RouteItemsTableAdapter.getSingleItemName(model.getItemId()));
            holder.tvinvoice.setText(model.getInvoiceNumber());
            holder.tvCsval.setText(model.getHQty());
            holder.tvPcval.setText(model.getLQty());

            holder.tvAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", model.getCreditNoteValue()));

            holder.tvCs.setText(model.getHuom());

            holder.tvPc.setText(model.getLuom());
            if (!(model.getItem_img() == null)) {
                holder.tvImage.setVisibility(View.VISIBLE);
            } else {
                holder.tvImage.setVisibility(View.GONE);
            }
            if (!(model.getReasonCode().equals("0"))) {
                holder.tvReason.setVisibility(View.VISIBLE);
            } else {
                holder.tvReason.setVisibility(View.GONE);
            }

            holder.rlDetail.setOnClickListener(view -> {
                listener.PopUp(position);

            });
            holder.rlClose.setOnClickListener(v -> {

                listener.cancel(position);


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
        return invList.size();    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) cContext)
                .isCancelable(false)
                .show();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvItemNumber, tvItemName, tvinvoice, tvCsval,tvPcval,tvAmount,tvCs,tvPc,tvReason,tvImage;
        CardView cvParent;
        RelativeLayout rlDetail,rlClose;
        public ViewHolderCustomer(@NonNull @NotNull View itemView) {
            super(itemView);
            tvItemNumber = itemView.findViewById(R.id.tv_item_number);
            tvItemName = itemView.findViewById(R.id.tv_item_name);
            tvinvoice = itemView.findViewById(R.id.tv_invoice);
            tvCsval = itemView.findViewById(R.id.tv_cs_value);
            tvPcval = itemView.findViewById(R.id.tv_pc_value);
            tvAmount = itemView.findViewById(R.id.tv_amount);
            tvCs = itemView.findViewById(R.id.tv_cs);
            tvPc = itemView.findViewById(R.id.tv_pc);
            cvParent = itemView.findViewById(R.id.cv_credit_note_request);
            rlDetail = itemView.findViewById(R.id.rl_detail);
            tvReason = itemView.findViewById(R.id.tv_reason);
            tvImage = itemView.findViewById(R.id.tv_image);
            rlClose = itemView.findViewById(R.id.rl_close);

        }
    }
    public void updateList(ArrayList<CreditNoteNewRequestDataModel> list) {
        invList = list;
        notifyDataSetChanged();

    }

}
