package com.product.sfa.fieldservice.servicejob;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.fieldservice.servicejob.servicecharge.ServiceChargeArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ServiceChargeInvoiceAdapter extends RecyclerView.Adapter<ServiceChargeInvoiceAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<ServiceChargeArrayList> service_list;



    public ServiceChargeInvoiceAdapter(Context cContext, ArrayList<ServiceChargeArrayList> service_list) {
        this.cContext = cContext;
        this.service_list = service_list;


    }

    @Override
    public ServiceChargeInvoiceAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.service_charge_add_adapter_invoice, parent, false);

        return new ServiceChargeInvoiceAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(ServiceChargeInvoiceAdapter.ViewHolderCustomer holder, int position) {
        ServiceChargeArrayList model = service_list.get(position);
       holder.tvServiceName.setText(model.getServiceName());
       holder.tvServicePrice.setText(model.getPrice());
    }

    @Override
    public int getItemCount() {
        return service_list.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {


        TextView tvServiceName,tvServicePrice;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvServiceName= itemView.findViewById(R.id.tv_service_name_adapter);
            tvServicePrice= itemView.findViewById(R.id.tv_service_price_adapter);




        }
    }

    public void updateList(ArrayList<ServiceChargeArrayList> list) {
        service_list = list;
        notifyDataSetChanged();

    }


}


