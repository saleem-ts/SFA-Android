package com.product.sfa.customer.customeroperation.salesjob;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;


public class ReturnPageAdapter extends FragmentPagerAdapter {
    int tabcount;
    String customerId,transactionId, retType,paymenttype,PageName;


    public ReturnPageAdapter(@NonNull FragmentManager fm, int behavior, String customer_id, String transaction_Id, String ret_Type, String payment_type, String page_Name) {
        super(fm, behavior);
        tabcount=behavior;
        customerId=customer_id;
        transactionId=transaction_Id;
        paymenttype=payment_type;
        PageName=page_Name;
        retType=ret_Type;
    }

    @Override
    public Fragment getItem(int position)
    {
        switch (position)
        {
            case 0 :
            Bundle bundle = new Bundle();
            bundle.putString("customer_id", customerId);
            bundle.putString("transaction_id", transactionId);
            bundle.putString("retType", retType);
                bundle.putString("PageName", PageName);
                bundle.putString("payment_type", paymenttype);
                ReturnHeaderFragment fragobj = new ReturnHeaderFragment();
            fragobj.setArguments(bundle);
            return fragobj;
            case 1 :

                Bundle bundle1 = new Bundle();
                bundle1.putString("customer_id", customerId);
                bundle1.putString("transaction_id", transactionId);
                bundle1.putString("retType", retType);
                bundle1.putString("PageName", PageName);
                bundle1.putString("payment_type", paymenttype);
                ApprovalFragment fragobj1 = new ApprovalFragment();
                fragobj1.setArguments(bundle1);
                return fragobj1;
               // return new ApprovalFragment();
            //case 1 : return new SelectRouteFragment();
            default: return null;
        }
    }

    @Override
    public int getCount() {
        return tabcount;
    }

}
