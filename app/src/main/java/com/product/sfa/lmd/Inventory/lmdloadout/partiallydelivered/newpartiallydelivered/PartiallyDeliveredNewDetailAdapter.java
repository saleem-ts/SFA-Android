package com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.newpartiallydelivered;

import android.annotation.SuppressLint;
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
import com.product.sfa.lmd.Inventory.lmdloadout.notdelivered.LoadOutReasonListener;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.newpartiallydelivered.batchnew.PartiallyDeliveredBatchNewActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.newpartiallydelivered.serailnew.PartiallyDeliveredSerialNewActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.partiallydelivereddetail.PartiallyDeliveredDetailActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.partiallydelivereddetail.PartiallyDeliveredDetailAdapter;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.partiallydelivereddetail.PartiallyDeliveredDetailArrayList;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.partiallydelivereddetail.batch.PartiallyDeliveredBatchActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.partiallydelivereddetail.serial.PartiallyDeliveredSerialActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;

import java.util.ArrayList;
import java.util.Locale;

public class PartiallyDeliveredNewDetailAdapter extends  RecyclerView.Adapter<PartiallyDeliveredNewDetailAdapter.ViewHolderItem> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private Context cContext;
    private ArrayList<PartiallyDeliveredDetailArrayList> item_list;
    PartiallyDeliveredDetailAdapter.PartialDeliveryDetailAdapterListener listener;
    String dspID;
    LoadOutReasonListener listener_two;
    LanguageManager languageManager;

    public PartiallyDeliveredNewDetailAdapter(Context cContext, ArrayList<PartiallyDeliveredDetailArrayList> item_list, String dspID){  //,String allItem
        this.cContext = cContext;
        this.item_list = item_list;
        this.dspID = dspID;
        listener = (PartiallyDeliveredDetailAdapter.PartialDeliveryDetailAdapterListener) cContext;
        this.listener_two = (LoadOutReasonListener) cContext;
        languageManager= new LanguageManager(cContext);

    }
    @NonNull
    @Override
    public PartiallyDeliveredNewDetailAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.new_partially_delivered_detail_adapter_new, parent, false);
        return new PartiallyDeliveredNewDetailAdapter.ViewHolderItem(view, cContext);
    }
    public long getItemId(int position) {
        return super.getItemId(position);
    }
    @Override
    public void onBindViewHolder(@SuppressLint("RecyclerView") @NonNull PartiallyDeliveredNewDetailAdapter.ViewHolderItem holder, @SuppressLint("RecyclerView") int position) {
        try{
            ItemsUOMTableAdapter.init(cContext);
            ReasonTableAdapter.init(cContext);
            final PartiallyDeliveredDetailArrayList model = item_list.get(position);
            if(model.getSpec().equals("S")){
                holder.Serial.setVisibility(View.VISIBLE);
                holder.Batch.setVisibility(View.GONE);
            }
            else if(model.getSpec().equals("Y")){
                holder.Batch.setVisibility(View.VISIBLE);
                holder.Serial.setVisibility(View.GONE);
            }
            else {
                holder.Serial.setVisibility(View.GONE);
                holder.Batch.setVisibility(View.GONE);
            }
            if ((Double.parseDouble(model.getCsadj_qty())) > 0 || (Double.parseDouble(model.getPcadj_qty())) > 0) {
                holder.ll_bottom_section.setBackgroundResource(R.drawable.red_inv_revnfrm_approval);
            } else {
                holder.ll_bottom_section.setBackgroundResource(R.drawable.ash_inv_recnfrm_approval);
            }

            holder.item_name.setText(model.getItem_name());
            holder.code.setText(model.getItemCode());
            holder.tvTransType.setText(model.getDsd_TransType());

            holder.tvLiHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDsd_CaseUom()));

            holder.tvLiLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDsd_PieceUom()));

            holder.tvAdjHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDsd_AdjustedCaseUom()));

            holder.tvAdjLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDsd_AdjustedPieceUom()));

            holder.tvLoHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDsd_FinalCaseUom()));

            holder.tvLoLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDsd_FinalPieceUom()));

            String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0);

            if (model.getWeighingItem().equals("Y")){
                holder.tvLiHQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",Double.parseDouble(model.getDsd_CaseQty())));
                holder.tvLiLQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",Double.parseDouble(model.getDsd_PieceQty())));
                holder.tvAdjHQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",Double.parseDouble(model.getCsadj_qty())));
                holder.tvAdjLQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",Double.parseDouble(model.getPcadj_qty())));
                holder.tvLoHQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",Double.parseDouble(model.getCsfin_qty())));
                holder.tvLoLQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",Double.parseDouble(model.getPcfin_qty())));
            }
            else{
                holder.tvLiHQty.setText(model.getDsd_CaseQty());
                holder.tvLiLQty.setText(model.getDsd_PieceQty());
                holder.tvAdjHQty.setText(model.getCsadj_qty());
                holder.tvAdjLQty.setText(model.getPcadj_qty());
                holder.tvLoHQty.setText(model.getCsfin_qty());
                holder.tvLoLQty.setText(model.getPcfin_qty());
            }

            if(model.getDsd_CaseQty().equals("0")){
                holder.tvLiHUom.setText("-");
            }
            if(model.getDsd_PieceQty().equals("0")){
                holder.tvLiLUom.setText("-");
            }

            if(model.getCsadj_qty().equals("0")){
                holder.tvAdjHUom.setText("-");
            }
            if(model.getPcadj_qty().equals("0")){
                holder.tvAdjLUom.setText("-");
            }

            if(model.getCsfin_qty().equals("0")){
                holder.tvLoHUom.setText("-");
            }
            if(model.getPcfin_qty().equals("0")){
                holder.tvLoLUom.setText("-");
            }
