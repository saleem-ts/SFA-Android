package com.product.sfa.lmd.Inventory.lmdloadout.goodreturnnew;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.lmd.Inventory.lmdloadout.good.GoodReturnDetailActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.good.GoodReturnHomeAdapter;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.FullyDeliveredHomeArrayList;
import com.product.sfa.utils.ColorUtil;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;

import java.util.ArrayList;

public class GoodReturnHomeNewAdapter extends RecyclerView.Adapter<GoodReturnHomeNewAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{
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



    public GoodReturnHomeNewAdapter(Context cContext, ArrayList<FullyDeliveredHomeArrayList> customer_list){
        this.cContext = cContext;
        this.customer_list = customer_list;

    }
    @NonNull
    @Override
    public GoodReturnHomeNewAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.good_return_lmd_home_adapter, parent, false);
        return new GoodReturnHomeNewAdapter.ViewHolderCustomer(view);
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }
    @Override
    public void onBindViewHolder(@NonNull GoodReturnHomeNewAdapter.ViewHolderCustomer holder, int position) {
        try{

            final FullyDeliveredHomeArrayList model = customer_list.get(position);

            holder.customer_name.setText(String.format("%s",model.getCusShortName() + " - "+  model.getCustomer_name()));
            holder.Trans_Id.setText(model.getDeliveryNumber());

            holder.load_date.setText(cContext.getResources().getString(R.string.created_date)+ " "+model.getCreatedDate());

//        holder.tvOrderNumber.setText(model.getCreatedDate());
//        holder.customer_date.setText(model.getCreatedDate());
            holder.rl_loadoutpartial_detail.setOnClickListener(view -> {
                Intent intent = new Intent(cContext, GoodReturnDetailNewActivity.class);
                intent.putExtra("rtnID",model.getDelId());
                intent.putExtra("rrh_ID",model.getRrh_ID());
                intent.putExtra("intentFlag","after");
                intent.putExtra("cusName",model.getCustomer_name());
                intent.putExtra("cusShortName",model.getCusShortName());
                intent.putExtra("createdDate",model.getCreatedDate());
                intent.putExtra("rtnNum",model.getDeliveryNumber());
                intent.putExtra("retID",model.getRetID());
                intent.putExtra("otyName",model.getOtyName());
                intent.putExtra("driverID",model.getDriverID());
                intent.putExtra("loadOutType",model.getLoadOutType());
                intent.putExtra("customerID",model.getCusID());
                intent.putExtra("time",model.getCustomer_time());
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

        TextView customer_name;
        TextView Trans_Id;
        TextView load_date;
        RelativeLayout rl_loadoutpartial_detail;


        public ViewHolderCustomer(@org.checkerframework.checker.nullness.qual.NonNull View itemView) {
            super(itemView);

            try{
                Trans_Id = itemView.findViewById(R.id.tv_transaction_id_loadout_adapter);
                customer_name = itemView.findViewById(R.id.tv_cusname_adapter);
                load_date = itemView.findViewById(R.id.tv_date_loadin_adapter);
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
}
