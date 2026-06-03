package com.product.sfa.utils.sqlite.model;

public class AssignmentQtyDataModel {
    private String Prm_ID;
    private String Assign_ID;
    private String Prm_Type;
    private String disc_value;
    private String disc_amt,huomQty,luomQty,huomid,luomid,huomupc,luomupc;

    private String totqualqty;
    private String totassignqty;
    private String slabfrom;
    private String slabto;
    private String qualitems;

    public String getWeighingItem() {
        return weighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        this.weighingItem = weighingItem;
    }

    private String weighingItem;

    public String getTotqualqty() {
        return totqualqty;
    }

    public void setTotqualqty(String totqualqty) {
        this.totqualqty = totqualqty;
    }

    public String getTotassignqty() {
        return totassignqty;
    }

    public void setTotassignqty(String totassignqty) {
        this.totassignqty = totassignqty;
    }

    public String getSlabfrom() {
        return slabfrom;
    }

    public void setSlabfrom(String slabfrom) {
        this.slabfrom = slabfrom;
    }

    public String getSlabto() {
        return slabto;
    }

    public void setSlabto(String slabto) {
        this.slabto = slabto;
    }

    public String getQualitems() {
        return qualitems;
    }

    public void setQualitems(String qualitems) {
        this.qualitems = qualitems;
    }

    public String getAssignitems() {
        return assignitems;
    }

    public void setAssignitems(String assignitems) {
        this.assignitems = assignitems;
    }

    private String assignitems;

    public String getLuomQty() {
        return luomQty;
    }

    public void setLuomQty(String luomQty) {
        this.luomQty = luomQty;
    }

    public String getHuomQty() {
        return huomQty;
    }

    public void setHuomQty(String huomQty) {
        this.huomQty = huomQty;
    }

    public String getHuomid() {
        return huomid;
    }

    public void setHuomid(String huomid) {
        this.huomid = huomid;
    }

    public String getLuomid() {
        return luomid;
    }

    public void setLuomid(String luomid) {
        this.luomid = luomid;
    }

    public String getHuomupc() {
        return huomupc;
    }

    public void setHuomupc(String huomupc) {
        this.huomupc = huomupc;
    }

    public String getLuomupc() {
        return luomupc;
    }

    public void setLuomupc(String luomupc) {
        this.luomupc = luomupc;
    }

    public String getPrm_Type() {
        return Prm_Type;
    }

    public void setPrm_Type(String prm_Type) {
        Prm_Type = prm_Type;
    }

    public String getDisc_value() {
        return disc_value;
    }

    public void setDisc_value(String disc_value) {
        this.disc_value = disc_value;
    }

    public String getDisc_amt() {
        return disc_amt;
    }

    public void setDisc_amt(String disc_amt) {
        this.disc_amt = disc_amt;
    }

    private String Itm_ID;
    private String csQty;
    private String pcQty;
    private String totQty;
    private String cld_clr_id;
    public String getPrm_ID() {
        return Prm_ID;
    }

    public String getCld_clr_id() {
        return cld_clr_id;
    }

    public void setCld_clr_id(String cld_clr_id) {
        this.cld_clr_id = cld_clr_id;
    }

    public void setPrm_ID(String prm_ID) {
        Prm_ID = prm_ID;
    }

    public String getAssign_ID() {
        return Assign_ID;
    }

    public void setAssign_ID(String assign_ID) {
        Assign_ID = assign_ID;
    }

    public String getItm_ID() {
        return Itm_ID;
    }

    public void setItm_ID(String itm_ID) {
        Itm_ID = itm_ID;
    }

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
}
