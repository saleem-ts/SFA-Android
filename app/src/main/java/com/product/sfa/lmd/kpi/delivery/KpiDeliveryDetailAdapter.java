package com.product.sfa.lmd.kpi.delivery;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.lmd.action_history.AHDelivery.batch.AHDeliveryBatchActivity;
import com.product.sfa.lmd.action_history.AHDelivery.serial.AHDeliverySerialActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.DeliveryDetailsDataModel;

import net.cachapa.expandablelayout.ExpandableLayout;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class KpiDeliveryDetailAdapter extends  RecyclerView.Adapter<KpiDeliveryDetailAdapter.ViewHolderItem> implements CustomAlertDialog.OnAlertButtonClickListeners {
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
    private ArrayList<DeliveryDetailsDataModel> item_list;
    private ExpandableLayout expandableLayout;

    public KpiDeliveryDetailAdapter(Context cContext, ArrayList<DeliveryDetailsDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;

    }

    public KpiDeliveryDetailAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_kpi_delivery_detail, parent, false);
        return new KpiDeliveryDetailAdapter.ViewHolderItem(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(KpiDeliveryDetailAdapter.@NonNull ViewHolderItem holder, int position) {
        try{

        final DeliveryDetailsDataModel model = item_list.get(position);

        holder.item_name.setText(model.getItm_name());
        holder.tvItemCode.setText(model.getItemCode());
        holder.tvLiHQty.setText(model.getHQty());
        holder.tvliHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getHUOM()));
        if(model.getLQty().equals("0.000") || model.getLQty().equals("0")){
            holder.tvLiLQty.setVisibility(View.INVISIBLE);
            holder.tvAdjLQty.setVisibility(View.INVISIBLE);
            holder.tvFinLQty.setVisibility(View.INVISIBLE);
        }
        else {
            holder.tvLiLQty.setVisibility(View.VISIBLE);
            holder.tvAdjLQty.setVisibility(View.VISIBLE);
            holder.tvFinLQty.setVisibility(View.VISIBLE);
        }
        holder.tvLiLQty.setText(model.getLQty());
        holder.tvliLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getLUOM()));

        if(model.getHQty().equals("0")){
            holder.tvliHUom.setText("-");
        }

        if(model.getLQty().equals("0")){
            holder.tvliLUom.setText("-");
        }


        holder.tvAdjHQty.setText(model.getAdjHQty());
        holder.tvadjHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getAdjHUOM()));
        holder.tvAdjLQty.setText(model.getAdjLQty());
        holder.tvadjLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getAdjLUOM()));

        if(model.getAdjHQty().equals("0")){
            holder.tvadjHUom.setText("-");
        }

        if(model.getAdjLQty().equals("0")){
            holder.tvadjLUom.setText("-");
        }


        holder.tvFinHQty.setText(model.getFinalHQty());
        holder.tvfinHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getFinalHUOM()));
        holder.tvFinLQty.setText(model.getFinalLQty());
        holder.tvfinLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getFinalLUOM()));

        if(model.getFinalHQty().equals("0")){
            holder.tvfinHUom.setText("-");
        }

        if(model.getFinalLQty().equals("0")){
            holder.tvfinLUom.setText("-");
        }

        holder.tvType.setText(model.getTrans_type());
//        Double total = Double.parseDouble(model.getLineTotal());
//        double lineTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(model.getFinalHQty()) * Double.parseDouble(model.getHigherPrice())) +
//                (Double.parseDouble(model.getFinalLQty()) * Double.parseDouble(model.getLowerPrice()))) + "");
        holder.tvLineTotal.setText(model.getLineTotal());
