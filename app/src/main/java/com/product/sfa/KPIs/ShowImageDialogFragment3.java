package com.product.sfa.KPIs;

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
import com.squareup.picasso.Picasso;


public class ShowImageDialogFragment3 extends DialogFragment {


    ImageView ivImage,ivclose;
    View view;
    Bitmap img;
    String image;


    public ShowImageDialogFragment3() {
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

        if (!image.isEmpty()) {
            Picasso.get()
                    .load(image)  // Load image from URL
                    .into(ivImage);  // Set image into ImageView
        }
//        else {
//            ivImage.setVisibility(View.GONE);  // Hide ImageView if URL is empty
//        }

//        byte[] decodedString = Base64.decode(image, Base64.DEFAULT);
//        Bitmap decodedBitmap = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
//        ivImage.setImageBitmap(decodedBitmap);
        ivclose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });

        return view;
    }

}