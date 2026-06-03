package com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ManualStartReasonAdapter extends RecyclerView.Adapter<ManualStartReasonAdapter.ViewHolderItem> {

    private Context mContext;
    private ArrayList<ReasonModel> list;

    public ManualStartReasonAdapter(Context mContext, ArrayList<ReasonModel> list) {
        this.mContext = mContext;
        this.list = list;

    }

    @Override
    public ManualStartReasonAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_reason_layout, parent, false);
        return new ManualStartReasonAdapter.ViewHolderItem(view);
    }


    @Override
    public void onBindViewHolder(ManualStartReasonAdapter.@NonNull ViewHolderItem holder, int position) {
        try {
            ReasonModel data = list.get(position);

            if (data.getSelected()) {
                holder.cb_reason.setChecked(data.getSelected());
            } else {
                holder.cb_reason.setChecked(false);
            }

            holder.tv_reason.setText(data.getReason());
            holder.rl_reason.setOnClickListener(v -> {
                if (data.getSelected()) {
                    data.setSelected(!data.getSelected());
                    holder.cb_reason.setChecked(data.getSelected());
                } else {
                    data.setSelected(true);
                    holder.cb_reason.setChecked(true);
                }
            });
            holder.cb_reason.setOnClickListener(v -> {
                if (data.getSelected()) {
                    data.setSelected(!data.getSelected());
                    holder.cb_reason.setChecked(data.getSelected());
                } else {
                    data.setSelected(true);
                    holder.cb_reason.setChecked(true);
                }
            });
        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(mContext)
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

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tv_reason;
        RelativeLayout rl_reason;
        CheckBox cb_reason;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tv_reason = itemView.findViewById(R.id.tv_reason);
            rl_reason = itemView.findViewById(R.id.rl_reason);
            cb_reason = itemView.findViewById(R.id.cb_reason);

        }
    }

    public void updateList(ArrayList<ReasonModel> list) {
        this.list = list;
        notifyDataSetChanged();
    }
}
