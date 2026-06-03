package com.product.sfa;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RadioButton;
import android.widget.TextView;

import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;

import org.checkerframework.checker.nullness.qual.NonNull;


public class LanguageFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners{

    RadioButton rBtnEnglish, rBtnArabic;
    TextView tvAppLanguage;
    View view;
    Context mContext;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        //this.listeners = (HomeMenuListeners) context;
    }


    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                // set "origin" to top left corner, so to speak
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_language, container, false);
        tvAppLanguage = view.findViewById(R.id.tv_app_language_select_language);
       rBtnArabic = view.findViewById(R.id.rbtn_arabic_select_language);
        rBtnEnglish = view.findViewById(R.id.rbtn_english_select_language);

//        if(LoginSharedPref.getLanguage().equals("Eng")){
//            rBtnEnglish.setChecked(true);
//            rBtnArabic.setChecked(false);
//        }
//        else {
//            rBtnEnglish.setChecked(false);
//            rBtnArabic.setChecked(true);
//        }


        rBtnEnglish.setOnClickListener(v -> {
                showAlertDialog(getString(R.string.Alert), getString(R.string.are_you_sure_you_want_to_go_back), getString(R.string.confirm), getString(R.string.cancel), "english",null);
        });
        rBtnArabic.setOnClickListener(v -> {
            showAlertDialog(getString(R.string.Alert), getString(R.string.are_you_sure_you_want_to_go_back), getString(R.string.confirm), getString(R.string.cancel), "arabic",null);

        });


        return view;
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(getContext())
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("english")) {
            if (rBtnEnglish.isChecked()) {
                rBtnArabic.setChecked(false);
//                LoginSharedPref.setLanguage("Eng");
            }
//            Intent intent = new Intent(mContext.getApplicationContext(), HomeActivity.class);
            Intent intent = new Intent(mContext.getApplicationContext(), NewHomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            intent.putExtra("Exit",true);
            startActivity(intent);
        }
        else if(String.valueOf(tag).equals("arabic")) {
            if (rBtnArabic.isChecked()) {
                rBtnEnglish.setChecked(false);
//                LoginSharedPref.setLanguage("Arabic");
            }
//            Intent intent = new Intent(mContext.getApplicationContext(), HomeActivity.class);
            Intent intent = new Intent(mContext.getApplicationContext(), NewHomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            intent.putExtra("Exit",true);
            startActivity(intent);
        }


    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

     dismiss();
    }
}