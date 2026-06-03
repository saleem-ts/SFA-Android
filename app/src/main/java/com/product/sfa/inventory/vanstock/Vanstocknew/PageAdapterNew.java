package com.product.sfa.inventory.vanstock.Vanstocknew;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.product.sfa.inventory.vanstock.Vanstocknew.badstock.NewVanBadStockFragment;
import com.product.sfa.inventory.vanstock.Vanstocknew.goodstock.NewVanGoodStockFragment;
import com.product.sfa.inventory.vanstock.badstock.VanBadStockFragment;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockFragment;

public class PageAdapterNew extends FragmentPagerAdapter {
    public PageAdapterNew(@NonNull FragmentManager fm) {
        super(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        if (position == 0) {
            return new NewVanGoodStockFragment();
        } else {
            return new NewVanBadStockFragment();
        }
    }

    @Override
    public int getCount() {
        return 2;
    }
    @Override
    public CharSequence getPageTitle(int position) {
        return ""; // Important for custom tabs
    }
}
