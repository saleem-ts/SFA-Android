package com.product.sfa.inventory.vanstock;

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
import android.widget.Button;

import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;


public class CovertoOpeningStockFragment extends DialogFragment {

    Button rlProceed,rlCancel;
    View view;
    Context mContext;
    String status,loh_Id;
    ConvertToOpeningStockListener listener;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (ConvertToOpeningStockListener) context;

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
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle bundle = getArguments();
        if (bundle != null) {
            status = bundle.getString("status");
            loh_Id = bundle.getString("loh_Id");
        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("status", status);
        outState.putString("loh_Id", loh_Id);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        setCancelable(false);

        // Inflate the layout for this fragment
        view =inflater.inflate(R.layout.fragment_coverto_opening_stock, container, false);

        cast(view);
        listeners();
        return view;
    }
    private void cast(View view) {
        rlProceed= view.findViewById(R.id.btn_confirm);
        rlCancel= view.findViewById(R.id.btn_cancel);
    }
    private void listeners() {
        rlProceed.setOnClickListener(v -> {
            listener.ConvertToOpeningStock(status,loh_Id);
            dismiss();
        });
    }
}