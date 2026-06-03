package com.product.sfa.promotion.promotiondetails;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.model.PromoRangeDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PromotionRangeAdapter extends RecyclerView.Adapter<PromotionRangeAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<PromoRangeDataModel> rangeList;




    public PromotionRangeAdapter(Context cContext, ArrayList<PromoRangeDataModel> rangeList) {
        this.cContext = cContext;
        this.rangeList = rangeList;

    }

    @Override
    public PromotionRangeAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.promotion_range_adapter, parent, false);
        return new PromotionRangeAdapter.ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(PromotionRangeAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final PromoRangeDataModel model = rangeList.get(position);
        try {

            holder.tvMinQty.setText(String.valueOf(model.getPrr_MinValue()));
            holder.tvMaxQty.setText(String.valueOf(model.getPrr_MaxValue()));
            holder.tvAssQty.setText(String.valueOf(model.getPrr_Value()));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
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
    public int getItemCount() {
        return rangeList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvMinQty,tvMaxQty,tvAssQty;
        ConstraintLayout constRangeAdapter;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvMinQty = itemView.findViewById(R.id.tv_min_qua_qty_promotion_range_adapter);
            tvMaxQty = itemView.findViewById(R.id.tv_max_qua_qty_promotion_range_adapter);
            tvAssQty = itemView.findViewById(R.id.tv_ass_qty_promotion_range_adapter);
            constRangeAdapter = itemView.findViewById(R.id.const_promotion_range_adapter);

        }

    }
}