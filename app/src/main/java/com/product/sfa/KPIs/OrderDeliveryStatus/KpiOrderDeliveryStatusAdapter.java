package com.product.sfa.KPIs.OrderDeliveryStatus;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.product.sfa.customer.customeroperation.customerprofile.securityDeposit.AvailableCouponFragment;
import com.product.sfa.customer.customeroperation.customerprofile.securityDeposit.CurrentRBStockFragment;

import org.checkerframework.checker.nullness.qual.NonNull;

public class KpiOrderDeliveryStatusAdapter extends FragmentPagerAdapter {

    int tabcount;
    String type;


    public KpiOrderDeliveryStatusAdapter(@NonNull FragmentManager fm, int behavior, String type) {
        super(fm, behavior);
        tabcount=behavior;
        this.type = type;
    }

    @NonNull
    @Override
    public Fragment getItem(int position)
    {
        switch (position)
        {
            case 0: {
                TodaysDeliveryFragment fragment = new TodaysDeliveryFragment();
                Bundle bundle = new Bundle();
                bundle.putString("type", type);
                fragment.setArguments(bundle);
                return fragment;
            }

            case 1 : {
                PendingDeliveryFragment fragment = new PendingDeliveryFragment();
                Bundle bundle = new Bundle();
                bundle.putString("type", type);
                fragment.setArguments(bundle);
                return fragment;
            }
            default: return null;
        }
    }

    @Override
    public int getCount() {
        return tabcount;
    }
}


