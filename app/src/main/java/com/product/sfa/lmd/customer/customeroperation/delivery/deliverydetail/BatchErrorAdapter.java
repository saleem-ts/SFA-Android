package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class BatchErrorAdapter extends RecyclerView.Adapter<BatchErrorAdapter.ViewHolderItem> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<BatchErrorArrayList> itemList;

    public  BatchErrorAdapter(Context cContext, ArrayList<BatchErrorArrayList> itemList) {
        this.cContext = cContext;
        ItemsUOMTableAdapter.init(cContext);
        this.itemList = itemList;

    }

    public  BatchErrorAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.batch_error_adapter, parent, false);
        return new  BatchErrorAdapter.ViewHolderItem(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(BatchErrorAdapter.ViewHolderItem holder, int position) {
        try {

            BatchErrorArrayList model = itemList.get(position);

            holder.tvItemName.setText(model.getPrd_Name());
            holder.tvItemDesc.setText(model.getPrd_Desc());
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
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

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvItemName,tvPickQty,tvPickUom,tvItemDesc;
        RelativeLayout rlItems;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvItemName = itemView.findViewById(R.id.tv_item_name);
            tvItemDesc = itemView.findViewById(R.id.tv_item_desc);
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

