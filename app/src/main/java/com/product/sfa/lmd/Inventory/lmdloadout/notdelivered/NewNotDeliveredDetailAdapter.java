package com.product.sfa.lmd.Inventory.lmdloadout.notdelivered;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.lmd.Inventory.lmdloadout.notdelivered.Batch.NotDeliveredBatchActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.notdelivered.Batch.NotDeliveredBatchNewActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.notdelivered.Serial.NewNotDeliveredSerialActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.notdelivered.Serial.NotDeliveredSerialActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;

import net.cachapa.expandablelayout.ExpandableLayout;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class NewNotDeliveredDetailAdapter extends RecyclerView.Adapter<NewNotDeliveredDetailAdapter.ViewHolderItem> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private static final String TAG = "RecyclerViewAdapter";
    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }

    View view;
    private Context cContext;
    private ArrayList<LoadInItemsArrayList> item_list;
    private ExpandableLayout expandableLayout;
    Boolean isTextEdit = false;
    Boolean runOneTime = false;
    NotDeliveredListener listener;
    LoadOutReasonListener listener_two;
    LanguageManager languageManager;

    public NewNotDeliveredDetailAdapter(Context cContext, ArrayList<LoadInItemsArrayList> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.listener_two = (LoadOutReasonListener) cContext;
        ItemsUOMTableAdapter.init(cContext);
        listener = (NotDeliveredListener) cContext;
        languageManager = new LanguageManager(cContext);

    }
    @Override
    public NewNotDeliveredDetailAdapter.ViewHolderItem onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_not_delivered_new, parent, false);
        return new NewNotDeliveredDetailAdapter.ViewHolderItem(view, cContext);
    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(NewNotDeliveredDetailAdapter.@NonNull ViewHolderItem holder, int position) {
//        try{

        final LoadInItemsArrayList model = item_list.get(position);
        if(model.getSpec().equals("S")){
            holder.Serial.setVisibility(View.VISIBLE);
            holder.batch.setVisibility(View.GONE);
        }
        else if(model.getSpec().equals("Y")){
            holder.batch.setVisibility(View.VISIBLE);
            holder.Serial.setVisibility(View.GONE);
        }
        else {
            holder.Serial.setVisibility(View.GONE);
            holder.batch.setVisibility(View.GONE);
        }
        holder.item_name.setText(model.getItem_name());
//        holder.item_code.setText(model.getItem_name());
        holder.tv_item_code.setText(model.getItemCode());
        holder.tvTransType.setText(model.getDsd_TransType());
        if(model.getWeighingItem().equals("Y")){
            if ((Double.parseDouble(model.getCsadj_qty())) > 0 || (Double.parseDouble(model.getPcadj_qty())) > 0) {
        holder.ll_bottom_section.setBackgroundResource(R.drawable.ndrectred);
            } else {
        holder.ll_bottom_section.setBackgroundResource(R.drawable.greyrect);
            }

        }else{
            if ((Integer.parseInt(model.getCsadj_qty())) > 0 || (Integer.parseInt(model.getPcadj_qty())) > 0) {
                holder.ll_bottom_section.setBackgroundResource(R.drawable.ndrectred);
            } else {
                holder.ll_bottom_section.setBackgroundResource(R.drawable.greyrect);
            }

        }
     if(model.getWeighingItem().equals("Y"))
     {

         holder.tvLiHQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getDsd_CaseQty())));
         holder.tvAdjHQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getCsadj_qty())));
         holder.tvLoHQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getCsfin_qty())));

     }else{
         holder.tvLiHQty.setText(model.getDsd_CaseQty());
         holder.tvAdjHQty.setText(model.getCsadj_qty());
         holder.tvLoHQty.setText(model.getCsfin_qty());

     }
            holder.tvLiLQty.setText(model.getDsd_PieceQty());
            holder.tvAdjLQty.setText(model.getPcadj_qty());
            holder.tvLoLQty.setText(model.getPcfin_qty());
            holder.tvLiHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDsd_CaseUom()));
        holder.tvLiLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDsd_PieceUom()));
        holder.tvAdjHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDsd_AdjustedCaseUom()));
        holder.tvAdjLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDsd_AdjustedPieceUom()));
        holder.tvLoHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDsd_FinalCaseUom()));
        holder.tvLoLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDsd_FinalPieceUom()));

//        if(model.getUserReasonName().length()>0){
//            holder.tv_reason.setText(model.getUserReasonName());
//        }
//        else {
        if(languageManager.getLang().equals("en")) {
            holder.tv_reason.setText(ReasonTableAdapter.getSingleReasonName(model.getUserReasonNew()));
        }else{
            holder.tv_reason.setText(ReasonTableAdapter.getSingleArabicReasonName(model.getUserReasonNew()));

        }
