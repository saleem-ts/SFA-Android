package com.product.sfa.lmd.kpi.delivery;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.utils.ColorUtil;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.model.DeliveryHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class KpiDeliveryHeaderAdapter extends RecyclerView.Adapter< KpiDeliveryHeaderAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private Context cContext;
    private ArrayList<DeliveryHeaderDataModel> customer_list;

    public KpiDeliveryHeaderAdapter(Context cContext, ArrayList<DeliveryHeaderDataModel> customer_list) {
        this.cContext = cContext;
        this.customer_list = customer_list;
    }

    @Override
    public KpiDeliveryHeaderAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_kpi_delivery_header, parent, false);
        return new KpiDeliveryHeaderAdapter.ViewHolderCustomer(view);
    }

        @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
        @Override
        public void onBindViewHolder(KpiDeliveryHeaderAdapter.@NonNull ViewHolderCustomer holder, int position) {

        try{
            final DeliveryHeaderDataModel model = customer_list.get(position);

        holder.customer_alphabet.setBackgroundTintList(ColorStateList.valueOf(ColorUtil.getColorFromHEXCOLORS(position)));
        holder.customer_name.setText(model.getCus_code() + " - " + model.getCus_name());
        holder.transaction_id.setText(model.getOrder_id());
        holder.tvOrderNo.setText(model.getDispatchNo());
        holder.llMenu.setVisibility(View.GONE);
        holder.tvVoid.setVisibility(View.GONE);
        holder.tvDivider.setVisibility(View.GONE);
            if("INV".equals(model.getDelNoteInvoiceType())){
                holder.tvInvoiceTag.setVisibility(View.VISIBLE);
                holder.tvDelnoteTag.setVisibility(View.GONE);
            }else if("DNS".equals(model.getDelNoteInvoiceType())){
                holder.tvDelnoteTag.setVisibility(View.VISIBLE);
                holder.tvInvoiceTag.setVisibility(View.INVISIBLE);
            }


        holder.rl_customer_detail.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, KpiDeliveryDetailActivity.class);
            intent.putExtra("customer_id",String.valueOf(model.getCus_id()));
            intent.putExtra("customer_code",String.valueOf(model.getCus_code()));
            intent.putExtra("customer_name",String.valueOf(model.getCus_name()));
            intent.putExtra("order_id",String.valueOf(model.getOrder_id()));
//            intent.putExtra("vat",String.valueOf(model.getV()));
//            intent.putExtra("subTotal",String.valueOf(model.getSub_Total()));
//            intent.putExtra("totalAmount",String.valueOf(model.getTotal_amount()));
            intent.putExtra("date", model.getDate());
            intent.putExtra("time",model.getTime());
            intent.putExtra("dsp_ID",model.getDispatchID());
            intent.putExtra("delNoteInvType",  model.getDelNoteInvoiceType());

            intent.putExtra("paymentType",  model.getPaymentType());
//            intent.putExtra("page",  "delivery-ah");
//            intent.putExtra("pos",  String.valueOf(position));
            cContext.startActivity(intent);
        });

        holder.customer_date.setText(model.getDate());
        holder.customer_time.setText(model.getTime()+"  |  "+model.getPaymentType());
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
        return customer_list.size();
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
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


    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        Button customer_alphabet;
        TextView customer_name,tvVoid,tvOrderNo;
        TextView transaction_id;
        TextView customer_code;
        TextView customer_date;
        TextView customer_time,tvDivider,tvDelnoteTag,tvInvoiceTag;
        RelativeLayout rl_customer_detail;
        LinearLayout llMenu;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            customer_alphabet = itemView.findViewById(R.id.btn_customer_icon_delivery_history_adapter);
            transaction_id = itemView.findViewById(R.id.tv_customer_id_delivery_history_adapter);
            customer_name = itemView.findViewById(R.id.tv_customer_name_delivery_history_adapter);
            customer_date = itemView.findViewById(R.id.tv_customer_date_delivery_history_adapter);
            customer_time = itemView.findViewById(R.id.tv_customer_time_delivery_history_adapter);
            customer_code = itemView.findViewById(R.id.tv_customer_code_delivery_history_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail_delivery_history_adapter);
            tvVoid = itemView.findViewById(R.id.tv_void_collection_home_history_adapter);
            tvDivider = itemView.findViewById(R.id.tv_dividerr_collection_home_history_adapter);
            tvOrderNo = itemView.findViewById(R.id.tv_order_no_delivery_history_adapter);
            llMenu = itemView.findViewById(R.id.li_menu_delivery_ah_home);
            llMenu.setVisibility(View.VISIBLE);
            tvDelnoteTag= itemView.findViewById(R.id.tv_delnote);
            tvInvoiceTag = itemView.findViewById(R.id.tv_invoice_tag);
        }

    }

    public void updateList(ArrayList<DeliveryHeaderDataModel> list) {
        customer_list = list;
        notifyDataSetChanged();

    }
}
