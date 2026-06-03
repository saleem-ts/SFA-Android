package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

public interface ApprovalListener {
    void ApprovalData(int pos);
    void confirm(String hQty,String lQty,int pos,String reasonId);

}
