package com.product.sfa.utils.sqlite.model;

import androidx.annotation.NonNull;

public class CustomerVisitStatusDataModel {

    private static final String TAG = "logValue";

    private String id;
    private String transactionID;
    private String startTime;

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    private String endTime;
    private String duration;

    public String getIs_Productive() {
        return is_Productive;
    }

    public void setIs_Productive(String is_Productive) {
        this.is_Productive = is_Productive;
    }

    private String is_Productive;
    private String cseID,created_start_date,created_start_time,geo_loc_accuracy;

    public String getGeo_loc_accuracy() {
        return geo_loc_accuracy;
    }

    public void setGeo_loc_accuracy(String geo_loc_accuracy) {
        this.geo_loc_accuracy = geo_loc_accuracy;
    }

    public String getCreated_start_date() {
        return created_start_date;
    }

    public void setCreated_start_date(String created_start_date) {
        this.created_start_date = created_start_date;
    }

    public String getCreated_start_time() {
        return created_start_time;
    }

    public void setCreated_start_time(String created_start_time) {
        this.created_start_time = created_start_time;
    }

    private String userID;
    private String cusID;
    private String sel_override_key,sel_override_pass,override_sel_type;
    private String pageType,isoutsidefence;

    public String getIsoutsidefence() {
        return isoutsidefence;
    }

    public void setIsoutsidefence(String isoutsidefence) {
        this.isoutsidefence = isoutsidefence;
    }

    public String getPageType() {
        return pageType;
    }

    public void setPageType(String pageType) {
        this.pageType = pageType;
    }

    public String getOverride_sel_type() {
        return override_sel_type;
    }

    public void setOverride_sel_type(String override_sel_type) {
        this.override_sel_type = override_sel_type;
    }

    public String getSel_override_key() {
        return sel_override_key;
    }

    public void setSel_override_key(String sel_override_key) {
        this.sel_override_key = sel_override_key;
    }

    public String getSel_override_pass() {
        return sel_override_pass;
    }

    public void setSel_override_pass(String sel_override_pass) {
        this.sel_override_pass = sel_override_pass;
    }

    private String cusStartStatus;
    private String cusStartDateTime;
    private String uploadStartStatus;
    private String cusExitStatus;
    private String cusExitDateTime;
    private String uploadExitStatus;
    private String cusCreatedDate;
    private String udpID;
    private String startGeoCode;
    private String startGeoCodeName;
    private String exitGeoCode;
    private String exitGeoCodeName;
    private String mode;
    private String istran;
    private String notranreasoncode,custName,cusCode;
    private String cusStartType, cus_unsch_start, cus_start_reason_id,is_start_seq, man_start_res_id;
    private String custNameArabic;
    private String seqNo;
    private String custvisitcount;
    private String pagetype;

    public String getPagetype() {
        return pagetype;
    }

    public void setPagetype(String pagetype) {
        this.pagetype = pagetype;
    }

    public String getCustvisitcount() {
        return custvisitcount;
    }

    public void setCustvisitcount(String custvisitcount) {
        this.custvisitcount = custvisitcount;
    }

    public String getSeqNo() {
        return seqNo;
    }

    public void setSeqNo(String seqNo) {
        this.seqNo = seqNo;
    }

    public static String getTAG() {
        return TAG;
    }

    public String getCustNameArabic() {
        return custNameArabic;
    }

    public void setCustNameArabic(String custNameArabic) {
        this.custNameArabic = custNameArabic;
    }

    public String getCustName() {
        return custName;
    }

    public void setCustName(String custName) {
        this.custName = custName;
    }

    public String getCusCode() {
        return cusCode;
    }

    public void setCusCode(String cusCode) {
        this.cusCode = cusCode;
    }

    public CustomerVisitStatusDataModel() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getCusID() {
        return cusID;
    }

    public void setCusID(String cusID) {
        this.cusID = cusID;
    }

    public String getCusStartStatus() {
        return cusStartStatus;
    }

