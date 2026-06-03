package com.product.sfa.lmd.customer.customeroperation.delivery;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

import androidx.viewpager.widget.ViewPager;

public class DeliveryBatchHeaderPager  extends ViewPager {

    private boolean swipeable;

    public DeliveryBatchHeaderPager(Context context) {
        super(context);
        swipeable = true;
    }

    public DeliveryBatchHeaderPager(Context context, AttributeSet attrs) {
        super(context, attrs);
        swipeable = true;

    }
    @Override
    public boolean onTouchEvent(MotionEvent event) {
        return swipeable && super.onTouchEvent(event);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent event) {
        return swipeable && super.onInterceptTouchEvent(event);
    }

    public void setSwipeEnabled(boolean swipeEnabled) {
        swipeable = swipeEnabled;
    }
}

