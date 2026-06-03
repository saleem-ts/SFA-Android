package com.product.sfa.lmd.customer.customeroperation.Return;

public class ReturnDataModel {


    String returnNumber, date, invoiceNumber,weighing_item,spec,catId,subCatId,requestNumber,cusId,itemDesc,approvalStatus,requestId,ret_id;
    String  itemCode, itemName,status,itemId,req_h_uom_name,req_l_uom_name,req_h_qty,req_l_qty,req_h_uom_id,req_l_uom_id,index,
            ret_h_uom_name,ret_l_uom_name,ret_h_qty,ret_l_qty,ret_h_uom_id,ret_l_uom_id,reasonId,excessQty,returnId,ApprovalRemark,
            adj_h_uom_name,adj_l_uom_name,adj_h_qty,adj_l_qty,adj_h_uom_id,adj_l_uom_id,ret_h_uom_upc,ret_l_uom_upc,req_h_uom_upc,req_l_uom_upc,adj_h_uom_upc,adj_l_uom_upc,cusName,cusCode;
    String isHelper;
    String itemNameArabic;
    String itemDescArabic;
    String itemImage;
    String rrdID;
    String isBatch;
    String sldID;
    String time;
    String dspID;
    String dispatchNumber;

    public String getReturnType() {
        return ReturnType;
    }

    public void setReturnType(String returnType) {
        ReturnType = returnType;
    }

    String ReturnType;

    public String getFin_h_uom_name() {
        return fin_h_uom_name;
    }

    public void setFin_h_uom_name(String fin_h_uom_name) {
        this.fin_h_uom_name = fin_h_uom_name;
    }

    public String getFin_l_uom_name() {
        return fin_l_uom_name;
    }

    public void setFin_l_uom_name(String fin_l_uom_name) {
        this.fin_l_uom_name = fin_l_uom_name;
    }

    public String getFin_h_qty() {
        return fin_h_qty;
    }

    public void setFin_h_qty(String fin_h_qty) {
        this.fin_h_qty = fin_h_qty;
    }

    public String getFin_l_qty() {
        return fin_l_qty;
    }

    public void setFin_l_qty(String fin_l_qty) {
        this.fin_l_qty = fin_l_qty;
    }

    public String getFin_h_uom_id() {
        return fin_h_uom_id;
    }

    public void setFin_h_uom_id(String fin_h_uom_id) {
        this.fin_h_uom_id = fin_h_uom_id;
    }

    public String getFin_l_uom_id() {
        return fin_l_uom_id;
    }

    public void setFin_l_uom_id(String fin_l_uom_id) {
        this.fin_l_uom_id = fin_l_uom_id;
    }

    String fin_h_uom_name;
    String fin_l_uom_name;
    String fin_h_qty;
    String fin_l_qty;
    String fin_h_uom_id;
    String fin_l_uom_id;

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getDspID() {
        return dspID;
    }

    public void setDspID(String dspID) {
        this.dspID = dspID;
    }

    public String getDispatchNumber() {
        return dispatchNumber;
    }

    public void setDispatchNumber(String dispatchNumber) {
        this.dispatchNumber = dispatchNumber;
    }

    public String getReadyToLoadOut() {
        return readyToLoadOut;
    }

    public void setReadyToLoadOut(String readyToLoadOut) {
        this.readyToLoadOut = readyToLoadOut;
    }

    String readyToLoadOut;

    public String getItemNameArabic() {
        return itemNameArabic;
    }

    public void setItemNameArabic(String itemNameArabic) {
        this.itemNameArabic = itemNameArabic;
    }

    public String getItemDescArabic() {
        return itemDescArabic;
    }

    public void setItemDescArabic(String itemDescArabic) {
        this.itemDescArabic = itemDescArabic;
    }

    public String getItemImage() {
        return itemImage;
    }

    public void setItemImage(String itemImage) {
        this.itemImage = itemImage;
    }

    public String getRrdID() {
        return rrdID;
    }

    public void setRrdID(String rrdID) {
        this.rrdID = rrdID;
    }

    public String getIsBatch() {
        return isBatch;
    }

    public void setIsBatch(String isBatch) {
        this.isBatch = isBatch;
    }

    public String getSldID() {
        return sldID;
    }

    public void setSldID(String sldID) {
        this.sldID = sldID;
    }

    public String getBaseUom() {
        return baseUom;
    }

    public void setBaseUom(String baseUom) {
        this.baseUom = baseUom;
    }

    String baseUom;

    public String getBrandId() {
        return brandId;
    }

    public void setBrandId(String brandId) {
        this.brandId = brandId;
    }

    String brandId;

    public String getSalID() {
        return salID;
    }

    public void setSalID(String salID) {
        this.salID = salID;
    }

    String salID;
    String helper;

    public String getApprovalTransId() {
        return ApprovalTransId;
    }

    public void setApprovalTransId(String approvalTransId) {
        ApprovalTransId = approvalTransId;
    }

