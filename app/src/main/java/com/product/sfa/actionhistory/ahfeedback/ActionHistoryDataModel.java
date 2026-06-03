package com.product.sfa.actionhistory.ahfeedback;

public class ActionHistoryDataModel {

    public String getItemCode() {
        return ItemCode;
    }

    public void setItemCode(String itemCode) {
        ItemCode = itemCode;
    }

    String ItemCode;
    String  cfb_ID;
    String cfb_Number;
    String cus_ID;
    String cas_ID;
    String mei_ID;

    public String getMei_ID() {
        return mei_ID;
    }

    public void setMei_ID(String mei_ID) {
        this.mei_ID = mei_ID;
    }

    public String getCas_ID() {
        return cas_ID;
    }

    public void setCas_ID(String cas_ID) {
        this.cas_ID = cas_ID;
    }


    public String getCfb_FeedBack_Type() {
        return cfb_FeedBack_Type;
    }

    public void setCfb_FeedBack_Type(String cfb_FeedBack_Type) {
        this.cfb_FeedBack_Type = cfb_FeedBack_Type;
    }

    String cfb_FeedBack_Type;

    public String getCfb_ID() {
        return cfb_ID;
    }

    public void setCfb_ID(String cfb_ID) {
        this.cfb_ID = cfb_ID;
    }

    public String getCfb_Number() {
        return cfb_Number;
    }

    public void setCfb_Number(String cfb_Number) {
        this.cfb_Number = cfb_Number;
    }



    public String getCus_Code() {
        return cus_Code;
    }

    public void setCus_Code(String cus_Code) {
        this.cus_Code = cus_Code;
    }

    public String getCus_Name() {
        return cus_Name;
    }

    public void setCus_Name(String cus_Name) {
        this.cus_Name = cus_Name;
    }



    String cus_Code;
    String cus_Name;
    String Date;


    public String getFeedBackCount() {
        return FeedBackCount;
    }

    public void setFeedBackCount(String feedBackCount) {
        FeedBackCount = feedBackCount;
    }

    String FeedBackCount;
    String cusName;

    public String getCus_ID() {
        return cus_ID;
    }

    public void setCus_ID(String cus_ID) {
        this.cus_ID = cus_ID;
    }

    public String getCusName() {
        return cusName;
    }

    public void setCusName(String cusName) {
        this.cusName = cusName;
    }

    public String getCusCode() {
        return cusCode;
    }

    public void setCusCode(String cusCode) {
        this.cusCode = cusCode;
    }

    public String getDate() {
        return Date;
    }

    public void setDate(String date) {
        Date = date;
    }

    String cusCode;

}
