package com.product.sfa.actionhistory.salesjob;

public interface AHSalesJobListener {
    void viewPDFInvoice(int pos,String invNo,String DelNoteInvoiceType);
    void delete(int pos);
}
