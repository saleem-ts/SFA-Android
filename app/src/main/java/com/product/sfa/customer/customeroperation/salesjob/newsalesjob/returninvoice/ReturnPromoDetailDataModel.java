package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

public class ReturnPromoDetailDataModel {

    private int pKey;
    private String prm_id;
    private String spa_prm_id,spa_prd_id,sal_id;
    private String spec,totalQty,Weighing_item;

    public String getWeighing_item() {
        return Weighing_item;
    }

    public void setWeighing_item(String weighing_item) {
        Weighing_item = weighing_item;
    }

    public String getTotalQty() {
        return totalQty;
    }

    public void setTotalQty(String totalQty) {
        this.totalQty = totalQty;
    }

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getSpa_prm_id() {
        return spa_prm_id;
    }

    public void setSpa_prm_id(String spa_prm_id) {
        this.spa_prm_id = spa_prm_id;
    }

    public String getSpa_prd_id() {
        return spa_prd_id;
    }

    public void setSpa_prd_id(String spa_prd_id) {
        this.spa_prd_id = spa_prd_id;
    }

    public String getSal_id() {
        return sal_id;
    }

    public void setSal_id(String sal_id) {
        this.sal_id = sal_id;
    }

    private String prn_trn_id;
    private String h_uom_id,l_uom_id;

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

    public String getPrn_trn_id() {
        return prn_trn_id;
    }

    public void setPrn_trn_id(String prn_trn_id) {
        this.prn_trn_id = prn_trn_id;
    }

    private String type;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    private String cld_itm_id;
    private String cld_itm_name;
    private String inv_no;
    private String caseVanStock;
    private String pieceVanStock;
    private String salId;
    private String ordId;
    private String mode;
    private String salNumber;
    private String rsn_id;
    private String rsn;
    private String ecaseqty;
    private String epieceqty;
    private String rcaseqty;
    private String rpieceqty;
    private String eqty;
    private String rqty;
    private String focqty;
    private String upc;

    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
    }

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getPrm_id() {
        return prm_id;
    }

    public void setPrm_id(String prm_id) {
        this.prm_id = prm_id;
    }

    public String getCld_itm_id() {
        return cld_itm_id;
    }

    public void setCld_itm_id(String cld_itm_id) {
        this.cld_itm_id = cld_itm_id;
    }

    public String getCld_itm_name() {
        return cld_itm_name;
    }

    public void setCld_itm_name(String cld_itm_name) {
        this.cld_itm_name = cld_itm_name;
    }

    public String getInv_no() {
        return inv_no;
    }

    public void setInv_no(String inv_no) {
        this.inv_no = inv_no;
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

    public String getSalId() {
        return salId;
    }

    public void setSalId(String salId) {
        this.salId = salId;
    }

    public String getOrdId() {
        return ordId;
    }

    public void setOrdId(String ordId) {
        this.ordId = ordId;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getSalNumber() {
        return salNumber;
    }

    public void setSalNumber(String salNumber) {
        this.salNumber = salNumber;
    }

    public String getRsn_id() {
        return rsn_id;
    }

    public void setRsn_id(String rsn_id) {
        this.rsn_id = rsn_id;
    }

    public String getRsn() {
        return rsn;
    }

    public void setRsn(String rsn) {
        this.rsn = rsn;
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

    public String getFocqty() {
        return focqty;
    }

    public void setFocqty(String focqty) {
        this.focqty = focqty;
    }
}
