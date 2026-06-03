package com.product.sfa.newHome;

public class TargetWidgetDataModel {
    String  TodayTarget;
    String TodayAchieved;
    String MoreVisitsNeeded;
    String Month;
    String WorkingDays;
    String WorkedDays;
    String TargetAmount;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    String status;

    public String getTodayTarget() {
        return TodayTarget;
    }

    public void setTodayTarget(String todayTarget) {
        TodayTarget = todayTarget;
    }

    public String getTodayAchieved() {
        return TodayAchieved;
    }

    public void setTodayAchieved(String todayAchieved) {
        TodayAchieved = todayAchieved;
    }

    public String getMoreVisitsNeeded() {
        return MoreVisitsNeeded;
    }

    public void setMoreVisitsNeeded(String moreVisitsNeeded) {
        MoreVisitsNeeded = moreVisitsNeeded;
    }

    public String getMonth() {
        return Month;
    }

    public void setMonth(String month) {
        Month = month;
    }

    public String getWorkingDays() {
        return WorkingDays;
    }

    public void setWorkingDays(String workingDays) {
        WorkingDays = workingDays;
    }

    public String getWorkedDays() {
        return WorkedDays;
    }

    public void setWorkedDays(String workedDays) {
        WorkedDays = workedDays;
    }

    public String getTargetAmount() {
        return TargetAmount;
    }

    public void setTargetAmount(String targetAmount) {
        TargetAmount = targetAmount;
    }

    public String getAchievedAmount() {
        return AchievedAmount;
    }

    public void setAchievedAmount(String achievedAmount) {
        AchievedAmount = achievedAmount;
    }

    public String getMonthlyGapAmount() {
        return MonthlyGapAmount;
    }

    public void setMonthlyGapAmount(String monthlyGapAmount) {
        MonthlyGapAmount = monthlyGapAmount;
    }

    public String getAchievedPercent() {
        return AchievedPercent;
    }

    public void setAchievedPercent(String achievedPercent) {
        AchievedPercent = achievedPercent;
    }

    public String getGapPercent() {
        return GapPercent;
    }

    public void setGapPercent(String gapPercent) {
        GapPercent = gapPercent;
    }

    String AchievedAmount;
    String MonthlyGapAmount;
    String AchievedPercent;
    String GapPercent;
    String TotalPlannedCount;

    public String getTotalPlannedCount() {
        return TotalPlannedCount;
    }

    public void setTotalPlannedCount(String totalPlannedCount) {
        TotalPlannedCount = totalPlannedCount;
    }

    public String getVisitedCount() {
        return VisitedCount;
    }

    public void setVisitedCount(String visitedCount) {
        VisitedCount = visitedCount;
    }

    String VisitedCount;
String over_due_amt;

    public String getOver_due_amt() {
        return over_due_amt;
    }

    public void setOver_due_amt(String over_due_amt) {
        this.over_due_amt = over_due_amt;
    }

    public String getOutstanding_amt() {
        return outstanding_amt;
    }

    public void setOutstanding_amt(String outstanding_amt) {
        this.outstanding_amt = outstanding_amt;
    }

    String outstanding_amt;
}
