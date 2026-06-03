package com.product.sfa.inventory.loadin.loadindetails;

import android.os.Parcel;
import android.os.Parcelable;

public class LoadInHomeIntentParcelable implements Parcelable {

    String transactionId;
    String date;
    String time;
    String status;
    String lih_ID;
    String loadOutType;
    String empID;
    String loadStatusManualUpdateFlag,DispatchID,ReadyToLoadOut,CusName,CusCode,Header_ID,OrderID,
            CusId,CustomerName,CustomerId,DispatchNo,Payment_type,DspOrdId,SalId,InvoiceId;



    public LoadInHomeIntentParcelable() {

    }

    public LoadInHomeIntentParcelable(String transactionId, String date, String time, String status,
                                      String lih_ID,String empID, String loadOutType,String loadStatusManualUpdateFlag,
                                      String DispatchID,String ReadyToLoadOut,String CusName,String CusCode,String Header_ID,
                                      String OrderID,String CusId,String CustomerName,String CustomerId,
                                      String DispatchNo,String Payment_type,String DspOrdId,String SalId,String InvoiceId) {

        this.transactionId = transactionId;
        this.date = date;
        this.time = time;
        this.status = status;
        this.lih_ID = lih_ID;
        this.empID=empID;
        this.loadOutType = loadOutType;
        this.loadStatusManualUpdateFlag = loadStatusManualUpdateFlag;
        this.DispatchID = DispatchID;
        this.ReadyToLoadOut = ReadyToLoadOut;
        this.CusName = CusName;
        this.CusCode = CusCode;
        this.Header_ID = Header_ID;
        this.OrderID = OrderID;
        this.CusId = CusId;
        this.CustomerName = CustomerName;
        this.CustomerId = CustomerId;
        this.DispatchNo = DispatchNo;
        this.Payment_type = Payment_type;
        this.DspOrdId = DspOrdId;
        this.SalId = SalId;
        this.InvoiceId = InvoiceId;
    }

    //constructor used for parcel
    protected LoadInHomeIntentParcelable(Parcel in) {
        //This method is the constructor, called on the receiving activity, where you will be collecting values.

        this.transactionId = in.readString();
        this.date = in.readString();
        this.time = in.readString();
        this.status = in.readString();
        this.lih_ID = in.readString();
        this.empID = in.readString();
        this.loadOutType = in.readString();
        this.loadStatusManualUpdateFlag = in.readString();
        this.DispatchID = in.readString();
        this.ReadyToLoadOut = in.readString();
        this.CusName = in.readString();
        this.CusCode = in.readString();
        this.Header_ID = in.readString();
        this.OrderID = in.readString();
        this.CusId = in.readString();
        this.CustomerName = in.readString();
        this.CustomerId = in.readString();
        this.DispatchNo = in.readString();
        this.Payment_type = in.readString();
        this.DspOrdId = in.readString();
        this.SalId = in.readString();
        this.InvoiceId = in.readString();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        //write all properties to the parcel
        dest.writeString(transactionId);
        dest.writeString(date);
        dest.writeString(time);
        dest.writeString(status);
        dest.writeString(lih_ID);
        dest.writeString(empID);
        dest.writeString(loadOutType);
        dest.writeString(loadStatusManualUpdateFlag);
        dest.writeString(DispatchID);
        dest.writeString(ReadyToLoadOut);
        dest.writeString(CusName);
        dest.writeString(CusCode);
        dest.writeString(Header_ID);
        dest.writeString(OrderID);
        dest.writeString(CusId);
        dest.writeString(CustomerName);
        dest.writeString(CustomerId);
        dest.writeString(DispatchNo);
        dest.writeString(Payment_type);
        dest.writeString(DspOrdId);
        dest.writeString(SalId);
        dest.writeString(InvoiceId);



//        >The order in which you write these values is important.
//             When collecting these values later you will need to collect them in the same order.
//        > If you’re going to send boolean values (for example the featured property).
//             You will have to use writeValue and then force cast it to a boolean on the other side as there is no native method for adding booleans.

    }

    //return hashcode of object
    @Override
    public int describeContents() {
        return 0;
    }

    //creator - used when un-parceling our parcel (creating the object)
    //Parcelable requires this method to bind everything together.
    // There’s little you need to do here as the createFromParcel method will return your newly populated object.
    public static final Creator<LoadInHomeIntentParcelable> CREATOR = new Creator<LoadInHomeIntentParcelable>() {
        @Override
        public LoadInHomeIntentParcelable createFromParcel(Parcel in) {
            return new LoadInHomeIntentParcelable(in);
        }

        @Override
        public LoadInHomeIntentParcelable[] newArray(int size) {
            return new LoadInHomeIntentParcelable[size];
        }
    };

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getLih_ID() {
        return lih_ID;
    }

    public String getDispatchNo() {
        return DispatchNo;
    }

    public void setDispatchNo(String dispatchNo) {
        DispatchNo = dispatchNo;
    }

    public String getPayment_type() {
        return Payment_type;
    }

    public void setPayment_type(String payment_type) {
        Payment_type = payment_type;
    }

    public String getDspOrdId() {
        return DspOrdId;
    }

    public void setDspOrdId(String dspOrdId) {
        DspOrdId = dspOrdId;
    }

    public String getSalId() {
        return SalId;
    }

    public void setSalId(String salId) {
        SalId = salId;
    }

    public String getInvoiceId() {
        return InvoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        InvoiceId = invoiceId;
    }

    public void setLih_ID(String lih_ID) {
        this.lih_ID = lih_ID;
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

    public String getCustomerName() {
        return CustomerName;
    }

    public void setCustomerName(String customerName) {
        CustomerName = customerName;
    }

    public String getCustomerId() {
        return CustomerId;
    }

    public void setCustomerId(String customerId) {
        CustomerId = customerId;
    }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public String getEmpID() {
        return empID;
    }

    public void setEmpID(String empID) {
        this.empID = empID;
    }

    public String getLoadOutType() {
        return loadOutType;
    }

    public void setLoadOutType(String loadOutType) {
        this.loadOutType = loadOutType;
    }

    public String getLoadStatusManualUpdateFlag() {
        return loadStatusManualUpdateFlag;
    }

    public void setLoadStatusManualUpdateFlag(String loadStatusManualUpdateFlag) {
        this.loadStatusManualUpdateFlag = loadStatusManualUpdateFlag;
    }

    public String getDispatchID() {
        return DispatchID;
    }

    public void setDispatchID(String dispatchID) {
        DispatchID = dispatchID;
    }

    public String getReadyToLoadOut() {
        return ReadyToLoadOut;
    }

    public void setReadyToLoadOut(String readyToLoadOut) {
        ReadyToLoadOut = readyToLoadOut;
    }

    public String getCusName() {
        return CusName;
    }

    public void setCusName(String cusName) {
        CusName = cusName;
    }

    public String getCusCode() {
        return CusCode;
    }

    public void setCusCode(String cusCode) {
        CusCode = cusCode;
    }

    public String getHeader_ID() {
        return Header_ID;
    }

    public void setHeader_ID(String header_ID) {
        Header_ID = header_ID;
    }

    public String getOrderID() {
        return OrderID;
    }

    public void setOrderID(String orderID) {
        OrderID = orderID;
    }

    public String getCusId() {
        return CusId;
    }

    public void setCusId(String cusId) {
        CusId = cusId;
    }
}
