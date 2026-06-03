package com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.RequiredParts;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import java.util.ArrayList;

public class AHPreviousInspectionRequiredPartsAdapter extends RecyclerView.Adapter<AHPreviousInspectionRequiredPartsAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<SalesDetailDataModel> itemList;


    public AHPreviousInspectionRequiredPartsAdapter(Context cContext, ArrayList<SalesDetailDataModel> itemList){
        this.cContext=cContext;
        this.itemList =itemList;
        ItemsUOMTableAdapter.init(cContext);
    }
    @NonNull
    @Override
    public AHPreviousInspectionRequiredPartsAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_required_parts_previoud, parent, false);
        return new AHPreviousInspectionRequiredPartsAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull AHPreviousInspectionRequiredPartsAdapter.ViewHolderCustomer holder, int position) {
        final SalesDetailDataModel model= itemList.get(position);

        try{
        holder.tv_item_name.setText(model.getItm_code());
        holder.tv_item_id.setText(model.getItm_name());
        holder.tvUomName.setText(ItemsUOMTableAdapter.getSingleUomName(model.getHuomname()));
        if(model.getCaseQty().equals("0")){
            holder.tvQty.setText("");
        }
        else {
            holder.tvQty.setText(model.getCaseQty());
        }
        }catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }

    }


    @Override
    public int getItemCount() {
        return itemList.size();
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

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tv_item_name, tv_item_id,tvUomName;
        TextView tvQty;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tv_item_name = itemView.findViewById(R.id.tv_item_code_invoice_summary_adapter);
            tv_item_id = itemView.findViewById(R.id.tv_item_name_invoice_summary_adapter);
            tvQty = itemView.findViewById(R.id.et_minus_qlty_load_in_fragment);
            tvUomName = itemView.findViewById(R.id.tv_pc_details_adapter);


        }
    }

    public void updateList(ArrayList<SalesDetailDataModel> list) {
        itemList = list;
        notifyDataSetChanged();

    }
}
