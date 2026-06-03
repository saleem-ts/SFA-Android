package com.product.sfa.merchandising.coolertracking;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class RadioButtonAdapter extends RecyclerView.Adapter<RadioButtonAdapter.MyViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners{


    private Context oContext;
    private ArrayList<RadioButtonArrayList> radioButtonArrayLists;
    int current = -1;
    String fromPage;


    public RadioButtonAdapter(Context oContext, ArrayList<RadioButtonArrayList> radioButtonArrayLists,String fromPage) {
        this.oContext = oContext;
        this.radioButtonArrayLists = radioButtonArrayLists;
        this.fromPage = fromPage;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_filter_by_status, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        final RadioButtonArrayList model = radioButtonArrayLists.get(position);
        try {

            holder.tvItem.setText(model.getName());
            if (model.getSelect()) {
                holder.ivRadioButton.setImageResource(R.drawable.selected_radio);
            } else {
                holder.ivRadioButton.setImageResource(R.drawable.unselected_radio);
            }
            if (model.getSelect()) {
                current = position;
            }
            holder.rel_parent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (fromPage.equals("customerOperation")) {
                        if (current != position) {
                            if (current != -1) {
                                radioButtonArrayLists.get(current).setSelect(false);
                                notifyItemChanged(current);
                            }
                            model.setSelect(true);
                            current = position;
                            notifyItemChanged(position);
                        }
                    }
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(oContext.getResources().getString(R.string.alert), fullMessage, oContext.getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public int getItemCount() {
        return radioButtonArrayLists.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView ivRadioButton;
        TextView tvItem;
        RelativeLayout rel_parent;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            ivRadioButton = itemView.findViewById(R.id.iv_checkbox_filter_by_status);
            tvItem = itemView.findViewById(R.id.tv_item_name_filter_by_status);
            rel_parent = itemView.findViewById(R.id.rel_filter_by_status);
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(oContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
}
