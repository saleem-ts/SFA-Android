package com.product.sfa.utils.customalertdialog;

import android.app.Activity;
import android.content.Context;

import androidx.appcompat.app.AlertDialog;

public class CustomAlertDialogOld {
    private final CustomAlertModel customAlertModel;
    private Context mContext;

    private CustomAlertDialogOld(Context context, CustomAlertModel customAlertModel) {
        this.mContext = context;
        this.customAlertModel = customAlertModel;
        showAlertDialog();
    }

    private void showAlertDialog() {

        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(mContext);
        android.view.View view = android.view.LayoutInflater.from(mContext).inflate(com.product.sfa.R.layout.layout_custom_alert_dialog_bottom_old, null);

        com.product.sfa.utils.multilanguage.LanguageManager langManager = new com.product.sfa.utils.multilanguage.LanguageManager(mContext);
        if ("ar".equalsIgnoreCase(langManager.getLang())) {
            view.setLayoutDirection(android.view.View.LAYOUT_DIRECTION_RTL);
        }

        android.widget.TextView tvTitle = view.findViewById(com.product.sfa.R.id.tvAlertTitle);
        android.widget.TextView tvMessage = view.findViewById(com.product.sfa.R.id.tvAlertMessage);
        android.widget.Button btnPositive = view.findViewById(com.product.sfa.R.id.btnPositive);
        android.widget.Button btnNegative = view.findViewById(com.product.sfa.R.id.btnNegative);

        if (customAlertModel.getTitle() != null && !customAlertModel.getTitle().isEmpty()) {
            tvTitle.setText(customAlertModel.getTitle());
            tvTitle.setVisibility(android.view.View.VISIBLE);
        } else {
            tvTitle.setVisibility(android.view.View.GONE);
        }

        if (customAlertModel.getDescription() != null) {
            tvMessage.setText(customAlertModel.getDescription());
        }

        AlertDialog alertDialog = alertDialogBuilder.setView(view).create();

        if (customAlertModel.getPositiveButtonText() != null) {
            // Capitalize first letter logic "ok" -> "Ok", "yes" -> "Yes" if it's matching the mockups
            String pText = customAlertModel.getPositiveButtonText();
            if (pText.length() > 0) {
                pText = pText.substring(0, 1).toUpperCase() + pText.substring(1).toLowerCase();
            }
            btnPositive.setText(pText);
            btnPositive.setOnClickListener(v -> {
                if (customAlertModel.getListenersOld() != null)
                    customAlertModel.getListenersOld().onAlertPositiveButtonClicked(customAlertModel.getTag(),
                            customAlertModel.getSupplementary());
                alertDialog.dismiss();
            });
        } else {
            btnPositive.setVisibility(android.view.View.GONE);
        }

        if (customAlertModel.getNegativeButtonText() != null && !customAlertModel.getNegativeButtonText().isEmpty()) {
            String nText = customAlertModel.getNegativeButtonText();
            if (nText.length() > 0) {
                nText = nText.substring(0, 1).toUpperCase() + nText.substring(1).toLowerCase();
            }
            btnNegative.setText(nText);
            btnNegative.setVisibility(android.view.View.VISIBLE);
            btnPositive.setBackgroundResource(com.product.sfa.R.drawable.bg_alert_btn_green);
            android.widget.LinearLayout.LayoutParams params = (android.widget.LinearLayout.LayoutParams) btnPositive.getLayoutParams();
            params.setMarginEnd((int) (8 * mContext.getResources().getDisplayMetrics().density));
            btnPositive.setLayoutParams(params);

            btnNegative.setOnClickListener(v -> {
                if (customAlertModel.getListenersOld() != null)
                    customAlertModel.getListenersOld().onAlertNegativeButtonClicked(customAlertModel.getTag(),
                            customAlertModel.getSupplementary());
                alertDialog.dismiss();
            });
        } else {
            btnNegative.setVisibility(android.view.View.GONE);
            btnPositive.setBackgroundResource(com.product.sfa.R.drawable.bg_alert_btn_green);
            android.widget.LinearLayout.LayoutParams params = (android.widget.LinearLayout.LayoutParams) btnPositive.getLayoutParams();
            params.setMarginEnd(0);
            btnPositive.setLayoutParams(params);
        }

        alertDialog.setCanceledOnTouchOutside(customAlertModel.isCancelable());
        alertDialog.setCancelable(customAlertModel.isCancelable());

        if (alertDialog.getWindow() != null) {
            alertDialog.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(android.graphics.Color.TRANSPARENT));
            alertDialog.getWindow().setGravity(android.view.Gravity.BOTTOM);
        }