//        }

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

        holder.llReason.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener_two.SerialData(Integer.valueOf(model.getIndex()), model.getReasonId());
            }
        });
        holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getSpec().equals("Y")){
                    if (LoginSharedPref.getRotLoadOutEdit().equals("Y")) {
                        Intent intent = new Intent(cContext, NotDeliveredBatchNewActivity.class);
                        intent.putExtra("ItemId", model.getItemId());
                        intent.putExtra("ItemCode", model.getItemCode());
                        intent.putExtra("ItemName", model.getItem_name());
                        intent.putExtra("ItemDesc", model.getPrd_Desc());
                        intent.putExtra("Type", model.getDsd_TransType());
                        intent.putExtra("Location", "");
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId", model.getDspId());
                        intent.putExtra("weighingItem", model.getWeighingItem());
                        intent.putExtra("status", model.getStatus());
                        intent.putExtra("lineNumber", model.getLineNumber());
                        intent.putExtra("reqUom", model.getDsd_FinalCaseUom());
                        intent.putExtra("reqQty", model.getDsd_CaseQty());
                        intent.putExtra("reasonId", model.getReasonId());
                        intent.putExtra("reqLowerUom", model.getDsd_FinalPieceUom());
                        intent.putExtra("reqLowerQty", model.getDsd_PieceQty());
                        intent.putExtra("page", "ND");
                        intent.putExtra("TransType", model.getDsd_TransType());
                        ((NewNotDeliveredDetailActivity) cContext).startActivityForResult(intent, 1);
                    }
                }else if (model.getSpec().equals("S")){
                    if (LoginSharedPref.getRotLoadOutEdit().equals("Y")) {
                        Intent intent = new Intent(cContext, NewNotDeliveredSerialActivity.class);
                        intent.putExtra("ItemId", model.getItemId());
                        intent.putExtra("ItemCode", model.getItemCode());
                        intent.putExtra("ItemName", model.getItem_name());
                        intent.putExtra("ItemDesc", model.getPrd_Desc());
                        intent.putExtra("location","");
                        intent.putExtra("type", model.getDsd_TransType());
                        intent.putExtra("itemId", model.getItemId());
                        intent.putExtra("sysHigherQty", model.getDsd_CaseQty());
                        intent.putExtra("sysLowerQty", model.getDsd_PieceQty());
                        intent.putExtra("sysLowerUom", model.getDsd_PieceUom());
                        intent.putExtra("sysHigherUom", model.getDsd_CaseUom());
                        intent.putExtra("Index", String.valueOf(position));
                        intent.putExtra("dspId", model.getDspId());
                        intent.putExtra("status", model.getStatus());
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("Type", model.getDsd_TransType());
                        intent.putExtra("reasonId", model.getReasonId());
                        intent.putExtra("reqLowerUom", model.getDsd_FinalPieceUom());
                        intent.putExtra("reqLowerQty", model.getDsd_PieceQty());
                        intent.putExtra("TransType", model.getDsd_TransType());

                        ((NewNotDeliveredDetailActivity) cContext).startActivityForResult(intent, 1);
                    }
                }
                else if (model.getSpec().equals("N")){
                    if(LoginSharedPref.getRotLoadOutEdit().equals("Y")) {
                        listener.OpenPopup(position, Integer.parseInt(model.getIndex()));
                    }
                }
            }
        });
//    } catch (Exception ex) {
//        ex.printStackTrace();
//        StackTraceElement element = ex.getStackTrace()[0];
//        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//        String fullMessage = String.valueOf(ex) + "\n" + location;
//        showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage,cContext.getResources().getString(R.string.ok), "", "", "");
//    }
    }

    @Override
    public int getItemViewType(int position) {
        return getViewType();
    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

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

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView item_name,item_code,Type,Serial,batch;
        TextView tvLiHQty,tvLiHUom,tvLiLQty,tvLiLUom,tvAdjHQty,tvAdjHUom,tvAdjLQty,tvAdjLUom,tvLoHQty,
                tvLoHUom,tvLoLQty,tvLoLUom, tvTransType, tvType,tv_item_code,tv_reason;
        LinearLayout llReason,ll_bottom_section;

        RelativeLayout rlItemParentLayout;
        public ViewHolderItem(@NonNull View itemView, Context context) {
            super(itemView);

            llReason = itemView.findViewById(R.id.rl_add_reason);
            tv_reason = itemView.findViewById(R.id.tv_reason);
            item_name = itemView.findViewById(R.id.tv_item_name_load_in_details_adapter);
            tv_item_code = itemView.findViewById(R.id.tv_item_code);
//            item_code = itemView.findViewById(R.id.tv_item_code_loadin_details_adapter);
            Type = itemView.findViewById(R.id.tv_batch_loadin_details_adapter );
            Serial = itemView.findViewById(R.id.tv_serial_loadin_details_adapter);
            batch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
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
            tvTransType = itemView.findViewById(R.id.tv_trans_type_invoice_summary_adapter);
            //  tvExcessQty = itemView.findViewById(R.id.tvExcessQty);
            ll_bottom_section = itemView.findViewById(R.id.ll_bottom_section);

            rlItemParentLayout = itemView.findViewById(R.id.lin_item_list);


//            item_code.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            item_name.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            tvLiHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLiLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvAdjHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvAdjLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLoHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLoLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));

        }
    }
    public void updateList(ArrayList<LoadInItemsArrayList> list) {
        item_list = list;
        notifyDataSetChanged();
    }

    public interface NotDeliveredListener {
        void OpenPopup(int pos ,int index);
    }
}
