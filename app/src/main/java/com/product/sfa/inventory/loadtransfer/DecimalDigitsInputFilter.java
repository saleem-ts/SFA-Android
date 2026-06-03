package com.product.sfa.inventory.loadtransfer;

import android.text.InputFilter;
import android.text.Spanned;

public class DecimalDigitsInputFilter implements InputFilter {
    private final boolean allowDecimal;

    public DecimalDigitsInputFilter(boolean allowDecimal) {
        this.allowDecimal = allowDecimal;
    }

    @Override
    public CharSequence filter(CharSequence source, int start, int end,
                               Spanned dest, int dstart, int dend) {
        if (!allowDecimal && source.toString().contains(".")) {
            return ""; // block '.' for non-kg items
        }
        return null; // keep original
    }
}