        if (!isContextFinishing(mContext)) {
            //show dialog
            alertDialog.show();
            if (alertDialog.getWindow() != null) {
                alertDialog.getWindow().setLayout(
                        android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                        android.view.ViewGroup.LayoutParams.WRAP_CONTENT);
            }
        }

    }

    private boolean isContextFinishing(Context context) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            return activity.isFinishing();
        }
        return false;
    }

    public interface OnAlertButtonClickListeners {
        void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues);

        void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues);
    }

    public static final class Builder {

        private Context mContext;
        private CustomAlertModel customAlertModel;

        public CustomAlertDialogOld.Builder with(Context context) {
            this.mContext = context;
            customAlertModel = new CustomAlertModel();
            return this;
        }

        /**
         * @param title : Set the title for the alert dialog. If the title is null then
         *              the title will not be displayed in the dialog
         */
        public CustomAlertDialogOld.Builder setTitle(String title) {
            if (customAlertModel == null) {
                throw new IllegalStateException("Context must be specified using with() call before show() is called");
            }
            customAlertModel.setTitle(title);
            return this;
        }

        /**
         * @param description : Set the description for the alert dialog. If the description is null
         *                    the description will not be displayed in the dialog
         */
        public CustomAlertDialogOld.Builder setDescription(String description) {
            if (customAlertModel == null) {
                throw new IllegalStateException("Context must be specified using with() call before show() is called");
            }
            customAlertModel.setDescription(description);
            return this;
        }

        /**
         * @param isCancelable : Set to true / false for cancelable type alert dialog
         */
        public CustomAlertDialogOld.Builder isCancelable(boolean isCancelable) {
            if (customAlertModel == null) {
                throw new IllegalStateException("Context must be specified using with() call before show() is called");
            }
            customAlertModel.setCancelable(isCancelable);
            return this;
        }

        /**
         * @param buttonText : Setting the positive button text
         * @throws IllegalArgumentException
         */
        @SuppressWarnings("JavaDoc")
        public CustomAlertDialogOld.Builder setPositiveButtonText(String buttonText) {
            if (customAlertModel == null) {
                throw new IllegalStateException("Context must be specified using with() call before show() is called");
            }
            customAlertModel.setPositiveButtonText(buttonText);
            return this;
        }

        /**
         * @param buttonText : Setting the negative button text
         * @throws IllegalArgumentException
         */
        @SuppressWarnings("JavaDoc")
        public CustomAlertDialogOld.Builder setNegativeButtonText(String buttonText) {
            if (customAlertModel == null) {
                throw new IllegalStateException("Context must be specified using with() call before show() is called");
            }
            customAlertModel.setNegativeButtonText(buttonText);
            return this;
        }

        /**
         * @param tag : Sets the tag for the alert dialog
         */
        public CustomAlertDialogOld.Builder setTag(Object tag) {
            if (customAlertModel == null) {
                throw new IllegalStateException("Context must be specified using with() call before show() is called");
            }
            customAlertModel.setTag(tag);
            return this;
        }

        /**
         * @param values : Can be used to set any type of extra values
         */
        public CustomAlertDialogOld.Builder setSupplementValues(Object values) {
            if (customAlertModel == null) {
                throw new IllegalStateException("Context must be specified using with() call before show() is called");
            }
            customAlertModel.setSupplementary(values);
            return this;
        }

        /**
         * @param listener : Can be used to set any callback for the activity or fragment
         */
        public Builder setListener(OnAlertButtonClickListeners listener) {
            if (customAlertModel == null) {
                throw new IllegalStateException("Listener must be specified using passing activity or fragment context");
            }
            customAlertModel.setListenersOld(listener);
            return this;
        }

        /**
         * @throws IllegalArgumentException
         */
        @SuppressWarnings("JavaDoc")
        public CustomAlertDialogOld show() {

            if (mContext == null) {
                throw new IllegalStateException("Context must be specified using with() call before show() is called");
            }

            if (customAlertModel == null) {
                throw new IllegalStateException("Alert details must be filled before show() is called");
            }

            if (customAlertModel.getTitle() == null && customAlertModel.getDescription() == null) {
                throw new IllegalStateException("At least a title or description is needed for the alert dialog to perform");
            }

            if (customAlertModel.getPositiveButtonText() == null) {
                throw new IllegalStateException("At least a positive button is needed for the alert dialog to perform");
            }

            if (customAlertModel.getListenersOld() == null) {
                throw new IllegalStateException("Listener must be set for the alert dialog to perform");
            }

            return new CustomAlertDialogOld(mContext, customAlertModel);

        }



    }

}
