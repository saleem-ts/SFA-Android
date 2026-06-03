package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

import androidx.fragment.app.DialogFragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;


import com.product.sfa.R;

import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import javax.annotation.Nullable;


public class BadReturnImageFragment extends DialogFragment implements CustomAlertDialogOld.OnAlertButtonClickListeners{
    Context mContext;
    View view;
    Button btnCancel;
    ImageView ivCancel;


    TextView tvPrdCode,tvPrdName;
    ImageView ivImageReciept;
    byte[] img;
    String ItemId;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle bundle = getArguments();
        if (bundle != null) {
            img = bundle.getByteArray("img");
            ItemId = bundle.getString("itemId");
            //transaction_count = bundle.getString("transaction_count");
            //cusStartType = bundle.getString("cusStartType");
        }
    }
    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putByteArray("img", img);
        outState.putString("itemId", ItemId);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {


        view = inflater.inflate(R.layout.fragment_bad_return_image, container, false);
        try {
        RouteItemsTableAdapter.init(mContext);


            cast(view);
            action();
            // Assuming you have your Base64 encoded string in encodedReceipt

// Convert Base64 string back to a byte array
//        byte[] byteArrayReceipt = Base64.decode(encodedReceipt, Base64.DEFAULT);

// Convert byte array to Bitmap
            Bitmap decodedBitmap = BitmapFactory.decodeByteArray(img, 0, img.length);

// Assuming you have an ImageView in your layout with the ID "imageView"
//        ImageView imageView = findViewById(R.id.imageView); // Replace R.id.imageView with your ImageView's ID

// Set the Bitmap to the ImageView
            ivImageReciept.setImageBitmap(decodedBitmap);

            tvPrdCode.setText(RouteItemsTableAdapter.getSingleItemCode(ItemId));
            tvPrdName.setText(RouteItemsTableAdapter.getSingleItemName(ItemId));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }

        return view;
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }


    private void action() {
        try {

            btnCancel.setOnClickListener(v -> {
                dismiss();
            });
            ivCancel.setOnClickListener(new View.OnClickListener() {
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
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }

    }

    private void cast(View view) {
        try {
            tvPrdCode = view.findViewById(R.id.tv_itmCode_delivery_detail_fragment);
            tvPrdName = view.findViewById(R.id.tv_item_name_delivery_detail_fragment);
            ivImageReciept = view.findViewById(R.id.iv_add_receipt_ar_collection);
            btnCancel = view.findViewById(R.id.btn_confirm_delivery_detail_fragment);
            ivCancel = view.findViewById(R.id.iv_close_load_out_fragment);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }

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
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}