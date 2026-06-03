package com.product.sfa.fieldservice.servicejob.serviceJobKpi;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.InventoryRequiredAdapter;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceRequestDetailDataModel;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchTableAdapter;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.CheckListServiceJobTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ChecklistServiceAdapter extends RecyclerView.Adapter<ChecklistServiceAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private Context cContext;
    private ArrayList<ServiceRequestDetailDataModel> itemList;

    public ChecklistServiceAdapter(Context cContext, ArrayList<ServiceRequestDetailDataModel> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
    }
    @NotNull
    @Override
    public ChecklistServiceAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_checklist, parent, false);
        return new ChecklistServiceAdapter.ViewHolderCustomer(view, cContext);
    }

    @Override
    public void onBindViewHolder(ViewHolderCustomer holder, int position) {
        final ServiceRequestDetailDataModel model= itemList.get(position);
        holder.tv_checklist.setText(model.getCheckListName());
        if (model.getChecked().equals("Y")){
            holder.ivCheckd.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
        }else {
            holder.ivCheckd.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
        }

        holder.ivCheckd.setOnClickListener(view -> {
            if (model.getChecked().equals("N")) {
                model.setChecked("Y");
                holder.ivCheckd.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
                CheckListServiceJobTableAdapter.update_status(model.getJobId(), model.getChecklistid(), model.getChecked());

            }
            else{
                model.setChecked("N");
                holder.ivCheckd.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                CheckListServiceJobTableAdapter.update_status(model.getJobId(), model.getChecklistid(), model.getChecked());

            }
        });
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
        TextView tv_checklist;
        ImageView ivCheckd;

        public ViewHolderCustomer(View view, Context cContext) {
            super(view);
            tv_checklist = itemView.findViewById(R.id.tv_item_code_adapter);
            ivCheckd = itemView.findViewById(R.id.iv_search_load_transfer);
        }
    }
}
