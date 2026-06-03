package com.product.sfa.customer.customeroperation.collection;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.OptionsFragmentListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

public class OptionsFragment extends DialogFragment {

        TextView tvEdit, tvDelete;
        View view;
        OptionsFragmentListener listener;
        Context mContext;
        String pos,pKey;

        public void onAttach(@NonNull Context context) {
            super.onAttach(context);
            this.mContext = context;
            this.listener=(OptionsFragmentListener) context;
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
            try {
                view = inflater.inflate(R.layout.fragment_options, container, false);
                Bundle bundle = getArguments();
                pos = bundle.getString("pos", "");
                pKey = bundle.getString("pKey", "");
                tvEdit = view.findViewById(R.id.tv_edit_option_fragment);
                tvDelete = view.findViewById(R.id.tv_delete_option_fragment);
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

    private void listeners() {
            try {
                tvDelete.setOnClickListener(v -> {
                    listener.deleteTransaction(Integer.parseInt(pos));
                    dismiss();
                });
                tvEdit.setOnClickListener(v -> {
                    int pkey = Integer.parseInt(pKey);
                    int position = Integer.parseInt(pos);
                    listener.editPage(position, pkey);
                    dismiss();
                });
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
            }
    }
}