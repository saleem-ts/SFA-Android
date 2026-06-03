package com.product.sfa.customer.customeroperation.customerprofile;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.inventory.selectitem.OutOfStockDBModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class CustomerListUomAdapter extends RecyclerView.Adapter<CustomerListUomAdapter.MyViewHolder>  {

    private ArrayList<OutOfStockDBModel> outOfStockDBModels;
    private Context context;


    public CustomerListUomAdapter(Context context, java.util.ArrayList<OutOfStockDBModel> outOfStockDBModels) {
        this.outOfStockDBModels = outOfStockDBModels;
        this.context = context;

    }
    @Override
    public CustomerListUomAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_list_uom_adapter, parent, false);
        return new CustomerListUomAdapter.MyViewHolder(view);
    }
    @Override
    public void onBindViewHolder(CustomerListUomAdapter.@NonNull MyViewHolder holder, int position) {
        final OutOfStockDBModel model = outOfStockDBModels.get(position);
        try {
            holder.tvUomName.setText(model.getUom_name());
            holder.tvStdPrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getCpr_Price())));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(context.getResources().getString(R.string.alert), fullMessage, context.getResources().getString(R.string.ok), "", "");
        }
         }

    @Override
    public int getItemCount() {
        return outOfStockDBModels.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(context)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvUomName, tvStdPrice;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvUomName = itemView.findViewById(R.id.tv_UOM);
            tvStdPrice= itemView.findViewById(R.id.tv_std_price);
        }
    }
}