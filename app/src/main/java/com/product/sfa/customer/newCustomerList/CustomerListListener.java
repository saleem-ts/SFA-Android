package com.product.sfa.customer.newCustomerList;

public interface CustomerListListener {
    void OnClick();
    void popupforseqoverride(String custid,String custcode,String cusname,String cusnamearb,String transcount,String trnid,int prevsequence,int currentseq);
    void sequenceapprovalpage(String custid,String custcode,String cusname,String cusnamearb,String transcount,String trnid);
}
