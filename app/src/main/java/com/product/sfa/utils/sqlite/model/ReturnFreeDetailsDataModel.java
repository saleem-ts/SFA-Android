package com.product.sfa.utils.sqlite.model;

public class ReturnFreeDetailsDataModel {
    private String Prm_ID;
    private String Itm_ID;
    private String Sal_ID;
    private String h_uom_qty;
    private String l_uom_qty;
    private String h_uom_id;
    private String l_uom_id;
    private String totQty;
    private String cld_clr_id;

    public String getPrm_ID() {
        return Prm_ID;
    }

    public void setPrm_ID(String prm_ID) {
        Prm_ID = prm_ID;
    }

    public String getItm_ID() {
        return Itm_ID;
    }

    public void setItm_ID(String itm_ID) {
        Itm_ID = itm_ID;
    }

    public String getSal_ID() {
        return Sal_ID;
    }

    public void setSal_ID(String sal_ID) {
        Sal_ID = sal_ID;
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

    public String getTotQty() {
        return totQty;
    }

    public void setTotQty(String totQty) {
        this.totQty = totQty;
    }

    public String getCld_clr_id() {
        return cld_clr_id;
    }

    public void setCld_clr_id(String cld_clr_id) {
        this.cld_clr_id = cld_clr_id;
    }
}
