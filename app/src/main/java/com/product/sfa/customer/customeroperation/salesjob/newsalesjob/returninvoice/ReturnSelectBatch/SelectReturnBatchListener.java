package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch;

public interface SelectReturnBatchListener {
    void SelectItem(int pos,String batchCode,String batchExpDate,String elgQty,String uomId,String uom,String ItemId,String ItemName,String Spec,String isPage,String weighingItem);

}
