package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary;

public interface CashReceptListener {
    void saveReceptWithoutImageAttach(String cus_id,String imgReceipt, String imgReceipt2,String totalamt,String paymenttype,
                                      String transaction_id,String IsImageSet);
}
