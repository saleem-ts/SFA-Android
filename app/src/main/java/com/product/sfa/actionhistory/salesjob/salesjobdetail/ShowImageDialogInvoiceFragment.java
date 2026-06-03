package com.product.sfa.actionhistory.salesjob.salesjobdetail;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;


import com.product.sfa.R;


public class ShowImageDialogInvoiceFragment extends DialogFragment {

    ImageView ivImage,ivclose;
    View view;
    Bitmap img;
    String base64;


    public ShowImageDialogInvoiceFragment() {
    }


    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("image", base64);

    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle bundle = getArguments();
        if (bundle != null) {
            base64 = bundle.getString("image");


        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.dialog_fragment_show_image, container, false);
        ivImage = view.findViewById(R.id.iv_image);
        ivclose = view.findViewById(R.id.iv_close);
        byte[] byteArray = Base64.decode(base64,Base64.DEFAULT);
        Bitmap bitmap = BitmapFactory.decodeByteArray(byteArray,0,byteArray.length);
        ivImage.setImageBitmap(bitmap);
//        ByteArrayInputStream imageStream = new ByteArrayInputStream(base64);
//        img = BitmapFactory.decodeByteArray(base64,0, base64.length);
//        ivImage.setImageBitmap(img);
        ivclose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });

        return view;
    }
}