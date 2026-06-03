package com.product.sfa.lmd.customer.customeroperation.delivery.promotion.promotiondetails;

public class PromotionRangeDataModel {
    int minQuaQty,maxQuaQty;
    double assignedQty;

    public int getMinQuaQty() {
        return minQuaQty;
    }

    public void setMinQuaQty(int minQuaQty) {
        this.minQuaQty = minQuaQty;
    }

    public int getMaxQuaQty() {
        return maxQuaQty;
    }

    public void setMaxQuaQty(int maxQuaQty) {
        this.maxQuaQty = maxQuaQty;
    }

    public double getAssignedQty() {
        return assignedQty;
    }

    public void setAssignedQty(double assignedQty) {
        this.assignedQty = assignedQty;
    }
}
