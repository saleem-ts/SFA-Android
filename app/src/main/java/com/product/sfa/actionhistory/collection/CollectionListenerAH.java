package com.product.sfa.actionhistory.collection;

public interface CollectionListenerAH {
    void delete(int pos);
    void viewPdf(int pos);
    void edit(int pos,int pkey,String requestNo);
}

