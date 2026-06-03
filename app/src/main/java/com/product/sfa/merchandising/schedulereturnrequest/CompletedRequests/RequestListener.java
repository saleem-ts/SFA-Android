package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests;

public interface RequestListener {
    void PopUp(int pos);
    void cancel(int position);

    void confirm1(byte[] byteArray, String id, String itemId, String invoice_id, String invNo, String prd_code, String prd_name,String Prd_Spec, String type, String huom, String luom, String hQty, String lQty, String casePrice, String piecePrice, String amount);
}
