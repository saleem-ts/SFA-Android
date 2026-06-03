package com.product.sfa.inventory.loadin;

import android.text.InputFilter;
import android.text.Spanned;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DecimalDigitsInputFilter implements InputFilter {
    private final Pattern mPattern;

    public DecimalDigitsInputFilter(int digitsBeforeDecimal, int digitsAfterDecimal) {
        // e.g. [0-9]{0,7}(\.[0-9]{0,3})?
        mPattern = Pattern.compile("[0-9]{0," + digitsBeforeDecimal + "}(\\.[0-9]{0," + digitsAfterDecimal + "})?");
    }

    @Override
    public CharSequence filter(CharSequence source, int start, int end,
                               Spanned dest, int dstart, int dend) {
        // Build the resulting text
        String newText = dest.subSequence(0, dstart)
                + source.subSequence(start, end).toString()
                + dest.subSequence(dend, dest.length());

        // If user types just "." as first char -> convert to "0."
        if (newText.equals(".")) {
            return "0.";
        }

        // If matches pattern -> accept (return null). Otherwise block (return empty string)
        Matcher matcher = mPattern.matcher(newText);
        if (matcher.matches()) {
            return null;
        } else {
            return "";
        }
    }

}
