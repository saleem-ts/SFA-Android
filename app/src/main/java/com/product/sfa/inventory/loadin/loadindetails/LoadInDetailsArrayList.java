package com.product.sfa.inventory.loadin.loadindetails;

import java.io.Serializable;

public class LoadInDetailsArrayList implements Serializable {

    String  lid_prd_ID;
    String  lid_header_ID;

    public String getWeighingItem() {
        return weighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        this.weighingItem = weighingItem;
    }

    String  lih_id,spec,discPercent,weighingItem;

    public String getDiscPercent() {
        return discPercent;
    }

    public void setDiscPercent(String discPercent) {
        this.discPercent = discPercent;
    }

    public String getLih_id() {
        return lih_id;
    }

    public void setLih_id(String lih_id) {
        this.lih_id = lih_id;
    }

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getLid_header_ID() {
        return lid_header_ID;
    }

    public void setLid_header_ID(String lid_header_ID) {
        this.lid_header_ID = lid_header_ID;
    }

    String prd_Name;

    public String getPromoFlag() {
        return PromoFlag;
    }

    public void setPromoFlag(String promoFlag) {
        PromoFlag = promoFlag;
    }

    String PromoFlag;
    String prd_NameArabic;
    String prd_Code;
    String lid_ID;
    String EndStock_H_UOM;
    String EndStock_H_UOM_name;
    String lod_EndStock_H_Qty;
    String EndStock_L_UOM;
    String EndStock_L_UOM_Name;
    String lod_EndStock_L_Qty;
    String Fresh_H_UOM;
    String Fresh_H_UOM_Name;
    String Fresh_HigherQty;
    String Fresh_L_UOM;
    String Fresh_L_UOM_Name;

    public String getFresh_HigherQty() {
        return Fresh_HigherQty;
    }

    public void setFresh_HigherQty(String fresh_HigherQty) {
        Fresh_HigherQty = fresh_HigherQty;
    }

    public String getFresh_LowerQty() {
        return Fresh_LowerQty;
    }

    public void setFresh_LowerQty(String fresh_LowerQty) {
        Fresh_LowerQty = fresh_LowerQty;
    }

    String Fresh_LowerQty;
    String Final_H_UOM;
    String Final_H_UOM_Name;
    String Final_H_Qty;
    String Final_L_UOM;
    String Final_L_UOM_Name;
    String Final_L_Qty;
    String Adj_H_UOM;
    String Adj_L_UOM;
    String Adj_H_UOM_Name;
    String Adj_L_UOM_Name;
    String lid_AdjHigherQty;
    String lid_AdjLowerQty;
    String LI_H_UOM,LI_H_UomUpc;
    String LI_H_UOM_Name;
    String LI_H_Qty;
    String LI_L_UOM,LI_L_UomUpc;

    public String getLI_H_UomUpc() {
        return LI_H_UomUpc;
    }

    public void setLI_H_UomUpc(String LI_H_UomUpc) {
        this.LI_H_UomUpc = LI_H_UomUpc;
    }

    public String getLI_L_UomUpc() {
        return LI_L_UomUpc;
    }

    public void setLI_L_UomUpc(String LI_L_UomUpc) {
        this.LI_L_UomUpc = LI_L_UomUpc;
    }

    public String getEndStock_H_UOM_name() {
        return EndStock_H_UOM_name;
    }

    public void setEndStock_H_UOM_name(String endStock_H_UOM_name) {
        EndStock_H_UOM_name = endStock_H_UOM_name;
    }

    public String getEndStock_L_UOM_Name() {
        return EndStock_L_UOM_Name;
    }

    public void setEndStock_L_UOM_Name(String endStock_L_UOM_Name) {
        EndStock_L_UOM_Name = endStock_L_UOM_Name;
    }

    public String getFresh_H_UOM_Name() {
        return Fresh_H_UOM_Name;
    }

    public void setFresh_H_UOM_Name(String fresh_H_UOM_Name) {
        Fresh_H_UOM_Name = fresh_H_UOM_Name;
    }

    public String getFresh_L_UOM_Name() {
        return Fresh_L_UOM_Name;
    }

    public void setFresh_L_UOM_Name(String fresh_L_UOM_Name) {
        Fresh_L_UOM_Name = fresh_L_UOM_Name;
    }

