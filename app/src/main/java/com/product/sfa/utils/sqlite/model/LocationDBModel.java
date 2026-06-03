package com.product.sfa.utils.sqlite.model;

public class LocationDBModel {
    private String latitude,longitude, address, usrID, geoCode,locacuracy;

    public String getLocacuracy() {
        return locacuracy;
    }

    public void setLocacuracy(String locacuracy) {
        this.locacuracy = locacuracy;
    }

    private String udpId,date;
    private int pKey;
    private boolean isMock;
    public LocationDBModel() {
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getGeoCode() {
        return geoCode;
    }

    public String getUdpId() {
        return udpId;
    }

    public void setUdpId(String udpId) {
        this.udpId = udpId;
    }

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getUsrID() {
        return usrID;
    }

    public void setUsrID(String usrID) {
        this.usrID = usrID;
    }

    public boolean getIsMock() {
        return isMock;
    }

    public void setIsMock(boolean isMock) {
        this.isMock = isMock;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getLatLong() {
        return geoCode;
    }

    public void setGeoCode(String geoCode) {
        this.geoCode = geoCode;
    }
}
