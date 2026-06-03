package com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.newpartiallydelivered;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.FullyDeliveredHomeArrayList;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.PartiallyDeliveredHomeAdapter;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.partiallydelivereddetail.PartiallyDeliveredDetailActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import java.util.ArrayList;

public class PartiallyDeliveredNewHomeAdapter extends RecyclerView.Adapter<PartiallyDeliveredNewHomeAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {

    private static final String TAG = "RecyclerViewAdapter";
    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }

    private Context cContext;
    private ArrayList<FullyDeliveredHomeArrayList> customer_list;



    public PartiallyDeliveredNewHomeAdapter(Context cContext, ArrayList<FullyDeliveredHomeArrayList> customer_list){
        this.cContext = cContext;
        this.customer_list = customer_list;

    }
    @NonNull
    @Override
    public PartiallyDeliveredNewHomeAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.partial_delivered_loadout_home_adapter, parent, false);
        return new PartiallyDeliveredNewHomeAdapter.ViewHolderCustomer(view);
    }
    public long getItemId(int position) {
        return super.getItemId(position);
    }
    @Override
    public void onBindViewHolder(@NonNull PartiallyDeliveredNewHomeAdapter.ViewHolderCustomer holder, int position) {
        try{
            final FullyDeliveredHomeArrayList model = customer_list.get(position);
            holder.Trans_Id.setText(model.getDeliveryNumber());
            holder.load_date.setText("Created Date: "+model.getCreatedDate());
            holder.customer_name.setText(model.getCusCode()+" - " + model.getCustomer_name());

            holder.rl_loadoutpartial_detail.setOnClickListener(view -> {
//                Intent intent = new Intent(cContext, PartiallyDeliveredDetailActivity.class);
                Intent intent = new Intent(cContext, PartiallyDeliveredNewDetailActivity.class);
                intent.putExtra("intentFlag","after");
                intent.putExtra("cusID",model.getCusCode());
                intent.putExtra("dlnID",model.getDln_ID());
                intent.putExtra("cusName",model.getCustomer_name());
                intent.putExtra("cusShortName",model.getCusShortName());
                intent.putExtra("createdDate",model.getCreatedDate());
                intent.putExtra("delNum",model.getDeliveryNumber());
                //intent.putExtra("otyName",model.getOtyName());
                intent.putExtra("driverID",model.getDriverID());
                intent.putExtra("loadOutType",model.getLoadOutType());
//            intent.putExtra("customerId",model.getCusID());
                intent.putExtra("ord_ID",model.getOrd_ID());
                intent.putExtra("time",model.getCreatedDate());
                intent.putExtra("Cus_id",model.getCusID());
                intent.putExtra("CusCode",model.getCusCode());
                intent.putExtra("empId",model.getEmpId());
                intent.putExtra("ReadyToLoadOut",model.getReadyToLoadOut());
                intent.putExtra("dspID",model.getDspId());
                intent.putExtra("allitem","0");
                cContext.startActivity(intent);
            });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
        }
    }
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

        TextView customer_name;
        TextView Trans_Id;
        TextView load_date;
        TextView load_time;
        RelativeLayout rl_loadoutpartial_detail;


        public ViewHolderCustomer(@org.checkerframework.checker.nullness.qual.NonNull View itemView) {
            super(itemView);
            try{
                Trans_Id = itemView.findViewById(R.id.tv_transaction_id_loadout_adapter);
                customer_name = itemView.findViewById(R.id.tv_cusname_adapter);
                load_date = itemView.findViewById(R.id.tv_date_loadin_adapter);
                load_time = itemView.findViewById(R.id.tv_customer_time);
                rl_loadoutpartial_detail = itemView.findViewById(R.id.rl_loadoutpartial_detail);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }


    }

    public void updateList(ArrayList<FullyDeliveredHomeArrayList> list){
        customer_list = list;
        notifyDataSetChanged();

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

}
