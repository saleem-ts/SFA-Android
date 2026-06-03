package com.product.sfa.utils.customtoast;

import android.graphics.Color;
import android.view.Gravity;
import android.widget.Toast;

class CustomToastModel {

    private static final String defLayoutColor = "#666666";
    private static final String defTitleColor = "#FFFFFF";
    private static final String defBodyColor = "#FFFFFF";
    private String title;
    private String body;
    private int gravity = -1;
    private int duration = -1;
    private boolean isError = false;
    private int titleColor = -1;
    private int bodyColor = -1;
    private int layoutColor = -1;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public int getGravity() {
        return gravity < 0 ? Gravity.BOTTOM : gravity;
    }

    public void setGravity(int gravity) {
        this.gravity = gravity;
    }

    public int getDuration() {
        return duration < 0 ? Toast.LENGTH_SHORT : duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public boolean isError() {
        return isError;
    }

    public void setError(boolean error) {
        isError = error;
    }

    public int getTitleColor() {
        return titleColor < 0 ? Color.parseColor(defTitleColor) : titleColor;
    }

    public void setTitleColor(int titleColor) {
        this.titleColor = titleColor;
    }

    public int getBodyColor() {
        return bodyColor < 0 ? Color.parseColor(defBodyColor) : bodyColor;
    }

    public void setBodyColor(int bodyColor) {
        this.bodyColor = bodyColor;
    }

    public int getLayoutColor() {
        return layoutColor < 0 ? Color.parseColor(defLayoutColor) : layoutColor;
    }

    public void setLayoutColor(int layoutColor) {
        this.layoutColor = layoutColor;
    }

}
