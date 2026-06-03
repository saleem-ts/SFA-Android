package com.product.sfa.customer.customeroperation.salesjob.ReturnItemFilter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.AllServiceJobDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryArrayList;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.ReturnItemsDataModel;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ReturnItemFilterAdapter extends RecyclerView.Adapter<ReturnItemFilterAdapter.ViewHolderItem> implements  CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<ReturnItemsDataModel> summaryList;
    ReturnItemFilterListener listener;
    LanguageManager languageManager;


    public ReturnItemFilterAdapter(Context cContext, ArrayList<ReturnItemsDataModel> summaryList) {
        this.cContext = cContext;
        this.summaryList = summaryList;
        RouteItemsTableAdapter.init(cContext);
        listener = (ReturnItemFilterListener) cContext;
        languageManager = new LanguageManager(cContext);


    }



    public ReturnItemFilterAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_item_filter_adapter, parent, false);
        return new ReturnItemFilterAdapter.ViewHolderItem(view);

    }

    @Override
    public void onBindViewHolder(@NonNull  ReturnItemFilterAdapter.ViewHolderItem holder, int position) {
        final ReturnItemsDataModel model = summaryList.get(position);
        try {
            holder.tvInvoiceCode.setText(model.getItemCode());
            holder.tvItemName.setText(model.getItm_Name());
//        if (languageManager.getLang().equals("en")) {
//
//            holder.tvItemName.setText(RouteItemsTableAdapter.getSingleItemName(model.getDld_itm_ID()));
//        }
//        else {
//            holder.tvItemName.setText(RouteItemsTableAdapter.getSingleArabicItemName(model.getDld_itm_ID()));
//        }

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


            holder.rlParent.setOnClickListener(v -> {
                if (languageManager.getLang().equals("en")) {

                    listener.SelectItem(position, (model.getDld_itm_ID()), RouteItemsTableAdapter.getSingleItemName(model.getDld_itm_ID()), model.getSpec());
                } else {
                    listener.SelectItem(position, (model.getDld_itm_ID()), RouteItemsTableAdapter.getSingleArabicItemName(model.getDld_itm_ID()), model.getSpec());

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

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        RelativeLayout rlParent;
        TextView tvInvoiceCode,tvItemName,tvBatch;
        public ViewHolderItem(View view) {
            super(view);
            tvInvoiceCode=view.findViewById(R.id.tv_item_code_rework);
            rlParent=view.findViewById(R.id.rl_select_item_adapter);
            tvItemName=view.findViewById(R.id.tv_item_name_rework);
            tvBatch=view.findViewById(R.id.tv_batch);


            tvInvoiceCode.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvItemName.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));

        }
    }
    public void updateList(ArrayList<ReturnItemsDataModel> list) {
        summaryList = list;
        notifyDataSetChanged();

    }
}
