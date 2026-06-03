package com.product.sfa.KPIs.TargetNdGoals;

import com.github.mikephil.charting.formatter.ValueFormatter;

public class IntegerValueFormatter extends ValueFormatter {
    @Override
    public String getFormattedValue(float value) {
        // Format the value as an integer
        return String.valueOf((int)value);
}
}