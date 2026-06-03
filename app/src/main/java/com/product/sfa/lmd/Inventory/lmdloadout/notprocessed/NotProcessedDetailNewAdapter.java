package com.product.sfa.lmd.Inventory.lmdloadout.notprocessed;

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
import com.product.sfa.lmd.Inventory.lmdloadout.notdelivered.LoadInItemsArrayList;
import com.product.sfa.lmd.Inventory.lmdloadout.notprocessed.batch.NotProcessedBatchActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.notprocessed.batch.NotProcessedBatchNewActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.notprocessed.serial.NPLoadouterialActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.notprocessed.serial.NotProcessedSerialNewActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class NotProcessedDetailNewAdapter extends RecyclerView.Adapter<NotProcessedDetailNewAdapter.ViewHolderItem> implements CustomAlertDialog.OnAlertButtonClickListeners {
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
    NotProcessedDetailNewAdapter.NotProcessedDetailListener listener;
    LoadOutReasonNPListener listener_two;
    LanguageManager languageManager;

    public NotProcessedDetailNewAdapter(Context cContext, ArrayList<LoadInItemsArrayList> item_list){
        this.cContext = cContext;
        this.item_list = item_list;
        ItemsUOMTableAdapter.init(cContext);
        listener = (NotProcessedDetailNewAdapter.NotProcessedDetailListener) cContext;
        listener_two = (LoadOutReasonNPListener) cContext;
        languageManager=new LanguageManager(cContext);

    }
    public NotProcessedDetailNewAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        // view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_note_processed, parent, false);
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_not_processed_new, parent, false);
        return new NotProcessedDetailNewAdapter.ViewHolderItem(view, cContext);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(NotProcessedDetailNewAdapter.@NonNull ViewHolderItem holder, int position) {
        try{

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
            if ((Double.parseDouble(model.getCsadj_qty())) > 0 || (Double.parseDouble(model.getPcadj_qty())) > 0) {
                holder.ll_bottom_section.setBackgroundResource(R.drawable.red_inventory_loadout_detail);
            } else {
                holder.ll_bottom_section.setBackgroundResource(R.drawable.ash_inventory_loadout_detail);
            }
//            holder.item_name.setText(model.getPrd_Desc());
            holder.item_code.setText(model.getItem_name());
            holder.code.setText(model.getItemCode());
            holder.tvTransType.setText(model.getDsd_TransType());


            holder.tvLiHQty.setText(model.getDsd_CaseQty());
//            holder.tvLocation.setText(model.getLocationName());
            holder.tvLiHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDsd_CaseUom()));
            holder.tvLiLQty.setText(model.getDsd_PieceQty());
            holder.tvLiLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDsd_PieceUom()));
            holder.tvAdjHQty.setText(model.getCsadj_qty());
            holder.tvAdjHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDsd_AdjustedCaseUom()));
            holder.tvAdjLQty.setText(model.getPcadj_qty());
            holder.tvAdjLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDsd_AdjustedPieceUom()));
            holder.tvLoHQty.setText(model.getCsfin_qty());
            holder.tvLoHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDsd_FinalCaseUom()));
            holder.tvLoLQty.setText(model.getPcfin_qty());
            holder.tvLoLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDsd_FinalPieceUom()));
            if(model.getUserReasonNew().equals("")){
                holder.tvReason.setText((R.string.Add_reason));
            }
            else {
                if (languageManager.getLang().equals("en")) {
                    holder.tvReason.setText(ReasonTableAdapter.getSingleReasonName(model.getUserReasonNew()));
                } else if (languageManager.getLang().equals("ar")) {
                    holder.tvReason.setText(ReasonTableAdapter.getSingleArabicReasonName(model.getUserReasonNew()));
                }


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
//        if (String.valueOf(ItemsTableAdapter.IsItemExistsInDb(model.getItemId())).equals("0")) {
//            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#F4F5DB"));
//        }
////        else if((!(model.getDsd_FinalCaseUom().equals("0"))) && String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(model.getDsd_FinalCaseUom(),model.getItemId())).equals("0") || ((!(model.getDsd_FinalPieceUom().equals("0"))) && String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(model.getDsd_FinalPieceUom(),model.getItemId())).equals("0"))){
////            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#F4F5DB"));
////        }
//
//        else if ((Double.parseDouble(model.getPcadj_qty())) > 0 || (Double.parseDouble(model.getCsadj_qty())) > 0) {
//            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ead0d0"));
//        }
////
//        else {
//            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#f4f4f4"));
//        }

//        holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (position==0){
//                    Intent intent = new Intent(cContext, NotProcessedBatchActivity.class);
//                    intent.putExtra("ItemCode",model.getItemCode());
//                    intent.putExtra("ItemName",model.getItem_name());
//                    cContext.startActivity(intent);
//                }else if (position==1){
//                    Intent intent = new Intent(cContext, NotProcessedSerialActivity.class);
//                    intent.putExtra("ItemCode",model.getItemCode());
//                    intent.putExtra("ItemName",model.getItem_name());
//                    cContext.startActivity(intent);
//                }
//                else if (position==2||position>=2) {
//                    if (LoginSharedPref.getRotLoadOutEdit().equals("Y")) {
//                        listener.OpenPopup(position, Integer.parseInt(model.getIndex()));
//                    }
//                }
//            }
//        });
            holder.llReason.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener_two.SerialData(Integer.valueOf(model.getIndex()));
                }
            });
            holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getSpec().equals("Y")){
                        if (LoginSharedPref.getRotLoadOutEdit().equals("Y")) {
                            Intent intent = new Intent(cContext, NotProcessedBatchNewActivity.class);
                            intent.putExtra("ItemId", model.getItemId());
                            intent.putExtra("ItemCode", model.getItemCode());
                            intent.putExtra("ItemName", model.getItem_name());
                            intent.putExtra("ItemDesc", model.getPrd_Desc());
                            intent.putExtra("Type", model.getDsd_TransType());
                            intent.putExtra("Location", model.getLocationName());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", model.getDspId());
                            intent.putExtra("weighingItem", model.getWeighingItem());
                            intent.putExtra("status", model.getStatus());
                            intent.putExtra("lineNumber", model.getLineNumber());
                            intent.putExtra("sysHigherQty", model.getDsd_CaseQty());
                            intent.putExtra("sysLowerQty", model.getDsd_PieceQty());
                            intent.putExtra("sysLowerUom", model.getDsd_PieceUom());
                            intent.putExtra("sysHigherUom", model.getDsd_CaseUom());
                            intent.putExtra("reqUom", model.getDsd_FinalCaseUom());
                            intent.putExtra("reqQty", model.getCsfin_qty());
                            intent.putExtra("reqQty", model.getCsfin_qty());
                            intent.putExtra("page", "NP");
                            intent.putExtra("reason", model.getReasonId());
                            intent.putExtra("WeighingItem", model.getWeighingItem());
                            ((NotProcessedDetailNewActivity) cContext).startActivityForResult(intent, 1);
                        }
                        // cContext.startActivity(intent);
                    }else if(model.getSpec().equals("S")){
                        if (LoginSharedPref.getRotLoadOutEdit().equals("Y")) {
                            Intent intent = new Intent(cContext, NotProcessedSerialNewActivity.class);
                            intent.putExtra("ItemCode", model.getItemCode());
                            intent.putExtra("ItemName", model.getItem_name());
                            intent.putExtra("ItemDesc", model.getPrd_Desc());
                            intent.putExtra("Location", model.getLocationName());
                            intent.putExtra("type", model.getDsd_TransType());
                            intent.putExtra("ItemId", model.getItemId());
                            intent.putExtra("sysHigherQty", model.getDsd_CaseQty());
                            intent.putExtra("sysLowerQty", model.getDsd_PieceQty());
                            intent.putExtra("sysLowerUom", model.getDsd_PieceUom());
                            intent.putExtra("sysHigherUom", model.getDsd_CaseUom());
//                    intent.putExtra("liQty",model.getDsd_FinalPieceUom());
//                    intent.putExtra("liUom",model.getDsd_FinalCaseUom());
                            intent.putExtra("Index", String.valueOf(position));
                            intent.putExtra("dspId", model.getDspId());
                            intent.putExtra("status", model.getStatus());
                            intent.putExtra("lineNumber", model.getLineNumber());
                            intent.putExtra("transType", model.getDsd_TransType());
                            intent.putExtra("reasonId", model.getReasonId());
                            ((NotProcessedDetailNewActivity) cContext).startActivityForResult(intent, 1);
                            //  cContext.startActivity(intent);
                        }
                    }
                    else if(model.getSpec().equals("N") ){
                        if (LoginSharedPref.getRotLoadOutEdit().equals("Y")) {
                            listener.OpenPopup(position, Integer.parseInt(model.getIndex()));
                        }

                    }

                }
            });
            // holder.tvExcessQty.setText("(" + model.getExcessQty() + ") " + RouteItemsSelUOMTableAdapter.getMinUom(model.getItemId()));

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage,cContext.getResources().getString(R.string.ok), "", "", "");
        }}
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

    public static class ViewHolderItem extends RecyclerView.ViewHolder{
        TextView item_name,item_code,Type,Serial,code,batch;
        TextView tvLiHQty,tvLiHUom,tvLiLQty,tvLiLUom,tvAdjHQty,tvAdjHUom,tvAdjLQty,tvAdjLUom,tvLoHQty,
                tvLoHUom,tvLoLQty,tvLoLUom, tvTransType, tvType,tvReason;

        RelativeLayout rlItemParentLayout;
        LinearLayout llReason,ll_bottom_section;

        public ViewHolderItem(@NonNull View itemView, Context context) {
            super(itemView);

            item_code = itemView.findViewById(R.id.tv_item_name_load_in_details_adapter);
            code = itemView.findViewById(R.id.tv_item_code);
            batch= itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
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
//            tvLocation = itemView.findViewById(R.id.tv_item_type);
            tvType = itemView.findViewById(R.id.tv_trans_type_load_in_details_adapter);
            tvReason = itemView.findViewById(R.id.tv_reason);
            llReason = itemView.findViewById(R.id.rl_add_reason);
            tvTransType = itemView.findViewById(R.id.tv_trans_type_invoice_summary_adapter);

            rlItemParentLayout = itemView.findViewById(R.id.lin_item_list);
            ll_bottom_section = itemView.findViewById(R.id.ll_bottom_section);


            item_code.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvLiHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLiLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvAdjHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvAdjLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLoHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLoLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));


        }


    }

    public void updateList(ArrayList<LoadInItemsArrayList> list){
        item_list = list;
        notifyDataSetChanged();

    }
    public interface NotProcessedDetailListener {
        void OpenPopup(int pos ,int index);
    }
}
