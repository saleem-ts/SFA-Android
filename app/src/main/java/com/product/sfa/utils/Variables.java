package com.product.sfa.utils;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.volley.Constants;

import static com.product.sfa.utils.volley.Constants.GetServiceRequestsTag;

public class Variables {

    public static String[] getMasterDataTags() {
        String[] tags = LoginSharedPref.getWebServiceList().split(",");
        for (int i = 0; i < tags.length; i++) {
            tags[i] = tags[i].trim();
        }

        return tags;
        };




//    ;
//    public static String[] getMasterDataTags() {
//        return new String[]{Constants.AssetTypeTag,Constants.GetWebservicesTag,Constants.ScheduledReturnTag,Constants.GetComplaintTypeTag,Constants.GetServiceQuestionsTag,Constants.GetComplaintsTag,Constants.routeCustomerTag,Constants.GetCusDocExpiryTag,Constants.settingTag,Constants.DraftTag,//Constants.customerItemTag,Constants.routeItemsTag,Constants.customerItemUOMTag,
//                Constants.routeItemsUOMTag,Constants.GetTransactionTag, Constants.routeItemsSelUOMTag, Constants.itemsUOMTag,
//                Constants.categoryTag, Constants.subCategoryTag, Constants.RecentOrdersTag, Constants.RecentSalesTag,
//                Constants.reasonTag, Constants.FocTag, Constants.returnItemsTag, Constants.arCollectionMasterTag,
//                Constants.BankMasterTag, Constants.BrandTag, Constants.ProductLocationTag, Constants.suggestedLoadReqTag,
//                Constants.complaintsTag, Constants.RecentOrderDeliveryHeaderTag, Constants.RecentOrderDeliveryDetailTag,
//                Constants.customerSurveyTag, Constants.productUomMasterTag, Constants.PromotionTag, Constants.PromoRangeTag,
//                Constants.PromoAssignmentTag, Constants.PromoQualificationTag, Constants.SalesPromoAssignItemTag,
//                Constants.PreLoadRequestTag, Constants.AppConfigTag,Constants.RoutePrinterTag, Constants.CusOrderAmtTag, Constants.CusMapHeaderTag, Constants.CusMapDetailTag,
//                Constants.CusSpecialPriceHeaderTag, Constants.CusSpecialPriceDetailTag,
//                Constants.typeTag, Constants.areaTag, Constants.selBrochureTag, Constants.cusTaskTag, Constants.CompetitorBrandTag,
//                Constants.assetsSurveyTag, Constants.customerCoolersTag, Constants.InnerLocationsTag, Constants.competitorActivityTag,
//                Constants.competitorsTag,Constants.CusActivityTag,Constants.requestTypeTag,Constants.CusRequestResponseDetailTag,Constants.transferInHeaderTag,Constants.selRouteTag,Constants.GetServiceRequestsTag,Constants.GetServiceJobsTag
//
//        };
//
//
//    }
//
//    ;

//    public static String[] getManualDownloadDataTags() {
//        return new String[]{Constants.routeCustomerTag,Constants.routeItemsTag,Constants.customerItemTag,Constants.routeItemsTag,Constants.routeItemsUOMTag,Constants.routeItemsSelUOMTag,Constants.itemsUOMTag,Constants.customerItemUOMTag,Constants.categoryTag,Constants.subCategoryTag,Constants.returnItemsTag,Constants.arCollectionMasterTag,Constants.BrandTag,Constants.ProductLocationTag};
//    };

