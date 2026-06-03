package com.product.sfa.creditNoteRequest;

public class CreditNoteRequestHeaderDataModel {
    String openreqeuestId;

    public String getRequestNo() {
        return RequestNo;
    }

    public void setRequestNo(String requestNo) {
        RequestNo = requestNo;
    }

    String RequestNo;

    public String getOpenreqeuestId() {
        return openreqeuestId;
    }

    public void setOpenreqeuestId(String openreqeuestId) {
        this.openreqeuestId = openreqeuestId;
    }

    public String getOpenreqeuestname() {
        return openreqeuestname;
    }

    public void setOpenreqeuestname(String openreqeuestname) {
        this.openreqeuestname = openreqeuestname;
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

    String openreqeuestname;
    String date;
    String time;

    public String getAmount() {
        return Amount;
    }

    public void setAmount(String amount) {
        Amount = amount;
    }

    String Amount;
    String vat;

    public String getVat() {
        return vat;
    }

    public void setVat(String vat) {
        this.vat = vat;
    }

    public String getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(String subtotal) {
        this.subtotal = subtotal;
    }

    String subtotal;
}