    public String getFinal_H_UOM_Name() {
        return Final_H_UOM_Name;
    }

    public void setFinal_H_UOM_Name(String final_H_UOM_Name) {
        Final_H_UOM_Name = final_H_UOM_Name;
    }

    public String getFinal_L_UOM_Name() {
        return Final_L_UOM_Name;
    }

    public void setFinal_L_UOM_Name(String final_L_UOM_Name) {
        Final_L_UOM_Name = final_L_UOM_Name;
    }

    public String getAdj_H_UOM_Name() {
        return Adj_H_UOM_Name;
    }

    public void setAdj_H_UOM_Name(String adj_H_UOM_Name) {
        Adj_H_UOM_Name = adj_H_UOM_Name;
    }

    public String getAdj_L_UOM_Name() {
        return Adj_L_UOM_Name;
    }

    public void setAdj_L_UOM_Name(String adj_L_UOM_Name) {
        Adj_L_UOM_Name = adj_L_UOM_Name;
    }

    public String getLI_H_UOM_Name() {
        return LI_H_UOM_Name;
    }

    public void setLI_H_UOM_Name(String LI_H_UOM_Name) {
        this.LI_H_UOM_Name = LI_H_UOM_Name;
    }

    public String getLI_L_UOM_Name() {
        return LI_L_UOM_Name;
    }

    public void setLI_L_UOM_Name(String LI_L_UOM_Name) {
        this.LI_L_UOM_Name = LI_L_UOM_Name;
    }

    String LI_L_UOM_Name;
    String LI_L_Qty;
    String Sys_H_Qty;
    String Sys_H_UOM;
    String Sys_L_UOM;
    String Sys_L_Qty;
    String Total_Qty;

   String id,index;

    public String getSys_H_Qty() {
        return Sys_H_Qty;
    }

    public void setSys_H_Qty(String sys_H_Qty) {
        Sys_H_Qty = sys_H_Qty;
    }

    public String getSys_H_UOM() {
        return Sys_H_UOM;
    }

    public void setSys_H_UOM(String sys_H_UOM) {
        Sys_H_UOM = sys_H_UOM;
    }

    public String getSys_L_UOM() {
        return Sys_L_UOM;
    }

    public void setSys_L_UOM(String sys_L_UOM) {
        Sys_L_UOM = sys_L_UOM;
    }

    public String getSys_L_Qty() {
        return Sys_L_Qty;
    }

    public void setSys_L_Qty(String sys_L_Qty) {
        Sys_L_Qty = sys_L_Qty;
    }

    public String getTotal_Qty() {
        return Total_Qty;
    }

    public void setTotal_Qty(String total_Qty) {
        Total_Qty = total_Qty;
    }

    public String getAdj_L_UOM() {
        return Adj_L_UOM;
    }

    public void setAdj_L_UOM(String adj_L_UOM) {
        Adj_L_UOM = adj_L_UOM;
    }

    public String getLid_prd_ID() {
        return lid_prd_ID;
    }

    public void setLid_prd_ID(String lid_prd_ID) {
        this.lid_prd_ID = lid_prd_ID;
    }

    public String getPrd_Name() {
        return prd_Name;
    }

    public void setPrd_Name(String prd_Name) {
        this.prd_Name = prd_Name;
    }

    public String getPrd_NameArabic() {
        return prd_NameArabic;
    }

    public void setPrd_NameArabic(String prd_NameArabic) {
        this.prd_NameArabic = prd_NameArabic;
    }

    public String getPrd_Code() {
        return prd_Code;
    }

    public void setPrd_Code(String prd_Code) {
        this.prd_Code = prd_Code;
    }

    public String getLid_ID() {
        return lid_ID;
    }

    public void setLid_ID(String lid_ID) {
        this.lid_ID = lid_ID;
    }

    public String getEndStock_H_UOM() {
        return EndStock_H_UOM;
    }

    public void setEndStock_H_UOM(String endStock_H_UOM) {
        EndStock_H_UOM = endStock_H_UOM;
    }

    public String getLod_EndStock_H_Qty() {
        return lod_EndStock_H_Qty;
    }

    public void setLod_EndStock_H_Qty(String lod_EndStock_H_Qty) {
        this.lod_EndStock_H_Qty = lod_EndStock_H_Qty;
    }

