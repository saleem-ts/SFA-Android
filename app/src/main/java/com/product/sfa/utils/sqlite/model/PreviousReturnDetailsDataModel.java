package com.product.sfa.utils.sqlite.model;

public class PreviousReturnDetailsDataModel {
    private int pKey;
    private String item_id;

    public String getReturnType() {
        return returnType;
    }

    public void setReturnType(String returnType) {
        this.returnType = returnType;
    }

    private String returnType;
    private String head_id;
    private String dln_id;
    private String dln_number;
    private String rsn_id;
    private String price;
    private String eqty;
    private String rqty;
    private String pcRqty;
    private String ord_id;
    private String created_date_time;
    private String item_name;
    private String reason_code;
    private String amount;
    private String type;
    private String csAdjQty;
    private String pcAdjQty;
    private String csFinQty;
    private String pcFinQty;
    private String upc;
    private String lineTotal;
    private String isVatEnabled;
    private String vatPercent;
    private String mode;

    public String getOdd_TotalQty() {
        return Odd_TotalQty;
    }

    public void setOdd_TotalQty(String odd_TotalQty) {
        Odd_TotalQty = odd_TotalQty;
    }

    private String dln_delivery_no,Odd_TotalQty;
    String Vatamt,Prm_trn_id;
    String Uom,sal_id;

    public String getSal_id() {
        return sal_id;
    }

    public void setSal_id(String sal_id) {
        this.sal_id = sal_id;
    }

    public String getUom() {
        return Uom;
    }

    public void setUom(String uom) {
        Uom = uom;
    }

    public String getVatamt() {
        return Vatamt;
    }

    public void setVatamt(String vatamt) {
        Vatamt = vatamt;
    }

    public String getPrm_trn_id() {
        return Prm_trn_id;
    }

    public void setPrm_trn_id(String prm_trn_id) {
        Prm_trn_id = prm_trn_id;
    }

    private String invoiceId;
    private String reqHQTy,reqHuomid,cusId,requestNumber;
    private String dld_l_uom_name,dld_h_uom_name,spec,returnNumber,weighing_item,adj_h_qty,adj_h_uom_id,adj_h_upc,ret_id;
    private String discount,odd_totalQty,excessQty;
    private String transtype,dld_h_qty,dld_l_qty,dld_h_uom,dld_l_uom,dld_h_price,dld_l_price,dld_h_uom_id,dld_l_uom_id,h_uom_upc,l_uom_upc,prm_id;

    public String getExcessQty() {
        return excessQty;
    }

