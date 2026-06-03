package com.product.sfa.merchandising.customercomplaints;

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
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerProdComplaintsDBModel;

import net.cachapa.expandablelayout.ExpandableLayout;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerComplaintsActionHistoryAdapter extends RecyclerView.Adapter<CustomerComplaintsActionHistoryAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<CustomerProdComplaintsDBModel> customer_list;

    public CustomerComplaintsActionHistoryAdapter(Context cContext, ArrayList<CustomerProdComplaintsDBModel> customer_list) {
        this.cContext = cContext;
        this.customer_list = customer_list;
    }

    @NonNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.action_customer_complaints_action_history_adapter, parent, false);
        return new ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        final CustomerProdComplaintsDBModel model = customer_list.get(position);
        try {
            holder.tvDate.setText(model.getpComp_PrdDate());
            holder.tvBatchCode.setText(model.getpComp_Batch_Code());
            holder.tvNatureOfComplaints.setText(model.getpComp_Comp_Name());
            holder.tvProductName.setText(model.getpComp_PrdName());
            holder.tvRemark.setText(model.getpComp_Desc());
            holder.relExpandleHead.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.elExandableCell.toggle();
                }
            });
            holder.elExandableCell.setOnExpansionUpdateListener((expansionFraction, state) ->
                    holder.ivArrow.setRotation(expansionFraction * 90));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
    }



    @Override
    public int getItemCount() {
        return customer_list.size();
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {
        ExpandableLayout elExandableCell;
        RelativeLayout relExpandleHead;
        TextView tvDate,tvBatchCode,tvProductName,tvNatureOfComplaints,tvRemark;
        ImageView ivArrow;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            relExpandleHead = itemView.findViewById(R.id.rl_head_act_hist_adptr);
            tvDate = itemView.findViewById(R.id.tv_prd_date_compl_act_hist_adptr);
            tvBatchCode = itemView.findViewById(R.id.tv_btch_code_compl_act_hist_adptr);
            tvProductName = itemView.findViewById(R.id.tv_item_name_act_hist_adptr);
            tvNatureOfComplaints = itemView.findViewById(R.id.tv_nature_compl_act_hist_adptr);
            tvRemark = itemView.findViewById(R.id.tv_remark_compl_act_hist_adptr);
            elExandableCell = itemView.findViewById(R.id.el_expanded_act_hist_adptr);
            ivArrow = itemView.findViewById(R.id.iv_arrow_act_hist_adptr);


        }
    }
}