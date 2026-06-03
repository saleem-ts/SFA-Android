package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice;

public interface SalesListener {
    void PlusPressed(int pos);
    void SaveData(String Comment,String isPage);
    void callPopup(int pos);
    void ApprovalData(int pos);
}
