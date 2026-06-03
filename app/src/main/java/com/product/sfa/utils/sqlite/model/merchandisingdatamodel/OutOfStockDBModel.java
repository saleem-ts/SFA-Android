package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

import java.io.Serializable;

public class OutOfStockDBModel implements Serializable {
    public int ID;
    public int index;
    public String cus_ID;
    public String usr_ID;
    public String dph_ID;
    public String prd_ID;
    public String prd_code;
    public String head_ID;
    public String isSelected;
    public String prd_Name;
    public String msgStatus;

    public String cat_ID;
    public String sct_ID;
    public String brd_ID;
    public String cpr_uom_ID;
    public String cpr_Price;

    public String cat_Name;
    public String sct_Name;
    public String sct_code;
    public String brd_Name;



    public OutOfStockDBModel(){

    }

    public String getHead_ID() {
        return head_ID;
    }

    public void setHead_ID(String head_ID) {
        this.head_ID = head_ID;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getCus_ID() {
        return cus_ID;
    }

    public void setCus_ID(String cus_ID) {
        this.cus_ID = cus_ID;
    }

    public String getUsr_ID() {
        return usr_ID;
    }

    public void setUsr_ID(String usr_ID) {
        this.usr_ID = usr_ID;
    }

    public String getDph_ID() {
        return dph_ID;
    }

    public void setDph_ID(String dph_ID) {
        this.dph_ID = dph_ID;
    }

    public String getPrd_ID() {
        return prd_ID;
    }

    public void setPrd_ID(String prd_ID) {
        this.prd_ID = prd_ID;
    }

    public String getPrd_Name() {
        return prd_Name;
    }

    public void setPrd_Name(String prd_Name) {
        this.prd_Name = prd_Name;
    }

    public String getIsSelected() {
        return isSelected;
    }

    public void setIsSelected(String isSelected) {
        this.isSelected = isSelected;
    }

    public String getMsgStatus() {
        return msgStatus;
    }

    public void setMsgStatus(String msgStatus) {
        this.msgStatus = msgStatus;
    }

    public String getCat_ID() {
        return cat_ID;
    }

    public void setCat_ID(String cat_ID) {
        this.cat_ID = cat_ID;
    }

    public String getSct_ID() {
        return sct_ID;
    }

    public void setSct_ID(String sct_ID) {
        this.sct_ID = sct_ID;
    }

    public String getBrd_ID() {
        return brd_ID;
    }

    public void setBrd_ID(String brd_ID) {
        this.brd_ID = brd_ID;
    }

    public String getCpr_uom_ID() {
        return cpr_uom_ID;
    }

    public void setCpr_uom_ID(String cpr_uom_ID) {
        this.cpr_uom_ID = cpr_uom_ID;
    }

    public String getCpr_Price() {
        return cpr_Price;
    }

    public void setCpr_Price(String cpr_Price) {
        this.cpr_Price = cpr_Price;
    }

    public String getCat_Name() {
        return cat_Name;
    }

    public void setCat_Name(String cat_Name) {
        this.cat_Name = cat_Name;
    }

    public String getSct_Name() {
        return sct_Name;
    }

    public void setSct_Name(String sct_Name) {
        this.sct_Name = sct_Name;
    }

    public String getSct_code() {
        return sct_code;
    }

    public void setSct_code(String sct_code) {
        this.sct_code = sct_code;
    }

    public String getBrd_Name() {
        return brd_Name;
    }

    public void setBrd_Name(String brd_Name) {
        this.brd_Name = brd_Name;
    }

    public String getPrd_code() {
        return prd_code;
    }

    public void setPrd_code(String prd_code) {
        this.prd_code = prd_code;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    @Override
    public String toString() {
        return "OutOfStockDBModel{" +
                "ID=" + ID +
                ", cus_ID='" + cus_ID + '\'' +
                ", usr_ID='" + usr_ID + '\'' +
                ", dph_ID='" + dph_ID + '\'' +
                ", head_ID='" + head_ID + '\'' +
                ", prd_ID='" + prd_ID + '\'' +
                ", prd_Name='" + prd_Name + '\'' +
                ", msgStatus='" + msgStatus + '\'' +
                '}';
    }
}
