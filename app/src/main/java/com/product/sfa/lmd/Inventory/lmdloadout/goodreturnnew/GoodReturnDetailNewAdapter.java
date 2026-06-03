package com.product.sfa.lmd.Inventory.lmdloadout.goodreturnnew;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.lmd.Inventory.lmdloadout.good.DamageDetailAdapter;
import com.product.sfa.lmd.Inventory.lmdloadout.good.GoodReturnDetailActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.good.Serial.GRSerialActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.partiallydelivereddetail.PartiallyDeliveredDetailArrayList;
import com.product.sfa.lmd.customer.customeroperation.Return.batch.ReturnBatchActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import java.util.ArrayList;

public class GoodReturnDetailNewAdapter extends  RecyclerView.Adapter<GoodReturnDetailNewAdapter.ViewHolderItem> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<PartiallyDeliveredDetailArrayList> item_list;
    GoodReturnDetailNewAdapter.BadReturnDetailAdapterListener listener;

    public GoodReturnDetailNewAdapter(Context cContext, ArrayList<PartiallyDeliveredDetailArrayList> item_list){
        this.cContext = cContext;
        this.item_list = item_list;
        listener = (GoodReturnDetailNewAdapter
                .BadReturnDetailAdapterListener) cContext;

    }
    @NonNull
    @Override
    public GoodReturnDetailNewAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.good_return_detail_adapter, parent, false);
        return new GoodReturnDetailNewAdapter.ViewHolderItem(view, cContext);
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(@NonNull GoodReturnDetailNewAdapter.ViewHolderItem holder, int position) {
        try{

            final PartiallyDeliveredDetailArrayList model = item_list.get(position);
            if(model.getSpec().equals("S")){
                holder.Serial.setVisibility(View.VISIBLE);
                holder.Type.setVisibility(View.GONE);
            }
            else if(model.getSpec().equals("Y")){
                holder.Type.setVisibility(View.VISIBLE);
                holder.Serial.setVisibility(View.GONE);

            }
            else {
                holder.Type.setVisibility(View.GONE);
                holder.Serial.setVisibility(View.GONE);
            }
            holder.tvItemNameBadReturn.setText(model.getItemName());
            holder.tvItemCodeBadReturn.setText(model.getItemCode());
            holder.tvTransType.setText(model.getDsd_TransType());

            holder.tvRtnUomH.setText(ItemsUOMTableAdapter.getSingleUomName(model.getRtnCsUom()));
            holder.tvRtnUomHQty.setText(model.getRtnCsQty());
            holder.tvRtnUomL.setText(ItemsUOMTableAdapter.getSingleUomName(model.getRtnPcUom()));
            holder.tvRtnUomLQty.setText(model.getRtnPcQty());

            if(model.getRtnCsQty().equals("0")){
                holder.tvRtnUomH.setText("-");
            }
            if(model.getRtnPcQty().equals("0")){
                holder.tvRtnUomL.setText("-");
            }

            holder.tvAdjUomH.setText(ItemsUOMTableAdapter.getSingleUomName(model.getAdjCsUom()));
            holder.tvAdjUomHQty.setText(model.getAdjCsQty());
            holder.tvAdjUomL.setText(ItemsUOMTableAdapter.getSingleUomName(model.getAdjPcUom()));
            holder.tvAdjUomLQty.setText(model.getAdjPcQty());

            if(model.getAdjCsQty().equals("0")){
                holder.tvAdjUomH.setText("-");
            }
            if(model.getAdjPcQty().equals("0")){
                holder.tvAdjUomL.setText("-");
            }

            holder.tvLoUomH.setText(ItemsUOMTableAdapter.getSingleUomName(model.getFinCsUom()));
            holder.tvLoUomHQty.setText(model.getFinCsQty());
            holder.tvLoUoML.setText(ItemsUOMTableAdapter.getSingleUomName(model.getFinPcUom()));
            holder.tvLoUomLQty.setText(model.getFinPcQty());

            if(model.getFinCsQty().equals("0")){
                holder.tvLoUomH.setText("-");
            }
            if(model.getFinPcQty().equals("0")){
                holder.tvLoUoML.setText("-");
            }

            if ((Double.parseDouble(model.getAdjCsQty())) > 0 || (Double.parseDouble(model.getAdjPcQty())) > 0) {
                holder.ll_bottom_section.setBackgroundResource(R.drawable.red_inv_revnfrm_approval);
            } else if(Double.parseDouble(model.getExcessQty()) != 0){
                holder.ll_bottom_section.setBackgroundResource(R.drawable.yellow_inv_recnfrm_approval);
            } else{
                holder.ll_bottom_section.setBackgroundResource(R.drawable.ash_inv_recnfrm_approval);
            }

            holder.relParent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getSpec().equals("Y")){
                        if (LoginSharedPref.getRotLoadOutEdit().equals("Y")) {
                            Intent intent = new Intent(cContext, GoodReturnBatchNewActivity.class);
                            intent.putExtra("ItemId", model.getItmId());
                            intent.putExtra("ItemCode", model.getItemCode());
                            intent.putExtra("ItemName", model.getItemName());
                            intent.putExtra("ItemDesc", model.getPrd_Desc());
                            intent.putExtra("Type", model.getDsd_TransType());
                            intent.putExtra("Location", model.getLocationName());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", model.getDelId());
                            intent.putExtra("weighingItem", model.getWeighingItem());
                            intent.putExtra("status", model.getStatus());
                            intent.putExtra("lineNumber", model.getLineNumber());
                            intent.putExtra("reqUom", model.getRtnCsUom());
                            intent.putExtra("reqQty", model.getRtnCsQty());
                            intent.putExtra("reqLUom", model.getRtnPcUom());
                            intent.putExtra("reqLQty", model.getRtnPcQty());
                            intent.putExtra("page", "R");
                            intent.putExtra("reason", model.getReasonId());
                            intent.putExtra("trans_type", model.getDsd_TransType());
                            ((GoodReturnDetailNewActivity) cContext).startActivityForResult(intent, 1);
                        }
                    }else if (model.getSpec().equals("S")){
                        if (LoginSharedPref.getRotLoadOutEdit().equals("Y")) {
                            Intent intent = new Intent(cContext, GoodReturnSerialActivity.class);
                            intent.putExtra("ItemId", model.getItmId());
                            intent.putExtra("ItemCode", model.getItemCode());
                            intent.putExtra("ItemName", model.getItemName());
                            intent.putExtra("ItemDesc", model.getPrd_Desc());
                            intent.putExtra("Type", model.getDsd_TransType());
                            intent.putExtra("location", model.getLocationName());
                            intent.putExtra("Index", String.valueOf(position));
                            intent.putExtra("dspId", model.getDelId());
                            intent.putExtra("weighingItem", model.getWeighingItem());
                            intent.putExtra("status", model.getStatus());
                            intent.putExtra("lineNumber", model.getLineNumber());
                            intent.putExtra("reqUom", model.getRtnCsUom());
                            intent.putExtra("reqQty", model.getRtnCsQty());
                            intent.putExtra("reqLUom", model.getRtnPcUom());
                            intent.putExtra("reqLQty", model.getRtnPcQty());
                            intent.putExtra("reasonId", model.getReasonId());
                            intent.putExtra("trans_type", model.getDsd_TransType());
                            ((GoodReturnDetailNewActivity) cContext).startActivityForResult(intent, 1);
                        }
                    }
                    else if (model.getSpec().equals("N")){
                        if (LoginSharedPref.getRotLoadOutEdit().equals("Y")) {
                            listener.OpenPopup(position, Integer.parseInt(model.getIndex()));
                        }
                    }

                }
            });

