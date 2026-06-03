package com.product.sfa.lmd.Inventory.loadin.lmdHeaderNew;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.product.sfa.lmd.customer.customeroperation.delivery.DeliveryApprovalFragment;
import com.product.sfa.lmd.customer.customeroperation.delivery.DispatchedFragment;
import com.product.sfa.lmd.customer.customeroperation.delivery.summary.DeliveredFragment;
import com.product.sfa.login.LoginSharedPref;


public class LoadInHeaderPageAdapter extends FragmentPagerAdapter {

    int tabcount;
    String customerid,transactionId;

    public LoadInHeaderPageAdapter(FragmentManager fm, int behavior, String customer_id, String transaction_Id) {
        super(fm, behavior);
        tabcount=behavior;
        customerid=customer_id;
        transactionId=transaction_Id;
    }

    @Override
    public Fragment getItem(int position)
    {

        switch (position)
        {

            case 0 : //return
                LoginSharedPref.setDeliveryTab("0");
                Bundle bundle = new Bundle();
                bundle.putString("customer_id", customerid);
                bundle.putString("transactionId", transactionId);
                DispatchedFragment fragobj = new DispatchedFragment();
                fragobj.setArguments(bundle);
                return fragobj;
            //new DispatchedFragment(customerid);
            case 1 :
                Bundle bundle3 = new Bundle();
                LoginSharedPref.setDeliveryTab("1");
                Bundle bundle2 = new Bundle();
                bundle2.putString("customer_id", customerid);
                bundle2.putString("transactionId", transactionId);
                DeliveryApprovalFragment fragobj1 = new DeliveryApprovalFragment();
                fragobj1.setArguments(bundle2);
                return fragobj1;
            case 2 :
                LoginSharedPref.setDeliveryTab("2");
                Bundle bundle4 = new Bundle();
                bundle4.putString("customer_id", customerid);
                bundle4.putString("transactionId", transactionId);
                DeliveredFragment fragobj3 = new DeliveredFragment();
                fragobj3.setArguments(bundle4);
                return fragobj3;

            default: return null;
        }
    }

    @Override
    public int getCount() {
        return tabcount;
    }


}


