package com.product.sfa.customer.customeroperation.customerprofile.securityDeposit;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

public class SecurityDepositHeaderAdapter extends FragmentPagerAdapter {

    int tabcount;
    String customerId;


    public SecurityDepositHeaderAdapter(@NonNull FragmentManager fm, int behavior,String customerId) {
        super(fm, behavior);
        tabcount=behavior;
        this.customerId = customerId;
    }

    @NonNull
    @Override
    public Fragment getItem(int position)
    {
        switch (position)
        {
            case 0: {
                AvailableCouponFragment fragment = new AvailableCouponFragment();
                Bundle bundle = new Bundle();
                bundle.putString("customerId", customerId); // pass your customerId here
                fragment.setArguments(bundle);
                return fragment;
            }
//            case 1 : return new AssetInvanReturnedFragment();
            //case 1 : return new SelectRouteFragment();
            case 1 : {
                CurrentRBStockFragment fragment = new CurrentRBStockFragment();
                Bundle bundle = new Bundle();
                bundle.putString("customerId", customerId); // pass your customerId here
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


