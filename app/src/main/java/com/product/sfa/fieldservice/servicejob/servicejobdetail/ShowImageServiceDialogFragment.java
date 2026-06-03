package com.product.sfa.fieldservice.servicejob.servicejobdetail;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.fragment.app.DialogFragment;

import com.product.sfa.R;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import javax.annotation.Nullable;


public class ShowImageServiceDialogFragment extends DialogFragmentChild {


    ImageView ivImage,ivclose;
    View view;
    String imageUrl;
    Bitmap img;
    byte[] byteArray;


    public ShowImageServiceDialogFragment() {
    }


    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("image", imageUrl);

    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle bundle = getArguments();
        if (bundle != null) {
            imageUrl  = bundle.getString("image");


        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.dialog_fragment_show_image, container, false);
        ivImage = view.findViewById(R.id.iv_image);
        ivclose = view.findViewById(R.id.iv_close);
        Picasso.get()
                .load(imageUrl)
                .into(ivImage, new com.squareup.picasso.Callback() {
                    @Override
                    public void onSuccess() {
                    }

                    @Override
                    public void onError(Exception e) {
                    }

                });
        ivclose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });

        return view;
    }

}
