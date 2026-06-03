package com.product.sfa.inventory.VanToVanTransfer.TransferIn;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;

import androidx.fragment.app.DialogFragment;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.journeyapps.barcodescanner.BarcodeEncoder;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import javax.annotation.Nullable;

public class TransferInQrCodeDialogFragment extends DialogFragment {

    Context mContext;
    View view;
    ImageView ivQRCode,ivclose;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.dialog_fragment_qr_code, container, false);
        try{
        ivQRCode = view.findViewById(R.id.iv_qr_code_transfer_in);
        ivclose = view.findViewById(R.id.iv_close_transfer_in);
        try {
            String str = generateQrData();
            ivQRCode.setImageBitmap(generateQrCode(str));
        } catch (WriterException e) {

            e.printStackTrace();
        }

        ivclose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
        } catch (Exception ex) {
            ex.printStackTrace();

        }
        return view;
    }


    private Bitmap generateQrCode(String str) throws WriterException {
        MultiFormatWriter multiFormatWriter = new MultiFormatWriter();
        BitMatrix bitMatrix = multiFormatWriter.encode(str, BarcodeFormat.QR_CODE, 300, 300);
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