//        holder.tvVat.setText(String.format("%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getPrice())));
        if (model.getSpec().equals("Y")) {

            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setText(cContext.getResources().getString(R.string.batch));
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));

        }
        else if(model.getSpec().equals("S")){
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setText(cContext.getResources().getString(R.string.serial));
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
        }
        else {

            holder.tvBatch.setVisibility(View.GONE);

        }
        holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                if(LoginSharedPref.getIsloadinedit().equals("Y")){
                    if (model.getSpec().equals("Y")) {
                        Intent intent = new Intent(cContext, AHDeliveryBatchActivity.class);
                        intent.putExtra("ItemId", model.getItem_id());
                        intent.putExtra("ItemCode", model.getItemCode());
                        intent.putExtra("ItemName", model.getItm_name());
//                        intent.putExtra("ItemNameArabic", model.getPrd_NameArabic());
//                        intent.putExtra("ItemDesc", model.getPrd_Name());
//                        intent.putExtra("Type", "SL");
//                        intent.putExtra("Location", "");
//                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId",model.getDsd_dsp_ID());
//                        intent.putExtra("weighingItem","");
//                        intent.putExtra("status", model.getStatus());
//                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reqUom", model.getFinalHUOM());
                        intent.putExtra("reqLowerUom", model.getFinalLUOM());
                        intent.putExtra("reqLowerQty", model.getFinalLQty());
                        intent.putExtra("reqQty", model.getFinalHQty());
                        intent.putExtra("weighing", model.getWeighingItem());
                        intent.putExtra("frompage", "kpi");


                        ((KpiDeliveryDetailActivity) cContext).startActivityForResult(intent, 1);
                    }
                    else if(model.getSpec().equals("S")) {
                        Intent intent = new Intent(cContext, AHDeliverySerialActivity.class);
                        intent.putExtra("ItemId", model.getItem_id());
                        intent.putExtra("ItemCode", model.getItemCode());
                        intent.putExtra("ItemName", model.getItm_name());
//                        intent.putExtra("ItemNameArabic", model.getPrd_NameArabic());
//                        intent.putExtra("ItemDesc", model.getPrd_Name());
//                        intent.putExtra("Type", "SL");
//                        intent.putExtra("Location", "");
//                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId",model.getDsd_dsp_ID());
//                        intent.putExtra("weighingItem","");
//                        intent.putExtra("status", model.getStatus());
//                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reqUom", model.getFinalHUOM());
                        intent.putExtra("reqLowerUom", model.getFinalLUOM());
                        intent.putExtra("reqLowerQty", model.getFinalLQty());
                        intent.putExtra("reqQty", model.getFinalHQty());
                        intent.putExtra("frompage", "kpi");

                        ((KpiDeliveryDetailActivity) cContext).startActivityForResult(intent, 1);
//                    }
//                    else {
//                        listener.OpenPopup(position, Integer.parseInt(model.getIndex()));
//                    }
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


    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView item_name,tvLineTotal,tvType,tvItemCode,tvBatch;
        RelativeLayout rlItemParentLayout;
        TextView tvLiHQty,tvLiLQty,tvAdjHQty,tvAdjLQty,tvFinHQty,tvFinLQty,tvliHUom,tvliLUom,tvadjHUom,tvadjLUom,tvfinHUom,tvfinLUom;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);
            item_name = itemView.findViewById(R.id.tv_item_name_load_in_details_adapter);
            tvBatch = itemView.findViewById(R.id.tv_batch_loadin_details_adapter);
            tvLineTotal = itemView.findViewById(R.id.tv_line_total_dispatch_detail);
            tvLiHQty = itemView.findViewById(R.id.tv_cs_sys_load_in_details_adapter);
            tvLiLQty = itemView.findViewById(R.id.tv_pc_qty_load_in_details_adapter);
            tvAdjHQty = itemView.findViewById(R.id.tv_higher_adj_qty_load_in_details_adapter);
            tvAdjLQty = itemView.findViewById(R.id.tv_lower_adj_qty_load_in_details_adapter);
            tvFinHQty = itemView.findViewById(R.id.tv_higher_li_qty_load_in_details_adapter);
            tvFinLQty = itemView.findViewById(R.id.tv_lower_Li_qty_load_in_details_adapter);
            tvType = itemView.findViewById(R.id.tv_trans_type_load_in_details_adapter);
            tvliHUom = itemView.findViewById(R.id.tv_cs_load_in_details_adapter);
            tvliLUom = itemView.findViewById(R.id.tv_pc_load_in_details_adapter);

            tvadjHUom = itemView.findViewById(R.id.tv_higher_adj_load_in_details_adapter);
            tvadjLUom = itemView.findViewById(R.id.tv_lower_adj_load_in_details_adapter);

            tvfinHUom = itemView.findViewById(R.id.tv_higher_li_load_in_details_adapter);
            tvfinLUom = itemView.findViewById(R.id.tv_lower_Li_load_in_details_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_loadin_details_adapter);
            rlItemParentLayout = itemView.findViewById(R.id.rl_load_in_details);
//            tvHold = itemView.findViewById(R.id.tv_del_hold_delivery_detail_history_adapter);
        }


    }

    public void updateList(ArrayList<DeliveryDetailsDataModel> list) {
        item_list = list;
        notifyDataSetChanged();

    }
}
