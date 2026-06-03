package com.product.sfa.utils.multilanguage;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class DialogFragmentChild extends DialogFragment {

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LanguageManager languageManager = new LanguageManager(getContext().getApplicationContext());
        languageManager.updateResources(languageManager.getLang());
    }
}
