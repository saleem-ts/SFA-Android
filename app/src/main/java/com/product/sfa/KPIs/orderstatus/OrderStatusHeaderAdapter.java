package com.product.sfa.KPIs.orderstatus;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;


import com.product.sfa.R;

import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;

import java.util.ArrayList;

public class OrderStatusHeaderAdapter extends RecyclerView.Adapter<OrderStatusHeaderAdapter.MyViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<CollectionHeaderDataModel> collectionHeaderDataModels;
    private Context context;
    Animation fadeInAnimation;
    LanguageManager languageManager;


    public OrderStatusHeaderAdapter(Context context, java.util.ArrayList<CollectionHeaderDataModel> collectionHeaderDataModels) {
        this.collectionHeaderDataModels = collectionHeaderDataModels;
        this.context = context;
        languageManager = new LanguageManager(context);

        fadeInAnimation= AnimationUtils.loadAnimation(context,R.anim.dim_and_restore);
        CustomerTableAdapter.init(context);

    }
    @NonNull
    @Override
    public OrderStatusHeaderAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_order_status_header, parent, false);
        return new OrderStatusHeaderAdapter.MyViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull OrderStatusHeaderAdapter.MyViewHolder holder, int position) {
        final CollectionHeaderDataModel model = collectionHeaderDataModels.get(position);

        try {
            if (languageManager.getLang().equals("en")) {

                holder.tvCusName.setText(CustomerTableAdapter.getSingleCustomerName(model.getCus_id()));
            }else{
                holder.tvCusName.setText(CustomerTableAdapter.getSingleCustomerNameArabic(model.getCus_id()));

            }
            holder.tvCusCode.setText(CustomerTableAdapter.getSingleCustomerCode(model.getCus_id()));
            holder.tvTransactionNo.setText(model.getClr_collection_number());
            holder.tvDate.setText(model.getCollection_date());
            holder.tvTime.setText(model.getCollection_time());
            holder.tvExpDate.setText(model.getExpectedDate());

            if(model.getStatus().equals("P")){
                holder.tvStatus.setText(R.string.Sales_order);
                holder.tvStatus.setTextColor(context.getResources().getColor(R.color.red_two));
            }else if(model.getStatus().equals("D")){
                holder.tvStatus.setText(R.string.Quotation);
                holder.tvStatus.setTextColor(context.getResources().getColor(R.color.yellow_five));
            }else if(model.getStatus().equals("C")){
                holder.tvStatus.setText(R.string.Confirmed);
                holder.tvStatus.setTextColor(context.getResources().getColor(R.color.green_2));
            }
            else if(model.getStatus().equals("DR")){
                holder.tvStatus.setText(R.string.full_Delivered);
                holder.tvStatus.setTextColor(context.getResources().getColor(R.color.green_2));
            }

            holder.cv_customer_detail.setOnClickListener(view -> {
                holder.cv_customer_detail.startAnimation(fadeInAnimation);
                Intent intent = new Intent(context, OrderStatusDetailActivity.class);
                intent.putExtra("ordId",String.valueOf(model.getOrder_id()));
                intent.putExtra("customer_id",String.valueOf(model.getCus_id()));
                intent.putExtra("ord_number",String.valueOf(model.getClr_collection_number()));
                intent.putExtra("vat",String.valueOf(model.getVat()));
                intent.putExtra("subTotal",String.valueOf(model.getSubTotal()));
                intent.putExtra("totalAmount",String.valueOf(model.getTotalAmount()));
                intent.putExtra("grantTotal",String.valueOf(model.getGrandTotal()));
                intent.putExtra("discount",String.valueOf(model.getDiscount()));
                intent.putExtra("expDate",String.valueOf(model.getExpectedDate()));
                intent.putExtra("customerCode",CustomerTableAdapter.getSingleCustomerCode(model.getCus_id()));
                if (languageManager.getLang().equals("en")) {

                           intent.putExtra("customerName", CustomerTableAdapter.getSingleCustomerName(model.getCus_id()));
                       }else
                {
                    intent.putExtra("customerName", CustomerTableAdapter.getSingleCustomerNameArabic(model.getCus_id()));

                }
                intent.putExtra("date",String.valueOf(model.getCollection_date()));
                intent.putExtra("time",String.valueOf(model.getCollection_time()));
                intent.putExtra("orderStatus",String.valueOf(model.getStatus()));

                context.startActivity(intent);
            });
        }catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");

        }

    }

    @Override
    public int getItemCount() {
        return collectionHeaderDataModels.size();
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(context)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvCusCode, tvCusName, tvTime, tvDate, tvTransactionNo, tvExpDate,tvStatus;
        CardView cv_customer_detail;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCusCode = itemView.findViewById(R.id.tv_cus_code_Order_kpi);
            tvCusName= itemView.findViewById(R.id.tv_cus_name_Order_kpi);
            tvDate= itemView.findViewById(R.id.tv_date_Order_kpi);
            tvTime= itemView.findViewById(R.id.tv_time_Order_kpi);
            tvTransactionNo= itemView.findViewById(R.id.tv_transaction_number);
            cv_customer_detail= itemView.findViewById(R.id.cv_collection);
            tvExpDate= itemView.findViewById(R.id.tv_exp_date);
            tvStatus= itemView.findViewById(R.id.tv_status);




        }
    }
    public void updateList(ArrayList<CollectionHeaderDataModel> list) {
        collectionHeaderDataModels = list;
        notifyDataSetChanged();

    }
}
