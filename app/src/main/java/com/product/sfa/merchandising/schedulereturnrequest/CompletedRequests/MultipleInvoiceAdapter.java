package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import com.product.sfa.customer.customeroperation.salesjob.invoicebatch.InvoiceBatchActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class MultipleInvoiceAdapter extends  RecyclerView.Adapter<MultipleInvoiceAdapter.ViewHolderCustomer> implements  CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<ItemListDataModel> invList;
    RequestListener listener;
    LanguageManager languageManager;
    String cusId;

    public MultipleInvoiceAdapter(Context cContext, ArrayList<ItemListDataModel> invList,String cusId) {
        this.cContext = cContext;
        this.invList = invList;
        this.cusId = cusId;
        listener = (RequestListener) cContext;
        RouteItemsTableAdapter.init(cContext);
        languageManager =new LanguageManager(cContext);
    }
    @NotNull
    @Override
    public MultipleInvoiceAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.multipleinvoiceadapter, parent, false);

        return new MultipleInvoiceAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NotNull MultipleInvoiceAdapter.@NonNull ViewHolderCustomer holder, int position) {
        final ItemListDataModel model = invList.get(position);
        try {
            String returnRequestBatch = CustomerTableAdapter.getReturnRequestBatch(cusId);
            holder.tvItemNumber.setText(RouteItemsTableAdapter.getSingleItemCode(model.getPrdId()));
            if (languageManager.getLang().equals("en"))
                holder.tvItemName.setText(RouteItemsTableAdapter.getSingleItemName(model.getPrdId()));
            else
                holder.tvItemName.setText(RouteItemsTableAdapter.getSingleArabicItemName(model.getPrdId()));

            holder.tvinvoice.setText(model.getInvNumber());
            holder.tvCsval.setText(model.getRrd_HQty());
            holder.tvPcval.setText(model.getRrd_LQty());
            holder.tvAmount.setText(model.getAmount());

//        holder.tvAmount.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",model.getAmount()));
//        if(model.getRrd_HUOM().equals("Carton"))
//            holder.tvCs.setText("CTN");
//        if(model.getRrd_LUOM().equals("Pieces"))
//            holder.tvPc.setText("PCS");
            holder.tvCs.setText(ItemsUOMTableAdapter.getSingleUomName(model.getRrd_HUOM()));
            holder.tvPc.setText(ItemsUOMTableAdapter.getSingleUomName(model.getRrd_LUOM()));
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
            if (model.getSpec().equals("Y") && returnRequestBatch.equals("Y")) {
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
                holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
                holder.tvBatch.setText(R.string.batch);
            } else if (model.getSpec().equals("S") && returnRequestBatch.equals("Y")) {
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
                holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
                holder.tvBatch.setText(R.string.serial);
            } else {
                holder.tvBatch.setVisibility(View.GONE);
            }


            holder.rlDetail.setOnClickListener(view -> {
//            if (model.getSpec().equals("Y")) {
//                Intent intent;
//                intent = new Intent(cContext, MultipleInvoiceBatchActivity.class);
//
//                intent.putExtra("ItemId", model.getPrdId());
//                intent.putExtra("ItemCode", model.getPrdCode());
//                intent.putExtra("ItemName", model.getPrdName());
//                intent.putExtra("Type", model.getSpec());
//                intent.putExtra("dspId", "");
//                intent.putExtra("weighingItem", "");
//                intent.putExtra("sysHuomName", model.getRrd_HUOM());
//                intent.putExtra("sysHuomId", model.getHuom());
//                intent.putExtra("sysHQty", model.getHQty());
//                intent.putExtra("sysLuom", model.getRrd_LUOM());
//                intent.putExtra("sysLuomId", model.getLuom());
//                intent.putExtra("sysLQty", model.getLQty());
//
//
//                cContext.startActivity(intent);
//
//                //intent.putExtra("status",model.getStatus());
//            }
//            else {
//
                listener.PopUp(position);
//            }
//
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
        return invList.size();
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

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvItemNumber, tvItemName, tvinvoice, tvCsval,tvPcval,tvAmount,tvCs,tvPc,tvReason,tvImage,tvBatch;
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
            tvBatch = itemView.findViewById(R.id.tv_batch_loadin_details_adapter);

        }
    }
    public void updateList(ArrayList<ItemListDataModel> list) {
        invList = list;
        notifyDataSetChanged();

    }
}
