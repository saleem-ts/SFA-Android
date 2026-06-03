package com.product.sfa.KPIs.Orders;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.collection.collectiondetails.CollectionDetailsHistoryActivity;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;

import java.util.ArrayList;

public class OrderKPIAdapter extends RecyclerView.Adapter<OrderKPIAdapter.MyViewHolder>  {

    private ArrayList<CollectionHeaderDataModel> collectionHeaderDataModels;
    private Context context;
    String type;
    Animation fadeInAnimation;


    public OrderKPIAdapter(Context context, java.util.ArrayList<CollectionHeaderDataModel> collectionHeaderDataModels,String type) {
        this.collectionHeaderDataModels = collectionHeaderDataModels;
        this.context = context;
        this.type = type;
        fadeInAnimation= AnimationUtils.loadAnimation(context,R.anim.dim_and_restore);

    }
    @NonNull
    @Override
    public OrderKPIAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_order_kpi, parent, false);
        return new OrderKPIAdapter.MyViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull OrderKPIAdapter.MyViewHolder holder, int position) {
        final CollectionHeaderDataModel model = collectionHeaderDataModels.get(position);
        holder.tvCusName.setText(model.getCustomer_name());
        holder.tvCusCode.setText(model.getCustomer_code());
        holder.tvTransactionNo.setText(model.getOrderNumber());
        holder.tvDate.setText(model.getCollection_date());
        holder.tvTime.setText(model.getCollection_time());
        holder.liMenu.setVisibility(View.GONE);
        if (model.getVoidFlag().equals("Active")){
            holder.tvVoidFlag.setText(R.string.Active);
            holder.tvVoidFlag.setTextColor(Color.parseColor("#33C81B"));

        }
        else{
            holder.tvVoidFlag.setText(R.string.Void);
            holder.tvVoidFlag.setTextColor(Color.parseColor("#F7350A"));
        }

        holder.cv_customer_detail.setOnClickListener(view -> {
            holder.cv_customer_detail.startAnimation(fadeInAnimation);
            Intent intent = new Intent(context, SalesOrderAndQuotationDetailActivity.class);
//            intent.putExtra("pKey",String.valueOf(model.getpKey()));
//            intent.putExtra("oty_id",String.valueOf(model.getOty_id()));
//            intent.putExtra("clr_id",String.valueOf(model.getClr_id()));
//            intent.putExtra("clr_number",String.valueOf(model.getClr_collection_number()));
//            Loggable.d("coments"," " + model.getOrd_coll_remarks());
//            intent.putExtra("uploadStatus",String.valueOf(model.getUpdate_status()));

            intent.putExtra("customer_id",String.valueOf(model.getCus_id()));
            intent.putExtra("orderId",String.valueOf(model.getOrder_id()));
            intent.putExtra("orderNum",String.valueOf(model.getOrderNumber()));
            intent.putExtra("customerCode",String.valueOf(model.getCustomer_code()));
            intent.putExtra("customerName",String.valueOf(model.getCustomer_name()));
            intent.putExtra("date",String.valueOf(model.getCollection_date()));
            intent.putExtra("time",String.valueOf(model.getCollection_time()));
            intent.putExtra("voidFlag",String.valueOf(model.getVoidFlag()));

            intent.putExtra("vat",String.valueOf(model.getVat()));
            intent.putExtra("discount",String.valueOf(model.getDiscount()));
            intent.putExtra("subTotal",String.valueOf(model.getSubTotal()));
            intent.putExtra("totalAmount",String.valueOf(model.getTotalAmount()));
            intent.putExtra("grandTotal",String.valueOf(model.getGrandTotal()));
            intent.putExtra("pos", String.valueOf(position));
            intent.putExtra("page", "orderKpi");
            intent.putExtra("type", type);


            context.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return collectionHeaderDataModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvCusCode, tvCusName, tvTime, tvDate, tvTransactionNo, tvVoidFlag;
        CardView cv_customer_detail;
        LinearLayout liMenu;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCusCode = itemView.findViewById(R.id.tv_cus_code_Order_kpi);
            tvCusName= itemView.findViewById(R.id.tv_cus_name_Order_kpi);
            tvDate= itemView.findViewById(R.id.tv_date_Order_kpi);
            tvTime= itemView.findViewById(R.id.tv_time_Order_kpi);
            tvTransactionNo= itemView.findViewById(R.id.tv_transaction_number);
            tvVoidFlag= itemView.findViewById(R.id.tv_void_Order_kpi);
            cv_customer_detail= itemView.findViewById(R.id.cv_collection);
            liMenu= itemView.findViewById(R.id.li_edit_img_sales_adapter);




        }
    }
}