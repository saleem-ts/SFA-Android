package com.product.sfa.inventory.loadin.loadindetails;

import android.text.InputFilter;
import android.text.Spanned;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DecimalDigitsInputFilter implements InputFilter {

    private final Pattern mPattern;

    // allowDecimal = true/false
    // decimalDigits = number of digits after decimal
    public DecimalDigitsInputFilter(boolean allowDecimal, int decimalDigits) {
        if (allowDecimal) {
//            mPattern = Pattern.compile(
//                    "^\\d+(?:\\.\\d{0," + decimalDigits + "})?$"
//            );
            mPattern = Pattern.compile(
                    "^(?:\\d+|\\d*\\.\\d{0," + decimalDigits + "})$"
            );
        } else {
            mPattern = Pattern.compile("^\\d+$");
        }
    }

    @Override
    public CharSequence filter(CharSequence source, int start, int end,
                               Spanned dest, int dstart, int dend) {

        String newValue =
                dest.subSequence(0, dstart)
                        + source.toString()
                        + dest.subSequence(dend, dest.length());

        Matcher matcher = mPattern.matcher(newValue);
        return matcher.matches() ? null : "";
    }
}
