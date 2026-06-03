package com.product.sfa.KPIs.PromotionNormal;

import com.product.sfa.utils.sqlite.model.PromoAssignmentDataModel;
import com.product.sfa.utils.sqlite.model.PromoQualificationDataModel;
import com.product.sfa.utils.sqlite.model.PromoRangeDataModel;

import java.util.ArrayList;

public class PromotionModel { String keyID;


    String prmDescription;
    String prmId;

    public String getPrmNumber() {
        return prmNumber;
    }

    public void setPrmNumber(String prmNumber) {
        this.prmNumber = prmNumber;
    }

    String prmNumber;
    String prmStartDate;
    String promoQualID;
    String promoAssignID;
    String prmRepeatRange;
    String prt_value;
    String prm_prt_id;
    String prm_arabic_name;

    public String getPrm_arabic_name() {
        return prm_arabic_name;
    }

    public void setPrm_arabic_name(String prm_arabic_name) {
        this.prm_arabic_name = prm_arabic_name;
    }

    public String getPrm_prt_id() {
        return prm_prt_id;
    }

    public void setPrm_prt_id(String prm_prt_id) {
        this.prm_prt_id = prm_prt_id;
    }

    int  type;

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getPrt_value() {
        return prt_value;
    }

    public void setPrt_value(String prt_value) {
        this.prt_value = prt_value;
    }

    public String getKeyID() {
        return keyID;
    }

    public void setKeyID(String keyID) {
        this.keyID = keyID;
    }

    public String getPrmRepeatRange() {
        return prmRepeatRange;
    }

    public void setPrmRepeatRange(String prmRepeatRange) {
        this.prmRepeatRange = prmRepeatRange;
    }

    public String getPromoQualID() {
        return promoQualID;
    }

    public void setPromoQualID(String promoQualID) {
        this.promoQualID = promoQualID;
    }

    public String getPromoAssignID() {
        return promoAssignID;
    }

    public void setPromoAssignID(String promoAssignID) {
        this.promoAssignID = promoAssignID;
    }

    String prmEndDate;
    ArrayList<PromoQualificationDataModel> promoQualification = new ArrayList<>();
    ArrayList<PromoAssignmentDataModel> promoAssignment = new ArrayList<>();
    ArrayList<PromoRangeDataModel> promoRange = new ArrayList<>();

    public ArrayList<PromoRangeDataModel> getPromoRange() {
        return promoRange;
    }

    public void setPromoRange(ArrayList<PromoRangeDataModel> promoRange) {
        this.promoRange = promoRange;
    }

    public ArrayList<PromoQualificationDataModel> getPromoQualification() {
        return promoQualification;
    }

    public void setPromoQualification(ArrayList<PromoQualificationDataModel> promoQualification) {
        this.promoQualification = promoQualification;
    }

    public ArrayList<PromoAssignmentDataModel> getPromoAssignment() {
        return promoAssignment;
    }

    public void setPromoAssignment(ArrayList<PromoAssignmentDataModel> promoAssignment) {
        this.promoAssignment = promoAssignment;
    }

    public String getPrmStartDate() {
        return prmStartDate;
    }

    public void setPrmStartDate(String prmStartDate) {
        this.prmStartDate = prmStartDate;
    }

    public String getPrmEndDate() {
        return prmEndDate;
    }

    public void setPrmEndDate(String prmEndDate) {
        this.prmEndDate = prmEndDate;
    }

    public String getPrmDescription() {
        return prmDescription;
    }

    public void setPrmDescription(String prmDescription) {
        this.prmDescription = prmDescription;
    }

    public String getPrmId() {
        return prmId;
    }

    public void setPrmId(String prmId) {
        this.prmId = prmId;
    }


}
