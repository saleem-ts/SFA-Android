package com.product.sfa.KPIs.coupon.retBottle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TransferInFragment;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutHeadrFragment;

import org.checkerframework.checker.nullness.qual.NonNull;

public class RetBottlePageAdapter extends FragmentPagerAdapter {

    int tabcount;


    public RetBottlePageAdapter(@NonNull FragmentManager fm, int behavior) {
        super(fm, behavior);
        tabcount=behavior;
    }

    @NonNull
    @Override
    public Fragment getItem(int position)
    {
        switch (position)
        {
            case 0 : return new OverViewFragment();
           case 1 : return new RetTransactionFragment();
            //case 1 : return new SelectRouteFragment();
            default: return null;
        }
    }

    @Override
    public int getCount() {
        return tabcount;
    }
}


