package com.product.sfa.utils.sqlite.model.merchandisingdatamodel;

public class CustomerTasksDataModel {
    private int id;
    private String cst_ID;
    private String cst_cus_ID;
    private String cst_brd_ID;
    private String CreatedDate;
    private String DueDate;
    private String cst_Desc;
    private String cst_ReferenceImage;
    private String cst_name;
    private String cst_name_ar;

    public String getCus_name() {
        return cus_name;
    }

    public void setCus_name(String cus_name) {
        this.cus_name = cus_name;
    }

    private String cus_name;

    public Boolean getChecked() {
        return checked;
    }

    public void setChecked(Boolean checked) {
        this.checked = checked;
    }

    private Boolean checked;



    public String getCst_name_ar() {
        return cst_name_ar;
    }

    public void setCst_name_ar(String cst_name_ar) {
        this.cst_name_ar = cst_name_ar;
    }

    public String getCst_Desc_ar() {
        return cst_Desc_ar;
    }

    public void setCst_Desc_ar(String cst_Desc_ar) {
        this.cst_Desc_ar = cst_Desc_ar;
    }

    private String cst_Desc_ar;
    private String cst_MandColumns;

    public String getCst_MandColumns() {
        return cst_MandColumns;
    }

    public void setCst_MandColumns(String cst_MandColumns) {
        this.cst_MandColumns = cst_MandColumns;
    }

    public String getCst_name() {
        return cst_name;
    }

    public void setCst_name(String cst_name) {
        this.cst_name = cst_name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCst_ID() {
        return cst_ID;
    }

    public void setCst_ID(String cst_ID) {
        this.cst_ID = cst_ID;
    }

    public String getCst_cus_ID() {
        return cst_cus_ID;
    }

    public void setCst_cus_ID(String cst_cus_ID) {
        this.cst_cus_ID = cst_cus_ID;
    }

    public String getCst_brd_ID() {
        return cst_brd_ID;
    }

    public void setCst_brd_ID(String cst_brd_ID) {
        this.cst_brd_ID = cst_brd_ID;
    }

    public String getCreatedDate() {
        return CreatedDate;
    }

    public void setCreatedDate(String createdDate) {
        CreatedDate = createdDate;
    }

    public String getDueDate() {
        return DueDate;
    }

    public void setDueDate(String dueDate) {
        DueDate = dueDate;
    }

    public String getCst_Desc() {
        return cst_Desc;
    }

    public void setCst_Desc(String cst_Desc) {
        this.cst_Desc = cst_Desc;
    }

    public String getCst_ReferenceImage() {
        return cst_ReferenceImage;
    }

    public void setCst_ReferenceImage(String cst_ReferenceImage) {
        this.cst_ReferenceImage = cst_ReferenceImage;
    }
}
