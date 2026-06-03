package com.product.sfa.inventory.loadin.batch;

public class BatchArrayList {
    public String getBatchuomname() {
        return Batchuomname;
    }

    public void setBatchuomname(String batchuomname) {
        Batchuomname = batchuomname;
    }

    public String Batchuomname;
    public String getAdd_status() {
        return Add_status;
    }

    public void setAdd_status(String add_status) {
        Add_status = add_status;
    }

    public  String Add_status;
    public String batchID;
    public String itemCode;

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String itemName;

    public String getBatchID() {
        return batchID;
    }

    public void setBatchID(String batchID) {
        this.batchID = batchID;
    }

    public String getInd_ID() {
        return ind_ID;
    }

    public void setInd_ID(String ind_ID) {
        this.ind_ID = ind_ID;
    }

    public String ind_ID;
    public String getDln_id() {
        return dln_id;
    }

    public String getWeighingItem() {
        return weighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        this.weighingItem = weighingItem;
    }

    public void setDln_id(String dln_id) {
        this.dln_id = dln_id;
    }

    String dln_id,delQty,spec,Batch_Code,lineNumber,checked,orderedQty,Batch_Date,requestNumber,Batch_Uom,Batch_UomVal,itemId,sysQty,adjQty,cusID,liQty,dspId,batchUomId,dspDetailId,dspSerialId,batchQty;
    String flag,weighingItem;

    public String getInvoiceType() {
        return InvoiceType;
    }

    public void setInvoiceType(String invoiceType) {
        InvoiceType = invoiceType;
    }

    String InvoiceType;

    public String getDsp_serial_id() {
        return Dsp_serial_id;
    }

    public void setDsp_serial_id(String dsp_serial_id) {
        Dsp_serial_id = dsp_serial_id;
    }

    String Dsp_serial_id;
    String batchNumber,batchUomUpc;
    String batch_lineNo;
    String lih_id;
    String adj_Qty;
    String Phy_StkH_uom,slbSalId, salId,invoiceNumber,TransType,prmId,isChecked,delType;

    public String getDelType() {
        return delType;
    }

    public void setDelType(String delType) {
        this.delType = delType;
    }

    public String getPrmId() {
        return prmId;
    }

    public String getIsChecked() {
        return isChecked;
    }

    public void setIsChecked(String isChecked) {
        this.isChecked = isChecked;
    }

    public void setPrmId(String prmId) {
        this.prmId = prmId;
    }

    public String getTransType() {
        return TransType;
    }

    public void setTransType(String transType) {
        TransType = transType;
    }

    public String getNewBatch_flag() {
        return newBatch_flag;
    }

    public void setNewBatch_flag(String newBatch_flag) {
        this.newBatch_flag = newBatch_flag;
    }

    String newBatch_flag;

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public String getSalId() {
        return salId;
    }

    public void setSalId(String salId) {
        this.salId = salId;
    }

    public String getSlbSalId() {
        return slbSalId;
    }

    public void setSlbSalId(String slbSalId) {
        this.slbSalId = slbSalId;
    }


    public String getHeader_id() {
        return header_id;
    }

    public void setHeader_id(String header_id) {
        this.header_id = header_id;
    }

    String batchFlag;
    String salesNumber,type;
    String header_id;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSalesNumber() {
        return salesNumber;
    }

    public void setSalesNumber(String salesNumber) {
        this.salesNumber = salesNumber;
    }

    public String getBatchFlag() {
        return batchFlag;
    }

