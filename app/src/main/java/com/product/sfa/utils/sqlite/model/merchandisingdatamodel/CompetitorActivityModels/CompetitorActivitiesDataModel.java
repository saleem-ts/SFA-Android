package com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompetitorActivityModels;

public class CompetitorActivitiesDataModel {


    private int id;
    private String transactionID;
    private String cusID;
    private String usrID;
    private String dph_ID;
    private String brd_ID;
    private String brd_name;
    private String com_ID;
    private String com_Name;
    private String act_ID;
    private String act_name;
    private String startDay;
    private String endDay;
    private String desc;
    private byte[] img;
    private String space;
    private String remarks;
    private String uploadPath;
    private String actStatus;
    private String act_name_arabic;
    private String comp_name_arabic;
    private String brd_name_arabic;
    private String date;
    private String cusName;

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

    private String time;

    public String getAct_name_arabic() {
        return act_name_arabic;
    }

    public void setAct_name_arabic(String act_name_arabic) {
        this.act_name_arabic = act_name_arabic;
    }

    public String getComp_name_arabic() {
        return comp_name_arabic;
    }

    public void setComp_name_arabic(String comp_name_arabic) {
        this.comp_name_arabic = comp_name_arabic;
    }

    public String getBrd_name_arabic() {
        return brd_name_arabic;
    }

    public void setBrd_name_arabic(String brd_name_arabic) {
        this.brd_name_arabic = brd_name_arabic;
    }

    public CompetitorActivitiesDataModel() {

    }

    public String getBrd_ID() {
        return brd_ID;
    }

    public void setBrd_ID(String brd_ID) {
        this.brd_ID = brd_ID;
    }

    public String getBrd_name() {
        return brd_name;
    }

    public void setBrd_name(String brd_name) {
        this.brd_name = brd_name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCusID() {
        return cusID;
    }

    public void setCusID(String cusID) {
        this.cusID = cusID;
    }

    public String getUsrID() {
        return usrID;
    }

    public void setUsrID(String usrID) {
        this.usrID = usrID;
    }

    public String getDph_ID() {
        return dph_ID;
    }

    public void setDph_ID(String dph_ID) {
        this.dph_ID = dph_ID;
    }

    public String getCom_ID() {
        return com_ID;
    }

    public void setCom_ID(String com_ID) {
        this.com_ID = com_ID;
    }

    public String getCom_Name() {
        return com_Name;
    }

    public void setCom_Name(String com_Name) {
        this.com_Name = com_Name;
    }

    public String getAct_ID() {
        return act_ID;
    }

    public void setAct_ID(String act_ID) {
        this.act_ID = act_ID;
    }

    public String getAct_name() {
        return act_name;
    }

    public void setAct_name(String act_name) {
        this.act_name = act_name;
    }

    public String getStartDay() {
        return startDay;
    }

    public void setStartDay(String startDay) {
        this.startDay = startDay;
    }

    public String getEndDay() {
        return endDay;
    }

    public void setEndDay(String endDay) {
        this.endDay = endDay;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public byte[] getImg() {
        return img;
    }

    public void setImg(byte[] img) {
        this.img = img;
    }

    public String getSpace() {
        return space;
    }

    public void setSpace(String space) {
        this.space = space;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getActStatus() {
        return actStatus;
    }

    public void setActStatus(String actStatus) {
        this.actStatus = actStatus;
    }

    public String getUploadPath() {
        return uploadPath;
    }

    public void setUploadPath(String uploadPath) {
        this.uploadPath = uploadPath;
    }

    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
    }

    @Override
    public String toString() {
        return "CompetitorActivitiesDataModel{" +
                "id=" + id +
                ", cus_ID='" + cusID + '\'' +
                ", usr_ID='" + usrID + '\'' +
                ", dph_ID='" + dph_ID + '\'' +
                ", com_ID='" + com_ID + '\'' +
                ", com_Name='" + com_Name + '\'' +
                ", act_ID='" + act_ID + '\'' +
                ", act_name='" + act_name + '\'' +
                ", startDay='" + startDay + '\'' +
                ", endDay='" + endDay + '\'' +
                ", desc='" + desc + '\'' +
                ", img='" + img + '\'' +
                ", space='" + space + '\'' +
                ", remarks='" + remarks + '\'' +
                ", uploadPath='" + uploadPath + '\''+
                ", actStatus='" + actStatus + '\'' +
                '}';
    }
}
