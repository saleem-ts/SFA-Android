package com.product.sfa.Asset.Return;

import com.product.sfa.inventory.Asset.AssetLoadInFragment;

public class AssetReturnArrayList {

    String arn_ID;
    String arn_ast_ID;
    String ast_Code;
    String rot_Code;
    String cus_Code;
    String ast_Name;
    String arn_Type;
    String adh_DispatchNo;
    String adh_DispatchDate;
    String aah_Name;
    String atm_Code;
    String atm_Name;
    String arn_img;
    String arn_Remarks;
    String Status;
    String CreatedDate;

    private AssetLoadInFragment.OnAssetLoadInActionListener mListener;

    public void setOnAssetLoadInActionListener(AssetLoadInFragment.OnAssetLoadInActionListener listener) {
        this.mListener = listener;
    }

    public String getArn_ast_ID() {
        return arn_ast_ID;
    }

    public void setArn_ast_ID(String arn_ast_ID) {
        this.arn_ast_ID = arn_ast_ID;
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

    public String getAst_Name() {
        return ast_Name;
    }

    public void setAst_Name(String ast_Name) {
        this.ast_Name = ast_Name;
    }

    public String getArn_Type() {
        return arn_Type;
    }

    public void setArn_Type(String arn_Type) {
        this.arn_Type = arn_Type;
    }

    public String getAdh_DispatchNo() {
        return adh_DispatchNo;
    }

    public void setAdh_DispatchNo(String adh_DispatchNo) {
        this.adh_DispatchNo = adh_DispatchNo;
    }

    public String getAdh_DispatchDate() {
        return adh_DispatchDate;
    }

    public void setAdh_DispatchDate(String adh_DispatchDate) {
        this.adh_DispatchDate = adh_DispatchDate;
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

    public String getArn_img() {
        return arn_img;
    }

    public void setArn_img(String arn_img) {
        this.arn_img = arn_img;
    }

    public String getArn_Remarks() {
        return arn_Remarks;
    }

    public void setArn_Remarks(String arn_Remarks) {
        this.arn_Remarks = arn_Remarks;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public String getCreatedDate() {
        return CreatedDate;
    }

    public void setCreatedDate(String createdDate) {
        CreatedDate = createdDate;
    }

    public String getCreatedBy() {
        return CreatedBy;
    }

    public void setCreatedBy(String createdBy) {
        CreatedBy = createdBy;
    }

    String CreatedBy;

    public String getArn_ID() {
        return arn_ID;
    }

    public void setArn_ID(String arn_ID) {
        this.arn_ID = arn_ID;
    }

    public String getCus_Name() {
        return Cus_Name;
    }

    public void setCus_Name(String cus_Name) {
        Cus_Name = cus_Name;
    }

    String Cus_Name;

    public String getAssetimage() {
        return Assetimage;
    }

    public void setAssetimage(String assetimage) {
        Assetimage = assetimage;
    }

    String Assetimage;
}