package com.product.sfa.utils.sqlite.model;

public class CouponCollectionDetailModel {
    String cph_ID;
    String cpd_ID;
    String cpd_Cph_ID;
    String cpd_Cpm_ID;
    String cpm_Code;
    String cpm_Name;
    String cpd_HigherQty;
    String cpd_AdjHigherQty;
    String cpd_FinalHigherQty;

    public String getCph_ID() {
        return cph_ID;
    }

    public void setCph_ID(String cph_ID) {
        this.cph_ID = cph_ID;
    }

    public String getCpd_ID() {
        return cpd_ID;
    }

    public void setCpd_ID(String cpd_ID) {
        this.cpd_ID = cpd_ID;
    }

    public String getCpd_Cph_ID() {
        return cpd_Cph_ID;
    }

    public void setCpd_Cph_ID(String cpd_Cph_ID) {
        this.cpd_Cph_ID = cpd_Cph_ID;
    }

    public String getCpd_Cpm_ID() {
        return cpd_Cpm_ID;
    }

    public void setCpd_Cpm_ID(String cpd_Cpm_ID) {
        this.cpd_Cpm_ID = cpd_Cpm_ID;
    }

    public String getCpm_Code() {
        return cpm_Code;
    }

    public void setCpm_Code(String cpm_Code) {
        this.cpm_Code = cpm_Code;
    }

    public String getCpm_Name() {
        return cpm_Name;
    }

    public void setCpm_Name(String cpm_Name) {
        this.cpm_Name = cpm_Name;
    }

    public String getCpd_HigherQty() {
        return cpd_HigherQty;
    }

    public void setCpd_HigherQty(String cpd_HigherQty) {
        this.cpd_HigherQty = cpd_HigherQty;
    }

    public String getCpd_AdjHigherQty() {
        return cpd_AdjHigherQty;
    }

    public void setCpd_AdjHigherQty(String cpd_AdjHigherQty) {
        this.cpd_AdjHigherQty = cpd_AdjHigherQty;
    }

    public String getCpd_FinalHigherQty() {
        return cpd_FinalHigherQty;
    }

    public void setCpd_FinalHigherQty(String cpd_FinalHigherQty) {
        this.cpd_FinalHigherQty = cpd_FinalHigherQty;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    String status;

}
