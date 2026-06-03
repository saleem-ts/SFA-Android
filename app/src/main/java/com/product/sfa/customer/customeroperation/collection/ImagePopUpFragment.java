package com.product.sfa.customer.customeroperation.collection;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

public class ImagePopUpFragment extends DialogFragment {

    ImageView ivClose, ivItem;
    View view;
    TextView tvItemCode, tvItemName, tvItemUom, tvItemPrice;
    Context mContext;
    String image, itemCode, itemName, Desc;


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
                // set "origin" to top left corner, so to speak
                window.setGravity(Gravity.CENTER | Gravity.CENTER);
                window.setBackgroundDrawableResource(android.R.color.transparent);
            }
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        try {
            view = inflater.inflate(R.layout.fragment_image_pop_up, container, false);
            Bundle bundle = getArguments();
            if (bundle != null) {
                image = bundle.getString("image");
                itemCode = bundle.getString("itemCode");
                itemName = bundle.getString("itemName");
                Desc = bundle.getString("Desc");
            }
            cast(view);
            initView();
            listeners();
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
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
    }
    private void initView() {
//            if(!image.equals("")) {
//                Picasso.get().load(image).into(ivItem);
//            }
        Picasso.get()
                .load(image)
                //  .placeholder(R.drawable.actionhistory) // Your dummy image...
                .into(ivItem, new com.squareup.picasso.Callback() {
                    @Override
                    public void onSuccess() {
                        // Image is loaded successfully...
                    }

                    @Override
                    public void onError(Exception e) {
                        //   ivItem.setImageResource(R.drawable.calendar2);
                    }

                });

        tvItemCode.setText(itemCode);
        tvItemName.setText(itemName);
        tvItemUom.setText(Desc);

    }

    private void cast(View view) {
        ivClose = view.findViewById(R.id.iv_close);
        ivItem = view.findViewById(R.id.iv_item);
        tvItemCode = view.findViewById(R.id.tv_item_code);
        tvItemName = view.findViewById(R.id.tv_item_name);
        tvItemUom = view.findViewById(R.id.tv_item_uom);
        // tvItemPrice= view.findViewById(R.id.tv_item_price);
    }

    private void listeners() {
        ivClose.setOnClickListener(v -> {
            dismiss();
        });
    }
}