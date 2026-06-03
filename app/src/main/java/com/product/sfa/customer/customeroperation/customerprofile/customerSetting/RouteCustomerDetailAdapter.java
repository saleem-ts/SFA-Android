package com.product.sfa.customer.customeroperation.customerprofile.customerSetting;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.routesetting.MultipleRouteSettingListActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class RouteCustomerDetailAdapter extends  RecyclerView.Adapter<RouteCustomerDetailAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<RouteCustomerSettingDataModel> settingsList;

    public RouteCustomerDetailAdapter(Context cContext, ArrayList<RouteCustomerSettingDataModel> settingsList) {
        this.cContext = cContext;
        this.settingsList = settingsList;
    }
    @Override
    public RouteCustomerDetailAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_setting_detail_adapter, parent, false);
        return new RouteCustomerDetailAdapter.ViewHolderCustomer(view);
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(RouteCustomerDetailAdapter.ViewHolderCustomer holder, int position) {
        final RouteCustomerSettingDataModel model = settingsList.get(position);
        try {
            holder.tvSettingName.setText(model.getSettingName());

            if (model.getType().equals("M")) {
                holder.ll_online_offline.setVisibility(View.GONE);
                holder.ivDetail.setVisibility(View.VISIBLE);

                holder.rl_customer_detail.setOnClickListener(view -> {

                    boolean hasValue = (model.getValueText() != null && !model.getValueText().isEmpty())
                            || (model.getColumnValue() != null && !model.getColumnValue().isEmpty())
                            || (model.getOfflineValue() != null && !model.getOfflineValue().isEmpty());

                    if (hasValue) {
                        Intent intent = new Intent(cContext, CustomerSettingMultipleValueActivity.class);
                        intent.putExtra("name", String.valueOf(model.getSettingName()));
                        intent.putExtra("customer_id", String.valueOf(model.getId()));
                        intent.putExtra("setting_values", String.valueOf(model.getValueText()));
                        intent.putExtra("setting_valuesOnline", String.valueOf(model.getColumnValue()));
                        intent.putExtra("setting_valuesOffline", String.valueOf(model.getOfflineValue()));
                        cContext.startActivity(intent);
                    } else {
                        Toast.makeText(cContext, "No settings selected for this item", Toast.LENGTH_SHORT).show();
                    }
                });

            } else {
                holder.ll_online_offline.setVisibility(View.VISIBLE);
                holder.ivDetail.setVisibility(View.INVISIBLE);
                holder.tvOnlineValue.setText(model.getValueText());
                holder.tvOfflineValue.setText(model.getOfflineValue());
            }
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
    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvSettingName,tvOnlineValue,tvOfflineValue;
        RelativeLayout rl_customer_detail;
        ImageView ivDetail;
        LinearLayout ll_online_offline;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvSettingName = itemView.findViewById(R.id.tv_setting_name_adapter);
            tvOnlineValue = itemView.findViewById(R.id.tv_online_value);
            tvOfflineValue = itemView.findViewById(R.id.tv_offline_value);
            ivDetail = itemView.findViewById(R.id.iv_detail);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_setting_detail);
            ll_online_offline = itemView.findViewById(R.id.ll_online_offline_adapter);


        }

    }

    public void updateList(ArrayList<RouteCustomerSettingDataModel> list) {
        settingsList = list;
        notifyDataSetChanged();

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
}
