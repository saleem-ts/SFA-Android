package com.product.sfa.inventory.VanToVanTransfer.TransferOut;

public class TransferOutDataModel {
    String itemName,itmId,itemNameArabic,TransferCode,Approval_status,ApprovalQtyAchieved,WeighingItem,Total;

    public String getTotal() {
        return Total;
    }

    public void setTotal(String total) {
        Total = total;
    }

    public String getWeighingItem() {
        return WeighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        WeighingItem = weighingItem;
    }

    public String getApprovalQtyAchieved() {
        return ApprovalQtyAchieved;
    }

    public void setApprovalQtyAchieved(String approvalQtyAchieved) {
        ApprovalQtyAchieved = approvalQtyAchieved;
    }

    public String getApproval_status() {
        return Approval_status;
    }

    public void setApproval_status(String approval_status) {
        Approval_status = approval_status;
    }

    public String getTransferCode() {
        return TransferCode;
    }

    public void setTransferCode(String transferCode) {
        TransferCode = transferCode;
    }

    public String getItemNameArabic() {
        return itemNameArabic;
    }

    public void setItemNameArabic(String itemNameArabic) {
        this.itemNameArabic = itemNameArabic;
    }

    public String getItmId() {
        return itmId;
    }

    public void setItmId(String itmId) {
        this.itmId = itmId;
    }

    String rot_ID, rot_Code, rot_Name;
    String itemCode, currStkHUom, currStkLUom, currStkHUomQty, currStkLUomQty,Totalpcs;
    String balHUom, balLUom, balHUomQty, balLUomQty;
    String trnOutHUom, trnOutLUom, trnOutHUomQty, trnOutLUomQty;
    String trnOutAHUom, trnOutALUom, trnOutAHUomQty, trnOutALUomQty;

    public String getTrnOutAHUom() {
        return trnOutAHUom;
    }

    public void setTrnOutAHUom(String trnOutAHUom) {
        this.trnOutAHUom = trnOutAHUom;
    }

    public String getTrnOutALUom() {
        return trnOutALUom;
    }

    public void setTrnOutALUom(String trnOutALUom) {
        this.trnOutALUom = trnOutALUom;
    }

    public String getTrnOutAHUomQty() {
        return trnOutAHUomQty;
    }

    public void setTrnOutAHUomQty(String trnOutAHUomQty) {
        this.trnOutAHUomQty = trnOutAHUomQty;
    }

    public String getTrnOutALUomQty() {
        return trnOutALUomQty;
    }

    public void setTrnOutALUomQty(String trnOutALUomQty) {
        this.trnOutALUomQty = trnOutALUomQty;
    }

    String index;
    private String trnOut_header_id,catId,subCatId;
    String isItemAvailable;

    public String getIsItemAvailable() {
        return isItemAvailable;
    }

    public void setIsItemAvailable(String isItemAvailable) {
        this.isItemAvailable = isItemAvailable;
    }

    public String getCatId() {
        return catId;
    }

    public void setCatId(String catId) {
        this.catId = catId;
    }

    public String getSubCatId() {
        return subCatId;
    }

    public void setSubCatId(String subCatId) {
        this.subCatId = subCatId;
    }

    public String getTrnOut_header_id() {
        return trnOut_header_id;
    }

