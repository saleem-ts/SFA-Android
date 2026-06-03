package com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi;

public class ServiceJobStatusDataModel {
    String  All;
    String Open;

    public String getAll() {
        return All;
    }

    public void setAll(String all) {
        All = all;
    }

    public String getOpen() {
        return Open;
    }

    public void setOpen(String open) {
        Open = open;
    }

    public String getResolved() {
        return Resolved;
    }

    public void setResolved(String resolved) {
        Resolved = resolved;
    }

    public String getActionTaken() {
        return ActionTaken;
    }

    public void setActionTaken(String actionTaken) {
        ActionTaken = actionTaken;
    }

    String Resolved;
    String ActionTaken;
}
