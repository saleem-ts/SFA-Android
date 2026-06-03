package com.product.sfa.merchandising.coolertracking;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.listeners.CoolerReasonCodeListener;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.List;

public class CoolersAdapter extends RecyclerView.Adapter<CoolersAdapter.CoolerViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners{

    List<CoolersArrayList> coolersArrayLists;
    private Context context;
    private CoolerReasonCodeListener listener;
    String fromPage;
    LanguageManager languageManager;

    public CoolersAdapter(List<CoolersArrayList> coolersArrayLists, Context context, String fromPage) {
        this.coolersArrayLists = coolersArrayLists;
        this.context = context;
        this.listener = (CoolerReasonCodeListener) context;
        this.fromPage = fromPage;
        languageManager = new LanguageManager(context);
    }

    @Override
    public CoolersAdapter.CoolerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adaptor_coolers, parent, false);
        return new CoolerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(CoolersAdapter.@NonNull CoolerViewHolder holder, int position) {
        try {

            CoolersArrayList coolersArrayList = coolersArrayLists.get(position);
            DateTimeModel dateTimeModel = new DateTimeModel();
            dateTimeModel.setValue(coolersArrayList.getDate());
            dateTimeModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
            dateTimeModel.setToFormat("dd MMM yyyy");

            DateTimeModel dateTimeModel2 = new DateTimeModel();
            dateTimeModel2.setValue(coolersArrayList.getTime());
            dateTimeModel2.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
            dateTimeModel2.setToFormat("HH:mm");

            if (fromPage.equals("ahHome") || fromPage.equals("ahHome")) {
//            holder.tvCusName.setText(coolersArrayList.getCusCode() + " - " + coolersArrayList.getCusName());
//            holder.tvDate.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel));
//            holder.tvTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel2));
            } else {
//            holder.tvCusName.setVisibility(View.GONE);
                holder.tvTime.setVisibility(View.GONE);
//            holder.tvDate.setVisibility(View.GONE);
                holder.tvDivider.setVisibility(View.GONE);

            }
            holder.tvItemCooler.setText(coolersArrayList.getClmCode());
            holder.tvCusName.setText(coolersArrayList.getCltName());
            holder.tvDate.setText(coolersArrayList.getClmName());
            if (coolersArrayList.getClmName().length() > 0) {
                holder.customer_alphabet.setText(String.valueOf(coolersArrayList.getClmName().charAt(0)).toUpperCase());
            }
            holder.relCoolerList.setOnClickListener(view -> {
                listener.getCoolerReasonCode(position);
            });
            if (coolersArrayList.getAlreadyDone().equals("Y")) {
                holder.ivMandatory.setVisibility(View.GONE);
                holder.ivDelete.setVisibility(View.VISIBLE);
                // holder.ivDelete.setImageDrawable(context.getResources().getDrawable(R.drawable.cancel));
            } else {
                if (coolersArrayList.getClm_MandColumns().toLowerCase().equals("y")) {
                    holder.ivDelete.setVisibility(View.GONE);
                    holder.ivMandatory.setVisibility(View.VISIBLE);
                    //      holder.ivDelete.setImageDrawable(context.getResources().getDrawable(R.drawable.mandatory));
                } else {
                    holder.ivMandatory.setVisibility(View.GONE);
                    holder.ivDelete.setVisibility(View.GONE);
                }

            }

            holder.ivDelete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (coolersArrayList.getAlreadyDone().equals("Y")) {
                        listener.delete(position);
                    }

                }
            });
            if (fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("kpi")) {
                holder.ivDelete.setVisibility(View.GONE);
                holder.ivMandatory.setVisibility(View.GONE);
            }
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
        return coolersArrayLists.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(context)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    public static class CoolerViewHolder extends RecyclerView.ViewHolder {

        AppCompatTextView tvItemCooler;
        RelativeLayout relCoolerList;
        Button customer_alphabet;
        CheckBox cbIsSelected;
        ImageView ivDelete,ivMandatory;
        TextView tvCusName, tvDate, tvTime,tvDivider;

        public CoolerViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemCooler = itemView.findViewById(R.id.tv_name_cooler);
            relCoolerList = itemView.findViewById(R.id.rel_cooler_list);
            customer_alphabet = itemView.findViewById(R.id.btn_customer_icon);
            cbIsSelected = itemView.findViewById(R.id.cb_is_selected);
            ivDelete = itemView.findViewById(R.id.iv_delete_coolerlist);
            ivMandatory = itemView.findViewById(R.id.iv_mandatory_coolerlist);
            cbIsSelected.setVisibility(View.GONE);
            tvCusName = itemView.findViewById(R.id.tv_cusName);
            tvDate = itemView.findViewById(R.id.tv_sh_date_adapter);
            tvTime = itemView.findViewById(R.id.tv_sh_time_adapter);
            tvDivider = itemView.findViewById(R.id.tv_divider_sh2);
            cbIsSelected.setVisibility(View.GONE);

        }
    }
}