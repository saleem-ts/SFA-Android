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

public class CheckBoxAdapter extends RecyclerView.Adapter<CheckBoxAdapter.MyViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners{


    private Context oContext;
    private ArrayList<CheckBoxArrayList> checkBoxArrayLists;
    String fromPage;


    public CheckBoxAdapter(Context oContext, ArrayList<CheckBoxArrayList> checkBoxArrayLists,String fromPage) {
        this.oContext = oContext;
        this.checkBoxArrayLists = checkBoxArrayLists;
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

        final CheckBoxArrayList model = checkBoxArrayLists.get(position);
        try {

            holder.tvItem.setText(model.getName());
            if (model.getSelect()) {
                holder.ivCheckBox.setImageResource(R.drawable.checked);
            } else {
                holder.ivCheckBox.setImageResource(R.drawable.unselected);
            }
            holder.rel_parent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
//                if(fromPage.equals("customerOperation")) {
//                    if (model.getSelect()) {
//                        model.setSelect(false);
//                    } else {
//                        model.setSelect(true);
//                    }
//                    notifyItemChanged(position);
//                }

                    if (fromPage.equals("customerOperation")) {
                        for (CheckBoxArrayList item : checkBoxArrayLists) {
//                        item.setSelect(item.equals(model)); // Select only the clicked item
                            model.setSelect(!model.getSelect()); // Toggle the selection


                        }
                        notifyDataSetChanged(); // Notify the adapter that the data has changed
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

    @Override
    public int getItemCount() {
        return checkBoxArrayLists.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView ivCheckBox;
        TextView tvItem;
        RelativeLayout rel_parent;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCheckBox = itemView.findViewById(R.id.iv_checkbox_filter_by_status);
            tvItem = itemView.findViewById(R.id.tv_item_name_filter_by_status);
            rel_parent = itemView.findViewById(R.id.rel_filter_by_status);
        }
    }
}
