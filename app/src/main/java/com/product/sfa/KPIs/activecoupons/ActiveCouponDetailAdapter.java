package com.product.sfa.KPIs.activecoupons;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.product.sfa.customer.customeroperation.customerprofile.securityDeposit.AvailableCouponFragment;
import com.product.sfa.customer.customeroperation.customerprofile.securityDeposit.CurrentRBStockFragment;

import org.checkerframework.checker.nullness.qual.NonNull;

public class ActiveCouponDetailAdapter extends FragmentPagerAdapter {

    int tabcount;
    String customerId;


    public ActiveCouponDetailAdapter(@NonNull FragmentManager fm, int behavior, String customerId) {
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
                AvailableCouponFragmentkpi fragment = new AvailableCouponFragmentkpi();
                Bundle bundle = new Bundle();
                bundle.putString("customerId", customerId);
                fragment.setArguments(bundle);
                return fragment;
            }
//            case 1 : return new AssetInvanReturnedFragment();
            //case 1 : return new SelectRouteFragment();
            case 1 : {
                CurrentRBStockFragmentKPI fragment = new CurrentRBStockFragmentKPI();
                Bundle bundle = new Bundle();
                bundle.putString("customerId", customerId);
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


