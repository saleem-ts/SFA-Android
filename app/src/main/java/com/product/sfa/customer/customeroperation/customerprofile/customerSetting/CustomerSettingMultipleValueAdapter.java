package com.product.sfa.customer.customeroperation.customerprofile.customerSetting;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.routesetting.RouteSettingListDataModel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerSettingMultipleValueAdapter extends  RecyclerView.Adapter<CustomerSettingMultipleValueAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<RouteCustomerSettingDataModel> settingsList;

    public CustomerSettingMultipleValueAdapter(Context cContext,ArrayList<RouteCustomerSettingDataModel> settingsList) {
        this.cContext = cContext;
        this.settingsList = settingsList;
    }

    @Override
    public CustomerSettingMultipleValueAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_setting_multiple_value_adapter, parent, false);
        return new CustomerSettingMultipleValueAdapter.ViewHolderCustomer(view);
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(CustomerSettingMultipleValueAdapter.ViewHolderCustomer holder, int position) {
        final RouteCustomerSettingDataModel model = settingsList.get(position);
        try {
            holder.tvFnName.setText(model.getSettingName());
            holder.tvOnline.setText(model.getValueText());
            holder.tvOffline.setText(model.getOfflineValue());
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

        TextView tvFnName,tvOnline,tvOffline;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvFnName = itemView.findViewById(R.id.tv_fn_setting);
            tvOnline = itemView.findViewById(R.id.tv_online_header);
            tvOffline = itemView.findViewById(R.id.tv_offline_header);
        }

    }

    public void updateList(ArrayList<RouteCustomerSettingDataModel> list) {
        settingsList = list;
        notifyDataSetChanged();

    }
}
