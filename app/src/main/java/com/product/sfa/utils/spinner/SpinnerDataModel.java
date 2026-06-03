package com.product.sfa.utils.spinner;

import android.content.Context;

import org.checkerframework.checker.nullness.qual.NonNull;


public class SpinnerDataModel {
    private String name,Upc,ReturnPrice, splPriceId;
    String code;
    String img;

    public String getSplPriceId() {
        return splPriceId;
    }

    public void setSplPriceId(String splPriceId) {
        this.splPriceId = splPriceId;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    String value;

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getUpc() {
        return Upc;
    }

    public void setUpc(String upc) {
        Upc = upc;
    }

    public String getReturnPrice() {
        return ReturnPrice;
    }

    public void setReturnPrice(String returnPrice) {
        ReturnPrice = returnPrice;
    }

    public String getInv_date() {
        return inv_date;
    }

    public void setInv_date(String inv_date) {
        this.inv_date = inv_date;
    }

    private String inv_date;
    private String Arabic_name;
    private String id;

    public SpinnerDataModel(Context mContext) {

    }

    public SpinnerDataModel() {

    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setId(String id) {
        this.id = id;

    }

    public String getArabic_name() {
        return Arabic_name;
    }

    public void setArabic_name(String arabic_name) {
        Arabic_name = arabic_name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @NonNull
    @Override
    public String toString() {
        return "SpinnerDataModel{" +
                "name='" + name + '\'' +
                ", id='" + id + '\'' +
                '}';
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SpinnerDataModel)) return false;

        SpinnerDataModel that = (SpinnerDataModel) o;
        return id.equals(that.id); // or compare by name or both
    }

    @Override
    public int hashCode() {
        return id.hashCode(); // or use Objects.hash(id, name) for multiple fields
    }
}

