package com.product.sfa.fieldservice.servicejob.servicecharge;

import com.product.sfa.utils.spinner.SpinnerDataModelUOM;

import java.util.ArrayList;

public class ServiceChargeArrayList {
    ArrayList<SpinnerDataModelUOM> serviceList = new ArrayList<>();
    public ArrayList<SpinnerDataModelUOM> getUomList() {
        return serviceList;
    }

    public ArrayList<SpinnerDataModelUOM> getServiceList() {
        return serviceList;
    }

    public void setServiceList(ArrayList<SpinnerDataModelUOM> serviceList) {
        this.serviceList = serviceList;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    String price,service,serviceName,selectedService,serviceId,reqId,cusId,pKey,approvalRemark,approvalStatus,actualPrice,isApproval;

    public String getServiceId() {
        return serviceId;
    }

    public String getActualPrice() {
        return actualPrice;
    }

    public void setActualPrice(String actualPrice) {
        this.actualPrice = actualPrice;
    }

    public String getApprovalRemark() {
        return approvalRemark;
    }

    public String getIsApproval() {
        return isApproval;
    }

    public void setIsApproval(String isApproval) {
        this.isApproval = isApproval;
    }

    public void setApprovalRemark(String approvalRemark) {
        this.approvalRemark = approvalRemark;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public String getReqId() {
        return reqId;
    }

    public String getpKey() {
        return pKey;
    }

    public void setpKey(String pKey) {
        this.pKey = pKey;
    }

    public void setReqId(String reqId) {
        this.reqId = reqId;
    }

    public String getCusId() {
        return cusId;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public String getSelectedService() {
        return selectedService;
    }

    public void setSelectedService(String selectedService) {
        this.selectedService = selectedService;
    }
}
