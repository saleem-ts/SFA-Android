package com.product.sfa.lmd.Inventory.lmdloadout.badreturn.badReturnNew;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.lmd.Inventory.lmdloadout.badreturn.DamageDetailActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.FullyDeliveredHomeArrayList;
import com.product.sfa.utils.ColorUtil;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class DamageHomeNewAdapter extends RecyclerView.Adapter<DamageHomeNewAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {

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



    public DamageHomeNewAdapter(Context cContext, ArrayList<FullyDeliveredHomeArrayList> customer_list){
        this.cContext = cContext;
        this.customer_list = customer_list;

    }


    @Override
    public DamageHomeNewAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.bad_return_lo_new_home_adapter, parent, false);
        return new DamageHomeNewAdapter.ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
//        try{

        final FullyDeliveredHomeArrayList model = customer_list.get(position);

//        if(model.getCustomer_name().length() > 0){
//            holder.customer_alphabet.setText(String.valueOf(model.getCustomer_name().charAt(0)).toUpperCase());
//        }
//        holder.customer_alphabet.setBackgroundTintList(ColorStateList.valueOf(ColorUtil.getColorFromHEXCOLORS(position)));
        holder.customer_name.setText(String.format("%s",model.getCusShortName() + " - "+  model.getCustomer_name()));
        holder.customer_id.setText(model.getDeliveryNumber());

        //03 Mar 22 - 18:44
        DateTimeModel dateModel = new DateTimeModel();
        dateModel.setValue(model.getCreatedDate());
        dateModel.setFromFormat(DateTimeModel.DD_MMM_yy_HH_MM);
        dateModel.setToFormat(DateTimeModel.DDMMMYYYY);
//        holder.tvOrderNumber.setText(DateTimeUtils.parseTwoDateFormats(dateModel));

        DateTimeModel timeModel = new DateTimeModel();
        timeModel.setValue(model.getCreatedDate());
        timeModel.setFromFormat(DateTimeModel.DD_MMM_yy_HH_MM);
        timeModel.setToFormat(DateTimeModel.HH_MM2);
//        holder.customer_date.setText(DateTimeUtils.parseTwoDateFormats(timeModel));
        holder.customer_date.setText(cContext.getResources().getString(R.string.created_on)+" "+model.getCreatedDate());

//        holder.customer_time.setText("");
        holder.rl_customer_detail.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, DamageBRDetailNewActivity.class);
            intent.putExtra("rtnID",model.getDelId());
            intent.putExtra("rrh_ID",model.getRrh_ID());
            intent.putExtra("intentFlag","after");
            intent.putExtra("cusName",model.getCustomer_name());
            intent.putExtra("cusShortName",model.getCusShortName());
//            intent.putExtra("createdDate",DateTimeUtils.parseTwoDateFormats(dateModel));
            intent.putExtra("createdDate",model.getCreatedDate());
            intent.putExtra("rtnNum",model.getDeliveryNumber());
            intent.putExtra("retID",model.getReqID());
            intent.putExtra("otyName",model.getOtyName());
            intent.putExtra("driverID",model.getDriverID());
            intent.putExtra("loadOutType",model.getLoadOutType());
            intent.putExtra("customerID",model.getCusID());
            intent.putExtra("time",DateTimeUtils.parseTwoDateFormats(timeModel));
            cContext.startActivity(intent);
        });
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
//        }



    }


    @Override
    public int getItemViewType(int position) {
        return getViewType();
    }

    @Override
    public int getItemCount() {
        return customer_list.size();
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder{

        Button customer_alphabet;
        TextView customer_name;
        TextView customer_id;
        TextView tvOrderNumber;
        TextView customer_date;
        TextView customer_time;
        RelativeLayout rl_customer_detail;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            customer_alphabet = itemView.findViewById(R.id.btn_customer_icon);
            customer_id = itemView.findViewById(R.id.tv_transaction_id_loadout_adapter);
            customer_name = itemView.findViewById(R.id.tv_cusname_adapter);
            tvOrderNumber = itemView.findViewById(R.id.tv_order_no);
            customer_date = itemView.findViewById(R.id.tv_date_loadin_adapter);
            customer_time = itemView.findViewById(R.id.tv_customer_time);
            rl_customer_detail = itemView.findViewById(R.id.rl_detail);

        }

    }

    public void updateList(ArrayList<FullyDeliveredHomeArrayList> list){
        customer_list = list;
        notifyDataSetChanged();

    }

}

