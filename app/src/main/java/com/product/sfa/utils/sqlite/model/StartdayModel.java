package com.product.sfa.utils.sqlite.model;

public class StartdayModel {

    private String userid;
    private String rotid;
    private String password;
    private String version;
    private String routinecheck;

    public String getHelper1ID() {
        return Helper1ID;
    }

    public void setHelper1ID(String helper1ID) {
        Helper1ID = helper1ID;
    }

    public String getHelper2ID() {
        return Helper2ID;
    }

    public void setHelper2ID(String helper2ID) {
        Helper2ID = helper2ID;
    }

    public String getHelper1Name() {
        return Helper1Name;
    }

    public void setHelper1Name(String helper1Name) {
        Helper1Name = helper1Name;
    }

    public String getHelper2Name() {
        return Helper2Name;
    }

    public void setHelper2Name(String helper2Name) {
        Helper2Name = helper2Name;
    }

    public String getVehicleID() {
        return VehicleID;
    }

    public void setVehicleID(String vehicleID) {
        VehicleID = vehicleID;
    }

    public String getVehicleNumber() {
        return VehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        VehicleNumber = vehicleNumber;
    }

    private String geocode;
    private String odometer;
    private String Helper1ID;
    private String Helper2ID;
    private String Helper1Name;
    private String Helper2Name;
    private String VehicleID;
    private String VehicleNumber;

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public String getRotid() {
        return rotid;
    }

    public void setRotid(String rotid) {
        this.rotid = rotid;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getRoutinecheck() {
        return routinecheck;
    }

    public void setRoutinecheck(String routinecheck) {
        this.routinecheck = routinecheck;
    }

    public String getGeocode() {
        return geocode;
    }

    public void setGeocode(String geocode) {
        this.geocode = geocode;
    }

    public String getOdometer() {
        return odometer;
    }

    public void setOdometer(String odometer) {
        this.odometer = odometer;
    }
}
