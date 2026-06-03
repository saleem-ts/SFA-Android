package com.product.sfa;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.utils.sqlite.model.PrinterDataModel;

import java.util.ArrayList;

public class PrinterAdapter extends RecyclerView.Adapter<PrinterAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<PrinterDataModel> printer_list;

    public PrinterAdapter(Context cContext, ArrayList<PrinterDataModel> pickingList){
        this.cContext=cContext;
        this.printer_list=pickingList;
    }

    @NonNull
    @Override
    public PrinterAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.printer_adapter, parent, false);
        return new PrinterAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PrinterAdapter.ViewHolderCustomer holder, int position) {

        final PrinterDataModel model= printer_list.get(position);
        if (model.getPrinterType().equals("RP")){
            holder.PrinterType.setText(R.string.Route_Printer);}
        else{
            holder.PrinterType.setText(R.string.Depot_Printer);}
        holder.PrinterModel.setText(model.getPrinterModel());
        holder.PrinterMACId.setText(model.getMacID());
        /*holder.rl_parent.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, PickingDetailActivity.class);
            cContext.startActivity(intent);

        });*/
    }

    @Override
    public int getItemCount() {
        return printer_list.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        RelativeLayout rl_parent;
        TextView tvPickingCode, tvDate, tvCustomerName;
        TextView PrinterType, PrinterModel, PrinterMACId;
        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            PrinterType = itemView.findViewById(R.id.tv_printer_type);
            PrinterModel = itemView.findViewById(R.id.tv_printer_model);
            PrinterMACId = itemView.findViewById(R.id.tv_printer_macId);
//
//
        }
    }
}