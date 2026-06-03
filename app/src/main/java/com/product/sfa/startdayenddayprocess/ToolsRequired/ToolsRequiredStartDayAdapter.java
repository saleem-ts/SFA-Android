package com.product.sfa.startdayenddayprocess.ToolsRequired;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceRequestDetailDataModel;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ToolsRequiredAdapter;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ToolsRequiredStartDayAdapter extends RecyclerView.Adapter<ToolsRequiredStartDayAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private Context cContext;
    private ArrayList<ServiceRequestDetailDataModel> itemList;

    public ToolsRequiredStartDayAdapter(Context cContext, ArrayList<ServiceRequestDetailDataModel> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
    }

    @NotNull
    @Override
    public ToolsRequiredStartDayAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_tools_requires_startday, parent, false);
        return new ToolsRequiredStartDayAdapter.ViewHolderCustomer(view, cContext);
    }

    @Override
    public void onBindViewHolder(ViewHolderCustomer holder, int position) {
        final ServiceRequestDetailDataModel model= itemList.get(position);
        holder.tv_item_id.setText(model.getToolcode());
        holder.tv_item_name.setText(model.getToolname());
        holder.tv_qty.setText(model.getInv_qty());
    }

    @Override
    public int getItemCount() {
        return itemList.size();    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tv_item_name, tv_item_id,tv_qty;
        public ViewHolderCustomer(View view, Context cContext) {
            super(view);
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
