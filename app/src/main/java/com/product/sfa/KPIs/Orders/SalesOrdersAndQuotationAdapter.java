package com.product.sfa.KPIs.Orders;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;

import java.util.ArrayList;
import java.util.Locale;

public class SalesOrdersAndQuotationAdapter extends RecyclerView.Adapter<SalesOrdersAndQuotationAdapter.ViewHolderItem> {

    View view;
    private Context cContext;
    private ArrayList<CollectionReqDetailsDataModel> item_list;
    String type;

    public SalesOrdersAndQuotationAdapter(Context cContext, ArrayList<CollectionReqDetailsDataModel> item_list,String type) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.type = type;
        ItemsUOMTableAdapter.init(cContext);

    }

    public SalesOrdersAndQuotationAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.order_quotation_detail_adapter, parent, false);
        return new SalesOrdersAndQuotationAdapter.ViewHolderItem(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(@NonNull SalesOrdersAndQuotationAdapter.ViewHolderItem holder, int position) {

        final CollectionReqDetailsDataModel model = item_list.get(position);


        holder.itemName.setText(model.getItm_name());
        holder.tvItemCode.setText(model.getPrdCode());
//        holder.tvType.setText(model.getOdd_TransType());
        holder.tvType.setText(type);
        holder.tvCsQty.setText(model.getOddHqty());
        holder.tvPcQty.setText(model.getOddLqty());
        holder.tvItmUpc.setText(model.getUpc());
        holder.tvCsPrice.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getOddHprice())));
        holder.tvPcPrice.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getOddLprice())));

//            holder.tvPcPrice.setText(model.getOddLprice());
//          holder.tvCsPrice.setText(model.getOddHprice());

        holder.tvHUom.setText(model.getOddHuom());
        holder.tvLUom.setText(model.getOddLuom());
        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getPrice())));
//         holder.tvVat.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getOdd_TotalQty())));


//        Double total = Double.parseDouble(model.getPrice());
//        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",total));
//        Double vat = (Double.parseDouble(model.getVatPercent()) / 100) * total;
        // holder.tvVat.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", vat));
//        if(model.getSelectedHigherUom().equals("0")){
//        if(model.getOddHqty().equals("0")){
//            holder.tvHUom.setText("-");
//        }
//
//        if(model.getOddLqty().equals("0")){
//            holder.tvLUom.setText("-");
//        }
    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView itemName,tvItmUpc,tvLineTotal,tvCsPrice,tvPcPrice,tvCsQty,tvPcQty,tvItemCode;
        TextView tvReqQty;
        TextView tvRecQty;
        TextView tvVat,tvType;
        TextView tvHUom,tvLUom;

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
            //tvVat = itemView.findViewById(R.id.tv_vat_val_collection_history_detail_adapter);
            tvType = itemView.findViewById(R.id.tv_vat_collection_history_detail_adapter);

            tvHUom = itemView.findViewById(R.id.tv_cs_order_request_adapter);
            tvLUom = itemView.findViewById(R.id.tv_pc_order_request_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_Item_code_Load_request_adapter);
        }


    }

    public void updateList(ArrayList<CollectionReqDetailsDataModel> list) {
        item_list = list;
        notifyDataSetChanged();

    }
}
