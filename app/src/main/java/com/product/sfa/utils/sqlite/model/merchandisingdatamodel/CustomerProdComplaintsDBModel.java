package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

import android.graphics.Bitmap;

import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingArrayList;

import java.io.Serializable;
import java.util.ArrayList;

public class CustomerProdComplaintsDBModel implements Serializable {

    public int ID;
    public int genCompID;
    public String transactionID;
    public String pComp_Cus_ID;
    public String pComp_Cus_Name;
    public String pComp_Cus_Mob;
    public String pComp_Usr_ID;
    public String pComp_Dph_ID;
    public String pComp_Comp_ID;
    public String pComp_Comp_Name;
    public String pComp_PrdID;
    public String pComp_PrdName;
    public String pComp_PrdDate;
    public String pComp_Batch_Code;
    public String pComp_Desc;
    public String statusPrdComp;
    public String cat_ID;
    public String sct_ID;
    public String brd_ID;
    public String cpr_uom_ID;
    public String cpr_Price;
    public String cat_Name;
    public String sct_Name;
    public String sct_code;
    public String brd_Name;
    public String remark;



    public String cat_NameAr;
    public String sct_NameAr;
    public String brd_NameAr;




    public transient ArrayList<CaptureImageMerchandisingArrayList> imgArrayList;
public  ArrayList<Bitmap> imageBitmap;

    public CustomerProdComplaintsDBModel() {

    }





    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
    }

    public int getGenCompID() {
        return genCompID;
    }

    public void setGenCompID(int genCompID) {
        this.genCompID = genCompID;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getpComp_Cus_ID() {
        return pComp_Cus_ID;
    }

    public void setpComp_Cus_ID(String pComp_Cus_ID) {
        this.pComp_Cus_ID = pComp_Cus_ID;
    }

    public String getpComp_Cus_Name() {
        return pComp_Cus_Name;
    }

    public void setpComp_Cus_Name(String pComp_Cus_Name) {
        this.pComp_Cus_Name = pComp_Cus_Name;
    }

    public String getpComp_Cus_Mob() {
        return pComp_Cus_Mob;
    }

    public void setpComp_Cus_Mob(String pComp_Cus_Mob) {
        this.pComp_Cus_Mob = pComp_Cus_Mob;
    }

    public String getpComp_Usr_ID() {
        return pComp_Usr_ID;
    }

    public void setpComp_Usr_ID(String pComp_Usr_ID) {
        this.pComp_Usr_ID = pComp_Usr_ID;
    }

    public String getpComp_Dph_ID() {
        return pComp_Dph_ID;
    }

    public void setpComp_Dph_ID(String pComp_Dph_ID) {
        this.pComp_Dph_ID = pComp_Dph_ID;
    }

    public String getpComp_Comp_ID() {
        return pComp_Comp_ID;
    }

    public void setpComp_Comp_ID(String pComp_Comp_ID) {
        this.pComp_Comp_ID = pComp_Comp_ID;
    }

    public String getpComp_Comp_Name() {
        return pComp_Comp_Name;
    }

    public void setpComp_Comp_Name(String pComp_Comp_Name) {
        this.pComp_Comp_Name = pComp_Comp_Name;
    }

    public String getpComp_PrdID() {
        return pComp_PrdID;
    }

    public void setpComp_PrdID(String pComp_PrdID) {
        this.pComp_PrdID = pComp_PrdID;
    }

    public String getpComp_PrdDate() {
        return pComp_PrdDate;
    }

    public void setpComp_PrdDate(String pComp_PrdDate) {
        this.pComp_PrdDate = pComp_PrdDate;
    }

    public String getpComp_Batch_Code() {
        return pComp_Batch_Code;
    }

    public void setpComp_Batch_Code(String pComp_Batch_Code) {
        this.pComp_Batch_Code = pComp_Batch_Code;
    }

    public String getpComp_Desc() {
        return pComp_Desc;
    }

    public void setpComp_Desc(String pComp_Desc) {
        this.pComp_Desc = pComp_Desc;
    }

    public String getStatusPrdComp() {
        return statusPrdComp;
    }

    public void setStatusPrdComp(String statusPrdComp) {
        this.statusPrdComp = statusPrdComp;
    }

    public String getpComp_PrdName() {
        return pComp_PrdName;
    }

    public void setpComp_PrdName(String pComp_PrdName) {
        this.pComp_PrdName = pComp_PrdName;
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

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }


    public String getCat_NameAr() {
        return cat_NameAr;
    }

    public void setCat_NameAr(String cat_NameAr) {
        this.cat_NameAr = cat_NameAr;
    }

    public String getSct_NameAr() {
        return sct_NameAr;
    }

    public void setSct_NameAr(String sct_NameAr) {
        this.sct_NameAr = sct_NameAr;
    }

    public String getBrd_NameAr() {
        return brd_NameAr;
    }

    public void setBrd_NameAr(String brd_NameAr) {
        this.brd_NameAr = brd_NameAr;
    }

    public ArrayList<CaptureImageMerchandisingArrayList> getImgArrayList() {
        return imgArrayList;
    }

    public void setImgArrayList(ArrayList<CaptureImageMerchandisingArrayList> imgArrayList) {
        this.imgArrayList = imgArrayList;
    }

    public ArrayList<Bitmap> getImageBitmap() {
        return imageBitmap;
    }

    public void setImageBitmap(ArrayList<Bitmap> imageBitmap) {
        this.imageBitmap = imageBitmap;
    }

    @Override
    public String toString() {
        return "CustomerProdComplaintsDBModel{" +
                "ID=" + ID +
                ", genCompID=" + genCompID +
                ", pComp_Cus_ID='" + pComp_Cus_ID + '\'' +
                ", pComp_Cus_Name='" + pComp_Cus_Name + '\'' +
                ", pComp_Cus_Mob='" + pComp_Cus_Mob + '\'' +
                ", pComp_Usr_ID='" + pComp_Usr_ID + '\'' +
                ", pComp_Dph_ID='" + pComp_Dph_ID + '\'' +
                ", pComp_Comp_ID='" + pComp_Comp_ID + '\'' +
                ", pComp_Comp_Name='" + pComp_Comp_Name + '\'' +
                ", pComp_PrdID='" + pComp_PrdID + '\'' +
                ", pComp_PrdName='" + pComp_PrdName + '\'' +
                ", pComp_PrdDate='" + pComp_PrdDate + '\'' +
                ", pComp_Batch_Code='" + pComp_Batch_Code + '\'' +
                ", pComp_Desc='" + pComp_Desc + '\'' +
                ", statusPrdComp='" + statusPrdComp + '\'' +
                '}';
    }


}
