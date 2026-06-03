package com.product.sfa.lmd.Inventory.lmdloadout.notdelivered;

import java.io.Serializable;

public class LoadInItemsArrayList implements Serializable {
    String item_name, itemId, itemDesc, itemCode, dsdQty, dsdId, collectedQty,status,itemSortOrder,lineTotal;
    String csSysQty,pcSysQty,csSysUom,pcSysUom;
    String deliveredCaseQty,deliveredPieceQty,catId,subCatId,dspId,lineNumber;
    String prd_Desc,prd_LongDesc,prd_cat_id,prd_sub_ID,prd_brd_ID;
    String prd_EnableOrderHold,prd_EnableReturnHold,prd_EnableDeliveryHold,prd_NameArabic,prd_DescArabic;
    String prd_Image;
    String prd_SortOrder;
    String brd_Code,itemBatchId;

    public String getItemBatchId() {
        return itemBatchId;
    }

    public void setItemBatchId(String itemBatchId) {
        this.itemBatchId = itemBatchId;
    }

    public String getUserReasonName() {
        return userReasonName;
    }

    public void setUserReasonName(String userReasonName) {
        this.userReasonName = userReasonName;
    }

    String brd_Name,userReasonName;
    String prd_BaseUOM,itemPrice,discount_amt,disc_percentage,VanToVanFlag,DetailID;
    public String getUserReason() {
        return UserReason;
    }

    public void setUserReason(String userReason) {
        UserReason = userReason;
    }

    String UserReason,UserReasonNew;

    public String getUserReasonNew() {
        return UserReasonNew;
    }

    public void setUserReasonNew(String userReasonNew) {
        UserReasonNew = userReasonNew;
    }

    public String getDetailID() {
        return DetailID;
    }

    public void setDetailID(String detailID) {
        DetailID = detailID;
    }

    public String getVanToVanFlag() {
        return VanToVanFlag;
    }

    public void setVanToVanFlag(String vanToVanFlag) {
        VanToVanFlag = vanToVanFlag;
    }
    String LoadStatusUpdate;

    public String getLoadStatusUpdate() {
        return LoadStatusUpdate;
    }

    public void setLoadStatusUpdate(String loadStatusUpdate) {
        LoadStatusUpdate = loadStatusUpdate;
    }

    public String getReasonId() {
        return ReasonId;
    }

    public void setReasonId(String reasonId) {
        ReasonId = reasonId;
    }

    String ReasonId;


    public String getDiscount_amt() {
        return discount_amt;
    }

    public void setDiscount_amt(String discount_amt) {
        this.discount_amt = discount_amt;
    }

    public String getDisc_percentage() {
        return disc_percentage;
    }

    public void setDisc_percentage(String disc_percentage) {
        this.disc_percentage = disc_percentage;
    }

    public String getItemPrice() {
        return itemPrice;
    }

    public void setItemPrice(String itemPrice) {
        this.itemPrice = itemPrice;
    }

    public String getVat_percentage() {
        return vat_percentage;
    }

    public void setVat_percentage(String vat_percentage) {
        this.vat_percentage = vat_percentage;
    }

    String vat_percentage;

    public String cslo_qty,pclo_qty,cslo_uom,pclo_uom,weighingItem;

    public String getDspId() {
        return dspId;
    }

    public String getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(String lineNumber) {
        this.lineNumber = lineNumber;
    }

    public String getWeighingItem() {
        return weighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        this.weighingItem = weighingItem;
    }

    public void setDspId(String dspId) {
        this.dspId = dspId;
    }

    String itemNameArabic;
    String excessQty,spec,locationName,locationId,wareHouseId,rackId,basketId;

    public String getWareHouseId() {
        return wareHouseId;
    }

    public void setWareHouseId(String wareHouseId) {
        this.wareHouseId = wareHouseId;
    }

    public String getRackId() {
        return rackId;
    }

    public void setRackId(String rackId) {
        this.rackId = rackId;
    }

    public String getBasketId() {
        return basketId;
    }

    public void setBasketId(String basketId) {
        this.basketId = basketId;
    }

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getLocationName() {
        return locationName;
    }

    public void setLocationName(String locationName) {
        this.locationName = locationName;
    }

    public String getLocationId() {
        return locationId;
    }

    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    public String getExcessQty() {
        return excessQty;
    }

    public void setExcessQty(String excessQty) {
        this.excessQty = excessQty;
    }

    public String getItemNameArabic() {
        return itemNameArabic;
    }

    public void setItemNameArabic(String itemNameArabic) {
        this.itemNameArabic = itemNameArabic;
    }