    public String getEndStock_L_UOM() {
        return EndStock_L_UOM;
    }

    public void setEndStock_L_UOM(String endStock_L_UOM) {
        EndStock_L_UOM = endStock_L_UOM;
    }

    public String getLod_EndStock_L_Qty() {
        return lod_EndStock_L_Qty;
    }

    public void setLod_EndStock_L_Qty(String lod_EndStock_L_Qty) {
        this.lod_EndStock_L_Qty = lod_EndStock_L_Qty;
    }

    public String getFresh_H_UOM() {
        return Fresh_H_UOM;
    }

    public void setFresh_H_UOM(String fresh_H_UOM) {
        Fresh_H_UOM = fresh_H_UOM;
    }


    public String getFresh_L_UOM() {
        return Fresh_L_UOM;
    }

    public void setFresh_L_UOM(String fresh_L_UOM) {
        Fresh_L_UOM = fresh_L_UOM;
    }


    public String getFinal_H_UOM() {
        return Final_H_UOM;
    }

    public void setFinal_H_UOM(String final_H_UOM) {
        Final_H_UOM = final_H_UOM;
    }

    public String getFinal_H_Qty() {
        return Final_H_Qty;
    }

    public void setFinal_H_Qty(String final_H_Qty) {
        Final_H_Qty = final_H_Qty;
    }

    public String getFinal_L_UOM() {
        return Final_L_UOM;
    }

    public void setFinal_L_UOM(String final_L_UOM) {
        Final_L_UOM = final_L_UOM;
    }

    public String getFinal_L_Qty() {
        return Final_L_Qty;
    }

    public void setFinal_L_Qty(String final_L_Qty) {
        Final_L_Qty = final_L_Qty;
    }

    public String getAdj_H_UOM() {
        return Adj_H_UOM;
    }

    public void setAdj_H_UOM(String adj_H_UOM) {
        Adj_H_UOM = adj_H_UOM;
    }

    public String getLid_AdjHigherQty() {
        return lid_AdjHigherQty;
    }

    public void setLid_AdjHigherQty(String lid_AdjHigherQty) {
        this.lid_AdjHigherQty = lid_AdjHigherQty;
    }

    public String getLid_AdjLowerQty() {
        return lid_AdjLowerQty;
    }

    public void setLid_AdjLowerQty(String lid_AdjLowerQty) {
        this.lid_AdjLowerQty = lid_AdjLowerQty;
    }

    public String getLI_H_UOM() {
        return LI_H_UOM;
    }

    public void setLI_H_UOM(String LI_H_UOM) {
        this.LI_H_UOM = LI_H_UOM;
    }

    public String getLI_H_Qty() {
        return LI_H_Qty;
    }

    public void setLI_H_Qty(String LI_H_Qty) {
        this.LI_H_Qty = LI_H_Qty;
    }

    public String getLI_L_UOM() {
        return LI_L_UOM;
    }

    public void setLI_L_UOM(String LI_L_UOM) {
        this.LI_L_UOM = LI_L_UOM;
    }

    public String getLI_L_Qty() {
        return LI_L_Qty;
    }

    public void setLI_L_Qty(String LI_L_Qty) {
        this.LI_L_Qty = LI_L_Qty;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }





































    public String getDecimalCount() {
        return decimalCount;
    }

    public void setDecimalCount(String decimalCount) {
        this.decimalCount = decimalCount;
    }

    String itemName, itemId, itemCode,load_id,upc,status,lid_id,catId,subCatId;

    public String getLid_id() {
        return lid_id;
    }