    public void setExcessQty(String excessQty) {
        this.excessQty = excessQty;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getReqHQTy() {
        return reqHQTy;
    }

    public void setReqHQTy(String reqHQTy) {
        this.reqHQTy = reqHQTy;
    }

    public String getReqHuomid() {
        return reqHuomid;
    }

    public void setReqHuomid(String reqHuomid) {
        this.reqHuomid = reqHuomid;
    }

    public String getCusId() {
        return cusId;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    public String getRequestNumber() {
        return requestNumber;
    }

    public void setRequestNumber(String requestNumber) {
        this.requestNumber = requestNumber;
    }

    public String getDld_l_uom_name() {
        return dld_l_uom_name;
    }

    public void setDld_l_uom_name(String dld_l_uom_name) {
        this.dld_l_uom_name = dld_l_uom_name;
    }

    public String getDld_h_uom_name() {
        return dld_h_uom_name;
    }

    public void setDld_h_uom_name(String dld_h_uom_name) {
        this.dld_h_uom_name = dld_h_uom_name;
    }

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getReturnNumber() {
        return returnNumber;
    }

    public void setReturnNumber(String returnNumber) {
        this.returnNumber = returnNumber;
    }

    public String getWeighing_item() {
        return weighing_item;
    }

    public void setWeighing_item(String weighing_item) {
        this.weighing_item = weighing_item;
    }

    public String getAdj_h_qty() {
        return adj_h_qty;
    }

    public void setAdj_h_qty(String adj_h_qty) {
        this.adj_h_qty = adj_h_qty;
    }

    public String getAdj_h_uom_id() {
        return adj_h_uom_id;
    }

    public void setAdj_h_uom_id(String adj_h_uom_id) {
        this.adj_h_uom_id = adj_h_uom_id;
    }

    public String getAdj_h_upc() {
        return adj_h_upc;
    }

    public void setAdj_h_upc(String adj_h_upc) {
        this.adj_h_upc = adj_h_upc;
    }

    public String getRet_id() {
        return ret_id;
    }

    public void setRet_id(String ret_id) {
        this.ret_id = ret_id;
    }

    public String getDiscount() {
        return discount;
    }

    public void setDiscount(String discount) {
        this.discount = discount;
    }

    public String getOdd_totalQty() {
        return odd_totalQty;
    }

    public void setOdd_totalQty(String odd_totalQty) {
        this.odd_totalQty = odd_totalQty;
    }

    public String getTranstype() {
        return transtype;
    }

    public void setTranstype(String transtype) {
        this.transtype = transtype;
    }

    public String getDld_h_qty() {
        return dld_h_qty;
    }

    public void setDld_h_qty(String dld_h_qty) {
        this.dld_h_qty = dld_h_qty;
    }

    public String getDld_l_qty() {
        return dld_l_qty;
    }

    public void setDld_l_qty(String dld_l_qty) {
        this.dld_l_qty = dld_l_qty;
    }

    public String getDld_h_uom() {
        return dld_h_uom;
    }

    public void setDld_h_uom(String dld_h_uom) {
        this.dld_h_uom = dld_h_uom;
    }

    public String getDld_l_uom() {
        return dld_l_uom;
    }

    public void setDld_l_uom(String dld_l_uom) {
        this.dld_l_uom = dld_l_uom;
    }

    public String getDld_h_price() {
        return dld_h_price;
    }

    public void setDld_h_price(String dld_h_price) {
        this.dld_h_price = dld_h_price;
    }

    public String getDld_l_price() {
        return dld_l_price;
    }

    public void setDld_l_price(String dld_l_price) {
        this.dld_l_price = dld_l_price;
    }

    public String getDld_h_uom_id() {
        return dld_h_uom_id;
    }

    public void setDld_h_uom_id(String dld_h_uom_id) {
        this.dld_h_uom_id = dld_h_uom_id;
    }

    public String getDld_l_uom_id() {
        return dld_l_uom_id;
    }

    public void setDld_l_uom_id(String dld_l_uom_id) {
        this.dld_l_uom_id = dld_l_uom_id;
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

    public String getPrm_id() {
        return prm_id;
    }

    public void setPrm_id(String prm_id) {
        this.prm_id = prm_id;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getDln_delivery_no() {
        return dln_delivery_no;
    }

    public void setDln_delivery_no(String dln_delivery_no) {
        this.dln_delivery_no = dln_delivery_no;
    }

    public String getIsVatEnabled() {
        return isVatEnabled;
    }

    public void setIsVatEnabled(String isVatEnabled) {
        this.isVatEnabled = isVatEnabled;
    }

    public String getVatPercent() {
        return vatPercent;
    }

    public void setVatPercent(String vatPercent) {
        this.vatPercent = vatPercent;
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

    public String getCsFinQty() {
        return csFinQty;
    }

    public void setCsFinQty(String csFinQty) {
        this.csFinQty = csFinQty;
    }

    public String getPcFinQty() {
        return pcFinQty;
    }

    public void setPcFinQty(String pcFinQty) {
        this.pcFinQty = pcFinQty;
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

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    private String caseprice;
    private String pieceprice;
    private String ecaseqty;
    private String epieceqty;
    private String rcaseqty;
    private String rpieceqty;
    private String vat;

    public String getVat() {
        return vat;
    }

    public void setVat(String vat) {
        this.vat = vat;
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

    public String getPcRqty() {
        return pcRqty;
    }

    public void setPcRqty(String pcRqty) {
        this.pcRqty = pcRqty;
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


    public String getReason_code() {
        return reason_code;
    }

    public void setReason_code(String reason_code) {
        this.reason_code = reason_code;
    }

    public String getItem_name() {
        return item_name;
    }

    public void setItem_name(String item_name) {
        this.item_name = item_name;
    }

    public String getHead_id() {
        return head_id;
    }

    public void setHead_id(String head_id) {
        this.head_id = head_id;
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



    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getDln_id() {
        return dln_id;
    }

    public void setDln_id(String dln_id) {
        this.dln_id = dln_id;
    }

    public String getRsn_id() {
        return rsn_id;
    }

    public void setRsn_id(String rsn_id) {
        this.rsn_id = rsn_id;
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

    public String getOrd_id() {
        return ord_id;
    }

    public void setOrd_id(String ord_id) {
        this.ord_id = ord_id;
    }

    public String getCreated_date_time() {
        return created_date_time;
    }

    public void setCreated_date_time(String created_date_time) {
        this.created_date_time = created_date_time;
    }

    public String getDln_number() {
        return dln_number;
    }

    public void setDln_number(String dln_number) {
        this.dln_number = dln_number;
    }
}
