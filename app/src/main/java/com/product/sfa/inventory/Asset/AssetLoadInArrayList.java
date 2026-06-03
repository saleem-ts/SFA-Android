package com.product.sfa.inventory.Asset;

import android.os.Parcel;
import android.os.Parcelable;

public class AssetLoadInArrayList implements Parcelable {

    String adh_ID;
    String aah_Name;
    String atm_Code;
    String atm_Name;
    String ast_Name;
    String ast_Code;
    String rot_Code;
    String cus_Code;
    String adh_DispatchDate;
    String dsp_IsRotChanged;
    String adh_DeliveryStatus;
    String adh_LOStatus;
    String VoidStatus;
    String CreatedBy;
    String CreatedDate;
    String Status;
    String adh_DispatchNo;

    public String getAah_SerialNumber() {
        return aah_SerialNumber;
    }

    public void setAah_SerialNumber(String aah_SerialNumber) {
        this.aah_SerialNumber = aah_SerialNumber;
    }

    String aah_SerialNumber;
    String cus_Name;
    String pos;

    protected AssetLoadInArrayList(Parcel in) {
        adh_ID = in.readString();
        aah_Name = in.readString();
        atm_Code = in.readString();
        atm_Name = in.readString();
        ast_Name = in.readString();
        ast_Code = in.readString();
        rot_Code = in.readString();
        cus_Code = in.readString();
        adh_DispatchDate = in.readString();
        dsp_IsRotChanged = in.readString();
        adh_DeliveryStatus = in.readString();
        adh_LOStatus = in.readString();
        VoidStatus = in.readString();
        CreatedBy = in.readString();
        CreatedDate = in.readString();
        Status = in.readString();
        adh_DispatchNo = in.readString();
        cus_Name = in.readString();
        pos = in.readString();
    }

    public static final Creator<AssetLoadInArrayList> CREATOR = new Creator<AssetLoadInArrayList>() {
        @Override
        public AssetLoadInArrayList createFromParcel(Parcel in) {
            return new AssetLoadInArrayList(in);
        }

        @Override
        public AssetLoadInArrayList[] newArray(int size) {
            return new AssetLoadInArrayList[size];
        }
    };

    public String getPos() {
        return pos;
    }

    public void setPos(String pos) {
        this.pos = pos;
    }

    public String getCus_Name() {
        return cus_Name;
    }

    public void setCus_Name(String cus_Name) {
        this.cus_Name = cus_Name;
    }

    public String getAdh_ID() {
        return adh_ID;
    }

    public void setAdh_ID(String adh_ID) {
        this.adh_ID = adh_ID;
    }

    public String getAah_Name() {
        return aah_Name;
    }

    public void setAah_Name(String aah_Name) {
        this.aah_Name = aah_Name;
    }

    public String getAtm_Code() {
        return atm_Code;
    }

    public void setAtm_Code(String atm_Code) {
        this.atm_Code = atm_Code;
    }

    public String getAtm_Name() {
        return atm_Name;
    }

    public void setAtm_Name(String atm_Name) {
        this.atm_Name = atm_Name;
    }

    public String getAst_Name() {
        return ast_Name;
    }

    public void setAst_Name(String ast_Name) {
        this.ast_Name = ast_Name;
    }

    public String getAst_Code() {
        return ast_Code;
    }

    public void setAst_Code(String ast_Code) {
        this.ast_Code = ast_Code;
    }

    public String getRot_Code() {
        return rot_Code;
    }

    public void setRot_Code(String rot_Code) {
        this.rot_Code = rot_Code;
    }

    public String getCus_Code() {
        return cus_Code;
    }

    public void setCus_Code(String cus_Code) {
        this.cus_Code = cus_Code;
    }

    public String getAdh_DispatchDate() {
        return adh_DispatchDate;
    }

    public void setAdh_DispatchDate(String adh_DispatchDate) {
        this.adh_DispatchDate = adh_DispatchDate;
    }

    public String getDsp_IsRotChanged() {
        return dsp_IsRotChanged;
    }

    public void setDsp_IsRotChanged(String dsp_IsRotChanged) {
        this.dsp_IsRotChanged = dsp_IsRotChanged;
    }

    public String getAdh_DeliveryStatus() {
        return adh_DeliveryStatus;
    }

    public void setAdh_DeliveryStatus(String adh_DeliveryStatus) {
        this.adh_DeliveryStatus = adh_DeliveryStatus;
    }

    public String getAdh_LOStatus() {
        return adh_LOStatus;
    }

    public void setAdh_LOStatus(String adh_LOStatus) {
        this.adh_LOStatus = adh_LOStatus;
    }

    public String getVoidStatus() {
        return VoidStatus;
    }

    public void setVoidStatus(String voidStatus) {
        VoidStatus = voidStatus;
    }

    public String getCreatedBy() {
        return CreatedBy;
    }

    public void setCreatedBy(String createdBy) {
        CreatedBy = createdBy;
    }

    public String getCreatedDate() {
        return CreatedDate;
    }

    public void setCreatedDate(String createdDate) {
        CreatedDate = createdDate;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public String getAdh_DispatchNo() {
        return adh_DispatchNo;
    }

    public void setAdh_DispatchNo(String adh_DispatchNo) {
        this.adh_DispatchNo = adh_DispatchNo;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(adh_ID);
        dest.writeString(aah_Name);
        dest.writeString(atm_Code);
        dest.writeString(atm_Name);
        dest.writeString(ast_Name);
        dest.writeString(ast_Code);
        dest.writeString(rot_Code);
        dest.writeString(cus_Code);
        dest.writeString(adh_DispatchDate);
        dest.writeString(dsp_IsRotChanged);
        dest.writeString(adh_DeliveryStatus);
        dest.writeString(adh_LOStatus);
        dest.writeString(VoidStatus);
        dest.writeString(CreatedBy);
        dest.writeString(CreatedDate);
        dest.writeString(Status);
        dest.writeString(adh_DispatchNo);
        dest.writeString(cus_Name);
        dest.writeString(pos);
    }
    public AssetLoadInArrayList() {
        // Required empty constructor for normal object creation
    }

}
