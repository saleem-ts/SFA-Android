package com.product.sfa.utils.customtoast;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.content.ContextCompat;

import com.product.sfa.R;

public class CustomToast {

    private final Activity activity;
    private final CustomToastModel customToastModel;
    private Toast customToast;

    public CustomToast(Activity activity, CustomToastModel customToastModel) {
        this.activity = activity;
        this.customToastModel = customToastModel;
        showToastMessage();
    }

    private void showToastMessage() {

        LayoutInflater inflater = activity.getLayoutInflater();

        View toastLayout = inflater.inflate(R.layout.custom_toast,
                (ViewGroup) activity.findViewById(R.id.toast_root_view));

        TextView tv_title = toastLayout.findViewById(R.id.toast_header);
        TextView tv_body = toastLayout.findViewById(R.id.toast_body);
        LinearLayout toast_root_view = toastLayout.findViewById(R.id.toast_root_view);

        if (customToastModel.getTitle() == null)
            tv_title.setVisibility(View.GONE);
        else
            tv_title.setVisibility(View.VISIBLE);
        tv_title.setText(customToastModel.getTitle());

        if (customToastModel.isError())
            toast_root_view.setBackground(ContextCompat.getDrawable(activity, R.drawable.toast_bg_red));
        else
            toast_root_view.setBackground(ContextCompat.getDrawable(activity, R.drawable.toast_bg_grey));

        if (customToastModel.getBody() == null)
            tv_body.setVisibility(View.GONE);
        else
            tv_body.setVisibility(View.VISIBLE);
        tv_body.setText(customToastModel.getBody());

        if (customToast != null) {
            customToast.cancel();
        }
        customToast = new Toast(activity.getApplicationContext());
        customToast.setGravity(customToastModel.getGravity(), 0, 0);
        customToast.setDuration(customToastModel.getDuration());
        customToast.setView(toastLayout);
        customToast.show();
    }

    public static final class Builder {

        private Activity activity;
        private Context mContext;
        private CustomToastModel customToastModel;

        public Builder with(Activity activity) {
            this.activity = activity;
            customToastModel = new CustomToastModel();
            return this;
        }

        public Builder with(Context ctx) {
            this.mContext = ctx;
            customToastModel = new CustomToastModel();
            return this;
        }

        public Builder setTitle(String title) {
            if (customToastModel == null) {
                throw new IllegalStateException("Activity must be specified using with() call before show() is called");
            }
            customToastModel.setTitle(title);
            return this;
        }

        public Builder setDescription(String body) {
            if (customToastModel == null) {
                throw new IllegalStateException("Activity must be specified using with() call before show() is called");
            }
            customToastModel.setBody(body);
            return this;
        }

        public Builder setGravity(int gravity) {
            if (customToastModel == null) {
                throw new IllegalStateException("Activity must be specified using with() call before show() is called");
            }
            if (gravity < 0)
                throw new IllegalArgumentException("Invalid gravity value");
            customToastModel.setGravity(gravity);
            return this;
        }

        public Builder setDuration(int duration) {
            if (customToastModel == null) {
                throw new IllegalStateException("Activity must be specified using with() call before show() is called");
            }
            if (duration < 0)
                throw new IllegalArgumentException("Invalid duration value");
            customToastModel.setDuration(duration);
            return this;
        }

        public Builder isError(boolean isError) {
            if (customToastModel == null) {
                throw new IllegalStateException("Activity must be specified using with() call before show() is called");
            }
            customToastModel.setError(isError);
            return this;
        }

        public void show() {

            if (activity == null) {
                throw new IllegalStateException("Activity must be specified using with() call before show() is called");
            }

            if (customToastModel == null) {
                throw new IllegalStateException("Toast details must be filled before show() is called");
            }

            if (customToastModel.getTitle() == null && customToastModel.getBody() == null) {
                throw new IllegalStateException("Any of title or body must be initialized before show() is called");
            }

            new CustomToast(activity, customToastModel);

        }

    }

}
