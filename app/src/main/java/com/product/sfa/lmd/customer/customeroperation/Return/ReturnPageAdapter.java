package com.product.sfa.lmd.customer.customeroperation.Return;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;


public class ReturnPageAdapter extends FragmentPagerAdapter {

    int tabcount;
    String customerId,transactionId,paymentType;


    public ReturnPageAdapter(@NonNull FragmentManager fm, int behavior, String customer_id, String transaction_Id,String payment_type) {
        super(fm, behavior);
        tabcount=behavior;
        customerId=customer_id;
        transactionId=transaction_Id;
        paymentType = payment_type;
    }

    @NonNull
    @Override
    public Fragment getItem(int position)
    {
        switch (position)
        {
            //case 0 : return new ReturnHeaderActivity();
            case 0 :
                Bundle bundle = new Bundle();
                bundle.putString("customerId", customerId);
                bundle.putString("transactionId", transactionId);
                bundle.putString("payment_type", paymentType);
                ReturnFragment fragobj = new ReturnFragment();
                fragobj.setArguments(bundle);
                return fragobj;
//                return new ReturnFragment();
            case 1 : Bundle bundle1 = new Bundle();
                bundle1.putString("customerId", customerId);
                bundle1.putString("transactionId", transactionId);
                bundle1.putString("payment_type", paymentType);
                ReturnApprovalFragment fragobj1 = new ReturnApprovalFragment();
                fragobj1.setArguments(bundle1);
                return fragobj1;
            default: return null;
        }
    }

    @Override
    public int getCount() {
        return tabcount;
    }
}
