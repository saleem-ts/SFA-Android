package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

public class DeliveryDetailNewDataModel {
    private int pKey;
    private int index;


    public String getDln_id() {
        return dln_id;
    }

    public void setDln_id(String dln_id) {
        this.dln_id = dln_id;
    }

    private String dln_id,item_id,h_uom,lineNumber,l_uom,qtychanged,cusId,h_qty,l_qty,deliveryStatus,enableDeliveryHold,approvalStatus,approvalRemark,priceUpdateFlag;
    private String disc_amt,is_promo;

    public String getIs_promo() {
        return is_promo;
    }

    public void setIs_promo(String is_promo) {
        this.is_promo = is_promo;
    }

    private String disc_percentage,priceUpdateHFlag,priceUpdateLFlag,catName,subCatName;

    public String getDisc_amt() {
        return disc_amt;
    }

    public String getPriceUpdateHFlag() {
        return priceUpdateHFlag;
    }

    public String getCatName() {
        return catName;
    }

    public void setCatName(String catName) {
        this.catName = catName;
    }

    public String getSubCatName() {
        return subCatName;
    }

    public void setSubCatName(String subCatName) {
        this.subCatName = subCatName;
    }

    public void setPriceUpdateHFlag(String priceUpdateHFlag) {
        this.priceUpdateHFlag = priceUpdateHFlag;
    }

    public String getPriceUpdateLFlag() {
        return priceUpdateLFlag;
    }

    public void setPriceUpdateLFlag(String priceUpdateLFlag) {
        this.priceUpdateLFlag = priceUpdateLFlag;
    }

    public void setDisc_amt(String disc_amt) {
        this.disc_amt = disc_amt;
    }

    public String getDisc_percentage() {
        return disc_percentage;
    }

    public void setDisc_percentage(String disc_percentage) {
        this.disc_percentage = disc_percentage;
    }

    String deliveyType;
    String dsp_DeliveryType,delverynumber,reasonId,itemDesc,itemPrice,loseInTransit,reasonCode;
    private String HigherPrice;

    public void setLowerPrice(String lowerPrice) {
        LowerPrice = lowerPrice;
    }

    private String LowerPrice;

    public String getHigherPrice() {
        return HigherPrice;
    }

    public void setHigherPrice(String higherPrice) {
        HigherPrice = higherPrice;
    }

    public String getLowerPrice() {
        return LowerPrice;
    }

    public String getReasonCode() {
        return reasonCode;
    }

