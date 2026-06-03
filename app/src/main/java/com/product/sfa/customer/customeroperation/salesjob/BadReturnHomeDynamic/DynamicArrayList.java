package com.product.sfa.customer.customeroperation.salesjob.BadReturnHomeDynamic;

public class DynamicArrayList {

    String id, fnName,desc;

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    boolean isEnable, isVisible, isMand, isDone;
    int Img;
    Boolean setMenuVisible;

    public Boolean getSetMenuVisible() {
        return setMenuVisible;
    }

    public void setSetMenuVisible(Boolean setMenuVisible) {
        this.setMenuVisible = setMenuVisible;
    }

    public int getImg() {
        return Img;
    }

    public void setImg(int img) {
        Img = img;
    }

    public String getFnName() {
        return fnName;
    }

    public void setFnName(String fnName) {
        this.fnName = fnName;
    }

    public boolean isDone() {
        return isDone;
    }

    public void setDone(boolean done) {
        isDone = done;
    }

    public boolean isMand() {
        return isMand;
    }

    public void setMand(boolean mand) {
        isMand = mand;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean isEnable() {
        return isEnable;
    }

    public void setEnable(boolean enable) {
        isEnable = enable;
    }

    public boolean isVisible() {
        return isVisible;
    }

    public void setVisible(boolean visible) {
        isVisible = visible;
    }
}
