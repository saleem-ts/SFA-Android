package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice;

import com.product.sfa.utils.spinner.SpinnerDataModelUOM;

import java.util.ArrayList;

public class SalesDetailDataModel {

    private int pKey;

    public String getTotal_qty_new() {
        return total_qty_new;
    }

    public void setTotal_qty_new(String total_qty_new) {
        this.total_qty_new = total_qty_new;
    }

    String total_qty_new,delQty;

    public String getDelQty() {
        return delQty;
    }

    public void setDelQty(String delQty) {
        this.delQty = delQty;
    }

    public String getOfftakesaleqty() {
        return offtakesaleqty;
    }

    public void setOfftakesaleqty(String offtakesaleqty) {
        this.offtakesaleqty = offtakesaleqty;
    }

    public String getLastvisitsalesqty() {
        return lastvisitsalesqty;
    }

    public void setLastvisitsalesqty(String lastvisitsalesqty) {
        this.lastvisitsalesqty = lastvisitsalesqty;
    }

    String offtakesaleqty,assignHqty,assignLqty;

    public String getAssignHqty() {
        return assignHqty;
    }

    public void setAssignHqty(String assignHqty) {
        this.assignHqty = assignHqty;
    }

    public String getAssignLqty() {
        return assignLqty;
    }

    public void setAssignLqty(String assignLqty) {
        this.assignLqty = assignLqty;
    }

    String lastvisitsalesqty;
    String remarks;
    String DeliveryNumberLoadIn;
    String Deliverynumber;
    String DeliveyType;
    String Dsp_DeliveryType;
    String Qtychanged;
    String ItemDesc;
    String WeighingItem;
    String EnableDeliveryHold;
    String Uom;
    String approvalStatus;
    String approvalRemark;
    String balance;
    String RetQty;
    String prd_SecurityDepositAmount;
            String isRbItem;

    public String getIsRbItem() {
        return isRbItem;
    }

    public void setIsRbItem(String isRbItem) {
        this.isRbItem = isRbItem;
    }

    public String getPrd_SecurityDepositAmount() {
        return prd_SecurityDepositAmount;
    }

