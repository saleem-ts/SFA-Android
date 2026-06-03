package com.product.sfa.merchandising.messagebroadcasting.outofstock;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.OutOfStockDBModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.List;

public class OutOfStockAdaptor extends RecyclerView.Adapter<OutOfStockAdaptor.OutOfStockViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners{

    private List<OutOfStockDBModel> outOfStockArrayLists;
    private Context context;
    String fromPage;

    public OutOfStockAdaptor(List<OutOfStockDBModel> outOfStockArrayLists, Context context, String fromPage) {
        this.outOfStockArrayLists = outOfStockArrayLists;
        this.context = context;
        this.fromPage = fromPage;

    }

    @NonNull
    @Override
    public OutOfStockViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adaptor_out_of_stock, parent, false);
        OutOfStockViewHolder myViewHolder = new OutOfStockViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull OutOfStockViewHolder holder, int position) {
        try {
            OutOfStockDBModel outOfStockArrayList = outOfStockArrayLists.get(position);
            holder.tvRow1.setText(outOfStockArrayList.getPrd_code() + "  |  " + outOfStockArrayList.getBrd_Name());
            holder.tvRow2.setText(outOfStockArrayList.getPrd_Name());
            holder.tvRow3.setText(outOfStockArrayList.getCat_Name() + "  |  " + outOfStockArrayList.getSct_Name());
            holder.delete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    outOfStockArrayLists.remove(position);
                    Intent intent = new Intent("outofstockAdapter");
                    LocalBroadcastManager.getInstance(context).sendBroadcast(intent);

                }
            });
            if (fromPage.equals("ah")) {
                holder.delete.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(context.getResources().getString(R.string.alert), fullMessage, context.getResources().getString(R.string.ok), "", "","");
        }

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, String supp) {
        new CustomAlertDialog.Builder()
                .with(context)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supp)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }


    @Override
    public int getItemCount() {
        return outOfStockArrayLists.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class OutOfStockViewHolder extends RecyclerView.ViewHolder {

        TextView tvRow1, tvRow2, tvRow3;
        RelativeLayout parent;
        RelativeLayout delete;

        public OutOfStockViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRow1 = itemView.findViewById(R.id.tv_row_outofstock_sel1);
            tvRow2 = itemView.findViewById(R.id.tv_row_outofstock_sel2);
            tvRow3 = itemView.findViewById(R.id.tv_row_outofstock_sel3);
            delete = itemView.findViewById(R.id.rel_clear_data);
        }
    }


}
