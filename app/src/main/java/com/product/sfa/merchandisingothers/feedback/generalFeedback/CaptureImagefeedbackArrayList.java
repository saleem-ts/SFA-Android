package com.product.sfa.merchandisingothers.feedback.generalFeedback;

import android.graphics.Bitmap;

import java.io.Serializable;

public class CaptureImagefeedbackArrayList implements Serializable {

    String cfb_ID;
    String cfb_Number;
    String name;
    String phone;

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    private String transactionId;


    public String getUnique_id() {
        return unique_id;
    }

    public void setUnique_id(String unique_id) {
        this.unique_id = unique_id;
    }

    String unique_id;

    public int getPkey() {
        return pkey;
    }

    public void setPkey(int pkey) {
        this.pkey = pkey;
    }

    int pkey;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    String remarks;


    public Bitmap getImage2() {
        return image2;
    }

    public void setImage2(Bitmap image2) {
        this.image2 = image2;
    }

    private Bitmap image2;
    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    private byte[] image;



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }




    private int id;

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

    public String getCfb_FeedBack_Type() {
        return cfb_FeedBack_Type;
    }

    public void setCfb_FeedBack_Type(String cfb_FeedBack_Type) {
        this.cfb_FeedBack_Type = cfb_FeedBack_Type;
    }

    public String getCreatedDate() {
        return CreatedDate;
    }

    public void setCreatedDate(String createdDate) {
        CreatedDate = createdDate;
    }

    String cfb_FeedBack_Type;

    String CreatedDate;
    String prd_ID;
    String prd_Code;
    String prd_Name;
    String is_CEOItem;
    String cat_Name;

    public String getPrd_ID() {
        return prd_ID;
    }

    public void setPrd_ID(String prd_ID) {
        this.prd_ID = prd_ID;
    }

    public String getPrd_Code() {
        return prd_Code;
    }

    public void setPrd_Code(String prd_Code) {
        this.prd_Code = prd_Code;
    }

    public String getPrd_Name() {
        return prd_Name;
    }

    public void setPrd_Name(String prd_Name) {
        this.prd_Name = prd_Name;
    }

    public String getIs_CEOItem() {
        return is_CEOItem;
    }

    public void setIs_CEOItem(String is_CEOItem) {
        this.is_CEOItem = is_CEOItem;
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

    public String getBrd_Name() {
        return brd_Name;
    }

    public void setBrd_Name(String brd_Name) {
        this.brd_Name = brd_Name;
    }

    public String getProductType() {
        return ProductType;
    }

    public void setProductType(String productType) {
        ProductType = productType;
    }

    String sct_Name;
    String brd_Name;
    String ProductType;


}
