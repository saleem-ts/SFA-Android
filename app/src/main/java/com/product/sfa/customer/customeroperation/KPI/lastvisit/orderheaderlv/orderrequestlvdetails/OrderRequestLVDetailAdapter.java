package com.product.sfa.customer.customeroperation.KPI.lastvisit.orderheaderlv.orderrequestlvdetails;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class OrderRequestLVDetailAdapter extends RecyclerView.Adapter<OrderRequestLVDetailAdapter.ViewHolderItem>{

    View view;
    private Context cContext;
    private ArrayList<CollectionReqDetailsDataModel> item_list;

    public OrderRequestLVDetailAdapter(Context cContext, ArrayList<CollectionReqDetailsDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;

    }

    public OrderRequestLVDetailAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.collection_history_detail_adapter, parent, false);
        return new OrderRequestLVDetailAdapter.ViewHolderItem(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(OrderRequestLVDetailAdapter.@NonNull ViewHolderItem holder, int position) {

        final CollectionReqDetailsDataModel model = item_list.get(position);
        try {
            holder.itemName.setText(model.getItm_name());
            holder.tvType.setText(model.getOdd_TransType());
            holder.tvCsQty.setText(model.getCaseQty());
            holder.tvPcQty.setText(model.getPieceQty());
            holder.tvItmUpc.setText(model.getUpc());
            holder.tvCsPrice.setText(model.getCasePrice());
            holder.tvPcPrice.setText(model.getPiecePrice());
//        if(model.getVatPercent().equals("")) {
//            model.setVatPercent("0.00");
//        }
//        if(model.getLineTotal().equals("")) {
//            model.setLineTotal("0.00");
//        }

            holder.tvLineTotal.setText(model.getLineTotal());
            holder.tvHUOM.setText(model.getSelectedHigherUom());
            holder.tvLUOM.setText(model.getSelectedLowerUom());
//        Double total = Double.parseDouble(model.getLineTotal());
//        holder.tvLineTotal.setText(String.format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",total));
//        Double vat = (Double.parseDouble(model.getVatPercent()) / 100) * total;
//        holder.tvVat.setText(String.format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", vat));
//
//        if(model.getVatPercent().equals("")) {
//            holder.tvVat.setText("0");
//
//
//            Double vat = 0.00 * total;
//            holder.tvVat.setText(String.format("%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat));
//        }
//
//        if(model.getLineTotal().equals("")) {
//            holder.tvLineTotal.setText("0");
//            Double total = 0.00;
//            holder.tvLineTotal.setText(String.format("%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
////            Double vat = 0.00 * total;
////            holder.tvVat.setText(String.format("%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat));
//        }


//        Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
//        item_list.get(position).setLineTotal(String.valueOf(total));

//        holder.tvLineTotal.setText(String.format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total));
//        if(model.getLineTotal().equals("")){
//            holder.tvLineTotal.setText("0");
//        }else {
//            Double total = Double.parseDouble(model.getLineTotal());
//            holder.tvLineTotal.setText(model.getLineTotal());
//            Double vat = (Double.parseDouble(model.getVatPercent()) / 100) * total;
//            holder.tvVat.setText(String.format("%.2f", vat));
//        }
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
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView itemName,tvItmUpc,tvLineTotal,tvCsPrice,tvPcPrice,tvCsQty,tvPcQty;
        TextView tvReqQty;
        TextView tvRecQty;
        TextView tvVat,tvType,tvHUOM,tvLUOM;
        RelativeLayout rl_order_detail;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            itemName = itemView.findViewById(R.id.tv_item_collection_history_adapter);
            tvRecQty = itemView.findViewById(R.id.tv_rec_qty_collection_history_adapter);
            tvReqQty = itemView.findViewById(R.id.tv_req_qty_collection_history_adapter);
            tvItmUpc = itemView.findViewById(R.id.tv_upc_count_order_request_adapter);
            tvLineTotal = itemView.findViewById(R.id.tv_total_price_order_request_adapter);
            tvCsPrice = itemView.findViewById(R.id.tv_cs_price_order_request_adapter);
            tvPcPrice = itemView.findViewById(R.id.tv_pc_price_order_request_adapter);
            tvCsQty = itemView.findViewById(R.id.tv_case_qty_collection_history_adapter);
            tvPcQty = itemView.findViewById(R.id.tv_pc_qty_order_request_adapter);
            tvType = itemView.findViewById(R.id.tv_vat_collection_history_detail_adapter);

            rl_order_detail = itemView.findViewById(R.id.rl_item_list);
            tvHUOM = itemView.findViewById(R.id.tv_cs_order_request_adapter);
            tvLUOM = itemView.findViewById(R.id.tv_pc_order_request_adapter);

        }


    }

    public void updateList(ArrayList<CollectionReqDetailsDataModel> list) {
        item_list = list;
        notifyDataSetChanged();

    }
}
