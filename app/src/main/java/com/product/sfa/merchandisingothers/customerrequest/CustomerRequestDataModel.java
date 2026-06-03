package com.product.sfa.merchandisingothers.customerrequest;

import android.graphics.Bitmap;

public class CustomerRequestDataModel {

    private int id;
    private String req_ID;

    public String getReqTransID() {
        return reqTransID;
    }

    public void setReqTransID(String reqTransID) {
        this.reqTransID = reqTransID;
    }

    private String reqTransID;
    private String Date;
    private String staus;
    private String StatusArabic;

    public String getStatusArabic() {
        return StatusArabic;
    }

    public void setStatusArabic(String statusArabic) {
        StatusArabic = statusArabic;
    }

    public String getReq_responseArabic() {
        return req_responseArabic;
    }

    public void setReq_responseArabic(String req_responseArabic) {
        this.req_responseArabic = req_responseArabic;
    }

    private String req_responseArabic;
    private String req_code;
    private String custId;
    private String remark;
    private String req_Name;
    int pkey;
    private Bitmap image;
    String imgUrl,cusName,cusCode;
    String transactionId,dateTime;

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    private String req_response;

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

    private String response_Remark,request_Response;
    private String img_flg;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getReq_ID() {
        return req_ID;
    }

    public void setReq_ID(String req_ID) {
        this.req_ID = req_ID;
    }

    public String getDate() {
        return Date;
    }

    public void setDate(String date) {
        Date = date;
    }

    public String getStaus() {
        return staus;
    }

    public void setStaus(String staus) {
        this.staus = staus;
    }

    public String getReq_code() {
        return req_code;
    }

    public void setReq_code(String req_code) {
        this.req_code = req_code;
    }

    public String getCustId() {
        return custId;
    }

    public void setCustId(String custId) {
        this.custId = custId;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getReq_Name() {
        return req_Name;
    }

    public void setReq_Name(String req_Name) {
        this.req_Name = req_Name;
    }

    public int getPkey() {
        return pkey;
    }

    public void setPkey(int pkey) {
        this.pkey = pkey;
    }

    public Bitmap getImage() {
        return image;
    }

    public void setImage(Bitmap image) {
        this.image = image;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getReq_response() {
        return req_response;
    }

    public void setReq_response(String req_response) {
        this.req_response = req_response;
    }

    public String getResponse_Remark() {
        return response_Remark;
    }

    public void setResponse_Remark(String response_Remark) {
        this.response_Remark = response_Remark;
    }

    public String getRequest_Response() {
        return request_Response;
    }

    public void setRequest_Response(String request_Response) {
        this.request_Response = request_Response;
    }

    public String getImg_flg() {
        return img_flg;
    }

    public void setImg_flg(String img_flg) {
        this.img_flg = img_flg;
    }

    public String getReq_desc() {
        return req_desc;
    }

    public void setReq_desc(String req_desc) {
        this.req_desc = req_desc;
    }

    String req_desc;

    public String getReq_type() {
        return req_type;
    }

    public void setReq_type(String req_type) {
        this.req_type = req_type;
    }

    String req_type;

    public String getReq_response_type() {
        return req_response_type;
    }

    public void setReq_response_type(String req_response_type) {
        this.req_response_type = req_response_type;
    }

    String req_response_type;

    public String getRei_image() {
        return rei_image;
    }

    public void setRei_image(String rei_image) {
        this.rei_image = rei_image;
    }

    public String getReq_response_img() {
        return req_response_img;
    }

    public void setReq_response_img(String req_response_img) {
        this.req_response_img = req_response_img;
    }

    String rei_image;
    String req_response_img;


    public String[] getReq_img() {
        return Req_img;
    }

    public void setReq_img(String[] req_img) {
        Req_img = req_img;
    }

    String [] Req_img;
}
