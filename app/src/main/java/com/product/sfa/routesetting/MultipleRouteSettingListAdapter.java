package com.product.sfa.routesetting;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customerprofile.customerSetting.CustomerSettingMultipleValueAdapter;
import com.product.sfa.customer.customeroperation.customerprofile.customerSetting.RouteCustomerSettingDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class MultipleRouteSettingListAdapter  extends  RecyclerView.Adapter<MultipleRouteSettingListAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<RouteSettingListDataModel> settingsList;


    public MultipleRouteSettingListAdapter(Context cContext, ArrayList<RouteSettingListDataModel> settingsList) {
        this.cContext = cContext;
        this.settingsList = settingsList;
    }


    @Override
    public MultipleRouteSettingListAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.route_setting_multiple_value_adapter, parent, false);
        return new MultipleRouteSettingListAdapter.ViewHolderCustomer(view);
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(MultipleRouteSettingListAdapter.ViewHolderCustomer holder, int position) {
        final RouteSettingListDataModel model = settingsList.get(position);

        holder.tvFnName.setText(model.getSettingName());
        holder.tvOnline.setText(model.getValueText());
        holder.tvOffline.setText(model.getOfflineValue());

    }

    @Override
    public int getItemCount() {
        return settingsList.size();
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

    public void updateList(ArrayList<RouteSettingListDataModel> list) {
        settingsList = list;
        notifyDataSetChanged();

    }
}
