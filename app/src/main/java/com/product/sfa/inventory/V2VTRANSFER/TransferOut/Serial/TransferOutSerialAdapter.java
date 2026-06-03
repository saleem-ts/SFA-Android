package com.product.sfa.inventory.V2VTRANSFER.TransferOut.Serial;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.batch.BatchTotal;
import com.product.sfa.inventory.VanToVanTransfer.batch.TROUTBatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class TransferOutSerialAdapter extends RecyclerView.Adapter<TransferOutSerialAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{


    private Context cContext;
    private ArrayList<TROUTBatchArrayList> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem;
    String status="",VanToVanFlag;
    String reqQty,totalQtyD,totalQty;
    String reasonId,ItemId;


    public TransferOutSerialAdapter(Context cContext, ArrayList<TROUTBatchArrayList> batch_list, String weighingItem, String status, String VanToVanFlag, String reasonId,String ItemId) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.weighingItem = weighingItem;
        this.status = status;
        this.VanToVanFlag = VanToVanFlag;
        this.reasonId = reasonId;
        this.ItemId = ItemId;
//        this.reqQty = reqQty;
//        this.totalQtyD = totalQtyD;
//        this.totalQty = totalQty;
        this.totListener =  (BatchTotal) cContext;

    }

    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.tr_out_serial_adapter_new, parent, false);

        return new ViewHolderCustomer(view);

    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        try {

        final TROUTBatchArrayList model = batch_list.get(position);
        holder.tvBatchCode.setText(model.getBatch_Code());
        if (status.equals("SR") || status.equals("SJ") || status.equals("RM")|| status.equals("RC")|| status.equals("IN")){

            holder.iv_checked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.loadin_seleceted_sl_ld));
            holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_pink));
            holder.iv_checked.setSelected(false);
            holder.iv_checked.setClickable(false);
            holder.iv_checked.setClickable(false);

        }
        else{

            if (model.getChecked().equals("Y")) {
                holder.iv_checked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.loadin_seleceted_sl_ld));
                holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_pink));
            } else {
                holder.iv_checked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.circle_white));
                holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_switch_container));
            }
            holder.rl_parent.setOnClickListener(view -> {
                //   Log.d("LoadTransferSerialAdapter", "Checkbox clicked at position: " + position);
                if (model.getChecked().equals("N")) {
                    model.setLiQty("1");
                    model.setAdjQty("0");
                    model.setChecked("Y");
                    holder.iv_checked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.loadin_seleceted_sl_ld));
                    holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_pink));

//                    holder.iv_checked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
                    //    TempSerialAdjustTableAdapter.insertAllSerialData(ItemId,batch_list.get(position).getBatch_Code(),batch_list.get(position).getLiQty(),batch_list.get(position).getAdjQty());
                    TempSerialAdjustTableAdapter.insertAllBatchDataNew(ItemId,batch_list.get(position).getBatch_Code(),"Y");

                    totListener.updateTotal();


                } else {
                    model.setLiQty("0");
                    model.setAdjQty("1");
                    model.setChecked("N");
                    holder.iv_checked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.circle_white));
                    holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_switch_container));

                    TempSerialAdjustTableAdapter.insertAllBatchDataNew(ItemId,batch_list.get(position).getBatch_Code(),"N");

                    totListener.updateTotal();


                }
                notifyItemChanged(position);
            });

        }
        } catch (Exception ex) {
            ex.printStackTrace();

        }


    }
    @Override
    public int getItemCount() {
        return batch_list.size();
    }

    public boolean isNumberValid(String number) {

        return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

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
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvBatchCode;

        ImageView iv_checked;

        RelativeLayout rl_parent;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            //  rlCustomerItems= itemView.findViewById(R.id.rl_customer_profile_adapter);
            rl_parent= itemView.findViewById(R.id.rl_parent_load_in_batch);
            tvBatchCode = itemView.findViewById(R.id.tv_batch_code_load_in_batch);
            iv_checked = itemView.findViewById(R.id.iv_checked_loadin_batch);
        }
    }

    public void updateList(ArrayList<TROUTBatchArrayList> list) {
        batch_list = list;
        notifyDataSetChanged();

    }


}

