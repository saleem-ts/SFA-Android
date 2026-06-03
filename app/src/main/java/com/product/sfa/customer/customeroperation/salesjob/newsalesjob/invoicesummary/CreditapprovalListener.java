package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary;

public interface CreditapprovalListener {
    void SendCreditApproval(String cus_id,String overridetype);
    void CollectionContinue(String cus_id,String key,String pass,String overridetype);
    void CollectionContinue(String cus_id,String key,String pass,String overridetype,String ooa_id);
    void garceAlert(String cus_id,String key,String pass,String overridetype,String totalinvamtnew,String cuscreditdays,String creditlimitdays,String usedcreditlimit,String  cuscreditlimit,String  creditlimit,String  orderamt,String totalinvamttopaid);

}
