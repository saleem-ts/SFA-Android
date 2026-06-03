package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.returndetail;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.model.ReturnItemsDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class DelNoteAdapter extends RecyclerView.Adapter<DelNoteAdapter.ViewHolderItem> implements CustomAlertDialogOld.OnAlertButtonClickListeners {

    private Context cContext;
    private ArrayList<ReturnItemsDataModel> item_list;
    private DialogFragment dialogFragment;
    private String isPage,spec,batchCode,weighingItem;


    public DelNoteAdapter(Context cContext, ArrayList<ReturnItemsDataModel> item_list, DialogFragment dialogFragment,
                          String isPage,String spec,String batchCode,String weighingItem){
        this.cContext = cContext;
        this.item_list = item_list;
        this.dialogFragment = dialogFragment;
        this.isPage = isPage;
        this.spec = spec;
        this.weighingItem = weighingItem;
        this.batchCode = batchCode;



    }
    public DelNoteAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.select_delivery_note_adapter, parent, false);
        return new DelNoteAdapter.ViewHolderItem(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(DelNoteAdapter.@NonNull ViewHolderItem holder, int position) {

        final ReturnItemsDataModel model = item_list.get(position);
        try {
            holder.tvDeliveryNote.setText(model.getItm_Name());
            holder.tvInvDate.setText(model.getInv_date());
            holder.rlSelectItem.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (isPage.equals("rework_del_note")) {
                        Intent intent = new Intent("rework_del_note");
                        intent.putExtra("del_note_name", model.getItm_Name());
                        //   intent.putExtra("del_note_Arabic",model.getArabicName());
                        intent.putExtra("del_id", model.getDld_itm_ID());
                        //  intent.putExtra("inv_date",model.getInv_date());
                        intent.putExtra("spec", spec);
                        intent.putExtra("weighingItem", weighingItem);
                        if (spec.equals("Y")) {
                            intent.putExtra("elgQty", model.getReqBatchQty());
                            intent.putExtra("uom", model.getBatch_Uom());
                            intent.putExtra("batchUomId", model.getBatchUomId());
                            intent.putExtra("slbSalId", model.getSlbSalId());
                            intent.putExtra("invDate", model.getInv_date());
                            intent.putExtra("batchDate", model.getBatch_Date());
                            intent.putExtra("batchCode", batchCode);
                        }
                        intent.setPackage(cContext.getPackageName());
                        //  intent.putExtra("inv_date",model.getInv_date());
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
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }

    }


    @Override
    public int getItemCount() {
        return item_list.size();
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

    public static class ViewHolderItem extends RecyclerView.ViewHolder{
        TextView tvDeliveryNote;
        TextView tvInvDate;
        RelativeLayout rlSelectItem;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvDeliveryNote = itemView.findViewById(R.id.tv_delivery_note_rework);
            tvInvDate = itemView.findViewById(R.id.tv_inv_date_rework);
            rlSelectItem = itemView.findViewById(R.id.rl_delivery_note_adapter);

        }


    }

    public void updateList(ArrayList<ReturnItemsDataModel> list){
        item_list = list;
        notifyDataSetChanged();

    }
}