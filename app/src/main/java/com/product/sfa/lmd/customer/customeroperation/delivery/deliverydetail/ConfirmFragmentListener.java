package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

public interface ConfirmFragmentListener {
    void confirmFragment();
    void convertDelNote(String approvalID);
    void selectcashType(String approvalID);
    void convertOrderType(String type,String approvalID);
}