//        holder.tvExcessQty.setText("(" + model.getExcessQty() + ") " + RouteItemsSelUOMTableAdapter.getMinUom(model.getItmId()));
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
        }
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
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }


    public static class ViewHolderItem extends RecyclerView.ViewHolder{

        TextView tvItemNameBadReturn, tvItemCodeBadReturn , tvRtnUomH, tvRtnUomHQty,Type,Serial,
                tvRtnUomL, tvRtnUomLQty, tvAdjUomH, tvAdjUomHQty, tvAdjUomL, tvAdjUomLQty,
                tvLoUomH, tvLoUomHQty, tvLoUoML, tvLoUomLQty, tvExcessQty,tvTransType;

        RelativeLayout relParent;
        LinearLayout ll_bottom_section;

        public ViewHolderItem(@org.checkerframework.checker.nullness.qual.NonNull View itemView, Context context) {
            super(itemView);

            Serial= itemView.findViewById(R.id.tv_serial_loadin_details_adapter);
            Type= itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvItemNameBadReturn = itemView.findViewById(R.id.tv_item_name_transfer_out_adapter);
            tvItemCodeBadReturn= itemView.findViewById(R.id.tv_item_code_transfer_out_adapter);
            tvRtnUomH= itemView.findViewById(R.id.tv_cs_transfer_out_adapter);
            tvRtnUomHQty= itemView.findViewById(R.id.tv_cs_qty_transfer_out_adapter);
            tvRtnUomL= itemView.findViewById(R.id.tv_pc_currnt_transfer_out_adapter);
            tvRtnUomLQty= itemView.findViewById(R.id.tv_pc_currnt_qty_transfer_out_adapter);
            tvAdjUomH= itemView.findViewById(R.id.tv_cs_trn_transfer_out_adapter);
            tvAdjUomHQty= itemView.findViewById(R.id.tv_cs_trn_qty_transfer_out_adapter);
            tvAdjUomL= itemView.findViewById(R.id.tv_pc_trn_transfer_out_adapter);
            tvAdjUomLQty= itemView.findViewById(R.id.tv_pc_trn_qty_transfer_out_adapter);
            tvLoUomH= itemView.findViewById(R.id.tv_cs_bal_transfer_out_adapter);
            tvLoUomHQty= itemView.findViewById(R.id.tv_cs_bal_qty_transfer_out_adapter);
            tvLoUoML= itemView.findViewById(R.id.tv_pc_bal_transfer_out_adapter);
            tvLoUomLQty= itemView.findViewById(R.id.tv_pc_bal_qty_transfer_out_adapter);
            relParent= itemView.findViewById(R.id.rl_transfer_out_adapter_parent);
            tvTransType = itemView.findViewById(R.id.tv_StatusData);
            ll_bottom_section = itemView.findViewById(R.id.ll_bottom_section);

            tvItemCodeBadReturn.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvItemNameBadReturn.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            tvRtnUomHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvAdjUomHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLoUomHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvRtnUomLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvAdjUomLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLoUomLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));


        }


    }
    public void updateList(ArrayList<PartiallyDeliveredDetailArrayList> list){
        item_list = list;
        notifyDataSetChanged();
    }

    public interface BadReturnDetailAdapterListener {
        void OpenPopup(int pos ,int index);
    }
}
