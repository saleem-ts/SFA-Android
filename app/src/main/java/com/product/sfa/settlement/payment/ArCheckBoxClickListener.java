package com.product.sfa.settlement.payment;

public interface ArCheckBoxClickListener {

    void checkBoxClicked(int pos,String status);
    void Click(String bankid,String id,String chequeno,String chequedate,String type,String amt);
    void finish();
}
