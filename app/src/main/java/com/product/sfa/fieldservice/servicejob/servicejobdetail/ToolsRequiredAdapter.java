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

public class ToolsRequiredAdapter extends RecyclerView.Adapter<ToolsRequiredAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private Context cContext;
    private ArrayList<ServiceRequestDetailDataModel> itemList;

    public ToolsRequiredAdapter(Context cContext, ArrayList<ServiceRequestDetailDataModel> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
    }

    @NotNull
    @Override
    public ToolsRequiredAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_tools_requires, parent, false);
        return new ToolsRequiredAdapter.ViewHolderCustomer(view, cContext);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ToolsRequiredAdapter.ViewHolderCustomer holder, int position) {
        final ServiceRequestDetailDataModel model= itemList.get(position);
             holder.tv_item_id.setText(model.getToolcode());
             holder.tv_item_name.setText(model.getToolname());
             holder.tv_qty.setText(model.getTool_qty());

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

        TextView tv_item_name, tv_item_id,tv_qty;


        public ViewHolderCustomer(@NonNull View itemView, Context context) {
            super(itemView);
            tv_item_name = itemView.findViewById(R.id.tv_item_name_adapter);
            tv_item_id = itemView.findViewById(R.id.tv_item_code_adapter);
            tv_qty = itemView.findViewById(R.id.tv_qty);


        }
    }

    public void updateList(ArrayList<ServiceRequestDetailDataModel> list) {
        itemList = list;
        notifyDataSetChanged();

    }




}
