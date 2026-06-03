package com.product.sfa.lmd.Inventory.loadin.lmdHeaderNew;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TransferInFragment;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutHeadrFragment;

import org.checkerframework.checker.nullness.qual.NonNull;

public class LoadInLmdPagerAdapter extends FragmentStateAdapter {

    int tabcount;
    String empID;

    public LoadInLmdPagerAdapter(FragmentActivity fragmentActivity,String empID) {
        super(fragmentActivity);
        this.empID = empID;

    }

    @Override
    public Fragment createFragment(int position) {

        Bundle bundle = new Bundle();
        bundle.putString("empID", empID);

        if(position == 0){
            PreInvoicedFragment fragment = new PreInvoicedFragment();
            fragment.setArguments(bundle);
            return fragment;
        } else {
            DispatchedOrderFragment fragment = new DispatchedOrderFragment();
            fragment.setArguments(bundle);
            return fragment;
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}