    String ApprovalTransId;
    String lineNumber;

    public String getReasonCode() {
        return ReasonCode;
    }

    public void setReasonCode(String reasonCode) {
        ReasonCode = reasonCode;
    }

    public String getReasonName() {
        return ReasonName;
    }

    public void setReasonName(String reasonName) {
        ReasonName = reasonName;
    }

    String ReasonCode;
    String ReasonName;
    String rrh_ID, rrh_RequestNumber, inv_InvoiceID, Date, Type, Status, csh_ID, csh_Code, csh_Name, cus_ID, cus_Code, cus_Name;

    public String getRrh_ID() {
        return rrh_ID;
    }

    public void setRrh_ID(String rrh_ID) {
        this.rrh_ID = rrh_ID;
    }

    public String getRrh_RequestNumber() {
        return rrh_RequestNumber;
    }

    public void setRrh_RequestNumber(String rrh_RequestNumber) {
        this.rrh_RequestNumber = rrh_RequestNumber;
    }

    public String getInv_InvoiceID() {
        return inv_InvoiceID;
    }

    public void setInv_InvoiceID(String inv_InvoiceID) {
        this.inv_InvoiceID = inv_InvoiceID;
    }

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }

    public String getCsh_ID() {
        return csh_ID;
    }

    public void setCsh_ID(String csh_ID) {
        this.csh_ID = csh_ID;
    }

    public String getCsh_Code() {
        return csh_Code;
    }

    public void setCsh_Code(String csh_Code) {
        this.csh_Code = csh_Code;
    }

    public String getCsh_Name() {
        return csh_Name;
    }

    public void setCsh_Name(String csh_Name) {
        this.csh_Name = csh_Name;
    }

    public String getCus_ID() {
        return cus_ID;
    }

    public void setCus_ID(String cus_ID) {
        this.cus_ID = cus_ID;
    }

    public String getCus_Code() {
        return cus_Code;
    }

    public void setCus_Code(String cus_Code) {
        this.cus_Code = cus_Code;
    }

    public String getCus_Name() {
        return cus_Name;
    }

    public void setCus_Name(String cus_Name) {
        this.cus_Name = cus_Name;
    }

    public String getIsHelper() {
        return isHelper;
    }

    public void setIsHelper(String isHelper) {
        this.isHelper = isHelper;
    }

    String IsChecked;

    public String getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(String lineNumber) {
        this.lineNumber = lineNumber;
    }

    public String getIsChecked() {
        return IsChecked;
    }

    public void setIsChecked(String isChecked) {
        IsChecked = isChecked;
    }
    public String getHelper() {
        return helper;
    }

    public void setHelper(String helper) {
        this.helper = helper;
    }

    public String getCusName() {
        return cusName;
    }

    public void setCusName(String cusName) {
        this.cusName = cusName;
    }

    public String getCusCode() {
        return cusCode;
    }

    public void setCusCode(String cusCode) {
        this.cusCode = cusCode;
    }

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }

    public String getStatus() {
        return status;
    }

    public String getCusId() {
        return cusId;
    }

    public String getRet_id() {
        return ret_id;
    }

    public void setRet_id(String ret_id) {
        this.ret_id = ret_id;
    }

    public String getReturnId() {
        return returnId;
    }

    public String getApprovalRemark() {
        return ApprovalRemark;
    }

    public void setApprovalRemark(String approvalRemark) {
        ApprovalRemark = approvalRemark;
    }

    public void setReturnId(String returnId) {
        this.returnId = returnId;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public String getExcessQty() {
        return excessQty;
    }

    public void setExcessQty(String excessQty) {
        this.excessQty = excessQty;
    }

    public String getItemDesc() {
        return itemDesc;
    }

    public void setItemDesc(String itemDesc) {
        this.itemDesc = itemDesc;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    public String getSpec() {
        return spec;
    }

    public String getCatId() {
        return catId;
    }

    public void setCatId(String catId) {
        this.catId = catId;
    }

    public String getRequestNumber() {
        return requestNumber;
    }

    public void setRequestNumber(String requestNumber) {
        this.requestNumber = requestNumber;
    }

    public String getSubCatId() {
        return subCatId;
    }

    public void setSubCatId(String subCatId) {
        this.subCatId = subCatId;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getWeighing_item() {
        return weighing_item;
    }

    public void setWeighing_item(String weighing_item) {
        this.weighing_item = weighing_item;
    }

    public String getReasonId() {
        return reasonId;
    }

    public void setReasonId(String reasonId) {
        this.reasonId = reasonId;
    }

    public String getRet_h_uom_upc() {
        return ret_h_uom_upc;
    }

    public void setRet_h_uom_upc(String ret_h_uom_upc) {
        this.ret_h_uom_upc = ret_h_uom_upc;
    }

    public String getRet_l_uom_upc() {
        return ret_l_uom_upc;
    }

    public void setRet_l_uom_upc(String ret_l_uom_upc) {
        this.ret_l_uom_upc = ret_l_uom_upc;
    }

    public String getReq_h_uom_upc() {
        return req_h_uom_upc;
    }

    public void setReq_h_uom_upc(String req_h_uom_upc) {
        this.req_h_uom_upc = req_h_uom_upc;
    }

    public String getReq_l_uom_upc() {
        return req_l_uom_upc;
    }

    public void setReq_l_uom_upc(String req_l_uom_upc) {
        this.req_l_uom_upc = req_l_uom_upc;
    }

    public String getAdj_h_uom_upc() {
        return adj_h_uom_upc;
    }

    public void setAdj_h_uom_upc(String adj_h_uom_upc) {
        this.adj_h_uom_upc = adj_h_uom_upc;
    }

    public String getAdj_l_uom_upc() {
        return adj_l_uom_upc;
    }

    public void setAdj_l_uom_upc(String adj_l_uom_upc) {
        this.adj_l_uom_upc = adj_l_uom_upc;
    }

    public void setStatus(String status) {
        this.status = status;
    }



    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getReq_h_uom_name() {
        return req_h_uom_name;
    }

    public void setReq_h_uom_name(String req_h_uom_name) {
        this.req_h_uom_name = req_h_uom_name;
    }

    public String getReq_l_uom_name() {
        return req_l_uom_name;
    }

    public void setReq_l_uom_name(String req_l_uom_name) {
        this.req_l_uom_name = req_l_uom_name;
    }

    public String getReq_h_qty() {
        return req_h_qty;
    }

    public void setReq_h_qty(String req_h_qty) {
        this.req_h_qty = req_h_qty;
    }

    public String getReq_l_qty() {
        return req_l_qty;
    }

    public void setReq_l_qty(String req_l_qty) {
        this.req_l_qty = req_l_qty;
    }

    public String getReq_h_uom_id() {
        return req_h_uom_id;
    }

    public void setReq_h_uom_id(String req_h_uom_id) {
        this.req_h_uom_id = req_h_uom_id;
    }

    public String getReq_l_uom_id() {
        return req_l_uom_id;
    }

    public void setReq_l_uom_id(String req_l_uom_id) {
        this.req_l_uom_id = req_l_uom_id;
    }

    public String getRet_h_uom_name() {
        return ret_h_uom_name;
    }

    public void setRet_h_uom_name(String ret_h_uom_name) {
        this.ret_h_uom_name = ret_h_uom_name;
    }

    public String getRet_l_uom_name() {
        return ret_l_uom_name;
    }

    public void setRet_l_uom_name(String ret_l_uom_name) {
        this.ret_l_uom_name = ret_l_uom_name;
    }

    public String getRet_h_qty() {
        return ret_h_qty;
    }

    public void setRet_h_qty(String ret_h_qty) {
        this.ret_h_qty = ret_h_qty;
    }

    public String getRet_l_qty() {
        return ret_l_qty;
    }

    public void setRet_l_qty(String ret_l_qty) {
        this.ret_l_qty = ret_l_qty;
    }

    public String getRet_h_uom_id() {
        return ret_h_uom_id;
    }

    public void setRet_h_uom_id(String ret_h_uom_id) {
        this.ret_h_uom_id = ret_h_uom_id;
    }

    public String getRet_l_uom_id() {
        return ret_l_uom_id;
    }

    public void setRet_l_uom_id(String ret_l_uom_id) {
        this.ret_l_uom_id = ret_l_uom_id;
    }

    public String getAdj_h_uom_name() {
        return adj_h_uom_name;
    }

    public void setAdj_h_uom_name(String adj_h_uom_name) {
        this.adj_h_uom_name = adj_h_uom_name;
    }

    public String getAdj_l_uom_name() {
        return adj_l_uom_name;
    }

    public void setAdj_l_uom_name(String adj_l_uom_name) {
        this.adj_l_uom_name = adj_l_uom_name;
    }

    public String getAdj_h_qty() {
        return adj_h_qty;
    }

    public void setAdj_h_qty(String adj_h_qty) {
        this.adj_h_qty = adj_h_qty;
    }

    public String getAdj_l_qty() {
        return adj_l_qty;
    }

    public void setAdj_l_qty(String adj_l_qty) {
        this.adj_l_qty = adj_l_qty;
    }

    public String getAdj_h_uom_id() {
        return adj_h_uom_id;
    }

    public void setAdj_h_uom_id(String adj_h_uom_id) {
        this.adj_h_uom_id = adj_h_uom_id;
    }

    public String getAdj_l_uom_id() {
        return adj_l_uom_id;
    }

    public void setAdj_l_uom_id(String adj_l_uom_id) {
        this.adj_l_uom_id = adj_l_uom_id;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getReturnNumber() {
        return returnNumber;
    }

    public void setReturnNumber(String returnNumber) {
        this.returnNumber = returnNumber;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }
}
