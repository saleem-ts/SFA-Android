package com.product.sfa.KPIs.FieldserviceKpi;

import com.product.sfa.merchandising.coolertracking.CheckBoxArrayList;
import com.product.sfa.merchandising.coolertracking.RadioButtonArrayList;

import java.util.ArrayList;

public class AssetTrackingHeaderKpiModel {
    String Assetheader,Assetdesc;
    public String getAssetheader() {
        return Assetheader;
    }
    public void setAssetheader(String assetheader) {
        Assetheader = assetheader;
    }
    public String getAssetdesc() {
        return Assetdesc;
    }
    public void setAssetdesc(String assetdesc) {
        Assetdesc = assetdesc;
    }

    String  AssetTrackingID ,udp_ID,CreatedDate,atm_ID ,atm_Code,atm_Name ,usr_ID,usr_Code ,usr_Name ,cus_ID ,cus_NameArabic ,rot_ID ,rot_Code,rot_Name , rot_ArabicName , ast_ID , Image ,Temp , Remarks , Images , snr_Remarks, cas_asn_ID , Status;

    public String getAssetTrackingID() {
        return AssetTrackingID;
    }

    public void setAssetTrackingID(String assetTrackingID) {
        AssetTrackingID = assetTrackingID;
    }

    public String getUdp_ID() {
        return udp_ID;
    }

    public void setUdp_ID(String udp_ID) {
        this.udp_ID = udp_ID;
    }

    public String getCreatedDate() {
        return CreatedDate;
    }

    public void setCreatedDate(String createdDate) {
        CreatedDate = createdDate;
    }

    public String getAtm_ID() {
        return atm_ID;
    }

    public void setAtm_ID(String atm_ID) {
        this.atm_ID = atm_ID;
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

    public String getUsr_ID() {
        return usr_ID;
    }

    public void setUsr_ID(String usr_ID) {
        this.usr_ID = usr_ID;
    }

    public String getUsr_Code() {
        return usr_Code;
    }

    public void setUsr_Code(String usr_Code) {
        this.usr_Code = usr_Code;
    }

    public String getUsr_Name() {
        return usr_Name;
    }

    public void setUsr_Name(String usr_Name) {
        this.usr_Name = usr_Name;
    }

    public String getCus_ID() {
        return cus_ID;
    }

    public void setCus_ID(String cus_ID) {
        this.cus_ID = cus_ID;
    }

    public String getCus_Code() {
        return cus_Code;
    }

    public void setCus_Code(String cus_Code) {
        this.cus_Code = cus_Code;
    }

    String cus_Code;

    public String getCus_Name() {
        return cus_Name;
    }

    public void setCus_Name(String cus_Name) {
        this.cus_Name = cus_Name;
    }

    String cus_Name;

    public String getCus_NameArabic() {
        return cus_NameArabic;
    }

    public void setCus_NameArabic(String cus_NameArabic) {
        this.cus_NameArabic = cus_NameArabic;
    }

    public String getRot_ID() {
        return rot_ID;
    }

    public void setRot_ID(String rot_ID) {
        this.rot_ID = rot_ID;
    }

    public String getRot_Code() {
        return rot_Code;
    }

    public void setRot_Code(String rot_Code) {
        this.rot_Code = rot_Code;
    }

    public String getRot_Name() {
        return rot_Name;
    }

    public void setRot_Name(String rot_Name) {
        this.rot_Name = rot_Name;
    }

    public String getRot_ArabicName() {
        return rot_ArabicName;
    }

    public void setRot_ArabicName(String rot_ArabicName) {
        this.rot_ArabicName = rot_ArabicName;
    }

    public String getAst_ID() {
        return ast_ID;
    }

    public void setAst_ID(String ast_ID) {
        this.ast_ID = ast_ID;
    }

    public String getAst_Code() {
        return ast_Code;
    }

    public void setAst_Code(String ast_Code) {
        this.ast_Code = ast_Code;
    }

    public String getAst_Name() {
        return ast_Name;
    }

    public void setAst_Name(String ast_Name) {
        this.ast_Name = ast_Name;
    }

    String ast_Code , ast_Name;

    String Type;
    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }

    public String getImage() {
        return Image;
    }

    public void setImage(String image) {
        Image = image;
    }

    public String getTemp() {
        return Temp;
    }

    public void setTemp(String temp) {
        Temp = temp;
    }

    public String getRemarks() {
        return Remarks;
    }

    public void setRemarks(String remarks) {
        Remarks = remarks;
    }

    public String getImages() {
        return Images;
    }

    public void setImages(String images) {
        Images = images;
    }

    public String getSnr_Remarks() {
        return snr_Remarks;
    }

    public void setSnr_Remarks(String snr_Remarks) {
        this.snr_Remarks = snr_Remarks;
    }

    public String getCas_asn_ID() {
        return cas_asn_ID;
    }

    public void setCas_asn_ID(String cas_asn_ID) {
        this.cas_asn_ID = cas_asn_ID;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }
    String aah_Name;
    String aah_Remarks;
    String aah_img;

    public String getAah_Name() {
        return aah_Name;
    }

    public void setAah_Name(String aah_Name) {
        this.aah_Name = aah_Name;
    }

    public String getAah_Remarks() {
        return aah_Remarks;
    }

    public void setAah_Remarks(String aah_Remarks) {
        this.aah_Remarks = aah_Remarks;
    }

    public String getAah_img() {
        return aah_img;
    }

    public void setAah_img(String aah_img) {
        this.aah_img = aah_img;
    }

    public String getAah_rsn_ID() {
        return aah_rsn_ID;
    }

    public void setAah_rsn_ID(String aah_rsn_ID) {
        this.aah_rsn_ID = aah_rsn_ID;
    }

    String aah_rsn_ID;

    public String getPlanogram() {
        return Planogram;
    }

    public void setPlanogram(String planogram) {
        Planogram = planogram;
    }

    String Planogram;
    String AssetTrackDetailID;
    String Question;
    String Answer;

    public String getAssetTrackDetailID() {
        return AssetTrackDetailID;
    }

    public void setAssetTrackDetailID(String assetTrackDetailID) {
        AssetTrackDetailID = assetTrackDetailID;
    }

    public String getQuestion() {
        return Question;
    }

    public void setQuestion(String question) {
        Question = question;
    }

    public String getAnswer() {
        return Answer;
    }

    public void setAnswer(String answer) {
        Answer = answer;
    }

    public String getQst_Name() {
        return qst_Name;
    }

    public void setQst_Name(String qst_Name) {
        this.qst_Name = qst_Name;
    }

    String qst_Name;

    String Options;

    public String getOptions() {
        return Options;
    }

    public void setOptions(String options) {
        Options = options;
    }

    public ArrayList<CheckBoxArrayList> getCheckList() {
        return checkList;
    }

    public void setCheckList(ArrayList<CheckBoxArrayList> checkList) {
        this.checkList = checkList;
    }

    ArrayList<CheckBoxArrayList> checkList = new ArrayList<>();
    ArrayList<RadioButtonArrayList> radioList = new ArrayList<>();

    public ArrayList<RadioButtonArrayList> getRadioList() {
        return radioList;
    }

    public void setRadioList(ArrayList<RadioButtonArrayList> radioList) {
        this.radioList = radioList;
    }
}