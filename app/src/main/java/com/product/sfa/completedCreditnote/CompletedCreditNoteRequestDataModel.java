package com.product.sfa.completedCreditnote;

public class CompletedCreditNoteRequestDataModel {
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

    public String getRequestNo() {
        return requestNo;
    }

    public void setRequestNo(String requestNo) {
        this.requestNo = requestNo;
    }

    String requestNo;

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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    String openreqeuestId,openreqeuestname,date,time,status;

    public String getAmount() {
        return Amount;
    }

    public void setAmount(String amount) {
        Amount = amount;
    }

    String Amount;
    String Vat;

    public String getVat() {
        return Vat;
    }

    public void setVat(String vat) {
        Vat = vat;
    }

    public String getSubTotal() {
        return SubTotal;
    }

    public void setSubTotal(String subTotal) {
        SubTotal = subTotal;
    }

    String SubTotal;
}
