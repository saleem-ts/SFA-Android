package com.product.sfa.utils.spinner;

public class SpinnerFeedbackDataModel {

    private String id;
    private String name;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    private String code;

    public SpinnerFeedbackDataModel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public SpinnerFeedbackDataModel() {

    }


    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
}
