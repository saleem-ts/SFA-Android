package com.product.sfa;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.product.sfa.inventory.vanstock.badstock.VanBadStockFragment;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockFragment;

import org.checkerframework.checker.nullness.qual.NonNull;

public class PageAdapter extends FragmentPagerAdapter
{
    int tabcount;

    public PageAdapter(@NonNull FragmentManager fm, int behavior) {
        super(fm, behavior);
        tabcount=behavior;
    }

    @NonNull
    @Override
    public Fragment getItem(int position)
    {
        switch (position)
        {
            case 0 : return new VanGoodStockFragment();
            case 1 : return new VanBadStockFragment();
            default: return null;
        }
    }

    @Override
    public int getCount() {
        return tabcount;
    }
}

