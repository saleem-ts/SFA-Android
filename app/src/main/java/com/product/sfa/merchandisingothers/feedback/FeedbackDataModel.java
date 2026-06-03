package com.product.sfa.merchandisingothers.feedback;

import android.graphics.Bitmap;

public class FeedbackDataModel {
    String fdm_ID;
    String fdm_Message;
    String fdm_Attachments;
    String msg_type;

    public String getMsg_rcd() {
        return msg_rcd;
    }

    public void setMsg_rcd(String msg_rcd) {
        this.msg_rcd = msg_rcd;
    }

    String msg_rcd;


    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    String mode;
    public String getMsg_type() {
        return msg_type;
    }

    public void setMsg_type(String msg_type) {
        this.msg_type = msg_type;
    }

    public String getHeaderImage() {
        return headerImage;
    }

    public void setHeaderImage(String headerImage) {
        this.headerImage = headerImage;
    }

    String headerImage;

    public String getIns_message() {
        return ins_message;
    }

    public void setIns_message(String ins_message) {
        this.ins_message = ins_message;
    }

    String ins_message;

    public String getAttachImage() {
        return attachImage;
    }

    public void setAttachImage(String attachImage) {
        this.attachImage = attachImage;
    }

    String attachImage;

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    int pKey;

    public String getMsg_createddate() {
        return msg_createddate;
    }

    public void setMsg_createddate(String msg_createddate) {
        this.msg_createddate = msg_createddate;
    }

    String msg_createddate;

    public String getFdm_ID() {
        return fdm_ID;
    }

    public void setFdm_ID(String fdm_ID) {
        this.fdm_ID = fdm_ID;
    }

    public String getFdm_Message() {
        return fdm_Message;
    }

    public void setFdm_Message(String fdm_Message) {
        this.fdm_Message = fdm_Message;
    }

    public String getFdm_Attachments() {
        return fdm_Attachments;
    }

    public void setFdm_Attachments(String fdm_Attachments) {
        this.fdm_Attachments = fdm_Attachments;
    }

    public String getUsr_Name() {
        return usr_Name;
    }

    public void setUsr_Name(String usr_Name) {
        this.usr_Name = usr_Name;
    }

    String usr_Name;
    String cfb_ID;
    String cfb_Number;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    String type;

    public String getTransactionid() {
        return transactionid;
    }

    public void setTransactionid(String transactionid) {
        this.transactionid = transactionid;
    }

    String transactionid;

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    String imgUrl;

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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    private byte[] image;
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
    String Remark;

    public String getRemark() {
        return Remark;
    }

    public void setRemark(String remark) {
        Remark = remark;
    }
}
