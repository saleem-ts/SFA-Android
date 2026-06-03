package com.product.sfa.customer.customeroperation.customerprofile.customerSetting;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;


import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class CustomerSettingsAdapter extends  RecyclerView.Adapter<CustomerSettingsAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<RouteCustomerSettingDataModel> settingsList;


    public CustomerSettingsAdapter(Context cContext, ArrayList<RouteCustomerSettingDataModel> settingsList) {
        this.cContext = cContext;
        this.settingsList = settingsList;
    }

    @Override
    public CustomerSettingsAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_setting_adapter, parent, false);
        return new CustomerSettingsAdapter.ViewHolderCustomer(view);
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(CustomerSettingsAdapter.ViewHolderCustomer holder, int position) {
        final RouteCustomerSettingDataModel model = settingsList.get(position);
        try {
            holder.tvHeaderName.setText(model.getHeaderName());

            holder.rl_customer_detail.setOnClickListener(view -> {
                Intent intent = new Intent(cContext, RouteCustomerDetailActivity.class);
                intent.putExtra("code", String.valueOf(model.getHeaderCode()));
                intent.putExtra("name", String.valueOf(model.getHeaderName()));
                intent.putExtra("customer_id", String.valueOf(model.getId()));
                cContext.startActivity(intent);
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public int getItemCount() {
        return settingsList.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }
    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvHeaderName;
        RelativeLayout rl_customer_detail;
        ImageView ivImage,ivDetail;




        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            ivImage = itemView.findViewById(R.id.iv_image_setting);
            tvHeaderName = itemView.findViewById(R.id.tv_setting_header);
            ivDetail = itemView.findViewById(R.id.iv_detail);
            rl_customer_detail = itemView.findViewById(R.id.rl_route_customer_adapter);


        }

    }

    public void updateList(ArrayList<RouteCustomerSettingDataModel> list) {
        settingsList = list;
        notifyDataSetChanged();

    }
}
