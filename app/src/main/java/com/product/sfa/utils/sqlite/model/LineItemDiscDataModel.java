package com.product.sfa.utils.sqlite.model;

public class LineItemDiscDataModel {
    private String itm_ID;
    private String prm_ID;

    public String getHuom() {
        return Huom;
    }

    public void setHuom(String huom) {
        Huom = huom;
    }

    public String getLuom() {
        return Luom;
    }

    public void setLuom(String luom) {
        Luom = luom;
    }

    private String prm_Type,Huom,Luom;

    public String getPrm_Type() {
        return prm_Type;
    }

    public void setPrm_Type(String prm_Type) {
        this.prm_Type = prm_Type;
    }

    public String getPrm_ID() {
        return prm_ID;
    }

    public void setPrm_ID(String prm_ID) {
        this.prm_ID = prm_ID;
    }

    private Double new_value;
    private Double old_value;
    private Double disc;
    private Double discvalue;

    public Double getDiscvalue() {
        return discvalue;
    }

    public void setDiscvalue(Double discvalue) {
        this.discvalue = discvalue;
    }

    public String getItm_ID() {
        return itm_ID;
    }
    private String csQty;
    private String pcQty;
    private String totQty;

    public String getCsQty() {
        return csQty;
    }

    public void setCsQty(String csQty) {
        this.csQty = csQty;
    }

    public String getPcQty() {
        return pcQty;
    }

    public void setPcQty(String pcQty) {
        this.pcQty = pcQty;
    }

    public String getTotQty() {
        return totQty;
    }

    public void setTotQty(String totQty) {
        this.totQty = totQty;
    }

    public String getAssign_ID() {
        return Assign_ID;
    }

    public void setAssign_ID(String assign_ID) {
        Assign_ID = assign_ID;
    }

    private String Assign_ID;
    public void setItm_ID(String itm_ID) {
        this.itm_ID = itm_ID;
    }

    public Double getNew_value() {
        return new_value;
    }

    public void setNew_value(Double new_value) {
        this.new_value = new_value;
    }

    public Double getOld_value() {
        return old_value;
    }

    public void setOld_value(Double old_value) {
        this.old_value = old_value;
    }

    public Double getDisc() {
        return disc;
    }

    public void setDisc(Double disc) {
        this.disc = disc;
    }
}
