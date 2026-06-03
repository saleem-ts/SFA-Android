package com.product.sfa.customer.customeroperation.salesjob.selectinvoice;

public interface OrderDeliveryListener {
    void intentPage(int pos);
    void Createinvoice(int pos,String saltrxid);
    void cancelorder();
    void convertOrderType(String type,String approvalID);
    void selectcashType(String approvalId);
    void convertDelNote(String approvalID);
}
