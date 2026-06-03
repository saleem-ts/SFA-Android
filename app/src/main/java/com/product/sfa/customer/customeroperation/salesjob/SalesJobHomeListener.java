package com.product.sfa.customer.customeroperation.salesjob;

public interface SalesJobHomeListener {
    void deleteInvoice(int pos,String invNo);
    void viewPDFInvoice(int pos,String invNo,String DelNoteInvoiceType);

    void deleteOnlineInvoice(int pos,String invNo);
}
