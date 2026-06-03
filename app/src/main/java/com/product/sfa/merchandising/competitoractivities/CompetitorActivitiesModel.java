package com.product.sfa.merchandising.competitoractivities;

public class CompetitorActivitiesModel {
    private Integer id;
    private String competitorName;
    private String custID;
    private String transactionID;
    private String activity,activityArabic,competitorNameArabic;
    String cusName, cusCode, date;
    String time;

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

    public String getActivityArabic() {
        return activityArabic;
    }

    public void setActivityArabic(String activityArabic) {
        this.activityArabic = activityArabic;
    }

    public String getCompetitorNameArabic() {
        return competitorNameArabic;
    }

    public void setCompetitorNameArabic(String competitorNameArabic) {
        this.competitorNameArabic = competitorNameArabic;
    }

    public CompetitorActivitiesModel() {

//        this.id = id;
//        this.competitorName = competitorName;
//        this.activity = activity;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCompetitorName() {
        return competitorName;
    }

    public void setCompetitorName(String competitorName) {
        this.competitorName = competitorName;
    }

    public String getActivity() {
        return activity;
    }

    public void setActivity(String activity) {
        this.activity = activity;
    }

    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
    }

    public String getCustID() {
        return custID;
    }

    public void setCustID(String custID) {
        this.custID = custID;
    }
}
