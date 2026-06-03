package com.product.sfa.merchandisingothers.SpecialPrice;

public class IncentiveArrayList {
    String RotCode;
    String Level,ind_SalesValue,uom,PricePercentDiff,Prd_id,ind_Incentive,ind_ApprovedIncentiveAmount,minPercent,MaxPercent,incentive;

    public String getUom() {
        return uom;
    }

    public String getPricePercentDiff() {
        return PricePercentDiff;
    }

    public void setPricePercentDiff(String pricePercentDiff) {
        PricePercentDiff = pricePercentDiff;
    }

    public void setUom(String uom) {
        this.uom = uom;
    }

    public String getPrd_id() {
        return Prd_id;
    }

    public void setPrd_id(String prd_id) {
        Prd_id = prd_id;
    }

    public String getMinPercent() {
        return minPercent;
    }

    public void setMinPercent(String minPercent) {
        this.minPercent = minPercent;
    }

    public String getMaxPercent() {
        return MaxPercent;
    }

    public void setMaxPercent(String maxPercent) {
        MaxPercent = maxPercent;
    }

    public String getIncentive() {
        return incentive;
    }

    public void setIncentive(String incentive) {
        this.incentive = incentive;
    }

    public String getRotCode() {
        return RotCode;
    }

    public void setRotCode(String rotCode) {
        RotCode = rotCode;
    }

    public String getLevel() {
        return Level;
    }

    public void setLevel(String level) {
        Level = level;
    }

    public String getInd_SalesValue() {
        return ind_SalesValue;
    }

    public void setInd_SalesValue(String ind_SalesValue) {
        this.ind_SalesValue = ind_SalesValue;
    }

    public String getInd_Incentive() {
        return ind_Incentive;
    }

    public void setInd_Incentive(String ind_Incentive) {
        this.ind_Incentive = ind_Incentive;
    }

    public String getInd_ApprovedIncentiveAmount() {
        return ind_ApprovedIncentiveAmount;
    }

    public void setInd_ApprovedIncentiveAmount(String ind_ApprovedIncentiveAmount) {
        this.ind_ApprovedIncentiveAmount = ind_ApprovedIncentiveAmount;
    }

    String MonthYear;
    String WorkedDays;
    String rmd_WorkingDays;
    String IncetiveCutOff;
    String TotalSales;
    String TotalSalesPerDay;
    String ExpSalesbyMonthEnd;

    public String getMonthYear() {
        return MonthYear;
    }

    public void setMonthYear(String monthYear) {
        MonthYear = monthYear;
    }

    public String getWorkedDays() {
        return WorkedDays;
    }

    public void setWorkedDays(String workedDays) {
        WorkedDays = workedDays;
    }

    public String getRmd_WorkingDays() {
        return rmd_WorkingDays;
    }

    public void setRmd_WorkingDays(String rmd_WorkingDays) {
        this.rmd_WorkingDays = rmd_WorkingDays;
    }

    public String getIncetiveCutOff() {
        return IncetiveCutOff;
    }

    public void setIncetiveCutOff(String incetiveCutOff) {
        IncetiveCutOff = incetiveCutOff;
    }

    public String getTotalSales() {
        return TotalSales;
    }

    public void setTotalSales(String totalSales) {
        TotalSales = totalSales;
    }

    public String getTotalSalesPerDay() {
        return TotalSalesPerDay;
    }

    public void setTotalSalesPerDay(String totalSalesPerDay) {
        TotalSalesPerDay = totalSalesPerDay;
    }

    public String getExpSalesbyMonthEnd() {
        return ExpSalesbyMonthEnd;
    }

    public void setExpSalesbyMonthEnd(String expSalesbyMonthEnd) {
        ExpSalesbyMonthEnd = expSalesbyMonthEnd;
    }

    public String getIncEligibleAmt() {
        return IncEligibleAmt;
    }

    public void setIncEligibleAmt(String incEligibleAmt) {
        IncEligibleAmt = incEligibleAmt;
    }

    public String getLastSync() {
        return LastSync;
    }

    public void setLastSync(String lastSync) {
        LastSync = lastSync;
    }

    public String getSlabLevel() {
        return SlabLevel;
    }

    public void setSlabLevel(String slabLevel) {
        SlabLevel = slabLevel;
    }

    public String getLevelWiseSales() {
        return LevelWiseSales;
    }

    public void setLevelWiseSales(String levelWiseSales) {
        LevelWiseSales = levelWiseSales;
    }

    public String getLevelWiseSalesPerc() {
        return LevelWiseSalesPerc;
    }

    public void setLevelWiseSalesPerc(String levelWiseSalesPerc) {
        LevelWiseSalesPerc = levelWiseSalesPerc;
    }

    public String getLevelWiseIncentiveEligibleAmount() {
        return LevelWiseIncentiveEligibleAmount;
    }

    public void setLevelWiseIncentiveEligibleAmount(String levelWiseIncentiveEligibleAmount) {
        LevelWiseIncentiveEligibleAmount = levelWiseIncentiveEligibleAmount;
    }

    public String getIncentivePercentage() {
        return IncentivePercentage;
    }

    public void setIncentivePercentage(String incentivePercentage) {
        IncentivePercentage = incentivePercentage;
    }

    public String getFinalIncentive() {
        return FinalIncentive;
    }

    public void setFinalIncentive(String finalIncentive) {
        FinalIncentive = finalIncentive;
    }

    String IncEligibleAmt;
    String LastSync;
    String SlabLevel;
    String LevelWiseSales;
    String LevelWiseSalesPerc;
    String LevelWiseIncentiveEligibleAmount;
    String IncentivePercentage;
    String FinalIncentive;
}