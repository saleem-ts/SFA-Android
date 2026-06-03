package com.product.sfa.inventory.inventoryreconfirmation.inventoryreconnew;

import android.text.InputFilter;
import android.text.Spanned;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DecimalDigitsFilterInv implements InputFilter {
    private Pattern mPattern;

    public DecimalDigitsFilterInv(int digitsBeforeZero, int digitsAfterZero) {
        mPattern = Pattern.compile(
                "[0-9]{0," + digitsBeforeZero + "}+((\\.[0-9]{0," + digitsAfterZero + "})?)||(\\.)?");
    }
    public CharSequence filter(CharSequence source, int start, int end,
                               Spanned dest, int dstart, int dend) {
        String newString = dest.subSequence(0, dstart).toString()
                + source.subSequence(start, end)
                + dest.subSequence(dend, dest.length());

        Matcher matcher = mPattern.matcher(newString);

        if (!matcher.matches())
            return "";
        return null;
    }
}
