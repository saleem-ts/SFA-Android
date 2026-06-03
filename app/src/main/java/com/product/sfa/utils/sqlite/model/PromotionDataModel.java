package com.product.sfa.utils.sqlite.model;

public class PromotionDataModel {
    private String prm_id;
    private String rcp_rot_ID;
    private String rcp_cus_ID;
    private String prm_Number;
    private String prm_Name;
    private String prm_qlh_ID;
    private String prm_ash_ID;
    private String prm_prt_ID;
    private String prm_RepeatRange;
    private String StartDate;
    private String EndDate;

    public String getStartDate() {
        return StartDate;
    }

    public void setStartDate(String startDate) {
        StartDate = startDate;
    }

    public String getEndDate() {
        return EndDate;
    }

    public void setEndDate(String endDate) {
        EndDate = endDate;
    }

    public String getPrm_id() {
        return prm_id;
    }

    public void setPrm_id(String prm_id) {
        this.prm_id = prm_id;
    }

    public String getRcp_rot_ID() {
        return rcp_rot_ID;
    }

    public void setRcp_rot_ID(String rcp_rot_ID) {
        this.rcp_rot_ID = rcp_rot_ID;
    }

    public String getRcp_cus_ID() {
        return rcp_cus_ID;
    }

    public void setRcp_cus_ID(String rcp_cus_ID) {
        this.rcp_cus_ID = rcp_cus_ID;
    }

    public String getPrm_Number() {
        return prm_Number;
    }

    public void setPrm_Number(String prm_Number) {
        this.prm_Number = prm_Number;
    }

    public String getPrm_Name() {
        return prm_Name;
    }

    public void setPrm_Name(String prm_Name) {
        this.prm_Name = prm_Name;
    }

    public String getPrm_qlh_ID() {
        return prm_qlh_ID;
    }

    public void setPrm_qlh_ID(String prm_qlh_ID) {
        this.prm_qlh_ID = prm_qlh_ID;
    }

    public String getPrm_ash_ID() {
        return prm_ash_ID;
    }

    public void setPrm_ash_ID(String prm_ash_ID) {
        this.prm_ash_ID = prm_ash_ID;
    }

    public String getPrm_prt_ID() {
        return prm_prt_ID;
    }

    public void setPrm_prt_ID(String prm_prt_ID) {
        this.prm_prt_ID = prm_prt_ID;
    }

    public String getPrm_RepeatRange() {
        return prm_RepeatRange;
    }

    public void setPrm_RepeatRange(String prm_RepeatRange) {
        this.prm_RepeatRange = prm_RepeatRange;
    }
}
