package com.product.sfa.customer.customeroperation.advancepayment;

public interface AdvancePaymentListener {
    void deleteAdvPayment(int Pos,String apNo);
    void viewPdfAdvPayment(int Pos,String apNo);
}