    public void setBatchFlag(String batchFlag) {
        this.batchFlag = batchFlag;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    String Status;

    public String getPhy_StkH_uom() {
        return Phy_StkH_uom;
    }

    public void setPhy_StkH_uom(String phy_StkH_uom) {
        Phy_StkH_uom = phy_StkH_uom;
    }

    public String getPhy_StkL_uom() {
        return Phy_StkL_uom;
    }

    public void setPhy_StkL_uom(String phy_StkL_uom) {
        Phy_StkL_uom = phy_StkL_uom;
    }

    String Phy_StkL_uom;

    public String getAdj_Qty() {
        return adj_Qty;
    }

    public void setAdj_Qty(String adj_Qty) {
        this.adj_Qty = adj_Qty;
    }

    public String getAdj_QtyL() {
        return adj_QtyL;
    }

    public void setAdj_QtyL(String adj_QtyL) {
        this.adj_QtyL = adj_QtyL;
    }

    String adj_QtyL;

    public String getAdj_QtyH() {
        return adj_QtyH;
    }

    public void setAdj_QtyH(String adj_QtyH) {
        this.adj_QtyH = adj_QtyH;
    }

    String adj_QtyH;
    String adj_QtyH_uom;

    public String getAdj_QtyH_uom() {
        return adj_QtyH_uom;
    }

    public void setAdj_QtyH_uom(String adj_QtyH_uom) {
        this.adj_QtyH_uom = adj_QtyH_uom;
    }

    public String getAdj_QtyL_uom() {
        return adj_QtyL_uom;
    }

    public void setAdj_QtyL_uom(String adj_QtyL_uom) {
        this.adj_QtyL_uom = adj_QtyL_uom;
    }

    String adj_QtyL_uom;

    public String getPhy_StkL() {
        return Phy_StkL;
    }

    public void setPhy_StkL(String phy_StkL) {
        Phy_StkL = phy_StkL;
    }

    String Phy_StkL;

    public String getPhy_StkH() {
        return Phy_StkH;
    }

    public void setPhy_StkH(String phy_StkH) {
        Phy_StkH = phy_StkH;
    }

    String Phy_StkH;

    public String getPhy_stk() {
        return phy_stk;
    }

    public void setPhy_stk(String phy_stk) {
        this.phy_stk = phy_stk;
    }

    String phy_stk;
    String batchUomLUpc;
    private String cld_clr_id,reqId,retType,pageRetType;

    public String getPageRetType() {
        return pageRetType;
    }

    public void setPageRetType(String pageRetType) {
        this.pageRetType = pageRetType;
    }

    public String getRetType() {
        return retType;
    }

    public void setRetType(String retType) {
        this.retType = retType;
    }

    public String getReqId() {
        return reqId;
    }

    public void setReqId(String reqId) {
        this.reqId = reqId;
    }

    public String getCld_clr_id() {
        return cld_clr_id;
    }

    public void setCld_clr_id(String cld_clr_id) {
        this.cld_clr_id = cld_clr_id;
    }

    public String getBatchUomLUpc() {
        return batchUomLUpc;
    }

    public void setBatchUomLUpc(String batchUomLUpc) {
        this.batchUomLUpc = batchUomLUpc;
    }

    public String getLih_id() {
        return lih_id;
    }

    public void setLih_id(String lih_id) {
        this.lih_id = lih_id;
    }

    public String getBatch_lineNo() {
        return batch_lineNo;
    }

    public void setBatch_lineNo(String batch_lineNo) {
        this.batch_lineNo = batch_lineNo;
    }

    public String getBatchUomUpc() {
        return batchUomUpc;
    }

    public void setBatchUomUpc(String batchUomUpc) {
        this.batchUomUpc = batchUomUpc;
    }

    public String getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }


    public String getSysQty() {
        return sysQty;
    }

    public String getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(String lineNumber) {
        this.lineNumber = lineNumber;
    }

    public String getDelQty() {
        return delQty;
    }

    public String getOrderedQty() {
        return orderedQty;
    }

    public String getChecked() {
        return checked;
    }

    public void setChecked(String checked) {
        this.checked = checked;
    }

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public void setOrderedQty(String orderedQty) {
        this.orderedQty = orderedQty;
    }

    public void setDelQty(String delQty) {
        this.delQty = delQty;
    }

    public void setSysQty(String sysQty) {
        this.sysQty = sysQty;
    }

    int index;

    public String getBatchQty() {
        return batchQty;
    }

    public String getRequestNumber() {
        return requestNumber;
    }

    public void setRequestNumber(String requestNumber) {
        this.requestNumber = requestNumber;
    }

    public String getCusID() {
        return cusID;
    }

    public void setCusID(String cusID) {
        this.cusID = cusID;
    }

    public void setBatchQty(String batchQty) {
        this.batchQty = batchQty;
    }

    public int getIndex() {
        return index;
    }


    public String getDspDetailId() {
        return dspDetailId;
    }

    public void setDspDetailId(String dspDetailId) {
        this.dspDetailId = dspDetailId;
    }

    public String getDspSerialId() {
        return dspSerialId;
    }

    public void setDspSerialId(String dspSerialId) {
        this.dspSerialId = dspSerialId;
    }

    public String getBatchUomId() {
        return batchUomId;
    }

    public void setBatchUomId(String batchUomId) {
        this.batchUomId = batchUomId;
    }

    public String getDspId() {
        return dspId;
    }

    public void setDspId(String dspId) {
        this.dspId = dspId;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public String getAdjQty() {
        return adjQty;
    }

    public void setAdjQty(String adjQty) {
        this.adjQty = adjQty;
    }

    public String getLiQty() {
        return liQty;
    }

    public void setLiQty(String liQty) {
        this.liQty = liQty;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getBatch_Code() {
        return Batch_Code;
    }

    public void setBatch_Code(String batch_Code) {
        Batch_Code = batch_Code;
    }

    public String getBatch_Date() {
        return Batch_Date;
    }

    public void setBatch_Date(String batch_Date) {
        Batch_Date = batch_Date;
    }

    public String getBatch_Uom() {
        return Batch_Uom;
    }

    public void setBatch_Uom(String batch_Uom) {
        Batch_Uom = batch_Uom;
    }

    public String getBatch_UomVal() {
        return Batch_UomVal;
    }

    public void setBatch_UomVal(String batch_UomVal) {
        Batch_UomVal = batch_UomVal;
    }
}

