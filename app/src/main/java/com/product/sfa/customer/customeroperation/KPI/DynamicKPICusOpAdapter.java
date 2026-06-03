package com.product.sfa.customer.customeroperation.KPI;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.List;

public class DynamicKPICusOpAdapter extends RecyclerView.Adapter<DynamicKPICusOpAdapter.MyViewHolder> {

    private List<DynamicArrayListCusInsight> dynamicArrayLists;
    private Context context;
    CustInsightDynamicListener listener;
    Animation fadeInAnimation;
    public DynamicKPICusOpAdapter(Context context, List<DynamicArrayListCusInsight> dynamicArrayLists) {
        this.dynamicArrayLists = dynamicArrayLists;
        this.context = context;
        listener = (CustInsightDynamicListener) context;
        fadeInAnimation= AnimationUtils.loadAnimation(context,R.anim.dim_and_restore);
    }


    @Override
    public DynamicKPICusOpAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_dynamic_kpi_home_adapter, parent, false);


        return new DynamicKPICusOpAdapter.MyViewHolder(view);
    }


    @Override
    public void onBindViewHolder(DynamicKPICusOpAdapter.@NonNull MyViewHolder holder, int position) {
        DynamicArrayListCusInsight list = dynamicArrayLists.get(position);
        try {
            holder.tvName.setText(list.getFnName());
            holder.tvCount.setText(list.getCount());
            holder.iv_img.setImageDrawable(context.getResources().getDrawable(list.getImg()));

            if (!list.isEnable()) {
                holder.cvParent.setEnabled(false);
                holder.cvParent.setAlpha(0.5f);
            } else {
                holder.cvParent.setEnabled(true);
                holder.cvParent.setAlpha(1f);
            }

            holder.cvParent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.cvParent.startAnimation(fadeInAnimation);
                    listener.OnClick(list.getId());
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(context.getResources().getString(R.string.alert), fullMessage, context.getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public int getItemCount() {
        return dynamicArrayLists.size();
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(context)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView iv_img;
        CardView cvParent;
        TextView tvName;
        TextView tvCount;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            iv_img = itemView.findViewById(R.id.iv_sales_invoices1);
            cvParent = itemView.findViewById(R.id.cv_sales_invoices_last_visit);
            tvName = itemView.findViewById(R.id.tv_sales_invoices1);
            tvCount = itemView.findViewById(R.id.tv_sales_count_LV_KPI_cusOp);
        }

    }
    public void updateList(ArrayList<DynamicArrayListCusInsight> list) {
        dynamicArrayLists = list;
        notifyDataSetChanged();
    }
}
