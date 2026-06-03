package com.product.sfa.merchandising.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockSelectItemTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.OutOfStockDBModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class OutOfStockProductListAdapter extends RecyclerView.Adapter<OutOfStockProductListAdapter.ViewHolderProduct> implements CustomAlertDialog.OnAlertButtonClickListeners{


    private static final String TAG = "ProductComplaintListAdapter";
    private static int VIEW_TYPE;
    private static String oss_type;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }

    private Context cContext;
    private ArrayList<OutOfStockDBModel> product_list = new ArrayList<>();

    public OutOfStockProductListAdapter(Context cContext, ArrayList<OutOfStockDBModel> product_list, String oss_type){
        this.cContext = cContext;
        this.product_list = product_list;
        this.oss_type = oss_type;
        OutOfStockSelectItemTableAdapter.init(cContext);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }


    public static class ViewHolderProduct extends RecyclerView.ViewHolder{

        TextView tvRow1,tvRow2,tvRow3;
        RelativeLayout parent;
        CheckBox cbOutOfStock;

        public ViewHolderProduct(@NonNull View itemView) {
            super(itemView);

            tvRow1 = itemView.findViewById(R.id.tv_row_outofstock1);
            tvRow2 = itemView.findViewById(R.id.tv_row_outofstock2);
            tvRow3 = itemView.findViewById(R.id.tv_row_outofstock3);
            parent = itemView.findViewById(R.id.rel_outofstock_prdlist_adapterparent);
            cbOutOfStock = itemView.findViewById(R.id.cb_outofstock);
        }
    }

    @Override
    public OutOfStockProductListAdapter.ViewHolderProduct onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_outofstock_list_cell, parent, false);
        return new OutOfStockProductListAdapter.ViewHolderProduct(view);
    }

    @Override
    public void onBindViewHolder(OutOfStockProductListAdapter.@NonNull ViewHolderProduct holder, int position) {

        final OutOfStockDBModel model = product_list.get(position);
        try {


            holder.tvRow1.setText(model.getPrd_code() + "  |  " + model.getBrd_Name());
            holder.tvRow2.setText(model.getPrd_Name());
            holder.tvRow3.setText(model.getCat_Name() + "  |  " + model.getSct_Name());

            holder.parent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getIsSelected().equals("Y")) {
                        model.setIsSelected("N");
                        OutOfStockSelectItemTableAdapter.deleteItem(oss_type, model.getPrd_ID());
                    } else {
                        model.setIsSelected("Y");
                        OutOfStockSelectItemTableAdapter.insertSelItem(model.getPrd_ID(), oss_type);
                    }

                    notifyItemChanged(position);
                }
            });

            holder.cbOutOfStock.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    if (isChecked) {
                        model.setIsSelected("Y");
                        OutOfStockSelectItemTableAdapter.insertSelItem(model.getPrd_ID(), oss_type);
                    } else {
                        model.setIsSelected("N");
                        OutOfStockSelectItemTableAdapter.deleteItem(oss_type, model.getPrd_ID());
                    }
                }
            });
            if (model.getIsSelected().equals("Y")) {
                holder.cbOutOfStock.setChecked(true);
            } else {
                holder.cbOutOfStock.setChecked(false);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }


    @Override
    public int getItemViewType(int position) {
        return getViewType();
    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public int getItemCount() {
        return product_list.size();
    }

    public void updateList(ArrayList<OutOfStockDBModel> list) {
        product_list = list;
        notifyDataSetChanged();
    }


}
