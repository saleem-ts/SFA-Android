package com.product.sfa.lmd.kpi.Return;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.product.sfa.KPIs.OrderDeliveryStatus.PendingDeliveryFragment;

import org.checkerframework.checker.nullness.qual.NonNull;

public class KPIReturnAdapter extends FragmentPagerAdapter {
    int tabcount;
    String type,customer_id;


    public KPIReturnAdapter(@NonNull FragmentManager fm, int tabCount,String customer_id) {
        super(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
        this.tabcount=tabCount;
        this.customer_id=customer_id;
    }

    @NonNull
    @Override
    public Fragment getItem(int position)
    {
        switch (position)
        {
            case 0: {
                WithInvoiceReturnFragment fragment = new WithInvoiceReturnFragment();
                Bundle bundle = new Bundle();
                bundle.putString("type", type);
                bundle.putString("customer_id", customer_id);
                fragment.setArguments(bundle);
                return fragment;
            }

            case 1 : {
                WithOutInvoiceReturnFragment fragment = new WithOutInvoiceReturnFragment();
                Bundle bundle = new Bundle();
                bundle.putString("type", type);
                bundle.putString("customer_id", customer_id);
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
