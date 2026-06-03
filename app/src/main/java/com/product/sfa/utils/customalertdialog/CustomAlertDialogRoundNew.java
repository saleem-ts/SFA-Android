package com.product.sfa.utils.customalertdialog;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.product.sfa.R;


public class CustomAlertDialogRoundNew {

    private final CustomAlertModel customAlertModel;
    private Context mContext;

    private CustomAlertDialogRoundNew(Context context, CustomAlertModel model) {
        this.mContext = context;
        this.customAlertModel = model;
        showAlertDialog();
    }

    private void showAlertDialog() {

        AlertDialog.Builder builder = new AlertDialog.Builder(mContext);
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.custom_alert_new_design, null);

        TextView tvTitle = view.findViewById(R.id.tvTitle);
        TextView tvMessage = view.findViewById(R.id.tvMessage);
        Button btnOk = view.findViewById(R.id.btn_proceed_sales);

        tvTitle.setText(customAlertModel.getTitle());
        tvMessage.setText(customAlertModel.getDescription());
        btnOk.setText(customAlertModel.getPositiveButtonText());

        builder.setView(view);
        AlertDialog dialog = builder.create();
        dialog.setCanceledOnTouchOutside(customAlertModel.isCancelable());
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }

        btnOk.setOnClickListener(v -> {
            if (customAlertModel.getListenersnew() != null) {
                customAlertModel.getListenersnew().onAlertPositiveButtonClicked(
                        customAlertModel.getTag(), customAlertModel.getSupplementary());
            }
            dialog.dismiss();
        });

        dialog.show();
    }

    public interface OnAlertButtonClickListeners {
        void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues);
    }

    public static final class Builder {
        private Context mContext;
        private CustomAlertModel model;

        public Builder with(Context context) {
            this.mContext = context;
            this.model = new CustomAlertModel();
            return this;
        }

        public Builder setTitle(String title) {
            model.setTitle(title);
            return this;
        }

        public Builder setDescription(String description) {
            model.setDescription(description);
            return this;
        }

        public Builder setPositiveButtonText(String text) {
            model.setPositiveButtonText(text);
            return this;
        }

        public Builder isCancelable(boolean cancelable) {
            model.setCancelable(cancelable);
            return this;
        }

        public Builder setTag(Object tag) {
            model.setTag(tag);
            return this;
        }

        public Builder setListenersnew(CustomAlertDialogRoundNew.OnAlertButtonClickListeners listener) {
            model.setListenersnew(listener);
            return this;
        }

        public CustomAlertDialogRoundNew show() {
            return new CustomAlertDialogRoundNew(mContext, model);
        }
    }
}