    public static String[] getManualDownloadDataTags() {
        String[] tags = LoginSharedPref.getWebServiceList().split(",");
        for (int i = 0; i < tags.length; i++) {
            tags[i] = tags[i].trim();
        }

        return tags;
    }
    ;

//    public static String[] getManualDownloadDataTags() {
//        return new String[]{Constants.AssetTypeTag,Constants.GetWebservicesTag,Constants.ScheduledReturnTag,Constants.GetComplaintTypeTag,Constants.GetServiceQuestionsTag,Constants.GetComplaintsTag, Constants.GetCusDocExpiryTag,Constants.routeCustomerTag,Constants.settingTag,Constants.DraftTag,//Constants.customerItemTag,Constants.routeItemsTag,Constants.customerItemUOMTag,
//                Constants.routeItemsUOMTag, Constants.routeItemsSelUOMTag, Constants.itemsUOMTag,
//                Constants.GetTransactionTag,
//                Constants.categoryTag, Constants.subCategoryTag, Constants.RecentOrdersTag, Constants.RecentSalesTag,
//                Constants.reasonTag, Constants.FocTag, Constants.returnItemsTag, Constants.arCollectionMasterTag,
//                Constants.BankMasterTag, Constants.BrandTag, Constants.ProductLocationTag, Constants.suggestedLoadReqTag,
//                Constants.complaintsTag, Constants.RecentOrderDeliveryHeaderTag, Constants.RecentOrderDeliveryDetailTag,
//                Constants.customerSurveyTag, Constants.productUomMasterTag, Constants.PromotionTag, Constants.PromoRangeTag,
//                Constants.PromoAssignmentTag, Constants.PromoQualificationTag, Constants.SalesPromoAssignItemTag,
//                Constants.PreLoadRequestTag, Constants.AppConfigTag,Constants.RoutePrinterTag,Constants.CusOrderAmtTag, Constants.CusMapHeaderTag, Constants.CusMapDetailTag,
//                Constants.CusSpecialPriceHeaderTag, Constants.CusSpecialPriceDetailTag,
//                Constants.typeTag, Constants.areaTag, Constants.selBrochureTag, Constants.cusTaskTag, Constants.CompetitorBrandTag,
//                Constants.assetsSurveyTag, Constants.customerCoolersTag, Constants.InnerLocationsTag, Constants.competitorActivityTag,
//                Constants.competitorsTag,Constants.CusActivityTag,Constants.requestTypeTag,Constants.CusRequestResponseDetailTag,Constants.selRouteTag,Constants.GetServiceRequestsTag,Constants.GetServiceJobsTag
//        };
//    }
//
//    ;
//

    //Constants.deliveryHeaderTag,Constants.deliveryDetailsTag,
    public static final String GuestLaundry = "2";
    public static final int vat_percentage = 5;
    public static final String OFFLINE = "offline";
    public static final String ONLINE = "online";
    public static final int LOCATION_JOB_TAG = 158;
    public static int FINE_LOCATION_PERMISSION_REQUEST_CODE = 162;
    public static final String DATA_IN_DB_STATUS = "0";
    public static final String DATA_IN_PHP_STATUS = "1";
    /*Constant string values*/
    public static String ALL_OK = "allOK";

    /*** DIFFERENT TABLE STATUS ***/
    public static String STATUS_DB_INSERTED = "0";
    public static String STATUS_PHP_INSERTED = "1";

    public static String STATUS_IMAGE_INSERTED_DB = "0";
    public static String STATUS_IMAGE_INSERTED_PHP = "1";
    public static String STATUS_IMAGE_INSERTED_URL_ADDED = "2";


    public static String LOAD_IN = "LI";
    public static String CUSTOPERATION = "CO";
    public static String LOAD_OUT = "LO";
    public static String LOAD_TRANSFER = "LT";
    public static String LOAD_REQUEST = "LR";
    public static String VAN_STOCK = "VS";
    public static String LOAD_IN_DISCREPANCY = "LID";
    public static String INVENTORY_RECONFIRMATION = "IVR";
    public static String LOAD_OUT_NOT_DELIVERED = "LON";
    public static String LOAD_OUT_PARTIALLY_DELIVERED = "LOP";
    public static String LOAD_OUT_REWORK = "LOR";
    public static String LOAD_OUT_DAMAGE = "LOD";
    public static String LOAD_OUT_WRONG_ENTRY = "LOW";
    public static String LOAD_OUT_COLLECTION = "LOC";
    public static String SETTLEMENT = "LOS";
    public static String COUPON = "CP";
    public static String VANTOVAN = "VTV";


    /// View Type Identifiers for Adaptor Class
    public static final int ITEM_PRICE_LIST_VIEW_TYPE = 10;
    public static final int ITEM_PRICE_ADD_ITEM_LIST_VIEW_TYPE = 11;
    public static final int ITEM_AVAILABLITY_LIST_VIEW_TYPE = 12;


    //Font setting variable
    public static String[] getFont() {
        return new String[]{"Small", "Medium", "Large", "Extra Large"};
    }
    public static String[] getFontArabic() {
        return new String[]{"صغير", "متوسط", "كبير","كبير جدا"};
    }

    public static int[] getItemNameFont() {
        return new int[]{R.dimen._4sdp, R.dimen._5sdp, R.dimen._6sdp,R.dimen._7sdp};
    }

    public static int[] getItemCodeFont() {
        return new int[]{R.dimen._4sdp, R.dimen._5sdp, R.dimen._6sdp,R.dimen._7sdp};
    }

    public static int[] getPriceQtyFont() {
        return new int[]{R.dimen._3sdp, R.dimen._4sdp, R.dimen._5sdp,R.dimen._6sdp};
    }

    public static int[] getItemFooterFont() {
        return new int[]{R.dimen._2sdp, R.dimen._3sdp, R.dimen._4sdp,R.dimen._5sdp};
    }

}
