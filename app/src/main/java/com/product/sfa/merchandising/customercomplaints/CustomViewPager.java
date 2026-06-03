package com.product.sfa.merchandising.customercomplaints;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;


import androidx.viewpager.widget.ViewPager;

import org.checkerframework.checker.nullness.qual.NonNull;

import javax.annotation.Nullable;

public class CustomViewPager extends ViewPager {

    private boolean enabled;

    public CustomViewPager(@NonNull Context context) {
        super(context);
        this.enabled = true;
    }

    public CustomViewPager(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (this.enabled) {
            return super.onTouchEvent(event);
        }

        return false;
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent event) {
        if (this.enabled) {
            return super.onInterceptTouchEvent(event);
        }

        return false;
    }

    public void setPagingEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
