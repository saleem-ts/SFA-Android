package com.product.sfa.customer.customeroperation.salesjob;

public interface DeliveryMenuListener {
    void deleteDelivery(int pos,String delNo);
    void voidMenu(int Pos,String apNo);
    void invoicegenerateTD(int pos,String delNo);
    void alertmsg();
}
