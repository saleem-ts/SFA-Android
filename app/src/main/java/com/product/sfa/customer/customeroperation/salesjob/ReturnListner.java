package com.product.sfa.customer.customeroperation.salesjob;

public interface ReturnListner {
    void OpenPopup(int pos,int index);
    void deleteDelivery(int pos,String delNo);
    void ApprovalData(int pos);
    void confirm(String hQty,String lQty,int pos);
}
