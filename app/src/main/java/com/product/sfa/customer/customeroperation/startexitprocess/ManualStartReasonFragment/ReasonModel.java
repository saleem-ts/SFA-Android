package com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment;

public class ReasonModel {
    private String reason, id, type,arabicReason;
    private Boolean isSelected = false;

    public String getArabicReason() {
        return arabicReason;
    }

    public void setArabicReason(String arabicReason) {
        this.arabicReason = arabicReason;
    }
    public ReasonModel() {
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Boolean getSelected() {
        return isSelected;
    }

    public void setSelected(Boolean selected) {
        isSelected = selected;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
