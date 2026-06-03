package com.product.sfa.fieldservice.servicejob.itemparts;

public class ServiceJobItemPartModel {
    String item_Code, item_Name,tvPrice,tvDiscPrice,tvLineTotal,tvDiscLineTotal;

    public String getItem_Code() {
        return item_Code;
    }

    public void setItem_Code(String item_Code) {
        this.item_Code = item_Code;
    }

    public String getItem_Name() {
        return item_Name;
    }

    public void setItem_Name(String item_Name) {
        this.item_Name = item_Name;
    }


    public String getTvPrice() {
        return tvPrice;
    }

    public void setTvPrice(String tvPrice) {
        this.tvPrice = tvPrice;
    }

    public String getTvDiscPrice() {
        return tvDiscPrice;
    }

    public void setTvDiscPrice(String tvDiscPrice) {
        this.tvDiscPrice = tvDiscPrice;
    }

    public String getTvLineTotal() {
        return tvLineTotal;
    }

    public void setTvLineTotal(String tvLineTotal) {
        this.tvLineTotal = tvLineTotal;
    }

    public String getTvDiscLineTotal() {
        return tvDiscLineTotal;
    }

    public void setTvDiscLineTotal(String tvDiscLineTotal) {
        this.tvDiscLineTotal = tvDiscLineTotal;
    }
}
