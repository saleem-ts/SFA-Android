package com.product.sfa.customer.customeroperation.arcollection;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.ArDetailActivity;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.ArDetailNewActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class ArCollectionHomeNewAdapter extends RecyclerView.Adapter<ArCollectionHomeNewAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<ArCollectionHomeArrayList> collectionList;
    ArCollectionListener listener;
    String customer_id;
    private int expandedPosition = -1;

    public ArCollectionHomeNewAdapter(Context cContext, ArrayList<ArCollectionHomeArrayList> collectionList, String customer_id) {
        this.cContext = cContext;
        this.collectionList = collectionList;
        this.customer_id = customer_id;
        CustomerTableAdapter.init(cContext);
        listener = (ArCollectionListener) cContext;
    }

    @Override
    public ArCollectionHomeNewAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ar_collection_home_adapter_new, parent, false);
        return new ArCollectionHomeNewAdapter.ViewHolderCustomer(view);
    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(ArCollectionHomeNewAdapter.@NonNull ViewHolderCustomer holder, int position) {

        ArCollectionHomeArrayList model = collectionList.get(position);
        try {
            String formatAmt = String.format(Locale.US, "%,." + model.getDecimalCount() + "f", Double.parseDouble(model.getTotalAmount()));
            String currencyAmount = model.getSelectedCurrency() != null ? model.getSelectedCurrency() + "  " + formatAmt : formatAmt;

            // ArNumber will be displayed like "M1245853 - AED  500.000" in this new design or just from string
            holder.tvArTitle.setText(model.getArNumber() + currencyAmount);

            holder.tvArDateTime.setText(model.getArDate() + " | " + model.getArTime().split("\\|")[0].trim()); // Just date and time
            
            // Payment Mode setup (Cash-HC etc)
            if (model.getPaymentMode().equals("C")) {
                holder.tvPaymentMode.setText("CASH-" + model.getPaymentModeSubType());
            } else {
                holder.tvPaymentMode.setText("CHEQUE");
            }

            holder.rlParent.setOnClickListener(view -> {
                Intent intent = new Intent(cContext, ArDetailNewActivity.class);
                intent.putExtra("pKey", String.valueOf(model.getpKey()));
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("voidFlag", String.valueOf(model.getVoidFlag()));
                intent.putExtra("cus_name", CustomerTableAdapter.getCustomerNameFromID(customer_id));
                intent.putExtra("cus_name_arabic", CustomerTableAdapter.getSingleCustomerNameArabic(customer_id));
                intent.putExtra("cus_code", CustomerTableAdapter.getSingleCustomerCode(customer_id));
                intent.putExtra("transaction_id", model.getTransactionId());
                intent.putExtra("datetime", model.getArDate());
                intent.putExtra("mode", model.getPaymentMode());
                intent.putExtra("bankname", model.getBankName());
                intent.putExtra("chequeno", model.getChequeNo());
                intent.putExtra("chequedate", model.getChequeDate());
                intent.putExtra("collectedamount", model.getTotalCollectedAmount());
                intent.putExtra("comment", model.getComment());
                intent.putExtra("uploadStatus", model.getStatus());
                intent.putExtra("createdDate", model.getCreateddate());
                intent.putExtra("ArCollectionID", model.getArNumber());
                intent.putExtra("SubType", model.getPaymentModeSubType());
                intent.putExtra("pos", String.valueOf(position));
                intent.putExtra("selectedCurrency", model.getSelectedCurrency());
                intent.putExtra("baseAmount", model.getBaseamount());
                cContext.startActivity(intent);
            });

            if (model.getVoidFlag().equals("0")) {
                holder.ivOptionsMenu.setVisibility(View.VISIBLE);
                holder.tvStatusBadge.setText(R.string.Active);
                holder.tvStatusBadge.setTextColor(Color.parseColor("#4CAF50")); // Green text
                holder.tvStatusBadge.setBackgroundResource(R.drawable.bg_ar_status_active);

            } else {
                holder.ivOptionsMenu.setVisibility(View.GONE);
                holder.tvStatusBadge.setText(R.string.Void);
                holder.tvStatusBadge.setTextColor(Color.parseColor("#F7350A")); // Red text
                holder.tvStatusBadge.setBackgroundResource(R.drawable.bg_ar_status_void);
            }

            if (expandedPosition == position) {
                holder.llExpandedOptions.setVisibility(View.VISIBLE);
                holder.vSeparator.setVisibility(View.VISIBLE);
                holder.llExpandableContainer.setBackgroundResource(R.drawable.bg_ar_top_expanded_grey);
            } else {
                holder.llExpandedOptions.setVisibility(View.GONE);
                holder.vSeparator.setVisibility(View.GONE);
                holder.llExpandableContainer.setBackgroundResource(0);
            }

            CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType((customer_id));
            boolean showVoid = false;
            if (model.getVoidFlag().equals("0")) {
                 if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                     if (cusData.getRcs_VoidEnableInsightCustomer().equals("Y")) {
                         showVoid = true;
                     }
                 } else {
                     if (cusData.getRcs_VoidEnableInsightCustomer().equals("Y")) {
                         showVoid = true;
                     }
                 }
            }

            if (showVoid) {
                 holder.llVoidAction.setVisibility(View.VISIBLE);
            } else {
                 holder.llVoidAction.setVisibility(View.GONE);
            }

            holder.ivOptionsMenu.setOnClickListener(v -> {
                int previousExpandedPosition = expandedPosition;
                if (expandedPosition == position) {
                    expandedPosition = -1; // Collapse currently expanded item
                } else {
                    expandedPosition = position; // Expand new item
                }

                if (previousExpandedPosition != -1) {
                    notifyItemChanged(previousExpandedPosition);
                }
                if (expandedPosition != -1) {
                    notifyItemChanged(expandedPosition);
                }
            });

            holder.llViewPdf.setOnClickListener(v -> {
                 listener.viewPdfArCollection(position, model.getArNo());
                 expandedPosition = -1; // Auto collapse
                 notifyItemChanged(position);
            });

            holder.llVoidAction.setOnClickListener(v -> {
                 listener.deleteArCollection(position, model.getArNo());
                 expandedPosition = -1; // Auto collapse
                 notifyItemChanged(position);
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
        return collectionList.size();
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) cContext)
                .isCancelable(false)
                .show();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvArTitle, tvStatusBadge, tvArDateTime, tvPaymentMode;
        LinearLayout rlParent, llExpandedOptions, llViewPdf, llVoidAction, llExpandableContainer;
        ImageView ivOptionsMenu;
        View vSeparator;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvArTitle = itemView.findViewById(R.id.tv_ar_title);
            tvStatusBadge = itemView.findViewById(R.id.tv_status_badge);
            tvArDateTime = itemView.findViewById(R.id.tv_ar_date_time);
            tvPaymentMode = itemView.findViewById(R.id.tv_payment_mode);
            rlParent = itemView.findViewById(R.id.rl_parent);
            ivOptionsMenu = itemView.findViewById(R.id.iv_options_menu);
            llExpandedOptions = itemView.findViewById(R.id.ll_expanded_options);
            llViewPdf = itemView.findViewById(R.id.ll_view_pdf);
            llVoidAction = itemView.findViewById(R.id.ll_void_action);
            llExpandableContainer = itemView.findViewById(R.id.ll_expandable_container);
            vSeparator = itemView.findViewById(R.id.v_separator);
        }
    }

    public void updateList(ArrayList<ArCollectionHomeArrayList> list) {
        collectionList = list;
        notifyDataSetChanged();
    }
}