    public void setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
    }

    public String getLoseInTransit() {
        return loseInTransit;
    }

    public void setLoseInTransit(String loseInTransit) {
        this.loseInTransit = loseInTransit;
    }

    public String getItemPrice() {
        return itemPrice;
    }

    public void setItemPrice(String itemPrice) {
        this.itemPrice = itemPrice;
    }

    public String getIsDeliveryHold() {
        return isDeliveryHold;
    }

    public void setIsDeliveryHold(String isDeliveryHold) {
        this.isDeliveryHold = isDeliveryHold;
    }

    String isDeliveryHold;
    private String sold_h_uom_id,sold_l_uom_id,sold_h_uom_qty,sold_l_uom_qty;
    private String sale_h_uom_id,sale_l_uom_id,sale_h_uom_qty,sale_l_uom_qty,DelcaseQty,DelpieceQty,Delh_uom_id,Dell_uom_id,spec,weighing_item;

    public String getItemDesc() {
        return itemDesc;
    }

    public void setItemDesc(String itemDesc) {
        this.itemDesc = itemDesc;
    }

    public String getDelcaseQty() {
        return DelcaseQty;
    }

    public void setDelcaseQty(String delcaseQty) {
        DelcaseQty = delcaseQty;
    }

    public String getDelpieceQty() {
        return DelpieceQty;
    }

    public String getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(String lineNumber) {
        this.lineNumber = lineNumber;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public String getPriceUpdateFlag() {
        return priceUpdateFlag;
    }

    public void setPriceUpdateFlag(String priceUpdateFlag) {
        this.priceUpdateFlag = priceUpdateFlag;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public String getApprovalRemark() {
        return approvalRemark;
    }

    public void setApprovalRemark(String approvalRemark) {
        this.approvalRemark = approvalRemark;
    }

    public String getEnableDeliveryHold() {
        return enableDeliveryHold;
    }

    public String getSpec() {
        return spec;
    }

    public String getReasonId() {
        return reasonId;
    }

    public void setReasonId(String reasonId) {
        this.reasonId = reasonId;
    }

    public String getWeighing_item() {
        return weighing_item;
    }

    public void setWeighing_item(String weighing_item) {
        this.weighing_item = weighing_item;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public void setEnableDeliveryHold(String enableDeliveryHold) {
        this.enableDeliveryHold = enableDeliveryHold;
    }

    public void setDelpieceQty(String delpieceQty) {
        DelpieceQty = delpieceQty;
    }

    public String getDelh_uom_id() {
        return Delh_uom_id;
    }

    public void setDelh_uom_id(String delh_uom_id) {
        Delh_uom_id = delh_uom_id;
    }

    public String getDell_uom_id() {
        return Dell_uom_id;
    }

    public void setDell_uom_id(String dell_uom_id) {
        Dell_uom_id = dell_uom_id;
    }

    public String getSold_h_uom_id() {
        return sold_h_uom_id;
    }

    public void setSold_h_uom_id(String sold_h_uom_id) {
        this.sold_h_uom_id = sold_h_uom_id;
    }

    public String getSold_l_uom_id() {
        return sold_l_uom_id;
    }

    public void setSold_l_uom_id(String sold_l_uom_id) {
        this.sold_l_uom_id = sold_l_uom_id;
    }

    public String getSold_h_uom_qty() {
        return sold_h_uom_qty;
    }

    public void setSold_h_uom_qty(String sold_h_uom_qty) {
        this.sold_h_uom_qty = sold_h_uom_qty;
    }

    public String getSold_l_uom_qty() {
        return sold_l_uom_qty;
    }

    public void setSold_l_uom_qty(String sold_l_uom_qty) {
        this.sold_l_uom_qty = sold_l_uom_qty;
    }

    public String getSale_h_uom_id() {
        return sale_h_uom_id;
    }

    public void setSale_h_uom_id(String sale_h_uom_id) {
        this.sale_h_uom_id = sale_h_uom_id;
    }

    public String getSale_l_uom_id() {
        return sale_l_uom_id;
    }

    public void setSale_l_uom_id(String sale_l_uom_id) {
        this.sale_l_uom_id = sale_l_uom_id;
    }

    public String getSale_h_uom_qty() {
        return sale_h_uom_qty;
    }

    public void setSale_h_uom_qty(String sale_h_uom_qty) {
        this.sale_h_uom_qty = sale_h_uom_qty;
    }

    public String getSale_l_uom_qty() {
        return sale_l_uom_qty;
    }

    public void setSale_l_uom_qty(String sale_l_uom_qty) {
        this.sale_l_uom_qty = sale_l_uom_qty;
    }

    public String getH_qty() {
        return h_qty;
    }

    public void setH_qty(String h_qty) {
        this.h_qty = h_qty;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    public void setDeliveryStatus(String deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    public String getL_qty() {
        return l_qty;
    }

    public void setL_qty(String l_qty) {
        this.l_qty = l_qty;
    }

    public String getCusId() {
        return cusId;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    public String getDeliveyType() {
        return deliveyType;
    }

    public void setDeliveyType(String deliveyType) {
        this.deliveyType = deliveyType;
    }

    public String getDsp_DeliveryType() {
        return dsp_DeliveryType;
    }

    public void setDsp_DeliveryType(String dsp_DeliveryType) {
        this.dsp_DeliveryType = dsp_DeliveryType;
    }

    public String getDelverynumber() {
        return delverynumber;
    }

    public void setDelverynumber(String delverynumber) {
        this.delverynumber = delverynumber;
    }

    public String getQtychanged() {
        return qtychanged;
    }

    public void setQtychanged(String qtychanged) {
        this.qtychanged = qtychanged;
    }

    private String is_vat_enabel,vat_percentage;

    public String getIs_vat_enabel() {
        return is_vat_enabel;
    }

    public void setIs_vat_enabel(String is_vat_enabel) {
        this.is_vat_enabel = is_vat_enabel;
    }

    public String getVat_percentage() {
        return vat_percentage;
    }

    public void setVat_percentage(String vat_percentage) {
        this.vat_percentage = vat_percentage;
    }

    public String getH_uom() {
        return h_uom;
    }

    public void setH_uom(String h_uom) {
        this.h_uom = h_uom;
    }

    public String getL_uom() {
        return l_uom;
    }

    public void setL_uom(String l_uom) {
        this.l_uom = l_uom;
    }

    private String head_id;
    private String transaction_id;
    private String trans_type;
    private String tot_qty;
    private Double Discount;

    public Double getDiscount() {
        return Discount;
    }

    public void setDiscount(Double discount) {
        Discount = discount;
    }

    public String getTot_qty() {
        return tot_qty;
    }

    public void setTot_qty(String tot_qty) {
        this.tot_qty = tot_qty;
    }

    public String getTrans_type() {
        return trans_type;
    }

    public void setTrans_type(String trans_type) {
        this.trans_type = trans_type;
    }

    private String dsd_FinalQty;
    private String dsd_PcFinalQty;
    private String dsd_ID ;
    private String dsp_ID  ;
    private String reqQty;
    private String collected;
    private String prevDelivered;
    private String price;
    private String caseprice;
    private String pieceprice;
    private String itm_name;
    private String lo_qty;
    private String adj_qty;
    private String final_qty,final_h_uom;
    private String lo_qty_Piece;
    private String adj_qty_Piece;
    private String final_qty_Piece,final_l_uom;
    private String itmNameArabic;

    public String getItmNameArabic() {
        return itmNameArabic;
    }

    public void setItmNameArabic(String itmNameArabic) {
        this.itmNameArabic = itmNameArabic;
    }

    public String getFinal_h_uom() {
        return final_h_uom;
    }

    public void setFinal_h_uom(String final_h_uom) {
        this.final_h_uom = final_h_uom;
    }

    public String getFinal_l_uom() {
        return final_l_uom;
    }

    public void setFinal_l_uom(String final_l_uom) {
        this.final_l_uom = final_l_uom;
    }

    private String item_upc;
    private String lineTotal;
    private String is_partially_delivered;
    private String cat_id;
    private String sub_id;
    private String isVatEnabled;
    private String vatPercent;
    private String vatAmount;
    private String uom;
    private String payment_type;

    public String getPayment_type() {
        return payment_type;
    }

    public void setPayment_type(String payment_type) {
        this.payment_type = payment_type;
    }

    public String getUom() {
        return uom;
    }

    public void setUom(String uom) {
        this.uom = uom;
    }

    public String getVatAmount() {
        return vatAmount;
    }

    public void setVatAmount(String vatAmount) {
        this.vatAmount = vatAmount;
    }

    public String getVatPercent() {
        return vatPercent;
    }

    public void setVatPercent(String vatPercent) {
        this.vatPercent = vatPercent;
    }

    public String getIsVatEnabled() {
        return isVatEnabled;
    }

    public void setIsVatEnabled(String isVatEnabled) {
        this.isVatEnabled = isVatEnabled;
    }

    public String getCat_id() {
        return cat_id;
    }

    public void setCat_id(String cat_id) {
        this.cat_id = cat_id;
    }

    public String getSub_id() {
        return sub_id;
    }

    public void setSub_id(String sub_id) {
        this.sub_id = sub_id;
    }

    public String getDsd_PcFinalQty() {
        return dsd_PcFinalQty;
    }

    public void setDsd_PcFinalQty(String dsd_PcFinalQty) {
        this.dsd_PcFinalQty = dsd_PcFinalQty;
    }

    public String getIs_partially_delivered() {
        return is_partially_delivered;
    }

    public void setIs_partially_delivered(String is_partially_delivered) {
        this.is_partially_delivered = is_partially_delivered;
    }

    private int sortOrder;

    public String getHead_id() {
        return head_id;
    }

    public void setHead_id(String head_id) {
        this.head_id = head_id;
    }

    public String getTransaction_id() {
        return transaction_id;
    }

    public void setTransaction_id(String transaction_id) {
        this.transaction_id = transaction_id;
    }

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getItem_id() {
        return item_id;
    }

    public void setItem_id(String item_id) {
        this.item_id = item_id;
    }

    public String getDsd_FinalQty() {
        return dsd_FinalQty;
    }

    public void setDsd_FinalQty(String dsd_FinalQty) {
        this.dsd_FinalQty = dsd_FinalQty;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getItm_name() {
        return itm_name;
    }

    public void setItm_name(String itm_name) {
        this.itm_name = itm_name;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public String getReqQty() {
        return reqQty;
    }

    public void setReqQty(String reqQty) {
        this.reqQty = reqQty;
    }

    public String getDsd_ID() {
        return dsd_ID;
    }

    public void setDsd_ID(String dsd_ID) {
        this.dsd_ID = dsd_ID;
    }

    public String getDsp_ID() {
        return dsp_ID;
    }

    public void setDsp_ID(String dsp_ID) {
        this.dsp_ID = dsp_ID;
    }

    public String getCollected() {
        return collected;
    }

    public void setCollected(String collected) {
        this.collected = collected;
    }

    public String getPrevDelivered() {
        return prevDelivered;
    }

    public void setPrevDelivered(String prevDelivered) {
        this.prevDelivered = prevDelivered;
    }

    public String getLo_qty() {
        return lo_qty;
    }

    public void setLo_qty(String lo_qty) {
        this.lo_qty = lo_qty;
    }

    public String getAdj_qty() {
        return adj_qty;
    }

    public void setAdj_qty(String adj_qty) {
        this.adj_qty = adj_qty;
    }

    public String getFinal_qty() {
        return final_qty;
    }

    public void setFinal_qty(String final_qty) {
        this.final_qty = final_qty;
    }

    public String getLo_qty_Piece() {
        return lo_qty_Piece;
    }

    public void setLo_qty_Piece(String lo_qty_Piece) {
        this.lo_qty_Piece = lo_qty_Piece;
    }

    public String getAdj_qty_Piece() {
        return adj_qty_Piece;
    }

    public void setAdj_qty_Piece(String adj_qty_Piece) {
        this.adj_qty_Piece = adj_qty_Piece;
    }

    public String getFinal_qty_Piece() {
        return final_qty_Piece;
    }

    public void setFinal_qty_Piece(String final_qty_Piece) {
        this.final_qty_Piece = final_qty_Piece;
    }


    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }

    public String getCaseprice() {
        return caseprice;
    }

    public void setCaseprice(String caseprice) {
        this.caseprice = caseprice;
    }

    public String getPieceprice() {
        return pieceprice;
    }

    public void setPieceprice(String pieceprice) {
        this.pieceprice = pieceprice;
    }

    public String getItem_upc() {
        return item_upc;
    }

    public void setItem_upc(String item_upc) {
        this.item_upc = item_upc;
    }

    public String getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(String lineTotal) {
        this.lineTotal = lineTotal;
    }

    private String itemCode;
    private String liHUom;
    private String liHUomUpc;
    private String liLUomUpc;
    private String liHUomName;
    private String liLUomName;

    public String getLiHUomUpc() {
        return liHUomUpc;
    }

    public void setLiHUomUpc(String liHUomUpc) {
        this.liHUomUpc = liHUomUpc;
    }

    public String getLiLUomUpc() {
        return liLUomUpc;
    }

    public void setLiLUomUpc(String liLUomUpc) {
        this.liLUomUpc = liLUomUpc;
    }

    public String getLiHUomName() {
        return liHUomName;
    }

    public void setLiHUomName(String liHUomName) {
        this.liHUomName = liHUomName;
    }

    public String getLiLUomName() {
        return liLUomName;
    }

    public void setLiLUomName(String liLUomName) {
        this.liLUomName = liLUomName;
    }

    private String liHQty;
    private String liLUom;
    private String liLQty;
    private String  adjHUomUpc;
    private String  adjLUomUpc;

    public String getAdjHUomUpc() {
        return adjHUomUpc;
    }

    public void setAdjHUomUpc(String adjHUomUpc) {
        this.adjHUomUpc = adjHUomUpc;
    }

    public String getAdjLUomUpc() {
        return adjLUomUpc;
    }

    public void setAdjLUomUpc(String adjLUomUpc) {
        this.adjLUomUpc = adjLUomUpc;
    }

    public String getAdjHUomName() {
        return adjHUomName;
    }

    public void setAdjHUomName(String adjHUomName) {
        this.adjHUomName = adjHUomName;
    }

    public String getAdjLUomName() {
        return adjLUomName;
    }

    public void setAdjLUomName(String adjLUomName) {
        this.adjLUomName = adjLUomName;
    }

    public String getFinHUomUpc() {
        return finHUomUpc;
    }

    public void setFinHUomUpc(String finHUomUpc) {
        this.finHUomUpc = finHUomUpc;
    }

    public String getFinLUomUpc() {
        return finLUomUpc;
    }

    public void setFinLUomUpc(String finLUomUpc) {
        this.finLUomUpc = finLUomUpc;
    }

    public String getFinHUomName() {
        return finHUomName;
    }

    public void setFinHUomName(String finHUomName) {
        this.finHUomName = finHUomName;
    }

    public String getFinLUomName() {
        return finLUomName;
    }

    public void setFinLUomName(String finLUomName) {
        this.finLUomName = finLUomName;
    }

    private String  adjHUomName;
    private String  adjLUomName;
    private String adjHUom;
    private String adjHQty;
    private String adjLUom;
    private String adjLQty;
    private String  finHUomUpc;
    private String  finLUomUpc;
    private String  finHUomName;
    private String  finLUomName;
    private String finHUom;
    private String finHQty;
    private String finLUom;
    private String finHUomPrice;
    private String finLUomPrice;

    public String getFinHUomPrice() {
        return finHUomPrice;
    }

    public void setFinHUomPrice(String finHUomPrice) {
        this.finHUomPrice = finHUomPrice;
    }

    public String getFinLUomPrice() {
        return finLUomPrice;
    }

    public void setFinLUomPrice(String finLUomPrice) {
        this.finLUomPrice = finLUomPrice;
    }

    private String finLQty;

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getLiHUom() {
        return liHUom;
    }

    public void setLiHUom(String liHUom) {
        this.liHUom = liHUom;
    }

    public String getLiHQty() {
        return liHQty;
    }

    public void setLiHQty(String liHQty) {
        this.liHQty = liHQty;
    }

    public String getLiLUom() {
        return liLUom;
    }

    public void setLiLUom(String liLUom) {
        this.liLUom = liLUom;
    }

    public String getLiLQty() {
        return liLQty;
    }

    public void setLiLQty(String liLQty) {
        this.liLQty = liLQty;
    }

    public String getAdjHUom() {
        return adjHUom;
    }

    public void setAdjHUom(String adjHUom) {
        this.adjHUom = adjHUom;
    }

    public String getAdjHQty() {
        return adjHQty;
    }

    public void setAdjHQty(String adjHQty) {
        this.adjHQty = adjHQty;
    }

    public String getAdjLUom() {
        return adjLUom;
    }

    public void setAdjLUom(String adjLUom) {
        this.adjLUom = adjLUom;
    }

    public String getAdjLQty() {
        return adjLQty;
    }

    public void setAdjLQty(String adjLQty) {
        this.adjLQty = adjLQty;
    }

    public String getFinHUom() {
        return finHUom;
    }

    public void setFinHUom(String finHUom) {
        this.finHUom = finHUom;
    }

    public String getFinHQty() {
        return finHQty;
    }

    public void setFinHQty(String finHQty) {
        this.finHQty = finHQty;
    }

    public String getFinLUom() {
        return finLUom;
    }

    public void setFinLUom(String finLUom) {
        this.finLUom = finLUom;
    }

    public String getFinLQty() {
        return finLQty;
    }

    public void setFinLQty(String finLQty) {
        this.finLQty = finLQty;
    }
}

