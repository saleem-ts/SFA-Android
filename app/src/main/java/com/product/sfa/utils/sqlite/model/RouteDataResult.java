package com.product.sfa.utils.sqlite.model;

import java.util.ArrayList;

public class RouteDataResult {

    public ArrayList<RouteItemDataModel> routeItems;
    public int totalCount; // or String message, etc.

    public RouteDataResult(ArrayList<RouteItemDataModel> routeItems, int totalCount) {
        this.routeItems = routeItems;
        this.totalCount = totalCount;
    }

}
