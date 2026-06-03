package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

public class MessagesBroadcastingDBModel {

    public int ID;
    public String transaction_ID;
    public String cus_ID;
    public String usr_ID;
    public String dph_ID;
    public String message;
    public String flag;
    public String msgStatus;

    public MessagesBroadcastingDBModel() {

    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getCus_ID() {
        return cus_ID;
    }

    public void setCus_ID(String cus_ID) {
        this.cus_ID = cus_ID;
    }

    public String getUsr_ID() {
        return usr_ID;
    }

    public void setUsr_ID(String usr_ID) {
        this.usr_ID = usr_ID;
    }

    public String getDph_ID() {
        return dph_ID;
    }

    public void setDph_ID(String dph_ID) {
        this.dph_ID = dph_ID;
    }

    public String getMsgStatus() {
        return msgStatus;
    }

    public void setMsgStatus(String msgStatus) {
        this.msgStatus = msgStatus;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getTransaction_ID() {
        return transaction_ID;
    }

    public void setTransaction_ID(String transaction_ID) {
        this.transaction_ID = transaction_ID;
    }

    @Override
    public String toString() {
        return "GeneralMessagesDBModel{" +
                "ID=" + ID +
                ", cus_ID='" + cus_ID + '\'' +
                ", usr_ID='" + usr_ID + '\'' +
                ", dph_ID='" + dph_ID + '\'' +
                ", message='" + message + '\'' +
                ", msgStatus='" + msgStatus + '\'' +
                '}';
    }
}