    public void setLid_id(String lid_id) {
        this.lid_id = lid_id;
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



    public String getLoad_id() {
        return load_id;
    }

    public void setLoad_id(String load_id) {
        this.load_id = load_id;
    }

    String lineTotal;
    String csSysQty,pcSysQty;
    String csAdjQty,pcAdjQty;
    String csLiQty,pcLiQty;
    String casePrice,piecePrice;
    String csOpnQty,pcOpnQty;
    String csFreshQty,pcFreshQty,decimalCount,arabicItemName;

    public String getArabicItemName() {
        return arabicItemName;
    }

    public void setArabicItemName(String arabicItemName) {
        this.arabicItemName = arabicItemName;
    }

    public String getCsOpnQty() {
        return csOpnQty;
    }

    public void setCsOpnQty(String csOpnQty) {
        this.csOpnQty = csOpnQty;
    }

    public String getPcOpnQty() {
        return pcOpnQty;
    }

    public void setPcOpnQty(String pcOpnQty) {
        this.pcOpnQty = pcOpnQty;
    }

    public String getCsFreshQty() {
        return csFreshQty;
    }

    public void setCsFreshQty(String csFreshQty) {
        this.csFreshQty = csFreshQty;
    }

    public String getPcFreshQty() {
        return pcFreshQty;
    }

    public void setPcFreshQty(String pcFreshQty) {
        this.pcFreshQty = pcFreshQty;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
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

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
    }

    public String getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(String lineTotal) {
        this.lineTotal = lineTotal;
    }

    public String getCsSysQty() {
        return csSysQty;
    }

    public void setCsSysQty(String csSysQty) {
        this.csSysQty = csSysQty;
    }

    public String getPcSysQty() {
        return pcSysQty;
    }

    public void setPcSysQty(String pcSysQty) {
        this.pcSysQty = pcSysQty;
    }

    public String getCsAdjQty() {
        return csAdjQty;
    }

    public void setCsAdjQty(String csAdjQty) {
        this.csAdjQty = csAdjQty;
    }

    public String getPcAdjQty() {
        return pcAdjQty;
    }

    public void setPcAdjQty(String pcAdjQty) {
        this.pcAdjQty = pcAdjQty;
    }

    public String getCsLiQty() {
        return csLiQty;
    }

    public void setCsLiQty(String csLiQty) {
        this.csLiQty = csLiQty;
    }

    public String getPcLiQty() {
        return pcLiQty;
    }

    public void setPcLiQty(String pcLiQty) {
        this.pcLiQty = pcLiQty;
    }

    //LMD

    String dsdId;
    String enableOrderHold;
    String enableReturnHold;
    String enableDeliveryHold;
    String vatPercent;
    String baseUom;
    String HigherPrice;
    String LowerPrice;

    public String getTransType() {
        return TransType;
    }

    public void setTransType(String transType) {
        TransType = transType;
    }

    String TransType;

    public String getPru_Price() {
        return pru_Price;
    }

    public void setPru_Price(String pru_Price) {
        this.pru_Price = pru_Price;
    }

    String pru_Price;

    public String getDsd_dsp_ID() {
        return dsd_dsp_ID;
    }

    public void setDsd_dsp_ID(String dsd_dsp_ID) {
        this.dsd_dsp_ID = dsd_dsp_ID;
    }

    String dsd_dsp_ID;

    public String getHigherPrice() {
        return HigherPrice;
    }

    public void setHigherPrice(String higherPrice) {
        HigherPrice = higherPrice;
    }

    public String getLowerPrice() {
        return LowerPrice;
    }

    public void setLowerPrice(String lowerPrice) {
        LowerPrice = lowerPrice;
    }

    public String getDsdId() {
        return dsdId;
    }

    public String getEnableOrderHold() {
        return enableOrderHold;
    }

    public String getBaseUom() {
        return baseUom;
    }

    public void setBaseUom(String baseUom) {
        this.baseUom = baseUom;
    }

    public String getVatPercent() {
        return vatPercent;
    }

    public void setVatPercent(String vatPercent) {
        this.vatPercent = vatPercent;
    }

    public void setEnableOrderHold(String enableOrderHold) {
        this.enableOrderHold = enableOrderHold;
    }

    public String getEnableReturnHold() {
        return enableReturnHold;
    }

    public void setEnableReturnHold(String enableReturnHold) {
        this.enableReturnHold = enableReturnHold;
    }

    public String getEnableDeliveryHold() {
        return enableDeliveryHold;
    }

    public void setEnableDeliveryHold(String enableDeliveryHold) {
        this.enableDeliveryHold = enableDeliveryHold;
    }

    public void setDsdId(String dsdId) {
        this.dsdId = dsdId;
    }

    String reasonId;

    public String getReasonId() {
        return reasonId;
    }

    public void setReasonId(String reasonId) {
        this.reasonId = reasonId;
    }

}