//            holder.tvReason.setText( cContext.getResources().getString(R.string.Reason)  +   model.getUserReasonId());
            if (languageManager.getLang().equals("en"))
                holder.tvReason.setText( ReasonTableAdapter.getSingleReasonName(model.getApprovalReasonNew()));
            else
                holder.tvReason.setText( ReasonTableAdapter.getSingleArabicReasonName(model.getApprovalReasonNew()));
            holder.llReason.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener_two.SerialData(Integer.valueOf(model.getIndex()), model.getApprovalReasonNew());
                }
            });
            holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getSpec().equals("Y")){
                        if (LoginSharedPref.getRotLoadOutEdit().equals("Y")) {
                            Intent intent = new Intent(cContext, PartiallyDeliveredBatchNewActivity.class);
                            intent.putExtra("ItemId", model.getItemId());
                            intent.putExtra("ItemCode", model.getItemCode());
                            intent.putExtra("ItemName", model.getItem_name());
                            intent.putExtra("ItemDesc", model.getPrd_Desc());
                            intent.putExtra("Type", model.getDsd_TransType());
                            intent.putExtra("Location", model.getLocationName());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", dspID);
                            intent.putExtra("weighingItem", model.getWeighingItem());
                            intent.putExtra("status", model.getStatus());
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reqUom", model.getDsd_CaseUom());
                            intent.putExtra("reqQty", model.getDsd_CaseQty());
                            intent.putExtra("reqLowerUom", model.getDsd_PieceUom());
                            intent.putExtra("reqLowerQty", model.getDsd_PieceQty());
                            intent.putExtra("reason", model.getReasonId());
                            intent.putExtra("TransType", model.getDsd_TransType());
                            ((PartiallyDeliveredNewDetailActivity) cContext).startActivityForResult(intent, 1);
                        }
                    }else if (model.getSpec().equals("S")) {
                        if (LoginSharedPref.getRotLoadOutEdit().equals("Y")) {
                            Intent intent = new Intent(cContext, PartiallyDeliveredSerialNewActivity.class);
                            intent.putExtra("ItemId", model.getItemId());
                            intent.putExtra("ItemCode", model.getItemCode());
                            intent.putExtra("ItemName", model.getItem_name());
                            intent.putExtra("ItemDesc", model.getPrd_Desc());
                            intent.putExtra("Type", model.getDsd_TransType());
                            intent.putExtra("Location", model.getLocationName());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", dspID);
                            intent.putExtra("weighingItem", "N");
                            intent.putExtra("status", model.getStatus());
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reason", model.getReasonId());
                            intent.putExtra("sysHigherUom", model.getDsd_CaseUom());
                            intent.putExtra("sysHigherQty", model.getDsd_CaseQty());
                            intent.putExtra("sysLowerUom", model.getDsd_PieceUom());
                            intent.putExtra("sysLowerQty", model.getDsd_PieceQty());
                            intent.putExtra("TransType", model.getDsd_TransType());

                            ((PartiallyDeliveredNewDetailActivity) cContext).startActivityForResult(intent, 1);
                        }
                    }

                    else if( model.getSpec().equals("N")) {
                        if(LoginSharedPref.getRotLoadOutEdit().equals("Y"))
                        {
                            listener.OpenPopup(position, Integer.parseInt(model.getIndex()));
                        }
                    }
                }
            });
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
        TextView item_name,item_code,Type,Serial,Batch;
        TextView tvLiHQty,tvLiHUom,tvLiLQty,tvLiLUom,tvAdjHQty,tvAdjHUom,tvAdjLQty,tvAdjLUom,tvLoHQty,
                tvLoHUom,tvLoLQty,tvLoLUom, tvExcessQty, tvLocation,code, tvReason,tv_reason,tvTransType;

        RelativeLayout rlItemParentLayout,llReason;

        LinearLayout ll_bottom_section;

        public ViewHolderItem(@org.checkerframework.checker.nullness.qual.NonNull View itemView, Context context) {
            super(itemView);
            try{
                item_name = itemView.findViewById(R.id.tv_item_name_load_in_details_adapter);
                tv_reason = itemView.findViewById(R.id.tv_reason);
                llReason = itemView.findViewById(R.id.ll_reason);
                code = itemView.findViewById(R.id.tv_item_code);
                Batch= itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
                Serial= itemView.findViewById(R.id.tv_serial_loadin_details_adapter);
                Type= itemView.findViewById(R.id.tv_batch_loadin_details_adapter);
                tvLiHQty = itemView.findViewById(R.id.tv_cs_sys_load_in_details_adapter);
                tvLiHUom = itemView.findViewById(R.id.tv_cs_load_in_details_adapter);
                tvLiLQty = itemView.findViewById(R.id.tv_pc_qty_load_in_details_adapter);
                tvLiLUom = itemView.findViewById(R.id.tv_pc_load_in_details_adapter);
                tvAdjHQty = itemView.findViewById(R.id.tv_higher_adj_qty_load_in_details_adapter);
                tvAdjHUom = itemView.findViewById(R.id.tv_higher_adj_load_in_details_adapter);
                tvAdjLQty = itemView.findViewById(R.id.tv_lower_adj_qty_load_in_details_adapter);
                tvAdjLUom = itemView.findViewById(R.id.tv_lower_adj_load_in_details_adapter);
                tvLoHQty = itemView.findViewById(R.id.tv_higher_li_qty_load_in_details_adapter);
                tvLoHUom = itemView.findViewById(R.id.tv_higher_li_load_in_details_adapter);
                tvLoLQty = itemView.findViewById(R.id.tv_lower_Li_qty_load_in_details_adapter);
                tvLoLUom = itemView.findViewById(R.id.tv_lower_Li_load_in_details_adapter);
                tvLoLUom = itemView.findViewById(R.id.tv_lower_Li_load_in_details_adapter);
//                tvLocation = itemView.findViewById(R.id.tv_item_type);
                tvReason = itemView.findViewById(R.id.tv_ReasonData);
                tvTransType = itemView.findViewById(R.id.tv_trans_type_invoice_summary_adapter);
                // tvExcessQty = itemView.findViewById(R.id.tvExcessQty);

                rlItemParentLayout = itemView.findViewById(R.id.lin_item_list);
                ll_bottom_section = itemView.findViewById(R.id.ll_bottom_section);

                code.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
                item_name.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
                tvLiHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
                tvLiLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
                tvAdjHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
                tvAdjLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
                tvLoHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
                tvLoLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));

            } catch (Exception ex) {
                ex.printStackTrace();
            }



        }


    }

    public void updateList(ArrayList<PartiallyDeliveredDetailArrayList> list){
        item_list = list;
        notifyDataSetChanged();

    }


    public interface PartialDeliveryDetailAdapterListener {
        void OpenPopup(int pos ,int index);
    }
}
