package com.product.sfa.customer.customeroperation.salesjob.selectinvoice.Promotion;

public interface ApprovalListener {
    void ApprovalData(int pos);
    void confirm(String hQty,String lQty,int pos,String reasonId);

}