    public String getCslo_uom() {
        return cslo_uom;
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

    public void setCslo_uom(String cslo_uom) {
        this.cslo_uom = cslo_uom;
    }

    public String getPclo_uom() {
        return pclo_uom;
    }

    public void setPclo_uom(String pclo_uom) {
        this.pclo_uom = pclo_uom;
    }

    String csadj_qty,pcadj_qty;
    String csfin_qty,pcfin_qty, csfin_uom,pcfin_uom;

    public String getCsfin_uom() {
        return csfin_uom;
    }

    public void setCsfin_uom(String csfin_uom) {
        this.csfin_uom = csfin_uom;
    }

    public String getPcfin_uom() {
        return pcfin_uom;
    }

    public void setPcfin_uom(String pcfin_uom) {
        this.pcfin_uom = pcfin_uom;
    }

    String ordered_case_no;
    String  dsd_CaseUom, dsd_PieceUom, dsd_AdjustedCaseUom, dsd_AdjustedPieceUom, dsd_FinalCaseUom, dsd_FinalPieceUom,dsd_CaseQty,
            dsd_PieceQty,
            dsd_TransType;

    public String getDsd_TransType() {
        return dsd_TransType;
    }

    public void setDsd_TransType(String dsd_TransType) {
        this.dsd_TransType = dsd_TransType;
    }

    public String getCsSysUom() {
        return csSysUom;
    }

    public void setCsSysUom(String csSysUom) {
        this.csSysUom = csSysUom;
    }

    public String getPcSysUom() {
        return pcSysUom;
    }

    public void setPcSysUom(String pcSysUom) {
        this.pcSysUom = pcSysUom;
    }

    public String getArya() {
        return arya;
    }

    public void setArya(String arya) {
        this.arya = arya;
    }

    String upc_no;
    String index;
    String casePrice,piecePrice,itm_LongDesc;
    String uom;
    String arya;

    public String getDsd_CaseQty() {
        return dsd_CaseQty;
    }

    public void setDsd_CaseQty(String dsd_CaseQty) {
        this.dsd_CaseQty = dsd_CaseQty;
    }

    public String getDsd_PieceQty() {
        return dsd_PieceQty;
    }

    public void setDsd_PieceQty(String dsd_PieceQty) {
        this.dsd_PieceQty = dsd_PieceQty;
    }

    public String getDsd_CaseUom() {
        return dsd_CaseUom;
    }

    public void setDsd_CaseUom(String dsd_CaseUom) {
        this.dsd_CaseUom = dsd_CaseUom;
    }

    public String getDsd_PieceUom() {
        return dsd_PieceUom;
    }

    public void setDsd_PieceUom(String dsd_PieceUom) {
        this.dsd_PieceUom = dsd_PieceUom;
    }

    public String getDsd_AdjustedCaseUom() {
        return dsd_AdjustedCaseUom;
    }

    public void setDsd_AdjustedCaseUom(String dsd_AdjustedCaseUom) {
        this.dsd_AdjustedCaseUom = dsd_AdjustedCaseUom;
    }

    public String getDsd_AdjustedPieceUom() {
        return dsd_AdjustedPieceUom;
    }

    public void setDsd_AdjustedPieceUom(String dsd_AdjustedPieceUom) {
        this.dsd_AdjustedPieceUom = dsd_AdjustedPieceUom;
    }

    public String getDsd_FinalCaseUom() {
        return dsd_FinalCaseUom;
    }

    public void setDsd_FinalCaseUom(String dsd_FinalCaseUom) {
        this.dsd_FinalCaseUom = dsd_FinalCaseUom;
    }

    public String getDsd_FinalPieceUom() {
        return dsd_FinalPieceUom;
    }

    public void setDsd_FinalPieceUom(String dsd_FinalPieceUom) {
        this.dsd_FinalPieceUom = dsd_FinalPieceUom;
    }

    public String getUom() {
        return uom;
    }

    public void setUom(String uom) {
        this.uom = uom;
    }

    public String getItm_LongDesc() {
        return itm_LongDesc;
    }

    public void setItm_LongDesc(String itm_LongDesc) {
        this.itm_LongDesc = itm_LongDesc;
    }

    public String getCsSysQty() { return csSysQty; }

    public void setCsSysQty(String csSysQty) { this.csSysQty = csSysQty; }

    public String getPcSysQty() { return pcSysQty; }

    public void setPcSysQty(String pcSysQty) { this.pcSysQty = pcSysQty; }


    public String getDeliveredCaseQty() {
        return deliveredCaseQty;
    }

    public void setDeliveredCaseQty(String deliveredCaseQty) {
        this.deliveredCaseQty = deliveredCaseQty;
    }

    public String getDeliveredPieceQty() {
        return deliveredPieceQty;
    }

    public void setDeliveredPieceQty(String deliveredPieceQty) {
        this.deliveredPieceQty = deliveredPieceQty;
    }


    public String getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(String lineTotal) {
        this.lineTotal = lineTotal;
    }

    public String getItemSortOrder() {
        return itemSortOrder;
    }

    public void setItemSortOrder(String itemSortOrder) {
        this.itemSortOrder = itemSortOrder;
    }

    public String getCasePrice() {
        return casePrice;
    }

    public void setCasePrice(String casePrice) {
        this.casePrice = casePrice;
    }

    public String getPiecePrice() {
        return piecePrice;
    }

    public void setPiecePrice(String piecePrice) {
        this.piecePrice = piecePrice;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getItemDesc() {
        return itemDesc;
    }

    public void setItemDesc(String itemDesc) {
        this.itemDesc = itemDesc;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getDsdQty() {
        return dsdQty;
    }

    public void setDsdQty(String dsdQty) {
        this.dsdQty = dsdQty;
    }

    public String getDsdId() {
        return dsdId;
    }

    public void setDsdId(String dsdId) {
        this.dsdId = dsdId;
    }

    public String getCollectedQty() {
        return collectedQty;
    }

    public void setCollectedQty(String collectedQty) {
        this.collectedQty = collectedQty;
    }

    public LoadInItemsArrayList() {

    }

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }

    public String getOrdered_case_no() {
        return ordered_case_no;
    }

    public void setOrdered_case_no(String ordered_case_no) {
        this.ordered_case_no = ordered_case_no;
    }

    public String getUpc_no() {
        return upc_no;
    }

    public void setUpc_no(String upc_no) {
        this.upc_no = upc_no;
    }


    public String getPclo_qty() {
        return pclo_qty;
    }

    public void setPclo_qty(String pclo_qty) {
        this.pclo_qty = pclo_qty;
    }

    public String getPcadj_qty() {
        return pcadj_qty;
    }

    public void setPcadj_qty(String pcadj_qty) {
        this.pcadj_qty = pcadj_qty;
    }

    public String getPcfin_qty() {
        return pcfin_qty;
    }

    public void setPcfin_qty(String pcfin_qty) {
        this.pcfin_qty = pcfin_qty;
    }



    public String getItem_name() {
        return item_name;
    }

    public void setItem_name(String item_name) {
        this.item_name = item_name;
    }

    public String getCslo_qty() {
        return cslo_qty;
    }

    public void setCslo_qty(String cslo_qty) {
        this.cslo_qty = cslo_qty;
    }

    public String getCsadj_qty() {
        return csadj_qty;
    }

    public void setCsadj_qty(String csadj_qty) {
        this.csadj_qty = csadj_qty;
    }

    public String getCsfin_qty() {
        return csfin_qty;
    }

    public void setCsfin_qty(String csfin_qty) {
        this.csfin_qty = csfin_qty;
    }

    public String getPrd_Desc() {
        return prd_Desc;
    }

    public void setPrd_Desc(String prd_Desc) {
        this.prd_Desc = prd_Desc;
    }

    public String getPrd_LongDesc() {
        return prd_LongDesc;
    }

    public void setPrd_LongDesc(String prd_LongDesc) {
        this.prd_LongDesc = prd_LongDesc;
    }

    public String getPrd_cat_id() {
        return prd_cat_id;
    }

    public void setPrd_cat_id(String prd_cat_id) {
        this.prd_cat_id = prd_cat_id;
    }

    public String getPrd_sub_ID() {
        return prd_sub_ID;
    }

    public void setPrd_sub_ID(String prd_sub_ID) {
        this.prd_sub_ID = prd_sub_ID;
    }

    public String getPrd_brd_ID() {
        return prd_brd_ID;
    }

    public void setPrd_brd_ID(String prd_brd_ID) {
        this.prd_brd_ID = prd_brd_ID;
    }

    public String getPrd_EnableOrderHold() {
        return prd_EnableOrderHold;
    }

    public void setPrd_EnableOrderHold(String prd_EnableOrderHold) {
        this.prd_EnableOrderHold = prd_EnableOrderHold;
    }

    public String getPrd_EnableReturnHold() {
        return prd_EnableReturnHold;
    }

    public void setPrd_EnableReturnHold(String prd_EnableReturnHold) {
        this.prd_EnableReturnHold = prd_EnableReturnHold;
    }

    public String getPrd_EnableDeliveryHold() {
        return prd_EnableDeliveryHold;
    }

    public void setPrd_EnableDeliveryHold(String prd_EnableDeliveryHold) {
        this.prd_EnableDeliveryHold = prd_EnableDeliveryHold;
    }

    public String getPrd_NameArabic() {
        return prd_NameArabic;
    }

    public void setPrd_NameArabic(String prd_NameArabic) {
        this.prd_NameArabic = prd_NameArabic;
    }

    public String getPrd_DescArabic() {
        return prd_DescArabic;
    }

    public void setPrd_DescArabic(String prd_DescArabic) {
        this.prd_DescArabic = prd_DescArabic;
    }

    public String getPrd_Image() {
        return prd_Image;
    }

    public void setPrd_Image(String prd_Image) {
        this.prd_Image = prd_Image;
    }

    public String getPrd_SortOrder() {
        return prd_SortOrder;
    }

    public void setPrd_SortOrder(String prd_SortOrder) {
        this.prd_SortOrder = prd_SortOrder;
    }

    public String getBrd_Code() {
        return brd_Code;
    }

    public void setBrd_Code(String brd_Code) {
        this.brd_Code = brd_Code;
    }

    public String getBrd_Name() {
        return brd_Name;
    }

    public void setBrd_Name(String brd_Name) {
        this.brd_Name = brd_Name;
    }

    public String getPrd_BaseUOM() {
        return prd_BaseUOM;
    }

    public void setPrd_BaseUOM(String prd_BaseUOM) {
        this.prd_BaseUOM = prd_BaseUOM;
    }

}
