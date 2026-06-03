package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

public class CustomerGeneralComplaintDBModel {

    public String ID;
    public String TransactionID;
    public  String gComp_Cus_ID;
    public  String gComp_Cus_Name;
    public  String gComp_Cus_Mob;
    public  String gComp_Usr_ID;
    public  String gComp_Dph_ID;
    public  String gComp_Comp_ID;
    public  String gComp_Comp_Name;
    public  String gComp_Desc;
    public  String gComp_Time;
    public  String gComp_Date;
    public  String created_date;
    public  String statusGenComp;
    public  String cusCode;
    public  String cusName;
    public  String date;
    public  String time;

    public String getCusCode() {
        return cusCode;
    }

    public void setCusCode(String cusCode) {
        this.cusCode = cusCode;
    }

    public String getCusName() {
        return cusName;
    }

    public void setCusName(String cusName) {
        this.cusName = cusName;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public CustomerGeneralComplaintDBModel(){

    }

    public String getID() {
        return ID;
    }

    public String getGenComp_Cus_ID() {
        return gComp_Cus_ID;
    }

    public String getGenComp_Cus_Name() {
        return gComp_Cus_Name;
    }

    public String getGenComp_Cus_Mob() {
        return gComp_Cus_Mob;
    }

    public String getGenComp_Usr_ID() {
        return gComp_Usr_ID;
    }

    public String getGenComp_Dph_ID() {
        return gComp_Dph_ID;
    }

    public String getGetComp_Comp_ID() {
        return gComp_Comp_ID;
    }

    public String getGenComp_Comp_Name() {
        return gComp_Comp_Name;
    }

    public String getGenComp_Desc() {
        return gComp_Desc;
    }

    public String getStatusGenComp() {
        return statusGenComp;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public void setGenComp_Cus_ID(String gComp_Cus_ID) {
        this.gComp_Cus_ID = gComp_Cus_ID;
    }

    public void setGenComp_Cus_Name(String gComp_Cus_Name) {
        this.gComp_Cus_Name = gComp_Cus_Name;
    }

    public void setGenComp_Cus_Mob(String gComp_Cus_Mob) {
        this.gComp_Cus_Mob = gComp_Cus_Mob;
    }

    public void setGenComp_Usr_ID(String gComp_Usr_ID) {
        this.gComp_Usr_ID = gComp_Usr_ID;
    }

    public void setGenComp_Dph_ID(String gComp_Dph_ID) {
        this.gComp_Dph_ID = gComp_Dph_ID;
    }

    public void setGenComp_Comp_ID(String gComp_Comp_ID) {
        this.gComp_Comp_ID = gComp_Comp_ID;
    }

    public void setGenComp_Comp_Name(String gComp_Comp_Name) {
        this.gComp_Comp_Name = gComp_Comp_Name;
    }

    public void setGenComp_Desc(String gComp_Desc) {
        this.gComp_Desc = gComp_Desc;
    }

    public void setStatusGenComp(String statusGenComp) {
        this.statusGenComp = statusGenComp;
    }

    public String getCreated_date() {
        return created_date;
    }

    public void setCreated_date(String created_date) {
        this.created_date = created_date;
    }

    public String getGenComp_Time() {
        return gComp_Time;
    }

    public void setGenComp_Time(String gComp_Time) {
        this.gComp_Time = gComp_Time;
    }

    public String getGenComp_Date() {
        return gComp_Date;
    }

    public void setGenComp_Date(String gComp_Date) {
        this.gComp_Date = gComp_Date;
    }

    public String getTransactionID() {
        return TransactionID;
    }

    public void setTransactionID(String transactionID) {
        TransactionID = transactionID;
    }

    @Override
    public String toString() {
        return "CustomerGeneralComplaintDBModel{" +
                "ID=" + ID +
                ", gComp_Cus_ID='" + gComp_Cus_ID + '\'' +
                ", gComp_Cus_Name='" + gComp_Cus_Name + '\'' +
                ", gComp_Cus_Mob='" + gComp_Cus_Mob + '\'' +
                ", gComp_Usr_ID='" + gComp_Usr_ID + '\'' +
                ", gComp_Dph_ID='" + gComp_Dph_ID + '\'' +
                ", gComp_Comp_ID='" + gComp_Comp_ID + '\'' +
                ", gComp_Comp_Name='" + gComp_Comp_Name + '\'' +
                ", gComp_Desc='" + gComp_Desc + '\'' +
                ", statusGenComp='" + statusGenComp + '\'' +
                '}';
    }
}
