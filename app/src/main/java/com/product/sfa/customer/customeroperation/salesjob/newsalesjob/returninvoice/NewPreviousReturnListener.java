package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

public interface NewPreviousReturnListener {
//    void save(String remark);
    void TextChange(int pos,int index, String val);
    void cancel(int pos,String prmtrnid,int type);
    void PopUp(int pos);
}
