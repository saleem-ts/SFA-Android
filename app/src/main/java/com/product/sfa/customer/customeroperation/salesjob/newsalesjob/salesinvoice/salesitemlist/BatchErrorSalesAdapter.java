package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesitemlist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

        import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.BatchErrorArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;

        import org.checkerframework.checker.nullness.qual.NonNull;

        import java.util.ArrayList;

public class BatchErrorSalesAdapter extends RecyclerView.Adapter<BatchErrorSalesAdapter.ViewHolderItem> implements CustomAlertDialogOld.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<BatchErrorArrayList> itemList;

    public BatchErrorSalesAdapter(Context cContext, ArrayList<BatchErrorArrayList> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;

    }

    public BatchErrorSalesAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.batch_error_adapter_sales, parent, false);
        return new  BatchErrorSalesAdapter.ViewHolderItem(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(BatchErrorSalesAdapter.ViewHolderItem holder, int position) {
        try {

        BatchErrorArrayList model = itemList.get(position);

        holder.tvItemName.setText(model.getPrd_Name());
        holder.tvItemCode.setText(model.getPrdCode());
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
//        holder.tvPickQty.setText(model.getPicHQty());
//        holder.tvPickUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getPicHUom()));

    }


    @Override
    public int getItemCount() {
        return itemList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvItemName,tvPickQty,tvPickUom,tvItemCode;
        RelativeLayout rlItems;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvItemName = itemView.findViewById(R.id.tv_item_name);
            tvItemCode = itemView.findViewById(R.id.tv_item_code);
            tvPickQty = itemView.findViewById(R.id.tv_pic_qty);
            tvPickUom = itemView.findViewById(R.id.tv_pick_uom);
            rlItems = itemView.findViewById(R.id.rl_item_layout);

        }


    }

    public void updateList(ArrayList<BatchErrorArrayList> list) {
        itemList = list;
        notifyDataSetChanged();

    }
}


