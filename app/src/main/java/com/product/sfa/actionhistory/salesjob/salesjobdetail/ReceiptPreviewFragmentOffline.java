package com.product.sfa.actionhistory.salesjob.salesjobdetail;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;

import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.sqlite.adapter.DeliverNewAssetTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

public class ReceiptPreviewFragmentOffline extends DialogFragment{
    Context mContext;
    View view;
    ImageView ivCancel;
    RecyclerView rvImageTaken;
    Button btnCancel;
    byte[] img;
    String ItemId;
    RecyclerView.LayoutManager layoutManager;
    ProgressBar progressBar;
    private static  String KEY_IMAGES = "images";
    private ArrayList<String> imageList;
    private ReceiptPreviewAdapterOffline receiptAdapter;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RouteItemsTableAdapter.init(mContext);
        DeliverNewAssetTableAdapter.init(mContext);
        Bundle bundle = getArguments();
        if (bundle != null) {

            imageList = getArguments().getStringArrayList(KEY_IMAGES);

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


        view = inflater.inflate(R.layout.fragment_receipt_preview, container, false);

        cast(view);
        action();
        return view;
    }
    public static ReceiptPreviewFragmentOffline newInstance(ArrayList<String> images) {
        ReceiptPreviewFragmentOffline fragment = new ReceiptPreviewFragmentOffline();
        Bundle bundle = new Bundle();
        bundle.putStringArrayList(KEY_IMAGES, images);
        fragment.setArguments(bundle);
        return fragment;
    }

    private void action() {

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

    private void cast(View view) {

        rvImageTaken = view.findViewById(R.id.rv_imageTaken);
        ivCancel = view.findViewById(R.id.iv_close_load_out_fragment);
        btnCancel = view.findViewById(R.id.btn_deliver_delivery_detail_fragment);
        layoutManager = new GridLayoutManager(mContext, 2);
        rvImageTaken.setLayoutManager(layoutManager);
        receiptAdapter = new ReceiptPreviewAdapterOffline(imageList, mContext,getParentFragmentManager());
        rvImageTaken.setAdapter(receiptAdapter);
        progressBar= new ProgressBar(mContext);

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


}