    public void setCusStartStatus(String cusStartStatus) {
        this.cusStartStatus = cusStartStatus;
    }


    public String getCusStartDateTime() {
        return cusStartDateTime;
    }

    public void setCusStartDateTime(String cusStartDateTime) {
        this.cusStartDateTime = cusStartDateTime;
    }

    public String getUploadStartStatus() {
        return uploadStartStatus;
    }

    public void setUploadStartStatus(String uploadStartStatus) {
        this.uploadStartStatus = uploadStartStatus;
    }

    public String getCusExitStatus() {
        return cusExitStatus;
    }

    public void setCusExitStatus(String cusExitStatus) {
        this.cusExitStatus = cusExitStatus;
    }


    public String getCusExitDateTime() {
        return cusExitDateTime;
    }

    public void setCusExitDateTime(String cusExitDateTime) {
        this.cusExitDateTime = cusExitDateTime;
    }

    public String getUploadExitStatus() {
        return uploadExitStatus;
    }

    public void setUploadExitStatus(String uploadExitStatus) {
        this.uploadExitStatus = uploadExitStatus;
    }

    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
    }

    public String getCseID() {
        return cseID;
    }

    public void setCseID(String cseID) {
        this.cseID = cseID;
    }

    public String getCusCreatedDate() {
        return cusCreatedDate;
    }

    public void setCusCreatedDate(String cusCreatedDate) {
        this.cusCreatedDate = cusCreatedDate;
    }

    public String getUdpID() {
        return udpID;
    }

    public void setUdpID(String udpID) {
        this.udpID = udpID;
    }

    public String getStartGeoCode() {
        return startGeoCode;
    }

    public void setStartGeoCode(String startGeoCode) {
        this.startGeoCode = startGeoCode;
    }

    public String getStartGeoCodeName() {
        return startGeoCodeName;
    }

    public void setStartGeoCodeName(String startGeoCodeName) {
        this.startGeoCodeName = startGeoCodeName;
    }

    public String getExitGeoCode() {
        return exitGeoCode;
    }

    public void setExitGeoCode(String exitGeoCode) {
        this.exitGeoCode = exitGeoCode;
    }

    public String getExitGeoCodeName() {
        return exitGeoCodeName;
    }

    public void setExitGeoCodeName(String exitGeoCodeName) {
        this.exitGeoCodeName = exitGeoCodeName;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getIstran() {
        return istran;
    }

    public void setIstran(String istran) {
        this.istran = istran;
    }

    public String getNotranreasoncode() {
        return notranreasoncode;
    }

    public void setNotranreasoncode(String notranreasoncode) {
        this.notranreasoncode = notranreasoncode;
    }

    public String getCusStartType() {
        return cusStartType;
    }

    public void setCusStartType(String cusStartType) {
        this.cusStartType = cusStartType;
    }

    public String getCus_unsch_start() {
        return cus_unsch_start;
    }

    public void setCus_unsch_start(String cus_unsch_start) {
        this.cus_unsch_start = cus_unsch_start;
    }

    public String getCus_start_reason_id() {
        return cus_start_reason_id;
    }

    public void setCus_start_reason_id(String cus_start_reason_id) {
        this.cus_start_reason_id = cus_start_reason_id;
    }

    public String getIs_start_seq() {
        return is_start_seq;
    }

    public void setIs_start_seq(String is_start_seq) {
        this.is_start_seq = is_start_seq;
    }

    public String getMan_start_res_id() {
        return man_start_res_id;
    }

    public void setMan_start_res_id(String man_start_res_id) {
        this.man_start_res_id = man_start_res_id;
    }

    @NonNull
    @Override
    public String toString() {
        return "CustomerVisitStatusDataModel{" +
                "id=" + id +
                ", comID='" + userID + '\'' +
                ", comName='" + cusID + '\'' +
                ", comID='" + "" + '\'' +
                ", comName='" + "" + '\'' +
                ", comName='" + "" + '\'' +
                '}';
    }
}
