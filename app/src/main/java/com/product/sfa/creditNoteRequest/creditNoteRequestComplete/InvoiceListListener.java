package com.product.sfa.creditNoteRequest.creditNoteRequestComplete;

public interface InvoiceListListener {
    void InvoiceSelected(String pos ,String invId);
    void onItemSelected(String prdId, String prdCode, String prdName, String isWeighingItem);


}
