package com.product.sfa.merchandising.schedulereturnrequest;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;


import javax.annotation.Nullable;


public class ShowImageUrlDialogFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners{


    ImageView ivImage,ivclose;
    View view;
    String attachment;


    public ShowImageUrlDialogFragment() {
    }


    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("image", attachment);

    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle bundle = getArguments();
        if (bundle != null) {
            attachment  = bundle.getString("image");


        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.dialog_fragment_show_image_from_url, container, false);
        try {
            ivImage = view.findViewById(R.id.iv_image);
            ivclose = view.findViewById(R.id.iv_close);
            if (!attachment.equals(""))
                Picasso.get().load(String.valueOf(attachment)).into(ivImage);

            ivclose.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dismiss();
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }

        return view;
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, String supp) {
        new CustomAlertDialog.Builder()
                .with(getContext())
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supp)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}