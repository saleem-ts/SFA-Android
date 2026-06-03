package com.product.sfa.routesetting;

import android.content.Context;
import android.content.Intent;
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

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class RouteSettingsListAdapter extends  RecyclerView.Adapter<RouteSettingsListAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<RouteSettingListDataModel> routesetting_list;

    public RouteSettingsListAdapter(Context cContext, ArrayList<RouteSettingListDataModel> routesetting_list) {
        this.cContext = cContext;
        this.routesetting_list = routesetting_list;
    }

    @Override
    public RouteSettingsListAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.route_settinglist_details_adapter, parent, false);
        return new RouteSettingsListAdapter.ViewHolderCustomer(view);
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }
    @Override
    public void onBindViewHolder(RouteSettingsListAdapter.ViewHolderCustomer holder, int position) {
        final RouteSettingListDataModel model = routesetting_list.get(position);

        holder.tvSettingName.setText(model.getSettingName());
        if ("M".equals(model.getType())) {
            holder.llOnlineOffline.setVisibility(View.GONE);
            holder.ivDetail.setVisibility(View.VISIBLE);

            holder.rl_customer_detail.setOnClickListener(view -> {
                // Check if at least one value is present
                boolean hasValue = (model.getValueText() != null && !model.getValueText().isEmpty())
                        || (model.getColumnValue() != null && !model.getColumnValue().isEmpty())
                        || (model.getOfflineValue() != null && !model.getOfflineValue().isEmpty());

                if (hasValue) {
                    // Launch the detail activity
                    Intent intent = new Intent(cContext, MultipleRouteSettingListActivity.class);
                    intent.putExtra("name", String.valueOf(model.getSettingName()));
                    intent.putExtra("settingId", String.valueOf(model.getId()));
                    intent.putExtra("setting_values", String.valueOf(model.getValueText()));
                    intent.putExtra("setting_valuesOnline", String.valueOf(model.getColumnValue()));
                    intent.putExtra("setting_valuesOffline", String.valueOf(model.getOfflineValue()));
                    cContext.startActivity(intent);
                } else {
                    // Show alert only on click
                    Toast.makeText(cContext, cContext.getResources().getString(R.string.no_setting_select), Toast.LENGTH_SHORT).show();
                }
            });


        } else {
            holder.llOnlineOffline.setVisibility(View.VISIBLE);
            holder.ivDetail.setVisibility(View.GONE);
            holder.tvOnline.setText(model.getValueText());
            holder.tvOffline.setText(model.getOfflineValue());
        }




    }

    @Override
    public int getItemCount() {
        return routesetting_list.size();
    }
    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvSettingName,tvOnline,tvOffline;
        RelativeLayout rl_customer_detail;
        RelativeLayout liEditImg;
        ImageView ivDetail;
        LinearLayout llOnlineOffline;




        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvSettingName = itemView.findViewById(R.id.tv_setting_name_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_setting_detail);
            tvOnline= itemView.findViewById(R.id.tv_online_value);
            tvOffline = itemView.findViewById(R.id.tv_offline_value);
            ivDetail = itemView.findViewById(R.id.iv_detail);
             llOnlineOffline= itemView.findViewById(R.id.ll_online_offline_adapter);

        }

    }

    public void updateList(ArrayList<RouteSettingListDataModel> list) {
        routesetting_list = list;
        notifyDataSetChanged();

    }
}
