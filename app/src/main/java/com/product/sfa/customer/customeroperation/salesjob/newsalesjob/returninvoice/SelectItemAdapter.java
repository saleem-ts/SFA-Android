package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.ReturnItemsDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class SelectItemAdapter extends RecyclerView.Adapter<SelectItemAdapter.ViewHolderItem> implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<ReturnItemsDataModel> item_list;
    private DialogFragment dialogFragment;
    private String isPage;



    public SelectItemAdapter(Context cContext, ArrayList<ReturnItemsDataModel> item_list, DialogFragment dialogFragment,
                             String isPage){
        this.cContext = cContext;
        this.item_list = item_list;
        this.dialogFragment = dialogFragment;
        this.isPage = isPage;
        RouteItemsTableAdapter.init(cContext);


    }
    public SelectItemAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.select_item_adapter, parent, false);
        return new SelectItemAdapter.ViewHolderItem(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(SelectItemAdapter.@NonNull ViewHolderItem holder, int position) {

        final ReturnItemsDataModel model = item_list.get(position);
        try {
            holder.tvitemName.setText(RouteItemsTableAdapter.getSingleItemName(model.getDld_itm_ID()));
            holder.tvItemCode.setText(RouteItemsTableAdapter.getSingleItemCode(model.getDld_itm_ID()));
            holder.rlSelectItem.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (isPage.equals("rework")) {
                        Intent intent = new Intent("rework");
                        intent.putExtra("item_name", RouteItemsTableAdapter.getSingleItemName(model.getDld_itm_ID()));
                        intent.putExtra("item_id", model.getDld_itm_ID());
                        intent.setPackage(cContext.getPackageName());
                        cContext.sendBroadcast(intent);
                    } else if (isPage.equals("damage")) {
                        Intent intent = new Intent("damage");
                        intent.putExtra("item_name", RouteItemsTableAdapter.getSingleItemName(model.getDld_itm_ID()));
                        intent.putExtra("item_id", model.getDld_itm_ID());
                        intent.setPackage(cContext.getPackageName());
                        cContext.sendBroadcast(intent);
                    } else if (isPage.equals("wrong")) {
                        Intent intent = new Intent("wrong");
                        intent.putExtra("item_name", RouteItemsTableAdapter.getSingleItemName(model.getItm_Name()));
                        intent.putExtra("item_id", model.getDld_itm_ID());
                        intent.setPackage(cContext.getPackageName());
                        cContext.sendBroadcast(intent);
                    }

                    dialogFragment.dismiss();
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }


    @Override
    public int getItemCount() {
        return item_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder{
        TextView tvitemName,tvItemCode;
        RelativeLayout rlSelectItem;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvitemName = itemView.findViewById(R.id.tv_item_name_rework);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_rework);
            rlSelectItem = itemView.findViewById(R.id.rl_select_item_adapter);

        }


    }

    public void updateList(ArrayList<ReturnItemsDataModel> list){
        item_list = list;
        notifyDataSetChanged();

    }
}