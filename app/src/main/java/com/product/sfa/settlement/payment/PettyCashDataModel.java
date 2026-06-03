package com.product.sfa.settlement.payment;

import android.graphics.Bitmap;

public class PettyCashDataModel {
    String desc,amount;

   int id;

    public Bitmap getItemImg() {
        return itemImg;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setItemImg(Bitmap itemImg) {
        this.itemImg = itemImg;
    }

    Bitmap itemImg;
    byte[] item_img;

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public byte[] getItem_img() {
        return item_img;
    }

    public void setItem_img(byte[] item_img) {
        this.item_img = item_img;
    }


}
