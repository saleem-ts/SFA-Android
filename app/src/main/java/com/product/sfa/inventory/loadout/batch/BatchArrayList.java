package com.product.sfa.inventory.loadout.batch;

public class BatchArrayList {
    public String getDln_id() {
        return dln_id;
    }

    public void setDln_id(String dln_id) {
        this.dln_id = dln_id;
    }

    String dln_id,delQty,spec,Batch_Code,lineNumber,checked,orderedQty,Batch_Date,requestNumber,Batch_Uom,Batch_UomVal,itemId,sysQty,adjQty,cusID,liQty,dspId,batchUomId,dspDetailId,dspSerialId,batchQty;
    String flag;
    String batchNumber,batchUomUpc;
    String batch_lineNo;
    String lih_id;
    String adj_Qty;
    String Phy_StkH_uom;
    String batchFlag;
    String salesNumber;
    String Type;

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    String transType;

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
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
    private String cld_clr_id,reqId;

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

    public String getIsChecked() {
        return IsChecked;
    }

    public void setIsChecked(String isChecked) {
        IsChecked = isChecked;
    }

    String IsChecked;

    public String getLgb_ID() {
        return lgb_ID;
    }

    public void setLgb_ID(String lgb_ID) {
        this.lgb_ID = lgb_ID;
    }

    public String getLgb_Code() {
        return lgb_Code;
    }

    public void setLgb_Code(String lgb_Code) {
        this.lgb_Code = lgb_Code;
    }

    public String getLgb_loh_ID() {
        return lgb_loh_ID;
    }

    public void setLgb_loh_ID(String lgb_loh_ID) {
        this.lgb_loh_ID = lgb_loh_ID;
    }

    public String getLgb_lod_ID() {
        return lgb_lod_ID;
    }

    public void setLgb_lod_ID(String lgb_lod_ID) {
        this.lgb_lod_ID = lgb_lod_ID;
    }

    public String getLgb_Qty() {
        return lgb_Qty;
    }

    public void setLgb_Qty(String lgb_Qty) {
        this.lgb_Qty = lgb_Qty;
    }

    public String getLgb_prd_ID() {
        return lgb_prd_ID;
    }

    public void setLgb_prd_ID(String lgb_prd_ID) {
        this.lgb_prd_ID = lgb_prd_ID;
    }

    public String getBatchDate() {
        return BatchDate;
    }

    public void setBatchDate(String batchDate) {
        BatchDate = batchDate;
    }

    public String getLbb_ID() {
        return lbb_ID;
    }

    public void setLbb_ID(String lbb_ID) {
        this.lbb_ID = lbb_ID;
    }

    public String getLbb_Code() {
        return lbb_Code;
    }

    public void setLbb_Code(String lbb_Code) {
        this.lbb_Code = lbb_Code;
    }

    public String getLbb_loh_ID() {
        return lbb_loh_ID;
    }

    public void setLbb_loh_ID(String lbb_loh_ID) {
        this.lbb_loh_ID = lbb_loh_ID;
    }

    public String getLbb_lod_ID() {
        return lbb_lod_ID;
    }

    public void setLbb_lod_ID(String lbb_lod_ID) {
        this.lbb_lod_ID = lbb_lod_ID;
    }

    public String getLlb_Qty() {
        return llb_Qty;
    }

    public void setLlb_Qty(String llb_Qty) {
        this.llb_Qty = llb_Qty;
    }

    public String getLbb_prd_ID() {
        return lbb_prd_ID;
    }

    public void setLbb_prd_ID(String lbb_prd_ID) {
        this.lbb_prd_ID = lbb_prd_ID;
    }

    public String  lgb_ID,lgb_Code,lgb_loh_ID,lgb_lod_ID,lgb_Qty,lgb_prd_ID,BatchDate,lbb_ID,lbb_Code,lbb_loh_ID,lbb_lod_ID,llb_Qty,lbb_prd_ID;

}

