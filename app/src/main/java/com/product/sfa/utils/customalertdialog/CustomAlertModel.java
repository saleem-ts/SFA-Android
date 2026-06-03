package com.product.sfa.utils.customalertdialog;

/**
 * Created by Ecosoft Solutions on 05,June,2020
 **/
class CustomAlertModel {

    String title;
    String description;
    boolean isCancelable;
    String positiveButtonText;
    String negativeButtonText;
    Object tag;
    Object supplementary;
    CustomAlertDialog.OnAlertButtonClickListeners listeners;

    public CustomAlertDialogOld.OnAlertButtonClickListeners getListenersOld() {
        return listenersOld;
    }

    public void setListenersOld(CustomAlertDialogOld.OnAlertButtonClickListeners listenersOld) {
        this.listenersOld = listenersOld;
    }

    CustomAlertDialogOld.OnAlertButtonClickListeners listenersOld;

    public CustomAlertDialogRoundNew.OnAlertButtonClickListeners getListenersnew() {
        return listenersnew;
    }

    public void setListenersnew(CustomAlertDialogRoundNew.OnAlertButtonClickListeners listenersnew) {
        this.listenersnew = listenersnew;
    }

    CustomAlertDialogRoundNew.OnAlertButtonClickListeners listenersnew;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCancelable() {
        return isCancelable;
    }

    public void setCancelable(boolean cancelable) {
        isCancelable = cancelable;
    }

    public String getPositiveButtonText() {
        return positiveButtonText;
    }

    public void setPositiveButtonText(String positiveButtonText) {
        this.positiveButtonText = positiveButtonText;
    }

    public String getNegativeButtonText() {
        return negativeButtonText;
    }

    public void setNegativeButtonText(String negativeButtonText) {
        this.negativeButtonText = negativeButtonText;
    }

    public Object getTag() {
        return tag;
    }

    public void setTag(Object tag) {
        this.tag = tag;
    }

    public Object getSupplementary() {
        return supplementary;
    }

    public void setSupplementary(Object supplementary) {
        this.supplementary = supplementary;
    }

    public CustomAlertDialog.OnAlertButtonClickListeners getListeners() {
        return listeners;
    }

    public void setListeners(CustomAlertDialog.OnAlertButtonClickListeners listeners) {
        this.listeners =  listeners;
    }
}
