package com.product.sfa.routesetting;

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
import com.product.sfa.customer.customeroperation.customerprofile.customerSetting.CustomerSettingsAdapter;
import com.product.sfa.customer.customeroperation.customerprofile.customerSetting.RouteCustomerSettingDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class RouteSettingAdpter extends  RecyclerView.Adapter<RouteSettingAdpter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<RouteSettingListDataModel> routesetting_list;

    public RouteSettingAdpter(Context cContext, ArrayList<RouteSettingListDataModel> routesetting_list) {
        this.cContext = cContext;
        this.routesetting_list = routesetting_list;
    }


    @Override
    public RouteSettingAdpter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.route_setting_adapter, parent, false);
        return new RouteSettingAdpter.ViewHolderCustomer(view);
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(RouteSettingAdpter.ViewHolderCustomer holder, int position) {
        final RouteSettingListDataModel model = routesetting_list.get(position);

        holder.tvSetting.setText(model.getHeaderName());

        holder.rl_customer_detail.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, RouteSettingsListActivity.class);
            intent.putExtra("id",String.valueOf(model.getHeaderCode()));
            intent.putExtra("name",String.valueOf(model.getHeaderName()));
            cContext.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return routesetting_list.size();
    }
    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvSetting;
        TextView tvDate;
        TextView tvTime;
        RelativeLayout rl_customer_detail;
        RelativeLayout liEditImg;
        ImageView ivDone;




        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvSetting = itemView.findViewById(R.id.tv_RouteSetting_home_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_sales_job_home_adapter);
            liEditImg = itemView.findViewById(R.id.li_edit_img_loadin_home_history_adapter);
            ivDone = itemView.findViewById(R.id.iv_done_loadin_adapter);

        }

    }

    public void updateList(ArrayList<RouteSettingListDataModel> list) {
        routesetting_list = list;
        notifyDataSetChanged();

    }
}
