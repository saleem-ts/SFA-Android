package com.product.sfa.targetandgoals;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

public class PageAdapterTarget extends FragmentPagerAdapter
{
    int tabcount;

    public PageAdapterTarget(@NonNull FragmentManager fm, int behavior) {
        super(fm, behavior);
        tabcount=behavior;
    }

    @NonNull
    @Override
    public Fragment getItem(int position)
    {
        switch (position)
        {
            case 0 : return new DailyTargetFragment();
            case 1 : return new MonthlyTargetFragment();
            default: return null;
        }
    }

    @Override
    public int getCount() {
        return tabcount;
    }
}



