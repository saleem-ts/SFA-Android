package com.product.sfa.lmd.Inventory.lmdloadout.notdelivered;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.loadindetails.LoadInHomeIntentParcelable;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class NotDeliveredHomeAdapter extends RecyclerView.Adapter<NotDeliveredHomeAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private static final String TAG = "RecyclerViewAdapter";
    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }

    private Context cContext;
    private ArrayList<NotDeliveredHomeArrayList> customer_list;



    public NotDeliveredHomeAdapter(Context cContext, ArrayList<NotDeliveredHomeArrayList> customer_list){
        this.cContext = cContext;
        this.customer_list = customer_list;

    }


    @Override
    public NotDeliveredHomeAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.not_delivered_home_recyclerview, parent, false);
        return new NotDeliveredHomeAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(NotDeliveredHomeAdapter.ViewHolderCustomer holder, int position) {
        try{

        final NotDeliveredHomeArrayList model = customer_list.get(position);

        if(model.getCustomer_name().length() > 0){
            holder.customer_alphabet.setText(String.valueOf(model.getCustomer_name().charAt(0)).toUpperCase());
        }

        holder.customer_date.setText(model.getCreatedDate());
        holder.customer_name.setText(model.getCusCode()+ "-" + model.getCustomer_name() );
        holder.customer_id.setText(model.getHeader_ID());

        holder.rl_customer_detail.setOnClickListener(view -> {
            LoadInHomeIntentParcelable parcelable = new LoadInHomeIntentParcelable();
            parcelable.setCustomerName(model.getCustomer_name());
            parcelable.setDispatchID(model.getDsp_Id());
            parcelable.setHeader_ID(model.getHeader_ID());

            parcelable.setDate(model.getCreatedDate());
            parcelable.setOrderID(model.getOrd_ID());
            parcelable.setReadyToLoadOut(model.getReadyToLoadOut());
            parcelable.setCustomerId(model.getCusID());
            parcelable.setEmpID(model.getEmpId());
            parcelable.setCusName(model.getCustomer_name());
            parcelable.setCusCode(model.getCusCode());
            parcelable.setEmpID(model.getEmpId());
            parcelable.setCusId(model.getCusID());
            Intent intent = new Intent(cContext, NotDeliveredDetailActivity.class);
            intent.putExtra("data", parcelable);
            cContext.startActivity(intent);
        });
    } catch (Exception ex) {
        ex.printStackTrace();
        StackTraceElement element = ex.getStackTrace()[0];
        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
        String fullMessage = String.valueOf(ex) + "\n" + location;
        showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage,cContext.getResources().getString(R.string.ok), "", "", "");
    }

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
    public int getItemViewType(int position) {
        return getViewType();
    }

    @Override
    public int getItemCount() {
        return customer_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder{

        Button customer_alphabet;
        TextView customer_name;
        TextView customer_id;
        TextView customer_number;
        TextView customer_date, tvDivider2;
        TextView customer_time;
        RelativeLayout rl_customer_detail;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            customer_alphabet = itemView.findViewById(R.id.btn_customer_icon);
            customer_id = itemView.findViewById(R.id.tv_customer_id);
            customer_name = itemView.findViewById(R.id.tv_customer_name);
            customer_number = itemView.findViewById(R.id.tv_customer_id_Load_in_adapter);
            customer_date = itemView.findViewById(R.id.tv_order_date);
            customer_time = itemView.findViewById(R.id.tv_customer_time);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);
            tvDivider2 = itemView.findViewById(R.id.tv_divider);


        }

    }

    public void updateList(ArrayList<NotDeliveredHomeArrayList> list){
        customer_list = list;
        notifyDataSetChanged();

    }
}
