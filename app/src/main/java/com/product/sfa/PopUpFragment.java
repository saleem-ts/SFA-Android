package com.product.sfa;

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

import org.checkerframework.checker.nullness.qual.NonNull;


public class PopUpFragment extends DialogFragment {

    Button rlProceed,rlCancel;
    View view;
    Context mContext;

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
        view =inflater.inflate(R.layout.fragment_pop_up, container, false);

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
            dismiss();
        });
    }
}