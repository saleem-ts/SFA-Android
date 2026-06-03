package com.product.sfa.inventory.coupons;

public class CouponRedeemDataModel {
String CouponName;
    String AvlCoupon;

    public String getCouponName() {
        return CouponName;
    }

    public void setCouponName(String couponName) {
        CouponName = couponName;
    }

    public String getAvlCoupon() {
        return AvlCoupon;
    }

    public void setAvlCoupon(String avlCoupon) {
        AvlCoupon = avlCoupon;
    }

    public String getSelected() {
        return Selected;
    }

    public void setSelected(String selected) {
        Selected = selected;
    }

    String Selected;

    String ItemName,Id;

    public String getItemName() {
        return ItemName;
    }

    public void setItemName(String itemName) {
        ItemName = itemName;
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }
    String InHandQty,AdjQty,RetQty;

    public String getInHandQty() {
        return InHandQty;
    }

    public void setInHandQty(String inHandQty) {
        InHandQty = inHandQty;
    }

    public String getAdjQty() {
        return AdjQty;
    }

    public void setAdjQty(String adjQty) {
        AdjQty = adjQty;
    }

    public String getRetQty() {
        return RetQty;
    }

    public void setRetQty(String retQty) {
        RetQty = retQty;
    }
}
