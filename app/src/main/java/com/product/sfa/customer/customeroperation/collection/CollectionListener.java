package com.product.sfa.customer.customeroperation.collection;

public interface CollectionListener {
    void delete(int pos);
    void viewPdf(int pos,String type);
    void edit(int pos,int pkey,String requestNo,String type);
}

