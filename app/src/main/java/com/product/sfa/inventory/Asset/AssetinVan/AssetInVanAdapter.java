package com.product.sfa.inventory.Asset.AssetinVan;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

public class AssetInVanAdapter extends FragmentPagerAdapter {

    int tabcount;


    public AssetInVanAdapter(@NonNull FragmentManager fm, int behavior) {
        super(fm, behavior);
        tabcount=behavior;
    }

    @NonNull
    @Override
    public Fragment getItem(int position)
    {
        switch (position)
        {
            case 0 : return new ReadyToDeliveryAssetFragmentNew();
            case 1 : return new AssetInvanReturnedFragmentNew();
            //case 1 : return new SelectRouteFragment();
            default: return null;
        }
    }

    @Override
    public int getCount() {
        return tabcount;
    }
}


