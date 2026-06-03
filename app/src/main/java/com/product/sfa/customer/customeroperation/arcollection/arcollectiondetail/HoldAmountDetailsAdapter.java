package com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Locale;

public class HoldAmountDetailsAdapter extends RecyclerView.Adapter<HoldAmountDetailsAdapter.ViewHolderItem>{
    private Context cContext;
    private ArrayList<ARCollectionHeaderDataModel> chequeList;


    public HoldAmountDetailsAdapter(Context cContext, ArrayList<ARCollectionHeaderDataModel> invoiceList) {
        this.cContext = cContext;
        this.chequeList = invoiceList;

    }

    @NotNull
    @Override
    public HoldAmountDetailsAdapter.ViewHolderItem onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ar_collection_holdlist_adapter, parent, false);
        return new HoldAmountDetailsAdapter.ViewHolderItem(view);


    }

    @Override
    public void onBindViewHolder(@NotNull HoldAmountDetailsAdapter.@NonNull ViewHolderItem holder, int position) {

        ARCollectionHeaderDataModel model = chequeList.get(position);
        try {
            holder.tvInvoiceNumber.setText(model.getArCollectionID());
            holder.tvInvoiceDate.setText(model.getDate());
            holder.tvinvoiceAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getTotalCollectedAmount())));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
//        holder.pay_mode.setText(model.getPaymentMode());
//        if(model.getPaymentMode().equals("CH")){
//            holder.pay_mode.setText(R.string.cheque);
//        }
//        else{
//            if(model.getCashSubType().equals("OP")){
//                holder.pay_mode.setText("OP");
//            }
//            else if (model.getCashSubType().equals("POS")){
//                holder.pay_mode.setText("POS");
//
//            }
//        }


   }

    @Override
    public int getItemCount() {
            return chequeList.size();
    }
    private void showAlertDialog (String title, String description, String postiveBtn, String negtiveBtn, String tag){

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
    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvInvoiceNumber, tvInvoiceDate, tvinvoiceAmt,tvBalanceAmt,pay_mode;
        RelativeLayout rlInvoiceList;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvInvoiceNumber = itemView.findViewById(R.id.tv_invno_ar_collection_list_adapter);
            tvInvoiceDate = itemView.findViewById(R.id.tv_inv_amount_ar_collection_list_adapter);
            pay_mode = itemView.findViewById(R.id.tv_balamount_ar_collection_list_adapter);
            tvinvoiceAmt = itemView.findViewById(R.id.tv_alctamount_ar_collection_list_adapter);
            rlInvoiceList = itemView.findViewById(R.id.rl_ar_collection_list_adapter);

        }
    }

    public void updateList(ArrayList<ARCollectionHeaderDataModel> list){
        chequeList = list;
        notifyDataSetChanged();

    }


}
