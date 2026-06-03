package com.product.sfa.utils.volley;

import java.util.HashMap;

/**
 * Created by Ecosoft Solutions on 06,July,2020
 **/
public class CustomVolleyRequestModel {

    private static int INIT_SESSION_TIMEOUT = 30000;

    private String url;
    private String[] keys;
    private String[] values;
    private Object tag;
    private Object supplementary;
    private int initialTimeOut = INIT_SESSION_TIMEOUT;
    private CustomVolleyRequest.OnCustomVolleyRequestCallBack listener;
    private boolean logfile;
    private String excludeString;
    private boolean isFullResponsePrint;

    public boolean getIsFullResponsePrint() {
        return isFullResponsePrint;
    }

    public void setIsFullResponsePrint(boolean isFullResponsePrint) {
        if (isFullResponsePrint == false) {
            this.isFullResponsePrint = isFullResponsePrint;
        }
        else {
            this.isFullResponsePrint = true;
        }
//        this.isFullResponsePrint = isFullResponsePrint;
    }

    public String getExcludeString() {
        return excludeString;
    }

    public void setExcludeString(String excludeString) {
        this.excludeString = excludeString;
    }

    public boolean isLogfile() {
        return logfile;
    }

    public void setLogfile(boolean logfile) {
        this.logfile = logfile;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Object getSupplementary() {
        return supplementary;
    }

    public void setSupplementary(Object supplementary) {
        this.supplementary = supplementary;
    }

    public String[] getKeys() {
        return keys;
    }

    public void setKeys(String[] keys) {
        this.keys = keys;
    }

    public String[] getValues() {
        return values;
    }

    public void setValues(String[] values) {
        this.values = values;
    }

    public Object getTag() {
        return tag;
    }

    public void setTag(Object tag) {
        this.tag = tag;
    }

    public int getInitialTimeOut() {
        return initialTimeOut;
    }

    public void setInitialTimeOut(int initialTimeOut) {
        this.initialTimeOut = initialTimeOut;
    }

    public CustomVolleyRequest.OnCustomVolleyRequestCallBack getListener() {
        return listener;
    }

    public void setListener(CustomVolleyRequest.OnCustomVolleyRequestCallBack listener) {
        this.listener = listener;
    }

    public HashMap<String, String> getParams() {
        HashMap<String, String> param = new HashMap<>();
        if (getKeys() == null)
            throw new IllegalStateException("Keys must not be null");
        if (getValues() == null)
            throw new IllegalStateException("Values must not be null");
        if (getKeys().length != getValues().length)
            throw new IllegalStateException("Keys and Values must be of equal length to comply");
        for (int i = 0; i < getKeys().length; i++) {
            param.put(getKeys()[i], getValues()[i]);
        }
        return param;
    }

}