    public void setTrnOut_header_id(String trnOut_header_id) {
        this.trnOut_header_id = trnOut_header_id;
    }

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }

    public String getTrnOutHUom() {
        return trnOutHUom;
    }

    public void setTrnOutHUom(String trnOutHUom) {
        this.trnOutHUom = trnOutHUom;
    }

    public String getTrnOutLUom() {
        return trnOutLUom;
    }

    public void setTrnOutLUom(String trnOutLUom) {
        this.trnOutLUom = trnOutLUom;
    }

    public String getTrnOutHUomQty() {
        return trnOutHUomQty;
    }

    public void setTrnOutHUomQty(String trnOutHUomQty) {
        this.trnOutHUomQty = trnOutHUomQty;
    }

    public String getTrnOutLUomQty() {
        return trnOutLUomQty;
    }

    public void setTrnOutLUomQty(String trnOutLUomQty) {
        this.trnOutLUomQty = trnOutLUomQty;
    }

    public String getBalHUom() {
        return balHUom;
    }

    public void setBalHUom(String balHUom) {
        this.balHUom = balHUom;
    }

    public String getBalLUom() {
        return balLUom;
    }

    public void setBalLUom(String balLUom) {
        this.balLUom = balLUom;
    }

    public String getBalHUomQty() {
        return balHUomQty;
    }

    public void setBalHUomQty(String balHUomQty) {
        this.balHUomQty = balHUomQty;
    }

    public String getBalLUomQty() {
        return balLUomQty;
    }

    public void setBalLUomQty(String balLUomQty) {
        this.balLUomQty = balLUomQty;
    }

    public String getTotalpcs() {
        return Totalpcs;
    }

    public void setTotalpcs(String totalpcs) {
        Totalpcs = totalpcs;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getCurrStkHUom() {
        return currStkHUom;
    }

    public void setCurrStkHUom(String currStkHUom) {
        this.currStkHUom = currStkHUom;
    }

    public String getCurrStkLUom() {
        return currStkLUom;
    }

    public void setCurrStkLUom(String currStkLUom) {
        this.currStkLUom = currStkLUom;
    }

    public String getCurrStkHUomQty() {
        return currStkHUomQty;
    }

    public void setCurrStkHUomQty(String currStkHUomQty) {
        this.currStkHUomQty = currStkHUomQty;
    }

    public String getCurrStkLUomQty() {
        return currStkLUomQty;
    }

    public void setCurrStkLUomQty(String currStkLUomQty) {
        this.currStkLUomQty = currStkLUomQty;
    }

    public String getRot_ID() {
        return rot_ID;
    }

    public void setRot_ID(String rot_ID) {
        this.rot_ID = rot_ID;
    }

    public String getRot_Code() {
        return rot_Code;
    }

    public void setRot_Code(String rot_Code) {
        this.rot_Code = rot_Code;
    }

    public String getRot_Name() {
        return rot_Name;
    }

    public void setRot_Name(String rot_Name) {
        this.rot_Name = rot_Name;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    String confirmHQty,confirmLQty,confirmHUOM,confirmLUOM,adjHQty,adjLQty,adjHUOM,adjLUOM;

    public String getConfirmHUOM() {
        return confirmHUOM;
    }

    public void setConfirmHUOM(String confirmHUOM) {
        this.confirmHUOM = confirmHUOM;
    }

    public String getConfirmLUOM() {
        return confirmLUOM;
    }

    public void setConfirmLUOM(String confirmLUOM) {
        this.confirmLUOM = confirmLUOM;
    }

    public String getAdjHUOM() {
        return adjHUOM;
    }

    public void setAdjHUOM(String adjHUOM) {
        this.adjHUOM = adjHUOM;
    }

    public String getAdjLUOM() {
        return adjLUOM;
    }

    public void setAdjLUOM(String adjLUOM) {
        this.adjLUOM = adjLUOM;
    }

    public String getConfirmHQty() {
        return confirmHQty;
    }

    public void setConfirmHQty(String confirmHQty) {
        this.confirmHQty = confirmHQty;
    }

    public String getConfirmLQty() {
        return confirmLQty;
    }

    public void setConfirmLQty(String confirmLQty) {
        this.confirmLQty = confirmLQty;
    }

    public String getAdjHQty() {
        return adjHQty;
    }

    public void setAdjHQty(String adjHQty) {
        this.adjHQty = adjHQty;
    }

    public String getAdjLQty() {
        return adjLQty;
    }

    public void setAdjLQty(String adjLQty) {
        this.adjLQty = adjLQty;
    }

    public String getSpec() {
        return Spec;
    }

    public void setSpec(String spec) {
        Spec = spec;
    }

    String Spec;
}
