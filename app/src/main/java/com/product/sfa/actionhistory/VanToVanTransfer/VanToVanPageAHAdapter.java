package com.product.sfa.actionhistory.VanToVanTransfer;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.product.sfa.actionhistory.VanToVanTransfer.TransferInAH.TransferInAHFragment;
import com.product.sfa.actionhistory.VanToVanTransfer.TransferOutAH.TransferOutHeaderAHFragment;

public class VanToVanPageAHAdapter extends FragmentPagerAdapter {

    int tabcount;


    public VanToVanPageAHAdapter(@NonNull FragmentManager fm, int behavior) {
        super(fm, behavior);
        tabcount=behavior;
    }

    @NonNull
    @Override
    public Fragment getItem(int position)
    {
        switch (position)
        {
            case 0 : return new TransferOutHeaderAHFragment();
            case 1 : return new TransferInAHFragment();
            //case 1 : return new SelectRouteFragment();
            default: return null;
        }
    }

    @Override
    public int getCount() {
        return tabcount;
    }
}