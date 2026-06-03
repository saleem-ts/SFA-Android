package com.product.sfa.customer.customeroperation.collection.collectiondetail;

import com.product.sfa.utils.sqlite.model.RouteItemDataModel;

import java.util.ArrayList;

public class RouteItemResult {
    public ArrayList<RouteItemDataModel> items;
    public int totalCount;

    public RouteItemResult(ArrayList<RouteItemDataModel> items, int totalCount) {
        this.items = items;
        this.totalCount = totalCount;
    }
}
