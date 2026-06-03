package com.product.sfa.inventory.V2VTRANSFER;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.os.CountDownTimer;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;

import androidx.fragment.app.DialogFragment;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.EncodeHintType;
import java.util.HashMap;
import java.util.Map;
import com.google.zxing.common.BitMatrix;
import com.journeyapps.barcodescanner.BarcodeEncoder;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class TransferInQrCodeDialogFragment extends DialogFragment  {

    Context mContext;
    View view;
    ImageView ivQRCode, ivclose;
    LinearLayout ll_cancel;
    CountDownTimer countDownTimer;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
    }

    @Override
    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
            setCancelable(false);
            Window window = dialog.getWindow();
            if (window != null) {

                window.setLayout(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

                // 👇 bottom position
                window.setGravity(Gravity.BOTTOM);

                // 👇 slide animation
                window.setWindowAnimations(R.style.BottomDialogAnimation);

                // 👇 DULL EFFECT (Dimming)
                android.view.WindowManager.LayoutParams params = window.getAttributes();
                params.dimAmount = 0.7f;
                params.flags |= android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND;
                window.setAttributes(params);
            }
        }
    }


    public View onCreateView(@NonNull LayoutInflater inflater, @org.checkerframework.checker.nullness.qual.Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.dialog_fragment_qr_code_new, container, false);
        //  new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_emp_code_parent_layout));
        try {
            Bundle bundle = getArguments();


//            btnCancel = view.findViewById(R.id.btn_cancel_employee);

            ivQRCode = view.findViewById(R.id.iv_qr_code_transfer_in);
            LinearLayout llCancel = view.findViewById(R.id.ll_cancel);
            llCancel.setOnClickListener(v -> dismiss());

            TextView tvRouteName = view.findViewById(R.id.tv_route_name);
            TextView tvValidFor = view.findViewById(R.id.tv_valid_for);
            ImageView ivRotatingGradient = view.findViewById(R.id.iv_rotating_gradient);

            String routeCode = LoginSharedPref.getRouteCode() != null ? LoginSharedPref.getRouteCode() : "";
            String routeName = LoginSharedPref.getRouteName() != null ? LoginSharedPref.getRouteName() : "";
            tvRouteName.setText(routeCode + "- " + routeName);

            countDownTimer = new CountDownTimer(300000, 1000) {
                public void onTick(long millisUntilFinished) {
                    long minutes = (millisUntilFinished / 1000) / 60;
                    long seconds = (millisUntilFinished / 1000) % 60;
                    tvValidFor.setText(String.format(Locale.getDefault(), "%d:%02d", minutes, seconds));
                }

                public void onFinish() {
                    tvValidFor.setText("0:00");
                    dismiss();
                }
            }.start();

            ObjectAnimator textBlinkAnimator = ObjectAnimator.ofFloat(tvValidFor, "alpha", 1f, 0.3f, 1f);
            textBlinkAnimator.setDuration(1000);
            textBlinkAnimator.setRepeatCount(ValueAnimator.INFINITE);
            textBlinkAnimator.start();

            if (ivRotatingGradient != null) {
                ObjectAnimator rotation = ObjectAnimator.ofFloat(ivRotatingGradient, "rotation", 0f, 360f);
                rotation.setDuration(7000);
                rotation.setRepeatCount(ValueAnimator.INFINITE);
                rotation.setInterpolator(new android.view.animation.LinearInterpolator());
                rotation.start();
            }

            try {
                String str = generateQrData();
                ivQRCode.setImageBitmap(generateQrCode(str));
            } catch (WriterException e) {

                e.printStackTrace();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");

        }
        return view;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
     }

    private Bitmap generateQrCode(String str) throws WriterException {
        MultiFormatWriter multiFormatWriter = new MultiFormatWriter();
        Map<EncodeHintType, Object> hints = new HashMap<>();
        hints.put(EncodeHintType.MARGIN, 0); // Remove default white margin
        BitMatrix bitMatrix = multiFormatWriter.encode(str, BarcodeFormat.QR_CODE, 300, 300, hints);
        BarcodeEncoder barcodeEncoder = new BarcodeEncoder();
        Bitmap bitmap = barcodeEncoder.createBitmap(bitMatrix);
        return bitmap;
    }
    private String generateQrData() {

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US);
        String currentDateAndTime = sdf.format(new Date());

        JSONObject obj = new JSONObject();;
        try {
            obj.put("routeId", LoginSharedPref.getRouteId());
            obj.put("companyCode", LoginSharedPref.getRotCompanyCode());
            obj.put("generatedDate", currentDateAndTime);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return String.valueOf(obj);
    }
}
//}
