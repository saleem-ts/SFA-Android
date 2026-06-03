package com.product.sfa.creditNoteRequest.creditNoteRequestComplete;

public interface CreditNoteRequestListener {
    void PopUp(int pos);
    void cancel(int position);
    void confirm1(byte[] byteArray,String reasonId,String itemId,String invoice_Id,String invNo,String prd_Code,String Prd_Name,String Huom,String Luom,String HQty,String LQty,Double CreditAmount,String SoldValue);




}
