package com.product.sfa.merchandising.schedulereturnrequest;


import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;

import android.os.Bundle;

import androidx.fragment.app.DialogFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;

import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.squareup.picasso.Picasso;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class ReasonImageFragment  extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners{

    static Context mContext;
    View view;

    Button btDone;
    ImageView ivImageReciept, iv_close_load_out_fragment;
    TextView tvItemCode,tvItemName,tv_select_reason,tv_reason;
    ReturnRequestImageListener listener1;
    LinearLayout li_add_receipt;


    Bitmap chequeImageBitmap;
    private Boolean isImageSet;

    String ItemCode,ItemName,pos,itemImg;

    Spinner spReason;
    SpinnerAdapter spReasonAdapter;
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();
    String img,Reason;


    public ReasonImageFragment() {
        // Required empty public constructor
    }
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        listener1 = (ReturnRequestImageListener) context;
        this.mContext = context;
//        listener1 = (ReturnRequestImageListener) context;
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
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_reason_image, container, false);
        try {
            Bundle bundle = getArguments();
            ReasonTableAdapter.init(mContext);
            if (bundle != null) {
                ItemCode = bundle.getString("itemcode");
                ItemName = bundle.getString("itemname");
                Reason = bundle.getString("Reason");
                pos = bundle.getString("pos");
                itemImg = bundle.getString("itemImg");
                // itemImg= getArguments().getByteArray("itemImg");
            }
            cast(view);
            //     setSpinnerReason();
            action();
            isImageSet = false;
            tvItemCode.setText(ItemCode);
            tvItemName.setText(ItemName);
            if (!itemImg.equals("")) {
                Picasso.get().load(String.valueOf(itemImg)).into(ivImageReciept);
                //  ivImageReciept.setImageBitmap(bitmap);
            } else {
                li_add_receipt.setVisibility(View.GONE);
            }
            if (!Reason.equals("0"))
                tv_select_reason.setText(ReasonTableAdapter.getSingleReasonName(Reason));
            else {
                tv_select_reason.setVisibility(View.GONE);
                tv_reason.setVisibility(View.GONE);
            }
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
                .with(mContext)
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

    private void action() {
        try {
            btDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {


                    dismiss();
                }
            });
            iv_close_load_out_fragment.setOnClickListener(new View.OnClickListener() {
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


    }
//    public interface ReturnRequestImageListener {
//
//        void confirms(String img,String reasonId);
//    }

    private void cast(View view) {
        try {
            spReason = view.findViewById(R.id.sp_categories);
            btDone = view.findViewById(R.id.btn_confirm_delivery_detail_fragment);
            ivImageReciept = view.findViewById(R.id.iv_add_receipt_ar_collection);
            tvItemCode = view.findViewById(R.id.tv_itmCode_delivery_detail_fragment);
            tvItemName = view.findViewById(R.id.tv_item_name_delivery_detail_fragment);
            li_add_receipt = view.findViewById(R.id.li_add_receipt);
            tv_select_reason = view.findViewById(R.id.tv_asset_names);
            tv_reason = view.findViewById(R.id.tv_select_reason);
            iv_close_load_out_fragment = view.findViewById(R.id.iv_close_load_out_fragment);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}