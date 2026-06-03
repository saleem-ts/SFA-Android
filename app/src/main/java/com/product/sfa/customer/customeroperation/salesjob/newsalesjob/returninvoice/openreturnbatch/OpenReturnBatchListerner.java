package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnbatch;

public interface OpenReturnBatchListerner {
    void updateTotal();
    void updateTotalDecimal();
    void delete(int pos);
}
