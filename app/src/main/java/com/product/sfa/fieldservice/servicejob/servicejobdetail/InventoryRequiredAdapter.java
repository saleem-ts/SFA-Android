package com.product.sfa.fieldservice.servicejob.servicejobdetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class InventoryRequiredAdapter extends RecyclerView.Adapter<InventoryRequiredAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private Context cContext;
    private ArrayList<ServiceRequestDetailDataModel> itemList;

    public InventoryRequiredAdapter(Context cContext, ArrayList<ServiceRequestDetailDataModel> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
    }
    @NotNull
    @Override
    public InventoryRequiredAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_inventory_requires, parent, false);
        return new InventoryRequiredAdapter.ViewHolderCustomer(view, cContext);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull InventoryRequiredAdapter.ViewHolderCustomer holder, int position) {
        final ServiceRequestDetailDataModel model= itemList.get(position);
        holder.tv_item_id.setText(model.getInv_prdCode());
        holder.tv_item_name.setText(model.getInv_PrdName());
        holder.tv_qty.setText(model.getInv_qty());
        holder.tv_uom.setText(model.getInv_Uom());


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

        TextView tv_item_name, tv_item_id,tv_uom,tv_qty;


        public ViewHolderCustomer(@NonNull View itemView, Context context) {
            super(itemView);
            tv_item_name = itemView.findViewById(R.id.tv_item_name_adapter);
            tv_item_id = itemView.findViewById(R.id.tv_item_code_adapter);
            tv_uom=itemView.findViewById(R.id.tv_uom);
            tv_qty=itemView.findViewById(R.id.tv_qty);


        }
    }

    public void updateList(ArrayList<ServiceRequestDetailDataModel> list) {
        itemList = list;
        notifyDataSetChanged();

    }



}