    public void setPrd_SecurityDepositAmount(String prd_SecurityDepositAmount) {
        this.prd_SecurityDepositAmount = prd_SecurityDepositAmount;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getRetQty() {
        return RetQty;
    }

    public void setRetQty(String retQty) {
        RetQty = retQty;
    }

    public String getDeliveryNumberLoadIn() {
        return DeliveryNumberLoadIn;
    }

    public String getWeighingItem() {
        return WeighingItem;
    }

    public String getUom() {
        return Uom;
    }

    public String getApprovalRemark() {
        return approvalRemark;
    }

    public void setApprovalRemark(String approvalRemark) {
        this.approvalRemark = approvalRemark;
    }

    public void setUom(String uom) {
        Uom = uom;
    }

    public void setWeighingItem(String weighingItem) {
        WeighingItem = weighingItem;
    }

    public String getDeliverynumber() {
        return Deliverynumber;
    }

    public void setDeliverynumber(String deliverynumber) {
        Deliverynumber = deliverynumber;
    }

    public String getDeliveyType() {
        return DeliveyType;
    }

    public void setDeliveyType(String deliveyType) {
        DeliveyType = deliveyType;
    }

    public String getDsp_DeliveryType() {
        return Dsp_DeliveryType;
    }

    public void setDsp_DeliveryType(String dsp_DeliveryType) {
        Dsp_DeliveryType = dsp_DeliveryType;
    }

    public String getQtychanged() {
        return Qtychanged;
    }

    public void setQtychanged(String qtychanged) {
        Qtychanged = qtychanged;
    }

    public String getItemDesc() {
        return ItemDesc;
    }

    public void setItemDesc(String itemDesc) {
        ItemDesc = itemDesc;
    }

    public String getEnableDeliveryHold() {
        return EnableDeliveryHold;
    }

    public void setEnableDeliveryHold(String enableDeliveryHold) {
        EnableDeliveryHold = enableDeliveryHold;
    }

    public void setDeliveryNumberLoadIn(String deliveryNumberLoadIn) {
        DeliveryNumberLoadIn = deliveryNumberLoadIn;
    }

    public String getTransType() {
        return TransType;
    }

    public void setTransType(String transType) {
        TransType = transType;
    }

    String TransType;
    String isPriceChange,confirmFlagN,confirmFlag,invoice_item;

    public String getInvoice_item() {
        return invoice_item;
    }

    public void setInvoice_item(String invoice_item) {
        this.invoice_item = invoice_item;
    }

    public String getConfirmFlagN() {
        return confirmFlagN;
    }

    public void setConfirmFlagN(String confirmFlagN) {
        this.confirmFlagN = confirmFlagN;
    }

    public String getConfirmFlag() {
        return confirmFlag;
    }

    public void setConfirmFlag(String confirmFlag) {
        this.confirmFlag = confirmFlag;
    }

    public String getLo_qty() {
        return Lo_qty;
    }

    public void setLo_qty(String lo_qty) {
        Lo_qty = lo_qty;
    }

    public String getLo_pc_qty() {
        return Lo_pc_qty;
    }

    public void setLo_pc_qty(String lo_pc_qty) {
        Lo_pc_qty = lo_pc_qty;
    }

    public String getLiHuom() {
        return LiHuom;
    }

    public void setLiHuom(String liHuom) {
        LiHuom = liHuom;
    }

    public String getLiLUom() {
        return LiLUom;
    }

    public void setLiLUom(String liLUom) {
        LiLUom = liLUom;
    }

    public String getAdj_qty() {
        return Adj_qty;
    }

    public void setAdj_qty(String adj_qty) {
        Adj_qty = adj_qty;
    }

    public String getAdj_pc_qty() {
        return Adj_pc_qty;
    }

    public void setAdj_pc_qty(String adj_pc_qty) {
        Adj_pc_qty = adj_pc_qty;
    }

    public String getAdjHUom() {
        return AdjHUom;
    }

    public void setAdjHUom(String adjHUom) {
        AdjHUom = adjHUom;
    }

    public String getAdjLUom() {
        return AdjLUom;
    }

    public void setAdjLUom(String adjLUom) {
        AdjLUom = adjLUom;
    }

    public String getReasonId() {
        return ReasonId;
    }

    public void setReasonId(String reasonId) {
        ReasonId = reasonId;
    }

    public String getPriceUpdateFlag() {
        return PriceUpdateFlag;
    }

    public void setPriceUpdateFlag(String priceUpdateFlag) {
        PriceUpdateFlag = priceUpdateFlag;
    }

    public String getCollected() {
        return Collected;
    }

    public void setCollected(String collected) {
        Collected = collected;
    }

    public String getDsp_id() {
        return Dsp_id;
    }

    public void setDsp_id(String dsp_id) {
        Dsp_id = dsp_id;
    }

    public String getWeighing_item() {
        return Weighing_item;
    }

    public void setWeighing_item(String weighing_item) {
        Weighing_item = weighing_item;
    }

    public String getItemPrice() {
        return ItemPrice;
    }

    public void setItemPrice(String itemPrice) {
        ItemPrice = itemPrice;
    }

    public String getDisc_percentage() {
        return Disc_percentage;
    }

    public void setDisc_percentage(String disc_percentage) {
        Disc_percentage = disc_percentage;
    }

    public String getDisc_amt() {
        return Disc_amt;
    }

    public void setDisc_amt(String disc_amt) {
        Disc_amt = disc_amt;
    }

    public String getLoseInTransit() {
        return LoseInTransit;
    }

    public void setLoseInTransit(String loseInTransit) {
        LoseInTransit = loseInTransit;
    }

    public String getReasonCode() {
        return ReasonCode;
    }

    public void setReasonCode(String reasonCode) {
        ReasonCode = reasonCode;
    }

    public String getLineNumber() {
        return LineNumber;
    }

    public void setLineNumber(String lineNumber) {
        LineNumber = lineNumber;
    }

    String hUomName;
    String lUomName;
    String H_van_stock,h_uom_Qty,l_uom_Qty;
    String L_van_stock,spec,l_van_Upc,h_van_Upc,h_van_uom_name,l_van_uom_name,l_van_upc,
            h_van_upc,higherStockQty,lowerStockQty,HigherStockUOMname,LowerStockUOMname,HStkUOMid,LStkUOMid,
            Lo_qty,Lo_pc_qty,LiHuom,LiLUom,Adj_qty,Adj_pc_qty,AdjHUom,AdjLUom,ReasonId,PriceUpdateFlag,Collected,Dsp_id,
            Weighing_item,ItemPrice,Disc_percentage,Disc_amt,LoseInTransit,ReasonCode,LineNumber,HUom,LUom;

    public String getHUom() {
        return HUom;
    }

    public void setHUom(String HUom) {
        this.HUom = HUom;
    }

    public String getLUom() {
        return LUom;
    }

    public void setLUom(String LUom) {
        this.LUom = LUom;
    }

    public String getHigherStockQty() {
        return higherStockQty;
    }

    public void setHigherStockQty(String higherStockQty) {
        this.higherStockQty = higherStockQty;
    }

    public String getLowerStockQty() {
        return lowerStockQty;
    }

    public void setLowerStockQty(String lowerStockQty) {
        this.lowerStockQty = lowerStockQty;
    }

    public String getHigherStockUOMname() {
        return HigherStockUOMname;
    }

    public void setHigherStockUOMname(String higherStockUOMname) {
        HigherStockUOMname = higherStockUOMname;
    }

    public String getLowerStockUOMname() {
        return LowerStockUOMname;
    }

    public void setLowerStockUOMname(String lowerStockUOMname) {
        LowerStockUOMname = lowerStockUOMname;
    }

    public String getHStkUOMid() {
        return HStkUOMid;
    }

    public void setHStkUOMid(String HStkUOMid) {
        this.HStkUOMid = HStkUOMid;
    }

    public String getLStkUOMid() {
        return LStkUOMid;
    }

    public void setLStkUOMid(String LStkUOMid) {
        this.LStkUOMid = LStkUOMid;
    }

    public String getH_uom_Qty() {
        return h_uom_Qty;
    }

    public void setH_uom_Qty(String h_uom_Qty) {
        this.h_uom_Qty = h_uom_Qty;
    }

    public String getL_uom_Qty() {
        return l_uom_Qty;
    }

    public void setL_uom_Qty(String l_uom_Qty) {
        this.l_uom_Qty = l_uom_Qty;
    }
    public String getH_van_Upc() {
        return h_van_Upc;
    }

    public void setH_van_Upc(String h_van_Upc) {
        this.h_van_Upc = h_van_Upc;
    }

    public String getL_van_Upc() {
        return l_van_Upc;
    }

    public void setL_van_Upc(String l_van_Upc) {
        this.l_van_Upc = l_van_Upc;
    }

    public String getSpec() {
        return spec;
    }

    public String getL_van_upc() {
        return l_van_upc;
    }

    public void setL_van_upc(String l_van_upc) {
        this.l_van_upc = l_van_upc;
    }

    public String getH_van_upc() {
        return h_van_upc;
    }

    public void setH_van_upc(String h_van_upc) {
        this.h_van_upc = h_van_upc;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getOdd_Id() {
        return odd_Id;
    }

    public void setOdd_Id(String odd_Id) {
        this.odd_Id = odd_Id;
    }

    String odd_Id;

    public String getAmount() {
        return Amount;
    }

    public void setAmount(String amount) {
        Amount = amount;
    }

    String Amount;

    public String getVat_amt() {
        return vat_amt;
    }

    public void setVat_amt(String vat_amt) {
        this.vat_amt = vat_amt;
    }

    String vat_amt;

    public String getTransTypenew() {
        return transTypenew;
    }

    public void setTransTypenew(String transTypenew) {
        this.transTypenew = transTypenew;
    }

    String transTypenew;

    public String gethUomName() {
        return hUomName;
    }

    public String getH_van_stock() {
        return H_van_stock;
    }

    public void setH_van_stock(String h_van_stock) {
        H_van_stock = h_van_stock;
    }

    public String getL_van_stock() {
        return L_van_stock;
    }

    public void setL_van_stock(String l_van_stock) {
        L_van_stock = l_van_stock;
    }

    public String getH_van_uom_name() {
        return h_van_uom_name;
    }

    public void setH_van_uom_name(String h_van_uom_name) {
        this.h_van_uom_name = h_van_uom_name;
    }

    public String getL_van_uom_name() {
        return l_van_uom_name;
    }

    public void setL_van_uom_name(String l_van_uom_name) {
        this.l_van_uom_name = l_van_uom_name;
    }


    public void sethUomName(String hUomName) {
        this.hUomName = hUomName;
    }

    public String getlUomName() {
        return lUomName;
    }

    public void setlUomName(String lUomName) {
        this.lUomName = lUomName;
    }

    public String getUom_id() {
        return uom_id;
    }

    public void setUom_id(String uom_id) {
        this.uom_id = uom_id;
    }

    String uom_id,price,qty;

    public String getIsPartialDelivery() {
        return isPartialDelivery;
    }

    public void setIsPartialDelivery(String isPartialDelivery) {
        this.isPartialDelivery = isPartialDelivery;
    }

    String isPartialDelivery;

    public String getCsdelive() {
        return csdelive;
    }

    public void setCsdelive(String csdelive) {
        this.csdelive = csdelive;
    }

    public String getPcdelive() {
        return pcdelive;
    }

    public void setPcdelive(String pcdelive) {
        this.pcdelive = pcdelive;
    }

    String csdelive;
    String pcdelive;
    String jobId;
    String totalWithoutDisc;

    public String getIsPriceChange() {
        return isPriceChange;
    }

    public void setIsPriceChange(String isPriceChange) {
        this.isPriceChange = isPriceChange;
    }

    String vatAmt;
    String discAmtAlias;
    String approvalReasonId;

    public String getPriceChangeStatus() {
        return priceChangeStatus;
    }

    public void setPriceChangeStatus(String priceChangeStatus) {
        this.priceChangeStatus = priceChangeStatus;
    }

    String priceChangeStatus,partialDeliveryApprovalStatus,Disc;

    public String getDisc() {
        return Disc;
    }

    public void setDisc(String disc) {
        Disc = disc;
    }

    public String getPartialDeliveryApprovalStatus() {
        return partialDeliveryApprovalStatus;
    }

    public void setPartialDeliveryApprovalStatus(String partialDeliveryApprovalStatus) {
        this.partialDeliveryApprovalStatus = partialDeliveryApprovalStatus;
    }

    public String getApprovalReasonId() {
        return approvalReasonId;
    }

    public void setApprovalReasonId(String approvalReasonId) {
        this.approvalReasonId = approvalReasonId;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public byte[] getItem_img() {
        return item_img;
    }

    public void setItem_img(byte[] item_img) {
        this.item_img = item_img;
    }

    private byte[] item_img;


    public String getBad_rtn_img_upl_status() {
        return bad_rtn_img_upl_status;
    }

    public void setBad_rtn_img_upl_status(String bad_rtn_img_upl_status) {
        this.bad_rtn_img_upl_status = bad_rtn_img_upl_status;
    }

    String bad_rtn_img_upl_status;

    public String getCusId() {
        return cusId;
    }

    public String getDiscAmtAlias() {
        return discAmtAlias;
    }

    public void setDiscAmtAlias(String discAmtAlias) {
        this.discAmtAlias = discAmtAlias;
    }

    public String getVatAmt() {
        return vatAmt;
    }

    public void setVatAmt(String vatAmt) {
        this.vatAmt = vatAmt;
    }

    public String getTotalWithoutDisc() {
        return totalWithoutDisc;
    }

    public void setTotalWithoutDisc(String totalWithoutDisc) {
        this.totalWithoutDisc = totalWithoutDisc;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    String req_id,discPrice,discTotal,brandId,discAmt,transactionId,cusId;

    public String getBrandId() {
        return brandId;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getDiscAmt() {
        return discAmt;
    }

    public void setDiscAmt(String discAmt) {
        this.discAmt = discAmt;
    }

    public void setBrandId(String brandId) {
        this.brandId = brandId;
    }

    public String getDiscTotal() {
        return discTotal;
    }

    public void setDiscTotal(String discTotal) {
        this.discTotal = discTotal;
    }

    public String getDiscPrice() {
        return discPrice;
    }

    public void setDiscPrice(String discPrice) {
        this.discPrice = discPrice;
    }

    public String getReq_id() {
        return req_id;
    }

    public void setReq_id(String req_id) {
        this.req_id = req_id;
    }

    public String getRetType() {
        return retType;
    }

    public void setRetType(String retType) {
        this.retType = retType;
    }

    private String retType,totalpcs,itm_code,cus_itm_code,stdCasePiece,stdPiecePrice,sellingCasePrice,sellingPiecePrice,isChargable;

    public String getCus_itm_code() {
        return cus_itm_code;
    }

    public String getIsChargable() {
        return isChargable;
    }

    public void setIsChargable(String isChargable) {
        this.isChargable = isChargable;
    }

    public String getStdCasePiece() {
        return stdCasePiece;
    }

    public void setStdCasePiece(String stdCasePiece) {
        this.stdCasePiece = stdCasePiece;
    }

    public String getStdPiecePrice() {
        return stdPiecePrice;
    }

    public void setStdPiecePrice(String stdPiecePrice) {
        this.stdPiecePrice = stdPiecePrice;
    }

    public String getSellingCasePrice() {
        return sellingCasePrice;
    }

    public void setSellingCasePrice(String sellingCasePrice) {
        this.sellingCasePrice = sellingCasePrice;
    }

    public String getSellingPiecePrice() {
        return sellingPiecePrice;
    }

    public void setSellingPiecePrice(String sellingPiecePrice) {
        this.sellingPiecePrice = sellingPiecePrice;
    }

    public void setCus_itm_code(String cus_itm_code) {
        this.cus_itm_code = cus_itm_code;
    }

    public String getItm_code() {
        return itm_code;
    }

    public void setItm_code(String itm_code) {
        this.itm_code = itm_code;
    }

    private String soldHuomname;
    private String soldLuomname;
    private String soldHuomid;
    private String soldLuomid;
    private String soldHuomqty;
    private String soldLuomqty;

    private String saleHuomname;
    private String saleLuomname;
    private String saleHuomid;
    private String saleLuomid;
    private String saleHuomqty;
    private String saleLuomqty;
    private String sld_H_Price, sld_L_Price, sld_selling_H, sld_selling_L;

    public String getSld_H_Price() {
        return sld_H_Price;
    }

    public void setSld_H_Price(String sld_H_Price) {
        this.sld_H_Price = sld_H_Price;
    }

    public String getSld_L_Price() {
        return sld_L_Price;
    }

    public void setSld_L_Price(String sld_L_Price) {
        this.sld_L_Price = sld_L_Price;
    }

    public String getSld_selling_H() {
        return sld_selling_H;
    }

    public void setSld_selling_H(String sld_selling_H) {
        this.sld_selling_H = sld_selling_H;
    }

    public String getSld_selling_L() {
        return sld_selling_L;
    }

    public void setSld_selling_L(String sld_selling_L) {
        this.sld_selling_L = sld_selling_L;
    }

    public String getSoldHuomname() {
        return soldHuomname;
    }

    public void setSoldHuomname(String soldHuomname) {
        this.soldHuomname = soldHuomname;
    }

    public String getSoldLuomname() {
        return soldLuomname;
    }

    public void setSoldLuomname(String soldLuomname) {
        this.soldLuomname = soldLuomname;
    }

    public String getSoldHuomid() {
        return soldHuomid;
    }

    public void setSoldHuomid(String soldHuomid) {
        this.soldHuomid = soldHuomid;
    }

    public String getSoldLuomid() {
        return soldLuomid;
    }

    public void setSoldLuomid(String soldLuomid) {
        this.soldLuomid = soldLuomid;
    }

    public String getSoldHuomqty() {
        return soldHuomqty;
    }

    public void setSoldHuomqty(String soldHuomqty) {
        this.soldHuomqty = soldHuomqty;
    }

    public String getSoldLuomqty() {
        return soldLuomqty;
    }

    public void setSoldLuomqty(String soldLuomqty) {
        this.soldLuomqty = soldLuomqty;
    }

    public String getSaleHuomname() {
        return saleHuomname;
    }

    public void setSaleHuomname(String saleHuomname) {
        this.saleHuomname = saleHuomname;
    }

    public String getSaleLuomname() {
        return saleLuomname;
    }

    public void setSaleLuomname(String saleLuomname) {
        this.saleLuomname = saleLuomname;
    }

    public String getSaleHuomid() {
        return saleHuomid;
    }

    public void setSaleHuomid(String saleHuomid) {
        this.saleHuomid = saleHuomid;
    }

    public String getSaleLuomid() {
        return saleLuomid;
    }

    public void setSaleLuomid(String saleLuomid) {
        this.saleLuomid = saleLuomid;
    }

    public String getSaleHuomqty() {
        return saleHuomqty;
    }

    public void setSaleHuomqty(String saleHuomqty) {
        this.saleHuomqty = saleHuomqty;
    }

    public String getSaleLuomqty() {
        return saleLuomqty;
    }

    public void setSaleLuomqty(String saleLuomqty) {
        this.saleLuomqty = saleLuomqty;
    }

    private String Huomname;
    private String Luomname;
    private String DelHuomname;
    private String DelLuomname;

    public String getDelHuomname() {
        return DelHuomname;
    }

    public void setDelHuomname(String delHuomname) {
        DelHuomname = delHuomname;
    }

    public String getDelLuomname() {
        return DelLuomname;
    }

    public void setDelLuomname(String delLuomname) {
        DelLuomname = delLuomname;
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

    public void setDelpieceQty(String delpieceQty) {
        DelpieceQty = delpieceQty;
    }

    private String HuomnameFoc;


    private String LuomnameFoc;

    public String gethUomreturnPrice() {
        return hUomreturnPrice;
    }

    public void sethUomreturnPrice(String hUomreturnPrice) {
        this.hUomreturnPrice = hUomreturnPrice;
    }

    public String getlUomreturnPrice() {
        return lUomreturnPrice;
    }

    public void setlUomreturnPrice(String lUomreturnPrice) {
        this.lUomreturnPrice = lUomreturnPrice;
    }

    private String totalpcsFoc,hUomreturnPrice,lUomreturnPrice;

    public String getTrans_type() {
        return trans_type;
    }

    public void setTrans_type(String trans_type) {
        this.trans_type = trans_type;
    }

    private String trans_type;
    private String h_uom_price;
    private String prm_id,payment_type,EnteredQtypcs,orddelstatus;

    public String getOrddelstatus() {
        return orddelstatus;
    }

    public void setOrddelstatus(String orddelstatus) {
        this.orddelstatus = orddelstatus;
    }

    public String getEnteredQtypcs() {
        return EnteredQtypcs;
    }

    public void setEnteredQtypcs(String enteredQtypcs) {
        EnteredQtypcs = enteredQtypcs;
    }

    public String getPayment_type() {
        return payment_type;
    }

    public void setPayment_type(String payment_type) {
        this.payment_type = payment_type;
    }
    private String subtotal_od,ord_ID;

    public String getOrd_ID() {
        return ord_ID;
    }

    public void setOrd_ID(String ord_ID) {
        this.ord_ID = ord_ID;
    }

    private String Vatamount_od,discount_od;

    public String getSubtotal_od() {
        return subtotal_od;
    }

    public void setSubtotal_od(String subtotal_od) {
        this.subtotal_od = subtotal_od;
    }

    public String getVatamount_od() {
        return Vatamount_od;
    }

    public void setVatamount_od(String vatamount_od) {
        Vatamount_od = vatamount_od;
    }

    public String getDiscount_od() {
        return discount_od;
    }

    public void setDiscount_od(String discount_od) {
        this.discount_od = discount_od;
    }

    public String getPrm_id() {
        return prm_id;
    }

    public void setPrm_id(String prm_id) {
        this.prm_id = prm_id;
    }

    private String h_uom_id,l_uom_id;
    private String sal_id,spa_prm_id;

    public String getSal_id() {
        return sal_id;
    }

    public void setSal_id(String sal_id) {
        this.sal_id = sal_id;
    }

    public String getSpa_prm_id() {
        return spa_prm_id;
    }

    public void setSpa_prm_id(String spa_prm_id) {
        this.spa_prm_id = spa_prm_id;
    }

    public String getTotalpcsFoc() {
        return totalpcsFoc;
    }

    public void setTotalpcsFoc(String totalpcsFoc) {
        this.totalpcsFoc = totalpcsFoc;
    }

    private String l_uom_price;

    private String h_uom_upc;
    private String l_uom_upc;
    private String h_uom_name;
    private String l_uom_name;
    private String h_uom_qty;
    private String l_uom_qty;
    private String h_uom_ord_qty;

    public String getH_uom_ord_qty() {
        return h_uom_ord_qty;
    }

    public void setH_uom_ord_qty(String h_uom_ord_qty) {
        this.h_uom_ord_qty = h_uom_ord_qty;
    }

    public String getL_uom_ord_qty() {
        return l_uom_ord_qty;
    }

    public void setL_uom_ord_qty(String l_uom_ord_qty) {
        this.l_uom_ord_qty = l_uom_ord_qty;
    }

    private String l_uom_ord_qty;
    private String ItmId;
    private String prd_image;

    public String getPrd_image() {
        return prd_image;
    }

    public void setPrd_image(String prd_image) {
        this.prd_image = prd_image;
    }

    public String getItmId() {
        return ItmId;
    }

    public void setItmId(String itmId) {
        ItmId = itmId;
    }

    public String getHuomnameFoc() {
        return HuomnameFoc;
    }

    public void setHuomnameFoc(String huomnameFoc) {
        HuomnameFoc = huomnameFoc;
    }

    public String getLuomnameFoc() {
        return LuomnameFoc;
    }

    public void setLuomnameFoc(String luomnameFoc) {
        LuomnameFoc = luomnameFoc;
    }

    public String getH_uom_name() {
        return h_uom_name;
    }

    public void setH_uom_name(String h_uom_name) {
        this.h_uom_name = h_uom_name;
    }

    public String getL_uom_name() {
        return l_uom_name;
    }

    public void setL_uom_name(String l_uom_name) {
        this.l_uom_name = l_uom_name;
    }



    public String getH_uom_price() {
        return h_uom_price;
    }

    public void setH_uom_price(String h_uom_price) {
        this.h_uom_price = h_uom_price;
    }

    public String getL_uom_price() {
        return l_uom_price;
    }

    public void setL_uom_price(String l_uom_price) {
        this.l_uom_price = l_uom_price;
    }

    public String getH_uom_id() {
        return h_uom_id;
    }

    public void setH_uom_id(String h_uom_id) {
        this.h_uom_id = h_uom_id;
    }

    public String getL_uom_id() {
        return l_uom_id;
    }

    public void setL_uom_id(String l_uom_id) {
        this.l_uom_id = l_uom_id;
    }

    public String getH_uom_upc() {
        return h_uom_upc;
    }

    public void setH_uom_upc(String h_uom_upc) {
        this.h_uom_upc = h_uom_upc;
    }

    public String getL_uom_upc() {
        return l_uom_upc;
    }

    public void setL_uom_upc(String l_uom_upc) {
        this.l_uom_upc = l_uom_upc;
    }

    public String getH_uom_qty() {
        return h_uom_qty;
    }

    public void setH_uom_qty(String h_uom_qty) {
        this.h_uom_qty = h_uom_qty;
    }

    public String getL_uom_qty() {
        return l_uom_qty;
    }

    public void setL_uom_qty(String l_uom_qty) {
        this.l_uom_qty = l_uom_qty;
    }

    public String getTotalpcs() {
        return totalpcs;
    }

    public void setTotalpcs(String totalpcs) {
        this.totalpcs = totalpcs;
    }

    public String getHuomname() {
        return Huomname;
    }

    public void setHuomname(String huomname) {
        Huomname = huomname;
    }

    public String getLuomname() {
        return Luomname;
    }

    public void setLuomname(String luomname) {
        Luomname = luomname;
    }

    private String cld_clr_id;
    private String prm_trn_id;


    public String getPrm_trn_id() {
        return prm_trn_id;
    }

    public void setPrm_trn_id(String prm_trn_id) {
        this.prm_trn_id = prm_trn_id;
    }

    private String cld_itm_id;

    private String casePrice;
    private String piecePrice;
    private String caseVanStock;
    private String pieceVanStock;
    private String salId;
    private String ordId;
    private String mode;
    private String salNumber;
    private String rsn_id;
    private String ecaseqty;
    private String epieceqty;
    private String rcaseqty;
    private String rpieceqty;
    private String eqty;
    private String rqty;
    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    private String selectedHigherUom;
    private String selectedLowerUom;
    private String HigherUpc;
    private String LowerUpc;
    private String higherSpclPriceId,lowerSpclPriceId;

    public String getHigherSpclPriceId() {
        return higherSpclPriceId;
    }

    public void setHigherSpclPriceId(String higherSpclPriceId) {
        this.higherSpclPriceId = higherSpclPriceId;
    }

    public String getLowerSpclPriceId() {
        return lowerSpclPriceId;
    }

    public void setLowerSpclPriceId(String lowerSpclPriceId) {
        this.lowerSpclPriceId = lowerSpclPriceId;
    }

    public ArrayList<SpinnerDataModelUOM> getUomList() {
        return uomList;
    }

    public void setUomList(ArrayList<SpinnerDataModelUOM> uomList) {
        this.uomList = uomList;
    }

    public String getSelectedHigherUom() {
        return selectedHigherUom;
    }

    public void setSelectedHigherUom(String selectedHigherUom) {
        this.selectedHigherUom = selectedHigherUom;
    }

    public String getSelectedLowerUom() {
        return selectedLowerUom;
    }

    public void setSelectedLowerUom(String selectedLowerUom) {
        this.selectedLowerUom = selectedLowerUom;
    }

    public String getHigherUpc() {
        return HigherUpc;
    }

    public void setHigherUpc(String higherUpc) {
        HigherUpc = higherUpc;
    }

    public String getLowerUpc() {
        return LowerUpc;
    }

    public void setLowerUpc(String lowerUpc) {
        LowerUpc = lowerUpc;
    }

    public String getDecimalCount() {
        return decimalCount;
    }

    public void setDecimalCount(String decimalCount) {
        this.decimalCount = decimalCount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    private String focqty;
    private String discount,decimalCount,currency;


    public String getDiscount() {
        return discount;
    }

    public void setDiscount(String discount) {
        this.discount = discount;
    }

    public String getFocqty() {
        return focqty;
    }

    public void setFocqty(String focqty) {
        this.focqty = focqty;
    }

    private String upc;
    private String lineTotal;
    private String Odd_TotalQty;
    private String cat_name,sub_cat_name,catID,subCatID;
    private String vatPercentage;

    public String getVatPercentage() {
        return vatPercentage;
    }

    public void setVatPercentage(String vatPercentage) {
        this.vatPercentage = vatPercentage;
    }

    public String getCatID() {
        return catID;
    }

    public void setCatID(String catID) {
        this.catID = catID;
    }

    public String getSubCatID() {
        return subCatID;
    }

    public void setSubCatID(String subCatID) {
        this.subCatID = subCatID;
    }

    private String caseQty;
    private String pieceQty;
    private String DelcaseQty;
    private String DelpieceQty;
    private String reqQty;
    private String datetime;
    private String itm_name;
    private int index;
    private int sortOrder;
    private String vatPercent;
    private String isVatEnabled,transactionType,ret_Invoice_No;
    private String elgretcaseQty;
    private String elgretpieceQty;
    private String stockqty;
    private String Itm_name_arabic;
    private String ecaseInvqty,elgInvHuom,elgInvLUom;
    private String epieceInvqty;

    public String getEcaseInvqty() {
        return ecaseInvqty;
    }

    public void setEcaseInvqty(String ecaseInvqty) {
        this.ecaseInvqty = ecaseInvqty;
    }

    public String getElgInvHuom() {
        return elgInvHuom;
    }

    public void setElgInvHuom(String elgInvHuom) {
        this.elgInvHuom = elgInvHuom;
    }

    public String getElgInvLUom() {
        return elgInvLUom;
    }

    public void setElgInvLUom(String elgInvLUom) {
        this.elgInvLUom = elgInvLUom;
    }

    public String getEpieceInvqty() {
        return epieceInvqty;
    }

    public void setEpieceInvqty(String epieceInvqty) {
        this.epieceInvqty = epieceInvqty;
    }

    public String getItm_name_arabic() {
        return Itm_name_arabic;
    }

    public void setItm_name_arabic(String itm_name_arabic) {
        Itm_name_arabic = itm_name_arabic;
    }

    public String getItmNameArabic() {
        return itmNameArabic;
    }

    public void setItmNameArabic(String itmNameArabic) {
        this.itmNameArabic = itmNameArabic;
    }

    private String itmNameArabic,
            huomprice,luomprice,elgHUom,elgLUom;

    public String getElgHUom() {
        return elgHUom;
    }

    public void setElgHUom(String elgHUom) {
        this.elgHUom = elgHUom;
    }

    public String getElgLUom() {
        return elgLUom;
    }

    public void setElgLUom(String elgLUom) {
        this.elgLUom = elgLUom;
    }

    public String getHuomprice() {
        return huomprice;
    }

    public void setHuomprice(String huomprice) {
        this.huomprice = huomprice;
    }

    public String getLuomprice() {
        return luomprice;
    }

    public void setLuomprice(String luomprice) {
        this.luomprice = luomprice;
    }

    public String getStockqty() {
        return stockqty;
    }

    public void setStockqty(String stockqty) {
        this.stockqty = stockqty;
    }

    public String getElgretcaseQty() {
        return elgretcaseQty;
    }

    public void setElgretcaseQty(String elgretcaseQty) {
        this.elgretcaseQty = elgretcaseQty;
    }

    public String getElgretpieceQty() {
        return elgretpieceQty;
    }

    public void setElgretpieceQty(String elgretpieceQty) {
        this.elgretpieceQty = elgretpieceQty;
    }

    public String getRet_Invoice_No() {
        return ret_Invoice_No;
    }

    public void setRet_Invoice_No(String ret_Invoice_No) {
        this.ret_Invoice_No = ret_Invoice_No;
    }

    public String getEqty() {
        return eqty;
    }

    public void setEqty(String eqty) {
        this.eqty = eqty;
    }

    public String getRqty() {
        return rqty;
    }

    public void setRqty(String rqty) {
        this.rqty = rqty;
    }

    public String getRsn_id() {
        return rsn_id;
    }

    public void setRsn_id(String rsn_id) {
        this.rsn_id = rsn_id;
    }

    public String getEcaseqty() {
        return ecaseqty;
    }

    public void setEcaseqty(String ecaseqty) {
        this.ecaseqty = ecaseqty;
    }

    public String getEpieceqty() {
        return epieceqty;
    }

    public void setEpieceqty(String epieceqty) {
        this.epieceqty = epieceqty;
    }

    public String getRcaseqty() {
        return rcaseqty;
    }

    public void setRcaseqty(String rcaseqty) {
        this.rcaseqty = rcaseqty;
    }

    public String getRpieceqty() {
        return rpieceqty;
    }

    public void setRpieceqty(String rpieceqty) {
        this.rpieceqty = rpieceqty;
    }


    public String getSalNumber() {
        return salNumber;
    }

    public void setSalNumber(String salNumber) {
        this.salNumber = salNumber;
    }


    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getOrdId() {
        return ordId;
    }

    public void setOrdId(String ordId) {
        this.ordId = ordId;
    }

    public String getSalId() {
        return salId;
    }

    public void setSalId(String salId) {
        this.salId = salId;
    }


    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public String getItemnamearabic() {
        return itemnamearabic;
    }

    public void setItemnamearabic(String itemnamearabic) {
        this.itemnamearabic = itemnamearabic;
    }

    public String getItenamelong() {
        return itenamelong;
    }

    public void setItenamelong(String itenamelong) {
        this.itenamelong = itenamelong;
    }

    public String getItemnamearblong() {
        return itemnamearblong;
    }

    public void setItemnamearblong(String itemnamearblong) {
        this.itemnamearblong = itemnamearblong;
    }

    private String itemnamearabic;
    private String itenamelong;
    private String itemnamearblong;

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getCld_clr_id() {
        return cld_clr_id;
    }

    public void setCld_clr_id(String cld_clr_id) {
        this.cld_clr_id = cld_clr_id;
    }

    public String getCld_itm_id() {
        return cld_itm_id;
    }

    public void setCld_itm_id(String cld_itm_id) {
        this.cld_itm_id = cld_itm_id;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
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

    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
    }

    public String getLineTotal() {
        return lineTotal;
    }

    private String is_mus_sell_item;
    public String getIs_promotion() {
        return is_promotion;
    }

    public void setIs_promotion(String is_promotion) {
        this.is_promotion = is_promotion;
    }

    private String is_promotion,rcs_EnableFrequentlyBoughtItems;

    public String getRcs_EnableFrequentlyBoughtItems() {
        return rcs_EnableFrequentlyBoughtItems;
    }

    public void setRcs_EnableFrequentlyBoughtItems(String rcs_EnableFrequentlyBoughtItems) {
        this.rcs_EnableFrequentlyBoughtItems = rcs_EnableFrequentlyBoughtItems;
    }

    public String getIs_mus_sell_item() {
        return is_mus_sell_item;
    }

    public void setIs_mus_sell_item(String is_mus_sell_item) {
        this.is_mus_sell_item = is_mus_sell_item;
    }
    public void setLineTotal(String lineTotal) {
        this.lineTotal = lineTotal;
    }

    public String getOdd_TotalQty() {
        return Odd_TotalQty;
    }

    public void setOdd_TotalQty(String odd_TotalQty) {
        Odd_TotalQty = odd_TotalQty;
    }

    public String getCat_name() {
        return cat_name;
    }

    public void setCat_name(String cat_name) {
        this.cat_name = cat_name;
    }

    public String getSub_cat_name() {
        return sub_cat_name;
    }

    public void setSub_cat_name(String sub_cat_name) {
        this.sub_cat_name = sub_cat_name;
    }

    public String getQty() {
        return qty;
    }

    public void setQty(String qty) {
        this.qty = qty;
    }

    public String getCaseQty() {
        return caseQty;
    }

    public void setCaseQty(String caseQty) {
        this.caseQty = caseQty;
    }

    public String getPieceQty() {
        return pieceQty;
    }

    public void setPieceQty(String pieceQty) {
        this.pieceQty = pieceQty;
    }

    public String getReqQty() {
        return reqQty;
    }

    public void setReqQty(String reqQty) {
        this.reqQty = reqQty;
    }

    public String getDatetime() {
        return datetime;
    }

    public void setDatetime(String datetime) {
        this.datetime = datetime;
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

    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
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

    public String getCaseVanStock() {
        return caseVanStock;
    }

    public void setCaseVanStock(String caseVanStock) {
        this.caseVanStock = caseVanStock;
    }

    public String getPieceVanStock() {
        return pieceVanStock;
    }

    public void setPieceVanStock(String pieceVanStock) {
        this.pieceVanStock = pieceVanStock;
    }

    String ItmCode;

    public String getItmCode() {
        return ItmCode;
    }

    public void setItmCode(String itmCode) {
        ItmCode = itmCode;
    }
    String transaction_currencyamt;

    public String getTransaction_currencyamt() {
        return transaction_currencyamt;
    }

    public void setTransaction_currencyamt(String transaction_currencyamt) {
        this.transaction_currencyamt = transaction_currencyamt;
    }

    public String getTransaction_currency() {
        return transaction_currency;
    }

    public void setTransaction_currency(String transaction_currency) {
        this.transaction_currency = transaction_currency;
    }

    String transaction_currency;
    String UpdatedHuomPrice;

    public String getUpdatedHuomPrice() {
        return UpdatedHuomPrice;
    }

    public void setUpdatedHuomPrice(String updatedHuomPrice) {
        UpdatedHuomPrice = updatedHuomPrice;
    }

    public String getUpdatedLuomPrice() {
        return UpdatedLuomPrice;
    }

    public void setUpdatedLuomPrice(String updatedLuomPrice) {
        UpdatedLuomPrice = updatedLuomPrice;
    }

    String UpdatedLuomPrice;

    public String getHuomChange() {
        return HuomChange;
    }

    public void setHuomChange(String huomChange) {
        HuomChange = huomChange;
    }

    public String getLuomChange() {
        return LuomChange;
    }

    public void setLuomChange(String luomChange) {
        LuomChange = luomChange;
    }

    String HuomChange,LuomChange;
}
