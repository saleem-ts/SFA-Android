package com.product.sfa.actionhistory.salesjob.salesjobdetail;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.fragment.app.DialogFragment;

import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayInputStream;

import javax.annotation.Nullable;


public class ShowImageDialogFragment2 extends DialogFragment {


    ImageView ivImage,ivclose;
    View view;
    Bitmap img;
    String image;


    public ShowImageDialogFragment2() {
    }


    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("image", image);

    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle bundle = getArguments();
        if (bundle != null) {
            image  = bundle.getString("image");


        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.dialog_fragment_show_image, container, false);
        ivImage = view.findViewById(R.id.iv_image);
        ivclose = view.findViewById(R.id.iv_close);
        byte[] decodedString = Base64.decode(image, Base64.DEFAULT);
        Bitmap decodedBitmap = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
        ivImage.setImageBitmap(decodedBitmap);
        ivclose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });

        return view;
    }

}