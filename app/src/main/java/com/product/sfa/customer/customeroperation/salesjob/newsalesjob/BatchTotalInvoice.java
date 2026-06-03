package com.product.sfa.customer.customeroperation.salesjob.newsalesjob;

public interface BatchTotalInvoice {
    void updateTotal( );
    void updateTotalDb();
    void delete(int pos,String prmtrnid,int type);


}
