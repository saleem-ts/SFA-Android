package com.product.sfa;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

//import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.BluetoothDeviceListListener;
import com.product.sfa.R;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.ReturnItemsDataModel;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class BluetoothDevicesListAdapter extends RecyclerView.Adapter<BluetoothDevicesListAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<ReturnItemsDataModel> summaryList;
    BluetoothDeviceListListener listener;


    public BluetoothDevicesListAdapter(Context cContext, ArrayList<ReturnItemsDataModel> summaryList) {
        this.cContext = cContext;
        this.summaryList = summaryList;
        RouteItemsTableAdapter.init(cContext);
        listener = (BluetoothDeviceListListener) cContext;


    }



    public BluetoothDevicesListAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.bluetooth_device_list_adapter, parent, false);
        return new BluetoothDevicesListAdapter.ViewHolderItem(view);

    }

    @Override
    public void onBindViewHolder(@NonNull  BluetoothDevicesListAdapter.ViewHolderItem holder, int position) {
        final ReturnItemsDataModel model = summaryList.get(position);
        holder.tvItemName.setText(model.getItm_Name());

        holder.rlParent.setOnClickListener(v -> {

          //  listener.SelectItem(position,(model.getDld_itm_ID()),RouteItemsTableAdapter.getSingleItemName(model.getDld_itm_ID()));

            listener.ChangePrinter(model.getItm_Name());

        });

    }

    @Override
    public int getItemCount() {

        return summaryList.size();
    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        RelativeLayout rlParent;
        TextView tvInvoiceCode,tvItemName;
        public ViewHolderItem(View view) {
            super(view);
            tvInvoiceCode=view.findViewById(R.id.tv_item_code_rework);
            rlParent=view.findViewById(R.id.rl_select_item_adapter);
            tvItemName=view.findViewById(R.id.tv_item_name_rework);

        }
    }
    public void updateList(ArrayList<ReturnItemsDataModel> list) {
        summaryList = list;
        notifyDataSetChanged();

    }
}
